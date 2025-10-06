package com.mbridge.msdk.video.p396bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.material.badge.BadgeDrawable;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.InterfaceC7370h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.mbsignalcommon.base.C7863c;
import com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b;
import com.mbridge.msdk.mbsignalcommon.p379b.C7857a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.video.p396bt.p397a.C8221c;
import com.mbridge.msdk.video.signal.p419a.C8404j;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MBridgeBTWebView extends BTBaseView implements InterfaceC7370h, InterfaceC7871b {

    /* renamed from: p */
    private String f23320p;

    /* renamed from: q */
    private String f23321q;

    /* renamed from: r */
    private String f23322r;

    /* renamed from: s */
    private boolean f23323s;

    /* renamed from: t */
    private ImageView f23324t;

    /* renamed from: u */
    private boolean f23325u;

    /* renamed from: v */
    private C8521c f23326v;

    /* renamed from: w */
    private List<CampaignEx> f23327w;

    /* renamed from: x */
    private WindVaneWebView f23328x;

    /* renamed from: y */
    private C8404j f23329y;

    /* renamed from: z */
    private WebView f23330z;

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void expand(String str, boolean z) {
    }

    public C8521c getRewardUnitSetting() {
        return this.f23326v;
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView
    public void setRewardUnitSetting(C8521c c8521c) {
        this.f23326v = c8521c;
    }

    public List<CampaignEx> getCampaigns() {
        return this.f23327w;
    }

    public void setCampaigns(List<CampaignEx> list) {
        this.f23327w = list;
    }

    public void setCreateWebView(WebView webView) {
        this.f23330z = webView;
    }

    public String getFileURL() {
        return this.f23320p;
    }

    public void setFileURL(String str) {
        this.f23320p = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean contains = str.contains("play.google.com");
        setWebviewClickable(!contains);
        if (contains) {
            C7863c c7863c = new C7863c();
            WindVaneWebView windVaneWebView = this.f23328x;
            if (windVaneWebView != null) {
                windVaneWebView.setFilter(c7863c);
            }
        }
    }

    public String getFilePath() {
        return this.f23321q;
    }

    public void setFilePath(String str) {
        this.f23321q = str;
    }

    public String getHtml() {
        return this.f23322r;
    }

    public void setHtml(String str) {
        this.f23322r = str;
    }

    public WindVaneWebView getWebView() {
        return this.f23328x;
    }

    public MBridgeBTWebView(Context context) {
        super(context);
        this.f23323s = false;
        this.f23325u = false;
    }

    public MBridgeBTWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23323s = false;
        this.f23325u = false;
    }

    public void setWebviewClickable(boolean z) {
        WindVaneWebView windVaneWebView = this.f23328x;
        if (windVaneWebView != null) {
            windVaneWebView.setClickable(z);
        }
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView
    public void init(Context context) {
        WindVaneWebView windVaneWebView = new WindVaneWebView(context);
        this.f23328x = windVaneWebView;
        windVaneWebView.setBackgroundColor(0);
        this.f23328x.setVisibility(0);
        C8404j c8404j = new C8404j(null, this.f23134b, this.f23327w);
        this.f23329y = c8404j;
        c8404j.mo28513a(this.f23135c);
        this.f23328x.setObject(this.f23329y);
        this.f23328x.setMraidObject(this);
        this.f23328x.setWebViewListener(new C7857a() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTWebView.1
            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a
            /* renamed from: a */
            public final void mo27011a(Object obj) {
                super.mo27011a(obj);
                try {
                    String str = "";
                    String mo28519c = MBridgeBTWebView.this.f23329y != null ? MBridgeBTWebView.this.f23329y.mo28519c() : "";
                    if (!TextUtils.isEmpty(mo28519c)) {
                        str = Base64.encodeToString(mo28519c.getBytes(), 2);
                        C7712aa.m26192a("RVWindVaneWebView", "getEndScreenInfo success");
                    } else {
                        C7712aa.m26192a("RVWindVaneWebView", "getEndScreenInfo failed");
                    }
                    C7883g.m27078a().m27081a(obj, str);
                } catch (Throwable th) {
                    C7712aa.m26192a("RVWindVaneWebView", th.getMessage());
                }
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24038a(WebView webView, String str) {
                super.mo24038a(webView, str);
                if (MBridgeBTWebView.this.f23330z != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", MBridgeBTWebView.this.f23136d);
                        jSONObject.put("code", BTBaseView.f23131n);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("id", MBridgeBTWebView.this.f23136d);
                        jSONObject2.put("result", 1);
                        jSONObject.put("data", jSONObject2);
                        C7883g.m27078a().m27080a(MBridgeBTWebView.this.f23330z, "onWebviewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e2) {
                        C8221c.m27912a().m27935a(MBridgeBTWebView.this.f23330z, e2.getMessage());
                        C7712aa.m26192a("RVWindVaneWebView", e2.getMessage());
                    }
                }
                C7883g.m27078a().m27079a(MBridgeBTWebView.this.f23328x);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24036a(WebView webView, int i2, String str, String str2) {
                super.mo24036a(webView, i2, str, str2);
                if (MBridgeBTWebView.this.f23330z != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", MBridgeBTWebView.this.f23136d);
                        jSONObject.put("code", BTBaseView.f23131n);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("id", MBridgeBTWebView.this.f23136d);
                        jSONObject2.put("result", 2);
                        jSONObject2.put("error", str);
                        jSONObject.put("data", jSONObject2);
                        C7883g.m27078a().m27080a(MBridgeBTWebView.this.f23330z, "onWebviewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e2) {
                        C8221c.m27912a().m27935a(MBridgeBTWebView.this.f23330z, e2.getMessage());
                        C7712aa.m26192a("RVWindVaneWebView", e2.getMessage());
                    }
                }
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24037a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.mo24037a(webView, sslErrorHandler, sslError);
                if (MBridgeBTWebView.this.f23330z != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", MBridgeBTWebView.this.f23136d);
                        jSONObject.put("code", BTBaseView.f23131n);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("id", MBridgeBTWebView.this.f23136d);
                        jSONObject2.put("result", 2);
                        jSONObject2.put("error", sslError.toString());
                        jSONObject.put("data", jSONObject2);
                        C7883g.m27078a().m27080a(MBridgeBTWebView.this.f23330z, "onWebviewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e2) {
                        C8221c.m27912a().m27935a(MBridgeBTWebView.this.f23330z, e2.getMessage());
                        C7712aa.m26192a("RVWindVaneWebView", e2.getMessage());
                    }
                }
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24035a(WebView webView, int i2) {
                super.mo24035a(webView, i2);
            }
        });
        addView(this.f23328x, new FrameLayout.LayoutParams(-1, -1));
        setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTWebView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MBridgeBTWebView.this.f23330z != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", BTBaseView.f23131n);
                        jSONObject.put("id", MBridgeBTWebView.this.f23136d);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", String.valueOf(view.getX()));
                        jSONObject2.put("y", String.valueOf(view.getY()));
                        jSONObject.put("data", jSONObject2);
                        C7883g.m27078a().m27080a(MBridgeBTWebView.this.f23330z, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception unused) {
                        C8221c.m27912a().m27936a(MBridgeBTWebView.this.f23330z, "onClicked", MBridgeBTWebView.this.f23136d);
                    }
                }
            }
        });
        try {
            ImageView imageView = new ImageView(getContext());
            this.f23324t = imageView;
            imageView.setImageResource(findDrawable("mbridge_reward_close"));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(96, 96);
            layoutParams.gravity = BadgeDrawable.TOP_END;
            layoutParams.setMargins(30, 30, 30, 30);
            this.f23324t.setLayoutParams(layoutParams);
            this.f23324t.setVisibility(this.f23323s ? 4 : 8);
            if (this.f23134b != null && this.f23134b.isMraid()) {
                this.f23324t.setVisibility(4);
            }
            this.f23324t.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTWebView.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MBridgeBTWebView.this.close();
                }
            });
            addView(this.f23324t);
        } catch (Throwable th) {
            C7712aa.m26192a(BTBaseView.TAG, th.getMessage());
        }
    }

    public void setWebViewRid(String str) {
        WindVaneWebView windVaneWebView = this.f23328x;
        if (windVaneWebView != null) {
            windVaneWebView.setRid(str);
        }
    }

    public void setWebViewLocalRequestId(String str) {
        WindVaneWebView windVaneWebView = this.f23328x;
        if (windVaneWebView != null) {
            windVaneWebView.setLocalRequestId(str);
        }
    }

    public void setTempTypeForMetrics(int i2) {
        WindVaneWebView windVaneWebView = this.f23328x;
        if (windVaneWebView != null) {
            windVaneWebView.setTempTypeForMetrics(i2);
        }
    }

    public void preload() {
        if (!TextUtils.isEmpty(this.f23320p)) {
            this.f23328x.loadUrl(this.f23320p);
        } else if (!TextUtils.isEmpty(this.f23321q)) {
            this.f23328x.loadUrl(this.f23321q);
        } else {
            if (TextUtils.isEmpty(this.f23322r)) {
                return;
            }
            this.f23328x.loadDataWithBaseURL("", this.f23322r, "text/html", C7963C.UTF8_NAME, null);
        }
    }

    public void webviewLoad(int i2) {
        if (this.f23329y == null) {
            this.f23329y = new C8404j(null, this.f23134b, this.f23327w);
        }
        if (this.f23134b != null) {
            this.f23329y.m28562a(this.f23134b);
        } else {
            List<CampaignEx> list = this.f23327w;
            if (list != null && list.size() > 0) {
                this.f23329y.m28563a(this.f23327w);
                if (this.f23327w.size() == 1) {
                    this.f23329y.m28562a(this.f23327w.get(0));
                }
            }
        }
        C8521c c8521c = this.f23326v;
        if (c8521c != null) {
            this.f23329y.mo28512a(c8521c);
        }
        this.f23329y.mo28513a(this.f23135c);
        this.f23329y.m28564c(this.f23136d);
        if (i2 == 1) {
            this.f23329y.m28569n();
        }
        WindVaneWebView windVaneWebView = this.f23328x;
        if (windVaneWebView != null) {
            windVaneWebView.setObject(this.f23329y);
        }
        if (this.f23134b != null && this.f23134b.isMraid()) {
            this.f23324t.setVisibility(4);
        }
        preload();
    }

    public boolean webviewReload() {
        WindVaneWebView windVaneWebView = this.f23328x;
        if (windVaneWebView == null) {
            return false;
        }
        windVaneWebView.reload();
        return true;
    }

    public boolean webviewGoBack() {
        WindVaneWebView windVaneWebView = this.f23328x;
        if (windVaneWebView == null || !windVaneWebView.canGoBack()) {
            return false;
        }
        this.f23328x.goBack();
        return true;
    }

    public boolean webviewGoForward() {
        WindVaneWebView windVaneWebView = this.f23328x;
        if (windVaneWebView == null || !windVaneWebView.canGoForward()) {
            return false;
        }
        this.f23328x.goForward();
        return true;
    }

    public void broadcast(String str, JSONObject jSONObject) {
        if (this.f23328x != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", f23131n);
                jSONObject2.put("id", this.f23136d);
                jSONObject2.put(C7198a.h.f17604k0, str);
                jSONObject2.put("data", jSONObject);
                C7883g.m27078a().m27080a((WebView) this.f23328x, "broadcast", Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception unused) {
                C8221c.m27912a().m27936a((WebView) this.f23328x, "broadcast", this.f23136d);
            }
        }
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        if (this.f23328x != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (configuration.orientation == 2) {
                    jSONObject.put("orientation", "landscape");
                } else {
                    jSONObject.put("orientation", "portrait");
                }
                jSONObject.put("instanceId", this.f23136d);
                C7883g.m27078a().m27080a((WebView) this.f23328x, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void onBackPressed() {
        if (this.f23328x != null) {
            C8221c.m27912a().m27936a((WebView) this.f23328x, "onSystemBackPressed", this.f23136d);
        }
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView
    public void onDestory() {
        if (this.f23325u) {
            return;
        }
        this.f23325u = true;
        try {
            if (this.f23328x != null) {
                C8221c.m27912a().m27936a((WebView) this.f23328x, "onSystemDestory", this.f23136d);
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTWebView.4
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (MBridgeBTWebView.this.f23328x != null) {
                            MBridgeBTWebView.this.f23328x.clearWebView();
                            C7697m.m26065a().m26080a(MBridgeBTWebView.this.f23134b);
                            MBridgeBTWebView.this.f23328x.release();
                        }
                        MBridgeBTWebView.this.f23320p = null;
                        MBridgeBTWebView.this.f23321q = null;
                        MBridgeBTWebView.this.f23322r = null;
                        if (MBridgeBTWebView.this.f23330z != null) {
                            MBridgeBTWebView.this.f23330z = null;
                        }
                    } catch (Throwable th) {
                        C7712aa.m26192a(BTBaseView.TAG, th.getMessage());
                    }
                }
            }, 500L);
            setOnClickListener(null);
            removeAllViews();
        } catch (Throwable th) {
            C7712aa.m26192a(BTBaseView.TAG, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void open(String str) {
        try {
            String clickURL = this.f23134b.getClickURL();
            if (!TextUtils.isEmpty(str)) {
                this.f23134b.setClickURL(str);
                try {
                    CampaignEx mraidCampaign = getMraidCampaign();
                    if (mraidCampaign != null) {
                        new C7700p(getContext()).m26122b(mraidCampaign.getRequestId(), mraidCampaign.getRequestIdNotice(), mraidCampaign.getId(), this.f23135c, str, this.f23134b.isBidCampaign());
                    }
                } catch (Throwable th) {
                    C7712aa.m26192a(BTBaseView.TAG, th.getMessage());
                }
            }
            C7357a c7357a = new C7357a(getContext(), this.f23135c);
            c7357a.m24482a(this);
            c7357a.m24483a(this.f23134b);
            this.f23134b.setClickURL(clickURL);
        } catch (Throwable th2) {
            C7712aa.m26198d(BTBaseView.TAG, th2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void close() {
        WebView webView = this.f23330z;
        if (webView != null) {
            m27979a(webView, "onPlayerCloseBtnClicked", this.f23136d);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void unload() {
        close();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public CampaignEx getMraidCampaign() {
        return this.f23134b;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public void useCustomClose(boolean z) {
        try {
            this.f23324t.setVisibility(z ? 4 : 0);
        } catch (Throwable th) {
            C7712aa.m26198d(BTBaseView.TAG, th.getMessage());
        }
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
}
