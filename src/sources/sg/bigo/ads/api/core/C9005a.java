package sg.bigo.ads.api.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: sg.bigo.ads.api.core.a */
/* loaded from: classes4.dex */
public final class C9005a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private WeakReference<Activity> f26048a;

    /* renamed from: b */
    private final List<WeakReference<a>> f26049b;

    /* renamed from: sg.bigo.ads.api.core.a$a */
    public interface a {
        /* renamed from: a */
        void mo30062a();

        /* renamed from: b */
        void mo30063b();
    }

    /* renamed from: sg.bigo.ads.api.core.a$b */
    static class b {

        /* renamed from: a */
        private static final C9005a f26052a = new C9005a(0);
    }

    private C9005a() {
        this.f26049b = new ArrayList();
    }

    /* synthetic */ C9005a(byte b2) {
        this();
    }

    /* renamed from: a */
    public static C9005a m30061a() {
        return b.f26052a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Iterator<WeakReference<a>> it = this.f26049b.iterator();
        while (it.hasNext()) {
            it.next().get();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Iterator<WeakReference<a>> it = this.f26049b.iterator();
        while (it.hasNext()) {
            it.next().get();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Iterator<WeakReference<a>> it = this.f26049b.iterator();
        while (it.hasNext()) {
            a aVar = it.next().get();
            if (aVar != null) {
                aVar.mo30063b();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f26048a = new WeakReference<>(activity);
        Iterator<WeakReference<a>> it = this.f26049b.iterator();
        while (it.hasNext()) {
            a aVar = it.next().get();
            if (aVar != null) {
                aVar.mo30062a();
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
