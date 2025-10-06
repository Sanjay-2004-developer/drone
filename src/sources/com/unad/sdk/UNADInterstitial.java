package com.unad.sdk;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdInterstitial;
import com.amazon.device.ads.DTBAdInterstitialListener;
import com.amazon.device.ads.DTBAdRequest;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.facebook.ads.InterstitialAd;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAd;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAdLoadCallback;
import com.mbridge.msdk.newinterstitial.out.MBNewInterstitialHandler;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.unad.sdk.dto.AdError;
import com.unad.sdk.dto.AdList;
import com.unad.sdk.dto.SourceVO;
import com.unad.sdk.util.IPSharedPreferencesUtil;
import java.util.ArrayList;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.InterstitialAdLoader;
import sg.bigo.ads.api.InterstitialAdRequest;

/* loaded from: classes4.dex */
public class UNADInterstitial extends C8706e {

    /* renamed from: b */
    private Context f24861b;

    /* renamed from: c */
    private AdList f24862c;

    /* renamed from: d */
    private AdViewListener f24863d;

    /* renamed from: g */
    private SourceVO f24866g;

    /* renamed from: i */
    private AdManagerInterstitialAd f24868i;

    /* renamed from: j */
    private InterstitialAd f24869j;

    /* renamed from: l */
    private MBNewInterstitialHandler f24871l;

    /* renamed from: n */
    private sg.bigo.ads.api.InterstitialAd f24873n;

    /* renamed from: o */
    private PAGInterstitialAd f24874o;

    /* renamed from: p */
    private DTBAdInterstitial f24875p;

    /* renamed from: a */
    private String f24860a = "";

    /* renamed from: e */
    private int f24864e = 1;

    /* renamed from: f */
    private boolean f24865f = true;

    /* renamed from: h */
    private ArrayList<SourceVO> f24867h = new ArrayList<>();

    /* renamed from: k */
    private boolean f24870k = false;

    /* renamed from: m */
    private boolean f24872m = true;

    /* renamed from: q */
    private boolean f24876q = false;

    public interface AdViewListener {
        void onAdClicked();

        void onAdClose();

        void onAdFailed(AdError adError);

        void onAdLoaded();

        void onAdOpen();
    }

    /* renamed from: com.unad.sdk.UNADInterstitial$a */
    class C8656a extends AdManagerInterstitialAdLoadCallback {

