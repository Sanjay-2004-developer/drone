package com.mbridge.msdk.video.p396bt.module;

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
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7740o;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbsignalcommon.mraid.C7872c;
import com.mbridge.msdk.mbsignalcommon.mraid.C7873d;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.p304a.C7312b;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.scheme.applet.AppletModelManager;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8274a;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.module.p415a.p416a.C8376a;
import com.mbridge.msdk.video.module.p415a.p416a.C8377b;
import com.mbridge.msdk.video.module.p415a.p416a.C8378c;
import com.mbridge.msdk.video.module.p415a.p416a.C8381f;
import com.mbridge.msdk.video.module.p415a.p416a.C8383h;
import com.mbridge.msdk.video.module.p415a.p416a.C8388m;
import com.mbridge.msdk.video.module.p415a.p416a.C8389n;
import com.mbridge.msdk.video.module.p417b.C8392b;
import com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8257b;
import com.mbridge.msdk.video.p396bt.module.p399b.C8260c;
import com.mbridge.msdk.video.p396bt.module.p399b.C8261d;
import com.mbridge.msdk.video.p396bt.module.p399b.C8262e;
import com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h;
import com.mbridge.msdk.video.p396bt.p397a.C8221c;
import com.mbridge.msdk.video.signal.container.AbstractJSContainer;
import com.mbridge.msdk.video.signal.factory.C8506b;
import com.mbridge.msdk.video.signal.p419a.C8397c;
import com.mbridge.msdk.video.signal.p419a.C8404j;
import com.mbridge.msdk.videocommon.C8511a;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.p423d.C8519a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MBTempContainer extends AbstractJSContainer {

    /* renamed from: y */
    private static final String f23146y = "MBTempContainer";

    /* renamed from: A */
    private CampaignEx f23147A;

    /* renamed from: B */
    private C8522a f23148B;

    /* renamed from: C */
    private InterfaceC8265h f23149C;

    /* renamed from: D */
    private InterfaceC8257b f23150D;

    /* renamed from: E */
    private InterfaceC8274a f23151E;

    /* renamed from: F */
    private int f23152F;

    /* renamed from: G */
    private String f23153G;

    /* renamed from: H */
    private C8506b f23154H;

    /* renamed from: I */
    private int f23155I;

    /* renamed from: J */
    private int f23156J;

    /* renamed from: K */
    private boolean f23157K;

    /* renamed from: L */
    private int f23158L;

    /* renamed from: M */
    private int f23159M;

    /* renamed from: N */
    private int f23160N;

    /* renamed from: O */
    private int f23161O;

    /* renamed from: P */
    private int f23162P;

    /* renamed from: Q */
    private String f23163Q;

    /* renamed from: R */
    private String f23164R;

    /* renamed from: S */
    private List<CampaignEx> f23165S;

    /* renamed from: T */
    private int f23166T;

    /* renamed from: U */
    private LayoutInflater f23167U;

    /* renamed from: V */
    private int f23168V;

    /* renamed from: W */
    private int f23169W;

    /* renamed from: a */
    protected boolean f23170a;

    /* renamed from: aa */
    private View f23171aa;

    /* renamed from: ab */
    private boolean f23172ab;

    /* renamed from: ac */
    private boolean f23173ac;

    /* renamed from: ad */
    private boolean f23174ad;

    /* renamed from: ae */
    private boolean f23175ae;

    /* renamed from: af */
    private boolean f23176af;

    /* renamed from: ag */
    private boolean f23177ag;

    /* renamed from: ah */
    private boolean f23178ah;

    /* renamed from: ai */
    private boolean f23179ai;

    /* renamed from: aj */
    private boolean f23180aj;

    /* renamed from: ak */
    private boolean f23181ak;

    /* renamed from: al */
    private C7873d f23182al;

    /* renamed from: am */
    private AdSession f23183am;

    /* renamed from: an */
    private MediaEvents f23184an;

    /* renamed from: ao */
    private Runnable f23185ao;

    /* renamed from: ap */
    private boolean f23186ap;

    /* renamed from: b */
    protected boolean f23187b;

    /* renamed from: c */
    protected InterfaceC8230a f23188c;

    /* renamed from: d */
    protected WindVaneWebView f23189d;

    /* renamed from: e */
    protected MBridgeVideoView f23190e;

    /* renamed from: f */
    protected MBridgeContainerView f23191f;

    /* renamed from: g */
    protected Handler f23192g;

    /* renamed from: h */
    protected Runnable f23193h;

    /* renamed from: i */
    protected Runnable f23194i;

    /* renamed from: z */
    private View f23195z;

    public void preload() {
    }

    public void setMediaPlayerUrl(String str) {
    }

    public MBTempContainer(Context context) {
        super(context);
        this.f23152F = 1;
        this.f23153G = "";
        this.f23155I = C7604a.f20495s;
        this.f23157K = false;
        this.f23163Q = "";
        this.f23165S = new ArrayList();
        this.f23166T = 0;
        this.f23170a = false;
        this.f23187b = false;
        this.f23188c = new InterfaceC8230a.a();
        this.f23192g = new Handler();
        this.f23168V = 0;
        this.f23169W = 0;
        this.f23193h = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.1
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.getActivityProxy().mo28506h() != 0) {
                    MBTempContainer.this.f23168V = -3;
                } else {
                    MBTempContainer.this.defaultLoad(-1, "WebView load timeout");
                }
            }
        };
        this.f23194i = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.2
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.getActivityProxy().mo28506h() != 0) {
                    MBTempContainer.this.f23168V = -4;
                } else {
                    MBTempContainer.this.defaultLoad(-3, "Signal Communication connect timeout");
                }
            }
        };
        this.f23172ab = false;
        this.f23173ac = false;
        this.f23174ad = false;
        this.f23176af = false;
        this.f23177ag = false;
        this.f23178ah = false;
        this.f23179ai = false;
        this.f23180aj = false;
        this.f23181ak = false;
        this.f23183am = null;
        this.f23184an = null;
        this.f23185ao = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.3
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.f23171aa != null) {
                    MBTempContainer.this.f23171aa.setVisibility(8);
                }
            }
        };
        this.f23186ap = false;
        init(context);
    }

    public MBTempContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23152F = 1;
        this.f23153G = "";
        this.f23155I = C7604a.f20495s;
        this.f23157K = false;
        this.f23163Q = "";
        this.f23165S = new ArrayList();
        this.f23166T = 0;
        this.f23170a = false;
        this.f23187b = false;
        this.f23188c = new InterfaceC8230a.a();
        this.f23192g = new Handler();
        this.f23168V = 0;
        this.f23169W = 0;
        this.f23193h = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.1
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.getActivityProxy().mo28506h() != 0) {
                    MBTempContainer.this.f23168V = -3;
                } else {
                    MBTempContainer.this.defaultLoad(-1, "WebView load timeout");
                }
            }
        };
        this.f23194i = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.2
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.getActivityProxy().mo28506h() != 0) {
                    MBTempContainer.this.f23168V = -4;
                } else {
                    MBTempContainer.this.defaultLoad(-3, "Signal Communication connect timeout");
                }
            }
        };
        this.f23172ab = false;
        this.f23173ac = false;
        this.f23174ad = false;
        this.f23176af = false;
        this.f23177ag = false;
        this.f23178ah = false;
        this.f23179ai = false;
        this.f23180aj = false;
        this.f23181ak = false;
        this.f23183am = null;
        this.f23184an = null;
        this.f23185ao = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.3
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.f23171aa != null) {
                    MBTempContainer.this.f23171aa.setVisibility(8);
                }
            }
        };
        this.f23186ap = false;
        init(context);
    }

    public void init(Context context) {
        this.f23167U = LayoutInflater.from(context);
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
            this.f23165S = list;
        }
        this.f23166T = i2;
    }

    public void registerErrorListener(InterfaceC8230a interfaceC8230a) {
        this.f23188c = interfaceC8230a;
    }

    public int findID(String str) {
        return C7745t.m26412a(getContext(), str, "id");
    }

    public int findLayout(String str) {
        return C7745t.m26412a(getContext(), str, TtmlNode.TAG_LAYOUT);
    }

    /* renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$a */
    public interface InterfaceC8230a {
        /* renamed from: a */
        void mo28040a(String str);

        /* renamed from: a */
        void mo28041a(boolean z);

        /* renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$a$a */
        public static class a implements InterfaceC8230a {

            /* renamed from: a */
            private boolean f23204a = false;

            @Override // com.mbridge.msdk.video.p396bt.module.MBTempContainer.InterfaceC8230a
            /* renamed from: a */
            public void mo28040a(String str) {
                C7712aa.m26198d("ActivityErrorListener", str);
                this.f23204a = true;
            }

            @Override // com.mbridge.msdk.video.p396bt.module.MBTempContainer.InterfaceC8230a
            /* renamed from: a */
            public final void mo28041a(boolean z) {
                this.f23204a = z;
            }
        }
    }

    public boolean isLoadSuccess() {
        return this.f23187b;
    }

    /* renamed from: c */
    private int m28004c() {
        C8404j b2 = m28674b(this.f23147A);
        if (b2 != null) {
            return b2.m28532j();
        }
        return 0;
    }

    /* renamed from: d */
    private boolean m28009d() {
        C8404j b2 = m28674b(this.f23147A);
        if (b2 != null) {
            return b2.m28535m();
        }
        return false;
    }

    /* renamed from: e */
    private boolean m28011e() {
        MBridgeVideoView mBridgeVideoView = this.f23190e;
        if (mBridgeVideoView != null) {
            return mBridgeVideoView.isShowingAlertView() || this.f23190e.isRewardPopViewShowing();
        }
        return false;
    }

    public void superDefaultLoad(int i2, String str) {
        this.f23192g.removeCallbacks(this.f23193h);
        this.f23192g.removeCallbacks(this.f23194i);
        this.f23188c.mo28041a(true);
        WindVaneWebView windVaneWebView = this.f23189d;
        if (windVaneWebView != null) {
            windVaneWebView.setVisibility(8);
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    /* renamed from: a */
    protected final void mo28039a(String str) {
        InterfaceC8265h interfaceC8265h = this.f23149C;
        if (interfaceC8265h != null) {
            interfaceC8265h.mo27490a(str);
        }
        super.mo28039a(str);
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onPause() {
        super.onPause();
        this.f23174ad = true;
        try {
            getJSVideoModule().videoOperate(2);
            MBridgeContainerView mBridgeContainerView = this.f23191f;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.setOnPause();
            }
            MBridgeVideoView mBridgeVideoView = this.f23190e;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.onActivityPause();
            }
        } catch (Throwable th) {
            C7712aa.m26196b(f23146y, th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onResume() {
        Runnable runnable;
        super.onResume();
        int i2 = this.f23168V;
        if (i2 == -3) {
            runnable = this.f23193h;
        } else {
            runnable = i2 == -4 ? this.f23194i : null;
        }
        if (runnable != null) {
            runnable.run();
            this.f23168V = 0;
        }
        try {
            if (this.f23190e != null && !m28011e() && !this.f23190e.isMiniCardShowing() && !C7532b.f20158c) {
                this.f23190e.setCover(false);
            }
            MBridgeVideoView mBridgeVideoView = this.f23190e;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.onActivityResume();
            }
            MBridgeContainerView mBridgeContainerView = this.f23191f;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.setOnResume();
            }
            if (this.f23174ad && !m28011e() && !C7532b.f20158c) {
                getJSVideoModule().videoOperate(1);
            }
            if (this.f24297j != null) {
                C7717af.m26257a(this.f24297j.getWindow().getDecorView());
            }
            if (this.f23176af && this.f23177ag && this.f24297j != null) {
                this.f24297j.finish();
            }
        } catch (Throwable th) {
            C7712aa.m26196b(f23146y, th.getMessage(), th);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onStop() {
        super.onStop();
        MBridgeVideoView mBridgeVideoView = this.f23190e;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setCover(true);
            this.f23190e.onActivityStop();
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onDestroy() {
        CampaignEx campaignEx;
        if (this.f23157K) {
            return;
        }
        boolean z = true;
        this.f23157K = true;
        super.onDestroy();
        try {
            MBridgeVideoView mBridgeVideoView = this.f23190e;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.releasePlayer();
            }
            WindVaneWebView windVaneWebView = this.f23189d;
            if (windVaneWebView != null) {
                ViewGroup viewGroup = (ViewGroup) windVaneWebView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                this.f23189d.clearWebView();
                C7697m.m26065a().m26080a(this.f23147A);
                this.f23189d.release();
            }
            if (this.f23150D != null) {
                this.f23150D = null;
            }
            this.f23192g.removeCallbacks(this.f23193h);
            this.f23192g.removeCallbacks(this.f23194i);
            getJSCommon().mo28523e();
            if (this.f24305r) {
                C7354f.m24384a().m24400e(this.f24298k);
            }
            if (!this.f23172ab) {
                try {
                    this.f23172ab = true;
                    CampaignEx campaignEx2 = this.f23147A;
                    if (campaignEx2 != null && campaignEx2.getPlayable_ads_without_video() == 2) {
                        this.f23173ac = true;
                    }
                    if (this.f23149C != null) {
                        if (this.f24305r && (this.f24307t == C7604a.f20491o || this.f24307t == C7604a.f20492p)) {
                            InterfaceC8265h interfaceC8265h = this.f23149C;
                            if (this.f23156J != 1) {
                                z = false;
                            }
                            interfaceC8265h.mo27492a(z, this.f23155I);
                        }
                        if (!this.f23173ac) {
                            this.f24302o.m28728a(0);
                        }
                        this.f23149C.mo27493a(this.f23173ac, this.f24302o);
                    }
                    this.f23192g.removeCallbacks(this.f23185ao);
                    if (((!this.f24305r && !this.f24310w) || ((campaignEx = this.f23147A) != null && campaignEx.isDynamicView())) && this.f23173ac) {
                        C7712aa.m26192a(f23146y, "sendToServerRewardInfo");
                        C8392b.m28487a(this.f23147A, this.f24302o, this.f24298k, this.f24301n, this.f23164R);
                    }
                    if (!this.f24310w) {
                        if (this.f24305r) {
                            C8511a.m28684b(287, this.f23147A);
                        } else {
                            C8511a.m28684b(94, this.f23147A);
                        }
                    }
                    MBridgeContainerView mBridgeContainerView = this.f23191f;
                    if (mBridgeContainerView != null) {
                        mBridgeContainerView.release();
                    }
                } catch (Throwable th) {
                    C7712aa.m26196b(f23146y, th.getMessage(), th);
                }
            }
            if (!this.f23175ae) {
                m28014f();
            }
            C7873d c7873d = this.f23182al;
            if (c7873d != null) {
                c7873d.m27060d();
            }
            AdSession adSession = this.f23183am;
            if (adSession != null) {
                adSession.removeAllFriendlyObstructions();
                this.f23183am.finish();
                this.f23183am = null;
            }
            if (!this.f24310w) {
                if (isLoadSuccess()) {
                    this.f23192g.postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (MBTempContainer.this.f24297j != null) {
                                MBTempContainer.this.f24297j.finish();
                            }
                        }
                    }, 100L);
                } else if (this.f24297j != null) {
                    this.f24297j.finish();
                }
            }
            if (!this.f23175ae) {
                m28014f();
            }
            C8221c.m27912a().m27956f(this.f23153G);
        } catch (Throwable th2) {
            C7712aa.m26192a(f23146y, th2.getMessage());
        }
    }

    /* renamed from: f */
    private void m28014f() {
        C7700p c7700p = new C7700p(getContext());
        CampaignEx campaignEx = this.f23147A;
        if (campaignEx != null) {
            c7700p.m26121a(campaignEx.getRequestId(), this.f23147A.getRequestIdNotice(), this.f23147A.getId(), this.f24298k, C7872c.m27054a(this.f23147A.getId()), this.f23147A.isBidCampaign());
            C7872c.m27055b(this.f23147A.getId());
            this.f23175ae = true;
        }
    }

    public void setShowingTransparent() {
        int m26412a;
        boolean m28009d = m28009d();
        this.f23176af = m28009d;
        if (m28009d || (m26412a = C7745t.m26412a(getContext(), "mbridge_reward_theme", TtmlNode.TAG_STYLE)) <= 1 || this.f24297j == null) {
            return;
        }
        this.f24297j.setTheme(m26412a);
    }

    /* renamed from: g */
    private void m28017g() {
        AdSession adSession = this.f23183am;
        if (adSession != null) {
            try {
                adSession.addFriendlyObstruction(this.f23191f, FriendlyObstructionPurpose.OTHER, null);
                View view = this.f23171aa;
                if (view != null) {
                    this.f23183am.addFriendlyObstruction(view, FriendlyObstructionPurpose.OTHER, null);
                }
                WindVaneWebView windVaneWebView = this.f23189d;
                if (windVaneWebView != null) {
                    this.f23183am.addFriendlyObstruction(windVaneWebView, FriendlyObstructionPurpose.OTHER, null);
                }
                AdEvents createAdEvents = AdEvents.createAdEvents(this.f23183am);
                this.f23184an = MediaEvents.createMediaEvents(this.f23183am);
                this.f23183am.start();
                createAdEvents.loaded(VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE));
                this.f23190e.setVideoEvents(this.f23184an);
                if (createAdEvents != null) {
                    createAdEvents.impressionOccurred();
                }
            } catch (Exception e2) {
                C7712aa.m26192a("omsdk", e2.getMessage());
            }
        }
    }

    public void receiveSuccess() {
        C7712aa.m26192a(f23146y, "receiveSuccess ,start hybrid");
        this.f23192g.removeCallbacks(this.f23194i);
        this.f23192g.postDelayed(this.f23185ao, 250L);
    }

    public void defaultLoad(int i2, String str) {
        int m28798e;
        int i3;
        superDefaultLoad(i2, str);
        if (isLoadSuccess()) {
            if (this.f23147A.getPlayable_ads_without_video() == 2) {
                this.f23191f.setCampaign(this.f23147A);
                this.f23191f.addOrderViewData(this.f23165S);
                this.f23191f.setUnitID(this.f24298k);
                this.f23191f.setCloseDelayTime(m28020i());
                this.f23191f.setPlayCloseBtnTm(this.f24300m.m28804h());
                this.f23191f.setNotifyListener(new C8383h(this.f23147A, this.f23148B, this.f24302o, m28675b(), this.f24298k, new C8233d(), this.f24300m.m28839z(), this.f24310w));
                this.f23191f.preLoadData(this.f23154H);
                this.f23191f.showPlayableView();
            } else {
                m27999a(i2, str);
                this.f23171aa.setVisibility(8);
                loadModuleDatas();
                int m28800f = this.f24300m.m28800f();
                int m28004c = m28004c();
                int i4 = m28004c != 0 ? m28004c : m28800f;
                CampaignEx campaignEx = this.f23147A;
                if (campaignEx != null && campaignEx.isDynamicView()) {
                    this.f23190e.setContainerViewOnNotifyListener(new C8232c(this.f24297j, this.f23147A));
                }
                CampaignEx campaignEx2 = this.f23147A;
                if (campaignEx2 != null && campaignEx2.getVst() > -2) {
                    m28798e = this.f23147A.getVst();
                } else {
                    m28798e = this.f24300m.m28798e();
                }
                CampaignEx campaignEx3 = this.f23147A;
                if (campaignEx3 != null && campaignEx3.getDynamicTempCode() == 5 && (i3 = this.f23152F) > 1) {
                    m28798e = m27995a(m28798e, i3);
                    this.f23147A.setVst(m28798e);
                }
                int i5 = m28798e;
                this.f23190e.setVideoSkipTime(i5);
                MBridgeVideoView mBridgeVideoView = this.f23190e;
                mBridgeVideoView.setNotifyListener(new C8388m(mBridgeVideoView, this.f23191f, this.f23147A, this.f24302o, this.f23148B, m28675b(), this.f24298k, i4, i5, new C8235f(), this.f24300m.m28839z(), this.f24310w, this.f24300m.m28781D()));
                this.f23190e.defaultShow();
                MBridgeContainerView mBridgeContainerView = this.f23191f;
                mBridgeContainerView.setNotifyListener(new C8377b(this.f23190e, mBridgeContainerView, this.f23147A, this.f24302o, this.f23148B, m28675b(), this.f24298k, new C8232c(this.f24297j, this.f23147A), this.f24300m.m28839z(), this.f24310w));
                this.f23191f.defaultShow();
            }
            m28017g();
            return;
        }
        m27999a(i2, str);
        if (this.f24297j != null) {
            this.f24297j.finish();
        }
    }

    public int getLayoutID() {
        return findLayout(this.f23176af ? "mbridge_reward_activity_video_templete_transparent" : "mbridge_reward_activity_video_templete");
    }

    public WindVaneWebView findWindVaneWebView() {
        C8511a.a m28679a;
        try {
            if (this.f24310w) {
                CampaignEx campaignEx = this.f23147A;
                if (campaignEx == null || campaignEx.getRewardTemplateMode() == null) {
                    return null;
                }
                C8511a.a m28680a = C8511a.m28680a(this.f24298k + "_" + this.f23147A.getId() + "_" + this.f23147A.getRequestId() + "_" + this.f23147A.getRewardTemplateMode().m25412e());
                if (m28680a != null) {
                    return m28680a.m28690a();
                }
                return null;
            }
            if (this.f24305r) {
                m28679a = C8511a.m28679a(287, this.f23147A);
            } else {
                m28679a = C8511a.m28679a(94, this.f23147A);
            }
            if (m28679a == null || !m28679a.m28695c()) {
                return null;
            }
            if (this.f24305r) {
                C8511a.m28684b(287, this.f23147A);
            } else {
                C8511a.m28684b(94, this.f23147A);
            }
            WindVaneWebView m28690a = m28679a.m28690a();
            if (this.f23176af) {
                m28690a.setWebViewTransparent();
            }
            return m28690a;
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
        this.f23171aa = findViewById;
        return findViewById != null;
    }

    public boolean canBackPress() {
        MBridgeContainerView mBridgeContainerView = this.f23191f;
        return mBridgeContainerView == null || mBridgeContainerView.canBackPress();
    }

    public void onBackPressed() {
        MBridgeContainerView mBridgeContainerView;
        MBridgeContainerView mBridgeContainerView2;
        MBridgeVideoView mBridgeVideoView;
        MBridgeVideoView mBridgeVideoView2;
        if (this.f23176af && (mBridgeVideoView2 = this.f23190e) != null) {
            mBridgeVideoView2.notifyVideoClose();
            return;
        }
        if (this.f23178ah && (mBridgeVideoView = this.f23190e) != null) {
            if (mBridgeVideoView.isMiniCardShowing()) {
                MBridgeContainerView mBridgeContainerView3 = this.f23191f;
                if (mBridgeContainerView3 != null) {
                    mBridgeContainerView3.onMiniEndcardBackPress();
                    return;
                }
                return;
            }
            this.f23190e.onBackPress();
            return;
        }
        if (this.f23180aj && (mBridgeContainerView2 = this.f23191f) != null) {
            mBridgeContainerView2.onPlayableBackPress();
            return;
        }
        if (this.f23179ai && (mBridgeContainerView = this.f23191f) != null) {
            mBridgeContainerView.onEndcardBackPress();
        }
        if (getJSCommon().mo28518b()) {
            if (getJSContainerModule() == null || !getJSContainerModule().miniCardShowing()) {
                getActivityProxy().mo28505g();
                return;
            }
            return;
        }
        if (canBackPress()) {
            if (this.f24297j == null || this.f24310w || this.f23181ak) {
                return;
            }
            this.f23181ak = true;
            this.f24297j.onBackPressed();
            return;
        }
        C7712aa.m26192a(f23146y, "onBackPressed can't excute");
    }

    /* renamed from: a */
    private void m27999a(int i2, String str) {
        try {
            C7601n c7601n = new C7601n();
            c7601n.m25644s("2000037");
            c7601n.m25626j("code=" + i2 + ",desc=" + str);
            CampaignEx campaignEx = this.f23147A;
            c7601n.m25624i((campaignEx == null || campaignEx.getRewardTemplateMode() == null) ? "" : this.f23147A.getRewardTemplateMode().m25412e());
            c7601n.m25640q(this.f24298k);
            CampaignEx campaignEx2 = this.f23147A;
            c7601n.m25642r(campaignEx2 != null ? campaignEx2.getId() : "");
            CampaignEx campaignEx3 = this.f23147A;
            if (campaignEx3 != null && !TextUtils.isEmpty(campaignEx3.getRequestId())) {
                c7601n.m25634n(this.f23147A.getRequestId());
            }
            CampaignEx campaignEx4 = this.f23147A;
            if (campaignEx4 != null && !TextUtils.isEmpty(campaignEx4.getRequestIdNotice())) {
                c7601n.m25638p(this.f23147A.getRequestIdNotice());
            }
            int m26456r = C7748w.m26456r(getContext());
            c7601n.m25612d(m26456r);
            c7601n.m25650v(C7748w.m26421a(getContext(), m26456r));
            C8392b.m28491a(C7601n.m25592e(c7601n), this.f24298k);
        } catch (Throwable th) {
            C7712aa.m26196b(f23146y, th.getMessage(), th);
        }
    }

    /* renamed from: h */
    private int m28018h() {
        try {
            C8519a m28768b = C8520b.m28756a().m28768b();
            if (m28768b == null) {
                C8520b.m28756a().m28771c();
            }
            if (m28768b != null) {
                return (int) m28768b.m28751h();
            }
            return 5;
        } catch (Throwable th) {
            th.printStackTrace();
            return 5;
        }
    }

    /* renamed from: i */
    private int m28020i() {
        CampaignEx campaignEx = this.f23147A;
        if (campaignEx == null) {
            return 1;
        }
        boolean m26276b = C7717af.m26276b(MBridgeConstans.DYNAMIC_VIEW_KEY_CLOSE_BTN_DELATE, campaignEx.getendcard_url());
        int m26278c = C7717af.m26278c(this.f23147A.getendcard_url(), MBridgeConstans.DYNAMIC_VIEW_KEY_CLOSE_BTN_DELATE);
        if (m26276b && m26278c >= 0) {
            return m26278c;
        }
        if (this.f23147A.getCbd() > -2) {
            return this.f23147A.getCbd();
        }
        return this.f24300m.m28820p();
    }

    /* renamed from: a */
    private int m27995a(int i2, int i3) {
        List<CampaignEx> list;
        if (i2 < 0 || (list = this.f23165S) == null || list.size() == 0 || i3 <= 1) {
            return i2;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i3 - 1; i5++) {
            if (this.f23165S.get(i5) != null) {
                i4 += this.f23165S.get(i5).getVideoLength();
            }
        }
        if (i2 > i4) {
            return i2 - i4;
        }
        return 0;
    }

    /* renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$f */
    private final class C8235f extends C8381f {
        private C8235f() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x007f, code lost:
        
            if (r6.f23209a.f23147A.isCampaignIsFiltered() != false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0175, code lost:
        
            if (r6.f23209a.f23147A.isCampaignIsFiltered() != false) goto L64;
         */
        @Override // com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void mo28042a(int r7, java.lang.Object r8) {
            /*
                Method dump skipped, instructions count: 440
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.p396bt.module.MBTempContainer.C8235f.mo28042a(int, java.lang.Object):void");
        }
    }

    /* renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$c */
    private final class C8232c extends C8376a {
        public C8232c(Activity activity, CampaignEx campaignEx) {
            super(activity, campaignEx);
        }

        @Override // com.mbridge.msdk.video.module.p415a.p416a.C8376a, com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
        /* renamed from: a */
        public final void mo28042a(int i2, Object obj) {
            if (i2 != 108) {
                if (i2 != 113) {
                    if (i2 == 117) {
                        if (MBTempContainer.this.f23190e != null) {
                            MBTempContainer.this.f23190e.setVisible(4);
                        }
                        MBTempContainer.this.f23179ai = true;
                        MBTempContainer.this.f23149C.mo27495b(MBTempContainer.this.f24299l, MBTempContainer.this.f24298k);
                    } else if (i2 == 126 || i2 == 128) {
                        MBTempContainer.this.f23149C.mo27494a(false, MBTempContainer.this.f24299l, MBTempContainer.this.f24298k);
                    } else {
                        switch (i2) {
                            case 103:
                            case 104:
                                MBTempContainer.m28025m(MBTempContainer.this);
                                break;
                            case 105:
                                MBTempContainer.this.getJSCommon().click(1, obj != null ? obj.toString() : "");
                                break;
                        }
                    }
                }
                MBTempContainer.this.f23149C.mo27494a(true, MBTempContainer.this.f24299l, MBTempContainer.this.f24298k);
            } else {
                MBTempContainer.this.getJSCommon().mo28511a(new C8397c.b(MBTempContainer.this.getJSCommon(), new C8234e()));
                MBTempContainer.this.getJSCommon().click(1, obj != null ? obj.toString() : "");
            }
            super.mo28042a(i2, obj);
        }
    }

    /* renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$d */
    private final class C8233d extends C8381f {
        private C8233d() {
        }

        @Override // com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
        /* renamed from: a */
        public final void mo28042a(int i2, Object obj) {
            String str;
            super.mo28042a(i2, obj);
            try {
                if (obj instanceof JSONObject) {
                    str = obj.toString();
                } else {
                    str = (String) obj;
                }
                if (MBTempContainer.this.f24305r && !TextUtils.isEmpty(str)) {
                    JSONObject jSONObject = new JSONObject(str);
                    int optInt = jSONObject.optInt("type");
                    int optInt2 = jSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                    if (optInt == 2) {
                        MBTempContainer.this.f23155I = C7604a.f20497u;
                    } else if (optInt != 3) {
                        MBTempContainer.this.f23155I = C7604a.f20495s;
                    } else {
                        MBTempContainer.this.f23155I = C7604a.f20496t;
                    }
                    MBTempContainer.this.f23156J = optInt2;
                }
            } catch (Exception unused) {
                C7712aa.m26198d("NotifyListener", "PlayableResultListener ERROR");
            }
            if (i2 == 120) {
                MBTempContainer.this.f23149C.mo27495b(MBTempContainer.this.f24299l, MBTempContainer.this.f24298k);
                return;
            }
            if (i2 == 126) {
                MBTempContainer.this.f23149C.mo27494a(false, MBTempContainer.this.f24299l, MBTempContainer.this.f24298k);
                return;
            }
            if (i2 != 127) {
                switch (i2) {
                    case 100:
                        MBTempContainer.this.f23180aj = true;
                        MBTempContainer.this.f23192g.postDelayed(MBTempContainer.this.f23185ao, 250L);
                        MBTempContainer.this.f23149C.mo27488a();
                        break;
                    case 101:
                    case 102:
                        MBTempContainer.this.getJSCommon().mo28521d();
                        break;
                    case 103:
                        MBTempContainer.this.f23173ac = true;
                        if (MBTempContainer.this.f23147A.isMraid()) {
                            MBTempContainer.m28025m(MBTempContainer.this);
                            break;
                        } else {
                            MBTempContainer.this.getJSCommon().mo28521d();
                            break;
                        }
                    case 104:
                        MBTempContainer.m28025m(MBTempContainer.this);
                        break;
                    case 105:
                        MBTempContainer.this.getJSCommon().click(1, obj != null ? obj.toString() : "");
                        break;
                }
                return;
            }
            MBTempContainer.this.f23173ac = true;
            MBTempContainer.this.f23149C.mo27488a();
            MBTempContainer.this.f23149C.mo27495b(MBTempContainer.this.f24299l, MBTempContainer.this.f24298k);
            MBTempContainer.this.getJSContainerModule().showEndcard(100);
        }
    }

    /* renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$e */
    private class C8234e extends C8397c.a {
        private C8234e() {
        }

        @Override // com.mbridge.msdk.video.signal.p419a.C8397c.a, com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: a */
        public final void mo28043a() {
            super.mo28043a();
            MBTempContainer.this.receiveSuccess();
        }

        @Override // com.mbridge.msdk.video.signal.p419a.C8397c.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onStartRedirection(Campaign campaign, String str) {
            super.onStartRedirection(campaign, str);
            MBTempContainer.m27987F(MBTempContainer.this);
            if (MBTempContainer.this.f23186ap) {
                MBTempContainer.this.onPause();
            }
        }

        @Override // com.mbridge.msdk.video.signal.p419a.C8397c.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onFinishRedirection(Campaign campaign, String str) {
            super.onFinishRedirection(campaign, str);
            MBTempContainer.this.f23177ag = true;
            MBTempContainer.m27989H(MBTempContainer.this);
            if (campaign != null && (campaign instanceof CampaignEx)) {
                try {
                    CampaignEx campaignEx = (CampaignEx) campaign;
                    String optString = new JSONObject(MBTempContainer.this.getJSVideoModule().getCurrentProgress()).optString(NotificationCompat.CATEGORY_PROGRESS, "");
                    if (campaignEx.getLinkType() == 3 && campaignEx.getEndcard_click_result() == 2 && optString.equals("1.0") && MBTempContainer.this.f24297j != null) {
                        if (!MBTempContainer.this.f24310w) {
                            MBTempContainer.this.f24297j.finish();
                        } else {
                            MBTempContainer.m28025m(MBTempContainer.this);
                        }
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            if (MBTempContainer.this.f23186ap) {
                MBTempContainer.this.onResume();
            }
        }

        @Override // com.mbridge.msdk.video.signal.p419a.C8397c.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onRedirectionFailed(Campaign campaign, String str) {
            super.onRedirectionFailed(campaign, str);
            MBTempContainer.m27989H(MBTempContainer.this);
            MBTempContainer.this.f23177ag = true;
        }

        @Override // com.mbridge.msdk.video.signal.p419a.C8397c.a, com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: a */
        public final void mo28045a(boolean z) {
            super.mo28045a(z);
            MBTempContainer.this.f23149C.mo27494a(z, MBTempContainer.this.f24299l, MBTempContainer.this.f24298k);
        }

        @Override // com.mbridge.msdk.video.signal.p419a.C8397c.a, com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: a */
        public final void mo28044a(int i2, String str) {
            super.mo28044a(i2, str);
            MBTempContainer.this.defaultLoad(i2, str);
        }

        @Override // com.mbridge.msdk.video.signal.p419a.C8397c.a, com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: b */
        public final void mo28046b() {
            super.mo28046b();
            if (MBTempContainer.this.f23192g != null) {
                MBTempContainer.this.f23192g.removeCallbacks(MBTempContainer.this.f23193h);
            }
        }
    }

    public void setCampaign(CampaignEx campaignEx) {
        this.f23147A = campaignEx;
        if (campaignEx != null) {
            if (TextUtils.isEmpty(campaignEx.getCampaignUnitId()) && !TextUtils.isEmpty(this.f24298k)) {
                campaignEx.setCampaignUnitId(this.f24298k);
            }
            AppletsModel appletsModel = AppletModelManager.getInstance().get(campaignEx);
            if (appletsModel != null) {
                this.f23186ap = appletsModel.isSupportWxScheme();
            }
            C7532b.m25161a().m25173a(campaignEx.getCampaignUnitId() + "_1", campaignEx);
        }
    }

    public CampaignEx getCampaign() {
        return this.f23147A;
    }

    public void setCampaignExpired(boolean z) {
        try {
            CampaignEx campaignEx = this.f23147A;
            if (campaignEx != null) {
                if (z) {
                    campaignEx.setSpareOfferFlag(1);
                    if (this.f24300m != null) {
                        if (this.f24300m.m28839z() == 1) {
                            this.f23147A.setCbt(1);
                        } else {
                            this.f23147A.setCbt(0);
                        }
                    }
                } else {
                    campaignEx.setSpareOfferFlag(0);
                    this.f23147A.setCbt(0);
                }
            }
        } catch (Exception e2) {
            C7712aa.m26198d(f23146y, e2.getMessage());
        }
    }

    public void setCampaignDownLoadTask(C8522a c8522a) {
        this.f23148B = c8522a;
    }

    public void setShowRewardListener(InterfaceC8265h interfaceC8265h) {
        this.f23149C = interfaceC8265h;
    }

    public void setMBridgeTempCallback(InterfaceC8257b interfaceC8257b) {
        this.f23150D = interfaceC8257b;
    }

    public void setCamPlayOrderCallback(InterfaceC8274a interfaceC8274a, int i2) {
        this.f23151E = interfaceC8274a;
        this.f23152F = i2;
    }

    public void setJSFactory(C8506b c8506b) {
        this.f23154H = c8506b;
    }

    public void setInstanceId(String str) {
        this.f23153G = str;
    }

    public String getInstanceId() {
        return this.f23153G;
    }

    public void setWebViewFront(int i2) {
        this.f23169W = i2;
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5, int i6) {
        this.f23158L = i2;
        this.f23159M = i3;
        this.f23160N = i4;
        this.f23161O = i5;
        this.f23162P = i6;
        String m26386a = C7740o.m26386a(i2, i3, i4, i5, i6);
        this.f23163Q = m26386a;
        C7712aa.m26198d(f23146y, m26386a);
        if (getJSCommon() != null && !TextUtils.isEmpty(this.f23163Q)) {
            getJSCommon().mo28516b(this.f23163Q);
            if (this.f23189d != null && !TextUtils.isEmpty(this.f23163Q)) {
                C7883g.m27078a().m27080a((WebView) this.f23189d, "oncutoutfetched", Base64.encodeToString(this.f23163Q.getBytes(), 0));
            }
        }
        MBridgeVideoView mBridgeVideoView = this.f23190e;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setNotchPadding(i3, i4, i5, i6);
        }
        MBridgeContainerView mBridgeContainerView = this.f23191f;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.setNotchPadding(i2, i3, i4, i5, i6);
        }
    }

    public void setDeveloperExtraData(String str) {
        this.f23164R = str;
    }

    /* renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$b */
    private static final class C8231b extends AppletSchemeCallBack {

        /* renamed from: a */
        private CampaignEx f23205a;

        public C8231b(CampaignEx campaignEx) {
            this.f23205a = campaignEx;
        }

        @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
        protected final void onRequestStart() {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a(MBTempContainer.f23146y, "start request wx scheme");
            }
        }

        @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
        protected final void onRequestSuccess(String str) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a(MBTempContainer.f23146y, "request wx scheme success");
            }
            try {
                CampaignEx campaignEx = this.f23205a;
                if (campaignEx != null) {
                    campaignEx.setDeepLinkUrl(str);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d(MBTempContainer.f23146y, e2.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
        protected final void onRequestFailed(int i2, String str, String str2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a(MBTempContainer.f23146y, "request wx scheme failed: errorCode: " + i2 + " errorMessage: " + str);
            }
            try {
                CampaignEx campaignEx = this.f23205a;
                if (campaignEx != null) {
                    campaignEx.setClickURL(str2);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d(MBTempContainer.f23146y, e2.getMessage());
                }
            }
        }
    }

    public void onCreate() {
        ViewGroup viewGroup;
        int m26299i;
        int m26296h;
        List<CampaignEx> list;
        AppletsModel appletsModel;
        if (this.f24300m == null) {
            this.f24300m = C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f24298k, this.f24305r);
        }
        try {
            if (this.f23147A != null) {
                try {
                    appletsModel = AppletModelManager.getInstance().get(this.f23147A);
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
                            appletsModel.requestWxAppletsScheme(0, new C8231b(this.f23147A));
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
        this.f23181ak = false;
        try {
            if (this.f24310w) {
                CampaignEx campaignEx = this.f23147A;
                if (campaignEx != null && campaignEx.isDynamicView()) {
                    this.f23149C = new C8261d(getContext(), this.f24305r, this.f24300m, this.f23147A, this.f23149C, m28675b(), this.f24298k);
                } else {
                    this.f23149C = new C8260c(this.f23150D, this.f23153G);
                }
            } else {
                this.f23149C = new C8261d(getContext(), this.f24305r, this.f24300m, this.f23147A, this.f23149C, m28675b(), this.f24298k);
            }
            CampaignEx campaignEx2 = this.f23147A;
            if (campaignEx2 != null && campaignEx2.isActiveOm()) {
                this.f23183am = C7312b.m23962a(getContext(), false, this.f23147A.getOmid(), this.f23147A.getRequestId(), this.f23147A.getId(), this.f24298k, this.f23148B.m28914s(), this.f23147A.getRequestIdNotice());
            }
            registerErrorListener(new C8262e(this.f23149C));
            m28671a(this.f24300m, this.f23147A);
            setShowingTransparent();
            int layoutID = getLayoutID();
            if (layoutID <= 0) {
                mo28039a("layoutID not found");
                return;
            }
            View inflate = this.f23167U.inflate(layoutID, (ViewGroup) null);
            this.f23195z = inflate;
            addView(inflate, new RelativeLayout.LayoutParams(-1, -1));
            if (this.f23170a) {
                setMatchParent();
            }
            this.f23189d = findWindVaneWebView();
            MBridgeVideoView findMBridgeVideoView = findMBridgeVideoView();
            this.f23190e = findMBridgeVideoView;
            findMBridgeVideoView.setVideoLayout(this.f23147A);
            this.f23190e.setIsIV(this.f24305r);
            this.f23190e.setUnitId(this.f24298k);
            this.f23190e.setCamPlayOrderCallback(this.f23151E, this.f23165S, this.f23152F, this.f23166T);
            if (this.f24310w) {
                this.f23190e.setNotchPadding(this.f23159M, this.f23160N, this.f23161O, this.f23162P);
            }
            this.f23191f = findMBridgeContainerView();
            if (this.f24310w) {
                this.f23191f.setNotchPadding(this.f23158L, this.f23159M, this.f23160N, this.f23161O, this.f23162P);
            }
            if (!((this.f23190e == null || this.f23191f == null || !initViews()) ? false : true)) {
                this.f23188c.mo28040a("not found View IDS");
                if (this.f24297j != null) {
                    this.f24297j.finish();
                    return;
                }
                return;
            }
            this.f23187b = true;
            WindVaneWebView windVaneWebView = this.f23189d;
            this.f23154H = new C8506b(this.f24297j, windVaneWebView, this.f23190e, this.f23191f, this.f23147A, new C8234e());
            CampaignEx campaignEx3 = this.f23147A;
            if (campaignEx3 != null && campaignEx3.getDynamicTempCode() == 5 && (list = this.f23165S) != null) {
                this.f23154H.m28678a(list);
            }
            registerJsFactory(this.f23154H);
            C7532b.m25161a().m25172a(this.f24298k + "_1", new InterfaceC7530a() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.5
                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24072a() {
                    String str;
                    MBTempContainer.this.onPause();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C7535b.m25216d().m25238g() != null) {
                            jSONObject.put("status", 1);
                        }
                        str = jSONObject.toString();
                    } catch (Throwable th) {
                        C7712aa.m26196b(MBTempContainer.f23146y, th.getMessage(), th);
                        str = "";
                    }
                    C7883g.m27078a().m27080a((WebView) MBTempContainer.this.f23189d, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: b */
                public final void mo24074b() {
                    String str;
                    MBTempContainer.this.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C7535b.m25216d().m25238g() != null) {
                            jSONObject.put("status", 2);
                        }
                        str = jSONObject.toString();
                    } catch (Throwable th) {
                        C7712aa.m26196b(MBTempContainer.f23146y, th.getMessage(), th);
                        str = "";
                    }
                    C7883g.m27078a().m27080a((WebView) MBTempContainer.this.f23189d, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24073a(String str) {
                    String str2;
                    MBTempContainer.this.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C7535b.m25216d().m25238g() != null) {
                            jSONObject.put("status", 2);
                        }
                        str2 = jSONObject.toString();
                    } catch (Throwable th) {
                        C7712aa.m26196b(MBTempContainer.f23146y, th.getMessage(), th);
                        str2 = "";
                    }
                    C7883g.m27078a().m27080a((WebView) MBTempContainer.this.f23189d, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
                }
            });
            if (windVaneWebView != null) {
                ViewGroup viewGroup2 = (ViewGroup) this.f23195z.findViewById(C7745t.m26412a(getContext(), "mbridge_video_templete_webview_parent", "id"));
                windVaneWebView.setApiManagerJSFactory(this.f23154H);
                if (windVaneWebView.getParent() != null) {
                    defaultLoad(0, "preload template webview is null or load error");
                    return;
                }
                if (windVaneWebView.getObject() instanceof C8404j) {
                    this.f23154H.m28677a((C8404j) windVaneWebView.getObject());
                    getJSCommon().mo28508a(this.f24304q);
                    getJSCommon().mo28513a(this.f24298k);
                    getJSCommon().mo28512a(this.f24300m);
                    getJSCommon().mo28511a(new C8234e());
                    CampaignEx campaignEx4 = this.f23147A;
                    if (campaignEx4 != null && (campaignEx4.isMraid() || this.f23147A.isActiveOm())) {
                        C7873d c7873d = new C7873d(getContext());
                        this.f23182al = c7873d;
                        c7873d.m27059c();
                        this.f23182al.m27056a();
                        this.f23182al.m27057a(new C7873d.b() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.6
                            @Override // com.mbridge.msdk.mbsignalcommon.mraid.C7873d.b
                            /* renamed from: a */
                            public final void mo26613a(double d2) {
                                C7712aa.m26198d(MBTempContainer.f23146y, "volume is : " + d2);
                                try {
                                    if (!MBTempContainer.this.f23147A.isMraid() || MBTempContainer.this.f23191f == null || MBTempContainer.this.f23191f.getH5EndCardView() == null) {
                                        return;
                                    }
                                    MBTempContainer.this.f23191f.getH5EndCardView().volumeChange(d2);
                                } catch (Exception e5) {
                                    C7712aa.m26198d(MBTempContainer.f23146y, e5.getMessage());
                                }
                            }
                        });
                    }
                    getJSContainerModule().readyStatus(((C8404j) windVaneWebView.getObject()).m28570o());
                    try {
                        if (this.f23189d != null) {
                            int i2 = getResources().getConfiguration().orientation;
                            if (m28009d()) {
                                m26299i = C7717af.m26302j(getContext());
                                m26296h = C7717af.m26304k(getContext());
                                if (C7717af.m26360a(getContext())) {
                                    int m26306l = C7717af.m26306l(getContext());
                                    if (i2 == 2) {
                                        m26299i += m26306l;
                                    } else {
                                        m26296h += m26306l;
                                    }
                                }
                            } else {
                                m26299i = C7717af.m26299i(getContext());
                                m26296h = C7717af.m26296h(getContext());
                            }
                            int m25410c = this.f23147A.getRewardTemplateMode().m25410c();
                            if (m28676c(this.f23147A) == 1) {
                                m25410c = i2;
                            }
                            getJSNotifyProxy().mo28537a(i2, m25410c, m26299i, m26296h);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(C7604a.f20487k, C7717af.m26287e(getContext()));
                            try {
                                if (this.f24302o != null) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("name", this.f24302o.m28727a());
                                    jSONObject2.put("amount", this.f24302o.m28730b());
                                    jSONObject2.put("id", this.f24303p);
                                    jSONObject.put("userId", this.f24301n);
                                    jSONObject.put("reward", jSONObject2);
                                    jSONObject.put("playVideoMute", this.f24304q);
                                    jSONObject.put("extra", this.f23164R);
                                }
                            } catch (JSONException e5) {
                                C7712aa.m26192a(f23146y, e5.getMessage());
                            } catch (Exception e6) {
                                C7712aa.m26192a(f23146y, e6.getMessage());
                            }
                            String jSONObject3 = jSONObject.toString();
                            try {
                                HashMap hashMap = new HashMap();
                                hashMap.put("type", "2");
                                hashMap.put("update", "1");
                                C7697m.m26065a().m26083a("2000133", this.f23147A, hashMap);
                            } catch (Exception unused) {
                            }
                            getJSNotifyProxy().mo28540a(jSONObject3);
                            C7883g.m27078a().m27080a((WebView) this.f23189d, "oncutoutfetched", Base64.encodeToString(this.f23163Q.getBytes(), 0));
                            getJSCommon().mo28517b(true);
                            loadModuleDatas();
                            this.f23192g.postDelayed(this.f23193h, 2000L);
                        }
                    } catch (Exception e7) {
                        if (MBridgeConstans.DEBUG) {
                            e7.printStackTrace();
                        }
                    }
                    ((C8404j) windVaneWebView.getObject()).f23987l.mo28043a();
                    if (this.f24310w) {
                        getJSCommon().mo28524e(this.f23169W);
                    }
                }
                if (getJSCommon().mo28507a() == 1 && (viewGroup = (ViewGroup) this.f23195z.findViewById(C7745t.m26412a(getContext(), "mbridge_video_templete_webview_parent", "id"))) != null) {
                    ((ViewGroup) this.f23195z).removeView(viewGroup);
                    ((ViewGroup) this.f23195z).addView(viewGroup, 1);
                }
                viewGroup2.addView(windVaneWebView, new ViewGroup.LayoutParams(-1, -1));
                m28017g();
                return;
            }
            defaultLoad(0, "preload template webview is null or load error");
        } catch (Throwable th) {
            th.printStackTrace();
            mo28039a("onCreate error" + th);
        }
    }

    public void loadModuleDatas() {
        int m28798e;
        int i2;
        C8404j b2 = m28674b(this.f23147A);
        int k2 = b2 != null ? b2.m28533k() : 0;
        if (k2 != 0) {
            this.f24304q = k2;
        }
        int m28800f = this.f24300m.m28800f();
        int m28004c = m28004c();
        int i3 = m28004c != 0 ? m28004c : m28800f;
        this.f23190e.setSoundState(this.f24304q);
        this.f23190e.setCampaign(this.f23147A);
        this.f23190e.setPlayURL(this.f23148B.m28914s());
        CampaignEx campaignEx = this.f23147A;
        if (campaignEx != null && campaignEx.getVst() > -2) {
            m28798e = this.f23147A.getVst();
        } else {
            m28798e = this.f24300m.m28798e();
        }
        CampaignEx campaignEx2 = this.f23147A;
        if (campaignEx2 != null && campaignEx2.getDynamicTempCode() == 5 && (i2 = this.f23152F) > 1) {
            m28798e = m27995a(m28798e, i2);
            this.f23147A.setVst(m28798e);
        }
        this.f23190e.setVideoSkipTime(m28798e);
        this.f23190e.setCloseAlert(this.f24300m.m28806i());
        this.f23190e.setBufferTimeout(m28018h());
        int i4 = m28798e;
        this.f23190e.setNotifyListener(new C8389n(this.f23154H, this.f23147A, this.f24302o, this.f23148B, m28675b(), this.f24298k, i3, m28798e, new C8235f(), this.f24300m.m28839z(), this.f24310w, this.f24300m.m28781D()));
        this.f23190e.setShowingTransparent(this.f23176af);
        this.f23190e.setAdSession(this.f23183am);
        if (this.f24305r && (this.f24307t == C7604a.f20491o || this.f24307t == C7604a.f20492p)) {
            this.f23190e.setIVRewardEnable(this.f24307t, this.f24308u, this.f24309v);
            this.f23190e.setDialogRole(getJSCommon() != null ? getJSCommon().mo28529h() : 1);
        }
        this.f23191f.setCampaign(this.f23147A);
        this.f23191f.addOrderViewData(this.f23165S);
        this.f23191f.setUnitID(this.f24298k);
        this.f23191f.setCloseDelayTime(m28020i());
        this.f23191f.setPlayCloseBtnTm(this.f24300m.m28804h());
        this.f23191f.setVideoInteractiveType(this.f24300m.m28802g());
        this.f23191f.setEndscreenType(this.f24300m.m28822q());
        this.f23191f.setVideoSkipTime(i4);
        this.f23191f.setShowingTransparent(this.f23176af);
        this.f23191f.setJSFactory(this.f23154H);
        if (this.f23147A.getPlayable_ads_without_video() == 2) {
            this.f23191f.setNotifyListener(new C8383h(this.f23147A, this.f23148B, this.f24302o, m28675b(), this.f24298k, new C8233d(), this.f24300m.m28839z(), this.f24310w));
            this.f23191f.preLoadData(this.f23154H);
            this.f23191f.showPlayableView();
        } else {
            this.f23191f.setNotifyListener(new C8378c(this.f23154H, this.f23147A, this.f24302o, this.f23148B, m28675b(), this.f24298k, new C8232c(this.f24297j, this.f23147A), this.f24300m.m28839z(), this.f24310w));
            this.f23191f.preLoadData(this.f23154H);
            this.f23190e.preLoadData(this.f23154H);
        }
        if (this.f23176af) {
            this.f23191f.setMBridgeClickMiniCardViewTransparent();
        }
    }

    /* renamed from: m */
    static /* synthetic */ void m28025m(MBTempContainer mBTempContainer) {
        try {
            if (mBTempContainer.f23150D != null) {
                if (mBTempContainer.f24305r && (mBTempContainer.f24307t == C7604a.f20491o || mBTempContainer.f24307t == C7604a.f20492p)) {
                    InterfaceC8257b interfaceC8257b = mBTempContainer.f23150D;
                    boolean z = true;
                    if (mBTempContainer.f23156J != 1) {
                        z = false;
                    }
                    interfaceC8257b.mo28082a(z, mBTempContainer.f23155I);
                }
                mBTempContainer.f23150D.mo28081a(mBTempContainer.f23153G, mBTempContainer.f23173ac, mBTempContainer.f24302o);
                return;
            }
            if (mBTempContainer.f24297j != null) {
                mBTempContainer.f24297j.finish();
            }
        } catch (Exception unused) {
            if (mBTempContainer.f24297j != null) {
                mBTempContainer.f24297j.finish();
            }
        }
    }

    /* renamed from: F */
    static /* synthetic */ void m27987F(MBTempContainer mBTempContainer) {
        if (mBTempContainer.isLoadSuccess()) {
            mBTempContainer.f24297j.runOnUiThread(new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.7
                @Override // java.lang.Runnable
                public final void run() {
                    MBTempContainer.this.f23171aa.setBackgroundColor(0);
                    MBTempContainer.this.f23171aa.setVisibility(0);
                    MBTempContainer.this.f23171aa.bringToFront();
                }
            });
        }
    }

    /* renamed from: H */
    static /* synthetic */ void m27989H(MBTempContainer mBTempContainer) {
        if (mBTempContainer.isLoadSuccess()) {
            mBTempContainer.f24297j.runOnUiThread(new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.8
                @Override // java.lang.Runnable
                public final void run() {
                    MBTempContainer.this.f23171aa.setVisibility(8);
                }
            });
        }
    }
}
