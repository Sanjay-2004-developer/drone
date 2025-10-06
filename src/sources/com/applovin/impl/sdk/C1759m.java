package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Intent;
import android.webkit.WebView;
import com.applovin.impl.sdk.C1758l;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.AbstractC1792a;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinUserService;
import com.applovin.sdk.AppLovinWebViewActivity;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.sdk.m */
/* loaded from: classes.dex */
public class C1759m implements C1758l.a, AppLovinWebViewActivity.EventListener {
    private static final AtomicBoolean aAw = new AtomicBoolean();
    private static WeakReference<AppLovinWebViewActivity> aAx;
    private AtomicBoolean aAA = new AtomicBoolean();
    private AppLovinUserService.OnConsentDialogDismissListener aAy;
    private C1758l aAz;
    private AbstractC1792a aiO;
    private WeakReference<Activity> aiy;
    private final C1820x logger;
    private final C1760n sdk;

    @Override // com.applovin.impl.sdk.C1758l.a
    /* renamed from: Bf */
    public void mo9036Bf() {
    }

    C1759m(C1760n c1760n) {
        this.aiy = new WeakReference<>(null);
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        if (c1760n.m9102BK() != null) {
            this.aiy = new WeakReference<>(c1760n.m9102BK());
        }
        C1760n.m9067E(C1760n.getApplicationContext()).m8420a(new AbstractC1792a() { // from class: com.applovin.impl.sdk.m.1
            @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                C1759m.this.aiy = new WeakReference(activity);
            }
        });
        this.aAz = new C1758l(this, c1760n);
    }

    public void preloadConsentDialog() {
        if (this.aAA.getAndSet(true)) {
            return;
        }
        final String str = (String) this.sdk.m9165a(C1709b.aKT);
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.m$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                C1759m.this.m9044cy(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cy */
    public /* synthetic */ void m9044cy(String str) {
        WebView m9900a = AbstractC1812u.m9900a(C1760n.getApplicationContext(), "preloading consent dialog", true);
        if (m9900a == null) {
            return;
        }
        m9900a.loadUrl(str);
    }

    /* renamed from: a */
    public void m9050a(final Activity activity, final AppLovinUserService.OnConsentDialogDismissListener onConsentDialogDismissListener) {
        activity.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.m$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C1759m.this.m9041a(onConsentDialogDismissListener, activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m9041a(AppLovinUserService.OnConsentDialogDismissListener onConsentDialogDismissListener, Activity activity) {
        if (!m9047p(this.sdk) || aAw.getAndSet(true)) {
            if (onConsentDialogDismissListener != null) {
                onConsentDialogDismissListener.onDismiss();
                return;
            }
            return;
        }
        this.aiy = new WeakReference<>(activity);
        this.aAy = onConsentDialogDismissListener;
        this.aiO = new AbstractC1792a() { // from class: com.applovin.impl.sdk.m.2
            @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity2) {
                if (activity2 instanceof AppLovinWebViewActivity) {
                    if (!C1759m.this.m9049Bg() || C1759m.aAx.get() != activity2) {
                        AppLovinWebViewActivity appLovinWebViewActivity = (AppLovinWebViewActivity) activity2;
                        WeakReference unused = C1759m.aAx = new WeakReference(appLovinWebViewActivity);
                        appLovinWebViewActivity.loadUrl((String) C1759m.this.sdk.m9165a(C1709b.aKT), C1759m.this);
                    }
                    C1759m.aAw.set(false);
                }
            }
        };
        this.sdk.m9104BM().m8420a(this.aiO);
        Intent intent = new Intent(activity, (Class<?>) AppLovinWebViewActivity.class);
        intent.putExtra(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.sdk.getSdkKey());
        intent.putExtra(AppLovinWebViewActivity.INTENT_EXTRA_KEY_IMMERSIVE_MODE_ON, (Serializable) this.sdk.m9165a(C1709b.aKU));
        activity.startActivity(intent);
    }

    /* renamed from: bL */
    public void m9051bL(final long j2) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.m$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C1759m.this.m9043bM(j2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bM */
    public /* synthetic */ void m9043bM(long j2) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("ConsentDialogManager", "Scheduling repeating consent alert");
        }
        this.aAz.m9034a(j2, this.sdk, this);
    }

    @Override // com.applovin.sdk.AppLovinWebViewActivity.EventListener
    public void onReceivedEvent(String str) {
        if ("accepted".equalsIgnoreCase(str)) {
            AppLovinPrivacySettings.setHasUserConsent(true, C1760n.getApplicationContext());
            m9037Bh();
        } else if ("rejected".equalsIgnoreCase(str)) {
            AppLovinPrivacySettings.setHasUserConsent(false, C1760n.getApplicationContext());
            m9045f(((Boolean) this.sdk.m9165a(C1709b.aKW)).booleanValue(), ((Long) this.sdk.m9165a(C1709b.aLb)).longValue());
        } else if ("closed".equalsIgnoreCase(str)) {
            m9045f(((Boolean) this.sdk.m9165a(C1709b.aKX)).booleanValue(), ((Long) this.sdk.m9165a(C1709b.aLc)).longValue());
        } else if (AppLovinWebViewActivity.EVENT_DISMISSED_VIA_BACK_BUTTON.equalsIgnoreCase(str)) {
            m9045f(((Boolean) this.sdk.m9165a(C1709b.aKY)).booleanValue(), ((Long) this.sdk.m9165a(C1709b.aLd)).longValue());
        }
    }

    /* renamed from: f */
    private void m9045f(boolean z, long j2) {
        m9037Bh();
        if (z) {
            m9051bL(j2);
        }
    }

    @Override // com.applovin.impl.sdk.C1758l.a
    /* renamed from: Be */
    public void mo9035Be() {
        final Activity activity = this.aiy.get();
        if (activity != null) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.m$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1759m.this.m9046h(activity);
                }
            }, ((Long) this.sdk.m9165a(C1709b.aKV)).longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public /* synthetic */ void m9046h(Activity activity) {
        m9050a(activity, (AppLovinUserService.OnConsentDialogDismissListener) null);
    }

    /* renamed from: Bg */
    boolean m9049Bg() {
        WeakReference<AppLovinWebViewActivity> weakReference = aAx;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* renamed from: p */
    private boolean m9047p(C1760n c1760n) {
        if (m9049Bg()) {
            C1820x.m10024H("AppLovinSdk", "Consent dialog already showing");
            return false;
        }
        if (!C1800i.m9685aa(C1760n.getApplicationContext())) {
            C1820x.m10024H("AppLovinSdk", "No internet available, skip showing of consent dialog");
            return false;
        }
        if (!((Boolean) c1760n.m9165a(C1709b.aKS)).booleanValue()) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("ConsentDialogManager", "Blocked publisher from showing consent dialog");
            }
            return false;
        }
        if (StringUtils.isValidString((String) c1760n.m9165a(C1709b.aKT))) {
            return true;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10036i("ConsentDialogManager", "AdServer returned empty consent dialog URL");
        }
        return false;
    }

    /* renamed from: Bh */
    private void m9037Bh() {
        this.sdk.m9104BM().m8421b(this.aiO);
        if (m9049Bg()) {
            AppLovinWebViewActivity appLovinWebViewActivity = aAx.get();
            aAx = null;
            if (appLovinWebViewActivity != null) {
                appLovinWebViewActivity.finish();
                AppLovinUserService.OnConsentDialogDismissListener onConsentDialogDismissListener = this.aAy;
                if (onConsentDialogDismissListener != null) {
                    onConsentDialogDismissListener.onDismiss();
                    this.aAy = null;
                }
            }
        }
    }
}
