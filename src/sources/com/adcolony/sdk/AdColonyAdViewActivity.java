package com.adcolony.sdk;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes.dex */
public class AdColonyAdViewActivity extends ActivityC0656b {

    /* renamed from: j */
    AdColonyAdView f143j;

    public AdColonyAdViewActivity() {
        this.f143j = !C0653a.m162d() ? null : C0653a.m159b().m660k();
    }

    /* renamed from: b */
    void m80b() {
        ViewParent parent = this.f281a.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this.f281a);
        }
        this.f143j.m74a();
        C0653a.m159b().m637a((AdColonyAdView) null);
        finish();
    }

    /* renamed from: c */
    void m81c() {
        this.f143j.m75b();
    }

    @Override // com.adcolony.sdk.ActivityC0656b, android.app.Activity
    public void onBackPressed() {
        m80b();
    }

    @Override // com.adcolony.sdk.ActivityC0656b, android.app.Activity, android.content.ComponentCallbacks
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.adcolony.sdk.ActivityC0656b, android.app.Activity
    public void onCreate(Bundle bundle) {
        AdColonyAdView adColonyAdView;
        if (!C0653a.m162d() || (adColonyAdView = this.f143j) == null) {
            C0653a.m159b().m637a((AdColonyAdView) null);
            finish();
            return;
        }
        this.f282b = adColonyAdView.getOrientation();
        super.onCreate(bundle);
        this.f143j.m75b();
        AdColonyAdViewListener listener = this.f143j.getListener();
        if (listener != null) {
            listener.onOpened(this.f143j);
        }
    }

    @Override // com.adcolony.sdk.ActivityC0656b, android.app.Activity
    public /* bridge */ /* synthetic */ void onDestroy() {
        super.onDestroy();
    }

    @Override // com.adcolony.sdk.ActivityC0656b, android.app.Activity
    public /* bridge */ /* synthetic */ void onPause() {
        super.onPause();
    }

    @Override // com.adcolony.sdk.ActivityC0656b, android.app.Activity
    public /* bridge */ /* synthetic */ void onResume() {
        super.onResume();
    }

    @Override // com.adcolony.sdk.ActivityC0656b, android.app.Activity, android.view.Window.Callback
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }
}
