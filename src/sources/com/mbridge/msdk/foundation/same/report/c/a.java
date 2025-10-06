package com.mbridge.msdk.foundation.same.report.c;

/* compiled from: LogFileController.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f14036a = "a";

    /* renamed from: b, reason: collision with root package name */
    private static a f14037b;

    private a() {
    }

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (f14037b == null) {
                f14037b = new a();
            }
            aVar = f14037b;
        }
        return aVar;
    }
}
