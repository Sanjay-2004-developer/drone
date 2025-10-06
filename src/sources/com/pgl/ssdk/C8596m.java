package com.pgl.ssdk;

import java.lang.Thread;

/* renamed from: com.pgl.ssdk.m */
/* loaded from: classes4.dex */
public class C8596m implements Thread.UncaughtExceptionHandler {

    /* renamed from: c */
    private static volatile C8596m f24685c;

    /* renamed from: b */
    private volatile boolean f24687b = false;

    /* renamed from: a */
    private final Thread.UncaughtExceptionHandler f24686a = Thread.getDefaultUncaughtExceptionHandler();

    private C8596m() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* renamed from: b */
    public static C8596m m29083b() {
        if (f24685c == null) {
            synchronized (C8596m.class) {
                if (f24685c == null) {
                    f24685c = new C8596m();
                }
            }
        }
        return f24685c;
    }

    /* renamed from: a */
    public boolean m29084a() {
        return this.f24687b;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f24687b = true;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f24686a;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
