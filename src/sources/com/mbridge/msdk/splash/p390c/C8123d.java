package com.mbridge.msdk.splash.p390c;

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
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.click.InterfaceC7370h;
import com.mbridge.msdk.click.p315a.C7358a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.same.C7609b;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.p304a.C7312b;
import com.mbridge.msdk.splash.p387a.C8117b;
import com.mbridge.msdk.splash.p391d.C8128d;
import com.mbridge.msdk.splash.p391d.InterfaceC8125a;
import com.mbridge.msdk.splash.p392e.C8129a;
import com.mbridge.msdk.splash.signal.C8139b;
import com.mbridge.msdk.splash.signal.C8140c;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.splash.view.MBSplashWebview;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: SplashShowManager.java */
/* renamed from: com.mbridge.msdk.splash.c.d */
/* loaded from: classes3.dex */
public final class C8123d {

    /* renamed from: c */
    private CampaignEx f22803c;

    /* renamed from: d */
    private MBSplashView f22804d;

    /* renamed from: e */
    private C8128d f22805e;

    /* renamed from: f */
    private C7357a f22806f;

    /* renamed from: g */
    private boolean f22807g;

    /* renamed from: h */
    private TextView f22808h;

    /* renamed from: i */
    private View f22809i;

    /* renamed from: j */
    private String f22810j;

    /* renamed from: k */
    private String f22811k;

    /* renamed from: l */
    private MBridgeIds f22812l;

    /* renamed from: n */
    private String f22814n;

    /* renamed from: o */
    private String f22815o;

    /* renamed from: p */
    private String f22816p;

    /* renamed from: q */
    private String f22817q;

    /* renamed from: r */
    private boolean f22818r;

    /* renamed from: t */
    private ImageView f22820t;

    /* renamed from: b */
    private String f22802b = "SplashShowManager";

    /* renamed from: m */
    private int f22813m = 5;

    /* renamed from: s */
    private boolean f22819s = true;

