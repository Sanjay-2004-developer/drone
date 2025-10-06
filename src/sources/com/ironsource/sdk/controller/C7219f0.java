package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.ironsource.environment.C6889c;
import com.ironsource.environment.C6903l;
import com.ironsource.environment.C6905n;
import com.ironsource.environment.C6906o;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.environment.thread.C6911b;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.network.C7167b;
import com.ironsource.network.C7168c;
import com.ironsource.sdk.Events.C7172a;
import com.ironsource.sdk.Events.C7175d;
import com.ironsource.sdk.Events.C7177f;
import com.ironsource.sdk.Events.C7179h;
import com.ironsource.sdk.WPAD.C7186b;
import com.ironsource.sdk.WPAD.C7189e;
import com.ironsource.sdk.WPAD.InterfaceC7190f;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.ironsource.sdk.controller.InterfaceC7227l;
import com.ironsource.sdk.controller.InterfaceC7233r;
import com.ironsource.sdk.controller.InterfaceC7236u;
import com.ironsource.sdk.data.C7243a;
import com.ironsource.sdk.data.C7244b;
import com.ironsource.sdk.data.C7245c;
import com.ironsource.sdk.data.C7246d;
import com.ironsource.sdk.data.C7247e;
import com.ironsource.sdk.data.C7248f;
import com.ironsource.sdk.fileSystem.C7255d;
import com.ironsource.sdk.precache.C7271a;
import com.ironsource.sdk.precache.C7275e;
import com.ironsource.sdk.precache.InterfaceC7277g;
import com.ironsource.sdk.service.C7285a;
import com.ironsource.sdk.service.Connectivity.AbstractC7281a;
import com.ironsource.sdk.utils.C7291a;
import com.ironsource.sdk.utils.C7292b;
import com.ironsource.sdk.utils.C7295e;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.services.C7300a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p425d.C8729a;
import p442q.InterfaceC8909e;
import p442q.InterfaceC8911g;
import p443r.InterfaceC8912a;
import p443r.InterfaceC8913b;
import p443r.InterfaceC8914c;
import p443r.InterfaceC8915d;

/* renamed from: com.ironsource.sdk.controller.f0 */
/* loaded from: classes3.dex */
public class C7219f0 extends WebView implements InterfaceC7233r, InterfaceC7277g, DownloadListener {

    /* renamed from: a0 */
    private static final String f17839a0 = "about:blank";

    /* renamed from: b0 */
    public static int f17840b0 = 0;

    /* renamed from: c0 */
    public static String f17841c0 = "is_store";

    /* renamed from: d0 */
    public static String f17842d0 = "external_url";

    /* renamed from: e0 */
    public static String f17843e0 = "secondary_web_view";

    /* renamed from: f0 */
    private static String f17844f0 = "success";

    /* renamed from: g0 */
    private static String f17845g0 = "fail";

    /* renamed from: A */
    private InterfaceC8913b f17846A;

    /* renamed from: B */
    private Boolean f17847B;

    /* renamed from: C */
    private String f17848C;

    /* renamed from: D */
    private C7225j f17849D;

    /* renamed from: E */
    private InterfaceC7215d0 f17850E;

    /* renamed from: F */
    private C7244b f17851F;

    /* renamed from: G */
    private Object f17852G;

    /* renamed from: H */
    private boolean f17853H;

    /* renamed from: I */
    private C7230o f17854I;

    /* renamed from: J */
    private C7239x f17855J;

    /* renamed from: K */
    private C7240y f17856K;

    /* renamed from: L */
    private C7213c0 f17857L;

    /* renamed from: M */
    private C7231p f17858M;

    /* renamed from: N */
    private C7212c f17859N;

    /* renamed from: O */
    private C7232q f17860O;

    /* renamed from: P */
    private InterfaceC7223h0 f17861P;

    /* renamed from: Q */
    private InterfaceC7224i f17862Q;

    /* renamed from: R */
    private AbstractC7281a f17863R;

    /* renamed from: S */
    private JSONObject f17864S;

    /* renamed from: T */
    private InterfaceC7233r.a f17865T;

    /* renamed from: U */
    private InterfaceC7233r.b f17866U;

    /* renamed from: V */
    C7216e f17867V;

    /* renamed from: W */
    private InterfaceC8911g f17868W;

    /* renamed from: a */
    private final C6911b f17869a;

    /* renamed from: b */
    private String f17870b;

    /* renamed from: c */
    private String f17871c;

    /* renamed from: d */
    private final String f17872d;

    /* renamed from: e */
    private String f17873e;

    /* renamed from: f */
    private String f17874f;

    /* renamed from: g */
    private Map<String, String> f17875g;

    /* renamed from: h */
    private final C7275e f17876h;

    /* renamed from: i */
    private boolean f17877i;

    /* renamed from: j */
    private t f17878j;

    /* renamed from: k */
    private boolean f17879k;

    /* renamed from: l */
    private CountDownTimer f17880l;

    /* renamed from: m */
    public CountDownTimer f17881m;

    /* renamed from: n */
    private int f17882n;

    /* renamed from: o */
    private int f17883o;

    /* renamed from: p */
    private String f17884p;

    /* renamed from: q */
    private final s f17885q;

    /* renamed from: r */
    private View f17886r;

    /* renamed from: s */
    private FrameLayout f17887s;

    /* renamed from: t */
    private WebChromeClient.CustomViewCallback f17888t;

    /* renamed from: u */
    private FrameLayout f17889u;

    /* renamed from: v */
    private y f17890v;

    /* renamed from: w */
    private String f17891w;

    /* renamed from: x */
    private InterfaceC8915d f17892x;

    /* renamed from: y */
    private InterfaceC8914c f17893y;

    /* renamed from: z */
    private InterfaceC8909e f17894z;

    /* renamed from: com.ironsource.sdk.controller.f0$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C7246d.e f17895a;

        /* renamed from: b */
        final /* synthetic */ C7245c f17896b;

        /* renamed from: c */
        final /* synthetic */ String f17897c;

