package com.mbridge.msdk.mbbanner.common.c;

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
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.n;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.mbbanner.common.b.f;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbanner.view.MBBannerWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.MBAdChoice;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: BannerShowManager.java */
/* loaded from: classes3.dex */
public final class c {
    private float A;

    /* renamed from: a, reason: collision with root package name */
    com.mbridge.msdk.click.a f14593a;

    /* renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.b.c f14594b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f14595c;

    /* renamed from: d, reason: collision with root package name */
    private CampaignEx f14596d;

    /* renamed from: e, reason: collision with root package name */
    private final MBBannerView f14597e;

    /* renamed from: f, reason: collision with root package name */
    private ImageView f14598f;

    /* renamed from: g, reason: collision with root package name */
    private MBBannerWebView f14599g;

    /* renamed from: h, reason: collision with root package name */
    private ImageView f14600h;

    /* renamed from: i, reason: collision with root package name */
    private ImageView f14601i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f14602j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f14603k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f14604l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f14605m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f14606n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f14607o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f14608p;

    /* renamed from: q, reason: collision with root package name */
    private final String f14609q;

    /* renamed from: r, reason: collision with root package name */
    private final String f14610r;

    /* renamed from: s, reason: collision with root package name */
    private List<CampaignEx> f14611s;
    private int t;
    private com.mbridge.msdk.mbbanner.common.bridge.a v;
    private AdSession w;
    private float z;
    private final long u = MBInterstitialActivity.WEB_LOAD_TIME;
    private final Handler x = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.mbbanner.common.c.c.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            try {
                if (c.this.w != null) {
                    AdEvents.createAdEvents(c.this.w).impressionOccurred();
                    c.this.w.finish();
                    c.this.w = null;
                }
            } catch (Throwable th) {
                aa.a("BannerShowManager", th.getMessage());
            }
        }
    };
    private final com.mbridge.msdk.foundation.same.e.a y = new com.mbridge.msdk.foundation.same.e.a() { // from class: com.mbridge.msdk.mbbanner.common.c.c.6
        @Override // com.mbridge.msdk.foundation.same.e.a
        public final void b() {
        }

        @Override // com.mbridge.msdk.foundation.same.e.a
        public final void a() {
            c.this.a("banner render failed because render is timeout");
        }
    };
    private final View.OnClickListener B = new View.OnClickListener() { // from class: com.mbridge.msdk.mbbanner.common.c.c.7
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (c.this.f14608p) {
                c.c(c.this);
            }
        }
    };
    private com.mbridge.msdk.mbbanner.common.b.a C = new com.mbridge.msdk.mbbanner.common.b.a() { // from class: com.mbridge.msdk.mbbanner.common.c.c.8
        @Override // com.mbridge.msdk.mbbanner.common.b.a
        public final void a(int i2) {
            if (i2 != 2) {
                c.this.f();
            } else {
                c.d(c.this);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.a
        public final void a(String str) {
            c.c(c.this);
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.a
        public final void a() {
            c.c(c.this);
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.a
        public final void b(int i2) {
            if (i2 == 1) {
                c.this.d();
                c.this.a("", 1);
            } else {
                c.this.c();
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.a
        public final void a(CampaignEx campaignEx) {
            c.this.a(campaignEx);
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.a
        public final void a(boolean z) {
            if (c.this.f14594b != null) {
                c.this.f14607o = z;
                if (z) {
                    c.this.f14594b.c();
                } else {
                    c.this.f14594b.d();
                }
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.a
        public final void a(boolean z, String str) {
            try {
                if (c.this.f14594b != null) {
                    if (TextUtils.isEmpty(str)) {
                        c.this.f14594b.a();
                        c.this.f14594b.b();
                        return;
                    }
                    CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(CampaignEx.campaignToJsonObject(c.this.f14596d));
                    parseCampaignWithBackData.setClickURL(str);
                    if (z) {
                        String str2 = c.this.f14609q;
                        if (parseCampaignWithBackData != null) {
                            try {
                                if (!TextUtils.isEmpty(str)) {
                                    new p(com.mbridge.msdk.foundation.controller.b.d().g()).b(parseCampaignWithBackData.getRequestId(), parseCampaignWithBackData.getRequestIdNotice(), parseCampaignWithBackData.getId(), str2, str, parseCampaignWithBackData.isBidCampaign());
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    c.this.a(parseCampaignWithBackData);
                }
            } catch (Exception e3) {
                aa.d("BannerShowManager", e3.getMessage());
            }
        }
    };
    private com.mbridge.msdk.mbsignalcommon.b.b D = new com.mbridge.msdk.mbsignalcommon.b.b() { // from class: com.mbridge.msdk.mbbanner.common.c.c.4
        @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, String str) {
            c.this.f14604l = true;
            aa.d("BannerCallJS", "fireOnSignalCommunication");
            g.a().a(webView);
            c.this.f14606n = true;
            if (c.this.f14596d == null || c.this.f14596d.isHasMBTplMark()) {
                return;
            }
            c.this.d();
            c.this.a("", 1);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, int i2, String str, String str2) {
            c.this.a(str);
            c.this.a(str, 2);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView) {
            c.this.c();
        }
    };

    public c(MBBannerView mBBannerView, com.mbridge.msdk.mbbanner.common.b.c cVar, String str, String str2, boolean z, h hVar) {
        this.f14595c = z;
        this.f14597e = mBBannerView;
        this.f14609q = str2;
        this.f14610r = str;
        this.f14594b = new f(cVar, hVar);
    }

    public final void a(boolean z, int i2) {
        this.t = i2;
        if (i2 == 0) {
            h e2 = com.mbridge.msdk.c.f.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), this.f14609q);
            if (e2 == null) {
                return;
            } else {
                z = e2.d() == 1;
            }
        }
        this.f14595c = z;
    }

    public final void a(boolean z) {
        this.f14595c = z;
    }

    private boolean b() {
        String b2 = b(this.f14596d);
        if (TextUtils.isEmpty(b2)) {
            return false;
        }
        if (this.f14597e != null) {
            if (this.f14599g == null) {
                try {
                    MBBannerWebView mBBannerWebView = new MBBannerWebView(com.mbridge.msdk.foundation.controller.b.d().g());
                    this.f14599g = mBBannerWebView;
                    mBBannerWebView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    this.f14599g.setWebViewClient(new com.mbridge.msdk.mbbanner.view.a(this.f14609q, this.f14611s, this.C));
                } catch (Throwable unused) {
                    a("banner show failed because WebView is not available and try to show default", 1);
                    return false;
                }
            }
            ImageView imageView = this.f14598f;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (this.f14599g.getVisibility() != 0) {
                this.f14599g.setVisibility(0);
            }
            if (this.f14599g.getParent() == null) {
                this.f14597e.addView(this.f14599g);
            }
            d(this.f14596d.isMraid());
            if (this.f14596d.isMraid()) {
                g();
            }
            this.f14596d.setCampaignUnitId(this.f14609q);
            com.mbridge.msdk.foundation.c.b.a().a(this.f14609q, this.f14596d);
            f();
            com.mbridge.msdk.mbbanner.common.bridge.a aVar = new com.mbridge.msdk.mbbanner.common.bridge.a(this.f14597e.getContext(), this.f14610r, this.f14609q);
            this.v = aVar;
            aVar.a(this.f14611s);
            this.v.a(this.C);
            this.v.a(this.t);
            this.f14599g.setWebViewListener(this.D);
            this.f14599g.setObject(this.v);
            if (!b2.startsWith(a.h.f11154b)) {
                if (this.f14596d.isActiveOm()) {
                    b2 = com.mbridge.msdk.a.b.c(b2);
                }
                this.f14599g.loadDataWithBaseURL(this.f14596d.getBannerUrl(), b2, "text/html", com.ironsource.sdk.constants.b.L, null);
            } else {
                this.f14599g.loadUrl(b2);
            }
        } else {
            a("banner render failed because banner view is null", 2);
            a("banner show failed because banner view is exception");
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.f14597e != null) {
            MBBannerWebView mBBannerWebView = this.f14599g;
            if (mBBannerWebView != null && mBBannerWebView.getParent() != null) {
                this.f14597e.removeView(this.f14599g);
            }
            if (this.f14598f == null) {
                ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.b.d().g());
                this.f14598f = imageView;
                imageView.setOnTouchListener(new View.OnTouchListener() { // from class: com.mbridge.msdk.mbbanner.common.c.c.9
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        c.this.z = motionEvent.getRawX();
                        c.this.A = motionEvent.getRawY();
                        aa.d("BannerShowManager", c.this.z + "  " + c.this.A);
                        return false;
                    }
                });
                this.f14598f.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.mbbanner.common.c.c.10
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c.this.a(BannerUtils.managerCampaignEX(com.mbridge.msdk.mbsignalcommon.communication.b.a(c.this.z, c.this.A), c.this.f14596d));
                    }
                });
            }
            String imageUrl = this.f14596d.getImageUrl();
            if (!TextUtils.isEmpty(imageUrl)) {
                com.mbridge.msdk.foundation.same.c.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).a(imageUrl, new com.mbridge.msdk.foundation.same.c.c() { // from class: com.mbridge.msdk.mbbanner.common.c.c.11
                    @Override // com.mbridge.msdk.foundation.same.c.c
                    public final void onSuccessLoad(Bitmap bitmap, String str) {
                        if (c.this.f14598f != null) {
                            c.this.f14598f.setImageBitmap(bitmap);
                        }
                        c.this.f14604l = true;
                        c.n(c.this);
                        c.this.f();
                        c.this.g();
                        if (c.this.f14608p) {
                            return;
                        }
                        c.this.d();
                    }

                    @Override // com.mbridge.msdk.foundation.same.c.c
                    public final void onFailedLoad(String str, String str2) {
                        c.this.a("banner show failed because banner default view is exception");
                    }
                });
                return;
            } else {
                a("banner show failed because campain is exception");
                return;
            }
        }
        a("banner show failed because banner view is exception");
    }

    private String b(CampaignEx campaignEx) {
        String str;
        if (campaignEx == null) {
            return "";
        }
        String b2 = com.mbridge.msdk.videocommon.download.h.a().b(campaignEx.getBannerUrl());
        if (TextUtils.isEmpty(b2)) {
            String bannerHtml = campaignEx.getBannerHtml();
            if (campaignEx.isActiveOm()) {
                try {
                    File file = new File(bannerHtml);
                    str = ScriptInjector.injectScriptContentIntoHtml(MBridgeConstans.OMID_JS_SERVICE_CONTENT, file.exists() ? y.a(file) : "");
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
        return ScriptInjector.injectScriptContentIntoHtml(MBridgeConstans.OMID_JS_SERVICE_CONTENT, b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.f14596d == null || e()) {
            return;
        }
        this.x.removeCallbacks(this.y);
        com.mbridge.msdk.mbbanner.common.b.c cVar = this.f14594b;
        if (cVar != null) {
            cVar.a(str);
        }
        q.b(com.mbridge.msdk.foundation.controller.b.d().g(), this.f14596d, this.f14609q, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x020e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d() {
        /*
            Method dump skipped, instructions count: 1037
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbbanner.common.c.c.d():void");
    }

    private synchronized boolean e() {
        boolean isReport;
        isReport = this.f14596d.isReport();
        if (!isReport) {
            this.f14596d.setReport(true);
        }
        return isReport;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        ImageView imageView;
        if (!this.f14595c || (imageView = this.f14600h) == null) {
            return;
        }
        if (imageView.getVisibility() != 0) {
            this.f14600h.setVisibility(0);
            this.f14600h.setOnClickListener(this.B);
        }
        if (this.f14600h.getParent() != null || this.f14597e == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 12.0f), af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 12.0f));
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        this.f14597e.addView(this.f14600h, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f14597e == null) {
            return;
        }
        CampaignEx campaignEx = this.f14596d;
        if (campaignEx != null) {
            if (!(campaignEx.getPrivacyButtonTemplateVisibility() == 1)) {
                return;
            }
        }
        MBAdChoice mBAdChoice = new MBAdChoice(com.mbridge.msdk.foundation.controller.b.d().g());
        mBAdChoice.setCampaign(this.f14596d);
        mBAdChoice.setFeedbackDialogEventListener(new com.mbridge.msdk.foundation.c.a() { // from class: com.mbridge.msdk.mbbanner.common.c.c.13
            @Override // com.mbridge.msdk.foundation.c.a
            public final void a() {
                String str;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                        jSONObject.put("status", 1);
                    }
                    str = jSONObject.toString();
                } catch (Throwable th) {
                    aa.b("BannerShowManager", th.getMessage(), th);
                    str = "";
                }
                g.a().a((WebView) c.this.f14599g, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
            }

            @Override // com.mbridge.msdk.foundation.c.a
            public final void b() {
                String str;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                        jSONObject.put("status", 2);
                    }
                    str = jSONObject.toString();
                } catch (Throwable th) {
                    aa.b("BannerShowManager", th.getMessage(), th);
                    str = "";
                }
                g.a().a((WebView) c.this.f14599g, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
            }

            @Override // com.mbridge.msdk.foundation.c.a
            public final void a(String str) {
                String str2;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                        jSONObject.put("status", 1);
                    }
                    str2 = jSONObject.toString();
                } catch (Throwable th) {
                    aa.b("BannerShowManager", th.getMessage(), th);
                    str2 = "";
                }
                g.a().a((WebView) c.this.f14599g, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
            }
        });
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 6.0f), af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 6.0f));
        layoutParams.addRule(11);
        layoutParams.addRule(12);
        this.f14597e.addView(mBAdChoice, layoutParams);
    }

    public final void a() {
        AdSession adSession = this.w;
        if (adSession != null) {
            adSession.finish();
            this.w = null;
        }
        if (this.f14594b != null) {
            this.f14594b = null;
        }
        MBBannerWebView mBBannerWebView = this.f14599g;
        if (mBBannerWebView != null) {
            mBBannerWebView.setWebViewListener(null);
        }
        if (this.D != null) {
            this.D = null;
        }
        ImageView imageView = this.f14600h;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
        ImageView imageView2 = this.f14598f;
        if (imageView2 != null) {
            imageView2.setOnClickListener(null);
        }
        MBBannerView mBBannerView = this.f14597e;
        if (mBBannerView != null) {
            mBBannerView.removeAllViews();
        }
        MBBannerWebView mBBannerWebView2 = this.f14599g;
        if (mBBannerWebView2 != null) {
            mBBannerWebView2.release();
        }
        com.mbridge.msdk.mbbanner.common.bridge.a aVar = this.v;
        if (aVar != null) {
            aVar.a();
        }
        if (this.C != null) {
            this.C = null;
        }
        com.mbridge.msdk.foundation.c.b.a().c(this.f14609q);
    }

    public final void b(boolean z) {
        this.f14602j = z;
        d();
        if (z) {
            return;
        }
        CampaignEx campaignEx = this.f14596d;
        String str = this.f14609q;
        if (campaignEx != null) {
            String a2 = com.mbridge.msdk.mbsignalcommon.mraid.c.a(campaignEx.getId());
            if (TextUtils.isEmpty(a2)) {
                return;
            }
            new p(com.mbridge.msdk.foundation.controller.b.d().g()).a(campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), str, a2, campaignEx.isBidCampaign());
            com.mbridge.msdk.mbsignalcommon.mraid.c.b(campaignEx.getId());
        }
    }

    public final void c(boolean z) {
        this.f14603k = z;
        d();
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
                aa.d("BannerShowManager", th.getMessage());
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
                aa.d("BannerShowManager", th.getMessage());
            }
        }
    }

    private void c(final CampaignEx campaignEx, final Context context, String str) {
        if (!TextUtils.isEmpty(campaignEx.getImpressionURL())) {
            new Thread(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.c.c.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        k.a(com.mbridge.msdk.foundation.db.h.a(context)).b(campaignEx.getId());
                    } catch (Exception e2) {
                        aa.d("BannerShowManager", e2.getMessage());
                    }
                }
            }).start();
            com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getImpressionURL(), false, true, com.mbridge.msdk.click.a.a.f12395g);
        }
        if (TextUtils.isEmpty(str) || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().p() == null) {
            return;
        }
        m.a().a("2000141", campaignEx, new HashMap());
        com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getNativeVideoTracking().p(), false, false);
    }

    public final void a(CampaignEx campaignEx) {
        if (this.f14608p) {
            if (this.f14593a == null) {
                this.f14593a = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.f14609q);
            }
            this.f14593a.a(new NativeListener.TrackingExListener() { // from class: com.mbridge.msdk.mbbanner.common.c.c.3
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
                    ae.a(campaign, c.this.f14597e);
                }

                @Override // com.mbridge.msdk.out.BaseTrackingListener
                public final void onFinishRedirection(Campaign campaign, String str) {
                    ae.b(campaign, c.this.f14597e);
                }

                @Override // com.mbridge.msdk.out.BaseTrackingListener
                public final void onRedirectionFailed(Campaign campaign, String str) {
                    ae.b(campaign, c.this.f14597e);
                }

                @Override // com.mbridge.msdk.out.NativeListener.TrackingExListener
                public final void onLeaveApp() {
                    if (c.this.f14594b != null) {
                        c.this.f14594b.b();
                    }
                }
            });
            campaignEx.setCampaignUnitId(this.f14609q);
            this.f14593a.a(campaignEx);
            if (!this.f14596d.isReportClick()) {
                this.f14596d.setReportClick(true);
                Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
                if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().l() != null) {
                    m.a().a("2000142", campaignEx, new HashMap());
                    com.mbridge.msdk.click.a.a(g2, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().l(), false, false);
                }
            }
            com.mbridge.msdk.mbbanner.common.b.c cVar = this.f14594b;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i2) {
        if (this.f14596d != null) {
            com.mbridge.msdk.mbbanner.common.d.a.a(com.mbridge.msdk.mbbanner.common.a.a.a().c(this.f14596d.getId()).b(this.f14609q).e(this.f14596d.getRequestId()).d(this.f14596d.getRequestIdNotice()).g(str).a(i2).a(this.f14596d.isBidCampaign()), this.f14609q);
        }
    }

    public final void a(int i2, int i3, int i4, int i5) {
        if (i2 == i4 && i3 == i5) {
            return;
        }
        MBBannerWebView mBBannerWebView = this.f14599g;
        aa.d("BannerCallJS", "fireOnBannerViewSizeChange");
        try {
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(mBBannerWebView, i2, i3);
        } catch (Throwable th) {
            aa.b("BannerCallJS", "fireOnBannerViewSizeChange", th);
        }
    }

    private void d(boolean z) {
        if (this.f14597e != null) {
            FeedBackButton b2 = com.mbridge.msdk.foundation.c.b.a().b(this.f14609q);
            if (com.mbridge.msdk.foundation.c.b.a().b() && z && b2 != null) {
                ViewGroup viewGroup = (ViewGroup) b2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(b2);
                }
                b2.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) b2.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new RelativeLayout.LayoutParams(com.mbridge.msdk.foundation.c.b.f13338a, com.mbridge.msdk.foundation.c.b.f13339b);
                }
                layoutParams.addRule(12);
                b2.setLayoutParams(layoutParams);
                this.f14597e.addView(b2);
            }
            com.mbridge.msdk.foundation.c.b.a().a(this.f14609q, new com.mbridge.msdk.foundation.c.a() { // from class: com.mbridge.msdk.mbbanner.common.c.c.5
                @Override // com.mbridge.msdk.foundation.c.a
                public final void a() {
                    String str;
                    c.this.f14597e.onPause();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                            jSONObject.put("status", 1);
                        }
                        str = jSONObject.toString();
                    } catch (Throwable th) {
                        aa.b("BannerShowManager", th.getMessage(), th);
                        str = "";
                    }
                    g.a().a((WebView) c.this.f14599g, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.c.a
                public final void b() {
                    String str;
                    c.this.f14597e.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                            jSONObject.put("status", 2);
                        }
                        str = jSONObject.toString();
                    } catch (Throwable th) {
                        aa.b("BannerShowManager", th.getMessage(), th);
                        str = "";
                    }
                    g.a().a((WebView) c.this.f14599g, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.c.a
                public final void a(String str) {
                    String str2;
                    c.this.f14597e.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                            jSONObject.put("status", 2);
                        }
                        str2 = jSONObject.toString();
                    } catch (Throwable th) {
                        aa.b("BannerShowManager", th.getMessage(), th);
                        str2 = "";
                    }
                    g.a().a((WebView) c.this.f14599g, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
                }
            });
            this.f14596d.setCampaignUnitId(this.f14609q);
            com.mbridge.msdk.foundation.c.b.a().a(this.f14609q, this.f14596d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.mbridge.msdk.foundation.entity.CampaignUnit r5) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbbanner.common.c.c.a(com.mbridge.msdk.foundation.entity.CampaignUnit):void");
    }

    static /* synthetic */ void c(c cVar) {
        MBBannerWebView mBBannerWebView = cVar.f14599g;
        if (mBBannerWebView != null && mBBannerWebView.getParent() != null) {
            cVar.f14597e.removeView(cVar.f14599g);
        }
        ImageView imageView = cVar.f14598f;
        if (imageView != null && imageView.getParent() != null) {
            cVar.f14598f.setVisibility(8);
            cVar.f14597e.removeView(cVar.f14598f);
        }
        ImageView imageView2 = cVar.f14600h;
        if (imageView2 != null && imageView2.getParent() != null) {
            cVar.f14597e.removeView(cVar.f14600h);
            cVar.f14600h.setVisibility(8);
        }
        ImageView imageView3 = cVar.f14601i;
        if (imageView3 != null && imageView3.getParent() != null) {
            cVar.f14597e.removeView(cVar.f14601i);
            cVar.f14601i.setVisibility(8);
        }
        com.mbridge.msdk.mbbanner.common.a.a a2 = com.mbridge.msdk.mbbanner.common.a.a.a().b(cVar.f14609q).e(cVar.f14596d.getRequestId()).d(cVar.f14596d.getRequestIdNotice()).c(cVar.f14596d.getId()).f(cVar.f14596d.getCreativeId() + "").a(cVar.f14596d.isBidCampaign());
        String str = cVar.f14609q;
        if (a2 != null) {
            a2.a("2000069");
            if (com.mbridge.msdk.foundation.same.report.k.a().c()) {
                com.mbridge.msdk.foundation.same.report.k.a().a(a2.b());
            } else {
                n.a(a2.b(), com.mbridge.msdk.foundation.controller.b.d().g(), str);
            }
        }
        BannerUtils.inserCloseId(cVar.f14609q, cVar.f14611s);
        com.mbridge.msdk.mbbanner.common.b.c cVar2 = cVar.f14594b;
        if (cVar2 != null) {
            cVar2.e();
        }
    }

    static /* synthetic */ void d(c cVar) {
        ImageView imageView;
        if (cVar.f14595c && (imageView = cVar.f14600h) != null && imageView.getVisibility() == 0) {
            cVar.f14600h.setVisibility(8);
            cVar.f14600h.setOnClickListener(null);
            if (cVar.f14597e == null || cVar.f14600h.getParent() == null) {
                return;
            }
            cVar.f14597e.removeView(cVar.f14600h);
        }
    }

    static /* synthetic */ void n(c cVar) {
        if (cVar.f14598f != null) {
            MBBannerWebView mBBannerWebView = cVar.f14599g;
            if (mBBannerWebView != null) {
                mBBannerWebView.setVisibility(8);
            }
            if (cVar.f14598f.getVisibility() != 0) {
                cVar.f14598f.setVisibility(0);
            }
            if (cVar.f14597e != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(10);
                cVar.f14598f.setScaleType(ImageView.ScaleType.FIT_XY);
                if (cVar.f14598f.getParent() == null) {
                    cVar.f14597e.addView(cVar.f14598f, layoutParams);
                }
                cVar.d(true);
            }
        }
    }
}
