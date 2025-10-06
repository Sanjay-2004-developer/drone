package sg.bigo.ads.common.p456b;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import sg.bigo.ads.common.p456b.C9026b;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.common.b.c */
/* loaded from: classes4.dex */
public final class C9027c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private static boolean f26110a = false;

    /* renamed from: b */
    private static int f26111b = -1;

    /* renamed from: c */
    private static int f26112c = -1;

    /* renamed from: d */
    private WeakReference<Activity> f26113d;

    /* renamed from: e */
    private final Map<a, Object> f26114e;

    /* renamed from: sg.bigo.ads.common.b.c$a */
    public interface a {
        /* renamed from: a */
        void mo29551a(Activity activity);
    }

    /* renamed from: sg.bigo.ads.common.b.c$b */
    static class b {

        /* renamed from: a */
        private static final C9027c f26125a = new C9027c(0);
    }

    private C9027c() {
        this.f26114e = new WeakHashMap();
    }

    /* synthetic */ C9027c(byte b2) {
        this();
    }

    /* renamed from: a */
    public static Activity m30250a() {
        WeakReference<Activity> weakReference = b.f26125a.f26113d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: a */
    public static synchronized void m30252a(Application application) {
        synchronized (C9027c.class) {
            if (f26110a) {
                return;
            }
            f26110a = true;
            f26111b = 0;
            f26112c = 0;
            application.registerActivityLifecycleCallbacks(b.f26125a);
        }
    }

    /* renamed from: a */
    public static void m30253a(final a aVar) {
        C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.common.b.c.1
            @Override // java.lang.Runnable
            public final void run() {
                b.f26125a.f26114e.put(a.this, b.f26125a);
            }
        });
    }

    /* renamed from: b */
    public static int m30254b() {
        int i2;
        if (!f26110a || (i2 = f26112c) < 0) {
            return 0;
        }
        return i2 > 0 ? 1 : 2;
    }

    /* renamed from: b */
    public static void m30255b(final a aVar) {
        C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.common.b.c.2
            @Override // java.lang.Runnable
            public final void run() {
                b.f26125a.f26114e.remove(a.this);
            }
        });
    }

    /* renamed from: c */
    public static boolean m30256c() {
        return f26112c > 0;
    }

    /* renamed from: d */
    public static boolean m30257d() {
        return f26111b > 0;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(final Activity activity, Bundle bundle) {
        f26111b++;
        C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.common.b.c.3
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = C9027c.this.f26114e.entrySet().iterator();
                while (it.hasNext()) {
                }
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(final Activity activity) {
        f26111b--;
        C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.common.b.c.6
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = C9027c.this.f26114e.entrySet().iterator();
                while (it.hasNext()) {
                    a aVar = (a) ((Map.Entry) it.next()).getKey();
                    if (aVar != null) {
                        aVar.mo29551a(activity);
                    }
                }
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(final Activity activity) {
        this.f26113d = null;
        C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.common.b.c.5
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = C9027c.this.f26114e.entrySet().iterator();
                while (it.hasNext()) {
                }
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(final Activity activity) {
        this.f26113d = new WeakReference<>(activity);
        C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.common.b.c.4
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = C9027c.this.f26114e.entrySet().iterator();
                while (it.hasNext()) {
                }
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (f26112c == 0) {
            C9026b m30245a = C9026b.m30245a();
            m30245a.m30246b();
            if (m30245a.f26109d != null && m30245a.m30247c()) {
                m30245a.f26109d.mo30248a(m30245a.f26107b, m30245a.f26108c);
            }
            C9080a.m30531a(0, 3, "LAM", "On enter foreground.");
        }
        f26112c++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i2 = f26112c - 1;
        f26112c = i2;
        if (i2 == 0) {
            C9026b m30245a = C9026b.m30245a();
            if (m30245a.f26109d != null && m30245a.m30247c()) {
                C9026b.a aVar = m30245a.f26109d;
                boolean z = m30245a.f26106a;
                long j2 = m30245a.f26107b;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j3 = m30245a.f26108c;
                System.currentTimeMillis();
                aVar.mo30249a(z, j2, elapsedRealtime, j3);
            }
            m30245a.f26106a = false;
            C9080a.m30531a(0, 3, "LAM", "On enter background.");
        }
    }
}
