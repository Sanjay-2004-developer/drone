package com.adcolony.sdk;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public class AdColonyInterstitialActivity extends ActivityC0656b {

    /* renamed from: j */
    AdColonyInterstitial f186j;

    /* renamed from: k */
    private C0676i f187k;

    public AdColonyInterstitialActivity() {
        this.f186j = !C0653a.m162d() ? null : C0653a.m159b().m659j();
    }

    @Override // com.adcolony.sdk.ActivityC0656b
    /* renamed from: a */
    void mo142a(C0675h0 c0675h0) {
        String m440e;
        super.mo142a(c0675h0);
        C0662d m647c = C0653a.m159b().m647c();
        C0670f1 m335f = C0660c0.m335f(c0675h0.m537a(), "v4iap");
        C0667e1 m310a = C0660c0.m310a(m335f, "product_ids");
        AdColonyInterstitial adColonyInterstitial = this.f186j;
        if (adColonyInterstitial != null && adColonyInterstitial.getListener() != null && (m440e = m310a.m440e(0)) != null) {
            this.f186j.getListener().onIAPEvent(this.f186j, m440e, C0660c0.m333d(m335f, "engagement_type"));
        }
        m647c.m400a(this.f281a);
        if (this.f186j != null) {
            m647c.m412f().remove(this.f186j.m116b());
            if (this.f186j.getListener() != null) {
                this.f186j.getListener().onClosed(this.f186j);
                this.f186j.m111a((C0659c) null);
                this.f186j.setListener(null);
            }
            this.f186j.m133o();
            this.f186j = null;
        }
        C0676i c0676i = this.f187k;
        if (c0676i != null) {
            c0676i.m542a();
            this.f187k = null;
        }
    }

    @Override // com.adcolony.sdk.ActivityC0656b, android.app.Activity
    public /* bridge */ /* synthetic */ void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.adcolony.sdk.ActivityC0656b, android.app.Activity, android.content.ComponentCallbacks
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.adcolony.sdk.ActivityC0656b, android.app.Activity
    public void onCreate(Bundle bundle) {
        AdColonyInterstitial adColonyInterstitial;
        AdColonyInterstitial adColonyInterstitial2 = this.f186j;
        this.f282b = adColonyInterstitial2 == null ? -1 : adColonyInterstitial2.m125f();
        super.onCreate(bundle);
        if (!C0653a.m162d() || (adColonyInterstitial = this.f186j) == null) {
            return;
        }
        C0691p0 m123e = adColonyInterstitial.m123e();
        if (m123e != null) {
            m123e.m789a(this.f281a);
        }
        this.f187k = new C0676i(new Handler(Looper.getMainLooper()), this.f186j);
        if (this.f186j.getListener() != null) {
            this.f186j.getListener().onOpened(this.f186j);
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
