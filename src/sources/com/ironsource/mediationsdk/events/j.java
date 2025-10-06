package com.ironsource.mediationsdk.events;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes3.dex */
public class j extends Thread {

    /* renamed from: b, reason: collision with root package name */
    private static j f9752b;

    /* renamed from: a, reason: collision with root package name */
    private a f9753a;

    private class a extends HandlerThread {

        /* renamed from: a, reason: collision with root package name */
        private Handler f9754a;

        a(String str) {
            super(str);
            setUncaughtExceptionHandler(new com.ironsource.mediationsdk.logger.e());
        }

        Handler a() {
            return this.f9754a;
        }

        void b() {
            this.f9754a = new Handler(getLooper());
        }
    }

    private j() {
        a aVar = new a(getClass().getSimpleName());
        this.f9753a = aVar;
        aVar.start();
        this.f9753a.b();
    }

    public static synchronized j a() {
        j jVar;
        synchronized (j.class) {
            if (f9752b == null) {
                f9752b = new j();
            }
            jVar = f9752b;
        }
        return jVar;
    }

    public synchronized void a(Runnable runnable) {
        a aVar = this.f9753a;
        if (aVar == null) {
            return;
        }
        Handler a2 = aVar.a();
        if (a2 != null) {
            a2.post(runnable);
        }
    }
}
