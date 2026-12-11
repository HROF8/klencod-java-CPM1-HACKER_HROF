package com.hrof.hrof;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.regex.Pattern;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class MainActivity extends Activity {

    // ==================== إعدادات الخادم واللعبة ====================
    public static final String AK = "AIzaSyAe_aOVT1gSfmHKBrorFvX4fRwN5nODXVA";
    public static final String UL = "https://europe-west1-cp-multiplayer.cloudfunctions.net/GetPlayerRecords3";
    public static final String US = "https://europe-west1-cp-multiplayer.cloudfunctions.net/SavePlayerRecordsPartially8";
    public static final String UC = "https://identitytoolkit.googleapis.com/v1/accounts:update?key=" + AK;
    public static final String USU = "https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=" + AK;
    public static final String ULG = "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + AK;
    public static final String RANK_URL = "https://us-central1-cp-multiplayer.cloudfunctions.net/SetUserRating6";

    public static final Map<String, String> HDR;
    static {
        Map<String, String> h = new LinkedHashMap<>();
        h.put("Accept", "*/*");
        h.put("Accept-Encoding", "gzip");
        h.put("Content-Type", "application/json");
        h.put("User-Agent", "UnityPlayer/2022.3.62f2");
        h.put("X-Unity-Version", "2022.3.62f2");
        HDR = Collections.unmodifiableMap(h);
    }

    public static final int CM = 50_000_000;
    public static final int CC = 500_000;
    public static final long COM = 999_999_999L;
    public static final long COC = 99_999_999L;

    public static final long ACTIVE_USER_ID = 1001L;

    private static final Random _RAND = new Random();
    private static final Semaphore _HTTP_SEMAPHORE = new Semaphore(40);
    private static final ExecutorService _WORKERS = Executors.newCachedThreadPool();
    private static final Handler _MAIN = new Handler(Looper.getMainLooper());

    public static final ME meng = new ME();

    private record FieldSpec(int fid, String key) {}

    private static final List<FieldSpec> FLDS = List.of(
            new FieldSpec(1, "localID"),
            new FieldSpec(2, "money"),
            new FieldSpec(3, "Name"),
            new FieldSpec(4, "coin"),
            new FieldSpec(5, "allData"),
            new FieldSpec(6, "boughtFsos"),
            new FieldSpec(7, "boughtPoliceLights"),
            new FieldSpec(8, "boughtPoliceSirens"),
            new FieldSpec(9, "FriendsID"),
            new FieldSpec(10, "LevelsDoneTime"),
            new FieldSpec(11, "floats"),
            new FieldSpec(12, "integers"),
            new FieldSpec(13, "fcar"),
            new FieldSpec(14, "favouriteWheels"),
            new FieldSpec(15, "favouriteVinyls"),
            new FieldSpec(16, "favouriteEmojis"),
            new FieldSpec(18, "emojiPacks"),
            new FieldSpec(41, "personEquipmentsMale"),
            new FieldSpec(42, "personEquipmentsFemale"),
            new FieldSpec(43, "platesData"),
            new FieldSpec(44, "carIDnStatus"),
            new FieldSpec(45, "flags"),
            new FieldSpec(46, "animations"),
            new FieldSpec(48, "wheels")
    );

    private static final Set<Integer> IL = Set.of(6, 7, 8, 12, 13, 14, 15, 16, 18, 46, 48);
    private static final Set<Integer> FLL = Set.of(10, 11);

    private LinearLayout rootContainer;
    private TextView statusBanner;
    private String pendingEmail = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.parseColor("#0F172A"));
        scroll.setFillViewport(true);

        rootContainer = new LinearLayout(this);
        rootContainer.setOrientation(LinearLayout.VERTICAL);
        rootContainer.setPadding(36, 48, 36, 48);
        scroll.addView(rootContainer);

        setContentView(scroll);

        Map<String, Object> info = meng.info(ACTIVE_USER_ID);
        if (info != null && info.get("token") != null && !String.valueOf(info.get("token")).isEmpty()) {
            showFeaturesScreen();
        } else {
            showEmailScreen();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        _MAIN.removeCallbacksAndMessages(null);
    }

    private void toast(String msg) {
        _MAIN.post(() -> Toast.makeText(MainActivity.this, msg, Toast.LENGTH_SHORT).show());
    }

    private void setStatus(String text, boolean isError) {
        _MAIN.post(() -> {
            if (statusBanner != null) {
                statusBanner.setText(text);
                statusBanner.setTextColor(isError ? Color.parseColor("#FCA5A5") : Color.parseColor("#86EFAC"));
                statusBanner.setVisibility(View.VISIBLE);
            }
        });
    }

    private GradientDrawable cardBg(String fillHex, String strokeHex) {
        GradientDrawable gd = new GradientDrawable();
        gd.setColor(Color.parseColor(fillHex));
        gd.setCornerRadius(24f);
        gd.setStroke(2, Color.parseColor(strokeHex));
        return gd;
    }

    private Button makeButton(String label, String bgHex, View.OnClickListener listener) {
        Button btn = new Button(this);
        btn.setText(label);
        btn.setTextColor(Color.WHITE);
        btn.setTextSize(15f);
        btn.setTypeface(Typeface.DEFAULT_BOLD);
        btn.setAllCaps(false);
        btn.setBackground(cardBg(bgHex, "#334155"));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        lp.setMargins(0, 10, 0, 10);
        btn.setLayoutParams(lp);
        btn.setPadding(24, 26, 24, 26);
        btn.setOnClickListener(listener);
        return btn;
    }

    private TextView makeTitle(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextColor(Color.parseColor("#F8FAFC"));
        tv.setTextSize(22f);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        lp.setMargins(0, 0, 0, 18);
        tv.setLayoutParams(lp);
        return tv;
    }

    private EditText makeInput(String hint, int inputType) {
        EditText et = new EditText(this);
        et.setHint(hint);
        et.setHintTextColor(Color.parseColor("#94A3B8"));
        et.setTextColor(Color.WHITE);
        et.setTextSize(15f);
        et.setInputType(inputType);
        et.setBackground(cardBg("#1E293B", "#475569"));
        et.setPadding(24, 24, 24, 24);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        lp.setMargins(0, 12, 0, 18);
        et.setLayoutParams(lp);
        return et;
    }

    // ==================== الخطوة 1: شاشة البريد الإلكتروني ====================
    private void showEmailScreen() {
        _MAIN.post(() -> {
            rootContainer.removeAllViews();
            pendingEmail = "";

            rootContainer.addView(makeTitle("CPM1 • تسجيل الدخول (1/2)"));

            TextView desc = new TextView(this);
            desc.setText("أدخل البريد الإلكتروني لحساب اللعبة ثم اضغط التالي:");
            desc.setTextColor(Color.parseColor("#CBD5E1"));
            desc.setTextSize(15f);
            desc.setGravity(Gravity.CENTER);
            rootContainer.addView(desc);

            EditText emailInput = makeInput("البريد الإلكتروني",
                    InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
            rootContainer.addView(emailInput);

            statusBanner = new TextView(this);
            statusBanner.setVisibility(View.GONE);
            statusBanner.setPadding(16, 12, 16, 12);
            statusBanner.setGravity(Gravity.CENTER);
            rootContainer.addView(statusBanner);

            rootContainer.addView(makeButton("التالي ⬅️", "#2563EB", v -> {
                String mail = emailInput.getText().toString().trim();
                if (!mail.contains("@") || !mail.contains(".")) {
                    setStatus("أدخل بريداً إلكترونياً صالحاً.", true);
                    return;
                }
                pendingEmail = mail;
                showPasswordScreen();
            }));
        });
    }

    // ==================== الخطوة 2: شاشة كلمة السر ====================
    private void showPasswordScreen() {
        _MAIN.post(() -> {
            rootContainer.removeAllViews();

            rootContainer.addView(makeTitle("CPM1 • تسجيل الدخول (2/2)"));

            TextView mailLbl = new TextView(this);
            mailLbl.setText("البريد: " + pendingEmail);
            mailLbl.setTextColor(Color.parseColor("#93C5FD"));
            mailLbl.setTextSize(14f);
            mailLbl.setGravity(Gravity.CENTER);
            rootContainer.addView(mailLbl);

            EditText passInput = makeInput("كلمة السر",
                    InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            rootContainer.addView(passInput);

            statusBanner = new TextView(this);
            statusBanner.setVisibility(View.GONE);
            statusBanner.setPadding(16, 12, 16, 12);
            statusBanner.setGravity(Gravity.CENTER);
            rootContainer.addView(statusBanner);

            rootContainer.addView(makeButton("تسجيل الدخول ✅", "#16A34A", v -> {
                String pwd = passInput.getText().toString();
                if (pwd.isEmpty()) {
                    setStatus("أدخل كلمة السر أولاً.", true);
                    return;
                }
                setStatus("جارٍ تسجيل الدخول وجلب بيانات الحساب...", false);
                _WORKERS.submit(() -> {
                    Map<String, Object> res = meng.login(pendingEmail, pwd);
                    if (Boolean.TRUE.equals(res.get("ok"))) {
                        meng.store(
                                ACTIVE_USER_ID,
                                String.valueOf(res.get("token")),
                                pendingEmail,
                                pwd,
                                String.valueOf(res.getOrDefault("refresh", "")),
                                String.valueOf(res.getOrDefault("fuid", ""))
                        );
                        meng.pull(ACTIVE_USER_ID, true);
                        showFeaturesScreen();
                    } else {
                        setStatus("فشل تسجيل الدخول: " + res.get("err"), true);
                    }
                });
            }));

            rootContainer.addView(makeButton("رجوع لتعديل البريد", "#475569", v -> showEmailScreen()));
        });
    }

    // ==================== الخطوة 3: شاشة التفعيلات + خروج من الحساب ====================
    private void showFeaturesScreen() {
        _MAIN.post(() -> {
            rootContainer.removeAllViews();

            Map<String, Object> info = meng.info(ACTIVE_USER_ID);
            String mailStr = info != null ? String.valueOf(info.getOrDefault("mail", "")) : "";

            rootContainer.addView(makeTitle("تفعيلات الحساب"));

            TextView accView = new TextView(this);
            accView.setText("الحساب النشط: " + mailStr);
            accView.setTextColor(Color.parseColor("#CBD5E1"));
            accView.setTextSize(14f);
            accView.setGravity(Gravity.CENTER);
            accView.setPadding(0, 0, 0, 12);
            rootContainer.addView(accView);

            statusBanner = new TextView(this);
            statusBanner.setBackground(cardBg("#1E293B", "#334155"));
            statusBanner.setText("اختر التفعيل المطلوب:");
            statusBanner.setTextColor(Color.parseColor("#E2E8F0"));
            statusBanner.setTextSize(14f);
            statusBanner.setGravity(Gravity.CENTER);
            statusBanner.setPadding(20, 18, 20, 18);
            rootContainer.addView(statusBanner);

            rootContainer.addView(makeButton("💰 فلوس 50M", "#0284C7",
                    v -> runAction("إضافة 50,000,000 $", () -> meng.gm(ACTIVE_USER_ID, CM))));

            rootContainer.addView(makeButton("🪙 كوينز 500K", "#0284C7",
                    v -> runAction("إضافة 500,000 كوينز", () -> meng.gc(ACTIVE_USER_ID, CC))));

            rootContainer.addView(makeButton("💰 فلوس مخصص", "#0369A1",
                    v -> promptNumber("تعديل الفلوس", "أدخل المبلغ (الحد الأقصى " + mf(COM) + "):", COM,
                            val -> runAction("تعديل الفلوس إلى " + mf(val), () -> meng.gm(ACTIVE_USER_ID, val)))));

            rootContainer.addView(makeButton("🪙 كوينز مخصص", "#0369A1",
                    v -> promptNumber("تعديل الكوينز", "أدخل العدد (الحد الأقصى " + mf(COC) + "):", COC,
                            val -> runAction("تعديل الكوينز إلى " + mf(val), () -> meng.gc(ACTIVE_USER_ID, val)))));

            rootContainer.addView(makeButton("👑 رتبة ملك", "#7C3AED",
                    v -> runAction("تفعيل رتبة الملك", () -> meng.rank(ACTIVE_USER_ID))));

            rootContainer.addView(makeButton("🏆 جميع المستويات", "#1D4ED8",
                    v -> runAction("فتح جميع المستويات", () -> meng.allLevels(ACTIVE_USER_ID))));

            rootContainer.addView(makeButton("📉 خسارة المستويات", "#1D4ED8",
                    v -> runAction("تصفير المستويات", () -> meng.resetLevels(ACTIVE_USER_ID))));

            rootContainer.addView(makeButton("🏎️ فتح جميع المحركات", "#1E40AF",
                    v -> runAction("فتح جميع المحركات", () -> meng.w16(ACTIVE_USER_ID))));

            rootContainer.addView(makeButton("📯 فتح جميع الأبواق", "#1E40AF",
                    v -> runAction("فتح جميع الأبواق", () -> meng.horns(ACTIVE_USER_ID))));

            rootContainer.addView(makeButton("💨 فتح جميع الدخان", "#1E40AF",
                    v -> runAction("فتح جميع الدخان", () -> meng.smoke(ACTIVE_USER_ID))));

            rootContainer.addView(makeButton("🎭 جميع الحركات", "#1E40AF",
                    v -> runAction("فتح جميع الحركات", () -> meng.ue(ACTIVE_USER_ID))));

            rootContainer.addView(makeButton("⛽ وقود لا نهائي", "#0F766E",
                    v -> runAction("تفعيل الوقود اللانهائي", () -> meng.fuel(ACTIVE_USER_ID))));

            rootContainer.addView(makeButton("🛡️ إلغاء الضرر", "#0F766E",
                    v -> runAction("إلغاء الضرر", () -> meng.dmg(ACTIVE_USER_ID))));

            rootContainer.addView(makeButton("🛠 اصلاح الحساب", "#B45309",
                    v -> runAction("إصلاح الحساب", () -> meng.fix(ACTIVE_USER_ID))));

            rootContainer.addView(makeButton("✏️ تغيير الاسم", "#334155",
                    v -> promptText("تغيير الاسم", "أدخل الاسم الجديد:",
                            txt -> runAction("تغيير الاسم", () -> meng.sn(ACTIVE_USER_ID, txt)))));

            rootContainer.addView(makeButton("🎨 اسم قوس قزح", "#334155",
                    v -> runAction("تفعيل اسم قوس قزح", () -> meng.rainbowName(ACTIVE_USER_ID))));

            rootContainer.addView(makeButton("🆔 تغيير الآيدي", "#334155",
                    v -> promptText("تغيير الآيدي", "أدخل الآيدي الجديد (localID):",
                            txt -> runAction("تغيير الآيدي", () -> meng.sid(ACTIVE_USER_ID, txt)))));

            rootContainer.addView(makeButton("📧 تغيير الإيميل", "#334155",
                    v -> promptText("تغيير الإيميل", "أدخل البريد الإلكتروني الجديد:",
                            txt -> runAction("تغيير الإيميل", () -> meng.ce(ACTIVE_USER_ID, txt)))));

            rootContainer.addView(makeButton("🔐 تغيير كلمة السر", "#334155",
                    v -> promptText("تغيير كلمة السر", "أدخل كلمة السر الجديدة (6 أحرف فأكثر):",
                            txt -> {
                                if (txt.length() < 6) {
                                    setStatus("كلمة السر يجب أن تكون 6 أحرف أو أكثر.", true);
                                    return;
                                }
                                runAction("تغيير كلمة السر", () -> meng.cp(ACTIVE_USER_ID, txt));
                            })));

            rootContainer.addView(makeButton("🎫 إنشاء حساب جديد", "#059669",
                    v -> {
                        setStatus("جارٍ إنشاء حساب جديد...", false);
                        _WORKERS.submit(() -> {
                            Map<String, Object> r = _fgf();
                            if (Boolean.TRUE.equals(r.get("ok"))) {
                                Map<String, Object> acc = asStringObjectMap(r.get("account"));
                                setStatus("تم الإنشاء: " + acc.get("email") + " | " + acc.get("password"), false);
                            } else {
                                setStatus("فشل إنشاء الحساب: " + r.get("err"), true);
                            }
                        });
                    }));

            rootContainer.addView(makeButton("🚪 خروج من الحساب", "#DC2626", v -> {
                meng.lo(ACTIVE_USER_ID);
                toast("تم تسجيل الخروج من الحساب");
                showEmailScreen();
            }));
        });
    }

    @FunctionalInterface
    private interface ServiceOp {
        Map<String, Object> call();
    }

    @FunctionalInterface
    private interface TextCallback {
        void onSubmit(String value);
    }

    @FunctionalInterface
    private interface NumberCallback {
        void onSubmit(long value);
    }

    private void runAction(String title, ServiceOp op) {
        setStatus("جارٍ تنفيذ: " + title + "...", false);
        _WORKERS.submit(() -> {
            Map<String, Object> res = op.call();
            if (Boolean.TRUE.equals(res.get("ok"))) {
                String extra = "";
                if (res.containsKey("levels")) extra = " (" + res.get("levels") + ")";
                if (res.containsKey("fixed")) extra = " (المعدلة: " + res.get("fixed") + ")";
                setStatus("نجح: " + title + extra, false);
            } else {
                setStatus("فشل (" + title + "): " + res.get("err"), true);
            }
        });
    }

    private void promptText(String title, String hint, TextCallback cb) {
        EditText input = makeInput(hint, InputType.TYPE_CLASS_TEXT);
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(hint)
                .setView(input)
                .setPositiveButton("تأكيد", (d, w) -> {
                    String val = input.getText().toString().trim();
                    if (!val.isEmpty()) cb.onSubmit(val);
                    else setStatus("الحقل فارغ.", true);
                })
                .setNegativeButton("إلغاء", null)
                .show();
    }

    private void promptNumber(String title, String hint, long maxVal, NumberCallback cb) {
        EditText input = makeInput(hint, InputType.TYPE_CLASS_NUMBER);
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(hint)
                .setView(input)
                .setPositiveButton("تأكيد", (d, w) -> {
                    String digits = input.getText().toString().replaceAll("[^\\d]", "");
                    if (digits.isEmpty()) {
                        setStatus("أدخل رقماً صحيحاً.", true);
                        return;
                    }
                    long val = Math.min(Long.parseLong(digits), maxVal);
                    cb.onSubmit(val);
                })
                .setNegativeButton("إلغاء", null)
                .show();
    }

    // ==================== دوال التحويل الآمنة للمجموعات ====================
    @SuppressWarnings({"rawtypes", "unchecked"})
    private static List asMapList(Object raw) {
        if (!(raw instanceof List)) {
            return Collections.emptyList();
        }
        List src = (List) raw;
        List out = new ArrayList(src.size());
        for (Object item : src) {
            if (item instanceof Map) {
                out.add(item);
            }
        }
        return out;
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> asStringObjectMap(Object raw) {
        if (raw instanceof Map<?, ?>) {
            return (Map<String, Object>) raw;
        }
        return Collections.emptyMap();
    }

    // ==================== دوال التشفير وفك الضغط والتمثيل الثنائي ====================
    public static byte[] xk(Object f) {
        String s = f == null ? "" : String.valueOf(f);
        List<Character> c = new ArrayList<>();
        for (char ch : s.toCharArray()) c.add(ch);
        if (c.size() >= 9) {
            char tmp = c.get(1);
            c.set(1, c.get(8));
            c.set(8, tmp);
        }
        if (c.size() >= 3) {
            c.remove(2);
        }
        if (c.size() >= 5) {
            c.add(c.get(4));
        }
        if (c.isEmpty()) return new byte[]{'0'};
        StringBuilder sb = new StringBuilder(c.size());
        for (char ch : c) sb.append(ch);
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    public static byte[] xd(byte[] d, byte[] k) {
        if (d == null) return new byte[0];
        int kl = (k == null || k.length == 0) ? 1 : k.length;
        byte[] out = new byte[d.length];
        for (int i = 0; i < d.length; i++) {
            byte kb = (k == null || k.length == 0) ? 0 : k[i % kl];
            out[i] = (byte) (d[i] ^ kb);
        }
        return out;
    }

    public static byte[] hm(Object t) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            return md.digest(String.valueOf(t).getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public static byte[] hs(Object t) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            return Arrays.copyOf(md.digest(String.valueOf(t).getBytes(StandardCharsets.UTF_8)), 16);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public static List<byte[]> gk(String u, String p, String m) {
        List<byte[]> ks = new ArrayList<>();
        ks.add(hm("olzhas_carparking"));
        if (p != null && !p.isEmpty()) {
            ks.add(hm(p));
            ks.add(hs(p));
        }
        if (u != null && !u.isEmpty()) {
            ks.add(hm(u));
            ks.add(hs(u));
        }
        if (m != null && !m.isEmpty()) {
            ks.add(hm(m));
        }
        return ks;
    }

    public static byte[] inf(byte[] d) {
        if (d == null || d.length == 0) return null;
        try (GZIPInputStream gis = new GZIPInputStream(new ByteArrayInputStream(d));
             ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            byte[] buf = new byte[4096];
            int n;
            while ((n = gis.read(buf)) != -1) {
                baos.write(buf, 0, n);
            }
            return baos.toByteArray();
        } catch (Exception ignored) {
        }
        for (boolean nowrap : new boolean[]{false, true}) {
            Inflater inf = new Inflater(nowrap);
            try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                inf.setInput(d);
                byte[] buf = new byte[4096];
                while (!inf.finished()) {
                    int n = inf.inflate(buf);
                    if (n == 0 && (inf.needsInput() || inf.needsDictionary())) break;
                    baos.write(buf, 0, n);
                }
                if (baos.size() > 0) return baos.toByteArray();
            } catch (Exception ignored) {
            } finally {
                inf.end();
            }
        }
        return null;
    }

    public static byte[] compressPayload(byte[] raw) {
        Deflater def = new Deflater(1, false);
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            def.setInput(raw);
            def.finish();
            byte[] buf = new byte[4096];
            while (!def.finished()) {
                int n = def.deflate(buf);
                baos.write(buf, 0, n);
            }
            return baos.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            def.end();
        }
    }

    public static byte[] ad(byte[] d, byte[] k) {
        if (d == null || k == null) return null;
        try {
            byte[] key16 = Arrays.copyOf(k, 16);
            IvParameterSpec iv = new IvParameterSpec(new byte[16]);
            SecretKeySpec sk = new SecretKeySpec(key16, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, sk, iv);
            return cipher.doFinal(d);
        } catch (Exception ignored) {
            return null;
        }
    }

    // ==================== كاتب وقارئ البنية الثنائية W و R ====================
    public static class W {
        private final List<byte[]> p = new ArrayList<>();

        public void byteVal(int v) {
            p.add(new byte[]{(byte) (v & 0xFF)});
        }

        public void i32(long v) {
            p.add(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt((int) v).array());
        }

        public void f32(double v) {
            p.add(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat((float) v).array());
        }

        public void string(Object x) {
            if (x == null) {
                i32(-1);
                return;
            }
            String s = String.valueOf(x);
            if (s.isEmpty()) {
                i32(0);
                return;
            }
            byte[] e = s.getBytes(StandardCharsets.UTF_8);
            ByteBuffer bb = ByteBuffer.allocate(8 + e.length).order(ByteOrder.LITTLE_ENDIAN);
            bb.putInt(-(e.length) - 1);
            bb.putInt(s.length());
            bb.put(e);
            p.add(bb.array());
        }

        public <T> void array(List<T> l, java.util.function.Consumer<T> fn) {
            if (l == null) {
                i32(-1);
                return;
            }
            i32(l.size());
            for (T it : l) {
                fn.accept(it);
            }
        }

        public void equip(Map<String, Object> d) {
            if (d == null || d.isEmpty()) {
                byteVal(0);
                return;
            }
            byteVal(13);
            List<String> keys = List.of(
                    "hair", "face", "beard", "cap", "mask", "top",
                    "gloves", "bag", "pants", "shoes", "glasses", "SelectedEquipments"
            );
            for (String k : keys) {
                Object rawList = d.get(k);
                List<Integer> ints = new ArrayList<>();
                if (rawList instanceof List<?> rl) {
                    for (Object o : rl) {
                        if (o instanceof Number n) ints.add(n.intValue());
                        else if (o != null) {
                            try { ints.add(Integer.parseInt(o.toString())); } catch (Exception ignored) {}
                        }
                    }
                }
                array(ints, this::i32);
            }
            Object g = d.get("Gender");
            i32(g instanceof Number n ? n.intValue() : 0);
        }

        @SuppressWarnings("rawtypes")
        public void plates(Map<String, Object> d) {
            if (d == null || d.isEmpty()) {
                byteVal(0);
                return;
            }
            byteVal(1);
            List pl = asMapList(d.get("allPlates"));
            i32(pl.size());
            for (Object pObj : pl) {
                Map pMap = (Map) pObj;
                byteVal(4);
                i32(toInt(pMap.get("plateId")));
                i32(toInt(pMap.get("frontCarId")));
                i32(toInt(pMap.get("rearCarId")));
                List vs = asMapList(pMap.get("vinyls"));
                i32(vs.size());
                for (Object vObj : vs) {
                    Map vMap = (Map) vObj;
                    byteVal(4);
                    List vecs = asMapList(vMap.get("vectors"));
                    i32(vecs.size());
                    for (Object vecObj : vecs) {
                        Map vv = (Map) vecObj;
                        ByteBuffer bb = ByteBuffer.allocate(12).order(ByteOrder.LITTLE_ENDIAN);
                        bb.putFloat((float) toDouble(vv.get("x")));
                        bb.putFloat((float) toDouble(vv.get("y")));
                        bb.putFloat((float) toDouble(vv.get("z")));
                        this.p.add(bb.array());
                    }
                    List<String> strV = new ArrayList<>();
                    if (vMap.get("v") instanceof List<?> svl) {
                        for (Object o : svl) strV.add(o == null ? "" : String.valueOf(o));
                    }
                    array(strV, this::string);

                    List<Double> flList = new ArrayList<>();
                    if (vMap.get("floats") instanceof List<?> fll) {
                        for (Object o : fll) flList.add(toDouble(o));
                    }
                    array(flList, this::f32);

                    string(vMap.getOrDefault("text", ""));
                }
            }
        }

        public void carstat(Map<String, Object> d) {
            if (d == null || d.isEmpty()) {
                byteVal(0);
                return;
            }
            byteVal(2);
            List<String> ids = new ArrayList<>();
            if (d.get("carGeneratedIDs") instanceof List<?> l1) {
                for (Object o : l1) ids.add(o == null ? "" : String.valueOf(o));
            }
            array(ids, this::string);

            List<Integer> st = new ArrayList<>();
            if (d.get("carStatus") instanceof List<?> l2) {
                for (Object o : l2) st.add(toInt(o));
            }
            array(st, this::i32);
        }

        public byte[] build() {
            int total = 0;
            for (byte[] b : p) total += b.length;
            ByteBuffer out = ByteBuffer.allocate(total);
            for (byte[] b : p) out.put(b);
            return out.array();
        }
    }

    public static class R {
        private final byte[] b;
        private int p = 0;

        public R(byte[] d) {
            this.b = d == null ? new byte[0] : d;
        }

        public boolean ok(int n) {
            return n >= 0 && p + n <= b.length;
        }

        public int byteVal() {
            if (!ok(1)) return 0;
            return b[p++] & 0xFF;
        }

        public int i32() {
            if (!ok(4)) {
                p = b.length;
                return 0;
            }
            int v = ByteBuffer.wrap(b, p, 4).order(ByteOrder.LITTLE_ENDIAN).getInt();
            p += 4;
            return v;
        }

        public float f32() {
            if (!ok(4)) {
                p = b.length;
                return 0.0f;
            }
            float v = ByteBuffer.wrap(b, p, 4).order(ByteOrder.LITTLE_ENDIAN).getFloat();
            p += 4;
            return v;
        }

        public String string() {
            int m = i32();
            if (m == 0 || m == -1) return "";
            int ln = (m < -1) ? (-m) - 1 : m;
            if (m < -1) i32();
            ln = Math.max(0, Math.min(ln, 1_000_000));
            if (!ok(ln)) return "";
            String x = new String(b, p, ln, StandardCharsets.UTF_8);
            p += ln;
            return x.replace("\0", "").trim();
        }

        public <T> List<T> array(java.util.function.Supplier<T> fn) {
            int n = i32();
            if (n <= 0 || n > 1_000_000) return new ArrayList<>();
            List<T> out = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if (p >= b.length) break;
                T v = fn.get();
                if (v != null) out.add(v);
            }
            return out;
        }

        public Map<Integer, Integer> map() {
            int n = i32();
            if (n <= 0 || n > 1_000_000) return new LinkedHashMap<>();
            Map<Integer, Integer> out = new LinkedHashMap<>();
            for (int i = 0; i < n; i++) {
                if (p >= b.length) break;
                out.put(i32(), i32());
            }
            return out;
        }

        public Map<String, Object> equip() {
            if (byteVal() == 0) return null;
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("hair", array(this::i32));
            m.put("face", array(this::i32));
            m.put("beard", array(this::i32));
            m.put("cap", array(this::i32));
            m.put("mask", array(this::i32));
            m.put("top", array(this::i32));
            m.put("gloves", array(this::i32));
            m.put("bag", array(this::i32));
            m.put("pants", array(this::i32));
            m.put("shoes", array(this::i32));
            m.put("glasses", array(this::i32));
            m.put("SelectedEquipments", array(this::i32));
            m.put("Gender", i32());
            return m;
        }
    }

    public static Map<String, Object> rp(byte[] raw) {
        R r = new R(raw);
        if (r.byteVal() == 0) return null;
        Map<String, Object> p = new LinkedHashMap<>();
        p.put("Name", r.string());
        p.put("money", r.i32());
        p.put("coin", r.i32());
        p.put("localID", r.string());
        p.put("boughtFsos", r.array(r::i32));

        p.put("FriendsID", r.array(() -> {
            r.byteVal();
            Map<String, Object> fr = new LinkedHashMap<>();
            fr.put("id", r.string());
            fr.put("Name", r.string());
            fr.put("accountID", r.string());
            return fr;
        }));
        p.put("LevelsDoneTime", r.array(r::f32));
        p.put("floats", r.array(r::f32));
        p.put("integers", r.array(r::i32));
        p.put("fcar", r.array(r::i32));
        p.put("favouriteWheels", r.array(r::i32));
        p.put("favouriteVinyls", r.array(r::i32));
        p.put("favouriteEmojis", r.array(r::i32));
        p.put("personEquipmentsMale", r.equip());
        p.put("personEquipmentsFemale", r.equip());

        if (r.byteVal() == 0) {
            p.put("platesData", null);
        } else {
            List> allPlates = r.array(() -> {
                r.byteVal();
                Map<String, Object> pl = new LinkedHashMap<>();
                pl.put("plateId", r.i32());
                pl.put("frontCarId", r.i32());
                pl.put("rearCarId", r.i32());
                pl.put("vinyls", r.array(() -> {
                    r.byteVal();
                    Map<String, Object> vl = new LinkedHashMap<>();
                    vl.put("vectors", r.array(() -> {
                        Map<String, Object> vc = new LinkedHashMap<>();
                        vc.put("x", r.f32());
                        vc.put("y", r.f32());
                        vc.put("z", r.f32());
                        return vc;
                    }));
                    vl.put("v", r.array(r::string));
                    vl.put("floats", r.array(r::f32));
                    vl.put("text", r.string());
                    return vl;
                }));
                return pl;
            });
            Map<String, Object> pd = new LinkedHashMap<>();
            pd.put("allPlates", allPlates);
            p.put("platesData", pd);
        }

        if (r.byteVal() == 0) {
            p.put("carIDnStatus", null);
        } else {
            Map<String, Object> cs = new LinkedHashMap<>();
            cs.put("carGeneratedIDs", r.array(r::string));
            cs.put("carStatus", r.array(r::i32));
            p.put("carIDnStatus", cs);
        }

        p.put("allData", r.string());
        p.put("flags", r.map());
        p.put("animations", r.array(r::i32));
        p.put("emojiPacks", r.array(r::i32));
        p.put("wheels", r.array(r::i32));
        p.put("boughtPoliceLights", r.array(r::i32));
        p.put("boughtPoliceSirens", r.array(r::i32));
        return p;
    }

    public static Map<String, Object> da(byte[] raw) {
        List<byte[]> ls = new ArrayList<>();
        ls.add(raw);
        byte[] l1 = inf(raw);
        if (l1 != null) {
            ls.add(l1);
            byte[] l2 = inf(l1);
            if (l2 != null) ls.add(l2);
        }
        for (byte[] buf : ls) {
            if (buf == null || buf.length == 0) continue;
            int first = buf[0] & 0xFF;
            if (first == 17 || first == 23 || first == 24) {
                try {
                    Map<String, Object> res = rp(buf);
                    if (res != null && res.get("Name") != null) return res;
                } catch (Exception ignored) {
                }
            }
            try {
                byte[] cl = (buf.length >= 3 && (buf[0] & 0xFF) == 0xEF && (buf[1] & 0xFF) == 0xBB)
                        ? Arrays.copyOfRange(buf, 3, buf.length) : buf;
                if (cl.length > 0 && cl[0] == '{') {
                    JSONObject obj = new JSONObject(new String(cl, StandardCharsets.UTF_8));
                    return jsonToMap(obj);
                }
            } catch (Exception ignored) {
            }
        }
        return null;
    }

    public static Map<String, Object> un(String b64, String fuid, String pwd, String mail) {
        byte[] raw;
        try {
            raw = Base64.getDecoder().decode(b64.trim());
        } catch (Exception e) {
            return Map.of("ok", false, "err", "b64");
        }
        if (raw.length < 10) {
            return Map.of("ok", false, "err", "short");
        }
        Map<String, Object> d = da(raw);
        if (d != null) {
            return Map.of("ok", true, "data", d);
        }
        if (fuid != null && !fuid.isEmpty()) {
            try {
                byte[] x = inf(xd(raw, xk(fuid)));
                if (x != null) {
                    Map<String, Object> r = da(x);
                    if (r != null) return Map.of("ok", true, "data", r);
                }
            } catch (Exception ignored) {
            }
        }
        for (byte[] k : gk(fuid == null ? "" : fuid, pwd, mail)) {
            byte[] pt = ad(raw, k);
            if (pt == null) continue;
            Map<String, Object> r = da(pt);
            if (r != null) return Map.of("ok", true, "data", r);
        }
        return Map.of("ok", false, "err", "no_decrypt");
    }

    public static boolean ch(Object a, Object b) {
        if (a == null && b == null) return false;
        if (a == null || b == null) return true;
        if (!a.getClass().equals(b.getClass())) {
            if (a instanceof Number && b instanceof Number) {
                return Double.compare(((Number) a).doubleValue(), ((Number) b).doubleValue()) != 0;
            }
            return true;
        }
        if (a instanceof Map || a instanceof List) {
            return !Objects.equals(new JSONObject(Map.of("v", a)).toString(), new JSONObject(Map.of("v", b)).toString());
        }
        return !Objects.equals(a, b);
    }

    @SuppressWarnings("rawtypes")
    public static byte[] pf(int fid, Object val) {
        W w = new W();
        if (fid == 1 || fid == 3 || fid == 5) {
            w.string(val);
            return w.build();
        }
        if (fid == 2 || fid == 4) {
            w.i32(toInt(val));
            return w.build();
        }
        if (fid == 9) {
            List fr = asMapList(val);
            w.i32(fr.size());
            for (Object fObj : fr) {
                Map fm = (fObj instanceof Map) ? (Map) fObj : Collections.emptyMap();
                w.byteVal(3);
                w.string(fm.getOrDefault("id", ""));
                w.string(fm.getOrDefault("Name", ""));
                w.string(fm.getOrDefault("accountID", ""));
            }
            return w.build();
        }
        if (IL.contains(fid)) {
            List<Integer> arr = new ArrayList<>();
            if (val instanceof List<?> l) for (Object o : l) arr.add(toInt(o));
            w.array(arr, w::i32);
            return w.build();
        }
        if (FLL.contains(fid)) {
            List<Double> arr = new ArrayList<>();
            if (val instanceof List<?> l) for (Object o : l) arr.add(toDouble(o));
            w.array(arr, w::f32);
            return w.build();
        }
        if (fid == 41 || fid == 42) {
            w.equip(val instanceof Map<?, ?> ? asStringObjectMap(val) : null);
            return w.build();
        }
        if (fid == 43) {
            w.plates(val instanceof Map<?, ?> ? asStringObjectMap(val) : null);
            return w.build();
        }
        if (fid == 44) {
            w.carstat(val instanceof Map<?, ?> ? asStringObjectMap(val) : null);
            return w.build();
        }
        if (fid == 45) {
            Map<?, ?> fl = (val instanceof Map<?, ?> m) ? m : Map.of();
            w.i32(fl.size());
            for (Map.Entry<?, ?> e : fl.entrySet()) {
                w.i32(toInt(e.getKey()));
                w.i32(toInt(e.getValue()));
            }
            return w.build();
        }
        return null;
    }

    private record PickedField(int fid, byte[] blob) {}

    public static String bf(Map<String, Object> rec, String fuid, Map<String, Object> base, Set<String> force) {
        Set<String> forceSet = force == null ? Set.of() : force;
        List<PickedField> picked = new ArrayList<>();
        for (FieldSpec fs : FLDS) {
            Object v = rec.get(fs.key());
            if (v == null) continue;
            boolean ok;
            if ("allData".equals(fs.key())) {
                ok = (v instanceof String s) && !s.isEmpty();
            } else if (forceSet.contains(fs.key())) {
                ok = true;
            } else if (base != null) {
                ok = ch(v, base.get(fs.key()));
            } else {
                ok = true;
            }
            if (!ok) continue;
            byte[] blob = pf(fs.fid(), v);
            if (blob != null) {
                picked.add(new PickedField(fs.fid(), blob));
            }
        }
        ByteArrayOutputStream body = new ByteArrayOutputStream();
        try {
            body.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(picked.size()).array());
            for (PickedField pfItem : picked) {
                ByteBuffer hdr = ByteBuffer.allocate(6).order(ByteOrder.LITTLE_ENDIAN);
                hdr.putShort((short) pfItem.fid());
                hdr.putInt(pfItem.blob().length);
                body.write(hdr.array());
                body.write(pfItem.blob());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        byte[] packed = body.toByteArray();
        byte[] comp = compressPayload(packed);
        return Base64.getEncoder().encodeToString(xd(comp, xk(fuid)));
    }

    // ==================== أدوات مساعدة ====================
    private static int toInt(Object o) {
        if (o == null) return 0;
        if (o instanceof Number n) return n.intValue();
        try {
            return (int) Double.parseDouble(String.valueOf(o).trim());
        } catch (Exception e) {
            return 0;
        }
    }

    private static long toLong(Object o) {
        if (o == null) return 0L;
        if (o instanceof Number n) return n.longValue();
        try {
            return (long) Double.parseDouble(String.valueOf(o).trim());
        } catch (Exception e) {
            return 0L;
        }
    }

    private static double toDouble(Object o) {
        if (o == null) return 0.0;
        if (o instanceof Number n) return n.doubleValue();
        try {
            return Double.parseDouble(String.valueOf(o).trim());
        } catch (Exception e) {
            return 0.0;
        }
    }

    public static String mf(Object n) {
        try {
            long val = Long.parseLong(String.valueOf(n).trim());
            return NumberFormat.getNumberInstance(Locale.US).format(val);
        } catch (Exception e) {
            return String.valueOf(n);
        }
    }

    public static Map<String, Object> jsonToMap(JSONObject obj) {
        Map<String, Object> map = new LinkedHashMap<>();
        if (obj == null) return map;
        for (String key : obj.keySet()) {
            Object val = obj.opt(key);
            if (val == JSONObject.NULL) map.put(key, null);
            else if (val instanceof JSONObject jo) map.put(key, jsonToMap(jo));
            else if (val instanceof JSONArray ja) map.put(key, jsonToList(ja));
            else map.put(key, val);
        }
        return map;
    }

    public static List<Object> jsonToList(JSONArray arr) {
        List<Object> list = new ArrayList<>();
        if (arr == null) return list;
        for (int i = 0; i < arr.length(); i++) {
            Object val = arr.opt(i);
            if (val == JSONObject.NULL) list.add(null);
            else if (val instanceof JSONObject jo) list.add(jsonToMap(jo));
            else if (val instanceof JSONArray ja) list.add(jsonToList(ja));
            else list.add(val);
        }
        return list;
    }

    public static Map<String, Object> deepCopyMap(Map<String, Object> src) {
        if (src == null) return new LinkedHashMap<>();
        return jsonToMap(new JSONObject(src));
    }

    // ==================== محرك الخدمات والاتصالات ME ====================
    public static class ME {
        private final ConcurrentHashMap<String, Map<String, Object>> mem = new ConcurrentHashMap<>();
        private final ConcurrentHashMap<String, Map<String, Object>> infoData = new ConcurrentHashMap<>();

        public String ck(long uid, String mail) {
            if (mail != null && !mail.isEmpty()) return uid + "::" + mail;
            Map<String, Object> a = info(uid);
            if (a != null && a.get("mail") != null && !String.valueOf(a.get("mail")).isEmpty()) {
                return uid + "::" + a.get("mail");
            }
            return String.valueOf(uid);
        }

        public void store(long uid, String tok, String mail, String pwd, String ref, String fuid) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("token", tok);
            m.put("mail", mail);
            m.put("pwd", pwd);
            m.put("refresh", ref);
            m.put("fuid", fuid);
            infoData.put(String.valueOf(uid), m);
        }

        public Map<String, Object> info(long uid) {
            return infoData.get(String.valueOf(uid));
        }

        public Map<String, Object> gp(long uid, String mail) {
            return mem.getOrDefault(ck(uid, mail), new LinkedHashMap<>());
        }

        public void pp(long uid, Map<String, Object> data, String mail) {
            mem.put(ck(uid, mail), data);
        }

        public boolean lo(long uid) {
            String prefix = String.valueOf(uid);
            mem.keySet().removeIf(k -> k.startsWith(prefix));
            infoData.remove(prefix);
            return true;
        }

        public JSONObject post(String url, Object bodyObj, Map<String, String> hdr, int tmoSec) {
            HttpURLConnection conn = null;
            try {
                _HTTP_SEMAPHORE.acquire();
                try {
                    String jsonStr;
                    if (bodyObj instanceof JSONObject jo) jsonStr = jo.toString();
                    else if (bodyObj instanceof Map<?, ?> mp) jsonStr = new JSONObject(mp).toString();
                    else jsonStr = String.valueOf(bodyObj);

                    int timeoutMs = Math.max(5, tmoSec) * 1000;
                    conn = (HttpURLConnection) new URL(url).openConnection();
                    conn.setConnectTimeout(timeoutMs);
                    conn.setReadTimeout(timeoutMs);
                    conn.setRequestMethod("POST");
                    conn.setDoOutput(true);

                    Map<String, String> headers = hdr != null ? hdr : Map.of("Content-Type", "application/json");
                    for (Map.Entry<String, String> e : headers.entrySet()) {
                        if (!"host".equalsIgnoreCase(e.getKey())) {
                            conn.setRequestProperty(e.getKey(), e.getValue());
                        }
                    }

                    try (OutputStream os = conn.getOutputStream()) {
                        os.write(jsonStr.getBytes(StandardCharsets.UTF_8));
                    }

                    int code = conn.getResponseCode();
                    InputStream is = code >= 400 ? conn.getErrorStream() : conn.getInputStream();
                    if (is == null) return null;

                    ByteArrayOutputStream rawOut = new ByteArrayOutputStream();
                    byte[] buf = new byte[4096];
                    int n;
                    while ((n = is.read(buf)) != -1) {
                        rawOut.write(buf, 0, n);
                    }
                    is.close();

                    byte[] raw = rawOut.toByteArray();
                    byte[] dec = inf(raw);
                    String txt = new String(dec != null ? dec : raw, StandardCharsets.UTF_8);
                    try {
                        return new JSONObject(txt);
                    } catch (JSONException je) {
                        return new JSONObject().put("raw", txt);
                    }
                } finally {
                    _HTTP_SEMAPHORE.release();
                }
            } catch (Exception e) {
                return null;
            } finally {
                if (conn != null) conn.disconnect();
            }
        }

        public Map<String, Object> login(String mail, String pwd) {
            Map<String, String> hdr = Map.of(
                    "Content-Type", "application/json",
                    "User-Agent", "UnityPlayer/2022.3.62f2"
            );
            JSONObject body = new JSONObject();
            try {
                body.put("email", mail)
                        .put("password", pwd)
                        .put("returnSecureToken", true)
                        .put("clientType", "CLIENT_TYPE_ANDROID");
            } catch (JSONException e) {
                return Map.of("ok", false, "err", "json");
            }
            JSONObject res = post(ULG, body, hdr, 30);
            if (res == null) return Map.of("ok", false, "err", "net");
            if (res.has("idToken")) {
                Map<String, Object> okRes = new LinkedHashMap<>();
                okRes.put("ok", true);
                okRes.put("token", res.optString("idToken", ""));
                okRes.put("refresh", res.optString("refreshToken", ""));
                okRes.put("fuid", res.optString("localId", ""));
                return okRes;
            }
            String msg = res.optJSONObject("error") != null
                    ? res.optJSONObject("error").optString("message", "").toUpperCase(Locale.ROOT)
                    : "";
            for (String k : List.of("EMAIL_NOT_FOUND", "INVALID_PASSWORD", "INVALID_LOGIN_CREDENTIALS",
                    "TOO_MANY_ATTEMPTS", "USER_DISABLED", "INVALID_EMAIL")) {
                if (msg.contains(k)) return Map.of("ok", false, "err", k);
            }
            return Map.of("ok", false, "err", msg.substring(0, Math.min(80, msg.length())));
        }

        public Map<String, Object> ce(long uid, String ne) {
            Map<String, Object> i = info(uid);
            if (i == null) return Map.of("ok", false, "err", "no_login");
            String tok = String.valueOf(i.get("token"));
            JSONObject body = new JSONObject();
            try {
                body.put("idToken", tok).put("email", ne).put("returnSecureToken", true);
            } catch (JSONException ignored) {}
            JSONObject r = post(UC, body, null, 30);
            if (r != null && (r.has("idToken") || r.has("email"))) {
                i.put("mail", ne);
                if (r.has("idToken")) i.put("token", r.optString("idToken", tok));
                return Map.of("ok", true);
            }
            String err = (r != null && r.optJSONObject("error") != null)
                    ? r.optJSONObject("error").optString("message", "") : "net";
            return Map.of("ok", false, "err", err.substring(0, Math.min(100, err.length())));
        }

        public Map<String, Object> cp(long uid, String np) {
            Map<String, Object> i = info(uid);
            if (i == null) return Map.of("ok", false, "err", "no_login");
            String tok = String.valueOf(i.get("token"));
            JSONObject body = new JSONObject();
            try {
                body.put("idToken", tok).put("password", np).put("returnSecureToken", true);
            } catch (JSONException ignored) {}
            JSONObject r = post(UC, body, null, 30);
            if (r != null && r.has("idToken")) {
                i.put("pwd", np);
                i.put("token", r.optString("idToken", tok));
                return Map.of("ok", true);
            }
            String err = (r != null && r.optJSONObject("error") != null)
                    ? r.optJSONObject("error").optString("message", "") : "net";
            return Map.of("ok", false, "err", err.substring(0, Math.min(100, err.length())));
        }

        public Object[] token(long uid) {
            Map<String, Object> i = info(uid);
            if (i != null && i.get("token") != null && !String.valueOf(i.get("token")).isEmpty()) {
                return new Object[]{true, "ok", String.valueOf(i.get("token"))};
            }
            return new Object[]{false, "no_token", ""};
        }

        public boolean pull(long uid, boolean hard) {
            Map<String, Object> i = info(uid);
            if (i == null) return false;
            String k = ck(uid, null);
            if (!hard && mem.containsKey(k)) return true;
            Object[] tk = token(uid);
            if (!Boolean.TRUE.equals(tk[0])) return false;
            String tok = String.valueOf(tk[2]);
            Map<String, String> h = new LinkedHashMap<>(HDR);
            h.put("Authorization", "Bearer " + tok);
            JSONObject body = new JSONObject();
            try { body.put("data", JSONObject.NULL); } catch (JSONException ignored) {}
            JSONObject r = post(UL, body, h, 30);
            if (r == null || r.isNull("result")) return false;
            String b64 = r.optString("result", "");
            Map<String, Object> d = un(
                    b64,
                    String.valueOf(i.getOrDefault("fuid", "")),
                    String.valueOf(i.getOrDefault("pwd", "")),
                    String.valueOf(i.getOrDefault("mail", ""))
            );
            if (Boolean.TRUE.equals(d.get("ok")) && d.get("data") instanceof Map<?, ?>) {
                pp(uid, asStringObjectMap(d.get("data")), String.valueOf(i.getOrDefault("mail", "")));
                return true;
            }
            return false;
        }

        public boolean isok(Object v) {
            if (v == null || v == JSONObject.NULL || Boolean.FALSE.equals(v)) return false;
            if (Boolean.TRUE.equals(v) || (v instanceof Number n && n.intValue() == 1)) return true;
            if (v instanceof String s) {
                String x = s.trim();
                if ("1".equals(x)) return true;
                if ("0".equals(x)) return false;
                try {
                    return isok(new JSONObject(x));
                } catch (Exception ignored) {
                    return false;
                }
            }
            if (v instanceof JSONObject jo) {
                for (String k : List.of("result", "ok", "success")) {
                    if (jo.has(k)) return isok(jo.opt(k));
                }
            }
            if (v instanceof Map<?, ?> m) {
                for (String k : List.of("result", "ok", "success")) {
                    if (m.containsKey(k)) return isok(m.get(k));
                }
            }
            return false;
        }

        public Object[] push(String tok, Map<String, Object> rec, String fuid, Map<String, Object> base, Set<String> force) {
            if (fuid == null || fuid.isEmpty()) return new Object[]{false, "no_fuid"};
            try {
                String fr = bf(rec, fuid, base, force);
                JSONObject inner = new JSONObject()
                        .put("data", fr)
                        .put("deviceId", fuid.substring(0, Math.min(8, fuid.length())));
                JSONObject payload = new JSONObject().put("data", inner);
                Map<String, String> h = new LinkedHashMap<>(HDR);
                h.put("Authorization", "Bearer " + tok);
                JSONObject r = post(US, payload, h, 30);
                if (r != null && isok(r)) return new Object[]{true, "ok"};
                return new Object[]{false, "save_fail"};
            } catch (Exception e) {
                return new Object[]{false, e.getMessage()};
            }
        }

        public Map<String, Object> commit(long uid, Map<String, Object> data, Set<String> force) {
            Object[] tk = token(uid);
            if (!Boolean.TRUE.equals(tk[0])) return Map.of("ok", false, "err", tk[1]);
            String tok = String.valueOf(tk[2]);
            Map<String, Object> i = info(uid);
            String fuid = i != null ? String.valueOf(i.getOrDefault("fuid", "")) : "";
            String mail = i != null ? String.valueOf(i.getOrDefault("mail", "")) : "";
            Map<String, Object> base = gp(uid, mail);
            if (base.isEmpty()) base = null;
            Object[] res = push(tok, data, fuid, base, force);
            if (Boolean.TRUE.equals(res[0])) {
                pp(uid, data, mail);
                return Map.of("ok", true);
            }
            return Map.of("ok", false, "err", res[1]);
        }

        public long cap(String kind) {
            return "money".equals(kind) ? COM : COC;
        }

        public Map<String, Object> patch(long uid, Map<String, Object> ch, Set<String> force) {
            pull(uid, false);
            Map<String, Object> i = info(uid);
            String mail = i != null ? String.valueOf(i.getOrDefault("mail", "")) : null;
            Map<String, Object> data = deepCopyMap(gp(uid, mail));
            if (data.isEmpty() || data.get("Name") == null) return Map.of("ok", false, "err", "no_data");
            for (Map.Entry<String, Object> e : ch.entrySet()) {
                String k = e.getKey();
                Object v = e.getValue();
                if ("money".equals(k)) v = Math.min(toLong(v), cap("money"));
                if ("coin".equals(k)) v = Math.min(toLong(v), cap("coin"));
                data.put(k, v);
            }
            Set<String> f = force != null ? force : ch.keySet();
            return commit(uid, data, f);
        }

        public Map<String, Object> flts(long uid, List<double[]> pairs) {
            pull(uid, false);
            Map<String, Object> i = info(uid);
            String mail = i != null ? String.valueOf(i.getOrDefault("mail", "")) : null;
            Map<String, Object> data = deepCopyMap(gp(uid, mail));
            if (data.isEmpty() || data.get("Name") == null) return Map.of("ok", false, "err", "no_data");
            List<Double> fl = new ArrayList<>();
            if (data.get("floats") instanceof List<?> l) {
                for (Object o : l) fl.add(toDouble(o));
            }
            int top = 0;
            for (double[] pr : pairs) top = Math.max(top, (int) pr[0]);
            while (fl.size() <= top) fl.add(0.0);
            for (double[] pr : pairs) fl.set((int) pr[0], pr[1]);
            data.put("floats", fl);
            return commit(uid, data, null);
        }

        public Map<String, Object> gm(long uid, long amt) {
            return patch(uid, Map.of("money", Math.min(amt, cap("money"))), null);
        }

        public Map<String, Object> gc(long uid, long amt) {
            return patch(uid, Map.of("coin", Math.min(amt, cap("coin"))), null);
        }

        public Map<String, Object> sid(long uid, String pid) {
            return patch(uid, Map.of("localID", pid.toUpperCase(Locale.ROOT)), Set.of("localID"));
        }

        public Map<String, Object> sn(long uid, String n) {
            pull(uid, true);
            Map<String, Object> i = info(uid);
            String mail = i != null ? String.valueOf(i.getOrDefault("mail", "")) : null;
            Map<String, Object> data = deepCopyMap(gp(uid, mail));
            if (data.isEmpty() || data.get("Name") == null) return Map.of("ok", false, "err", "no_data");
            data.put("Name", n);
            return commit(uid, data, Set.of("Name"));
        }

        public Map<String, Object> rainbowName(long uid) {
            pull(uid, true);
            Map<String, Object> i = info(uid);
            String mail = i != null ? String.valueOf(i.getOrDefault("mail", "")) : null;
            Map<String, Object> data = deepCopyMap(gp(uid, mail));
            if (data.isEmpty() || data.get("Name") == null) return Map.of("ok", false, "err", "no_data");
            String plain = Pattern.compile("</?color(?:=[^>]*)?>", Pattern.CASE_INSENSITIVE)
                    .matcher(String.valueOf(data.get("Name"))).replaceAll("");
            if (plain.isEmpty()) return Map.of("ok", false, "err", "empty_name");
            String[] palette = {"#FF0000", "#FF7F00", "#FFFF00", "#00FF00", "#00BFFF", "#0000FF", "#8B00FF"};
            StringBuilder sb = new StringBuilder();
            for (int n = 0; n < plain.length(); n++) {
                sb.append("<color=").append(palette[n % palette.length]).append(">")
                        .append(plain.charAt(n)).append("</color>");
            }
            data.put("Name", sb.toString());
            return commit(uid, data, Set.of("Name"));
        }

        public Map<String, Object> ue(long uid) {
            pull(uid, true);
            Map<String, Object> i = info(uid);
            String mail = i != null ? String.valueOf(i.getOrDefault("mail", "")) : null;
            Map<String, Object> data = deepCopyMap(gp(uid, mail));
            if (data.isEmpty() || data.get("Name") == null) return Map.of("ok", false, "err", "no_data");
            List<Integer> rng = new ArrayList<>();
            for (int k = 1; k <= 50; k++) rng.add(k);
            data.put("emojiPacks", rng);
            data.put("animations", new ArrayList<>(rng));
            return commit(uid, data, Set.of("emojiPacks", "animations"));
        }

        public Map<String, Object> w16(long uid) {
            return flts(uid, List.of(new double[]{32, 1.0}));
        }

        public Map<String, Object> setLevels(long uid, boolean completed) {
            pull(uid, true);
            Map<String, Object> i = info(uid);
            String mail = i != null ? String.valueOf(i.getOrDefault("mail", "")) : null;
            Map<String, Object> data = deepCopyMap(gp(uid, mail));
            if (data.isEmpty() || data.get("Name") == null) return Map.of("ok", false, "err", "no_data");
            int curSize = (data.get("LevelsDoneTime") instanceof List<?> l) ? l.size() : 0;
            int count = Math.max(81, curSize);
            List<Double> lvls = new ArrayList<>(count);
            double val = completed ? 1.0 : 0.0;
            for (int idx = 0; idx < count; idx++) lvls.add(val);
            data.put("LevelsDoneTime", lvls);
            Map<String, Object> res = commit(uid, data, Set.of("LevelsDoneTime"));
            if (Boolean.TRUE.equals(res.get("ok"))) {
                return Map.of("ok", true, "levels", count);
            }
            return Map.of("ok", false, "err", res.getOrDefault("err", "save_fail"));
        }

        public Map<String, Object> allLevels(long uid) {
            return setLevels(uid, true);
        }

        public Map<String, Object> resetLevels(long uid) {
            return setLevels(uid, false);
        }

        public Map<String, Object> horns(long uid) {
            return flts(uid, List.of(
                    new double[]{27, 1.0}, new double[]{28, 1.0}, new double[]{29, 1.0},
                    new double[]{30, 1.0}, new double[]{31, 1.0}
            ));
        }

        public Map<String, Object> fuel(long uid) {
            return flts(uid, List.of(new double[]{3, 1.0}));
        }

        public Map<String, Object> dmg(long uid) {
            return flts(uid, List.of(new double[]{34, 1.0}));
        }

        public Map<String, Object> smoke(long uid) {
            return flts(uid, List.of(new double[]{33, 1.0}));
        }

        public Map<String, Object> rank(long uid) {
            pull(uid, true);
            Object[] tk = token(uid);
            if (!Boolean.TRUE.equals(tk[0])) return Map.of("ok", false, "err", "token:" + tk[1]);
            String tok = String.valueOf(tk[2]);
            try {
                JSONObject rd = new JSONObject()
                        .put("time", 1e22).put("cars", 1e16).put("car_fix", 1e13)
                        .put("car_collided", 1e12).put("car_exchange", 1e13).put("car_trade", 1e13)
                        .put("car_wash", 1e13).put("slicer_cut", 1e13).put("drift_max", 1e14)
                        .put("drift", 1e14).put("cargo", 1e5).put("delivery", 1e5)
                        .put("race_win", 3e20).put("taxi", 1e10).put("levels", 10000990000L)
                        .put("gifts", 1e9).put("fuel", 1e10).put("offroad", 1e10)
                        .put("speed_banner", 1e9).put("reactions", 1e17).put("run", 1e9)
                        .put("real_estate", 1e9).put("t_distance", 1e10).put("treasure", 1e10)
                        .put("block_post", 1e10).put("push_ups", 1e12).put("burnt_tire", 1e10)
                        .put("passanger_distance", 1e8);
                JSONObject body = new JSONObject().put("data", new JSONObject().put("RatingData", rd).toString());
                Map<String, String> h = new LinkedHashMap<>(HDR);
                h.put("Authorization", "Bearer " + tok);
                JSONObject result = post(RANK_URL, body, h, 30);
                if (result == null) return Map.of("ok", false, "err", "rank_api_no_response");
                Object val = result.opt("result");
                if (isok(val)) return Map.of("ok", true, "message", "OK");
                String err = String.valueOf(val != null ? val : result.opt("error"));
                return Map.of("ok", false, "err", err.substring(0, Math.min(120, err.length())));
            } catch (JSONException e) {
                return Map.of("ok", false, "err", "json");
            }
        }

        public Map<String, Object> fix(long uid) {
            pull(uid, false);
            Map<String, Object> i = info(uid);
            String mail = i != null ? String.valueOf(i.getOrDefault("mail", "")) : null;
            Map<String, Object> data = deepCopyMap(gp(uid, mail));
            if (data.isEmpty() || data.get("Name") == null) return Map.of("ok", false, "err", "no_data");
            List<Double> fl = new ArrayList<>();
            if (data.get("floats") instanceof List<?> l) {
                for (int idx = 0; idx < Math.min(54, l.size()); idx++) fl.add(toDouble(l.get(idx)));
            }
            while (fl.size() < 54) fl.add(0.0);
            int bugs = 0;
            List<Double> fixed = new ArrayList<>(54);
            for (double v : fl) {
                if (Double.compare(v, 1.0) == 0) {
                    fixed.add(1.0);
                } else if (v > 1.0) {
                    fixed.add(0.0);
                    bugs++;
                } else {
                    fixed.add(v);
                }
            }
            data.put("floats", fixed);
            Map<String, Object> r = commit(uid, data, null);
            return Boolean.TRUE.equals(r.get("ok"))
                    ? Map.of("ok", true, "fixed", bugs)
                    : Map.of("ok", false, "err", "fix_fail");
        }
    }

    // ==================== إنشاء الحسابات ====================
    public static String[] _fbf(String fuid, long money, long coin) {
        String name = "MX_RAJO";
        String li = (fuid != null && !fuid.isEmpty())
                ? fuid.substring(0, Math.min(8, fuid.length())).toUpperCase(Locale.ROOT)
                : "PLAYER";
        Map<String, Object> rec = new LinkedHashMap<>();
        rec.put("localID", li);
        rec.put("money", money);
        rec.put("Name", name);
        rec.put("coin", coin);
        Set<String> allKeys = new HashSet<>();
        for (FieldSpec fs : FLDS) allKeys.add(fs.key());
        return new String[]{bf(rec, fuid, null, allKeys), name};
    }

    public static Map<String, Object> _fgf() {
        int rn = 10_000_000 + _RAND.nextInt(90_000_000);
        String email = "RAJO" + rn + "@gmail.com";
        String pwd = "123456";
        JSONObject suBody = new JSONObject();
        try {
            suBody.put("email", email).put("password", pwd).put("returnSecureToken", true);
        } catch (JSONException ignored) {}
        JSONObject su = meng.post(USU, suBody, null, 15);
        if (su == null || !su.has("idToken")) {
            pwd = "RAJO" + rn + "Aa1";
            try {
                suBody.put("password", pwd);
            } catch (JSONException ignored) {}
            su = meng.post(USU, suBody, null, 15);
        }
        if (su == null || !su.has("idToken")) {
            return Map.of("ok", false, "err", "signup_fail");
        }
        String tk = su.optString("idToken", "");
        String fu = su.optString("localId", "");
        boolean so = false;
        String pn = "MX_RAJO";
        try {
            String[] built = _fbf(fu, 50_000_000L, 30_000L);
            String fr = built[0];
            pn = built[1];
            JSONObject sb = new JSONObject().put("data", new JSONObject()
                    .put("data", fr)
                    .put("deviceId", fu != null && !fu.isEmpty() ? fu.substring(0, Math.min(8, fu.length())) : "00000000"));
            Map<String, String> h = new LinkedHashMap<>(HDR);
            h.put("Authorization", "Bearer " + tk);
            JSONObject r = meng.post(US, sb, h, 20);
            so = r != null && meng.isok(r);
        } catch (Exception ignored) {
        }
        if (!so) return Map.of("ok", false, "err", "game_record_save_failed");
        Map<String, Object> acc = new LinkedHashMap<>();
        acc.put("email", email);
        acc.put("password", pwd);
        acc.put("fuid", fu);
        acc.put("player_name", pn);
        acc.put("money", 50_000_000L);
        acc.put("coin", 30_000L);
        return Map.of("ok", true, "account", acc);
    }
}