        a(C7246d.e eVar, C7245c c7245c, String str) {
            this.f17895a = eVar;
            this.f17896b = c7245c;
            this.f17897c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7246d.e eVar = C7246d.e.RewardedVideo;
            C7246d.e eVar2 = this.f17895a;
            if (eVar != eVar2 && C7246d.e.Interstitial != eVar2 && C7246d.e.Banner != eVar2) {
                if (C7246d.e.OfferWall == eVar2) {
                    C7219f0.this.f17894z.onOfferwallInitFail(this.f17897c);
                    return;
                } else {
                    if (C7246d.e.OfferWallCredits == eVar2) {
                        C7219f0.this.f17894z.onGetOWCreditsFailed(this.f17897c);
                        return;
                    }
                    return;
                }
            }
            C7245c c7245c = this.f17896b;
            if (c7245c == null || TextUtils.isEmpty(c7245c.m23519h())) {
                return;
            }
            InterfaceC8912a m23158a = C7219f0.this.m23158a(this.f17895a);
            Log.d(C7219f0.this.f17870b, "onAdProductInitFailed (message:" + this.f17897c + ")(" + this.f17895a + ")");
            if (m23158a != null) {
                m23158a.mo23008a(this.f17895a, this.f17896b.m23519h(), this.f17897c);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$a0 */
    private class a0 extends WebViewClient {
        private a0() {
        }

        /* synthetic */ a0(C7219f0 c7219f0, j jVar) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Logger.m23808i("onPageFinished", str);
            if (str.contains("adUnit") || str.contains("index.html")) {
                C7219f0.this.m23289m();
            }
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            Logger.m23808i("onPageStarted", str);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            Logger.m23808i("onReceivedError", str2 + " " + str);
            if (str2.contains(C7198a.f17388g) && C7219f0.this.f17862Q != null) {
                C7219f0.this.f17862Q.mo23338b("controller html - web-view receivedError on loading - " + str + " (errorCode: " + i2 + ")");
            }
            super.onReceivedError(webView, i2, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.e(C7219f0.this.f17870b, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            String str = renderProcessGoneDetail.didCrash() ? "Render process was observed to crash" : "Render process was killed by the system";
            if (C7219f0.this.f17862Q != null) {
                C7219f0.this.f17862Q.mo23339c(str);
            }
            C7219f0.this.m23283i();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            boolean z;
            Logger.m23808i("shouldInterceptRequest", str);
            try {
                z = new URL(str).getFile().contains("mraid.js");
            } catch (MalformedURLException unused) {
                z = false;
            }
            if (z) {
                String str2 = AdPayload.FILE_SCHEME + C7219f0.this.f17848C + File.separator + "mraid.js";
                try {
                    new FileInputStream(new File(str2));
                    return new WebResourceResponse("text/javascript", C7963C.UTF8_NAME, getClass().getResourceAsStream(str2));
                } catch (FileNotFoundException unused2) {
                }
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logger.m23808i("shouldOverrideUrlLoading", str);
            try {
                if (C7219f0.this.m23284i(str)) {
                    C7219f0.this.m23288l();
                    return true;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ StringBuilder f17900a;

        /* renamed from: b */
        final /* synthetic */ String f17901b;

        b(StringBuilder sb, String str) {
            this.f17900a = sb;
            this.f17901b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C7219f0.this.f17847B == null) {
                    try {
                        C7219f0.this.m23189d(this.f17900a.toString());
                        C7219f0.this.f17847B = Boolean.TRUE;
                    } catch (Throwable th) {
                        Logger.m23806e(C7219f0.this.f17870b, "evaluateJavascript Exception: SDK version=" + Build.VERSION.SDK_INT + " " + th);
                        C7219f0.this.loadUrl(this.f17901b);
                        C7219f0.this.f17847B = Boolean.FALSE;
                    }
                } else if (C7219f0.this.f17847B.booleanValue()) {
                    C7219f0.this.m23189d(this.f17900a.toString());
                } else {
                    C7219f0.this.loadUrl(this.f17901b);
                }
            } catch (Throwable th2) {
                Logger.m23806e(C7219f0.this.f17870b, "injectJavascript: " + th2.toString());
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7219f0.this.m23235a(1);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$d */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7219f0.this.m23235a(1);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$e */
    class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C7247e f17905a;

        e(C7247e c7247e) {
            this.f17905a = c7247e;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7219f0.this.f17862Q.mo23338b("controller html - failed to download - " + this.f17905a.m23525b());
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$f */
    class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f17907a;

        /* renamed from: b */
        final /* synthetic */ String f17908b;

        f(String str, String str2) {
            this.f17907a = str;
            this.f17908b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7219f0.this.getDebugMode() == C7246d.d.MODE_3.m23523a()) {
                Toast.makeText(C7219f0.this.getCurrentActivityContext(), this.f17907a + " : " + this.f17908b, 1).show();
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$g */
    class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f17910a;

        g(Context context) {
            this.f17910a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7219f0.this.m23199f(this.f17910a);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$h */
    class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f17912a;

        h(Context context) {
            this.f17912a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7219f0.this.m23204g(this.f17912a);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$i */
    class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C7246d.e f17914a;

        /* renamed from: b */
        final /* synthetic */ String f17915b;

        i(C7246d.e eVar, String str) {
            this.f17914a = eVar;
            this.f17915b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7246d.e eVar = this.f17914a;
            if (eVar != C7246d.e.RewardedVideo && eVar != C7246d.e.Interstitial) {
                if (eVar == C7246d.e.OfferWall) {
                    C7219f0.this.f17894z.onOWAdClosed();
                }
            } else {
                InterfaceC8912a m23158a = C7219f0.this.m23158a(eVar);
                if (m23158a != null) {
                    m23158a.mo23024b(this.f17914a, this.f17915b);
                }
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$j */
    class j extends AbstractC7281a {
        j(JSONObject jSONObject, Context context) {
            super(jSONObject, context);
        }

        @Override // com.ironsource.sdk.service.Connectivity.AbstractC7281a, com.ironsource.sdk.service.Connectivity.InterfaceC7283c
        /* renamed from: a */
        public void mo23295a() {
            if (C7219f0.this.f17877i) {
                C7219f0.this.m23290m("none");
            }
        }

        @Override // com.ironsource.sdk.service.Connectivity.AbstractC7281a, com.ironsource.sdk.service.Connectivity.InterfaceC7283c
        /* renamed from: a */
        public void mo23296a(String str, JSONObject jSONObject) {
            if (C7219f0.this.f17877i) {
                C7219f0.this.m23290m(str);
            }
        }

        @Override // com.ironsource.sdk.service.Connectivity.AbstractC7281a, com.ironsource.sdk.service.Connectivity.InterfaceC7283c
        /* renamed from: b */
        public void mo23297b(String str, JSONObject jSONObject) {
            if (jSONObject == null || !C7219f0.this.f17877i) {
                return;
            }
            try {
                jSONObject.put("connectionType", str);
                C7219f0.this.m23282e(jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$k */
    class k implements InterfaceC7223h0 {
        k() {
        }

        @Override // com.ironsource.sdk.controller.InterfaceC7223h0
        /* renamed from: a */
        public void mo23298a(String str, JSONObject jSONObject) {
            C7219f0.this.m23214j(C7219f0.this.m23180c(str, jSONObject.toString()));
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$l */
    class l implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f17919a;

        /* renamed from: b */
        final /* synthetic */ String f17920b;

        l(JSONObject jSONObject, String str) {
            this.f17919a = jSONObject;
            this.f17920b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7219f0.this.setWebDebuggingEnabled(this.f17919a);
            C7219f0.this.m23217l(C7219f0.f17839a0);
            C7219f0.this.m23217l(this.f17920b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$m */
    class m extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ int f17922a;

        /* renamed from: com.ironsource.sdk.controller.f0$m$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C7219f0.this.f17862Q.mo23338b(C7198a.c.f17442j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(long j2, long j3, int i2) {
            super(j2, j3);
            this.f17922a = i2;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.m23808i(C7219f0.this.f17870b, "Loading Controller Timer Finish");
            int i2 = this.f17922a;
            if (i2 == 3) {
                C7219f0.this.m23273b(new a());
            } else {
                C7219f0.this.m23235a(i2 + 1);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j2) {
            Logger.m23808i(C7219f0.this.f17870b, "Loading Controller Timer Tick " + j2);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$n */
    class n implements w {
        n() {
        }

        @Override // com.ironsource.sdk.controller.C7219f0.w
        /* renamed from: a */
        public void mo23299a(String str, C7246d.e eVar, C7245c c7245c) {
            C7219f0.this.m23163a(str, eVar, c7245c);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$o */
    class o implements w {
        o() {
        }

        @Override // com.ironsource.sdk.controller.C7219f0.w
        /* renamed from: a */
        public void mo23299a(String str, C7246d.e eVar, C7245c c7245c) {
            C7219f0.this.m23163a(str, eVar, c7245c);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$p */
    class p implements w {
        p() {
        }

        @Override // com.ironsource.sdk.controller.C7219f0.w
        /* renamed from: a */
        public void mo23299a(String str, C7246d.e eVar, C7245c c7245c) {
            C7219f0.this.m23163a(str, eVar, c7245c);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$q */
    class q implements w {
        q() {
        }

        @Override // com.ironsource.sdk.controller.C7219f0.w
        /* renamed from: a */
        public void mo23299a(String str, C7246d.e eVar, C7245c c7245c) {
            C7219f0.this.m23163a(str, eVar, c7245c);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$r */
    class r implements w {
        r() {
        }

        @Override // com.ironsource.sdk.controller.C7219f0.w
        /* renamed from: a */
        public void mo23299a(String str, C7246d.e eVar, C7245c c7245c) {
            C7219f0.this.m23163a(str, eVar, c7245c);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$s */
    private class s extends WebChromeClient {
        private s() {
        }

        /* synthetic */ s(C7219f0 c7219f0, j jVar) {
            this();
        }

        @Override // android.webkit.WebChromeClient
        public View getVideoLoadingProgressView() {
            FrameLayout frameLayout = new FrameLayout(C7219f0.this.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return frameLayout;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Logger.m23808i("MyApplication", consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebChromeClient(this);
            webView2.setWebViewClient(new u(C7219f0.this, null));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            Logger.m23808i("onCreateWindow", "onCreateWindow");
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            Logger.m23808i("Test", "onHideCustomView");
            if (C7219f0.this.f17886r == null) {
                return;
            }
            C7219f0.this.f17886r.setVisibility(8);
            C7219f0.this.f17887s.removeView(C7219f0.this.f17886r);
            C7219f0.this.f17886r = null;
            C7219f0.this.f17887s.setVisibility(8);
            C7219f0.this.f17888t.onCustomViewHidden();
            C7219f0.this.setVisibility(0);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            Logger.m23808i("Test", "onShowCustomView");
            C7219f0.this.setVisibility(8);
            if (C7219f0.this.f17886r != null) {
                Logger.m23808i("Test", "mCustomView != null");
                customViewCallback.onCustomViewHidden();
                return;
            }
            Logger.m23808i("Test", "mCustomView == null");
            C7219f0.this.f17887s.addView(view);
            C7219f0.this.f17886r = view;
            C7219f0.this.f17888t = customViewCallback;
            C7219f0.this.f17887s.setVisibility(0);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$t */
    static class t {

        /* renamed from: a */
        C7246d.e f17931a;

        /* renamed from: b */
        String f17932b;

        public t(C7246d.e eVar, String str) {
            this.f17931a = eVar;
            this.f17932b = str;
        }

        /* renamed from: a */
        String m23300a() {
            return this.f17932b;
        }

        /* renamed from: b */
        C7246d.e m23301b() {
            return this.f17931a;
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$u */
    private class u extends WebViewClient {
        private u() {
        }

        /* synthetic */ u(C7219f0 c7219f0, j jVar) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Logger.m23806e(C7219f0.this.f17870b, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Context currentActivityContext = C7219f0.this.getCurrentActivityContext();
            Intent intent = new Intent(currentActivityContext, (Class<?>) OpenUrlActivity.class);
            intent.putExtra(C7219f0.f17842d0, str);
            intent.putExtra(C7219f0.f17843e0, false);
            currentActivityContext.startActivity(intent);
            return true;
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$v */
    public class v {

        /* renamed from: com.ironsource.sdk.controller.f0$v$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17935a;

            /* renamed from: b */
            final /* synthetic */ String f17936b;

            a(String str, String str2) {
                this.f17935a = str;
                this.f17936b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f17935a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(C7219f0.this.f17870b, "onRVInitFail(message:" + str + ")");
                C7219f0.this.f17892x.mo23008a(C7246d.e.RewardedVideo, this.f17936b, str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$a0 */
        class a0 implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17938a;

            a0(String str) {
                this.f17938a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C7219f0.this.f17860O.m23434a(new JSONObject(this.f17938a), v.this.new e0());
                } catch (Exception e2) {
                    e2.printStackTrace();
                    Logger.m23808i(C7219f0.this.f17870b, "fileSystemAPI failed with exception " + e2.getMessage());
                }
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$b */
        class b implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17940a;

            /* renamed from: b */
            final /* synthetic */ String f17941b;

            b(String str, String str2) {
                this.f17940a = str;
                this.f17941b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f17940a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(C7219f0.this.f17870b, "onRVShowFail(message:" + this.f17940a + ")");
                C7219f0.this.f17892x.mo23035d(this.f17941b, str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$b0 */
        class b0 implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17943a;

            /* renamed from: b */
            final /* synthetic */ String f17944b;

            /* renamed from: c */
            final /* synthetic */ int f17945c;

            /* renamed from: d */
            final /* synthetic */ boolean f17946d;

            /* renamed from: e */
            final /* synthetic */ int f17947e;

            /* renamed from: f */
            final /* synthetic */ boolean f17948f;

            /* renamed from: g */
            final /* synthetic */ String f17949g;

            /* renamed from: h */
            final /* synthetic */ String f17950h;

            b0(String str, String str2, int i2, boolean z, int i3, boolean z2, String str3, String str4) {
                this.f17943a = str;
                this.f17944b = str2;
                this.f17945c = i2;
                this.f17946d = z;
                this.f17947e = i3;
                this.f17948f = z2;
                this.f17949g = str3;
                this.f17950h = str4;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f17943a.equalsIgnoreCase(C7246d.e.RewardedVideo.toString())) {
                    C7219f0.this.f17892x.mo23010a(this.f17944b, this.f17945c);
                    return;
                }
                if (this.f17943a.equalsIgnoreCase(C7246d.e.OfferWall.toString()) && this.f17946d && C7219f0.this.f17894z.onOWAdCredited(this.f17945c, this.f17947e, this.f17948f) && !TextUtils.isEmpty(this.f17949g)) {
                    if (C7292b.m23826e().m23830a(this.f17949g, C7219f0.this.f17873e, C7219f0.this.f17874f)) {
                        C7219f0.this.m23165a(this.f17950h, true, (String) null, (String) null);
                    } else {
                        C7219f0.this.m23165a(this.f17950h, false, "Time Stamp could not be stored", (String) null);
                    }
                }
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$c */
        class c implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17952a;

            c(String str) {
                this.f17952a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                C7219f0.this.f17894z.onOWShowSuccess(this.f17952a);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$c0 */
        class c0 implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17954a;

            /* renamed from: b */
            final /* synthetic */ int f17955b;

            c0(String str, int i2) {
                this.f17954a = str;
                this.f17955b = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                C7219f0.this.f17893y.onInterstitialAdRewarded(this.f17954a, this.f17955b);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$d */
        class d implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17957a;

            d(String str) {
                this.f17957a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f17957a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                C7219f0.this.f17894z.onOWShowFail(str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$d0 */
        class d0 implements Runnable {
            d0() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C7219f0 c7219f0 = C7219f0.this;
                c7219f0.setOnTouchListener(new z(c7219f0, null));
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$e */
        class e implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17960a;

            e(String str) {
                this.f17960a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(C7219f0.this.f17870b, "onInterstitialInitSuccess()");
                C7219f0.this.f17893y.mo23007a(C7246d.e.Interstitial, this.f17960a, (C7243a) null);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$e0 */
        public class e0 {
            public e0() {
            }

            /* renamed from: a */
            void m23311a(boolean z, String str, C7248f c7248f) {
                c7248f.m23538b(z ? C7219f0.f17844f0 : C7219f0.f17845g0, str);
                C7219f0.this.m23165a(c7248f.toString(), z, (String) null, (String) null);
            }

            /* renamed from: a */
            void m23312a(boolean z, String str, String str2) {
                C7248f c7248f = new C7248f();
                c7248f.m23538b(z ? C7219f0.f17844f0 : C7219f0.f17845g0, str);
                c7248f.m23538b("data", str2);
                C7219f0.this.m23165a(c7248f.toString(), z, (String) null, (String) null);
            }

            /* renamed from: a */
            public void m23313a(boolean z, String str, JSONObject jSONObject) {
                try {
                    jSONObject.put(z ? C7219f0.f17844f0 : C7219f0.f17845g0, str);
                    C7219f0.this.m23165a(jSONObject.toString(), z, (String) null, (String) null);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    e2.getMessage();
                }
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$f */
        class f implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17963a;

            /* renamed from: b */
            final /* synthetic */ String f17964b;

            f(String str, String str2) {
                this.f17963a = str;
                this.f17964b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f17963a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(C7219f0.this.f17870b, "onInterstitialInitFail(message:" + str + ")");
                C7219f0.this.f17893y.mo23008a(C7246d.e.Interstitial, this.f17964b, str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$g */
        class g implements Runnable {

            /* renamed from: a */
            final /* synthetic */ InterfaceC8912a f17966a;

            /* renamed from: b */
            final /* synthetic */ C7246d.e f17967b;

            /* renamed from: c */
            final /* synthetic */ String f17968c;

            g(InterfaceC8912a interfaceC8912a, C7246d.e eVar, String str) {
                this.f17966a = interfaceC8912a;
                this.f17967b = eVar;
                this.f17968c = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f17966a.mo23030c(this.f17967b, this.f17968c);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$h */
        class h implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17970a;

            h(String str) {
                this.f17970a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                C7219f0.this.f17893y.mo23006a(C7246d.e.Interstitial, this.f17970a);
                C7219f0.this.f17893y.mo23031c(this.f17970a);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$i */
        class i implements Runnable {
            i() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(C7219f0.this.f17870b, "onOfferWallInitSuccess()");
                C7219f0.this.f17894z.onOfferwallInitSuccess();
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$j */
        class j implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17973a;

            j(String str) {
                this.f17973a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f17973a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(C7219f0.this.f17870b, "onOfferWallInitFail(message:" + str + ")");
                C7219f0.this.f17894z.onOfferwallInitFail(str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$k */
        class k implements Runnable {
            k() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C7219f0.this.m23294q();
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$l */
        class l implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17976a;

            l(String str) {
                this.f17976a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                C7219f0.this.f17893y.mo23025b(this.f17976a);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$m */
        class m implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17978a;

            /* renamed from: b */
            final /* synthetic */ String f17979b;

            m(String str, String str2) {
                this.f17978a = str;
                this.f17979b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f17978a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                C7219f0.this.f17893y.mo23032c(this.f17979b, str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$n */
        class n implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17981a;

            /* renamed from: b */
            final /* synthetic */ String f17982b;

            n(String str, String str2) {
                this.f17981a = str;
                this.f17982b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f17981a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                C7219f0.this.f17893y.mo23026b(this.f17982b, str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$o */
        class o implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17984a;

            o(String str) {
                this.f17984a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(C7219f0.this.f17870b, "onBannerInitSuccess()");
                C7219f0.this.f17846A.mo23007a(C7246d.e.Banner, this.f17984a, (C7243a) null);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$p */
        class p implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17986a;

            /* renamed from: b */
            final /* synthetic */ String f17987b;

            p(String str, String str2) {
                this.f17986a = str;
                this.f17987b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f17986a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(C7219f0.this.f17870b, "onBannerInitFail(message:" + str + ")");
                C7219f0.this.f17846A.mo23008a(C7246d.e.Banner, this.f17987b, str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$q */
        class q implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17989a;

            /* renamed from: b */
            final /* synthetic */ C7186b f17990b;

            q(String str, C7186b c7186b) {
                this.f17989a = str;
                this.f17990b = c7186b;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(C7219f0.this.f17870b, "onBannerLoadSuccess()");
                C7219f0.this.f17846A.mo23011a(this.f17989a, this.f17990b);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$r */
        class r implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17992a;

            /* renamed from: b */
            final /* synthetic */ String f17993b;

            r(String str, String str2) {
                this.f17992a = str;
                this.f17993b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(C7219f0.this.f17870b, "onLoadBannerFail()");
                String str = this.f17992a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                C7219f0.this.f17846A.mo23012a(this.f17993b, str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$s */
        class s implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17995a;

            s(String str) {
                this.f17995a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (new JSONObject(this.f17995a).has(InterfaceC7227l.b.MSG_ID)) {
                        C7219f0.this.f17865T.mo23386a(InterfaceC7227l.a.m23389a(this.f17995a));
                    } else {
                        C7219f0.this.f17866U.mo23387a(C7237v.m23444a(this.f17995a));
                    }
                } catch (JSONException e2) {
                    Logger.m23806e(C7219f0.this.f17870b, "failed to parse received message");
                    e2.printStackTrace();
                }
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$t */
        class t implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f17997a;

            t(String str) {
                this.f17997a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f17997a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                C7219f0.this.f17894z.onGetOWCreditsFailed(str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$u */
        class u implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C7246d.e f17999a;

            /* renamed from: b */
            final /* synthetic */ String f18000b;

            /* renamed from: c */
            final /* synthetic */ String f18001c;

            /* renamed from: d */
            final /* synthetic */ JSONObject f18002d;

            u(C7246d.e eVar, String str, String str2, JSONObject jSONObject) {
                this.f17999a = eVar;
                this.f18000b = str;
                this.f18001c = str2;
                this.f18002d = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                C7246d.e eVar = this.f17999a;
                if (eVar != C7246d.e.Interstitial && eVar != C7246d.e.RewardedVideo && eVar != C7246d.e.Banner) {
                    if (eVar == C7246d.e.OfferWall) {
                        C7219f0.this.f17894z.onOfferwallEventNotificationReceived(this.f18001c, this.f18002d);
                    }
                } else {
                    InterfaceC8912a m23158a = C7219f0.this.m23158a(eVar);
                    if (m23158a != null) {
                        m23158a.mo23009a(this.f17999a, this.f18000b, this.f18001c, this.f18002d);
                    }
                }
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$v, reason: collision with other inner class name */
        class RunnableC9454v implements Runnable {
            RunnableC9454v() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C7219f0.this.m23291n();
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$w */
        class w implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f18005a;

            w(String str) {
                this.f18005a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.m23808i(C7219f0.this.f17870b, "omidAPI(" + this.f18005a + ")");
                    C7219f0.this.f17855J.m23456a(new C7248f(this.f18005a).toString(), v.this.new e0());
                } catch (Exception e2) {
                    e2.printStackTrace();
                    Logger.m23808i(C7219f0.this.f17870b, "omidAPI failed with exception " + e2.getMessage());
                }
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$x */
        class x implements Runnable {
            x() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C7219f0.this.removeJavascriptInterface(C7198a.f17387f);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$y */
        class y implements Runnable {
            y() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C7219f0.this.getSettings().setMixedContentMode(0);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$z */
        class z implements Runnable {

            /* renamed from: a */
            final /* synthetic */ int f18009a;

            /* renamed from: b */
            final /* synthetic */ String f18010b;

            /* renamed from: c */
            final /* synthetic */ C7243a f18011c;

            z(int i2, String str, C7243a c7243a) {
                this.f18009a = i2;
                this.f18010b = str;
                this.f18011c = c7243a;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f18009a <= 0) {
                    C7219f0.this.f17892x.mo23034d(this.f18010b);
                } else {
                    Log.d(C7219f0.this.f17870b, "onRVInitSuccess()");
                    C7219f0.this.f17892x.mo23007a(C7246d.e.RewardedVideo, this.f18010b, this.f18011c);
                }
            }
        }

        public v() {
        }

        /* renamed from: a */
        private void m23302a(String str, int i2) {
            C7245c m23419a;
            C7219f0 c7219f0 = C7219f0.this;
            C7246d.e eVar = C7246d.e.Interstitial;
            if (c7219f0.m23220n(eVar.toString()) && (m23419a = C7219f0.this.f17854I.m23419a(eVar, str)) != null && m23419a.m23522k()) {
                C7219f0.this.m23273b(new c0(str, i2));
            }
        }

        /* renamed from: a */
        private void m23303a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C7219f0.this.m23214j(C7219f0.this.m23180c(str, str2));
        }

        /* renamed from: a */
        private void m23304a(String str, boolean z2) {
            C7245c m23419a = C7219f0.this.f17854I.m23419a(C7246d.e.Interstitial, str);
            if (m23419a != null) {
                m23419a.m23509a(z2);
            }
        }

        /* renamed from: a */
        private void m23305a(JSONObject jSONObject) {
            try {
                jSONObject.put("controllerSourceData", C7219f0.this.f17849D.m23358f());
            } catch (Exception unused) {
            }
        }

        /* renamed from: a */
        private void m23306a(JSONObject jSONObject, String str) {
            if (m23309a(str)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str);
                    jSONObject.putOpt("testerABGroup", jSONObject2.get("testerABGroup"));
                    jSONObject.putOpt("testFriendlyName", jSONObject2.get("testFriendlyName"));
                } catch (JSONException unused) {
                    Logger.m23804d(C7219f0.this.f17870b, "getControllerConfig Error while parsing Tester AB Group parameters");
                }
            }
        }

        /* renamed from: b */
        private void m23307b(JSONObject jSONObject) {
            try {
                FeaturesManager featuresManager = FeaturesManager.getInstance();
                if (featuresManager.m23084a().isEmpty()) {
                    return;
                }
                jSONObject.put(C7198a.a.f17410g, new JSONArray((Collection) featuresManager.m23084a()));
            } catch (Exception e2) {
                C7177f.m22891a(C7179h.f17180p, new C7172a().m22876a(C7199b.f17749z, e2.getMessage()).m22877a());
                Logger.m23804d(C7219f0.this.f17870b, "getControllerConfig Error while adding supported features data from FeaturesManager");
            }
        }

        /* renamed from: c */
        private void m23308c(JSONObject jSONObject) {
            m23307b(jSONObject);
            m23306a(jSONObject, SDKUtils.getTesterParameters());
            m23305a(jSONObject);
        }

        /* renamed from: a */
        boolean m23309a(String str) {
            if (TextUtils.isEmpty(str) || str.contains("-1")) {
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.getString("testerABGroup").isEmpty()) {
                    return false;
                }
                return !jSONObject.getString("testFriendlyName").isEmpty();
            } catch (JSONException e2) {
                e2.printStackTrace();
                return false;
            }
        }

        @JavascriptInterface
        public void adClicked(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "adClicked(" + str + ")");
            C7248f c7248f = new C7248f(str);
            String m23540d = c7248f.m23540d(C7198a.h.f17607m);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                return;
            }
            C7246d.e m23207h = C7219f0.this.m23207h(m23540d);
            InterfaceC8912a m23158a = C7219f0.this.m23158a(m23207h);
            if (m23207h == null || m23158a == null) {
                return;
            }
            C7219f0.this.m23273b(new g(m23158a, m23207h, fetchDemandSourceId));
        }

        @JavascriptInterface
        public void adCredited(String str) {
            String str2;
            boolean z2;
            boolean z3;
            Log.d(C7219f0.this.f17871c, "adCredited(" + str + ")");
            C7248f c7248f = new C7248f(str);
            String m23540d = c7248f.m23540d(C7198a.h.f17603k);
            boolean z4 = false;
            int parseInt = m23540d != null ? Integer.parseInt(m23540d) : 0;
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
            String m23540d2 = c7248f.m23540d(C7198a.h.f17607m);
            if (TextUtils.isEmpty(m23540d2)) {
                Log.d(C7219f0.this.f17871c, "adCredited | product type is missing");
            }
            if (C7246d.e.Interstitial.toString().equalsIgnoreCase(m23540d2)) {
                m23302a(fetchDemandSourceId, parseInt);
                return;
            }
            String m23540d3 = c7248f.m23540d(C7198a.h.f17605l);
            int parseInt2 = m23540d3 != null ? Integer.parseInt(m23540d3) : 0;
            if (!C7246d.e.OfferWall.toString().equalsIgnoreCase(m23540d2)) {
                str2 = null;
                z2 = false;
                z3 = false;
            } else {
                if (c7248f.m23541e("signature") || c7248f.m23541e("timestamp") || c7248f.m23541e("totalCreditsFlag")) {
                    C7219f0.this.m23165a(str, false, "One of the keys are missing: signature/timestamp/totalCreditsFlag", (String) null);
                    return;
                }
                if (c7248f.m23540d("signature").equalsIgnoreCase(SDKUtils.getMD5(m23540d3 + C7219f0.this.f17873e + C7219f0.this.f17874f))) {
                    z4 = true;
                } else {
                    C7219f0.this.m23165a(str, false, "Controller signature is not equal to SDK signature", (String) null);
                }
                boolean m23539c = c7248f.m23539c("totalCreditsFlag");
                str2 = c7248f.m23540d("timestamp");
                z3 = m23539c;
                z2 = z4;
            }
            if (C7219f0.this.m23220n(m23540d2)) {
                C7219f0.this.m23273b(new b0(m23540d2, fetchDemandSourceId, parseInt, z2, parseInt2, z3, str2, str));
            }
        }

        @JavascriptInterface
        public void adUnitsReady(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "adUnitsReady(" + str + ")");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new C7248f(str));
            C7243a c7243a = new C7243a(str);
            if (!c7243a.m23468g()) {
                C7219f0.this.m23165a(str, false, C7198a.c.f17452t, (String) null);
                return;
            }
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            String m23464d = c7243a.m23464d();
            if (C7246d.e.RewardedVideo.toString().equalsIgnoreCase(m23464d) && C7219f0.this.m23220n(m23464d)) {
                C7219f0.this.m23273b(new z(Integer.parseInt(c7243a.m23463c()), fetchDemandSourceId, c7243a));
            }
        }

        @JavascriptInterface
        public void adViewAPI(String str) {
            try {
                Logger.m23808i(C7219f0.this.f17870b, "adViewAPI(" + str + ")");
                C7219f0.this.f17859N.m23112a(new C7248f(str).toString(), new e0());
            } catch (Exception e2) {
                e2.printStackTrace();
                Logger.m23808i(C7219f0.this.f17870b, "adViewAPI failed with exception " + e2.getMessage());
            }
        }

        /* renamed from: b */
        void m23310b(String str) {
            C7219f0.this.m23214j(C7219f0.this.m23155a(C7198a.g.f17514d, str, (String) null, (String) null));
        }

        @JavascriptInterface
        public void bannerViewAPI(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "bannerViewAPI is not supported in this native version, only adview API");
        }

        @JavascriptInterface
        public void cleanAdInstance(String str) {
            C7246d.e m23207h;
            try {
                Logger.m23808i(C7219f0.this.f17870b, "cleanAdInstance(" + str + ")");
                C7248f c7248f = new C7248f(str);
                String m23540d = c7248f.m23540d(C7198a.h.f17607m);
                String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
                if (TextUtils.isEmpty(fetchDemandSourceId) || (m23207h = C7219f0.this.m23207h(m23540d)) == null) {
                    return;
                }
                C7219f0.this.f17854I.m23422b(m23207h, fetchDemandSourceId);
            } catch (Exception e2) {
                C7219f0.this.m23165a(str, false, e2.getMessage(), (String) null);
                e2.printStackTrace();
            }
        }

        @JavascriptInterface
        public void clearLastUpdateTimeData(String str) {
            try {
                ArrayList<String> m23828a = C7292b.m23826e().m23828a();
                C7248f c7248f = new C7248f(str);
                if (!m23828a.isEmpty()) {
                    c7248f.m23538b(C7198a.h.f17630x0, m23828a.toString());
                }
                C7219f0.this.m23165a(c7248f.toString(), true, (String) null, (String) null);
            } catch (Exception e2) {
                C7219f0.this.m23165a(str, false, e2.getMessage(), (String) null);
                e2.printStackTrace();
            }
        }

        @JavascriptInterface
        public void deleteFile(String str) {
            try {
                Logger.m23808i(C7219f0.this.f17870b, "deleteFile(" + str + ")");
                C7248f c7248f = new C7248f(str);
                String m23540d = c7248f.m23540d(C7198a.h.f17585b);
                String m23540d2 = c7248f.m23540d("path");
                if (m23540d2 != null && !TextUtils.isEmpty(m23540d)) {
                    C7255d c7255d = new C7255d(IronSourceStorageUtils.buildAbsolutePathToDirInCache(C7219f0.this.f17848C, m23540d2), m23540d);
                    IronSourceStorageUtils.ensurePathSafety(c7255d, C7219f0.this.f17848C);
                    if (!c7255d.exists()) {
                        C7219f0.this.m23165a(str, false, C7198a.c.f17438f, "1");
                        return;
                    } else {
                        C7219f0.this.m23165a(str, IronSourceStorageUtils.deleteFile(c7255d), (String) null, (String) null);
                        return;
                    }
                }
                C7219f0.this.m23165a(str, false, C7198a.c.f17439g, "1");
            } catch (Exception e2) {
                C7219f0.this.m23165a(str, false, e2.getMessage(), (String) null);
                e2.printStackTrace();
            }
        }

        @JavascriptInterface
        public void deleteFolder(String str) {
            try {
                Logger.m23808i(C7219f0.this.f17870b, "deleteFolder(" + str + ")");
                String m23540d = new C7248f(str).m23540d("path");
                if (m23540d == null) {
                    C7219f0.this.m23165a(str, false, C7198a.c.f17439g, "1");
                    return;
                }
                C7255d c7255d = new C7255d(IronSourceStorageUtils.buildAbsolutePathToDirInCache(C7219f0.this.f17848C, m23540d));
                IronSourceStorageUtils.ensurePathSafety(c7255d, C7219f0.this.f17848C);
                if (!c7255d.exists()) {
                    C7219f0.this.m23165a(str, false, C7198a.c.f17437e, "1");
                } else {
                    C7219f0.this.m23165a(str, IronSourceStorageUtils.deleteFolder(c7255d.getPath()), (String) null, (String) null);
                }
            } catch (Exception e2) {
                C7219f0.this.m23165a(str, false, e2.getMessage(), (String) null);
                e2.printStackTrace();
            }
        }

        @JavascriptInterface
        public void deviceDataAPI(String str) {
            try {
                Logger.m23808i(C7219f0.this.f17870b, "deviceDataAPI(" + str + ")");
                C7219f0.this.f17858M.m23425a(new C7248f(str).toString(), new e0());
            } catch (Exception e2) {
                e2.printStackTrace();
                Logger.m23808i(C7219f0.this.f17870b, "deviceDataAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void displayWebView(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "displayWebView(" + str + ")");
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7248f c7248f = new C7248f(str);
            boolean booleanValue = ((Boolean) c7248f.m23537b(C7198a.h.f17589d)).booleanValue();
            String m23540d = c7248f.m23540d(C7198a.h.f17607m);
            boolean m23539c = c7248f.m23539c(C7198a.h.f17623u);
            String m23540d2 = c7248f.m23540d("adViewId");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
            boolean m23539c2 = c7248f.m23539c(C7198a.h.f17634z0);
            if (!booleanValue) {
                C7219f0.this.setState(y.Gone);
                C7219f0.this.m23203g();
                return;
            }
            C7219f0.this.f17853H = c7248f.m23539c(C7198a.h.f17625v);
            boolean m23539c3 = c7248f.m23539c(C7198a.h.f17631y);
            y state = C7219f0.this.getState();
            y yVar = y.Display;
            if (state == yVar) {
                Logger.m23808i(C7219f0.this.f17870b, "State: " + C7219f0.this.f17890v);
                return;
            }
            C7219f0.this.setState(yVar);
            Logger.m23808i(C7219f0.this.f17870b, "State: " + C7219f0.this.f17890v);
            Context currentActivityContext = C7219f0.this.getCurrentActivityContext();
            String orientationState = C7219f0.this.getOrientationState();
            int m23915g = C7300a.m23915g(currentActivityContext);
            if (m23539c) {
                C7229n c7229n = new C7229n(currentActivityContext);
                c7229n.addView(C7219f0.this.f17889u);
                c7229n.m23415a(C7219f0.this);
                return;
            }
            Intent intent = m23539c3 ? new Intent(currentActivityContext, (Class<?>) InterstitialActivity.class) : new Intent(currentActivityContext, (Class<?>) ControllerActivity.class);
            C7246d.e eVar = C7246d.e.RewardedVideo;
            if (eVar.toString().equalsIgnoreCase(m23540d)) {
                if ("application".equals(orientationState)) {
                    orientationState = SDKUtils.translateRequestedOrientation(C7300a.m23901b(currentActivityContext));
                }
                intent.putExtra(C7198a.h.f17607m, eVar.toString());
                C7219f0.this.f17851F.m23476a(eVar.ordinal());
                C7219f0.this.f17851F.m23495f(fetchDemandSourceId);
                if (C7219f0.this.m23220n(eVar.toString())) {
                    C7219f0.this.f17892x.mo23006a(eVar, fetchDemandSourceId);
                }
            } else {
                C7246d.e eVar2 = C7246d.e.OfferWall;
                if (eVar2.toString().equalsIgnoreCase(m23540d)) {
                    intent.putExtra(C7198a.h.f17607m, eVar2.toString());
                    C7219f0.this.f17851F.m23476a(eVar2.ordinal());
                } else {
                    C7246d.e eVar3 = C7246d.e.Interstitial;
                    if (eVar3.toString().equalsIgnoreCase(m23540d)) {
                        if ("application".equals(orientationState)) {
                            orientationState = SDKUtils.translateRequestedOrientation(C7300a.m23901b(currentActivityContext));
                        }
                        intent.putExtra(C7198a.h.f17607m, eVar3.toString());
                    }
                }
            }
            if (m23540d2 != null) {
                intent.putExtra("adViewId", m23540d2);
            }
            intent.putExtra(C7198a.h.f17634z0, m23539c2);
            intent.setFlags(536870912);
            intent.putExtra(C7198a.h.f17625v, C7219f0.this.f17853H);
            intent.putExtra(C7198a.h.f17547A, orientationState);
            intent.putExtra(C7198a.h.f17549B, m23915g);
            C7219f0 c7219f0 = C7219f0.this;
            c7219f0.f17878j = new t(c7219f0.m23207h(m23540d), fetchDemandSourceId);
            currentActivityContext.startActivity(intent);
        }

        @JavascriptInterface
        public void fileSystemAPI(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "fileSystemAPI(" + str + ")");
            C7219f0.this.m23252a(new a0(str));
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
        
            if (android.text.TextUtils.isEmpty(r0) == false) goto L11;
         */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void getApplicationInfo(java.lang.String r5) {
            /*
                r4 = this;
                com.ironsource.sdk.controller.f0 r0 = com.ironsource.sdk.controller.C7219f0.this
                java.lang.String r0 = com.ironsource.sdk.controller.C7219f0.m23233z(r0)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "getApplicationInfo("
                r1.<init>(r2)
                r1.append(r5)
                java.lang.String r2 = ")"
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                com.ironsource.sdk.utils.Logger.m23808i(r0, r1)
                com.ironsource.sdk.controller.f0 r0 = com.ironsource.sdk.controller.C7219f0.this
                java.lang.String r0 = com.ironsource.sdk.controller.C7219f0.m23151a(r0, r5)
                com.ironsource.sdk.controller.f0 r1 = com.ironsource.sdk.controller.C7219f0.this
                java.lang.String r1 = com.ironsource.sdk.controller.C7219f0.m23171b(r1, r5)
                com.ironsource.sdk.data.f r2 = new com.ironsource.sdk.data.f
                r2.<init>(r5)
                java.lang.String r5 = "productType"
                java.lang.String r5 = r2.m23540d(r5)
                java.lang.String r2 = com.ironsource.sdk.utils.SDKUtils.fetchDemandSourceId(r2)
                com.ironsource.sdk.controller.f0 r3 = com.ironsource.sdk.controller.C7219f0.this
                java.lang.Object[] r5 = com.ironsource.sdk.controller.C7219f0.m23168a(r3, r5, r2)
                r2 = 0
                r2 = r5[r2]
                java.lang.String r2 = (java.lang.String) r2
                r3 = 1
                r5 = r5[r3]
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L55
                boolean r5 = android.text.TextUtils.isEmpty(r1)
                if (r5 != 0) goto L5c
                r0 = r1
                goto L5d
            L55:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L5c
                goto L5d
            L5c:
                r0 = 0
            L5d:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L72
                com.ironsource.sdk.controller.f0 r5 = com.ironsource.sdk.controller.C7219f0.this
                java.lang.String r1 = "onGetApplicationInfoSuccess"
                java.lang.String r3 = "onGetApplicationInfoFail"
                java.lang.String r5 = com.ironsource.sdk.controller.C7219f0.m23152a(r5, r0, r2, r1, r3)
                com.ironsource.sdk.controller.f0 r0 = com.ironsource.sdk.controller.C7219f0.this
                com.ironsource.sdk.controller.C7219f0.m23195e(r0, r5)
            L72:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.C7219f0.v.getApplicationInfo(java.lang.String):void");
        }

        @JavascriptInterface
        public void getCachedFilesMap(String str) {
            C7219f0 c7219f0;
            String str2;
            Logger.m23808i(C7219f0.this.f17870b, "getCachedFilesMap(" + str + ")");
            String m23198f = C7219f0.this.m23198f(str);
            if (TextUtils.isEmpty(m23198f)) {
                return;
            }
            C7248f c7248f = new C7248f(str);
            if (c7248f.m23536a("path")) {
                String str3 = (String) c7248f.m23537b("path");
                if (IronSourceStorageUtils.isPathExist(C7219f0.this.f17848C, str3)) {
                    C7219f0.this.m23214j(C7219f0.this.m23155a(m23198f, IronSourceStorageUtils.getCachedFilesMap(C7219f0.this.f17848C, str3), C7198a.g.f17535r, C7198a.g.f17534q));
                    return;
                }
                c7219f0 = C7219f0.this;
                str2 = C7198a.c.f17454v;
            } else {
                c7219f0 = C7219f0.this;
                str2 = C7198a.c.f17453u;
            }
            c7219f0.m23165a(str, false, str2, (String) null);
        }

        @JavascriptInterface
        public void getConnectivityInfo(String str) {
            String m23180c;
            Logger.m23808i(C7219f0.this.f17870b, "getConnectivityInfo(" + str + ")");
            C7248f c7248f = new C7248f(str);
            String m23540d = c7248f.m23540d(C7219f0.f17844f0);
            String m23540d2 = c7248f.m23540d(C7219f0.f17845g0);
            JSONObject jSONObject = new JSONObject();
            if (C7219f0.this.f17863R != null) {
                jSONObject = C7219f0.this.f17863R.m23743a(C7219f0.this.getContext());
            }
            if (jSONObject.length() > 0) {
                m23180c = C7219f0.this.m23180c(m23540d, jSONObject.toString());
            } else {
                m23180c = C7219f0.this.m23180c(m23540d2, C7219f0.this.m23156a("errMsg", C7198a.c.f17427C, null, null, null, null, null, null, null, false));
            }
            C7219f0.this.m23214j(m23180c);
        }

        @JavascriptInterface
        public void getControllerConfig(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "getControllerConfig(" + str + ")");
            String m23540d = new C7248f(str).m23540d(C7219f0.f17844f0);
            if (TextUtils.isEmpty(m23540d)) {
                return;
            }
            JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
            m23308c(controllerConfigAsJSONObject);
            C7219f0.this.m23214j(C7219f0.this.m23180c(m23540d, controllerConfigAsJSONObject.toString()));
        }

        @JavascriptInterface
        public void getDemandSourceState(String str) {
            String m23193e;
            Logger.m23808i(C7219f0.this.f17870b, "getMediationState(" + str + ")");
            C7248f c7248f = new C7248f(str);
            String m23540d = c7248f.m23540d("demandSourceName");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
            String m23540d2 = c7248f.m23540d(C7198a.h.f17607m);
            if (m23540d2 == null || m23540d == null) {
                return;
            }
            try {
                C7246d.e productType = SDKUtils.getProductType(m23540d2);
                if (productType != null) {
                    C7245c m23419a = C7219f0.this.f17854I.m23419a(productType, fetchDemandSourceId);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C7198a.h.f17607m, m23540d2);
                    jSONObject.put("demandSourceName", m23540d);
                    jSONObject.put("demandSourceId", fetchDemandSourceId);
                    if (m23419a == null || m23419a.m23510a(-1)) {
                        m23193e = C7219f0.this.m23193e(str);
                    } else {
                        m23193e = C7219f0.this.m23198f(str);
                        jSONObject.put("state", m23419a.m23521j());
                    }
                    m23303a(m23193e, jSONObject.toString());
                }
            } catch (Exception e2) {
                C7219f0.this.m23165a(str, false, e2.getMessage(), (String) null);
                e2.printStackTrace();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
        
            if (android.text.TextUtils.isEmpty(r0) == false) goto L11;
         */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void getDeviceStatus(java.lang.String r5) {
            /*
                r4 = this;
                com.ironsource.sdk.controller.f0 r0 = com.ironsource.sdk.controller.C7219f0.this
                java.lang.String r0 = com.ironsource.sdk.controller.C7219f0.m23233z(r0)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "getDeviceStatus("
                r1.<init>(r2)
                r1.append(r5)
                java.lang.String r2 = ")"
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                com.ironsource.sdk.utils.Logger.m23808i(r0, r1)
                com.ironsource.sdk.controller.f0 r0 = com.ironsource.sdk.controller.C7219f0.this
                java.lang.String r0 = com.ironsource.sdk.controller.C7219f0.m23151a(r0, r5)
                com.ironsource.sdk.controller.f0 r1 = com.ironsource.sdk.controller.C7219f0.this
                java.lang.String r5 = com.ironsource.sdk.controller.C7219f0.m23171b(r1, r5)
                com.ironsource.sdk.controller.f0 r1 = com.ironsource.sdk.controller.C7219f0.this
                android.content.Context r2 = r1.getContext()
                java.lang.Object[] r1 = com.ironsource.sdk.controller.C7219f0.m23167a(r1, r2)
                r2 = 0
                r2 = r1[r2]
                java.lang.String r2 = (java.lang.String) r2
                r3 = 1
                r1 = r1[r3]
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 == 0) goto L4a
                boolean r0 = android.text.TextUtils.isEmpty(r5)
                if (r0 != 0) goto L51
                r0 = r5
                goto L52
            L4a:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L51
                goto L52
            L51:
                r0 = 0
            L52:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L67
                com.ironsource.sdk.controller.f0 r5 = com.ironsource.sdk.controller.C7219f0.this
                java.lang.String r1 = "onGetDeviceStatusSuccess"
                java.lang.String r3 = "onGetDeviceStatusFail"
                java.lang.String r5 = com.ironsource.sdk.controller.C7219f0.m23152a(r5, r0, r2, r1, r3)
                com.ironsource.sdk.controller.f0 r0 = com.ironsource.sdk.controller.C7219f0.this
                com.ironsource.sdk.controller.C7219f0.m23195e(r0, r5)
            L67:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.C7219f0.v.getDeviceStatus(java.lang.String):void");
        }

        @JavascriptInterface
        public void getDeviceVolume(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "getDeviceVolume(" + str + ")");
            try {
                Context context = C7219f0.this.getContext();
                float m23817a = C7291a.m23815b(context).m23817a(context);
                C7248f c7248f = new C7248f(str);
                c7248f.m23538b("deviceVolume", String.valueOf(m23817a));
                C7219f0.this.m23165a(c7248f.toString(), true, (String) null, (String) null);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @JavascriptInterface
        public void getInitSummery(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "getInitSummery(" + str + ")");
            C7248f c7248f = new C7248f(str);
            c7248f.m23535a(C7198a.i.f17694q0, C7219f0.this.f17864S);
            C7219f0.this.m23165a(c7248f.toString(), true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void getOrientation(String str) {
            C7177f.m22891a(C7179h.f17190z, new C7172a().m22876a(C7199b.f17747x, str).m22877a());
            String m23198f = C7219f0.this.m23198f(str);
            String jSONObject = SDKUtils.getOrientation(C7219f0.this.getContext()).toString();
            if (TextUtils.isEmpty(m23198f)) {
                return;
            }
            C7219f0.this.m23214j(C7219f0.this.m23155a(m23198f, jSONObject, C7198a.g.f17513c0, C7198a.g.f17515d0));
        }

        @JavascriptInterface
        public void getUserData(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "getUserData(" + str + ")");
            C7248f c7248f = new C7248f(str);
            if (!c7248f.m23536a(C7198a.h.f17580W)) {
                C7219f0.this.m23165a(str, false, C7198a.c.f17432H, (String) null);
                return;
            }
            String m23198f = C7219f0.this.m23198f(str);
            String m23540d = c7248f.m23540d(C7198a.h.f17580W);
            C7219f0.this.m23214j(C7219f0.this.m23180c(m23198f, C7219f0.this.m23156a(m23540d, C7292b.m23826e().m23827a(m23540d), null, null, null, null, null, null, null, false)));
        }

        @JavascriptInterface
        public void iabTokenAPI(String str) {
            try {
                Logger.m23808i(C7219f0.this.f17870b, "iabTokenAPI(" + str + ")");
                C7219f0.this.f17857L.m23116a(new C7248f(str).toString(), new e0());
            } catch (Exception e2) {
                e2.printStackTrace();
                Logger.m23808i(C7219f0.this.f17870b, "iabTokenAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void initController(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "initController(" + str + ")");
            C7248f c7248f = new C7248f(str);
            CountDownTimer countDownTimer = C7219f0.this.f17881m;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                C7219f0.this.f17881m = null;
            }
            if (c7248f.m23536a(C7198a.h.f17615q)) {
                String m23540d = c7248f.m23540d(C7198a.h.f17615q);
                if (C7198a.h.f17619s.equalsIgnoreCase(m23540d)) {
                    C7219f0.this.f17877i = true;
                    C7219f0.this.f17862Q.mo23340f();
                    return;
                }
                if (C7198a.h.f17617r.equalsIgnoreCase(m23540d)) {
                    C7219f0.this.f17862Q.mo23337a();
                    return;
                }
                if (!C7198a.h.f17621t.equalsIgnoreCase(m23540d)) {
                    Logger.m23808i(C7219f0.this.f17870b, "No STAGE mentioned! should not get here!");
                    return;
                }
                String m23540d2 = c7248f.m23540d("errMsg");
                C7219f0.this.f17862Q.mo23338b("controller js failed to initialize : " + m23540d2);
            }
        }

        @JavascriptInterface
        public void omidAPI(String str) {
            C7219f0.this.m23277c(new w(str));
        }

        @JavascriptInterface
        public void onAdWindowsClosed(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onAdWindowsClosed(" + str + ")");
            C7219f0.this.f17851F.m23475a();
            C7219f0.this.f17851F.m23495f(null);
            C7219f0.this.f17878j = null;
            C7248f c7248f = new C7248f(str);
            String m23540d = c7248f.m23540d(C7198a.h.f17607m);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
            C7246d.e m23207h = C7219f0.this.m23207h(m23540d);
            Log.d(C7219f0.this.f17871c, "onAdClosed() with type " + m23207h);
            if (C7219f0.this.m23220n(m23540d)) {
                C7219f0.this.m23249a(m23207h, fetchDemandSourceId);
            }
        }

        @JavascriptInterface
        public void onCleanUpNonDisplayBannersSuccess(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onCleanUpNonDisplayBannersSuccess() value=" + str);
        }

        @JavascriptInterface
        public void onGetApplicationInfoFail(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onGetApplicationInfoFail(" + str + ")");
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17531n, str);
        }

        @JavascriptInterface
        public void onGetApplicationInfoSuccess(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onGetApplicationInfoSuccess(" + str + ")");
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17530m, str);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapFail(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onGetCachedFilesMapFail(" + str + ")");
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17534q, str);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapSuccess(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onGetCachedFilesMapSuccess(" + str + ")");
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17535r, str);
        }

        @JavascriptInterface
        public void onGetDeviceStatusFail(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onGetDeviceStatusFail(" + str + ")");
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17529l, str);
        }

        @JavascriptInterface
        public void onGetDeviceStatusSuccess(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onGetDeviceStatusSuccess(" + str + ")");
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17528k, str);
        }

        @JavascriptInterface
        public void onGetUserCreditsFail(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onGetUserCreditsFail(" + str + ")");
            String m23540d = new C7248f(str).m23540d("errMsg");
            if (C7219f0.this.m23220n(C7246d.e.OfferWall.toString())) {
                C7219f0.this.m23273b(new t(m23540d));
            }
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17521g0, str);
        }

        @JavascriptInterface
        public void onInitBannerFail(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onInitBannerFail(" + str + ")");
            C7248f c7248f = new C7248f(str);
            String m23540d = c7248f.m23540d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.m23808i(C7219f0.this.f17870b, "onInitBannerFail failed with no demand source");
                return;
            }
            C7230o c7230o = C7219f0.this.f17854I;
            C7246d.e eVar = C7246d.e.Banner;
            C7245c m23419a = c7230o.m23419a(eVar, fetchDemandSourceId);
            if (m23419a != null) {
                m23419a.m23512b(3);
            }
            if (C7219f0.this.m23220n(eVar.toString())) {
                C7219f0.this.m23273b(new p(m23540d, fetchDemandSourceId));
            }
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17503S, str);
        }

        @JavascriptInterface
        public void onInitBannerSuccess(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onInitBannerSuccess()");
            C7219f0.this.m23201f(C7198a.g.f17502R, C7069a.f16126e);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new C7248f(str));
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.m23808i(C7219f0.this.f17870b, "onInitBannerSuccess failed with no demand source");
            } else if (C7219f0.this.m23220n(C7246d.e.Banner.toString())) {
                C7219f0.this.m23273b(new o(fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitInterstitialFail(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onInitInterstitialFail(" + str + ")");
            C7248f c7248f = new C7248f(str);
            String m23540d = c7248f.m23540d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.m23808i(C7219f0.this.f17870b, "onInitInterstitialSuccess failed with no demand source");
                return;
            }
            C7230o c7230o = C7219f0.this.f17854I;
            C7246d.e eVar = C7246d.e.Interstitial;
            C7245c m23419a = c7230o.m23419a(eVar, fetchDemandSourceId);
            if (m23419a != null) {
                m23419a.m23512b(3);
            }
            if (C7219f0.this.m23220n(eVar.toString())) {
                C7219f0.this.m23273b(new f(m23540d, fetchDemandSourceId));
            }
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17494J, str);
        }

        @JavascriptInterface
        public void onInitInterstitialSuccess(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onInitInterstitialSuccess()");
            C7219f0.this.m23201f(C7198a.g.f17493I, C7069a.f16126e);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new C7248f(str));
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.m23808i(C7219f0.this.f17870b, "onInitInterstitialSuccess failed with no demand source");
            } else if (C7219f0.this.m23220n(C7246d.e.Interstitial.toString())) {
                C7219f0.this.m23273b(new e(fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitOfferWallFail(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onInitOfferWallFail(" + str + ")");
            C7219f0.this.f17851F.m23479a(false);
            String m23540d = new C7248f(str).m23540d("errMsg");
            if (C7219f0.this.f17851F.m23504l()) {
                C7219f0.this.f17851F.m23483b(false);
                if (C7219f0.this.m23220n(C7246d.e.OfferWall.toString())) {
                    C7219f0.this.m23273b(new j(m23540d));
                }
            }
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17486B, str);
        }

        @JavascriptInterface
        public void onInitOfferWallSuccess(String str) {
            C7219f0.this.m23201f(C7198a.g.f17485A, C7069a.f16126e);
            C7219f0.this.f17851F.m23479a(true);
            if (C7219f0.this.f17851F.m23504l()) {
                C7219f0.this.f17851F.m23483b(false);
                if (C7219f0.this.m23220n(C7246d.e.OfferWall.toString())) {
                    C7219f0.this.m23273b(new i());
                }
            }
        }

        @JavascriptInterface
        public void onInitRewardedVideoFail(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onInitRewardedVideoFail(" + str + ")");
            C7248f c7248f = new C7248f(str);
            String m23540d = c7248f.m23540d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
            C7230o c7230o = C7219f0.this.f17854I;
            C7246d.e eVar = C7246d.e.RewardedVideo;
            C7245c m23419a = c7230o.m23419a(eVar, fetchDemandSourceId);
            if (m23419a != null) {
                m23419a.m23512b(3);
            }
            if (C7219f0.this.m23220n(eVar.toString())) {
                C7219f0.this.m23273b(new a(m23540d, fetchDemandSourceId));
            }
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17520g, str);
        }

        @JavascriptInterface
        public void onLoadBannerFail(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onLoadBannerFail()");
            C7248f c7248f = new C7248f(str);
            String m23540d = c7248f.m23540d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            if (!TextUtils.isEmpty(fetchDemandSourceId) && C7219f0.this.m23220n(C7246d.e.Banner.toString())) {
                C7219f0.this.m23273b(new r(m23540d, fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onLoadBannerSuccess(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onLoadBannerSuccess()");
            C7248f c7248f = new C7248f(str);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
            String m23540d = c7248f.m23540d("adViewId");
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            InterfaceC7190f mo22933a = C7189e.m22964a().mo22933a(m23540d);
            if (mo22933a == null) {
                C7219f0.this.f17846A.mo23012a(fetchDemandSourceId, "not found view for the current adViewId= " + m23540d);
                return;
            }
            if (mo22933a instanceof C7186b) {
                C7186b c7186b = (C7186b) mo22933a;
                if (C7219f0.this.m23220n(C7246d.e.Banner.toString())) {
                    C7219f0.this.m23273b(new q(fetchDemandSourceId, c7186b));
                }
            }
        }

        @JavascriptInterface
        public void onLoadInterstitialFail(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onLoadInterstitialFail(" + str + ")");
            C7248f c7248f = new C7248f(str);
            String m23540d = c7248f.m23540d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                return;
            }
            m23304a(fetchDemandSourceId, false);
            if (C7219f0.this.m23220n(C7246d.e.Interstitial.toString())) {
                C7219f0.this.m23273b(new m(m23540d, fetchDemandSourceId));
            }
            C7219f0.this.m23201f(C7198a.g.f17497M, C7069a.f16126e);
        }

        @JavascriptInterface
        public void onLoadInterstitialSuccess(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onLoadInterstitialSuccess(" + str + ")");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new C7248f(str));
            m23304a(fetchDemandSourceId, true);
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            if (C7219f0.this.m23220n(C7246d.e.Interstitial.toString())) {
                C7219f0.this.m23273b(new l(fetchDemandSourceId));
            }
            C7219f0.this.m23201f(C7198a.g.f17496L, C7069a.f16126e);
        }

        @JavascriptInterface
        public void onOfferWallGeneric(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onOfferWallGeneric(" + str + ")");
        }

        @JavascriptInterface
        public void onReceivedMessage(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onReceivedMessage(" + str + ")");
            C6911b.f14902a.m20637a(new s(str));
        }

        @JavascriptInterface
        public void onShowInterstitialFail(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onShowInterstitialFail(" + str + ")");
            C7248f c7248f = new C7248f(str);
            String m23540d = c7248f.m23540d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                return;
            }
            m23304a(fetchDemandSourceId, false);
            if (C7219f0.this.m23220n(C7246d.e.Interstitial.toString())) {
                C7219f0.this.m23273b(new n(m23540d, fetchDemandSourceId));
            }
            C7219f0.this.m23201f(C7198a.g.f17500P, str);
        }

        @JavascriptInterface
        public void onShowInterstitialSuccess(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onShowInterstitialSuccess(" + str + ")");
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new C7248f(str));
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.m23808i(C7219f0.this.f17870b, "onShowInterstitialSuccess called with no demand");
                return;
            }
            C7244b c7244b = C7219f0.this.f17851F;
            C7246d.e eVar = C7246d.e.Interstitial;
            c7244b.m23476a(eVar.ordinal());
            C7219f0.this.f17851F.m23495f(fetchDemandSourceId);
            if (C7219f0.this.m23220n(eVar.toString())) {
                C7219f0.this.m23273b(new h(fetchDemandSourceId));
                C7219f0.this.m23201f(C7198a.g.f17499O, str);
            }
            m23304a(fetchDemandSourceId, false);
        }

        @JavascriptInterface
        public void onShowOfferWallFail(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onShowOfferWallFail(" + str + ")");
            String m23540d = new C7248f(str).m23540d("errMsg");
            if (C7219f0.this.m23220n(C7246d.e.OfferWall.toString())) {
                C7219f0.this.m23273b(new d(m23540d));
            }
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17490F, str);
        }

        @JavascriptInterface
        public void onShowOfferWallSuccess(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onShowOfferWallSuccess(" + str + ")");
            C7244b c7244b = C7219f0.this.f17851F;
            C7246d.e eVar = C7246d.e.OfferWall;
            c7244b.m23476a(eVar.ordinal());
            String valueFromJsonObject = SDKUtils.getValueFromJsonObject(str, C7198a.f17390i);
            if (C7219f0.this.m23220n(eVar.toString())) {
                C7219f0.this.m23273b(new c(valueFromJsonObject));
            }
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17489E, str);
        }

        @JavascriptInterface
        public void onShowRewardedVideoFail(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onShowRewardedVideoFail(" + str + ")");
            C7248f c7248f = new C7248f(str);
            String m23540d = c7248f.m23540d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
            if (C7219f0.this.m23220n(C7246d.e.RewardedVideo.toString())) {
                C7219f0.this.m23273b(new b(m23540d, fetchDemandSourceId));
            }
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17526j, str);
        }

        @JavascriptInterface
        public void onShowRewardedVideoSuccess(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onShowRewardedVideoSuccess(" + str + ")");
            C7219f0.this.m23165a(str, true, (String) null, (String) null);
            C7219f0.this.m23201f(C7198a.g.f17524i, str);
        }

        @JavascriptInterface
        public void onVideoStatusChanged(String str) {
            Log.d(C7219f0.this.f17870b, "onVideoStatusChanged(" + str + ")");
            C7248f c7248f = new C7248f(str);
            String m23540d = c7248f.m23540d(C7198a.h.f17607m);
            if (C7219f0.this.f17850E == null || TextUtils.isEmpty(m23540d)) {
                return;
            }
            String m23540d2 = c7248f.m23540d("status");
            if (C7198a.h.f17592e0.equalsIgnoreCase(m23540d2)) {
                C7219f0.this.f17850E.onVideoStarted();
                return;
            }
            if (C7198a.h.f17594f0.equalsIgnoreCase(m23540d2)) {
                C7219f0.this.f17850E.onVideoPaused();
                return;
            }
            if (C7198a.h.f17596g0.equalsIgnoreCase(m23540d2)) {
                C7219f0.this.f17850E.onVideoResumed();
                return;
            }
            if (C7198a.h.f17598h0.equalsIgnoreCase(m23540d2)) {
                C7219f0.this.f17850E.onVideoEnded();
                return;
            }
            if (C7198a.h.f17600i0.equalsIgnoreCase(m23540d2)) {
                C7219f0.this.f17850E.onVideoStopped();
                return;
            }
            Logger.m23808i(C7219f0.this.f17870b, "onVideoStatusChanged: unknown status: " + m23540d2);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00cf A[Catch: Exception -> 0x00d7, TryCatch #0 {Exception -> 0x00d7, blocks: (B:3:0x0037, B:14:0x007c, B:17:0x0093, B:18:0x00ac, B:19:0x00d3, B:21:0x00af, B:22:0x00cf, B:23:0x0057, B:26:0x0061, B:29:0x006b), top: B:2:0x0037 }] */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void openUrl(java.lang.String r13) {
            /*
                r12 = this;
                java.lang.String r0 = "method "
                com.ironsource.sdk.controller.f0 r1 = com.ironsource.sdk.controller.C7219f0.this
                java.lang.String r1 = com.ironsource.sdk.controller.C7219f0.m23233z(r1)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "openUrl("
                r2.<init>(r3)
                r2.append(r13)
                java.lang.String r3 = ")"
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                com.ironsource.sdk.utils.Logger.m23808i(r1, r2)
                com.ironsource.sdk.data.f r1 = new com.ironsource.sdk.data.f
                r1.<init>(r13)
                java.lang.String r2 = "url"
                java.lang.String r2 = r1.m23540d(r2)
                java.lang.String r3 = "method"
                java.lang.String r3 = r1.m23540d(r3)
                java.lang.String r4 = "package_name"
                java.lang.String r1 = r1.m23540d(r4)
                r4 = 0
                r5 = 0
                com.ironsource.sdk.controller.f0 r6 = com.ironsource.sdk.controller.C7219f0.this     // Catch: java.lang.Exception -> Ld7
                android.content.Context r6 = r6.getCurrentActivityContext()     // Catch: java.lang.Exception -> Ld7
                java.lang.String r7 = r3.toLowerCase()     // Catch: java.lang.Exception -> Ld7
                int r8 = r7.hashCode()     // Catch: java.lang.Exception -> Ld7
                r9 = -1455867212(0xffffffffa9393ab4, float:-4.112917E-14)
                r10 = 2
                r11 = 1
                if (r8 == r9) goto L6b
                r9 = 109770977(0x68af8e1, float:5.2275525E-35)
                if (r8 == r9) goto L61
                r9 = 1224424441(0x48fb3bf9, float:514527.78)
                if (r8 == r9) goto L57
                goto L75
            L57:
                java.lang.String r8 = "webview"
                boolean r7 = r7.equals(r8)     // Catch: java.lang.Exception -> Ld7
                if (r7 == 0) goto L75
                r7 = 1
                goto L76
            L61:
                java.lang.String r8 = "store"
                boolean r7 = r7.equals(r8)     // Catch: java.lang.Exception -> Ld7
                if (r7 == 0) goto L75
                r7 = 2
                goto L76
            L6b:
                java.lang.String r8 = "external_browser"
                boolean r7 = r7.equals(r8)     // Catch: java.lang.Exception -> Ld7
                if (r7 == 0) goto L75
                r7 = 0
                goto L76
            L75:
                r7 = -1
            L76:
                if (r7 == 0) goto Lcf
                if (r7 == r11) goto Laf
                if (r7 == r10) goto L93
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld7
                r1.<init>(r0)     // Catch: java.lang.Exception -> Ld7
                r1.append(r3)     // Catch: java.lang.Exception -> Ld7
                java.lang.String r0 = " is unsupported"
                r1.append(r0)     // Catch: java.lang.Exception -> Ld7
                java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> Ld7
                com.ironsource.sdk.controller.f0 r1 = com.ironsource.sdk.controller.C7219f0.this     // Catch: java.lang.Exception -> Ld7
                com.ironsource.sdk.controller.C7219f0.m23160a(r1, r13, r4, r0, r5)     // Catch: java.lang.Exception -> Ld7
                goto Le4
            L93:
                android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Exception -> Ld7
                java.lang.Class<com.ironsource.sdk.controller.OpenUrlActivity> r1 = com.ironsource.sdk.controller.OpenUrlActivity.class
                r0.<init>(r6, r1)     // Catch: java.lang.Exception -> Ld7
                java.lang.String r1 = com.ironsource.sdk.controller.C7219f0.f17842d0     // Catch: java.lang.Exception -> Ld7
                r0.putExtra(r1, r2)     // Catch: java.lang.Exception -> Ld7
                java.lang.String r1 = com.ironsource.sdk.controller.C7219f0.f17841c0     // Catch: java.lang.Exception -> Ld7
                r0.putExtra(r1, r11)     // Catch: java.lang.Exception -> Ld7
                java.lang.String r1 = com.ironsource.sdk.controller.C7219f0.f17843e0     // Catch: java.lang.Exception -> Ld7
                r0.putExtra(r1, r11)     // Catch: java.lang.Exception -> Ld7
                r6.startActivity(r0)     // Catch: java.lang.Exception -> Ld7
            Lac:
                com.ironsource.sdk.controller.f0 r0 = com.ironsource.sdk.controller.C7219f0.this     // Catch: java.lang.Exception -> Ld7
                goto Ld3
            Laf:
                android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Exception -> Ld7
                java.lang.Class<com.ironsource.sdk.controller.OpenUrlActivity> r1 = com.ironsource.sdk.controller.OpenUrlActivity.class
                r0.<init>(r6, r1)     // Catch: java.lang.Exception -> Ld7
                java.lang.String r1 = com.ironsource.sdk.controller.C7219f0.f17842d0     // Catch: java.lang.Exception -> Ld7
                r0.putExtra(r1, r2)     // Catch: java.lang.Exception -> Ld7
                java.lang.String r1 = com.ironsource.sdk.controller.C7219f0.f17843e0     // Catch: java.lang.Exception -> Ld7
                r0.putExtra(r1, r11)     // Catch: java.lang.Exception -> Ld7
                java.lang.String r1 = "immersive"
                com.ironsource.sdk.controller.f0 r2 = com.ironsource.sdk.controller.C7219f0.this     // Catch: java.lang.Exception -> Ld7
                boolean r2 = com.ironsource.sdk.controller.C7219f0.m23219n(r2)     // Catch: java.lang.Exception -> Ld7
                r0.putExtra(r1, r2)     // Catch: java.lang.Exception -> Ld7
                r6.startActivity(r0)     // Catch: java.lang.Exception -> Ld7
                goto Lac
            Lcf:
                com.ironsource.environment.C6906o.m20623a(r6, r2, r1)     // Catch: java.lang.Exception -> Ld7
                goto Lac
            Ld3:
                com.ironsource.sdk.controller.C7219f0.m23160a(r0, r13, r11, r5, r5)     // Catch: java.lang.Exception -> Ld7
                goto Le4
            Ld7:
                r0 = move-exception
                com.ironsource.sdk.controller.f0 r1 = com.ironsource.sdk.controller.C7219f0.this
                java.lang.String r2 = r0.getMessage()
                com.ironsource.sdk.controller.C7219f0.m23160a(r1, r13, r4, r2, r5)
                r0.printStackTrace()
            Le4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.C7219f0.v.openUrl(java.lang.String):void");
        }

        @JavascriptInterface
        public void pauseControllerWebview() {
            C7219f0.this.m23277c(new RunnableC9454v());
        }

        @JavascriptInterface
        public void permissionsAPI(String str) {
            try {
                Logger.m23808i(C7219f0.this.f17870b, "permissionsAPI(" + str + ")");
                C7219f0.this.f17856K.m23458a(new C7248f(str).toString(), new e0());
            } catch (Exception e2) {
                e2.printStackTrace();
                Logger.m23808i(C7219f0.this.f17870b, "permissionsAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void postAdEventNotification(String str) {
            try {
                Logger.m23808i(C7219f0.this.f17870b, "postAdEventNotification(" + str + ")");
                C7248f c7248f = new C7248f(str);
                String m23540d = c7248f.m23540d(C7198a.h.f17604k0);
                if (TextUtils.isEmpty(m23540d)) {
                    C7219f0.this.m23165a(str, false, C7198a.c.f17457y, (String) null);
                    return;
                }
                String m23540d2 = c7248f.m23540d(C7198a.h.f17606l0);
                String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c7248f);
                String str2 = !TextUtils.isEmpty(fetchDemandSourceId) ? fetchDemandSourceId : m23540d2;
                JSONObject jSONObject = (JSONObject) c7248f.m23537b(C7198a.h.f17608m0);
                String m23540d3 = c7248f.m23540d(C7198a.h.f17607m);
                C7246d.e m23207h = C7219f0.this.m23207h(m23540d3);
                if (!C7219f0.this.m23220n(m23540d3)) {
                    C7219f0.this.m23165a(str, false, C7198a.c.f17456x, (String) null);
                    return;
                }
                String m23198f = C7219f0.this.m23198f(str);
                if (!TextUtils.isEmpty(m23198f)) {
                    C7219f0.this.m23214j(C7219f0.this.m23155a(m23198f, C7219f0.this.m23156a(C7198a.h.f17607m, m23540d3, C7198a.h.f17604k0, m23540d, "demandSourceName", m23540d2, "demandSourceId", str2, null, false), C7198a.g.f17523h0, C7198a.g.f17525i0));
                }
                C7219f0.this.m23273b(new u(m23207h, str2, m23540d, jSONObject));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @JavascriptInterface
        public void removeCloseEventHandler(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "removeCloseEventHandler(" + str + ")");
            if (C7219f0.this.f17880l != null) {
                C7219f0.this.f17880l.cancel();
            }
            C7219f0.this.f17879k = true;
        }

        @JavascriptInterface
        public void removeMessagingInterface(String str) {
            C7219f0.this.m23277c(new x());
        }

        @JavascriptInterface
        public void requestToDestroyBanner(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "onCleanUpNonDisplayBannersFail() value=" + str);
        }

        @JavascriptInterface
        public void resumeControllerWebview() {
            C7219f0.this.m23277c(new k());
        }

        @JavascriptInterface
        public void saveFile(String str) {
            try {
                Logger.m23808i(C7219f0.this.f17870b, "saveFile(" + str + ")");
                C7248f c7248f = new C7248f(str);
                String m23540d = c7248f.m23540d("path");
                String m23540d2 = c7248f.m23540d(C7198a.h.f17585b);
                if (TextUtils.isEmpty(m23540d2)) {
                    C7219f0.this.m23165a(str, false, C7198a.c.f17439g, "1");
                    return;
                }
                C7255d c7255d = new C7255d(IronSourceStorageUtils.buildAbsolutePathToDirInCache(C7219f0.this.f17848C, m23540d), SDKUtils.getFileName(m23540d2));
                IronSourceStorageUtils.ensurePathSafety(c7255d, C7219f0.this.f17848C);
                if (C7300a.m23908d(C7219f0.this.f17848C) <= 0) {
                    C7219f0.this.m23165a(str, false, C7271a.f18491A, (String) null);
                    return;
                }
                if (!SDKUtils.isExternalStorageAvailable()) {
                    C7219f0.this.m23165a(str, false, C7271a.f18492B, (String) null);
                    return;
                }
                if (c7255d.exists()) {
                    C7219f0.this.m23165a(str, false, C7271a.f18523z, (String) null);
                    return;
                }
                if (!C7167b.m22847g(C7219f0.this.getContext())) {
                    C7219f0.this.m23165a(str, false, C7271a.f18493C, (String) null);
                    return;
                }
                C7219f0.this.m23165a(str, true, (String) null, (String) null);
                C7219f0.this.f17876h.m23723a(c7255d, m23540d2, c7248f.m23531a("connectionTimeout", 0), c7248f.m23531a("readTimeout", 0));
            } catch (Exception e2) {
                C7219f0.this.m23165a(str, false, e2.getMessage(), (String) null);
                e2.printStackTrace();
            }
        }

        @JavascriptInterface
        public void setBackButtonState(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "setBackButtonState(" + str + ")");
            C7292b.m23826e().m23833c(new C7248f(str).m23540d("state"));
        }

        @JavascriptInterface
        public void setForceClose(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "setForceClose(" + str + ")");
            C7248f c7248f = new C7248f(str);
            String m23540d = c7248f.m23540d("width");
            String m23540d2 = c7248f.m23540d("height");
            C7219f0.this.f17882n = Integer.parseInt(m23540d);
            C7219f0.this.f17883o = Integer.parseInt(m23540d2);
            C7219f0.this.f17884p = c7248f.m23540d(C7198a.h.f17569L);
        }

        @JavascriptInterface
        public void setMixedContentAlwaysAllow(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "setMixedContentAlwaysAllow(" + str + ")");
            C7219f0.this.m23277c(new y());
        }

        @JavascriptInterface
        public void setOrientation(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "setOrientation(" + str + ")");
            String m23540d = new C7248f(str).m23540d("orientation");
            C7219f0.this.setOrientationState(m23540d);
            if (C7219f0.this.f17868W != null) {
                C7219f0.this.f17868W.onOrientationChanged(m23540d, C7300a.m23915g(C7219f0.this.getContext()));
            }
        }

        @JavascriptInterface
        public void setStoreSearchKeys(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "setStoreSearchKeys(" + str + ")");
            C7292b.m23826e().m23836e(str);
        }

        @JavascriptInterface
        public void setTouchListener(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "removeCloseEventHandler(" + str + ")");
            C7219f0.this.m23277c(new d0());
        }

        @JavascriptInterface
        public void setUserData(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "setUserData(" + str + ")");
            C7248f c7248f = new C7248f(str);
            if (!c7248f.m23536a(C7198a.h.f17580W)) {
                C7219f0.this.m23165a(str, false, C7198a.c.f17432H, (String) null);
                return;
            }
            if (!c7248f.m23536a("value")) {
                C7219f0.this.m23165a(str, false, C7198a.c.f17433I, (String) null);
                return;
            }
            String m23540d = c7248f.m23540d(C7198a.h.f17580W);
            String m23540d2 = c7248f.m23540d("value");
            C7292b.m23826e().m23829a(m23540d, m23540d2);
            C7219f0.this.m23214j(C7219f0.this.m23180c(C7219f0.this.m23198f(str), C7219f0.this.m23156a(m23540d, m23540d2, null, null, null, null, null, null, null, false)));
        }

        @JavascriptInterface
        public void setWebviewBackgroundColor(String str) {
            Logger.m23808i(C7219f0.this.f17870b, "setWebviewBackgroundColor(" + str + ")");
            C7219f0.this.setWebviewBackground(str);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$w */
    private interface w {
        /* renamed from: a */
        void mo23299a(String str, C7246d.e eVar, C7245c c7245c);
    }

    /* renamed from: com.ironsource.sdk.controller.f0$x */
    static class x {

        /* renamed from: a */
        String f18013a;

        /* renamed from: b */
        String f18014b;

        x() {
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f0$y */
    public enum y {
        Display,
        Gone
    }

    /* renamed from: com.ironsource.sdk.controller.f0$z */
    private class z implements View.OnTouchListener {

        /* renamed from: com.ironsource.sdk.controller.f0$z$a */
        class a extends CountDownTimer {
            a(long j2, long j3) {
                super(j2, j3);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                Logger.m23808i(C7219f0.this.f17870b, "Close Event Timer Finish");
                if (C7219f0.this.f17879k) {
                    C7219f0.this.f17879k = false;
                } else {
                    C7219f0.this.m23278c(C7198a.h.f17599i);
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
                Logger.m23808i(C7219f0.this.f17870b, "Close Event Timer Tick " + j2);
            }
        }

        private z() {
        }

        /* synthetic */ z(C7219f0 c7219f0, j jVar) {
            this();
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                String str = C7219f0.this.f17870b;
                StringBuilder sb = new StringBuilder("X:");
                int i2 = (int) x;
                sb.append(i2);
                sb.append(" Y:");
                int i3 = (int) y;
                sb.append(i3);
                Logger.m23808i(str, sb.toString());
                int m23930o = C7300a.m23930o();
                int m23916h = C7300a.m23916h();
                Logger.m23808i(C7219f0.this.f17870b, "Width:" + m23930o + " Height:" + m23916h);
                int dpToPx = SDKUtils.dpToPx((long) C7219f0.this.f17882n);
                int dpToPx2 = SDKUtils.dpToPx((long) C7219f0.this.f17883o);
                if (C7198a.e.f17473b.equalsIgnoreCase(C7219f0.this.f17884p)) {
                    i2 = m23930o - i2;
                } else if (!C7198a.e.f17474c.equalsIgnoreCase(C7219f0.this.f17884p)) {
                    if (C7198a.e.f17475d.equalsIgnoreCase(C7219f0.this.f17884p)) {
                        i2 = m23930o - i2;
                    } else if (!C7198a.e.f17476e.equalsIgnoreCase(C7219f0.this.f17884p)) {
                        i2 = 0;
                        i3 = 0;
                    }
                    i3 = m23916h - i3;
                }
                if (i2 <= dpToPx && i3 <= dpToPx2) {
                    C7219f0.this.f17879k = false;
                    if (C7219f0.this.f17880l != null) {
                        C7219f0.this.f17880l.cancel();
                    }
                    C7219f0.this.f17880l = new a(2000L, 500L).start();
                }
            }
            return false;
        }
    }

    public C7219f0(Context context, C7230o c7230o, C7216e c7216e, InterfaceC7224i interfaceC7224i, C6911b c6911b, int i2, C7275e c7275e, String str, InterfaceC7233r.a aVar, InterfaceC7233r.b bVar, String str2, String str3) throws Throwable {
        super(context);
        this.f17870b = "f0";
        this.f17871c = IronSourceConstants.IRONSOURCE_CONFIG_NAME;
        this.f17872d = "We're sorry, some error occurred. we will investigate it";
        this.f17882n = 50;
        this.f17883o = 50;
        this.f17884p = C7198a.e.f17473b;
        j jVar = null;
        this.f17847B = null;
        this.f17852G = new Object();
        this.f17853H = false;
        Logger.m23808i("f0", "C'tor");
        this.f17867V = c7216e;
        this.f17862Q = interfaceC7224i;
        this.f17869a = c6911b;
        this.f17854I = c7230o;
        m23194e(context);
        this.f17848C = str;
        this.f17851F = new C7244b();
        this.f17864S = new JSONObject();
        this.f17876h = c7275e;
        c7275e.m23724a(this);
        this.f17865T = aVar;
        this.f17866U = bVar;
        this.f17849D = new C7225j(SDKUtils.getNetworkConfiguration(), this.f17848C, SDKUtils.getControllerUrl(), c7275e);
        s sVar = new s(this, jVar);
        this.f17885q = sVar;
        setWebViewClient(new a0(this, jVar));
        setWebChromeClient(sVar);
        C7295e.m23870a(this);
        m23209h();
        setDownloadListener(this);
        this.f17863R = m23178c(context);
        mo23271b(context);
        setDebugMode(i2);
        this.f17873e = str2;
        this.f17874f = str3;
    }

    /* renamed from: a */
    private x m23148a(C7246d.e eVar, C7245c c7245c) {
        x xVar = new x();
        if (eVar == C7246d.e.RewardedVideo || eVar == C7246d.e.Interstitial || eVar == C7246d.e.OfferWall || eVar == C7246d.e.Banner) {
            HashMap hashMap = new HashMap();
            hashMap.put("applicationKey", this.f17873e);
            if (!TextUtils.isEmpty(this.f17874f)) {
                hashMap.put("applicationUserId", this.f17874f);
            }
            if (c7245c != null) {
                if (c7245c.m23518g() != null) {
                    hashMap.putAll(c7245c.m23518g());
                    hashMap.put(C7198a.h.f17632y0, String.valueOf(C7285a.f18556a.m23752c(c7245c.m23519h())));
                }
                hashMap.put("demandSourceName", c7245c.m23517f());
                hashMap.put("demandSourceId", c7245c.m23519h());
            }
            Map<String, String> m23175b = m23175b(eVar);
            if (m23175b != null) {
                hashMap.putAll(m23175b);
            }
            String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
            C7198a.g m23067a = C7198a.g.m23067a(eVar);
            String m23155a = m23155a(m23067a.f17544a, flatMapToJsonAsString, m23067a.f17545b, m23067a.f17546c);
            xVar.f18013a = m23067a.f17544a;
            xVar.f18014b = m23155a;
        } else if (eVar == C7246d.e.OfferWallCredits) {
            String m23155a2 = m23155a(C7198a.g.f17488D, m23156a(C7198a.h.f17607m, C7198a.h.f17584a0, "applicationKey", this.f17873e, "applicationUserId", this.f17874f, null, null, null, false), "null", C7198a.g.f17521g0);
            xVar.f18013a = C7198a.g.f17488D;
            xVar.f18014b = m23155a2;
        }
        return xVar;
    }

    /* renamed from: a */
    private String m23154a(C7246d.e eVar, JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("sessionDepth", Integer.toString(jSONObject.optInt("sessionDepth")));
        String optString = jSONObject.optString("demandSourceName");
        String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(jSONObject);
        C7245c m23419a = this.f17854I.m23419a(eVar, fetchDemandSourceId);
        if (m23419a != null) {
            if (m23419a.m23518g() != null) {
                hashMap.putAll(m23419a.m23518g());
            }
            if (!TextUtils.isEmpty(optString)) {
                hashMap.put("demandSourceName", optString);
            }
            if (!TextUtils.isEmpty(fetchDemandSourceId)) {
                hashMap.put("demandSourceId", fetchDemandSourceId);
            }
        }
        Map<String, String> m23175b = m23175b(eVar);
        if (m23175b != null) {
            hashMap.putAll(m23175b);
        }
        String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
        C7198a.g m23068b = C7198a.g.m23068b(eVar);
        return m23155a(m23068b.f17544a, flatMapToJsonAsString, m23068b.f17545b, m23068b.f17546c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m23155a(String str, String str2, String str3, String str4) {
        return new InterfaceC7236u.a(str, str2, str3, str4).mo23442a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m23156a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                jSONObject.put(str, SDKUtils.encodeString(str2));
            }
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                jSONObject.put(str3, SDKUtils.encodeString(str4));
            }
            if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                jSONObject.put(str5, SDKUtils.encodeString(str6));
            }
            if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                jSONObject.put(str7, SDKUtils.encodeString(str8));
            }
            if (!TextUtils.isEmpty(str9)) {
                jSONObject.put(str9, z2);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public InterfaceC8912a m23158a(C7246d.e eVar) {
        if (eVar == C7246d.e.Interstitial) {
            return this.f17893y;
        }
        if (eVar == C7246d.e.RewardedVideo) {
            return this.f17892x;
        }
        if (eVar == C7246d.e.Banner) {
            return this.f17846A;
        }
        return null;
    }

    /* renamed from: a */
    private void m23162a(C7245c c7245c, Map<String, String> map) {
        Map<String, String> mergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, c7245c.m23511b()});
        this.f17851F.m23490d(c7245c.m23519h(), true);
        m23214j(m23155a(C7198a.g.f17495K, SDKUtils.flatMapToJsonAsString(mergeHashMaps), C7198a.g.f17496L, C7198a.g.f17497M));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m23163a(String str, C7246d.e eVar, C7245c c7245c) {
        if (m23220n(eVar.toString())) {
            m23273b(new a(eVar, c7245c, str));
        }
    }

    /* renamed from: a */
    private void m23164a(String str, C7246d.e eVar, C7245c c7245c, w wVar) {
        if (TextUtils.isEmpty(str)) {
            wVar.mo23299a("Application key are missing", eVar, c7245c);
        } else {
            m23214j(m23148a(eVar, c7245c).f18014b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (android.text.TextUtils.isEmpty(r1) == false) goto L11;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m23165a(java.lang.String r4, boolean r5, java.lang.String r6, java.lang.String r7) {
        /*
            r3 = this;
            com.ironsource.sdk.data.f r0 = new com.ironsource.sdk.data.f
            r0.<init>(r4)
            java.lang.String r1 = com.ironsource.sdk.controller.C7219f0.f17844f0
            java.lang.String r1 = r0.m23540d(r1)
            java.lang.String r2 = com.ironsource.sdk.controller.C7219f0.f17845g0
            java.lang.String r0 = r0.m23540d(r2)
            if (r5 == 0) goto L1a
            boolean r5 = android.text.TextUtils.isEmpty(r1)
            if (r5 != 0) goto L22
            goto L23
        L1a:
            boolean r5 = android.text.TextUtils.isEmpty(r0)
            if (r5 != 0) goto L22
            r1 = r0
            goto L23
        L22:
            r1 = 0
        L23:
            boolean r5 = android.text.TextUtils.isEmpty(r1)
            if (r5 != 0) goto L5c
            boolean r5 = android.text.TextUtils.isEmpty(r6)
            if (r5 != 0) goto L40
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L3f
            r5.<init>(r4)     // Catch: org.json.JSONException -> L3f
            java.lang.String r0 = "errMsg"
            org.json.JSONObject r5 = r5.put(r0, r6)     // Catch: org.json.JSONException -> L3f
            java.lang.String r4 = r5.toString()     // Catch: org.json.JSONException -> L3f
            goto L40
        L3f:
        L40:
            boolean r5 = android.text.TextUtils.isEmpty(r7)
            if (r5 != 0) goto L55
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L55
            r5.<init>(r4)     // Catch: org.json.JSONException -> L55
            java.lang.String r6 = "errCode"
            org.json.JSONObject r5 = r5.put(r6, r7)     // Catch: org.json.JSONException -> L55
            java.lang.String r4 = r5.toString()     // Catch: org.json.JSONException -> L55
        L55:
            java.lang.String r4 = r3.m23180c(r1, r4)
            r3.m23214j(r4)
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.C7219f0.m23165a(java.lang.String, boolean, java.lang.String, java.lang.String):void");
    }

    /* renamed from: b */
    private String m23173b(String str) {
        String str2 = this.f17848C + File.separator;
        return str.contains(str2) ? str.substring(str2.length()) : str;
    }

    /* renamed from: b */
    private String m23174b(String str, String str2, String str3) {
        return new InterfaceC7236u.a(str, null, str2, str3).mo23442a();
    }

    /* renamed from: b */
    private Map<String, String> m23175b(C7246d.e eVar) {
        if (eVar == C7246d.e.OfferWall) {
            return this.f17875g;
        }
        return null;
    }

    /* renamed from: c */
    private AbstractC7281a m23178c(Context context) {
        return new j(SDKUtils.getControllerConfigAsJSONObject(), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public String m23180c(String str, String str2) {
        return new InterfaceC7236u.a(str, str2).mo23442a();
    }

    /* renamed from: c */
    private void m23183c(JSONObject jSONObject) throws JSONException {
        jSONObject.put(SDKUtils.encodeString("gpi"), C6903l.m20614d(getContext()));
    }

    /* renamed from: d */
    private String m23188d(JSONObject jSONObject) {
        C7291a m23815b = C7291a.m23815b(getContext());
        StringBuilder sb = new StringBuilder();
        String sDKVersion = SDKUtils.getSDKVersion();
        if (!TextUtils.isEmpty(sDKVersion)) {
            sb.append("SDKVersion=");
            sb.append(sDKVersion);
            sb.append(C7198a.i.f17665c);
        }
        String m23822e = m23815b.m23822e();
        if (!TextUtils.isEmpty(m23822e)) {
            sb.append("deviceOs=");
            sb.append(m23822e);
        }
        Uri parse = Uri.parse(SDKUtils.getControllerUrl());
        if (parse != null) {
            String str = parse.getScheme() + ":";
            String host = parse.getHost();
            int port = parse.getPort();
            if (port != -1) {
                host = host + ":" + port;
            }
            sb.append("&protocol=");
            sb.append(str);
            sb.append("&domain=");
            sb.append(host);
            if (jSONObject.keys().hasNext()) {
                try {
                    String jSONObject2 = new JSONObject(jSONObject, new String[]{C7198a.i.f17660Y, "applicationKey"}).toString();
                    if (!TextUtils.isEmpty(jSONObject2)) {
                        sb.append(C7198a.i.f17665c);
                        sb.append(C7198a.i.f17648M);
                        sb.append(C7198a.i.f17663b);
                        sb.append(jSONObject2);
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            sb.append("&debug=");
            sb.append(getDebugMode());
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m23189d(String str) {
        evaluateJavascript(str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public Object[] m23190d(Context context) {
        boolean z2;
        C7291a m23815b = C7291a.m23815b(context);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appOrientation", "none");
            jSONObject.put(C7198a.i.f17703z, SDKUtils.translateDeviceOrientation(C7300a.m23926m(context)));
            String m23821d = m23815b.m23821d();
            if (m23821d != null) {
                jSONObject.put(SDKUtils.encodeString("deviceOEM"), SDKUtils.encodeString(m23821d));
            }
            String m23820c = m23815b.m23820c();
            if (m23820c != null) {
                jSONObject.put(SDKUtils.encodeString("deviceModel"), SDKUtils.encodeString(m23820c));
                z2 = false;
            } else {
                z2 = true;
            }
            try {
                SDKUtils.loadGoogleAdvertiserInfo(context);
                String advertiserId = SDKUtils.getAdvertiserId();
                if (!TextUtils.isEmpty(advertiserId)) {
                    Logger.m23808i(this.f17870b, "add AID");
                    jSONObject.put(C6905n.f14852n0, SDKUtils.encodeString(advertiserId));
                }
                String limitAdTracking = SDKUtils.getLimitAdTracking();
                if (!TextUtils.isEmpty(limitAdTracking)) {
                    Logger.m23808i(this.f17870b, "add LAT");
                    jSONObject.put("isLimitAdTrackingEnabled", Boolean.parseBoolean(limitAdTracking));
                }
                String m23822e = m23815b.m23822e();
                if (m23822e != null) {
                    jSONObject.put(SDKUtils.encodeString("deviceOs"), SDKUtils.encodeString(m23822e));
                } else {
                    z2 = true;
                }
                String m23823f = m23815b.m23823f();
                if (m23823f != null) {
                    jSONObject.put(SDKUtils.encodeString("deviceOSVersion"), m23823f.replaceAll("[^0-9/.]", ""));
                } else {
                    z2 = true;
                }
                String m23823f2 = m23815b.m23823f();
                if (m23823f2 != null) {
                    jSONObject.put(SDKUtils.encodeString("deviceOSVersionFull"), SDKUtils.encodeString(m23823f2));
                }
                String valueOf = String.valueOf(m23815b.m23818a());
                if (valueOf != null) {
                    jSONObject.put(SDKUtils.encodeString("deviceApiLevel"), valueOf);
                } else {
                    z2 = true;
                }
                jSONObject.put(C6894a.f14641V, String.valueOf(C8729a.m29241a()));
                String sDKVersion = SDKUtils.getSDKVersion();
                if (sDKVersion != null) {
                    jSONObject.put(SDKUtils.encodeString("SDKVersion"), SDKUtils.encodeString(sDKVersion));
                }
                if (m23815b.m23819b() != null && m23815b.m23819b().length() > 0) {
                    jSONObject.put(SDKUtils.encodeString("mobileCarrier"), SDKUtils.encodeString(m23815b.m23819b()));
                }
                String m22853b = C7168c.m22853b(context);
                if (m22853b.equals("none")) {
                    z2 = true;
                } else {
                    jSONObject.put(SDKUtils.encodeString("connectionType"), SDKUtils.encodeString(m22853b));
                }
                if (Build.VERSION.SDK_INT >= 23) {
                    jSONObject.put(SDKUtils.encodeString("hasVPN"), C7168c.m22856d(context));
                }
                jSONObject.put("uxt", IronSourceStorageUtils.isUxt());
                String language = context.getResources().getConfiguration().locale.getLanguage();
                if (!TextUtils.isEmpty(language)) {
                    jSONObject.put(SDKUtils.encodeString("deviceLanguage"), SDKUtils.encodeString(language.toUpperCase()));
                }
                if (SDKUtils.isExternalStorageAvailable()) {
                    jSONObject.put(SDKUtils.encodeString("diskFreeSize"), SDKUtils.encodeString(String.valueOf(C7300a.m23908d(this.f17848C))));
                } else {
                    z2 = true;
                }
                String valueOf2 = String.valueOf(C7300a.m23930o());
                if (TextUtils.isEmpty(valueOf2)) {
                    z2 = true;
                } else {
                    jSONObject.put(SDKUtils.encodeString(C7198a.i.f17641F) + C7198a.i.f17667d + SDKUtils.encodeString("width") + C7198a.i.f17669e, SDKUtils.encodeString(valueOf2));
                }
                jSONObject.put(SDKUtils.encodeString(C7198a.i.f17641F) + C7198a.i.f17667d + SDKUtils.encodeString("height") + C7198a.i.f17669e, SDKUtils.encodeString(String.valueOf(C7300a.m23916h())));
                String m20540g = C6889c.m20540g(getContext());
                if (!TextUtils.isEmpty(m20540g)) {
                    jSONObject.put(SDKUtils.encodeString("bundleId"), SDKUtils.encodeString(m20540g));
                }
                String valueOf3 = String.valueOf(C7300a.m23914g());
                if (!TextUtils.isEmpty(valueOf3)) {
                    jSONObject.put(SDKUtils.encodeString("deviceScreenScale"), SDKUtils.encodeString(valueOf3));
                }
                String valueOf4 = String.valueOf(C7300a.m23939s());
                if (!TextUtils.isEmpty(valueOf4)) {
                    jSONObject.put(SDKUtils.encodeString("unLocked"), SDKUtils.encodeString(valueOf4));
                }
                jSONObject.put(SDKUtils.encodeString("deviceVolume"), C7291a.m23815b(context).m23817a(context));
                jSONObject.put(SDKUtils.encodeString("batteryLevel"), C7300a.m23917h(context));
                jSONObject.put(SDKUtils.encodeString("mcc"), C7167b.m22842b(context));
                jSONObject.put(SDKUtils.encodeString("mnc"), C7167b.m22843c(context));
                jSONObject.put(SDKUtils.encodeString("phoneType"), C7167b.m22845e(context));
                jSONObject.put(SDKUtils.encodeString("simOperator"), SDKUtils.encodeString(C7167b.m22846f(context)));
                jSONObject.put(SDKUtils.encodeString("lastUpdateTime"), C6889c.m20539f(context));
                jSONObject.put(SDKUtils.encodeString("firstInstallTime"), C6889c.m20536d(context));
                jSONObject.put(SDKUtils.encodeString("appVersion"), SDKUtils.encodeString(C6889c.m20532b(context)));
                String m20538e = C6889c.m20538e(context);
                if (!TextUtils.isEmpty(m20538e)) {
                    jSONObject.put(SDKUtils.encodeString("installerPackageName"), SDKUtils.encodeString(m20538e));
                }
                m23183c(jSONObject);
                jSONObject.put(SDKUtils.encodeString(C7198a.i.f17690o0), C7300a.m23877A(context));
            } catch (JSONException e2) {
                e = e2;
                e.printStackTrace();
                return new Object[]{jSONObject.toString(), Boolean.valueOf(z2)};
            }
        } catch (JSONException e3) {
            e = e3;
            z2 = false;
        }
        return new Object[]{jSONObject.toString(), Boolean.valueOf(z2)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public Object[] m23191d(String str, String str2) {
        boolean z2;
        JSONObject jSONObject = new JSONObject();
        Map<String, String> map = null;
        if (TextUtils.isEmpty(str)) {
            z2 = true;
        } else {
            C7246d.e m23207h = m23207h(str);
            if (m23207h == C7246d.e.OfferWall) {
                map = this.f17875g;
            } else {
                C7245c m23419a = this.f17854I.m23419a(m23207h, str2);
                if (m23419a != null) {
                    map = m23419a.m23518g();
                    map.put("demandSourceName", m23419a.m23517f());
                    map.put("demandSourceId", m23419a.m23519h());
                }
            }
            try {
                jSONObject.put(C7198a.h.f17607m, str);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            try {
                Map<String, String> initSDKParams = SDKUtils.getInitSDKParams();
                if (initSDKParams != null) {
                    jSONObject = SDKUtils.mergeJSONObjects(jSONObject, new JSONObject(initSDKParams));
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            z2 = false;
        }
        if (!TextUtils.isEmpty(this.f17874f)) {
            try {
                jSONObject.put(SDKUtils.encodeString("applicationUserId"), SDKUtils.encodeString(this.f17874f));
            } catch (JSONException e4) {
                e4.printStackTrace();
            }
        }
        if (TextUtils.isEmpty(this.f17873e)) {
            z2 = true;
        } else {
            try {
                jSONObject.put(SDKUtils.encodeString("applicationKey"), SDKUtils.encodeString(this.f17873e));
            } catch (JSONException e5) {
                e5.printStackTrace();
            }
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey().equalsIgnoreCase("sdkWebViewCache")) {
                    setWebviewCache(entry.getValue());
                }
                try {
                    jSONObject.put(SDKUtils.encodeString(entry.getKey()), SDKUtils.encodeString(entry.getValue()));
                } catch (JSONException e6) {
                    e6.printStackTrace();
                }
            }
        }
        return new Object[]{jSONObject.toString(), Boolean.valueOf(z2)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public String m23193e(String str) {
        return new C7248f(str).m23540d(f17845g0);
    }

    /* renamed from: e */
    private void m23194e(Context context) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f17889u = new FrameLayout(context);
        this.f17887s = new FrameLayout(context);
        this.f17887s.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f17887s.setVisibility(8);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(this);
        this.f17889u.addView(this.f17887s, layoutParams);
        this.f17889u.addView(frameLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public String m23198f(String str) {
        return new C7248f(str).m23540d(f17844f0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m23199f(Context context) {
        try {
            AbstractC7281a abstractC7281a = this.f17863R;
            if (abstractC7281a == null) {
                return;
            }
            abstractC7281a.m23745b(context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m23201f(String str, String str2) {
        String m23540d = new C7248f(str2).m23540d("errMsg");
        if (TextUtils.isEmpty(m23540d)) {
            return;
        }
        m23277c(new f(str, m23540d));
    }

    /* renamed from: g */
    private String m23202g(String str) {
        return new InterfaceC7236u.a(str).mo23442a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m23203g() {
        InterfaceC8911g interfaceC8911g = this.f17868W;
        if (interfaceC8911g != null) {
            interfaceC8911g.onCloseRequested();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m23204g(Context context) {
        try {
            AbstractC7281a abstractC7281a = this.f17863R;
            if (abstractC7281a == null) {
                return;
            }
            abstractC7281a.m23746c(context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private WebView getWebview() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public C7246d.e m23207h(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C7246d.e eVar = C7246d.e.Interstitial;
        if (str.equalsIgnoreCase(eVar.toString())) {
            return eVar;
        }
        C7246d.e eVar2 = C7246d.e.RewardedVideo;
        if (str.equalsIgnoreCase(eVar2.toString())) {
            return eVar2;
        }
        C7246d.e eVar3 = C7246d.e.OfferWall;
        if (str.equalsIgnoreCase(eVar3.toString())) {
            return eVar3;
        }
        C7246d.e eVar4 = C7246d.e.Banner;
        if (str.equalsIgnoreCase(eVar4.toString())) {
            return eVar4;
        }
        return null;
    }

    /* renamed from: h */
    private void m23209h() {
        C7209a0 c7209a0 = new C7209a0(C7209a0.m23098a());
        addJavascriptInterface(m23234a(c7209a0), "Android");
        addJavascriptInterface(m23268b(c7209a0), C7198a.f17387f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m23214j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = (getDebugMode() != C7246d.d.MODE_0.m23523a() && (getDebugMode() < C7246d.d.MODE_1.m23523a() || getDebugMode() > C7246d.d.MODE_3.m23523a())) ? "empty" : "console.log(\"JS exeption: \" + JSON.stringify(e));";
        StringBuilder sb = new StringBuilder();
        sb.append("try{");
        sb.append(str);
        sb.append("}catch(e){");
        sb.append(str2);
        sb.append("}");
        String str3 = "javascript:" + sb.toString();
        Logger.m23808i(this.f17870b, str3);
        m23277c(new b(sb, str3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m23217l(String str) {
        try {
            Logger.m23808i(this.f17870b, "load(): " + str);
            loadUrl(str);
        } catch (Throwable th) {
            Logger.m23806e(this.f17870b, "WebViewController::load: " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public boolean m23220n(String str) {
        boolean z2 = false;
        if (TextUtils.isEmpty(str)) {
            Logger.m23804d(this.f17870b, "Trying to trigger a listener - no product was found");
            return false;
        }
        if (!str.equalsIgnoreCase(C7246d.e.Interstitial.toString()) ? !str.equalsIgnoreCase(C7246d.e.RewardedVideo.toString()) ? !str.equalsIgnoreCase(C7246d.e.Banner.toString()) ? (str.equalsIgnoreCase(C7246d.e.OfferWall.toString()) || str.equalsIgnoreCase(C7246d.e.OfferWallCredits.toString())) && this.f17894z != null : this.f17846A != null : this.f17892x != null : this.f17893y != null) {
            z2 = true;
        }
        if (!z2) {
            Logger.m23804d(this.f17870b, "Trying to trigger a listener - no listener was found for product " + str);
        }
        return z2;
    }

    /* renamed from: r */
    private void m23224r() {
        WebView.setWebContentsDebuggingEnabled(true);
    }

    private void setMediaPlaybackJellyBean(WebSettings webSettings) {
        webSettings.setMediaPlaybackRequiresUserGesture(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWebDebuggingEnabled(JSONObject jSONObject) {
        if (jSONObject.optBoolean("inspectWebview")) {
            m23224r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWebviewBackground(String str) {
        WebView webView;
        C7248f c7248f = new C7248f(str);
        String m23540d = c7248f.m23540d("color");
        String m23540d2 = c7248f.m23540d("adViewId");
        int parseColor = !C7198a.h.f17577T.equalsIgnoreCase(m23540d) ? Color.parseColor(m23540d) : 0;
        if (m23540d2 != null) {
            webView = C7189e.m22964a().mo22933a(m23540d2).getPresentingView();
            if (webView == null) {
                return;
            }
        } else {
            webView = this;
        }
        webView.setBackgroundColor(parseColor);
    }

    private void setWebviewCache(String str) {
        WebSettings settings;
        int i2;
        if (str.equalsIgnoreCase("0")) {
            settings = getSettings();
            i2 = 2;
        } else {
            settings = getSettings();
            i2 = -1;
        }
        settings.setCacheMode(i2);
    }

    /* renamed from: a */
    C7228m m23234a(C7209a0 c7209a0) {
        return new C7228m(new C7222h(new v()), c7209a0);
    }

    /* renamed from: a */
    public void m23235a(int i2) {
        m23270b(i2);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23236a(Activity activity) {
        this.f17867V.m23123a(activity);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23237a(Context context) {
        m23252a(new h(context));
    }

    /* renamed from: a */
    public void m23238a(C7213c0 c7213c0) {
        this.f17857L = c7213c0;
    }

    /* renamed from: a */
    public void m23239a(C7212c c7212c) {
        this.f17859N = c7212c;
        c7212c.m23111a(getControllerDelegate());
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23240a(InterfaceC7227l.c cVar, InterfaceC7233r.a aVar) {
        m23214j(m23155a(cVar.m23403e(), cVar.m23406h(), C7198a.g.f17510Z, C7198a.g.f17510Z));
    }

    /* renamed from: a */
    public void m23241a(C7231p c7231p) {
        this.f17858M = c7231p;
    }

    /* renamed from: a */
    public void m23242a(C7232q c7232q) {
        this.f17860O = c7232q;
    }

    /* renamed from: a */
    public void m23243a(C7239x c7239x) {
        this.f17855J = c7239x;
    }

    /* renamed from: a */
    public void m23244a(C7240y c7240y) {
        this.f17856K = c7240y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0069, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) == false) goto L23;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m23245a(com.ironsource.sdk.data.C7244b r11) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.C7219f0.m23245a(com.ironsource.sdk.data.b):void");
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23246a(C7245c c7245c) {
        Map<String, String> m23511b = c7245c.m23511b();
        if (m23511b != null) {
            m23214j(m23155a(C7198a.g.f17509Y, SDKUtils.flatMapToJsonAsString(m23511b), C7198a.g.f17506V, C7198a.g.f17507W));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23247a(C7245c c7245c, Map<String, String> map, InterfaceC8913b interfaceC8913b) {
        Map<String, String> mergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, c7245c.m23511b()});
        if (map != null) {
            m23214j(m23155a(C7198a.g.f17504T, SDKUtils.flatMapToJsonAsString(mergeHashMaps), C7198a.g.f17505U, C7198a.g.f17508X));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23248a(C7245c c7245c, Map<String, String> map, InterfaceC8914c interfaceC8914c) {
        m23214j(m23154a(C7246d.e.Interstitial, new JSONObject(SDKUtils.mergeHashMaps(new Map[]{map, c7245c.m23511b()}))));
    }

    /* renamed from: a */
    void m23249a(C7246d.e eVar, String str) {
        m23273b(new i(eVar, str));
    }

    @Override // com.ironsource.sdk.precache.InterfaceC7277g
    /* renamed from: a */
    public void mo23250a(C7255d c7255d) {
        if (c7255d.getName().contains(C7198a.f17388g)) {
            this.f17849D.m23356a(new c());
        } else {
            m23253a(c7255d.getName(), c7255d.getParent());
        }
    }

    @Override // com.ironsource.sdk.precache.InterfaceC7277g
    /* renamed from: a */
    public void mo23251a(C7255d c7255d, C7247e c7247e) {
        if (c7255d.getName().contains(C7198a.f17388g)) {
            this.f17849D.m23357a(new d(), new e(c7247e));
        } else {
            m23257a(c7255d.getName(), c7255d.getParent(), c7247e.m23525b());
        }
    }

    /* renamed from: a */
    void m23252a(Runnable runnable) {
        C6911b c6911b = this.f17869a;
        if (c6911b != null) {
            c6911b.m20637a(runnable);
        }
    }

    /* renamed from: a */
    public void m23253a(String str, String str2) {
        try {
            m23214j(m23180c(C7198a.g.f17532o, m23156a(C7198a.h.f17585b, str, "path", m23173b(str2), null, null, null, null, null, false)));
        } catch (Exception e2) {
            m23257a(str, str2, e2.getMessage());
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23254a(String str, String str2, C7245c c7245c, InterfaceC8913b interfaceC8913b) {
        this.f17873e = str;
        this.f17874f = str2;
        this.f17846A = interfaceC8913b;
        m23164a(str, C7246d.e.Banner, c7245c, new r());
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23255a(String str, String str2, C7245c c7245c, InterfaceC8914c interfaceC8914c) {
        this.f17873e = str;
        this.f17874f = str2;
        this.f17893y = interfaceC8914c;
        this.f17851F.m23497g(str);
        this.f17851F.m23498h(this.f17874f);
        m23164a(this.f17873e, C7246d.e.Interstitial, c7245c, new o());
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23256a(String str, String str2, C7245c c7245c, InterfaceC8915d interfaceC8915d) {
        this.f17873e = str;
        this.f17874f = str2;
        this.f17892x = interfaceC8915d;
        this.f17851F.m23501i(str);
        this.f17851F.m23503j(str2);
        m23164a(str, C7246d.e.RewardedVideo, c7245c, new n());
    }

    /* renamed from: a */
    public void m23257a(String str, String str2, String str3) {
        try {
            m23214j(m23180c(C7198a.g.f17533p, m23156a(C7198a.h.f17585b, str, "path", m23173b(str2), "errMsg", str3, null, null, null, false)));
        } catch (Exception unused) {
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23258a(String str, String str2, Map<String, String> map, InterfaceC8909e interfaceC8909e) {
        this.f17873e = str;
        this.f17874f = str2;
        this.f17875g = map;
        this.f17894z = interfaceC8909e;
        this.f17851F.m23482b(map);
        this.f17851F.m23483b(true);
        if (TextUtils.isEmpty(str2)) {
            m23163a("UserId missing", C7246d.e.OfferWall, (C7245c) null);
        } else {
            m23164a(this.f17873e, C7246d.e.OfferWall, (C7245c) null, new p());
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23259a(String str, String str2, InterfaceC8909e interfaceC8909e) {
        this.f17873e = str;
        this.f17874f = str2;
        this.f17894z = interfaceC8909e;
        if (TextUtils.isEmpty(str2)) {
            m23163a("UserId missing", C7246d.e.OfferWallCredits, (C7245c) null);
        } else {
            m23164a(this.f17873e, C7246d.e.OfferWallCredits, (C7245c) null, new q());
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23260a(String str, InterfaceC8914c interfaceC8914c) {
        HashMap hashMap = new HashMap();
        hashMap.put("demandSourceName", str);
        String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
        this.f17851F.m23490d(str, true);
        m23214j(m23155a(C7198a.g.f17495K, flatMapToJsonAsString, C7198a.g.f17496L, C7198a.g.f17497M));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23261a(Map<String, String> map, InterfaceC8909e interfaceC8909e) {
        this.f17875g = map;
        m23214j(m23174b(C7198a.g.f17487C, C7198a.g.f17489E, C7198a.g.f17490F));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23262a(JSONObject jSONObject) {
        m23214j(m23180c(C7198a.g.f17527j0, jSONObject != null ? jSONObject.toString() : null));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23263a(JSONObject jSONObject, InterfaceC8913b interfaceC8913b) {
        m23214j(m23155a(C7198a.g.f17504T, jSONObject.toString(), C7198a.g.f17505U, C7198a.g.f17508X));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23264a(JSONObject jSONObject, InterfaceC8914c interfaceC8914c) {
        m23214j(m23154a(C7246d.e.Interstitial, jSONObject));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23265a(JSONObject jSONObject, InterfaceC8915d interfaceC8915d) {
        m23214j(m23154a(C7246d.e.RewardedVideo, jSONObject));
    }

    /* renamed from: a */
    public void m23266a(boolean z2, String str) {
        m23214j(m23180c(C7198a.g.f17511a0, m23156a(C7198a.h.f17567K, str, null, null, null, null, null, null, C7198a.h.f17611o, z2)));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public boolean mo23267a(String str) {
        C7245c m23419a = this.f17854I.m23419a(C7246d.e.Interstitial, str);
        return m23419a != null && m23419a.m23515d();
    }

    /* renamed from: b */
    C7241z m23268b(C7209a0 c7209a0) {
        return new C7241z(c7209a0);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: b */
    public void mo23269b() {
        m23214j(m23202g(C7198a.g.f17536s));
    }

    /* renamed from: b */
    public void m23270b(int i2) {
        if (!this.f17849D.m23361m()) {
            Logger.m23808i(this.f17870b, "load(): Mobile Controller HTML Does not exist");
            return;
        }
        JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
        String m23188d = m23188d(controllerConfigAsJSONObject);
        Map<String, String> initSDKParams = SDKUtils.getInitSDKParams();
        if (initSDKParams != null && initSDKParams.containsKey("sessionid")) {
            m23188d = String.format("%s&sessionid=%s", m23188d, initSDKParams.get("sessionid"));
        }
        this.f17869a.m20641c(new l(controllerConfigAsJSONObject, this.f17849D.m23359g().toURI().toString() + "?" + m23188d));
        this.f17881m = new m(50000L, 1000L, i2).start();
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: b */
    public void mo23271b(Context context) {
        m23252a(new g(context));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: b */
    public void mo23272b(C7245c c7245c, Map<String, String> map, InterfaceC8914c interfaceC8914c) {
        m23162a(c7245c, map);
    }

    /* renamed from: b */
    void m23273b(Runnable runnable) {
        C6911b c6911b = this.f17869a;
        if (c6911b != null) {
            c6911b.m20639b(runnable);
        }
    }

    /* renamed from: b */
    public void m23274b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = C7198a.c.f17426B;
        }
        String str3 = str2;
        if (TextUtils.isEmpty(str)) {
            str = C7198a.c.f17425A;
        }
        m23214j(m23180c(C7198a.g.f17519f0, m23156a("errMsg", str, "url", str3, null, null, null, null, null, false)));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: b */
    public void mo23275b(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f17864S = jSONObject;
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: c */
    public void mo23276c() {
        m23245a(this.f17851F);
    }

    /* renamed from: c */
    void m23277c(Runnable runnable) {
        C6911b c6911b = this.f17869a;
        if (c6911b != null) {
            c6911b.m20641c(runnable);
        }
    }

    /* renamed from: c */
    public void m23278c(String str) {
        if (str.equals(C7198a.h.f17599i)) {
            m23203g();
        }
        m23214j(m23180c(C7198a.g.f17542y, m23156a(C7198a.h.f17597h, str, null, null, null, null, null, null, null, false)));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: d */
    public void mo23279d() {
        m23214j(m23202g(C7198a.g.f17537t));
    }

    @Override // android.webkit.WebView, com.ironsource.sdk.controller.InterfaceC7233r
    public void destroy() {
        super.destroy();
        C7275e c7275e = this.f17876h;
        if (c7275e != null) {
            c7275e.m23727d();
        }
        AbstractC7281a abstractC7281a = this.f17863R;
        if (abstractC7281a != null) {
            abstractC7281a.m23744b();
        }
        CountDownTimer countDownTimer = this.f17881m;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: e */
    public void mo23280e() {
        this.f17849D.m23355a(new C7172a());
        if (this.f17849D.m23360k()) {
            m23235a(1);
        }
    }

    /* renamed from: e */
    public void m23281e(String str, String str2) {
        m23214j(m23180c(C7198a.g.f17512b0, m23156a(C7198a.h.f17613p, str2, C7198a.h.f17607m, str, null, null, null, null, null, false)));
    }

    /* renamed from: e */
    public void m23282e(JSONObject jSONObject) {
        Logger.m23808i(this.f17870b, "device connection info changed: " + jSONObject.toString());
        m23214j(m23180c(C7198a.g.f17541x, m23156a(C7198a.i.f17674g0, jSONObject.toString(), null, null, null, null, null, null, null, false)));
    }

    public InterfaceC7223h0 getControllerDelegate() {
        if (this.f17861P == null) {
            this.f17861P = new k();
        }
        return this.f17861P;
    }

    public Context getCurrentActivityContext() {
        return this.f17867V.m23122a();
    }

    public int getDebugMode() {
        return f17840b0;
    }

    public FrameLayout getLayout() {
        return this.f17889u;
    }

    public String getOrientationState() {
        return this.f17891w;
    }

    public C7244b getSavedState() {
        return this.f17851F;
    }

    public y getState() {
        return this.f17890v;
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    public C7246d.c getType() {
        return C7246d.c.Web;
    }

    /* renamed from: i */
    public void m23283i() {
        if (this.f17878j == null) {
            return;
        }
        m23203g();
        C7246d.e m23301b = this.f17878j.m23301b();
        String m23300a = this.f17878j.m23300a();
        if (m23220n(m23301b.toString())) {
            m23249a(m23301b, m23300a);
        }
    }

    /* renamed from: i */
    public boolean m23284i(String str) {
        List<String> m23834d = C7292b.m23826e().m23834d();
        if (m23834d == null) {
            return false;
        }
        try {
            if (m23834d.isEmpty()) {
                return false;
            }
            Iterator<String> it = m23834d.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    C6906o.m20622a(getCurrentActivityContext(), str);
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: j */
    public void m23285j() {
        this.f17885q.onHideCustomView();
    }

    /* renamed from: k */
    public void m23286k(String str) {
        m23214j(m23180c(C7198a.g.f17539v, m23156a(C7198a.h.f17597h, str, null, null, null, null, null, null, null, false)));
    }

    /* renamed from: k */
    public boolean m23287k() {
        return this.f17886r != null;
    }

    /* renamed from: l */
    public void m23288l() {
        m23214j(m23202g(C7198a.g.f17517e0));
    }

    /* renamed from: m */
    public void m23289m() {
        m23214j(m23202g(C7198a.g.f17491G));
    }

    /* renamed from: m */
    public void m23290m(String str) {
        Logger.m23808i(this.f17870b, "device status changed, connection type " + str);
        C7175d.m22881a(str);
        m23214j(m23180c(C7198a.g.f17540w, m23156a("connectionType", str, null, null, null, null, null, null, null, false)));
    }

    /* renamed from: n */
    public void m23291n() {
        try {
            onPause();
        } catch (Throwable th) {
            Logger.m23808i(this.f17870b, "WebViewController: onPause() - " + th);
        }
    }

    /* renamed from: o */
    public void m23292o() {
        this.f17850E = null;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
        Logger.m23808i(this.f17870b, str + " " + str4);
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        InterfaceC8911g interfaceC8911g;
        if (i2 == 4 && (interfaceC8911g = this.f17868W) != null && interfaceC8911g.onBackButtonPressed()) {
            return true;
        }
        return super.onKeyDown(i2, keyEvent);
    }

    /* renamed from: p */
    public void m23293p() {
        this.f17868W = null;
    }

    /* renamed from: q */
    public void m23294q() {
        try {
            onResume();
        } catch (Throwable th) {
            Logger.m23808i(this.f17870b, "WebViewController: onResume() - " + th);
        }
    }

    @Override // android.webkit.WebView
    public WebBackForwardList saveState(Bundle bundle) {
        return super.saveState(bundle);
    }

    public void setDebugMode(int i2) {
        f17840b0 = i2;
    }

    public void setOnWebViewControllerChangeListener(InterfaceC8911g interfaceC8911g) {
        this.f17868W = interfaceC8911g;
    }

    public void setOrientationState(String str) {
        this.f17891w = str;
    }

    public void setState(y yVar) {
        this.f17890v = yVar;
    }

    public void setVideoEventsListener(InterfaceC7215d0 interfaceC7215d0) {
        this.f17850E = interfaceC7215d0;
    }
}
