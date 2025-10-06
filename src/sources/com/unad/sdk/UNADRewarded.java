package com.unad.sdk;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.RewardedVideoListener;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.out.RewardVideoListener;
import com.unad.sdk.dto.AdError;
import com.unad.sdk.dto.AdList;
import com.unad.sdk.dto.SourceVO;
import com.unad.sdk.util.IPSharedPreferencesUtil;
import java.util.ArrayList;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.RewardAdInteractionListener;
import sg.bigo.ads.api.RewardVideoAd;
import sg.bigo.ads.api.RewardVideoAdLoader;
import sg.bigo.ads.api.RewardVideoAdRequest;

/* loaded from: classes4.dex */
public class UNADRewarded extends C8706e {

    /* renamed from: b */
    private Activity f24887b;

    /* renamed from: c */
    private AdList f24888c;

    /* renamed from: d */
    private AdViewListener f24889d;

    /* renamed from: g */
    private RewardedAd f24892g;

    /* renamed from: i */
    private SourceVO f24894i;

    /* renamed from: k */
    private MBRewardVideoHandler f24896k;

    /* renamed from: l */
    private RewardVideoAd f24897l;

    /* renamed from: m */
    private PAGRewardedAd f24898m;

    /* renamed from: a */
    private String f24886a = "";

    /* renamed from: e */
    private int f24890e = 1;

    /* renamed from: f */
    private boolean f24891f = false;

    /* renamed from: h */
    private boolean f24893h = false;

    /* renamed from: j */
    private ArrayList<SourceVO> f24895j = new ArrayList<>();

    /* renamed from: n */
    private boolean f24899n = false;

    /* renamed from: o */
    private boolean f24900o = true;

    public interface AdViewListener {
        void onAdClicked();

        void onAdClose();

        void onAdFailed(AdError adError);

        void onAdLoaded();

        void onAdOpen();

        void onUserEarnedReward();
    }

    /* renamed from: com.unad.sdk.UNADRewarded$a */
    class C8661a extends FullScreenContentCallback {
        C8661a() {
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdClicked() {
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.clickLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "google", "3");
            AdViewListener adViewListener = UNADRewarded.this.f24889d;
            if (adViewListener != null) {
                adViewListener.onAdClicked();
            }
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdDismissedFullScreenContent() {
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.f24892g = null;
            AdViewListener adViewListener = uNADRewarded.f24889d;
            if (adViewListener != null) {
                adViewListener.onAdClose();
            }
            UNADRewarded.this.f24893h = false;
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdFailedToShowFullScreenContent(com.google.android.gms.ads.AdError adError) {
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.f24892g = null;
            uNADRewarded.f24891f = false;
            uNADRewarded.returnError("google", adError.getCode() + "", adError.getMessage());
            UNADRewarded.this.f24893h = false;
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdImpression() {
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.showLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "google", "3");
            AdViewListener adViewListener = UNADRewarded.this.f24889d;
            if (adViewListener != null) {
                adViewListener.onAdOpen();
            }
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdShowedFullScreenContent() {
        }
    }

    /* renamed from: com.unad.sdk.UNADRewarded$b */
    class C8662b implements OnUserEarnedRewardListener {
        C8662b() {
        }

        @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
        public void onUserEarnedReward(RewardItem rewardItem) {
            AdViewListener adViewListener = UNADRewarded.this.f24889d;
            if (adViewListener != null) {
                adViewListener.onUserEarnedReward();
            }
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.f24893h = false;
            uNADRewarded.rewardLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "google", "3");
        }
    }

    /* renamed from: com.unad.sdk.UNADRewarded$c */
    class C8663c extends RewardedAdLoadCallback {
        C8663c() {
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(RewardedAd rewardedAd) {
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.loadSuccessLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "google", "3");
            UNADRewarded uNADRewarded2 = UNADRewarded.this;
            uNADRewarded2.f24892g = rewardedAd;
            uNADRewarded2.f24891f = true;
            AdViewListener adViewListener = uNADRewarded2.f24889d;
            if (adViewListener != null) {
                adViewListener.onAdLoaded();
            }
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            if (UNADRewarded.this.f24900o) {
                C8703b m29192a = C8703b.m29192a();
                UNADRewarded uNADRewarded = UNADRewarded.this;
                m29192a.m29201a(uNADRewarded.f24887b, uNADRewarded.f24886a, "google#" + loadAdError.getMessage(), "3", "google");
            }
            UNADRewarded uNADRewarded2 = UNADRewarded.this;
            uNADRewarded2.f24891f = false;
            if (uNADRewarded2.f24895j.size() > 0) {
                UNADRewarded.this.reLoadAD();
                UNADRewarded.this.f24893h = false;
                return;
            }
            UNADRewarded.this.returnError("google", loadAdError.getCode() + "", loadAdError.getMessage() + "");
        }
    }

    /* renamed from: com.unad.sdk.UNADRewarded$d */
    class C8664d implements RewardVideoListener {
        C8664d() {
        }

        @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
        public void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.f24892g = null;
            AdViewListener adViewListener = uNADRewarded.f24889d;
            if (adViewListener != null) {
                adViewListener.onAdClose();
            }
            UNADRewarded uNADRewarded2 = UNADRewarded.this;
            uNADRewarded2.f24893h = false;
            uNADRewarded2.f24891f = false;
        }

        @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
        public void onAdShow(MBridgeIds mBridgeIds) {
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.showLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "mintegral", "3");
            AdViewListener adViewListener = UNADRewarded.this.f24889d;
            if (adViewListener != null) {
                adViewListener.onAdOpen();
            }
        }

