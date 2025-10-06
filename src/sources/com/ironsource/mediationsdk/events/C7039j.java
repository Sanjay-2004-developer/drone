package com.ironsource.mediationsdk.events;

import android.os.Handler;
import android.os.HandlerThread;
import com.ironsource.mediationsdk.logger.C7066e;

/* renamed from: com.ironsource.mediationsdk.events.j */
/* loaded from: classes3.dex */
public class C7039j extends Thread {

    /* renamed from: b */
    private static C7039j f15751b;

    /* renamed from: a */
    private a f15752a;

    /* renamed from: com.ironsource.mediationsdk.events.j$a */
    private class a extends HandlerThread {

        /* renamed from: a */
        private Handler f15753a;

        a(String str) {
            super(str);
            setUncaughtExceptionHandler(new C7066e());
        }

        /* renamed from: a */
        Handler m21485a() {
            return this.f15753a;
        }

        /* renamed from: b */
        void m21486b() {
            this.f15753a = new Handler(getLooper());
        }
    }

    private C7039j() {
        a aVar = new a(getClass().getSimpleName());
        this.f15752a = aVar;
        aVar.start();
        this.f15752a.m21486b();
    }

    /* renamed from: a */
    public static synchronized C7039j m21483a() {
        C7039j c7039j;
        synchronized (C7039j.class) {
            if (f15751b == null) {
                f15751b = new C7039j();
            }
            c7039j = f15751b;
        }
        return c7039j;
    }

    /* renamed from: a */
    public synchronized void m21484a(Runnable runnable) {
        a aVar = this.f15752a;
        if (aVar == null) {
            return;
        }
        Handler m21485a = aVar.m21485a();
        if (m21485a != null) {
            m21485a.post(runnable);
        }
    }
}
