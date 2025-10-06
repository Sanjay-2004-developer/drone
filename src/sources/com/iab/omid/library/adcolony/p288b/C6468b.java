package com.iab.omid.library.adcolony.p288b;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.iab.omid.library.adcolony.adsession.C6465a;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.adcolony.b.b */
/* loaded from: classes3.dex */
public class C6468b implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private static C6468b f13513a = new C6468b();

    /* renamed from: b */
    private boolean f13514b;

    /* renamed from: c */
    private boolean f13515c;

    /* renamed from: d */
    private a f13516d;

    /* renamed from: com.iab.omid.library.adcolony.b.b$a */
    public interface a {
        /* renamed from: a */
        void mo18810a(boolean z);
    }

    private C6468b() {
    }

    /* renamed from: a */
    public static C6468b m18802a() {
        return f13513a;
    }

    /* renamed from: a */
    private void m18803a(boolean z) {
        if (this.f13515c != z) {
            this.f13515c = z;
            if (this.f13514b) {
                m18804e();
                a aVar = this.f13516d;
                if (aVar != null) {
                    aVar.mo18810a(!z);
                }
            }
        }
    }

    /* renamed from: e */
    private void m18804e() {
        boolean z = !this.f13515c;
        Iterator<C6465a> it = C6467a.m18795a().m18797b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m18911a(z);
        }
    }

    /* renamed from: a */
    public void m18805a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* renamed from: a */
    public void m18806a(a aVar) {
        this.f13516d = aVar;
    }

    /* renamed from: b */
    public void m18807b() {
        this.f13514b = true;
        this.f13515c = false;
        m18804e();
    }

    /* renamed from: c */
    public void m18808c() {
        this.f13514b = false;
        this.f13515c = false;
        this.f13516d = null;
    }

    /* renamed from: d */
    ActivityManager.RunningAppProcessInfo m18809d() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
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
        m18803a(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        View m18783e;
        boolean z = m18809d().importance != 100;
        boolean z2 = true;
        for (C6465a c6465a : C6467a.m18795a().m18799c()) {
            if (c6465a.m18784f() && (m18783e = c6465a.m18783e()) != null && m18783e.hasWindowFocus()) {
                z2 = false;
            }
        }
        m18803a(z && z2);
    }
}
