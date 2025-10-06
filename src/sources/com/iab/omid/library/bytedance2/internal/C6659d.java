package com.iab.omid.library.bytedance2.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* renamed from: com.iab.omid.library.bytedance2.internal.d */
/* loaded from: classes3.dex */
public class C6659d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private boolean f14077a;

    /* renamed from: b */
    protected boolean f14078b;

    /* renamed from: c */
    private a f14079c;

    /* renamed from: com.iab.omid.library.bytedance2.internal.d$a */
    public interface a {
        /* renamed from: a */
        void mo19603a(boolean z);
    }

    /* renamed from: a */
    private void m19616a(boolean z) {
        if (this.f14078b != z) {
            this.f14078b = z;
            if (this.f14077a) {
                mo19607b(z);
                a aVar = this.f14079c;
                if (aVar != null) {
                    aVar.mo19603a(z);
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m19617a() {
        return (m19620b().importance == 100) || mo19608d();
    }

    /* renamed from: a */
    public void m19618a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* renamed from: a */
    public void m19619a(a aVar) {
        this.f14079c = aVar;
    }

    /* renamed from: b */
    ActivityManager.RunningAppProcessInfo m19620b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    /* renamed from: b */
    protected void mo19607b(boolean z) {
    }

    /* renamed from: c */
    public boolean m19621c() {
        return this.f14078b;
    }

    /* renamed from: d */
    protected boolean mo19608d() {
        return false;
    }

    /* renamed from: e */
    public void m19622e() {
        this.f14077a = true;
        boolean m19617a = m19617a();
        this.f14078b = m19617a;
        mo19607b(m19617a);
    }

    /* renamed from: f */
    public void m19623f() {
        this.f14077a = false;
        this.f14079c = null;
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
        m19616a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m19616a(m19617a());
    }
}
