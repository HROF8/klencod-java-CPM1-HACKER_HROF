/*
 * ╭━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━╮
 * ┃                    𝐂𝐏𝐌 𝐁𝐎𝐓 • 𝐇𝐑𝐎𝐅                    ┃
 * ┃                                                          ┃
 * ┃  𖥳 ︙إعداد البوت (Java / Android APK Ready)               ┃
 * ┃  ◂ أدخل بياناتك في قسم الإعدادات بالأسفل فقط.             ┃
 * ┃  ◂ OWNER_ID  آيدي حساب المالك.                            ┃
 * ┃  ◂ TK_M      توكن البوت من BotFather.                      ┃
 * ┃                                                          ┃
 * ┃  𖥳 ︙المكتبات المطلوبة                                    ┃
 * ┃  org.json:json:20240303 (واختيارياً org.brotli:dec)       ┃
 * ╰━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━╯
 */
package cpm.bot.abbas;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.text.NumberFormat;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;

public class CpmAbbasBot {

    // ==================== ⚙️ إعدادات المستخدم (عدل هذه القيم) ====================
    public static final String AK = "AIzaSyAe_aOVT1gSfmHKBrorFvX4fRwN5nODXVA";
    public static final String UL = "https://europe-west1-cp-multiplayer.cloudfunctions.net/GetPlayerRecords3";
    public static final String US = "https://europe-west1-cp-multiplayer.cloudfunctions.net/SavePlayerRecordsPartially8";
    public static final String UC = "https://identitytoolkit.googleapis.com/v1/accounts:update?key=" + AK;
    public static final String USU = "https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=" + AK;
    public static final String ULG = "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + AK;
    public static final String RANK_URL = "https://us-central1-cp-multiplayer.cloudfunctions.net/SetUserRating6";

    // ╭━━━━━━━━━━━━━━ 𖥳 ︙إعدادات التشغيل 𖥳 ━━━━━━━━━━━━━━╮
    // │ عدّل هاتين القيمتين فقط قبل تشغيل البوت:
    // │ OWNER_ID  آيدي حساب المالك
    // │ TK_M      توكن البوت من BotFather
    // ╰━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━╯
    public static final long OWNER_ID = 8157596960L;
    public static final String TK_M = "8949303534:AAGDO7UKIyP4t9-0LbwwQWo7FlUZNAX50gk";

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

    // حدود القيم والملفات
    public static final int CM = 50_000_000;
    public static final int CC = 500_000;
    public static final long COM = 999_999_999L;
    public static final long COC = 99_999_999L;

    public static final String MU = "cpm_users.json";
    public static final String MST = "cpm_settings.json";
    public static final String MAS = "cpm_admin_state.json";
    public static final String MMOD = "cpm_moderation.json";
    public static final String MMET = "cpm_metrics.json";
    public static final String MGIFT = "cpm_gift_links.json";
    public static final String MACCOUNTS = "cpm_accounts.json";

    public static final String MWN = "<b>𖥳︙𝐂𝐏𝐌𝟏 بوت عباس</b>\n\n<b>𖥳︙قم بـ تسجيل دخول للحساب</b>";
    public static final String MWB = "<b>𖥳︙أهلاً بعودتك في بوت عباس</b>\n\n<b>𖥳︙الحساب: %s</b>";
    public static final String MI =
            "<b>𖥳︙حسابي</b>\n\n" +
            "<b>𖥳︙الاسم: %s</b>\n" +
            "<b>𖥳︙الأيدي: <code>%s</code></b>\n" +
            "<b>𖥳︙الرصيد: %s $</b>\n" +
            "<b>𖥳︙الكوينز: %s</b>\n" +
            "<b>𖥳︙السيارات: %s</b>\n" +
            "<b>𖥳︙الأصدقاء: %s</b>\n" +
            "<b>𖥳︙المستوى: %s</b>";

    public static String _DEFAULT_UI_IMAGE_B64 = "";

    // متغيرات الحالة المؤقتة للمستخدمين والعمليات
    public static final ConcurrentHashMap<Long, String> m_ustate = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Long, Map<String, Object>> m_utmp = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Long, String> m_user_screens = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Long, String> m_service_section = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Long, Map<String, Boolean>> m_multi_jobs = new ConcurrentHashMap<>();

    private static volatile Path _DATA_DIR = Paths.get("").toAbsolutePath();
    private static volatile Path _ACCOUNT_KEY_PATH = _DATA_DIR.resolve(".rajo_accounts.key");
    private static final Object _DB_LOCK = new Object();
    private static final Object _ACCOUNT_LOCK = new Object();
    private static final SecureRandom _RNG = new SecureRandom();
    private static final Random _RAND = new Random();
    private static final Semaphore _HTTP_SEMAPHORE = new Semaphore(40);
    private static final ExecutorService _WORKERS = Executors.newCachedThreadPool();

    private static final HttpClient HTTP = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .executor(_WORKERS)
            .build();

    public static final ME meng = new ME();

    public static void setDataDirectory(Path customDir) {
        if (customDir != null) {
            _DATA_DIR = customDir.toAbsolutePath().normalize();
            _ACCOUNT_KEY_PATH = _DATA_DIR.resolve(".rajo_accounts.key");
        }
    }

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

    private record AccountGroup(String label, int price) {}

    private static final Map<String, AccountGroup> _ACCOUNT_GROUPS = new LinkedHashMap<>();
    static {
        _ACCOUNT_GROUPS.put("1", new AccountGroup("حساب 1 🚘 50", 2));
        _ACCOUNT_GROUPS.put("2", new AccountGroup("حساب 2 🚘 105", 5));
        _ACCOUNT_GROUPS.put("3", new AccountGroup("حساب 3 🚘 165", 7));
        _ACCOUNT_GROUPS.put("4", new AccountGroup("حساب 4 🚘 215", 10));
    }

    private static void logInfo(String msg) {
        String ts = DateTimeFormatter.ofPattern("HH:mm:ss").format(LocalTime.now());
        System.out.println("[" + ts + "] INFO > " + msg);
    }

    private static void logWarn(String msg) {
        String ts = DateTimeFormatter.ofPattern("HH:mm:ss").format(LocalTime.now());
        System.err.println("[" + ts + "] WARN > " + msg);
    }

