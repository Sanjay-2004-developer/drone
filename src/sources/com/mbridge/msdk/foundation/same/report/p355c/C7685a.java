package com.mbridge.msdk.foundation.same.report.p355c;

/* compiled from: LogFileController.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.c.a */
/* loaded from: classes3.dex */
public class C7685a {

    /* renamed from: a */
    public static final String f20945a = "a";

    /* renamed from: b */
    private static C7685a f20946b;

    private C7685a() {
    }

    /* renamed from: a */
    public static synchronized C7685a m26019a() {
        C7685a c7685a;
        synchronized (C7685a.class) {
            if (f20946b == null) {
                f20946b = new C7685a();
            }
            c7685a = f20946b;
        }
        return c7685a;
    }
}
