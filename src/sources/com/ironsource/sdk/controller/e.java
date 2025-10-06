package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.MutableContextWrapper;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    MutableContextWrapper f11298a;

    public Activity a() {
        return (Activity) this.f11298a.getBaseContext();
    }

    public synchronized void a(Activity activity) {
        if (this.f11298a == null) {
            this.f11298a = new MutableContextWrapper(activity);
        }
        this.f11298a.setBaseContext(activity);
    }

    public synchronized void b() {
        this.f11298a = null;
    }
}
