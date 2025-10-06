package com.ironsource.sdk.controller;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* renamed from: com.ironsource.sdk.controller.b */
/* loaded from: classes3.dex */
public class C7210b implements InterfaceC7217e0 {

    /* renamed from: a */
    private WeakReference<Activity> f17794a;

    public C7210b(Activity activity) {
        this.f17794a = new WeakReference<>(activity);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7217e0
    /* renamed from: a */
    public void mo23097a() {
        Activity activity = this.f17794a.get();
        if (activity != null) {
            activity.requestWindowFeature(1);
        }
    }
}
