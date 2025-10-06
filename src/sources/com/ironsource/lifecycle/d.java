package com.ironsource.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.lifecycle.b;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: j, reason: collision with root package name */
    private static d f9073j = new d();

    /* renamed from: k, reason: collision with root package name */
    private static AtomicBoolean f9074k = new AtomicBoolean(false);

    /* renamed from: l, reason: collision with root package name */
    static final long f9075l = 700;

    /* renamed from: a, reason: collision with root package name */
    private String f9076a = "IronsourceLifecycleManager";

    /* renamed from: b, reason: collision with root package name */
    private int f9077b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f9078c = 0;

    /* renamed from: d, reason: collision with root package name */
    private boolean f9079d = true;

    /* renamed from: e, reason: collision with root package name */
    private boolean f9080e = true;

    /* renamed from: f, reason: collision with root package name */
    private com.ironsource.lifecycle.e f9081f = com.ironsource.lifecycle.e.NONE;

    /* renamed from: g, reason: collision with root package name */
    private List<com.ironsource.lifecycle.c> f9082g = new CopyOnWriteArrayList();

    /* renamed from: h, reason: collision with root package name */
    private Runnable f9083h = new a();

    /* renamed from: i, reason: collision with root package name */
    private b.a f9084i = new f();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.a();
            d.this.b();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = d.this.f9082g.iterator();
            while (it.hasNext()) {
                ((com.ironsource.lifecycle.c) it.next()).c();
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = d.this.f9082g.iterator();
            while (it.hasNext()) {
                ((com.ironsource.lifecycle.c) it.next()).a();
            }
        }
    }

    /* renamed from: com.ironsource.lifecycle.d$d, reason: collision with other inner class name */
    class RunnableC0218d implements Runnable {
        RunnableC0218d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = d.this.f9082g.iterator();
            while (it.hasNext()) {
                ((com.ironsource.lifecycle.c) it.next()).d();
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = d.this.f9082g.iterator();
            while (it.hasNext()) {
                ((com.ironsource.lifecycle.c) it.next()).b();
            }
        }
    }

    class f implements b.a {
        f() {
        }

        @Override // com.ironsource.lifecycle.b.a
        public void a(Activity activity) {
            d.this.c(activity);
        }

        @Override // com.ironsource.lifecycle.b.a
        public void b(Activity activity) {
        }

        @Override // com.ironsource.lifecycle.b.a
        public void onResume(Activity activity) {
            d.this.b(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.f9078c == 0) {
            this.f9079d = true;
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new RunnableC0218d());
            this.f9081f = com.ironsource.lifecycle.e.PAUSED;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f9077b == 0 && this.f9079d) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new e());
            this.f9080e = true;
            this.f9081f = com.ironsource.lifecycle.e.STOPPED;
        }
    }

    public static d d() {
        return f9073j;
    }

    void a(Activity activity) {
        int i2 = this.f9078c - 1;
        this.f9078c = i2;
        if (i2 == 0) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(this.f9083h, f9075l);
        }
    }

    void a(Context context) {
        Application application;
        if (!f9074k.compareAndSet(false, true) || (application = (Application) context.getApplicationContext()) == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this);
    }

    public void a(com.ironsource.lifecycle.c cVar) {
        if (!IronsourceLifecycleProvider.a() || cVar == null || this.f9082g.contains(cVar)) {
            return;
        }
        this.f9082g.add(cVar);
    }

    void b(Activity activity) {
        int i2 = this.f9078c + 1;
        this.f9078c = i2;
        if (i2 == 1) {
            if (!this.f9079d) {
                IronSourceThreadManager.INSTANCE.removeUiThreadTask(this.f9083h);
                return;
            }
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new c());
            this.f9079d = false;
            this.f9081f = com.ironsource.lifecycle.e.RESUMED;
        }
    }

    public void b(com.ironsource.lifecycle.c cVar) {
        if (this.f9082g.contains(cVar)) {
            this.f9082g.remove(cVar);
        }
    }

    public com.ironsource.lifecycle.e c() {
        return this.f9081f;
    }

    void c(Activity activity) {
        int i2 = this.f9077b + 1;
        this.f9077b = i2;
        if (i2 == 1 && this.f9080e) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b());
            this.f9080e = false;
            this.f9081f = com.ironsource.lifecycle.e.STARTED;
        }
    }

    void d(Activity activity) {
        this.f9077b--;
        b();
    }

    public boolean e() {
        return this.f9081f == com.ironsource.lifecycle.e.STOPPED;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        com.ironsource.lifecycle.b.b(activity);
        com.ironsource.lifecycle.b a2 = com.ironsource.lifecycle.b.a(activity);
        if (a2 != null) {
            a2.d(this.f9084i);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        d(activity);
    }
}
