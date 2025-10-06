package com.unad.sdk;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.amazon.device.ads.DTBAdBannerListener;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdRequest;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.amazon.device.ads.DTBAdView;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBridgeIds;
import com.unad.sdk.dto.AdError;
import com.unad.sdk.dto.AdList;
import com.unad.sdk.dto.SourceVO;
import com.unad.sdk.util.DisplayUtil;
import com.unad.sdk.util.IPSharedPreferencesUtil;
import java.util.ArrayList;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.BannerAd;
import sg.bigo.ads.api.BannerAdLoader;
import sg.bigo.ads.api.BannerAdRequest;

/* loaded from: classes4.dex */
public class UNADBannerView extends FrameLayout {

    /* renamed from: a */
    private Context f24787a;

    /* renamed from: b */
    private View f24788b;

    /* renamed from: c */
    private ViewGroup f24789c;

    /* renamed from: d */
    private AdView f24790d;

    /* renamed from: e */
    private String f24791e;

    /* renamed from: f */
    private AdList f24792f;

    /* renamed from: g */
    private AdViewListener f24793g;

    /* renamed from: h */
    private Handler f24794h;

    /* renamed from: i */
    private SourceVO f24795i;

    /* renamed from: j */
    private ArrayList<SourceVO> f24796j;

    /* renamed from: k */
    private boolean f24797k;

    /* renamed from: l */
    private MBBannerView f24798l;

    /* renamed from: m */
    private BannerAd f24799m;

    /* renamed from: n */
    private int f24800n;

    /* renamed from: o */
    private int f24801o;

    /* renamed from: p */
    private boolean f24802p;

    /* renamed from: q */
    private DTBAdView f24803q;

    /* renamed from: r */
    private Runnable f24804r;

    /* renamed from: s */
    protected boolean f24805s;

    /* renamed from: t */
    protected boolean f24806t;

    /* renamed from: u */
    protected boolean f24807u;

    /* renamed from: v */
    protected boolean f24808v;

    public interface AdViewListener {
        void onAdClicked(UNADBannerView uNADBannerView);

        void onAdClose(UNADBannerView uNADBannerView);

        void onAdFailed(UNADBannerView uNADBannerView, AdError adError);

        void onAdLoaded(UNADBannerView uNADBannerView);

        void onAdOpen(UNADBannerView uNADBannerView);
    }

