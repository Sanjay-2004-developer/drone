package com.applovin.adview;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.window.OnBackInvokedCallback;
import androidx.core.view.ViewCompat;
import com.applovin.impl.adview.C1511q;
import com.applovin.impl.adview.InterfaceC1506l;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.applovin.impl.adview.activity.ServiceConnectionC1483a;
import com.applovin.impl.adview.activity.p074b.AbstractC1489a;
import com.applovin.impl.adview.activity.p074b.C1493e;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1793b;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkSettings;
import com.ironsource.sdk.constants.C7198a;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class AppLovinFullscreenActivity extends Activity implements InterfaceC1506l {
    public static C1511q parentInterstitialWrapper;

    /* renamed from: p */
    private AbstractC1489a f1538p;

    /* renamed from: q */
    private final AtomicBoolean f1539q = new AtomicBoolean(true);

    /* renamed from: r */
    private ServiceConnectionC1483a f1540r;

    /* renamed from: s */
    private C0879a f1541s;
    private C1760n sdk;

    /* renamed from: t */
    private boolean f1542t;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null && parentInterstitialWrapper == null) {
            C1820x.m10021F("AppLovinFullscreenActivity", "Dismissing ad. Activity was destroyed while in background.");
            dismiss();
            return;
        }
        try {
            requestWindowFeature(1);
        } catch (Throwable th) {
            C1820x.m10027e("AppLovinFullscreenActivity", "Failed to request window feature", th);
        }
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(16777216);
        getWindow().addFlags(128);
        View findViewById = findViewById(R.id.content);
        findViewById.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        String stringExtra = getIntent().getStringExtra("com.applovin.interstitial.sdk_key");
        if (TextUtils.isEmpty(stringExtra)) {
            C1511q c1511q = parentInterstitialWrapper;
            if (c1511q != null && c1511q.getCurrentAd() != null) {
                C1511q.m7061a(parentInterstitialWrapper.getCurrentAd(), parentInterstitialWrapper.m7076rS(), "Empty SDK key", null, this);
            }
            finish();
            return;
        }
        C1760n m10095a = AppLovinSdk.getInstance(stringExtra, new AppLovinSdkSettings(this), this).m10095a();
        this.sdk = m10095a;
        this.f1542t = ((Boolean) m10095a.m9165a(C1709b.aNs)).booleanValue();
        findViewById.setFitsSystemWindows(true);
        C1793b.m9619a(this.f1542t, this);
        if (C1799h.m9659Lf() && ((Boolean) this.sdk.m9165a(C1709b.aQz)).booleanValue()) {
            this.f1541s = new C0879a(new Runnable() { // from class: com.applovin.adview.AppLovinFullscreenActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AppLovinFullscreenActivity.this.onBackInvoked();
                }
            });
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.f1541s);
        }
        C1511q c1511q2 = parentInterstitialWrapper;
        if (c1511q2 != null) {
            AbstractC1489a.m6793a(c1511q2.getCurrentAd(), parentInterstitialWrapper.m7078rU(), parentInterstitialWrapper.m7076rS(), parentInterstitialWrapper.m7077rT(), parentInterstitialWrapper.m7075rR(), this.sdk, this, new AbstractC1489a.a() { // from class: com.applovin.adview.AppLovinFullscreenActivity.1
                @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a.a
                /* renamed from: a */
                public void mo2206a(AbstractC1489a abstractC1489a) {
                    AppLovinFullscreenActivity.this.f1538p = abstractC1489a;
                    abstractC1489a.mo6818sA();
                }

                @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a.a
                /* renamed from: a */
                public void mo2207a(String str, Throwable th2) {
                    C1511q.m7061a(AppLovinFullscreenActivity.parentInterstitialWrapper.getCurrentAd(), AppLovinFullscreenActivity.parentInterstitialWrapper.m7076rS(), str, th2, AppLovinFullscreenActivity.this);
                }
            });
            return;
        }
        Intent intent = new Intent(this, (Class<?>) FullscreenAdService.class);
        ServiceConnectionC1483a serviceConnectionC1483a = new ServiceConnectionC1483a(this, this.sdk);
        this.f1540r = serviceConnectionC1483a;
        bindService(intent, serviceConnectionC1483a, 1);
        if (C1799h.m9655Lb()) {
            String str = this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.DISABLE_SET_DATA_DIRECTORY_SUFFIX);
            if (StringUtils.isValidString(str) && Boolean.parseBoolean(str)) {
                return;
            }
            try {
                WebView.setDataDirectorySuffix(String.valueOf(Process.myPid()));
            } catch (Throwable unused) {
            }
        }
    }

    public void setPresenter(AbstractC1489a abstractC1489a) {
        this.f1538p = abstractC1489a;
    }

    @Override // com.applovin.impl.adview.InterfaceC1506l
    public void dismiss() {
        if (C1799h.m9659Lf() && this.f1541s != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f1541s);
            this.f1541s = null;
        }
        AbstractC1489a abstractC1489a = this.f1538p;
        if (abstractC1489a != null) {
            abstractC1489a.dismiss();
        } else {
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        AbstractC1489a abstractC1489a;
        try {
            super.onResume();
            if (this.f1539q.get() || (abstractC1489a = this.f1538p) == null) {
                return;
            }
            abstractC1489a.onResume();
        } catch (IllegalArgumentException e2) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("AppLovinFullscreenActivity", "Error was encountered in onResume().", e2);
            }
            this.sdk.m9156Cs().m9562d("AppLovinFullscreenActivity", C7198a.h.f17624u0, e2);
            dismiss();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (this.f1538p != null) {
            if (!this.f1539q.getAndSet(false) || (this.f1538p instanceof C1493e)) {
                this.f1538p.onWindowFocusChanged(z);
            }
            if (z) {
                C1793b.m9619a(this.f1542t, this);
            }
        }
        super.onWindowFocusChanged(z);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        AbstractC1489a abstractC1489a = this.f1538p;
        if (abstractC1489a != null) {
            abstractC1489a.onPause();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AbstractC1489a abstractC1489a = this.f1538p;
        if (abstractC1489a != null) {
            abstractC1489a.onConfigurationChanged(configuration);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        AbstractC1489a abstractC1489a = this.f1538p;
        if (abstractC1489a != null) {
            abstractC1489a.m6805a(i2, keyEvent);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        AbstractC1489a abstractC1489a = this.f1538p;
        if (abstractC1489a != null) {
            abstractC1489a.onStop();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        onBackInvoked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBackInvoked() {
        AbstractC1489a abstractC1489a = this.f1538p;
        if (abstractC1489a != null) {
            abstractC1489a.onBackPressed();
        }
        if (AbstractC1812u.m9933ah(getApplicationContext())) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        parentInterstitialWrapper = null;
        ServiceConnectionC1483a serviceConnectionC1483a = this.f1540r;
        if (serviceConnectionC1483a != null) {
            try {
                unbindService(serviceConnectionC1483a);
            } catch (Throwable unused) {
            }
        }
        AbstractC1489a abstractC1489a = this.f1538p;
        if (abstractC1489a != null) {
            if (!abstractC1489a.m6819sB()) {
                this.f1538p.dismiss();
            }
            this.f1538p.onDestroy();
        }
        super.onDestroy();
    }

    /* renamed from: com.applovin.adview.AppLovinFullscreenActivity$a */
    private static class C0879a implements OnBackInvokedCallback {

        /* renamed from: v */
        private final Runnable f1544v;

        protected C0879a(Runnable runnable) {
            this.f1544v = runnable;
        }

        @Override // android.window.OnBackInvokedCallback
        public void onBackInvoked() {
            this.f1544v.run();
        }
    }
}
