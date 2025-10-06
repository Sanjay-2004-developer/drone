package com.mbridge.msdk.reward.player;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.reward.adapter.RewardUnitCacheManager;
import com.mbridge.msdk.reward.p384b.C8099a;
import com.mbridge.msdk.reward.p385c.C8100a;
import com.mbridge.msdk.scheme.applet.AppletModelManager;
import com.mbridge.msdk.video.dynview.p400a.C8267a;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8274a;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8277d;
import com.mbridge.msdk.video.dynview.p408h.C8286b;
import com.mbridge.msdk.video.module.p417b.C8392b;
import com.mbridge.msdk.video.p396bt.module.MBTempContainer;
import com.mbridge.msdk.video.p396bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8256a;
import com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h;
import com.mbridge.msdk.video.signal.activity.AbstractJSActivity;
import com.mbridge.msdk.video.signal.factory.C8506b;
import com.mbridge.msdk.videocommon.C8511a;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.download.C8524c;
import com.mbridge.msdk.videocommon.download.C8535n;
import com.mbridge.msdk.videocommon.p420a.C8512a;
import com.mbridge.msdk.videocommon.p421b.C8515c;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class MBRewardVideoActivity extends AbstractJSActivity {
    public static String INTENT_EXTRADATA = "extraData";
    public static String INTENT_ISBID = "isBid";
    public static String INTENT_ISBIG_OFFER = "isBigOffer";
    public static String INTENT_ISIV = "isIV";
    public static String INTENT_IVREWARD_MODETYPE = "ivRewardMode";
    public static String INTENT_IVREWARD_VALUE = "ivRewardValue";
    public static String INTENT_IVREWARD_VALUETYPE = "ivRewardValueType";
    public static String INTENT_MUTE = "mute";
    public static String INTENT_REWARD = "reward";
    public static String INTENT_UNITID = "unitId";
    public static String INTENT_USERID = "userId";
    public static String SAVE_STATE_KEY_REPORT = "hasRelease";

    /* renamed from: A */
    private boolean f22624A;

    /* renamed from: I */
    private String f22632I;

    /* renamed from: a */
    private String f22635a;

    /* renamed from: b */
    private String f22636b;

    /* renamed from: c */
    private String f22637c;

    /* renamed from: d */
    private C8515c f22638d;

    /* renamed from: h */
    private int f22642h;

    /* renamed from: i */
    private int f22643i;

    /* renamed from: j */
    private int f22644j;

    /* renamed from: m */
    private InterfaceC8265h f22647m;

    /* renamed from: n */
    private C8521c f22648n;

    /* renamed from: q */
    private C8522a f22651q;

    /* renamed from: r */
    private CampaignEx f22652r;

    /* renamed from: s */
    private List<C8522a> f22653s;

    /* renamed from: t */
    private List<CampaignEx> f22654t;

    /* renamed from: u */
    private MBTempContainer f22655u;

    /* renamed from: v */
    private MBridgeBTContainer f22656v;

    /* renamed from: w */
    private WindVaneWebView f22657w;

    /* renamed from: x */
    private InterfaceC8256a f22658x;

    /* renamed from: y */
    private String f22659y;

    /* renamed from: z */
    private String f22660z;

    /* renamed from: e */
    private int f22639e = 2;

    /* renamed from: f */
    private boolean f22640f = false;

    /* renamed from: g */
    private boolean f22641g = false;

    /* renamed from: k */
    private boolean f22645k = false;

    /* renamed from: l */
    private boolean f22646l = false;

    /* renamed from: o */
    private boolean f22649o = false;

    /* renamed from: p */
    private boolean f22650p = false;

    /* renamed from: B */
    private int f22625B = 1;

    /* renamed from: C */
    private int f22626C = 0;

    /* renamed from: D */
    private int f22627D = 0;

    /* renamed from: E */
    private int f22628E = 0;

    /* renamed from: F */
    private int f22629F = 0;

    /* renamed from: G */
    private int f22630G = 0;

    /* renamed from: H */
    private int f22631H = 0;

    /* renamed from: J */
    private InterfaceC8274a f22633J = new InterfaceC8274a() { // from class: com.mbridge.msdk.reward.player.MBRewardVideoActivity.1
        @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8274a
        /* renamed from: a */
        public final void mo27542a(Map<String, Object> map) {
            if (map == null) {
                return;
            }
            if (map.containsKey(CampaignEx.JSON_NATIVE_VIDEO_MUTE)) {
                MBRewardVideoActivity.this.f22639e = ((Integer) map.get(CampaignEx.JSON_NATIVE_VIDEO_MUTE)).intValue();
            }
            if (map.containsKey(C7198a.h.f17569L)) {
                int intValue = ((Integer) map.get(C7198a.h.f17569L)).intValue();
                if (MBRewardVideoActivity.this.f22654t == null || MBRewardVideoActivity.this.f22654t.size() <= 0 || intValue < 1) {
                    return;
                }
                MBRewardVideoActivity mBRewardVideoActivity = MBRewardVideoActivity.this;
                mBRewardVideoActivity.f22652r = (CampaignEx) mBRewardVideoActivity.f22654t.get(intValue);
                MBRewardVideoActivity.m27522b(MBRewardVideoActivity.this);
                int i2 = intValue - 1;
                if (MBRewardVideoActivity.this.f22654t.get(i2) != null) {
                    MBRewardVideoActivity.this.f22626C -= ((CampaignEx) MBRewardVideoActivity.this.f22654t.get(i2)).getVideoLength();
                }
                MBRewardVideoActivity mBRewardVideoActivity2 = MBRewardVideoActivity.this;
                MBRewardVideoActivity.this.f22652r.setVideoCompleteTime(mBRewardVideoActivity2.m27511a(mBRewardVideoActivity2.f22652r.getVideoCompleteTime(), MBRewardVideoActivity.this.f22625B));
                MBRewardVideoActivity mBRewardVideoActivity3 = MBRewardVideoActivity.this;
                mBRewardVideoActivity3.m27517a(mBRewardVideoActivity3.f22652r);
            }
        }
    };

    /* renamed from: K */
    private InterfaceC8277d f22634K = new InterfaceC8277d() { // from class: com.mbridge.msdk.reward.player.MBRewardVideoActivity.2
        @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8277d
        /* renamed from: a */
        public final void mo27544a(CampaignEx campaignEx) {
            if (campaignEx != null) {
                if (MBRewardVideoActivity.this.f22656v != null) {
                    new C8286b().m28224b(MBRewardVideoActivity.this.f22656v, 500L);
                }
                MBRewardVideoActivity.this.f22652r = campaignEx;
                MBRewardVideoActivity mBRewardVideoActivity = MBRewardVideoActivity.this;
                mBRewardVideoActivity.m27517a(mBRewardVideoActivity.f22652r);
                return;
            }
            MBRewardVideoActivity.this.m27519a("campaign is null");
        }

        @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8277d
        /* renamed from: a */
        public final void mo27543a() {
            if (MBRewardVideoActivity.this.f22656v != null) {
                new C8286b().m28224b(MBRewardVideoActivity.this.f22656v, 500L);
            }
            MBRewardVideoActivity.this.f22645k = true;
            MBRewardVideoActivity.this.m27524b();
            if (MBRewardVideoActivity.this.f22655u != null) {
                MBRewardVideoActivity.this.f22655u.setNotchPadding(MBRewardVideoActivity.this.f22631H, MBRewardVideoActivity.this.f22627D, MBRewardVideoActivity.this.f22629F, MBRewardVideoActivity.this.f22628E, MBRewardVideoActivity.this.f22630G);
            }
        }
    };

    /* renamed from: b */
    static /* synthetic */ int m27522b(MBRewardVideoActivity mBRewardVideoActivity) {
        int i2 = mBRewardVideoActivity.f22625B;
        mBRewardVideoActivity.f22625B = i2 + 1;
        return i2;
    }

    @Override // com.mbridge.msdk.activity.MBBaseActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        CampaignEx campaignEx;
        List<C8522a> list;
        String str = "";
        super.onCreate(bundle);
        MBridgeConstans.isRewardActivityShowing = true;
        C7535b.m25216d().m25221a((Context) this);
        try {
            int findLayout = findLayout("mbridge_more_offer_activity");
            if (findLayout < 0) {
                m27519a("no mbridge_more_offer_activity layout");
                return;
            }
            setContentView(findLayout);
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra(INTENT_UNITID);
            this.f22635a = stringExtra;
            if (TextUtils.isEmpty(stringExtra)) {
                m27519a("data empty error");
                return;
            }
            this.f22647m = C8099a.f22490h.get(this.f22635a);
            this.f22636b = intent.getStringExtra(MBridgeConstans.PLACEMENT_ID);
            this.f22638d = C8515c.m28725b(intent.getStringExtra(INTENT_REWARD));
            this.f22637c = intent.getStringExtra(INTENT_USERID);
            this.f22639e = intent.getIntExtra(INTENT_MUTE, 2);
            this.f22640f = intent.getBooleanExtra(INTENT_ISIV, false);
            C7535b.m25216d().m25219a(this.f22640f ? 287 : 94);
            this.f22641g = intent.getBooleanExtra(INTENT_ISBID, false);
            this.f22660z = intent.getStringExtra(INTENT_EXTRADATA);
            if (this.f22640f) {
                this.f22642h = intent.getIntExtra(INTENT_IVREWARD_MODETYPE, 0);
                this.f22643i = intent.getIntExtra(INTENT_IVREWARD_VALUETYPE, 0);
                this.f22644j = intent.getIntExtra(INTENT_IVREWARD_VALUE, 0);
            }
            this.jsFactory = new C8506b(this);
            registerJsFactory(this.jsFactory);
            if (this.f22647m == null) {
                m27519a("showRewardListener is null");
                return;
            }
            C8521c c8521c = RewardUnitCacheManager.getInstance().get(this.f22636b, this.f22635a);
            this.f22648n = c8521c;
            if (c8521c == null) {
                C8521c m28762a = C8520b.m28756a().m28762a(C7535b.m25216d().m25239h(), this.f22635a);
                this.f22648n = m28762a;
                if (m28762a == null) {
                    this.f22648n = C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f22635a, this.f22640f);
                }
            }
            C8521c c8521c2 = this.f22648n;
            if (c8521c2 != null) {
                this.f22638d.m28728a(c8521c2.m28814m());
                this.f22638d.m28729a(this.f22648n.m28816n());
            }
            C8515c c8515c = this.f22638d;
            if (c8515c != null && c8515c.m28730b() <= 0) {
                this.f22638d.m28728a(1);
            }
            int m26412a = C7745t.m26412a(this, "mbridge_reward_activity_open", "anim");
            int m26412a2 = C7745t.m26412a(this, "mbridge_reward_activity_stay", "anim");
            if (m26412a > 1 && m26412a2 > 1) {
                overridePendingTransition(m26412a, m26412a2);
            }
            if (bundle != null) {
                try {
                    this.f22650p = bundle.getBoolean(SAVE_STATE_KEY_REPORT);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            this.f22653s = C8524c.getInstance().m28927b(this.f22635a);
            this.f22645k = intent.getBooleanExtra(INTENT_ISBIG_OFFER, false);
            C7712aa.m26192a("DynamicViewCampaignResourceDownloader", "进入 show，大模板 " + this.f22645k);
            if (!this.f22645k) {
                List<C8522a> list2 = this.f22653s;
                if (list2 != null && list2.size() > 0) {
                    this.f22651q = this.f22653s.get(0);
                }
                C8522a c8522a = this.f22651q;
                if (c8522a != null) {
                    this.f22652r = c8522a.m28906k();
                    this.f22651q.m28899e(true);
                    this.f22651q.m28900f(false);
                    CampaignEx campaignEx2 = this.f22652r;
                    if (campaignEx2 != null) {
                        this.f22632I = campaignEx2.getCurrentLRid();
                        C8099a.f22486c = this.f22652r.getLocalRequestId();
                        C8099a.f22487d = this.f22652r.getEcppv();
                        C7361b.m24531a(C7535b.m25216d().m25238g(), this.f22652r.getMaitve(), this.f22652r.getMaitve_src());
                    }
                }
                if (this.f22651q == null || this.f22652r == null || this.f22638d == null) {
                    m27519a("data empty error");
                }
                C7697m.m26065a().m26090a("2000129", this.f22632I, new HashMap());
                m27524b();
                m27516a();
                return;
            }
            this.f22654t = C8524c.getInstance().m28920a(this.f22635a);
            C7697m.m26065a().m26097b(this.f22654t);
            this.f22659y = "";
            List<CampaignEx> list3 = this.f22654t;
            if (list3 != null && list3.size() > 0) {
                CampaignEx campaignEx3 = this.f22654t.get(0);
                str = campaignEx3.getCMPTEntryUrl();
                this.f22659y = campaignEx3.getRequestId();
                this.f22632I = campaignEx3.getCurrentLRid();
                C8099a.f22486c = campaignEx3.getLocalRequestId();
                C8099a.f22487d = campaignEx3.getEcppv();
                C7361b.m24531a(C7535b.m25216d().m25238g(), campaignEx3.getMaitve(), campaignEx3.getMaitve_src());
            }
            C8511a.a m28680a = C8511a.m28680a(this.f22635a + "_" + this.f22659y + "_" + str);
            WindVaneWebView m28690a = m28680a != null ? m28680a.m28690a() : null;
            this.f22657w = m28690a;
            if (m28690a == null) {
                if (this.f22651q == null && (list = this.f22653s) != null && list.size() > 0) {
                    this.f22651q = this.f22653s.get(0);
                }
                if (this.f22651q == null) {
                    C8524c c8524c = C8524c.getInstance();
                    int i2 = this.f22640f ? 287 : 94;
                    String str2 = this.f22635a;
                    boolean z = this.f22641g;
                    C8535n m28929c = c8524c.m28929c(str2);
                    this.f22651q = m28929c != null ? m28929c.m29013b(i2, z) : null;
                }
                C8522a c8522a2 = this.f22651q;
                if (c8522a2 != null) {
                    this.f22652r = c8522a2.m28906k();
                    this.f22651q.m28899e(true);
                    this.f22651q.m28900f(false);
                }
                if (this.f22651q != null && (campaignEx = this.f22652r) != null && this.f22638d != null) {
                    this.f22645k = false;
                    try {
                        C8100a.m27502a(campaignEx, C7535b.m25216d().m25238g(), "showMoreOffer showBTOld", this.f22635a, this.f22641g, this.f22652r.getRequestId(), this.f22652r.getRequestIdNotice(), 0L);
                    } catch (Exception unused) {
                    }
                    List<CampaignEx> m28699a = C8512a.m28696a().m28699a(this.f22654t);
                    if (m28699a == null) {
                        m27519a("no available campaign");
                        return;
                    }
                    int size = m28699a.size();
                    if (size == 0) {
                        m27519a("no available campaign");
                        return;
                    }
                    if (m28699a.get(0) == null || !m28699a.get(0).isDynamicView()) {
                        C7697m.m26065a().m26083a("2000129", this.f22652r, new HashMap());
                        m27524b();
                    } else if (size == 1) {
                        CampaignEx campaignEx4 = m28699a.get(0);
                        this.f22652r = campaignEx4;
                        if (campaignEx4 != null) {
                            this.f22632I = campaignEx4.getCurrentLRid();
                            this.f22652r.setCampaignIsFiltered(true);
                            C8100a.m27502a(this.f22652r, C7535b.m25216d().m25238g(), "no available campaign but to one offer show", this.f22635a, this.f22641g, this.f22652r.getRequestId(), this.f22652r.getRequestIdNotice(), 0L);
                        }
                        C7697m.m26065a().m26083a("2000129", this.f22652r, new HashMap());
                        m27517a(this.f22652r);
                    } else {
                        C7697m.m26065a().m26090a("2000129", this.f22632I, new HashMap());
                        m27520a(m28699a);
                    }
                }
                m27519a("data empty error");
                return;
            }
            C7697m.m26065a().m26090a("2000129", this.f22632I, new HashMap());
            m27528c();
            m27516a();
        } catch (Throwable th) {
            m27519a("onCreate error" + th);
            C7697m.m26065a().m26090a("2000129", this.f22632I, new HashMap());
        }
    }

    /* renamed from: a */
    private void m27516a() {
        try {
            ViewGroup viewGroup = (ViewGroup) getWindow().getDecorView();
            BitmapDrawable m25217a = C7535b.m25216d().m25217a(this.f22635a, this.f22640f ? 287 : 94);
            if (m25217a != null) {
                ImageView imageView = new ImageView(C7535b.m25216d().m25238g());
                C7717af.m26247a(imageView, m25217a, getResources().getDisplayMetrics());
                ((ViewGroup) ((ViewGroup) ((ViewGroup) viewGroup.getChildAt(0)).getChildAt(1)).getChildAt(0)).addView(imageView, new ViewGroup.LayoutParams(-1, -1));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m27520a(List<CampaignEx> list) {
        int i2;
        if (list == null) {
            m27519a("no available campaign");
            return;
        }
        if (list.size() == 0) {
            m27519a("no available campaign");
            return;
        }
        if (list.get(0) != null) {
            i2 = list.get(0).getDynamicTempCode();
            this.f22632I = list.get(0).getCurrentLRid();
        } else {
            i2 = 0;
        }
        if (i2 == 5) {
            for (CampaignEx campaignEx : list) {
                if (campaignEx != null) {
                    this.f22626C += campaignEx.getVideoLength();
                }
            }
            CampaignEx campaignEx2 = list.get(0);
            if (campaignEx2 != null) {
                int m27511a = m27511a(campaignEx2.getVideoCompleteTime(), this.f22625B);
                this.f22652r = campaignEx2;
                campaignEx2.setCampaignIsFiltered(true);
                this.f22625B = 1;
                this.f22652r.setVideoCompleteTime(m27511a);
                m27517a(this.f22652r);
                return;
            }
            m27519a("campaign is less");
            return;
        }
        m27528c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27517a(CampaignEx campaignEx) {
        CampaignEx m28906k;
        try {
            List<C8522a> list = this.f22653s;
            if (list != null && list.size() > 0) {
                for (C8522a c8522a : this.f22653s) {
                    if (c8522a != null && (m28906k = c8522a.m28906k()) != null && TextUtils.equals(m28906k.getId(), campaignEx.getId()) && TextUtils.equals(m28906k.getRequestId(), campaignEx.getRequestId())) {
                        this.f22651q = c8522a;
                    }
                }
            }
            this.f22645k = true;
            m27524b();
            MBTempContainer mBTempContainer = this.f22655u;
            if (mBTempContainer != null) {
                mBTempContainer.setNotchPadding(this.f22631H, this.f22627D, this.f22629F, this.f22628E, this.f22630G);
            }
        } catch (Exception e2) {
            C7712aa.m26198d("MBRewardVideoActivity", e2.getMessage());
            m27519a("more offer to one offer exception");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27519a(String str) {
        C7712aa.m26198d("MBRewardVideoActivity", str);
        InterfaceC8265h interfaceC8265h = this.f22647m;
        if (interfaceC8265h != null) {
            interfaceC8265h.mo27490a(str);
            C7697m.m26065a().m26090a("2000129", this.f22632I, new HashMap());
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m27524b() {
        List<CampaignEx> list;
        RewardPlus rewardPlus;
        List<CampaignEx> list2;
        try {
            C7697m.m26065a().m26080a(this.f22652r);
        } catch (Exception unused) {
        }
        int findID = findID("mbridge_temp_container");
        if (findID < 0) {
            m27519a("no id mbridge_bt_container in mbridge_more_offer_activity layout");
        }
        MBTempContainer mBTempContainer = (MBTempContainer) findViewById(findID);
        this.f22655u = mBTempContainer;
        if (mBTempContainer == null) {
            m27519a("env error");
        }
        List<CampaignEx> list3 = this.f22654t;
        if (list3 != null && list3.size() > 0 && this.f22654t.get(0).isDynamicView()) {
            new C8286b().m28226c(this.f22655u, 500L);
        } else {
            this.f22655u.setVisibility(0);
        }
        C8099a.f22485b = this.f22652r.getCurrentLRid();
        changeHalfScreenPadding(-1);
        this.f22655u.setActivity(this);
        this.f22655u.setBidCampaign(this.f22641g);
        this.f22655u.setBigOffer(this.f22645k);
        this.f22655u.setUnitId(this.f22635a);
        this.f22655u.setCampaign(this.f22652r);
        if (this.f22652r.getDynamicTempCode() == 5 && (list2 = this.f22654t) != null && list2.size() > 1) {
            View findViewById = findViewById(findID("mbridge_reward_root_container"));
            if (findViewById != null) {
                findViewById.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            }
            this.f22655u.removeAllViews();
            this.f22655u.setCampOrderViewData(this.f22654t, this.f22626C);
            this.f22655u.setCamPlayOrderCallback(this.f22633J, this.f22625B);
        }
        this.f22655u.setCampaignDownLoadTask(this.f22651q);
        this.f22655u.setIV(this.f22640f);
        CampaignEx campaignEx = this.f22652r;
        if (campaignEx != null && campaignEx.getAdSpaceT() == 2) {
            this.f22655u.setIVRewardEnable(0, 0, 0);
        } else {
            this.f22655u.setIVRewardEnable(this.f22642h, this.f22643i, this.f22644j);
        }
        this.f22655u.setMute(this.f22639e);
        CampaignEx campaignEx2 = this.f22652r;
        if (((campaignEx2 != null && (rewardPlus = campaignEx2.getRewardPlus()) != null) || ((list = this.f22654t) != null && list.size() > 0 && this.f22654t.get(0) != null && (rewardPlus = this.f22654t.get(0).getRewardPlus()) != null)) && !TextUtils.isEmpty(rewardPlus.getName()) && rewardPlus.getAmount() > 0) {
            C8515c c8515c = new C8515c(rewardPlus.getName(), rewardPlus.getAmount());
            if (c8515c.m28730b() < 0) {
                c8515c.m28728a(1);
            }
            this.f22638d = c8515c;
        }
        this.f22655u.setReward(this.f22638d);
        this.f22655u.setRewardUnitSetting(this.f22648n);
        this.f22655u.setPlacementId(this.f22636b);
        this.f22655u.setUserId(this.f22637c);
        this.f22655u.setShowRewardListener(this.f22647m);
        this.f22655u.setDeveloperExtraData(this.f22660z);
        this.f22655u.init(this);
        this.f22655u.onCreate();
        try {
            C8100a.m27502a(this.f22652r, C7535b.m25216d().m25238g(), "showBTOld", this.f22635a, this.f22641g, "", "", 0L);
        } catch (Exception unused2) {
        }
    }

    /* renamed from: c */
    private void m27528c() {
        RewardPlus rewardPlus;
        int findID = findID("mbridge_bt_container");
        if (findID < 0) {
            m27519a("no mbridge_webview_framelayout in mbridge_more_offer_activity layout");
        }
        MBridgeBTContainer mBridgeBTContainer = (MBridgeBTContainer) findViewById(findID);
        this.f22656v = mBridgeBTContainer;
        if (mBridgeBTContainer == null) {
            m27519a("env error");
        }
        this.f22656v.setVisibility(0);
        InterfaceC8256a m27530d = m27530d();
        this.f22658x = m27530d;
        this.f22656v.setBTContainerCallback(m27530d);
        this.f22656v.setShowRewardVideoListener(this.f22647m);
        this.f22656v.setChoiceOneCallback(this.f22634K);
        this.f22656v.setCampaigns(this.f22654t);
        this.f22656v.setCampaignDownLoadTasks(this.f22653s);
        this.f22656v.setRewardUnitSetting(this.f22648n);
        this.f22656v.setUnitId(this.f22635a);
        this.f22656v.setPlacementId(this.f22636b);
        this.f22656v.setUserId(this.f22637c);
        this.f22656v.setActivity(this);
        CampaignEx campaignEx = this.f22652r;
        if (((campaignEx != null && (rewardPlus = campaignEx.getRewardPlus()) != null) || (this.f22654t.get(0) != null && (rewardPlus = this.f22654t.get(0).getRewardPlus()) != null)) && !TextUtils.isEmpty(rewardPlus.getName()) && rewardPlus.getAmount() > 0) {
            C8515c c8515c = new C8515c(rewardPlus.getName(), rewardPlus.getAmount());
            if (c8515c.m28730b() < 0) {
                c8515c.m28728a(1);
            }
            this.f22638d = c8515c;
        }
        this.f22656v.setReward(this.f22638d);
        this.f22656v.setIVRewardEnable(this.f22642h, this.f22643i, this.f22644j);
        this.f22656v.setIV(this.f22640f);
        this.f22656v.setMute(this.f22639e);
        this.f22656v.setJSFactory((C8506b) this.jsFactory);
        this.f22656v.setDeveloperExtraData(this.f22660z);
        this.f22656v.init(this);
        this.f22656v.onCreate();
        List<C8522a> list = this.f22653s;
        if (list == null || list.size() <= 0) {
            return;
        }
        try {
            C8100a.m27502a(this.f22653s.get(0).m28906k(), C7535b.m25216d().m25238g(), "showMoreOffer", this.f22635a, this.f22641g, "", "", 0L);
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    private InterfaceC8256a m27530d() {
        if (this.f22658x == null) {
            this.f22658x = new InterfaceC8256a() { // from class: com.mbridge.msdk.reward.player.MBRewardVideoActivity.3
                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8256a
                /* renamed from: a */
                public final void mo27545a() {
                    if (MBRewardVideoActivity.this.f22647m != null) {
                        MBRewardVideoActivity.this.f22647m.mo27488a();
                    }
                }

                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8256a
                /* renamed from: a */
                public final void mo27550a(boolean z, C8515c c8515c) {
                    if (MBRewardVideoActivity.this.f22647m != null) {
                        MBRewardVideoActivity.this.f22647m.mo27493a(z, c8515c);
                    }
                }

                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8256a
                /* renamed from: a */
                public final void mo27549a(boolean z, int i2) {
                    if (MBRewardVideoActivity.this.f22647m != null) {
                        MBRewardVideoActivity.this.f22647m.mo27492a(z, i2);
                    }
                }

                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8256a
                /* renamed from: a */
                public final void mo27547a(String str) {
                    if (MBRewardVideoActivity.this.f22647m != null) {
                        MBRewardVideoActivity.this.f22647m.mo27490a(str);
                    }
                }

                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8256a
                /* renamed from: a */
                public final void mo27551a(boolean z, String str, String str2) {
                    if (MBRewardVideoActivity.this.f22647m != null) {
                        MBRewardVideoActivity.this.f22647m.mo27494a(z, str, str2);
                    }
                }

                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8256a
                /* renamed from: a */
                public final void mo27548a(String str, String str2) {
                    if (MBRewardVideoActivity.this.f22647m != null) {
                        MBRewardVideoActivity.this.f22647m.mo27491a(str, str2);
                    }
                }

                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8256a
                /* renamed from: b */
                public final void mo27552b(String str, String str2) {
                    if (MBRewardVideoActivity.this.f22647m != null) {
                        MBRewardVideoActivity.this.f22647m.mo27495b(str, str2);
                    }
                }

                @Override // com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8256a
                /* renamed from: a */
                public final void mo27546a(int i2, String str, String str2) {
                    if (MBRewardVideoActivity.this.f22647m != null) {
                        MBRewardVideoActivity.this.f22647m.mo27489a(i2, str, str2);
                    }
                }
            };
        }
        return this.f22658x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m27511a(int i2, int i3) {
        List<CampaignEx> list = this.f22654t;
        if (list == null || list.size() == 0) {
            return i2;
        }
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < this.f22654t.size(); i6++) {
            if (this.f22654t.get(0) != null) {
                if (i6 == 0) {
                    i5 = this.f22654t.get(0).getVideoCompleteTime();
                }
                i4 += this.f22654t.get(i6).getVideoLength();
            }
        }
        if (i3 == 1) {
            if (i2 == 0) {
                if (i4 >= 45) {
                    return 45;
                }
            } else if (i4 > i2) {
                if (i2 > 45) {
                    return 45;
                }
                return i2;
            }
            return i4;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < i3 - 1; i8++) {
            if (this.f22654t.get(i8) != null) {
                i7 += this.f22654t.get(i8).getVideoLength();
            }
        }
        if (i5 > i7) {
            return i5 - i7;
        }
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, com.mbridge.msdk.activity.MBBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (C7532b.f20158c) {
            return;
        }
        C7535b.m25216d().m25221a((Context) this);
        try {
            C7630b.m25751a().execute(new RunnableC8109b(this.f22635a, this.f22653s));
        } catch (Throwable th) {
            C7712aa.m26198d("MBRewardVideoActivity", th.getMessage());
        }
        MBTempContainer mBTempContainer = this.f22655u;
        if (mBTempContainer != null) {
            mBTempContainer.onResume();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f22656v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onResume();
        }
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        MBTempContainer mBTempContainer = this.f22655u;
        if (mBTempContainer != null) {
            mBTempContainer.onPause();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f22656v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onPause();
        }
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f22655u != null) {
            changeHalfScreenPadding(configuration.orientation);
            this.f22655u.onConfigurationChanged(configuration);
        }
        MBridgeBTContainer mBridgeBTContainer = this.f22656v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onConfigurationChanged(configuration);
        }
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        MBTempContainer mBTempContainer = this.f22655u;
        if (mBTempContainer != null) {
            mBTempContainer.onBackPressed();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f22656v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        MBridgeConstans.isRewardActivityShowing = false;
        super.onStop();
        MBTempContainer mBTempContainer = this.f22655u;
        if (mBTempContainer != null) {
            mBTempContainer.onStop();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f22656v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onStop();
        }
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, com.mbridge.msdk.activity.MBBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        HashMap hashMap = new HashMap();
        if (TextUtils.isEmpty(this.f22632I)) {
            hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22635a);
        }
        C7697m.m26065a().m26090a("2000151", this.f22632I, new HashMap());
        C8392b.m28490a(this.f22635a);
        m27532e();
        MBTempContainer mBTempContainer = this.f22655u;
        if (mBTempContainer != null) {
            mBTempContainer.onDestroy();
            this.f22655u = null;
        }
        MBridgeBTContainer mBridgeBTContainer = this.f22656v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onDestroy();
            this.f22656v = null;
        }
        this.f22633J = null;
        this.f22634K = null;
        C7532b.m25161a().m25180c(this.f22635a + "_1");
        C7532b.m25161a().m25180c(this.f22635a + "_2");
        C7630b.m25751a().execute(new RunnableC8108a(this.f22653s, this.f22635a, this.f22659y));
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        MBTempContainer mBTempContainer = this.f22655u;
        if (mBTempContainer != null) {
            mBTempContainer.onRestart();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f22656v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onRestart();
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        if (C7532b.f20158c) {
            return;
        }
        new InterfaceC7530a() { // from class: com.mbridge.msdk.reward.player.MBRewardVideoActivity.4
            @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
            /* renamed from: a */
            public final void mo24072a() {
                MBRewardVideoActivity.this.onPause();
            }

            @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
            /* renamed from: b */
            public final void mo24074b() {
                MBRewardVideoActivity.this.onResume();
            }

            @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
            /* renamed from: a */
            public final void mo24073a(String str) {
                MBRewardVideoActivity.this.onResume();
            }
        };
        MBTempContainer mBTempContainer = this.f22655u;
        if (mBTempContainer != null) {
            mBTempContainer.onStart();
            this.f22652r.setCampaignUnitId(this.f22635a);
            C7532b.m25161a().m25173a(this.f22635a + "_1", this.f22652r);
        }
        MBridgeBTContainer mBridgeBTContainer = this.f22656v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onStart();
            List<CampaignEx> list = this.f22654t;
            if (list != null && list.size() > 0) {
                CampaignEx campaignEx = this.f22654t.get(0);
                campaignEx.setCampaignUnitId(this.f22635a);
                C7532b.m25161a().m25173a(this.f22635a + "_1", campaignEx);
            }
        }
        if (this.f22624A) {
            return;
        }
        C7532b.m25161a().m25178b(this.f22635a + "_1", 1);
        C7532b.m25161a().m25180c(this.f22635a + "_2");
        this.f22624A = true;
    }

    /* renamed from: com.mbridge.msdk.reward.player.MBRewardVideoActivity$a */
    private static final class RunnableC8108a implements Runnable {

        /* renamed from: a */
        private final List<C8522a> f22665a;

        /* renamed from: b */
        private final String f22666b;

        /* renamed from: c */
        private final String f22667c;

        public RunnableC8108a(List<C8522a> list, String str, String str2) {
            this.f22665a = list;
            this.f22666b = str;
            this.f22667c = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                List<C8522a> list = this.f22665a;
                if (list == null || list.size() <= 0) {
                    return;
                }
                for (C8522a c8522a : this.f22665a) {
                    if (c8522a != null && c8522a.m28906k() != null) {
                        CampaignEx m28906k = c8522a.m28906k();
                        try {
                            AppletModelManager.getInstance().remove(m28906k);
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                C7712aa.m26196b("MBRewardVideoActivity", "AppletModelManager remove error", e2);
                            }
                        }
                        String str = m28906k.getRequestId() + m28906k.getId() + m28906k.getVideoUrlEncode();
                        C8535n m28929c = C8524c.getInstance().m28929c(this.f22666b);
                        if (m28929c != null) {
                            try {
                                m28929c.m29015b(str);
                            } catch (Exception unused) {
                            }
                        }
                        if (m28906k != null && m28906k.getRewardTemplateMode() != null) {
                            if (!TextUtils.isEmpty(m28906k.getRewardTemplateMode().m25412e())) {
                                C8511a.m28686b(this.f22666b + "_" + m28906k.getId() + "_" + this.f22667c + "_" + m28906k.getRewardTemplateMode().m25412e());
                                C8511a.m28684b(m28906k.getAdType(), m28906k);
                            }
                            if (!TextUtils.isEmpty(m28906k.getCMPTEntryUrl())) {
                                C8511a.m28686b(this.f22666b + "_" + this.f22667c + "_" + m28906k.getCMPTEntryUrl());
                            }
                            C8512a.m28696a().m28703a(m28906k);
                        }
                    }
                }
            } catch (Exception e3) {
                C7712aa.m26192a("MBRewardVideoActivity", e3.getMessage());
            }
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        C7535b.m25216d().m25219a(0);
        MBTempContainer mBTempContainer = this.f22655u;
        if (mBTempContainer != null) {
            mBTempContainer.onDestroy();
            this.f22655u = null;
        }
        MBridgeBTContainer mBridgeBTContainer = this.f22656v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onDestroy();
            this.f22656v = null;
        }
        C7532b.m25161a().m25180c(this.f22635a);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean(SAVE_STATE_KEY_REPORT, this.f22650p);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.mbridge.msdk.activity.MBBaseActivity
    public void setTopControllerPadding(int i2, int i3, int i4, int i5, int i6) {
        this.f22627D = i3;
        this.f22629F = i4;
        this.f22628E = i5;
        this.f22630G = i6;
        this.f22631H = i2;
        MBTempContainer mBTempContainer = this.f22655u;
        if (mBTempContainer != null) {
            mBTempContainer.setNotchPadding(i2, i3, i4, i5, i6);
        }
        MBridgeBTContainer mBridgeBTContainer = this.f22656v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.setNotchPadding(i2, i3, i4, i5, i6);
        }
        C8267a.f23362e = i2;
        C8267a.f23358a = i3;
        C8267a.f23359b = i4;
        C8267a.f23360c = i5;
        C8267a.f23361d = i6;
    }

    public int findID(String str) {
        return C7745t.m26412a(getApplicationContext(), str, "id");
    }

    public int findLayout(String str) {
        return C7745t.m26412a(getApplicationContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public void changeHalfScreenPadding(int i2) {
        try {
            CampaignEx campaignEx = this.f22652r;
            if (campaignEx == null || campaignEx.getAdSpaceT() != 2) {
                return;
            }
            getWindow().getDecorView().setBackground(new ColorDrawable(0));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f22655u.getLayoutParams();
            int m26267b = C7717af.m26267b(this, 58.0f);
            int m26267b2 = C7717af.m26267b(this, 104.0f);
            if (this.f22652r.getRewardTemplateMode().m25410c() == 0) {
                if (i2 == 2) {
                    layoutParams.setMargins(m26267b2, m26267b, m26267b2, m26267b);
                } else {
                    layoutParams.setMargins(m26267b, m26267b2, m26267b, m26267b2);
                }
            } else if (this.f22652r.getRewardTemplateMode().m25410c() == 2) {
                layoutParams.setMargins(m26267b2, m26267b, m26267b2, m26267b);
            } else {
                layoutParams.setMargins(m26267b, m26267b2, m26267b, m26267b2);
            }
            this.f22655u.setLayoutParams(layoutParams);
        } catch (Throwable th) {
            C7712aa.m26198d("MBRewardVideoActivity", th.getMessage());
        }
    }

    /* renamed from: e */
    private void m27532e() {
        try {
            List<CampaignEx> list = this.f22654t;
            if (list != null && list.size() > 0) {
                Iterator<CampaignEx> it = this.f22654t.iterator();
                while (it.hasNext()) {
                    m27525b(it.next());
                }
            }
            CampaignEx campaignEx = this.f22652r;
            if (campaignEx != null) {
                m27525b(campaignEx);
            }
        } catch (Throwable th) {
            C7712aa.m26198d("MBRewardVideoActivity", th.getMessage());
        }
    }

    /* renamed from: b */
    private void m27525b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
                C7617b.m25692a(C7535b.m25216d().m25238g()).m25708c(campaignEx.getImageUrl());
            }
            if (TextUtils.isEmpty(campaignEx.getIconUrl())) {
                return;
            }
            C7617b.m25692a(C7535b.m25216d().m25238g()).m25708c(campaignEx.getIconUrl());
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i2) {
        super.setTheme(C7745t.m26412a(this, "mbridge_transparent_theme", TtmlNode.TAG_STYLE));
    }

    /* renamed from: com.mbridge.msdk.reward.player.MBRewardVideoActivity$b */
    private static final class RunnableC8109b implements Runnable {

        /* renamed from: a */
        private final List<C8522a> f22668a;

        /* renamed from: b */
        private final String f22669b;

        public RunnableC8109b(String str, List<C8522a> list) {
            this.f22668a = list;
            this.f22669b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                List<C8522a> list = this.f22668a;
                if (list == null || list.size() <= 0) {
                    return;
                }
                for (C8522a c8522a : this.f22668a) {
                    if (c8522a != null && c8522a.m28906k() != null) {
                        C8512a.m28696a().m28704a(c8522a.m28906k(), this.f22669b);
                    }
                }
            } catch (Throwable th) {
                C7712aa.m26198d("MBRewardVideoActivity", th.getMessage());
            }
        }
    }
}
