package com.mbridge.msdk.video.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdError;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.InterfaceC7370h;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.mbsignalcommon.mraid.C7870a;
import com.mbridge.msdk.mbsignalcommon.mraid.C7873d;
import com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b;
import com.mbridge.msdk.mbsignalcommon.p379b.C7858b;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.video.signal.InterfaceC8507g;
import com.mbridge.msdk.video.signal.factory.C8506b;
import com.mbridge.msdk.videocommon.download.C8528g;
import com.mbridge.msdk.videocommon.download.C8529h;
import com.mbridge.msdk.videocommon.p423d.C8519a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MBridgeH5EndCardView extends MBridgeBaseView implements InterfaceC7370h, InterfaceC7871b, InterfaceC8507g {

    /* renamed from: A */
    private int f23680A;

    /* renamed from: B */
    private int f23681B;

    /* renamed from: C */
    private boolean f23682C;

    /* renamed from: D */
    private boolean f23683D;

    /* renamed from: E */
    private int f23684E;

    /* renamed from: F */
    private long f23685F;

    /* renamed from: G */
    private boolean f23686G;

    /* renamed from: H */
    private boolean f23687H;

    /* renamed from: I */
    private boolean f23688I;

    /* renamed from: J */
    private boolean f23689J;

    /* renamed from: K */
    private boolean f23690K;

    /* renamed from: L */
    private boolean f23691L;

    /* renamed from: M */
    private boolean f23692M;

    /* renamed from: N */
    private boolean f23693N;

    /* renamed from: O */
    private String f23694O;

    /* renamed from: P */
    private boolean f23695P;

    /* renamed from: Q */
    private boolean f23696Q;

    /* renamed from: n */
    protected View f23697n;

    /* renamed from: o */
    protected RelativeLayout f23698o;

    /* renamed from: p */
    protected ImageView f23699p;

    /* renamed from: q */
    protected WindVaneWebView f23700q;

    /* renamed from: r */
    protected Handler f23701r;

    /* renamed from: s */
    protected String f23702s;

    /* renamed from: t */
    protected boolean f23703t;

    /* renamed from: u */
    protected boolean f23704u;

    /* renamed from: v */
    protected String f23705v;

    /* renamed from: w */
    Handler f23706w;

    /* renamed from: x */
    boolean f23707x;

    /* renamed from: y */
    private boolean f23708y;

    /* renamed from: z */
    private boolean f23709z;

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void expand(String str, boolean z) {
    }

    public void install(CampaignEx campaignEx) {
    }

    public void readyStatus(int i2) {
    }

    public MBridgeH5EndCardView(Context context) {
        super(context);
        this.f23708y = false;
        this.f23701r = new Handler();
        this.f23703t = false;
        this.f23704u = false;
        this.f23709z = false;
        this.f23680A = 1;
        this.f23681B = 1;
        this.f23682C = false;
        this.f23683D = false;
        this.f23684E = 1;
        this.f23685F = 0L;
        this.f23686G = false;
        this.f23687H = false;
        this.f23688I = false;
        this.f23689J = false;
        this.f23690K = false;
        this.f23691L = false;
        this.f23692M = false;
        this.f23693N = false;
        this.f23694O = "";
        this.f23706w = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.video.module.MBridgeH5EndCardView.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what != 100) {
                    return;
                }
                if (MBridgeH5EndCardView.this.f23686G) {
                    MBridgeH5EndCardView.this.f23613e.mo28042a(122, "");
                }
                MBridgeH5EndCardView.this.f23613e.mo28042a(103, "");
            }
        };
        this.f23695P = false;
        this.f23696Q = false;
        this.f23707x = false;
    }

    public MBridgeH5EndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23708y = false;
        this.f23701r = new Handler();
        this.f23703t = false;
        this.f23704u = false;
        this.f23709z = false;
        this.f23680A = 1;
        this.f23681B = 1;
        this.f23682C = false;
        this.f23683D = false;
        this.f23684E = 1;
        this.f23685F = 0L;
        this.f23686G = false;
        this.f23687H = false;
        this.f23688I = false;
        this.f23689J = false;
        this.f23690K = false;
        this.f23691L = false;
        this.f23692M = false;
        this.f23693N = false;
        this.f23694O = "";
        this.f23706w = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.video.module.MBridgeH5EndCardView.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what != 100) {
                    return;
                }
                if (MBridgeH5EndCardView.this.f23686G) {
                    MBridgeH5EndCardView.this.f23613e.mo28042a(122, "");
                }
                MBridgeH5EndCardView.this.f23613e.mo28042a(103, "");
            }
        };
        this.f23695P = false;
        this.f23696Q = false;
        this.f23707x = false;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        orientation(configuration);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        int findLayout = findLayout("mbridge_reward_endcard_h5");
        if (findLayout >= 0) {
            View inflate = this.f23611c.inflate(findLayout, (ViewGroup) null);
            this.f23697n = inflate;
            try {
                this.f23699p = (ImageView) inflate.findViewById(findID("mbridge_windwv_close"));
                this.f23698o = (RelativeLayout) inflate.findViewById(findID("mbridge_windwv_content_rl"));
                this.f23700q = new WindVaneWebView(getContext());
                this.f23700q.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                this.f23698o.addView(this.f23700q);
                this.f23614f = isNotNULL(this.f23699p, this.f23700q);
            } catch (Exception unused) {
                this.f23614f = false;
            }
            addView(this.f23697n, mo28314b());
            mo28316c();
            mo28325e();
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    /* renamed from: c */
    protected final void mo28316c() {
        super.mo28316c();
        if (this.f23614f) {
            this.f23699p.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeH5EndCardView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MBridgeH5EndCardView.this.onCloseViewClick();
                }
            });
        }
    }

    public void onCloseViewClick() {
        try {
            if (this.f23700q != null) {
                C7883g.m27078a().m27080a((WebView) this.f23700q, "onSystemDestory", "");
                new Thread(new RunnableC8330a(this)).start();
            } else {
                this.f23613e.mo28042a(103, "");
                this.f23613e.mo28042a(119, "webview is null when closing webview");
            }
        } catch (Exception e2) {
            this.f23613e.mo28042a(103, "");
            this.f23613e.mo28042a(119, "close webview exception" + e2.getMessage());
            C7712aa.m26192a(MBridgeBaseView.TAG, e2.getMessage());
        }
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("type", "2");
            C7697m.m26065a().m26099c(this.f23610b.getCurrentLRid(), "2000152", hashMap);
            C7697m.m26065a().m26083a("2000134", this.f23610b, new HashMap());
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: com.mbridge.msdk.video.module.MBridgeH5EndCardView$a */
    private class RunnableC8330a implements Runnable {

        /* renamed from: b */
        private MBridgeH5EndCardView f23717b;

        public RunnableC8330a(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f23717b = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                Thread.sleep(300L);
            } catch (InterruptedException e2) {
                C7712aa.m26198d("CloseRunnable", e2.getMessage());
            }
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f23717b;
            if (mBridgeH5EndCardView == null || mBridgeH5EndCardView.f23706w == null) {
                return;
            }
            this.f23717b.f23706w.sendEmptyMessage(100);
        }
    }

    public void setError(boolean z) {
        this.f23704u = z;
    }

    public void preLoadData(C8506b c8506b) {
        int m28818o;
        String mo28313a = mo28313a();
        if (this.f23614f && this.f23610b != null && !TextUtils.isEmpty(mo28313a)) {
            this.f23685F = System.currentTimeMillis();
            try {
                reportRenderResult("start", 0);
            } catch (Exception unused) {
            }
            BrowserView.MBDownloadListener mBDownloadListener = new BrowserView.MBDownloadListener(this.f23610b);
            mBDownloadListener.setTitle(this.f23610b.getAppName());
            this.f23700q.setDownloadListener(mBDownloadListener);
            this.f23700q.setCampaignId(this.f23610b.getId());
            this.f23700q.setTempTypeForMetrics(3);
            if (this.f23610b != null) {
                this.f23700q.setLocalRequestId(this.f23610b.getCurrentLRid());
            }
            setCloseVisible(8);
            this.f23700q.setApiManagerJSFactory(c8506b);
            if (this.f23610b.isMraid()) {
                this.f23700q.setMraidObject(this);
            }
            final boolean z = mo28313a.contains("wfr=1") || mo28313a.contains("wfl=1");
            this.f23700q.setWebViewListener(new C7858b() { // from class: com.mbridge.msdk.video.module.MBridgeH5EndCardView.3
                @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                /* renamed from: a */
                public final void mo24038a(WebView webView, String str) {
                    super.mo24038a(webView, str);
                    if (MBridgeH5EndCardView.this.f23704u) {
                        return;
                    }
                    MBridgeH5EndCardView.this.f23703t = true;
                    C7712aa.m26192a(MBridgeBaseView.TAG, "onPageFinished,url:" + str);
                    MBridgeH5EndCardView.this.f23613e.mo28042a(100, "");
                    if (MBridgeH5EndCardView.this.f23610b != null) {
                        C7601n c7601n = new C7601n();
                        c7601n.m25634n(MBridgeH5EndCardView.this.f23610b.getRequestId());
                        c7601n.m25638p(MBridgeH5EndCardView.this.f23610b.getRequestIdNotice());
                        c7601n.m25642r(MBridgeH5EndCardView.this.f23610b.getId());
                        c7601n.m25615e(1);
                        c7601n.m25648u(String.valueOf(System.currentTimeMillis() - MBridgeH5EndCardView.this.f23685F));
                        c7601n.m25646t("onPageFinished");
                        String str2 = "2";
                        if (MBridgeH5EndCardView.this.f23610b.getAdType() == 287) {
                            c7601n.m25622h("3");
                        } else if (MBridgeH5EndCardView.this.f23610b.getAdType() == 94) {
                            c7601n.m25622h("1");
                        } else if (MBridgeH5EndCardView.this.f23610b.getAdType() == 42) {
                            c7601n.m25622h("2");
                        }
                        if (MBridgeH5EndCardView.this.f23610b.isMraid()) {
                            c7601n.m25606b(C7601n.f20431a);
                        } else {
                            c7601n.m25618f(MBridgeH5EndCardView.this.f23610b.getendcard_url());
                            if (C7722ak.m26318b(MBridgeH5EndCardView.this.f23610b.getendcard_url()) && MBridgeH5EndCardView.this.f23610b.getendcard_url().contains(".zip")) {
                                str2 = "1";
                            }
                            c7601n.m25620g(str2);
                            c7601n.m25606b(C7601n.f20432b);
                        }
                        C7698n.m26107b(c7601n, MBridgeH5EndCardView.this.f23705v, MBridgeH5EndCardView.this.f23610b);
                    }
                    MBridgeH5EndCardView.this.f23613e.mo28042a(120, "");
                    if (z) {
                        return;
                    }
                    try {
                        HashMap hashMap = new HashMap();
                        hashMap.put("result", "1");
                        hashMap.put("type", "3");
                        C7697m.m26065a().m26083a("2000155", MBridgeH5EndCardView.this.f23610b, hashMap);
                    } catch (Throwable th) {
                        C7712aa.m26198d("WindVaneWebView", th.getMessage());
                    }
                }

                @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                /* renamed from: a */
                public final void mo24036a(WebView webView, int i2, String str, String str2) {
                    super.mo24036a(webView, i2, str, str2);
                    if (MBridgeH5EndCardView.this.f23704u) {
                        return;
                    }
                    C7712aa.m26192a(MBridgeBaseView.TAG, "onReceivedError,url:" + str2);
                    MBridgeH5EndCardView.this.f23613e.mo28042a(118, "onReceivedError " + i2 + str);
                    MBridgeH5EndCardView.this.reportRenderResult(str, 3);
                    MBridgeH5EndCardView.this.f23613e.mo28042a(127, "");
                    MBridgeH5EndCardView.this.f23613e.mo28042a(129, "");
                    MBridgeH5EndCardView.this.f23704u = true;
                }

                @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                /* renamed from: a */
                public final void mo24035a(WebView webView, int i2) {
                    super.mo24035a(webView, i2);
                    C7712aa.m26195b("WindVaneWebView", "h5EncardView readyStatus:" + i2 + "- isError" + MBridgeH5EndCardView.this.f23704u);
                    MBridgeH5EndCardView.this.f23684E = i2;
                    if (!MBridgeH5EndCardView.this.f23704u) {
                        MBridgeH5EndCardView.m28341a(MBridgeH5EndCardView.this, System.currentTimeMillis() - MBridgeH5EndCardView.this.f23685F, false);
                    }
                    if (z) {
                        try {
                            HashMap hashMap = new HashMap();
                            hashMap.put("result", i2 + "");
                            hashMap.put("type", "3");
                            C7697m.m26065a().m26083a("2000155", MBridgeH5EndCardView.this.f23610b, hashMap);
                        } catch (Throwable th) {
                            C7712aa.m26198d("WindVaneWebView", th.getMessage());
                        }
                    }
                }

                @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                /* renamed from: c */
                public final void mo26617c(WebView webView, int i2) {
                    super.mo26617c(webView, i2);
                    MBridgeH5EndCardView.this.f23684E = i2;
                    if (MBridgeH5EndCardView.this.f23683D) {
                        return;
                    }
                    MBridgeH5EndCardView.this.f23683D = true;
                    if (i2 == 1) {
                        MBridgeH5EndCardView.this.reportRenderResult("success", 4);
                    } else {
                        MBridgeH5EndCardView.this.f23613e.mo28042a(127, "");
                        MBridgeH5EndCardView.this.reportRenderResult(C7198a.h.f17621t, 6);
                    }
                }

                @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                /* renamed from: a */
                public final void mo26789a(WebView webView) {
                    super.mo26789a(webView);
                    MBridgeH5EndCardView.this.setCloseVisible(0);
                }
            });
            if (TextUtils.isEmpty(this.f23610b.getMraid())) {
                try {
                    this.f23685F = System.currentTimeMillis();
                    String str = this.f23610b.getendcard_url();
                    C8521c m28762a = C8520b.m28756a().m28762a(C7535b.m25216d().m25239h(), this.f23705v);
                    if (this.f23709z && C7722ak.m26318b(str) && (str.contains("wfr=1") || (m28762a != null && m28762a.m28818o() > 0))) {
                        if (str.contains("wfr=1")) {
                            String[] split = str.split(C7198a.i.f17665c);
                            if (split != null && split.length > 0) {
                                for (String str2 : split) {
                                    if (C7722ak.m26318b(str2) && str2.contains("to") && str2.split(C7198a.i.f17663b) != null && str2.split(C7198a.i.f17663b).length > 0) {
                                        m28818o = C7717af.m26245a((Object) str2.split(C7198a.i.f17663b)[1]);
                                        break;
                                    }
                                }
                            }
                            m28818o = 20;
                        } else {
                            if (m28762a != null && m28762a.m28818o() > 0) {
                                m28818o = m28762a.m28818o();
                            }
                            m28818o = 20;
                        }
                        if (m28818o >= 0) {
                            excuteEndCardShowTask(m28818o);
                        } else {
                            excuteEndCardShowTask(20);
                        }
                    }
                } catch (Throwable th) {
                    C7712aa.m26196b(MBridgeBaseView.TAG, th.getMessage(), th);
                }
            }
            setHtmlSource(C8529h.m28940a().m28944b(mo28313a));
            if (TextUtils.isEmpty(this.f23702s)) {
                C7712aa.m26192a(MBridgeBaseView.TAG, "load url:" + mo28313a);
                this.f23700q.loadUrl(mo28313a);
            } else {
                C7712aa.m26192a(MBridgeBaseView.TAG, "load html...");
                this.f23700q.loadDataWithBaseURL(mo28313a, this.f23702s, "text/html", C7963C.UTF8_NAME, null);
            }
        } else {
            reportRenderResult("PL URL IS NULL", 3);
            this.f23613e.mo28042a(127, "");
            this.f23613e.mo28042a(129, "");
        }
        this.f23707x = false;
    }

    public void reportRenderResult(String str, int i2) {
        if (this.f23610b == null || this.f23704u) {
            return;
        }
        C7601n c7601n = new C7601n();
        c7601n.m25634n(this.f23610b.getRequestId());
        c7601n.m25638p(this.f23610b.getRequestIdNotice());
        c7601n.m25642r(this.f23610b.getId());
        c7601n.m25615e(i2);
        c7601n.m25648u(String.valueOf(System.currentTimeMillis() - this.f23685F));
        c7601n.m25646t(str);
        String str2 = "2";
        if (this.f23610b.getAdType() == 287) {
            c7601n.m25622h("3");
        } else if (this.f23610b.getAdType() == 94) {
            c7601n.m25622h("1");
        } else if (this.f23610b.getAdType() == 42) {
            c7601n.m25622h("2");
        }
        if (this.f23610b.isMraid()) {
            c7601n.m25606b(C7601n.f20431a);
        } else {
            c7601n.m25618f(this.f23610b.getendcard_url());
            if (C7722ak.m26318b(this.f23610b.getendcard_url()) && this.f23610b.getendcard_url().contains(".zip")) {
                str2 = "1";
            }
            c7601n.m25620g(str2);
            c7601n.m25606b(C7601n.f20432b);
        }
        C7698n.m26107b(c7601n, this.f23705v, this.f23610b);
    }

    public void startCounterEndCardShowTimer() {
        try {
            String str = this.f23610b.getendcard_url();
            if (C7722ak.m26318b(str) && str.contains("wfl=1")) {
                String[] split = str.split(C7198a.i.f17665c);
                int i2 = 15;
                if (split != null && split.length > 0) {
                    for (String str2 : split) {
                        if (C7722ak.m26318b(str2) && str2.contains("timeout") && str2.split(C7198a.i.f17663b) != null && str2.split(C7198a.i.f17663b).length > 0) {
                            i2 = C7717af.m26245a((Object) str2.split(C7198a.i.f17663b)[1]);
                        }
                    }
                }
                executeEndCardShow(i2);
            }
        } catch (Throwable th) {
            C7712aa.m26192a(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void defaultShow() {
        super.defaultShow();
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8507g
    public void notifyCloseBtn(int i2) {
        if (i2 == 0) {
            this.f23688I = true;
        } else {
            if (i2 != 1) {
                return;
            }
            this.f23689J = true;
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8507g
    public void toggleCloseBtn(int i2) {
        int visibility = this.f23699p.getVisibility();
        if (i2 == 1) {
            this.f23687H = true;
            visibility = 0;
        } else if (i2 == 2) {
            this.f23687H = false;
            if (this.f23707x) {
                if (!this.f23696Q && !this.f23688I) {
                    this.f23696Q = true;
                    int i3 = this.f23681B;
                    if (i3 == 0) {
                        this.f23691L = true;
                    } else {
                        this.f23691L = false;
                        if (i3 > -1) {
                            this.f23701r.postDelayed(new RunnableC8334e(this), this.f23681B * 1000);
                        }
                    }
                }
            } else if (!this.f23695P && !this.f23688I) {
                this.f23695P = true;
                int i4 = this.f23680A;
                if (i4 == 0) {
                    this.f23690K = true;
                } else {
                    this.f23690K = false;
                    if (i4 > -1) {
                        this.f23701r.postDelayed(new RunnableC8333d(this), this.f23680A * 1000);
                    }
                }
            }
            visibility = 8;
        }
        setCloseVisible(visibility);
    }

    /* renamed from: com.mbridge.msdk.video.module.MBridgeH5EndCardView$d */
    private class RunnableC8333d implements Runnable {

        /* renamed from: b */
        private MBridgeH5EndCardView f23723b;

        public RunnableC8333d(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f23723b = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f23723b;
            if (mBridgeH5EndCardView != null) {
                mBridgeH5EndCardView.f23690K = true;
            }
        }
    }

    /* renamed from: com.mbridge.msdk.video.module.MBridgeH5EndCardView$e */
    private class RunnableC8334e implements Runnable {

        /* renamed from: b */
        private MBridgeH5EndCardView f23725b;

        public RunnableC8334e(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f23725b = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f23725b;
            if (mBridgeH5EndCardView != null) {
                mBridgeH5EndCardView.f23691L = true;
            }
        }
    }

    public void handlerPlayableException(String str) {
        if (this.f23704u) {
            return;
        }
        this.f23704u = true;
        this.f23703t = false;
        if (this.f23610b != null) {
            C7601n c7601n = new C7601n();
            c7601n.m25634n(this.f23610b.getRequestId());
            c7601n.m25638p(this.f23610b.getRequestIdNotice());
            c7601n.m25642r(this.f23610b.getId());
            c7601n.m25646t(str);
            C7698n.m26109d(c7601n, this.f23609a.getApplicationContext(), this.f23705v);
        }
    }

    public void webviewshow() {
        WindVaneWebView windVaneWebView = this.f23700q;
        if (windVaneWebView != null) {
            windVaneWebView.post(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeH5EndCardView.4
                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    try {
                        C7712aa.m26192a(MBridgeBaseView.TAG, "webviewshow");
                        try {
                            int[] iArr = new int[2];
                            MBridgeH5EndCardView.this.f23700q.getLocationOnScreen(iArr);
                            C7712aa.m26198d(MBridgeBaseView.TAG, "coordinate:" + iArr[0] + "--" + iArr[1]);
                            JSONObject jSONObject = new JSONObject();
                            Context m25238g = C7535b.m25216d().m25238g();
                            if (m25238g != null) {
                                jSONObject.put("startX", C7717af.m26244a(m25238g, iArr[0]));
                                jSONObject.put("startY", C7717af.m26244a(m25238g, iArr[1]));
                                jSONObject.put(C7604a.f20487k, C7717af.m26287e(m25238g));
                            }
                            str = jSONObject.toString();
                        } catch (Throwable th) {
                            C7712aa.m26196b(MBridgeBaseView.TAG, th.getMessage(), th);
                            str = "";
                        }
                        C7883g.m27078a().m27080a((WebView) MBridgeH5EndCardView.this.f23700q, "webviewshow", Base64.encodeToString(str.toString().getBytes(), 2));
                        MBridgeH5EndCardView.this.f23613e.mo28042a(109, "");
                        MBridgeH5EndCardView.m28349d(MBridgeH5EndCardView.this);
                        MBridgeH5EndCardView.this.startCounterEndCardShowTimer();
                        C7883g.m27078a().m27080a((WebView) MBridgeH5EndCardView.this.f23700q, "oncutoutfetched", Base64.encodeToString(MBridgeH5EndCardView.this.f23694O.getBytes(), 0));
                        MBridgeH5EndCardView.m28353f(MBridgeH5EndCardView.this);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            });
        }
    }

    public void orientation(Configuration configuration) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (configuration.orientation == 2) {
                jSONObject.put("orientation", "landscape");
            } else {
                jSONObject.put("orientation", "portrait");
            }
            C7883g.m27078a().m27080a((WebView) this.f23700q, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public boolean canBackPress() {
        ImageView imageView = this.f23699p;
        return imageView != null && imageView.getVisibility() == 0;
    }

    public boolean isLoadSuccess() {
        return this.f23703t;
    }

    public void setUnitId(String str) {
        this.f23705v = str;
    }

    public void setCloseDelayShowTime(int i2) {
        this.f23680A = i2;
    }

    public void setPlayCloseBtnTm(int i2) {
        this.f23681B = i2;
    }

    public void setHtmlSource(String str) {
        this.f23702s = str;
    }

    public void setCloseVisible(int i2) {
        if (this.f23614f) {
            this.f23699p.setVisibility(i2);
        }
    }

    public void setCloseVisibleForMraid(int i2) {
        if (this.f23614f) {
            this.f23692M = true;
            if (i2 == 4) {
                this.f23699p.setImageDrawable(new ColorDrawable(16711680));
            } else {
                this.f23699p.setImageResource(findDrawable("mbridge_reward_close"));
            }
            this.f23699p.setVisibility(0);
        }
    }

    /* renamed from: b */
    protected RelativeLayout.LayoutParams mo28314b() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    /* renamed from: e */
    protected void mo28325e() {
        if (this.f23614f) {
            setMatchParent();
        }
    }

    /* renamed from: a */
    protected String mo28313a() {
        String endScreenUrl;
        if (this.f23610b != null) {
            this.f23686G = true;
            if (this.f23610b.isMraid()) {
                this.f23709z = false;
                String mraid = this.f23610b.getMraid();
                if (!TextUtils.isEmpty(mraid)) {
                    File file = new File(mraid);
                    try {
                        if (file.exists() && file.isFile() && file.canRead()) {
                            endScreenUrl = "file:////" + mraid;
                        } else {
                            endScreenUrl = this.f23610b.getEndScreenUrl();
                        }
                        return endScreenUrl;
                    } catch (Throwable th) {
                        if (!MBridgeConstans.DEBUG) {
                            return mraid;
                        }
                        th.printStackTrace();
                        return mraid;
                    }
                }
                return this.f23610b.getEndScreenUrl();
            }
            String str = this.f23610b.getendcard_url();
            if (!C7722ak.m26317a(str)) {
                this.f23709z = true;
                String m28939b = C8528g.m28933a().m28939b(str);
                if (TextUtils.isEmpty(m28939b)) {
                    try {
                        String path = Uri.parse(str).getPath();
                        if (!TextUtils.isEmpty(path) && path.toLowerCase().endsWith(".zip")) {
                            String endScreenUrl2 = this.f23610b.getEndScreenUrl();
                            if (TextUtils.isEmpty(endScreenUrl2)) {
                                return null;
                            }
                            this.f23709z = false;
                            excuteTask();
                            return endScreenUrl2;
                        }
                    } catch (Throwable th2) {
                        C7712aa.m26198d(MBridgeBaseView.TAG, th2.getMessage());
                    }
                    return str + "&native_adtype=" + this.f23610b.getAdType();
                }
                return m28939b + "&native_adtype=" + this.f23610b.getAdType();
            }
            this.f23709z = false;
            return this.f23610b.getEndScreenUrl();
        }
        this.f23686G = false;
        return null;
    }

    /* renamed from: com.mbridge.msdk.video.module.MBridgeH5EndCardView$f */
    private class RunnableC8335f implements Runnable {

        /* renamed from: b */
        private MBridgeH5EndCardView f23727b;

        public RunnableC8335f(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f23727b = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f23727b;
            if (mBridgeH5EndCardView != null) {
                if (!mBridgeH5EndCardView.f23692M) {
                    MBridgeH5EndCardView.this.setCloseVisible(0);
                }
                this.f23727b.f23687H = true;
            }
        }
    }

    public void excuteTask() {
        if (this.f23709z || this.f23680A <= -1) {
            return;
        }
        this.f23701r.postDelayed(new RunnableC8335f(this), this.f23680A * 1000);
    }

    /* renamed from: com.mbridge.msdk.video.module.MBridgeH5EndCardView$b */
    private class RunnableC8331b implements Runnable {

        /* renamed from: b */
        private MBridgeH5EndCardView f23719b;

        public RunnableC8331b(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f23719b = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f23719b;
            if (mBridgeH5EndCardView == null || mBridgeH5EndCardView.f23683D) {
                return;
            }
            this.f23719b.f23683D = true;
            this.f23719b.f23703t = false;
            MBridgeH5EndCardView.this.reportRenderResult("timeout", 5);
            this.f23719b.f23613e.mo28042a(127, "");
            C7712aa.m26192a(MBridgeBaseView.TAG, "notify TYPE_NOTIFY_SHOW_NATIVE_ENDCARD");
        }
    }

    public void executeEndCardShow(int i2) {
        this.f23701r.postDelayed(new RunnableC8331b(this), i2 * 1000);
    }

    public void excuteEndCardShowTask(int i2) {
        this.f23701r.postDelayed(new RunnableC8332c(this, i2), i2 * 1000);
    }

    /* renamed from: com.mbridge.msdk.video.module.MBridgeH5EndCardView$c */
    private static class RunnableC8332c implements Runnable {

        /* renamed from: a */
        private MBridgeH5EndCardView f23720a;

        /* renamed from: b */
        private int f23721b;

        public RunnableC8332c(MBridgeH5EndCardView mBridgeH5EndCardView, int i2) {
            this.f23720a = mBridgeH5EndCardView;
            this.f23721b = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f23720a;
            if (mBridgeH5EndCardView == null || mBridgeH5EndCardView.f23610b == null) {
                return;
            }
            try {
                if (!this.f23720a.f23682C) {
                    this.f23720a.f23682C = true;
                    C7601n c7601n = new C7601n("2000043", 12, (this.f23721b * 1000) + "", this.f23720a.f23610b.getendcard_url(), this.f23720a.f23610b.getId(), this.f23720a.f23705v, "ready timeout", (C7722ak.m26318b(this.f23720a.f23610b.getendcard_url()) && this.f23720a.f23610b.getendcard_url().contains(".zip")) ? "1" : "2");
                    try {
                        if (this.f23720a.f23610b.getAdType() == 287) {
                            c7601n.m25622h("3");
                        } else if (this.f23720a.f23610b.getAdType() == 94) {
                            c7601n.m25622h("1");
                        } else if (this.f23720a.f23610b.getAdType() == 42) {
                            c7601n.m25622h("2");
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    c7601n.m25634n(this.f23720a.f23610b.getRequestId());
                    c7601n.m25636o(this.f23720a.f23610b.getCurrentLRid());
                    c7601n.m25638p(this.f23720a.f23610b.getRequestIdNotice());
                    c7601n.m25609c(this.f23720a.f23610b.getAdSpaceT());
                    MBridgeH5EndCardView.m28345b(c7601n, this.f23720a.f23610b);
                    C7698n.m26103a(c7601n, this.f23720a.f23705v, this.f23720a.f23610b);
                    this.f23720a.isLoadSuccess();
                    return;
                }
                C7712aa.m26195b(MBridgeBaseView.TAG, "insertEndCardReadyState hasInsertLoadEndCardReport true return");
            } catch (Throwable th) {
                C7712aa.m26196b(MBridgeBaseView.TAG, th.getMessage(), th);
            }
        }
    }

    public boolean isPlayable() {
        return this.f23709z;
    }

    public void onBackPress() {
        boolean z;
        if (this.f23687H || (((z = this.f23688I) && this.f23689J) || (!(z || !this.f23690K || this.f23707x) || (!z && this.f23691L && this.f23707x)))) {
            onCloseViewClick();
        }
    }

    public void setLoadPlayable(boolean z) {
        this.f23707x = z;
    }

    public void release() {
        Handler handler = this.f23701r;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f23701r = null;
        }
        Handler handler2 = this.f23706w;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.f23706w = null;
        }
        this.f23698o.removeAllViews();
        C7697m.m26065a().m26080a(this.f23610b);
        this.f23700q.release();
        this.f23700q = null;
    }

    public void volumeChange(double d2) {
        C7870a.m27039a().m27042a(this.f23700q, d2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.f23610b == null || !this.f23610b.isMraid()) {
            return;
        }
        if (z) {
            C7870a.m27039a().m27050b(this.f23700q, C7069a.f16126e);
        } else {
            C7870a.m27039a().m27050b(this.f23700q, "false");
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (i2 != 0 || this.f23693N) {
            return;
        }
        this.f23693N = true;
        setFocusableInTouchMode(true);
        requestFocus();
        requestFocusFromTouch();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void open(String str) {
        try {
            String clickURL = this.f23610b.getClickURL();
            if (!TextUtils.isEmpty(str)) {
                this.f23610b.setClickURL(str);
                CampaignEx mraidCampaign = getMraidCampaign();
                if (mraidCampaign != null) {
                    new C7700p(getContext()).m26122b(mraidCampaign.getRequestId(), mraidCampaign.getRequestIdNotice(), mraidCampaign.getId(), this.f23705v, str, this.f23610b.isBidCampaign());
                }
            }
            C7357a c7357a = new C7357a(getContext(), this.f23705v);
            c7357a.m24482a(this);
            c7357a.m24483a(this.f23610b);
            this.f23610b.setClickURL(clickURL);
            this.f23613e.mo28042a(126, "");
        } catch (Exception e2) {
            C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void close() {
        try {
            onCloseViewClick();
        } catch (Exception e2) {
            C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void unload() {
        close();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public CampaignEx getMraidCampaign() {
        return this.f23610b;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void useCustomClose(boolean z) {
        try {
            setCloseVisibleForMraid(z ? 4 : 0);
        } catch (Exception e2) {
            C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void setNotchValue(String str, int i2, int i3, int i4, int i5) {
        this.f23694O = str;
        if (this.f23610b == null || this.f23610b.getAdSpaceT() == 2) {
            return;
        }
        C7712aa.m26198d(MBridgeBaseView.TAG, "NOTCH H5ENDCARD " + String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f23699p.getLayoutParams();
        int m26267b = C7717af.m26267b(getContext(), 20.0f);
        layoutParams.setMargins(i2 + m26267b, i4 + m26267b, i3 + m26267b, i5 + m26267b);
        this.f23699p.setLayoutParams(layoutParams);
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onStartRedirection(Campaign campaign, String str) {
        C7716ae.m26233a(campaign, this);
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onFinishRedirection(Campaign campaign, String str) {
        C7716ae.m26235b(campaign, this);
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onRedirectionFailed(Campaign campaign, String str) {
        C7716ae.m26235b(campaign, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m28345b(C7601n c7601n, CampaignEx campaignEx) {
        try {
            C8521c m28762a = C8520b.m28756a().m28762a(C7535b.m25216d().m25239h(), campaignEx.getCampaignUnitId());
            if (m28762a != null) {
                c7601n.m25630l(m28762a.m28812l());
            }
            C8519a m28768b = C8520b.m28756a().m28768b();
            if (m28768b != null) {
                c7601n.m25628k(m28768b.m28743c());
            }
        } catch (Exception e2) {
            C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m28341a(MBridgeH5EndCardView mBridgeH5EndCardView, long j2, boolean z) {
        String str;
        int i2;
        int i3;
        try {
            if (mBridgeH5EndCardView.f23682C) {
                return;
            }
            mBridgeH5EndCardView.f23682C = true;
            String str2 = (C7722ak.m26318b(mBridgeH5EndCardView.f23610b.getendcard_url()) && mBridgeH5EndCardView.f23610b.getendcard_url().contains(".zip")) ? "1" : "2";
            if (z) {
                str = "ready timeout";
                i2 = 12;
                i3 = 2;
            } else if (mBridgeH5EndCardView.f23684E == 2) {
                str = "ready no";
                i2 = 11;
                i3 = 3;
            } else {
                str = "ready yes";
                i2 = 10;
                i3 = 1;
            }
            String str3 = str;
            String str4 = str;
            int i4 = i3;
            C7601n c7601n = new C7601n("2000043", i2, j2 + "", mBridgeH5EndCardView.f23610b.getendcard_url(), mBridgeH5EndCardView.f23610b.getId(), mBridgeH5EndCardView.f23705v, str3, str2);
            try {
                if (mBridgeH5EndCardView.f23610b.getAdType() == 287) {
                    c7601n.m25622h("3");
                } else if (mBridgeH5EndCardView.f23610b.getAdType() == 94) {
                    c7601n.m25622h("1");
                } else if (mBridgeH5EndCardView.f23610b.getAdType() == 42) {
                    c7601n.m25622h("2");
                }
            } catch (NullPointerException e2) {
                e2.printStackTrace();
            }
            c7601n.m25634n(mBridgeH5EndCardView.f23610b.getRequestId());
            c7601n.m25636o(mBridgeH5EndCardView.f23610b.getCurrentLRid());
            c7601n.m25638p(mBridgeH5EndCardView.f23610b.getRequestIdNotice());
            c7601n.m25609c(mBridgeH5EndCardView.f23610b.getAdSpaceT());
            m28345b(c7601n, mBridgeH5EndCardView.f23610b);
            C7698n.m26103a(c7601n, mBridgeH5EndCardView.f23705v, mBridgeH5EndCardView.f23610b);
            if (mBridgeH5EndCardView.isLoadSuccess() || i4 != 1) {
                return;
            }
            c7601n.m25615e(i4);
            c7601n.m25648u(String.valueOf(j2));
            c7601n.m25642r(mBridgeH5EndCardView.f23610b.getId());
            c7601n.m25646t(str4);
            if (mBridgeH5EndCardView.f23610b.isMraid()) {
                c7601n.m25606b(C7601n.f20431a);
            } else {
                c7601n.m25618f(mBridgeH5EndCardView.f23610b.getendcard_url());
                c7601n.m25620g(str2);
                c7601n.m25606b(C7601n.f20432b);
            }
            C7698n.m26107b(c7601n, mBridgeH5EndCardView.f23705v, mBridgeH5EndCardView.f23610b);
        } catch (Throwable th) {
            C7712aa.m26196b(MBridgeBaseView.TAG, th.getMessage(), th);
        }
    }

    /* renamed from: d */
    static /* synthetic */ void m28349d(MBridgeH5EndCardView mBridgeH5EndCardView) {
        if (mBridgeH5EndCardView.f23610b == null || !mBridgeH5EndCardView.f23610b.isMraid()) {
            return;
        }
        int i2 = mBridgeH5EndCardView.getResources().getConfiguration().orientation;
        String str = AdError.UNDEFINED_DOMAIN;
        if (i2 != 0) {
            if (i2 == 1) {
                str = "portrait";
            } else if (i2 == 2) {
                str = "landscape";
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("orientation", str);
            jSONObject.put("locked", C7069a.f16126e);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("placementType", "Interstitial");
        hashMap.put("state", "default");
        hashMap.put("viewable", C7069a.f16126e);
        hashMap.put("currentAppOrientation", jSONObject);
        if (mBridgeH5EndCardView.getContext() instanceof Activity) {
            float m26444l = C7748w.m26444l(mBridgeH5EndCardView.getContext());
            float m26446m = C7748w.m26446m(mBridgeH5EndCardView.getContext());
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) mBridgeH5EndCardView.getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            float f2 = displayMetrics.widthPixels;
            float f3 = displayMetrics.heightPixels;
            C7870a.m27039a().m27048b(mBridgeH5EndCardView.f23700q, m26444l, m26446m);
            C7870a.m27039a().m27051c(mBridgeH5EndCardView.f23700q, f2, f3);
        }
        C7870a.m27039a().m27044a(mBridgeH5EndCardView.f23700q, r7.getLeft(), mBridgeH5EndCardView.f23700q.getTop(), mBridgeH5EndCardView.f23700q.getWidth(), mBridgeH5EndCardView.f23700q.getHeight());
        C7870a.m27039a().m27049b(mBridgeH5EndCardView.f23700q, r13.getLeft(), mBridgeH5EndCardView.f23700q.getTop(), mBridgeH5EndCardView.f23700q.getWidth(), mBridgeH5EndCardView.f23700q.getHeight());
        C7870a.m27039a().m27047a(mBridgeH5EndCardView.f23700q, hashMap);
        C7870a.m27039a().m27042a(mBridgeH5EndCardView.f23700q, C7873d.f21888a);
        C7870a.m27039a().m27041a(mBridgeH5EndCardView.f23700q);
    }

    /* renamed from: f */
    static /* synthetic */ void m28353f(MBridgeH5EndCardView mBridgeH5EndCardView) {
        if (mBridgeH5EndCardView.f23610b != null) {
            mBridgeH5EndCardView.f23610b.setCampaignUnitId(mBridgeH5EndCardView.f23705v);
            C7532b.m25161a().m25180c(mBridgeH5EndCardView.f23705v + "_1");
            C7532b.m25161a().m25173a(mBridgeH5EndCardView.f23705v + "_2", mBridgeH5EndCardView.f23610b);
        }
        if (mBridgeH5EndCardView.f23610b == null || !mBridgeH5EndCardView.f23610b.isMraid()) {
            return;
        }
        ImageView imageView = new ImageView(C7535b.m25216d().m25238g());
        imageView.setBackgroundResource(C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_reward_notice", "drawable"));
        ImageView imageView2 = mBridgeH5EndCardView.f23699p;
        RelativeLayout.LayoutParams layoutParams = imageView2 != null ? (RelativeLayout.LayoutParams) imageView2.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C7717af.m26267b(C7535b.m25216d().m25238g(), 12.0f), C7717af.m26267b(C7535b.m25216d().m25238g(), 12.0f));
        layoutParams2.addRule(9);
        layoutParams2.addRule(10);
        if (layoutParams != null) {
            layoutParams2.leftMargin = layoutParams.rightMargin;
            layoutParams2.topMargin = layoutParams.topMargin;
            layoutParams2.width = layoutParams.width;
            layoutParams2.height = layoutParams.height;
        } else {
            layoutParams2.leftMargin = C7717af.m26267b(C7535b.m25216d().m25238g(), 12.0f);
            layoutParams2.topMargin = C7717af.m26267b(C7535b.m25216d().m25238g(), 12.0f);
        }
        mBridgeH5EndCardView.addView(imageView, layoutParams2);
        C7717af.m26256a(4, imageView, mBridgeH5EndCardView.f23610b, C7535b.m25216d().m25238g(), false, new InterfaceC7530a() { // from class: com.mbridge.msdk.video.module.MBridgeH5EndCardView.5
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
                    C7712aa.m26196b(MBridgeBaseView.TAG, th.getMessage(), th);
                    str = "";
                }
                C7883g.m27078a().m27080a((WebView) MBridgeH5EndCardView.this.f23700q, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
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
                    C7712aa.m26196b(MBridgeBaseView.TAG, th.getMessage(), th);
                    str = "";
                }
                C7883g.m27078a().m27080a((WebView) MBridgeH5EndCardView.this.f23700q, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
            }

            @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
            /* renamed from: a */
            public final void mo24073a(String str) {
                String str2;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (C7535b.m25216d().m25238g() != null) {
                        jSONObject.put("status", 2);
                    }
                    str2 = jSONObject.toString();
                } catch (Throwable th) {
                    C7712aa.m26196b(MBridgeBaseView.TAG, th.getMessage(), th);
                    str2 = "";
                }
                C7883g.m27078a().m27080a((WebView) MBridgeH5EndCardView.this.f23700q, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
            }
        });
    }
}