        /* renamed from: com.unad.sdk.UNADInterstitial$a$a */
        class a extends FullScreenContentCallback {
            a() {
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdClicked() {
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                uNADInterstitial.clickLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "google", "2");
                AdViewListener adViewListener = UNADInterstitial.this.f24863d;
                if (adViewListener != null) {
                    adViewListener.onAdClicked();
                }
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdDismissedFullScreenContent() {
                AdViewListener adViewListener = UNADInterstitial.this.f24863d;
                if (adViewListener != null) {
                    adViewListener.onAdClose();
                }
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                uNADInterstitial.f24868i = null;
                uNADInterstitial.f24870k = false;
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdFailedToShowFullScreenContent(com.google.android.gms.ads.AdError adError) {
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                uNADInterstitial.f24865f = false;
                uNADInterstitial.returnError("google", adError.getCode() + "", adError.getMessage());
                UNADInterstitial uNADInterstitial2 = UNADInterstitial.this;
                uNADInterstitial2.f24868i = null;
                uNADInterstitial2.f24870k = false;
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdImpression() {
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                uNADInterstitial.showLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "google", "2");
                AdViewListener adViewListener = UNADInterstitial.this.f24863d;
                if (adViewListener != null) {
                    adViewListener.onAdOpen();
                }
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdShowedFullScreenContent() {
            }
        }

        C8656a() {
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(AdManagerInterstitialAd adManagerInterstitialAd) {
            UNADInterstitial uNADInterstitial = UNADInterstitial.this;
            uNADInterstitial.loadSuccessLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "google", "2");
            UNADInterstitial uNADInterstitial2 = UNADInterstitial.this;
            uNADInterstitial2.f24868i = adManagerInterstitialAd;
            uNADInterstitial2.f24865f = true;
            adManagerInterstitialAd.setFullScreenContentCallback(new a());
            AdViewListener adViewListener = UNADInterstitial.this.f24863d;
            if (adViewListener != null) {
                adViewListener.onAdLoaded();
            }
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            if (UNADInterstitial.this.f24872m) {
                C8703b m29192a = C8703b.m29192a();
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                m29192a.m29201a(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "google#" + loadAdError.getMessage(), "2", "google");
            }
            UNADInterstitial uNADInterstitial2 = UNADInterstitial.this;
            uNADInterstitial2.f24865f = false;
            if (uNADInterstitial2.f24867h.size() > 0) {
                UNADInterstitial.this.reLoadAD();
                UNADInterstitial uNADInterstitial3 = UNADInterstitial.this;
                uNADInterstitial3.f24868i = null;
                uNADInterstitial3.f24870k = false;
                return;
            }
            UNADInterstitial.this.returnError("google", loadAdError.getCode() + "", loadAdError.getMessage() + "");
        }
    }

    /* renamed from: com.unad.sdk.UNADInterstitial$b */
    class C8657b implements DTBAdCallback {

        /* renamed from: com.unad.sdk.UNADInterstitial$b$a */
        class a implements DTBAdInterstitialListener {
            a() {
            }

            @Override // com.amazon.device.ads.DTBAdListener
            public void onAdClicked(View view) {
                AdViewListener adViewListener = UNADInterstitial.this.f24863d;
                if (adViewListener != null) {
                    adViewListener.onAdClicked();
                }
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                uNADInterstitial.clickLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "amazon", "2");
            }

            @Override // com.amazon.device.ads.DTBAdListener
            public void onAdClosed(View view) {
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                uNADInterstitial.f24876q = false;
                AdViewListener adViewListener = uNADInterstitial.f24863d;
                if (adViewListener != null) {
                    adViewListener.onAdClose();
                }
                UNADInterstitial uNADInterstitial2 = UNADInterstitial.this;
                uNADInterstitial2.f24870k = false;
                if (uNADInterstitial2.f24875p != null) {
                    uNADInterstitial2.f24875p = null;
                }
            }

            @Override // com.amazon.device.ads.DTBAdListener
            public void onAdFailed(View view) {
                UNADInterstitial.this.m29144a("amazon", "-1 ", "interstitial is onAdFailed amazon");
            }

            @Override // com.amazon.device.ads.DTBAdListener
            public void onAdLeftApplication(View view) {
            }

            @Override // com.amazon.device.ads.DTBAdListener
            public void onAdLoaded(View view) {
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                uNADInterstitial.f24876q = true;
                uNADInterstitial.loadSuccessLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "amazon", "2");
                AdViewListener adViewListener = UNADInterstitial.this.f24863d;
                if (adViewListener != null) {
                    adViewListener.onAdLoaded();
                }
            }

            @Override // com.amazon.device.ads.DTBAdListener
            public void onAdOpen(View view) {
            }

            @Override // com.amazon.device.ads.DTBAdListener
            public void onImpressionFired(View view) {
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                uNADInterstitial.showLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "amazon", "2");
                AdViewListener adViewListener = UNADInterstitial.this.f24863d;
                if (adViewListener != null) {
                    adViewListener.onAdOpen();
                }
            }
        }

        C8657b() {
        }

        /* renamed from: a */
        private void m29153a(DTBAdResponse dTBAdResponse) {
            UNADInterstitial.this.f24875p = new DTBAdInterstitial(UNADInterstitial.this.f24861b, new a());
            UNADInterstitial.this.f24875p.fetchAd(dTBAdResponse.getRenderingBundle());
        }

        @Override // com.amazon.device.ads.DTBAdCallback
        public void onFailure(com.amazon.device.ads.AdError adError) {
            UNADInterstitial.this.m29144a("amazon", adError.getCode() + "", adError.getMessage() + "");
        }

        @Override // com.amazon.device.ads.DTBAdCallback
        public void onSuccess(DTBAdResponse dTBAdResponse) {
            m29153a(dTBAdResponse);
        }
    }

