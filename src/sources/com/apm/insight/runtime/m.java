package com.apm.insight.runtime;

import com.apm.insight.MonitorCrash;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private static MonitorCrash f1313a = null;

    /* renamed from: b, reason: collision with root package name */
    private static int f1314b = -1;

    /* renamed from: c, reason: collision with root package name */
    private static int f1315c;

    public static MonitorCrash a() {
        if (f1313a == null) {
            MonitorCrash initSDK = MonitorCrash.initSDK(com.apm.insight.i.g(), "239017", 1030838L, "1.3.8.nourl-alpha.18", "com.apm.insight");
            f1313a = initSDK;
            initSDK.config().setChannel("release");
        }
        return f1313a;
    }

    public static void a(Throwable th, String str) {
        if (com.apm.insight.i.g() != null && b()) {
            a().reportCustomErr(str, "INNER", th);
        }
    }

    private static boolean b() {
        if (f1314b == -1) {
            f1314b = 5;
        }
        int i2 = f1315c;
        if (i2 >= f1314b) {
            return false;
        }
        f1315c = i2 + 1;
        return true;
    }
}