        @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
        public void onEndcardShow(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
        public void onLoadSuccess(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
        public void onShowFail(MBridgeIds mBridgeIds, String str) {
        }

        @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
        public void onVideoAdClicked(MBridgeIds mBridgeIds) {
            AdViewListener adViewListener = UNADRewarded.this.f24889d;
            if (adViewListener != null) {
                adViewListener.onAdClicked();
            }
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.clickLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "mintegral", "3");
        }

        @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
        public void onVideoComplete(MBridgeIds mBridgeIds) {
            AdViewListener adViewListener = UNADRewarded.this.f24889d;
            if (adViewListener != null) {
                adViewListener.onUserEarnedReward();
            }
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.rewardLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "mintegral", "3");
            UNADRewarded.this.f24891f = false;
        }

        @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
        public void onVideoLoadFail(MBridgeIds mBridgeIds, String str) {
            if (UNADRewarded.this.f24900o) {
                C8703b m29192a = C8703b.m29192a();
                UNADRewarded uNADRewarded = UNADRewarded.this;
                m29192a.m29201a(uNADRewarded.f24887b, uNADRewarded.f24886a, "mintegral#" + str, "3", "mintegral");
            }
            UNADRewarded uNADRewarded2 = UNADRewarded.this;
            uNADRewarded2.f24891f = false;
            if (uNADRewarded2.f24895j.size() > 0) {
                UNADRewarded.this.reLoadAD();
                UNADRewarded.this.f24893h = false;
                return;
            }
            UNADRewarded.this.returnError("mintegral", "-1", str + "");
        }

