package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.ICommonParams;
import java.util.Map;

/* renamed from: com.apm.insight.runtime.d */
/* loaded from: classes.dex */
public class C0860d {

    /* renamed from: a */
    private Context f1457a;

    /* renamed from: b */
    private ICommonParams f1458b;

    /* renamed from: c */
    private ICommonParams f1459c;

    public C0860d(Context context, ICommonParams iCommonParams) {
        this(context, iCommonParams, null);
    }

    public C0860d(Context context, ICommonParams iCommonParams, C0860d c0860d) {
        this.f1457a = context;
        this.f1458b = iCommonParams;
        this.f1459c = c0860d == null ? null : c0860d.f1458b;
    }

    /* renamed from: a */
    public static String m2045a(Map<String, Object> map, String str) {
        Object obj;
        if (map == null || (obj = map.get(str)) == null) {
            return null;
        }
        return String.valueOf(obj);
    }

    /* renamed from: a */
    public static boolean m2046a(Map<String, Object> map) {
        return map == null || map.isEmpty() || !((map.containsKey("app_version") || map.containsKey("version_name")) && map.containsKey("version_code") && map.containsKey("update_version_code"));
    }

    /* renamed from: a */
    public Map<String, Object> m2047a() {
        Map<String, Object> m2048b = m2048b();
        if (m2045a(m2048b, "aid") == null) {
            m2048b.put("aid", 4444);
        }
        return m2048b;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.Object> m2048b() {
        /*
            r9 = this;
            java.lang.String r0 = "version_name"
            java.lang.String r1 = "update_version_code"
            java.lang.String r2 = "version_code"
            r3 = 0
            com.apm.insight.ICommonParams r4 = r9.f1459c     // Catch: java.lang.Throwable -> L25
            if (r4 == 0) goto L10
            java.util.Map r4 = r4.getCommonParams()     // Catch: java.lang.Throwable -> L25
            goto L15
        L10:
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.lang.Throwable -> L25
            r4.<init>()     // Catch: java.lang.Throwable -> L25
        L15:
            com.apm.insight.ICommonParams r5 = r9.f1458b     // Catch: java.lang.Throwable -> L20
            java.util.Map r5 = r5.getCommonParams()     // Catch: java.lang.Throwable -> L20
            r4.putAll(r5)     // Catch: java.lang.Throwable -> L20
            r5 = r3
            goto L2a
        L20:
            r5 = move-exception
            r8 = r5
            r5 = r4
            r4 = r8
            goto L27
        L25:
            r4 = move-exception
            r5 = r3
        L27:
            r8 = r5
            r5 = r4
            r4 = r8
        L2a:
            if (r4 != 0) goto L3f
            java.util.HashMap r4 = new java.util.HashMap
            r6 = 4
            r4.<init>(r6)
            if (r5 == 0) goto L3f
            java.lang.String r6 = "err_info"
            java.lang.String r5 = com.apm.insight.p020l.C0833v.m1805a(r5)     // Catch: java.lang.Throwable -> L3e
            r4.put(r6, r5)     // Catch: java.lang.Throwable -> L3e
            goto L3f
        L3e:
        L3f:
            boolean r5 = m2046a(r4)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 == 0) goto Laa
            android.content.Context r5 = r9.f1457a     // Catch: java.lang.Throwable -> L85
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.lang.Throwable -> L85
            android.content.Context r7 = r9.f1457a     // Catch: java.lang.Throwable -> L85
            java.lang.String r7 = r7.getPackageName()     // Catch: java.lang.Throwable -> L85
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r7, r6)     // Catch: java.lang.Throwable -> L85
            java.lang.String r6 = r5.versionName     // Catch: java.lang.Throwable -> L85
            r4.put(r0, r6)     // Catch: java.lang.Throwable -> L85
            int r6 = r5.versionCode     // Catch: java.lang.Throwable -> L85
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L85
            r4.put(r2, r6)     // Catch: java.lang.Throwable -> L85
            java.lang.Object r6 = r4.get(r1)     // Catch: java.lang.Throwable -> L85
            if (r6 != 0) goto Lf0
            android.content.pm.ApplicationInfo r6 = r5.applicationInfo     // Catch: java.lang.Throwable -> L85
            android.os.Bundle r6 = r6.metaData     // Catch: java.lang.Throwable -> L85
            if (r6 == 0) goto L7b
            android.content.pm.ApplicationInfo r3 = r5.applicationInfo     // Catch: java.lang.Throwable -> L85
            android.os.Bundle r3 = r3.metaData     // Catch: java.lang.Throwable -> L85
            java.lang.String r5 = "UPDATE_VERSION_CODE"
            java.lang.Object r3 = r3.get(r5)     // Catch: java.lang.Throwable -> L85
        L7b:
            if (r3 != 0) goto L81
            java.lang.Object r3 = r4.get(r2)     // Catch: java.lang.Throwable -> L85
        L81:
            r4.put(r1, r3)     // Catch: java.lang.Throwable -> L85
            goto Lf0
        L85:
            android.content.Context r3 = r9.f1457a
            java.lang.String r3 = com.apm.insight.p020l.C0812a.m1633d(r3)
            r4.put(r0, r3)
            android.content.Context r0 = r9.f1457a
            int r0 = com.apm.insight.p020l.C0812a.m1634e(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.put(r2, r0)
            java.lang.Object r0 = r4.get(r1)
            if (r0 != 0) goto Lf0
            java.lang.Object r0 = r4.get(r2)
            r4.put(r1, r0)
            goto Lf0
        Laa:
            android.content.Context r0 = r9.f1457a     // Catch: java.lang.Throwable -> Lf0
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Throwable -> Lf0
            android.content.Context r1 = r9.f1457a     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r1 = r1.getPackageName()     // Catch: java.lang.Throwable -> Lf0
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r1, r6)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r0 = r0.versionName     // Catch: java.lang.Throwable -> Lf0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf0
            r1.<init>()     // Catch: java.lang.Throwable -> Lf0
            android.content.Context r2 = r9.f1457a     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Throwable -> Lf0
            r1.append(r2)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r2 = ".BuildConfig"
            r1.append(r2)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lf0
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r2 = "VERSION_NAME"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch: java.lang.Throwable -> Lf0
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lf0
            if (r0 == 0) goto Lf0
            boolean r1 = r0.equals(r1)     // Catch: java.lang.Throwable -> Lf0
            if (r1 != 0) goto Lf0
            java.lang.String r1 = "manifest_version"
            r4.put(r1, r0)     // Catch: java.lang.Throwable -> Lf0
        Lf0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.C0860d.m2048b():java.util.Map");
    }

    /* renamed from: c */
    public ICommonParams m2049c() {
        return this.f1458b;
    }

    /* renamed from: d */
    public String m2050d() {
        try {
            return this.f1458b.getDeviceId();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: e */
    public String m2051e() {
        try {
            return String.valueOf(this.f1458b.getCommonParams().get("aid"));
        } catch (Throwable unused) {
            return "4444";
        }
    }

    /* renamed from: f */
    public long m2052f() {
        try {
            return this.f1458b.getUserId();
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
