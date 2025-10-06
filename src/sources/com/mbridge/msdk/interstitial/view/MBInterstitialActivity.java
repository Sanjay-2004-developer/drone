package com.mbridge.msdk.interstitial.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdError;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.mbridge.msdk.activity.MBBaseActivity;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.click.p315a.C7358a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.interstitial.p358b.C7764a;
import com.mbridge.msdk.interstitial.p359c.C7765a;
import com.mbridge.msdk.mbsignalcommon.mraid.C7870a;
import com.mbridge.msdk.mbsignalcommon.mraid.C7872c;
import com.mbridge.msdk.mbsignalcommon.mraid.C7873d;
import com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b;
import com.mbridge.msdk.mbsignalcommon.p379b.C7858b;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7356h;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MBInterstitialActivity extends MBBaseActivity implements InterfaceC7871b {
    public static final String INTENT_CAMAPIGN = "campaign";
    public static final String INTENT_UNIT_ID = "unitId";
    public static final long WATI_JS_INVOKE = 2000;
    public static final long WEB_LOAD_TIME = 15000;

    /* renamed from: e */
    private CampaignEx f21375e;

    /* renamed from: f */
    private WindVaneWebView f21376f;

    /* renamed from: g */
    private ImageView f21377g;

    /* renamed from: h */
    private C7765a.c f21378h;

    /* renamed from: i */
    private boolean f21379i;

    /* renamed from: j */
    private C7873d f21380j;

    /* renamed from: k */
    private long f21381k;

    /* renamed from: l */
    private boolean f21382l;

    /* renamed from: m */
    private boolean f21383m;
    public ProgressBar mProgressBar;
    public String mUnitid;

    /* renamed from: o */
    private C7357a f21385o;

    /* renamed from: c */
    private boolean f21373c = false;

    /* renamed from: d */
    private boolean f21374d = false;
    public boolean mIsMBPage = false;

    /* renamed from: n */
    private Handler f21384n = new Handler() { // from class: com.mbridge.msdk.interstitial.view.MBInterstitialActivity.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
        }
    };

    /* renamed from: a */
    Runnable f21371a = new Runnable() { // from class: com.mbridge.msdk.interstitial.view.MBInterstitialActivity.10
        @Override // java.lang.Runnable
        public final void run() {
            if (MBInterstitialActivity.this.f21374d) {
                return;
            }
            MBInterstitialActivity.this.f21373c = true;
            if (MBInterstitialActivity.this.f21378h != null) {
                MBInterstitialActivity.this.f21378h.m26583a("load page timeout");
                if (MBInterstitialActivity.this.f21376f != null) {
                    MBInterstitialActivity.this.f21376f.setVisibility(8);
                    MBInterstitialActivity.this.f21376f.setWebViewListener(null);
                    C7697m.m26065a().m26080a(MBInterstitialActivity.this.f21375e);
                    MBInterstitialActivity.this.f21376f.release();
                }
                MBInterstitialActivity.this.hideLoading();
            }
        }
    };

    /* renamed from: b */
    Runnable f21372b = new Runnable() { // from class: com.mbridge.msdk.interstitial.view.MBInterstitialActivity.11
        @Override // java.lang.Runnable
        public final void run() {
            if (MBInterstitialActivity.this.mIsMBPage) {
                return;
            }
            if (MBInterstitialActivity.this.f21375e != null && MBInterstitialActivity.this.f21375e.isMraid()) {
                MBInterstitialActivity.m26609h(MBInterstitialActivity.this);
            }
            C7764a.m26548a().m26551a(MBInterstitialActivity.this.f21375e, MBInterstitialActivity.this.mUnitid);
            if (MBInterstitialActivity.this.f21373c) {
                return;
            }
            MBInterstitialActivity.this.f21374d = true;
            MBInterstitialActivity.this.hideLoading();
            MBInterstitialActivity.this.showWebView();
        }
    };

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void expand(String str, boolean z) {
    }

    @Override // com.mbridge.msdk.activity.MBBaseActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            int m26412a = C7745t.m26412a(getApplicationContext(), "mbridge_interstitial_activity", TtmlNode.TAG_LAYOUT);
            if (m26412a != -1) {
                setContentView(m26412a);
                initView();
                m26596a();
                this.f21377g.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.interstitial.view.MBInterstitialActivity.8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MBInterstitialActivity.this.finish();
                    }
                });
                if (this.f21376f != null && this.f21375e != null) {
                    BrowserView.MBDownloadListener mBDownloadListener = new BrowserView.MBDownloadListener(this.f21375e);
                    mBDownloadListener.setTitle(this.f21375e.getAppName());
                    this.f21376f.setCampaignId(this.f21375e.getId());
                    this.f21376f.setDownloadListener(mBDownloadListener);
                }
                m26600b();
                try {
                    CampaignEx campaignEx = this.f21375e;
                    if (campaignEx != null && (!TextUtils.isEmpty(campaignEx.getHtmlUrl()) || this.f21375e.isMraid())) {
                        C7712aa.m26195b("MBInterstitialActivity", "url:" + this.f21375e.getHtmlUrl());
                        goneWebView();
                        this.f21376f.setWebViewListener(new C7858b() { // from class: com.mbridge.msdk.interstitial.view.MBInterstitialActivity.9
                            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                            /* renamed from: a */
                            public final void mo24035a(WebView webView, int i2) {
                            }

                            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                            /* renamed from: a */
                            public final void mo26614a(WebView webView, String str, Bitmap bitmap) {
                            }

                            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                            /* renamed from: b */
                            public final void mo26615b(WebView webView, int i2) {
                            }

                            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                            /* renamed from: b */
                            public final boolean mo26616b(WebView webView, String str) {
                                return true;
                            }

                            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                            /* renamed from: c */
                            public final void mo26617c(WebView webView, int i2) {
                            }

                            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                            /* renamed from: a */
                            public final void mo24037a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                                MBInterstitialActivity.this.f21379i = true;
                            }

                            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                            /* renamed from: a */
                            public final void mo24036a(WebView webView, int i2, String str, String str2) {
                                try {
                                    MBInterstitialActivity.this.f21379i = true;
                                    if (MBInterstitialActivity.this.f21378h != null) {
                                        MBInterstitialActivity.this.f21378h.m26583a(str);
                                    }
                                    MBInterstitialActivity.m26597a(MBInterstitialActivity.this, 3, str);
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }

                            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                            /* renamed from: a */
                            public final void mo24038a(WebView webView, String str) {
                                try {
                                    if (MBInterstitialActivity.this.f21379i) {
                                        return;
                                    }
                                    MBInterstitialActivity.m26597a(MBInterstitialActivity.this, 1, "");
                                    if (MBInterstitialActivity.this.f21371a != null && MBInterstitialActivity.this.f21384n != null) {
                                        MBInterstitialActivity.this.f21384n.removeCallbacks(MBInterstitialActivity.this.f21371a);
                                    }
                                    if (MBInterstitialActivity.this.f21378h != null) {
                                        MBInterstitialActivity.this.f21378h.m26582a();
                                    }
                                    if (!MBInterstitialActivity.this.mIsMBPage) {
                                        MBInterstitialActivity.this.f21384n.postDelayed(MBInterstitialActivity.this.f21372b, 2000L);
                                    }
                                    MBInterstitialActivity.m26606e(MBInterstitialActivity.this);
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                    if (MBInterstitialActivity.this.f21378h != null) {
                                        MBInterstitialActivity.this.f21378h.m26583a("load page failed");
                                    }
                                }
                            }
                        });
                        String htmlUrl = this.f21375e.getHtmlUrl();
                        if (this.f21375e.isMraid()) {
                            File file = new File(this.f21375e.getMraid());
                            if (file.exists() && file.isFile() && file.canRead()) {
                                htmlUrl = "file:////" + this.f21375e.getMraid();
                            }
                        }
                        this.f21381k = System.currentTimeMillis();
                        this.f21376f.loadUrl(htmlUrl);
                        this.f21384n.postDelayed(this.f21371a, WEB_LOAD_TIME);
                    } else {
                        C7765a.c cVar = this.f21378h;
                        if (cVar != null) {
                            cVar.m26583a("htmlurl is null");
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                C7535b.m25216d().m25221a((Context) this);
                C7532b.m25161a().m25171a(this.mUnitid, this, (ViewGroup) null, (ViewGroup.LayoutParams) null, new InterfaceC7530a() { // from class: com.mbridge.msdk.interstitial.view.MBInterstitialActivity.7
                    @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                    /* renamed from: a */
                    public final void mo24072a() {
                        String str;
                        MBInterstitialActivity.this.onPause();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (C7535b.m25216d().m25238g() != null) {
                                jSONObject.put("status", 1);
                            }
                            str = jSONObject.toString();
                        } catch (Throwable th) {
                            C7712aa.m26196b("MBInterstitialActivity", th.getMessage(), th);
                            str = "";
                        }
                        C7883g.m27078a().m27080a((WebView) MBInterstitialActivity.this.f21376f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
                    }

                    @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                    /* renamed from: b */
                    public final void mo24074b() {
                        String str;
                        MBInterstitialActivity.this.onResume();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (C7535b.m25216d().m25238g() != null) {
                                jSONObject.put("status", 2);
                            }
                            str = jSONObject.toString();
                        } catch (Throwable th) {
                            C7712aa.m26196b("MBInterstitialActivity", th.getMessage(), th);
                            str = "";
                        }
                        C7883g.m27078a().m27080a((WebView) MBInterstitialActivity.this.f21376f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
                    }

                    @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                    /* renamed from: a */
                    public final void mo24073a(String str) {
                        String str2;
                        MBInterstitialActivity.this.onResume();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (C7535b.m25216d().m25238g() != null) {
                                jSONObject.put("status", 2);
                            }
                            str2 = jSONObject.toString();
                        } catch (Throwable th) {
                            C7712aa.m26196b("MBInterstitialActivity", th.getMessage(), th);
                            str2 = "";
                        }
                        C7883g.m27078a().m27080a((WebView) MBInterstitialActivity.this.f21376f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
                    }
                });
                this.f21375e.setCampaignUnitId(this.mUnitid);
                C7532b.m25161a().m25173a(this.mUnitid, this.f21375e);
                return;
            }
            m26596a();
            m26600b();
            C7765a.c cVar2 = this.f21378h;
            if (cVar2 != null) {
                cVar2.m26583a("not found resource");
            }
            finish();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.activity.MBBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        CampaignEx campaignEx = this.f21375e;
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        C7870a.m27039a().m27050b(this.f21376f, C7069a.f16126e);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        CampaignEx campaignEx = this.f21375e;
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        C7870a.m27039a().m27050b(this.f21376f, "false");
    }

    /* renamed from: a */
    private void m26596a() {
        Intent intent = getIntent();
        if (intent != null) {
            this.mUnitid = intent.getStringExtra("unitId");
            this.f21375e = (CampaignEx) intent.getSerializableExtra(INTENT_CAMAPIGN);
        }
        CampaignEx campaignEx = this.f21375e;
        if (campaignEx != null && campaignEx.isMraid()) {
            C7873d c7873d = new C7873d(this);
            this.f21380j = c7873d;
            c7873d.m27059c();
            this.f21380j.m27057a(new C7873d.b() { // from class: com.mbridge.msdk.interstitial.view.MBInterstitialActivity.12
                @Override // com.mbridge.msdk.mbsignalcommon.mraid.C7873d.b
                /* renamed from: a */
                public final void mo26613a(double d2) {
                    C7870a.m27039a().m27042a(MBInterstitialActivity.this.f21376f, d2);
                }
            });
        }
        CampaignEx campaignEx2 = this.f21375e;
        if (campaignEx2 != null) {
            C7361b.m24531a(this, campaignEx2.getMaitve(), this.f21375e.getMaitve_src());
        }
    }

    public void initView() {
        this.f21376f = (WindVaneWebView) findViewById(C7745t.m26412a(getApplicationContext(), "mbridge_interstitial_wv", "id"));
        this.mProgressBar = (ProgressBar) findViewById(C7745t.m26412a(getApplicationContext(), "mbridge_interstitial_pb", "id"));
        this.f21377g = (ImageView) findViewById(C7745t.m26412a(getApplicationContext(), "mbridge_interstitial_iv_close", "id"));
    }

    /* renamed from: b */
    private void m26600b() {
        try {
            if (C7765a.f21339e == null || TextUtils.isEmpty(this.mUnitid) || !C7765a.f21339e.containsKey(this.mUnitid)) {
                return;
            }
            this.f21378h = C7765a.f21339e.get(this.mUnitid);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void showWebView() {
        runOnUiThread(new Runnable() { // from class: com.mbridge.msdk.interstitial.view.MBInterstitialActivity.13
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (MBInterstitialActivity.this.f21376f == null || MBInterstitialActivity.this.f21375e == null) {
                        return;
                    }
                    MBInterstitialActivity.this.f21376f.setVisibility(0);
                    if (MBInterstitialActivity.this.f21375e.isMraid()) {
                        MBInterstitialActivity.m26611j(MBInterstitialActivity.this);
                    }
                    MBInterstitialActivity.m26612k(MBInterstitialActivity.this);
                    HashMap hashMap = new HashMap();
                    if (!TextUtils.isEmpty(MBInterstitialActivity.this.f21375e.getMof_template_url())) {
                        hashMap.put("type", "1");
                    } else {
                        hashMap.put("type", "2");
                    }
                    C7697m.m26065a().m26083a("2000133", MBInterstitialActivity.this.f21375e, hashMap);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
    }

    public void goneWebView() {
        try {
            runOnUiThread(new Runnable() { // from class: com.mbridge.msdk.interstitial.view.MBInterstitialActivity.14
                @Override // java.lang.Runnable
                public final void run() {
                    if (MBInterstitialActivity.this.f21376f != null) {
                        MBInterstitialActivity.this.f21376f.setVisibility(8);
                    }
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void showLoading() {
        try {
            runOnUiThread(new Runnable() { // from class: com.mbridge.msdk.interstitial.view.MBInterstitialActivity.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (MBInterstitialActivity.this.mProgressBar != null) {
                        MBInterstitialActivity.this.mProgressBar.setVisibility(0);
                    }
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void hideLoading() {
        try {
            runOnUiThread(new Runnable() { // from class: com.mbridge.msdk.interstitial.view.MBInterstitialActivity.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (MBInterstitialActivity.this.mProgressBar != null) {
                        MBInterstitialActivity.this.mProgressBar.setVisibility(8);
                    }
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.activity.MBBaseActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        try {
            C7765a.c cVar = this.f21378h;
            if (cVar != null) {
                cVar.m26584b();
            }
            C7357a c7357a = this.f21385o;
            if (c7357a != null) {
                c7357a.m24488a(false);
                this.f21385o.m24486a((NativeListener.NativeTrackingListener) null);
                this.f21385o.m24480a();
            }
            C7873d c7873d = this.f21380j;
            if (c7873d != null) {
                c7873d.m27060d();
            }
            if (!this.f21382l) {
                m26602c();
            }
            if (C7765a.f21339e != null && !TextUtils.isEmpty(this.mUnitid)) {
                C7765a.f21339e.remove(this.mUnitid);
            }
            this.f21378h = null;
            C7532b.m25161a().m25180c(this.mUnitid);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (!this.f21382l) {
            m26602c();
        }
        if (this.f21383m) {
            return;
        }
        reportPlayableClosed();
    }

    public void reportPlayableClosed() {
        if (this.f21375e != null) {
            C7601n c7601n = new C7601n("2000061", this.f21375e.getId(), this.f21375e.getRequestId(), this.f21375e.getRequestIdNotice(), this.mUnitid, C7748w.m26456r(C7535b.m25216d().m25238g()));
            c7601n.m25606b(this.f21375e.isMraid() ? C7601n.f20431a : C7601n.f20432b);
            C7698n.m26106b(c7601n, C7535b.m25216d().m25238g(), this.mUnitid);
            this.f21383m = true;
            HashMap hashMap = new HashMap();
            hashMap.put("type", "2");
            C7697m.m26065a().m26099c(this.f21375e.getCurrentLRid(), "2000152", hashMap);
            C7697m.m26065a().m26083a("2000134", this.f21375e, new HashMap());
        }
    }

    /* renamed from: c */
    private void m26602c() {
        C7700p c7700p = new C7700p(getApplicationContext());
        CampaignEx campaignEx = this.f21375e;
        if (campaignEx != null) {
            c7700p.m26121a(campaignEx.getRequestId(), this.f21375e.getRequestIdNotice(), this.f21375e.getId(), this.mUnitid, C7872c.m27054a(this.f21375e.getId()), this.f21375e.isBidCampaign());
            C7872c.m27055b(this.f21375e.getId());
            this.f21382l = true;
        }
    }

    public void onIntersClick() {
        try {
            C7765a.c cVar = this.f21378h;
            if (cVar != null) {
                cVar.m26585c();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public C7356h getIntersUnitSetting() {
        try {
            if (TextUtils.isEmpty(this.mUnitid)) {
                return null;
            }
            C7356h m24399e = C7354f.m24384a().m24399e(C7535b.m25216d().m25239h(), this.mUnitid);
            return m24399e == null ? C7356h.m24422f(this.mUnitid) : m24399e;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void clickTracking() {
        try {
            if (this.f21375e != null && !C7722ak.m26317a(this.mUnitid)) {
                onIntersClick();
                C7357a c7357a = new C7357a(getApplicationContext(), this.mUnitid);
                this.f21385o = c7357a;
                c7357a.m24486a(new NativeListener.NativeTrackingListener() { // from class: com.mbridge.msdk.interstitial.view.MBInterstitialActivity.4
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
                        try {
                            MBInterstitialActivity.this.showLoading();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }

                    @Override // com.mbridge.msdk.out.BaseTrackingListener
                    public final void onRedirectionFailed(Campaign campaign, String str) {
                        MBInterstitialActivity.this.hideLoading();
                    }

                    @Override // com.mbridge.msdk.out.BaseTrackingListener
                    public final void onFinishRedirection(Campaign campaign, String str) {
                        try {
                            MBInterstitialActivity.this.hideLoading();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                });
                this.f21385o.m24483a(this.f21375e);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void open(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f21375e.setClickURL(str);
            CampaignEx mraidCampaign = getMraidCampaign();
            if (mraidCampaign != null) {
                new C7700p(getApplicationContext()).m26122b(mraidCampaign.getRequestId(), mraidCampaign.getRequestIdNotice(), mraidCampaign.getId(), this.mUnitid, str, mraidCampaign.isBidCampaign());
            }
        }
        clickTracking();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void close() {
        finish();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void unload() {
        close();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public CampaignEx getMraidCampaign() {
        return this.f21375e;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void useCustomClose(boolean z) {
        if (z) {
            this.f21377g.setImageDrawable(new ColorDrawable(0));
        } else {
            this.f21377g.setImageResource(C7745t.m26412a(getApplicationContext(), "mbridge_interstitial_close", "drawable"));
        }
    }

    @Override // com.mbridge.msdk.activity.MBBaseActivity
    public void setTopControllerPadding(int i2, int i3, int i4, int i5, int i6) {
        int m26267b = C7717af.m26267b(this, 10.0f);
        if (i3 <= 0) {
            i3 = m26267b;
        }
        if (i4 <= 0) {
            i4 = m26267b;
        }
        if (i5 <= 0) {
            i5 = m26267b;
        }
        if (i6 <= 0) {
            i6 = m26267b;
        }
        if (this.f21377g != null) {
            int m26267b2 = C7717af.m26267b(this, 25.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(m26267b2, m26267b2);
            layoutParams.addRule(11);
            layoutParams.setMargins(i3, i5, i4, i6);
            this.f21377g.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m26597a(MBInterstitialActivity mBInterstitialActivity, int i2, String str) {
        CampaignEx campaignEx = mBInterstitialActivity.f21375e;
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        C7601n c7601n = new C7601n();
        c7601n.m25634n(mBInterstitialActivity.f21375e.getRequestId());
        c7601n.m25638p(mBInterstitialActivity.f21375e.getRequestIdNotice());
        c7601n.m25642r(mBInterstitialActivity.f21375e.getId());
        c7601n.m25615e(i2);
        c7601n.m25648u(String.valueOf(System.currentTimeMillis() - mBInterstitialActivity.f21381k));
        c7601n.m25618f("");
        c7601n.m25646t(str);
        c7601n.m25622h(CampaignEx.CLICKMODE_ON);
        c7601n.m25606b(mBInterstitialActivity.f21375e.isMraid() ? C7601n.f20431a : C7601n.f20432b);
        C7698n.m26107b(c7601n, mBInterstitialActivity.mUnitid, mBInterstitialActivity.f21375e);
    }

    /* renamed from: e */
    static /* synthetic */ void m26606e(MBInterstitialActivity mBInterstitialActivity) {
        CampaignEx campaignEx = mBInterstitialActivity.f21375e;
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        int i2 = mBInterstitialActivity.getResources().getConfiguration().orientation;
        String str = i2 != 0 ? i2 != 1 ? i2 != 2 ? "UNDEFINED" : "landscape" : "portrait" : AdError.UNDEFINED_DOMAIN;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("orientation", str);
            jSONObject.put("locked", C7069a.f16126e);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        float m26444l = C7748w.m26444l(mBInterstitialActivity);
        float m26446m = C7748w.m26446m(mBInterstitialActivity);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        mBInterstitialActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f2 = displayMetrics.widthPixels;
        float f3 = displayMetrics.heightPixels;
        HashMap hashMap = new HashMap();
        hashMap.put("placementType", "Interstitial");
        hashMap.put("state", "default");
        hashMap.put("viewable", C7069a.f16126e);
        hashMap.put("currentAppOrientation", jSONObject);
        C7870a.m27039a().m27048b(mBInterstitialActivity.f21376f, m26444l, m26446m);
        C7870a.m27039a().m27051c(mBInterstitialActivity.f21376f, f2, f3);
        C7870a.m27039a().m27047a(mBInterstitialActivity.f21376f, hashMap);
        C7870a.m27039a().m27042a(mBInterstitialActivity.f21376f, mBInterstitialActivity.f21380j.m27056a());
        C7870a.m27039a().m27041a(mBInterstitialActivity.f21376f);
    }

    /* renamed from: h */
    static /* synthetic */ void m26609h(MBInterstitialActivity mBInterstitialActivity) {
        List<String> pv_urls;
        try {
            C7535b.m25216d().m25221a((Context) mBInterstitialActivity);
            if (!TextUtils.isEmpty(mBInterstitialActivity.f21375e.getImpressionURL())) {
                Context m25238g = C7535b.m25216d().m25238g();
                CampaignEx campaignEx = mBInterstitialActivity.f21375e;
                C7357a.m24458a(m25238g, campaignEx, mBInterstitialActivity.mUnitid, campaignEx.getImpressionURL(), false, true, C7358a.f19152g);
            }
            if (!TextUtils.isEmpty(mBInterstitialActivity.f21375e.getOnlyImpressionURL())) {
                Context m25238g2 = C7535b.m25216d().m25238g();
                CampaignEx campaignEx2 = mBInterstitialActivity.f21375e;
                C7357a.m24458a(m25238g2, campaignEx2, mBInterstitialActivity.mUnitid, campaignEx2.getOnlyImpressionURL(), false, true, C7358a.f19153h);
            }
            C7608d.m25660a(mBInterstitialActivity.mUnitid, mBInterstitialActivity.f21375e, "interstitial");
            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.interstitial.view.MBInterstitialActivity.6
                @Override // java.lang.Runnable
                public final void run() {
                    C7549k.m25353a(C7546h.m25341a(MBInterstitialActivity.this)).m25359b(MBInterstitialActivity.this.f21375e.getId());
                }
            };
            C7536c.m25244a();
            C7630b.m25751a().execute(runnable);
            CampaignEx campaignEx3 = mBInterstitialActivity.f21375e;
            if (campaignEx3 == null || (pv_urls = campaignEx3.getPv_urls()) == null || pv_urls.size() <= 0) {
                return;
            }
            Iterator<String> it = pv_urls.iterator();
            while (it.hasNext()) {
                C7357a.m24457a(C7535b.m25216d().m25238g(), mBInterstitialActivity.f21375e, mBInterstitialActivity.mUnitid, it.next(), false, true);
            }
        } catch (Throwable th) {
            C7712aa.m26192a("MBInterstitialActivity", th.getMessage());
        }
    }

    /* renamed from: j */
    static /* synthetic */ void m26611j(MBInterstitialActivity mBInterstitialActivity) {
        try {
            C7601n c7601n = new C7601n();
            c7601n.m25634n(mBInterstitialActivity.f21375e.getRequestId());
            c7601n.m25638p(mBInterstitialActivity.f21375e.getRequestIdNotice());
            c7601n.m25642r(mBInterstitialActivity.f21375e.getId());
            c7601n.m25606b(mBInterstitialActivity.f21375e.isMraid() ? C7601n.f20431a : C7601n.f20432b);
            C7698n.m26102a(c7601n, mBInterstitialActivity.getApplicationContext(), mBInterstitialActivity.mUnitid);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: k */
    static /* synthetic */ void m26612k(MBInterstitialActivity mBInterstitialActivity) {
        CampaignEx campaignEx = mBInterstitialActivity.f21375e;
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        mBInterstitialActivity.f21376f.post(new Runnable() { // from class: com.mbridge.msdk.interstitial.view.MBInterstitialActivity.5
            @Override // java.lang.Runnable
            public final void run() {
                C7870a.m27039a().m27044a(MBInterstitialActivity.this.f21376f, MBInterstitialActivity.this.f21376f.getLeft(), MBInterstitialActivity.this.f21376f.getTop(), MBInterstitialActivity.this.f21376f.getWidth(), MBInterstitialActivity.this.f21376f.getHeight());
                C7870a.m27039a().m27049b(MBInterstitialActivity.this.f21376f, MBInterstitialActivity.this.f21376f.getLeft(), MBInterstitialActivity.this.f21376f.getTop(), MBInterstitialActivity.this.f21376f.getWidth(), MBInterstitialActivity.this.f21376f.getHeight());
            }
        });
    }
}
