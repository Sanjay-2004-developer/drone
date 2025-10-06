package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Window;
import androidx.work.WorkRequest;
import com.bytedance.sdk.openadsdk.ApmHelper;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ActivityLifecycleListener.java */
/* loaded from: classes2.dex */
public class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f7644a = false;

    /* renamed from: b, reason: collision with root package name */
    public static long f7645b;

    /* renamed from: c, reason: collision with root package name */
    public static long f7646c;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f7647d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    private final RunnableC0154a f7648e = new RunnableC0154a();

    /* renamed from: f, reason: collision with root package name */
    private final d f7649f = new d();

    /* renamed from: g, reason: collision with root package name */
    private final c f7650g = new c();

    /* renamed from: h, reason: collision with root package name */
    private final b f7651h = new b();

    /* renamed from: i, reason: collision with root package name */
    private int f7652i = 0;

    /* renamed from: j, reason: collision with root package name */
    private volatile CopyOnWriteArrayList<WeakReference<com.bytedance.sdk.component.adexpress.a>> f7653j = new CopyOnWriteArrayList<>();

    /* renamed from: k, reason: collision with root package name */
    private HandlerThread f7654k = null;

    /* renamed from: l, reason: collision with root package name */
    private Handler f7655l = null;

    /* renamed from: m, reason: collision with root package name */
    private volatile WeakReference<Activity> f7656m;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public a() {
        b();
    }

    private void b() {
        HandlerThread handlerThread = new HandlerThread("lifecycle", 10);
        this.f7654k = handlerThread;
        handlerThread.start();
        this.f7655l = new Handler(this.f7654k.getLooper());
    }

    private void a(Runnable runnable) {
        if (!this.f7654k.isAlive()) {
            b();
        }
        this.f7655l.post(runnable);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f7652i++;
        if (this.f7647d.get()) {
            a(this.f7651h);
        }
        this.f7647d.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        a(this.f7649f);
        if (!f7644a) {
            f7645b = System.currentTimeMillis();
            f7644a = true;
        }
        this.f7656m = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        int i2 = this.f7652i - 1;
        this.f7652i = i2;
        if (i2 < 0) {
            this.f7652i = 0;
        }
        if (ApmHelper.isIsInit()) {
            a(this.f7650g);
        }
    }

    /* compiled from: ActivityLifecycleListener.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.a$a, reason: collision with other inner class name */
    static class RunnableC0154a implements Runnable {
        RunnableC0154a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.g.f.d().execute(new com.bytedance.sdk.component.g.h("reportPvFromBackGround") { // from class: com.bytedance.sdk.openadsdk.utils.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    ApmHelper.reportPvFromBackGround();
                }
            });
        }
    }

    /* compiled from: ActivityLifecycleListener.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.core.l.b().removeMessages(1001);
            if (com.bytedance.sdk.openadsdk.core.o.a() == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.f.a.b();
        }
    }

    /* compiled from: ActivityLifecycleListener.java */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ApmHelper.isIsInit()) {
                Handler b2 = com.bytedance.sdk.openadsdk.core.l.b();
                Message obtain = Message.obtain(b2, a.this.f7648e);
                obtain.what = 1001;
                b2.sendMessageDelayed(obtain, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            }
        }
    }

    /* compiled from: ActivityLifecycleListener.java */
    private static class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.utils.o.h(com.bytedance.sdk.openadsdk.core.o.a())) {
                com.bytedance.sdk.openadsdk.b.a.d.a(com.bytedance.sdk.openadsdk.core.j.a(com.bytedance.sdk.openadsdk.core.o.a()));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.f7652i <= 0) {
            this.f7647d.set(true);
        }
        if (a()) {
            f7644a = false;
            com.bytedance.sdk.openadsdk.core.l.f6237b.set(false);
            f7646c = System.currentTimeMillis();
            a(this.f7651h);
        }
        a(new e(f7645b, f7646c, a()));
    }

    /* compiled from: ActivityLifecycleListener.java */
    public class e implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private long f7661b;

        /* renamed from: c, reason: collision with root package name */
        private long f7662c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f7663d;

        public e(long j2, long j3, boolean z) {
            this.f7661b = j2;
            this.f7662c = j3;
            this.f7663d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7663d) {
                com.bytedance.sdk.openadsdk.j.b.a().a(this.f7661b / 1000, this.f7662c / 1000);
            }
            a.this.c();
        }
    }

    public void a(com.bytedance.sdk.component.adexpress.a aVar) {
        this.f7653j.add(new WeakReference<>(aVar));
    }

    public boolean b(com.bytedance.sdk.component.adexpress.a aVar) {
        return this.f7653j.remove(new WeakReference(aVar));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.f7653j != null && this.f7653j.size() > 0) {
            Iterator<WeakReference<com.bytedance.sdk.component.adexpress.a>> it = this.f7653j.iterator();
            while (it.hasNext()) {
                WeakReference<com.bytedance.sdk.component.adexpress.a> next = it.next();
                if (next != null && next.get() != null) {
                    try {
                        next.get().a(activity);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        }
        if (this.f7656m == null || this.f7656m.get() != activity) {
            return;
        }
        this.f7656m = null;
    }

    public boolean a() {
        return this.f7647d.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        com.bytedance.sdk.openadsdk.b.a.a.a();
    }

    public boolean a(boolean z) {
        Activity activity;
        Window window;
        return (this.f7656m == null || (activity = this.f7656m.get()) == null || (window = activity.getWindow()) == null) ? z : window.getDecorView().hasWindowFocus();
    }
}
