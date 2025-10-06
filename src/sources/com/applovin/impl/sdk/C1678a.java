package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.applovin.impl.sdk.utils.AbstractC1792a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.applovin.impl.sdk.a */
/* loaded from: classes.dex */
public class C1678a implements Application.ActivityLifecycleCallbacks {
    private final List<AbstractC1792a> ayM = Collections.synchronizedList(new ArrayList());
    private WeakReference<Activity> ayN;
    private WeakReference<Activity> ayO;

    public C1678a(Context context) {
        this.ayN = new WeakReference<>(null);
        this.ayO = new WeakReference<>(null);
        C1820x.m10019D("AppLovinSdk", "Attaching Activity lifecycle manager...");
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            this.ayN = new WeakReference<>(activity);
            if (activity.hasWindowFocus()) {
                this.ayO = this.ayN;
            }
        }
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this);
    }

    /* renamed from: Az */
    public Activity m8419Az() {
        return this.ayN.get();
    }

    /* renamed from: AA */
    public Activity m8418AA() {
        return this.ayO.get();
    }

    /* renamed from: a */
    public void m8420a(AbstractC1792a abstractC1792a) {
        this.ayM.add(abstractC1792a);
    }

    /* renamed from: b */
    public void m8421b(AbstractC1792a abstractC1792a) {
        this.ayM.remove(abstractC1792a);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Iterator it = new ArrayList(this.ayM).iterator();
        while (it.hasNext()) {
            ((AbstractC1792a) it.next()).onActivityCreated(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Iterator it = new ArrayList(this.ayM).iterator();
        while (it.hasNext()) {
            ((AbstractC1792a) it.next()).onActivityStarted(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        WeakReference<Activity> weakReference = new WeakReference<>(activity);
        this.ayN = weakReference;
        this.ayO = weakReference;
        Iterator it = new ArrayList(this.ayM).iterator();
        while (it.hasNext()) {
            ((AbstractC1792a) it.next()).onActivityResumed(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.ayO = new WeakReference<>(null);
        Iterator it = new ArrayList(this.ayM).iterator();
        while (it.hasNext()) {
            ((AbstractC1792a) it.next()).onActivityPaused(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Iterator it = new ArrayList(this.ayM).iterator();
        while (it.hasNext()) {
            ((AbstractC1792a) it.next()).onActivityStopped(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Iterator it = new ArrayList(this.ayM).iterator();
        while (it.hasNext()) {
            ((AbstractC1792a) it.next()).onActivitySaveInstanceState(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Iterator it = new ArrayList(this.ayM).iterator();
        while (it.hasNext()) {
            ((AbstractC1792a) it.next()).onActivityDestroyed(activity);
        }
    }
}
