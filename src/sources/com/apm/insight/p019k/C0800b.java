package com.apm.insight.p019k;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.entity.C0772a;
import com.apm.insight.entity.C0773b;
import com.apm.insight.entity.C0775d;
import com.apm.insight.entity.C0776e;
import com.apm.insight.entity.Header;
import com.apm.insight.nativecrash.C0839c;
import com.apm.insight.nativecrash.C0840d;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p007a.C0746a;
import com.apm.insight.p009c.C0762a;
import com.apm.insight.p011e.C0767a;
import com.apm.insight.p015g.C0781a;
import com.apm.insight.p017i.C0791a;
import com.apm.insight.p019k.AbstractC0801c;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0823l;
import com.apm.insight.p020l.C0826o;
import com.apm.insight.p020l.C0827p;
import com.apm.insight.p020l.C0834w;
import com.apm.insight.runtime.C0845a;
import com.apm.insight.runtime.C0858b;
import com.apm.insight.runtime.C0864h;
import com.apm.insight.runtime.C0867k;
import com.apm.insight.runtime.C0872p;
import com.apm.insight.runtime.C0873q;
import com.apm.insight.runtime.C0875s;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.apm.insight.k.b */
/* loaded from: classes.dex */
public final class C0800b {

    /* renamed from: d */
    private static volatile C0800b f1233d;

    /* renamed from: c */
    private Context f1236c;

    /* renamed from: f */
    private b f1238f;

    /* renamed from: g */
    private HashMap<String, b> f1239g;

    /* renamed from: a */
    List<File> f1234a = new ArrayList();

    /* renamed from: b */
    List<File> f1235b = new ArrayList();

    /* renamed from: e */
    private int f1237e = -1;

    /* renamed from: h */
    private volatile boolean f1240h = false;

    /* renamed from: i */
    private Runnable f1241i = new Runnable() { // from class: com.apm.insight.k.b.1
        @Override // java.lang.Runnable
        public void run() {
            C0800b.this.m1543g();
        }
    };

    /* renamed from: j */
    private Runnable f1242j = new Runnable() { // from class: com.apm.insight.k.b.2
        @Override // java.lang.Runnable
        public void run() {
            C0800b.this.m1541e();
        }
    };

    /* renamed from: com.apm.insight.k.b$a */
    static class a {

        /* renamed from: a */
        File f1252a;

        /* renamed from: b */
        long f1253b;

        /* renamed from: c */
        long f1254c;

        /* renamed from: d */
        CrashType f1255d;

        /* renamed from: e */
        String f1256e;

        a(File file, long j2, CrashType crashType) {
            this.f1254c = -1L;
            this.f1252a = file;
            this.f1253b = j2;
            this.f1255d = crashType;
            this.f1256e = file.getName();
        }

        a(File file, CrashType crashType) {
            this.f1253b = -1L;
            this.f1254c = -1L;
            this.f1252a = file;
            this.f1255d = crashType;
            this.f1256e = file.getName();
        }
    }

    /* renamed from: com.apm.insight.k.b$b */
    static class b {

        /* renamed from: a */
        String f1257a;

        /* renamed from: d */
        a f1260d;

        /* renamed from: e */
        a f1261e;

        /* renamed from: b */
        List<a> f1258b = new ArrayList();

        /* renamed from: c */
        List<a> f1259c = new ArrayList();

        /* renamed from: f */
        boolean f1262f = false;

        /* renamed from: g */
        int f1263g = 0;

        b(String str) {
            this.f1257a = str;
        }
    }

    private C0800b(Context context) {
        this.f1236c = context;
    }

