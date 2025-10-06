package com.ironsource.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.lifecycle.FragmentC6931b;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.ironsource.lifecycle.d */
/* loaded from: classes3.dex */
public class C6933d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: j */
    private static C6933d f14966j = new C6933d();

    /* renamed from: k */
    private static AtomicBoolean f14967k = new AtomicBoolean(false);

    /* renamed from: l */
    static final long f14968l = 700;

    /* renamed from: a */
    private String f14969a = "IronsourceLifecycleManager";

    /* renamed from: b */
    private int f14970b = 0;

    /* renamed from: c */
    private int f14971c = 0;

    /* renamed from: d */
    private boolean f14972d = true;

    /* renamed from: e */
    private boolean f14973e = true;

    /* renamed from: f */
    private EnumC6934e f14974f = EnumC6934e.NONE;

    /* renamed from: g */
    private List<InterfaceC6932c> f14975g = new CopyOnWriteArrayList();

    /* renamed from: h */
    private Runnable f14976h = new a();

    /* renamed from: i */
    private FragmentC6931b.a f14977i = new f();

    /* renamed from: com.ironsource.lifecycle.d$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6933d.this.m20724a();
            C6933d.this.m20726b();
        }
    }

    /* renamed from: com.ironsource.lifecycle.d$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = C6933d.this.f14975g.iterator();
            while (it.hasNext()) {
                ((InterfaceC6932c) it.next()).mo20714c();
            }
        }
    }

    /* renamed from: com.ironsource.lifecycle.d$c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = C6933d.this.f14975g.iterator();
            while (it.hasNext()) {
                ((InterfaceC6932c) it.next()).mo20712a();
            }
        }
    }

    /* renamed from: com.ironsource.lifecycle.d$d */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = C6933d.this.f14975g.iterator();
            while (it.hasNext()) {
                ((InterfaceC6932c) it.next()).mo20715d();
            }
        }
    }

    /* renamed from: com.ironsource.lifecycle.d$e */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = C6933d.this.f14975g.iterator();
            while (it.hasNext()) {
                ((InterfaceC6932c) it.next()).mo20713b();
            }
        }
    }

    /* renamed from: com.ironsource.lifecycle.d$f */
    class f implements FragmentC6931b.a {
        f() {
        }

        @Override // com.ironsource.lifecycle.FragmentC6931b.a
        /* renamed from: a */
        public void mo20722a(Activity activity) {
            C6933d.this.m20736c(activity);
        }

        @Override // com.ironsource.lifecycle.FragmentC6931b.a
        /* renamed from: b */
        public void mo20723b(Activity activity) {
        }

        @Override // com.ironsource.lifecycle.FragmentC6931b.a
        public void onResume(Activity activity) {
            C6933d.this.m20733b(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m20724a() {
        if (this.f14971c == 0) {
            this.f14972d = true;
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new d());
            this.f14974f = EnumC6934e.PAUSED;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m20726b() {
        if (this.f14970b == 0 && this.f14972d) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new e());
            this.f14973e = true;
            this.f14974f = EnumC6934e.STOPPED;
        }
    }

    /* renamed from: d */
    public static C6933d m20729d() {
        return f14966j;
    }

    /* renamed from: a */
    void m20730a(Activity activity) {
        int i2 = this.f14971c - 1;
        this.f14971c = i2;
        if (i2 == 0) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(this.f14976h, f14968l);
        }
    }

    /* renamed from: a */
    void m20731a(Context context) {
        Application application;
        if (!f14967k.compareAndSet(false, true) || (application = (Application) context.getApplicationContext()) == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this);
    }

    /* renamed from: a */
    public void m20732a(InterfaceC6932c interfaceC6932c) {
        if (!IronsourceLifecycleProvider.m20709a() || interfaceC6932c == null || this.f14975g.contains(interfaceC6932c)) {
            return;
        }
        this.f14975g.add(interfaceC6932c);
    }

    /* renamed from: b */
    void m20733b(Activity activity) {
        int i2 = this.f14971c + 1;
        this.f14971c = i2;
        if (i2 == 1) {
            if (!this.f14972d) {
                IronSourceThreadManager.INSTANCE.removeUiThreadTask(this.f14976h);
                return;
            }
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new c());
            this.f14972d = false;
            this.f14974f = EnumC6934e.RESUMED;
        }
    }

    /* renamed from: b */
    public void m20734b(InterfaceC6932c interfaceC6932c) {
        if (this.f14975g.contains(interfaceC6932c)) {
            this.f14975g.remove(interfaceC6932c);
        }
    }

    /* renamed from: c */
    public EnumC6934e m20735c() {
        return this.f14974f;
    }

    /* renamed from: c */
    void m20736c(Activity activity) {
        int i2 = this.f14970b + 1;
        this.f14970b = i2;
        if (i2 == 1 && this.f14973e) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b());
            this.f14973e = false;
            this.f14974f = EnumC6934e.STARTED;
        }
    }

    /* renamed from: d */
    void m20737d(Activity activity) {
        this.f14970b--;
        m20726b();
    }

    /* renamed from: e */
    public boolean m20738e() {
        return this.f14974f == EnumC6934e.STOPPED;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        FragmentC6931b.m20718b(activity);
        FragmentC6931b m20716a = FragmentC6931b.m20716a(activity);
        if (m20716a != null) {
            m20716a.m20721d(this.f14977i);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        m20730a(activity);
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
        m20737d(activity);
    }
}
