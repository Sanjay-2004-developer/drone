package com.mbridge.msdk.mbbanner.common.p365c;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.iab.omid.library.mmadbridge.ScriptInjector;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.p315a.C7358a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7750y;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.mbbanner.common.bridge.C7803a;
import com.mbridge.msdk.mbbanner.common.p363a.C7788a;
import com.mbridge.msdk.mbbanner.common.p364b.C7797f;
import com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7792a;
import com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7794c;
import com.mbridge.msdk.mbbanner.common.p366d.C7807a;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbanner.view.C7811a;
import com.mbridge.msdk.mbbanner.view.MBBannerWebView;
import com.mbridge.msdk.mbsignalcommon.communication.C7868b;
import com.mbridge.msdk.mbsignalcommon.mraid.C7870a;
import com.mbridge.msdk.mbsignalcommon.mraid.C7872c;
import com.mbridge.msdk.mbsignalcommon.p379b.C7858b;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.p304a.C7312b;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7356h;
import com.mbridge.msdk.videocommon.download.C8529h;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.MBAdChoice;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: BannerShowManager.java */
/* renamed from: com.mbridge.msdk.mbbanner.common.c.c */
/* loaded from: classes3.dex */
public final class C7806c {

    /* renamed from: A */
    private float f21524A;

    /* renamed from: a */
    C7357a f21528a;

    /* renamed from: b */
    private InterfaceC7794c f21529b;

    /* renamed from: c */
    private boolean f21530c;

    /* renamed from: d */
    private CampaignEx f21531d;

    /* renamed from: e */
    private final MBBannerView f21532e;

    /* renamed from: f */
    private ImageView f21533f;

    /* renamed from: g */
    private MBBannerWebView f21534g;

    /* renamed from: h */
    private ImageView f21535h;

    /* renamed from: i */
    private ImageView f21536i;

    /* renamed from: j */
    private boolean f21537j;

    /* renamed from: k */
    private boolean f21538k;

    /* renamed from: l */
    private boolean f21539l;

    /* renamed from: m */
    private boolean f21540m;

    /* renamed from: n */
    private boolean f21541n;

    /* renamed from: o */
    private boolean f21542o;

    /* renamed from: p */
    private boolean f21543p;

    /* renamed from: q */
    private final String f21544q;

    /* renamed from: r */
    private final String f21545r;

    /* renamed from: s */
    private List<CampaignEx> f21546s;

    /* renamed from: t */
    private int f21547t;

    /* renamed from: v */
    private C7803a f21549v;

    /* renamed from: w */
    private AdSession f21550w;

    /* renamed from: z */
    private float f21553z;

    /* renamed from: u */
    private final long f21548u = MBInterstitialActivity.WEB_LOAD_TIME;

