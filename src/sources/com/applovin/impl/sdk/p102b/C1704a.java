package com.applovin.impl.sdk.p102b;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p101ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p101ad.C1695f;
import com.applovin.impl.sdk.p101ad.InterfaceC1697h;
import com.applovin.impl.sdk.p102b.C1704a;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.p105e.C1725ac;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.p105e.C1749x;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.impl.sdk.b.a */
/* loaded from: classes.dex */
public class C1704a {
    private AppLovinAd aIN;
    private SoftReference<AppLovinAdLoadListener> aIO;
    private volatile String aIQ;
    protected final AppLovinAdServiceImpl age;
    private String agi;
    protected final C1760n sdk;
    public final Map<String, Object> agg = Collections.synchronizedMap(new HashMap());
    private final Object aIP = new Object();
    private volatile boolean aIR = false;

    public C1704a(String str, AppLovinSdk appLovinSdk) {
        this.sdk = appLovinSdk.m10095a();
        this.age = (AppLovinAdServiceImpl) appLovinSdk.getAdService();
        this.agi = str;
    }

    public void preload(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("IncentivizedAdController", "User requested preload of incentivized ad...");
        }
        this.aIO = new SoftReference<>(appLovinAdLoadListener);
        if (m8679Js()) {
            C1820x.m10024H("IncentivizedAdController", "Attempted to call preloadAndNotify: while an ad was already loaded or currently being played. Do not call preloadAndNotify: again until the last ad has been closed (adHidden).");
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.adReceived(this.aIN);
                return;
            }
            return;
        }
        m8675b(new a(appLovinAdLoadListener));
    }

    /* renamed from: Js */
    public boolean m8679Js() {
        return this.aIN != null;
    }

    /* renamed from: a */
    public void m8680a(AppLovinAd appLovinAd, Context context, String str, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        if (appLovinAdRewardListener == null) {
            appLovinAdRewardListener = m8662Jv();
        }
        m8670a(appLovinAd, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
    }

    public void show(AppLovinAd appLovinAd, ViewGroup viewGroup, Lifecycle lifecycle, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        m8671a(appLovinAd, viewGroup, lifecycle, context, appLovinAdRewardListener == null ? m8662Jv() : appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
    }

    /* renamed from: Jt */
    private void m8660Jt() {
        AppLovinAdLoadListener appLovinAdLoadListener;
        SoftReference<AppLovinAdLoadListener> softReference = this.aIO;
        if (softReference == null || (appLovinAdLoadListener = softReference.get()) == null) {
            return;
        }
        appLovinAdLoadListener.failedToReceiveAd(AppLovinErrorCodes.INCENTIVIZED_NO_AD_PRELOADED);
    }

    /* renamed from: b */
    private void m8675b(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.age.loadNextIncentivizedAd(this.agi, appLovinAdLoadListener);
    }

    /* renamed from: a */
    private void m8670a(AppLovinAd appLovinAd, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAdImpl appLovinAdImpl;
        if (appLovinAd != null) {
            appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
        } else {
            appLovinAdImpl = (AppLovinAdImpl) this.aIN;
        }
        AppLovinAdImpl appLovinAdImpl2 = appLovinAdImpl;
        if (appLovinAdImpl2 != null) {
            m8665a(appLovinAdImpl2, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
        } else {
            C1820x.m10024H("IncentivizedAdController", "Skipping incentivized video playback: user attempted to play an incentivized video before one was preloaded.");
            m8660Jt();
        }
    }

    /* renamed from: a */
    private void m8671a(AppLovinAd appLovinAd, ViewGroup viewGroup, Lifecycle lifecycle, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAdImpl appLovinAdImpl;
        if (appLovinAd != null) {
            appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
        } else {
            appLovinAdImpl = (AppLovinAdImpl) this.aIN;
        }
        if (appLovinAdImpl != null) {
            m8666a(appLovinAdImpl, viewGroup, lifecycle, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
        } else {
            C1820x.m10024H("IncentivizedAdController", "Skipping incentivized video playback: user attempted to play an incentivized video before one was preloaded.");
            m8660Jt();
        }
    }

    /* renamed from: a */
    private void m8667a(AbstractC1694e abstractC1694e, AppLovinAdRewardListener appLovinAdRewardListener) {
        this.sdk.m9106BO().m8929a(new C1725ac(abstractC1694e, appLovinAdRewardListener, this.sdk), C1742q.b.REWARD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ju */
    public String m8661Ju() {
        String str;
        synchronized (this.aIP) {
            str = this.aIQ;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dm */
    public void m8677dm(String str) {
        synchronized (this.aIP) {
            this.aIQ = str;
        }
    }

    public String getZoneId() {
        return this.agi;
    }

    public void setExtraInfo(String str, Object obj) {
        this.agg.put(str, obj);
    }

    /* renamed from: a */
    private void m8665a(AppLovinAdImpl appLovinAdImpl, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        b bVar = new b(appLovinAdImpl, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
        AppLovinAd m9901a = AbstractC1812u.m9901a((AppLovinAd) appLovinAdImpl, this.sdk);
        String m8664a = m8664a(m9901a, appLovinAdImpl);
        if (StringUtils.isValidString(m8664a)) {
            m8672a(appLovinAdImpl, m8664a, bVar, bVar);
            return;
        }
        AppLovinInterstitialAdDialog create = AppLovinInterstitialAd.create(this.sdk.getWrappingSdk(), context);
        for (String str : this.agg.keySet()) {
            create.setExtraInfo(str, this.agg.get(str));
        }
        create.setAdDisplayListener(bVar);
        create.setAdVideoPlaybackListener(bVar);
        create.setAdClickListener(bVar);
        create.showAndRender(m9901a);
        m8667a((AbstractC1694e) m9901a, bVar);
    }

    /* renamed from: a */
    private void m8666a(AppLovinAdImpl appLovinAdImpl, ViewGroup viewGroup, Lifecycle lifecycle, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        b bVar = new b(appLovinAdImpl, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
        AppLovinAd m9901a = AbstractC1812u.m9901a((AppLovinAd) appLovinAdImpl, this.sdk);
        String m8664a = m8664a(m9901a, appLovinAdImpl);
        if (StringUtils.isValidString(m8664a)) {
            m8672a(appLovinAdImpl, m8664a, bVar, bVar);
            return;
        }
        AppLovinInterstitialAdDialog create = AppLovinInterstitialAd.create(this.sdk.getWrappingSdk(), context);
        for (String str : this.agg.keySet()) {
            create.setExtraInfo(str, this.agg.get(str));
        }
        create.setAdDisplayListener(bVar);
        create.setAdVideoPlaybackListener(bVar);
        create.setAdClickListener(bVar);
        create.showAndRender(m9901a, viewGroup, lifecycle);
        m8667a((AbstractC1694e) m9901a, bVar);
    }

    /* renamed from: a */
    private String m8664a(AppLovinAd appLovinAd, AppLovinAd appLovinAd2) {
        if (appLovinAd == null) {
            C1820x.m10024H("IncentivizedAdController", "Unable to retrieve the loaded ad. This can occur when attempting to show an expired ad.: " + appLovinAd2);
            return "Unable to retrieve the loaded ad. This can occur when attempting to show an expired ad.";
        }
        if (appLovinAd2.getType() == AppLovinAdType.INCENTIVIZED || appLovinAd2.getType() == AppLovinAdType.AUTO_INCENTIVIZED) {
            return null;
        }
        C1820x.m10024H("IncentivizedAdController", "Attempting to display ad with invalid ad type: " + appLovinAd2.getType());
        return "Attempting to display ad with invalid ad type";
    }

    /* renamed from: a */
    private void m8672a(AppLovinAd appLovinAd, String str, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, InterfaceC1697h interfaceC1697h) {
        this.sdk.m9109BR().m8783a(C1719f.aTd);
        C1804m.m9739a(appLovinAdVideoPlaybackListener, appLovinAd, 0.0d, false);
        C1804m.m9735a(interfaceC1697h, str);
    }

    /* renamed from: com.applovin.impl.sdk.b.a$b */
    private class b implements InterfaceC1697h, AppLovinAdClickListener, AppLovinAdRewardListener, AppLovinAdVideoPlaybackListener {
        private final AppLovinAd aIU;
        private final AppLovinAdDisplayListener aIV;
        private final AppLovinAdClickListener aIW;
        private final AppLovinAdVideoPlaybackListener aIX;
        private final AppLovinAdRewardListener aIY;

        private b(AppLovinAd appLovinAd, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
            this.aIU = appLovinAd;
            this.aIV = appLovinAdDisplayListener;
            this.aIW = appLovinAdClickListener;
            this.aIX = appLovinAdVideoPlaybackListener;
            this.aIY = appLovinAdRewardListener;
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adDisplayed(AppLovinAd appLovinAd) {
            C1804m.m9734a(this.aIV, appLovinAd);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.applovin.sdk.AppLovinAd] */
        /* JADX WARN: Type inference failed for: r0v5, types: [com.applovin.sdk.AppLovinAd] */
        @Override // com.applovin.impl.sdk.p101ad.InterfaceC1697h
        public void onAdDisplayFailed(String str) {
            String str2;
            ?? r0 = this.aIU;
            boolean z = r0 instanceof C1695f;
            AbstractC1694e abstractC1694e = r0;
            if (z) {
                abstractC1694e = ((C1695f) r0).m8637HB();
            }
            boolean z2 = this.aIV instanceof InterfaceC1697h;
            if (abstractC1694e instanceof AbstractC1694e) {
                m8682f(abstractC1694e);
            } else {
                if (abstractC1694e == null) {
                    str2 = "null/expired ad";
                } else {
                    str2 = "invalid ad of type: " + abstractC1694e;
                }
                C1704a.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1820x m9105BN = C1704a.this.sdk.m9105BN();
                    StringBuilder sb = new StringBuilder("Received `");
                    sb.append(z2 ? "adDisplayFailed" : "adHidden");
                    sb.append("` callback for ");
                    sb.append(str2);
                    m9105BN.m10036i("IncentivizedAdController", sb.toString());
                }
            }
            C1704a.this.m8678f(abstractC1694e);
            if (z2) {
                C1804m.m9735a(this.aIV, str);
            } else {
                C1804m.m9762b(this.aIV, this.aIU);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adHidden(AppLovinAd appLovinAd) {
            String str;
            AppLovinAd m8637HB = appLovinAd instanceof C1695f ? ((C1695f) appLovinAd).m8637HB() : appLovinAd;
            if (m8637HB instanceof AbstractC1694e) {
                m8682f((AbstractC1694e) m8637HB);
            } else {
                if (m8637HB == null) {
                    str = "null/expired ad";
                } else {
                    str = "invalid ad of type: " + m8637HB;
                }
                C1704a.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1704a.this.sdk.m9105BN().m10036i("IncentivizedAdController", "Received `adHidden` callback for " + str);
                }
            }
            C1704a.this.m8678f(m8637HB);
            C1704a.this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                C1704a.this.sdk.m9105BN().m10033f("IncentivizedAdController", "Notifying listener of rewarded ad dismissal");
            }
            C1804m.m9762b(this.aIV, appLovinAd);
        }

        /* renamed from: f */
        private void m8682f(AbstractC1694e abstractC1694e) {
            String str;
            int i2;
            C1704a.this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                C1704a.this.sdk.m9105BN().m10033f("IncentivizedAdController", "Finishing direct ad...");
            }
            String m8661Ju = C1704a.this.m8661Ju();
            if (!StringUtils.isValidString(m8661Ju) || !C1704a.this.aIR) {
                C1704a.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1704a.this.sdk.m9105BN().m10036i("IncentivizedAdController", "Invalid reward state - result: " + m8661Ju + " and wasFullyEngaged: " + C1704a.this.aIR);
                }
                C1704a.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1704a.this.sdk.m9105BN().m10033f("IncentivizedAdController", "Cancelling any incoming reward requests for this ad");
                }
                abstractC1694e.m8633yg();
                if (C1704a.this.aIR) {
                    C1704a.this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        C1704a.this.sdk.m9105BN().m10036i("IncentivizedAdController", "User close the ad after fully watching but reward validation task did not return on time");
                    }
                    str = "network_timeout";
                    i2 = AppLovinErrorCodes.INCENTIVIZED_SERVER_TIMEOUT;
                } else {
                    C1704a.this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        C1704a.this.sdk.m9105BN().m10036i("IncentivizedAdController", "User close the ad prematurely");
                    }
                    str = "user_closed_video";
                    i2 = AppLovinErrorCodes.INCENTIVIZED_USER_CLOSED_VIDEO;
                }
                abstractC1694e.m8623a(C1706c.m8694dn(str));
                C1704a.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1704a.this.sdk.m9105BN().m10033f("IncentivizedAdController", "Notifying listener of reward validation failure");
                }
                C1804m.m9736a(this.aIY, abstractC1694e, i2);
            }
            if (abstractC1694e.m8569GW().getAndSet(true)) {
                return;
            }
            C1704a.this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                C1704a.this.sdk.m9105BN().m10033f("IncentivizedAdController", "Scheduling report rewarded ad...");
            }
            C1704a.this.sdk.m9106BO().m8929a(new C1749x(abstractC1694e, C1704a.this.sdk), C1742q.b.REWARD);
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd appLovinAd) {
            C1804m.m9733a(this.aIW, appLovinAd);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackBegan(AppLovinAd appLovinAd) {
            C1804m.m9738a(this.aIX, appLovinAd);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackEnded(AppLovinAd appLovinAd, double d2, boolean z) {
            C1804m.m9739a(this.aIX, appLovinAd, d2, z);
            C1704a.this.aIR = z;
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userRewardVerified(AppLovinAd appLovinAd, Map<String, String> map) {
            C1704a.this.m8677dm("accepted");
            C1804m.m9737a(this.aIY, appLovinAd, map);
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userOverQuota(AppLovinAd appLovinAd, Map<String, String> map) {
            C1704a.this.m8677dm("quota_exceeded");
            C1804m.m9765b(this.aIY, appLovinAd, map);
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userRewardRejected(AppLovinAd appLovinAd, Map<String, String> map) {
            C1704a.this.m8677dm("rejected");
            C1804m.m9779c(this.aIY, appLovinAd, map);
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void validationRequestFailed(AppLovinAd appLovinAd, int i2) {
            C1704a.this.m8677dm("network_timeout");
            C1804m.m9736a(this.aIY, appLovinAd, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m8678f(AppLovinAd appLovinAd) {
        AppLovinAd appLovinAd2 = this.aIN;
        if (appLovinAd2 == null) {
            return;
        }
        if (!(appLovinAd2 instanceof C1695f)) {
            if (appLovinAd == appLovinAd2) {
                this.aIN = null;
            }
        } else {
            C1695f c1695f = (C1695f) appLovinAd2;
            if (c1695f.m8637HB() == null || appLovinAd == c1695f.m8637HB()) {
                this.aIN = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.sdk.b.a$a */
    class a implements AppLovinAdLoadListener {
        private final AppLovinAdLoadListener aIT;

        a(AppLovinAdLoadListener appLovinAdLoadListener) {
            this.aIT = appLovinAdLoadListener;
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(final AppLovinAd appLovinAd) {
            C1704a.this.aIN = appLovinAd;
            if (this.aIT != null) {
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.b.a$a$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1704a.a.this.m31805lambda$adReceived$0$comapplovinimplsdkba$a(appLovinAd);
                    }
                });
            }
        }

        /* renamed from: lambda$adReceived$0$com-applovin-impl-sdk-b-a$a, reason: not valid java name */
        /* synthetic */ void m31805lambda$adReceived$0$comapplovinimplsdkba$a(AppLovinAd appLovinAd) {
            try {
                this.aIT.adReceived(appLovinAd);
            } catch (Throwable th) {
                C1820x.m10027e("AppLovinIncentivizedInterstitial", "Unable to notify ad listener about a newly loaded ad", th);
                C1704a.this.sdk.m9156Cs().m9562d("IncentivizedAdController", "adLoaded", th);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(final int i2) {
            if (this.aIT != null) {
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.b.a$a$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1704a.a.this.m8681gN(i2);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: gN */
        public /* synthetic */ void m8681gN(int i2) {
            try {
                this.aIT.failedToReceiveAd(i2);
            } catch (Throwable th) {
                C1820x.m10027e("AppLovinIncentivizedInterstitial", "Unable to notify listener about ad load failure", th);
                C1704a.this.sdk.m9156Cs().m9562d("IncentivizedAdController", "adLoadFailed", th);
            }
        }
    }

    /* renamed from: Jv */
    private AppLovinAdRewardListener m8662Jv() {
        return new AppLovinAdRewardListener() { // from class: com.applovin.impl.sdk.b.a.1
            @Override // com.applovin.sdk.AppLovinAdRewardListener
            public void userRewardVerified(AppLovinAd appLovinAd, Map<String, String> map) {
                C1704a.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1704a.this.sdk.m9105BN().m10033f("IncentivizedAdController", "Reward validated: " + map);
                }
            }

            @Override // com.applovin.sdk.AppLovinAdRewardListener
            public void userOverQuota(AppLovinAd appLovinAd, Map<String, String> map) {
                C1704a.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1704a.this.sdk.m9105BN().m10036i("IncentivizedAdController", "User over quota: " + map);
                }
            }

            @Override // com.applovin.sdk.AppLovinAdRewardListener
            public void userRewardRejected(AppLovinAd appLovinAd, Map<String, String> map) {
                C1704a.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1704a.this.sdk.m9105BN().m10036i("IncentivizedAdController", "Reward rejected: " + map);
                }
            }

            @Override // com.applovin.sdk.AppLovinAdRewardListener
            public void validationRequestFailed(AppLovinAd appLovinAd, int i2) {
                C1704a.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1704a.this.sdk.m9105BN().m10036i("IncentivizedAdController", "Reward validation failed: " + i2);
                }
            }
        };
    }
}
