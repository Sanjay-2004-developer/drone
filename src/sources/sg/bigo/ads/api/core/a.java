package sg.bigo.ads.api.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<Activity> f18276a;

    /* renamed from: b, reason: collision with root package name */
    private final List<WeakReference<InterfaceC0338a>> f18277b;

    /* renamed from: sg.bigo.ads.api.core.a$a, reason: collision with other inner class name */
    public interface InterfaceC0338a {
        void a();

        void b();
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final a f18280a = new a(0);
    }

    private a() {
        this.f18277b = new ArrayList();
    }

    /* synthetic */ a(byte b2) {
        this();
    }

    public static a a() {
        return b.f18280a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Iterator<WeakReference<InterfaceC0338a>> it = this.f18277b.iterator();
        while (it.hasNext()) {
            it.next().get();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Iterator<WeakReference<InterfaceC0338a>> it = this.f18277b.iterator();
        while (it.hasNext()) {
            it.next().get();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Iterator<WeakReference<InterfaceC0338a>> it = this.f18277b.iterator();
        while (it.hasNext()) {
            InterfaceC0338a interfaceC0338a = it.next().get();
            if (interfaceC0338a != null) {
                interfaceC0338a.b();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f18276a = new WeakReference<>(activity);
        Iterator<WeakReference<InterfaceC0338a>> it = this.f18277b.iterator();
        while (it.hasNext()) {
            InterfaceC0338a interfaceC0338a = it.next().get();
            if (interfaceC0338a != null) {
                interfaceC0338a.a();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
