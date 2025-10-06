package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Window;
import androidx.work.WorkRequest;
import com.bytedance.sdk.component.adexpress.InterfaceC2134a;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.p211g.C2511f;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.C2924j;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.p245f.C2896a;
import com.bytedance.sdk.openadsdk.p221b.p222a.C2687a;
import com.bytedance.sdk.openadsdk.p221b.p222a.C2690d;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ActivityLifecycleListener.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.a */
/* loaded from: classes2.dex */
public class C3161a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public static boolean f13012a = false;

    /* renamed from: b */
    public static long f13013b;

    /* renamed from: c */
    public static long f13014c;

    /* renamed from: d */
    private final AtomicBoolean f13015d = new AtomicBoolean(false);

    /* renamed from: e */
    private final a f13016e = new a();

    /* renamed from: f */
    private final d f13017f = new d();

    /* renamed from: g */
    private final c f13018g = new c();

    /* renamed from: h */
    private final b f13019h = new b();

    /* renamed from: i */
    private int f13020i = 0;

    /* renamed from: j */
    private volatile CopyOnWriteArrayList<WeakReference<InterfaceC2134a>> f13021j = new CopyOnWriteArrayList<>();

    /* renamed from: k */
    private HandlerThread f13022k = null;

    /* renamed from: l */
    private Handler f13023l = null;

    /* renamed from: m */
    private volatile WeakReference<Activity> f13024m;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public C3161a() {
        m18243b();
    }

    /* renamed from: b */
    private void m18243b() {
        HandlerThread handlerThread = new HandlerThread("lifecycle", 10);
        this.f13022k = handlerThread;
        handlerThread.start();
        this.f13023l = new Handler(this.f13022k.getLooper());
    }

    /* renamed from: a */
    private void m18242a(Runnable runnable) {
        if (!this.f13022k.isAlive()) {
            m18243b();
        }
        this.f13023l.post(runnable);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f13020i++;
        if (this.f13015d.get()) {
            m18242a(this.f13019h);
        }
        this.f13015d.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        m18242a(this.f13017f);
        if (!f13012a) {
            f13013b = System.currentTimeMillis();
            f13012a = true;
        }
        this.f13024m = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        int i2 = this.f13020i - 1;
        this.f13020i = i2;
        if (i2 < 0) {
            this.f13020i = 0;
        }
        if (ApmHelper.isIsInit()) {
            m18242a(this.f13018g);
        }
    }

    /* compiled from: ActivityLifecycleListener.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.a$a */
    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2511f.m13407d().execute(new AbstractRunnableC2513h("reportPvFromBackGround") { // from class: com.bytedance.sdk.openadsdk.utils.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    ApmHelper.reportPvFromBackGround();
                }
            });
        }
    }

    /* compiled from: ActivityLifecycleListener.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.a$d */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2926l.m15960b().removeMessages(1001);
            if (C2985o.m16723a() == null) {
                return;
            }
            C2896a.m15665b();
        }
    }

    /* compiled from: ActivityLifecycleListener.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.a$c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ApmHelper.isIsInit()) {
                Handler m15960b = C2926l.m15960b();
                Message obtain = Message.obtain(m15960b, C3161a.this.f13016e);
                obtain.what = 1001;
                m15960b.sendMessageDelayed(obtain, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            }
        }
    }

    /* compiled from: ActivityLifecycleListener.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.a$b */
    private static class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2531o.m13514h(C2985o.m16723a())) {
                C2690d.m14170a(C2924j.m15949a(C2985o.m16723a()));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.f13020i <= 0) {
            this.f13015d.set(true);
        }
        if (m18247a()) {
            f13012a = false;
            C2926l.f11196b.set(false);
            f13014c = System.currentTimeMillis();
            m18242a(this.f13019h);
        }
        m18242a(new e(f13013b, f13014c, m18247a()));
    }

    /* compiled from: ActivityLifecycleListener.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.a$e */
    public class e implements Runnable {

        /* renamed from: b */
        private long f13029b;

        /* renamed from: c */
        private long f13030c;

        /* renamed from: d */
        private boolean f13031d;

        public e(long j2, long j3, boolean z) {
            this.f13029b = j2;
            this.f13030c = j3;
            this.f13031d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f13031d) {
                C3095b.m17787a().m17794a(this.f13029b / 1000, this.f13030c / 1000);
            }
            C3161a.this.m18245c();
        }
    }

    /* renamed from: a */
    public void m18246a(InterfaceC2134a interfaceC2134a) {
        this.f13021j.add(new WeakReference<>(interfaceC2134a));
    }

    /* renamed from: b */
    public boolean m18249b(InterfaceC2134a interfaceC2134a) {
        return this.f13021j.remove(new WeakReference(interfaceC2134a));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.f13021j != null && this.f13021j.size() > 0) {
            Iterator<WeakReference<InterfaceC2134a>> it = this.f13021j.iterator();
            while (it.hasNext()) {
                WeakReference<InterfaceC2134a> next = it.next();
                if (next != null && next.get() != null) {
                    try {
                        next.get().mo11205a(activity);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        }
        if (this.f13024m == null || this.f13024m.get() != activity) {
            return;
        }
        this.f13024m = null;
    }

    /* renamed from: a */
    public boolean m18247a() {
        return this.f13015d.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m18245c() {
        C2687a.m14121a();
    }

    /* renamed from: a */
    public boolean m18248a(boolean z) {
        Activity activity;
        Window window;
        return (this.f13024m == null || (activity = this.f13024m.get()) == null || (window = activity.getWindow()) == null) ? z : window.getDecorView().hasWindowFocus();
    }
}
