package com.iab.omid.library.mmadbridge.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* renamed from: com.iab.omid.library.mmadbridge.internal.d */
/* loaded from: classes3.dex */
public class C6751d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private boolean f14328a;

    /* renamed from: b */
    protected boolean f14329b;

    /* renamed from: c */
    private a f14330c;

    /* renamed from: com.iab.omid.library.mmadbridge.internal.d$a */
    public interface a {
        /* renamed from: a */
        void mo20073a(boolean z);
    }

    /* renamed from: a */
    private void m20086a(boolean z) {
        if (this.f14329b != z) {
            this.f14329b = z;
            if (this.f14328a) {
                mo20077b(z);
                a aVar = this.f14330c;
                if (aVar != null) {
                    aVar.mo20073a(z);
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m20087a() {
        return (m20090b().importance == 100) || mo20078d();
    }

    /* renamed from: a */
    public void m20088a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* renamed from: a */
    public void m20089a(a aVar) {
        this.f14330c = aVar;
    }

    /* renamed from: b */
    ActivityManager.RunningAppProcessInfo m20090b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    /* renamed from: b */
    protected void mo20077b(boolean z) {
    }

    /* renamed from: c */
    public boolean m20091c() {
        return this.f14329b;
    }

    /* renamed from: d */
    protected boolean mo20078d() {
        return false;
    }

    /* renamed from: e */
    public void m20092e() {
        this.f14328a = true;
        boolean m20087a = m20087a();
        this.f14329b = m20087a;
        mo20077b(m20087a);
    }

    /* renamed from: f */
    public void m20093f() {
        this.f14328a = false;
        this.f14330c = null;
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
        m20086a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m20086a(m20087a());
    }
}
