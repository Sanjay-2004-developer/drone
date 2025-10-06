package com.ironsource.sdk.controller;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class a implements e0 {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<Activity> f11252a;

    public a(Activity activity) {
        this.f11252a = new WeakReference<>(activity);
    }

    @Override // com.ironsource.sdk.controller.e0
    public void a() {
        Activity activity = this.f11252a.get();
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
