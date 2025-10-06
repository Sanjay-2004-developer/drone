package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import androidx.work.WorkRequest;
import com.bykv.p106vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p106vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.adexpress.p165c.C2171f;
import com.bytedance.sdk.component.p159a.AbstractC2112e;
import com.bytedance.sdk.component.p159a.C2113f;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.C2753a;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.C2854aa;
import com.bytedance.sdk.openadsdk.core.C2855b;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C2989s;
import com.bytedance.sdk.openadsdk.core.C3046x;
import com.bytedance.sdk.openadsdk.core.InterfaceC3005t;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.p240b.InterfaceC2859d;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.core.widget.ShadowImageView;
import com.bytedance.sdk.openadsdk.core.widget.ShadowTextView;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3039c;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e;
import com.bytedance.sdk.openadsdk.dislike.C3056b;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2732j;
import com.bytedance.sdk.openadsdk.p221b.C2737o;
import com.bytedance.sdk.openadsdk.p221b.InterfaceC2731i;
import com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2708e;
import com.bytedance.sdk.openadsdk.p257d.C3050b;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3085d;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3088g;
import com.bytedance.sdk.openadsdk.p270l.AbstractC3106a;
import com.bytedance.sdk.openadsdk.p270l.C3112g;
import com.bytedance.sdk.openadsdk.p270l.C3113h;
import com.bytedance.sdk.openadsdk.p270l.EnumC3109d;
import com.bytedance.sdk.openadsdk.p270l.InterfaceC3108c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3177l;
import com.bytedance.sdk.openadsdk.utils.C3180o;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.com.bytedance.overseas.sdk.p280a.C3195d;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import com.google.android.material.badge.BadgeDrawable;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class TTPlayableLandingPageActivity extends TTBaseActivity implements HandlerC2540x.a, InterfaceC2859d, InterfaceC3088g {

    /* renamed from: O */
    private static final C3112g.a f9010O = new C3112g.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.1
        @Override // com.bytedance.sdk.openadsdk.p270l.C3112g.a
        /* renamed from: a */
        public void mo13879a(String str, String str2) {
            C2528l.m13477b(str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.p270l.C3112g.a
        /* renamed from: a */
        public void mo13880a(String str, String str2, Throwable th) {
            C2528l.m13483c(str, str2, th);
        }
    };

    /* renamed from: A */
    private boolean f9011A;

    /* renamed from: B */
    private InterfaceC3194c f9012B;

    /* renamed from: D */
    private String f9014D;

    /* renamed from: H */
    private int f9018H;

    /* renamed from: I */
    private int f9019I;

    /* renamed from: J */
    private C3113h f9020J;

    /* renamed from: K */
    private ILoader f9021K;

    /* renamed from: M */
    private InterfaceC2708e f9023M;

    /* renamed from: N */
    private C2732j f9024N;

    /* renamed from: a */
    InterfaceC3005t f9025a;

    /* renamed from: b */
    TTAdDislikeToast f9026b;

    /* renamed from: e */
    private SSWebView f9029e;

    /* renamed from: f */
    private SSWebView f9030f;

    /* renamed from: i */
    private RelativeLayout f9033i;

    /* renamed from: j */
    private ShadowTextView f9034j;

    /* renamed from: k */
    private ShadowImageView f9035k;

    /* renamed from: l */
    private Context f9036l;

    /* renamed from: m */
    private int f9037m;

    /* renamed from: n */
    private PAGProgressBar f9038n;

    /* renamed from: o */
    private PlayableLoadingView f9039o;

    /* renamed from: p */
    private String f9040p;

    /* renamed from: q */
    private String f9041q;

    /* renamed from: r */
    private C3046x f9042r;

    /* renamed from: s */
    private C3046x f9043s;

    /* renamed from: t */
    private int f9044t;

    /* renamed from: u */
    private String f9045u;

    /* renamed from: v */
    private String f9046v;

    /* renamed from: x */
    private AbstractC2944q f9048x;

    /* renamed from: z */
    private boolean f9050z;

    /* renamed from: g */
    private boolean f9031g = true;

    /* renamed from: h */
    private boolean f9032h = true;

    /* renamed from: c */
    final AtomicBoolean f9027c = new AtomicBoolean(false);

    /* renamed from: w */
    private final String f9047w = "embeded_ad";

    /* renamed from: y */
    private final HandlerC2540x f9049y = new HandlerC2540x(Looper.getMainLooper(), this);

    /* renamed from: C */
    private final AtomicBoolean f9013C = new AtomicBoolean(false);

    /* renamed from: E */
    private final AtomicInteger f9015E = new AtomicInteger(0);

    /* renamed from: F */
    private final AtomicInteger f9016F = new AtomicInteger(0);

    /* renamed from: G */
    private final AtomicInteger f9017G = new AtomicInteger(0);

    /* renamed from: L */
    private boolean f9022L = false;

    /* renamed from: d */
    protected InterfaceC3085d f9028d = new InterfaceC3085d() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.8
        @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3085d
        /* renamed from: a */
        public void mo13883a() {
            if (!TTPlayableLandingPageActivity.this.isFinishing() && C2947t.m16465g(TTPlayableLandingPageActivity.this.f9048x) && C2947t.m16467i(TTPlayableLandingPageActivity.this.f9048x)) {
                TTPlayableLandingPageActivity.this.f9049y.removeMessages(2);
                TTPlayableLandingPageActivity.this.f9049y.sendMessage(TTPlayableLandingPageActivity.this.m13837b(1));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3085d
        /* renamed from: b */
        public void mo13885b() {
            if (C2947t.m16465g(TTPlayableLandingPageActivity.this.f9048x) && C2947t.m16466h(TTPlayableLandingPageActivity.this.f9048x)) {
                TTPlayableLandingPageActivity.this.f9049y.sendMessageDelayed(TTPlayableLandingPageActivity.this.m13837b(0), 1000L);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3085d
        /* renamed from: a */
        public void mo13884a(int i2) {
            if (!C2947t.m16465g(TTPlayableLandingPageActivity.this.f9048x) || TTPlayableLandingPageActivity.this.f9039o == null) {
                return;
            }
            TTPlayableLandingPageActivity.this.f9039o.setProgress(i2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Message m13837b(int i2) {
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.arg1 = i2;
        return obtain;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!C2926l.m15963e()) {
            finish();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            requestWindowFeature(1);
            getWindow().addFlags(1024);
            getWindow().addFlags(16777216);
            C2985o.m16724a(this);
        } catch (Throwable unused) {
        }
        m13832a(bundle);
        AbstractC2944q abstractC2944q = this.f9048x;
        if (abstractC2944q == null) {
            return;
        }
        int m16468j = C2947t.m16468j(abstractC2944q);
        if (m16468j == 0) {
            setRequestedOrientation(14);
        } else if (m16468j == 1) {
            setRequestedOrientation(1);
        } else if (m16468j == 2) {
            setRequestedOrientation(0);
        }
        this.f9036l = this;
        try {
            setContentView(m13842d());
            m13855i();
            m13849f();
            m13873a();
            m13863m();
            m13851g();
            if (!TextUtils.isEmpty(this.f9014D)) {
                this.f9021K = C3050b.m17628a().m17637b();
                int m17633a = C3050b.m17628a().m17633a(this.f9021K, this.f9014D);
                this.f9018H = m17633a;
                this.f9019I = m17633a > 0 ? 2 : 0;
            }
            m13853h();
            InterfaceC2708e interfaceC2708e = this.f9023M;
            if (interfaceC2708e != null) {
                interfaceC2708e.mo14260g();
            }
            C2703c.a.m14252a(SystemClock.elapsedRealtime() - elapsedRealtime, this.f9048x, "embeded_ad", this.f9021K, this.f9014D);
        } catch (Throwable unused2) {
            finish();
        }
    }

    /* renamed from: d */
    private View m13842d() {
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(this);
        pAGFrameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f9029e = new SSWebView(this);
        this.f9029e.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f9029e.setVisibility(4);
        this.f9038n = new PAGProgressBar(this, null, R.style.Widget.ProgressBar.Horizontal);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C3165ad.m18372b(this, 3.0f));
        layoutParams.gravity = 49;
        this.f9038n.setLayoutParams(layoutParams);
        this.f9038n.setProgress(1);
        this.f9038n.setProgressDrawable(C2535s.m13528c(this, "tt_browser_progress_style"));
        this.f9030f = new SSWebView(this);
        this.f9030f.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f9039o = new PlayableLoadingView(this);
        this.f9039o.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f9039o.setClickable(true);
        this.f9039o.setFocusable(true);
        this.f9035k = new ShadowImageView(this);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C3165ad.m18372b(this, 28.0f), C3165ad.m18372b(this, 28.0f));
        layoutParams2.leftMargin = C3165ad.m18372b(this, 12.0f);
        layoutParams2.topMargin = C3165ad.m18372b(this, 20.0f);
        this.f9035k.setLayoutParams(layoutParams2);
        this.f9035k.setScaleType(ImageView.ScaleType.CENTER);
        this.f9035k.setImageResource(C2535s.m13529d(this, "tt_unmute_wrapper"));
        this.f9034j = new ShadowTextView(this);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, C3165ad.m18372b(this, 28.0f));
        layoutParams3.gravity = BadgeDrawable.TOP_END;
        layoutParams3.leftMargin = C3165ad.m18372b(this, 16.0f);
        layoutParams3.rightMargin = C3165ad.m18372b(this, 80.0f);
        layoutParams3.topMargin = C3165ad.m18372b(this, 20.0f);
        this.f9034j.setLayoutParams(layoutParams3);
        this.f9034j.setGravity(17);
        this.f9034j.setText(C2535s.m13523a(this, "tt_reward_feedback"));
        this.f9034j.setTextColor(Color.parseColor("#ffffff"));
        this.f9034j.setTextSize(14.0f);
        this.f9033i = new PAGRelativeLayout(this);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(C3165ad.m18372b(this, 28.0f), C3165ad.m18372b(this, 28.0f));
        layoutParams4.gravity = BadgeDrawable.TOP_END;
        layoutParams4.topMargin = C3165ad.m18372b(this, 20.0f);
        layoutParams4.rightMargin = C3165ad.m18372b(this, 24.0f);
        this.f9033i.setLayoutParams(layoutParams4);
        this.f9033i.setBackground(C2535s.m13528c(this, "tt_mute_btn_bg"));
        this.f9033i.setGravity(17);
        this.f9033i.setVisibility(8);
        PAGImageView pAGImageView = new PAGImageView(this);
        pAGImageView.setLayoutParams(new RelativeLayout.LayoutParams(C3165ad.m18372b(this, 12.0f), C3165ad.m18372b(this, 12.0f)));
        pAGImageView.setImageDrawable(C2535s.m13528c(this, "tt_video_close_drawable"));
        pAGImageView.setVisibility(0);
        this.f9033i.addView(pAGImageView);
        pAGFrameLayout.addView(this.f9029e);
        pAGFrameLayout.addView(this.f9038n);
        pAGFrameLayout.addView(this.f9030f);
        pAGFrameLayout.addView(this.f9039o);
        pAGFrameLayout.addView(this.f9035k);
        pAGFrameLayout.addView(this.f9034j);
        pAGFrameLayout.addView(this.f9033i);
        return pAGFrameLayout;
    }

    /* renamed from: e */
    private void m13846e() {
        if (this.f9020J != null) {
            return;
        }
        if (C2922h.m15900b().m15941q()) {
            C3112g.m17885a(f9010O);
        }
        AbstractC3106a abstractC3106a = new AbstractC3106a() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.9
            @Override // com.bytedance.sdk.openadsdk.p270l.AbstractC3106a
            /* renamed from: a */
            public EnumC3109d mo13886a() {
                String m14505f = C2753a.m14505f();
                m14505f.hashCode();
                switch (m14505f) {
                    case "2g":
                        return EnumC3109d.TYPE_2G;
                    case "3g":
                        return EnumC3109d.TYPE_3G;
                    case "4g":
                        return EnumC3109d.TYPE_4G;
                    case "5g":
                        return EnumC3109d.TYPE_5G;
                    case "wifi":
                        return EnumC3109d.TYPE_WIFI;
                    default:
                        return EnumC3109d.TYPE_UNKNOWN;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.p270l.AbstractC3106a
            /* renamed from: a */
            public void mo13887a(JSONObject jSONObject) {
                C2703c.m14240b(TTPlayableLandingPageActivity.this.f9048x, "embeded_ad", "playable_track", jSONObject);
            }
        };
        InterfaceC3108c interfaceC3108c = new InterfaceC3108c() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.10
            @Override // com.bytedance.sdk.openadsdk.p270l.InterfaceC3108c
            /* renamed from: a */
            public void mo13881a(String str, JSONObject jSONObject) {
                TTPlayableLandingPageActivity.this.f9042r.mo17576a(str, jSONObject);
            }
        };
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BidResponsedEx.KEY_CID, this.f9040p);
            jSONObject.put("log_extra", this.f9041q);
            this.f9020J = C3113h.m17893a(getApplicationContext(), this.f9029e.getWebView(), interfaceC3108c, abstractC3106a).m17961f(this.f9045u).m17958e(C2753a.m14499a(C2985o.m16723a())).m17932a(C2753a.m14498a()).m17959e(jSONObject).m17941b(C2753a.m14504e()).m17933a("sdkEdition", C2753a.m14502c()).m17954d(C2753a.m14503d()).m17949c(false).m17934a(this.f9022L).m17942b(true);
        } catch (Throwable unused) {
        }
        if (this.f9020J == null) {
            C2528l.m13490e("Pangle", "new PlayablePlugin Object failed, mPlayablePlugin is null");
            return;
        }
        if (!TextUtils.isEmpty(C2947t.m16462d(this.f9048x))) {
            this.f9020J.m17948c(C2947t.m16462d(this.f9048x));
        }
        Set<String> m17976k = this.f9020J.m17976k();
        final WeakReference weakReference = new WeakReference(this.f9020J);
        for (String str : m17976k) {
            if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str)) {
                this.f9042r.m17552a().m11174a(str, new AbstractC2112e<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.11
                    @Override // com.bytedance.sdk.component.p159a.AbstractC2112e
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public JSONObject mo11106a(JSONObject jSONObject2, C2113f c2113f) {
                        try {
                            C3113h c3113h = (C3113h) weakReference.get();
                            if (c3113h == null) {
                                return null;
                            }
                            return c3113h.m17956d(mo11092a(), jSONObject2);
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }
                });
            }
        }
    }

    /* renamed from: f */
    private void m13849f() {
        if (this.f9048x.mo16238M() == 4) {
            this.f9012B = C3195d.m18516a(this.f9036l, this.f9048x, "interaction");
        }
    }

    /* renamed from: g */
    private void m13851g() {
        int i2 = C2985o.m16727d().mo16927z(String.valueOf(this.f9048x.mo16300aZ())).f11870p;
        if (i2 >= 0) {
            this.f9049y.sendEmptyMessageDelayed(1, i2 * 1000);
        } else {
            C3165ad.m18358a((View) this.f9033i, 0);
        }
    }

    /* renamed from: a */
    private void m13832a(Bundle bundle) {
        Intent intent = getIntent();
        if (intent != null) {
            this.f9037m = intent.getIntExtra("sdk_version", 1);
            this.f9040p = intent.getStringExtra("adid");
            this.f9041q = intent.getStringExtra("log_extra");
            this.f9044t = intent.getIntExtra("source", -1);
            this.f9050z = intent.getBooleanExtra("ad_pending_download", false);
            this.f9045u = intent.getStringExtra("url");
            this.f9014D = intent.getStringExtra("gecko_id");
            this.f9046v = intent.getStringExtra("web_title");
            if (C3136b.m18071c()) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.f9048x = C2855b.m15447a(new JSONObject(stringExtra));
                    } catch (Exception e2) {
                        C2528l.m13483c("TTPWPActivity", "TTPlayableLandingPageActivity - onCreate MultiGlobalInfo : ", e2);
                    }
                }
            } else {
                this.f9048x = C2989s.m16792a().m16798b();
                C2989s.m16792a().m16802f();
            }
        }
        if (bundle != null) {
            try {
                this.f9037m = bundle.getInt("sdk_version", 1);
                this.f9040p = bundle.getString("adid");
                this.f9041q = bundle.getString("log_extra");
                this.f9044t = bundle.getInt("source", -1);
                this.f9050z = bundle.getBoolean("ad_pending_download", false);
                this.f9045u = bundle.getString("url");
                this.f9046v = bundle.getString("web_title");
                String string = bundle.getString("material_meta", null);
                if (!TextUtils.isEmpty(string)) {
                    this.f9048x = C2855b.m15447a(new JSONObject(string));
                }
            } catch (Throwable unused) {
            }
        }
        if (this.f9048x == null) {
            C2528l.m13490e("TTPWPActivity", "material is null, no data to display");
            finish();
        } else {
            try {
                this.f9022L = C2985o.m16727d().mo16908p(this.f9048x.mo16222D().getCodeId());
            } catch (Throwable th) {
                C2528l.m13490e("TTPWPActivity", th.getMessage());
            }
        }
    }

    /* renamed from: h */
    private void m13853h() {
        SSWebView sSWebView = this.f9029e;
        if (sSWebView == null) {
            return;
        }
        sSWebView.setLandingPage(true);
        this.f9029e.setTag("landingpage");
        this.f9029e.setMaterialMeta(this.f9048x.mo16284aJ());
        C2732j m14396a = new C2732j(this.f9048x, this.f9029e.getWebView(), new InterfaceC2731i() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.12
            @Override // com.bytedance.sdk.openadsdk.p221b.InterfaceC2731i
            /* renamed from: a */
            public void mo13828a(int i2) {
                C2703c.a.m14250a(TTPlayableLandingPageActivity.this.f9018H, TTPlayableLandingPageActivity.this.f9017G.get(), TTPlayableLandingPageActivity.this.f9016F.get(), TTPlayableLandingPageActivity.this.f9015E.get() - TTPlayableLandingPageActivity.this.f9016F.get(), TTPlayableLandingPageActivity.this.f9048x, "embeded_ad", i2);
            }
        }, this.f9019I).m14396a(true);
        this.f9024N = m14396a;
        m14396a.m14407a("embeded_ad");
        this.f9024N.m14406a(this.f9023M);
        this.f9029e.setWebViewClient(new C3041e(this.f9036l, this.f9042r, this.f9040p, this.f9024N, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.13
            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                if (TTPlayableLandingPageActivity.this.f9020J != null) {
                    TTPlayableLandingPageActivity.this.f9020J.m17965g(str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (TTPlayableLandingPageActivity.this.isFinishing()) {
                    return;
                }
                if (TTPlayableLandingPageActivity.this.f9020J != null) {
                    TTPlayableLandingPageActivity.this.f9020J.m17967h(str);
                }
                try {
                    TTPlayableLandingPageActivity.this.f9028d.mo13885b();
                } catch (Throwable unused) {
                }
                try {
                    if (TTPlayableLandingPageActivity.this.f9038n != null) {
                        TTPlayableLandingPageActivity.this.f9038n.setVisibility(8);
                    }
                    if (TTPlayableLandingPageActivity.this.f9031g) {
                        TTPlayableLandingPageActivity.this.m13857j();
                        TTPlayableLandingPageActivity.this.m13835a("py_loading_success");
                        if (this.f12354c != null) {
                            this.f12354c.m17581b(true);
                        }
                    }
                } catch (Throwable unused2) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (TTPlayableLandingPageActivity.this.f9045u != null && webResourceRequest != null && webResourceRequest.getUrl() != null && TTPlayableLandingPageActivity.this.f9045u.equals(webResourceRequest.getUrl().toString())) {
                    TTPlayableLandingPageActivity.this.f9031g = false;
                }
                if (TTPlayableLandingPageActivity.this.f9020J != null && webResourceRequest != null) {
                    try {
                        TTPlayableLandingPageActivity.this.f9020J.m17940a(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    } catch (Throwable unused) {
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                TTPlayableLandingPageActivity.this.f9031g = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i2, String str, String str2) {
                super.onReceivedError(webView, i2, str, str2);
                TTPlayableLandingPageActivity.this.f9031g = false;
                if (TTPlayableLandingPageActivity.this.f9020J != null) {
                    TTPlayableLandingPageActivity.this.f9020J.m17936a(i2, str, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                try {
                    if (TTPlayableLandingPageActivity.this.f9020J != null) {
                        TTPlayableLandingPageActivity.this.f9020J.m17970i(str);
                    }
                    if (!TextUtils.isEmpty(TTPlayableLandingPageActivity.this.f9014D)) {
                        TTPlayableLandingPageActivity.this.f9015E.incrementAndGet();
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    WebResourceResponseModel m17634a = C3050b.m17628a().m17634a(TTPlayableLandingPageActivity.this.f9021K, TTPlayableLandingPageActivity.this.f9014D, str);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (TTPlayableLandingPageActivity.this.f9023M != null) {
                        C2171f.a m11566a = C2171f.m11566a(str);
                        int i2 = (m17634a == null || m17634a.getWebResourceResponse() == null) ? 2 : 1;
                        if (m11566a == C2171f.a.HTML) {
                            TTPlayableLandingPageActivity.this.f9023M.mo14273a(str, currentTimeMillis, currentTimeMillis2, i2);
                        } else if (m11566a == C2171f.a.JS) {
                            TTPlayableLandingPageActivity.this.f9023M.mo14276b(str, currentTimeMillis, currentTimeMillis2, i2);
                        }
                    }
                    if (m17634a != null && m17634a.getWebResourceResponse() != null) {
                        TTPlayableLandingPageActivity.this.f9016F.incrementAndGet();
                        C2528l.m13477b("TTPWPActivity", "GeckoLog: hit++");
                        if (TTPlayableLandingPageActivity.this.f9020J != null) {
                            TTPlayableLandingPageActivity.this.f9020J.m17974j(str);
                        }
                        return m17634a.getWebResourceResponse();
                    }
                    if (m17634a != null && m17634a.getMsg() == 2) {
                        TTPlayableLandingPageActivity.this.f9017G.incrementAndGet();
                    }
                    return super.shouldInterceptRequest(webView, str);
                } catch (Exception unused) {
                    return super.shouldInterceptRequest(webView, str);
                }
            }
        });
        m13833a(this.f9029e);
        m13833a(this.f9030f);
        m13858k();
        C3180o.m18445a(this.f9029e, this.f9045u);
        this.f9029e.setWebChromeClient(new C3040d(this.f9042r, this.f9024N) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.14
            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i2) {
                super.onProgressChanged(webView, i2);
                if (TTPlayableLandingPageActivity.this.isFinishing()) {
                    return;
                }
                try {
                    TTPlayableLandingPageActivity.this.f9028d.mo13884a(i2);
                } catch (Throwable unused) {
                }
                if (TTPlayableLandingPageActivity.this.f9038n != null) {
                    if (i2 != 100 || !TTPlayableLandingPageActivity.this.f9038n.isShown()) {
                        TTPlayableLandingPageActivity.this.f9038n.setProgress(i2);
                    } else {
                        TTPlayableLandingPageActivity.this.f9038n.setVisibility(8);
                        TTPlayableLandingPageActivity.this.m13857j();
                    }
                }
            }
        });
        this.f9029e.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.15
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (TTPlayableLandingPageActivity.this.f9024N == null) {
                    return false;
                }
                TTPlayableLandingPageActivity.this.f9024N.m14398a(motionEvent.getActionMasked());
                return false;
            }
        });
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            AbstractC2944q abstractC2944q = this.f9048x;
            bundle.putString("material_meta", abstractC2944q != null ? abstractC2944q.mo16315ao().toString() : null);
            bundle.putInt("sdk_version", this.f9037m);
            bundle.putString("adid", this.f9040p);
            bundle.putString("log_extra", this.f9041q);
            bundle.putInt("source", this.f9044t);
            bundle.putBoolean("ad_pending_download", this.f9050z);
            bundle.putString("url", this.f9045u);
            bundle.putString("web_title", this.f9046v);
            bundle.putString("event_tag", "embeded_ad");
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    /* renamed from: i */
    private void m13855i() {
        RelativeLayout relativeLayout = this.f9033i;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTPlayableLandingPageActivity.this.f9023M != null) {
                        TTPlayableLandingPageActivity.this.f9023M.mo14261h();
                    }
                    TTPlayableLandingPageActivity.this.m13835a("playable_close");
                    TTPlayableLandingPageActivity.this.finish();
                }
            });
        }
        ShadowTextView shadowTextView = this.f9034j;
        if (shadowTextView != null) {
            shadowTextView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity.this.m13876b();
                }
            });
        }
        ShadowImageView shadowImageView = this.f9035k;
        if (shadowImageView != null) {
            shadowImageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity.this.f9022L = !r2.f9022L;
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity.m13877b(tTPlayableLandingPageActivity.f9022L);
                    if (TTPlayableLandingPageActivity.this.f9020J != null) {
                        TTPlayableLandingPageActivity.this.f9020J.m17934a(TTPlayableLandingPageActivity.this.f9022L);
                    }
                }
            });
        }
        this.f9029e.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.f9030f.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        C3165ad.m18358a((View) this.f9029e, 4);
        C3165ad.m18358a((View) this.f9030f, 0);
    }

    /* renamed from: a */
    protected void m13873a() {
        if (this.f9039o == null) {
            return;
        }
        AbstractC2944q abstractC2944q = this.f9048x;
        if (abstractC2944q != null && !C2947t.m16465g(abstractC2944q)) {
            this.f9039o.m17420a();
            return;
        }
        this.f9039o.m17421b();
        if (this.f9039o.getPlayView() != null) {
            C2856a c2856a = new C2856a(this, this.f9048x, "embeded_ad", this.f9044t) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.p240b.C2856a, com.bytedance.sdk.openadsdk.core.p240b.C2857b, com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
                /* renamed from: a */
                public void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
                    if (this.f10781e == null || this.f10781e.mo16407r() != 1 || z) {
                        super.mo13882a(view, f2, f3, f4, f5, sparseArray, z);
                        TTPlayableLandingPageActivity.this.f9050z = true;
                        TTPlayableLandingPageActivity.this.f9011A = true;
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("playable_url", TTPlayableLandingPageActivity.this.f9045u);
                        } catch (JSONException e2) {
                            C2528l.m13483c("TTPWPActivity", "onClick JSON ERROR", e2);
                        }
                        C2703c.m14240b(TTPlayableLandingPageActivity.this.f9048x, this.f10782f, "click_playable_download_button_loading", jSONObject);
                    }
                }
            };
            c2856a.m15485a(this.f9012B);
            this.f9039o.getPlayView().setOnClickListener(c2856a);
        }
        if (C2947t.m16467i(this.f9048x)) {
            this.f9049y.sendMessageDelayed(m13837b(2), WorkRequest.MIN_BACKOFF_MILLIS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m13857j() {
        SSWebView sSWebView;
        if (this.f9013C.getAndSet(true) || (sSWebView = this.f9029e) == null || this.f9030f == null) {
            return;
        }
        C3165ad.m18358a((View) sSWebView, 0);
        C3165ad.m18358a((View) this.f9030f, 8);
    }

    /* renamed from: a */
    private void m13833a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        C3039c.m17448a(this.f9036l).m17451a(false).m17453b(false).m17452a(sSWebView.getWebView());
        sSWebView.setUserAgentString(C3177l.m18433a(sSWebView.getWebView(), this.f9037m));
        sSWebView.setMixedContentMode(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13835a(String str) {
        C2703c.m14245c(this.f9048x, "embeded_ad", str, null);
    }

    /* renamed from: k */
    private void m13858k() {
        if (this.f9030f == null) {
            return;
        }
        String m13860l = m13860l();
        if (TextUtils.isEmpty(m13860l)) {
            return;
        }
        this.f9030f.setWebViewClient(new C3041e(this.f9036l, this.f9043s, this.f9040p, null, false) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (TTPlayableLandingPageActivity.this.f9032h) {
                    TTPlayableLandingPageActivity.this.m13835a("loading_h5_success");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                TTPlayableLandingPageActivity.this.f9032h = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                TTPlayableLandingPageActivity.this.f9032h = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i2, String str, String str2) {
                super.onReceivedError(webView, i2, str, str2);
                TTPlayableLandingPageActivity.this.f9032h = false;
            }
        });
        this.f9030f.m13589a_(m13860l);
    }

    /* renamed from: l */
    private String m13860l() {
        AbstractC2944q abstractC2944q;
        String mo16925y = C2985o.m16727d().mo16925y();
        if (TextUtils.isEmpty(mo16925y) || (abstractC2944q = this.f9048x) == null || abstractC2944q.mo16301aa() == null) {
            return mo16925y;
        }
        return mo16925y + "?appname=" + this.f9048x.mo16301aa().m16016b() + "&stars=" + this.f9048x.mo16301aa().m16021d() + "&comments=" + this.f9048x.mo16301aa().m16022e() + "&icon=" + ((this.f9048x.mo16239N() == null || TextUtils.isEmpty(this.f9048x.mo16239N().m16133a())) ? "" : this.f9048x.mo16239N().m16133a()) + "&downloading=false&id=" + this.f9048x.mo16250Y() + "&pkg_name=" + this.f9048x.mo16301aa().m16019c() + "&download_url=" + this.f9048x.mo16301aa().m16012a() + "&name=" + this.f9048x.mo16301aa().m16016b();
    }

    /* renamed from: m */
    private void m13863m() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f9048x);
        this.f9023M = new C2737o(3, "embeded_ad", this.f9048x);
        this.f9042r = new C3046x(this);
        String mo16335bb = this.f9048x.mo16335bb();
        this.f9042r.m17580b(this.f9029e).m17559a(this.f9048x).m17570a(arrayList).m17590d(this.f9040p).m17594e(this.f9041q).m17586c("embeded_ad").m17579b(this.f9044t).m17558a(this).m17557a(this.f9023M).m17566a(this.f9028d).m17556a(this.f9029e).m17597f(mo16335bb);
        C3046x c3046x = new C3046x(this);
        this.f9043s = c3046x;
        c3046x.m17580b(this.f9030f).m17559a(this.f9048x).m17590d(this.f9040p).m17594e(this.f9041q).m17558a(this).m17579b(this.f9044t).m17587c(false).m17557a(this.f9023M).m17556a(this.f9030f).m17597f(mo16335bb);
        m13846e();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        InterfaceC2708e interfaceC2708e = this.f9023M;
        if (interfaceC2708e != null) {
            interfaceC2708e.mo14263j();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        C3046x c3046x = this.f9042r;
        if (c3046x != null) {
            c3046x.m17605k();
            SSWebView sSWebView = this.f9029e;
            if (sSWebView != null) {
                this.f9042r.m17581b(sSWebView.getVisibility() == 0);
            }
        }
        C3046x c3046x2 = this.f9043s;
        if (c3046x2 != null) {
            c3046x2.m17605k();
        }
        C3113h c3113h = this.f9020J;
        if (c3113h != null) {
            c3113h.m17923G();
            this.f9020J.m17942b(true);
        }
        C2732j c2732j = this.f9024N;
        if (c2732j != null) {
            c2732j.m14416g();
        }
        DeviceUtils.AudioInfoReceiver.m18236a((InterfaceC3088g) this);
        if (DeviceUtils.m18211f() == 0) {
            this.f9022L = true;
        }
        m13877b(this.f9022L);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        C3046x c3046x = this.f9042r;
        if (c3046x != null) {
            c3046x.m17606l();
            this.f9042r.m17581b(false);
        }
        C3046x c3046x2 = this.f9043s;
        if (c3046x2 != null) {
            c3046x2.m17606l();
        }
        C3113h c3113h = this.f9020J;
        if (c3113h != null) {
            c3113h.m17934a(true);
            this.f9020J.m17922F();
            this.f9020J.m17942b(false);
        }
        DeviceUtils.AudioInfoReceiver.m18238b((InterfaceC3088g) this);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        InterfaceC2708e interfaceC2708e = this.f9023M;
        if (interfaceC2708e != null) {
            interfaceC2708e.mo14262i();
        }
        C2732j c2732j = this.f9024N;
        if (c2732j != null) {
            c2732j.m14417h();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        InterfaceC2708e interfaceC2708e = this.f9023M;
        if (interfaceC2708e != null) {
            interfaceC2708e.mo14261h();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        InterfaceC2708e interfaceC2708e = this.f9023M;
        if (interfaceC2708e != null) {
            interfaceC2708e.mo14268a(true);
            this.f9023M.mo14270l();
        }
        this.f9049y.removeCallbacksAndMessages(null);
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(this.f9014D)) {
            C2703c.a.m14251a(this.f9016F.get(), this.f9015E.get(), this.f9048x);
        }
        C3050b.m17628a().m17635a(this.f9021K);
        SSWebView sSWebView = this.f9029e;
        if (sSWebView != null) {
            C2854aa.m15438a(sSWebView.getWebView());
            this.f9029e.mo13602l();
        }
        this.f9029e = null;
        C3046x c3046x = this.f9042r;
        if (c3046x != null) {
            c3046x.m17607m();
        }
        C3046x c3046x2 = this.f9043s;
        if (c3046x2 != null) {
            c3046x2.m17607m();
        }
        C3113h c3113h = this.f9020J;
        if (c3113h != null) {
            c3113h.m17928L();
        }
        C2732j c2732j = this.f9024N;
        if (c2732j != null) {
            c2732j.m14411c(true);
        }
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC2540x.a
    /* renamed from: a */
    public void mo10470a(Message message) {
        int i2 = message.what;
        if (i2 == 1) {
            C3165ad.m18358a((View) this.f9033i, 0);
            return;
        }
        if (i2 != 2) {
            return;
        }
        C2528l.m13476b("playable hidden loading , type:" + message.arg1);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("remove_loading_page_type", message.arg1);
            jSONObject.put("playable_url", this.f9045u);
        } catch (JSONException e2) {
            C2528l.m13483c("TTPWPActivity", "handleMsg json error", e2);
        }
        C2703c.m14240b(this.f9048x, "embeded_ad", "remove_loading_page", jSONObject);
        this.f9049y.removeMessages(2);
        PlayableLoadingView playableLoadingView = this.f9039o;
        if (playableLoadingView != null) {
            playableLoadingView.m17420a();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p240b.InterfaceC2859d
    /* renamed from: a */
    public void mo13875a(boolean z) {
        InterfaceC3194c interfaceC3194c;
        this.f9050z = true;
        this.f9011A = z;
        if (!z) {
            try {
                Toast.makeText(this.f9036l, C2535s.m13523a(C2985o.m16723a(), "tt_toast_later_download"), 0).show();
            } catch (Throwable unused) {
            }
        }
        if (!this.f9011A || (interfaceC3194c = this.f9012B) == null) {
            return;
        }
        interfaceC3194c.mo18514d();
    }

    /* renamed from: b */
    protected void m13876b() {
        if (this.f9048x == null || isFinishing()) {
            return;
        }
        if (this.f9027c.get()) {
            m13865n();
            return;
        }
        if (this.f9025a == null) {
            m13878c();
        }
        this.f9025a.mo16981a(new InterfaceC3005t.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.7
            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3005t.a
            /* renamed from: a */
            public void mo13781a() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3005t.a
            /* renamed from: a */
            public void mo13782a(int i2, String str) {
                if (TTPlayableLandingPageActivity.this.f9027c.get() || TextUtils.isEmpty(str)) {
                    return;
                }
                TTPlayableLandingPageActivity.this.f9027c.set(true);
                TTPlayableLandingPageActivity.this.m13867o();
            }
        });
        InterfaceC3005t interfaceC3005t = this.f9025a;
        if (interfaceC3005t != null) {
            interfaceC3005t.mo16980a();
        }
    }

    /* renamed from: c */
    void m13878c() {
        AbstractC2944q abstractC2944q = this.f9048x;
        if (abstractC2944q != null) {
            this.f9025a = new C3056b(this, abstractC2944q.mo16303ac(), this.f9048x.mo16305ae(), this.f9048x.mo16315ao().toString());
        }
        if (this.f9026b == null) {
            this.f9026b = new TTAdDislikeToast(this);
            ((FrameLayout) findViewById(R.id.content)).addView(this.f9026b);
        }
    }

    /* renamed from: n */
    private void m13865n() {
        TTAdDislikeToast tTAdDislikeToast = this.f9026b;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.m14495a(TTAdDislikeToast.getDislikeTip());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m13867o() {
        TTAdDislikeToast tTAdDislikeToast = this.f9026b;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.m14495a(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    /* renamed from: b */
    protected void m13877b(boolean z) {
        int m13529d;
        try {
            this.f9022L = z;
            if (z) {
                m13529d = C2535s.m13529d(this.f9036l, "tt_mute_wrapper");
            } else {
                m13529d = C2535s.m13529d(this.f9036l, "tt_unmute_wrapper");
            }
            this.f9035k.setImageResource(m13529d);
            C3113h c3113h = this.f9020J;
            if (c3113h != null) {
                c3113h.m17934a(z);
            }
        } catch (Exception e2) {
            C2528l.m13490e("TTPWPActivity", e2.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3088g
    /* renamed from: a */
    public void mo13874a(int i2) {
        m13877b(i2 <= 0);
    }
}