    /* renamed from: x */
    private final Handler f21551x = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.mbbanner.common.c.c.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            try {
                if (C7806c.this.f21550w != null) {
                    AdEvents.createAdEvents(C7806c.this.f21550w).impressionOccurred();
                    C7806c.this.f21550w.finish();
                    C7806c.this.f21550w = null;
                }
            } catch (Throwable th) {
                C7712aa.m26192a("BannerShowManager", th.getMessage());
            }
        }
    };

    /* renamed from: y */
    private final AbstractRunnableC7625a f21552y = new AbstractRunnableC7625a() { // from class: com.mbridge.msdk.mbbanner.common.c.c.6
        @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
        /* renamed from: b */
        public final void mo24573b() {
        }

        @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
        /* renamed from: a */
        public final void mo24570a() {
            C7806c.this.m26749a("banner render failed because render is timeout");
        }
    };

    /* renamed from: B */
    private final View.OnClickListener f21525B = new View.OnClickListener() { // from class: com.mbridge.msdk.mbbanner.common.c.c.7
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (C7806c.this.f21543p) {
                C7806c.m26760c(C7806c.this);
            }
        }
    };

    /* renamed from: C */
    private InterfaceC7792a f21526C = new InterfaceC7792a() { // from class: com.mbridge.msdk.mbbanner.common.c.c.8
        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7792a
        /* renamed from: a */
        public final void mo26695a(int i2) {
            if (i2 != 2) {
                C7806c.this.m26767f();
            } else {
                C7806c.m26763d(C7806c.this);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7792a
        /* renamed from: a */
        public final void mo26697a(String str) {
            C7806c.m26760c(C7806c.this);
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7792a
        /* renamed from: a */
        public final void mo26694a() {
            C7806c.m26760c(C7806c.this);
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7792a
        /* renamed from: b */
        public final void mo26700b(int i2) {
            if (i2 == 1) {
                C7806c.this.m26762d();
                C7806c.this.m26750a("", 1);
            } else {
                C7806c.this.m26758c();
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7792a
        /* renamed from: a */
        public final void mo26696a(CampaignEx campaignEx) {
            C7806c.this.m26783a(campaignEx);
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7792a
        /* renamed from: a */
        public final void mo26698a(boolean z) {
            if (C7806c.this.f21529b != null) {
                C7806c.this.f21542o = z;
                if (z) {
                    C7806c.this.f21529b.mo26660c();
                } else {
                    C7806c.this.f21529b.mo26661d();
                }
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7792a
        /* renamed from: a */
        public final void mo26699a(boolean z, String str) {
            try {
                if (C7806c.this.f21529b != null) {
                    if (TextUtils.isEmpty(str)) {
                        C7806c.this.f21529b.mo26655a();
                        C7806c.this.f21529b.mo26659b();
                        return;
                    }
                    CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(CampaignEx.campaignToJsonObject(C7806c.this.f21531d));
                    parseCampaignWithBackData.setClickURL(str);
                    if (z) {
                        String str2 = C7806c.this.f21544q;
                        if (parseCampaignWithBackData != null) {
                            try {
                                if (!TextUtils.isEmpty(str)) {
                                    new C7700p(C7535b.m25216d().m25238g()).m26122b(parseCampaignWithBackData.getRequestId(), parseCampaignWithBackData.getRequestIdNotice(), parseCampaignWithBackData.getId(), str2, str, parseCampaignWithBackData.isBidCampaign());
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    C7806c.this.m26783a(parseCampaignWithBackData);
                }
            } catch (Exception e3) {
                C7712aa.m26198d("BannerShowManager", e3.getMessage());
            }
        }
    };

    /* renamed from: D */
    private C7858b f21527D = new C7858b() { // from class: com.mbridge.msdk.mbbanner.common.c.c.4
        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24038a(WebView webView, String str) {
            C7806c.this.f21539l = true;
            C7712aa.m26198d("BannerCallJS", "fireOnSignalCommunication");
            C7883g.m27078a().m27079a(webView);
            C7806c.this.f21541n = true;
            if (C7806c.this.f21531d == null || C7806c.this.f21531d.isHasMBTplMark()) {
                return;
            }
            C7806c.this.m26762d();
            C7806c.this.m26750a("", 1);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24036a(WebView webView, int i2, String str, String str2) {
            C7806c.this.m26749a(str);
            C7806c.this.m26750a(str, 2);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo26789a(WebView webView) {
            C7806c.this.m26758c();
        }
    };

    public C7806c(MBBannerView mBBannerView, InterfaceC7794c interfaceC7794c, String str, String str2, boolean z, C7356h c7356h) {
        this.f21530c = z;
        this.f21532e = mBBannerView;
        this.f21544q = str2;
        this.f21545r = str;
        this.f21529b = new C7797f(interfaceC7794c, c7356h);
    }

    /* renamed from: a */
    public final void m26786a(boolean z, int i2) {
        this.f21547t = i2;
        if (i2 == 0) {
            C7356h m24399e = C7354f.m24384a().m24399e(C7535b.m25216d().m25239h(), this.f21544q);
            if (m24399e == null) {
                return;
            } else {
                z = m24399e.m24431d() == 1;
            }
        }
        this.f21530c = z;
    }

    /* renamed from: a */
    public final void m26785a(boolean z) {
        this.f21530c = z;
    }

    /* renamed from: b */
    private boolean m26755b() {
        String m26753b = m26753b(this.f21531d);
        if (TextUtils.isEmpty(m26753b)) {
            return false;
        }
        if (this.f21532e != null) {
            if (this.f21534g == null) {
                try {
                    MBBannerWebView mBBannerWebView = new MBBannerWebView(C7535b.m25216d().m25238g());
                    this.f21534g = mBBannerWebView;
                    mBBannerWebView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    this.f21534g.setWebViewClient(new C7811a(this.f21544q, this.f21546s, this.f21526C));
                } catch (Throwable unused) {
                    m26750a("banner show failed because WebView is not available and try to show default", 1);
                    return false;
                }
            }
            ImageView imageView = this.f21533f;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (this.f21534g.getVisibility() != 0) {
                this.f21534g.setVisibility(0);
            }
            if (this.f21534g.getParent() == null) {
                this.f21532e.addView(this.f21534g);
            }
            m26764d(this.f21531d.isMraid());
            if (this.f21531d.isMraid()) {
                m26769g();
            }
            this.f21531d.setCampaignUnitId(this.f21544q);
            C7532b.m25161a().m25173a(this.f21544q, this.f21531d);
            m26767f();
            C7803a c7803a = new C7803a(this.f21532e.getContext(), this.f21545r, this.f21544q);
            this.f21549v = c7803a;
            c7803a.m26716a(this.f21546s);
            this.f21549v.m26715a(this.f21526C);
            this.f21549v.m26714a(this.f21547t);
            this.f21534g.setWebViewListener(this.f21527D);
            this.f21534g.setObject(this.f21549v);
            if (!m26753b.startsWith(C7198a.h.f17585b)) {
                if (this.f21531d.isActiveOm()) {
                    m26753b = C7312b.m23970c(m26753b);
                }
                this.f21534g.loadDataWithBaseURL(this.f21531d.getBannerUrl(), m26753b, "text/html", C7199b.f17716L, null);
            } else {
                this.f21534g.loadUrl(m26753b);
            }
        } else {
            m26750a("banner render failed because banner view is null", 2);
            m26749a("banner show failed because banner view is exception");
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m26758c() {
        if (this.f21532e != null) {
            MBBannerWebView mBBannerWebView = this.f21534g;
            if (mBBannerWebView != null && mBBannerWebView.getParent() != null) {
                this.f21532e.removeView(this.f21534g);
            }
            if (this.f21533f == null) {
                ImageView imageView = new ImageView(C7535b.m25216d().m25238g());
                this.f21533f = imageView;
                imageView.setOnTouchListener(new View.OnTouchListener() { // from class: com.mbridge.msdk.mbbanner.common.c.c.9
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        C7806c.this.f21553z = motionEvent.getRawX();
                        C7806c.this.f21524A = motionEvent.getRawY();
                        C7712aa.m26198d("BannerShowManager", C7806c.this.f21553z + "  " + C7806c.this.f21524A);
                        return false;
                    }
                });
                this.f21533f.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.mbbanner.common.c.c.10
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C7806c.this.m26783a(BannerUtils.managerCampaignEX(C7868b.m27034a(C7806c.this.f21553z, C7806c.this.f21524A), C7806c.this.f21531d));
                    }
                });
            }
            String imageUrl = this.f21531d.getImageUrl();
            if (!TextUtils.isEmpty(imageUrl)) {
                C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(imageUrl, new InterfaceC7618c() { // from class: com.mbridge.msdk.mbbanner.common.c.c.11
                    @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                    public final void onSuccessLoad(Bitmap bitmap, String str) {
                        if (C7806c.this.f21533f != null) {
                            C7806c.this.f21533f.setImageBitmap(bitmap);
                        }
                        C7806c.this.f21539l = true;
                        C7806c.m26777n(C7806c.this);
                        C7806c.this.m26767f();
                        C7806c.this.m26769g();
                        if (C7806c.this.f21543p) {
                            return;
                        }
                        C7806c.this.m26762d();
                    }

                    @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                    public final void onFailedLoad(String str, String str2) {
                        C7806c.this.m26749a("banner show failed because banner default view is exception");
                    }
                });
                return;
            } else {
                m26749a("banner show failed because campain is exception");
                return;
            }
        }
        m26749a("banner show failed because banner view is exception");
    }

    /* renamed from: b */
    private String m26753b(CampaignEx campaignEx) {
        String str;
        if (campaignEx == null) {
            return "";
        }
        String m28944b = C8529h.m28940a().m28944b(campaignEx.getBannerUrl());
        if (TextUtils.isEmpty(m28944b)) {
            String bannerHtml = campaignEx.getBannerHtml();
            if (campaignEx.isActiveOm()) {
                try {
                    File file = new File(bannerHtml);
                    str = ScriptInjector.injectScriptContentIntoHtml(MBridgeConstans.OMID_JS_SERVICE_CONTENT, file.exists() ? C7750y.m26475a(file) : "");
                } catch (Exception unused) {
                    File file2 = new File(bannerHtml);
                    if (file2.exists() && file2.isFile() && file2.canRead()) {
                        str = "file:////" + bannerHtml;
                    }
                }
                return str;
            }
            File file3 = new File(bannerHtml);
            if (file3.exists() && file3.isFile() && file3.canRead()) {
                str = "file:////" + bannerHtml;
                return str;
            }
            return bannerHtml;
        }
        return ScriptInjector.injectScriptContentIntoHtml(MBridgeConstans.OMID_JS_SERVICE_CONTENT, m28944b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26749a(String str) {
        if (this.f21531d == null || m26766e()) {
            return;
        }
        this.f21551x.removeCallbacks(this.f21552y);
        InterfaceC7794c interfaceC7794c = this.f21529b;
        if (interfaceC7794c != null) {
            interfaceC7794c.mo26657a(str);
        }
        C7701q.m26150b(C7535b.m25216d().m25238g(), this.f21531d, this.f21544q, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x020e  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m26762d() {
        /*
            Method dump skipped, instructions count: 1037
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbbanner.common.p365c.C7806c.m26762d():void");
    }

    /* renamed from: e */
    private synchronized boolean m26766e() {
        boolean isReport;
        isReport = this.f21531d.isReport();
        if (!isReport) {
            this.f21531d.setReport(true);
        }
        return isReport;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m26767f() {
        ImageView imageView;
        if (!this.f21530c || (imageView = this.f21535h) == null) {
            return;
        }
        if (imageView.getVisibility() != 0) {
            this.f21535h.setVisibility(0);
            this.f21535h.setOnClickListener(this.f21525B);
        }
        if (this.f21535h.getParent() != null || this.f21532e == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C7717af.m26267b(C7535b.m25216d().m25238g(), 12.0f), C7717af.m26267b(C7535b.m25216d().m25238g(), 12.0f));
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        this.f21532e.addView(this.f21535h, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m26769g() {
        if (this.f21532e == null) {
            return;
        }
        CampaignEx campaignEx = this.f21531d;
        if (campaignEx != null) {
            if (!(campaignEx.getPrivacyButtonTemplateVisibility() == 1)) {
                return;
            }
        }
        MBAdChoice mBAdChoice = new MBAdChoice(C7535b.m25216d().m25238g());
        mBAdChoice.setCampaign(this.f21531d);
        mBAdChoice.setFeedbackDialogEventListener(new InterfaceC7530a() { // from class: com.mbridge.msdk.mbbanner.common.c.c.13
            @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
            /* renamed from: a */
            public final void mo24072a() {
                String str;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (C7535b.m25216d().m25238g() != null) {
                        jSONObject.put("status", 1);
                    }
                    str = jSONObject.toString();
                } catch (Throwable th) {
                    C7712aa.m26196b("BannerShowManager", th.getMessage(), th);
                    str = "";
                }
                C7883g.m27078a().m27080a((WebView) C7806c.this.f21534g, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
            }

            @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
            /* renamed from: b */
            public final void mo24074b() {
                String str;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (C7535b.m25216d().m25238g() != null) {
                        jSONObject.put("status", 2);
                    }
                    str = jSONObject.toString();
                } catch (Throwable th) {
                    C7712aa.m26196b("BannerShowManager", th.getMessage(), th);
                    str = "";
                }
                C7883g.m27078a().m27080a((WebView) C7806c.this.f21534g, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
            }

            @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
            /* renamed from: a */
            public final void mo24073a(String str) {
                String str2;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (C7535b.m25216d().m25238g() != null) {
                        jSONObject.put("status", 1);
                    }
                    str2 = jSONObject.toString();
                } catch (Throwable th) {
                    C7712aa.m26196b("BannerShowManager", th.getMessage(), th);
                    str2 = "";
                }
                C7883g.m27078a().m27080a((WebView) C7806c.this.f21534g, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
            }
        });
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C7717af.m26267b(C7535b.m25216d().m25238g(), 6.0f), C7717af.m26267b(C7535b.m25216d().m25238g(), 6.0f));
        layoutParams.addRule(11);
        layoutParams.addRule(12);
        this.f21532e.addView(mBAdChoice, layoutParams);
    }

    /* renamed from: a */
    public final void m26781a() {
        AdSession adSession = this.f21550w;
        if (adSession != null) {
            adSession.finish();
            this.f21550w = null;
        }
        if (this.f21529b != null) {
            this.f21529b = null;
        }
        MBBannerWebView mBBannerWebView = this.f21534g;
        if (mBBannerWebView != null) {
            mBBannerWebView.setWebViewListener(null);
        }
        if (this.f21527D != null) {
            this.f21527D = null;
        }
        ImageView imageView = this.f21535h;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
        ImageView imageView2 = this.f21533f;
        if (imageView2 != null) {
            imageView2.setOnClickListener(null);
        }
        MBBannerView mBBannerView = this.f21532e;
        if (mBBannerView != null) {
            mBBannerView.removeAllViews();
        }
        MBBannerWebView mBBannerWebView2 = this.f21534g;
        if (mBBannerWebView2 != null) {
            mBBannerWebView2.release();
        }
        C7803a c7803a = this.f21549v;
        if (c7803a != null) {
            c7803a.m26713a();
        }
        if (this.f21526C != null) {
            this.f21526C = null;
        }
        C7532b.m25161a().m25180c(this.f21544q);
    }

    /* renamed from: b */
    public final void m26787b(boolean z) {
        this.f21537j = z;
        m26762d();
        if (z) {
            return;
        }
        CampaignEx campaignEx = this.f21531d;
        String str = this.f21544q;
        if (campaignEx != null) {
            String m27054a = C7872c.m27054a(campaignEx.getId());
            if (TextUtils.isEmpty(m27054a)) {
                return;
            }
            new C7700p(C7535b.m25216d().m25238g()).m26121a(campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), str, m27054a, campaignEx.isBidCampaign());
            C7872c.m27055b(campaignEx.getId());
        }
    }

    /* renamed from: c */
    public final void m26788c(boolean z) {
        this.f21538k = z;
        m26762d();
    }

    /* renamed from: a */
    private void m26746a(CampaignEx campaignEx, Context context, String str) {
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
                C7712aa.m26198d("BannerShowManager", th.getMessage());
            }
        }
    }

    /* renamed from: b */
    private void m26754b(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(campaignEx.getOnlyImpressionURL())) {
                    return;
                }
                C7357a.m24458a(context, campaignEx, str, campaignEx.getOnlyImpressionURL(), false, true, C7358a.f19153h);
            } catch (Throwable th) {
                C7712aa.m26198d("BannerShowManager", th.getMessage());
            }
        }
    }

    /* renamed from: c */
    private void m26759c(final CampaignEx campaignEx, final Context context, String str) {
        if (!TextUtils.isEmpty(campaignEx.getImpressionURL())) {
            new Thread(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.c.c.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C7549k.m25353a(C7546h.m25341a(context)).m25359b(campaignEx.getId());
                    } catch (Exception e2) {
                        C7712aa.m26198d("BannerShowManager", e2.getMessage());
                    }
                }
            }).start();
            C7357a.m24458a(context, campaignEx, str, campaignEx.getImpressionURL(), false, true, C7358a.f19152g);
        }
        if (TextUtils.isEmpty(str) || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m25544p() == null) {
            return;
        }
        C7697m.m26065a().m26083a("2000141", campaignEx, new HashMap());
        C7357a.m24459a(context, campaignEx, str, campaignEx.getNativeVideoTracking().m25544p(), false, false);
    }

    /* renamed from: a */
    public final void m26783a(CampaignEx campaignEx) {
        if (this.f21543p) {
            if (this.f21528a == null) {
                this.f21528a = new C7357a(C7535b.m25216d().m25238g(), this.f21544q);
            }
            this.f21528a.m24486a(new NativeListener.TrackingExListener() { // from class: com.mbridge.msdk.mbbanner.common.c.c.3
                @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                public final void onDismissLoading(Campaign campaign) {
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                public final void onDownloadFinish(Campaign campaign) {
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                public final void onDownloadProgress(int i2) {
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                public final void onDownloadStart(Campaign campaign) {
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                public final boolean onInterceptDefaultLoadingDialog() {
                    return false;
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                public final void onShowLoading(Campaign campaign) {
                }

                @Override // com.mbridge.msdk.out.BaseTrackingListener
                public final void onStartRedirection(Campaign campaign, String str) {
                    C7716ae.m26233a(campaign, C7806c.this.f21532e);
                }

                @Override // com.mbridge.msdk.out.BaseTrackingListener
                public final void onFinishRedirection(Campaign campaign, String str) {
                    C7716ae.m26235b(campaign, C7806c.this.f21532e);
                }

                @Override // com.mbridge.msdk.out.BaseTrackingListener
                public final void onRedirectionFailed(Campaign campaign, String str) {
                    C7716ae.m26235b(campaign, C7806c.this.f21532e);
                }

                @Override // com.mbridge.msdk.out.NativeListener.TrackingExListener
                public final void onLeaveApp() {
                    if (C7806c.this.f21529b != null) {
                        C7806c.this.f21529b.mo26659b();
                    }
                }
            });
            campaignEx.setCampaignUnitId(this.f21544q);
            this.f21528a.m24483a(campaignEx);
            if (!this.f21531d.isReportClick()) {
                this.f21531d.setReportClick(true);
                Context m25238g = C7535b.m25216d().m25238g();
                if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().m25536l() != null) {
                    C7697m.m26065a().m26083a("2000142", campaignEx, new HashMap());
                    C7357a.m24459a(m25238g, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m25536l(), false, false);
                }
            }
            InterfaceC7794c interfaceC7794c = this.f21529b;
            if (interfaceC7794c != null) {
                interfaceC7794c.mo26655a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26750a(String str, int i2) {
        if (this.f21531d != null) {
            C7807a.m26790a(C7788a.m26667a().m26673c(this.f21531d.getId()).m26671b(this.f21544q).m26675e(this.f21531d.getRequestId()).m26674d(this.f21531d.getRequestIdNotice()).m26677g(str).m26668a(i2).m26670a(this.f21531d.isBidCampaign()), this.f21544q);
        }
    }

    /* renamed from: a */
    public final void m26782a(int i2, int i3, int i4, int i5) {
        if (i2 == i4 && i3 == i5) {
            return;
        }
        MBBannerWebView mBBannerWebView = this.f21534g;
        C7712aa.m26198d("BannerCallJS", "fireOnBannerViewSizeChange");
        try {
            C7870a.m27039a().m27043a(mBBannerWebView, i2, i3);
        } catch (Throwable th) {
            C7712aa.m26196b("BannerCallJS", "fireOnBannerViewSizeChange", th);
        }
    }

    /* renamed from: d */
    private void m26764d(boolean z) {
        if (this.f21532e != null) {
            FeedBackButton m25177b = C7532b.m25161a().m25177b(this.f21544q);
            if (C7532b.m25161a().m25179b() && z && m25177b != null) {
                ViewGroup viewGroup = (ViewGroup) m25177b.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(m25177b);
                }
                m25177b.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) m25177b.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new RelativeLayout.LayoutParams(C7532b.f20156a, C7532b.f20157b);
                }
                layoutParams.addRule(12);
                m25177b.setLayoutParams(layoutParams);
                this.f21532e.addView(m25177b);
            }
            C7532b.m25161a().m25172a(this.f21544q, new InterfaceC7530a() { // from class: com.mbridge.msdk.mbbanner.common.c.c.5
                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24072a() {
                    String str;
                    C7806c.this.f21532e.onPause();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C7535b.m25216d().m25238g() != null) {
                            jSONObject.put("status", 1);
                        }
                        str = jSONObject.toString();
                    } catch (Throwable th) {
                        C7712aa.m26196b("BannerShowManager", th.getMessage(), th);
                        str = "";
                    }
                    C7883g.m27078a().m27080a((WebView) C7806c.this.f21534g, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: b */
                public final void mo24074b() {
                    String str;
                    C7806c.this.f21532e.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C7535b.m25216d().m25238g() != null) {
                            jSONObject.put("status", 2);
                        }
                        str = jSONObject.toString();
                    } catch (Throwable th) {
                        C7712aa.m26196b("BannerShowManager", th.getMessage(), th);
                        str = "";
                    }
                    C7883g.m27078a().m27080a((WebView) C7806c.this.f21534g, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24073a(String str) {
                    String str2;
                    C7806c.this.f21532e.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C7535b.m25216d().m25238g() != null) {
                            jSONObject.put("status", 2);
                        }
                        str2 = jSONObject.toString();
                    } catch (Throwable th) {
                        C7712aa.m26196b("BannerShowManager", th.getMessage(), th);
                        str2 = "";
                    }
                    C7883g.m27078a().m27080a((WebView) C7806c.this.f21534g, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
                }
            });
            this.f21531d.setCampaignUnitId(this.f21544q);
            C7532b.m25161a().m25173a(this.f21544q, this.f21531d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m26784a(com.mbridge.msdk.foundation.entity.CampaignUnit r5) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbbanner.common.p365c.C7806c.m26784a(com.mbridge.msdk.foundation.entity.CampaignUnit):void");
    }

    /* renamed from: c */
    static /* synthetic */ void m26760c(C7806c c7806c) {
        MBBannerWebView mBBannerWebView = c7806c.f21534g;
        if (mBBannerWebView != null && mBBannerWebView.getParent() != null) {
            c7806c.f21532e.removeView(c7806c.f21534g);
        }
        ImageView imageView = c7806c.f21533f;
        if (imageView != null && imageView.getParent() != null) {
            c7806c.f21533f.setVisibility(8);
            c7806c.f21532e.removeView(c7806c.f21533f);
        }
        ImageView imageView2 = c7806c.f21535h;
        if (imageView2 != null && imageView2.getParent() != null) {
            c7806c.f21532e.removeView(c7806c.f21535h);
            c7806c.f21535h.setVisibility(8);
        }
        ImageView imageView3 = c7806c.f21536i;
        if (imageView3 != null && imageView3.getParent() != null) {
            c7806c.f21532e.removeView(c7806c.f21536i);
            c7806c.f21536i.setVisibility(8);
        }
        C7788a m26670a = C7788a.m26667a().m26671b(c7806c.f21544q).m26675e(c7806c.f21531d.getRequestId()).m26674d(c7806c.f21531d.getRequestIdNotice()).m26673c(c7806c.f21531d.getId()).m26676f(c7806c.f21531d.getCreativeId() + "").m26670a(c7806c.f21531d.isBidCampaign());
        String str = c7806c.f21544q;
        if (m26670a != null) {
            m26670a.m26669a("2000069");
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(m26670a.m26672b());
            } else {
                C7698n.m26105a(m26670a.m26672b(), C7535b.m25216d().m25238g(), str);
            }
        }
        BannerUtils.inserCloseId(c7806c.f21544q, c7806c.f21546s);
        InterfaceC7794c interfaceC7794c = c7806c.f21529b;
        if (interfaceC7794c != null) {
            interfaceC7794c.mo26662e();
        }
    }

    /* renamed from: d */
    static /* synthetic */ void m26763d(C7806c c7806c) {
        ImageView imageView;
        if (c7806c.f21530c && (imageView = c7806c.f21535h) != null && imageView.getVisibility() == 0) {
            c7806c.f21535h.setVisibility(8);
            c7806c.f21535h.setOnClickListener(null);
            if (c7806c.f21532e == null || c7806c.f21535h.getParent() == null) {
                return;
            }
            c7806c.f21532e.removeView(c7806c.f21535h);
        }
    }

    /* renamed from: n */
    static /* synthetic */ void m26777n(C7806c c7806c) {
        if (c7806c.f21533f != null) {
            MBBannerWebView mBBannerWebView = c7806c.f21534g;
            if (mBBannerWebView != null) {
                mBBannerWebView.setVisibility(8);
            }
            if (c7806c.f21533f.getVisibility() != 0) {
                c7806c.f21533f.setVisibility(0);
            }
            if (c7806c.f21532e != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(10);
                c7806c.f21533f.setScaleType(ImageView.ScaleType.FIT_XY);
                if (c7806c.f21533f.getParent() == null) {
                    c7806c.f21532e.addView(c7806c.f21533f, layoutParams);
                }
                c7806c.m26764d(true);
            }
        }
    }
}
