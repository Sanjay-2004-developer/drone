package com.unad.sdk;

import android.app.Activity;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.mbridge.msdk.out.MBMultiStateEnum;
import com.mbridge.msdk.out.MBNativeAdvancedHandler;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import com.unad.sdk.dto.AdError;
import com.unad.sdk.dto.AdList;
import com.unad.sdk.dto.SourceVO;
import com.unad.sdk.util.DisplayUtil;
import com.unad.sdk.util.IPSharedPreferencesUtil;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.NativeAdLoader;
import sg.bigo.ads.api.NativeAdRequest;

/* loaded from: classes4.dex */
public class UNADFeedAd extends C8706e {

    /* renamed from: a */
    private String f24818a;

    /* renamed from: b */
    private Activity f24819b;

    /* renamed from: c */
    private AdList f24820c;

    /* renamed from: d */
    private AdViewListener f24821d;

    /* renamed from: e */
    private AdLoader f24822e;

    /* renamed from: f */
    private MBNativeAdvancedHandler f24823f;

    /* renamed from: g */
    private SourceVO f24824g;

    /* renamed from: h */
    private ArrayList<SourceVO> f24825h;

    /* renamed from: i */
    private boolean f24826i;

    /* renamed from: j */
    private boolean f24827j;

    /* renamed from: k */
    private boolean f24828k;

    /* renamed from: l */
    private int f24829l;

    /* renamed from: m */
    private int f24830m;

    /* renamed from: n */
    private RequestManager f24831n;

    public interface AdViewListener {
        void onAdClicked(UNADFeedAdView uNADFeedAdView);

        void onAdClose(UNADFeedAdView uNADFeedAdView);

        void onAdFailed(AdError adError);

        void onAdLoaded(UNADFeedAdView uNADFeedAdView);

        void onAdOpen(UNADFeedAdView uNADFeedAdView);
    }

    /* renamed from: com.unad.sdk.UNADFeedAd$b */
    class C8648b implements PAGNativeAdLoadListener {
        C8648b() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGNativeAd pAGNativeAd) {
            PAGMediaView mediaView;
            if (pAGNativeAd == null || pAGNativeAd.getNativeAdData() == null) {
                UNADFeedAd.this.m29131a("-1", "pangle ad is nu;ll", "pangle");
                return;
            }
            C8654h c8654h = new C8654h(LayoutInflater.from(UNADFeedAd.this.f24819b).inflate(C8638R.layout.unad_new_api_listitem_pangle_feed_ad_view, (ViewGroup) null));
            UNADFeedAdView uNADFeedAdView = new UNADFeedAdView(UNADFeedAd.this.f24819b, c8654h.itemView);
            PAGNativeAdData nativeAdData = pAGNativeAd.getNativeAdData();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c8654h.f24851g);
            UNADFeedAd.this.m29129a(c8654h, arrayList, pAGNativeAd, nativeAdData, uNADFeedAdView);
            if (c8654h.f24851g != null && (mediaView = nativeAdData.getMediaView()) != null && mediaView.getParent() == null) {
                c8654h.f24851g.removeAllViews();
                c8654h.f24851g.addView(mediaView);
            }
            UNADFeedAd uNADFeedAd = UNADFeedAd.this;
            uNADFeedAd.loadSuccessLogs(uNADFeedAd.f24819b, uNADFeedAd.f24818a, "pangle", "6");
            AdViewListener adViewListener = UNADFeedAd.this.f24821d;
            if (adViewListener != null) {
                adViewListener.onAdLoaded(uNADFeedAdView);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC2754b
        public void onError(int i2, String str) {
            UNADFeedAd.this.m29131a(i2 + "", str, "pangle");
        }
    }

    /* renamed from: com.unad.sdk.UNADFeedAd$c */
    class C8649c implements PAGNativeAdInteractionListener {

        /* renamed from: a */
        final /* synthetic */ UNADFeedAdView f24836a;