    /* renamed from: com.unad.sdk.UNADBannerView$a */
    class RunnableC8640a implements Runnable {
        RunnableC8640a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (UNAD.isInitSuccess()) {
                UNADBannerView.this.m29112c();
                UNADBannerView uNADBannerView = UNADBannerView.this;
                uNADBannerView.f24794h.removeCallbacks(uNADBannerView.f24804r);
                return;
            }
            UNADBannerView uNADBannerView2 = UNADBannerView.this;
            int i2 = uNADBannerView2.f24801o + 1;
            uNADBannerView2.f24801o = i2;
            if (i2 < 10 || UNAD.isInitSuccess()) {
                UNADBannerView.this.f24794h.postDelayed(this, 300L);
                return;
            }
            UNADBannerView uNADBannerView3 = UNADBannerView.this;
            uNADBannerView3.f24794h.removeCallbacks(uNADBannerView3.f24804r);
            UNADBannerView uNADBannerView4 = UNADBannerView.this;
            uNADBannerView4.m29109a("unadsdk", "A002", uNADBannerView4.f24787a.getString(C8638R.string.unad_A002));
        }
    }

    /* renamed from: com.unad.sdk.UNADBannerView$b */
    class C8641b implements DTBAdCallback {
        C8641b() {
        }

        @Override // com.amazon.device.ads.DTBAdCallback
        public void onFailure(com.amazon.device.ads.AdError adError) {
            UNADBannerView.this.m29105a(-1, adError.getMessage(), "amazon");
        }

        @Override // com.amazon.device.ads.DTBAdCallback
        public void onSuccess(DTBAdResponse dTBAdResponse) {
            UNADBannerView.this.m29107a(dTBAdResponse);
        }
    }

    /* renamed from: com.unad.sdk.UNADBannerView$c */
    class C8642c implements DTBAdBannerListener {
        C8642c() {
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdClicked(View view) {
            UNADBannerView uNADBannerView = UNADBannerView.this;
            uNADBannerView.m29120a(uNADBannerView.f24787a, uNADBannerView.f24791e, "amazon", "4");
            UNADBannerView uNADBannerView2 = UNADBannerView.this;
            AdViewListener adViewListener = uNADBannerView2.f24793g;
            if (adViewListener != null) {
                adViewListener.onAdClicked(uNADBannerView2);
            }
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdClosed(View view) {
            UNADBannerView uNADBannerView = UNADBannerView.this;
            AdViewListener adViewListener = uNADBannerView.f24793g;
            if (adViewListener != null) {
                adViewListener.onAdClose(uNADBannerView);
            }
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdFailed(View view) {
            UNADBannerView.this.m29105a(-1, "banner onAdFailed  amazon", "amazon");
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdLeftApplication(View view) {
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdLoaded(View view) {
            UNADBannerView uNADBannerView = UNADBannerView.this;
            if (uNADBannerView.f24797k) {
                return;
            }
            if (view == null) {
                uNADBannerView.m29105a(-1, "广告回掉加载成功，但是广告list为null", "bigo");
                return;
            }
            uNADBannerView.f24797k = true;
            AdViewListener adViewListener = uNADBannerView.f24793g;
            if (adViewListener != null) {
                adViewListener.onAdLoaded(uNADBannerView);
            }
            UNADBannerView uNADBannerView2 = UNADBannerView.this;
            uNADBannerView2.m29121b(uNADBannerView2.f24787a, uNADBannerView2.f24791e, "amazon", "4");
            ViewGroup viewGroup = UNADBannerView.this.f24789c;
            if (viewGroup != null) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                layoutParams.height = DisplayUtil.m29225a(UNADBannerView.this.f24787a, 50.0f);
                layoutParams.width = DisplayUtil.m29225a(UNADBannerView.this.f24787a, 320.0f);
                UNADBannerView.this.f24789c.setLayoutParams(layoutParams);
                UNADBannerView.this.f24789c.removeAllViews();
                UNADBannerView uNADBannerView3 = UNADBannerView.this;
                uNADBannerView3.f24789c.addView(uNADBannerView3.f24803q);
            }
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdOpen(View view) {
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onImpressionFired(View view) {
            UNADBannerView uNADBannerView = UNADBannerView.this;
            uNADBannerView.m29123d(uNADBannerView.f24787a, uNADBannerView.f24791e, "amazon", "4");
            UNADBannerView uNADBannerView2 = UNADBannerView.this;
            AdViewListener adViewListener = uNADBannerView2.f24793g;
            if (adViewListener != null) {
                adViewListener.onAdOpen(uNADBannerView2);
            }
        }
    }

    /* renamed from: com.unad.sdk.UNADBannerView$e */
    class C8644e implements PAGBannerAdLoadListener {

        /* renamed from: com.unad.sdk.UNADBannerView$e$a */
        class a implements PAGBannerAdInteractionListener {
            a() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdClicked() {
                UNADBannerView uNADBannerView = UNADBannerView.this;
                uNADBannerView.m29120a(uNADBannerView.f24787a, uNADBannerView.f24791e, "pangle", "4");
                UNADBannerView uNADBannerView2 = UNADBannerView.this;
                AdViewListener adViewListener = uNADBannerView2.f24793g;
                if (adViewListener != null) {
                    adViewListener.onAdClicked(uNADBannerView2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdDismissed() {
                UNADBannerView uNADBannerView = UNADBannerView.this;
                AdViewListener adViewListener = uNADBannerView.f24793g;
                if (adViewListener != null) {
                    adViewListener.onAdClose(uNADBannerView);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdShowed() {
                UNADBannerView uNADBannerView = UNADBannerView.this;
                uNADBannerView.m29123d(uNADBannerView.f24787a, uNADBannerView.f24791e, "pangle", "4");
                UNADBannerView uNADBannerView2 = UNADBannerView.this;
                AdViewListener adViewListener = uNADBannerView2.f24793g;
                if (adViewListener != null) {
                    adViewListener.onAdOpen(uNADBannerView2);
                }
            }
        }

        C8644e() {
        }

        /* renamed from: b */
        private void m29126b(PAGBannerAd pAGBannerAd) {
            pAGBannerAd.setAdInteractionListener(new a());
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGBannerAd pAGBannerAd) {
            UNADBannerView uNADBannerView = UNADBannerView.this;
            if (uNADBannerView.f24797k) {
                return;
            }
            if (pAGBannerAd == null) {
                uNADBannerView.m29105a(-1, "广告回掉加载成功，但是广告list为null", "pangle");
                return;
            }
            uNADBannerView.f24797k = true;
            AdViewListener adViewListener = uNADBannerView.f24793g;
            if (adViewListener != null) {
                adViewListener.onAdLoaded(uNADBannerView);
            }
            UNADBannerView uNADBannerView2 = UNADBannerView.this;
            uNADBannerView2.m29121b(uNADBannerView2.f24787a, uNADBannerView2.f24791e, "pangle", "4");
            m29126b(pAGBannerAd);
            UNADBannerView.this.f24789c.removeAllViews();
            UNADBannerView.this.f24789c.addView(pAGBannerAd.getBannerView());
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC2754b
        public void onError(int i2, String str) {
            UNADBannerView.this.m29105a(i2, str, "pangle");
        }
    }

    /* renamed from: com.unad.sdk.UNADBannerView$f */
    class C8645f implements BannerAdListener {
        C8645f() {
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void closeFullScreen(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void onClick(MBridgeIds mBridgeIds) {
            UNADBannerView uNADBannerView = UNADBannerView.this;
            uNADBannerView.m29120a(uNADBannerView.f24787a, uNADBannerView.f24791e, "mintegral", "4");
            UNADBannerView uNADBannerView2 = UNADBannerView.this;
            AdViewListener adViewListener = uNADBannerView2.f24793g;
            if (adViewListener != null) {
                adViewListener.onAdClicked(uNADBannerView2);
            }
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void onCloseBanner(MBridgeIds mBridgeIds) {
            UNADBannerView uNADBannerView = UNADBannerView.this;
            AdViewListener adViewListener = uNADBannerView.f24793g;
            if (adViewListener != null) {
                adViewListener.onAdClose(uNADBannerView);
            }
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void onLeaveApp(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void onLoadFailed(MBridgeIds mBridgeIds, String str) {
            if (UNADBannerView.this.f24802p) {
                C8703b m29192a = C8703b.m29192a();
                UNADBannerView uNADBannerView = UNADBannerView.this;
                m29192a.m29201a(uNADBannerView.f24787a, uNADBannerView.f24791e, "mintegral#" + str, "4", "mintegral");
            }
            UNADBannerView uNADBannerView2 = UNADBannerView.this;
            if (uNADBannerView2.f24797k) {
                return;
            }
            if (uNADBannerView2.f24796j.size() > 0) {
                UNADBannerView.this.m29114d();
                return;
            }
            UNADBannerView.this.m29109a("mintegral", "-1", str + "");
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void onLoadSuccessed(MBridgeIds mBridgeIds) {
            UNADBannerView uNADBannerView = UNADBannerView.this;
            uNADBannerView.m29121b(uNADBannerView.f24787a, uNADBannerView.f24791e, "mintegral", "4");
            UNADBannerView uNADBannerView2 = UNADBannerView.this;
            uNADBannerView2.f24797k = true;
            AdViewListener adViewListener = uNADBannerView2.f24793g;
            if (adViewListener != null) {
                adViewListener.onAdLoaded(uNADBannerView2);
            }
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void onLogImpression(MBridgeIds mBridgeIds) {
            UNADBannerView uNADBannerView = UNADBannerView.this;
            uNADBannerView.m29123d(uNADBannerView.f24787a, uNADBannerView.f24791e, "mintegral", "4");
            UNADBannerView uNADBannerView2 = UNADBannerView.this;
            AdViewListener adViewListener = uNADBannerView2.f24793g;
            if (adViewListener != null) {
                adViewListener.onAdOpen(uNADBannerView2);
            }
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void showFullScreen(MBridgeIds mBridgeIds) {
        }
    }

    /* renamed from: com.unad.sdk.UNADBannerView$g */
    class C8646g extends AdListener {
        C8646g() {
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClicked() {
            UNADBannerView uNADBannerView = UNADBannerView.this;
            uNADBannerView.m29120a(uNADBannerView.f24787a, uNADBannerView.f24791e, "google", "4");
            UNADBannerView uNADBannerView2 = UNADBannerView.this;
            AdViewListener adViewListener = uNADBannerView2.f24793g;
            if (adViewListener != null) {
                adViewListener.onAdClicked(uNADBannerView2);
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClosed() {
            UNADBannerView uNADBannerView = UNADBannerView.this;
            AdViewListener adViewListener = uNADBannerView.f24793g;
            if (adViewListener != null) {
                adViewListener.onAdClose(uNADBannerView);
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            if (UNADBannerView.this.f24802p) {
                C8703b m29192a = C8703b.m29192a();
                UNADBannerView uNADBannerView = UNADBannerView.this;
                m29192a.m29201a(uNADBannerView.f24787a, uNADBannerView.f24791e, "google#" + loadAdError.getMessage(), "4", "google");
            }
            UNADBannerView uNADBannerView2 = UNADBannerView.this;
            if (uNADBannerView2.f24797k) {
                return;
            }
            if (uNADBannerView2.f24796j.size() > 0) {
                UNADBannerView.this.m29114d();
                return;
            }
            UNADBannerView.this.m29109a("google", RequestConfiguration.MAX_AD_CONTENT_RATING_G + loadAdError.getCode(), loadAdError.getMessage() + "");
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdImpression() {
            UNADBannerView uNADBannerView = UNADBannerView.this;
            uNADBannerView.m29123d(uNADBannerView.f24787a, uNADBannerView.f24791e, "google", "4");
            UNADBannerView uNADBannerView2 = UNADBannerView.this;
            AdViewListener adViewListener = uNADBannerView2.f24793g;
            if (adViewListener != null) {
                adViewListener.onAdOpen(uNADBannerView2);
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            UNADBannerView uNADBannerView = UNADBannerView.this;
            uNADBannerView.m29121b(uNADBannerView.f24787a, uNADBannerView.f24791e, "google", "4");
            UNADBannerView uNADBannerView2 = UNADBannerView.this;
            uNADBannerView2.f24797k = true;
            AdViewListener adViewListener = uNADBannerView2.f24793g;
            if (adViewListener != null) {
                adViewListener.onAdLoaded(uNADBannerView2);
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdOpened() {
        }
    }

    public UNADBannerView(Context context) {
        super(context);
        this.f24791e = null;
        this.f24794h = new Handler();
        this.f24796j = new ArrayList<>();
        this.f24801o = 0;
        this.f24802p = true;
        this.f24804r = new RunnableC8640a();
        this.f24805s = false;
        this.f24806t = false;
        this.f24807u = false;
        this.f24808v = false;
        m29106a(context, null);
    }

    /* renamed from: a */
    private void m29106a(Context context, AttributeSet attributeSet) {
        this.f24787a = context;
        C8701a.m29184a(context);
        View inflate = ((LayoutInflater) this.f24787a.getSystemService("layout_inflater")).inflate(C8638R.layout.unad_ad_banner_view, (ViewGroup) this, true);
        this.f24788b = inflate;
        this.f24789c = (LinearLayout) inflate.findViewById(C8638R.id.bannerContainer);
    }

    /* renamed from: b */
    private void m29110b() {
        AdView adView = this.f24790d;
        if (adView != null) {
            adView.destroy();
            this.f24790d = null;
        }
        MBBannerView mBBannerView = this.f24798l;
        if (mBBannerView != null) {
            mBBannerView.release();
            this.f24798l = null;
        }
        BannerAd bannerAd = this.f24799m;
        if (bannerAd != null) {
            bannerAd.destroy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m29112c() {
        if (this.f24791e == null) {
            m29109a("unadsdk", "A001", this.f24787a.getString(C8638R.string.unad_A001));
            return;
        }
        AdInfo adInfo = C8701a.f24967b;
        if (!UNAD.isInitSuccess() || adInfo == null || adInfo.getAdUnits() == null || adInfo.getAdUnits().size() <= 0 || !"0".equals(adInfo.getStatus())) {
            m29109a("unadsdk", "A002", this.f24787a.getString(C8638R.string.unad_A002));
            return;
        }
        for (AdList adList : adInfo.getAdUnits()) {
            if ("Banner".equals(adList.getType()) && this.f24791e.equals(adList.getAdUnitId())) {
                this.f24792f = adList;
            }
        }
        AdList adList2 = this.f24792f;
        if (adList2 == null) {
            m29109a("unadsdk", "A003", this.f24787a.getString(C8638R.string.unad_A003));
            return;
        }
        if (!adList2.isEnable()) {
            m29109a("unadsdk", "A004", this.f24787a.getString(C8638R.string.unad_A004));
            return;
        }
        Context context = this.f24787a;
        if (context == null) {
            m29109a("unadsdk", "A001", "context is null");
            return;
        }
        if (context != null && this.f24792f.getCountrys() != null && this.f24792f.getCountrys().length() > 0) {
            if (!this.f24792f.getCountrys().contains((this.f24787a.getResources().getConfiguration().locale.getCountry() + "").toUpperCase())) {
                if (UNAD.ISOPENTAG) {
                    Log.i("UNAD_SDK", "not font country code");
                }
                m29109a("unadsdk", "A006", this.f24787a.getString(C8638R.string.unad_A006));
                return;
            }
        }
        if (this.f24792f.getAdSource() == null || this.f24792f.getAdSource().isEmpty()) {
            m29109a("unadsdk", "A003", this.f24787a.getString(C8638R.string.unad_A003));
            return;
        }
        for (int i2 = 0; i2 < this.f24792f.getAdSource().size(); i2++) {
            if (this.f24792f.getAdSource().get(i2) != null) {
                this.f24792f.getAdSource().get(i2).setIndex(i2);
            }
        }
        try {
            this.f24802p = this.f24792f.isOpenLogs();
        } catch (Exception unused) {
        }
        int parseInt = Integer.parseInt(new IPSharedPreferencesUtil(this.f24787a.getApplicationContext()).m29227b("bannerad_index", "0"));
        int i3 = C8708g.m29222a(this.f24792f, parseInt) ? 0 : parseInt;
        SourceVO m29220a = C8708g.m29220a(this.f24792f, i3, this.f24787a);
        this.f24795i = m29220a;
        if (m29220a == null) {
            m29109a("unadsdk", "A003", this.f24787a.getString(C8638R.string.unad_A003));
            return;
        }
        if (this.f24796j.size() <= 0) {
            this.f24796j = C8708g.m29221a(this.f24792f, this.f24795i);
        }
        m29116e();
        m29118f((i3 + 1) + "");
    }

    /* renamed from: d */
    private void m29115d(String str) {
        if (str == null) {
            m29109a("unadsdk", "-1", "adid is null");
            return;
        }
        if (!(str + "").contains("#")) {
            m29109a("unadsdk", "-1", "mintegral id is exception");
            return;
        }
        MBBannerView mBBannerView = this.f24798l;
        if (mBBannerView != null) {
            mBBannerView.release();
        }
        m29122c(this.f24787a, this.f24791e, "mintegral", "4");
        String str2 = str.split("#")[0];
        String str3 = str.split("#")[1];
        MBBannerView mBBannerView2 = new MBBannerView(this.f24787a);
        this.f24798l = mBBannerView2;
        mBBannerView2.init(new BannerSize(4, 0, 0), str2, str3);
        if (this.f24800n <= 0) {
            this.f24798l.setLayoutParams(new FrameLayout.LayoutParams(-1, DisplayUtil.m29225a(this.f24787a, 50.0f)));
        } else {
            this.f24798l.setLayoutParams(new FrameLayout.LayoutParams(this.f24800n, DisplayUtil.m29225a(this.f24787a, 50.0f)));
        }
        this.f24798l.setAllowShowCloseBtn(true);
        this.f24789c.removeAllViews();
        this.f24789c.addView(this.f24798l);
        this.f24798l.setBannerAdListener(new C8645f());
        this.f24798l.load();
    }

    /* renamed from: e */
    private void m29116e() {
        m29110b();
        if ("google".equals(this.f24795i.getSource())) {
            m29113c(this.f24795i.getId());
            return;
        }
        if ("mintegral".equals(this.f24795i.getSource())) {
            m29115d(this.f24795i.getId());
            return;
        }
        if ("pangle".equals(this.f24795i.getSource())) {
            m29117e(this.f24795i.getId());
            return;
        }
        if ("bigo".equals(this.f24795i.getSource())) {
            m29111b(this.f24795i.getId());
            return;
        }
        if ("amazon".equals(this.f24795i.getSource())) {
            m29108a(this.f24795i.getId());
            return;
        }
        ArrayList<SourceVO> arrayList = this.f24796j;
        if (arrayList != null && arrayList.size() == 0) {
            m29109a("unadsdk", "-1", "type error ad timed out");
            return;
        }
        if (this.f24802p) {
            C8703b.m29192a().m29201a(this.f24787a, this.f24791e, "unadsdk# ad type error", "4", "unadsdk");
        }
        m29114d();
    }

    /* renamed from: f */
    private void m29118f(String str) {
        if (this.f24787a == null) {
            return;
        }
        new IPSharedPreferencesUtil(this.f24787a.getApplicationContext()).m29226a("bannerad_index", str);
    }

    private AdSize getAdSize() {
        Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        float f2 = displayMetrics.widthPixels;
        int i2 = this.f24800n;
        if (i2 > 0) {
            f2 = i2;
        }
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(getContext(), (int) (f2 / displayMetrics.density));
    }

    public void destroy() {
        ViewGroup viewGroup = this.f24789c;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        m29110b();
    }

    public void loadAd() {
        m29119a();
        this.f24801o = 0;
        this.f24797k = false;
        if (UNAD.isInitSuccess()) {
            m29112c();
        } else {
            this.f24794h.removeCallbacks(this.f24804r);
            this.f24794h.postDelayed(this.f24804r, 300L);
        }
    }

    public void pause() {
        AdView adView = this.f24790d;
        if (adView != null) {
            adView.pause();
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        destroy();
        View view = this.f24788b;
        if (view == null || !(view instanceof FrameLayout)) {
            return;
        }
        ((FrameLayout) view).removeAllViews();
    }

    public void resume() {
        AdView adView = this.f24790d;
        if (adView != null) {
            adView.resume();
        }
    }

    public void setAdUnitId(String str) {
        this.f24791e = str;
    }

    public void setAdViewListener(AdViewListener adViewListener) {
        this.f24793g = adViewListener;
    }

    public void setWidth(int i2) {
        this.f24800n = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29109a(String str, String str2, String str3) {
        String str4 = str + "#" + str2 + "#" + str3;
        if (this.f24802p) {
            C8703b.m29192a().m29201a(this.f24787a, this.f24791e, str4, "4", str);
        }
        AdViewListener adViewListener = this.f24793g;
        if (adViewListener != null) {
            adViewListener.onAdFailed(this, new AdError(str2, str3));
        }
    }

    /* renamed from: b */
    private void m29111b(String str) {
        if (str == null) {
            m29109a("unadsdk", "-1", "adid is null");
            return;
        }
        if (this.f24800n <= 0) {
            this.f24789c.setLayoutParams(new LinearLayout.LayoutParams(-1, DisplayUtil.m29225a(this.f24787a, 50.0f)));
        } else {
            this.f24789c.setLayoutParams(new LinearLayout.LayoutParams(this.f24800n, DisplayUtil.m29225a(this.f24787a, 50.0f)));
        }
        BannerAdRequest build = new BannerAdRequest.Builder().withSlotId(str).withAdSizes(sg.bigo.ads.api.AdSize.BANNER).build();
        m29122c(this.f24787a, this.f24791e, "bigo", "4");
        new BannerAdLoader.Builder().withAdLoadListener((AdLoadListener<BannerAd>) new C8643d()).build().loadAd((BannerAdLoader) build);
    }

    /* renamed from: a */
    private void m29108a(String str) {
        if (str == null) {
            m29109a("unadsdk", "-1", "adid is null");
            return;
        }
        m29122c(this.f24787a, this.f24791e, "amazon", "4");
        DTBAdRequest dTBAdRequest = new DTBAdRequest();
        dTBAdRequest.setRefreshFlag(false);
        dTBAdRequest.setSizes(new DTBAdSize(DtbConstants.DEFAULT_PLAYER_WIDTH, 50, str));
        dTBAdRequest.loadAd(new C8641b());
    }

    /* renamed from: com.unad.sdk.UNADBannerView$d */
    class C8643d implements AdLoadListener<BannerAd> {

        /* renamed from: com.unad.sdk.UNADBannerView$d$a */
        class a implements AdInteractionListener {
            a() {
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdClicked() {
                UNADBannerView uNADBannerView = UNADBannerView.this;
                uNADBannerView.m29120a(uNADBannerView.f24787a, uNADBannerView.f24791e, "bigo", "4");
                UNADBannerView uNADBannerView2 = UNADBannerView.this;
                AdViewListener adViewListener = uNADBannerView2.f24793g;
                if (adViewListener != null) {
                    adViewListener.onAdClicked(uNADBannerView2);
                }
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdClosed() {
                UNADBannerView uNADBannerView = UNADBannerView.this;
                AdViewListener adViewListener = uNADBannerView.f24793g;
                if (adViewListener != null) {
                    adViewListener.onAdClose(uNADBannerView);
                }
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdError(sg.bigo.ads.api.AdError adError) {
                UNADBannerView.this.m29105a(adError.getCode(), adError.getMessage(), "bigo");
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdImpression() {
                UNADBannerView uNADBannerView = UNADBannerView.this;
                uNADBannerView.m29123d(uNADBannerView.f24787a, uNADBannerView.f24791e, "bigo", "4");
                UNADBannerView uNADBannerView2 = UNADBannerView.this;
                AdViewListener adViewListener = uNADBannerView2.f24793g;
                if (adViewListener != null) {
                    adViewListener.onAdOpen(uNADBannerView2);
                }
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdOpened() {
            }
        }

        C8643d() {
        }

        @Override // sg.bigo.ads.api.AdLoadListener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(BannerAd bannerAd) {
            UNADBannerView uNADBannerView = UNADBannerView.this;
            if (uNADBannerView.f24797k) {
                return;
            }
            if (bannerAd == null) {
                uNADBannerView.m29105a(-1, "广告回掉加载成功，但是广告list为null", "bigo");
                return;
            }
            uNADBannerView.f24797k = true;
            AdViewListener adViewListener = uNADBannerView.f24793g;
            if (adViewListener != null) {
                adViewListener.onAdLoaded(uNADBannerView);
            }
            UNADBannerView uNADBannerView2 = UNADBannerView.this;
            uNADBannerView2.m29121b(uNADBannerView2.f24787a, uNADBannerView2.f24791e, "bigo", "4");
            UNADBannerView uNADBannerView3 = UNADBannerView.this;
            uNADBannerView3.f24799m = bannerAd;
            ViewGroup viewGroup = uNADBannerView3.f24789c;
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                UNADBannerView uNADBannerView4 = UNADBannerView.this;
                uNADBannerView4.f24789c.addView(uNADBannerView4.f24799m.adView());
            }
            m29124a();
        }

        @Override // sg.bigo.ads.api.AdLoadListener
        public void onError(sg.bigo.ads.api.AdError adError) {
            UNADBannerView.this.m29105a(adError.getCode(), adError.getMessage(), "bigo");
        }

        /* renamed from: a */
        private void m29124a() {
            UNADBannerView.this.f24799m.setAdInteractionListener(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29107a(DTBAdResponse dTBAdResponse) {
        this.f24803q = new DTBAdView(this.f24787a, new C8642c());
        this.f24803q.fetchAd(dTBAdResponse.getRenderingBundle());
    }

    /* renamed from: e */
    private void m29117e(String str) {
        if (str == null) {
            m29109a("unadsdk", "-1", "adid is null");
            return;
        }
        if (!UNAD.PANGLE_INIT_BOOLEAN) {
            m29114d();
            return;
        }
        PAGBannerRequest pAGBannerRequest = new PAGBannerRequest(PAGBannerSize.BANNER_W_320_H_50);
        if (this.f24800n <= 0) {
            this.f24789c.setLayoutParams(new LinearLayout.LayoutParams(-1, DisplayUtil.m29225a(this.f24787a, 50.0f)));
        } else {
            this.f24789c.setLayoutParams(new LinearLayout.LayoutParams(this.f24800n, DisplayUtil.m29225a(this.f24787a, 50.0f)));
        }
        m29122c(this.f24787a, this.f24791e, "pangle", "4");
        PAGBannerAd.loadAd(str, pAGBannerRequest, new C8644e());
    }

    /* renamed from: c */
    private void m29113c(String str) {
        AdView adView = this.f24790d;
        if (adView != null) {
            adView.destroy();
            this.f24790d = null;
        }
        AdView adView2 = new AdView(getContext());
        this.f24790d = adView2;
        adView2.setAdUnitId(str);
        this.f24789c.removeAllViews();
        this.f24789c.addView(this.f24790d);
        this.f24790d.setAdSize(getAdSize());
        AdRequest build = new AdRequest.Builder().build();
        m29122c(this.f24787a, this.f24791e, "google", "4");
        this.f24790d.setAdListener(new C8646g());
        this.f24790d.loadAd(build);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m29114d() {
        int size = this.f24796j.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            if (this.f24795i.getIndex() == this.f24796j.get(size).getIndex()) {
                this.f24796j.remove(size);
                break;
            }
            size--;
        }
        if (this.f24796j.size() > 0) {
            this.f24795i = this.f24796j.get(0);
            this.f24796j.remove(0);
            m29116e();
        }
    }

    /* renamed from: b */
    protected void m29121b(Context context, String str, String str2, String str3) {
        if (this.f24802p) {
            if (!this.f24806t) {
                this.f24806t = true;
                C8703b.m29192a().m29203b(context, str, str2, str3);
            } else {
                C8703b.m29192a().m29205d(context, str, str2, str3);
            }
        }
    }

    /* renamed from: d */
    protected void m29123d(Context context, String str, String str2, String str3) {
        if (this.f24802p) {
            if (!this.f24807u) {
                this.f24807u = true;
                C8703b.m29192a().m29211j(context, str, str2, str3);
            } else {
                C8703b.m29192a().m29208g(context, str, str2, str3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29105a(int i2, String str, String str2) {
        if (this.f24802p) {
            C8703b.m29192a().m29201a(this.f24787a, this.f24791e, str2 + "#" + str, "4", str2);
        }
        if (this.f24797k) {
            return;
        }
        if (this.f24796j.size() <= 0) {
            m29109a(str2, i2 + "", str + "");
            return;
        }
        m29114d();
    }

    /* renamed from: a */
    protected void m29119a() {
        this.f24805s = false;
        this.f24806t = false;
        this.f24807u = false;
        this.f24808v = false;
    }

    /* renamed from: a */
    protected void m29120a(Context context, String str, String str2, String str3) {
        if (this.f24802p) {
            if (!this.f24808v) {
                this.f24808v = true;
                C8703b.m29192a().m29200a(context, str, str2, str3);
            } else {
                C8703b.m29192a().m29204c(context, str, str2, str3);
            }
        }
    }

    /* renamed from: c */
    protected void m29122c(Context context, String str, String str2, String str3) {
        if (this.f24802p) {
            if (!this.f24805s) {
                this.f24805s = true;
                C8703b.m29192a().m29209h(context, str, str2, str3);
            } else {
                C8703b.m29192a().m29206e(context, str, str2, str3);
            }
        }
    }

    public UNADBannerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        m29106a(context, attributeSet);
    }

    public UNADBannerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f24791e = null;
        this.f24794h = new Handler();
        this.f24796j = new ArrayList<>();
        this.f24801o = 0;
        this.f24802p = true;
        this.f24804r = new RunnableC8640a();
        this.f24805s = false;
        this.f24806t = false;
        this.f24807u = false;
        this.f24808v = false;
        m29106a(context, attributeSet);
    }
}