    private static void logError(String msg, Throwable t) {
        String ts = DateTimeFormatter.ofPattern("HH:mm:ss").format(LocalTime.now());
        System.err.println("[" + ts + "] ERROR > " + msg + (t != null ? " | " + t : ""));
        if (t != null) t.printStackTrace(System.err);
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
        // 1) GZIP
        try (GZIPInputStream gis = new GZIPInputStream(new ByteArrayInputStream(d));
             ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            gis.transferTo(baos);
            return baos.toByteArray();
        } catch (Exception ignored) {
        }
        // 2) Zlib / Raw Inflater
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

        @SuppressWarnings("unchecked")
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

        @SuppressWarnings("unchecked")
        public void plates(Map<String, Object> d) {
            if (d == null || d.isEmpty()) {
                byteVal(0);
                return;
            }
            byteVal(1);
            List> pl = (d.get("allPlates") instanceof List<?> l)
                    ? (List>) l : List.of();
            i32(pl.size());
            for (Map<String, Object> pMap : pl) {
                byteVal(4);
                i32(toInt(pMap.get("plateId")));
                i32(toInt(pMap.get("frontCarId")));
                i32(toInt(pMap.get("rearCarId")));
                List> vs = (pMap.get("vinyls") instanceof List<?> vl)
                        ? (List>) vl : List.of();
                i32(vs.size());
                for (Map<String, Object> vMap : vs) {
                    byteVal(4);
                    List> vecs = (vMap.get("vectors") instanceof List<?> vecl)
                            ? (List>) vecl : List.of();
                    i32(vecs.size());
                    for (Map<String, Object> vv : vecs) {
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

        @SuppressWarnings("unchecked")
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

    @SuppressWarnings("unchecked")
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
            List> fr = (val instanceof List<?> l) ? (List>) l : List.of();
            w.i32(fr.size());
            for (Map<String, Object> f : fr) {
                Map<String, Object> fm = f == null ? Map.of() : f;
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
            w.equip(val instanceof Map<?, ?> m ? (Map<String, Object>) m : null);
            return w.build();
        }
        if (fid == 43) {
            w.plates(val instanceof Map<?, ?> m ? (Map<String, Object>) m : null);
            return w.build();
        }
        if (fid == 44) {
            w.carstat(val instanceof Map<?, ?> m ? (Map<String, Object>) m : null);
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

    // ==================== أدوات JSON والملفات الآمنة ====================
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

    public static String escHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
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

    public static boolean _valid_json_file(Path path) {
        if (path == null || !Files.isRegularFile(path)) return false;
        try {
            String content = Files.readString(path, StandardCharsets.UTF_8);
            new JSONObject(content);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static Path _data_path(String p) {
        Path path = Paths.get(p);
        if (path.isAbsolute()) return path;
        Path scriptPath = _DATA_DIR.resolve(p).normalize();
        Path launchPath = Paths.get(p).toAbsolutePath().normalize();
        List<Path> candidates = new ArrayList<>(new LinkedHashSet<>(List.of(scriptPath, launchPath)));
        List<Path> existing = new ArrayList<>();
        for (Path c : candidates) {
            if (Files.isRegularFile(c) && _valid_json_file(c)) existing.add(c);
        }
        if (!existing.isEmpty()) {
            existing.sort((a, b) -> {
                try {
                    return Long.compare(Files.size(b), Files.size(a));
                } catch (Exception e) {
                    return 0;
                }
            });
            return existing.get(0);
        }
        for (Path c : candidates) {
            if (Files.isRegularFile(c)) return c;
        }
        return scriptPath;
    }

    private static Map<String, Object> _read_json(Path path, Map<String, Object> defVal) {
        try {
            String txt = Files.readString(path, StandardCharsets.UTF_8);
            return jsonToMap(new JSONObject(txt));
        } catch (Exception e) {
            Path backup = Paths.get(path + ".bak");
            try {
                String btxt = Files.readString(backup, StandardCharsets.UTF_8);
                logWarn("Recovered database from backup: " + backup);
                return jsonToMap(new JSONObject(btxt));
            } catch (Exception ex) {
                logError("Database is unreadable; original preserved: " + path, ex);
                return deepCopyMap(defVal);
            }
        }
    }

    public static Map<String, Object> mlj(String p, Map<String, Object> d) {
        Path path = _data_path(p);
        synchronized (_DB_LOCK) {
            if (!Files.exists(path)) {
                try {
                    if (path.getParent() != null) Files.createDirectories(path.getParent());
                    String json = new JSONObject(d).toString(2);
                    Files.writeString(path, json, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW);
                    return deepCopyMap(d);
                } catch (Exception ignored) {
                }
            }
            return _read_json(path, d);
        }
    }

    public static void msj(String p, Map<String, Object> d) {
        Path path = _data_path(p);
        Path dir = path.getParent() != null ? path.getParent() : Paths.get(".");
        synchronized (_DB_LOCK) {
            try {
                Files.createDirectories(dir);
                if (Files.isRegularFile(path)) {
                    Path bak = Paths.get(path + ".bak");
                    if (_valid_json_file(path)) {
                        Files.copy(path, bak, StandardCopyOption.REPLACE_EXISTING);
                    } else {
                        Path damaged = Paths.get(path + ".corrupt");
                        if (!Files.exists(damaged)) {
                            Files.copy(path, damaged);
                        }
                    }
                }
                Path tmp = Files.createTempFile(dir, ".db_", ".tmp");
                String json = new JSONObject(d).toString(2);
                Files.writeString(tmp, json, StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING);
                try {
                    Files.move(tmp, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                } catch (AtomicMoveNotSupportedException ex) {
                    Files.move(tmp, path, StandardCopyOption.REPLACE_EXISTING);
                }
            } catch (Exception e) {
                logError("Failed writing JSON file: " + path, e);
            }
        }
    }

    // ==================== دوال الإعدادات والمستخدمين والاشتراكات ====================
    @SuppressWarnings("unchecked")
    public static Map<String, Object> mgs() {
        Map<String, Object> def = new LinkedHashMap<>();
        def.put("force_join", false);
        def.put("channels", new ArrayList<>());
        def.put("subscriptions", new ArrayList<>());
        def.put("broadcast_stats", new LinkedHashMap<>());
        def.put("bot_enabled", true);
        def.put("stop_text", "البوت متوقف مؤقتاً، حاول لاحقاً.");
        def.put("bulk_admins", new ArrayList<>());
        Map<String, Object> data = mlj(MST, def);
        data.putIfAbsent("subscriptions", new ArrayList<>());
        data.putIfAbsent("broadcast_stats", new LinkedHashMap<>());
        data.putIfAbsent("channels", new ArrayList<>());
        data.putIfAbsent("bulk_admins", new ArrayList<>());
        data.putIfAbsent("bot_enabled", true);
        data.putIfAbsent("stop_text", "البوت متوقف مؤقتاً، حاول لاحقاً.");

        List<Object> subs = (List<Object>) data.get("subscriptions");
        List<Object> chs = (List<Object>) data.get("channels");
        if (subs.isEmpty() && !chs.isEmpty()) {
            for (Object item : chs) {
                String st = String.valueOf(item);
                Map<String, Object> sub = new LinkedHashMap<>();
                sub.put("name", st);
                sub.put("kind", "قناة");
                sub.put("chat_id", st);
                sub.put("link", st.startsWith("@") ? "https://t.me/" + st.substring(1) : st);
                sub.put("message", "🚸| عذراً عزيزي، عليك الاشتراك بالقنوات والكروبات المطلوبة حتى تتمكن من استخدام البوت.");
                sub.put("enabled", true);
                sub.put("order", subs.size() + 1);
                sub.put("joined", 0);
                sub.put("left", 0);
                sub.put("checks", 0);
                sub.put("created", Instant.now().getEpochSecond());
                subs.add(sub);
            }
            data.put("channels", new ArrayList<>());
            mss(data);
        }
        return data;
    }

    public static void mss(Map<String, Object> s) {
        msj(MST, s);
    }

    public static Map<String, Object> mgu() {
        return mlj(MU, new LinkedHashMap<>());
    }

    public static void msu(Map<String, Object> u) {
        msj(MU, u);
    }

    @SuppressWarnings("unchecked")
    public static Set<String> m_bulk_admins() {
        Object raw = mgs().get("bulk_admins");
        Set<String> out = new HashSet<>();
        if (raw instanceof List<?> l) {
            for (Object x : l) {
                String sx = String.valueOf(x);
                if (sx.matches("\\d+")) out.add(sx);
            }
        }
        return out;
    }

    public static boolean m_is_bulk_admin(long uid) {
        return uid == OWNER_ID || m_bulk_admins().contains(String.valueOf(uid));
    }

    public static void m_set_bulk_admin(String target, boolean enabled) {
        Map<String, Object> settings = mgs();
        Set<String> admins = new TreeSet<>(m_bulk_admins());
        if (enabled) admins.add(target);
        else admins.remove(target);
        settings.put("bulk_admins", new ArrayList<>(admins));
        mss(settings);
    }

    @SuppressWarnings("unchecked")
    public static void mau(long uid, String name, String username) {
        Map<String, Object> u = mgu();
        String k = String.valueOf(uid);
        boolean isNew = !u.containsKey(k);
        Map<String, Object> row;
        if (isNew) {
            row = new LinkedHashMap<>();
            row.put("name", name == null ? "" : name);
            row.put("username", username == null ? "" : username);
            row.put("joined", (double) Instant.now().getEpochSecond());
            row.put("uses", 0);
            row.put("points", 0);
            row.put("referrals", 0);
            row.put("referrer", null);
            u.put(k, row);
        } else {
            row = (Map<String, Object>) u.get(k);
            if (name != null && !name.isEmpty()) row.put("name", name);
            if (username != null && !username.isEmpty()) row.put("username", username);
        }
        msu(u);
        if (isNew) {
            m_event(uid, "new_user", name == null ? "" : name);
        }
    }

    public static void m_track_chat(JSONObject chat) {
        if (chat == null) return;
        String type = chat.optString("type", "");
        if (!List.of("group", "supergroup", "channel").contains(type)) return;
        Map<String, Object> chats = mlj("cpm_chats.json", new LinkedHashMap<>());
        long id = chat.optLong("id", 0L);
        Map<String, Object> entry = new LinkedHashMap<>();
        entry.put("id", id);
        entry.put("title", chat.optString("title", ""));
        entry.put("type", type);
        entry.put("username", chat.optString("username", ""));
        entry.put("updated", (double) Instant.now().getEpochSecond());
        chats.put(String.valueOf(id), entry);
        msj("cpm_chats.json", chats);
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Object> m_user_data(long uid) {
        Map<String, Object> users = mgu();
        String key = String.valueOf(uid);
        Map<String, Object> row;
        if (users.get(key) instanceof Map<?, ?> m) {
            row = (Map<String, Object>) m;
        } else {
            row = new LinkedHashMap<>();
            row.put("name", "");
            row.put("joined", (double) Instant.now().getEpochSecond());
            row.put("uses", 0);
            users.put(key, row);
        }
        row.putIfAbsent("points", 0);
        row.putIfAbsent("referrals", 0);
        row.putIfAbsent("referrer", null);
        msu(users);
        return row;
    }

    @SuppressWarnings("unchecked")
    public static String m_label(String key, String defVal) {
        Object bl = mgs().get("button_labels");
        if (bl instanceof Map<?, ?> m && m.get(key) != null) {
            return String.valueOf(m.get(key));
        }
        return defVal;
    }

    public static boolean m_account_features_enabled() {
        return Boolean.TRUE.equals(mgs().get("account_features_enabled"));
    }

    public static boolean m_free_account_enabled() {
        return Boolean.TRUE.equals(mgs().get("free_account_enabled"));
    }

    public static long m_trial_remaining() {
        double until = toDouble(mgs().get("free_trial_until"));
        double now = Instant.now().getEpochSecond();
        return Math.max(0L, (long) (until - now));
    }

    public static boolean m_temporary_services_enabled() {
        return Boolean.TRUE.equals(mgs().get("temporary_services_enabled"));
    }

    public static String m_temporary_services_text() {
        return "<b>𖥳︙الخدمات المؤقتة مفعّلة</b>\n\n" +
                "𖥳︙هذه الخدمات متاحة مؤقتاً إلى حين انتهاء صيانة البوت.\n" +
                "𖥳︙الخدمات المتاحة: تغيير كلمة السر، تغيير الإيميل، رتبة ملك، الفلوس، والكوينز.";
    }

    @SuppressWarnings("unchecked")
    public static boolean m_service_free(long uid) {
        Map<String, Object> settings = mgs();
        if (Boolean.TRUE.equals(settings.get("temporary_services_enabled"))
                && !Boolean.TRUE.equals(settings.getOrDefault("bot_enabled", true))) {
            return true;
        }
        if ("free".equals(m_service_section.get(uid))) return true;
        if (uid == OWNER_ID || m_trial_remaining() > 0) return true;
        Object rowObj = mgu().get(String.valueOf(uid));
        if (rowObj instanceof Map<?, ?> row) {
            double until = toDouble(row.get("free_use_until"));
            return until == -1.0 || until > Instant.now().getEpochSecond();
        }
        return false;
    }

    public static boolean m_service_can_start(long uid) {
        return m_service_free(uid) || toLong(m_user_data(uid).get("points")) >= 1L;
    }

    @SuppressWarnings("unchecked")
    public static boolean m_service_charge(long uid, boolean freeAtStart) {
        if (freeAtStart || uid == OWNER_ID) return true;
        Map<String, Object> users = mgu();
        Object rObj = users.get(String.valueOf(uid));
        if (!(rObj instanceof Map<?, ?>)) return false;
        Map<String, Object> row = (Map<String, Object>) rObj;
        long pts = toLong(row.get("points"));
        if (pts < 1L) return false;
        row.put("points", pts - 1L);
        users.put(String.valueOf(uid), row);
        msu(users);
        return true;
    }

    public static String m_service_result(long uid, String message) {
        Map<String, Object> row = m_user_data(uid);
        String points = mf(row.getOrDefault("points", 0));
        return message + "\n\n━━━━━━━━━━━━━━━━━━━\n\n" + "𖥳︙رصيدك الحالي: " + points;
    }

    // ==================== الإشراف والإحصائيات والهدايا والإذاعة ====================
    @SuppressWarnings("unchecked")
    public static Map<String, Object> mmod() {
        Map<String, Object> def = new LinkedHashMap<>();
        def.put("banned", new LinkedHashMap<>());
        def.put("events", new ArrayList<>());
        def.put("auto_ban", false);
        def.put("auto_ban_limit", 0);
        Map<String, Object> d = mlj(MMOD, def);
        d.putIfAbsent("banned", new LinkedHashMap<>());
        d.putIfAbsent("events", new ArrayList<>());
        d.putIfAbsent("auto_ban", false);
        d.putIfAbsent("auto_ban_limit", 0);
        return d;
    }

    @SuppressWarnings("unchecked")
    public static void m_event(Object uid, String action, String detail) {
        Map<String, Object> d = mmod();
        List<Object> evs = (List<Object>) d.get("events");
        Map<String, Object> ev = new LinkedHashMap<>();
        ev.put("uid", toLong(uid));
        ev.put("action", action);
        ev.put("detail", detail == null ? "" : detail.substring(0, Math.min(100, detail.length())));
        ev.put("time", (double) Instant.now().getEpochSecond());
        evs.add(ev);
        if (evs.size() > 5000) {
            evs = new ArrayList<>(evs.subList(evs.size() - 5000, evs.size()));
        }
        d.put("events", evs);
        msj(MMOD, d);
    }

    @SuppressWarnings("unchecked")
    public static boolean m_is_banned(long uid) {
        Object b = mmod().get("banned");
        return (b instanceof Map<?, ?> m) && m.containsKey(String.valueOf(uid));
    }

    @SuppressWarnings("unchecked")
    public static int m_blocked_count() {
        int c = 0;
        for (Object v : mgu().values()) {
            if (v instanceof Map<?, ?> row) {
                if (Boolean.TRUE.equals(row.get("blocked_ever")) || Boolean.TRUE.equals(row.get("blocked"))) {
                    c++;
                }
            }
        }
        return c;
    }

    @FunctionalInterface
    public interface BroadcastSender {
        void sendTo(long chatId) throws Exception;
    }

    @SuppressWarnings("unchecked")
    public static int[] m_broadcast_batch(List<Long> chatIds, BroadcastSender sender, int concurrency, long intervalMs) {
        int workerCount = Math.max(1, Math.min(concurrency, 30));
        BlockingQueue<Long> queue = new LinkedBlockingQueue<>(chatIds);
        for (int i = 0; i < workerCount; i++) {
            queue.add(Long.MIN_VALUE); // Poison pill
        }

        Set<Long> sentIds = ConcurrentHashMap.newKeySet();
        Set<Long> blockedIds = ConcurrentHashMap.newKeySet();
        Set<Long> failedIds = ConcurrentHashMap.newKeySet();
        Object rateLock = new Object();
        final long[] nextSendAt = {0L};

        List<Thread> threads = new ArrayList<>();
        for (int w = 0; w < workerCount; w++) {
            Thread t = new Thread(() -> {
                while (true) {
                    try {
                        long cid = queue.take();
                        if (cid == Long.MIN_VALUE) return;
                        for (int attempt = 0; attempt < 3; attempt++) {
                            try {
                                synchronized (rateLock) {
                                    long now = System.currentTimeMillis();
                                    if (nextSendAt[0] > now) {
                                        Thread.sleep(nextSendAt[0] - now);
                                    }
                                    nextSendAt[0] = System.currentTimeMillis() + Math.max(10L, intervalMs);
                                }
                                sender.sendTo(cid);
                                sentIds.add(cid);
                                break;
                            } catch (Exception exc) {
                                String err = String.valueOf(exc.getMessage()).toLowerCase(Locale.ROOT);
                                if (err.contains("429") || err.contains("retry after")) {
                                    Thread.sleep(1200L);
                                    continue;
                                }
                                if (cid > 0 && (err.contains("bot was blocked by the user") || err.contains("bot is blocked by the user"))) {
                                    blockedIds.add(cid);
                                } else {
                                    failedIds.add(cid);
                                }
                                break;
                            }
                        }
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }, "broadcast-worker-" + w);
            threads.add(t);
            t.start();
        }
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }
        }

        if (!blockedIds.isEmpty() || sentIds.stream().anyMatch(id -> id > 0)) {
            Map<String, Object> users = mgu();
            boolean changed = false;
            for (long cid : blockedIds) {
                Map<String, Object> row = (users.get(String.valueOf(cid)) instanceof Map<?, ?> rm)
                        ? (Map<String, Object>) rm : new LinkedHashMap<>();
                if (!Boolean.TRUE.equals(row.get("blocked")) || !Boolean.TRUE.equals(row.get("blocked_ever"))) {
                    row.put("blocked", true);
                    row.put("blocked_ever", true);
                    users.put(String.valueOf(cid), row);
                    changed = true;
                }
            }
            for (long cid : sentIds) {
                if (cid > 0 && users.get(String.valueOf(cid)) instanceof Map<?, ?> rm) {
                    Map<String, Object> row = (Map<String, Object>) rm;
                    if (Boolean.TRUE.equals(row.get("blocked"))) {
                        row.put("blocked", false);
                        changed = true;
                    }
                }
            }
            if (changed) msu(users);
        }
        return new int[]{sentIds.size(), blockedIds.size(), failedIds.size()};
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Object> m_gifts() {
        Map<String, Object> def = new LinkedHashMap<>();
        def.put("gifts", new LinkedHashMap<>());
        Map<String, Object> d = mlj(MGIFT, def);
        d.putIfAbsent("gifts", new LinkedHashMap<>());
        return d;
    }

    @SuppressWarnings("unchecked")
    public static Object[] m_gift_claim(String token, long uid) {
        Map<String, Object> data = m_gifts();
        Map<String, Object> gifts = (Map<String, Object>) data.get("gifts");
        Object gObj = gifts.get(token);
        if (!(gObj instanceof Map<?, ?>)) {
            return new Object[]{false, "رابط الهدية غير صالح."};
        }
        Map<String, Object> gift = (Map<String, Object>) gObj;
        double now = Instant.now().getEpochSecond();
        if (now > toDouble(gift.get("expires"))) {
            return new Object[]{false, "انتهت صلاحية رابط الهدية."};
        }
        List<Object> claimed = (gift.get("claimed") instanceof List<?> cl) ? new ArrayList<>(cl) : new ArrayList<>();
        String uidStr = String.valueOf(uid);
        if (claimed.contains(uidStr)) {
            return new Object[]{false, "سبق لك الحصول على نقاط هذا الرابط."};
        }
        int limit = toInt(gift.get("limit"));
        if (claimed.size() >= limit) {
            return new Object[]{false, "اكتمل عدد المستفيدين من رابط الهدية."};
        }
        int amount = toInt(gift.get("points"));
        if (amount <= 0) {
            return new Object[]{false, "رابط الهدية غير صالح."};
        }
        Map<String, Object> users = mgu();
        Map<String, Object> row = (users.get(uidStr) instanceof Map<?, ?> rm)
                ? (Map<String, Object>) rm : new LinkedHashMap<>();
        row.putIfAbsent("name", "");
        row.putIfAbsent("joined", now);
        row.putIfAbsent("uses", 0);
        row.put("points", toLong(row.get("points")) + amount);
        row.putIfAbsent("referrals", 0);
        row.putIfAbsent("referrer", null);
        users.put(uidStr, row);
        msu(users);

        claimed.add(uidStr);
        gift.put("claimed", claimed);
        gifts.put(token, gift);
        data.put("gifts", gifts);
        msj(MGIFT, data);
        m_event(uid, "gift_claim", amount + " points");
        return new Object[]{true, amount};
    }

    public static String m_referral_link(long uid, String username) {
        return "https://t.me/" + username + "?start=ref_" + uid;
    }

    @SuppressWarnings("unchecked")
    public static boolean m_reward_referral(long uid) {
        Map<String, Object> users = mgu();
        String key = String.valueOf(uid);
        if (!(users.get(key) instanceof Map<?, ?> rowObj)) return false;
        Map<String, Object> row = (Map<String, Object>) rowObj;
        Object ref = row.get("referrer");
        if (ref == null || Boolean.TRUE.equals(row.get("ref_rewarded"))) return false;
        String refKey = String.valueOf(ref);
        if (!(users.get(refKey) instanceof Map<?, ?> refRowObj)) return false;
        Map<String, Object> refRow = (Map<String, Object>) refRowObj;

        long refs = toLong(refRow.get("referrals")) + 1L;
        refRow.put("referrals", refs);
        long reward = refs >= 10L ? 2L : 1L;
        refRow.put("points", toLong(refRow.get("points")) + reward);
        long prog = toLong(refRow.get("free_referral_progress")) + 1L;
        if (prog >= 2L) {
            refRow.put("free_account_credits", toLong(refRow.get("free_account_credits")) + 1L);
            prog -= 2L;
        }
        refRow.put("free_referral_progress", prog);
        row.put("ref_rewarded", true);
        users.put(key, row);
        users.put(refKey, refRow);
        msu(users);
        m_event(refKey, "referral_reward", reward + " point(s); total referrals=" + refs);
        sendMessageAsync(toLong(refKey), "𖥳︙تم إضافة " + reward + " نقطة إلى حسابك.\n𖥳︙إجمالي الدعوات المقبولة: " + refs + ".", null, "HTML");
        return true;
    }

    @SuppressWarnings("unchecked")
    public static long m_daily_gift_remaining(long uid) {
        Map<String, Object> row = m_user_data(uid);
        double last = toDouble(row.get("daily_gift_claimed_at"));
        if (last <= 0) return 0L;
        double now = Instant.now().getEpochSecond();
        return Math.max(0L, (long) (86400.0 - (now - last)));
    }

    public static String m_daily_gift_time_text(long seconds) {
        long s = Math.max(0L, seconds);
        long h = s / 3600L;
        long m = (s % 3600L) / 60L;
        long sec = s % 60L;
        return String.format("%02d:%02d:%02d", h, m, sec);
    }

    @SuppressWarnings("unchecked")
    public static Object[] m_daily_gift_claim(long uid) {
        Map<String, Object> users = mgu();
        String key = String.valueOf(uid);
        Map<String, Object> row = (users.get(key) instanceof Map<?, ?> rm)
                ? (Map<String, Object>) rm : new LinkedHashMap<>();
        row.putIfAbsent("name", "");
        row.putIfAbsent("joined", (double) Instant.now().getEpochSecond());
        row.putIfAbsent("uses", 0);
        double now = Instant.now().getEpochSecond();
        double last = toDouble(row.get("daily_gift_claimed_at"));
        long remaining = last > 0 ? Math.max(0L, (long) (86400.0 - (now - last))) : 0L;
        if (remaining > 0) {
            return new Object[]{false, remaining, toLong(row.get("points"))};
        }
        long newPts = toLong(row.get("points")) + 1L;
        row.put("points", newPts);
        row.put("daily_gift_claimed_at", now);
        users.put(key, row);
        msu(users);
        m_event(uid, "daily_gift", "1 point");
        return new Object[]{true, 86400L, newPts};
    }

    // ==================== مخزون الحسابات والنسخ الاحتياطي ====================
    private static byte[] _account_key() {
        try {
            if (!Files.exists(_ACCOUNT_KEY_PATH)) {
                byte[] k = new byte[32];
                _RNG.nextBytes(k);
                Files.write(_ACCOUNT_KEY_PATH, k, StandardOpenOption.CREATE_NEW);
            }
            byte[] k = Files.readAllBytes(_ACCOUNT_KEY_PATH);
            if (k.length != 32) throw new IllegalStateException("مفتاح تشفير الحسابات غير صالح.");
            return k;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static Map<String, Object> _account_encrypt(String email, String password) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("email", email);
        m.put("password", password);
        m.put("storage", "plain");
        return m;
    }

    private static String[] _account_decrypt(Object item) {
        if (item instanceof Map<?, ?> m) {
            if (m.containsKey("email") && m.containsKey("password")) {
                return new String[]{String.valueOf(m.get("email")), String.valueOf(m.get("password"))};
            }
            if (m.containsKey("nonce") && m.containsKey("tag") && m.containsKey("data")) {
                try {
                    byte[] key = _account_key();
                    byte[] nonce = Base64.getDecoder().decode(String.valueOf(m.get("nonce")));
                    byte[] tag = Base64.getDecoder().decode(String.valueOf(m.get("tag")));
                    byte[] ct = Base64.getDecoder().decode(String.valueOf(m.get("data")));
                    byte[] combined = new byte[ct.length + tag.length];
                    System.arraycopy(ct, 0, combined, 0, ct.length);
                    System.arraycopy(tag, 0, combined, ct.length, tag.length);
                    GCMParameterSpec spec = new GCMParameterSpec(128, nonce);
                    Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
                    c.init(Cipher.DECRYPT_MODE, new SecretKeySpec(key, "AES"), spec);
                    String raw = new String(c.doFinal(combined), StandardCharsets.UTF_8);
                    return raw.split("\n", 2);
                } catch (Exception e) {
                    throw new RuntimeException("تعذر فك تشفير سجل الحساب القديم.", e);
                }
            }
        }
        throw new IllegalArgumentException("سجل حساب غير صالح.");
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Object> m_account_data() {
        Map<String, Object> def = new LinkedHashMap<>();
        Map<String, Object> paidDef = new LinkedHashMap<>();
        for (String k : _ACCOUNT_GROUPS.keySet()) paidDef.put(k, new ArrayList<>());
        def.put("paid", paidDef);
        def.put("free", new ArrayList<>());
        def.put("sold", new ArrayList<>());
        def.put("claims", new LinkedHashMap<>());
        Map<String, Object> d = mlj(MACCOUNTS, def);
        d.putIfAbsent("paid", new LinkedHashMap<>());
        d.putIfAbsent("free", new ArrayList<>());
        d.putIfAbsent("sold", new ArrayList<>());
        d.putIfAbsent("claims", new LinkedHashMap<>());
        Map<String, Object> paid = (Map<String, Object>) d.get("paid");
        for (String k : _ACCOUNT_GROUPS.keySet()) paid.putIfAbsent(k, new ArrayList<>());
        return d;
    }

    @SuppressWarnings("unchecked")
    public static int[] m_account_add(String group, List<String[]> rows, boolean free) {
        synchronized (_ACCOUNT_LOCK) {
            Map<String, Object> d = m_account_data();
            List<Object> target = free
                    ? (List<Object>) d.get("free")
                    : (List<Object>) ((Map<String, Object>) d.get("paid")).computeIfAbsent(String.valueOf(group), k -> new ArrayList<>());
            int added = 0, skipped = 0;
            for (String[] pair : rows) {
                String email = pair[0] == null ? "" : pair[0].trim();
                String pwd = pair[1] == null ? "" : pair[1].trim();
                if (email.isEmpty() || !email.contains("@") || pwd.isEmpty() || (!free && target.size() >= 50)) {
                    skipped++;
                    continue;
                }
                target.add(_account_encrypt(email, pwd));
                added++;
            }
            msj(MACCOUNTS, d);
            return new int[]{added, skipped, target.size()};
        }
    }

    @SuppressWarnings("unchecked")
    public static int m_account_stock(String group) {
        Object p = m_account_data().get("paid");
        if (p instanceof Map<?, ?> pm && pm.get(group) instanceof List<?> l) return l.size();
        return 0;
    }

    public static byte[] m_backup_python_bytes() {
        Set<String> names = new LinkedHashSet<>(List.of(
                MU, MST, MAS, MMOD, MMET, MGIFT, "cpm_chats.json", MACCOUNTS, "cpm_verified_users.json"
        ));
        try (var stream = Files.list(_DATA_DIR)) {
            stream.filter(Files::isRegularFile)
                    .map(p -> p.getFileName().toString())
                    .filter(fn -> fn.startsWith("cpm_") && fn.endsWith(".json"))
                    .forEach(names::add);
        } catch (Exception ignored) {
        }
        JSONObject filesObj = new JSONObject();
        for (String name : names) {
            Path path = _data_path(name);
            if (Files.isRegularFile(path) && _valid_json_file(path)) {
                try {
                    filesObj.put(name, Base64.getEncoder().encodeToString(Files.readAllBytes(path)));
                } catch (Exception ignored) {
                }
            }
        }
        JSONObject payload = new JSONObject();
        payload.put("format", "RAJO_BACKUP_V1");
        payload.put("created_at", Instant.now().getEpochSecond());
        payload.put("files", filesObj);
        if (Files.isRegularFile(_ACCOUNT_KEY_PATH)) {
            try {
                payload.put("account_key_b64", Base64.getEncoder().encodeToString(Files.readAllBytes(_ACCOUNT_KEY_PATH)));
            } catch (Exception ignored) {
            }
        }
        String encoded = Base64.getEncoder().encodeToString(payload.toString().getBytes(StandardCharsets.UTF_8));
        String source = "# RAJO backup data. Keep this file private.\n" +
                "import base64, json\n" +
                "BACKUP_DATA_B64 = \"" + encoded + "\"\n" +
                "def load_backup():\n    return json.loads(base64.b64decode(BACKUP_DATA_B64).decode('utf-8'))\n";
        return source.getBytes(StandardCharsets.UTF_8);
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
            try {
                _HTTP_SEMAPHORE.acquire();
                try {
                    String jsonStr;
                    if (bodyObj instanceof JSONObject jo) jsonStr = jo.toString();
                    else if (bodyObj instanceof Map<?, ?> mp) jsonStr = new JSONObject(mp).toString();
                    else jsonStr = String.valueOf(bodyObj);

                    HttpRequest.Builder b = HttpRequest.newBuilder()
                            .uri(URI.create(url))
                            .timeout(Duration.ofSeconds(Math.max(5, tmoSec)))
                            .POST(HttpRequest.BodyPublishers.ofString(jsonStr, StandardCharsets.UTF_8));
                    Map<String, String> headers = hdr != null ? hdr : Map.of("Content-Type", "application/json");
                    for (Map.Entry<String, String> e : headers.entrySet()) {
                        if (!"host".equalsIgnoreCase(e.getKey())) {
                            b.header(e.getKey(), e.getValue());
                        }
                    }
                    HttpResponse<byte[]> resp = HTTP.send(b.build(), HttpResponse.BodyHandlers.ofByteArray());
                    byte[] raw = resp.body();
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
                logError("net " + e.getMessage(), null);
                return null;
            }
        }

        public Map<String, Object> login(String mail, String pwd) {
            Map<String, String> hdr = Map.of(
                    "Content-Type", "application/json",
                    "User-Agent", "UnityPlayer/2022.3.62f2"
            );
            JSONObject body = new JSONObject()
                    .put("email", mail)
                    .put("password", pwd)
                    .put("returnSecureToken", true)
                    .put("clientType", "CLIENT_TYPE_ANDROID");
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
            JSONObject r = post(UC, new JSONObject().put("idToken", tok).put("email", ne).put("returnSecureToken", true), null, 30);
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
            JSONObject r = post(UC, new JSONObject().put("idToken", tok).put("password", np).put("returnSecureToken", true), null, 30);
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
            JSONObject r = post(UL, new JSONObject().put("data", JSONObject.NULL), h, 30);
            if (r == null || r.isNull("result")) return false;
            String b64 = r.optString("result", "");
            Map<String, Object> d = un(
                    b64,
                    String.valueOf(i.getOrDefault("fuid", "")),
                    String.valueOf(i.getOrDefault("pwd", "")),
                    String.valueOf(i.getOrDefault("mail", ""))
            );
            if (Boolean.TRUE.equals(d.get("ok")) && d.get("data") instanceof Map<?, ?> dm) {
                @SuppressWarnings("unchecked")
                Map<String, Object> castMap = (Map<String, Object>) dm;
                pp(uid, castMap, String.valueOf(i.getOrDefault("mail", "")));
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

        public long cap(long uid, String kind) {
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
                if ("money".equals(k)) v = Math.min(toLong(v), cap(uid, "money"));
                if ("coin".equals(k)) v = Math.min(toLong(v), cap(uid, "coin"));
                data.put(k, v);
            }
            Set<String> f = force != null ? force : ch.keySet();
            return commit(uid, data, f);
        }

        @SuppressWarnings("unchecked")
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
            return patch(uid, Map.of("money", Math.min(amt, cap(uid, "money"))), null);
        }

        public Map<String, Object> gc(long uid, long amt) {
            return patch(uid, Map.of("coin", Math.min(amt, cap(uid, "coin"))), null);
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
    public static String[] _fbf(String fuid, long money, long coin, int em) {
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
        JSONObject su = meng.post(USU, new JSONObject().put("email", email).put("password", pwd).put("returnSecureToken", true), null, 15);
        if (su == null || !su.has("idToken")) {
            pwd = "RAJO" + rn + "Aa1";
            su = meng.post(USU, new JSONObject().put("email", email).put("password", pwd).put("returnSecureToken", true), null, 15);
        }
        if (su == null || !su.has("idToken")) {
            return Map.of("ok", false, "err", "signup_fail");
        }
        String tk = su.optString("idToken", "");
        String fu = su.optString("localId", "");
        boolean so = false;
        String pn = "MX_RAJO";
        try {
            String[] built = _fbf(fu, 50_000_000L, 30_000L, 50);
            String fr = built[0];
            pn = built[1];
            JSONObject sb = new JSONObject().put("data", new JSONObject()
                    .put("data", fr)
                    .put("deviceId", fu != null && !fu.isEmpty() ? fu.substring(0, Math.min(8, fu.length())) : "00000000"));
            Map<String, String> h = new LinkedHashMap<>(HDR);
            h.put("Authorization", "Bearer " + tk);
            JSONObject r = meng.post(US, sb, h, 20);
            so = r != null && meng.isok(r);
        } catch (Exception e) {
            logError("create_acc", e);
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

    // ==================== القوائم والأزرار (Telegram InlineKeyboardMarkup) ====================
    private static JSONObject btn(String text, String cb, String url) {
        JSONObject b = new JSONObject().put("text", text);
        if (url != null) b.put("url", url);
        if (cb != null) b.put("callback_data", cb);
        return b;
    }

    private static JSONObject markup(List<List<JSONObject>> rows) {
        JSONArray arr = new JSONArray();
        for (List<JSONObject> r : rows) {
            JSONArray rowArr = new JSONArray();
            for (JSONObject b : r) rowArr.put(b);
            arr.put(rowArr);
        }
        return new JSONObject().put("inline_keyboard", arr);
    }

    public static JSONObject m_menu(Long uid) {
        List<List<JSONObject>> rows = new ArrayList<>();
        rows.add(List.of(btn(m_label("developer", "المطور"), null, "https://t.me/HACKER_HROF")));
        rows.add(List.of(
                btn(m_label("services", "خدمات CPM1"), "menu_services", null),
                btn(m_label("referral", "رابط دعوة"), "menu_referral", null)
        ));
        rows.add(List.of(btn("الهدية اليومية 🎁", "daily_gift_claim", null)));
        rows.add(List.of(
                btn(m_label("free", "الخدمات المجانية"), "menu_free", null),
                btn(m_label("points", "نقاطي"), "show_points", null)
        ));
        rows.add(List.of(btn(m_label("group", "الكروب"), null, "https://t.me/HACKER_HROF")));
        rows.add(List.of(
                btn(m_label("login", "تسجيل دخول"), "go_login", null),
                btn(m_label("profile", "حسابي"), "go_profile", null)
        ));
        rows.add(List.of(
                btn(m_label("channel", "القناة"), null, "https://t.me/HACKER_HROF"),
                btn("شرح استخدام الخدمات ❓", "services_usage_help", null)
        ));
        if (m_account_features_enabled()) {
            rows.add(List.of(btn("🛒 شراء حساب", "buyacc_menu", null)));
        }
        if (uid != null && m_is_bulk_admin(uid)) {
            rows.add(List.of(btn("📦 الحسابات الجماعية", "bulk_accounts", null)));
        }
        if (uid != null && uid == OWNER_ID) {
            rows.add(List.of(btn(m_label("owner", "لوحة المالك"), "ca_owner_home", null)));
        }
        return markup(rows);
    }

    public static JSONObject m_services() {
        return markup(List.of(
                List.of(btn("📧 تغير الايميل", "go_email", null), btn("🔐 تغير كلمة سر", "go_pass", null)),
                List.of(btn("🪙 كوينز مخصص", "go_coin_custom", null), btn("🪙 كوينز 500k", "do_coin_500k", null)),
                List.of(btn("💰 فلوس مخصص", "go_money_custom", null), btn("💰 فلوس 50m", "do_money_50m", null)),
                List.of(btn("👑 رتبة ملك", "do_king_rank", null)),
                List.of(btn("🏆 جميع المستويات", "do_all_levels", null), btn("📉 خسارة المستويات", "do_reset_levels", null)),
                List.of(btn("🆔 تغير آيدي", "go_id", null), btn("🏎️ فتح جميع المحركات", "do_w16", null)),
                List.of(btn("📯 فتح جميع الأبواق", "do_horns", null), btn("💨 فتح جميع الدخان", "do_smoke", null)),
                List.of(btn("🛠 اصلاح الحساب", "do_fix", null)),
                List.of(btn("🎭 جميع الحركات", "do_all_emotes", null), btn("⛽ وقود لا نهائي", "do_fuel", null)),
                List.of(btn("🛡️ إلغاء الضرر", "do_dmg", null), btn("✏️ تغير الاسم", "go_name", null)),
                List.of(btn("🎫 إنشاء حساب", "do_create_acc", null)),
                List.of(btn("رجوع", "go_back", null))
        ));
    }

    public static JSONObject m_free_services() {
        List<List<JSONObject>> rows = new ArrayList<>();
        rows.add(List.of(btn("📧 تغير الايميل", "go_email", null), btn("🔐 تغير كلمة سر", "go_pass", null)));
        rows.add(List.of(btn("✏️ تغير الاسم", "go_name", null), btn("🆔 تغير الأيدي", "go_id", null)));
        rows.add(List.of(btn("💰 تعديل الفلوس", "go_money_custom", null), btn("💎 تعديل الكوينز", "go_coin_custom", null)));
        rows.add(List.of(btn("🛠 اصلاح الحساب", "do_fix", null)));
        if (m_free_account_enabled()) {
            rows.add(List.of(btn("🎁 حساب مجاني", "free_account_claim", null)));
        }
        rows.add(List.of(btn("↩️ رجوع", "go_back", null)));
        return markup(rows);
    }

    public static JSONObject m_back() {
        return markup(List.of(List.of(btn("رجوع", "go_back", null))));
    }

    public static JSONObject m_service_back() {
        return markup(List.of(List.of(btn("رجوع", "back_services", null))));
    }

    public static JSONObject m_wk() {
        return markup(List.of(List.of(btn("تسجيل", "go_login", null))));
    }

    public static JSONObject m_admin_keyboard(Map<String, Object> s) {
        return markup(List.of(
                List.of(btn("الاشتراك الاجباري", "ca_subpanel", null), btn("الاذاعه", "ca_broadcast", null)),
                List.of(btn("مجموع النقاط", "ca_points", null), btn("المستخدمين", "ca_users", null)),
                List.of(btn("الاحصائيات", "ca_stats", null), btn("اعدادات البوت", "ca_settings", null)),
                List.of(btn("بحث عن مستخدم", "ca_search", null), btn("تعديل الأزرار", "ca_edit_buttons", null)),
                List.of(btn("رابط هدية", "ca_gift_create", null), btn("💾 نسخة احتياطية", "ca_backup", null)),
                List.of(btn("👥 إنشاء حسابات متعددة", "ca_create_multi", null)),
                List.of(btn("🎁 تجربة مجانية 30 دقيقة", "ca_free_trial_start", null)),
                List.of(btn("⛔ تعطيل التجربة المجانية", "ca_free_trial_stop", null)),
                List.of(btn("تفعيل الخدمات المؤقتة", "ca_temp_services_on", null), btn("تعطيل الخدمات المؤقتة", "ca_temp_services_off", null)),
                List.of(btn("تصفير جميع النقاط", "ca_points_reset", null), btn("إضافة نقاط للجميع", "ca_points_all_add", null)),
                List.of(btn("فحص النقاط", "ca_anomaly_scan", null), btn("ضغط البوت", "ca_load", null)),
                List.of(btn("رجوع", "go_back", null))
        ));
    }

    public static String m_admin_text(Map<String, Object> u, Map<String, Object> s) {
        String fj = Boolean.TRUE.equals(s.get("force_join")) ? "🟢" : "🔴";
        long trialLeft = m_trial_remaining();
        String trialText = trialLeft > 0 ? "🟢 مفعلة (" + (trialLeft / 60) + " د)" : "🔴 غير مفعلة";
        String tempText = Boolean.TRUE.equals(s.get("temporary_services_enabled")) ? "🟢 مفعلة" : "🔴 معطلة";
        int subCount = (s.get("subscriptions") instanceof List<?> l) ? l.size() : 0;
        return "<b>𖥳︙لوحة المالك</b>\n\n" +
                "<b>𖥳︙عدد المستخدمين: " + u.size() + "</b>\n" +
                "<b>𖥳︙الاشتراك الإجباري: " + fj + "</b>\n" +
                "<b>𖥳︙التجربة المجانية: " + trialText + "</b>\n" +
                "<b>𖥳︙الخدمات المؤقتة: " + tempText + "</b>\n" +
                "<b>𖥳︙عدد القنوات: " + subCount + "</b>";
    }

    // ==================== التحقق من الاشتراك الإجباري ====================
    @SuppressWarnings("unchecked")
    public static Object[] mck(long uid) {
        Map<String, Object> settings = mgs();
        if (uid == OWNER_ID) return new Object[]{true, List.of()};
        List> subs = new ArrayList<>();
        if (settings.get("subscriptions") instanceof List<?> rawList) {
            for (Object o : rawList) {
                if (o instanceof Map<?, ?> m && Boolean.TRUE.equals(m.get("enabled"))) {
                    subs.add((Map<String, Object>) m);
                }
            }
        }
        subs.sort(Comparator.comparingInt(x -> toInt(x.getOrDefault("order", 999))));
        if (!Boolean.TRUE.equals(settings.get("force_join")) || subs.isEmpty()) {
            return new Object[]{true, List.of()};
        }
        List> missing = new ArrayList<>();
        for (Map<String, Object> sub : subs) {
            String kind = String.valueOf(sub.getOrDefault("kind", ""));
            if ("رابط".equals(kind) || "رابط خارجي / بوت".equals(kind)) {
                sub.put("last_joined", true);
                continue;
            }
            String chatId = String.valueOf(sub.getOrDefault("chat_id", ""));
            if (chatId.isEmpty()) {
                sub.put("last_joined", false);
                missing.add(sub);
                continue;
            }
            boolean joined = false;
            try {
                String url = "https://api.telegram.org/bot" + TK_M + "/getChatMember?chat_id=" +
                        URLEncoder.encode(chatId, StandardCharsets.UTF_8) + "&user_id=" + uid;
                HttpRequest req = HttpRequest.newBuilder().uri(URI.create(url)).timeout(Duration.ofSeconds(10)).GET().build();
                HttpResponse<String> resp = HTTP.send(req, HttpResponse.BodyHandlers.ofString());
                JSONObject res = new JSONObject(resp.body());
                if (res.optBoolean("ok", false)) {
                    String status = res.optJSONObject("result") != null ? res.optJSONObject("result").optString("status", "") : "";
                    joined = List.of("creator", "administrator", "member").contains(status);
                }
            } catch (Exception ignored) {
            }
            boolean prevJoined = Boolean.TRUE.equals(sub.get("last_joined"));
            sub.put("last_joined", joined);
            sub.put("checks", toInt(sub.get("checks")) + 1);
            if (joined && !prevJoined) {
                int j = toInt(sub.get("joined")) + 1;
                sub.put("joined", j);
                int targetTotal = toInt(sub.get("target_joined_total"));
                if (targetTotal > 0 && j >= targetTotal) {
                    sub.put("enabled", false);
                }
            }
            if (!joined) missing.add(sub);
        }
        mss(settings);
        return new Object[]{missing.isEmpty(), missing};
    }

    public static String m_join_text(List> miss) {
        for (Map<String, Object> item : miss) {
            Object msg = item.get("message");
            if (msg != null && !String.valueOf(msg).isEmpty()) return String.valueOf(msg);
        }
        return "🚸| عذراً عزيزي، عليك الاشتراك بالقنوات والكروبات المطلوبة حتى تتمكن من استخدام البوت.";
    }

    @SuppressWarnings("unchecked")
    public static JSONObject mjk() {
        Map<String, Object> settings = mgs();
        List> active = new ArrayList<>();
        if (settings.get("subscriptions") instanceof List<?> rawList) {
            for (Object o : rawList) {
                if (o instanceof Map<?, ?> m && Boolean.TRUE.equals(m.get("enabled"))) {
                    active.add((Map<String, Object>) m);
                }
            }
        }
        active.sort(Comparator.comparingInt(x -> toInt(x.getOrDefault("order", 999))));
        List<List<JSONObject>> rows = new ArrayList<>();
        for (Map<String, Object> sub : active) {
            String label = String.valueOf(sub.getOrDefault("name", sub.getOrDefault("kind", "اشترك هنا")));
            String link = String.valueOf(sub.getOrDefault("link", ""));
            if (!link.isEmpty()) {
                rows.add(List.of(btn("🔗 " + label, null, link)));
            }
        }
        rows.add(List.of(btn("تحقق من الاشتراك", "cpm_check_join", null)));
        return markup(rows);
    }

    // ==================== استدعاءات Telegram Bot API ====================
    private static JSONObject tgApi(String method, JSONObject payload) {
        try {
            String url = "https://api.telegram.org/bot" + TK_M + "/" + method;
            HttpRequest.Builder b = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(35))
                    .header("Content-Type", "application/json");
            if (payload != null) {
                b.POST(HttpRequest.BodyPublishers.ofString(payload.toString(), StandardCharsets.UTF_8));
            } else {
                b.GET();
            }
            HttpResponse<String> resp = HTTP.send(b.build(), HttpResponse.BodyHandlers.ofString());
            return new JSONObject(resp.body());
        } catch (Exception e) {
            logError("Telegram API error on " + method, e);
            return new JSONObject().put("ok", false);
        }
    }

    public static void sendMessageAsync(long chatId, String text, JSONObject replyMarkup, String parseMode) {
        _WORKERS.submit(() -> {
            JSONObject p = new JSONObject()
                    .put("chat_id", chatId)
                    .put("text", text)
                    .put("disable_web_page_preview", true);
            if (parseMode != null) p.put("parse_mode", parseMode);
            if (replyMarkup != null) p.put("reply_markup", replyMarkup);
            tgApi("sendMessage", p);
        });
    }

    private static void editOrSend(long chatId, Integer messageId, String text, JSONObject replyMarkup, String parseMode) {
        if (messageId != null) {
            JSONObject p = new JSONObject()
                    .put("chat_id", chatId)
                    .put("message_id", messageId)
                    .put("text", text)
                    .put("disable_web_page_preview", true);
            if (parseMode != null) p.put("parse_mode", parseMode);
            if (replyMarkup != null) p.put("reply_markup", replyMarkup);
            JSONObject res = tgApi("editMessageText", p);
            if (res.optBoolean("ok", false)) return;
        }
        sendMessageAsync(chatId, text, replyMarkup, parseMode);
    }

    private static void answerCallback(String callbackQueryId, String text, boolean alert) {
        JSONObject p = new JSONObject().put("callback_query_id", callbackQueryId);
        if (text != null) p.put("text", text);
        if (alert) p.put("show_alert", true);
        tgApi("answerCallbackQuery", p);
    }

    private static void deleteMessageSafe(long chatId, int messageId) {
        tgApi("deleteMessage", new JSONObject().put("chat_id", chatId).put("message_id", messageId));
    }

    // ==================== معالجة التحديثات والأوامر ====================
    private static void showHome(long chatId, Integer messageId, long uid, boolean edit) {
        m_user_data(uid);
        Map<String, Object> info = meng.info(uid);
        boolean logged = info != null && info.get("token") != null && !String.valueOf(info.get("token")).isEmpty();
        String text;
        if (logged) {
            text = String.format(MWB, escHtml(String.valueOf(info.getOrDefault("mail", ""))));
        } else {
            Map<String, Object> row = m_user_data(uid);
            String status = "قم بـ تسجيل دخول للحساب";
            text = "<b>𖥳︙𝐂𝐏𝐌𝟏 بوت عباس</b>\n\n━━━━━━━━━━━━━━━━━━━\n\n" +
                    "<b>𖥳︙" + status + " 👤: " + mf(row.getOrDefault("referrals", 0)) +
                    "  💎: " + mf(row.getOrDefault("points", 0)) + "</b>";
        }
        JSONObject kb = m_menu(uid);
        if (edit) editOrSend(chatId, messageId, text, kb, "HTML");
        else sendMessageAsync(chatId, text, kb, "HTML");
    }

    private static boolean ensureAccess(long chatId, long uid, String firstName) {
        if (uid == OWNER_ID) return true;
        Map<String, Object> mod = mmod();
        @SuppressWarnings("unchecked")
        Map<String, Object> banned = (Map<String, Object>) mod.get("banned");
        if (banned.containsKey(String.valueOf(uid))) {
            sendMessageAsync(chatId, "<b>🚫 تم حظرك من استخدام البوت.</b>", null, "HTML");
            return false;
        }
        int limit = toInt(mod.get("auto_ban_limit"));
        if (limit > 0) {
            double now = Instant.now().getEpochSecond();
            @SuppressWarnings("unchecked")
            List<Object> evs = (List<Object>) mod.get("events");
            int recentCount = 0;
            for (Object o : evs) {
                if (o instanceof Map<?, ?> e) {
                    if (String.valueOf(uid).equals(String.valueOf(e.get("uid")))
                            && List.of("message", "start").contains(String.valueOf(e.get("action")))
                            && (now - toDouble(e.get("time"))) <= 60.0) {
                        recentCount++;
                    }
                }
            }
            if (recentCount > limit) {
                Map<String, Object> bInfo = new LinkedHashMap<>();
                bInfo.put("name", firstName == null ? "" : firstName);
                bInfo.put("by", "auto");
                bInfo.put("time", now);
                banned.put(String.valueOf(uid), bInfo);
                msj(MMOD, mod);
                m_event(uid, "auto_ban", recentCount + " msgs/min");
                sendMessageAsync(chatId, "<b>🚫 تم حظرك تلقائياً بسبب كثرة الرسائل.</b>", null, "HTML");
                return false;
            }
        }
        Map<String, Object> settings = mgs();
        if (!Boolean.TRUE.equals(settings.getOrDefault("bot_enabled", true))) {
            if (Boolean.TRUE.equals(settings.get("temporary_services_enabled"))) {
                sendMessageAsync(chatId, m_temporary_services_text(), null, "HTML");
                return false;
            }
            String stopTxt = String.valueOf(settings.getOrDefault("stop_text", "البوت متوقف مؤقتاً، حاول لاحقاً."));
            sendMessageAsync(chatId, "<b>" + escHtml(stopTxt) + "</b>", null, "HTML");
            return false;
        }
        Object[] ckRes = mck(uid);
        boolean ok = Boolean.TRUE.equals(ckRes[0]);
        @SuppressWarnings("unchecked")
        List> missing = (List>) ckRes[1];
        if (!ok) {
            sendMessageAsync(chatId, "<b>" + escHtml(m_join_text(missing)) + "</b>", mjk(), "HTML");
            return false;
        }
        return true;
    }

    @SuppressWarnings("unchecked")
    private static void handleCommand(JSONObject msg, String fullText) {
        JSONObject from = msg.optJSONObject("from");
        JSONObject chat = msg.optJSONObject("chat");
        if (from == null || chat == null) return;
        long uid = from.optLong("id", 0L);
        long chatId = chat.optLong("id", 0L);
        int msgId = msg.optInt("message_id", 0);
        String name = (from.optString("first_name", "") + " " + from.optString("last_name", "")).trim();
        String username = from.optString("username", "");

        m_track_chat(chat);
        mau(uid, name, username);

        String cmdPart = fullText.split("\\s+", 2)[0].split("@", 2)[0].toLowerCase(Locale.ROOT);
        String arg = fullText.contains(" ") ? fullText.split("\\s+", 2)[1].trim() : "";

        if ("/admin".equals(cmdPart)) {
            if (uid == OWNER_ID) {
                Map<String, Object> u = mgu();
                Map<String, Object> s = mgs();
                editOrSend(chatId, null, m_admin_text(u, s), m_admin_keyboard(s), "HTML");
            }
            return;
        }

        if ("/start".equals(cmdPart)) {
            m_event(uid, "start", "");
            if (!arg.isEmpty()) {
                if (arg.startsWith("ref_")) {
                    String refId = arg.substring(4).trim();
                    if (refId.matches("\\d+") && Long.parseLong(refId) != uid) {
                        Map<String, Object> users = mgu();
                        Map<String, Object> row = (users.get(String.valueOf(uid)) instanceof Map<?, ?> rm)
                                ? (Map<String, Object>) rm : new LinkedHashMap<>();
                        if (row.get("referrer") == null && users.containsKey(refId)) {
                            row.put("referrer", refId);
                            users.put(String.valueOf(uid), row);
                            msu(users);
                        }
                    }
                } else if (arg.startsWith("gift_")) {
                    String token = arg.substring(5).trim();
                    Object[] gRes = m_gift_claim(token, uid);
                    if (Boolean.TRUE.equals(gRes[0])) {
                        sendMessageAsync(chatId, "<b>🎁 مبروك! تم إضافة " + mf(gRes[1]) + " نقاط إلى رصيدك.</b>", null, "HTML");
                    } else {
                        sendMessageAsync(chatId, "<b>⚠️ " + escHtml(String.valueOf(gRes[1])) + "</b>", null, "HTML");
                    }
                }
            }
            if (!ensureAccess(chatId, uid, from.optString("first_name", ""))) {
                deleteMessageSafe(chatId, msgId);
                return;
            }
            m_reward_referral(uid);
            showHome(chatId, null, uid, false);
            if ("private".equals(chat.optString("type", ""))) {
                deleteMessageSafe(chatId, msgId);
            }
        }
    }

    private static void handleCallback(JSONObject cq) {
        String cqId = cq.optString("id", "");
        JSONObject from = cq.optJSONObject("from");
        JSONObject msg = cq.optJSONObject("message");
        if (from == null || msg == null) return;
        long uid = from.optLong("id", 0L);
        JSONObject chat = msg.optJSONObject("chat");
        long chatId = chat != null ? chat.optLong("id", 0L) : uid;
        int msgId = msg.optInt("message_id", 0);
        String data = cq.optString("data", "");
        String name = (from.optString("first_name", "") + " " + from.optString("last_name", "")).trim();

        if (chat != null) m_track_chat(chat);
        mau(uid, name, from.optString("username", ""));

        if (data.startsWith("ca_") || "owner_back".equals(data)) {
            if (uid != OWNER_ID) {
                answerCallback(cqId, "❌ للادمن", true);
                return;
            }
            handleOwnerCallback(cqId, uid, chatId, msgId, data);
            return;
        }

        if ("do_nothing".equals(data)) {
            answerCallback(cqId, null, false);
            return;
        }

        if ("cpm_check_join".equals(data)) {
            Object[] ck = mck(uid);
            if (Boolean.TRUE.equals(ck[0])) {
                m_reward_referral(uid);
                answerCallback(cqId, "✅ تم التحقق من الاشتراك", true);
                showHome(chatId, msgId, uid, true);
            } else {
                @SuppressWarnings("unchecked")
                List> missing = (List>) ck[1];
                answerCallback(cqId, "⚠️ لم تكمل الاشتراك في جميع القنوات بعد", true);
                editOrSend(chatId, msgId, "<b>" + escHtml(m_join_text(missing)) + "</b>", mjk(), "HTML");
            }
            return;
        }

        if (!ensureAccess(chatId, uid, from.optString("first_name", ""))) {
            answerCallback(cqId, null, false);
            return;
        }

        if ("go_back".equals(data) || "back_services".equals(data)) {
            m_ustate.remove(uid);
            m_utmp.remove(uid);
            answerCallback(cqId, null, false);
            if ("back_services".equals(data)) {
                String sec = m_service_section.getOrDefault(uid, "paid");
                boolean isFree = "free".equals(sec);
                editOrSend(chatId, msgId, isFree ? "<b>𖥳︙الخدمات المجانية</b>" : "<b>𖥳︙خدمات CPM1</b>",
                        isFree ? m_free_services() : m_services(), "HTML");
                return;
            }
            m_service_section.remove(uid);
            showHome(chatId, msgId, uid, true);
            return;
        }

        if ("menu_services".equals(data)) {
            m_service_section.put(uid, "paid");
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId, "<b>𖥳︙خدمات CPM1</b>\n\n<b>𖥳︙اختر الخدمة المطلوبة:</b>", m_services(), "HTML");
            return;
        }

        if ("menu_free".equals(data)) {
            m_service_section.put(uid, "free");
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId, "<b>𖥳︙الخدمات المجانية</b>\n\n<b>𖥳︙اختر الخدمة المطلوبة:</b>", m_free_services(), "HTML");
            return;
        }

        if ("menu_referral".equals(data)) {
            JSONObject me = tgApi("getMe", null).optJSONObject("result");
            String botUser = me != null ? me.optString("username", "bot") : "bot";
            String link = m_referral_link(uid, botUser);
            Map<String, Object> row = m_user_data(uid);
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId,
                    "<b>🔗 رابط الدعوة الخاص بك</b>\n\n<code>" + escHtml(link) + "</code>\n\n" +
                            "<b>👤 عدد الدعوات الناجحة:</b> " + mf(row.getOrDefault("referrals", 0)) +
                            "\n<b>💎 رصيد النقاط:</b> " + mf(row.getOrDefault("points", 0)),
                    m_back(), "HTML");
            return;
        }

        if ("show_points".equals(data)) {
            Map<String, Object> row = m_user_data(uid);
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId,
                    "<b>💎 نقاطي</b>\n\n<b>💎 رصيدك الحالي:</b> " + mf(row.getOrDefault("points", 0)) +
                            "\n<b>👤 إجمالي الدعوات:</b> " + mf(row.getOrDefault("referrals", 0)),
                    m_back(), "HTML");
            return;
        }

        if ("daily_gift_claim".equals(data)) {
            Object[] dg = m_daily_gift_claim(uid);
            if (Boolean.TRUE.equals(dg[0])) {
                answerCallback(cqId, "🎁 تم استلام هديتك اليومية (+1 نقطة)", true);
                editOrSend(chatId, msgId,
                        "<b>🎁 تم إضافة 1 نقطة إلى رصيدك.\n💎 رصيدك الحالي: " + mf(dg[2]) + "</b>",
                        m_back(), "HTML");
            } else {
                answerCallback(cqId, "⏳ متبقي على الهدية القادمة: " + m_daily_gift_time_text((Long) dg[1]), true);
            }
            return;
        }

        if ("services_usage_help".equals(data)) {
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId,
                    "<b>❓ شرح استخدام الخدمات</b>\n\n" +
                            "1️⃣ سجل الدخول بحساب اللعبة (البريد الإلكتروني وكلمة المرور).\n" +
                            "2️⃣ اختر الخدمة المطلوبة من القائمة.\n" +
                            "3️⃣ تأكد من إغلاق اللعبة أثناء التعديل ثم افتحها لمشاهدة النتيجة.",
                    m_back(), "HTML");
            return;
        }

        if ("go_login".equals(data)) {
            m_ustate.put(uid, "login_email");
            m_utmp.remove(uid);
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId, "<b>🔑 تسجيل دخول</b>\n\n<b>أرسل البريد الإلكتروني لحسابك:</b>", m_back(), "HTML");
            return;
        }

        if ("go_profile".equals(data)) {
            Map<String, Object> info = meng.info(uid);
            if (info == null || info.get("token") == null || String.valueOf(info.get("token")).isEmpty()) {
                answerCallback(cqId, "يجب تسجيل الدخول أولاً", true);
                return;
            }
            meng.pull(uid, true);
            Map<String, Object> rec = meng.gp(uid, String.valueOf(info.getOrDefault("mail", "")));
            int cars = 0;
            if (rec.get("carIDnStatus") instanceof Map<?, ?> csm && csm.get("carGeneratedIDs") instanceof List<?> cl) {
                cars = cl.size();
            }
            int friends = (rec.get("FriendsID") instanceof List<?> fl) ? fl.size() : 0;
            int levels = 0;
            if (rec.get("LevelsDoneTime") instanceof List<?> ll) {
                for (Object o : ll) if (toDouble(o) > 0) levels++;
            }
            String body = String.format(MI,
                    escHtml(String.valueOf(rec.getOrDefault("Name", "غير متوفر"))),
                    escHtml(String.valueOf(info.getOrDefault("fuid", "غير متوفر"))),
                    mf(rec.getOrDefault("money", 0)),
                    mf(rec.getOrDefault("coin", 0)),
                    mf(cars),
                    mf(friends),
                    mf(levels));
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId, body, m_back(), "HTML");
            return;
        }

        if ("bulk_accounts".equals(data)) {
            if (!m_is_bulk_admin(uid)) {
                answerCallback(cqId, "غير مصرح لك", true);
                return;
            }
            m_ustate.put(uid, "multi_count");
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId, "<b>📦 الحسابات الجماعية</b>\n\n<b>أرسل عدد الحسابات المطلوب إنشاؤها (حتى 10000):</b>", m_back(), "HTML");
            return;
        }

        Map<String, String[]> prompts = Map.of(
                "go_email", new String[]{"custom_email", "📧 أرسل البريد الإلكتروني الجديد:"},
                "go_pass", new String[]{"custom_pass", "🔐 أرسل كلمة المرور الجديدة (6 أحرف فأكثر):"},
                "go_name", new String[]{"custom_name", "✏️ أرسل الاسم الجديد للاعب:"},
                "go_id", new String[]{"custom_id", "🆔 أرسل الآيدي الجديد (localID):"},
                "go_money_custom", new String[]{"custom_money", "💰 أرسل مبلغ الفلوس المطلوب (الحد الأقصى " + mf(COM) + "):"},
                "go_coin_custom", new String[]{"custom_coin", "💎 أرسل عدد الكوينز المطلوب (الحد الأقصى " + mf(COC) + "):"}
        );
        if (prompts.containsKey(data)) {
            if (!m_service_can_start(uid)) {
                answerCallback(cqId, "رصيد نقاطك غير كافٍ", true);
                return;
            }
            String[] pr = prompts.get(data);
            m_ustate.put(uid, pr[0]);
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId, "<b>" + escHtml(pr[1]) + "</b>", m_service_back(), "HTML");
            return;
        }

        if (data.startsWith("do_")) {
            answerCallback(cqId, null, false);
            runServiceAction(cqId, uid, chatId, msgId, data);
            return;
        }

        answerCallback(cqId, null, false);
    }

    private static void runServiceAction(String cqId, long uid, long chatId, int msgId, String action) {
        boolean freeAtStart = m_service_free(uid);
        if (!m_service_can_start(uid)) {
            answerCallback(cqId, "رصيد نقاطك غير كافٍ. ادعُ أصدقاء أو اطلب هدية يومية.", true);
            return;
        }
        Map<String, Object> res;
        String okMsg;
        String failPrefix;
        String evName;

        switch (action) {
            case "do_king_rank" -> {
                res = meng.rank(uid);
                okMsg = "<b>👑 تم تفعيل رتبة الملك بنجاح.</b>";
                failPrefix = "❌ فشل تفعيل رتبة الملك: ";
                evName = "service_king_rank";
            }
            case "do_coin_500k" -> {
                res = meng.gc(uid, CC);
                okMsg = "<b>🪙 تم إضافة " + mf(CC) + " كوينز بنجاح.</b>";
                failPrefix = "❌ فشل إضافة الكوينز: ";
                evName = "service_coin_500k";
            }
            case "do_money_50m" -> {
                res = meng.gm(uid, CM);
                okMsg = "<b>💰 تم إضافة " + mf(CM) + " $ بنجاح.</b>";
                failPrefix = "❌ فشل إضافة الفلوس: ";
                evName = "service_money_50m";
            }
            case "do_all_levels" -> {
                res = meng.allLevels(uid);
                okMsg = "<b>🏆 تم فتح جميع المستويات (" + res.getOrDefault("levels", 81) + ") بنجاح.</b>";
                failPrefix = "❌ فشل فتح المستويات: ";
                evName = "service_all_levels";
            }
            case "do_reset_levels" -> {
                res = meng.resetLevels(uid);
                okMsg = "<b>📉 تم تصفير المستويات بنجاح.</b>";
                failPrefix = "❌ فشل تصفير المستويات: ";
                evName = "service_reset_levels";
            }
            case "do_w16" -> {
                res = meng.w16(uid);
                okMsg = "<b>🏎️ تم فتح جميع المحركات بنجاح.</b>";
                failPrefix = "❌ فشل فتح المحركات: ";
                evName = "service_w16";
            }
            case "do_horns" -> {
                res = meng.horns(uid);
                okMsg = "<b>📯 تم فتح جميع الأبواق بنجاح.</b>";
                failPrefix = "❌ فشل فتح الأبواق: ";
                evName = "service_horns";
            }
            case "do_smoke" -> {
                res = meng.smoke(uid);
                okMsg = "<b>💨 تم فتح جميع الدخان بنجاح.</b>";
                failPrefix = "❌ فشل فتح الدخان: ";
                evName = "service_smoke";
            }
            case "do_fix" -> {
                res = meng.fix(uid);
                okMsg = "<b>🛠 تم إصلاح الحساب بنجاح (القيم المعدلة: " + res.getOrDefault("fixed", 0) + ").</b>";
                failPrefix = "❌ فشل إصلاح الحساب: ";
                evName = "service_fix";
            }
            case "do_all_emotes" -> {
                res = meng.ue(uid);
                okMsg = "<b>🎭 تم فتح جميع الحركات والملصقات بنجاح.</b>";
                failPrefix = "❌ فشل فتح الحركات: ";
                evName = "service_emotes";
            }
            case "do_fuel" -> {
                res = meng.fuel(uid);
                okMsg = "<b>⛽ تم تفعيل الوقود اللانهائي بنجاح.</b>";
                failPrefix = "❌ فشل تفعيل الوقود: ";
                evName = "service_fuel";
            }
            case "do_dmg" -> {
                res = meng.dmg(uid);
                okMsg = "<b>🛡️ تم إلغاء الضرر بنجاح.</b>";
                failPrefix = "❌ فشل إلغاء الضرر: ";
                evName = "service_dmg";
            }
            case "do_create_acc" -> {
                editOrSend(chatId, msgId, "<b>⏳ جارٍ إنشاء حساب جديد...</b>", null, "HTML");
                res = _fgf();
                if (Boolean.TRUE.equals(res.get("ok"))) {
                    @SuppressWarnings("unchecked")
                    Map<String, Object> acc = (Map<String, Object>) res.get("account");
                    okMsg = "<b>🎫 تم إنشاء الحساب بنجاح</b>\n\n" +
                            "<b>📧 البريد:</b> <code>" + escHtml(String.valueOf(acc.get("email"))) + "</code>\n" +
                            "<b>🔐 كلمة السر:</b> <code>" + escHtml(String.valueOf(acc.get("password"))) + "</code>\n" +
                            "<b>💰 الفلوس:</b> " + mf(acc.get("money")) + " $\n" +
                            "<b>💎 الكوينز:</b> " + mf(acc.get("coin"));
                } else {
                    okMsg = "";
                }
                failPrefix = "❌ فشل إنشاء الحساب: ";
                evName = "service_create_acc";
            }
            default -> {
                return;
            }
        }

        if (Boolean.TRUE.equals(res.get("ok"))) {
            m_service_charge(uid, freeAtStart);
            m_event(uid, evName, "ok");
            editOrSend(chatId, msgId, m_service_result(uid, okMsg), m_service_back(), "HTML");
        } else {
            editOrSend(chatId, msgId, "<b>" + failPrefix + escHtml(String.valueOf(res.get("err"))) + "</b>", m_service_back(), "HTML");
        }
    }

    @SuppressWarnings("unchecked")
    private static void handleOwnerCallback(String cqId, long uid, long chatId, int msgId, String data) {
        Map<String, Object> s = mgs();
        Map<String, Object> st = mlj(MAS, new LinkedHashMap<>());
        st.remove(String.valueOf(uid));
        st.remove("acc_common_pass_" + uid);
        msj(MAS, st);

        if ("ca_multi_stop".equals(data)) {
            Map<String, Boolean> job = m_multi_jobs.get(uid);
            if (job != null) {
                job.put("stop", true);
                answerCallback(cqId, "⏹ جارٍ إيقاف الإنشاء بعد الحساب الحالي", false);
            } else {
                answerCallback(cqId, "لا توجد عملية إنشاء نشطة", true);
            }
            return;
        }
        if ("ca_create_multi".equals(data)) {
            m_ustate.put(uid, "multi_count");
            m_utmp.remove(uid);
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId,
                    "𖥳︙أرسل عدد الحسابات التي تريد إنشاءها.\n\n𖥳︙الحد الأقصى 10000 حساب.\n𖥳︙حتى 50 حساباً تظهر هنا، وأكثر من 50 تُرسل بملف TXT.",
                    m_service_back(), null);
            return;
        }
        if ("ca_free_trial_start".equals(data)) {
            long rem = m_trial_remaining();
            if (rem > 0) {
                answerCallback(cqId, "التجربة المجانية مفعلة بالفعل: " + (rem / 60) + " دقيقة متبقية", true);
            } else {
                s.put("free_trial_until", (double) Instant.now().getEpochSecond() + 30 * 60);
                mss(s);
                answerCallback(cqId, "🎁 تم تفعيل التجربة المجانية لجميع المستخدمين لمدة 30 دقيقة", true);
            }
            editOrSend(chatId, msgId, m_admin_text(mgu(), s), m_admin_keyboard(s), "HTML");
            return;
        }
        if ("ca_free_trial_stop".equals(data)) {
            s.put("free_trial_until", 0);
            mss(s);
            answerCallback(cqId, "⛔ تم تعطيل التجربة المجانية", true);
            editOrSend(chatId, msgId, m_admin_text(mgu(), s), m_admin_keyboard(s), "HTML");
            return;
        }
        if ("ca_temp_services_on".equals(data) || "ca_temp_services_off".equals(data)) {
            boolean enabled = "ca_temp_services_on".equals(data);
            s.put("temporary_services_enabled", enabled);
            mss(s);
            answerCallback(cqId, enabled ? "تم تفعيل الخدمات المؤقتة" : "تم تعطيل الخدمات المؤقتة", true);
            editOrSend(chatId, msgId, m_admin_text(mgu(), s), m_admin_keyboard(s), "HTML");
            return;
        }
        if ("ca_points".equals(data)) {
            Map<String, Object> users = mgu();
            long total = 0L;
            for (Object v : users.values()) {
                if (v instanceof Map<?, ?> rm) total += toLong(rm.get("points"));
            }
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId, "<b>𖥳︙مجموع نقاط جميع المستخدمين: " + mf(total) + "</b>",
                    markup(List.of(List.of(btn("رجوع", "ca_owner_home", null)))), "HTML");
            return;
        }
        if ("ca_points_reset".equals(data)) {
            Map<String, Object> users = mgu();
            for (Object v : users.values()) {
                if (v instanceof Map<?, ?> rm) ((Map<String, Object>) rm).put("points", 0L);
            }
            msu(users);
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId, "𖥳︙تم تصفير نقاط جميع المستخدمين بنجاح.\nعدد المستخدمين: " + users.size(),
                    markup(List.of(List.of(btn("رجوع", "ca_owner_home", null)))), null);
            return;
        }
        if ("ca_points_all_add".equals(data)) {
            st.put(String.valueOf(uid), "points_all_add");
            msj(MAS, st);
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId, "𖥳︙أرسل عدد النقاط المراد إضافتها لكل المستخدمين.",
                    markup(List.of(List.of(btn("رجوع", "ca_owner_home", null)))), null);
            return;
        }
        if ("ca_gift_create".equals(data)) {
            st.put(String.valueOf(uid), "gift_points");
            msj(MAS, st);
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId, "𖥳︙قم بـ وضع عدد النقاط المراد الحصول عليها لكل شخص\n\n━━━━━━━━━━━━━━━━━━━\n\n𖥳︙مثال: 5 لكل شخص",
                    markup(List.of(List.of(btn("رجوع", "ca_owner_home", null)))), null);
            return;
        }
        if ("ca_users".equals(data)) {
            Map<String, Object> users = mgu();
            double cutoff = Instant.now().getEpochSecond() - 86400.0;
            int newUsers = 0;
            for (Object v : users.values()) {
                if (v instanceof Map<?, ?> rm && toDouble(rm.get("joined")) >= cutoff) newUsers++;
            }
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId,
                    "<b>𖥳︙إحصائيات المستخدمين</b>\n\nإجمالي المستخدمين: " + users.size() +
                            "\nالمستخدمين الجدد: " + newUsers + "\nالمحظورين: " + m_blocked_count(),
                    markup(List.of(
                            List.of(btn("تحديث", "ca_users", null)),
                            List.of(btn("رجوع", "ca_owner_home", null))
                    )), "HTML");
            return;
        }
        if ("ca_stats".equals(data)) {
            Map<String, Object> users = mgu();
            List<Object> evs = (List<Object>) mmod().getOrDefault("events", List.of());
            double now = Instant.now().getEpochSecond();
            double day = now - 86400.0;
            double week = now - 7 * 86400.0;
            double month = now - 30 * 86400.0;
            Set<String> activeAll = new HashSet<>(), activeDay = new HashSet<>(), activeWeek = new HashSet<>(), activeMonth = new HashSet<>();
            int newToday = 0;
            for (Object o : evs) {
                if (o instanceof Map<?, ?> e) {
                    String act = String.valueOf(e.get("action"));
                    double t = toDouble(e.get("time"));
                    String uIdStr = String.valueOf(e.get("uid"));
                    if ("message".equals(act) || "start".equals(act)) {
                        activeAll.add(uIdStr);
                        if (t >= day) activeDay.add(uIdStr);
                        if (t >= week) activeWeek.add(uIdStr);
                        if (t >= month) activeMonth.add(uIdStr);
                    }
                    if ("new_user".equals(act) && t >= day) newToday++;
                }
            }
            int refJoins = 0;
            for (Object v : users.values()) {
                if (v instanceof Map<?, ?> rm && rm.get("referrer") != null) refJoins++;
            }
            String body = "<b>إجمالي المستخدمين:</b> " + users.size() + "\n" +
                    "<b>مستخدمين جدد:</b> " + newToday + "\n" +
                    "<b>تم حظر البوت:</b> " + m_blocked_count() + "\n" +
                    "<b>المستخدمين النشطين داخل البوت:</b> " + activeAll.size() + "\n" +
                    "<b>مستخدمين اليوم:</b> " + activeDay.size() + "\n" +
                    "<b>مستخدمين الاسبوع هاذا:</b> " + activeWeek.size() + "\n" +
                    "<b>مستخدمين الشهر كامل:</b> " + activeMonth.size() + "\n" +
                    "<b>دعوات الانضمام:</b> " + refJoins;
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId, body, markup(List.of(
                    List.of(btn("تحديث", "ca_stats", null)),
                    List.of(btn("رجوع", "ca_owner_home", null))
            )), "HTML");
            return;
        }
        if ("ca_load".equals(data)) {
            List<Object> evs = (List<Object>) mmod().getOrDefault("events", List.of());
            double cutoff = Instant.now().getEpochSecond() - 300.0;
            int total5m = 0, starts = 0, msgs = 0, svcs = 0;
            for (Object o : evs) {
                if (o instanceof Map<?, ?> e && toDouble(e.get("time")) >= cutoff) {
                    total5m++;
                    String act = String.valueOf(e.get("action"));
                    if ("start".equals(act)) starts++;
                    else if ("message".equals(act)) msgs++;
                    else if (act.startsWith("service")) svcs++;
                }
            }
            String body = "<b>𖥳︙مؤشرات ضغط البوت — آخر 5 دقائق</b>\n\n" +
                    "𖥳︙الأحداث المسجلة: " + total5m + "\n𖥳︙بدء الاستخدام: " + starts +
                    "\n𖥳︙الرسائل: " + msgs + "\n𖥳︙أحداث الخدمات المسجلة: " + svcs;
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId, body, markup(List.of(
                    List.of(btn("تحديث", "ca_load", null)),
                    List.of(btn("رجوع", "ca_owner_home", null))
            )), "HTML");
            return;
        }
        if ("ca_anomaly_scan".equals(data)) {
            List<Object> evs = (List<Object>) mmod().getOrDefault("events", List.of());
            double cutoff = Instant.now().getEpochSecond() - 3600.0;
            Map<String, Integer> counts = new HashMap<>();
            int checked = 0;
            for (Object o : evs) {
                if (o instanceof Map<?, ?> e && toDouble(e.get("time")) >= cutoff) {
                    checked++;
                    String act = String.valueOf(e.get("action"));
                    if (List.of("referral_reward", "gift_claim", "points_adjust").contains(act)) {
                        String uIdStr = String.valueOf(e.get("uid"));
                        counts.put(uIdStr, counts.getOrDefault(uIdStr, 0) + 1);
                    }
                }
            }
            List<String> flagged = new ArrayList<>();
            for (Map.Entry<String, Integer> entry : counts.entrySet()) {
                if (entry.getValue() >= 8) {
                    flagged.add("𖥳︙المستخدم <code>" + entry.getKey() + "</code> — " + entry.getValue() + " أحداث نقاط");
                }
            }
            String body = "<b>𖥳︙نتيجة فحص سجل النقاط خلال آخر ساعة</b>\n\n" +
                    "𖥳︙الأحداث المفحوصة: " + checked + "\n𖥳︙حالات تحتاج مراجعة: " + flagged.size() + "\n" +
                    (flagged.isEmpty() ? "\n𖥳︙لم تظهر أنماط متكررة تتجاوز حد المراجعة." : "\n" + String.join("\n", flagged));
            answerCallback(cqId, "اكتمل الفحص", false);
            editOrSend(chatId, msgId, body, markup(List.of(
                    List.of(btn("تحديث الفحص", "ca_anomaly_scan", null)),
                    List.of(btn("رجوع", "ca_owner_home", null))
            )), "HTML");
            return;
        }
        if ("ca_backup".equals(data)) {
            byte[] b = m_backup_python_bytes();
            answerCallback(cqId, "تم تجهيز النسخة الاحتياطية", false);
            sendMessageAsync(chatId,
                    "<b>💾 تم تجهيز النسخة الاحتياطية</b>\n\nحجم ملف النسخة الاحتياطية: " + b.length + " بايت.\n<code>" +
                            escHtml(new String(Arrays.copyOf(b, Math.min(b.length, 350)), StandardCharsets.UTF_8)) + "...</code>",
                    markup(List.of(List.of(btn("رجوع", "ca_owner_home", null)))), "HTML");
            return;
        }
        if ("ca_search".equals(data)) {
            st.put(String.valueOf(uid), "search_user");
            msj(MAS, st);
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId, "𖥳︙بحث عن مستخدم\n\n⌁ ︙أرسل آيدي المستخدم للبحث عنه:",
                    markup(List.of(List.of(btn("رجوع", "ca_owner_home", null)))), null);
            return;
        }
        if ("ca_owner_home".equals(data)) {
            m_ustate.remove(uid);
            m_utmp.remove(uid);
            answerCallback(cqId, null, false);
            editOrSend(chatId, msgId, m_admin_text(mgu(), s), m_admin_keyboard(s), "HTML");
            return;
        }
        answerCallback(cqId, "تم استلام الأمر", false);
    }

    @SuppressWarnings("unchecked")
    private static void handleOwnerTextState(long uid, long chatId, String text) {
        Map<String, Object> st = mlj(MAS, new LinkedHashMap<>());
        String state = (String) st.get(String.valueOf(uid));
        if (state == null) return;

        Runnable clear = () -> {
            st.remove(String.valueOf(uid));
            st.remove("acc_common_pass_" + uid);
            msj(MAS, st);
        };

        if ("gift_points".equals(state)) {
            if (!text.matches("\\d+") || Integer.parseInt(text) <= 0) {
                sendMessageAsync(chatId, "❌ أرسل رقماً موجباً للنقاط.", null, null);
                return;
            }
            st.put("gift_pts_tmp", Integer.parseInt(text));
            st.put(String.valueOf(uid), "gift_limit");
            msj(MAS, st);
            sendMessageAsync(chatId, "𖥳︙الآن أرسل عدد الأشخاص المسموح لهم باستلام الهدية:", null, null);
            return;
        }
        if ("gift_limit".equals(state)) {
            if (!text.matches("\\d+") || Integer.parseInt(text) <= 0) {
                sendMessageAsync(chatId, "❌ أرسل رقماً موجباً لعدد الأشخاص.", null, null);
                return;
            }
            int pts = Math.max(1, toInt(st.get("gift_pts_tmp")));
            int lim = Integer.parseInt(text);
            byte[] tokBytes = new byte[6];
            _RNG.nextBytes(tokBytes);
            String token = Base64.getUrlEncoder().withoutPadding().encodeToString(tokBytes);
            Map<String, Object> gifts = m_gifts();
            Map<String, Object> gMap = (Map<String, Object>) gifts.get("gifts");
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("points", pts);
            item.put("limit", lim);
            item.put("claimed", new ArrayList<>());
            item.put("created", (double) Instant.now().getEpochSecond());
            item.put("expires", (double) Instant.now().getEpochSecond() + 86400.0);
            gMap.put(token, item);
            gifts.put("gifts", gMap);
            msj(MGIFT, gifts);
            clear.run();
            st.remove("gift_pts_tmp");
            msj(MAS, st);
            JSONObject me = tgApi("getMe", null).optJSONObject("result");
            String botUser = me != null ? me.optString("username", "bot") : "bot";
            String gLink = "https://t.me/" + botUser + "?start=gift_" + token;
            sendMessageAsync(chatId,
                    "<b>🎁 تم إنشاء رابط هدية</b>\n\n<b>💎 النقاط لكل شخص:</b> " + pts +
                            "\n<b>👥 الحد الأقصى:</b> " + lim + "\n<b>🔗 الرابط:</b>\n<code>" + escHtml(gLink) + "</code>",
                    null, "HTML");
            return;
        }
        if ("points_all_add".equals(state)) {
            if (!text.matches("-?\\d+")) {
                sendMessageAsync(chatId, "❌ أرسل رقماً صحيحاً.", null, null);
                return;
            }
            long amt = Long.parseLong(text);
            Map<String, Object> users = mgu();
            for (Object v : users.values()) {
                if (v instanceof Map<?, ?> rm) {
                    Map<String, Object> m = (Map<String, Object>) rm;
                    m.put("points", Math.max(0L, toLong(m.get("points")) + amt));
                }
            }
            msu(users);
            clear.run();
            sendMessageAsync(chatId, "✅ تم تعديل نقاط جميع المستخدمين (" + users.size() + " مستخدم) بمقدار " + amt + ".", null, null);
            return;
        }
        if ("search_user".equals(state)) {
            String target = text.trim();
            Map<String, Object> users = mgu();
            if (!(users.get(target) instanceof Map<?, ?> rowObj)) {
                sendMessageAsync(chatId, "❌ لم يتم العثور على المستخدم.", null, null);
                return;
            }
            Map<String, Object> row = (Map<String, Object>) rowObj;
            clear.run();
            sendMessageAsync(chatId,
                    "<b>👤 معلومات المستخدم</b>\n\n<b>الآيدي:</b> <code>" + escHtml(target) + "</code>" +
                            "\n<b>الاسم:</b> " + escHtml(String.valueOf(row.getOrDefault("name", "غير متوفر"))) +
                            "\n<b>النقاط:</b> " + mf(row.getOrDefault("points", 0)) +
                            "\n<b>الدعوات:</b> " + mf(row.getOrDefault("referrals", 0)),
                    markup(List.of(List.of(btn("رجوع", "ca_owner_home", null)))), "HTML");
        }
    }

    private static void handleMessage(JSONObject msg) {
        JSONObject from = msg.optJSONObject("from");
        JSONObject chat = msg.optJSONObject("chat");
        if (from == null || chat == null) return;
        long uid = from.optLong("id", 0L);
        long chatId = chat.optLong("id", 0L);
        String name = (from.optString("first_name", "") + " " + from.optString("last_name", "")).trim();

        m_track_chat(chat);
        mau(uid, name, from.optString("username", ""));

        String text = msg.optString("text", "").trim();
        String caption = msg.optString("caption", "").trim();
        m_event(uid, "message", (text.isEmpty() ? caption : text).substring(0, Math.min(50, (text.isEmpty() ? caption : text).length())));

        if (text.startsWith("/")) {
            handleCommand(msg, text);
            return;
        }

        if (uid == OWNER_ID && !text.isEmpty()) {
            Map<String, Object> st = mlj(MAS, new LinkedHashMap<>());
            if (st.containsKey(String.valueOf(uid))) {
                handleOwnerTextState(uid, chatId, text);
                return;
            }
        }

        if (!ensureAccess(chatId, uid, from.optString("first_name", ""))) {
            return;
        }

        String state = m_ustate.get(uid);
        if (state == null) return;

        if ("multi_count".equals(state)) {
            if (!text.matches("\\d+") || Integer.parseInt(text) <= 0) {
                sendMessageAsync(chatId, "❌ أرسل رقماً صحيحاً أكبر من 0.", null, null);
                return;
            }
            m_ustate.remove(uid);
            int count = Math.max(1, Math.min(Integer.parseInt(text), 10000));
            _WORKERS.submit(() -> {
                Map<String, Boolean> job = new ConcurrentHashMap<>();
                job.put("stop", false);
                m_multi_jobs.put(uid, job);
                List> created = new ArrayList<>();
                int failed = 0;
                for (int i = 1; i <= count; i++) {
                    if (Boolean.TRUE.equals(job.get("stop"))) break;
                    Map<String, Object> r = _fgf();
                    if (Boolean.TRUE.equals(r.get("ok")) && r.get("account") instanceof Map<?, ?> am) {
                        @SuppressWarnings("unchecked")
                        Map<String, Object> acc = (Map<String, Object>) am;
                        created.add(acc);
                    } else {
                        failed++;
                    }
                }
                m_multi_jobs.remove(uid);
                if (created.isEmpty()) {
                    sendMessageAsync(chatId, "❌ لم يتم إنشاء أي حساب. فشل: " + failed, null, null);
                    return;
                }
                StringBuilder sb = new StringBuilder("✅ تم إنشاء " + created.size() + " حساب (فشل: " + failed + "):\n\n");
                int limitShow = Math.min(created.size(), 50);
                for (int i = 0; i < limitShow; i++) {
                    Map<String, Object> a = created.get(i);
                    sb.append(i + 1).append(". ").append(a.get("email")).append(" | ").append(a.get("password")).append("\n");
                }
                sendMessageAsync(chatId, sb.toString(), null, null);
            });
            return;
        }

        if ("login_email".equals(state)) {
            if (!text.contains("@") || !text.contains(".")) {
                sendMessageAsync(chatId, "❌ أرسل بريداً إلكترونياً صالحاً.", null, null);
                return;
            }
            Map<String, Object> tmp = new LinkedHashMap<>();
            tmp.put("email", text);
            m_utmp.put(uid, tmp);
            m_ustate.put(uid, "login_pass");
            sendMessageAsync(chatId, "<b>🔐 أرسل كلمة المرور للحساب:</b>", null, "HTML");
            return;
        }

        if ("login_pass".equals(state)) {
            Map<String, Object> tmp = m_utmp.getOrDefault(uid, Map.of());
            String email = String.valueOf(tmp.getOrDefault("email", ""));
            m_ustate.remove(uid);
            m_utmp.remove(uid);
            sendMessageAsync(chatId, "<b>⏳ جارٍ تسجيل الدخول...</b>", null, "HTML");
            Map<String, Object> res = meng.login(email, text);
            if (Boolean.TRUE.equals(res.get("ok"))) {
                meng.store(
                        uid,
                        String.valueOf(res.get("token")),
                        email,
                        text,
                        String.valueOf(res.getOrDefault("refresh", "")),
                        String.valueOf(res.getOrDefault("fuid", ""))
                );
                meng.pull(uid, true);
                m_event(uid, "login", "ok");
                sendMessageAsync(chatId, String.format(MWB, escHtml(email)), m_menu(uid), "HTML");
            } else {
                sendMessageAsync(chatId, "<b>❌ فشل تسجيل الدخول: " + escHtml(String.valueOf(res.get("err"))) + "</b>", m_wk(), "HTML");
            }
            return;
        }

        boolean freeAtStart = m_service_free(uid);
        if (!m_service_can_start(uid)) {
            m_ustate.remove(uid);
            sendMessageAsync(chatId, "❌ رصيد نقاطك غير كافٍ.", null, null);
            return;
        }
        m_ustate.remove(uid);

        Map<String, Object> opRes = null;
        String successText = null;
        String errPrefix = "❌ فشل تنفيذ الخدمة: ";

        switch (state) {
            case "custom_email" -> {
                opRes = meng.ce(uid, text);
                successText = "<b>📧 تم تغيير البريد إلى: <code>" + escHtml(text) + "</code></b>";
                errPrefix = "❌ فشل تغيير البريد: ";
            }
            case "custom_pass" -> {
                if (text.length() < 6) {
                    sendMessageAsync(chatId, "<b>❌ كلمة المرور يجب أن تكون 6 أحرف أو أكثر.</b>", m_service_back(), "HTML");
                    return;
                }
                opRes = meng.cp(uid, text);
                successText = "<b>🔐 تم تغيير كلمة المرور بنجاح.</b>";
                errPrefix = "❌ فشل تغيير كلمة المرور: ";
            }
            case "custom_name" -> {
                opRes = meng.sn(uid, text);
                successText = "<b>✏️ تم تغيير الاسم إلى: <code>" + escHtml(text) + "</code></b>";
                errPrefix = "❌ فشل تغيير الاسم: ";
            }
            case "custom_id" -> {
                opRes = meng.sid(uid, text);
                successText = "<b>🆔 تم تغيير الآيدي إلى: <code>" + escHtml(text) + "</code></b>";
                errPrefix = "❌ فشل تغيير الآيدي: ";
            }
            case "custom_money" -> {
                String digits = text.replaceAll("[^\\d]", "");
                if (digits.isEmpty()) {
                    sendMessageAsync(chatId, "<b>❌ أرسل رقماً صحيحاً للفلوس.</b>", m_service_back(), "HTML");
                    return;
                }
                long amt = Math.min(Long.parseLong(digits), COM);
                opRes = meng.gm(uid, amt);
                successText = "<b>💰 تم تعديل الفلوس إلى: " + mf(amt) + " $</b>";
                errPrefix = "❌ فشل تعديل الفلوس: ";
            }
            case "custom_coin" -> {
                String digits = text.replaceAll("[^\\d]", "");
                if (digits.isEmpty()) {
                    sendMessageAsync(chatId, "<b>❌ أرسل رقماً صحيحاً للكوينز.</b>", m_service_back(), "HTML");
                    return;
                }
                long amt = Math.min(Long.parseLong(digits), COC);
                opRes = meng.gc(uid, amt);
                successText = "<b>💎 تم تعديل الكوينز إلى: " + mf(amt) + "</b>";
                errPrefix = "❌ فشل تعديل الكوينز: ";
            }
        }

        if (opRes != null) {
            if (Boolean.TRUE.equals(opRes.get("ok"))) {
                m_service_charge(uid, freeAtStart);
                sendMessageAsync(chatId, m_service_result(uid, successText), m_service_back(), "HTML");
            } else {
                sendMessageAsync(chatId, "<b>" + errPrefix + escHtml(String.valueOf(opRes.get("err"))) + "</b>", m_service_back(), "HTML");
            }
        }
    }

    // ==================== حلقة التشغيل الرئيسية (Long Polling) ====================
    public static void main(String[] args) {
        if (TK_M == null || !TK_M.contains(":") || TK_M.startsWith("PUT_")) {
            throw new IllegalStateException("يرجى وضع توكن البوت الصحيح في TK_M.");
        }
        logInfo("Starting CPM Bot (Java)...");
        long offset = 0L;
        AtomicBoolean running = new AtomicBoolean(true);

        while (running.get()) {
            try {
                String url = "https://api.telegram.org/bot" + TK_M + "/getUpdates?timeout=25&offset=" + offset;
                HttpRequest req = HttpRequest.newBuilder().uri(URI.create(url)).timeout(Duration.ofSeconds(35)).GET().build();
                HttpResponse<String> resp = HTTP.send(req, HttpResponse.BodyHandlers.ofString());
                JSONObject body = new JSONObject(resp.body());
                if (!body.optBoolean("ok", false)) {
                    Thread.sleep(1500L);
                    continue;
                }
                JSONArray updates = body.optJSONArray("result");
                if (updates == null) continue;
                for (int i = 0; i < updates.length(); i++) {
                    JSONObject upd = updates.optJSONObject(i);
                    if (upd == null) continue;
                    long updId = upd.optLong("update_id", 0L);
                    if (updId >= offset) offset = updId + 1L;

                    if (upd.has("message")) {
                        JSONObject m = upd.optJSONObject("message");
                        if (m != null) _WORKERS.submit(() -> handleMessage(m));
                    } else if (upd.has("callback_query")) {
                        JSONObject cq = upd.optJSONObject("callback_query");
                        if (cq != null) _WORKERS.submit(() -> handleCallback(cq));
                    } else if (upd.has("my_chat_member")) {
                        JSONObject mcm = upd.optJSONObject("my_chat_member");
                        if (mcm != null && mcm.has("chat")) m_track_chat(mcm.optJSONObject("chat"));
                    }
                }
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
                running.set(false);
            } catch (Exception e) {
                logError("Polling error", e);
                try {
                    Thread.sleep(2000L);
                } catch (InterruptedException ignored) {
                    Thread.currentThread().interrupt();
                    running.set(false);
                }
            }
        }
    }
}
