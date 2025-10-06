package com.applovin.impl.adview.activity.p074b;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.adview.AbstractC1504j;
import com.applovin.impl.adview.C1498d;
import com.applovin.impl.adview.C1508n;
import com.applovin.impl.adview.C1509o;
import com.applovin.impl.adview.C1510p;
import com.applovin.impl.adview.C1511q;
import com.applovin.impl.adview.C1516v;
import com.applovin.impl.adview.activity.C1488b;
import com.applovin.impl.adview.activity.p074b.AbstractC1489a;
import com.applovin.impl.p075b.C1521a;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C1755i;
import com.applovin.impl.sdk.C1756j;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1787r;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p102b.C1705b;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1717d;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.p105e.C1749x;
import com.applovin.impl.sdk.utils.AbstractC1792a;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.C1809r;
import com.applovin.impl.sdk.utils.C1813v;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.adview.activity.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC1489a implements AppLovinBroadcastManager.Receiver, C1705b.a, AbstractC1812u.a {
    protected AppLovinAdDisplayListener agA;
    protected AppLovinAdClickListener agC;
    protected AppLovinAdVideoPlaybackListener agR;
    protected final C1717d agj;
    protected C1516v agn;
    protected Activity ahM;
    protected final AbstractC1694e aiL;
    private final AbstractC1792a aiO;
    private final C1755i.a aiP;
    protected AppLovinAdView aiQ;
    protected final C1508n aiR;
    protected final C1508n aiS;
    private long aiU;
    protected long aiW;
    private boolean aiX;
    protected boolean aiY;
    protected int aiZ;
    protected boolean aja;
    protected boolean ajg;
    protected final C1705b ajh;
    protected C1809r aji;
    private final C1756j ajj;
    protected final C1820x logger;
    protected final C1760n sdk;
    private final Handler acG = new Handler(Looper.getMainLooper());
    protected final long startTimeMillis = SystemClock.elapsedRealtime();
    private final AtomicBoolean videoEndListenerNotified = new AtomicBoolean();
    private final AtomicBoolean aiT = new AtomicBoolean();
    protected long aiV = -1;
    private int ajb = 0;
    private final ArrayList<Long> ajc = new ArrayList<>();
    protected int ajd = 0;
    protected int aje = 0;
    protected int ajf = C1755i.aAb;
    private boolean ajk = false;

    /* renamed from: com.applovin.impl.adview.activity.b.a$a */
    public interface a {
        /* renamed from: a */
        void mo2206a(AbstractC1489a abstractC1489a);

        /* renamed from: a */
        void mo2207a(String str, Throwable th);
    }

    /* renamed from: a */
    public abstract void mo6807a(ViewGroup viewGroup);

    /* renamed from: bE */
    public abstract void mo6811bE(long j2);

    public abstract void pauseVideo();

    /* renamed from: sA */
    public abstract void mo6818sA();

    /* renamed from: sD */
    protected abstract void mo6821sD();

    /* renamed from: sI */
    protected abstract boolean mo6826sI();

    /* renamed from: sJ */
    protected abstract boolean mo6827sJ();

    /* renamed from: sL */
    protected abstract void mo6829sL();

    /* renamed from: c */
    static /* synthetic */ int m6797c(AbstractC1489a abstractC1489a) {
        int i2 = abstractC1489a.ajb;
        abstractC1489a.ajb = i2 + 1;
        return i2;
    }

    /* renamed from: a */
    public static void m6793a(AbstractC1694e abstractC1694e, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, Map<String, Object> map, C1760n c1760n, Activity activity, a aVar) {
        AbstractC1489a c1490b;
        boolean m8618Hx = abstractC1694e.m8618Hx();
        if (abstractC1694e instanceof C1521a) {
            if (m8618Hx) {
                try {
                    c1490b = new C1491c(abstractC1694e, activity, map, c1760n, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                } catch (Throwable th) {
                    c1760n.m9105BN();
                    if (C1820x.m10022Fn()) {
                        c1760n.m9105BN().m10031b("AppLovinFullscreenActivity", "Failed to create ExoPlayer presenter to show the ad. Falling back to using native media player presenter.", th);
                    }
                    try {
                        c1490b = new C1492d(abstractC1694e, activity, map, c1760n, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                    } catch (Throwable th2) {
                        aVar.mo2207a("Failed to create FullscreenVastVideoAdPresenter with sdk: " + c1760n + " and throwable: " + th2.getMessage(), th2);
                        return;
                    }
                }
            } else {
                try {
                    c1490b = new C1492d(abstractC1694e, activity, map, c1760n, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                } catch (Throwable th3) {
                    aVar.mo2207a("Failed to create FullscreenVastVideoAdPresenter with sdk: " + c1760n + " and throwable: " + th3.getMessage(), th3);
                    return;
                }
            }
        } else if (abstractC1694e.hasVideoUrl()) {
            if (abstractC1694e.m8620Hz()) {
                try {
                    c1490b = new C1495g(abstractC1694e, activity, map, c1760n, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                } catch (Throwable th4) {
                    aVar.mo2207a("Failed to create FullscreenWebVideoAdPresenter with sdk: " + c1760n + " and throwable: " + th4.getMessage(), th4);
                    return;
                }
            } else if (m8618Hx) {
                try {
                    c1490b = new C1493e(abstractC1694e, activity, map, c1760n, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                } catch (Throwable th5) {
                    c1760n.m9105BN();
                    if (C1820x.m10022Fn()) {
                        c1760n.m9105BN().m10031b("AppLovinFullscreenActivity", "Failed to create ExoPlayer presenter to show the ad. Falling back to using native media player presenter.", th5);
                    }
                    try {
                        c1490b = new C1494f(abstractC1694e, activity, map, c1760n, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                    } catch (Throwable th6) {
                        aVar.mo2207a("Failed to create FullscreenVideoAdExoPlayerPresenter with sdk: " + c1760n + " and throwable: " + th6.getMessage(), th6);
                        return;
                    }
                }
            } else {
                try {
                    c1490b = new C1494f(abstractC1694e, activity, map, c1760n, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                } catch (Throwable th7) {
                    aVar.mo2207a("Failed to create FullscreenVideoAdPresenter with sdk: " + c1760n + " and throwable: " + th7.getMessage(), th7);
                    return;
                }
            }
        } else {
            try {
                c1490b = new C1490b(abstractC1694e, activity, map, c1760n, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th8) {
                aVar.mo2207a("Failed to create FullscreenGraphicAdPresenter with sdk: " + c1760n + " and throwable: " + th8.getMessage(), th8);
                return;
            }
        }
        c1490b.m6804sz();
        aVar.mo2206a(c1490b);
    }

    AbstractC1489a(AbstractC1694e abstractC1694e, Activity activity, Map<String, Object> map, C1760n c1760n, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        this.aiL = abstractC1694e;
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        this.ahM = activity;
        this.agC = appLovinAdClickListener;
        this.agA = appLovinAdDisplayListener;
        this.agR = appLovinAdVideoPlaybackListener;
        C1705b c1705b = new C1705b(activity, c1760n);
        this.ajh = c1705b;
        c1705b.m8693a(this);
        C1717d c1717d = new C1717d(abstractC1694e, c1760n);
        this.agj = c1717d;
        this.ajj = new C1756j(c1760n);
        b bVar = new b();
        if (((Boolean) c1760n.m9165a(C1709b.aNt)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
        }
        if (((Boolean) c1760n.m9165a(C1709b.aNA)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.al_onPoststitialShow_undefined"));
        }
        C1509o c1509o = new C1509o(c1760n.getWrappingSdk(), AppLovinAdSize.INTERSTITIAL, activity);
        this.aiQ = c1509o;
        c1509o.setAdClickListener(bVar);
        this.aiQ.setAdDisplayListener(new AppLovinAdDisplayListener() { // from class: com.applovin.impl.adview.activity.b.a.1
            @Override // com.applovin.sdk.AppLovinAdDisplayListener
            public void adDisplayed(AppLovinAd appLovinAd) {
                C1820x c1820x = AbstractC1489a.this.logger;
                if (C1820x.m10022Fn()) {
                    AbstractC1489a.this.logger.m10033f("AppLovinFullscreenActivity", "Web content rendered");
                }
            }

            @Override // com.applovin.sdk.AppLovinAdDisplayListener
            public void adHidden(AppLovinAd appLovinAd) {
                C1820x c1820x = AbstractC1489a.this.logger;
                if (C1820x.m10022Fn()) {
                    AbstractC1489a.this.logger.m10033f("AppLovinFullscreenActivity", "Closing from WebView");
                }
                AbstractC1489a.this.dismiss();
            }
        });
        this.aiQ.getController().setStatsManagerHelper(c1717d);
        C1510p c1510p = new C1510p(map, c1760n);
        if (c1510p.m7050rN()) {
            this.agn = new C1516v(c1510p, activity);
        }
        c1760n.m9096BD().trackImpression(abstractC1694e);
        List<Integer> m8577Gf = abstractC1694e.m8577Gf();
        if (abstractC1694e.m8576Ge() >= 0 || m8577Gf != null) {
            C1508n c1508n = new C1508n(abstractC1694e.m8578Gg(), activity);
            this.aiR = c1508n;
            c1508n.setVisibility(8);
            c1508n.setOnClickListener(bVar);
        } else {
            this.aiR = null;
        }
        C1508n c1508n2 = new C1508n(AbstractC1504j.a.WHITE_ON_TRANSPARENT, activity);
        this.aiS = c1508n2;
        c1508n2.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.adview.activity.b.a$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC1489a.this.m6802m(view);
            }
        });
        if (abstractC1694e.m8598Hb()) {
            this.aiP = new C1755i.a() { // from class: com.applovin.impl.adview.activity.b.a.2
                @Override // com.applovin.impl.sdk.C1755i.a
                /* renamed from: ge */
                public void mo6832ge(int i2) {
                    if (AbstractC1489a.this.ajf != C1755i.aAb) {
                        AbstractC1489a.this.ajg = true;
                    }
                    C1498d m6981qZ = AbstractC1489a.this.aiQ.getController().m6981qZ();
                    if (C1755i.m8991gx(i2) && !C1755i.m8991gx(AbstractC1489a.this.ajf)) {
                        m6981qZ.m6999bq("javascript:al_muteSwitchOn();");
                    } else if (i2 == 2) {
                        m6981qZ.m6999bq("javascript:al_muteSwitchOff();");
                    }
                    AbstractC1489a.this.ajf = i2;
                }
            };
        } else {
            this.aiP = null;
        }
        this.aiO = new AnonymousClass3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public /* synthetic */ void m6802m(View view) {
        dismiss();
    }

    /* renamed from: com.applovin.impl.adview.activity.b.a$3, reason: invalid class name */
    class AnonymousClass3 extends AbstractC1792a {
        AnonymousClass3() {
        }

        @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (AbstractC1489a.this.aiT.get()) {
                return;
            }
            if (activity.getClass().getName().equals(AbstractC1812u.m9930af(activity.getApplicationContext()))) {
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.activity.b.a$3$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1489a.AnonymousClass3.this.m6833sP();
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: sP */
        public /* synthetic */ void m6833sP() {
            C1820x.m10024H("AppLovinFullscreenActivity", "Dismissing on-screen ad due to app relaunched via launcher.");
            try {
                AbstractC1489a.this.dismiss();
            } catch (Throwable th) {
                C1820x.m10027e("AppLovinFullscreenActivity", "Failed to dismiss ad.", th);
                try {
                    AbstractC1489a.this.m6822sE();
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* renamed from: sz */
    private void m6804sz() {
        if (this.aiP != null) {
            this.sdk.m9147Cj().m8994a(this.aiP);
        }
        if (this.aiO != null) {
            this.sdk.m9104BM().m8420a(this.aiO);
        }
    }

    protected void checkCachedAdResourcesImmediately(boolean z) {
        List<Uri> m9911a = AbstractC1812u.m9911a(z, this.aiL, this.sdk, this.ahM);
        if (m9911a.isEmpty()) {
            return;
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aQr)).booleanValue()) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("AppLovinFullscreenActivity", "Dismissing ad due to missing resources: " + m9911a);
            }
            C1511q.m7061a(this.aiL, this.agA, "Missing ad resources", null, null);
            dismiss();
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10036i("AppLovinFullscreenActivity", "Streaming ad due to missing ad resources: " + m9911a);
        }
        this.aiL.mo7118FA();
    }

    protected void checkCachedAdResourcesAsync(boolean z) {
        AbstractC1812u.m9924a(z, this.aiL, this.sdk, C1760n.getApplicationContext(), this);
    }

    @Override // com.applovin.impl.sdk.utils.AbstractC1812u.a
    public void onCachedResourcesChecked(boolean z) {
        if (z) {
            return;
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aQr)).booleanValue()) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("AppLovinFullscreenActivity", "Dismissing ad due to unavailable resources");
            }
            C1511q.m7061a(this.aiL, this.agA, "Unavailable ad resources", null, null);
            dismiss();
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10036i("AppLovinFullscreenActivity", "Streaming ad due to unavailable ad resources");
        }
        this.aiL.mo7118FA();
    }

    /* renamed from: au */
    protected void m6810au(boolean z) {
        m6816d(z, ((Long) this.sdk.m9165a(C1709b.aNr)).longValue());
        C1804m.m9734a(this.agA, this.aiL);
        this.sdk.m9143Cf().m9605ab(this.aiL);
        if (this.aiL.hasVideoUrl() || m6828sK()) {
            C1804m.m9738a(this.agR, this.aiL);
        }
        new C1488b(this.ahM).m6791c(this.aiL);
        this.agj.m8756JM();
        this.aiL.setHasShown(true);
    }

    public void onResume() {
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("AppLovinFullscreenActivity", "onResume()");
        }
        this.agj.m8765bV(SystemClock.elapsedRealtime() - this.aiU);
        m6813bt("javascript:al_onAppResumed();");
        m6825sH();
        if (this.ajh.m8691Jy()) {
            this.ajh.m8689Jw();
        }
    }

    public void onWindowFocusChanged(boolean z) {
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("AppLovinFullscreenActivity", "onWindowFocusChanged(boolean) - " + z);
        }
        m6813bt("javascript:al_onWindowFocusChanged( " + z + " );");
    }

    public void onPause() {
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("AppLovinFullscreenActivity", "onPause()");
        }
        this.aiU = SystemClock.elapsedRealtime();
        m6813bt("javascript:al_onAppPaused();");
        if (this.ajh.m8691Jy()) {
            this.ajh.m8689Jw();
        }
        m6824sG();
    }

    public void dismiss() {
        this.aiX = true;
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("AppLovinFullscreenActivity", "dismiss()");
        }
        AbstractC1694e abstractC1694e = this.aiL;
        if (abstractC1694e != null) {
            abstractC1694e.getAdEventTracker().m8433IM();
        }
        this.acG.removeCallbacksAndMessages(null);
        m6815d("javascript:al_onPoststitialDismiss();", this.aiL.m8556GJ());
        m6822sE();
        this.agj.m8766rb();
        this.ajj.destroy();
        if (this.aiP != null) {
            this.sdk.m9147Cj().m8995b(this.aiP);
        }
        if (this.aiO != null) {
            this.sdk.m9104BM().m8421b(this.aiO);
        }
        if (m6823sF()) {
            this.ahM.finish();
            return;
        }
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("AppLovinFullscreenActivity", "Fullscreen ad shown in container view dismissed, destroying the presenter.");
        }
        onDestroy();
    }

    /* renamed from: sB */
    public boolean m6819sB() {
        return this.aiX;
    }

    public void onStop() {
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("AppLovinFullscreenActivity", "onStop()");
        }
    }

    public void onDestroy() {
        AppLovinAdView appLovinAdView = this.aiQ;
        if (appLovinAdView != null) {
            ViewParent parent = appLovinAdView.getParent();
            this.aiQ.destroy();
            this.aiQ = null;
            if ((parent instanceof ViewGroup) && m6823sF()) {
                ((ViewGroup) parent).removeAllViews();
            }
        }
        mo6821sD();
        m6822sE();
        this.agC = null;
        this.agA = null;
        this.agR = null;
        this.ahM = null;
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("AppLovinFullscreenActivity", "onConfigurationChanged(Configuration) -  " + configuration);
        }
    }

    /* renamed from: a */
    public void m6805a(int i2, KeyEvent keyEvent) {
        if (this.logger == null || !C1820x.m10022Fn()) {
            return;
        }
        this.logger.m10034g("AppLovinFullscreenActivity", "onKeyDown(int, KeyEvent) -  " + i2 + ", " + keyEvent);
    }

    public void onBackPressed() {
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("AppLovinFullscreenActivity", "onBackPressed()");
        }
        if (this.ajk) {
            dismiss();
        }
        if (this.aiL.m8558GL()) {
            m6814bu("javascript:onBackPressed();");
        }
    }

    /* renamed from: bt */
    protected void m6813bt(String str) {
        if (this.aiL.m8559GM()) {
            m6815d(str, 0L);
        }
    }

    /* renamed from: bu */
    protected void m6814bu(String str) {
        m6815d(str, 0L);
    }

    /* renamed from: d */
    protected void m6815d(final String str, long j2) {
        if (j2 >= 0) {
            m6809a(new Runnable() { // from class: com.applovin.impl.adview.activity.b.a$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC1489a.this.m6796bv(str);
                }
            }, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bv */
    public /* synthetic */ void m6796bv(String str) {
        AppLovinAdView appLovinAdView;
        C1498d m6981qZ;
        if (!StringUtils.isValidString(str) || (appLovinAdView = this.aiQ) == null || (m6981qZ = appLovinAdView.getController().m6981qZ()) == null) {
            return;
        }
        m6981qZ.m6999bq(str);
    }

    /* renamed from: a */
    protected void m6808a(final C1508n c1508n, long j2, final Runnable runnable) {
        if (j2 >= ((Long) this.sdk.m9165a(C1709b.aNb)).longValue()) {
            return;
        }
        this.sdk.m9106BO().m8931a(new C1724ab(this.sdk, "fadeInCloseButton", new Runnable() { // from class: com.applovin.impl.adview.activity.b.a$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1489a.m6792a(C1508n.this, runnable);
            }
        }), C1742q.b.MAIN, TimeUnit.SECONDS.toMillis(j2), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m6792a(final C1508n c1508n, final Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.activity.b.a$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1489a.m6795b(C1508n.this, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m6795b(final C1508n c1508n, final Runnable runnable) {
        C1813v.m9976a(c1508n, 400L, new Runnable() { // from class: com.applovin.impl.adview.activity.b.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1489a.m6798c(C1508n.this, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ void m6798c(C1508n c1508n, Runnable runnable) {
        c1508n.bringToFront();
        runnable.run();
    }

    /* renamed from: sC */
    protected int m6820sC() {
        int m8589Gt = this.aiL.m8589Gt();
        return (m8589Gt <= 0 && ((Boolean) this.sdk.m9165a(C1709b.aNq)).booleanValue()) ? this.aiZ + 1 : m8589Gt;
    }

    /* renamed from: a */
    protected void m6806a(int i2, boolean z, boolean z2, long j2) {
        if (this.videoEndListenerNotified.compareAndSet(false, true)) {
            if (this.aiL.hasVideoUrl() || m6828sK()) {
                C1804m.m9739a(this.agR, this.aiL, i2, z2);
            }
            if (this.aiL.hasVideoUrl()) {
                this.agj.m8764bU(i2);
            }
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.startTimeMillis;
            this.sdk.m9096BD().trackVideoEnd(this.aiL, TimeUnit.MILLISECONDS.toSeconds(elapsedRealtime), i2, z);
            long elapsedRealtime2 = this.aiV != -1 ? SystemClock.elapsedRealtime() - this.aiV : -1L;
            this.sdk.m9096BD().trackFullScreenAdClosed(this.aiL, elapsedRealtime2, this.ajc, j2, this.ajg, this.ajf);
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinFullscreenActivity", "Video ad ended at percent: " + i2 + "%, elapsedTime: " + elapsedRealtime + "ms, skipTimeMillis: " + j2 + "ms, closeTimeMillis: " + elapsedRealtime2 + "ms");
            }
        }
    }

    /* renamed from: sE */
    protected void m6822sE() {
        if (this.aiT.compareAndSet(false, true)) {
            C1804m.m9762b(this.agA, this.aiL);
            this.sdk.m9143Cf().m9606ac(this.aiL);
        }
    }

    /* renamed from: sF */
    protected boolean m6823sF() {
        return this.ahM instanceof AppLovinFullscreenActivity;
    }

    /* renamed from: sG */
    protected void m6824sG() {
        C1809r c1809r = this.aji;
        if (c1809r != null) {
            c1809r.pause();
        }
    }

    /* renamed from: sH */
    protected void m6825sH() {
        C1809r c1809r = this.aji;
        if (c1809r != null) {
            c1809r.resume();
        }
    }

    /* renamed from: sK */
    protected boolean m6828sK() {
        return AppLovinAdType.INCENTIVIZED == this.aiL.getType() || AppLovinAdType.AUTO_INCENTIVIZED == this.aiL.getType();
    }

    /* renamed from: bF */
    protected void m6812bF(long j2) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Scheduling report reward in " + TimeUnit.MILLISECONDS.toSeconds(j2) + " seconds...");
        }
        this.aji = C1809r.m9852b(j2, this.sdk, new Runnable() { // from class: com.applovin.impl.adview.activity.b.a$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1489a.this.m6803sO();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sO */
    public /* synthetic */ void m6803sO() {
        if (this.aiL.m8569GW().getAndSet(true)) {
            return;
        }
        this.sdk.m9106BO().m8929a(new C1749x(this.aiL, this.sdk), C1742q.b.REWARD);
    }

    /* renamed from: d */
    protected void m6816d(boolean z, long j2) {
        if (this.aiL.m8557GK()) {
            m6815d(z ? "javascript:al_mute();" : "javascript:al_unmute();", j2);
        }
    }

    /* renamed from: sM */
    protected void m6830sM() {
        C1498d m6981qZ;
        if (this.aiQ == null || !this.aiL.m8588Gs() || (m6981qZ = this.aiQ.getController().m6981qZ()) == null) {
            return;
        }
        this.ajj.m9013a(m6981qZ, new C1756j.a() { // from class: com.applovin.impl.adview.activity.b.a$$ExternalSyntheticLambda6
            @Override // com.applovin.impl.sdk.C1756j.a
            public final void onBlackViewDetected(View view) {
                AbstractC1489a.this.m6801l(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public /* synthetic */ void m6801l(View view) {
        C1508n c1508n;
        if (AbstractC1812u.m9926a(C1709b.aLW, this.sdk)) {
            this.sdk.m9140Cc().m9594b(this.aiL, C1760n.getApplicationContext());
        }
        this.sdk.m9156Cs().m9559a(C1787r.a.BLACK_VIEW, CollectionUtils.map("clcode", this.aiL.getClCode()));
        if (((Boolean) this.sdk.m9165a(C1709b.aQF)).booleanValue()) {
            dismiss();
            return;
        }
        this.ajk = ((Boolean) this.sdk.m9165a(C1709b.aQG)).booleanValue();
        if (!((Boolean) this.sdk.m9165a(C1709b.aQH)).booleanValue() || (c1508n = this.aiR) == null) {
            return;
        }
        c1508n.setVisibility(0);
    }

    /* renamed from: sN */
    public void mo6831sN() {
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("AppLovinFullscreenActivity", "Handling render process crash");
        }
        this.aiY = true;
    }

    /* renamed from: rl */
    public void mo6817rl() {
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("AppLovinFullscreenActivity", "Handling al_onPoststitialShow undefined");
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map<String, Object> map) {
        if ("com.applovin.render_process_gone".equals(intent.getAction()) && !this.aiY) {
            mo6831sN();
        } else if ("com.applovin.al_onPoststitialShow_undefined".equals(intent.getAction())) {
            mo6817rl();
        }
    }

    /* renamed from: a */
    protected void m6809a(Runnable runnable, long j2) {
        AppLovinSdkUtils.runOnUiThreadDelayed(runnable, j2, this.acG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.adview.activity.b.a$b */
    class b implements View.OnClickListener, AppLovinAdClickListener {
        private b() {
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd appLovinAd) {
            C1820x c1820x = AbstractC1489a.this.logger;
            if (C1820x.m10022Fn()) {
                AbstractC1489a.this.logger.m10033f("AppLovinFullscreenActivity", "Clicking through graphic");
            }
            C1804m.m9733a(AbstractC1489a.this.agC, appLovinAd);
            AbstractC1489a.this.agj.m8757JN();
            AbstractC1489a.this.aje++;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == AbstractC1489a.this.aiR && ((Boolean) AbstractC1489a.this.sdk.m9165a(C1709b.aNc)).booleanValue()) {
                AbstractC1489a.m6797c(AbstractC1489a.this);
                if (AbstractC1489a.this.aiL.m8558GL()) {
                    AbstractC1489a.this.m6814bu("javascript:al_onCloseButtonTapped(" + AbstractC1489a.this.ajb + "," + AbstractC1489a.this.ajd + "," + AbstractC1489a.this.aje + ");");
                }
                List<Integer> m8577Gf = AbstractC1489a.this.aiL.m8577Gf();
                C1820x c1820x = AbstractC1489a.this.logger;
                if (C1820x.m10022Fn()) {
                    AbstractC1489a.this.logger.m10033f("AppLovinFullscreenActivity", "Handling close button tap " + AbstractC1489a.this.ajb + " with multi close delay: " + m8577Gf);
                }
                if (m8577Gf != null && m8577Gf.size() > AbstractC1489a.this.ajb) {
                    AbstractC1489a.this.ajc.add(Long.valueOf(SystemClock.elapsedRealtime() - AbstractC1489a.this.aiV));
                    List<AbstractC1504j.a> m8579Gh = AbstractC1489a.this.aiL.m8579Gh();
                    if (m8579Gh != null && m8579Gh.size() > AbstractC1489a.this.ajb) {
                        AbstractC1489a.this.aiR.m7046b(m8579Gh.get(AbstractC1489a.this.ajb));
                    }
                    C1820x c1820x2 = AbstractC1489a.this.logger;
                    if (C1820x.m10022Fn()) {
                        AbstractC1489a.this.logger.m10033f("AppLovinFullscreenActivity", "Scheduling next close button with delay: " + m8577Gf.get(AbstractC1489a.this.ajb));
                    }
                    AbstractC1489a.this.aiR.setVisibility(8);
                    AbstractC1489a abstractC1489a = AbstractC1489a.this;
                    abstractC1489a.m6808a(abstractC1489a.aiR, m8577Gf.get(AbstractC1489a.this.ajb).intValue(), new Runnable() { // from class: com.applovin.impl.adview.activity.b.a$b$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC1489a.b.this.m6834sQ();
                        }
                    });
                    return;
                }
                AbstractC1489a.this.dismiss();
                return;
            }
            C1820x c1820x3 = AbstractC1489a.this.logger;
            if (C1820x.m10022Fn()) {
                AbstractC1489a.this.logger.m10036i("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: sQ */
        public /* synthetic */ void m6834sQ() {
            AbstractC1489a.this.aiV = SystemClock.elapsedRealtime();
        }
    }
}
