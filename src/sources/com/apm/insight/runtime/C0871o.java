package com.apm.insight.runtime;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.apm.insight.C0790i;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import com.apm.insight.InterfaceC0766e;
import com.apm.insight.InterfaceC0777f;
import com.apm.insight.InterfaceC0780g;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p007a.C0746a;
import com.apm.insight.p007a.InterfaceC0747b;
import com.apm.insight.p007a.InterfaceC0748c;
import com.apm.insight.p008b.C0752c;
import com.apm.insight.p008b.C0753d;
import com.apm.insight.p008b.C0756g;
import com.apm.insight.p010d.C0765a;
import com.apm.insight.p015g.C0781a;
import com.apm.insight.p015g.C0784d;
import com.apm.insight.p017i.C0792b;
import com.apm.insight.p019k.C0803e;
import com.apm.insight.p019k.InterfaceC0806h;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0826o;
import com.apm.insight.p020l.C0828q;
import java.io.File;
import java.util.Map;

/* renamed from: com.apm.insight.runtime.o */
/* loaded from: classes.dex */
public class C0871o {

    /* renamed from: a */
    private static boolean f1489a = false;

    /* renamed from: b */
    private static boolean f1490b = false;

    /* renamed from: c */
    private static boolean f1491c = false;

    /* renamed from: d */
    private static boolean f1492d = false;

    /* renamed from: e */
    private static boolean f1493e = false;

    /* renamed from: f */
    private static C0859c f1494f = new C0859c();

    /* renamed from: g */
    private static volatile boolean f1495g = false;

    /* renamed from: h */
    private static boolean f1496h = false;

    /* renamed from: a */
    public static C0859c m2097a() {
        return f1494f;
    }

    /* renamed from: a */
    public static void m2098a(long j2) {
        NativeImpl.m1843a(j2);
    }