        @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
        public void onVideoLoadSuccess(MBridgeIds mBridgeIds) {
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.loadSuccessLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "mintegral", "3");
            UNADRewarded uNADRewarded2 = UNADRewarded.this;
            uNADRewarded2.f24891f = true;
            AdViewListener adViewListener = uNADRewarded2.f24889d;
            if (adViewListener != null) {
                adViewListener.onAdLoaded();
            }
        }
    }

    /* renamed from: com.unad.sdk.UNADRewarded$e */
    class C8665e implements RewardedVideoListener {
        C8665e() {
        }

        /* renamed from: a */
        private void m29166a(String str, String str2) {
            if (UNADRewarded.this.f24900o) {
                C8703b m29192a = C8703b.m29192a();
                UNADRewarded uNADRewarded = UNADRewarded.this;
                m29192a.m29201a(uNADRewarded.f24887b, uNADRewarded.f24886a, "ironsource#" + str, "3", AppLovinMediationProvider.IRONSOURCE);
            }
            UNADRewarded uNADRewarded2 = UNADRewarded.this;
            uNADRewarded2.f24891f = false;
            if (uNADRewarded2.f24895j.size() > 0) {
                UNADRewarded.this.reLoadAD();
                UNADRewarded.this.f24893h = false;
                return;
            }
            UNADRewarded.this.returnError(AppLovinMediationProvider.IRONSOURCE, str + "", str2 + "");
        }

        @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
        public void onRewardedVideoAdClicked(Placement placement) {
            AdViewListener adViewListener = UNADRewarded.this.f24889d;
            if (adViewListener != null) {
                adViewListener.onAdClicked();
            }
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.clickLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, AppLovinMediationProvider.IRONSOURCE, "3");
        }

        @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
        public void onRewardedVideoAdClosed() {
            AdViewListener adViewListener = UNADRewarded.this.f24889d;
            if (adViewListener != null) {
                adViewListener.onAdClose();
            }
            UNADRewarded.this.f24893h = false;
        }

        @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
        public void onRewardedVideoAdEnded() {
        }

        @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
        public void onRewardedVideoAdOpened() {
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.showLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, AppLovinMediationProvider.IRONSOURCE, "3");
            AdViewListener adViewListener = UNADRewarded.this.f24889d;
            if (adViewListener != null) {
                adViewListener.onAdOpen();
            }
        }

        @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
        public void onRewardedVideoAdRewarded(Placement placement) {
            AdViewListener adViewListener = UNADRewarded.this.f24889d;
            if (adViewListener != null) {
                adViewListener.onUserEarnedReward();
            }
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.rewardLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, AppLovinMediationProvider.IRONSOURCE, "3");
        }

        @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
        public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
            m29166a(ironSourceError.getErrorCode() + "", ironSourceError.getErrorMessage() + "");
        }

        @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
        public void onRewardedVideoAdStarted() {
        }

        @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
        public void onRewardedVideoAvailabilityChanged(boolean z) {
            if (z) {
                UNADRewarded uNADRewarded = UNADRewarded.this;
                if (uNADRewarded.f24890e == 4) {
                    if (uNADRewarded.f24899n) {
                        uNADRewarded.f24891f = false;
                        return;
                    }
                    uNADRewarded.f24899n = true;
                    uNADRewarded.f24891f = true;
                    uNADRewarded.loadSuccessLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, AppLovinMediationProvider.IRONSOURCE, "3");
                    AdViewListener adViewListener = UNADRewarded.this.f24889d;
                    if (adViewListener != null) {
                        adViewListener.onAdLoaded();
                    }
                }
            }
        }
    }

    public UNADRewarded(Activity activity) {
        this.f24887b = activity;
    }

    /* renamed from: a */
    private void m29158a(Activity activity) {
        MBRewardVideoHandler mBRewardVideoHandler = this.f24896k;
        if (mBRewardVideoHandler == null || !mBRewardVideoHandler.isReady()) {
            returnError("unadsdk", "A005", this.f24887b.getString(C8638R.string.unad_A005));
        } else {
            this.f24896k.show();
        }
    }

    /* renamed from: b */
    private void m29160b(Activity activity) {
        if (this.f24892g == null) {
            returnError("unadsdk", "A005", this.f24887b.getString(C8638R.string.unad_A005));
            return;
        }
        this.f24892g.setFullScreenContentCallback(new C8661a());
        this.f24892g.show(this.f24887b, new C8662b());
        this.f24892g = null;
    }

    /* renamed from: c */
    private void m29162c(String str) {
        if (str == null) {
            returnError("unadsdk", "-1", "adid is null");
            return;
        }
        this.f24890e = 4;
        this.f24891f = false;
        requestLogs(this.f24887b, this.f24886a, AppLovinMediationProvider.IRONSOURCE, "3");
        IronSource.init(this.f24887b, str, IronSource.AD_UNIT.REWARDED_VIDEO);
        IronSource.onPause(this.f24887b);
        this.f24893h = false;
        this.f24899n = false;
        IronSource.setRewardedVideoListener(new C8665e());
        IronSource.loadRewardedVideo();
        if (IronSource.isRewardedVideoAvailable()) {
            this.f24899n = true;
            this.f24891f = true;
            AdViewListener adViewListener = this.f24889d;
            if (adViewListener != null) {
                adViewListener.onAdLoaded();
            }
        }
    }

    /* renamed from: d */
    private void m29163d(String str) {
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
        this.f24890e = 2;
        requestLogs(this.f24887b, this.f24886a, "mintegral", "3");
        MBRewardVideoHandler mBRewardVideoHandler = new MBRewardVideoHandler(this.f24887b, str2, str3);
        this.f24896k = mBRewardVideoHandler;
        mBRewardVideoHandler.playVideoMute(2);
        this.f24896k.setRewardPlus(true);
        this.f24896k.setRewardVideoListener(new C8664d());
        this.f24896k.load();
    }

    /* renamed from: e */
    private void m29164e(String str) {
        if (str == null) {
            returnError("unadsdk", "-1", "adid is null");
            return;
        }
        if (!UNAD.PANGLE_INIT_BOOLEAN) {
            reLoadAD();
            return;
        }
        requestLogs(this.f24887b, this.f24886a, "pangle", "3");
        this.f24891f = false;
        this.f24890e = 5;
        PAGRewardedAd.loadAd(str, new PAGRewardedRequest(), new C8666f());
    }

    private void loadAdGoAd() {
        if (this.f24886a == null) {
            returnError("unadsdk", "A001", this.f24887b.getString(C8638R.string.unad_A001));
            return;
        }
        AdInfo adInfo = C8701a.f24967b;
        if (adInfo == null || adInfo.getAdUnits() == null || adInfo.getAdUnits().size() <= 0 || !"0".equals(adInfo.getStatus())) {
            returnError("unadsdk", "A002", this.f24887b.getString(C8638R.string.unad_A002));
            return;
        }
        for (AdList adList : adInfo.getAdUnits()) {
            if ("Reward".equals(adList.getType()) && this.f24886a.equals(adList.getAdUnitId())) {
                this.f24888c = adList;
            }
        }
        AdList adList2 = this.f24888c;
        if (adList2 == null) {
            returnError("unadsdk", "A003", this.f24887b.getString(C8638R.string.unad_A003));
            return;
        }
        if (!adList2.isEnable()) {
            returnError("unadsdk", "A004", this.f24887b.getString(C8638R.string.unad_A004));
            return;
        }
        Activity activity = this.f24887b;
        if (activity == null) {
            returnError("unadsdk", "A001", "context is null");
            return;
        }
        if (activity != null && this.f24888c.getCountrys() != null && this.f24888c.getCountrys().length() > 0) {
            if (!this.f24888c.getCountrys().contains((this.f24887b.getResources().getConfiguration().locale.getCountry() + "").toUpperCase())) {
                returnError("unadsdk", "A006", this.f24887b.getString(C8638R.string.unad_A006));
                return;
            }
        }
        if (this.f24888c.getAdSource() == null || this.f24888c.getAdSource().isEmpty()) {
            returnError("unadsdk", "A003", this.f24887b.getString(C8638R.string.unad_A003));
            return;
        }
        for (int i2 = 0; i2 < this.f24888c.getAdSource().size(); i2++) {
            if (this.f24888c.getAdSource().get(i2) != null) {
                this.f24888c.getAdSource().get(i2).setIndex(i2);
            }
        }
        int parseInt = Integer.parseInt(new IPSharedPreferencesUtil(this.f24887b).m29227b("rewarded_index", "0"));
        int i3 = C8708g.m29222a(this.f24888c, parseInt) ? 0 : parseInt;
        try {
            this.f24900o = this.f24888c.isOpenLogs();
        } catch (Exception unused) {
        }
        SourceVO m29220a = C8708g.m29220a(this.f24888c, i3, this.f24887b);
        this.f24894i = m29220a;
        if (m29220a == null) {
            returnError("unadsdk", "A003", this.f24887b.getString(C8638R.string.unad_A003));
            return;
        }
        if (this.f24895j.size() <= 0) {
            this.f24895j = C8708g.m29221a(this.f24888c, this.f24894i);
        }
        sdkLoadAd();
        saveLoadType((i3 + 1) + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reLoadAD() {
        int size = this.f24895j.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            if (this.f24894i.getIndex() == this.f24895j.get(size).getIndex()) {
                this.f24895j.remove(size);
                break;
            }
            size--;
        }
        if (this.f24895j.size() > 0) {
            this.f24894i = this.f24895j.get(0);
            if (this.f24895j.size() > 0) {
                this.f24895j.remove(0);
            }
            sdkLoadAd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void returnError(String str, String str2, String str3) {
        this.f24893h = false;
        String str4 = str + "#" + str2 + "#" + str3;
        if (this.f24900o) {
            C8703b.m29192a().m29201a(this.f24887b, this.f24886a, str4, "4", str);
        }
        AdViewListener adViewListener = this.f24889d;
        if (adViewListener != null) {
            adViewListener.onAdFailed(new AdError(str2, str3));
        }
    }

    private void saveLoadType(String str) {
        if (this.f24887b == null) {
            return;
        }
        new IPSharedPreferencesUtil(this.f24887b.getApplicationContext()).m29226a("rewarded_index", str);
    }

    private void sdkLoadAd() {
        if ("google".equals(this.f24894i.getSource())) {
            m29161b(this.f24894i.getId());
            return;
        }
        if ("mintegral".equals(this.f24894i.getSource())) {
            m29163d(this.f24894i.getId());
            return;
        }
        if ("bigo".equals(this.f24894i.getSource())) {
            m29159a(this.f24894i.getId());
            return;
        }
        if ("pangle".equals(this.f24894i.getSource())) {
            m29164e(this.f24894i.getId());
            return;
        }
        if (AppLovinMediationProvider.IRONSOURCE.equals(this.f24894i.getSource())) {
            m29162c(this.f24894i.getId());
            return;
        }
        this.f24891f = false;
        this.f24893h = false;
        ArrayList<SourceVO> arrayList = this.f24895j;
        if (arrayList != null && arrayList.size() == 0) {
            returnError("unadsdk", "-1", "type error ad timed out");
            return;
        }
        if (this.f24900o) {
            C8703b.m29192a().m29201a(this.f24887b, this.f24886a, "unadsdk# ad type error", "3", "unadsdk");
        }
        reLoadAD();
    }

    public boolean isLoaded() {
        return this.f24891f;
    }

    public void loadAd() {
        C8701a.m29184a(this.f24887b);
        if (this.f24893h) {
            Log.i("ADGO_SDK", "已经加载不能重复加载");
            return;
        }
        clearSatus();
        this.f24893h = true;
        loadAdGoAd();
    }

    public void setAdUnitId(String str) {
        this.f24886a = str;
    }

    public void setAdViewListener(AdViewListener adViewListener) {
        this.f24889d = adViewListener;
    }

    public void show(Activity activity) {
        PAGRewardedAd pAGRewardedAd;
        RewardVideoAd rewardVideoAd;
        this.f24893h = false;
        int i2 = this.f24890e;
        if (1 == i2) {
            m29160b(activity);
            return;
        }
        if (2 == i2) {
            m29158a(activity);
            return;
        }
        if (3 == i2) {
            if (this.f24887b == null || (rewardVideoAd = this.f24897l) == null || rewardVideoAd.isExpired()) {
                returnError("unadsdk", "A005", this.f24887b.getString(C8638R.string.unad_A005));
                return;
            } else {
                this.f24897l.show();
                return;
            }
        }
        if (4 == i2) {
            if (this.f24887b == null || !IronSource.isRewardedVideoAvailable()) {
                returnError("unadsdk", "A005", this.f24887b.getString(C8638R.string.unad_A005));
                return;
            } else {
                IronSource.showRewardedVideo();
                return;
            }
        }
        if (5 == i2) {
            Activity activity2 = this.f24887b;
            if (activity2 == null || (pAGRewardedAd = this.f24898m) == null) {
                returnError("unadsdk", "A005", activity2.getString(C8638R.string.unad_A005));
            } else {
                pAGRewardedAd.show(activity2);
            }
        }
    }

    /* renamed from: com.unad.sdk.UNADRewarded$f */
    class C8666f implements PAGRewardedAdLoadListener {

        /* renamed from: com.unad.sdk.UNADRewarded$f$a */
        class a implements PAGRewardedAdInteractionListener {
            a() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdClicked() {
                AdViewListener adViewListener = UNADRewarded.this.f24889d;
                if (adViewListener != null) {
                    adViewListener.onAdClicked();
                }
                UNADRewarded uNADRewarded = UNADRewarded.this;
                uNADRewarded.clickLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "pangle", "3");
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdDismissed() {
                AdViewListener adViewListener = UNADRewarded.this.f24889d;
                if (adViewListener != null) {
                    adViewListener.onAdClose();
                }
                UNADRewarded uNADRewarded = UNADRewarded.this;
                uNADRewarded.f24893h = false;
                uNADRewarded.f24898m = null;
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdShowed() {
                UNADRewarded uNADRewarded = UNADRewarded.this;
                uNADRewarded.showLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "pangle", "3");
                AdViewListener adViewListener = UNADRewarded.this.f24889d;
                if (adViewListener != null) {
                    adViewListener.onAdOpen();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
            public void onUserEarnedReward(PAGRewardItem pAGRewardItem) {
                AdViewListener adViewListener = UNADRewarded.this.f24889d;
                if (adViewListener != null) {
                    adViewListener.onUserEarnedReward();
                }
                UNADRewarded uNADRewarded = UNADRewarded.this;
                uNADRewarded.rewardLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "pangle", "3");
                UNADRewarded.this.f24898m = null;
            }

            @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
            public void onUserEarnedRewardFail(int i2, String str) {
                AdViewListener adViewListener = UNADRewarded.this.f24889d;
                if (adViewListener != null) {
                    adViewListener.onAdClose();
                }
                UNADRewarded.this.f24893h = false;
            }
        }

        C8666f() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.loadSuccessLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "pangle", "3");
            UNADRewarded uNADRewarded2 = UNADRewarded.this;
            uNADRewarded2.f24891f = true;
            uNADRewarded2.f24898m = pAGRewardedAd;
            m29167a();
            AdViewListener adViewListener = UNADRewarded.this.f24889d;
            if (adViewListener != null) {
                adViewListener.onAdLoaded();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC2754b
        public void onError(int i2, String str) {
            if (UNADRewarded.this.f24900o) {
                C8703b m29192a = C8703b.m29192a();
                UNADRewarded uNADRewarded = UNADRewarded.this;
                m29192a.m29201a(uNADRewarded.f24887b, uNADRewarded.f24886a, "pangle#" + str, "3", "pangle");
            }
            UNADRewarded uNADRewarded2 = UNADRewarded.this;
            uNADRewarded2.f24891f = false;
            if (uNADRewarded2.f24895j.size() > 0) {
                UNADRewarded uNADRewarded3 = UNADRewarded.this;
                uNADRewarded3.f24893h = false;
                uNADRewarded3.reLoadAD();
                return;
            }
            UNADRewarded.this.returnError("bigo", i2 + "", str + "");
        }

        /* renamed from: a */
        private void m29167a() {
            UNADRewarded.this.f24898m.setAdInteractionListener(new a());
        }
    }

    /* renamed from: com.unad.sdk.UNADRewarded$g */
    class C8667g implements AdLoadListener<RewardVideoAd> {

        /* renamed from: com.unad.sdk.UNADRewarded$g$a */
        class a implements RewardAdInteractionListener {
            a() {
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdClicked() {
                AdViewListener adViewListener = UNADRewarded.this.f24889d;
                if (adViewListener != null) {
                    adViewListener.onAdClicked();
                }
                UNADRewarded uNADRewarded = UNADRewarded.this;
                uNADRewarded.clickLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "bigo", "3");
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdClosed() {
                AdViewListener adViewListener = UNADRewarded.this.f24889d;
                if (adViewListener != null) {
                    adViewListener.onAdClose();
                }
                UNADRewarded uNADRewarded = UNADRewarded.this;
                uNADRewarded.f24893h = false;
                RewardVideoAd rewardVideoAd = uNADRewarded.f24897l;
                if (rewardVideoAd != null) {
                    rewardVideoAd.destroy();
                    UNADRewarded.this.f24897l = null;
                }
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdError(sg.bigo.ads.api.AdError adError) {
                if (UNADRewarded.this.f24900o) {
                    C8703b m29192a = C8703b.m29192a();
                    UNADRewarded uNADRewarded = UNADRewarded.this;
                    m29192a.m29201a(uNADRewarded.f24887b, uNADRewarded.f24886a, "bigo#" + adError.getMessage(), "3", "bigo");
                }
                UNADRewarded uNADRewarded2 = UNADRewarded.this;
                uNADRewarded2.f24891f = false;
                uNADRewarded2.returnError("bigo", adError.getCode() + "", adError.getMessage() + "");
                UNADRewarded uNADRewarded3 = UNADRewarded.this;
                uNADRewarded3.f24893h = false;
                RewardVideoAd rewardVideoAd = uNADRewarded3.f24897l;
                if (rewardVideoAd != null) {
                    rewardVideoAd.destroy();
                    UNADRewarded.this.f24897l = null;
                }
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdImpression() {
                UNADRewarded uNADRewarded = UNADRewarded.this;
                uNADRewarded.showLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "bigo", "3");
                AdViewListener adViewListener = UNADRewarded.this.f24889d;
                if (adViewListener != null) {
                    adViewListener.onAdOpen();
                }
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdOpened() {
            }

            @Override // sg.bigo.ads.api.RewardAdInteractionListener
            public void onAdRewarded() {
                AdViewListener adViewListener = UNADRewarded.this.f24889d;
                if (adViewListener != null) {
                    adViewListener.onUserEarnedReward();
                }
                UNADRewarded uNADRewarded = UNADRewarded.this;
                uNADRewarded.rewardLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "bigo", "3");
            }
        }

        C8667g() {
        }

        @Override // sg.bigo.ads.api.AdLoadListener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(RewardVideoAd rewardVideoAd) {
            UNADRewarded uNADRewarded = UNADRewarded.this;
            uNADRewarded.loadSuccessLogs(uNADRewarded.f24887b, uNADRewarded.f24886a, "bigo", "3");
            UNADRewarded uNADRewarded2 = UNADRewarded.this;
            uNADRewarded2.f24897l = rewardVideoAd;
            uNADRewarded2.f24891f = true;
            m29169a();
            AdViewListener adViewListener = UNADRewarded.this.f24889d;
            if (adViewListener != null) {
                adViewListener.onAdLoaded();
            }
        }

        @Override // sg.bigo.ads.api.AdLoadListener
        public void onError(sg.bigo.ads.api.AdError adError) {
            if (UNADRewarded.this.f24900o) {
                C8703b m29192a = C8703b.m29192a();
                UNADRewarded uNADRewarded = UNADRewarded.this;
                m29192a.m29201a(uNADRewarded.f24887b, uNADRewarded.f24886a, "bigo#" + adError.getMessage(), "3", "bigo");
            }
            UNADRewarded uNADRewarded2 = UNADRewarded.this;
            uNADRewarded2.f24891f = false;
            if (uNADRewarded2.f24895j.size() > 0) {
                UNADRewarded.this.reLoadAD();
                UNADRewarded uNADRewarded3 = UNADRewarded.this;
                uNADRewarded3.f24893h = false;
                RewardVideoAd rewardVideoAd = uNADRewarded3.f24897l;
                if (rewardVideoAd != null) {
                    rewardVideoAd.destroy();
                    UNADRewarded.this.f24897l = null;
                    return;
                }
                return;
            }
            UNADRewarded.this.returnError("bigo", adError.getCode() + "", adError.getMessage() + "");
        }

        /* renamed from: a */
        private void m29169a() {
            UNADRewarded.this.f24897l.setAdInteractionListener((RewardAdInteractionListener) new a());
        }
    }

    /* renamed from: a */
    private void m29159a(String str) {
        if (str == null) {
            returnError("unadsdk", "-1", "adid is null");
            return;
        }
        RewardVideoAd rewardVideoAd = this.f24897l;
        if (rewardVideoAd != null) {
            rewardVideoAd.destroy();
            this.f24897l = null;
        }
        this.f24891f = false;
        this.f24890e = 3;
        RewardVideoAdRequest build = new RewardVideoAdRequest.Builder().withSlotId(str).build();
        RewardVideoAdLoader build2 = new RewardVideoAdLoader.Builder().withAdLoadListener((AdLoadListener<RewardVideoAd>) new C8667g()).build();
        requestLogs(this.f24887b, this.f24886a, "bigo", "3");
        build2.loadAd((RewardVideoAdLoader) build);
    }

    /* renamed from: b */
    private void m29161b(String str) {
        this.f24890e = 1;
        requestLogs(this.f24887b, this.f24886a, "google", "3");
        RewardedAd.load((Context) this.f24887b, str, new AdManagerAdRequest.Builder().build(), (RewardedAdLoadCallback) new C8663c());
    }

    private UNADRewarded() {
    }
}
