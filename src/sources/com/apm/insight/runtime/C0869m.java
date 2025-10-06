package com.apm.insight.runtime;

import com.apm.insight.C0790i;
import com.apm.insight.MonitorCrash;

/* renamed from: com.apm.insight.runtime.m */
/* loaded from: classes.dex */
public class C0869m {

    /* renamed from: a */
    private static MonitorCrash f1485a = null;

    /* renamed from: b */
    private static int f1486b = -1;

    /* renamed from: c */
    private static int f1487c;

    /* renamed from: a */
    public static MonitorCrash m2087a() {
        if (f1485a == null) {
            MonitorCrash initSDK = MonitorCrash.initSDK(C0790i.m1486g(), "239017", 1030838L, "1.3.8.nourl-alpha.18", "com.apm.insight");
            f1485a = initSDK;
            initSDK.config().setChannel("release");
        }
        return f1485a;
    }

    /* renamed from: a */
    public static void m2088a(Throwable th, String str) {
        if (C0790i.m1486g() != null && m2089b()) {
            m2087a().reportCustomErr(str, "INNER", th);
        }
    }

    /* renamed from: b */
    private static boolean m2089b() {
        if (f1486b == -1) {
            f1486b = 5;
        }
        int i2 = f1487c;
        if (i2 >= f1486b) {
            return false;
        }
        f1487c = i2 + 1;
        return true;
    }
}
