package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.MutableContextWrapper;

/* renamed from: com.ironsource.sdk.controller.e */
/* loaded from: classes3.dex */
public class C7216e {

    /* renamed from: a */
    MutableContextWrapper f17837a;

    /* renamed from: a */
    public Activity m23122a() {
        return (Activity) this.f17837a.getBaseContext();
    }

    /* renamed from: a */
    public synchronized void m23123a(Activity activity) {
        if (this.f17837a == null) {
            this.f17837a = new MutableContextWrapper(activity);
        }
        this.f17837a.setBaseContext(activity);
    }

    /* renamed from: b */
    public synchronized void m23124b() {
        this.f17837a = null;
    }
}
