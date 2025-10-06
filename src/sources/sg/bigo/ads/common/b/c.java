package sg.bigo.ads.common.b;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import sg.bigo.ads.common.b.b;

/* loaded from: classes4.dex */
public final class c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f18338a = false;

    /* renamed from: b, reason: collision with root package name */
    private static int f18339b = -1;

    /* renamed from: c, reason: collision with root package name */
    private static int f18340c = -1;

    /* renamed from: d, reason: collision with root package name */
    private WeakReference<Activity> f18341d;

    /* renamed from: e, reason: collision with root package name */
    private final Map<a, Object> f18342e;

    public interface a {
        void a(Activity activity);
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final c f18353a = new c(0);
    }

    private c() {
        this.f18342e = new WeakHashMap();
    }

    /* synthetic */ c(byte b2) {
        this();
    }

    public static Activity a() {
        WeakReference<Activity> weakReference = b.f18353a.f18341d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public static synchronized void a(Application application) {
        synchronized (c.class) {
            if (f18338a) {
                return;
            }
            f18338a = true;
            f18339b = 0;
            f18340c = 0;
            application.registerActivityLifecycleCallbacks(b.f18353a);
        }
    }

    public static void a(final a aVar) {
        sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.common.b.c.1
            @Override // java.lang.Runnable
            public final void run() {
                b.f18353a.f18342e.put(a.this, b.f18353a);
            }
        });
    }

    public static int b() {
        int i2;
        if (!f18338a || (i2 = f18340c) < 0) {
            return 0;
        }
        return i2 > 0 ? 1 : 2;
    }

    public static void b(final a aVar) {
        sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.common.b.c.2
            @Override // java.lang.Runnable
            public final void run() {
                b.f18353a.f18342e.remove(a.this);
            }
        });
    }

    public static boolean c() {
        return f18340c > 0;
    }

    public static boolean d() {
        return f18339b > 0;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(final Activity activity, Bundle bundle) {
        f18339b++;
        sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.common.b.c.3
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = c.this.f18342e.entrySet().iterator();
                while (it.hasNext()) {
                }
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(final Activity activity) {
        f18339b--;
        sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.common.b.c.6
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = c.this.f18342e.entrySet().iterator();
                while (it.hasNext()) {
                    a aVar = (a) ((Map.Entry) it.next()).getKey();
                    if (aVar != null) {
                        aVar.a(activity);
                    }
                }
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(final Activity activity) {
        this.f18341d = null;
        sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.common.b.c.5
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = c.this.f18342e.entrySet().iterator();
                while (it.hasNext()) {
                }
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(final Activity activity) {
        this.f18341d = new WeakReference<>(activity);
        sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.common.b.c.4
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = c.this.f18342e.entrySet().iterator();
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
        if (f18340c == 0) {
            sg.bigo.ads.common.b.b a2 = sg.bigo.ads.common.b.b.a();
            a2.b();
            if (a2.f18337d != null && a2.c()) {
                a2.f18337d.a(a2.f18335b, a2.f18336c);
            }
            sg.bigo.ads.common.k.a.a(0, 3, "LAM", "On enter foreground.");
        }
        f18340c++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i2 = f18340c - 1;
        f18340c = i2;
        if (i2 == 0) {
            sg.bigo.ads.common.b.b a2 = sg.bigo.ads.common.b.b.a();
            if (a2.f18337d != null && a2.c()) {
                b.a aVar = a2.f18337d;
                boolean z = a2.f18334a;
                long j2 = a2.f18335b;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j3 = a2.f18336c;
                System.currentTimeMillis();
                aVar.a(z, j2, elapsedRealtime, j3);
            }
            a2.f18334a = false;
            sg.bigo.ads.common.k.a.a(0, 3, "LAM", "On enter background.");
        }
    }
}
