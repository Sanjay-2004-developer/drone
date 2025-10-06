package com.applovin.impl.adview;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.adview.AppLovinFullscreenAdViewObserver;
import com.applovin.adview.AppLovinFullscreenThemedActivity;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.adview.activity.p074b.AbstractC1489a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p101ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p101ad.InterfaceC1697h;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1793b;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.impl.adview.q */
/* loaded from: classes.dex */
public class C1511q implements AppLovinInterstitialAdDialog {
    private volatile AppLovinAdDisplayListener agA;
    private volatile AppLovinAdClickListener agC;
    private volatile AppLovinAdVideoPlaybackListener agR;
    private final Map<String, Object> agg = Collections.synchronizedMap(new HashMap());
    private volatile AbstractC1694e agq;
    private volatile AppLovinAdLoadListener agz;
    private final WeakReference<Context> ahT;
    protected final C1760n sdk;

    public String toString() {
        return "AppLovinInterstitialAdDialog{}";
    }

    /* renamed from: rR */
    public Map<String, Object> m7075rR() {
        return this.agg;
    }

    /* renamed from: rS */
    public AppLovinAdDisplayListener m7076rS() {
        return this.agA;
    }

    /* renamed from: rT */
    public AppLovinAdVideoPlaybackListener m7077rT() {
        return this.agR;
    }

    /* renamed from: rU */
    public AppLovinAdClickListener m7078rU() {
        return this.agC;
    }

    public AbstractC1694e getCurrentAd() {
        return this.agq;
    }

