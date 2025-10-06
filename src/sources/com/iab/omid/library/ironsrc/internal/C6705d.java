package com.iab.omid.library.ironsrc.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* renamed from: com.iab.omid.library.ironsrc.internal.d */
/* loaded from: classes3.dex */
public class C6705d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private boolean f14203a;

    /* renamed from: b */
    protected boolean f14204b;

    /* renamed from: c */
    private a f14205c;

    /* renamed from: com.iab.omid.library.ironsrc.internal.d$a */
    public interface a {
        /* renamed from: a */
        void mo19838a(boolean z);
    }

    /* renamed from: a */
    private void m19851a(boolean z) {
        if (this.f14204b != z) {
            this.f14204b = z;
            if (this.f14203a) {
                mo19842b(z);
                a aVar = this.f14205c;
                if (aVar != null) {
                    aVar.mo19838a(z);
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m19852a() {
        return (m19855b().importance == 100) || mo19843d();
    }

    /* renamed from: a */
    public void m19853a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* renamed from: a */
    public void m19854a(a aVar) {
        this.f14205c = aVar;
    }

    /* renamed from: b */
    ActivityManager.RunningAppProcessInfo m19855b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    /* renamed from: b */
    protected void mo19842b(boolean z) {
    }

    /* renamed from: c */
    public boolean m19856c() {
        return this.f14204b;
    }

    /* renamed from: d */
    protected boolean mo19843d() {
        return false;
    }

    /* renamed from: e */
    public void m19857e() {
        this.f14203a = true;
        boolean m19852a = m19852a();
        this.f14204b = m19852a;
        mo19842b(m19852a);
    }

    /* renamed from: f */
    public void m19858f() {
        this.f14203a = false;
        this.f14205c = null;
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
        m19851a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m19851a(m19852a());
    }
}
