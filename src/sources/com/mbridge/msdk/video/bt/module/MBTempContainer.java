package com.mbridge.msdk.video.bt.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.adsession.media.Position;
import com.iab.omid.library.mmadbridge.adsession.media.VastProperties;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.o;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.mbsignalcommon.mraid.d;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.scheme.applet.AppletModelManager;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import com.mbridge.msdk.video.bt.module.b.h;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.a.c;
import com.mbridge.msdk.video.signal.a.j;
import com.mbridge.msdk.video.signal.container.AbstractJSContainer;
import com.mbridge.msdk.videocommon.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MBTempContainer extends AbstractJSContainer {
    private static final String y = "MBTempContainer";
    private CampaignEx A;
    private com.mbridge.msdk.videocommon.download.a B;
    private h C;
    private com.mbridge.msdk.video.bt.module.a.b D;
    private com.mbridge.msdk.video.dynview.e.a E;
    private int F;
    private String G;
    private com.mbridge.msdk.video.signal.factory.b H;
    private int I;
    private int J;
    private boolean K;
    private int L;
    private int M;
    private int N;
    private int O;
    private int P;
    private String Q;
    private String R;
    private List<CampaignEx> S;
    private int T;
    private LayoutInflater U;
    private int V;
    private int W;

    /* renamed from: a, reason: collision with root package name */
    protected boolean f15932a;
    private View aa;
    private boolean ab;
    private boolean ac;
    private boolean ad;
    private boolean ae;
    private boolean af;
    private boolean ag;
    private boolean ah;
    private boolean ai;
    private boolean aj;
    private boolean ak;
    private com.mbridge.msdk.mbsignalcommon.mraid.d al;
    private AdSession am;
    private MediaEvents an;
    private Runnable ao;
    private boolean ap;

    /* renamed from: b, reason: collision with root package name */
    protected boolean f15933b;

    /* renamed from: c, reason: collision with root package name */
    protected a f15934c;

    /* renamed from: d, reason: collision with root package name */
    protected WindVaneWebView f15935d;

    /* renamed from: e, reason: collision with root package name */
    protected MBridgeVideoView f15936e;

    /* renamed from: f, reason: collision with root package name */
    protected MBridgeContainerView f15937f;

    /* renamed from: g, reason: collision with root package name */
    protected Handler f15938g;

    /* renamed from: h, reason: collision with root package name */
    protected Runnable f15939h;

    /* renamed from: i, reason: collision with root package name */
    protected Runnable f15940i;
    private View z;

    public void preload() {
    }

    public void setMediaPlayerUrl(String str) {
    }

    public MBTempContainer(Context context) {
        super(context);
        this.F = 1;
        this.G = "";
        this.I = com.mbridge.msdk.foundation.same.a.f13639s;
        this.K = false;
        this.Q = "";
        this.S = new ArrayList();
        this.T = 0;
        this.f15932a = false;
        this.f15933b = false;
        this.f15934c = new a.C0297a();
        this.f15938g = new Handler();
        this.V = 0;
        this.W = 0;
        this.f15939h = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.1
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.getActivityProxy().h() != 0) {
                    MBTempContainer.this.V = -3;
                } else {
                    MBTempContainer.this.defaultLoad(-1, "WebView load timeout");
                }
            }
        };
        this.f15940i = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.2
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.getActivityProxy().h() != 0) {
                    MBTempContainer.this.V = -4;
                } else {
                    MBTempContainer.this.defaultLoad(-3, "Signal Communication connect timeout");
                }
            }
        };
        this.ab = false;
        this.ac = false;
        this.ad = false;
        this.af = false;
        this.ag = false;
        this.ah = false;
        this.ai = false;
        this.aj = false;
        this.ak = false;
        this.am = null;
        this.an = null;
        this.ao = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.3
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.aa != null) {
                    MBTempContainer.this.aa.setVisibility(8);
                }
            }
        };
        this.ap = false;
        init(context);
    }

    public MBTempContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = 1;
        this.G = "";
        this.I = com.mbridge.msdk.foundation.same.a.f13639s;
        this.K = false;
        this.Q = "";
        this.S = new ArrayList();
        this.T = 0;
        this.f15932a = false;
        this.f15933b = false;
        this.f15934c = new a.C0297a();
        this.f15938g = new Handler();
        this.V = 0;
        this.W = 0;
        this.f15939h = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.1
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.getActivityProxy().h() != 0) {
                    MBTempContainer.this.V = -3;
                } else {
                    MBTempContainer.this.defaultLoad(-1, "WebView load timeout");
                }
            }
        };
        this.f15940i = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.2
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.getActivityProxy().h() != 0) {
                    MBTempContainer.this.V = -4;
                } else {
                    MBTempContainer.this.defaultLoad(-3, "Signal Communication connect timeout");
                }
            }
        };
        this.ab = false;
        this.ac = false;
        this.ad = false;
        this.af = false;
        this.ag = false;
        this.ah = false;
        this.ai = false;
        this.aj = false;
        this.ak = false;
        this.am = null;
        this.an = null;
        this.ao = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.3
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.aa != null) {
                    MBTempContainer.this.aa.setVisibility(8);
                }
            }
        };
        this.ap = false;
        init(context);
    }

    public void init(Context context) {
        this.U = LayoutInflater.from(context);
    }

    public void setMatchParent() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        } else {
            layoutParams.height = -1;
            layoutParams.width = -1;
        }
    }

    public void setCampOrderViewData(List<CampaignEx> list, int i2) {
        if (list != null) {
            this.S = list;
        }
        this.T = i2;
    }

    public void registerErrorListener(a aVar) {
        this.f15934c = aVar;
    }

    public int findID(String str) {
        return t.a(getContext(), str, "id");
    }

    public int findLayout(String str) {
        return t.a(getContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public interface a {
        void a(String str);

        void a(boolean z);

        /* renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$a$a, reason: collision with other inner class name */
        public static class C0297a implements a {

            /* renamed from: a, reason: collision with root package name */
            private boolean f15949a = false;

            @Override // com.mbridge.msdk.video.bt.module.MBTempContainer.a
            public void a(String str) {
                aa.d("ActivityErrorListener", str);
                this.f15949a = true;
            }

            @Override // com.mbridge.msdk.video.bt.module.MBTempContainer.a
            public final void a(boolean z) {
                this.f15949a = z;
            }
        }
    }

    public boolean isLoadSuccess() {
        return this.f15933b;
    }

    private int c() {
        j b2 = b(this.A);
        if (b2 != null) {
            return b2.j();
        }
        return 0;
    }

    private boolean d() {
        j b2 = b(this.A);
        if (b2 != null) {
            return b2.m();
        }
        return false;
    }

    private boolean e() {
        MBridgeVideoView mBridgeVideoView = this.f15936e;
        if (mBridgeVideoView != null) {
            return mBridgeVideoView.isShowingAlertView() || this.f15936e.isRewardPopViewShowing();
        }
        return false;
    }

    public void superDefaultLoad(int i2, String str) {
        this.f15938g.removeCallbacks(this.f15939h);
        this.f15938g.removeCallbacks(this.f15940i);
        this.f15934c.a(true);
        WindVaneWebView windVaneWebView = this.f15935d;
        if (windVaneWebView != null) {
            windVaneWebView.setVisibility(8);
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    protected final void a(String str) {
        h hVar = this.C;
        if (hVar != null) {
            hVar.a(str);
        }
        super.a(str);
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onPause() {
        super.onPause();
        this.ad = true;
        try {
            getJSVideoModule().videoOperate(2);
            MBridgeContainerView mBridgeContainerView = this.f15937f;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.setOnPause();
            }
            MBridgeVideoView mBridgeVideoView = this.f15936e;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.onActivityPause();
            }
        } catch (Throwable th) {
            aa.b(y, th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onResume() {
        Runnable runnable;
        super.onResume();
        int i2 = this.V;
        if (i2 == -3) {
            runnable = this.f15939h;
        } else {
            runnable = i2 == -4 ? this.f15940i : null;
        }
        if (runnable != null) {
            runnable.run();
            this.V = 0;
        }
        try {
            if (this.f15936e != null && !e() && !this.f15936e.isMiniCardShowing() && !com.mbridge.msdk.foundation.c.b.f13340c) {
                this.f15936e.setCover(false);
            }
            MBridgeVideoView mBridgeVideoView = this.f15936e;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.onActivityResume();
            }
            MBridgeContainerView mBridgeContainerView = this.f15937f;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.setOnResume();
            }
            if (this.ad && !e() && !com.mbridge.msdk.foundation.c.b.f13340c) {
                getJSVideoModule().videoOperate(1);
            }
            if (this.f16796j != null) {
                af.a(this.f16796j.getWindow().getDecorView());
            }
            if (this.af && this.ag && this.f16796j != null) {
                this.f16796j.finish();
            }
        } catch (Throwable th) {
            aa.b(y, th.getMessage(), th);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onStop() {
        super.onStop();
        MBridgeVideoView mBridgeVideoView = this.f15936e;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setCover(true);
            this.f15936e.onActivityStop();
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onDestroy() {
        CampaignEx campaignEx;
        if (this.K) {
            return;
        }
        boolean z = true;
        this.K = true;
        super.onDestroy();
        try {
            MBridgeVideoView mBridgeVideoView = this.f15936e;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.releasePlayer();
            }
            WindVaneWebView windVaneWebView = this.f15935d;
            if (windVaneWebView != null) {
                ViewGroup viewGroup = (ViewGroup) windVaneWebView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                this.f15935d.clearWebView();
                m.a().a(this.A);
                this.f15935d.release();
            }
            if (this.D != null) {
                this.D = null;
            }
            this.f15938g.removeCallbacks(this.f15939h);
            this.f15938g.removeCallbacks(this.f15940i);
            getJSCommon().e();
            if (this.f16804r) {
                com.mbridge.msdk.c.f.a().e(this.f16797k);
            }
            if (!this.ab) {
                try {
                    this.ab = true;
                    CampaignEx campaignEx2 = this.A;
                    if (campaignEx2 != null && campaignEx2.getPlayable_ads_without_video() == 2) {
                        this.ac = true;
                    }
                    if (this.C != null) {
                        if (this.f16804r && (this.t == com.mbridge.msdk.foundation.same.a.f13635o || this.t == com.mbridge.msdk.foundation.same.a.f13636p)) {
                            h hVar = this.C;
                            if (this.J != 1) {
                                z = false;
                            }
                            hVar.a(z, this.I);
                        }
                        if (!this.ac) {
                            this.f16801o.a(0);
                        }
                        this.C.a(this.ac, this.f16801o);
                    }
                    this.f15938g.removeCallbacks(this.ao);
                    if (((!this.f16804r && !this.w) || ((campaignEx = this.A) != null && campaignEx.isDynamicView())) && this.ac) {
                        aa.a(y, "sendToServerRewardInfo");
                        com.mbridge.msdk.video.module.b.b.a(this.A, this.f16801o, this.f16797k, this.f16800n, this.R);
                    }
                    if (!this.w) {
                        if (this.f16804r) {
                            com.mbridge.msdk.videocommon.a.b(287, this.A);
                        } else {
                            com.mbridge.msdk.videocommon.a.b(94, this.A);
                        }
                    }
                    MBridgeContainerView mBridgeContainerView = this.f15937f;
                    if (mBridgeContainerView != null) {
                        mBridgeContainerView.release();
                    }
                } catch (Throwable th) {
                    aa.b(y, th.getMessage(), th);
                }
            }
            if (!this.ae) {
                f();
            }
            com.mbridge.msdk.mbsignalcommon.mraid.d dVar = this.al;
            if (dVar != null) {
                dVar.d();
            }
            AdSession adSession = this.am;
            if (adSession != null) {
                adSession.removeAllFriendlyObstructions();
                this.am.finish();
                this.am = null;
            }
            if (!this.w) {
                if (isLoadSuccess()) {
                    this.f15938g.postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (MBTempContainer.this.f16796j != null) {
                                MBTempContainer.this.f16796j.finish();
                            }
                        }
                    }, 100L);
                } else if (this.f16796j != null) {
                    this.f16796j.finish();
                }
            }
            if (!this.ae) {
                f();
            }
            com.mbridge.msdk.video.bt.a.c.a().f(this.G);
        } catch (Throwable th2) {
            aa.a(y, th2.getMessage());
        }
    }

    private void f() {
        p pVar = new p(getContext());
        CampaignEx campaignEx = this.A;
        if (campaignEx != null) {
            pVar.a(campaignEx.getRequestId(), this.A.getRequestIdNotice(), this.A.getId(), this.f16797k, com.mbridge.msdk.mbsignalcommon.mraid.c.a(this.A.getId()), this.A.isBidCampaign());
            com.mbridge.msdk.mbsignalcommon.mraid.c.b(this.A.getId());
            this.ae = true;
        }
    }

    public void setShowingTransparent() {
        int a2;
        boolean d2 = d();
        this.af = d2;
        if (d2 || (a2 = t.a(getContext(), "mbridge_reward_theme", TtmlNode.TAG_STYLE)) <= 1 || this.f16796j == null) {
            return;
        }
        this.f16796j.setTheme(a2);
    }

    private void g() {
        AdSession adSession = this.am;
        if (adSession != null) {
            try {
                adSession.addFriendlyObstruction(this.f15937f, FriendlyObstructionPurpose.OTHER, null);
                View view = this.aa;
                if (view != null) {
                    this.am.addFriendlyObstruction(view, FriendlyObstructionPurpose.OTHER, null);
                }
                WindVaneWebView windVaneWebView = this.f15935d;
                if (windVaneWebView != null) {
                    this.am.addFriendlyObstruction(windVaneWebView, FriendlyObstructionPurpose.OTHER, null);
                }
                AdEvents createAdEvents = AdEvents.createAdEvents(this.am);
                this.an = MediaEvents.createMediaEvents(this.am);
                this.am.start();
                createAdEvents.loaded(VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE));
                this.f15936e.setVideoEvents(this.an);
                if (createAdEvents != null) {
                    createAdEvents.impressionOccurred();
                }
            } catch (Exception e2) {
                aa.a("omsdk", e2.getMessage());
            }
        }
    }

    public void receiveSuccess() {
        aa.a(y, "receiveSuccess ,start hybrid");
        this.f15938g.removeCallbacks(this.f15940i);
        this.f15938g.postDelayed(this.ao, 250L);
    }

    public void defaultLoad(int i2, String str) {
        int e2;
        int i3;
        superDefaultLoad(i2, str);
        if (isLoadSuccess()) {
            if (this.A.getPlayable_ads_without_video() == 2) {
                this.f15937f.setCampaign(this.A);
                this.f15937f.addOrderViewData(this.S);
                this.f15937f.setUnitID(this.f16797k);
                this.f15937f.setCloseDelayTime(i());
                this.f15937f.setPlayCloseBtnTm(this.f16799m.h());
                this.f15937f.setNotifyListener(new com.mbridge.msdk.video.module.a.a.h(this.A, this.B, this.f16801o, b(), this.f16797k, new d(), this.f16799m.z(), this.w));
                this.f15937f.preLoadData(this.H);
                this.f15937f.showPlayableView();
            } else {
                a(i2, str);
                this.aa.setVisibility(8);
                loadModuleDatas();
                int f2 = this.f16799m.f();
                int c2 = c();
                int i4 = c2 != 0 ? c2 : f2;
                CampaignEx campaignEx = this.A;
                if (campaignEx != null && campaignEx.isDynamicView()) {
                    this.f15936e.setContainerViewOnNotifyListener(new c(this.f16796j, this.A));
                }
                CampaignEx campaignEx2 = this.A;
                if (campaignEx2 != null && campaignEx2.getVst() > -2) {
                    e2 = this.A.getVst();
                } else {
                    e2 = this.f16799m.e();
                }
                CampaignEx campaignEx3 = this.A;
                if (campaignEx3 != null && campaignEx3.getDynamicTempCode() == 5 && (i3 = this.F) > 1) {
                    e2 = a(e2, i3);
                    this.A.setVst(e2);
                }
                int i5 = e2;
                this.f15936e.setVideoSkipTime(i5);
                MBridgeVideoView mBridgeVideoView = this.f15936e;
                mBridgeVideoView.setNotifyListener(new com.mbridge.msdk.video.module.a.a.m(mBridgeVideoView, this.f15937f, this.A, this.f16801o, this.B, b(), this.f16797k, i4, i5, new f(), this.f16799m.z(), this.w, this.f16799m.D()));
                this.f15936e.defaultShow();
                MBridgeContainerView mBridgeContainerView = this.f15937f;
                mBridgeContainerView.setNotifyListener(new com.mbridge.msdk.video.module.a.a.b(this.f15936e, mBridgeContainerView, this.A, this.f16801o, this.B, b(), this.f16797k, new c(this.f16796j, this.A), this.f16799m.z(), this.w));
                this.f15937f.defaultShow();
            }
            g();
            return;
        }
        a(i2, str);
        if (this.f16796j != null) {
            this.f16796j.finish();
        }
    }

    public int getLayoutID() {
        return findLayout(this.af ? "mbridge_reward_activity_video_templete_transparent" : "mbridge_reward_activity_video_templete");
    }

    public WindVaneWebView findWindVaneWebView() {
        a.C0306a a2;
        try {
            if (this.w) {
                CampaignEx campaignEx = this.A;
                if (campaignEx == null || campaignEx.getRewardTemplateMode() == null) {
                    return null;
                }
                a.C0306a a3 = com.mbridge.msdk.videocommon.a.a(this.f16797k + "_" + this.A.getId() + "_" + this.A.getRequestId() + "_" + this.A.getRewardTemplateMode().e());
                if (a3 != null) {
                    return a3.a();
                }
                return null;
            }
            if (this.f16804r) {
                a2 = com.mbridge.msdk.videocommon.a.a(287, this.A);
            } else {
                a2 = com.mbridge.msdk.videocommon.a.a(94, this.A);
            }
            if (a2 == null || !a2.c()) {
                return null;
            }
            if (this.f16804r) {
                com.mbridge.msdk.videocommon.a.b(287, this.A);
            } else {
                com.mbridge.msdk.videocommon.a.b(94, this.A);
            }
            WindVaneWebView a4 = a2.a();
            if (this.af) {
                a4.setWebViewTransparent();
            }
            return a4;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            e2.printStackTrace();
            return null;
        }
    }

    public MBridgeVideoView findMBridgeVideoView() {
        return (MBridgeVideoView) findViewById(findID("mbridge_video_templete_videoview"));
    }

    public MBridgeContainerView findMBridgeContainerView() {
        return (MBridgeContainerView) findViewById(findID("mbridge_video_templete_container"));
    }

    public boolean initViews() {
        View findViewById = findViewById(findID("mbridge_video_templete_progressbar"));
        this.aa = findViewById;
        return findViewById != null;
    }

    public boolean canBackPress() {
        MBridgeContainerView mBridgeContainerView = this.f15937f;
        return mBridgeContainerView == null || mBridgeContainerView.canBackPress();
    }

    public void onBackPressed() {
        MBridgeContainerView mBridgeContainerView;
        MBridgeContainerView mBridgeContainerView2;
        MBridgeVideoView mBridgeVideoView;
        MBridgeVideoView mBridgeVideoView2;
        if (this.af && (mBridgeVideoView2 = this.f15936e) != null) {
            mBridgeVideoView2.notifyVideoClose();
            return;
        }
        if (this.ah && (mBridgeVideoView = this.f15936e) != null) {
            if (mBridgeVideoView.isMiniCardShowing()) {
                MBridgeContainerView mBridgeContainerView3 = this.f15937f;
                if (mBridgeContainerView3 != null) {
                    mBridgeContainerView3.onMiniEndcardBackPress();
                    return;
                }
                return;
            }
            this.f15936e.onBackPress();
            return;
        }
        if (this.aj && (mBridgeContainerView2 = this.f15937f) != null) {
            mBridgeContainerView2.onPlayableBackPress();
            return;
        }
        if (this.ai && (mBridgeContainerView = this.f15937f) != null) {
            mBridgeContainerView.onEndcardBackPress();
        }
        if (getJSCommon().b()) {
            if (getJSContainerModule() == null || !getJSContainerModule().miniCardShowing()) {
                getActivityProxy().g();
                return;
            }
            return;
        }
        if (canBackPress()) {
            if (this.f16796j == null || this.w || this.ak) {
                return;
            }
            this.ak = true;
            this.f16796j.onBackPressed();
            return;
        }
        aa.a(y, "onBackPressed can't excute");
    }

    private void a(int i2, String str) {
        try {
            n nVar = new n();
            nVar.s("2000037");
            nVar.j("code=" + i2 + ",desc=" + str);
            CampaignEx campaignEx = this.A;
            nVar.i((campaignEx == null || campaignEx.getRewardTemplateMode() == null) ? "" : this.A.getRewardTemplateMode().e());
            nVar.q(this.f16797k);
            CampaignEx campaignEx2 = this.A;
            nVar.r(campaignEx2 != null ? campaignEx2.getId() : "");
            CampaignEx campaignEx3 = this.A;
            if (campaignEx3 != null && !TextUtils.isEmpty(campaignEx3.getRequestId())) {
                nVar.n(this.A.getRequestId());
            }
            CampaignEx campaignEx4 = this.A;
            if (campaignEx4 != null && !TextUtils.isEmpty(campaignEx4.getRequestIdNotice())) {
                nVar.p(this.A.getRequestIdNotice());
            }
            int r2 = w.r(getContext());
            nVar.d(r2);
            nVar.v(w.a(getContext(), r2));
            com.mbridge.msdk.video.module.b.b.a(n.e(nVar), this.f16797k);
        } catch (Throwable th) {
            aa.b(y, th.getMessage(), th);
        }
    }

    private int h() {
        try {
            com.mbridge.msdk.videocommon.d.a b2 = com.mbridge.msdk.videocommon.d.b.a().b();
            if (b2 == null) {
                com.mbridge.msdk.videocommon.d.b.a().c();
            }
            if (b2 != null) {
                return (int) b2.h();
            }
            return 5;
        } catch (Throwable th) {
            th.printStackTrace();
            return 5;
        }
    }

    private int i() {
        CampaignEx campaignEx = this.A;
        if (campaignEx == null) {
            return 1;
        }
        boolean b2 = af.b(MBridgeConstans.DYNAMIC_VIEW_KEY_CLOSE_BTN_DELATE, campaignEx.getendcard_url());
        int c2 = af.c(this.A.getendcard_url(), MBridgeConstans.DYNAMIC_VIEW_KEY_CLOSE_BTN_DELATE);
        if (b2 && c2 >= 0) {
            return c2;
        }
        if (this.A.getCbd() > -2) {
            return this.A.getCbd();
        }
        return this.f16799m.p();
    }

    private int a(int i2, int i3) {
        List<CampaignEx> list;
        if (i2 < 0 || (list = this.S) == null || list.size() == 0 || i3 <= 1) {
            return i2;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i3 - 1; i5++) {
            if (this.S.get(i5) != null) {
                i4 += this.S.get(i5).getVideoLength();
            }
        }
        if (i2 > i4) {
            return i2 - i4;
        }
        return 0;
    }

    private final class f extends com.mbridge.msdk.video.module.a.a.f {
        private f() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x007f, code lost:
        
            if (r6.f15954a.A.isCampaignIsFiltered() != false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0175, code lost:
        
            if (r6.f15954a.A.isCampaignIsFiltered() != false) goto L64;
         */
        @Override // com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(int r7, java.lang.Object r8) {
            /*
                Method dump skipped, instructions count: 440
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.module.MBTempContainer.f.a(int, java.lang.Object):void");
        }
    }

    private final class c extends com.mbridge.msdk.video.module.a.a.a {
        public c(Activity activity, CampaignEx campaignEx) {
            super(activity, campaignEx);
        }

        @Override // com.mbridge.msdk.video.module.a.a.a, com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
        public final void a(int i2, Object obj) {
            if (i2 != 108) {
                if (i2 != 113) {
                    if (i2 == 117) {
                        if (MBTempContainer.this.f15936e != null) {
                            MBTempContainer.this.f15936e.setVisible(4);
                        }
                        MBTempContainer.this.ai = true;
                        MBTempContainer.this.C.b(MBTempContainer.this.f16798l, MBTempContainer.this.f16797k);
                    } else if (i2 == 126 || i2 == 128) {
                        MBTempContainer.this.C.a(false, MBTempContainer.this.f16798l, MBTempContainer.this.f16797k);
                    } else {
                        switch (i2) {
                            case 103:
                            case 104:
                                MBTempContainer.m(MBTempContainer.this);
                                break;
                            case 105:
                                MBTempContainer.this.getJSCommon().click(1, obj != null ? obj.toString() : "");
                                break;
                        }
                    }
                }
                MBTempContainer.this.C.a(true, MBTempContainer.this.f16798l, MBTempContainer.this.f16797k);
            } else {
                MBTempContainer.this.getJSCommon().a(new c.b(MBTempContainer.this.getJSCommon(), new e()));
                MBTempContainer.this.getJSCommon().click(1, obj != null ? obj.toString() : "");
            }
            super.a(i2, obj);
        }
    }

    private final class d extends com.mbridge.msdk.video.module.a.a.f {
        private d() {
        }

        @Override // com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
        public final void a(int i2, Object obj) {
            String str;
            super.a(i2, obj);
            try {
                if (obj instanceof JSONObject) {
                    str = obj.toString();
                } else {
                    str = (String) obj;
                }
                if (MBTempContainer.this.f16804r && !TextUtils.isEmpty(str)) {
                    JSONObject jSONObject = new JSONObject(str);
                    int optInt = jSONObject.optInt("type");
                    int optInt2 = jSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                    if (optInt == 2) {
                        MBTempContainer.this.I = com.mbridge.msdk.foundation.same.a.u;
                    } else if (optInt != 3) {
                        MBTempContainer.this.I = com.mbridge.msdk.foundation.same.a.f13639s;
                    } else {
                        MBTempContainer.this.I = com.mbridge.msdk.foundation.same.a.t;
                    }
                    MBTempContainer.this.J = optInt2;
                }
            } catch (Exception unused) {
                aa.d("NotifyListener", "PlayableResultListener ERROR");
            }
            if (i2 == 120) {
                MBTempContainer.this.C.b(MBTempContainer.this.f16798l, MBTempContainer.this.f16797k);
                return;
            }
            if (i2 == 126) {
                MBTempContainer.this.C.a(false, MBTempContainer.this.f16798l, MBTempContainer.this.f16797k);
                return;
            }
            if (i2 != 127) {
                switch (i2) {
                    case 100:
                        MBTempContainer.this.aj = true;
                        MBTempContainer.this.f15938g.postDelayed(MBTempContainer.this.ao, 250L);
                        MBTempContainer.this.C.a();
                        break;
                    case 101:
                    case 102:
                        MBTempContainer.this.getJSCommon().d();
                        break;
                    case 103:
                        MBTempContainer.this.ac = true;
                        if (MBTempContainer.this.A.isMraid()) {
                            MBTempContainer.m(MBTempContainer.this);
                            break;
                        } else {
                            MBTempContainer.this.getJSCommon().d();
                            break;
                        }
                    case 104:
                        MBTempContainer.m(MBTempContainer.this);
                        break;
                    case 105:
                        MBTempContainer.this.getJSCommon().click(1, obj != null ? obj.toString() : "");
                        break;
                }
                return;
            }
            MBTempContainer.this.ac = true;
            MBTempContainer.this.C.a();
            MBTempContainer.this.C.b(MBTempContainer.this.f16798l, MBTempContainer.this.f16797k);
            MBTempContainer.this.getJSContainerModule().showEndcard(100);
        }
    }

    private class e extends c.a {
        private e() {
        }

        @Override // com.mbridge.msdk.video.signal.a.c.a, com.mbridge.msdk.video.signal.c.a
        public final void a() {
            super.a();
            MBTempContainer.this.receiveSuccess();
        }

        @Override // com.mbridge.msdk.video.signal.a.c.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onStartRedirection(Campaign campaign, String str) {
            super.onStartRedirection(campaign, str);
            MBTempContainer.F(MBTempContainer.this);
            if (MBTempContainer.this.ap) {
                MBTempContainer.this.onPause();
            }
        }

        @Override // com.mbridge.msdk.video.signal.a.c.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onFinishRedirection(Campaign campaign, String str) {
            super.onFinishRedirection(campaign, str);
            MBTempContainer.this.ag = true;
            MBTempContainer.H(MBTempContainer.this);
            if (campaign != null && (campaign instanceof CampaignEx)) {
                try {
                    CampaignEx campaignEx = (CampaignEx) campaign;
                    String optString = new JSONObject(MBTempContainer.this.getJSVideoModule().getCurrentProgress()).optString(NotificationCompat.CATEGORY_PROGRESS, "");
                    if (campaignEx.getLinkType() == 3 && campaignEx.getEndcard_click_result() == 2 && optString.equals("1.0") && MBTempContainer.this.f16796j != null) {
                        if (!MBTempContainer.this.w) {
                            MBTempContainer.this.f16796j.finish();
                        } else {
                            MBTempContainer.m(MBTempContainer.this);
                        }
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            if (MBTempContainer.this.ap) {
                MBTempContainer.this.onResume();
            }
        }

        @Override // com.mbridge.msdk.video.signal.a.c.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onRedirectionFailed(Campaign campaign, String str) {
            super.onRedirectionFailed(campaign, str);
            MBTempContainer.H(MBTempContainer.this);
            MBTempContainer.this.ag = true;
        }

        @Override // com.mbridge.msdk.video.signal.a.c.a, com.mbridge.msdk.video.signal.c.a
        public final void a(boolean z) {
            super.a(z);
            MBTempContainer.this.C.a(z, MBTempContainer.this.f16798l, MBTempContainer.this.f16797k);
        }

        @Override // com.mbridge.msdk.video.signal.a.c.a, com.mbridge.msdk.video.signal.c.a
        public final void a(int i2, String str) {
            super.a(i2, str);
            MBTempContainer.this.defaultLoad(i2, str);
        }

        @Override // com.mbridge.msdk.video.signal.a.c.a, com.mbridge.msdk.video.signal.c.a
        public final void b() {
            super.b();
            if (MBTempContainer.this.f15938g != null) {
                MBTempContainer.this.f15938g.removeCallbacks(MBTempContainer.this.f15939h);
            }
        }
    }

    public void setCampaign(CampaignEx campaignEx) {
        this.A = campaignEx;
        if (campaignEx != null) {
            if (TextUtils.isEmpty(campaignEx.getCampaignUnitId()) && !TextUtils.isEmpty(this.f16797k)) {
                campaignEx.setCampaignUnitId(this.f16797k);
            }
            AppletsModel appletsModel = AppletModelManager.getInstance().get(campaignEx);
            if (appletsModel != null) {
                this.ap = appletsModel.isSupportWxScheme();
            }
            com.mbridge.msdk.foundation.c.b.a().a(campaignEx.getCampaignUnitId() + "_1", campaignEx);
        }
    }

    public CampaignEx getCampaign() {
        return this.A;
    }

    public void setCampaignExpired(boolean z) {
        try {
            CampaignEx campaignEx = this.A;
            if (campaignEx != null) {
                if (z) {
                    campaignEx.setSpareOfferFlag(1);
                    if (this.f16799m != null) {
                        if (this.f16799m.z() == 1) {
                            this.A.setCbt(1);
                        } else {
                            this.A.setCbt(0);
                        }
                    }
                } else {
                    campaignEx.setSpareOfferFlag(0);
                    this.A.setCbt(0);
                }
            }
        } catch (Exception e2) {
            aa.d(y, e2.getMessage());
        }
    }

    public void setCampaignDownLoadTask(com.mbridge.msdk.videocommon.download.a aVar) {
        this.B = aVar;
    }

    public void setShowRewardListener(h hVar) {
        this.C = hVar;
    }

    public void setMBridgeTempCallback(com.mbridge.msdk.video.bt.module.a.b bVar) {
        this.D = bVar;
    }

    public void setCamPlayOrderCallback(com.mbridge.msdk.video.dynview.e.a aVar, int i2) {
        this.E = aVar;
        this.F = i2;
    }

    public void setJSFactory(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.H = bVar;
    }

    public void setInstanceId(String str) {
        this.G = str;
    }

    public String getInstanceId() {
        return this.G;
    }

    public void setWebViewFront(int i2) {
        this.W = i2;
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5, int i6) {
        this.L = i2;
        this.M = i3;
        this.N = i4;
        this.O = i5;
        this.P = i6;
        String a2 = o.a(i2, i3, i4, i5, i6);
        this.Q = a2;
        aa.d(y, a2);
        if (getJSCommon() != null && !TextUtils.isEmpty(this.Q)) {
            getJSCommon().b(this.Q);
            if (this.f15935d != null && !TextUtils.isEmpty(this.Q)) {
                g.a().a((WebView) this.f15935d, "oncutoutfetched", Base64.encodeToString(this.Q.getBytes(), 0));
            }
        }
        MBridgeVideoView mBridgeVideoView = this.f15936e;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setNotchPadding(i3, i4, i5, i6);
        }
        MBridgeContainerView mBridgeContainerView = this.f15937f;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.setNotchPadding(i2, i3, i4, i5, i6);
        }
    }

    public void setDeveloperExtraData(String str) {
        this.R = str;
    }

    private static final class b extends AppletSchemeCallBack {

        /* renamed from: a, reason: collision with root package name */
        private CampaignEx f15950a;

        public b(CampaignEx campaignEx) {
            this.f15950a = campaignEx;
        }

        @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
        protected final void onRequestStart() {
            if (MBridgeConstans.DEBUG) {
                aa.a(MBTempContainer.y, "start request wx scheme");
            }
        }

        @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
        protected final void onRequestSuccess(String str) {
            if (MBridgeConstans.DEBUG) {
                aa.a(MBTempContainer.y, "request wx scheme success");
            }
            try {
                CampaignEx campaignEx = this.f15950a;
                if (campaignEx != null) {
                    campaignEx.setDeepLinkUrl(str);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.d(MBTempContainer.y, e2.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
        protected final void onRequestFailed(int i2, String str, String str2) {
            if (MBridgeConstans.DEBUG) {
                aa.a(MBTempContainer.y, "request wx scheme failed: errorCode: " + i2 + " errorMessage: " + str);
            }
            try {
                CampaignEx campaignEx = this.f15950a;
                if (campaignEx != null) {
                    campaignEx.setClickURL(str2);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.d(MBTempContainer.y, e2.getMessage());
                }
            }
        }
    }

    public void onCreate() {
        ViewGroup viewGroup;
        int i2;
        int h2;
        List<CampaignEx> list;
        AppletsModel appletsModel;
        if (this.f16799m == null) {
            this.f16799m = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), this.f16797k, this.f16804r);
        }
        try {
            if (this.A != null) {
                try {
                    appletsModel = AppletModelManager.getInstance().get(this.A);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                    appletsModel = null;
                }
                if (appletsModel != null) {
                    try {
                        if (appletsModel.can(0)) {
                            appletsModel.setUserClick(false);
                            appletsModel.requestWxAppletsScheme(0, new b(this.A));
                        }
                    } catch (Exception e3) {
                        if (appletsModel != null) {
                            appletsModel.clearRequestState();
                        }
                        if (MBridgeConstans.DEBUG) {
                            e3.printStackTrace();
                        }
                    }
                }
            }
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                e4.printStackTrace();
            }
        }
        this.ak = false;
        try {
            if (this.w) {
                CampaignEx campaignEx = this.A;
                if (campaignEx != null && campaignEx.isDynamicView()) {
                    this.C = new com.mbridge.msdk.video.bt.module.b.d(getContext(), this.f16804r, this.f16799m, this.A, this.C, b(), this.f16797k);
                } else {
                    this.C = new com.mbridge.msdk.video.bt.module.b.c(this.D, this.G);
                }
            } else {
                this.C = new com.mbridge.msdk.video.bt.module.b.d(getContext(), this.f16804r, this.f16799m, this.A, this.C, b(), this.f16797k);
            }
            CampaignEx campaignEx2 = this.A;
            if (campaignEx2 != null && campaignEx2.isActiveOm()) {
                this.am = com.mbridge.msdk.a.b.a(getContext(), false, this.A.getOmid(), this.A.getRequestId(), this.A.getId(), this.f16797k, this.B.s(), this.A.getRequestIdNotice());
            }
            registerErrorListener(new com.mbridge.msdk.video.bt.module.b.e(this.C));
            a(this.f16799m, this.A);
            setShowingTransparent();
            int layoutID = getLayoutID();
            if (layoutID <= 0) {
                a("layoutID not found");
                return;
            }
            View inflate = this.U.inflate(layoutID, (ViewGroup) null);
            this.z = inflate;
            addView(inflate, new RelativeLayout.LayoutParams(-1, -1));
            if (this.f15932a) {
                setMatchParent();
            }
            this.f15935d = findWindVaneWebView();
            MBridgeVideoView findMBridgeVideoView = findMBridgeVideoView();
            this.f15936e = findMBridgeVideoView;
            findMBridgeVideoView.setVideoLayout(this.A);
            this.f15936e.setIsIV(this.f16804r);
            this.f15936e.setUnitId(this.f16797k);
            this.f15936e.setCamPlayOrderCallback(this.E, this.S, this.F, this.T);
            if (this.w) {
                this.f15936e.setNotchPadding(this.M, this.N, this.O, this.P);
            }
            this.f15937f = findMBridgeContainerView();
            if (this.w) {
                this.f15937f.setNotchPadding(this.L, this.M, this.N, this.O, this.P);
            }
            if (!((this.f15936e == null || this.f15937f == null || !initViews()) ? false : true)) {
                this.f15934c.a("not found View IDS");
                if (this.f16796j != null) {
                    this.f16796j.finish();
                    return;
                }
                return;
            }
            this.f15933b = true;
            WindVaneWebView windVaneWebView = this.f15935d;
            this.H = new com.mbridge.msdk.video.signal.factory.b(this.f16796j, windVaneWebView, this.f15936e, this.f15937f, this.A, new e());
            CampaignEx campaignEx3 = this.A;
            if (campaignEx3 != null && campaignEx3.getDynamicTempCode() == 5 && (list = this.S) != null) {
                this.H.a(list);
            }
            registerJsFactory(this.H);
            com.mbridge.msdk.foundation.c.b.a().a(this.f16797k + "_1", new com.mbridge.msdk.foundation.c.a() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.5
                @Override // com.mbridge.msdk.foundation.c.a
                public final void a() {
                    String str;
                    MBTempContainer.this.onPause();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                            jSONObject.put("status", 1);
                        }
                        str = jSONObject.toString();
                    } catch (Throwable th) {
                        aa.b(MBTempContainer.y, th.getMessage(), th);
                        str = "";
                    }
                    g.a().a((WebView) MBTempContainer.this.f15935d, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.c.a
                public final void b() {
                    String str;
                    MBTempContainer.this.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                            jSONObject.put("status", 2);
                        }
                        str = jSONObject.toString();
                    } catch (Throwable th) {
                        aa.b(MBTempContainer.y, th.getMessage(), th);
                        str = "";
                    }
                    g.a().a((WebView) MBTempContainer.this.f15935d, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.c.a
                public final void a(String str) {
                    String str2;
                    MBTempContainer.this.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                            jSONObject.put("status", 2);
                        }
                        str2 = jSONObject.toString();
                    } catch (Throwable th) {
                        aa.b(MBTempContainer.y, th.getMessage(), th);
                        str2 = "";
                    }
                    g.a().a((WebView) MBTempContainer.this.f15935d, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
                }
            });
            if (windVaneWebView != null) {
                ViewGroup viewGroup2 = (ViewGroup) this.z.findViewById(t.a(getContext(), "mbridge_video_templete_webview_parent", "id"));
                windVaneWebView.setApiManagerJSFactory(this.H);
                if (windVaneWebView.getParent() != null) {
                    defaultLoad(0, "preload template webview is null or load error");
                    return;
                }
                if (windVaneWebView.getObject() instanceof j) {
                    this.H.a((j) windVaneWebView.getObject());
                    getJSCommon().a(this.f16803q);
                    getJSCommon().a(this.f16797k);
                    getJSCommon().a(this.f16799m);
                    getJSCommon().a(new e());
                    CampaignEx campaignEx4 = this.A;
                    if (campaignEx4 != null && (campaignEx4.isMraid() || this.A.isActiveOm())) {
                        com.mbridge.msdk.mbsignalcommon.mraid.d dVar = new com.mbridge.msdk.mbsignalcommon.mraid.d(getContext());
                        this.al = dVar;
                        dVar.c();
                        this.al.a();
                        this.al.a(new d.b() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.6
                            @Override // com.mbridge.msdk.mbsignalcommon.mraid.d.b
                            public final void a(double d2) {
                                aa.d(MBTempContainer.y, "volume is : " + d2);
                                try {
                                    if (!MBTempContainer.this.A.isMraid() || MBTempContainer.this.f15937f == null || MBTempContainer.this.f15937f.getH5EndCardView() == null) {
                                        return;
                                    }
                                    MBTempContainer.this.f15937f.getH5EndCardView().volumeChange(d2);
                                } catch (Exception e5) {
                                    aa.d(MBTempContainer.y, e5.getMessage());
                                }
                            }
                        });
                    }
                    getJSContainerModule().readyStatus(((j) windVaneWebView.getObject()).o());
                    try {
                        if (this.f15935d != null) {
                            int i3 = getResources().getConfiguration().orientation;
                            if (d()) {
                                i2 = af.j(getContext());
                                h2 = af.k(getContext());
                                if (af.a(getContext())) {
                                    int l2 = af.l(getContext());
                                    if (i3 == 2) {
                                        i2 += l2;
                                    } else {
                                        h2 += l2;
                                    }
                                }
                            } else {
                                i2 = af.i(getContext());
                                h2 = af.h(getContext());
                            }
                            int c2 = this.A.getRewardTemplateMode().c();
                            if (c(this.A) == 1) {
                                c2 = i3;
                            }
                            getJSNotifyProxy().a(i3, c2, i2, h2);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(com.mbridge.msdk.foundation.same.a.f13631k, af.e(getContext()));
                            try {
                                if (this.f16801o != null) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("name", this.f16801o.a());
                                    jSONObject2.put("amount", this.f16801o.b());
                                    jSONObject2.put("id", this.f16802p);
                                    jSONObject.put("userId", this.f16800n);
                                    jSONObject.put("reward", jSONObject2);
                                    jSONObject.put("playVideoMute", this.f16803q);
                                    jSONObject.put("extra", this.R);
                                }
                            } catch (JSONException e5) {
                                aa.a(y, e5.getMessage());
                            } catch (Exception e6) {
                                aa.a(y, e6.getMessage());
                            }
                            String jSONObject3 = jSONObject.toString();
                            try {
                                HashMap hashMap = new HashMap();
                                hashMap.put("type", "2");
                                hashMap.put("update", "1");
                                m.a().a("2000133", this.A, hashMap);
                            } catch (Exception unused) {
                            }
                            getJSNotifyProxy().a(jSONObject3);
                            g.a().a((WebView) this.f15935d, "oncutoutfetched", Base64.encodeToString(this.Q.getBytes(), 0));
                            getJSCommon().b(true);
                            loadModuleDatas();
                            this.f15938g.postDelayed(this.f15939h, 2000L);
                        }
                    } catch (Exception e7) {
                        if (MBridgeConstans.DEBUG) {
                            e7.printStackTrace();
                        }
                    }
                    ((j) windVaneWebView.getObject()).f16490l.a();
                    if (this.w) {
                        getJSCommon().e(this.W);
                    }
                }
                if (getJSCommon().a() == 1 && (viewGroup = (ViewGroup) this.z.findViewById(t.a(getContext(), "mbridge_video_templete_webview_parent", "id"))) != null) {
                    ((ViewGroup) this.z).removeView(viewGroup);
                    ((ViewGroup) this.z).addView(viewGroup, 1);
                }
                viewGroup2.addView(windVaneWebView, new ViewGroup.LayoutParams(-1, -1));
                g();
                return;
            }
            defaultLoad(0, "preload template webview is null or load error");
        } catch (Throwable th) {
            th.printStackTrace();
            a("onCreate error" + th);
        }
    }

    public void loadModuleDatas() {
        int e2;
        int i2;
        j b2 = b(this.A);
        int k2 = b2 != null ? b2.k() : 0;
        if (k2 != 0) {
            this.f16803q = k2;
        }
        int f2 = this.f16799m.f();
        int c2 = c();
        int i3 = c2 != 0 ? c2 : f2;
        this.f15936e.setSoundState(this.f16803q);
        this.f15936e.setCampaign(this.A);
        this.f15936e.setPlayURL(this.B.s());
        CampaignEx campaignEx = this.A;
        if (campaignEx != null && campaignEx.getVst() > -2) {
            e2 = this.A.getVst();
        } else {
            e2 = this.f16799m.e();
        }
        CampaignEx campaignEx2 = this.A;
        if (campaignEx2 != null && campaignEx2.getDynamicTempCode() == 5 && (i2 = this.F) > 1) {
            e2 = a(e2, i2);
            this.A.setVst(e2);
        }
        this.f15936e.setVideoSkipTime(e2);
        this.f15936e.setCloseAlert(this.f16799m.i());
        this.f15936e.setBufferTimeout(h());
        int i4 = e2;
        this.f15936e.setNotifyListener(new com.mbridge.msdk.video.module.a.a.n(this.H, this.A, this.f16801o, this.B, b(), this.f16797k, i3, e2, new f(), this.f16799m.z(), this.w, this.f16799m.D()));
        this.f15936e.setShowingTransparent(this.af);
        this.f15936e.setAdSession(this.am);
        if (this.f16804r && (this.t == com.mbridge.msdk.foundation.same.a.f13635o || this.t == com.mbridge.msdk.foundation.same.a.f13636p)) {
            this.f15936e.setIVRewardEnable(this.t, this.u, this.v);
            this.f15936e.setDialogRole(getJSCommon() != null ? getJSCommon().h() : 1);
        }
        this.f15937f.setCampaign(this.A);
        this.f15937f.addOrderViewData(this.S);
        this.f15937f.setUnitID(this.f16797k);
        this.f15937f.setCloseDelayTime(i());
        this.f15937f.setPlayCloseBtnTm(this.f16799m.h());
        this.f15937f.setVideoInteractiveType(this.f16799m.g());
        this.f15937f.setEndscreenType(this.f16799m.q());
        this.f15937f.setVideoSkipTime(i4);
        this.f15937f.setShowingTransparent(this.af);
        this.f15937f.setJSFactory(this.H);
        if (this.A.getPlayable_ads_without_video() == 2) {
            this.f15937f.setNotifyListener(new com.mbridge.msdk.video.module.a.a.h(this.A, this.B, this.f16801o, b(), this.f16797k, new d(), this.f16799m.z(), this.w));
            this.f15937f.preLoadData(this.H);
            this.f15937f.showPlayableView();
        } else {
            this.f15937f.setNotifyListener(new com.mbridge.msdk.video.module.a.a.c(this.H, this.A, this.f16801o, this.B, b(), this.f16797k, new c(this.f16796j, this.A), this.f16799m.z(), this.w));
            this.f15937f.preLoadData(this.H);
            this.f15936e.preLoadData(this.H);
        }
        if (this.af) {
            this.f15937f.setMBridgeClickMiniCardViewTransparent();
        }
    }

    static /* synthetic */ void m(MBTempContainer mBTempContainer) {
        try {
            if (mBTempContainer.D != null) {
                if (mBTempContainer.f16804r && (mBTempContainer.t == com.mbridge.msdk.foundation.same.a.f13635o || mBTempContainer.t == com.mbridge.msdk.foundation.same.a.f13636p)) {
                    com.mbridge.msdk.video.bt.module.a.b bVar = mBTempContainer.D;
                    boolean z = true;
                    if (mBTempContainer.J != 1) {
                        z = false;
                    }
                    bVar.a(z, mBTempContainer.I);
                }
                mBTempContainer.D.a(mBTempContainer.G, mBTempContainer.ac, mBTempContainer.f16801o);
                return;
            }
            if (mBTempContainer.f16796j != null) {
                mBTempContainer.f16796j.finish();
            }
        } catch (Exception unused) {
            if (mBTempContainer.f16796j != null) {
                mBTempContainer.f16796j.finish();
            }
        }
    }

    static /* synthetic */ void F(MBTempContainer mBTempContainer) {
        if (mBTempContainer.isLoadSuccess()) {
            mBTempContainer.f16796j.runOnUiThread(new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.7
                @Override // java.lang.Runnable
                public final void run() {
                    MBTempContainer.this.aa.setBackgroundColor(0);
                    MBTempContainer.this.aa.setVisibility(0);
                    MBTempContainer.this.aa.bringToFront();
                }
            });
        }
    }

    static /* synthetic */ void H(MBTempContainer mBTempContainer) {
        if (mBTempContainer.isLoadSuccess()) {
            mBTempContainer.f16796j.runOnUiThread(new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.8
                @Override // java.lang.Runnable
                public final void run() {
                    MBTempContainer.this.aa.setVisibility(8);
                }
            });
        }
    }
}
