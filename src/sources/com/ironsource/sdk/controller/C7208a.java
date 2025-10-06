package com.ironsource.sdk.controller;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import java.lang.ref.WeakReference;

/* renamed from: com.ironsource.sdk.controller.a */
/* loaded from: classes3.dex */
public class C7208a implements InterfaceC7217e0 {

    /* renamed from: a */
    private WeakReference<Activity> f17791a;

    public C7208a(Activity activity) {
        this.f17791a = new WeakReference<>(activity);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7217e0
    /* renamed from: a */
    public void mo23097a() {
        Activity activity = this.f17791a.get();
        if (activity == null) {
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        Window window = activity.getWindow();
        if (i2 < 30) {
            window.setFlags(1024, 1024);
            return;
        }
        WindowInsetsController windowInsetsController = window.getDecorView().getWindowInsetsController();
        if (windowInsetsController != null) {
            windowInsetsController.hide(WindowInsets.Type.statusBars());
        }
    }
}
