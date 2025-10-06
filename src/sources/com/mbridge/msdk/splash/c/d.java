package com.mbridge.msdk.splash.c;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.mbridge.msdk.click.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.splash.view.MBSplashWebview;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: SplashShowManager.java */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: c, reason: collision with root package name */
    private CampaignEx f15634c;

    /* renamed from: d, reason: collision with root package name */
    private MBSplashView f15635d;

    /* renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.splash.d.d f15636e;

    /* renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.click.a f15637f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f15638g;

    /* renamed from: h, reason: collision with root package name */
    private TextView f15639h;

    /* renamed from: i, reason: collision with root package name */
    private View f15640i;

    /* renamed from: j, reason: collision with root package name */
    private String f15641j;

    /* renamed from: k, reason: collision with root package name */
    private String f15642k;

    /* renamed from: l, reason: collision with root package name */
    private MBridgeIds f15643l;

    /* renamed from: n, reason: collision with root package name */
    private String f15645n;

    /* renamed from: o, reason: collision with root package name */
    private String f15646o;

    /* renamed from: p, reason: collision with root package name */
    private String f15647p;

    /* renamed from: q, reason: collision with root package name */
    private String f15648q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f15649r;
    private ImageView t;

    /* renamed from: b, reason: collision with root package name */
    private String f15633b = "SplashShowManager";

    /* renamed from: m, reason: collision with root package name */
    private int f15644m = 5;

    /* renamed from: s, reason: collision with root package name */
    private boolean f15650s = true;
    private View.OnClickListener u = new View.OnClickListener() { // from class: com.mbridge.msdk.splash.c.d.1
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (d.this.f15638g) {
                d.this.b(1);
                d.b(d.this, -1);
            }
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public Handler f15632a = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.splash.c.d.2
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            MBSplashWebview splashWebview;
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 != 1) {
                if (i2 != 2 || d.this.f15634c == null || !d.this.f15634c.isActiveOm() || d.this.f15635d == null || (splashWebview = d.this.f15635d.getSplashWebview()) == null) {
                    return;
                }
                try {
                    AdSession adSession = splashWebview.getAdSession();
                    if (adSession != null) {
                        AdEvents.createAdEvents(adSession).impressionOccurred();
                    }
                    aa.a("OMSDK", "adSession.impressionOccurred()");
                    return;
                } catch (Throwable th) {
                    aa.a("OMSDK", th.getMessage());
                    if (d.this.f15634c != null) {
                        String requestId = d.this.f15634c.getRequestId();
                        String requestIdNotice = d.this.f15634c.getRequestIdNotice();
                        String id = d.this.f15634c.getId();
                        new p(splashWebview.getContext()).a(requestId, requestIdNotice, id, d.this.f15641j, "fetch OM failed, exception" + th.getMessage());
                        return;
                    }
                    return;
                }
            }
            if (!d.this.f15649r) {
                d.this.g();
            }
            if (d.this.f15644m <= 0) {
                d.this.b(2);
                return;
            }
            if (!com.mbridge.msdk.foundation.c.b.f13340c) {
                d.e(d.this);
                d dVar = d.this;
                d.b(dVar, dVar.f15644m);
                if (!d.this.f15650s) {
                    d.this.e();
                }
            } else {
                d.this.f();
            }
            d.this.f15632a.removeMessages(1);
            sendEmptyMessageDelayed(1, 1000L);
        }
    };
    private com.mbridge.msdk.splash.d.a v = new com.mbridge.msdk.splash.d.a() { // from class: com.mbridge.msdk.splash.c.d.3
        @Override // com.mbridge.msdk.splash.d.a
        public final void a(int i2) {
            if (d.this.f15635d != null) {
                d.this.f15635d.changeCloseBtnState(i2);
            }
        }

        @Override // com.mbridge.msdk.splash.d.a
        public final void a(Object obj, String str) {
            d.this.b(1);
        }

        @Override // com.mbridge.msdk.splash.d.a
        public final void a(CampaignEx campaignEx) {
            d.this.a(campaignEx);
        }

        @Override // com.mbridge.msdk.splash.d.a
        public final void b(int i2) {
            aa.d(d.this.f15633b, "resetCountdown" + i2);
            d.this.f15644m = i2;
            d.this.f15632a.removeMessages(1);
            d.this.f15632a.sendEmptyMessageDelayed(1, 1000L);
        }

        @Override // com.mbridge.msdk.splash.d.a
        public final void a() {
            d.this.b(1);
        }

        @Override // com.mbridge.msdk.splash.d.a
        public final void a(boolean z) {
            if (z) {
                d.this.f15632a.removeMessages(1);
            }
        }

        @Override // com.mbridge.msdk.splash.d.a
        public final void a(boolean z, String str) {
            try {
                if (d.this.f15636e != null) {
                    if (TextUtils.isEmpty(str)) {
                        d.this.f15636e.b(d.this.f15643l);
                        return;
                    }
                    CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(CampaignEx.campaignToJsonObject(d.this.f15634c));
                    parseCampaignWithBackData.setClickURL(str);
                    if (z) {
                        String str2 = d.this.f15641j;
                        if (parseCampaignWithBackData != null) {
                            try {
                                if (!TextUtils.isEmpty(str) && parseCampaignWithBackData.isMraid()) {
                                    new p(com.mbridge.msdk.foundation.controller.b.d().g()).b(parseCampaignWithBackData.getRequestId(), parseCampaignWithBackData.getRequestIdNotice(), parseCampaignWithBackData.getId(), str2, str, parseCampaignWithBackData.isBidCampaign());
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    d.this.a(parseCampaignWithBackData);
                }
            } catch (Exception e3) {
                aa.d(d.this.f15633b, e3.getMessage());
            }
        }

        @Override // com.mbridge.msdk.splash.d.a
        public final void a(int i2, int i3) {
            if (i2 == 1) {
                d.this.f15632a.removeMessages(1);
            }
            if (i2 == 2) {
                d.this.f15644m = i3;
                d.this.f15632a.removeMessages(1);
                d.this.f15632a.sendEmptyMessageDelayed(1, 1000L);
            }
        }
    };
    private h w = new h() { // from class: com.mbridge.msdk.splash.c.d.4
        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onStartRedirection(Campaign campaign, String str) {
            ae.a(campaign, d.this.f15635d);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onFinishRedirection(Campaign campaign, String str) {
            if (campaign == null) {
                return;
            }
            ae.b(campaign, d.this.f15635d);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onRedirectionFailed(Campaign campaign, String str) {
            if (campaign == null) {
                return;
            }
            ae.b(campaign, d.this.f15635d);
        }
    };

    static /* synthetic */ int e(d dVar) {
        int i2 = dVar.f15644m;
        dVar.f15644m = i2 - 1;
        return i2;
    }

    public d(Context context, String str, String str2) {
        this.f15645n = "点击跳过|";
        this.f15646o = "点击跳过|";
        this.f15647p = "秒";
        this.f15648q = "秒后自动关闭";
        this.f15641j = str2;
        this.f15642k = str;
        this.f15643l = new MBridgeIds(str, str2);
        if (this.f15639h == null) {
            TextView textView = new TextView(context);
            this.f15639h = textView;
            textView.setGravity(1);
            this.f15639h.setTextIsSelectable(false);
            this.f15639h.setPadding(af.b(context, 5.0f), af.b(context, 5.0f), af.b(context, 5.0f), af.b(context, 5.0f));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f15639h.getLayoutParams();
            this.f15639h.setLayoutParams(layoutParams == null ? new RelativeLayout.LayoutParams(af.b(context, 100.0f), af.b(context, 50.0f)) : layoutParams);
            Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
            if (g2 != null) {
                String b2 = com.mbridge.msdk.foundation.controller.b.d().b();
                int identifier = g2.getResources().getIdentifier("mbridge_splash_count_time_can_skip", "string", b2);
                int identifier2 = g2.getResources().getIdentifier("mbridge_splash_count_time_can_skip_not", "string", b2);
                int identifier3 = g2.getResources().getIdentifier("mbridge_splash_count_time_can_skip_s", "string", b2);
                this.f15646o = g2.getResources().getString(identifier);
                String string = g2.getResources().getString(identifier2);
                this.f15648q = string;
                this.f15645n = string;
                this.f15647p = g2.getResources().getString(identifier3);
                this.f15639h.setBackgroundResource(g2.getResources().getIdentifier("mbridge_splash_close_bg", "drawable", com.mbridge.msdk.foundation.controller.b.d().b()));
                this.f15639h.setTextColor(g2.getResources().getColor(g2.getResources().getIdentifier("mbridge_splash_count_time_skip_text_color", "color", b2)));
            }
        }
    }

    public final void a(com.mbridge.msdk.splash.d.d dVar) {
        this.f15636e = dVar;
    }

    public final void a(int i2) {
        this.f15644m = i2;
    }

    public final void a(ViewGroup viewGroup) {
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this.u);
        }
        this.f15640i = viewGroup;
    }

    public final com.mbridge.msdk.splash.d.a a() {
        return this.v;
    }

    public final void a(CampaignEx campaignEx, MBSplashView mBSplashView) {
        RelativeLayout.LayoutParams layoutParams;
        MBSplashView mBSplashView2;
        Context context;
        MBSplashWebview splashWebview;
        a(this.f15638g);
        this.f15634c = campaignEx;
        this.f15635d = mBSplashView;
        com.mbridge.msdk.splash.signal.b splashSignalCommunicationImpl = mBSplashView.getSplashSignalCommunicationImpl();
        if (splashSignalCommunicationImpl == null) {
            splashSignalCommunicationImpl = new com.mbridge.msdk.splash.signal.b(mBSplashView.getContext(), this.f15642k, this.f15641j);
            ArrayList arrayList = new ArrayList();
            arrayList.add(campaignEx);
            splashSignalCommunicationImpl.a(arrayList);
        }
        splashSignalCommunicationImpl.b(this.f15644m);
        splashSignalCommunicationImpl.a(this.f15638g ? 1 : 0);
        splashSignalCommunicationImpl.a(this.v);
        mBSplashView.setSplashSignalCommunicationImpl(splashSignalCommunicationImpl);
        boolean isHasMBTplMark = campaignEx.isHasMBTplMark();
        View view = this.f15640i;
        if (view == null) {
            if (isHasMBTplMark) {
                this.f15639h.setVisibility(8);
            }
            h();
            a(this.f15639h);
            mBSplashView.setCloseView(this.f15639h);
        } else {
            if (isHasMBTplMark) {
                view.setVisibility(8);
            }
            a(this.f15640i);
            mBSplashView.setCloseView(this.f15640i);
        }
        mBSplashView.show();
        CampaignEx campaignEx2 = this.f15634c;
        if (campaignEx2 != null && campaignEx2.isActiveOm() && mBSplashView != null && (splashWebview = mBSplashView.getSplashWebview()) != null) {
            try {
                AdSession a2 = com.mbridge.msdk.a.b.a(com.mbridge.msdk.foundation.controller.b.d().g(), splashWebview, splashWebview.getUrl(), this.f15634c);
                if (a2 != null) {
                    splashWebview.setAdSession(a2);
                    a2.registerAdView(splashWebview);
                    a2.start();
                }
                aa.a("OMSDK", "adSession.start()");
            } catch (Throwable th) {
                aa.a("OMSDK", th.getMessage());
                CampaignEx campaignEx3 = this.f15634c;
                if (campaignEx3 != null) {
                    String requestId = campaignEx3.getRequestId();
                    String requestIdNotice = this.f15634c.getRequestIdNotice();
                    String id = this.f15634c.getId();
                    new p(splashWebview.getContext()).a(requestId, requestIdNotice, id, this.f15641j, "fetch OM failed, exception" + th.getMessage());
                }
            }
        }
        b.a(this.f15641j);
        b.b(this.f15634c.getImageUrl());
        this.f15632a.removeMessages(1);
        this.f15632a.sendEmptyMessageDelayed(1, 1000L);
        this.f15632a.sendEmptyMessageDelayed(2, 1000L);
        CampaignEx campaignEx4 = this.f15634c;
        if (campaignEx4 != null) {
            if ((campaignEx4.getPrivacyButtonTemplateVisibility() == 1) && (mBSplashView2 = this.f15635d) != null && mBSplashView2.getSplashWebview() != null && !this.f15635d.isDynamicView() && this.f15634c.isMraid() && (context = this.f15635d.getContext()) != null) {
                try {
                    int a3 = t.a(context, "mbridge_splash_notice", "drawable");
                    int b2 = af.b(context, 35.0f);
                    int b3 = af.b(context, 9.0f);
                    ImageView imageView = new ImageView(context);
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(b2, b2);
                    layoutParams2.addRule(9);
                    layoutParams2.addRule(10);
                    layoutParams2.setMargins(b3, b3, b3, b3);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setBackgroundResource(a3);
                    af.a(3, imageView, this.f15634c, context, true, new com.mbridge.msdk.foundation.c.a() { // from class: com.mbridge.msdk.splash.c.d.7
                        @Override // com.mbridge.msdk.foundation.c.a
                        public final void a() {
                            d.this.f();
                        }

                        @Override // com.mbridge.msdk.foundation.c.a
                        public final void b() {
                            d.this.e();
                        }

                        @Override // com.mbridge.msdk.foundation.c.a
                        public final void a(String str) {
                            d.this.e();
                        }
                    });
                    this.f15635d.addView(imageView);
                } catch (Throwable th2) {
                    aa.d(this.f15633b, th2.getMessage());
                }
            }
        }
        if (!campaignEx.isMraid()) {
            CampaignEx campaignEx5 = this.f15634c;
            if (campaignEx5 != null) {
                campaignEx5.setCampaignUnitId(this.f15641j);
                com.mbridge.msdk.foundation.c.b.a().b(this.f15641j, 3);
                com.mbridge.msdk.foundation.c.b.a().a(this.f15641j, this.f15634c);
            }
            if (com.mbridge.msdk.foundation.c.b.a().b() && !this.f15635d.isDynamicView()) {
                com.mbridge.msdk.foundation.c.b.a().a(this.f15641j, new com.mbridge.msdk.foundation.c.a() { // from class: com.mbridge.msdk.splash.c.d.6
                    @Override // com.mbridge.msdk.foundation.c.a
                    public final void a() {
                        String str;
                        d.this.f();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                                jSONObject.put("status", 1);
                            }
                            str = jSONObject.toString();
                        } catch (Throwable th3) {
                            aa.b(d.this.f15633b, th3.getMessage(), th3);
                            str = "";
                        }
                        g.a().a((WebView) d.this.f15635d.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
                    }

                    @Override // com.mbridge.msdk.foundation.c.a
                    public final void b() {
                        String str;
                        d.this.e();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                                jSONObject.put("status", 2);
                            }
                            str = jSONObject.toString();
                        } catch (Throwable th3) {
                            aa.b(d.this.f15633b, th3.getMessage(), th3);
                            str = "";
                        }
                        g.a().a((WebView) d.this.f15635d.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
                    }

                    @Override // com.mbridge.msdk.foundation.c.a
                    public final void a(String str) {
                        String str2;
                        d.this.e();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                                jSONObject.put("status", 2);
                            }
                            str2 = jSONObject.toString();
                        } catch (Throwable th3) {
                            aa.b(d.this.f15633b, th3.getMessage(), th3);
                            str2 = "";
                        }
                        g.a().a((WebView) d.this.f15635d.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
                    }
                });
                FeedBackButton b4 = com.mbridge.msdk.foundation.c.b.a().b(this.f15641j);
                if (b4 != null) {
                    try {
                        layoutParams = (RelativeLayout.LayoutParams) b4.getLayoutParams();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        layoutParams = null;
                    }
                    if (layoutParams == null) {
                        layoutParams = new RelativeLayout.LayoutParams(com.mbridge.msdk.foundation.c.b.f13338a, com.mbridge.msdk.foundation.c.b.f13339b);
                    }
                    layoutParams.topMargin = af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 10.0f);
                    layoutParams.leftMargin = af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 10.0f);
                    ViewGroup viewGroup = (ViewGroup) b4.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(b4);
                    }
                    this.f15635d.addView(b4, layoutParams);
                }
            }
        }
        com.mbridge.msdk.click.b.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.f15634c.getMaitve(), this.f15634c.getMaitve_src());
        try {
            BitmapDrawable a4 = com.mbridge.msdk.foundation.controller.b.d().a(this.f15641j, this.f15634c.getAdType());
            if (a4 != null) {
                if (this.t == null) {
                    this.t = new ImageView(com.mbridge.msdk.foundation.controller.b.d().g());
                }
                if (this.t.getVisibility() != 0) {
                    this.t.setVisibility(0);
                }
                af.a(this.t, a4, mBSplashView.getResources().getDisplayMetrics());
                if (this.t.getParent() == null) {
                    mBSplashView.addView(this.t, new ViewGroup.LayoutParams(-1, -1));
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public final String b() {
        CampaignEx campaignEx = this.f15634c;
        return (campaignEx == null || campaignEx.getRequestId() == null) ? "" : this.f15634c.getRequestId();
    }

    public final String c() {
        ArrayList arrayList = new ArrayList();
        CampaignEx campaignEx = this.f15634c;
        if (campaignEx != null) {
            arrayList.add(campaignEx);
        }
        return com.mbridge.msdk.foundation.same.b.a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void g() {
        MBSplashView mBSplashView;
        if (this.f15634c == null) {
            return;
        }
        boolean z = true;
        this.f15649r = true;
        if (this.f15636e != null && (mBSplashView = this.f15635d) != null) {
            if (mBSplashView.getContext() != null && (this.f15635d.getContext() instanceof Activity) && ((Activity) this.f15635d.getContext()).isFinishing()) {
                this.f15636e.a(this.f15643l, "Activity is finishing");
                return;
            } else if (this.f15635d.isShown()) {
                this.f15636e.a(this.f15643l);
            } else {
                this.f15636e.a(this.f15643l, "SplashView or container is not visibility");
            }
        }
        if (!this.f15634c.isReport()) {
            if (!this.f15635d.isDynamicView()) {
                CampaignEx campaignEx = this.f15634c;
                if (campaignEx.isHasMBTplMark()) {
                    z = false;
                } else {
                    c(campaignEx, com.mbridge.msdk.foundation.controller.b.d().g(), this.f15641j);
                    campaignEx.setReport(true);
                    com.mbridge.msdk.foundation.same.a.d.a(this.f15641j, campaignEx, "splash");
                }
                if (z) {
                    b(campaignEx, com.mbridge.msdk.foundation.controller.b.d().g(), this.f15641j);
                    a(campaignEx, com.mbridge.msdk.foundation.controller.b.d().g(), this.f15641j);
                }
            } else {
                CampaignEx campaignEx2 = this.f15634c;
                b(campaignEx2, com.mbridge.msdk.foundation.controller.b.d().g(), this.f15641j);
                c(campaignEx2, com.mbridge.msdk.foundation.controller.b.d().g(), this.f15641j);
                a(campaignEx2, com.mbridge.msdk.foundation.controller.b.d().g(), this.f15641j);
                campaignEx2.setReport(true);
                com.mbridge.msdk.foundation.same.a.d.a(this.f15641j, campaignEx2, "splash");
            }
            Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
            CampaignEx campaignEx3 = this.f15634c;
            String str = this.f15641j;
            if (campaignEx3 != null) {
                try {
                    if (campaignEx3.isMraid()) {
                        n nVar = new n();
                        nVar.n(campaignEx3.getRequestId());
                        nVar.p(campaignEx3.getRequestIdNotice());
                        nVar.r(campaignEx3.getId());
                        nVar.b(campaignEx3.isMraid() ? n.f13601a : n.f13602b);
                        com.mbridge.msdk.foundation.same.report.n.a(nVar, g2.getApplicationContext(), str);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public final void a(boolean z) {
        this.f15638g = z;
        if (z) {
            this.f15645n = this.f15646o;
        } else {
            this.f15645n = this.f15648q;
        }
    }

    public final void a(CampaignEx campaignEx) {
        if (this.f15637f == null) {
            com.mbridge.msdk.click.a aVar = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.f15641j);
            this.f15637f = aVar;
            aVar.a(this.w);
        }
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.f15641j);
            this.f15637f.a(campaignEx);
        } else {
            this.f15637f.a(this.f15634c);
        }
        if (!this.f15634c.isReportClick()) {
            this.f15634c.setReportClick(true);
            com.mbridge.msdk.splash.e.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), campaignEx);
        }
        com.mbridge.msdk.splash.d.d dVar = this.f15636e;
        if (dVar != null) {
            dVar.b(this.f15643l);
            b(3);
        }
    }

    private void h() {
        String str;
        if (this.f15638g) {
            str = this.f15646o + this.f15644m + this.f15647p;
        } else {
            str = this.f15644m + this.f15648q;
        }
        this.f15639h.setText(str);
    }

    private void a(View view) {
        if (view != null) {
            view.setOnClickListener(this.u);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        com.mbridge.msdk.splash.a.b bVar;
        MBSplashWebview splashWebview;
        MBSplashView mBSplashView;
        com.mbridge.msdk.splash.d.d dVar = this.f15636e;
        if (dVar != null) {
            dVar.a(this.f15643l, i2);
            this.f15636e = null;
            com.mbridge.msdk.splash.e.a.a(this.f15641j, this.f15634c);
        }
        ImageView imageView = this.t;
        if (imageView != null && imageView.getParent() != null && (mBSplashView = this.f15635d) != null) {
            mBSplashView.removeView(this.t);
            this.t.setVisibility(8);
        }
        this.f15649r = false;
        if (this.f15634c != null) {
            bVar = com.mbridge.msdk.splash.a.b.a().b(this.f15641j).d(this.f15634c.getRequestId()).g(this.f15634c.getRequestIdNotice()).c(this.f15634c.getId()).e(this.f15634c.getCreativeId() + "").a(this.f15634c.isBidCampaign());
        } else {
            bVar = null;
        }
        com.mbridge.msdk.splash.e.a.a(bVar, this.f15641j, i2);
        MBSplashView mBSplashView2 = this.f15635d;
        if (mBSplashView2 != null && (splashWebview = mBSplashView2.getSplashWebview()) != null) {
            splashWebview.finishAdSession();
        }
        Handler handler = this.f15632a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    private void a(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                List<String> pv_urls = campaignEx.getPv_urls();
                if (pv_urls == null || pv_urls.size() <= 0) {
                    return;
                }
                Iterator<String> it = pv_urls.iterator();
                while (it.hasNext()) {
                    com.mbridge.msdk.click.a.a(context, campaignEx, str, it.next(), false, true);
                }
            } catch (Throwable th) {
                aa.d(this.f15633b, th.getMessage());
            }
        }
    }

    private void b(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(campaignEx.getOnlyImpressionURL())) {
                    return;
                }
                com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getOnlyImpressionURL(), false, true, com.mbridge.msdk.click.a.a.f12396h);
            } catch (Throwable th) {
                aa.d(this.f15633b, th.getMessage());
            }
        }
    }

    private void c(final CampaignEx campaignEx, final Context context, String str) {
        com.mbridge.msdk.foundation.controller.b.d().a(context);
        if (!TextUtils.isEmpty(campaignEx.getImpressionURL())) {
            new Thread(new Runnable() { // from class: com.mbridge.msdk.splash.c.d.5
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        k.a(com.mbridge.msdk.foundation.db.h.a(context)).b(campaignEx.getId());
                    } catch (Exception unused) {
                        aa.d(d.this.f15633b, "campain can't insert db");
                    }
                }
            }).start();
            com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getImpressionURL(), false, true, com.mbridge.msdk.click.a.a.f12395g);
        }
        if (TextUtils.isEmpty(str) || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().p() == null) {
            return;
        }
        com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getNativeVideoTracking().p(), false, false);
    }

    public final void d() {
        if (this.f15636e != null) {
            this.f15636e = null;
        }
        if (this.v != null) {
            this.v = null;
        }
        if (this.u != null) {
            this.u = null;
        }
        MBSplashView mBSplashView = this.f15635d;
        if (mBSplashView != null) {
            mBSplashView.destroy();
        }
        com.mbridge.msdk.foundation.c.b.a().c(this.f15641j);
    }

    public final void e() {
        MBSplashView mBSplashView;
        Handler handler;
        this.f15650s = true;
        if (this.f15635d != null && this.f15644m > 0 && (handler = this.f15632a) != null) {
            handler.removeMessages(1);
            this.f15632a.sendEmptyMessageDelayed(1, 1000L);
        }
        if (com.mbridge.msdk.foundation.c.b.f13340c || (mBSplashView = this.f15635d) == null) {
            return;
        }
        mBSplashView.onResume();
        MBSplashWebview splashWebview = this.f15635d.getSplashWebview();
        if (splashWebview == null || splashWebview.isDestoryed()) {
            return;
        }
        com.mbridge.msdk.splash.signal.c.a(splashWebview, "onSystemPause", "");
    }

    public final void f() {
        Handler handler;
        this.f15650s = false;
        if (this.f15635d != null && this.f15644m > 0 && (handler = this.f15632a) != null) {
            handler.removeMessages(1);
        }
        MBSplashView mBSplashView = this.f15635d;
        if (mBSplashView != null) {
            mBSplashView.onPause();
            MBSplashWebview splashWebview = this.f15635d.getSplashWebview();
            if (splashWebview == null || splashWebview.isDestoryed()) {
                return;
            }
            com.mbridge.msdk.splash.signal.c.a(splashWebview, "onSystemPause", "");
        }
    }

    static /* synthetic */ void b(d dVar, int i2) {
        MBSplashView mBSplashView = dVar.f15635d;
        if (mBSplashView != null) {
            mBSplashView.updateCountdown(i2);
            if (dVar.f15635d.getSplashSignalCommunicationImpl() != null) {
                dVar.f15635d.getSplashSignalCommunicationImpl().c(i2);
            }
        }
        if (i2 < 0) {
            dVar.f15644m = i2;
            return;
        }
        com.mbridge.msdk.splash.d.d dVar2 = dVar.f15636e;
        if (dVar2 != null) {
            dVar2.a(dVar.f15643l, i2 * 1000);
        }
        if (dVar.f15640i == null) {
            dVar.h();
        }
    }
}
