package com.apm.insight.nativecrash;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashFilter;
import com.apm.insight.entity.C0772a;
import com.apm.insight.entity.C0775d;
import com.apm.insight.entity.Header;
import com.apm.insight.p011e.C0767a;
import com.apm.insight.p011e.p012a.C0768a;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0822k;
import com.apm.insight.p020l.C0826o;
import com.apm.insight.p020l.C0830s;
import com.apm.insight.p020l.C0834w;
import com.apm.insight.runtime.C0873q;
import com.apm.insight.runtime.C0875s;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.sdk.constants.C7198a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.apm.insight.nativecrash.c */
/* loaded from: classes.dex */
public final class C0839c {

    /* renamed from: d */
    private static Boolean f1363d;

    /* renamed from: a */
    private final Context f1364a;

    /* renamed from: b */
    private JSONObject f1365b = null;

    /* renamed from: c */
    private b f1366c;

    /* renamed from: com.apm.insight.nativecrash.c$a */
    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static String m1909b(File file) {
            BufferedReader bufferedReader;
            String readLine;
            BufferedReader bufferedReader2 = null;
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    readLine = bufferedReader.readLine();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    try {
                        C0761c.m1259a().m1267a("NPTH_CATCH", th);
                        return "";
                    } finally {
                        C0822k.m1698a(bufferedReader2);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (readLine == null) {
                C0822k.m1698a(bufferedReader);
                return "";
            }
            if (!readLine.startsWith("[FATAL:jni_android.cc") || !readLine.contains("Please include Java exception stack in crash report ttwebview:")) {
                C0822k.m1698a(bufferedReader);
                return "";
            }
            StringBuilder sb = new StringBuilder();
            int indexOf = readLine.indexOf(" ttwebview:");
            sb.append("Caused by: ");
            sb.append("Please include Java exception stack in crash report");
            sb.append("\n");
            sb.append(readLine.substring(indexOf + 11));
            while (true) {
                sb.append("\n");
                String readLine2 = bufferedReader.readLine();
                if (readLine2 == null) {
                    String sb2 = sb.toString();
                    C0822k.m1698a(bufferedReader);
                    return sb2;
                }
                sb.append(readLine2);
            }
        }
    }

    /* renamed from: com.apm.insight.nativecrash.c$b */
    private class b {

        /* renamed from: b */
        private final C0841e f1368b;

        /* renamed from: c */
        private final C0837a f1369c;

        /* renamed from: d */
        private final File f1370d;

        /* renamed from: e */
        private final File f1371e;

        public b(File file) {
            this.f1370d = file;
            this.f1371e = C0826o.m1733a(C0790i.m1486g(), file.getName());
            C0837a c0837a = new C0837a(file);
            this.f1369c = c0837a;
            C0841e c0841e = new C0841e(file);
            this.f1368b = c0841e;
            if (c0837a.m1872a() && c0841e.m1927a() == null) {
                c0841e.m1928a(file);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:5:0x001c A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:15:0x0008, B:17:0x000e, B:5:0x001c), top: B:14:0x0008 }] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public long m1913a() {
            /*
                r3 = this;
                com.apm.insight.nativecrash.a r0 = r3.f1369c
                java.util.Map r0 = r0.m1874c()
                if (r0 == 0) goto L19
                boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> L17
                if (r1 != 0) goto L19
                java.lang.String r1 = "start_time"
                java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L17
                java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L17
                goto L1a
            L17:
                r0 = move-exception
                goto L21
            L19:
                r0 = 0
            L1a:
                if (r0 == 0) goto L2a
                long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Throwable -> L17
                return r0
            L21:
                com.apm.insight.d r1 = com.apm.insight.C0761c.m1259a()
                java.lang.String r2 = "NPTH_CATCH"
                r1.m1267a(r2, r0)
            L2a:
                long r0 = java.lang.System.currentTimeMillis()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.nativecrash.C0839c.b.m1913a():long");
        }

        /* renamed from: b */
        public File m1914b() {
            return this.f1370d;
        }

        /* renamed from: c */
        public boolean m1915c() {
            return this.f1369c.m1872a();
        }
    }

