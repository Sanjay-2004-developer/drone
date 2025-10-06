package com.apm.insight;

import android.app.Application;
import android.content.Context;
import com.apm.insight.p007a.InterfaceC0747b;
import com.apm.insight.p007a.InterfaceC0748c;
import com.apm.insight.p019k.InterfaceC0806h;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0829r;
import com.apm.insight.runtime.C0871o;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.InterfaceC0866j;
import java.util.Map;

/* loaded from: classes.dex */
public final class Npth {
    private static boolean sInit;

    public static void addAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            C0790i.m1476b().m1150b(attachUserData, crashType);
        }
    }

    public static void addAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            C0790i.m1476b().m1144a(attachUserData, crashType);
        }
    }

    public static void addTags(Map<? extends String, ? extends String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        C0790i.m1476b().m1147a(map);
    }

    public static void checkInnerNpth(boolean z) {
        C0871o.m2123c(z);
    }

    public static void dumpHprof(String str) {
        C0871o.m2122c(str);
    }

    public static void enableALogCollector(String str, InterfaceC0747b interfaceC0747b, InterfaceC0748c interfaceC0748c) {
        C0871o.m2108a(str, interfaceC0747b, interfaceC0748c);
    }

    public static void enableAnrInfo(boolean z) {
        C0871o.m2118b(z);
    }

    public static void enableLoopMonitor(boolean z) {
        C0871o.m2113a(z);
    }

    public static void enableNativeDump(boolean z) {
        C0871o.m2125d(z);
    }

    public static void enableThreadsBoost() {
        C0790i.m1468a(1);
    }

    public static ConfigManager getConfigManager() {
        return C0790i.m1488i();
    }

    public static boolean hasCrash() {
        return C0871o.m2137k();
    }

    public static boolean hasCrashWhenJavaCrash() {
        return C0871o.m2138l();
    }

    public static boolean hasCrashWhenNativeCrash() {
        return C0871o.m2139m();
    }

    public static synchronized void init(Application application, Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3, boolean z4, long j2) {
        synchronized (Npth.class) {
            if (sInit) {
                return;
            }
            sInit = true;
            C0871o.m2099a(application, context, true, true, true, true, j2);
            C0790i.m1472a(application, context, iCommonParams);
            Map<String, Object> m2047a = C0790i.m1466a().m2047a();
            MonitorCrash init = MonitorCrash.init(context, String.valueOf(C0829r.m1780a(m2047a.get("aid"), 4444)), C0829r.m1780a(m2047a.get("update_version_code"), 0), String.valueOf(m2047a.get("app_version")));
            if (init != null) {
                init.config().setDeviceId(C0790i.m1466a().m2050d()).setChannel(String.valueOf(m2047a.get("channel")));
            }
        }
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams) {
        synchronized (Npth.class) {
            init(context, iCommonParams, true, false, false);
        }
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3) {
        synchronized (Npth.class) {
            init(context, iCommonParams, z, z, z2, z3);
        }
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3, boolean z4) {
        synchronized (Npth.class) {
            init(context, iCommonParams, z, z2, z3, z4, 0L);
        }
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3, boolean z4, long j2) {
        Application application;
        Context context2 = context;
        synchronized (Npth.class) {
            if (C0790i.m1487h() != null) {
                application = C0790i.m1487h();
            } else if (context2 instanceof Application) {
                application = (Application) context2;
                if (application.getBaseContext() == null) {
                    throw new IllegalArgumentException("The Application passed in when init has not been attached, please pass a attachBaseContext as param and call Npth.setApplication(Application) before init.");
                }
            } else {
                application = (Application) context.getApplicationContext();
                if (application == null) {
                    throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");
                }
                if (application.getBaseContext() != null) {
                    context2 = application.getBaseContext();
                }
            }
            init(application, context2, iCommonParams, z, z2, z3, z4, j2);
        }
    }

    public static synchronized void initMiniApp(Context context, ICommonParams iCommonParams) {
        synchronized (Npth.class) {
            C0790i.m1475a(true);
            init(context, iCommonParams, true, false, true, true);
        }
    }

    public static synchronized void initMiniApp(Context context, ICommonParams iCommonParams, int i2, String str) {
        synchronized (Npth.class) {
            C0790i.m1475a(true);
            C0790i.m1477b(i2, str);
            init(context, iCommonParams, true, true, true, true);
        }
    }

    public static boolean isANREnable() {
        return C0871o.m2124c();
    }

    public static boolean isInit() {
        return sInit;
    }

    public static boolean isJavaCrashEnable() {
        return C0871o.m2119b();
    }

    public static boolean isNativeCrashEnable() {
        return C0871o.m2126d();
    }

    public static boolean isRunning() {
        return C0871o.m2135i();
    }

    public static boolean isStopUpload() {
        return C0871o.m2140n();
    }

    public static void openANRMonitor() {
        C0871o.m2131g();
    }

    public static void openJavaCrashMonitor() {
        C0871o.m2129f();
    }

    public static boolean openNativeCrashMonitor() {
        return C0871o.m2134h();
    }

    public static void registerCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        C0871o.m2101a(iCrashCallback, crashType);
    }

    public static void registerOOMCallback(IOOMCallback iOOMCallback) {
        C0871o.m2102a(iOOMCallback);
    }

    public static void registerSdk(int i2, String str) {
        C0790i.m1469a(i2, str);
    }

    public static void removeAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            C0790i.m1476b().m1151b(crashType, attachUserData);
        }
    }

    public static void removeAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            C0790i.m1476b().m1145a(crashType, attachUserData);
        }
    }

    public static void reportDartError(String str) {
        C0871o.m2107a(str);
    }

    public static void reportDartError(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, InterfaceC0780g interfaceC0780g) {
        C0871o.m2110a(str, map, map2, interfaceC0780g);
    }

    public static void reportDartError(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, Map<String, String> map3, InterfaceC0780g interfaceC0780g) {
        C0871o.m2111a(str, map, map2, map3, interfaceC0780g);
    }

    @Deprecated
    public static void reportError(String str) {
        C0871o.m2117b(str);
    }

    @Deprecated
    public static void reportError(Throwable th) {
        C0871o.m2112a(th);
    }

    public static void setAlogFlushAddr(long j2) {
        C0871o.m2098a(j2);
    }

    public static void setAlogFlushV2Addr(long j2) {
        C0871o.m2115b(j2);
    }

    public static void setAlogLogDirAddr(long j2) {
        C0871o.m2121c(j2);
    }

    public static void setAlogWriteAddr(long j2) {
    }

    public static void setAnrInfoFileObserver(String str, InterfaceC0777f interfaceC0777f) {
        C0871o.m2109a(str, interfaceC0777f);
    }

    public static void setApplication(Application application) {
        C0790i.m1470a(application);
    }

    @Deprecated
    public static void setAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            C0790i.m1476b().m1144a(attachUserData, crashType);
        }
    }

    public static void setBusiness(String str) {
        if (str != null) {
            C0790i.m1474a(str);
        }
    }

    public static void setCrashFilter(ICrashFilter iCrashFilter) {
        C0790i.m1476b().m1146a(iCrashFilter);
    }

    public static void setCurProcessName(String str) {
        C0812a.m1626a(str);
    }

    public static void setEncryptImpl(InterfaceC0766e interfaceC0766e) {
        C0871o.m2104a(interfaceC0766e);
    }

    public static void setLogcatImpl(InterfaceC0866j interfaceC0866j) {
        C0871o.m2106a(interfaceC0866j);
    }

    public static void setRequestIntercept(InterfaceC0806h interfaceC0806h) {
        C0871o.m2105a(interfaceC0806h);
    }

    public static void stopAnr() {
        C0871o.m2136j();
    }

    public static void stopUpload() {
        C0871o.m2141o();
    }

    public static void unregisterCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        C0871o.m2116b(iCrashCallback, crashType);
    }

    public static void unregisterOOMCallback(IOOMCallback iOOMCallback, CrashType crashType) {
        C0871o.m2103a(iOOMCallback, crashType);
    }
}