    /* renamed from: u */
    private View.OnClickListener f22821u = new View.OnClickListener() { // from class: com.mbridge.msdk.splash.c.d.1
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (C8123d.this.f22807g) {
                C8123d.this.m27682b(1);
                C8123d.m27684b(C8123d.this, -1);
            }
        }
    };

    /* renamed from: a */
    public Handler f22801a = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.splash.c.d.2
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            MBSplashWebview splashWebview;
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 != 1) {
                if (i2 != 2 || C8123d.this.f22803c == null || !C8123d.this.f22803c.isActiveOm() || C8123d.this.f22804d == null || (splashWebview = C8123d.this.f22804d.getSplashWebview()) == null) {
                    return;
                }
                try {
                    AdSession adSession = splashWebview.getAdSession();
                    if (adSession != null) {
                        AdEvents.createAdEvents(adSession).impressionOccurred();
                    }
                    C7712aa.m26192a("OMSDK", "adSession.impressionOccurred()");
                    return;
                } catch (Throwable th) {
                    C7712aa.m26192a("OMSDK", th.getMessage());
                    if (C8123d.this.f22803c != null) {
                        String requestId = C8123d.this.f22803c.getRequestId();
                        String requestIdNotice = C8123d.this.f22803c.getRequestIdNotice();
                        String id = C8123d.this.f22803c.getId();
                        new C7700p(splashWebview.getContext()).m26120a(requestId, requestIdNotice, id, C8123d.this.f22810j, "fetch OM failed, exception" + th.getMessage());
                        return;
                    }
                    return;
                }
            }
            if (!C8123d.this.f22818r) {
                C8123d.this.m27693g();
            }
            if (C8123d.this.f22813m <= 0) {
                C8123d.this.m27682b(2);
                return;
            }
            if (!C7532b.f20158c) {
                C8123d.m27690e(C8123d.this);
                C8123d c8123d = C8123d.this;
                C8123d.m27684b(c8123d, c8123d.f22813m);
                if (!C8123d.this.f22819s) {
                    C8123d.this.m27710e();
                }
            } else {
                C8123d.this.m27711f();
            }
            C8123d.this.f22801a.removeMessages(1);
            sendEmptyMessageDelayed(1, 1000L);
        }
    };

    /* renamed from: v */
    private InterfaceC8125a f22822v = new InterfaceC8125a() { // from class: com.mbridge.msdk.splash.c.d.3
        @Override // com.mbridge.msdk.splash.p391d.InterfaceC8125a
        /* renamed from: a */
        public final void mo27713a(int i2) {
            if (C8123d.this.f22804d != null) {
                C8123d.this.f22804d.changeCloseBtnState(i2);
            }
        }

        @Override // com.mbridge.msdk.splash.p391d.InterfaceC8125a
        /* renamed from: a */
        public final void mo27716a(Object obj, String str) {
            C8123d.this.m27682b(1);
        }

        @Override // com.mbridge.msdk.splash.p391d.InterfaceC8125a
        /* renamed from: a */
        public final void mo27715a(CampaignEx campaignEx) {
            C8123d.this.m27703a(campaignEx);
        }

        @Override // com.mbridge.msdk.splash.p391d.InterfaceC8125a
        /* renamed from: b */
        public final void mo27719b(int i2) {
            C7712aa.m26198d(C8123d.this.f22802b, "resetCountdown" + i2);
            C8123d.this.f22813m = i2;
            C8123d.this.f22801a.removeMessages(1);
            C8123d.this.f22801a.sendEmptyMessageDelayed(1, 1000L);
        }

        @Override // com.mbridge.msdk.splash.p391d.InterfaceC8125a
        /* renamed from: a */
        public final void mo27712a() {
            C8123d.this.m27682b(1);
        }

        @Override // com.mbridge.msdk.splash.p391d.InterfaceC8125a
        /* renamed from: a */
        public final void mo27717a(boolean z) {
            if (z) {
                C8123d.this.f22801a.removeMessages(1);
            }
        }

        @Override // com.mbridge.msdk.splash.p391d.InterfaceC8125a
        /* renamed from: a */
        public final void mo27718a(boolean z, String str) {
            try {
                if (C8123d.this.f22805e != null) {
                    if (TextUtils.isEmpty(str)) {
                        C8123d.this.f22805e.m27789b(C8123d.this.f22812l);
                        return;
                    }
                    CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(CampaignEx.campaignToJsonObject(C8123d.this.f22803c));
                    parseCampaignWithBackData.setClickURL(str);
                    if (z) {
                        String str2 = C8123d.this.f22810j;
                        if (parseCampaignWithBackData != null) {
                            try {
                                if (!TextUtils.isEmpty(str) && parseCampaignWithBackData.isMraid()) {
                                    new C7700p(C7535b.m25216d().m25238g()).m26122b(parseCampaignWithBackData.getRequestId(), parseCampaignWithBackData.getRequestIdNotice(), parseCampaignWithBackData.getId(), str2, str, parseCampaignWithBackData.isBidCampaign());
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    C8123d.this.m27703a(parseCampaignWithBackData);
                }
            } catch (Exception e3) {
                C7712aa.m26198d(C8123d.this.f22802b, e3.getMessage());
            }
        }

        @Override // com.mbridge.msdk.splash.p391d.InterfaceC8125a
        /* renamed from: a */
        public final void mo27714a(int i2, int i3) {
            if (i2 == 1) {
                C8123d.this.f22801a.removeMessages(1);
            }
            if (i2 == 2) {
                C8123d.this.f22813m = i3;
                C8123d.this.f22801a.removeMessages(1);
                C8123d.this.f22801a.sendEmptyMessageDelayed(1, 1000L);
            }
        }
    };

    /* renamed from: w */
    private InterfaceC7370h f22823w = new InterfaceC7370h() { // from class: com.mbridge.msdk.splash.c.d.4
        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onStartRedirection(Campaign campaign, String str) {
            C7716ae.m26233a(campaign, C8123d.this.f22804d);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onFinishRedirection(Campaign campaign, String str) {
            if (campaign == null) {
                return;
            }
            C7716ae.m26235b(campaign, C8123d.this.f22804d);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onRedirectionFailed(Campaign campaign, String str) {
            if (campaign == null) {
                return;
            }
            C7716ae.m26235b(campaign, C8123d.this.f22804d);
        }
    };

    /* renamed from: e */
    static /* synthetic */ int m27690e(C8123d c8123d) {
        int i2 = c8123d.f22813m;
        c8123d.f22813m = i2 - 1;
        return i2;
    }

    public C8123d(Context context, String str, String str2) {
        this.f22814n = "点击跳过|";
        this.f22815o = "点击跳过|";
        this.f22816p = "秒";
        this.f22817q = "秒后自动关闭";
        this.f22810j = str2;
        this.f22811k = str;
        this.f22812l = new MBridgeIds(str, str2);
        if (this.f22808h == null) {
            TextView textView = new TextView(context);
            this.f22808h = textView;
            textView.setGravity(1);
            this.f22808h.setTextIsSelectable(false);
            this.f22808h.setPadding(C7717af.m26267b(context, 5.0f), C7717af.m26267b(context, 5.0f), C7717af.m26267b(context, 5.0f), C7717af.m26267b(context, 5.0f));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f22808h.getLayoutParams();
            this.f22808h.setLayoutParams(layoutParams == null ? new RelativeLayout.LayoutParams(C7717af.m26267b(context, 100.0f), C7717af.m26267b(context, 50.0f)) : layoutParams);
            Context m25238g = C7535b.m25216d().m25238g();
            if (m25238g != null) {
                String m25227b = C7535b.m25216d().m25227b();
                int identifier = m25238g.getResources().getIdentifier("mbridge_splash_count_time_can_skip", "string", m25227b);
                int identifier2 = m25238g.getResources().getIdentifier("mbridge_splash_count_time_can_skip_not", "string", m25227b);
                int identifier3 = m25238g.getResources().getIdentifier("mbridge_splash_count_time_can_skip_s", "string", m25227b);
                this.f22815o = m25238g.getResources().getString(identifier);
                String string = m25238g.getResources().getString(identifier2);
                this.f22817q = string;
                this.f22814n = string;
                this.f22816p = m25238g.getResources().getString(identifier3);
                this.f22808h.setBackgroundResource(m25238g.getResources().getIdentifier("mbridge_splash_close_bg", "drawable", C7535b.m25216d().m25227b()));
                this.f22808h.setTextColor(m25238g.getResources().getColor(m25238g.getResources().getIdentifier("mbridge_splash_count_time_skip_text_color", "color", m25227b)));
            }
        }
    }

    /* renamed from: a */
    public final void m27705a(C8128d c8128d) {
        this.f22805e = c8128d;
    }

    /* renamed from: a */
    public final void m27701a(int i2) {
        this.f22813m = i2;
    }

    /* renamed from: a */
    public final void m27702a(ViewGroup viewGroup) {
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this.f22821u);
        }
        this.f22809i = viewGroup;
    }

    /* renamed from: a */
    public final InterfaceC8125a m27700a() {
        return this.f22822v;
    }

    /* renamed from: a */
    public final void m27704a(CampaignEx campaignEx, MBSplashView mBSplashView) {
        RelativeLayout.LayoutParams layoutParams;
        MBSplashView mBSplashView2;
        Context context;
        MBSplashWebview splashWebview;
        m27706a(this.f22807g);
        this.f22803c = campaignEx;
        this.f22804d = mBSplashView;
        C8139b splashSignalCommunicationImpl = mBSplashView.getSplashSignalCommunicationImpl();
        if (splashSignalCommunicationImpl == null) {
            splashSignalCommunicationImpl = new C8139b(mBSplashView.getContext(), this.f22811k, this.f22810j);
            ArrayList arrayList = new ArrayList();
            arrayList.add(campaignEx);
            splashSignalCommunicationImpl.m27821a(arrayList);
        }
        splashSignalCommunicationImpl.m27823b(this.f22813m);
        splashSignalCommunicationImpl.m27817a(this.f22807g ? 1 : 0);
        splashSignalCommunicationImpl.m27819a(this.f22822v);
        mBSplashView.setSplashSignalCommunicationImpl(splashSignalCommunicationImpl);
        boolean isHasMBTplMark = campaignEx.isHasMBTplMark();
        View view = this.f22809i;
        if (view == null) {
            if (isHasMBTplMark) {
                this.f22808h.setVisibility(8);
            }
            m27695h();
            m27678a(this.f22808h);
            mBSplashView.setCloseView(this.f22808h);
        } else {
            if (isHasMBTplMark) {
                view.setVisibility(8);
            }
            m27678a(this.f22809i);
            mBSplashView.setCloseView(this.f22809i);
        }
        mBSplashView.show();
        CampaignEx campaignEx2 = this.f22803c;
        if (campaignEx2 != null && campaignEx2.isActiveOm() && mBSplashView != null && (splashWebview = mBSplashView.getSplashWebview()) != null) {
            try {
                AdSession m23961a = C7312b.m23961a(C7535b.m25216d().m25238g(), splashWebview, splashWebview.getUrl(), this.f22803c);
                if (m23961a != null) {
                    splashWebview.setAdSession(m23961a);
                    m23961a.registerAdView(splashWebview);
                    m23961a.start();
                }
                C7712aa.m26192a("OMSDK", "adSession.start()");
            } catch (Throwable th) {
                C7712aa.m26192a("OMSDK", th.getMessage());
                CampaignEx campaignEx3 = this.f22803c;
                if (campaignEx3 != null) {
                    String requestId = campaignEx3.getRequestId();
                    String requestIdNotice = this.f22803c.getRequestIdNotice();
                    String id = this.f22803c.getId();
                    new C7700p(splashWebview.getContext()).m26120a(requestId, requestIdNotice, id, this.f22810j, "fetch OM failed, exception" + th.getMessage());
                }
            }
        }
        C8121b.m27624a(this.f22810j);
        C8121b.m27627b(this.f22803c.getImageUrl());
        this.f22801a.removeMessages(1);
        this.f22801a.sendEmptyMessageDelayed(1, 1000L);
        this.f22801a.sendEmptyMessageDelayed(2, 1000L);
        CampaignEx campaignEx4 = this.f22803c;
        if (campaignEx4 != null) {
            if ((campaignEx4.getPrivacyButtonTemplateVisibility() == 1) && (mBSplashView2 = this.f22804d) != null && mBSplashView2.getSplashWebview() != null && !this.f22804d.isDynamicView() && this.f22803c.isMraid() && (context = this.f22804d.getContext()) != null) {
                try {
                    int m26412a = C7745t.m26412a(context, "mbridge_splash_notice", "drawable");
                    int m26267b = C7717af.m26267b(context, 35.0f);
                    int m26267b2 = C7717af.m26267b(context, 9.0f);
                    ImageView imageView = new ImageView(context);
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(m26267b, m26267b);
                    layoutParams2.addRule(9);
                    layoutParams2.addRule(10);
                    layoutParams2.setMargins(m26267b2, m26267b2, m26267b2, m26267b2);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setBackgroundResource(m26412a);
                    C7717af.m26256a(3, imageView, this.f22803c, context, true, new InterfaceC7530a() { // from class: com.mbridge.msdk.splash.c.d.7
                        @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                        /* renamed from: a */
                        public final void mo24072a() {
                            C8123d.this.m27711f();
                        }

                        @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                        /* renamed from: b */
                        public final void mo24074b() {
                            C8123d.this.m27710e();
                        }

                        @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                        /* renamed from: a */
                        public final void mo24073a(String str) {
                            C8123d.this.m27710e();
                        }
                    });
                    this.f22804d.addView(imageView);
                } catch (Throwable th2) {
                    C7712aa.m26198d(this.f22802b, th2.getMessage());
                }
            }
        }
        if (!campaignEx.isMraid()) {
            CampaignEx campaignEx5 = this.f22803c;
            if (campaignEx5 != null) {
                campaignEx5.setCampaignUnitId(this.f22810j);
                C7532b.m25161a().m25178b(this.f22810j, 3);
                C7532b.m25161a().m25173a(this.f22810j, this.f22803c);
            }
            if (C7532b.m25161a().m25179b() && !this.f22804d.isDynamicView()) {
                C7532b.m25161a().m25172a(this.f22810j, new InterfaceC7530a() { // from class: com.mbridge.msdk.splash.c.d.6
                    @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                    /* renamed from: a */
                    public final void mo24072a() {
                        String str;
                        C8123d.this.m27711f();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (C7535b.m25216d().m25238g() != null) {
                                jSONObject.put("status", 1);
                            }
                            str = jSONObject.toString();
                        } catch (Throwable th3) {
                            C7712aa.m26196b(C8123d.this.f22802b, th3.getMessage(), th3);
                            str = "";
                        }
                        C7883g.m27078a().m27080a((WebView) C8123d.this.f22804d.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
                    }

                    @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                    /* renamed from: b */
                    public final void mo24074b() {
                        String str;
                        C8123d.this.m27710e();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (C7535b.m25216d().m25238g() != null) {
                                jSONObject.put("status", 2);
                            }
                            str = jSONObject.toString();
                        } catch (Throwable th3) {
                            C7712aa.m26196b(C8123d.this.f22802b, th3.getMessage(), th3);
                            str = "";
                        }
                        C7883g.m27078a().m27080a((WebView) C8123d.this.f22804d.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
                    }

                    @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                    /* renamed from: a */
                    public final void mo24073a(String str) {
                        String str2;
                        C8123d.this.m27710e();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (C7535b.m25216d().m25238g() != null) {
                                jSONObject.put("status", 2);
                            }
                            str2 = jSONObject.toString();
                        } catch (Throwable th3) {
                            C7712aa.m26196b(C8123d.this.f22802b, th3.getMessage(), th3);
                            str2 = "";
                        }
                        C7883g.m27078a().m27080a((WebView) C8123d.this.f22804d.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
                    }
                });
                FeedBackButton m25177b = C7532b.m25161a().m25177b(this.f22810j);
                if (m25177b != null) {
                    try {
                        layoutParams = (RelativeLayout.LayoutParams) m25177b.getLayoutParams();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        layoutParams = null;
                    }
                    if (layoutParams == null) {
                        layoutParams = new RelativeLayout.LayoutParams(C7532b.f20156a, C7532b.f20157b);
                    }
                    layoutParams.topMargin = C7717af.m26267b(C7535b.m25216d().m25238g(), 10.0f);
                    layoutParams.leftMargin = C7717af.m26267b(C7535b.m25216d().m25238g(), 10.0f);
                    ViewGroup viewGroup = (ViewGroup) m25177b.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(m25177b);
                    }
                    this.f22804d.addView(m25177b, layoutParams);
                }
            }
        }
        C7361b.m24531a(C7535b.m25216d().m25238g(), this.f22803c.getMaitve(), this.f22803c.getMaitve_src());
        try {
            BitmapDrawable m25217a = C7535b.m25216d().m25217a(this.f22810j, this.f22803c.getAdType());
            if (m25217a != null) {
                if (this.f22820t == null) {
                    this.f22820t = new ImageView(C7535b.m25216d().m25238g());
                }
                if (this.f22820t.getVisibility() != 0) {
                    this.f22820t.setVisibility(0);
                }
                C7717af.m26247a(this.f22820t, m25217a, mBSplashView.getResources().getDisplayMetrics());
                if (this.f22820t.getParent() == null) {
                    mBSplashView.addView(this.f22820t, new ViewGroup.LayoutParams(-1, -1));
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* renamed from: b */
    public final String m27707b() {
        CampaignEx campaignEx = this.f22803c;
        return (campaignEx == null || campaignEx.getRequestId() == null) ? "" : this.f22803c.getRequestId();
    }

    /* renamed from: c */
    public final String m27708c() {
        ArrayList arrayList = new ArrayList();
        CampaignEx campaignEx = this.f22803c;
        if (campaignEx != null) {
            arrayList.add(campaignEx);
        }
        return C7609b.m25670a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public synchronized void m27693g() {
        MBSplashView mBSplashView;
        if (this.f22803c == null) {
            return;
        }
        boolean z = true;
        this.f22818r = true;
        if (this.f22805e != null && (mBSplashView = this.f22804d) != null) {
            if (mBSplashView.getContext() != null && (this.f22804d.getContext() instanceof Activity) && ((Activity) this.f22804d.getContext()).isFinishing()) {
                this.f22805e.m27788a(this.f22812l, "Activity is finishing");
                return;
            } else if (this.f22804d.isShown()) {
                this.f22805e.m27784a(this.f22812l);
            } else {
                this.f22805e.m27788a(this.f22812l, "SplashView or container is not visibility");
            }
        }
        if (!this.f22803c.isReport()) {
            if (!this.f22804d.isDynamicView()) {
                CampaignEx campaignEx = this.f22803c;
                if (campaignEx.isHasMBTplMark()) {
                    z = false;
                } else {
                    m27687c(campaignEx, C7535b.m25216d().m25238g(), this.f22810j);
                    campaignEx.setReport(true);
                    C7608d.m25660a(this.f22810j, campaignEx, "splash");
                }
                if (z) {
                    m27683b(campaignEx, C7535b.m25216d().m25238g(), this.f22810j);
                    m27679a(campaignEx, C7535b.m25216d().m25238g(), this.f22810j);
                }
            } else {
                CampaignEx campaignEx2 = this.f22803c;
                m27683b(campaignEx2, C7535b.m25216d().m25238g(), this.f22810j);
                m27687c(campaignEx2, C7535b.m25216d().m25238g(), this.f22810j);
                m27679a(campaignEx2, C7535b.m25216d().m25238g(), this.f22810j);
                campaignEx2.setReport(true);
                C7608d.m25660a(this.f22810j, campaignEx2, "splash");
            }
            Context m25238g = C7535b.m25216d().m25238g();
            CampaignEx campaignEx3 = this.f22803c;
            String str = this.f22810j;
            if (campaignEx3 != null) {
                try {
                    if (campaignEx3.isMraid()) {
                        C7601n c7601n = new C7601n();
                        c7601n.m25634n(campaignEx3.getRequestId());
                        c7601n.m25638p(campaignEx3.getRequestIdNotice());
                        c7601n.m25642r(campaignEx3.getId());
                        c7601n.m25606b(campaignEx3.isMraid() ? C7601n.f20431a : C7601n.f20432b);
                        C7698n.m26102a(c7601n, m25238g.getApplicationContext(), str);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m27706a(boolean z) {
        this.f22807g = z;
        if (z) {
            this.f22814n = this.f22815o;
        } else {
            this.f22814n = this.f22817q;
        }
    }

    /* renamed from: a */
    public final void m27703a(CampaignEx campaignEx) {
        if (this.f22806f == null) {
            C7357a c7357a = new C7357a(C7535b.m25216d().m25238g(), this.f22810j);
            this.f22806f = c7357a;
            c7357a.m24482a(this.f22823w);
        }
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.f22810j);
            this.f22806f.m24483a(campaignEx);
        } else {
            this.f22806f.m24483a(this.f22803c);
        }
        if (!this.f22803c.isReportClick()) {
            this.f22803c.setReportClick(true);
            C8129a.m27790a(C7535b.m25216d().m25238g(), campaignEx);
        }
        C8128d c8128d = this.f22805e;
        if (c8128d != null) {
            c8128d.m27789b(this.f22812l);
            m27682b(3);
        }
    }

    /* renamed from: h */
    private void m27695h() {
        String str;
        if (this.f22807g) {
            str = this.f22815o + this.f22813m + this.f22816p;
        } else {
            str = this.f22813m + this.f22817q;
        }
        this.f22808h.setText(str);
    }

    /* renamed from: a */
    private void m27678a(View view) {
        if (view != null) {
            view.setOnClickListener(this.f22821u);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m27682b(int i2) {
        C8117b c8117b;
        MBSplashWebview splashWebview;
        MBSplashView mBSplashView;
        C8128d c8128d = this.f22805e;
        if (c8128d != null) {
            c8128d.m27785a(this.f22812l, i2);
            this.f22805e = null;
            C8129a.m27797a(this.f22810j, this.f22803c);
        }
        ImageView imageView = this.f22820t;
        if (imageView != null && imageView.getParent() != null && (mBSplashView = this.f22804d) != null) {
            mBSplashView.removeView(this.f22820t);
            this.f22820t.setVisibility(8);
        }
        this.f22818r = false;
        if (this.f22803c != null) {
            c8117b = C8117b.m27559a().m27564b(this.f22810j).m27567d(this.f22803c.getRequestId()).m27570g(this.f22803c.getRequestIdNotice()).m27566c(this.f22803c.getId()).m27568e(this.f22803c.getCreativeId() + "").m27561a(this.f22803c.isBidCampaign());
        } else {
            c8117b = null;
        }
        C8129a.m27796a(c8117b, this.f22810j, i2);
        MBSplashView mBSplashView2 = this.f22804d;
        if (mBSplashView2 != null && (splashWebview = mBSplashView2.getSplashWebview()) != null) {
            splashWebview.finishAdSession();
        }
        Handler handler = this.f22801a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* renamed from: a */
    private void m27679a(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                List<String> pv_urls = campaignEx.getPv_urls();
                if (pv_urls == null || pv_urls.size() <= 0) {
                    return;
                }
                Iterator<String> it = pv_urls.iterator();
                while (it.hasNext()) {
                    C7357a.m24457a(context, campaignEx, str, it.next(), false, true);
                }
            } catch (Throwable th) {
                C7712aa.m26198d(this.f22802b, th.getMessage());
            }
        }
    }

    /* renamed from: b */
    private void m27683b(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(campaignEx.getOnlyImpressionURL())) {
                    return;
                }
                C7357a.m24458a(context, campaignEx, str, campaignEx.getOnlyImpressionURL(), false, true, C7358a.f19153h);
            } catch (Throwable th) {
                C7712aa.m26198d(this.f22802b, th.getMessage());
            }
        }
    }

    /* renamed from: c */
    private void m27687c(final CampaignEx campaignEx, final Context context, String str) {
        C7535b.m25216d().m25221a(context);
        if (!TextUtils.isEmpty(campaignEx.getImpressionURL())) {
            new Thread(new Runnable() { // from class: com.mbridge.msdk.splash.c.d.5
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C7549k.m25353a(C7546h.m25341a(context)).m25359b(campaignEx.getId());
                    } catch (Exception unused) {
                        C7712aa.m26198d(C8123d.this.f22802b, "campain can't insert db");
                    }
                }
            }).start();
            C7357a.m24458a(context, campaignEx, str, campaignEx.getImpressionURL(), false, true, C7358a.f19152g);
        }
        if (TextUtils.isEmpty(str) || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m25544p() == null) {
            return;
        }
        C7357a.m24459a(context, campaignEx, str, campaignEx.getNativeVideoTracking().m25544p(), false, false);
    }

    /* renamed from: d */
    public final void m27709d() {
        if (this.f22805e != null) {
            this.f22805e = null;
        }
        if (this.f22822v != null) {
            this.f22822v = null;
        }
        if (this.f22821u != null) {
            this.f22821u = null;
        }
        MBSplashView mBSplashView = this.f22804d;
        if (mBSplashView != null) {
            mBSplashView.destroy();
        }
        C7532b.m25161a().m25180c(this.f22810j);
    }

    /* renamed from: e */
    public final void m27710e() {
        MBSplashView mBSplashView;
        Handler handler;
        this.f22819s = true;
        if (this.f22804d != null && this.f22813m > 0 && (handler = this.f22801a) != null) {
            handler.removeMessages(1);
            this.f22801a.sendEmptyMessageDelayed(1, 1000L);
        }
        if (C7532b.f20158c || (mBSplashView = this.f22804d) == null) {
            return;
        }
        mBSplashView.onResume();
        MBSplashWebview splashWebview = this.f22804d.getSplashWebview();
        if (splashWebview == null || splashWebview.isDestoryed()) {
            return;
        }
        C8140c.m27838a(splashWebview, "onSystemPause", "");
    }

    /* renamed from: f */
    public final void m27711f() {
        Handler handler;
        this.f22819s = false;
        if (this.f22804d != null && this.f22813m > 0 && (handler = this.f22801a) != null) {
            handler.removeMessages(1);
        }
        MBSplashView mBSplashView = this.f22804d;
        if (mBSplashView != null) {
            mBSplashView.onPause();
            MBSplashWebview splashWebview = this.f22804d.getSplashWebview();
            if (splashWebview == null || splashWebview.isDestoryed()) {
                return;
            }
            C8140c.m27838a(splashWebview, "onSystemPause", "");
        }
    }

    /* renamed from: b */
    static /* synthetic */ void m27684b(C8123d c8123d, int i2) {
        MBSplashView mBSplashView = c8123d.f22804d;
        if (mBSplashView != null) {
            mBSplashView.updateCountdown(i2);
            if (c8123d.f22804d.getSplashSignalCommunicationImpl() != null) {
                c8123d.f22804d.getSplashSignalCommunicationImpl().m27825c(i2);
            }
        }
        if (i2 < 0) {
            c8123d.f22813m = i2;
            return;
        }
        C8128d c8128d = c8123d.f22805e;
        if (c8128d != null) {
            c8128d.m27787a(c8123d.f22812l, i2 * 1000);
        }
        if (c8123d.f22809i == null) {
            c8123d.m27695h();
        }
    }
}