        C8649c(UNADFeedAdView uNADFeedAdView) {
            this.f24836a = uNADFeedAdView;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            AdViewListener adViewListener = UNADFeedAd.this.f24821d;
            if (adViewListener != null) {
                adViewListener.onAdClicked(this.f24836a);
            }
            UNADFeedAd uNADFeedAd = UNADFeedAd.this;
            uNADFeedAd.clickLogs(uNADFeedAd.f24819b, uNADFeedAd.f24818a, "pangle", "6");
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            AdViewListener adViewListener = UNADFeedAd.this.f24821d;
            if (adViewListener != null) {
                adViewListener.onAdClose(this.f24836a);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            AdViewListener adViewListener = UNADFeedAd.this.f24821d;
            if (adViewListener != null) {
                adViewListener.onAdOpen(this.f24836a);
            }
            UNADFeedAd uNADFeedAd = UNADFeedAd.this;
            uNADFeedAd.showLogs(uNADFeedAd.f24819b, uNADFeedAd.f24818a, "pangle", "6");
        }
    }

    /* renamed from: com.unad.sdk.UNADFeedAd$d */
    class C8650d extends AdListener {

        /* renamed from: a */
        final /* synthetic */ UNADFeedAdView f24838a;

        C8650d(UNADFeedAdView uNADFeedAdView) {
            this.f24838a = uNADFeedAdView;
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClicked() {
            AdViewListener adViewListener = UNADFeedAd.this.f24821d;
            if (adViewListener != null) {
                adViewListener.onAdClicked(this.f24838a);
            }
            UNADFeedAd uNADFeedAd = UNADFeedAd.this;
            uNADFeedAd.clickLogs(uNADFeedAd.f24819b, uNADFeedAd.f24818a, "google", "6");
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClosed() {
            AdViewListener adViewListener = UNADFeedAd.this.f24821d;
            if (adViewListener != null) {
                adViewListener.onAdClose(this.f24838a);
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            if (UNADFeedAd.this.f24828k) {
                C8703b m29192a = C8703b.m29192a();
                UNADFeedAd uNADFeedAd = UNADFeedAd.this;
                m29192a.m29201a(uNADFeedAd.f24819b, uNADFeedAd.f24818a, "google#" + loadAdError.getMessage(), "6", "google");
            }
            if (UNADFeedAd.this.f24825h.size() > 0) {
                UNADFeedAd.this.reLoadAD();
                return;
            }
            UNADFeedAd.this.returnError("google", loadAdError.getCode() + "", loadAdError.getMessage() + "");
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdImpression() {
            AdViewListener adViewListener = UNADFeedAd.this.f24821d;
            if (adViewListener != null) {
                adViewListener.onAdOpen(this.f24838a);
            }
            UNADFeedAd uNADFeedAd = UNADFeedAd.this;
            uNADFeedAd.showLogs(uNADFeedAd.f24819b, uNADFeedAd.f24818a, "google", "6");
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdOpened() {
        }
    }

    /* renamed from: com.unad.sdk.UNADFeedAd$e */
    class C8651e implements NativeAd.OnNativeAdLoadedListener {

        /* renamed from: a */
        final /* synthetic */ UNADFeedAdView f24840a;

        C8651e(UNADFeedAdView uNADFeedAdView) {
            this.f24840a = uNADFeedAdView;
        }

        @Override // com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
        public void onNativeAdLoaded(NativeAd nativeAd) {
            UNADFeedAd uNADFeedAd = UNADFeedAd.this;
            uNADFeedAd.loadSuccessLogs(uNADFeedAd.f24819b, uNADFeedAd.f24818a, "google", "6");
            this.f24840a.setGoogleNativeAd(nativeAd);
            AdViewListener adViewListener = UNADFeedAd.this.f24821d;
            if (adViewListener != null) {
                adViewListener.onAdLoaded(this.f24840a);
            }
        }
    }

    /* renamed from: com.unad.sdk.UNADFeedAd$f */
    class C8652f implements NativeAdvancedAdListener {

        /* renamed from: a */
        UNADFeedAdView f24842a = null;

        /* renamed from: b */
        final /* synthetic */ MBNativeAdvancedHandler f24843b;

        C8652f(MBNativeAdvancedHandler mBNativeAdvancedHandler) {
            this.f24843b = mBNativeAdvancedHandler;
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public void closeFullScreen(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public void onClick(MBridgeIds mBridgeIds) {
            AdViewListener adViewListener = UNADFeedAd.this.f24821d;
            if (adViewListener != null) {
                adViewListener.onAdClicked(this.f24842a);
            }
            UNADFeedAd uNADFeedAd = UNADFeedAd.this;
            uNADFeedAd.clickLogs(uNADFeedAd.f24819b, uNADFeedAd.f24818a, "mintegral", "6");
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public void onClose(MBridgeIds mBridgeIds) {
            AdViewListener adViewListener = UNADFeedAd.this.f24821d;
            if (adViewListener != null) {
                adViewListener.onAdClose(this.f24842a);
            }
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public void onLeaveApp(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public void onLoadFailed(MBridgeIds mBridgeIds, String str) {
            if (UNADFeedAd.this.f24828k) {
                C8703b m29192a = C8703b.m29192a();
                UNADFeedAd uNADFeedAd = UNADFeedAd.this;
                m29192a.m29201a(uNADFeedAd.f24819b, uNADFeedAd.f24818a, "mintegral#" + str, "6", "mintegral");
            }
            if (UNADFeedAd.this.f24825h.size() <= 0) {
                UNADFeedAd.this.returnError("mintegral", "-1", str);
            } else {
                UNADFeedAd.this.reLoadAD();
            }
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public void onLoadSuccessed(MBridgeIds mBridgeIds) {
            UNADFeedAd uNADFeedAd = UNADFeedAd.this;
            uNADFeedAd.loadSuccessLogs(uNADFeedAd.f24819b, uNADFeedAd.f24818a, "mintegral", "6");
            UNADFeedAdView uNADFeedAdView = new UNADFeedAdView(UNADFeedAd.this.f24819b, this.f24843b.getAdViewGroup());
            this.f24842a = uNADFeedAdView;
            AdViewListener adViewListener = UNADFeedAd.this.f24821d;
            if (adViewListener != null) {
                adViewListener.onAdLoaded(uNADFeedAdView);
            }
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public void onLogImpression(MBridgeIds mBridgeIds) {
            AdViewListener adViewListener = UNADFeedAd.this.f24821d;
            if (adViewListener != null) {
                adViewListener.onAdOpen(this.f24842a);
            }
            UNADFeedAd uNADFeedAd = UNADFeedAd.this;
            uNADFeedAd.showLogs(uNADFeedAd.f24819b, uNADFeedAd.f24818a, "mintegral", "6");
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public void showFullScreen(MBridgeIds mBridgeIds) {
        }
    }

    /* renamed from: com.unad.sdk.UNADFeedAd$g */
    private static class C8653g extends RecyclerView.ViewHolder {

        /* renamed from: a */
        ImageView f24845a;

        /* renamed from: b */
        ImageView f24846b;

        /* renamed from: c */
        Button f24847c;

        /* renamed from: d */
        TextView f24848d;

        /* renamed from: e */
        TextView f24849e;

        /* renamed from: f */
        RelativeLayout f24850f;

        public C8653g(View view) {
            super(view);
        }
    }

    /* renamed from: com.unad.sdk.UNADFeedAd$h */
    private static class C8654h extends C8653g {

        /* renamed from: g */
        FrameLayout f24851g;

        public C8654h(View view) {
            super(view);
            this.f24846b = (ImageView) view.findViewById(C8638R.id.iv_listitem_dislike);
            this.f24848d = (TextView) view.findViewById(C8638R.id.tv_listitem_ad_title);
            this.f24849e = (TextView) view.findViewById(C8638R.id.tv_listitem_ad_desc);
            this.f24851g = (FrameLayout) view.findViewById(C8638R.id.iv_listitem_video);
            this.f24845a = (ImageView) view.findViewById(C8638R.id.iv_listitem_icon);
            this.f24847c = (Button) view.findViewById(C8638R.id.tt_creative_btn);
            this.f24850f = (RelativeLayout) view.findViewById(C8638R.id.tt_ad_logo);
        }
    }

    public UNADFeedAd(Activity activity, String str, AdViewListener adViewListener) {
        this.f24818a = "";
        this.f24822e = null;
        this.f24825h = new ArrayList<>();
        this.f24826i = false;
        this.f24828k = true;
        this.f24829l = 0;
        this.f24830m = 0;
        this.f24819b = activity;
        this.f24818a = str;
        this.f24821d = adViewListener;
        C8701a.m29184a(activity);
    }

    /* renamed from: a */
    private void m29130a(String str) {
        if (str == null || "".equals(str)) {
            returnError("unadsdk", "A003", this.f24819b.getString(C8638R.string.unad_A003));
            return;
        }
        if (!UNAD.BIGO_INIT_BOOLEAN) {
            reLoadAD();
            return;
        }
        Activity activity = this.f24819b;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        requestLogs(this.f24819b, this.f24818a, "bigo", "6");
        try {
            new NativeAdLoader.Builder().withAdLoadListener((AdLoadListener<sg.bigo.ads.api.NativeAd>) new C8647a()).build().loadAd((NativeAdLoader) new NativeAdRequest.Builder().withSlotId(str).build());
        } catch (Exception e2) {
            e2.printStackTrace();
            m29131a("-1", " 异常" + e2.toString(), "unadsdk");
        }
    }

    /* renamed from: b */
    private void m29132b(String str) {
        if (!C8707f.m29216a(this.f24819b.getApplication())) {
            returnError("unadsdk", "-1", "not init");
            return;
        }
        if (this.f24819b == null) {
            returnError("unadsdk", "-1", "activity is null");
            return;
        }
        if (this.f24820c == null) {
            returnError("unadsdk", "-1", "advo is null");
            return;
        }
        if (!(str + "").contains("#")) {
            returnError("unadsdk", "-1", "mintegral id is exception");
            return;
        }
        MBNativeAdvancedHandler mBNativeAdvancedHandler = new MBNativeAdvancedHandler(this.f24819b, str.split("#")[0], str.split("#")[1]);
        String style = this.f24820c.getStyle();
        int m29224a = DisplayUtil.m29224a(this.f24819b);
        int i2 = this.f24829l;
        if (i2 > 0) {
            m29224a = DisplayUtil.m29225a(this.f24819b, i2);
        }
        int i3 = this.f24830m;
        if (i3 <= 0) {
            i3 = PsExtractor.VIDEO_STREAM_MASK;
        }
        if (("imageLeft".equals(style) || "imageRight".equals(style)) && this.f24830m <= 0) {
            i3 = 70;
        }
        mBNativeAdvancedHandler.setNativeViewSize(m29224a, DisplayUtil.m29225a(this.f24819b, i3));
        mBNativeAdvancedHandler.setCloseButtonState(MBMultiStateEnum.positive);
        mBNativeAdvancedHandler.setPlayMuteState(1);
        mBNativeAdvancedHandler.autoLoopPlay(3);
        mBNativeAdvancedHandler.setAdListener(new C8652f(mBNativeAdvancedHandler));
        mBNativeAdvancedHandler.load();
        requestLogs(this.f24819b, this.f24818a, "mintegral", "6");
    }

    /* renamed from: c */
    private void m29133c(String str) {
        if (str == null || "".equals(str)) {
            returnError("unadsdk", "A003", this.f24819b.getString(C8638R.string.unad_A003));
            return;
        }
        UNADFeedAdView uNADFeedAdView = new UNADFeedAdView(this.f24819b, null, this.f24820c.getStyle(), this.f24826i);
        requestLogs(this.f24819b, this.f24818a, "google", "6");
        AdLoader.Builder builder = new AdLoader.Builder(this.f24819b, str);
        builder.forNativeAd(new C8651e(uNADFeedAdView)).withAdListener(new C8650d(uNADFeedAdView));
        VideoOptions build = new VideoOptions.Builder().setStartMuted(false).build();
        builder.withNativeAdOptions(this.f24827j ? new NativeAdOptions.Builder().setRequestCustomMuteThisAd(true).setVideoOptions(build).build() : new NativeAdOptions.Builder().setVideoOptions(build).build());
        AdLoader build2 = builder.build();
        this.f24822e = build2;
        build2.loadAd(new AdRequest.Builder().build());
    }

    /* renamed from: d */
    private void m29134d(String str) {
        if (str == null || "".equals(str)) {
            returnError("unadsdk", "A003", this.f24819b.getString(C8638R.string.unad_A003));
            return;
        }
        if (!UNAD.PANGLE_INIT_BOOLEAN) {
            reLoadAD();
            return;
        }
        Activity activity = this.f24819b;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.f24831n = Glide.with(this.f24819b);
        PAGNativeRequest pAGNativeRequest = new PAGNativeRequest();
        requestLogs(this.f24819b, this.f24818a, "pangle", "6");
        try {
            PAGNativeAd.loadAd(str, pAGNativeRequest, new C8648b());
        } catch (Exception e2) {
            e2.printStackTrace();
            m29131a("-1", " 异常" + e2.toString(), "unadsdk");
        }
    }

    private void loadAdGoAd() {
        if (this.f24818a == null) {
            returnError("unadsdk", "A001", this.f24819b.getString(C8638R.string.unad_A001));
            return;
        }
        AdInfo adInfo = C8701a.f24967b;
        if (!UNAD.isInitSuccess() || adInfo == null || adInfo.getAdUnits() == null || adInfo.getAdUnits().size() <= 0 || !"0".equals(adInfo.getStatus())) {
            returnError("unadsdk", "A002", this.f24819b.getString(C8638R.string.unad_A002));
            return;
        }
        for (AdList adList : adInfo.getAdUnits()) {
            if ("Feed".equals(adList.getType()) && this.f24818a.equals(adList.getAdUnitId())) {
                this.f24820c = adList;
            }
        }
        AdList adList2 = this.f24820c;
        if (adList2 == null) {
            returnError("unadsdk", "A003", this.f24819b.getString(C8638R.string.unad_A003));
            return;
        }
        if (!adList2.isEnable()) {
            returnError("unadsdk", "A004", this.f24819b.getString(C8638R.string.unad_A004));
            return;
        }
        if (this.f24819b != null && this.f24820c.getCountrys() != null && this.f24820c.getCountrys().length() > 0) {
            if (!this.f24820c.getCountrys().contains((this.f24819b.getResources().getConfiguration().locale.getCountry() + "").toUpperCase())) {
                if (UNAD.ISOPENTAG) {
                    Log.i("UNAD_SDK", "not font country code");
                }
                returnError("unadsdk", "A006", this.f24819b.getString(C8638R.string.unad_A006));
                return;
            }
        }
        if (this.f24820c.getAdSource() == null || this.f24820c.getAdSource().isEmpty()) {
            returnError("unadsdk", "A003", this.f24819b.getString(C8638R.string.unad_A003));
            return;
        }
        for (int i2 = 0; i2 < this.f24820c.getAdSource().size(); i2++) {
            if (this.f24820c.getAdSource().get(i2) != null) {
                this.f24820c.getAdSource().get(i2).setIndex(i2);
            }
        }
        try {
            this.f24828k = this.f24820c.isOpenLogs();
        } catch (Exception unused) {
        }
        if (this.f24819b == null) {
            returnError("unadsdk", "A001", "context is null");
            return;
        }
        int parseInt = Integer.parseInt(new IPSharedPreferencesUtil(this.f24819b).m29227b("feedad_index", "0"));
        int i3 = C8708g.m29222a(this.f24820c, parseInt) ? 0 : parseInt;
        SourceVO m29220a = C8708g.m29220a(this.f24820c, i3, this.f24819b);
        this.f24824g = m29220a;
        if (m29220a == null) {
            returnError("unadsdk", "A003", this.f24819b.getString(C8638R.string.unad_A003));
            return;
        }
        if (this.f24825h.size() <= 0) {
            this.f24825h = C8708g.m29221a(this.f24820c, this.f24824g);
        }
        sdkLoadAd();
        saveLoadType((i3 + 1) + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reLoadAD() {
        int size = this.f24825h.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            if (this.f24824g.getIndex() == this.f24825h.get(size).getIndex()) {
                this.f24825h.remove(size);
                break;
            }
            size--;
        }
        if (this.f24825h.size() > 0) {
            this.f24824g = this.f24825h.get(0);
            this.f24825h.remove(0);
            sdkLoadAd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void returnError(String str, String str2, String str3) {
        if (this.f24828k) {
            C8703b.m29192a().m29201a(this.f24819b, this.f24818a, str3, "6", str);
        }
        AdViewListener adViewListener = this.f24821d;
        if (adViewListener != null) {
            adViewListener.onAdFailed(new AdError(str2, str3));
        }
    }

    private void saveLoadType(String str) {
        if (this.f24819b == null) {
            return;
        }
        new IPSharedPreferencesUtil(this.f24819b).m29226a("feedad_index", str);
    }

    private void sdkLoadAd() {
        if ("google".equals(this.f24824g.getSource())) {
            m29133c(this.f24824g.getId());
            return;
        }
        if ("pangle".equals(this.f24824g.getSource())) {
            m29134d(this.f24824g.getId());
            return;
        }
        if ("bigo".equals(this.f24824g.getSource())) {
            m29130a(this.f24824g.getId());
            return;
        }
        if ("mintegral".equals(this.f24824g.getSource())) {
            try {
                m29132b(this.f24824g.getId());
                return;
            } catch (Exception e2) {
                returnError("unadsdk", "-1", "adgo feed exception mbride:" + e2.toString());
                return;
            }
        }
        ArrayList<SourceVO> arrayList = this.f24825h;
        if (arrayList != null && arrayList.size() == 0) {
            returnError("unadsdk", "-1", "type error ad timed out");
            return;
        }
        if (this.f24828k) {
            C8703b.m29192a().m29201a(this.f24819b, this.f24818a, "unadsdk# ad type error", "6", "unadsdk");
        }
        reLoadAD();
    }

    public void loadAd() {
        clearSatus();
        loadAdGoAd();
    }

    public void onPause() {
        MBNativeAdvancedHandler mBNativeAdvancedHandler = this.f24823f;
        if (mBNativeAdvancedHandler != null) {
            mBNativeAdvancedHandler.onPause();
        }
    }

    public void onResume() {
        MBNativeAdvancedHandler mBNativeAdvancedHandler = this.f24823f;
        if (mBNativeAdvancedHandler != null) {
            mBNativeAdvancedHandler.onResume();
        }
    }

    public void release() {
        MBNativeAdvancedHandler mBNativeAdvancedHandler = this.f24823f;
        if (mBNativeAdvancedHandler != null) {
            mBNativeAdvancedHandler.release();
        }
    }

    public void setAdHeight(int i2) {
        this.f24830m = i2;
    }

    public void setAdWidth(int i2) {
        this.f24829l = i2;
    }

    public void setAdmobRequestCustomMuteThisAd(boolean z) {
        this.f24827j = z;
    }

    public void setAdmobTemplate(boolean z) {
        this.f24826i = z;
    }

    /* renamed from: com.unad.sdk.UNADFeedAd$a */
    class C8647a implements AdLoadListener<sg.bigo.ads.api.NativeAd> {

        /* renamed from: com.unad.sdk.UNADFeedAd$a$a */
        class a implements AdInteractionListener {

            /* renamed from: a */
            final /* synthetic */ UNADFeedAdView f24833a;

            a(UNADFeedAdView uNADFeedAdView) {
                this.f24833a = uNADFeedAdView;
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdClicked() {
                AdViewListener adViewListener = UNADFeedAd.this.f24821d;
                if (adViewListener != null) {
                    adViewListener.onAdClicked(this.f24833a);
                }
                UNADFeedAd uNADFeedAd = UNADFeedAd.this;
                uNADFeedAd.clickLogs(uNADFeedAd.f24819b, uNADFeedAd.f24818a, "bigo", "6");
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdClosed() {
                AdViewListener adViewListener = UNADFeedAd.this.f24821d;
                if (adViewListener != null) {
                    adViewListener.onAdClose(this.f24833a);
                }
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdError(sg.bigo.ads.api.AdError adError) {
                UNADFeedAd.this.returnError("bigo", adError.getCode() + "", adError.getMessage() + "");
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdImpression() {
                AdViewListener adViewListener = UNADFeedAd.this.f24821d;
                if (adViewListener != null) {
                    adViewListener.onAdOpen(this.f24833a);
                }
                UNADFeedAd uNADFeedAd = UNADFeedAd.this;
                uNADFeedAd.showLogs(uNADFeedAd.f24819b, uNADFeedAd.f24818a, "bigo", "6");
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public void onAdOpened() {
            }
        }

        C8647a() {
        }

        @Override // sg.bigo.ads.api.AdLoadListener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(sg.bigo.ads.api.NativeAd nativeAd) {
            try {
                UNADFeedAd uNADFeedAd = UNADFeedAd.this;
                uNADFeedAd.loadSuccessLogs(uNADFeedAd.f24819b, uNADFeedAd.f24818a, "bigo", "6");
                UNADFeedAd uNADFeedAd2 = UNADFeedAd.this;
                UNADFeedAdView uNADFeedAdView = new UNADFeedAdView(uNADFeedAd2.f24819b, nativeAd, uNADFeedAd2.f24820c.getStyle());
                AdViewListener adViewListener = UNADFeedAd.this.f24821d;
                if (adViewListener != null) {
                    adViewListener.onAdLoaded(uNADFeedAdView);
                }
                m29135a(nativeAd, uNADFeedAdView);
            } catch (Exception e2) {
                UNADFeedAd.this.m29131a("-1", e2.toString() + "bigo", "unadsdk");
            }
        }

        @Override // sg.bigo.ads.api.AdLoadListener
        public void onError(sg.bigo.ads.api.AdError adError) {
            UNADFeedAd.this.m29131a(adError.getCode() + "", adError.getMessage(), "bigo");
        }

        /* renamed from: a */
        private void m29135a(sg.bigo.ads.api.NativeAd nativeAd, UNADFeedAdView uNADFeedAdView) {
            nativeAd.setAdInteractionListener(new a(uNADFeedAdView));
        }
    }

    private UNADFeedAd() {
        this.f24818a = "";
        this.f24822e = null;
        this.f24825h = new ArrayList<>();
        this.f24826i = false;
        this.f24828k = true;
        this.f24829l = 0;
        this.f24830m = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29129a(C8653g c8653g, List<View> list, PAGNativeAd pAGNativeAd, PAGNativeAdData pAGNativeAdData, UNADFeedAdView uNADFeedAdView) {
        m29128a(c8653g, pAGNativeAd.getNativeAdData());
        ArrayList arrayList = new ArrayList();
        arrayList.add(c8653g.itemView);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(c8653g.f24847c);
        pAGNativeAd.registerViewForInteraction((ViewGroup) c8653g.itemView, arrayList, arrayList2, c8653g.f24846b, new C8649c(uNADFeedAdView));
        ImageView imageView = c8653g.f24846b;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (pAGNativeAdData != null) {
            c8653g.f24848d.setText(pAGNativeAdData.getTitle());
            c8653g.f24849e.setText(pAGNativeAdData.getDescription());
            PAGImageItem icon = pAGNativeAdData.getIcon();
            if (icon != null) {
                this.f24831n.load(icon.getImageUrl()).into(c8653g.f24845a);
            }
            c8653g.f24847c.setText(pAGNativeAdData.getButtonText());
        }
    }

    /* renamed from: a */
    private void m29128a(C8653g c8653g, PAGNativeAdData pAGNativeAdData) {
        if (c8653g == null || pAGNativeAdData == null) {
            return;
        }
        ImageView imageView = (ImageView) pAGNativeAdData.getAdLogoView();
        RelativeLayout relativeLayout = c8653g.f24850f;
        if (relativeLayout == null || imageView == null) {
            return;
        }
        relativeLayout.addView(imageView, new RelativeLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29131a(String str, String str2, String str3) {
        if (this.f24828k) {
            C8703b.m29192a().m29201a(this.f24819b, this.f24818a, str3 + "#" + str2, "6", str3);
        }
        if (this.f24825h.size() <= 0) {
            returnError("google", str + "", str2 + "");
            return;
        }
        reLoadAD();
    }
}