    /* renamed from: a */
    private C0776e m1524a(File file, CrashType crashType, String str, long j2, long j3) {
        C0776e c0776e;
        try {
            try {
                if (file.isFile()) {
                    C0820i.m1680a(file);
                    return null;
                }
                boolean z = crashType == CrashType.LAUNCH;
                if (crashType == null) {
                    try {
                        return C0820i.m1691d(new File(file, file.getName()).getAbsolutePath());
                    } catch (Throwable th) {
                        th = th;
                        c0776e = null;
                        C0820i.m1680a(file);
                        C0761c.m1259a().m1267a("NPTH_CATCH", th);
                        return c0776e;
                    }
                }
                C0776e m1664a = C0820i.m1664a(file, crashType);
                try {
                    JSONObject m1370b = m1664a.m1370b();
                    if (m1664a.m1370b() == null) {
                        C0820i.m1680a(file);
                    } else {
                        if (crashType == CrashType.ANR) {
                            return m1664a;
                        }
                        m1370b.put("crash_time", j2);
                        m1370b.put("app_start_time", j3);
                        JSONObject optJSONObject = m1370b.optJSONObject("header");
                        if (optJSONObject == null) {
                            optJSONObject = Header.m1286a(this.f1236c, j2).m1308f();
                        } else if (z) {
                            m1370b.remove("header");
                        }
                        String optString = optJSONObject.optString("sdk_version_name", null);
                        if (optString == null) {
                            optString = "1.3.8.nourl-alpha.18";
                        }
                        C0772a.m1311a(m1370b, "filters", "sdk_version", optString);
                        if (C0820i.m1682a(m1370b.optJSONArray("logcat"))) {
                            m1370b.put("logcat", C0867k.m2079b(str));
                        }
                        C0772a.m1311a(m1370b, "filters", "has_dump", C7069a.f16126e);
                        C0772a.m1311a(m1370b, "filters", "has_logcat", String.valueOf(!C0823l.m1708a(m1370b, "logcat")));
                        C0772a.m1311a(m1370b, "filters", "memory_leak", String.valueOf(C0772a.m1317b(str)));
                        C0772a.m1311a(m1370b, "filters", "fd_leak", String.valueOf(C0772a.m1318c(str)));
                        C0772a.m1311a(m1370b, "filters", "threads_leak", String.valueOf(C0772a.m1319d(str)));
                        C0772a.m1311a(m1370b, "filters", "is_64_devices", String.valueOf(Header.m1288a()));
                        C0772a.m1311a(m1370b, "filters", "is_64_runtime", String.valueOf(NativeImpl.m1860e()));
                        C0772a.m1311a(m1370b, "filters", "is_x86_devices", String.valueOf(Header.m1291b()));
                        C0772a.m1311a(m1370b, "filters", "has_meminfo_file", String.valueOf(C0772a.m1315a(str)));
                        C0772a.m1311a(m1370b, "filters", "is_root", String.valueOf(C0839c.m1891m()));
                        m1370b.put("launch_did", C0791a.m1501a(this.f1236c));
                        m1370b.put("crash_uuid", file.getName());
                        m1370b.put("jiffy", C0873q.a.m2148a());
                        try {
                            long parseLong = Long.parseLong(C0858b.m2032a(j2, str));
                            C0772a.m1311a(m1370b, "filters", "lastAliveTime", Math.abs(parseLong - j2) < ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS ? "< 60s" : "> 60s");
                            m1370b.put("lastAliveTime", String.valueOf(parseLong));
                        } catch (Throwable unused) {
                            m1370b.put("lastAliveTime", "unknown");
                            C0772a.m1311a(m1370b, "filters", "lastAliveTime", "unknown");
                        }
                        m1370b.put("has_dump", C7069a.f16126e);
                        if (m1370b.opt(C7198a.a.f17412i) == null) {
                            C0772a.m1314a(m1370b, C0834w.m1830a(C0790i.m1486g()));
                        }
                        if (Header.m1292b(optJSONObject)) {
                            C0772a.m1311a(m1370b, "filters", "unauthentic_version", "unauthentic_version");
                        }
                        C0775d.m1362b(m1370b);
                        m1664a.m1370b().put("upload_scene", "launch_scan");
                        if (z) {
                            JSONObject jSONObject = new JSONObject();
                            m1370b.put("event_type", "start_crash");
                            m1370b.put("stack", m1370b.remove("data"));
                            jSONObject.put("data", new JSONArray().put(m1370b));
                            jSONObject.put("header", optJSONObject);
                            m1664a.m1368a(jSONObject);
                        } else {
                            m1370b.put("isJava", 1);
                        }
                    }
                    return m1664a;
                } catch (Throwable th2) {
                    th = th2;
                    c0776e = m1664a;
                    C0820i.m1680a(file);
                    C0761c.m1259a().m1267a("NPTH_CATCH", th);
                    return c0776e;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            c0776e = null;
        }
    }

    /* renamed from: a */
    public static C0800b m1525a() {
        if (f1233d == null) {
            synchronized (C0800b.class) {
                if (f1233d == null) {
                    f1233d = new C0800b(C0790i.m1486g());
                }
            }
        }
        return f1233d;
    }

    /* renamed from: a */
    private JSONObject m1526a(C0839c c0839c) {
        JSONObject m1900d = c0839c.m1900d();
        if (m1900d != null && m1900d.length() != 0) {
            return m1900d;
        }
        if (C0790i.m1482d()) {
            c0839c.m1907l();
        }
        if (!c0839c.m1899c()) {
            c0839c.m1906k();
            return null;
        }
        if (!c0839c.m1902f()) {
            c0839c.m1906k();
            return null;
        }
        if (c0839c.m1903g()) {
            c0839c.m1906k();
            return null;
        }
        c0839c.m1901e();
        return c0839c.m1905j();
    }

    /* renamed from: a */
    private void m1527a(b bVar) {
        C0820i.m1680a(C0826o.m1733a(this.f1236c, bVar.f1257a));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(5:36|37|38|(1:40)(1:76)|41)|(2:70|(3:74|75|20))(5:45|46|47|48|49)|50|51|52|53|(1:55)|56|57|20) */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0161, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014c A[Catch: all -> 0x0161, TryCatch #0 {all -> 0x0161, blocks: (B:53:0x0140, B:55:0x014c, B:56:0x015b), top: B:52:0x0140 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m1528a(final com.apm.insight.p019k.C0800b.b r21, boolean r22, com.apm.insight.runtime.C0864h r23) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.p019k.C0800b.m1528a(com.apm.insight.k.b$b, boolean, com.apm.insight.runtime.h):void");
    }

    /* renamed from: a */
    private void m1530a(File file, b bVar) {
    }

    /* renamed from: a */
    private void m1531a(HashMap<String, b> hashMap) {
        File[] listFiles = C0826o.m1751f(this.f1236c).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        for (int i2 = 0; i2 < listFiles.length && i2 < 5; i2++) {
            File file = listFiles[i2];
            try {
                if (file.isDirectory() && file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                    String name = file.getName();
                    b bVar = hashMap.get(name);
                    if (bVar == null) {
                        bVar = new b(name);
                        hashMap.put(name, bVar);
                    }
                    JSONArray m1919a = C0840d.m1919a(C0826o.m1764l(file), C0826o.m1765m(file));
                    bVar.f1263g = m1919a.length();
                    if (bVar.f1263g > 0) {
                        try {
                            C0820i.m1674a(C0826o.m1766n(file), m1919a, false);
                        } catch (Throwable unused) {
                        }
                    }
                } else {
                    C0820i.m1680a(file);
                }
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
                C0820i.m1680a(file);
            }
        }
    }

    /* renamed from: a */
    private void m1532a(HashMap<String, b> hashMap, b bVar) {
        File[] listFiles = C0826o.m1745d(this.f1236c).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        for (int i2 = 0; i2 < listFiles.length && i2 < 5; i2++) {
            File file = listFiles[i2];
            try {
                if (file.isDirectory() && file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                    String name = file.getName();
                    b bVar2 = hashMap.get(name);
                    if (bVar2 == null) {
                        bVar2 = new b(name);
                        hashMap.put(name, bVar2);
                    }
                    bVar2.f1259c.add(new a(file, CrashType.NATIVE));
                } else {
                    C0820i.m1680a(file);
                }
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
                C0820i.m1680a(file);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r0.equals("launch") == false) goto L12;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m1533a(java.util.HashMap<java.lang.String, com.apm.insight.p019k.C0800b.b> r12, com.apm.insight.p019k.C0800b.b r13, java.io.File r14, java.lang.String r15) {
        /*
            r11 = this;
            java.lang.String r0 = "G"
            boolean r0 = r15.endsWith(r0)
            if (r0 == 0) goto Lcc
            java.lang.String r0 = "_"
            java.lang.String[] r0 = r15.split(r0)
            int r1 = r0.length
            r2 = 5
            r3 = 0
            if (r1 >= r2) goto L1e
            java.util.List<com.apm.insight.k.b$a> r12 = r13.f1258b
            com.apm.insight.k.b$a r13 = new com.apm.insight.k.b$a
            r13.<init>(r14, r3)
            r12.add(r13)
            return
        L1e:
            r1 = 0
            r2 = r0[r1]     // Catch: java.lang.Throwable -> La5
            long r4 = java.lang.Long.parseLong(r2)     // Catch: java.lang.Throwable -> La5
            r2 = 4
            r2 = r0[r2]     // Catch: java.lang.Throwable -> La5
            long r6 = java.lang.Long.parseLong(r2)     // Catch: java.lang.Throwable -> La5
            r13 = 2
            r2 = r0[r13]
            r8 = 1
            r0 = r0[r8]
            r0.hashCode()
            int r9 = r0.hashCode()
            r10 = -1
            switch(r9) {
                case -1109843021: goto L55;
                case 96741: goto L4a;
                case 3254818: goto L3f;
                default: goto L3d;
            }
        L3d:
            r1 = -1
            goto L5e
        L3f:
            java.lang.String r1 = "java"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L48
            goto L3d
        L48:
            r1 = 2
            goto L5e
        L4a:
            java.lang.String r13 = "anr"
            boolean r13 = r0.equals(r13)
            if (r13 != 0) goto L53
            goto L3d
        L53:
            r1 = 1
            goto L5e
        L55:
            java.lang.String r13 = "launch"
            boolean r13 = r0.equals(r13)
            if (r13 != 0) goto L5e
            goto L3d
        L5e:
            switch(r1) {
                case 0: goto L68;
                case 1: goto L65;
                case 2: goto L62;
                default: goto L61;
            }
        L61:
            goto L6a
        L62:
            com.apm.insight.CrashType r3 = com.apm.insight.CrashType.JAVA
            goto L6a
        L65:
            com.apm.insight.CrashType r3 = com.apm.insight.CrashType.ANR
            goto L6a
        L68:
            com.apm.insight.CrashType r3 = com.apm.insight.CrashType.LAUNCH
        L6a:
            java.lang.Object r13 = r12.get(r2)
            com.apm.insight.k.b$b r13 = (com.apm.insight.p019k.C0800b.b) r13
            if (r13 != 0) goto L7a
            com.apm.insight.k.b$b r13 = new com.apm.insight.k.b$b
            r13.<init>(r2)
            r12.put(r2, r13)
        L7a:
            com.apm.insight.k.b$a r12 = new com.apm.insight.k.b$a
            r12.<init>(r14, r4, r3)
            r12.f1254c = r6
            com.apm.insight.k.b$a r14 = r13.f1260d
            if (r14 == 0) goto L8f
            com.apm.insight.k.b$a r14 = r13.f1260d
            long r0 = r14.f1253b
            long r4 = r12.f1253b
            int r14 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r14 <= 0) goto L9f
        L8f:
            if (r3 == 0) goto L9f
            com.apm.insight.CrashType r14 = com.apm.insight.CrashType.ANR
            if (r3 == r14) goto L9f
            java.lang.String r14 = "ignore"
            boolean r14 = r15.contains(r14)
            if (r14 != 0) goto L9f
            r13.f1260d = r12
        L9f:
            java.util.List<com.apm.insight.k.b$a> r13 = r13.f1258b
            r13.add(r12)
            goto Lcf
        La5:
            java.util.List<com.apm.insight.k.b$a> r12 = r13.f1258b
            com.apm.insight.k.b$a r13 = new com.apm.insight.k.b$a
            r13.<init>(r14, r3)
            r12.add(r13)
            com.apm.insight.d r12 = com.apm.insight.C0761c.m1259a()
            java.lang.RuntimeException r13 = new java.lang.RuntimeException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "err format crashTime:"
            r14.<init>(r0)
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            java.lang.String r14 = "NPTH_CATCH"
            r12.m1267a(r14, r13)
            return
        Lcc:
            com.apm.insight.p020l.C0820i.m1680a(r14)
        Lcf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.p019k.C0800b.m1533a(java.util.HashMap, com.apm.insight.k.b$b, java.io.File, java.lang.String):void");
    }

    /* renamed from: a */
    private boolean m1534a(File file) {
        String[] list = file.list();
        if (list == null) {
            return false;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && str.endsWith("")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private void m1535b(final b bVar, boolean z, C0864h c0864h) {
        boolean z2;
        JSONObject m1526a;
        if (bVar.f1259c.size() <= 1 && bVar.f1259c.isEmpty()) {
            bVar.f1261e = bVar.f1260d;
            return;
        }
        boolean m1770b = C0827p.m1770b(this.f1236c);
        bVar.f1261e = bVar.f1260d;
        C0839c c0839c = new C0839c(this.f1236c);
        for (a aVar : bVar.f1259c) {
            final File file = aVar.f1252a;
            try {
                c0839c.m1897a(file);
                m1526a = m1526a(c0839c);
            } catch (Throwable th) {
                th = th;
                z2 = m1770b;
            }
            if (m1526a != null && m1526a.length() != 0) {
                if (m1526a.length() != 0) {
                    if (z) {
                        z2 = m1770b;
                        if (c0864h != null && !c0864h.m2074a("default")) {
                            c0839c.m1906k();
                        }
                    } else {
                        long optLong = m1526a.optLong("crash_time");
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                            z2 = m1770b;
                        }
                        if (bVar.f1261e == null) {
                            bVar.f1261e = aVar;
                            bVar.f1262f = true;
                            if (c0864h == null || c0864h.m2074a("default")) {
                                z2 = m1770b;
                            } else {
                                c0839c.m1906k();
                            }
                        } else {
                            if (bVar.f1262f) {
                                z2 = m1770b;
                            } else {
                                z2 = m1770b;
                                try {
                                } catch (Throwable th3) {
                                    th = th3;
                                    C0761c.m1259a().m1267a("NPTH_CATCH", th);
                                    C0820i.m1680a(file);
                                    m1770b = z2;
                                }
                                if (optLong < bVar.f1261e.f1253b) {
                                    bVar.f1261e = aVar;
                                    if (c0864h == null || c0864h.m2074a("default")) {
                                        if (!m1534a(file)) {
                                            m1530a(file, bVar);
                                        }
                                        bVar.f1262f = true;
                                    } else {
                                        c0839c.m1906k();
                                        m1770b = z2;
                                    }
                                }
                            }
                            C0772a.m1311a(m1526a, "filters", "aid", String.valueOf(m1526a.optJSONObject("header").opt("aid")));
                            m1526a.optJSONObject("header").put("aid", 2010);
                        }
                    }
                    C0772a.m1311a(m1526a, "filters", "start_uuid", bVar.f1257a);
                    C0772a.m1311a(m1526a, "filters", "crash_thread_name", m1526a.optString("crash_thread_name", "unknown"));
                    if (z2) {
                        try {
                            AbstractC0801c.a aVar2 = new AbstractC0801c.a(m1526a, CrashType.NATIVE);
                            C0773b.m1353a(m1526a, C0773b.m1350a(aVar2.m1553c(), aVar2.m1551a(), C0875s.m2157a().m2170b(aVar2.m1552b() == -1 ? System.currentTimeMillis() : aVar2.m1552b())), new C0773b.a() { // from class: com.apm.insight.k.b.4
                                @Override // com.apm.insight.entity.C0773b.a
                                /* renamed from: a */
                                public void mo1187a(JSONObject jSONObject) {
                                    C0802d.m1554a().m1558a(jSONObject, file, C0826o.m1733a(C0800b.this.f1236c, bVar.f1257a));
                                }
                            });
                            if (!c0839c.m1906k()) {
                                c0839c.m1904h();
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            C0761c.m1259a().m1267a("NPTH_CATCH", th);
                            C0820i.m1680a(file);
                            m1770b = z2;
                        }
                    }
                    AbstractC0801c.m1549a(CrashType.NATIVE, m1526a);
                } else {
                    z2 = m1770b;
                }
                m1770b = z2;
            }
            z2 = m1770b;
            c0839c.m1906k();
            m1770b = z2;
        }
    }

    /* renamed from: b */
    private void m1537b(HashMap<String, b> hashMap, b bVar) {
        File[] listFiles = C0826o.m1732a(this.f1236c).listFiles();
        if (listFiles == null) {
            return;
        }
        Arrays.sort(listFiles, Collections.reverseOrder());
        for (File file : listFiles) {
            try {
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
            }
            if (!C0767a.m1274a().m1278a(file.getAbsolutePath())) {
                if (!C0820i.m1695g(file) && !C0781a.m1397a().m1417b(file.getName())) {
                    if (!file.isFile()) {
                        m1533a(hashMap, bVar, file, file.getName());
                    }
                }
            }
            C0820i.m1680a(file);
        }
    }

    /* renamed from: c */
    private void m1539c(HashMap<String, b> hashMap, b bVar) {
        C0820i.m1680a(C0826o.m1737b(this.f1236c));
    }

    /* renamed from: d */
    private void m1540d() {
        if (this.f1238f != null) {
            return;
        }
        this.f1238f = new b("old_uuid");
        HashMap<String, b> hashMap = new HashMap<>();
        this.f1239g = hashMap;
        m1531a(hashMap);
        m1537b(this.f1239g, this.f1238f);
        m1539c(this.f1239g, this.f1238f);
        m1532a(this.f1239g, this.f1238f);
        m1535b(this.f1238f, true, null);
        m1528a(this.f1238f, true, null);
        this.f1238f = null;
        if (this.f1239g.isEmpty()) {
            m1542f();
        } else {
            m1543g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m1541e() {
        if (this.f1240h || this.f1239g == null) {
            return;
        }
        if (!C0827p.m1770b(this.f1236c)) {
            m1542f();
        }
        boolean m1544h = m1544h();
        C0864h c0864h = new C0864h(this.f1236c);
        Iterator<b> it = this.f1239g.values().iterator();
        while (it.hasNext()) {
            m1535b(it.next(), m1544h, c0864h);
        }
        Iterator<b> it2 = this.f1239g.values().iterator();
        while (it2.hasNext()) {
            m1528a(it2.next(), m1544h, c0864h);
        }
        Iterator<b> it3 = this.f1239g.values().iterator();
        while (it3.hasNext()) {
            m1527a(it3.next());
        }
        c0864h.m2073a();
        C0858b.m2033a();
        m1542f();
    }

    /* renamed from: f */
    private void m1542f() {
        this.f1240h = true;
        this.f1239g = null;
        NativeImpl.m1867i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m1543g() {
        if (this.f1240h) {
            return;
        }
        if (!C0827p.m1770b(this.f1236c) || (System.currentTimeMillis() - C0790i.m1489j() <= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS && C0790i.m1488i().isApmExists() && !Npth.hasCrash())) {
            C0872p.m2145b().m2197a(this.f1241i, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        } else {
            m1541e();
        }
    }

    /* renamed from: h */
    private boolean m1544h() {
        if (this.f1237e == -1) {
            if (C0845a.m1942b() && C0845a.m1949g()) {
                this.f1237e = 1;
            } else {
                this.f1237e = 0;
            }
        }
        return this.f1237e == 1;
    }

    /* renamed from: i */
    private void m1545i() {
        File[] listFiles = C0826o.m1759i(this.f1236c).listFiles();
        if (listFiles == null) {
            return;
        }
        for (int i2 = 0; i2 < listFiles.length && i2 < 5; i2++) {
            File file = listFiles[i2];
            if (file.getName().endsWith(".atmp")) {
                C0746a.m1152a().m1154a(file.getAbsolutePath());
            } else {
                try {
                    C0776e m1692e = C0820i.m1692e(file.getAbsolutePath());
                    if (m1692e != null) {
                        if (m1692e.m1370b() != null) {
                            m1692e.m1370b().put("upload_scene", "launch_scan");
                        }
                        if (C0803e.m1568a(C0803e.m1580d(), m1692e.m1376e(), m1692e.m1374d(), m1692e.m1378f(), m1692e.m1379g())) {
                            C0820i.m1680a(file);
                            C0820i.m1681a(m1692e.m1372c());
                        }
                    } else {
                        C0820i.m1680a(file);
                    }
                } catch (Throwable th) {
                    C0761c.m1259a().m1267a("NPTH_CATCH", th);
                }
            }
        }
    }

    /* renamed from: a */
    public void m1546a(boolean z) {
        if (!Npth.isStopUpload() && z) {
            m1540d();
            m1545i();
            C0762a.m1261a();
        }
    }

    /* renamed from: b */
    public void m1547b() {
        try {
            if (!this.f1240h && C0812a.m1631b(C0790i.m1486g())) {
                C0872p.m2145b().m2196a(this.f1242j);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public boolean m1548c() {
        return this.f1240h;
    }
}
