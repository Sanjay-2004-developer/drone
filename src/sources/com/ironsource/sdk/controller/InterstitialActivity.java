package com.ironsource.sdk.controller;

import android.os.Bundle;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.utils.Logger;

/* loaded from: classes3.dex */
public class InterstitialActivity extends ControllerActivity {

    /* renamed from: q */
    private static final String f17775q = "InterstitialActivity";

    @Override // com.ironsource.sdk.controller.ControllerActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.m23808i(f17775q, "onCreate");
    }

    @Override // com.ironsource.sdk.controller.ControllerActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Logger.m23808i(f17775q, C7198a.h.f17622t0);
    }

    @Override // com.ironsource.sdk.controller.ControllerActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Logger.m23808i(f17775q, C7198a.h.f17624u0);
    }
}
