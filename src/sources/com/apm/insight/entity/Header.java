package com.apm.insight.entity;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.apm.insight.C0790i;
import com.apm.insight.p020l.C0827p;
import com.apm.insight.p020l.C0828q;
import com.apm.insight.runtime.C0875s;
import com.ironsource.environment.globaldata.C6894a;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class Header {

    /* renamed from: a */
    private static final String[] f1114a = {"version_code", "manifest_version_code", "aid", "update_version_code"};

    /* renamed from: d */
    private static String f1115d = null;

    /* renamed from: e */
    private static int f1116e = -1;

    /* renamed from: f */
    private static int f1117f = -1;

    /* renamed from: b */
    private Context f1118b;

    /* renamed from: c */
    private JSONObject f1119c = new JSONObject();

    public Header(Context context) {
        this.f1118b = context;
    }

    /* renamed from: a */
    public static Header m1285a(Context context) {
        Header header = new Header(context);
        header.m1295e(header.m1308f());
        return header;
    }

    /* renamed from: a */
    public static Header m1286a(Context context, long j2) {
        Header m1285a;
        C0875s m2157a = C0875s.m2157a();
        if (j2 == 0) {
            j2 = System.currentTimeMillis();
        }
        JSONObject m2167a = m2157a.m2167a(j2);
        if (m2167a == null || m2167a.length() == 0) {
            m1285a = m1285a(C0790i.m1486g());
            m1285a.m1305c();
            try {
                m1285a.m1308f().put("errHeader", 1);
            } catch (Throwable unused) {
            }
        } else {
            m1285a = new Header(C0790i.m1486g());
        }
        m1290b(m1285a);
        m1285a.m1304a(m2167a);
        return m1285a;
    }

    /* renamed from: a */
    public static Header m1287a(Header header) {
        addRuntimeHeader(header.m1308f());
        return header;
    }

    /* renamed from: a */
    public static boolean m1288a() {
        if (f1116e == -1) {
            f1116e = m1297g().contains("64") ? 1 : 0;
        }
        return f1116e == 1;
    }

    public static void addOtherHeader(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        m1300h(jSONObject);
        m1296f(jSONObject);
        m1298g(jSONObject);
        try {
            jSONObject.put("os", "Android");
            jSONObject.put("device_id", C0790i.m1479c().m2185a());
            jSONObject.put("os_version", m1299h());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            String str = Build.MODEL;
            String str2 = Build.BRAND;
            if (str == null) {
                str = str2;
            } else if (str2 != null && !str.contains(str2)) {
                str = str2 + ' ' + str;
            }
            jSONObject.put("device_model", str);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("cpu_abi", m1297g());
            Context m1486g = C0790i.m1486g();
            String packageName = m1486g.getPackageName();
            jSONObject.put("package", packageName);
            PackageInfo packageInfo = m1486g.getPackageManager().getPackageInfo(packageName, 0);
            if (packageInfo.applicationInfo != null) {
                int i2 = packageInfo.applicationInfo.labelRes;
                jSONObject.put("display_name", i2 > 0 ? m1486g.getString(i2) : m1486g.getPackageManager().getApplicationLabel(packageInfo.applicationInfo));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        C0775d.m1361a(jSONObject);
    }

    public static void addRuntimeHeader(JSONObject jSONObject) {
        m1301i(jSONObject);
        m1302j(jSONObject);
    }

    /* renamed from: b */
    public static Header m1289b(Context context) {
        Header m1285a = m1285a(context);
        m1287a(m1285a);
        m1290b(m1285a);
        m1285a.m1305c();
        m1285a.m1306d();
        m1285a.m1307e();
        return m1285a;
    }

    /* renamed from: b */
    public static void m1290b(Header header) {
        if (header == null) {
            return;
        }
        addOtherHeader(header.m1308f());
    }

    /* renamed from: b */
    public static boolean m1291b() {
        if (f1117f == -1) {
            f1117f = m1297g().contains("86") ? 1 : 0;
        }
        return f1117f == 1;
    }

    /* renamed from: b */
    public static boolean m1292b(JSONObject jSONObject) {
        return jSONObject.optInt("unauthentic_version", 0) == 1;
    }

    /* renamed from: c */
    public static boolean m1293c(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0 || (jSONObject.opt("app_version") == null && jSONObject.opt("version_name") == null) || jSONObject.opt("version_code") == null || jSONObject.opt("update_version_code") == null;
    }

    /* renamed from: d */
    public static boolean m1294d(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            String optString = jSONObject.optString("aid");
            if (TextUtils.isEmpty(optString)) {
                return true;
            }
            try {
                return Integer.parseInt(optString) <= 0;
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    /* renamed from: e */
    private void m1295e(JSONObject jSONObject) {
        try {
            jSONObject.put("sdk_version", 1030838);
            jSONObject.put("sdk_version_name", "1.3.8.nourl-alpha.18");
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    private static void m1296f(JSONObject jSONObject) {
        try {
            DisplayMetrics displayMetrics = C0790i.m1486g().getResources().getDisplayMetrics();
            int i2 = displayMetrics.densityDpi;
            String str = i2 != 120 ? i2 != 240 ? i2 != 320 ? "mdpi" : "xhdpi" : "hdpi" : "ldpi";
            jSONObject.put("density_dpi", i2);
            jSONObject.put("display_density", str);
            jSONObject.put("resolution", displayMetrics.heightPixels + "x" + displayMetrics.widthPixels);
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    private static String m1297g() {
        if (f1115d == null) {
            try {
                StringBuilder sb = new StringBuilder();
                if (Build.SUPPORTED_ABIS.length > 0) {
                    for (int i2 = 0; i2 < Build.SUPPORTED_ABIS.length; i2++) {
                        sb.append(Build.SUPPORTED_ABIS[i2]);
                        if (i2 != Build.SUPPORTED_ABIS.length - 1) {
                            sb.append(", ");
                        }
                    }
                } else {
                    sb = new StringBuilder(Build.CPU_ABI);
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    f1115d = "unknown";
                }
                f1115d = sb.toString();
            } catch (Exception e2) {
                C0828q.m1779b((Throwable) e2);
                f1115d = "unknown";
            }
        }
        return f1115d;
    }

    /* renamed from: g */
    private static void m1298g(JSONObject jSONObject) {
        try {
            String language = C0790i.m1486g().getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, language);
            }
            String country = Locale.getDefault().getCountry();
            if (!TextUtils.isEmpty(country)) {
                jSONObject.put(TtmlNode.TAG_REGION, country);
            }
            int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
            if (rawOffset < -12) {
                rawOffset = -12;
            }
            if (rawOffset > 12) {
                rawOffset = 12;
            }
            jSONObject.put("timezone", rawOffset);
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    private static String m1299h() {
        String str = Build.VERSION.RELEASE;
        if (str.contains(".")) {
            return str;
        }
        return str + ".0";
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0040 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:3:0x0005, B:6:0x000d, B:7:0x0035, B:9:0x0040, B:10:0x0049, B:14:0x0011, B:17:0x001a, B:19:0x0024, B:20:0x0029, B:22:0x002f), top: B:2:0x0005 }] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void m1300h(org.json.JSONObject r3) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            boolean r1 = com.apm.insight.p020l.C0815d.m1649c()     // Catch: java.lang.Throwable -> L52
            if (r1 == 0) goto L11
            java.lang.String r1 = "MIUI-"
        Ld:
            r0.append(r1)     // Catch: java.lang.Throwable -> L52
            goto L35
        L11:
            boolean r1 = com.apm.insight.p020l.C0815d.m1651d()     // Catch: java.lang.Throwable -> L52
            if (r1 == 0) goto L1a
            java.lang.String r1 = "FLYME-"
            goto Ld
        L1a:
            java.lang.String r1 = com.apm.insight.p020l.C0815d.m1644a()     // Catch: java.lang.Throwable -> L52
            boolean r2 = com.apm.insight.p020l.C0815d.m1645a(r1)     // Catch: java.lang.Throwable -> L52
            if (r2 == 0) goto L29
            java.lang.String r2 = "EMUI-"
            r0.append(r2)     // Catch: java.lang.Throwable -> L52
        L29:
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L52
            if (r2 != 0) goto L35
            r0.append(r1)     // Catch: java.lang.Throwable -> L52
            java.lang.String r1 = "-"
            goto Ld
        L35:
            java.lang.String r1 = android.os.Build.VERSION.INCREMENTAL     // Catch: java.lang.Throwable -> L52
            r0.append(r1)     // Catch: java.lang.Throwable -> L52
            int r1 = r0.length()     // Catch: java.lang.Throwable -> L52
            if (r1 <= 0) goto L49
            java.lang.String r1 = "rom"
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L52
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> L52
        L49:
            java.lang.String r0 = "rom_version"
            java.lang.String r1 = com.apm.insight.p020l.C0831t.m1788a()     // Catch: java.lang.Throwable -> L52
            r3.put(r0, r1)     // Catch: java.lang.Throwable -> L52
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.entity.Header.m1300h(org.json.JSONObject):void");
    }

    /* renamed from: i */
    private static void m1301i(JSONObject jSONObject) {
        try {
            jSONObject.put("access", C0827p.m1768a(C0790i.m1486g()));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: j */
    private static void m1302j(JSONObject jSONObject) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) C0790i.m1486g().getSystemService("phone");
            if (telephonyManager != null) {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (!TextUtils.isEmpty(networkOperatorName)) {
                    jSONObject.put(C6894a.f14686s0, networkOperatorName);
                }
                String networkOperator = telephonyManager.getNetworkOperator();
                if (TextUtils.isEmpty(networkOperator)) {
                    return;
                }
                jSONObject.put("mcc_mnc", networkOperator);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public JSONObject m1303a(Map<String, Object> map) {
        if (map == null) {
            return this.f1119c;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!this.f1119c.has(entry.getKey())) {
                this.f1119c.put(entry.getKey(), entry.getValue());
            }
        }
        for (String str : f1114a) {
            if (map.containsKey(str)) {
                try {
                    this.f1119c.put(str, Integer.parseInt(String.valueOf(map.get(str))));
                } catch (Throwable unused) {
                    this.f1119c.put(str, map.get(str));
                }
            }
        }
        if (map.containsKey("version_code") && !map.containsKey("manifest_version_code")) {
            try {
                this.f1119c.put("manifest_version_code", Integer.parseInt(String.valueOf(map.get("version_code"))));
            } catch (Throwable unused2) {
            }
        }
        if (map.containsKey("iid")) {
            this.f1119c.put("udid", map.get("iid"));
            this.f1119c.remove("iid");
        }
        if (map.containsKey("version_name")) {
            this.f1119c.put("app_version", map.get("version_name"));
            this.f1119c.remove("version_name");
        }
        return this.f1119c;
    }

    /* renamed from: a */
    public JSONObject m1304a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return this.f1119c;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                this.f1119c.put(next, jSONObject.opt(next));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return this.f1119c;
    }

    /* renamed from: c */
    public JSONObject m1305c() {
        return m1303a(C0790i.m1466a().m2047a());
    }

    /* renamed from: d */
    public JSONObject m1306d() {
        try {
            this.f1119c.put("device_id", C0790i.m1479c().m2185a());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this.f1119c;
    }

    /* renamed from: e */
    public JSONObject m1307e() {
        try {
            long m2052f = C0790i.m1466a().m2052f();
            if (m2052f > 0) {
                this.f1119c.put("user_id", m2052f);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this.f1119c;
    }

    /* renamed from: f */
    public JSONObject m1308f() {
        return this.f1119c;
    }
}
