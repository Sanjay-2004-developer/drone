package com.iab.omid.library.vungle.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* renamed from: com.iab.omid.library.vungle.internal.d */
/* loaded from: classes3.dex */
public class C6797d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private boolean f14453a;

    /* renamed from: b */
    protected boolean f14454b;

    /* renamed from: c */
    private a f14455c;

    /* renamed from: com.iab.omid.library.vungle.internal.d$a */
    public interface a {
        /* renamed from: a */
        void mo20308a(boolean z);
    }

    /* renamed from: a */
    private void m20321a(boolean z) {
        if (this.f14454b != z) {
            this.f14454b = z;
            if (this.f14453a) {
                mo20312b(z);
                a aVar = this.f14455c;
                if (aVar != null) {
                    aVar.mo20308a(z);
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m20322a() {
        return (m20325b().importance == 100) || mo20313d();
    }

    /* renamed from: a */
    public void m20323a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* renamed from: a */
    public void m20324a(a aVar) {
        this.f14455c = aVar;
    }

    /* renamed from: b */
    ActivityManager.RunningAppProcessInfo m20325b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    /* renamed from: b */
    protected void mo20312b(boolean z) {
    }

    /* renamed from: c */
    public boolean m20326c() {
        return this.f14454b;
    }

    /* renamed from: d */
    protected boolean mo20313d() {
        return false;
    }

    /* renamed from: e */
    public void m20327e() {
        this.f14453a = true;
        boolean m20322a = m20322a();
        this.f14454b = m20322a;
        mo20312b(m20322a);
    }

    /* renamed from: f */
    public void m20328f() {
        this.f14453a = false;
        this.f14455c = null;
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
        m20321a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m20321a(m20322a());
    }
}