    /* renamed from: com.unad.sdk.UNADInterstitial$c */
    class C8658c implements PAGInterstitialAdLoadListener {

        /* renamed from: com.unad.sdk.UNADInterstitial$c$a */
        class a implements PAGInterstitialAdInteractionListener {
            a() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdClicked() {
                AdViewListener adViewListener = UNADInterstitial.this.f24863d;
                if (adViewListener != null) {
                    adViewListener.onAdClicked();
                }
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                uNADInterstitial.clickLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "pangle", "2");
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdDismissed() {
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                if (uNADInterstitial.f24874o != null) {
                    uNADInterstitial.f24874o = null;
                }
                AdViewListener adViewListener = uNADInterstitial.f24863d;
                if (adViewListener != null) {
                    adViewListener.onAdClose();
                }
                UNADInterstitial.this.f24870k = false;
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdShowed() {
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                uNADInterstitial.showLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "pangle", "2");
                AdViewListener adViewListener = UNADInterstitial.this.f24863d;
                if (adViewListener != null) {
                    adViewListener.onAdOpen();
                }
            }
        }

        C8658c() {
        }

        /* renamed from: b */
        private void m29154b(PAGInterstitialAd pAGInterstitialAd) {
            pAGInterstitialAd.setAdInteractionListener(new a());
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            UNADInterstitial uNADInterstitial = UNADInterstitial.this;
            uNADInterstitial.loadSuccessLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "pangle", "2");
            UNADInterstitial.this.f24874o = pAGInterstitialAd;
            m29154b(pAGInterstitialAd);
            AdViewListener adViewListener = UNADInterstitial.this.f24863d;
            if (adViewListener != null) {
                adViewListener.onAdLoaded();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC2754b
        public void onError(int i2, String str) {
            if (UNADInterstitial.this.f24872m) {
                C8703b m29192a = C8703b.m29192a();
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                m29192a.m29201a(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "pangle#" + str, "2", "pangle");
            }
            UNADInterstitial uNADInterstitial2 = UNADInterstitial.this;
            uNADInterstitial2.f24865f = false;
            if (uNADInterstitial2.f24867h.size() > 0) {
                UNADInterstitial.this.reLoadAD();
                UNADInterstitial uNADInterstitial3 = UNADInterstitial.this;
                uNADInterstitial3.f24868i = null;
                uNADInterstitial3.f24870k = false;
                return;
            }
            UNADInterstitial.this.returnError("pangle", "-1", str + "");
        }
    }

    /* renamed from: com.unad.sdk.UNADInterstitial$d */
    class C8659d implements AdLoadListener<sg.bigo.ads.api.InterstitialAd> {

        /* renamed from: com.unad.sdk.UNADInterstitial$d$a */
        class a implements AdInteractionListener {
            a() {
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdClicked() {
                AdViewListener adViewListener = UNADInterstitial.this.f24863d;
                if (adViewListener != null) {
                    adViewListener.onAdClicked();
                }
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                uNADInterstitial.clickLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "bigo", "2");
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdClosed() {
                sg.bigo.ads.api.InterstitialAd interstitialAd = UNADInterstitial.this.f24873n;
                if (interstitialAd != null) {
                    interstitialAd.destroy();
                    UNADInterstitial.this.f24873n = null;
                }
                AdViewListener adViewListener = UNADInterstitial.this.f24863d;
                if (adViewListener != null) {
                    adViewListener.onAdClose();
                }
                UNADInterstitial.this.f24870k = false;
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdError(sg.bigo.ads.api.AdError adError) {
                UNADInterstitial.this.returnError("bigo", "-1", adError.getMessage() + "");
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdImpression() {
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                uNADInterstitial.showLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "bigo", "2");
                AdViewListener adViewListener = UNADInterstitial.this.f24863d;
                if (adViewListener != null) {
                    adViewListener.onAdOpen();
                }
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdOpened() {
            }
        }

        C8659d() {
        }

        /* renamed from: a */
        private void m29156a(sg.bigo.ads.api.InterstitialAd interstitialAd) {
            interstitialAd.setAdInteractionListener(new a());
        }

        @Override // sg.bigo.ads.api.AdLoadListener
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(sg.bigo.ads.api.InterstitialAd interstitialAd) {
            UNADInterstitial uNADInterstitial = UNADInterstitial.this;
            uNADInterstitial.loadSuccessLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "bigo", "2");
            UNADInterstitial.this.f24873n = interstitialAd;
            m29156a(interstitialAd);
            AdViewListener adViewListener = UNADInterstitial.this.f24863d;
            if (adViewListener != null) {
                adViewListener.onAdLoaded();
            }
        }

        @Override // sg.bigo.ads.api.AdLoadListener
        public void onError(sg.bigo.ads.api.AdError adError) {
            if (UNADInterstitial.this.f24872m) {
                C8703b m29192a = C8703b.m29192a();
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                m29192a.m29201a(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "bigo#" + adError.getMessage(), "2", "bigo");
            }
            UNADInterstitial uNADInterstitial2 = UNADInterstitial.this;
            uNADInterstitial2.f24865f = false;
            if (uNADInterstitial2.f24867h.size() > 0) {
                UNADInterstitial.this.reLoadAD();
                UNADInterstitial uNADInterstitial3 = UNADInterstitial.this;
                uNADInterstitial3.f24868i = null;
                uNADInterstitial3.f24870k = false;
                return;
            }
            UNADInterstitial.this.returnError("bigo", "-1", adError.getMessage() + "");
        }
    }

