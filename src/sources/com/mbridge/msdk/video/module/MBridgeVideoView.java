package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeSegmentsProgressBar;
import com.mbridge.msdk.dycreator.baseview.cusview.SoundImageView;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.foundation.tools.C7723al;
import com.mbridge.msdk.foundation.tools.C7737l;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.PlayerView;
import com.mbridge.msdk.video.dynview.C8266a;
import com.mbridge.msdk.video.dynview.C8268b;
import com.mbridge.msdk.video.dynview.C8271c;
import com.mbridge.msdk.video.dynview.moffer.C8304a;
import com.mbridge.msdk.video.dynview.p402c.EnumC8272a;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8274a;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8280g;
import com.mbridge.msdk.video.dynview.p409i.C8287a;
import com.mbridge.msdk.video.dynview.p413j.C8294c;
import com.mbridge.msdk.video.module.p415a.InterfaceC8375a;
import com.mbridge.msdk.video.module.p415a.p416a.C8384i;
import com.mbridge.msdk.video.signal.InterfaceC8509i;
import com.mbridge.msdk.video.signal.factory.C8506b;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.dialog.InterfaceC8547a;
import com.mbridge.msdk.widget.dialog.MBAlertDialog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MBridgeVideoView extends MBridgeBaseView implements InterfaceC8509i {

    /* renamed from: al */
    private static boolean f23799al = false;

    /* renamed from: n */
    private static int f23800n;

    /* renamed from: o */
    private static int f23801o;

    /* renamed from: p */
    private static int f23802p;

    /* renamed from: q */
    private static int f23803q;

    /* renamed from: r */
    private static int f23804r;

    /* renamed from: A */
    private ImageView f23805A;

    /* renamed from: B */
    private MBridgeSegmentsProgressBar f23806B;

    /* renamed from: C */
    private InterfaceC8375a f23807C;

    /* renamed from: D */
    private InterfaceC8274a f23808D;

    /* renamed from: E */
    private int f23809E;

    /* renamed from: F */
    private boolean f23810F;

    /* renamed from: G */
    private FrameLayout f23811G;

    /* renamed from: H */
    private MBridgeClickCTAView f23812H;

    /* renamed from: I */
    private C8506b f23813I;

    /* renamed from: J */
    private int f23814J;

    /* renamed from: K */
    private RelativeLayout f23815K;

    /* renamed from: L */
    private boolean f23816L;

    /* renamed from: M */
    private boolean f23817M;

    /* renamed from: N */
    private boolean f23818N;

    /* renamed from: O */
    private String f23819O;

    /* renamed from: P */
    private int f23820P;

    /* renamed from: Q */
    private int f23821Q;

    /* renamed from: R */
    private int f23822R;

    /* renamed from: S */
    private MBAlertDialog f23823S;

    /* renamed from: T */
    private InterfaceC8547a f23824T;

    /* renamed from: U */
    private String f23825U;

    /* renamed from: V */
    private double f23826V;

    /* renamed from: W */
    private double f23827W;

    /* renamed from: aA */
    private boolean f23828aA;

    /* renamed from: aB */
    private AlphaAnimation f23829aB;

    /* renamed from: aC */
    private MBridgeBaitClickView f23830aC;

    /* renamed from: aD */
    private int f23831aD;

    /* renamed from: aE */
    private int f23832aE;

    /* renamed from: aF */
    private int f23833aF;

    /* renamed from: aG */
    private int f23834aG;

    /* renamed from: aH */
    private AcquireRewardPopViewParameters f23835aH;

    /* renamed from: aI */
    private MBAcquireRewardPopView f23836aI;

    /* renamed from: aJ */
    private C8374b f23837aJ;

    /* renamed from: aK */
    private boolean f23838aK;

    /* renamed from: aL */
    private Runnable f23839aL;

    /* renamed from: aM */
    private final Runnable f23840aM;

    /* renamed from: aa */
    private boolean f23841aa;

    /* renamed from: ab */
    private boolean f23842ab;

    /* renamed from: ac */
    private boolean f23843ac;

    /* renamed from: ad */
    private boolean f23844ad;

    /* renamed from: ae */
    private boolean f23845ae;

    /* renamed from: af */
    private boolean f23846af;

    /* renamed from: ag */
    private boolean f23847ag;

    /* renamed from: ah */
    private boolean f23848ah;

    /* renamed from: ai */
    private boolean f23849ai;

    /* renamed from: aj */
    private int f23850aj;

    /* renamed from: ak */
    private boolean f23851ak;

    /* renamed from: am */
    private int f23852am;

    /* renamed from: an */
    private AdSession f23853an;

    /* renamed from: ao */
    private MediaEvents f23854ao;

    /* renamed from: ap */
    private String f23855ap;

    /* renamed from: aq */
    private int f23856aq;

    /* renamed from: ar */
    private int f23857ar;

    /* renamed from: as */
    private int f23858as;

    /* renamed from: at */
    private boolean f23859at;

    /* renamed from: au */
    private boolean f23860au;

    /* renamed from: av */
    private boolean f23861av;

    /* renamed from: aw */
    private boolean f23862aw;

    /* renamed from: ax */
    private boolean f23863ax;

    /* renamed from: ay */
    private boolean f23864ay;

    /* renamed from: az */
    private boolean f23865az;
    public List<CampaignEx> mCampOrderViewData;
    public int mCampaignSize;
    public int mCurrPlayNum;
    public int mCurrentPlayProgressTime;
    public int mMuteSwitch;

    /* renamed from: s */
    private PlayerView f23866s;

    /* renamed from: t */
    private SoundImageView f23867t;

    /* renamed from: u */
    private TextView f23868u;

    /* renamed from: v */
    private View f23869v;

    /* renamed from: w */
    private RelativeLayout f23870w;

    /* renamed from: x */
    private ImageView f23871x;

    /* renamed from: y */
    private ProgressBar f23872y;

    /* renamed from: z */
    private FeedBackButton f23873z;

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
    }

    /* renamed from: N */
    static /* synthetic */ int m28398N(MBridgeVideoView mBridgeVideoView) {
        int i2 = mBridgeVideoView.f23832aE;
        mBridgeVideoView.f23832aE = i2 - 1;
        return i2;
    }

    public void setContainerViewOnNotifyListener(InterfaceC8375a interfaceC8375a) {
        this.f23807C = interfaceC8375a;
    }

    public void setCamPlayOrderCallback(InterfaceC8274a interfaceC8274a, List<CampaignEx> list, int i2, int i3) {
        MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar;
        this.f23808D = interfaceC8274a;
        this.mCampaignSize = list.size();
        this.mCurrPlayNum = i2;
        this.f23809E = i3;
        this.mCampOrderViewData = list;
        if (this.f23610b == null || this.f23610b.getDynamicTempCode() != 5 || (mBridgeSegmentsProgressBar = this.f23806B) == null || this.mCampOrderViewData == null) {
            return;
        }
        if (this.mCampaignSize > 1) {
            mBridgeSegmentsProgressBar.setVisibility(0);
            this.f23806B.init(this.mCampaignSize, 2);
            for (int i4 = 0; i4 < this.mCampOrderViewData.size(); i4++) {
                int videoPlayProgress = this.mCampOrderViewData.get(i4).getVideoPlayProgress();
                if (videoPlayProgress > 0) {
                    this.f23806B.setProgress(videoPlayProgress, i4);
                }
                if (this.mCampOrderViewData.get(i4).isRewardPopViewShowed) {
                    this.f23816L = true;
                }
            }
            return;
        }
        mBridgeSegmentsProgressBar.setVisibility(8);
    }

    public boolean isShowingAlertView() {
        return this.f23817M;
    }

    public boolean isRewardPopViewShowing() {
        return this.f23818N;
    }

    public void setUnitId(String str) {
        this.f23825U = str;
        C8374b c8374b = this.f23837aJ;
        if (c8374b != null) {
            c8374b.m28457a(str);
        }
    }

    public String getUnitId() {
        return this.f23825U;
    }

    public boolean isMiniCardShowing() {
        return this.f23844ad;
    }

    public boolean isShowingTransparent() {
        return this.f23849ai;
    }

    public void setShowingTransparent(boolean z) {
        this.f23849ai = z;
    }

    public MBridgeVideoView(Context context) {
        super(context);
        this.mCampaignSize = 1;
        this.mCurrPlayNum = 1;
        this.mCurrentPlayProgressTime = 0;
        this.f23809E = 0;
        this.mMuteSwitch = 0;
        this.f23816L = false;
        this.f23817M = false;
        this.f23818N = false;
        this.f23825U = "";
        this.f23841aa = false;
        this.f23842ab = false;
        this.f23843ac = false;
        this.f23844ad = false;
        this.f23845ae = false;
        this.f23846af = false;
        this.f23847ag = false;
        this.f23848ah = false;
        this.f23849ai = false;
        this.f23851ak = false;
        this.f23852am = 2;
        this.f23859at = false;
        this.f23860au = false;
        this.f23861av = false;
        this.f23862aw = true;
        this.f23863ax = false;
        this.f23864ay = false;
        this.f23865az = false;
        this.f23828aA = false;
        this.f23831aD = 0;
        this.f23832aE = 5;
        this.f23833aF = 5;
        this.f23834aG = 5;
        this.f23837aJ = new C8374b(this);
        this.f23838aK = false;
        this.f23839aL = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.3
            @Override // java.lang.Runnable
            public final void run() {
                if (MBridgeVideoView.this.f23811G != null) {
                    MBridgeVideoView.this.f23811G.setVisibility(8);
                }
            }
        };
        this.f23840aM = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.6
            @Override // java.lang.Runnable
            public final void run() {
                if (MBridgeVideoView.this.f23832aE <= 0) {
                    MBridgeVideoView.this.showRewardPopView();
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    mBridgeVideoView.removeCallbacks(mBridgeVideoView.f23840aM);
                } else {
                    MBridgeVideoView.m28398N(MBridgeVideoView.this);
                    MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                    mBridgeVideoView2.postDelayed(mBridgeVideoView2.f23840aM, 1000L);
                }
            }
        };
    }

    public MBridgeVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCampaignSize = 1;
        this.mCurrPlayNum = 1;
        this.mCurrentPlayProgressTime = 0;
        this.f23809E = 0;
        this.mMuteSwitch = 0;
        this.f23816L = false;
        this.f23817M = false;
        this.f23818N = false;
        this.f23825U = "";
        this.f23841aa = false;
        this.f23842ab = false;
        this.f23843ac = false;
        this.f23844ad = false;
        this.f23845ae = false;
        this.f23846af = false;
        this.f23847ag = false;
        this.f23848ah = false;
        this.f23849ai = false;
        this.f23851ak = false;
        this.f23852am = 2;
        this.f23859at = false;
        this.f23860au = false;
        this.f23861av = false;
        this.f23862aw = true;
        this.f23863ax = false;
        this.f23864ay = false;
        this.f23865az = false;
        this.f23828aA = false;
        this.f23831aD = 0;
        this.f23832aE = 5;
        this.f23833aF = 5;
        this.f23834aG = 5;
        this.f23837aJ = new C8374b(this);
        this.f23838aK = false;
        this.f23839aL = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.3
            @Override // java.lang.Runnable
            public final void run() {
                if (MBridgeVideoView.this.f23811G != null) {
                    MBridgeVideoView.this.f23811G.setVisibility(8);
                }
            }
        };
        this.f23840aM = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.6
            @Override // java.lang.Runnable
            public final void run() {
                if (MBridgeVideoView.this.f23832aE <= 0) {
                    MBridgeVideoView.this.showRewardPopView();
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    mBridgeVideoView.removeCallbacks(mBridgeVideoView.f23840aM);
                } else {
                    MBridgeVideoView.m28398N(MBridgeVideoView.this);
                    MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                    mBridgeVideoView2.postDelayed(mBridgeVideoView2.f23840aM, 1000L);
                }
            }
        };
    }

    public void setVideoLayout(CampaignEx campaignEx) {
        if (campaignEx != null) {
            this.f23610b = campaignEx;
            this.f23617i = campaignEx.isDynamicView();
        }
        if (this.f23617i) {
            final C8271c m28282a = new C8294c().m28282a(this, campaignEx);
            C8268b.m28128a().m28129a(m28282a, new InterfaceC8280g() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.1
                @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8280g
                /* renamed from: a */
                public final void mo28075a(C8266a c8266a) {
                    if (c8266a != null) {
                        if (this != null && c8266a.m28122a() != null) {
                            c8266a.m28122a().setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                            this.addView(c8266a.m28122a());
                        }
                        if (c8266a.m28126b() != null) {
                            Iterator<View> it = c8266a.m28126b().iterator();
                            while (it.hasNext()) {
                                it.next().setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.1.1
                                    @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                                    /* renamed from: a */
                                    protected final void mo26913a(View view) {
                                        MBridgeVideoView.m28403a(MBridgeVideoView.this, "video_play_click");
                                    }
                                });
                            }
                        }
                        MBridgeVideoView.this.f23828aA = c8266a.m28127c();
                        MBridgeVideoView.this.m28401a();
                        boolean unused = MBridgeVideoView.f23799al = false;
                        MBridgeVideoView.this.f23814J = m28282a.m28144j();
                    }
                }

                @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8280g
                /* renamed from: a */
                public final void mo28076a(EnumC8272a enumC8272a) {
                    C7712aa.m26198d(MBridgeBaseView.TAG, "errorMsg：" + enumC8272a.m28177b());
                }
            });
            return;
        }
        int findLayout = findLayout("mbridge_reward_videoview_item");
        if (findLayout > 0) {
            this.f23611c.inflate(findLayout, this);
            m28401a();
        }
        f23799al = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m28401a() {
        this.f23614f = m28415e();
        if (!this.f23614f) {
            C7712aa.m26198d(MBridgeBaseView.TAG, "MBridgeVideoView init fail");
        }
        mo28316c();
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
        this.f23829aB = alphaAnimation;
        alphaAnimation.setDuration(200L);
    }

    public void setIsIV(boolean z) {
        this.f23851ak = z;
        C8374b c8374b = this.f23837aJ;
        if (c8374b != null) {
            c8374b.m28458a(z);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void setCampaign(CampaignEx campaignEx) {
        int m28824r;
        super.setCampaign(campaignEx);
        C8374b c8374b = this.f23837aJ;
        if (c8374b != null) {
            c8374b.m28456a(campaignEx);
            C8374b c8374b2 = this.f23837aJ;
            if (campaignEx != null) {
                if (campaignEx.getReady_rate() != -1) {
                    m28824r = campaignEx.getReady_rate();
                } else {
                    m28824r = C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f23825U, false).m28824r();
                }
            } else {
                m28824r = C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f23825U, false).m28824r();
            }
            c8374b2.m28455a(m28824r, C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f23825U, false).m28826s());
        }
    }

    public void setSoundState(int i2) {
        this.f23852am = i2;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    /* renamed from: c */
    protected final void mo28316c() {
        super.mo28316c();
        if (this.f23614f) {
            if (this.f23617i) {
                if (C8287a.m28227a(this.f23610b) == -1 || C8287a.m28227a(this.f23610b) == 100) {
                    this.f23866s.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (MBridgeVideoView.this.f23613e != null) {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put(C7604a.f20484h, MBridgeVideoView.this.f23866s.buildH5JsonObject(0));
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                                MBridgeVideoView.this.f23613e.mo28042a(1, jSONObject);
                            }
                            if (MBridgeVideoView.this.f23854ao != null) {
                                MBridgeVideoView.this.f23854ao.adUserInteraction(InteractionType.CLICK);
                            }
                            MBridgeVideoView.this.setCTALayoutVisibleOrGone();
                        }
                    });
                }
            } else {
                this.f23866s.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (MBridgeVideoView.this.f23613e != null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put(C7604a.f20484h, MBridgeVideoView.this.f23866s.buildH5JsonObject(0));
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            MBridgeVideoView.this.f23613e.mo28042a(1, jSONObject);
                        }
                    }
                });
            }
            SoundImageView soundImageView = this.f23867t;
            if (soundImageView != null) {
                soundImageView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Integer num = 2;
                        if (MBridgeVideoView.this.f23866s != null && MBridgeVideoView.this.f23866s.isSilent()) {
                            num = 1;
                        }
                        if (num.intValue() == 1) {
                            MBridgeVideoView.this.mMuteSwitch = 2;
                        } else {
                            MBridgeVideoView.this.mMuteSwitch = 1;
                        }
                        if (MBridgeVideoView.this.f23613e != null) {
                            MBridgeVideoView.this.f23613e.mo28042a(5, num);
                        }
                    }
                });
            }
            this.f23869v.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    try {
                        HashMap hashMap = new HashMap();
                        hashMap.put("type", "1");
                        C7697m.m26065a().m26099c(MBridgeVideoView.this.f23610b.getCurrentLRid(), "2000152", hashMap);
                        C7697m.m26065a().m26083a("2000148", MBridgeVideoView.this.f23610b, new HashMap());
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            e2.printStackTrace();
                        }
                    }
                    if (MBridgeVideoView.this.f23851ak) {
                        MBridgeVideoView.this.f23865az = true;
                        if (MBridgeVideoView.this.f23862aw) {
                            MBridgeVideoView.this.m28409b();
                            return;
                        } else {
                            if (MBridgeVideoView.this.f23613e != null) {
                                MBridgeVideoView.this.f23613e.mo28042a(123, "");
                                return;
                            }
                            return;
                        }
                    }
                    MBridgeVideoView.this.m28409b();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:100:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0127, code lost:
    
        if (r9.f23822R != 1) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x012b, code lost:
    
        if (r9.f23849ai != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x012d, code lost:
    
        m28418f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0132, code lost:
    
        if (r9.f23613e == null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0134, code lost:
    
        r9.f23613e.mo28042a(8, "");
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m28409b() {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeVideoView.m28409b():void");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void hideAlertView(int i2) {
        if (this.f23817M) {
            this.f23817M = false;
            this.f23859at = true;
            setShowingAlertViewCover(false);
            C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f23825U, false);
            C7701q.m26135a(this.f23609a, this.f23610b, C8521c.f24379a, this.f23825U, 1, i2);
            if (i2 == 0) {
                m28422g();
                if (this.f23851ak) {
                    if (this.f23856aq == C7604a.f20492p || this.f23856aq == C7604a.f20491o) {
                        this.f23860au = true;
                        if (this.f23613e != null) {
                            this.f23613e.mo28042a(124, "");
                        }
                        this.f23864ay = true;
                        gonePlayingCloseView();
                        return;
                    }
                    return;
                }
                return;
            }
            this.f23861av = true;
            if (this.f23851ak && this.f23856aq == C7604a.f20492p) {
                m28422g();
                return;
            }
            if (this.f23851ak && this.f23856aq == C7604a.f20491o) {
                if (this.f23613e != null) {
                    this.f23613e.mo28042a(2, m28408b(this.f23863ax));
                }
            } else if (this.f23613e != null) {
                this.f23613e.mo28042a(2, "");
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void alertWebViewShowed() {
        this.f23817M = true;
        setShowingAlertViewCover(true);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void dismissAllAlert() {
        MBAlertDialog mBAlertDialog = this.f23823S;
        if (mBAlertDialog != null) {
            mBAlertDialog.dismiss();
        }
        if (this.f23613e != null) {
            this.f23613e.mo28042a(125, "");
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void showAlertView() {
        if (this.f23844ad) {
            return;
        }
        if (this.f23824T == null) {
            this.f23824T = new InterfaceC8547a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.11
                @Override // com.mbridge.msdk.widget.dialog.InterfaceC8547a
                /* renamed from: a */
                public final void mo25157a() {
                }

                @Override // com.mbridge.msdk.widget.dialog.InterfaceC8547a
                /* renamed from: b */
                public final void mo25158b() {
                    MBridgeVideoView.this.f23817M = false;
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    mBridgeVideoView.setShowingAlertViewCover(mBridgeVideoView.f23817M);
                    if (MBridgeVideoView.this.f23851ak && (MBridgeVideoView.this.f23856aq == C7604a.f20492p || MBridgeVideoView.this.f23856aq == C7604a.f20491o)) {
                        MBridgeVideoView.this.f23860au = true;
                        if (MBridgeVideoView.this.f23613e != null) {
                            MBridgeVideoView.this.f23613e.mo28042a(124, "");
                        }
                        MBridgeVideoView.this.f23864ay = true;
                        MBridgeVideoView.this.gonePlayingCloseView();
                    }
                    MBridgeVideoView.this.m28422g();
                    C7701q.m26135a(MBridgeVideoView.this.f23609a, MBridgeVideoView.this.f23610b, MBridgeVideoView.this.f23855ap, MBridgeVideoView.this.f23825U, 1, 0);
                }

                @Override // com.mbridge.msdk.widget.dialog.InterfaceC8547a
                /* renamed from: c */
                public final void mo25159c() {
                    MBridgeVideoView.this.f23817M = false;
                    MBridgeVideoView.this.f23861av = true;
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    mBridgeVideoView.setShowingAlertViewCover(mBridgeVideoView.f23817M);
                    C7701q.m26135a(MBridgeVideoView.this.f23609a, MBridgeVideoView.this.f23610b, MBridgeVideoView.this.f23855ap, MBridgeVideoView.this.f23825U, 1, 1);
                    if (!MBridgeVideoView.this.f23851ak || MBridgeVideoView.this.f23856aq != C7604a.f20491o) {
                        if (MBridgeVideoView.this.f23851ak && MBridgeVideoView.this.f23856aq == C7604a.f20492p) {
                            MBridgeVideoView.this.m28422g();
                            return;
                        } else {
                            if (MBridgeVideoView.this.f23613e != null) {
                                MBridgeVideoView.this.f23613e.mo28042a(2, "");
                                return;
                            }
                            return;
                        }
                    }
                    if (MBridgeVideoView.this.f23613e != null) {
                        InterfaceC8375a interfaceC8375a = MBridgeVideoView.this.f23613e;
                        MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                        interfaceC8375a.mo28042a(2, mBridgeVideoView2.m28408b(mBridgeVideoView2.f23863ax));
                    }
                }
            };
        }
        if (this.f23823S == null) {
            MBAlertDialog mBAlertDialog = new MBAlertDialog(getContext(), this.f23824T);
            this.f23823S = mBAlertDialog;
            AdSession adSession = this.f23853an;
            if (adSession != null) {
                adSession.addFriendlyObstruction(mBAlertDialog.getWindow().getDecorView(), FriendlyObstructionPurpose.NOT_VISIBLE, null);
            }
        }
        if (this.f23851ak) {
            this.f23823S.makeIVAlertView(this.f23856aq, this.f23825U);
        } else {
            this.f23823S.makeRVAlertView(this.f23825U);
        }
        PlayerView playerView = this.f23866s;
        if (playerView == null || playerView.isComplete()) {
            return;
        }
        this.f23823S.show();
        this.f23859at = true;
        this.f23817M = true;
        setShowingAlertViewCover(true);
        C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f23825U, false);
        this.f23855ap = C8521c.f24379a;
        C7701q.m26134a(this.f23609a, this.f23610b, this.f23855ap, this.f23825U, 1);
    }

    public void preLoadData(C8506b c8506b) {
        this.f23813I = c8506b;
        if (this.f23614f) {
            if (!TextUtils.isEmpty(this.f23819O) && this.f23610b != null) {
                AdSession adSession = this.f23853an;
                if (adSession != null) {
                    adSession.registerAdView(this.f23866s);
                    SoundImageView soundImageView = this.f23867t;
                    if (soundImageView != null) {
                        this.f23853an.addFriendlyObstruction(soundImageView, FriendlyObstructionPurpose.OTHER, null);
                    }
                    this.f23853an.addFriendlyObstruction(this.f23868u, FriendlyObstructionPurpose.OTHER, null);
                    this.f23853an.addFriendlyObstruction(this.f23869v, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
                }
                if (this.f23610b != null && C7722ak.m26318b(this.f23610b.getVideoResolution())) {
                    String videoResolution = this.f23610b.getVideoResolution();
                    C7712aa.m26195b(MBridgeBaseView.TAG, "MBridgeBaseView videoResolution:" + videoResolution);
                    String[] split = videoResolution.split("x");
                    if (split.length == 2) {
                        if (C7717af.m26277c(split[0]) > 0.0d) {
                            this.f23826V = C7717af.m26277c(split[0]);
                        }
                        if (C7717af.m26277c(split[1]) > 0.0d) {
                            this.f23827W = C7717af.m26277c(split[1]);
                        }
                        C7712aa.m26195b(MBridgeBaseView.TAG, "MBridgeBaseView mVideoW:" + this.f23826V + "  mVideoH:" + this.f23827W);
                    }
                    if (this.f23826V <= 0.0d) {
                        this.f23826V = 1280.0d;
                    }
                    if (this.f23827W <= 0.0d) {
                        this.f23827W = 720.0d;
                    }
                }
                this.f23866s.initBufferIngParam(this.f23821Q);
                this.f23866s.initVFPData(this.f23819O, this.f23610b.getVideoUrlEncode(), this.f23837aJ);
                soundOperate(this.f23852am, -1, null);
            }
        } else if (this.f23613e != null) {
            this.f23613e.mo28042a(12, "MBridgeVideoView initSuccess false");
        }
        f23799al = false;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void defaultShow() {
        super.defaultShow();
        this.f23841aa = true;
        showVideoLocation(0, 0, C7717af.m26299i(this.f23609a), C7717af.m26296h(this.f23609a), 0, 0, 0, 0, 0);
        videoOperate(1);
        if (this.f23820P == 0) {
            closeVideoOperate(-1, 2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void showVideoLocation(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        float f2;
        C7712aa.m26195b(MBridgeBaseView.TAG, "showVideoLocation marginTop:" + i2 + " marginLeft:" + i3 + " width:" + i4 + "  height:" + i5 + " radius:" + i6 + " borderTop:" + i7 + " borderLeft:" + i8 + " borderWidth:" + i9 + " borderHeight:" + i10);
        if (this.f23614f) {
            this.f23870w.setPadding(0, 0, 0, 0);
            setVisibility(0);
            if (this.f23870w.getVisibility() != 0) {
                this.f23870w.setVisibility(0);
            }
            if (this.f23868u.getVisibility() == 0) {
                m28431j();
            }
            if ((i4 > 0 && i5 > 0 && C7717af.m26299i(this.f23609a) >= i4 && C7717af.m26296h(this.f23609a) >= i5) && !this.f23841aa) {
                f23801o = i7;
                f23802p = i8;
                f23803q = i9 + 4;
                f23804r = i10 + 4;
                float f3 = i4 / i5;
                try {
                    f2 = (float) (this.f23826V / this.f23827W);
                } catch (Throwable th) {
                    C7712aa.m26196b(MBridgeBaseView.TAG, th.getMessage(), th);
                    f2 = 0.0f;
                }
                if (i6 > 0) {
                    f23800n = i6;
                    if (i6 > 0) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setCornerRadius(C7717af.m26267b(getContext(), i6));
                        gradientDrawable.setColor(-1);
                        gradientDrawable.setStroke(1, 0);
                        setBackground(gradientDrawable);
                        this.f23866s.setBackground(gradientDrawable);
                        setClipToOutline(true);
                        this.f23866s.setClipToOutline(true);
                    }
                }
                if (Math.abs(f3 - f2) <= 0.1f || this.f23850aj == 1) {
                    m28425h();
                    if (this.f23849ai) {
                        setLayoutCenter(i4, i5);
                        if (f23799al) {
                            this.f23613e.mo28042a(114, "");
                            return;
                        } else {
                            this.f23613e.mo28042a(116, "");
                            return;
                        }
                    }
                    setLayoutParam(i3, i2, i4, i5);
                    return;
                }
                m28425h();
                videoOperate(1);
                return;
            }
            m28425h();
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void soundOperate(int i2, int i3) {
        soundOperate(i2, i3, "2");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void soundOperate(int i2, int i3, String str) {
        SoundImageView soundImageView;
        if (this.f23614f) {
            this.f23852am = i2;
            if (i2 == 1) {
                SoundImageView soundImageView2 = this.f23867t;
                if (soundImageView2 != null) {
                    soundImageView2.setSoundStatus(false);
                }
                this.f23866s.closeSound();
                try {
                    MediaEvents mediaEvents = this.f23854ao;
                    if (mediaEvents != null) {
                        mediaEvents.volumeChange(0.0f);
                    }
                } catch (IllegalArgumentException e2) {
                    C7712aa.m26192a("OMSDK", e2.getMessage());
                }
            } else if (i2 == 2) {
                SoundImageView soundImageView3 = this.f23867t;
                if (soundImageView3 != null) {
                    soundImageView3.setSoundStatus(true);
                }
                this.f23866s.openSound();
                try {
                    MediaEvents mediaEvents2 = this.f23854ao;
                    if (mediaEvents2 != null) {
                        mediaEvents2.volumeChange(1.0f);
                    }
                } catch (IllegalArgumentException e3) {
                    C7712aa.m26192a("OMSDK", e3.getMessage());
                }
            }
            if (this.f23610b != null && this.f23610b.isDynamicView()) {
                SoundImageView soundImageView4 = this.f23867t;
                if (soundImageView4 != null) {
                    soundImageView4.setVisibility(0);
                }
            } else if (i3 == 1) {
                SoundImageView soundImageView5 = this.f23867t;
                if (soundImageView5 != null) {
                    soundImageView5.setVisibility(8);
                }
            } else if (i3 == 2 && (soundImageView = this.f23867t) != null) {
                soundImageView.setVisibility(0);
            }
        }
        if (str == null || !str.equals("2") || this.f23613e == null) {
            return;
        }
        this.f23613e.mo28042a(7, Integer.valueOf(i2));
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void videoOperate(int i2) {
        C7712aa.m26192a(MBridgeBaseView.TAG, "VideoView videoOperate:" + i2);
        if (this.f23614f) {
            if (i2 == 1) {
                if (getVisibility() == 0 && isfront()) {
                    C7712aa.m26192a(MBridgeBaseView.TAG, "VideoView videoOperate:play");
                    if (this.f23817M || C7532b.f20158c) {
                        return;
                    }
                    m28422g();
                    return;
                }
                return;
            }
            if (i2 == 2) {
                if (getVisibility() == 0 && isfront()) {
                    C7712aa.m26192a(MBridgeBaseView.TAG, "VideoView videoOperate:pause");
                    m28418f();
                    return;
                }
                return;
            }
            if (i2 != 3 || this.f23843ac) {
                return;
            }
            this.f23866s.release();
            this.f23843ac = true;
            C7697m.m26065a().m26083a("2000146", this.f23610b, new HashMap());
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void closeVideoOperate(int i2, int i3) {
        if (i2 == 1) {
            this.f23865az = true;
            if (getVisibility() == 0) {
                m28409b();
            }
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("type", "1");
                C7697m.m26065a().m26099c(this.f23610b.getCurrentLRid(), "2000152", hashMap);
                C7697m.m26065a().m26083a("2000148", this.f23610b, new HashMap());
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
        if (i3 == 1) {
            gonePlayingCloseView();
            return;
        }
        if (i3 == 2) {
            if ((this.f23864ay && getVisibility() == 0) || !this.f23614f || this.f23869v.getVisibility() == 0) {
                return;
            }
            if (!this.f23617i || this.f23810F) {
                this.f23869v.setVisibility(0);
            }
            this.f23845ae = true;
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void progressBarOperate(int i2) {
        ProgressBar progressBar;
        if (this.f23614f) {
            if (i2 == 1) {
                ProgressBar progressBar2 = this.f23872y;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(8);
                    return;
                }
                return;
            }
            if (i2 != 2 || (progressBar = this.f23872y) == null) {
                return;
            }
            progressBar.setVisibility(0);
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void progressOperate(int i2, int i3) {
        if (this.f23614f) {
            C7712aa.m26195b(MBridgeBaseView.TAG, "progressOperate progress:" + i2);
            int videoLength = this.f23610b != null ? this.f23610b.getVideoLength() : 0;
            if (i2 > 0 && i2 <= videoLength && this.f23866s != null) {
                C7712aa.m26195b(MBridgeBaseView.TAG, "progressOperate progress:" + i2);
                this.f23866s.seekTo(i2 * 1000);
            }
            if (i3 == 1) {
                this.f23868u.setVisibility(8);
            } else if (i3 == 2) {
                this.f23868u.setVisibility(0);
            }
            if (this.f23868u.getVisibility() == 0) {
                m28431j();
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public String getCurrentProgress() {
        try {
            int m28454a = this.f23837aJ.m28454a();
            int videoLength = this.f23610b != null ? this.f23610b.getVideoLength() : 0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_PROGRESS, m28400a(m28454a, videoLength));
            jSONObject.put("time", m28454a);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, videoLength + "");
            return jSONObject.toString();
        } catch (Throwable th) {
            C7712aa.m26196b(MBridgeBaseView.TAG, th.getMessage(), th);
            return JsonUtils.EMPTY_JSON;
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void setScaleFitXY(int i2) {
        this.f23850aj = i2;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void setVisible(int i2) {
        setVisibility(i2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void setCover(boolean z) {
        if (this.f23614f) {
            this.f23866s.setIsCovered(z);
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void setMiniEndCardState(boolean z) {
        this.f23844ad = z;
    }

    public void setShowingAlertViewCover(boolean z) {
        MBAcquireRewardPopView mBAcquireRewardPopView;
        if (z && (mBAcquireRewardPopView = this.f23836aI) != null && this.f23818N && this.f23817M) {
            mBAcquireRewardPopView.onPause();
        }
        this.f23866s.setIsCovered(z);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public boolean isH5Canvas() {
        return getLayoutParams().height < C7717af.m26296h(this.f23609a.getApplicationContext());
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public int getBorderViewHeight() {
        return f23804r;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public int getBorderViewWidth() {
        return f23803q;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public int getBorderViewLeft() {
        return f23802p;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public int getBorderViewTop() {
        return f23801o;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public int getBorderViewRadius() {
        return f23800n;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if ((this.f23610b == null || !this.f23610b.isDynamicView()) && this.f23614f && this.f23841aa) {
            m28425h();
        }
    }

    /* renamed from: a */
    private String m28400a(int i2, int i3) {
        if (i3 != 0) {
            try {
                return C7717af.m26242a(Double.valueOf(i2 / i3)) + "";
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return i3 + "";
    }

    public int getCloseAlert() {
        return this.f23822R;
    }

    public void setCloseAlert(int i2) {
        this.f23822R = i2;
    }

    public int getVideoSkipTime() {
        return this.f23820P;
    }

    public void setVideoSkipTime(int i2) {
        this.f23820P = i2;
    }

    public void setPlayURL(String str) {
        this.f23819O = str;
    }

    public void setBufferTimeout(int i2) {
        this.f23821Q = i2;
    }

    /* renamed from: e */
    private boolean m28415e() {
        try {
            this.f23866s = (PlayerView) findViewById(filterFindViewId(this.f23828aA, "mbridge_vfpv"));
            this.f23868u = (TextView) findViewById(filterFindViewId(this.f23828aA, "mbridge_tv_count"));
            View findViewById = findViewById(filterFindViewId(this.f23828aA, "mbridge_rl_playing_close"));
            this.f23869v = findViewById;
            if (findViewById != null) {
                findViewById.setVisibility(4);
            }
            this.f23870w = (RelativeLayout) findViewById(filterFindViewId(this.f23828aA, "mbridge_top_control"));
            this.f23871x = (ImageView) findViewById(filterFindViewId(this.f23828aA, "mbridge_videoview_bg"));
            this.f23872y = (ProgressBar) findViewById(filterFindViewId(this.f23828aA, "mbridge_video_progress_bar"));
            this.f23873z = (FeedBackButton) findViewById(filterFindViewId(this.f23828aA, "mbridge_native_endcard_feed_btn"));
            ImageView imageView = (ImageView) findViewById(filterFindViewId(this.f23828aA, "mbridge_iv_link"));
            this.f23805A = imageView;
            C7717af.m26256a(1, imageView, this.f23610b, this.f23609a, false, new InterfaceC7530a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.12
                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24072a() {
                    MBridgeVideoView.this.m28418f();
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: b */
                public final void mo24074b() {
                    MBridgeVideoView.this.m28422g();
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24073a(String str) {
                    MBridgeVideoView.this.m28422g();
                }
            });
            this.f23867t = (SoundImageView) findViewById(filterFindViewId(this.f23828aA, "mbridge_sound_switch"));
            this.f23806B = (MBridgeSegmentsProgressBar) findViewById(filterFindViewId(this.f23828aA, "mbridge_reward_segment_progressbar"));
            this.f23811G = (FrameLayout) findViewById(filterFindViewId(this.f23828aA, "mbridge_reward_cta_layout"));
            this.f23830aC = (MBridgeBaitClickView) findViewById(filterFindViewId(this.f23828aA, "mbridge_animation_click_view"));
            this.f23815K = (RelativeLayout) findViewById(filterFindViewId(this.f23828aA, "mbridge_reward_moreoffer_layout"));
            this.f23836aI = (MBAcquireRewardPopView) findViewById(filterFindViewId(this.f23828aA, "mbridge_reward_popview"));
            return isNotNULL(this.f23866s, this.f23867t, this.f23868u, this.f23869v);
        } catch (Throwable th) {
            C7712aa.m26196b(MBridgeBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    public boolean isfront() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return false;
        }
        int indexOfChild = viewGroup.indexOfChild(this);
        int childCount = viewGroup.getChildCount();
        int i2 = indexOfChild + 1;
        boolean z = false;
        while (i2 <= childCount - 1) {
            if (viewGroup.getChildAt(i2).getVisibility() == 0 && this.f23844ad) {
                return false;
            }
            i2++;
            z = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m28418f() {
        try {
            PlayerView playerView = this.f23866s;
            if (playerView != null) {
                playerView.onPause();
                if (this.f23610b != null && !this.f23610b.isRewardPopViewShowed) {
                    removeCallbacks(this.f23840aM);
                }
                if (this.f23610b != null && this.f23610b.getNativeVideoTracking() != null && !this.f23610b.isHasReportAdTrackPause()) {
                    this.f23610b.setHasReportAdTrackPause(true);
                    C7357a.m24459a(C7535b.m25216d().m25238g(), this.f23610b, this.f23825U, this.f23610b.getNativeVideoTracking().m25538m(), false, false);
                }
                MediaEvents mediaEvents = this.f23854ao;
                if (mediaEvents != null) {
                    mediaEvents.pause();
                    C7712aa.m26192a("omsdk", "play:  videoEvents.pause()");
                }
            }
        } catch (Throwable th) {
            C7712aa.m26196b(MBridgeBaseView.TAG, th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m28422g() {
        C8374b c8374b;
        try {
            if (!this.f23842ab) {
                try {
                    if (this.f23854ao != null) {
                        float duration = this.f23866s.getDuration();
                        if (duration == 0.0f && this.f23610b != null) {
                            duration = this.f23610b.getVideoLength();
                        }
                        this.f23854ao.start(duration, getMute() == 2 ? 1.0f : 0.0f);
                        C7712aa.m26192a("omsdk", "play: videoEvents.start()");
                    }
                } catch (IllegalArgumentException e2) {
                    C7712aa.m26192a(MBridgeBaseView.TAG, e2.getMessage());
                }
                boolean playVideo = this.f23866s.playVideo();
                if (this.f23610b != null && this.f23610b.getPlayable_ads_without_video() != 2 && !playVideo && (c8374b = this.f23837aJ) != null) {
                    c8374b.onPlayError("play video failed");
                }
                this.f23842ab = true;
                return;
            }
            MBAcquireRewardPopView mBAcquireRewardPopView = this.f23836aI;
            if (mBAcquireRewardPopView != null && this.f23818N) {
                mBAcquireRewardPopView.onResume();
            }
            if (this.f23818N) {
                return;
            }
            this.f23866s.onResume();
            if (this.f23610b != null && !this.f23610b.isRewardPopViewShowed) {
                post(this.f23840aM);
            }
            try {
                MediaEvents mediaEvents = this.f23854ao;
                if (mediaEvents != null) {
                    mediaEvents.resume();
                    C7712aa.m26192a("omsdk", "play:  videoEvents.resume()");
                    return;
                }
                return;
            } catch (IllegalArgumentException e3) {
                C7712aa.m26192a(MBridgeBaseView.TAG, e3.getMessage());
                return;
            }
        } catch (Exception e4) {
            C7712aa.m26196b(MBridgeBaseView.TAG, e4.getMessage(), e4);
        }
        C7712aa.m26196b(MBridgeBaseView.TAG, e4.getMessage(), e4);
    }

    public void gonePlayingCloseView() {
        if (this.f23614f && this.f23869v.getVisibility() != 8) {
            this.f23869v.setVisibility(8);
            this.f23845ae = false;
        }
        if (this.f23838aK || this.f23848ah || this.f23846af) {
            return;
        }
        this.f23838aK = true;
        int i2 = this.f23820P;
        if (i2 < 0) {
            return;
        }
        if (i2 == 0) {
            this.f23848ah = true;
        } else {
            new Handler().postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.13
                @Override // java.lang.Runnable
                public final void run() {
                    MBridgeVideoView.this.f23848ah = true;
                }
            }, this.f23820P * 1000);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x016b A[Catch: all -> 0x0191, TryCatch #0 {all -> 0x0191, blocks: (B:28:0x00f9, B:30:0x00fd, B:32:0x0105, B:38:0x0143, B:40:0x014f, B:45:0x0160, B:47:0x016b, B:48:0x0179, B:50:0x0127, B:51:0x0136), top: B:27:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0179 A[Catch: all -> 0x0191, TRY_LEAVE, TryCatch #0 {all -> 0x0191, blocks: (B:28:0x00f9, B:30:0x00fd, B:32:0x0105, B:38:0x0143, B:40:0x014f, B:45:0x0160, B:47:0x016b, B:48:0x0179, B:50:0x0127, B:51:0x0136), top: B:27:0x00f9 }] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m28425h() {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeVideoView.m28425h():void");
    }

    /* renamed from: i */
    private void m28427i() {
        try {
            setLayoutParam(0, 0, -1, -1);
            if (isLandscape() || !this.f23614f) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f23866s.getLayoutParams();
            int m26299i = C7717af.m26299i(this.f23609a);
            layoutParams.width = -1;
            layoutParams.height = (m26299i * 9) / 16;
            layoutParams.gravity = 17;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: com.mbridge.msdk.video.module.MBridgeVideoView$b */
    private static final class C8374b extends DefaultVideoPlayerStatusListener {

        /* renamed from: a */
        private MBridgeVideoView f23902a;

        /* renamed from: b */
        private int f23903b;

        /* renamed from: c */
        private int f23904c;

        /* renamed from: d */
        private int f23905d;

        /* renamed from: e */
        private boolean f23906e;

        /* renamed from: f */
        private MediaEvents f23907f;

        /* renamed from: k */
        private boolean f23912k;

        /* renamed from: l */
        private String f23913l;

        /* renamed from: m */
        private CampaignEx f23914m;

        /* renamed from: n */
        private int f23915n;

        /* renamed from: o */
        private int f23916o;

        /* renamed from: g */
        private C8373a f23908g = new C8373a();

        /* renamed from: h */
        private boolean f23909h = false;

        /* renamed from: i */
        private boolean f23910i = false;

        /* renamed from: j */
        private boolean f23911j = false;

        /* renamed from: p */
        private boolean f23917p = false;

        /* renamed from: a */
        public final void m28456a(CampaignEx campaignEx) {
            this.f23914m = campaignEx;
        }

        /* renamed from: a */
        public final void m28458a(boolean z) {
            this.f23912k = z;
        }

        /* renamed from: a */
        public final void m28457a(String str) {
            this.f23913l = str;
        }

        /* renamed from: a */
        public final int m28454a() {
            return this.f23903b;
        }

        /* renamed from: b */
        public final int m28459b() {
            return this.f23905d;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0093 A[Catch: Exception -> 0x00a3, TryCatch #0 {Exception -> 0x00a3, blocks: (B:13:0x002b, B:15:0x0033, B:18:0x003e, B:19:0x0087, B:21:0x0093, B:23:0x009d, B:29:0x0063), top: B:12:0x002b }] */
        /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m28455a(int r3, int r4) {
            /*
                r2 = this;
                java.lang.String r0 = "DefaultVideoPlayerStatusListener"
                r2.f23915n = r3
                r2.f23916o = r4
                com.mbridge.msdk.foundation.tools.ac r3 = com.mbridge.msdk.foundation.tools.C7714ac.m26204a()
                java.lang.String r4 = "h_c_r_w_p_c"
                r1 = 0
                boolean r3 = r3.m26215a(r4, r1)
                if (r3 != 0) goto L15
                goto Laf
            L15:
                int r3 = r2.f23915n
                r4 = 100
                if (r3 == r4) goto Laf
                int r4 = r2.f23916o
                if (r4 != 0) goto Laf
                boolean r4 = r2.f23917p
                if (r4 != 0) goto Laf
                if (r3 == 0) goto Laf
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r2.f23914m
                if (r3 != 0) goto L2b
                goto Laf
            L2b:
                int r3 = r3.getAdType()     // Catch: java.lang.Exception -> La3
                r4 = 94
                if (r3 == r4) goto L63
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r2.f23914m     // Catch: java.lang.Exception -> La3
                int r3 = r3.getAdType()     // Catch: java.lang.Exception -> La3
                r4 = 287(0x11f, float:4.02E-43)
                if (r3 != r4) goto L3e
                goto L63
            L3e:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La3
                r3.<init>()     // Catch: java.lang.Exception -> La3
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r2.f23914m     // Catch: java.lang.Exception -> La3
                java.lang.String r4 = r4.getId()     // Catch: java.lang.Exception -> La3
                r3.append(r4)     // Catch: java.lang.Exception -> La3
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r2.f23914m     // Catch: java.lang.Exception -> La3
                java.lang.String r4 = r4.getVideoUrlEncode()     // Catch: java.lang.Exception -> La3
                r3.append(r4)     // Catch: java.lang.Exception -> La3
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r2.f23914m     // Catch: java.lang.Exception -> La3
                java.lang.String r4 = r4.getBidToken()     // Catch: java.lang.Exception -> La3
                r3.append(r4)     // Catch: java.lang.Exception -> La3
                java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> La3
                goto L87
            L63:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La3
                r3.<init>()     // Catch: java.lang.Exception -> La3
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r2.f23914m     // Catch: java.lang.Exception -> La3
                java.lang.String r4 = r4.getRequestId()     // Catch: java.lang.Exception -> La3
                r3.append(r4)     // Catch: java.lang.Exception -> La3
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r2.f23914m     // Catch: java.lang.Exception -> La3
                java.lang.String r4 = r4.getId()     // Catch: java.lang.Exception -> La3
                r3.append(r4)     // Catch: java.lang.Exception -> La3
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r2.f23914m     // Catch: java.lang.Exception -> La3
                java.lang.String r4 = r4.getVideoUrlEncode()     // Catch: java.lang.Exception -> La3
                r3.append(r4)     // Catch: java.lang.Exception -> La3
                java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> La3
            L87:
                com.mbridge.msdk.videocommon.download.c r4 = com.mbridge.msdk.videocommon.download.C8524c.getInstance()     // Catch: java.lang.Exception -> La3
                java.lang.String r1 = r2.f23913l     // Catch: java.lang.Exception -> La3
                com.mbridge.msdk.videocommon.download.a r3 = r4.m28919a(r1, r3)     // Catch: java.lang.Exception -> La3
                if (r3 == 0) goto Laf
                r3.m28910o()     // Catch: java.lang.Exception -> La3
                r3 = 1
                r2.f23917p = r3     // Catch: java.lang.Exception -> La3
                boolean r3 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch: java.lang.Exception -> La3
                if (r3 == 0) goto Laf
                java.lang.String r3 = "CDRate is : 0  and start download when player create!"
                com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r0, r3)     // Catch: java.lang.Exception -> La3
                goto Laf
            La3:
                r3 = move-exception
                boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r4 == 0) goto Laf
                java.lang.String r3 = r3.getMessage()
                com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r0, r3)
            Laf:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeVideoView.C8374b.m28455a(int, int):void");
        }

        public C8374b(MBridgeVideoView mBridgeVideoView) {
            this.f23902a = mBridgeVideoView;
            if (mBridgeVideoView != null) {
                this.f23913l = mBridgeVideoView.getUnitId();
                this.f23914m = mBridgeVideoView.getCampaign();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayStarted(int i2) {
            super.onPlayStarted(i2);
            if (!this.f23906e) {
                MBridgeVideoView mBridgeVideoView = this.f23902a;
                if (mBridgeVideoView != null) {
                    mBridgeVideoView.f23810F = true;
                }
                this.f23902a.f23613e.mo28042a(10, this.f23908g);
                this.f23906e = true;
            }
            this.f23905d = i2;
            CampaignEx campaignEx = this.f23914m;
            if (campaignEx != null) {
                int videoCompleteTime = campaignEx.getVideoCompleteTime();
                if (videoCompleteTime <= 0) {
                    videoCompleteTime = i2;
                }
                String str = "mbridge_reward_shape_progress";
                if (this.f23914m.isDynamicView()) {
                    MBridgeVideoView mBridgeVideoView2 = this.f23902a;
                    if (mBridgeVideoView2 != null && mBridgeVideoView2.f23868u != null) {
                        if (this.f23914m.getDynamicTempCode() != 5 || this.f23902a.mCurrPlayNum <= 1 || videoCompleteTime > 0) {
                            if (videoCompleteTime > 0) {
                                if (!this.f23912k || this.f23914m.getDynamicTempCode() == 5) {
                                    m28453d();
                                }
                                str = "mbridge_reward_video_time_count_num_bg";
                            }
                            this.f23902a.f23868u.setBackgroundResource(C7745t.m26412a(C7535b.m25216d().m25238g(), str, "drawable"));
                        } else {
                            this.f23902a.f23868u.setBackgroundResource(C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_reward_video_time_count_num_bg", "drawable"));
                            m28453d();
                        }
                    }
                } else if (videoCompleteTime > 0) {
                    this.f23902a.f23868u.setBackgroundResource(C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_reward_video_time_count_num_bg", "drawable"));
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, C7717af.m26267b(C7535b.m25216d().m25238g(), 30.0f));
                    int m26267b = C7717af.m26267b(C7535b.m25216d().m25238g(), 5.0f);
                    layoutParams.addRule(1, C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_native_endcard_feed_btn", "id"));
                    layoutParams.setMargins(m26267b, 0, 0, 0);
                    this.f23902a.f23868u.setPadding(m26267b, 0, m26267b, 0);
                    this.f23902a.f23868u.setLayoutParams(layoutParams);
                } else {
                    this.f23902a.f23868u.setBackgroundResource(C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_reward_shape_progress", "drawable"));
                }
            }
            if (this.f23902a.f23872y != null) {
                this.f23902a.f23872y.setMax(i2);
            }
            CampaignEx campaignEx2 = this.f23914m;
            if (campaignEx2 != null && campaignEx2.getAdSpaceT() == 2) {
                this.f23902a.f23870w.setVisibility(0);
            }
            if (this.f23902a.f23868u.getVisibility() == 0) {
                this.f23902a.m28431j();
            }
            boolean unused = MBridgeVideoView.f23799al = false;
            if (this.f23902a.f23814J == 0) {
                this.f23902a.setCTALayoutVisibleOrGone();
            }
            this.f23902a.showMoreOfferInPlayTemplate();
            this.f23902a.showBaitClickView();
            MBridgeVideoView.m28444s(this.f23902a);
        }

        /* renamed from: d */
        private void m28453d() {
            MBridgeVideoView mBridgeVideoView = this.f23902a;
            if (mBridgeVideoView == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mBridgeVideoView.f23868u.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -2;
                layoutParams.height = C7717af.m26267b(C7535b.m25216d().m25238g(), 25.0f);
                this.f23902a.f23868u.setLayoutParams(layoutParams);
            }
            int m26267b = C7717af.m26267b(C7535b.m25216d().m25238g(), 5.0f);
            this.f23902a.f23868u.setPadding(m26267b, 0, m26267b, 0);
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayCompleted() {
            MBridgeVideoView mBridgeVideoView;
            super.onPlayCompleted();
            this.f23902a.f23863ax = true;
            if (this.f23914m != null) {
                this.f23902a.f23868u.setText(C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_reward_video_view_reward_time_complete", "string"));
                this.f23914m.setVideoPlayProgress(100);
                if (this.f23914m.getAdSpaceT() == 2) {
                    this.f23902a.f23869v.setVisibility(4);
                    if (this.f23902a.f23873z != null) {
                        this.f23902a.f23873z.setClickable(false);
                    }
                    if (this.f23902a.f23867t != null) {
                        this.f23902a.f23867t.setClickable(false);
                    }
                }
            } else {
                this.f23902a.f23868u.setText("0");
            }
            MediaEvents mediaEvents = this.f23907f;
            if (mediaEvents != null) {
                mediaEvents.complete();
                C7712aa.m26192a("omsdk", "play:  videoEvents.complete()");
            }
            this.f23902a.f23866s.setClickable(false);
            String m28408b = this.f23902a.m28408b(true);
            CampaignEx campaignEx = this.f23914m;
            if (campaignEx != null && campaignEx.getDynamicTempCode() == 5 && (mBridgeVideoView = this.f23902a) != null && mBridgeVideoView.f23808D != null && this.f23902a.mCampaignSize > this.f23902a.mCurrPlayNum) {
                HashMap hashMap = new HashMap();
                hashMap.put(C7198a.h.f17569L, Integer.valueOf(this.f23902a.mCurrPlayNum));
                if (this.f23902a.mMuteSwitch != 0) {
                    hashMap.put(CampaignEx.JSON_NATIVE_VIDEO_MUTE, Integer.valueOf(this.f23902a.mMuteSwitch));
                }
                this.f23902a.f23808D.mo27542a(hashMap);
                return;
            }
            this.f23902a.f23613e.mo28042a(121, "");
            this.f23902a.f23613e.mo28042a(11, m28408b);
            int i2 = this.f23904c;
            this.f23903b = i2;
            this.f23902a.mCurrentPlayProgressTime = i2;
            boolean unused = MBridgeVideoView.f23799al = true;
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayError(String str) {
            C7712aa.m26198d("DefaultVideoPlayerStatusListener", "errorStr" + str);
            super.onPlayError(str);
            MBridgeVideoView mBridgeVideoView = this.f23902a;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.f23613e.mo28042a(12, str);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x00e6 A[Catch: Exception -> 0x011e, TryCatch #0 {Exception -> 0x011e, blocks: (B:14:0x0053, B:17:0x005f, B:19:0x0097, B:24:0x00d1, B:26:0x00e6, B:28:0x00f2, B:29:0x00fb, B:31:0x0103, B:33:0x010b, B:35:0x0113, B:37:0x009b, B:38:0x00ab, B:43:0x00b3, B:44:0x00ca, B:45:0x00bf), top: B:13:0x0053 }] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0103 A[Catch: Exception -> 0x011e, TryCatch #0 {Exception -> 0x011e, blocks: (B:14:0x0053, B:17:0x005f, B:19:0x0097, B:24:0x00d1, B:26:0x00e6, B:28:0x00f2, B:29:0x00fb, B:31:0x0103, B:33:0x010b, B:35:0x0113, B:37:0x009b, B:38:0x00ab, B:43:0x00b3, B:44:0x00ca, B:45:0x00bf), top: B:13:0x0053 }] */
        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onPlayProgress(int r12, int r13) {
            /*
                Method dump skipped, instructions count: 918
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeVideoView.C8374b.onPlayProgress(int, int):void");
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onBufferingStart(String str) {
            try {
                super.onBufferingStart(str);
                MediaEvents mediaEvents = this.f23907f;
                if (mediaEvents != null) {
                    mediaEvents.bufferStart();
                }
                this.f23902a.f23613e.mo28042a(13, "");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onBufferingEnd() {
            try {
                super.onBufferingEnd();
                MediaEvents mediaEvents = this.f23907f;
                if (mediaEvents != null) {
                    mediaEvents.bufferFinish();
                    C7712aa.m26192a("omsdk", "play:  videoEvents.bufferFinish()");
                }
                this.f23902a.f23613e.mo28042a(14, "");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlaySetDataSourceError(String str) {
            super.onPlaySetDataSourceError(str);
        }

        /* renamed from: c */
        public final void m28460c() {
            this.f23902a = null;
            boolean unused = MBridgeVideoView.f23799al = false;
        }
    }

    /* renamed from: com.mbridge.msdk.video.module.MBridgeVideoView$a */
    public static class C8373a {

        /* renamed from: a */
        public int f23899a;

        /* renamed from: b */
        public int f23900b;

        /* renamed from: c */
        public boolean f23901c;

        public final String toString() {
            return "ProgressData{curPlayPosition=" + this.f23899a + ", allDuration=" + this.f23900b + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public void onBackPress() {
        if (this.f23844ad || this.f23817M || this.f23860au) {
            return;
        }
        if (this.f23845ae) {
            m28409b();
            return;
        }
        boolean z = this.f23846af;
        if (z && this.f23847ag) {
            m28409b();
        } else {
            if (z || !this.f23848ah) {
                return;
            }
            m28409b();
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void notifyCloseBtn(int i2) {
        if (i2 == 0) {
            this.f23846af = true;
            this.f23848ah = false;
        } else if (i2 == 1) {
            this.f23847ag = true;
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void showIVRewardAlertView(String str) {
        this.f23613e.mo28042a(8, "");
    }

    public void notifyVideoClose() {
        this.f23613e.mo28042a(2, "");
    }

    public void setAdSession(AdSession adSession) {
        this.f23853an = adSession;
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.f23854ao = mediaEvents;
        C8374b c8374b = this.f23837aJ;
        if (c8374b != null) {
            c8374b.f23907f = mediaEvents;
        }
    }

    public int getMute() {
        return this.f23852am;
    }

    public void setIVRewardEnable(int i2, int i3, int i4) {
        this.f23856aq = i2;
        this.f23857ar = i3;
        this.f23858as = i4;
    }

    public void setDialogRole(int i2) {
        this.f23862aw = i2 == 1;
        C7712aa.m26198d(MBridgeBaseView.TAG, i2 + " " + this.f23862aw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public String m28408b(boolean z) {
        if (!this.f23851ak) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!this.f23859at) {
                jSONObject.put("Alert_window_status", C7604a.f20495s);
            }
            if (this.f23861av) {
                jSONObject.put("Alert_window_status", C7604a.f20497u);
            }
            if (this.f23860au) {
                jSONObject.put("Alert_window_status", C7604a.f20496t);
            }
            jSONObject.put("complete_info", z ? 1 : 2);
            return jSONObject.toString();
        } catch (Exception unused) {
            C7712aa.m26198d(MBridgeBaseView.TAG, "getIVRewardStatusString ERROR");
            return "";
        }
    }

    public void setNotchPadding(final int i2, final int i3, final int i4, final int i5) {
        RelativeLayout relativeLayout;
        try {
            C7712aa.m26198d(MBridgeBaseView.TAG, "NOTCH VideoView " + String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
            if (!(Math.max(Math.max(layoutParams.leftMargin, layoutParams.rightMargin), Math.max(layoutParams.topMargin, layoutParams.bottomMargin)) > Math.max(Math.max(i2, i3), Math.max(i4, i5))) && (relativeLayout = this.f23870w) != null) {
                relativeLayout.postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.14
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (MBridgeVideoView.this.f23870w == null) {
                            return;
                        }
                        MBridgeVideoView.this.f23870w.setVisibility(0);
                        if (MBridgeVideoView.this.f23610b == null || MBridgeVideoView.this.f23610b.getAdSpaceT() == 2) {
                            return;
                        }
                        MBridgeVideoView.this.f23870w.setPadding(i2, i4, i3, i5);
                        MBridgeVideoView.this.f23870w.startAnimation(MBridgeVideoView.this.f23829aB);
                    }
                }, 200L);
            }
            if (this.f23868u.getVisibility() == 0) {
                m28431j();
            }
        } catch (Exception e2) {
            C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m28431j() {
        if (this.f23610b != null) {
            this.f23610b.setCampaignUnitId(this.f23825U);
            C7532b.m25161a().m25173a(this.f23825U + "_1", this.f23610b);
        }
        if (C7532b.m25161a().m25179b()) {
            if (this.f23873z != null) {
                C7532b.m25161a().m25174a(this.f23825U + "_1", this.f23873z);
                return;
            }
            return;
        }
        FeedBackButton feedBackButton = this.f23873z;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(8);
        }
    }

    /* renamed from: com.mbridge.msdk.video.module.MBridgeVideoView$2 */
    final class C83652 implements InterfaceC7618c {
        C83652() {
        }

        @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
        public final void onSuccessLoad(final Bitmap bitmap, String str) {
            if (bitmap != null) {
                try {
                    if (bitmap.isRecycled() || MBridgeVideoView.this.f23871x == null) {
                        return;
                    }
                    C7630b.m25754d().execute(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                final Bitmap m26368a = C7737l.m26368a(bitmap, 10);
                                MBridgeVideoView.this.f23871x.post(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.2.1.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MBridgeVideoView.this.f23871x.setVisibility(0);
                                        MBridgeVideoView.this.f23871x.setImageBitmap(m26368a);
                                    }
                                });
                            } catch (Exception e2) {
                                C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
                            }
                        }
                    });
                } catch (Throwable th) {
                    C7712aa.m26198d(MBridgeBaseView.TAG, th.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
        public final void onFailedLoad(String str, String str2) {
            C7712aa.m26198d(MBridgeBaseView.TAG, str);
        }
    }

    /* renamed from: a */
    private void m28404a(String str) {
        C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(str, new C83652());
    }

    public void setCTALayoutVisibleOrGone() {
        FrameLayout frameLayout;
        if (this.f23610b != null && this.f23610b.isDynamicView() && (frameLayout = this.f23811G) != null && this.f23814J >= -1) {
            MBridgeClickCTAView mBridgeClickCTAView = this.f23812H;
            if (mBridgeClickCTAView == null && frameLayout != null) {
                if (mBridgeClickCTAView == null) {
                    MBridgeClickCTAView mBridgeClickCTAView2 = new MBridgeClickCTAView(getContext());
                    this.f23812H = mBridgeClickCTAView2;
                    mBridgeClickCTAView2.setCampaign(this.f23610b);
                    this.f23812H.setUnitId(this.f23825U);
                    InterfaceC8375a interfaceC8375a = this.f23807C;
                    if (interfaceC8375a != null) {
                        this.f23812H.setNotifyListener(new C8384i(interfaceC8375a));
                    }
                    this.f23812H.preLoadData(this.f23813I);
                }
                this.f23811G.addView(this.f23812H);
            }
            int i2 = this.f23814J;
            if (i2 >= 0) {
                this.f23811G.setVisibility(0);
                return;
            }
            if (i2 == -1) {
                if (this.f23811G.getVisibility() != 0) {
                    this.f23811G.setVisibility(0);
                    postDelayed(this.f23839aL, 3000L);
                } else {
                    this.f23811G.setVisibility(8);
                    getHandler().removeCallbacks(this.f23839aL);
                }
            }
        }
    }

    public void showMoreOfferInPlayTemplate() {
        if (this.f23610b == null || this.f23815K == null || !this.f23610b.isDynamicView() || this.f23610b.getRewardTemplateMode() == null) {
            return;
        }
        String m25412e = this.f23610b.getRewardTemplateMode().m25412e();
        if (TextUtils.isEmpty(m25412e)) {
            return;
        }
        try {
            String m26320a = C7723al.m26320a(m25412e, "mof");
            if (TextUtils.isEmpty(m26320a) || Integer.parseInt(m26320a) != 1) {
                return;
            }
            C8304a.m28288a().m28293a(this.f23610b, this, new C8384i(this.f23807C), 1);
        } catch (Exception e2) {
            C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void showBaitClickView() {
        int parseInt;
        MBridgeBaitClickView mBridgeBaitClickView;
        if (this.f23610b == null || !this.f23610b.isDynamicView() || this.f23610b.getRewardTemplateMode() == null) {
            return;
        }
        String m25412e = this.f23610b.getRewardTemplateMode().m25412e();
        if (TextUtils.isEmpty(m25412e)) {
            return;
        }
        try {
            String m26320a = C7723al.m26320a(m25412e, "bait_click");
            if (TextUtils.isEmpty(m26320a) || (parseInt = Integer.parseInt(m26320a)) == 0 || (mBridgeBaitClickView = this.f23830aC) == null) {
                return;
            }
            mBridgeBaitClickView.setVisibility(0);
            this.f23830aC.init(parseInt);
            this.f23830aC.startAnimation();
            this.f23830aC.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeVideoView.this.f23613e != null) {
                        MBridgeVideoView.m28403a(MBridgeVideoView.this, "bait_click_clicked");
                    }
                }
            });
        } catch (Exception e2) {
            C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void showRewardPopView() {
        AcquireRewardPopViewParameters acquireRewardPopViewParameters;
        MBAcquireRewardPopView mBAcquireRewardPopView = this.f23836aI;
        if (mBAcquireRewardPopView == null || (acquireRewardPopViewParameters = this.f23835aH) == null) {
            return;
        }
        try {
            mBAcquireRewardPopView.init(acquireRewardPopViewParameters);
            this.f23836aI.setVisibility(0);
            setCover(true);
            m28418f();
            this.f23818N = true;
            if (this.f23610b != null) {
                this.f23610b.isRewardPopViewShowed = true;
            }
        } catch (Exception e2) {
            C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void onActivityResume() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.f23836aI;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onResume();
            }
        } catch (Throwable th) {
            C7712aa.m26198d(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void onActivityPause() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.f23836aI;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onPause();
            }
        } catch (Throwable th) {
            C7712aa.m26198d(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void onActivityStop() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.f23836aI;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onStop();
            }
        } catch (Throwable th) {
            C7712aa.m26198d(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public int m28433k() {
        int m28436l;
        int i2 = 0;
        try {
            m28436l = m28436l();
        } catch (Throwable th) {
            C7712aa.m26198d(MBridgeBaseView.TAG, th.getMessage());
        }
        if (this.f23610b == null) {
            return m28436l;
        }
        i2 = this.f23610b.getVideoCompleteTime();
        if (this.f23610b.getDynamicTempCode() != 5 && i2 > m28436l) {
            i2 = m28436l;
        }
        if (i2 <= 0) {
            return m28436l;
        }
        return i2;
    }

    /* renamed from: l */
    private int m28436l() {
        try {
            C8374b c8374b = this.f23837aJ;
            int m28459b = c8374b != null ? c8374b.m28459b() : 0;
            return m28459b == 0 ? this.f23610b.getVideoLength() : m28459b;
        } catch (Throwable th) {
            C7712aa.m26198d(MBridgeBaseView.TAG, th.getMessage());
            return 0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            if (this.f23839aL != null) {
                getHandler().removeCallbacks(this.f23839aL);
            }
            if (this.f23831aD != 0) {
                removeCallbacks(this.f23840aM);
            }
        } catch (Throwable th) {
            C7712aa.m26198d(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void releasePlayer() {
        try {
            PlayerView playerView = this.f23866s;
            if (playerView != null && !this.f23843ac) {
                playerView.release();
                C7697m.m26065a().m26083a("2000146", this.f23610b, new HashMap());
            }
            C8374b c8374b = this.f23837aJ;
            if (c8374b != null) {
                c8374b.m28460c();
            }
            if (this.f23807C != null) {
                this.f23807C = null;
            }
        } catch (Exception e2) {
            C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ void m28403a(com.mbridge.msdk.video.module.MBridgeVideoView r9, java.lang.String r10) {
        /*
            com.mbridge.msdk.video.module.a.a r0 = r9.f23807C
            if (r0 == 0) goto L96
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r9.f23610b
            if (r0 == 0) goto L4f
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r9.f23610b     // Catch: java.lang.Exception -> L4b
            com.mbridge.msdk.foundation.entity.CampaignEx$c r0 = r0.getRewardTemplateMode()     // Catch: java.lang.Exception -> L4b
            java.lang.String r1 = ""
            if (r0 == 0) goto L25
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L4b
            r2.<init>()     // Catch: java.lang.Exception -> L4b
            int r0 = r0.m25409b()     // Catch: java.lang.Exception -> L4b
            r2.append(r0)     // Catch: java.lang.Exception -> L4b
            r2.append(r1)     // Catch: java.lang.Exception -> L4b
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L4b
        L25:
            r7 = r1
            android.content.Context r0 = r9.f23609a     // Catch: java.lang.Exception -> L4b
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r9.f23610b     // Catch: java.lang.Exception -> L4b
            java.lang.String r2 = r1.getCampaignUnitId()     // Catch: java.lang.Exception -> L4b
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r9.f23610b     // Catch: java.lang.Exception -> L4b
            boolean r3 = r1.isBidCampaign()     // Catch: java.lang.Exception -> L4b
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r9.f23610b     // Catch: java.lang.Exception -> L4b
            java.lang.String r4 = r1.getRequestId()     // Catch: java.lang.Exception -> L4b
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r9.f23610b     // Catch: java.lang.Exception -> L4b
            java.lang.String r5 = r1.getRequestIdNotice()     // Catch: java.lang.Exception -> L4b
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r9.f23610b     // Catch: java.lang.Exception -> L4b
            java.lang.String r6 = r1.getId()     // Catch: java.lang.Exception -> L4b
            r1 = r10
            com.mbridge.msdk.foundation.same.report.C7701q.m26142a(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L4b
            goto L4f
        L4b:
            r10 = move-exception
            r10.printStackTrace()
        L4f:
            r10 = 0
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L62
            r0.<init>()     // Catch: org.json.JSONException -> L62
            java.lang.String r10 = com.mbridge.msdk.foundation.same.C7604a.f20484h     // Catch: org.json.JSONException -> L60
            r1 = 0
            org.json.JSONObject r1 = r9.m28315a(r1)     // Catch: org.json.JSONException -> L60
            r0.put(r10, r1)     // Catch: org.json.JSONException -> L60
            goto L69
        L60:
            r10 = move-exception
            goto L66
        L62:
            r0 = move-exception
            r8 = r0
            r0 = r10
            r10 = r8
        L66:
            r10.printStackTrace()
        L69:
            com.mbridge.msdk.video.module.a.a r10 = r9.f23807C
            r1 = 105(0x69, float:1.47E-43)
            r10.mo28042a(r1, r0)
            com.mbridge.msdk.foundation.controller.b r10 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            android.content.Context r10 = r10.m25238g()
            if (r10 == 0) goto L96
            com.mbridge.msdk.foundation.controller.b r10 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()     // Catch: java.lang.Exception -> L8c
            android.content.Context r10 = r10.m25238g()     // Catch: java.lang.Exception -> L8c
            android.content.Context r10 = r10.getApplicationContext()     // Catch: java.lang.Exception -> L8c
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = r9.f23610b     // Catch: java.lang.Exception -> L8c
            com.mbridge.msdk.video.module.p417b.C8392b.m28494d(r10, r9)     // Catch: java.lang.Exception -> L8c
            goto L96
        L8c:
            r9 = move-exception
            java.lang.String r10 = "MBridgeBaseView"
            java.lang.String r9 = r9.getMessage()
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r10, r9)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeVideoView.m28403a(com.mbridge.msdk.video.module.MBridgeVideoView, java.lang.String):void");
    }

    /* renamed from: s */
    static /* synthetic */ void m28444s(MBridgeVideoView mBridgeVideoView) {
        String m25412e;
        if (mBridgeVideoView.f23610b == null || !mBridgeVideoView.f23610b.isDynamicView() || mBridgeVideoView.f23816L) {
            return;
        }
        if (!TextUtils.isEmpty(mBridgeVideoView.f23610b.getMof_template_url())) {
            m25412e = mBridgeVideoView.f23610b.getMof_template_url();
        } else if (mBridgeVideoView.f23610b.getRewardTemplateMode() == null) {
            return;
        } else {
            m25412e = mBridgeVideoView.f23610b.getRewardTemplateMode().m25412e();
        }
        if (TextUtils.isEmpty(m25412e)) {
            return;
        }
        try {
            String m26320a = C7723al.m26320a(m25412e, "guideShow");
            String m26320a2 = C7723al.m26320a(m25412e, "guideDelay");
            String m26320a3 = C7723al.m26320a(m25412e, "guideTime");
            String m26320a4 = C7723al.m26320a(m25412e, "guideRewardTime");
            if (!TextUtils.isEmpty(m26320a)) {
                mBridgeVideoView.f23831aD = Integer.parseInt(m26320a);
            }
            if (!TextUtils.isEmpty(m26320a2)) {
                int parseInt = Integer.parseInt(m26320a2);
                mBridgeVideoView.f23832aE = parseInt;
                if (parseInt > 10 || parseInt < 3) {
                    mBridgeVideoView.f23832aE = 5;
                }
            }
            if (!TextUtils.isEmpty(m26320a3)) {
                int parseInt2 = Integer.parseInt(m26320a3);
                mBridgeVideoView.f23833aF = parseInt2;
                if (parseInt2 > 10 || parseInt2 < 3) {
                    mBridgeVideoView.f23833aF = 5;
                }
            }
            if (!TextUtils.isEmpty(m26320a4)) {
                int parseInt3 = Integer.parseInt(m26320a4);
                mBridgeVideoView.f23834aG = parseInt3;
                if (parseInt3 > 10 || parseInt3 < 5) {
                    mBridgeVideoView.f23834aG = 5;
                }
            }
            int i2 = mBridgeVideoView.f23831aD;
            if (i2 > 0 && i2 <= 2) {
                int m28433k = mBridgeVideoView.m28433k();
                if (m28433k == 0 || m28433k > mBridgeVideoView.f23832aE) {
                    int i3 = m28433k - mBridgeVideoView.f23832aE;
                    if (i3 >= 0 && mBridgeVideoView.f23834aG > i3) {
                        mBridgeVideoView.f23834aG = i3;
                    }
                    int m28436l = mBridgeVideoView.m28436l();
                    if (mBridgeVideoView.f23834aG >= m28436l) {
                        mBridgeVideoView.f23834aG = m28436l - mBridgeVideoView.f23832aE;
                    }
                    if (mBridgeVideoView.f23832aE >= m28436l) {
                        return;
                    }
                    ArrayList<String> arrayList = new ArrayList<>();
                    arrayList.add(mBridgeVideoView.f23610b.getAppName());
                    C7353e m24403g = C7354f.m24384a().m24403g(C7535b.m25216d().m25239h());
                    mBridgeVideoView.f23835aH = new AcquireRewardPopViewParameters.Builder("", mBridgeVideoView.f23825U, mBridgeVideoView.f23831aD, m24403g != null ? m24403g.m24279aH() : "US").setAutoDismissTime(mBridgeVideoView.f23833aF).setReduceTime(mBridgeVideoView.f23834aG).setBehaviourListener(new AcquireRewardPopViewBehaviourListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.5
                        @Override // com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener
                        public final void onReceivedSuccess(int i4) {
                            MBridgeVideoView.this.f23818N = false;
                            MBridgeVideoView.this.setCover(false);
                            int m28433k2 = MBridgeVideoView.this.m28433k() - i4;
                            MBridgeVideoView.this.f23610b.setVideoCompleteTime(m28433k2);
                            MBridgeVideoView.this.m28422g();
                            if (MBridgeVideoView.this.f23613e != null) {
                                MBridgeVideoView.this.f23613e.mo28042a(130, Integer.valueOf(m28433k2));
                            }
                            C7701q.m26144a(MBridgeVideoView.this.f23610b, MBridgeVideoView.this.f23825U, MBridgeVideoView.this.f23831aD, 1, "");
                        }

                        @Override // com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener
                        public final void onReceivedFail(String str) {
                            MBridgeVideoView.this.f23818N = false;
                            MBridgeVideoView.this.setCover(false);
                            MBridgeVideoView.this.m28422g();
                            C7701q.m26144a(MBridgeVideoView.this.f23610b, MBridgeVideoView.this.f23825U, MBridgeVideoView.this.f23831aD, 2, str);
                        }

                        @Override // com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener
                        public final void onOutOfContentClicked(float f2, float f3) {
                            if (MBridgeVideoView.this.f23807C != null) {
                                MBridgeVideoView.this.f23807C.mo28042a(105, "");
                            }
                        }
                    }).setRightAnswerList(arrayList).build();
                    mBridgeVideoView.postDelayed(mBridgeVideoView.f23840aM, 1000L);
                }
            }
        } catch (Throwable th) {
            C7712aa.m26198d(MBridgeBaseView.TAG, th.getMessage());
        }
    }
}
