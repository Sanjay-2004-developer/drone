package com.pgl.ssdk;

import java.lang.Thread;

/* loaded from: classes4.dex */
public class m implements Thread.UncaughtExceptionHandler {

    /* renamed from: c, reason: collision with root package name */
    private static volatile m f17115c;

    /* renamed from: b, reason: collision with root package name */
    private volatile boolean f17117b = false;

    /* renamed from: a, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f17116a = Thread.getDefaultUncaughtExceptionHandler();

    private m() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public static m b() {
        if (f17115c == null) {
            synchronized (m.class) {
                if (f17115c == null) {
                    f17115c = new m();
                }
            }
        }
        return f17115c;
    }

    public boolean a() {
        return this.f17117b;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f17117b = true;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f17116a;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
