package com.iab.omid.library.amazon.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* renamed from: com.iab.omid.library.amazon.internal.d */
/* loaded from: classes3.dex */
public class C6513d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private boolean f13644a;

    /* renamed from: b */
    protected boolean f13645b;

    /* renamed from: c */
    private a f13646c;

    /* renamed from: com.iab.omid.library.amazon.internal.d$a */
    public interface a {
        /* renamed from: a */
        void mo19020a(boolean z);
    }

    /* renamed from: a */
    private void m19033a(boolean z) {
        if (this.f13645b != z) {
            this.f13645b = z;
            if (this.f13644a) {
                mo19024b(z);
                a aVar = this.f13646c;
                if (aVar != null) {
                    aVar.mo19020a(z);
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m19034a() {
        return (m19037b().importance == 100) || mo19025d();
    }

    /* renamed from: a */
    public void m19035a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* renamed from: a */
    public void m19036a(a aVar) {
        this.f13646c = aVar;
    }

    /* renamed from: b */
    ActivityManager.RunningAppProcessInfo m19037b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    /* renamed from: b */
    protected void mo19024b(boolean z) {
    }

    /* renamed from: c */
    public boolean m19038c() {
        return this.f13645b;
    }

    /* renamed from: d */
    protected boolean mo19025d() {
        return false;
    }

    /* renamed from: e */
    public void m19039e() {
        this.f13644a = true;
        boolean m19034a = m19034a();
        this.f13645b = m19034a;
        mo19024b(m19034a);
    }

    /* renamed from: f */
    public void m19040f() {
        this.f13644a = false;
        this.f13646c = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        m19033a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m19033a(m19034a());
    }
}
