package com.applovin.impl.adview;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.adview.C1516v;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p100a.C1682d;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p101ad.C1690a;
import com.applovin.impl.sdk.p101ad.InterfaceC1697h;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1717d;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1794c;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.C1805n;
import com.applovin.impl.sdk.utils.C1813v;
import com.applovin.impl.sdk.utils.C1815x;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.applovin.impl.adview.b */
/* loaded from: classes.dex */
public class C1496b implements AppLovinCommunicatorSubscriber {
    private volatile AppLovinAdDisplayListener agA;
    private volatile AppLovinAdViewEventListener agB;
    private volatile AppLovinAdClickListener agC;
    private Context agc;
    private ViewGroup agd;
    private AppLovinAdServiceImpl age;
    private AppLovinCommunicator agf;
    private AppLovinAdSize agh;
    private String agi;
    private C1717d agj;
    private C1499e agk;
    private c agl;
    private C1498d agm;
    private C1516v agn;
    private Runnable ago;
    private Runnable agp;
    private volatile AppLovinAdLoadListener agz;
    private C1820x logger;
    private C1760n sdk;
    private final Map<String, Object> agg = Collections.synchronizedMap(new HashMap());
    private volatile AbstractC1694e agq = null;
    private volatile AppLovinAd agr = null;
    private DialogC1507m ags = null;
    private DialogC1507m agt = null;
    private final AtomicReference<AppLovinAd> agu = new AtomicReference<>();
    private final AtomicBoolean agv = new AtomicBoolean();
    private volatile boolean agw = false;
    private volatile boolean agx = false;
    private volatile boolean agy = false;
    private volatile InterfaceC1501g agD = null;

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "b";
    }

    /* renamed from: a */
    private void m6935a(AppLovinAdView appLovinAdView, C1760n c1760n, AppLovinAdSize appLovinAdSize, String str, Context context) {
        if (appLovinAdView == null) {
            throw new IllegalArgumentException("No parent view specified");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (appLovinAdSize == null) {
            throw new IllegalArgumentException("No ad size specified");
        }
        this.sdk = c1760n;
        this.age = c1760n.m9096BD();
        this.logger = c1760n.m9105BN();
        this.agf = AppLovinCommunicator.getInstance(context);
        this.agh = appLovinAdSize;
        this.agi = str;
        if (!(context instanceof AppLovinFullscreenActivity)) {
            context = context.getApplicationContext();
        }
        this.agc = context;
        this.agd = appLovinAdView;
        this.agk = new C1499e(this, c1760n);
        this.agp = new a();
        this.ago = new b();
        this.agl = new c(this, c1760n);
        m6968a(appLovinAdSize);
    }

    /* renamed from: a */
    protected void m6968a(AppLovinAdSize appLovinAdSize) {
        try {
            C1498d c1498d = new C1498d(this.agk, this.sdk, this.agc);
            this.agm = c1498d;
            c1498d.setBackgroundColor(0);
            this.agm.setWillNotCacheDrawing(false);
            this.agd.setBackgroundColor(0);
            this.agd.addView(this.agm);
            m6934a(this.agm, appLovinAdSize);
            if (!this.agw) {
                runOnUiThread(this.agp);
            }
            runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.b$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    C1496b.this.m6962ri();
                }
            });
            this.agw = true;
        } catch (Throwable th) {
            C1820x.m10027e("AppLovinAdView", "Failed to initialize AdWebView", th);
            this.sdk.m9156Cs().m9562d("AppLovinAdView", "initAdWebView", th);
            this.agv.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ri */
    public /* synthetic */ void m6962ri() {
        this.agm.loadDataWithBaseURL("/", "<html></html>", "text/html", null, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m6934a(View view, AppLovinAdSize appLovinAdSize) {
        int applyDimension;
        if (view == null) {
            return;
        }
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        int i2 = -1;
        if (appLovinAdSize.getLabel().equals(AppLovinAdSize.INTERSTITIAL.getLabel())) {
            applyDimension = -1;
        } else if (appLovinAdSize.getWidth() == -1) {
            applyDimension = displayMetrics.widthPixels;
        } else {
            applyDimension = (int) TypedValue.applyDimension(1, appLovinAdSize.getWidth(), displayMetrics);
        }
        if (!appLovinAdSize.getLabel().equals(AppLovinAdSize.INTERSTITIAL.getLabel())) {
            if (appLovinAdSize.getHeight() == -1) {
                i2 = displayMetrics.heightPixels;
            } else {
                i2 = (int) TypedValue.applyDimension(1, appLovinAdSize.getHeight(), displayMetrics);
            }
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        }
        layoutParams.width = applyDimension;
        layoutParams.height = i2;
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(13);
        }
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public void m6963a(AppLovinAdView appLovinAdView, Context context, AppLovinAdSize appLovinAdSize, String str, AppLovinSdk appLovinSdk, AttributeSet attributeSet) {
        if (appLovinAdView == null) {
            throw new IllegalArgumentException("No parent view specified");
        }
        if (context == null) {
            C1820x.m10024H("AppLovinAdView", "Unable to build AppLovinAdView: no context provided. Please use a different constructor for this view.");
            return;
        }
        if (appLovinAdSize == null && (appLovinAdSize = C1794c.m9623a(attributeSet)) == null) {
            appLovinAdSize = AppLovinAdSize.BANNER;
        }
        AppLovinAdSize appLovinAdSize2 = appLovinAdSize;
        if (appLovinSdk == null) {
            appLovinSdk = AppLovinSdk.getInstance(context);
        }
        if (appLovinSdk != null) {
            m6935a(appLovinAdView, appLovinSdk.m10095a(), appLovinAdSize2, str, context);
            if (C1794c.m9626b(attributeSet)) {
                loadNextAd();
            }
        }
    }

    public void loadNextAd() {
        if (this.sdk != null && this.agl != null && this.agc != null && this.agw) {
            this.age.loadNextAd(this.agi, this.agh, this.agl);
        } else {
            C1820x.m10020E("AppLovinAdView", "Unable to load next ad: AppLovinAdView is not initialized.");
        }
    }

    public void setAdLoadListener(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.agz = appLovinAdLoadListener;
    }

    public AppLovinAdSize getSize() {
        return this.agh;
    }

    public String getZoneId() {
        return this.agi;
    }

    public void pause() {
        if (!this.agw || this.agx) {
            return;
        }
        this.agx = true;
    }

    public void resume() {
        if (this.agw) {
            AppLovinAd andSet = this.agu.getAndSet(null);
            if (andSet != null) {
                renderAd(andSet);
            }
            this.agx = false;
        }
    }

    public void destroy() {
        runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.b$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                C1496b.this.m6961rh();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rh */
    public /* synthetic */ void m6961rh() {
        if (this.agm != null && this.ags != null) {
            m6975qT();
        }
        m6952qP();
    }

    /* renamed from: qP */
    private void m6952qP() {
        if (this.logger != null && C1820x.m10022Fn() && C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinAdView", "Destroying...");
        }
        C1815x.m9988k(this.agm);
        this.agm = null;
        this.agz = null;
        this.agA = null;
        this.agC = null;
        this.agB = null;
        this.agx = true;
    }

    /* renamed from: qQ */
    public AppLovinAdViewEventListener m6973qQ() {
        return this.agB;
    }

    public void setExtraInfo(String str, Object obj) {
        this.agg.put(str, obj);
    }

    public void setAdDisplayListener(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.agA = appLovinAdDisplayListener;
    }

    public void setAdViewEventListener(AppLovinAdViewEventListener appLovinAdViewEventListener) {
        this.agB = appLovinAdViewEventListener;
    }

    public void setAdClickListener(AppLovinAdClickListener appLovinAdClickListener) {
        this.agC = appLovinAdClickListener;
    }

    /* renamed from: a */
    public void m6964a(InterfaceC1501g interfaceC1501g) {
        this.agD = interfaceC1501g;
    }

    /* renamed from: qR */
    public InterfaceC1501g m6974qR() {
        return this.agD;
    }

    /* renamed from: qS */
    private void m6953qS() {
        runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1496b.this.m6960rg();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rg */
    public /* synthetic */ void m6960rg() {
        if (this.ags != null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinAdView", "Detaching expanded ad: " + this.ags.m7044rI());
            }
            this.agt = this.ags;
            this.ags = null;
            m6968a(this.agh);
        }
    }

    public void onAttachedToWindow() {
        if (C1794c.m9627z(this.agm)) {
            this.sdk.m9109BR().m8783a(C1719f.aTg);
        }
    }

    public void onDetachedFromWindow() {
        if (this.agw) {
            C1804m.m9762b(this.agA, this.agq);
            if (this.agq != null && this.agq.isOpenMeasurementEnabled() && AbstractC1812u.m9953c(this.agq.getSize())) {
                this.agq.getAdEventTracker().m8433IM();
            }
            if (this.agm != null && this.ags != null) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("AppLovinAdView", "onDetachedFromWindowCalled with expanded ad present");
                }
                m6953qS();
            } else if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinAdView", "onDetachedFromWindowCalled without an expanded ad present");
            }
        }
    }

    public void renderAd(AppLovinAd appLovinAd) {
        m6967a(appLovinAd, (String) null);
    }

    /* renamed from: a */
    public void m6967a(AppLovinAd appLovinAd, String str) {
        if (appLovinAd == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        AbstractC1812u.m9945b(appLovinAd, this.sdk);
        if (this.agw) {
            AbstractC1694e abstractC1694e = (AbstractC1694e) AbstractC1812u.m9901a(appLovinAd, this.sdk);
            if (abstractC1694e == null) {
                C1820x.m10024H("AppLovinAdView", "Unable to retrieve the loaded ad: " + appLovinAd);
                C1804m.m9735a(this.agA, "Unable to retrieve the loaded ad");
                return;
            }
            if (abstractC1694e == this.agq) {
                C1820x.m10024H("AppLovinAdView", "Attempting to show ad again: " + abstractC1694e);
                if (((Boolean) this.sdk.m9165a(C1709b.aMJ)).booleanValue()) {
                    if (this.agA instanceof InterfaceC1697h) {
                        C1804m.m9735a(this.agA, "Attempting to show ad again");
                        return;
                    }
                    throw new IllegalStateException("Attempting to show ad again");
                }
                return;
            }
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinAdView", "Rendering ad #" + abstractC1694e.getAdIdNumber() + " (" + abstractC1694e.getSize() + ")");
            }
            C1804m.m9762b(this.agA, this.agq);
            if (abstractC1694e.getSize() != AppLovinAdSize.INTERSTITIAL) {
                m6955rb();
            }
            if (this.agq != null && this.agq.isOpenMeasurementEnabled()) {
                this.agq.getAdEventTracker().m8433IM();
            }
            this.agu.set(null);
            this.agr = null;
            this.agq = abstractC1694e;
            if (!this.agx && AbstractC1812u.m9953c(this.agh)) {
                this.sdk.m9096BD().trackImpression(abstractC1694e);
            }
            if (this.ags != null) {
                m6953qS();
            }
            runOnUiThread(this.ago);
            return;
        }
        C1820x.m10020E("AppLovinAdView", "Unable to render ad: AppLovinAdView is not initialized.");
    }

    /* renamed from: b */
    public void m6970b(WebView webView) {
        m6971d(webView, null);
    }

    /* renamed from: d */
    public void m6971d(final WebView webView, String str) {
        if (this.agq == null) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.b$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                webView.setVisibility(0);
            }
        });
        if (!((Boolean) this.sdk.m9165a(C1709b.aQS)).booleanValue() || (str != null && str.startsWith(this.agq.m8608Hn()))) {
            try {
                if (this.agq != this.agr) {
                    this.agr = this.agq;
                    this.agm.setAdHtmlLoaded(true);
                    if (this.agA != null) {
                        this.sdk.m9152Co().m6732V(this.agq);
                        C1804m.m9734a(this.agA, this.agq);
                        this.agm.m6999bq("javascript:al_onAdViewRendered();");
                    }
                    if (AbstractC1812u.m9953c(this.agh) && this.agq.isOpenMeasurementEnabled()) {
                        this.sdk.m9106BO().m8930a(new C1724ab(this.sdk, "StartOMSDK", new Runnable() { // from class: com.applovin.impl.adview.b$$ExternalSyntheticLambda8
                            @Override // java.lang.Runnable
                            public final void run() {
                                C1496b.this.m6940c(webView);
                            }
                        }), C1742q.b.MAIN, 500L);
                    }
                }
            } catch (Throwable th) {
                C1820x.m10027e("AppLovinAdView", "Exception while notifying ad display listener", th);
                C1760n c1760n = this.sdk;
                if (c1760n != null) {
                    c1760n.m9156Cs().m9562d("AppLovinAdView", "onAdHtmlLoaded", th);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m6940c(WebView webView) {
        this.agq.getAdEventTracker().m8439i(webView);
        C1516v c1516v = this.agn;
        if (c1516v != null && c1516v.m7092sh()) {
            this.agq.getAdEventTracker().m8434a(webView, Collections.singletonList(new C1682d(this.agn, FriendlyObstructionPurpose.NOT_VISIBLE, this.agn.getIdentifier())));
        } else {
            this.agq.getAdEventTracker().m8440x(webView);
        }
        this.agq.getAdEventTracker().mo8431IK();
        this.agq.getAdEventTracker().m8432IL();
    }

    /* renamed from: b */
    public void m6969b(final MotionEvent motionEvent) {
        runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.b$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C1496b.this.m6939c(motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m6939c(MotionEvent motionEvent) {
        if (this.ags == null && (this.agq instanceof C1690a) && this.agm != null) {
            C1690a c1690a = (C1690a) this.agq;
            Context context = this.agc;
            Activity m9899a = context instanceof Activity ? (Activity) context : AbstractC1812u.m9899a((View) this.agm, this.sdk);
            if (m9899a != null && !m9899a.isFinishing()) {
                ViewGroup viewGroup = this.agd;
                if (viewGroup != null) {
                    viewGroup.removeView(this.agm);
                }
                DialogC1507m dialogC1507m = new DialogC1507m(c1690a, this.agm, m9899a, this.sdk);
                this.ags = dialogC1507m;
                dialogC1507m.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.applovin.impl.adview.b$$ExternalSyntheticLambda9
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        C1496b.this.m6933a(dialogInterface);
                    }
                });
                this.ags.show();
                C1804m.m9708a(this.agB, this.agq, (AppLovinAdView) this.agd);
                C1717d c1717d = this.agj;
                if (c1717d != null) {
                    c1717d.m8758JO();
                }
                if (this.agq.isOpenMeasurementEnabled()) {
                    this.agq.getAdEventTracker().m8440x(this.ags.m7045rJ());
                    return;
                }
                return;
            }
            C1820x.m10024H("AppLovinAdView", "Unable to expand ad. No Activity found.");
            Uri mo7123FK = c1690a.mo7123FK();
            if (mo7123FK != null) {
                this.age.trackAndLaunchClick(c1690a, m6980qY(), this, mo7123FK, motionEvent, this.agy, null);
                C1717d c1717d2 = this.agj;
                if (c1717d2 != null) {
                    c1717d2.m8757JN();
                }
            }
            this.agm.m6999bq("javascript:al_onFailedExpand();");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m6933a(DialogInterface dialogInterface) {
        m6975qT();
    }

    /* renamed from: qT */
    public void m6975qT() {
        runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.b$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                C1496b.this.m6959rf();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rf */
    public /* synthetic */ void m6959rf() {
        C1498d c1498d;
        m6954ra();
        if (this.agd == null || (c1498d = this.agm) == null || c1498d.getParent() != null) {
            return;
        }
        this.agd.addView(this.agm);
        m6934a(this.agm, this.agq.getSize());
        if (this.agq.isOpenMeasurementEnabled()) {
            this.agq.getAdEventTracker().m8440x(this.agm);
        }
    }

    /* renamed from: qU */
    public void m6976qU() {
        if (this.ags != null || this.agt != null) {
            m6975qT();
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinAdView", "Ad: " + this.agq + " closed.");
        }
        runOnUiThread(this.agp);
        C1804m.m9762b(this.agA, this.agq);
        this.agq = null;
    }

    /* renamed from: a */
    void m6965a(AbstractC1694e abstractC1694e, AppLovinAdView appLovinAdView, Uri uri, MotionEvent motionEvent, Bundle bundle) {
        if (appLovinAdView != null) {
            this.age.trackAndLaunchClick(abstractC1694e, appLovinAdView, this, uri, motionEvent, this.agy, bundle);
        } else if (C1820x.m10022Fn()) {
            this.logger.m10036i("AppLovinAdView", "Unable to process ad click - AppLovinAdView destroyed prematurely");
        }
        C1804m.m9733a(this.agC, abstractC1694e);
    }

    /* renamed from: a */
    void m6966a(final AppLovinAd appLovinAd) {
        if (appLovinAd != null) {
            if (!this.agx) {
                renderAd(appLovinAd);
            } else {
                this.agu.set(appLovinAd);
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("AppLovinAdView", "Ad view has paused when an ad was received, ad saved for later");
                }
            }
            runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.b$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    C1496b.this.m6938b(appLovinAd);
                }
            });
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10036i("AppLovinAdView", "No provided when to the view controller");
        }
        m6972fW(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m6938b(AppLovinAd appLovinAd) {
        if (this.agv.compareAndSet(true, false)) {
            m6968a(this.agh);
        }
        try {
            if (this.agz != null) {
                this.agz.adReceived(appLovinAd);
            }
        } catch (Throwable th) {
            C1820x.m10024H("AppLovinAdView", "Exception while running ad load callback: " + th.getMessage());
            C1760n c1760n = this.sdk;
            if (c1760n != null) {
                c1760n.m9156Cs().m9562d("AppLovinAdView", "notifyAdLoaded", th);
            }
        }
    }

    /* renamed from: fW */
    void m6972fW(final int i2) {
        if (!this.agx) {
            runOnUiThread(this.agp);
        }
        runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.b$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C1496b.this.m6946fX(i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fX */
    public /* synthetic */ void m6946fX(int i2) {
        try {
            if (this.agz != null) {
                this.agz.failedToReceiveAd(i2);
            }
        } catch (Throwable th) {
            C1820x.m10027e("AppLovinAdView", "Exception while running app load callback", th);
            C1760n c1760n = this.sdk;
            if (c1760n != null) {
                c1760n.m9156Cs().m9562d("AppLovinAdView", "notifyAdLoadFailed", th);
            }
        }
    }

    /* renamed from: qV */
    public void m6977qV() {
        this.agy = true;
    }

    /* renamed from: qW */
    public void m6978qW() {
        this.agy = false;
    }

    private void runOnUiThread(Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(runnable);
    }

    /* renamed from: qX */
    public void m6979qX() {
        if (!(this.agc instanceof InterfaceC1506l) || this.agq == null) {
            return;
        }
        if (this.agq.m8591Gv() == AbstractC1694e.a.DISMISS) {
            ((InterfaceC1506l) this.agc).dismiss();
        }
    }

    public AbstractC1694e getCurrentAd() {
        return this.agq;
    }

    public C1760n getSdk() {
        return this.sdk;
    }

    /* renamed from: qY */
    public AppLovinAdView m6980qY() {
        return (AppLovinAdView) this.agd;
    }

    /* renamed from: qZ */
    public C1498d m6981qZ() {
        return this.agm;
    }

    public void setStatsManagerHelper(C1717d c1717d) {
        C1498d c1498d = this.agm;
        if (c1498d != null) {
            c1498d.setStatsManagerHelper(c1717d);
        }
    }

    /* renamed from: ra */
    private void m6954ra() {
        runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.b$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                C1496b.this.m6958re();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: re */
    public /* synthetic */ void m6958re() {
        C1690a m7044rI;
        DialogC1507m dialogC1507m = this.agt;
        if (dialogC1507m == null && this.ags == null) {
            return;
        }
        if (dialogC1507m != null) {
            m7044rI = dialogC1507m.m7044rI();
            this.agt.dismiss();
            this.agt = null;
        } else {
            m7044rI = this.ags.m7044rI();
            this.ags.dismiss();
            this.ags = null;
        }
        C1804m.m9753b(this.agB, m7044rI, (AppLovinAdView) this.agd);
    }

    /* renamed from: rb */
    private void m6955rb() {
        C1717d c1717d = this.agj;
        if (c1717d != null) {
            c1717d.m8766rb();
            this.agj = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rc */
    public void m6956rc() {
        AbstractC1694e abstractC1694e = this.agq;
        C1805n c1805n = new C1805n();
        c1805n.m9808Lo().m9815g(abstractC1694e).m9810a(m6980qY());
        if (!AbstractC1812u.m9953c(abstractC1694e.getSize())) {
            c1805n.m9808Lo().m9813dz("Fullscreen Ad Properties").m9816h(abstractC1694e);
        }
        c1805n.m9807L(this.sdk);
        c1805n.m9808Lo();
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinAdView", c1805n.toString());
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("crash_applovin_ad_webview".equals(appLovinCommunicatorMessage.getTopic())) {
            runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.b$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    C1496b.this.m6957rd();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rd */
    public /* synthetic */ void m6957rd() {
        m6981qZ().loadUrl("chrome://crash");
    }

    /* renamed from: com.applovin.impl.adview.b$c */
    static class c implements AppLovinAdLoadListener {
        private final C1496b agG;

        c(C1496b c1496b, C1760n c1760n) {
            if (c1496b == null) {
                throw new IllegalArgumentException("No view specified");
            }
            if (c1760n == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            this.agG = c1496b;
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
            C1496b m6983rk = m6983rk();
            if (m6983rk != null) {
                m6983rk.m6966a(appLovinAd);
            } else {
                C1820x.m10024H("AppLovinAdView", "Ad view has been garbage collected by the time an ad was received");
            }
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int i2) {
            C1496b m6983rk = m6983rk();
            if (m6983rk != null) {
                m6983rk.m6972fW(i2);
            }
        }

        /* renamed from: rk */
        private C1496b m6983rk() {
            return this.agG;
        }
    }

    /* renamed from: com.applovin.impl.adview.b$b */
    private class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1496b.this.agq != null) {
                if (C1496b.this.agm != null) {
                    C1496b.this.m6956rc();
                    C1820x unused = C1496b.this.logger;
                    if (C1820x.m10022Fn()) {
                        C1496b.this.logger.m10033f("AppLovinAdView", "Rendering advertisement ad for #" + C1496b.this.agq.getAdIdNumber() + APSSharedUtil.TRUNCATE_SEPARATOR);
                    }
                    C1496b.m6934a(C1496b.this.agm, C1496b.this.agq.getSize());
                    if (C1496b.this.agn != null) {
                        C1813v.m9973B(C1496b.this.agn);
                        C1496b.this.agn = null;
                    }
                    C1510p c1510p = new C1510p(C1496b.this.agg, C1496b.this.sdk);
                    if (c1510p.m7050rN()) {
                        C1496b.this.agn = new C1516v(c1510p, C1496b.this.agc);
                        C1496b.this.agn.m7090a(new C1516v.a() { // from class: com.applovin.impl.adview.b.b.1
                            @Override // com.applovin.impl.adview.C1516v.a
                            /* renamed from: rj */
                            public void mo6982rj() {
                                C1496b.this.agm.addView(C1496b.this.agn, new ViewGroup.LayoutParams(-1, -1));
                            }

                            @Override // com.applovin.impl.adview.C1516v.a
                            public void onFailure() {
                                C1820x unused2 = C1496b.this.logger;
                                if (C1820x.m10022Fn()) {
                                    C1496b.this.logger.m10036i("AppLovinAdView", "Watermark failed to render.");
                                }
                            }
                        });
                    }
                    C1496b.this.agm.setAdHtmlLoaded(false);
                    C1496b.this.agm.m6998a(C1496b.this.agq);
                    if (C1496b.this.agq.getSize() != AppLovinAdSize.INTERSTITIAL && !C1496b.this.agx) {
                        C1496b c1496b = C1496b.this;
                        c1496b.agj = new C1717d(c1496b.agq, C1496b.this.sdk);
                        C1496b.this.agj.m8756JM();
                        C1496b.this.agm.setStatsManagerHelper(C1496b.this.agj);
                        C1496b.this.agq.setHasShown(true);
                    }
                    if (C1496b.this.agm.getStatsManagerHelper() != null) {
                        C1496b.this.agm.getStatsManagerHelper().m8762bS(C1496b.this.agq.m8583Gm() ? 0L : 1L);
                        return;
                    }
                    return;
                }
                C1820x.m10024H("AppLovinAdView", "Unable to render advertisement for ad #" + C1496b.this.agq.getAdIdNumber() + ". Please make sure you are not calling AppLovinAdView.destroy() prematurely.");
                C1804m.m9709a(C1496b.this.agB, C1496b.this.agq, (AppLovinAdView) null, AppLovinAdViewDisplayErrorCode.WEBVIEW_NOT_FOUND);
            }
        }
    }

    /* renamed from: com.applovin.impl.adview.b$a */
    private class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1496b.this.agm != null) {
                C1496b.this.agm.setVisibility(8);
            }
        }
    }
}
