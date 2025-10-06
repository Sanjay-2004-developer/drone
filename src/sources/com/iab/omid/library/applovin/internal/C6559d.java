package com.iab.omid.library.applovin.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* renamed from: com.iab.omid.library.applovin.internal.d */
/* loaded from: classes3.dex */
public class C6559d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private boolean f13770a;

    /* renamed from: b */
    protected boolean f13771b;

    /* renamed from: c */
    private a f13772c;

    /* renamed from: com.iab.omid.library.applovin.internal.d$a */
    public interface a {
        /* renamed from: a */
        void mo19255a(boolean z);
    }

    /* renamed from: a */
    private void m19268a(boolean z) {
        if (this.f13771b != z) {
            this.f13771b = z;
            if (this.f13770a) {
                mo19259b(z);
                a aVar = this.f13772c;
                if (aVar != null) {
                    aVar.mo19255a(z);
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m19269a() {
        return (m19272b().importance == 100) || mo19260d();
    }

    /* renamed from: a */
    public void m19270a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* renamed from: a */
    public void m19271a(a aVar) {
        this.f13772c = aVar;
    }

    /* renamed from: b */
    ActivityManager.RunningAppProcessInfo m19272b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    /* renamed from: b */
    protected void mo19259b(boolean z) {
    }

    /* renamed from: c */
    public boolean m19273c() {
        return this.f13771b;
    }

    /* renamed from: d */
    protected boolean mo19260d() {
        return false;
    }

    /* renamed from: e */
    public void m19274e() {
        this.f13770a = true;
        boolean m19269a = m19269a();
        this.f13771b = m19269a;
        mo19259b(m19269a);
    }

    /* renamed from: f */
    public void m19275f() {
        this.f13770a = false;
        this.f13772c = null;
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
        m19268a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m19268a(m19269a());
    }
}