    /* renamed from: com.apm.insight.nativecrash.c$c */
    public class c extends e {
        c() {
            super();
            this.f1375c = "Total FD Count:";
            this.f1374b = C0826o.m1760i(C0839c.this.f1366c.m1914b());
            this.f1376d = ":";
            this.f1377e = -2;
        }
    }

    /* renamed from: com.apm.insight.nativecrash.c$d */
    public class d extends e {
        d() {
            super();
            this.f1375c = "VmSize:";
            this.f1374b = C0826o.m1763k(C0839c.this.f1366c.m1914b());
            this.f1376d = "\\s+";
            this.f1377e = -1;
        }
    }

    /* renamed from: com.apm.insight.nativecrash.c$e */
    public class e {

        /* renamed from: b */
        protected File f1374b;

        /* renamed from: c */
        protected String f1375c;

        /* renamed from: d */
        protected String f1376d;

        /* renamed from: e */
        protected int f1377e;

        public e() {
        }

        /* renamed from: a */
        public int m1916a() {
            Throwable th;
            int i2;
            if (!this.f1374b.exists() || !this.f1374b.isFile()) {
                return -1;
            }
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.f1374b));
                int i3 = -1;
                do {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        i3 = m1917a(readLine);
                    } catch (Throwable th2) {
                        th = th2;
                        i2 = i3;
                        bufferedReader = bufferedReader2;
                        try {
                            C0761c.m1259a().m1267a("NPTH_CATCH", th);
                            return i2;
                        } finally {
                            if (bufferedReader != null) {
                                C0822k.m1698a(bufferedReader);
                            }
                        }
                    }
                } while (i3 == -1);
                C0822k.m1698a(bufferedReader2);
                return i3;
            } catch (Throwable th3) {
                th = th3;
                i2 = -1;
            }
        }

        /* renamed from: a */
        public int m1917a(String str) {
            int i2 = this.f1377e;
            if (!str.startsWith(this.f1375c)) {
                return i2;
            }
            try {
                i2 = Integer.parseInt(str.split(this.f1376d)[1].trim());
            } catch (NumberFormatException e2) {
                C0761c.m1259a().m1267a("NPTH_CATCH", e2);
            }
            if (i2 < 0) {
                return -2;
            }
            return i2;
        }
    }

    /* renamed from: com.apm.insight.nativecrash.c$f */
    public class f extends e {
        f() {
            super();
            this.f1375c = "Total Threads Count:";
            this.f1374b = C0826o.m1761j(C0839c.this.f1366c.m1914b());
            this.f1376d = ":";
            this.f1377e = -2;
        }
    }

    public C0839c(Context context) {
        this.f1364a = context;
    }

    /* renamed from: a */
    private String m1880a(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            if (str.length() < 16) {
                sb.append(str);
            } else {
                sb.append(str.charAt(6));
                sb.append(str.charAt(7));
                sb.append(str.charAt(4));
                sb.append(str.charAt(5));
                sb.append(str.charAt(2));
                sb.append(str.charAt(3));
                sb.append(str.charAt(0));
                sb.append(str.charAt(1));
                sb.append(str.charAt(10));
                sb.append(str.charAt(11));
                sb.append(str.charAt(8));
                sb.append(str.charAt(9));
                sb.append(str.charAt(14));
                sb.append(str.charAt(15));
                sb.append(str.charAt(12));
                sb.append(str.charAt(13));
                if (str.length() >= 32) {
                    sb.append((CharSequence) str, 16, 32);
                    sb.append('0');
                }
            }
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
        }
        return sb.toString().toUpperCase();
    }

    /* renamed from: a */
    private void m1881a(C0772a c0772a) {
        c0772a.m1322a(m1892n());
        c0772a.m1329a("is_native_crash", (Object) 1);
        c0772a.m1329a("repack_time", Long.valueOf(System.currentTimeMillis()));
        c0772a.m1329a("crash_uuid", (Object) this.f1366c.m1914b().getName());
        c0772a.m1329a("jiffy", Long.valueOf(C0873q.a.m2148a()));
    }

    /* renamed from: a */
    private void m1882a(Map<String, String> map) {
        boolean exists = C0826o.m1760i(this.f1366c.m1914b()).exists();
        String str = C7069a.f16126e;
        map.put("has_fds_file", exists ? C7069a.f16126e : "false");
        File m1758h = C0826o.m1758h(this.f1366c.m1914b());
        map.put("has_logcat_file", (!m1758h.exists() || m1758h.length() <= 128) ? "false" : C7069a.f16126e);
        map.put("has_maps_file", C0826o.m1746d(this.f1366c.m1914b()).exists() ? C7069a.f16126e : "false");
        map.put("has_tombstone_file", C0826o.m1738b(this.f1366c.m1914b()).exists() ? C7069a.f16126e : "false");
        map.put("has_meminfo_file", C0826o.m1763k(this.f1366c.m1914b()).exists() ? C7069a.f16126e : "false");
        if (!C0826o.m1761j(this.f1366c.m1914b()).exists()) {
            str = "false";
        }
        map.put("has_threads_file", str);
    }

    /* renamed from: b */
    private void m1883b(C0772a c0772a) {
        C0775d.m1362b(c0772a.m1343h());
        HashMap hashMap = new HashMap();
        if (m1891m()) {
            hashMap.put("is_root", C7069a.f16126e);
            c0772a.m1329a("is_root", C7069a.f16126e);
        } else {
            hashMap.put("is_root", "false");
            c0772a.m1329a("is_root", "false");
        }
        m1882a(hashMap);
        int m1893o = m1893o();
        if (m1893o > 0) {
            if (m1893o > 960) {
                hashMap.put("fd_leak", C7069a.f16126e);
            } else {
                hashMap.put("fd_leak", "false");
            }
            c0772a.m1329a("fd_count", Integer.valueOf(m1893o));
        }
        int m1894p = m1894p();
        if (m1894p > 0) {
            if (m1894p > 350) {
                hashMap.put("threads_leak", C7069a.f16126e);
            } else {
                hashMap.put("threads_leak", "false");
            }
            c0772a.m1329a("threads_count", Integer.valueOf(m1894p));
        }
        int m1895q = m1895q();
        if (m1895q > 0) {
            if (m1895q > m1890i()) {
                hashMap.put("memory_leak", C7069a.f16126e);
            } else {
                hashMap.put("memory_leak", "false");
            }
            c0772a.m1329a("memory_size", Integer.valueOf(m1895q));
        }
        hashMap.put("sdk_version", "1.3.8.nourl-alpha.18");
        hashMap.put("has_java_stack", String.valueOf(c0772a.m1343h().opt("java_data") != null));
        JSONArray m1919a = C0840d.m1919a(C0826o.m1764l(this.f1366c.f1370d), C0826o.m1765m(this.f1366c.f1370d));
        hashMap.put("leak_threads_count", String.valueOf(m1919a.length()));
        if (m1919a.length() > 0) {
            try {
                C0820i.m1674a(C0826o.m1766n(this.f1366c.f1370d), m1919a, false);
            } catch (Throwable unused) {
            }
        }
        c0772a.m1334b();
        c0772a.m1336c();
        c0772a.m1335c(hashMap);
    }

    /* renamed from: c */
    private void m1884c(C0772a c0772a) {
        Map<String, String> m1929b = this.f1366c.f1368b.m1929b();
        if (m1929b.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : m1929b.keySet()) {
            String m1880a = m1880a(m1929b.get(str));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("lib_name", str);
                jSONObject.put("lib_uuid", m1880a);
                jSONArray.put(jSONObject);
            } catch (JSONException e2) {
                C0761c.m1259a().m1267a("NPTH_CATCH", e2);
            }
        }
        c0772a.m1329a("crash_lib_uuid", (Object) jSONArray);
    }

    /* renamed from: d */
    private void m1885d(C0772a c0772a) {
        File m1749e = C0826o.m1749e(this.f1366c.m1914b());
        if (!m1749e.exists() && this.f1365b == null) {
            c0772a.m1333b(C0834w.m1830a(C0790i.m1486g()));
            c0772a.m1324a("has_callback", "false");
            return;
        }
        try {
            JSONObject jSONObject = this.f1365b;
            if (jSONObject == null) {
                jSONObject = new JSONObject(C0820i.m1688c(m1749e.getAbsolutePath()));
            }
            c0772a.m1337c(jSONObject);
            c0772a.m1324a("has_callback", C7069a.f16126e);
            if (c0772a.m1343h().opt(C7198a.a.f17412i) == null) {
                c0772a.m1333b(C0834w.m1830a(C0790i.m1486g()));
            }
            C0830s.m1786a(c0772a, c0772a.m1344i(), CrashType.NATIVE);
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
        }
        long j2 = -1;
        long optLong = c0772a.m1343h().optLong("crash_time", -1L);
        long optLong2 = c0772a.m1343h().optLong("java_end", -1L);
        if (optLong2 != -1 && optLong != -1) {
            j2 = optLong2 - optLong;
        }
        try {
            c0772a.m1331b("total_cost", String.valueOf(j2));
            c0772a.m1324a("total_cost", String.valueOf(j2 / 1000));
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0055, B:13:0x005b), top: B:10:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0035  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m1886e(com.apm.insight.entity.C0772a r5) {
        /*
            r4 = this;
            com.apm.insight.nativecrash.c$b r0 = r4.f1366c
            java.io.File r0 = r0.m1914b()
            java.io.File r0 = com.apm.insight.p020l.C0826o.m1755g(r0)
            boolean r1 = r0.exists()
            java.lang.String r2 = "NPTH_CATCH"
            if (r1 == 0) goto L23
            java.lang.String r0 = r0.getAbsolutePath()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r0 = com.apm.insight.p020l.C0833v.m1804a(r0)     // Catch: java.lang.Throwable -> L1b
            goto L25
        L1b:
            r0 = move-exception
            com.apm.insight.d r1 = com.apm.insight.C0761c.m1259a()
            r1.m1267a(r2, r0)
        L23:
            java.lang.String r0 = ""
        L25:
            com.apm.insight.nativecrash.c$b r1 = r4.f1366c
            java.io.File r1 = r1.m1914b()
            java.io.File r1 = com.apm.insight.p020l.C0826o.m1767o(r1)
            boolean r3 = r1.exists()
            if (r3 == 0) goto L55
            java.lang.String r1 = com.apm.insight.nativecrash.C0839c.a.m1908a(r1)
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L54
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            java.lang.String r0 = "\n"
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            goto L55
        L54:
            r0 = r1
        L55:
            boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> L61
            if (r1 != 0) goto L69
            java.lang.String r1 = "java_data"
            r5.m1329a(r1, r0)     // Catch: java.lang.Throwable -> L61
            goto L69
        L61:
            r5 = move-exception
            com.apm.insight.d r0 = com.apm.insight.C0761c.m1259a()
            r0.m1267a(r2, r5)
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.nativecrash.C0839c.m1886e(com.apm.insight.entity.a):void");
    }

    /* renamed from: f */
    private void m1887f(C0772a c0772a) {
        File m1734a = C0826o.m1734a(this.f1366c.m1914b());
        if (m1734a.exists()) {
            try {
                c0772a.m1329a("native_log", (Object) C0820i.m1684b(C0820i.m1669a(m1734a.getAbsolutePath(), "\n"), "\n"));
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
            }
        }
    }

    /* renamed from: g */
    private void m1888g(C0772a c0772a) {
        File m1758h = C0826o.m1758h(this.f1366c.m1914b());
        if (!m1758h.exists()) {
            NativeImpl.m1845a(m1758h.getAbsolutePath(), String.valueOf(C0790i.m1488i().getLogcatDumpCount()), String.valueOf(C0790i.m1488i().getLogcatLevel()));
        }
        JSONArray jSONArray = new JSONArray();
        String str = " " + this.f1366c.f1369c.m1874c().get("pid") + " ";
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(m1758h));
            try {
                if (m1758h.length() > 512000) {
                    bufferedReader2.skip(m1758h.length() - 512000);
                }
                while (true) {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        break;
                    }
                    if ((readLine.length() > 32 ? readLine.substring(0, 31) : readLine).contains(str)) {
                        jSONArray.put(readLine);
                    }
                }
                C0822k.m1698a(bufferedReader2);
            } catch (Throwable unused) {
                bufferedReader = bufferedReader2;
                C0822k.m1698a(bufferedReader);
                c0772a.m1329a("logcat", (Object) jSONArray);
            }
        } catch (Throwable unused2) {
        }
        c0772a.m1329a("logcat", (Object) jSONArray);
    }

    /* renamed from: h */
    private void m1889h(C0772a c0772a) {
        Map<String, String> m1896a = m1896a();
        if (m1896a == null || c0772a == null) {
            return;
        }
        String str = m1896a.get("process_name");
        if (str != null) {
            c0772a.m1329a("process_name", (Object) str);
        }
        String str2 = m1896a.get("start_time");
        if (str2 != null) {
            try {
                c0772a.m1321a(Long.decode(str2).longValue());
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
            }
        }
        String str3 = m1896a.get("pid");
        if (str3 != null) {
            try {
                c0772a.m1329a("pid", Long.decode(str3));
            } catch (Throwable th2) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th2);
            }
        }
        String str4 = m1896a.get("crash_thread_name");
        if (str4 != null) {
            c0772a.m1329a("crash_thread_name", (Object) str4);
        }
        String str5 = m1896a.get("crash_time");
        if (str5 != null) {
            try {
                c0772a.m1329a("crash_time", Long.decode(str5));
            } catch (Throwable th3) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th3);
            }
        }
        c0772a.m1329a("data", (Object) m1898b());
    }

    /* renamed from: i */
    public static long m1890i() {
        if (NativeImpl.m1860e()) {
            return Long.MAX_VALUE;
        }
        return Header.m1288a() ? 3891200L : 2867200L;
    }

    /* renamed from: m */
    public static boolean m1891m() {
        Boolean bool = f1363d;
        if (bool != null) {
            return bool.booleanValue();
        }
        String[] strArr = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};
        for (int i2 = 0; i2 < 11; i2++) {
            try {
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
            }
            if (new File(strArr[i2]).exists()) {
                Boolean bool2 = true;
                f1363d = bool2;
                return bool2.booleanValue();
            }
            continue;
        }
        Boolean bool3 = false;
        f1363d = bool3;
        return bool3.booleanValue();
    }

    /* renamed from: n */
    private Header m1892n() {
        Header header = new Header(this.f1364a);
        JSONObject m2167a = C0875s.m2157a().m2167a(this.f1366c.m1913a());
        if (m2167a != null) {
            header.m1304a(m2167a);
            header.m1306d();
            header.m1307e();
        }
        Header.m1290b(header);
        return header;
    }

    /* renamed from: o */
    private int m1893o() {
        return new c().m1916a();
    }

    /* renamed from: p */
    private int m1894p() {
        return new f().m1916a();
    }

    /* renamed from: q */
    private int m1895q() {
        return new d().m1916a();
    }

    /* renamed from: a */
    public Map<String, String> m1896a() {
        b bVar = this.f1366c;
        if (bVar != null) {
            return bVar.f1369c.m1874c();
        }
        return null;
    }

    /* renamed from: a */
    public void m1897a(File file) {
        this.f1366c = new b(file);
    }

    /* renamed from: b */
    public String m1898b() {
        b bVar = this.f1366c;
        if (bVar == null) {
            return null;
        }
        String m1931c = bVar.f1368b.m1931c();
        return (m1931c == null || m1931c.isEmpty()) ? this.f1366c.f1369c.m1873b() : m1931c;
    }

    /* renamed from: c */
    public boolean m1899c() {
        b bVar = this.f1366c;
        if (bVar != null) {
            return bVar.m1915c();
        }
        return false;
    }

    /* renamed from: d */
    public JSONObject m1900d() {
        File m1752f = C0826o.m1752f(this.f1366c.m1914b());
        if (!m1752f.exists()) {
            return null;
        }
        try {
            String m1688c = C0820i.m1688c(m1752f.getAbsolutePath());
            if (m1688c != null && !m1688c.isEmpty()) {
                return new JSONObject(m1688c);
            }
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
        }
        return null;
    }

    /* renamed from: e */
    public void m1901e() {
        try {
            File m1749e = C0826o.m1749e(this.f1366c.m1914b());
            File file = new File(m1749e.getAbsolutePath() + ".tmp'");
            if (file.exists()) {
                file.delete();
            }
            int i2 = 0;
            if (m1749e.exists()) {
                while (i2 < C0838b.m1875a()) {
                    File file2 = new File(m1749e.getAbsolutePath() + '.' + i2);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    i2++;
                }
                return;
            }
            C0772a c0772a = new C0772a();
            for (int i3 = 0; i3 < C0838b.m1875a(); i3++) {
                File file3 = new File(m1749e.getAbsolutePath() + '.' + i3);
                if (file3.exists()) {
                    try {
                        String m1688c = C0820i.m1688c(file3.getAbsolutePath());
                        if (!TextUtils.isEmpty(m1688c)) {
                            JSONObject jSONObject = new JSONObject(m1688c);
                            if (jSONObject.length() > 0) {
                                c0772a.m1337c(jSONObject);
                            }
                        }
                    } catch (JSONException e2) {
                        C0761c.m1259a().m1267a("NPTH_CATCH", e2);
                    }
                }
            }
            JSONObject m1343h = c0772a.m1343h();
            try {
                if (m1343h.length() != 0 && m1343h.opt(C7198a.a.f17412i) == null) {
                    C0772a.m1314a(m1343h, C0834w.m1830a(C0790i.m1486g()));
                }
            } catch (Throwable unused) {
            }
            if (m1343h.length() != 0) {
                this.f1365b = m1343h;
                C0820i.m1685b(file, m1343h, false);
                if (file.renameTo(m1749e)) {
                    while (i2 < C0838b.m1875a()) {
                        File file4 = new File(m1749e.getAbsolutePath() + '.' + i2);
                        if (file4.exists()) {
                            file4.delete();
                        }
                        i2++;
                    }
                }
            }
        } catch (IOException e3) {
            C0761c.m1259a().m1267a("NPTH_CATCH", e3);
        }
    }

    /* renamed from: f */
    public boolean m1902f() {
        ICrashFilter m1148b = C0790i.m1476b().m1148b();
        if (m1148b == null) {
            return true;
        }
        try {
            return m1148b.onNativeCrashFilter(m1898b(), "");
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
            return true;
        }
    }

    /* renamed from: g */
    public boolean m1903g() {
        return C0767a.m1274a().m1278a(C0826o.m1752f(this.f1366c.m1914b()).getAbsolutePath());
    }

    /* renamed from: h */
    public void m1904h() {
        C0767a.m1274a().m1277a(C0768a.m1279a(C0826o.m1752f(this.f1366c.m1914b()).getAbsolutePath()));
    }

    /* renamed from: j */
    public JSONObject m1905j() {
        try {
            C0772a c0772a = new C0772a();
            m1881a(c0772a);
            m1889h(c0772a);
            m1884c(c0772a);
            m1885d(c0772a);
            m1886e(c0772a);
            m1888g(c0772a);
            m1887f(c0772a);
            m1883b(c0772a);
            File m1752f = C0826o.m1752f(this.f1366c.m1914b());
            JSONObject m1343h = c0772a.m1343h();
            C0820i.m1675a(m1752f, m1343h, false);
            return m1343h;
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
            return null;
        }
    }

    /* renamed from: k */
    public boolean m1906k() {
        return C0820i.m1680a(this.f1366c.m1914b());
    }

    /* renamed from: l */
    public void m1907l() {
        try {
            C0820i.m1689c(this.f1366c.m1914b().getAbsolutePath(), Environment.getExternalStorageDirectory().getAbsolutePath() + "/localDebug/" + C0790i.m1486g().getPackageName() + "/" + this.f1366c.m1914b().getName() + ".zip");
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
        }
    }
}