    /* renamed from: com.unad.sdk.UNADInterstitial$e */
    class C8660e implements NewInterstitialListener {
        C8660e() {
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onAdClicked(MBridgeIds mBridgeIds) {
            AdViewListener adViewListener = UNADInterstitial.this.f24863d;
            if (adViewListener != null) {
                adViewListener.onAdClicked();
            }
            UNADInterstitial uNADInterstitial = UNADInterstitial.this;
            uNADInterstitial.clickLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "mintegral", "2");
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
            AdViewListener adViewListener = UNADInterstitial.this.f24863d;
            if (adViewListener != null) {
                adViewListener.onAdClose();
            }
            UNADInterstitial.this.f24870k = false;
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onAdCloseWithNIReward(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onAdShow(MBridgeIds mBridgeIds) {
            UNADInterstitial uNADInterstitial = UNADInterstitial.this;
            uNADInterstitial.showLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "mintegral", "2");
            AdViewListener adViewListener = UNADInterstitial.this.f24863d;
            if (adViewListener != null) {
                adViewListener.onAdOpen();
            }
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onEndcardShow(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onLoadCampaignSuccess(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onResourceLoadFail(MBridgeIds mBridgeIds, String str) {
            if (UNADInterstitial.this.f24872m) {
                C8703b m29192a = C8703b.m29192a();
                UNADInterstitial uNADInterstitial = UNADInterstitial.this;
                m29192a.m29201a(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "mintegral#" + str, "2", "mintegral");
            }
            UNADInterstitial uNADInterstitial2 = UNADInterstitial.this;
            uNADInterstitial2.f24865f = false;
            if (uNADInterstitial2.f24867h.size() > 0) {
                UNADInterstitial.this.reLoadAD();
                UNADInterstitial uNADInterstitial3 = UNADInterstitial.this;
                uNADInterstitial3.f24868i = null;
                uNADInterstitial3.f24870k = false;
                return;
            }
            UNADInterstitial.this.returnError("mintegral", "-1", str + "");
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onResourceLoadSuccess(MBridgeIds mBridgeIds) {
            UNADInterstitial uNADInterstitial = UNADInterstitial.this;
            uNADInterstitial.loadSuccessLogs(uNADInterstitial.f24861b, uNADInterstitial.f24860a, "mintegral", "2");
            AdViewListener adViewListener = UNADInterstitial.this.f24863d;
            if (adViewListener != null) {
                adViewListener.onAdLoaded();
            }
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onShowFail(MBridgeIds mBridgeIds, String str) {
            UNADInterstitial.this.returnError("mintegral", "-1", str + "");
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onVideoComplete(MBridgeIds mBridgeIds) {
        }
    }

    public UNADInterstitial(Context context) {
        this.f24861b = context;
    }

    /* renamed from: a */
    private void m29142a(Activity activity) {
        sg.bigo.ads.api.InterstitialAd interstitialAd = this.f24873n;
        if (interstitialAd == null || interstitialAd.isExpired()) {
            returnError("unadsdk", "A005", this.f24861b.getString(C8638R.string.unad_A005));
        } else {
            this.f24873n.show();
        }
    }

    /* renamed from: b */
    private void m29145b(Activity activity) {
        MBNewInterstitialHandler mBNewInterstitialHandler = this.f24871l;
        if (mBNewInterstitialHandler == null || !mBNewInterstitialHandler.isReady()) {
            returnError("unadsdk", "A005", this.f24861b.getString(C8638R.string.unad_A005));
        } else {
            this.f24871l.show();
        }
    }

    /* renamed from: c */
    private void m29147c(Activity activity) {
        AdManagerInterstitialAd adManagerInterstitialAd = this.f24868i;
        if (adManagerInterstitialAd != null) {
            adManagerInterstitialAd.show(activity);
        } else {
            returnError("unadsdk", "A005", this.f24861b.getString(C8638R.string.unad_A005));
        }
    }

    /* renamed from: d */
    private void m29149d(Activity activity) {
        PAGInterstitialAd pAGInterstitialAd = this.f24874o;
        if (pAGInterstitialAd != null) {
            pAGInterstitialAd.show(activity);
        } else {
            returnError("unadsdk", "A005", this.f24861b.getString(C8638R.string.unad_A005));
        }
    }

    /* renamed from: e */
    private void m29151e(String str) {
        if (str == null) {
            returnError("unadsdk", "-1", "adid is null");
            return;
        }
        if (!UNAD.PANGLE_INIT_BOOLEAN) {
            reLoadAD();
            return;
        }
        this.f24864e = 4;
        requestLogs(this.f24861b, this.f24860a, "pangle", "2");
        this.f24874o = null;
        PAGInterstitialAd.loadAd(str, new PAGInterstitialRequest(), new C8658c());
    }

    private void loadAdGoAd() {
        if (this.f24860a == null) {
            returnError("unadsdk", "A001", this.f24861b.getString(C8638R.string.unad_A001) + "");
            return;
        }
        AdInfo adInfo = C8701a.f24967b;
        if (!UNAD.isInitSuccess() || adInfo == null || adInfo.getAdUnits() == null || adInfo.getAdUnits().size() <= 0 || !"0".equals(adInfo.getStatus())) {
            returnError("unadsdk", "A002", this.f24861b.getString(C8638R.string.unad_A002) + "");
            return;
        }
        for (AdList adList : adInfo.getAdUnits()) {
            if ("Interstitial".equals(adList.getType()) && this.f24860a.equals(adList.getAdUnitId())) {
                this.f24862c = adList;
            }
        }
        AdList adList2 = this.f24862c;
        if (adList2 == null) {
            returnError("unadsdk", "A003", this.f24861b.getString(C8638R.string.unad_A003) + "");
            return;
        }
        if (!adList2.isEnable()) {
            returnError("unadsdk", "A004", this.f24861b.getString(C8638R.string.unad_A004) + "");
            return;
        }
        Context context = this.f24861b;
        if (context == null) {
            returnError("unadsdk", "A001", "context is null");
            return;
        }
        if (context != null && this.f24862c.getCountrys() != null && this.f24862c.getCountrys().length() > 0) {
            if (!this.f24862c.getCountrys().contains((this.f24861b.getResources().getConfiguration().locale.getCountry() + "").toUpperCase())) {
                if (UNAD.ISOPENTAG) {
                    Log.i("UNAD_SDK", "not font country code");
                }
                returnError("unadsdk", "A006", this.f24861b.getString(C8638R.string.unad_A006) + "");
                return;
            }
        }
        if (this.f24862c.getAdSource() == null || this.f24862c.getAdSource().isEmpty()) {
            returnError("unadsdk", "A003", this.f24861b.getString(C8638R.string.unad_A003));
            return;
        }
        for (int i2 = 0; i2 < this.f24862c.getAdSource().size(); i2++) {
            if (this.f24862c.getAdSource().get(i2) != null) {
                this.f24862c.getAdSource().get(i2).setIndex(i2);
            }
        }
        try {
            this.f24872m = this.f24862c.isOpenLogs();
        } catch (Exception unused) {
        }
        int parseInt = Integer.parseInt(new IPSharedPreferencesUtil(this.f24861b).m29227b("intersititial_index", "0"));
        int i3 = C8708g.m29222a(this.f24862c, parseInt) ? 0 : parseInt;
        SourceVO m29220a = C8708g.m29220a(this.f24862c, i3, this.f24861b);
        this.f24866g = m29220a;
        if (m29220a == null) {
            returnError("unadsdk", "A003", this.f24861b.getString(C8638R.string.unad_A003));
            return;
        }
        if (this.f24867h.size() <= 0) {
            this.f24867h = C8708g.m29221a(this.f24862c, this.f24866g);
        }
        sdkLoadAd();
        saveLoadType((i3 + 1) + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reLoadAD() {
        int size = this.f24867h.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            if (this.f24866g.getIndex() == this.f24867h.get(size).getIndex()) {
                this.f24867h.remove(size);
                break;
            }
            size--;
        }
        if (this.f24867h.size() > 0) {
            this.f24866g = this.f24867h.get(0);
            this.f24867h.remove(0);
            sdkLoadAd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void returnError(String str, String str2, String str3) {
        this.f24870k = false;
        String str4 = str + "#" + str2 + "#" + str3;
        if (this.f24872m) {
            C8703b.m29192a().m29201a(this.f24861b, this.f24860a, str4, "2", str);
        }
        AdViewListener adViewListener = this.f24863d;
        if (adViewListener != null) {
            adViewListener.onAdFailed(new AdError(str2, str3));
        }
    }

    private void saveLoadType(String str) {
        if (this.f24861b == null) {
            return;
        }
        new IPSharedPreferencesUtil(this.f24861b.getApplicationContext()).m29226a("intersititial_index", str);
    }

    private void sdkLoadAd() {
        if ("google".equals(this.f24866g.getSource())) {
            m29148c(this.f24866g.getId());
            return;
        }
        if ("mintegral".equals(this.f24866g.getSource())) {
            m29150d(this.f24866g.getId());
            return;
        }
        if ("bigo".equals(this.f24866g.getSource())) {
            m29146b(this.f24866g.getId());
            return;
        }
        if ("pangle".equals(this.f24866g.getSource())) {
            m29151e(this.f24866g.getId());
            return;
        }
        if ("amazon".equals(this.f24866g.getSource())) {
            m29143a(this.f24866g.getId());
            return;
        }
        if (this.f24872m) {
            C8703b.m29192a().m29201a(this.f24861b, this.f24860a, "unadsdk# ad type error", "2", "unadsdk");
        }
        this.f24865f = false;
        this.f24868i = null;
        this.f24870k = false;
        ArrayList<SourceVO> arrayList = this.f24867h;
        if (arrayList == null || arrayList.size() != 0) {
            reLoadAD();
        } else {
            returnError("unadsdk", "-1", "type error ad timed out");
        }
    }

    public void destroy() {
        sg.bigo.ads.api.InterstitialAd interstitialAd = this.f24873n;
        if (interstitialAd != null) {
            interstitialAd.destroy();
        }
        InterstitialAd interstitialAd2 = this.f24869j;
        if (interstitialAd2 != null) {
            interstitialAd2.destroy();
        }
    }

    public boolean isLoaded() {
        int i2 = this.f24864e;
        if (i2 == 1) {
            return this.f24865f;
        }
        if (i2 == 2) {
            return this.f24871l.isReady();
        }
        if (i2 != 3) {
            return i2 == 4 ? this.f24874o != null : i2 == 5 && this.f24875p != null && this.f24876q;
        }
        sg.bigo.ads.api.InterstitialAd interstitialAd = this.f24873n;
        return (interstitialAd == null || interstitialAd.isExpired()) ? false : true;
    }

    public void loadAd() {
        C8701a.m29184a(this.f24861b);
        if (this.f24870k) {
            Log.i("UNAD_SDK", "已经加载不能重复加载");
            return;
        }
        clearSatus();
        this.f24870k = true;
        this.f24865f = false;
        loadAdGoAd();
    }

    public void setAdUnitId(String str) {
        this.f24860a = str;
    }

    public void setAdViewListener(AdViewListener adViewListener) {
        this.f24863d = adViewListener;
    }

    public void show(Activity activity) {
        this.f24870k = false;
        int i2 = this.f24864e;
        if (1 == i2) {
            m29147c(activity);
            return;
        }
        if (2 == i2) {
            m29145b(activity);
            return;
        }
        if (3 == i2) {
            m29142a(activity);
        } else if (4 == i2) {
            m29149d(activity);
        } else if (5 == i2) {
            m29141a();
        }
    }

    /* renamed from: a */
    private void m29141a() {
        DTBAdInterstitial dTBAdInterstitial = this.f24875p;
        if (dTBAdInterstitial != null && this.f24876q) {
            dTBAdInterstitial.show();
        } else {
            returnError("unadsdk", "A005", this.f24861b.getString(C8638R.string.unad_A005));
        }
    }

    /* renamed from: b */
    private void m29146b(String str) {
        if (str == null) {
            returnError("unadsdk", "-1", "adid is null");
            return;
        }
        if (!UNAD.BIGO_INIT_BOOLEAN) {
            reLoadAD();
            return;
        }
        this.f24864e = 3;
        requestLogs(this.f24861b, this.f24860a, "bigo", "2");
        new InterstitialAdLoader.Builder().withAdLoadListener((AdLoadListener<sg.bigo.ads.api.InterstitialAd>) new C8659d()).build().loadAd((InterstitialAdLoader) new InterstitialAdRequest.Builder().withSlotId(str).build());
    }

    /* renamed from: d */
    private void m29150d(String str) {
        if (str == null) {
            returnError("unadsdk", "-1", "adid is null");
            return;
        }
        if (!(str + "").contains("#")) {
            returnError("unadsdk", "-1", "mintegral id is exception");
            return;
        }
        String str2 = str.split("#")[0];
        String str3 = str.split("#")[1];
        this.f24864e = 2;
        requestLogs(this.f24861b, this.f24860a, "mintegral", "2");
        MBNewInterstitialHandler mBNewInterstitialHandler = new MBNewInterstitialHandler(this.f24861b, str2, str3);
        this.f24871l = mBNewInterstitialHandler;
        mBNewInterstitialHandler.playVideoMute(1);
        this.f24871l.setInterstitialVideoListener(new C8660e());
        this.f24871l.load();
    }

    /* renamed from: c */
    private void m29148c(String str) {
        this.f24864e = 1;
        requestLogs(this.f24861b, this.f24860a, "google", "2");
        AdManagerInterstitialAd.load(this.f24861b, str, new AdManagerAdRequest.Builder().build(), new C8656a());
    }

    /* renamed from: a */
    private void m29143a(String str) {
        AdInfo adInfo;
        if (str != null && (adInfo = C8701a.f24967b) != null && adInfo.getAmazon() != null && C8701a.f24967b.getAmazon().length() != 0) {
            this.f24864e = 5;
            requestLogs(this.f24861b, this.f24860a, "amazon", "2");
            this.f24876q = false;
            DTBAdRequest dTBAdRequest = new DTBAdRequest();
            dTBAdRequest.setSizes(new DTBAdSize.DTBInterstitialAdSize(str));
            dTBAdRequest.loadAd(new C8657b());
            return;
        }
        m29144a("amazon", "-1", "adid is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29144a(String str, String str2, String str3) {
        if (this.f24872m) {
            C8703b.m29192a().m29201a(this.f24861b, this.f24860a, str + "#" + str3, "2", str);
        }
        this.f24865f = false;
        if (this.f24867h.size() <= 0) {
            returnError(str, str2, str3);
            return;
        }
        reLoadAD();
        this.f24868i = null;
        this.f24870k = false;
    }

    private UNADInterstitial() {
    }
}