    public C1511q(AppLovinSdk appLovinSdk, Context context) {
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        this.sdk = appLovinSdk.m10095a();
        this.ahT = new WeakReference<>(context);
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void show() {
        m7062a(new AppLovinAdLoadListener() { // from class: com.applovin.impl.adview.q.1
            @Override // com.applovin.sdk.AppLovinAdLoadListener
            public void adReceived(AppLovinAd appLovinAd) {
                C1511q.this.m7066c(appLovinAd);
                C1511q.this.showAndRender(appLovinAd);
            }

            @Override // com.applovin.sdk.AppLovinAdLoadListener
            public void failedToReceiveAd(int i2) {
                C1511q.this.m7068gb(i2);
            }
        });
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void showAndRender(AppLovinAd appLovinAd) {
        AppLovinAd m9901a = AbstractC1812u.m9901a(appLovinAd, this.sdk);
        Context m7071rQ = m7071rQ();
        String m7052a = m7052a(m9901a, appLovinAd, m7071rQ);
        if (StringUtils.isValidString(m7052a)) {
            m7065b(appLovinAd, m7052a);
        } else {
            m7058a((AbstractC1694e) m9901a, m7071rQ);
        }
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void showAndRender(AppLovinAd appLovinAd, ViewGroup viewGroup, Lifecycle lifecycle) {
        if (viewGroup == null || lifecycle == null) {
            C1820x.m10024H("InterstitialAdDialogWrapper", "Failed to show interstitial: attempting to show ad with null container view or lifecycle object");
            m7065b(appLovinAd, "Failed to show interstitial: attempting to show ad with null container view or lifecycle object");
            return;
        }
        AppLovinAd m9901a = AbstractC1812u.m9901a(appLovinAd, this.sdk);
        Context m7071rQ = m7071rQ();
        String m7052a = m7052a(m9901a, appLovinAd, m7071rQ);
        if (StringUtils.isValidString(m7052a)) {
            m7065b(appLovinAd, m7052a);
            return;
        }
        AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver = new AppLovinFullscreenAdViewObserver(lifecycle, this, this.sdk);
        lifecycle.addObserver(appLovinFullscreenAdViewObserver);
        m7060a((AbstractC1694e) m9901a, viewGroup, appLovinFullscreenAdViewObserver, m7071rQ);
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdLoadListener(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.agz = appLovinAdLoadListener;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdVideoPlaybackListener(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        this.agR = appLovinAdVideoPlaybackListener;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdDisplayListener(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.agA = appLovinAdDisplayListener;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdClickListener(AppLovinAdClickListener appLovinAdClickListener) {
        this.agC = appLovinAdClickListener;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setExtraInfo(String str, Object obj) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        this.agg.put(str, obj);
    }

    /* renamed from: a */
    public static void m7061a(AbstractC1694e abstractC1694e, AppLovinAdDisplayListener appLovinAdDisplayListener, String str, Throwable th, AppLovinFullscreenActivity appLovinFullscreenActivity) {
        C1820x.m10027e("InterstitialAdDialogWrapper", str, th);
        if (appLovinAdDisplayListener instanceof InterfaceC1697h) {
            C1804m.m9735a(appLovinAdDisplayListener, str);
        } else {
            C1804m.m9762b(appLovinAdDisplayListener, abstractC1694e);
        }
        if (appLovinFullscreenActivity != null) {
            appLovinFullscreenActivity.dismiss();
        }
    }

    /* renamed from: rO */
    public void m7074rO() {
        this.agC = null;
        this.agz = null;
        this.agR = null;
        this.agA = null;
    }

    /* renamed from: a */
    private void m7062a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.sdk.m9096BD().loadNextAd(AppLovinAdSize.INTERSTITIAL, appLovinAdLoadListener);
    }

    /* renamed from: a */
    private String m7052a(AppLovinAd appLovinAd, AppLovinAd appLovinAd2, Context context) {
        if (context == null) {
            C1820x.m10024H("InterstitialAdDialogWrapper", "Failed to show interstitial: stale activity reference provided");
            return "Failed to show interstitial: stale activity reference provided";
        }
        if (appLovinAd == null) {
            C1820x.m10024H("InterstitialAdDialogWrapper", "Unable to retrieve the loaded ad: " + appLovinAd2);
            return "Unable to retrieve the loaded ad";
        }
        if (!((AppLovinAdImpl) appLovinAd).hasShown() || !((Boolean) this.sdk.m9165a(C1709b.aMJ)).booleanValue()) {
            return null;
        }
        C1820x.m10024H("InterstitialAdDialogWrapper", "Attempting to show ad again: " + appLovinAd);
        return "Attempting to show ad again";
    }

    /* renamed from: a */
    private void m7058a(AbstractC1694e abstractC1694e, final Context context) {
        m7070rP();
        this.sdk.m9139Cb().m8657a(abstractC1694e);
        this.agq = abstractC1694e;
        final long max = Math.max(0L, ((Long) this.sdk.m9165a(C1709b.aNa)).longValue());
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("InterstitialAdDialogWrapper", "Presenting ad with delay of " + max);
        }
        m7059a(abstractC1694e, context, new Runnable() { // from class: com.applovin.impl.adview.q$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                C1511q.this.m7053a(context, max);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m7053a(final Context context, long j2) {
        new Handler(context.getMainLooper()).postDelayed(new Runnable() { // from class: com.applovin.impl.adview.q$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                C1511q.this.m7073u(context);
            }
        }, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public /* synthetic */ void m7073u(Context context) {
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("InterstitialAdDialogWrapper", "Presenting ad in a fullscreen activity");
        }
        m7072t(context);
    }

    /* renamed from: a */
    private void m7060a(AbstractC1694e abstractC1694e, final ViewGroup viewGroup, final AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver, final Context context) {
        m7070rP();
        this.sdk.m9139Cb().m8657a(abstractC1694e);
        this.agq = abstractC1694e;
        final long max = Math.max(0L, ((Long) this.sdk.m9165a(C1709b.aNa)).longValue());
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("InterstitialAdDialogWrapper", "Presenting ad with delay of " + max);
        }
        m7059a(abstractC1694e, context, new Runnable() { // from class: com.applovin.impl.adview.q$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                C1511q.this.m7054a(context, viewGroup, appLovinFullscreenAdViewObserver, max);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m7054a(final Context context, final ViewGroup viewGroup, final AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver, long j2) {
        new Handler(context.getMainLooper()).postDelayed(new Runnable() { // from class: com.applovin.impl.adview.q$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1511q.this.m7055a(viewGroup, context, appLovinFullscreenAdViewObserver);
            }
        }, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m7055a(final ViewGroup viewGroup, final Context context, final AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver) {
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("InterstitialAdDialogWrapper", "Presenting ad in a containerView(" + viewGroup + ")");
        }
        viewGroup.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        AbstractC1489a.m6793a(this.agq, this.agC, this.agA, this.agR, this.agg, this.sdk, (Activity) context, new AbstractC1489a.a() { // from class: com.applovin.impl.adview.q.2
            @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a.a
            /* renamed from: a */
            public void mo2206a(AbstractC1489a abstractC1489a) {
                if (C1793b.m9620i((Activity) context)) {
                    C1820x.m10024H("InterstitialAdDialogWrapper", "Failed to show interstitial: attempting to show ad when parent activity is finishing");
                    C1511q.m7061a(C1511q.this.agq, C1511q.this.agA, "Failed to show interstitial: attempting to show ad when parent activity is finishing", null, null);
                    return;
                }
                appLovinFullscreenAdViewObserver.setPresenter(abstractC1489a);
                try {
                    abstractC1489a.mo6807a(viewGroup);
                } catch (Throwable th) {
                    String str = "Failed to show interstitial: presenter threw exception " + th;
                    C1820x.m10024H("InterstitialAdDialogWrapper", str);
                    C1511q.m7061a(C1511q.this.agq, C1511q.this.agA, str, null, null);
                }
            }

            @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a.a
            /* renamed from: a */
            public void mo2207a(String str, Throwable th) {
                C1511q.m7061a(C1511q.this.agq, C1511q.this.agA, str, th, null);
            }
        });
    }

    /* renamed from: rP */
    private void m7070rP() {
        if (this.sdk.m9104BM().m8418AA() == null) {
            this.sdk.m9109BR().m8783a(C1719f.aTg);
        }
    }

    /* renamed from: rQ */
    private Context m7071rQ() {
        return this.ahT.get();
    }

    /* renamed from: a */
    private void m7059a(AbstractC1694e abstractC1694e, Context context, final Runnable runnable) {
        if (TextUtils.isEmpty(abstractC1694e.m8548GB()) && abstractC1694e.m8570GX() && !C1800i.m9685aa(context) && (context instanceof Activity)) {
            AlertDialog create = new AlertDialog.Builder(context).setTitle(abstractC1694e.m8571GY()).setMessage(abstractC1694e.m8572GZ()).setPositiveButton(abstractC1694e.m8597Ha(), (DialogInterface.OnClickListener) null).create();
            create.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.applovin.impl.adview.q$$ExternalSyntheticLambda4
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    runnable.run();
                }
            });
            create.show();
            return;
        }
        runnable.run();
    }

    /* renamed from: b */
    private void m7065b(AppLovinAd appLovinAd, String str) {
        if (this.agA != null) {
            if (this.agA instanceof InterfaceC1697h) {
                ((InterfaceC1697h) this.agA).onAdDisplayFailed(str);
            } else {
                this.agA.adHidden(appLovinAd);
            }
        }
    }

    /* renamed from: t */
    private void m7072t(Context context) {
        Intent intent = new Intent(context, (Class<?>) (((Boolean) this.sdk.m9165a(C1709b.aNz)).booleanValue() ? AppLovinFullscreenThemedActivity.class : AppLovinFullscreenActivity.class));
        intent.putExtra("com.applovin.interstitial.sdk_key", this.sdk.getSdkKey());
        AppLovinFullscreenActivity.parentInterstitialWrapper = this;
        if (this.sdk.m9104BM().m8418AA() == null && ((Boolean) this.sdk.m9165a(C1709b.aNu)).booleanValue()) {
            intent.addFlags(8388608);
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        if (context instanceof Activity) {
            context.startActivity(intent);
            ((Activity) context).overridePendingTransition(0, 0);
        } else {
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
        StrictMode.setThreadPolicy(allowThreadDiskReads);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7066c(final AppLovinAd appLovinAd) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.q$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C1511q.this.m7067d(appLovinAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m7067d(AppLovinAd appLovinAd) {
        if (this.agz != null) {
            this.agz.adReceived(appLovinAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gb */
    public void m7068gb(final int i2) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.q$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C1511q.this.m7069gc(i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gc */
    public /* synthetic */ void m7069gc(int i2) {
        if (this.agz != null) {
            this.agz.failedToReceiveAd(i2);
        }
    }
}