    /* renamed from: a */
    public static synchronized void m2099a(Application application, Context context, boolean z, boolean z2, boolean z3, boolean z4, long j2) {
        synchronized (C0871o.class) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (f1489a) {
                return;
            }
            f1489a = true;
            if (context == null || application == null) {
                throw new IllegalArgumentException("context or Application must be not null.");
            }
            C0790i.m1471a(application, context);
            if (C0790i.m1499t() && (m2114a(application) || m2120b(application) || m2143q())) {
                Log.e("apminsight", "Inner npth checked.");
                return;
            }
            if (z || z2) {
                C0781a m1397a = C0781a.m1397a();
                if (z2) {
                    m1397a.m1413a(new C0792b(context));
                }
                if (z) {
                    m1397a.m1416b(new C0784d(context));
                }
                f1490b = true;
            }
            NativeImpl.m1847a();
            if (z3) {
                boolean m1848a = NativeImpl.m1848a(context);
                f1492d = m1848a;
                if (!m1848a) {
                    f1493e = true;
                }
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                f1495g = true;
                NativeImpl.m1866h();
            }
            m2132g(z4);
            C0828q.m1772a((Object) ("Npth.init takes " + (SystemClock.uptimeMillis() - uptimeMillis) + " ms."));
        }
    }

    /* renamed from: a */
    public static synchronized void m2100a(Context context, boolean z, boolean z2, boolean z3, boolean z4, long j2) {
        Application application;
        synchronized (C0871o.class) {
            if (C0790i.m1487h() != null) {
                application = C0790i.m1487h();
            } else if (context instanceof Application) {
                application = (Application) context;
                if (application.getBaseContext() == null) {
                    throw new IllegalArgumentException("The Application passed in when init has not been attached, please pass a attachBaseContext as param and call Npth.setApplication(Application) before init.");
                }
            } else {
                application = (Application) context.getApplicationContext();
                if (application == null) {
                    throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");
                }
                if (application.getBaseContext() != null) {
                    context = application.getBaseContext();
                }
            }
            m2099a(application, context, z, z2, z3, z4, j2);
        }
    }

    /* renamed from: a */
    public static void m2101a(ICrashCallback iCrashCallback, CrashType crashType) {
        m2097a().m2037a(iCrashCallback, crashType);
    }

    /* renamed from: a */
    public static void m2102a(IOOMCallback iOOMCallback) {
        m2097a().m2038a(iOOMCallback);
    }

    /* renamed from: a */
    public static void m2103a(IOOMCallback iOOMCallback, CrashType crashType) {
        m2097a().m2041b(iOOMCallback);
    }

    /* renamed from: a */
    public static void m2104a(InterfaceC0766e interfaceC0766e) {
        C0790i.m1488i().setEncryptImpl(interfaceC0766e);
    }

    /* renamed from: a */
    public static void m2105a(InterfaceC0806h interfaceC0806h) {
        C0803e.m1566a(interfaceC0806h);
    }

    /* renamed from: a */
    public static void m2106a(InterfaceC0866j interfaceC0866j) {
        C0867k.m2078a(interfaceC0866j);
    }

    /* renamed from: a */
    public static void m2107a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C0765a.m1270a(str);
    }

    /* renamed from: a */
    public static void m2108a(String str, InterfaceC0747b interfaceC0747b, InterfaceC0748c interfaceC0748c) {
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return;
        }
        C0746a.m1152a().m1155a(str, interfaceC0747b, interfaceC0748c);
    }

    /* renamed from: a */
    public static void m2109a(final String str, final InterfaceC0777f interfaceC0777f) {
        C0872p.m2145b().m2196a(new Runnable() { // from class: com.apm.insight.runtime.o.1
            @Override // java.lang.Runnable
            public void run() {
                if (C0812a.m1631b(C0790i.m1486g())) {
                    C0753d.m1199a(str, interfaceC0777f);
                }
            }
        });
    }

    /* renamed from: a */
    public static void m2110a(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, InterfaceC0780g interfaceC0780g) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C0765a.m1271a(str, map, map2, interfaceC0780g);
    }

    /* renamed from: a */
    public static void m2111a(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, Map<String, String> map3, InterfaceC0780g interfaceC0780g) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C0765a.m1272a(str, map, map2, map3, interfaceC0780g);
    }

    @Deprecated
    /* renamed from: a */
    public static void m2112a(Throwable th) {
        if (C0790i.m1488i().isReportErrorEnable()) {
            C0781a.m1401a(th);
        }
    }

    /* renamed from: a */
    public static void m2113a(boolean z) {
        C0790i.m1478b(z);
    }

    /* renamed from: a */
    private static boolean m2114a(Context context) {
        try {
            return new File(C0826o.m1762j(context), "npth").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static void m2115b(long j2) {
        NativeImpl.m1851b(j2);
    }

    /* renamed from: b */
    public static void m2116b(ICrashCallback iCrashCallback, CrashType crashType) {
        m2097a().m2040b(iCrashCallback, crashType);
    }

    @Deprecated
    /* renamed from: b */
    public static void m2117b(String str) {
        if (C0790i.m1488i().isReportErrorEnable()) {
            C0781a.m1406c(str);
        }
    }

    /* renamed from: b */
    public static void m2118b(boolean z) {
        C0790i.m1480c(z);
    }

    /* renamed from: b */
    public static boolean m2119b() {
        return f1490b;
    }

    /* renamed from: b */
    private static boolean m2120b(Context context) {
        try {
            return new File(context.getApplicationInfo().nativeLibraryDir, "libnpth.so").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static void m2121c(long j2) {
        NativeImpl.m1856c(j2);
    }

    /* renamed from: c */
    public static void m2122c(String str) {
        NativeImpl.m1852b(str);
    }

    /* renamed from: c */
    public static void m2123c(boolean z) {
        C0790i.m1481d(z);
    }

    /* renamed from: c */
    public static boolean m2124c() {
        return f1491c;
    }

    /* renamed from: d */
    public static void m2125d(boolean z) {
        C0790i.m1484e(z);
    }

    /* renamed from: d */
    public static boolean m2126d() {
        return f1492d;
    }

    /* renamed from: e */
    public static boolean m2127e() {
        return f1489a;
    }

    /* renamed from: f */
    public static void m2129f() {
        if (!f1489a || f1490b) {
            return;
        }
        Context m1486g = C0790i.m1486g();
        C0781a m1397a = C0781a.m1397a();
        m1397a.m1413a(new C0792b(m1486g));
        m1397a.m1416b(new C0784d(m1486g));
    }

    /* renamed from: g */
    public static void m2131g() {
        if (f1489a) {
            C0756g.m1208a(C0790i.m1486g()).m1211c();
            f1491c = true;
        }
    }

    /* renamed from: g */
    private static void m2132g(final boolean z) {
        C0872p.m2145b().m2197a(new Runnable() { // from class: com.apm.insight.runtime.o.2
            @Override // java.lang.Runnable
            public void run() {
                if (!C0871o.f1495g) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.apm.insight.runtime.o.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            boolean unused = C0871o.f1495g = true;
                            NativeImpl.m1866h();
                        }
                    });
                }
                C0871o.m2133h(z);
            }
        }, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x004f  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m2133h(boolean r3) {
        /*
            android.content.Context r0 = com.apm.insight.C0790i.m1486g()
            com.apm.insight.runtime.p021a.C0851f.m2028a()
            com.apm.insight.runtime.C0869m.m2087a()
            java.lang.String r1 = "Npth.initAsync-createCallbackThread"
            com.apm.insight.C0798k.m1514a(r1)
            int r1 = com.apm.insight.nativecrash.NativeImpl.m1849b()
            com.apm.insight.C0798k.m1513a()
            com.apm.insight.nativecrash.NativeImpl.m1855c()
            boolean r2 = com.apm.insight.runtime.C0871o.f1493e
            if (r2 == 0) goto L27
            com.apm.insight.d r1 = com.apm.insight.C0761c.m1259a()
            java.lang.String r2 = "NativeLibraryLoad faild"
        L23:
            r1.m1265a(r2)
            goto L30
        L27:
            if (r1 >= 0) goto L30
            com.apm.insight.d r1 = com.apm.insight.C0761c.m1259a()
            java.lang.String r2 = "createCallbackThread faild"
            goto L23
        L30:
            java.lang.String r1 = "Npth.initAsync-NpthDataManager"
            com.apm.insight.C0798k.m1514a(r1)
            com.apm.insight.e.a r1 = com.apm.insight.p011e.C0767a.m1274a()
            r1.m1276a(r0)
            com.apm.insight.C0798k.m1513a()
            com.apm.insight.C0761c.m1259a()
            java.lang.String r1 = "Npth.initAsync-LaunchScanner"
            com.apm.insight.C0798k.m1514a(r1)
            com.apm.insight.p019k.RunnableC0807i.m1600a(r0)
            com.apm.insight.C0798k.m1513a()
            if (r3 == 0) goto L60
            java.lang.String r1 = "Npth.initAsync-CrashANRHandler"
            com.apm.insight.C0798k.m1514a(r1)
            com.apm.insight.b.g r0 = com.apm.insight.p008b.C0756g.m1208a(r0)
            r0.m1211c()
            com.apm.insight.C0798k.m1513a()
            com.apm.insight.runtime.C0871o.f1491c = r3
        L60:
            java.lang.String r3 = "Npth.initAsync-EventUploadQueue"
            com.apm.insight.C0798k.m1514a(r3)
            com.apm.insight.k.g r3 = com.apm.insight.p019k.C0805g.m1586a()
            r3.m1597b()
            com.apm.insight.C0798k.m1513a()
            java.lang.String r3 = "Npth.initAsync-BlockMonitor"
            com.apm.insight.C0798k.m1514a(r3)
            com.apm.insight.C0798k.m1513a()
            java.lang.String r3 = "Npth.initAsync-OriginExceptionMonitor"
            com.apm.insight.C0798k.m1514a(r3)
            com.apm.insight.C0798k.m1513a()
            com.apm.insight.nativecrash.NativeImpl.m1861f()
            com.apm.insight.C0793j.m1505a()
            com.apm.insight.p019k.C0809k.m1614d()
            com.apm.insight.nativecrash.NativeImpl.m1869j()
            java.lang.String r3 = "afterNpthInitAsync"
            java.lang.String r0 = "noValue"
            com.apm.insight.runtime.C0874r.m2155a(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.C0871o.m2133h(boolean):void");
    }

    /* renamed from: h */
    public static boolean m2134h() {
        if (f1489a && !f1492d) {
            boolean m1848a = NativeImpl.m1848a(C0790i.m1486g());
            f1492d = m1848a;
            if (!m1848a) {
                f1493e = true;
            }
        }
        return f1492d;
    }

    /* renamed from: i */
    public static boolean m2135i() {
        return C0752c.m1192c();
    }

    /* renamed from: j */
    public static void m2136j() {
        if (f1489a) {
            C0756g.m1208a(C0790i.m1486g()).m1212d();
            f1491c = false;
        }
    }

    /* renamed from: k */
    public static boolean m2137k() {
        return C0781a.m1404b() || NativeImpl.m1858d();
    }

    /* renamed from: l */
    public static boolean m2138l() {
        return C0781a.m1408c() || NativeImpl.m1858d();
    }

    /* renamed from: m */
    public static boolean m2139m() {
        return C0781a.m1404b();
    }

    /* renamed from: n */
    public static boolean m2140n() {
        return f1496h;
    }

    /* renamed from: o */
    public static void m2141o() {
        f1496h = true;
    }

    /* renamed from: q */
    private static boolean m2143q() {
        return false;
    }
}
