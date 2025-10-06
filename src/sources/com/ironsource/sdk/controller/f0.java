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
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.a;
import com.ironsource.sdk.controller.l;
import com.ironsource.sdk.controller.r;
import com.ironsource.sdk.controller.u;
import com.ironsource.sdk.data.d;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C;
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

/* loaded from: classes3.dex */
public class f0 extends WebView implements com.ironsource.sdk.controller.r, com.ironsource.sdk.precache.g, DownloadListener {
    private static final String a0 = "about:blank";
    public static int b0 = 0;
    public static String c0 = "is_store";
    public static String d0 = "external_url";
    public static String e0 = "secondary_web_view";
    private static String f0 = "success";
    private static String g0 = "fail";
    private r.b A;
    private Boolean B;
    private String C;
    private com.ironsource.sdk.controller.j D;
    private d0 E;
    private com.ironsource.sdk.data.b F;
    private Object G;
    private boolean H;
    private com.ironsource.sdk.controller.o I;
    private com.ironsource.sdk.controller.x J;
    private com.ironsource.sdk.controller.y K;
    private c0 L;
    private com.ironsource.sdk.controller.p M;
    private com.ironsource.sdk.controller.c N;
    private com.ironsource.sdk.controller.q O;
    private h0 P;
    private com.ironsource.sdk.controller.i Q;
    private com.ironsource.sdk.service.Connectivity.a R;
    private JSONObject S;
    private r.a T;
    private r.b U;
    com.ironsource.sdk.controller.e V;
    private q.g W;

    /* renamed from: a, reason: collision with root package name */
    private final com.ironsource.environment.thread.b f11300a;

    /* renamed from: b, reason: collision with root package name */
    private String f11301b;

    /* renamed from: c, reason: collision with root package name */
    private String f11302c;

    /* renamed from: d, reason: collision with root package name */
    private final String f11303d;

    /* renamed from: e, reason: collision with root package name */
    private String f11304e;

    /* renamed from: f, reason: collision with root package name */
    private String f11305f;

    /* renamed from: g, reason: collision with root package name */
    private Map<String, String> f11306g;

    /* renamed from: h, reason: collision with root package name */
    private final com.ironsource.sdk.precache.e f11307h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f11308i;

    /* renamed from: j, reason: collision with root package name */
    private t f11309j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f11310k;

    /* renamed from: l, reason: collision with root package name */
    private CountDownTimer f11311l;

    /* renamed from: m, reason: collision with root package name */
    public CountDownTimer f11312m;

    /* renamed from: n, reason: collision with root package name */
    private int f11313n;

    /* renamed from: o, reason: collision with root package name */
    private int f11314o;

    /* renamed from: p, reason: collision with root package name */
    private String f11315p;

    /* renamed from: q, reason: collision with root package name */
    private final s f11316q;

    /* renamed from: r, reason: collision with root package name */
    private View f11317r;

    /* renamed from: s, reason: collision with root package name */
    private FrameLayout f11318s;
    private WebChromeClient.CustomViewCallback t;
    private FrameLayout u;
    private y v;
    private String w;
    private r.d x;
    private r.c y;
    private q.e z;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ d.e f11319a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f11320b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f11321c;

        a(d.e eVar, com.ironsource.sdk.data.c cVar, String str) {
            this.f11319a = eVar;
            this.f11320b = cVar;
            this.f11321c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.e eVar = d.e.RewardedVideo;
            d.e eVar2 = this.f11319a;
            if (eVar != eVar2 && d.e.Interstitial != eVar2 && d.e.Banner != eVar2) {
                if (d.e.OfferWall == eVar2) {
                    f0.this.z.onOfferwallInitFail(this.f11321c);
                    return;
                } else {
                    if (d.e.OfferWallCredits == eVar2) {
                        f0.this.z.onGetOWCreditsFailed(this.f11321c);
                        return;
                    }
                    return;
                }
            }
            com.ironsource.sdk.data.c cVar = this.f11320b;
            if (cVar == null || TextUtils.isEmpty(cVar.h())) {
                return;
            }
            r.a a2 = f0.this.a(this.f11319a);
            Log.d(f0.this.f11301b, "onAdProductInitFailed (message:" + this.f11321c + ")(" + this.f11319a + ")");
            if (a2 != null) {
                a2.a(this.f11319a, this.f11320b.h(), this.f11321c);
            }
        }
    }

    private class a0 extends WebViewClient {
        private a0() {
        }

        /* synthetic */ a0(f0 f0Var, j jVar) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Logger.i("onPageFinished", str);
            if (str.contains("adUnit") || str.contains("index.html")) {
                f0.this.m();
            }
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            Logger.i("onPageStarted", str);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            Logger.i("onReceivedError", str2 + " " + str);
            if (str2.contains(com.ironsource.sdk.constants.a.f11058g) && f0.this.Q != null) {
                f0.this.Q.b("controller html - web-view receivedError on loading - " + str + " (errorCode: " + i2 + ")");
            }
            super.onReceivedError(webView, i2, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.e(f0.this.f11301b, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            String str = renderProcessGoneDetail.didCrash() ? "Render process was observed to crash" : "Render process was killed by the system";
            if (f0.this.Q != null) {
                f0.this.Q.c(str);
            }
            f0.this.i();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            boolean z;
            Logger.i("shouldInterceptRequest", str);
            try {
                z = new URL(str).getFile().contains("mraid.js");
            } catch (MalformedURLException unused) {
                z = false;
            }
            if (z) {
                String str2 = AdPayload.FILE_SCHEME + f0.this.C + File.separator + "mraid.js";
                try {
                    new FileInputStream(new File(str2));
                    return new WebResourceResponse("text/javascript", C.UTF8_NAME, getClass().getResourceAsStream(str2));
                } catch (FileNotFoundException unused2) {
                }
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logger.i("shouldOverrideUrlLoading", str);
            try {
                if (f0.this.i(str)) {
                    f0.this.l();
                    return true;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ StringBuilder f11324a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11325b;

        b(StringBuilder sb, String str) {
            this.f11324a = sb;
            this.f11325b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (f0.this.B == null) {
                    try {
                        f0.this.d(this.f11324a.toString());
                        f0.this.B = Boolean.TRUE;
                    } catch (Throwable th) {
                        Logger.e(f0.this.f11301b, "evaluateJavascript Exception: SDK version=" + Build.VERSION.SDK_INT + " " + th);
                        f0.this.loadUrl(this.f11325b);
                        f0.this.B = Boolean.FALSE;
                    }
                } else if (f0.this.B.booleanValue()) {
                    f0.this.d(this.f11324a.toString());
                } else {
                    f0.this.loadUrl(this.f11325b);
                }
            } catch (Throwable th2) {
                Logger.e(f0.this.f11301b, "injectJavascript: " + th2.toString());
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f0.this.a(1);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f0.this.a(1);
        }
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.e f11329a;

        e(com.ironsource.sdk.data.e eVar) {
            this.f11329a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            f0.this.Q.b("controller html - failed to download - " + this.f11329a.b());
        }
    }

    class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11331a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11332b;

        f(String str, String str2) {
            this.f11331a = str;
            this.f11332b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f0.this.getDebugMode() == d.EnumC0244d.MODE_3.a()) {
                Toast.makeText(f0.this.getCurrentActivityContext(), this.f11331a + " : " + this.f11332b, 1).show();
            }
        }
    }

    class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f11334a;

        g(Context context) {
            this.f11334a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            f0.this.f(this.f11334a);
        }
    }

    class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f11336a;

        h(Context context) {
            this.f11336a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            f0.this.g(this.f11336a);
        }
    }

    class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ d.e f11338a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11339b;

        i(d.e eVar, String str) {
            this.f11338a = eVar;
            this.f11339b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.e eVar = this.f11338a;
            if (eVar != d.e.RewardedVideo && eVar != d.e.Interstitial) {
                if (eVar == d.e.OfferWall) {
                    f0.this.z.onOWAdClosed();
                }
            } else {
                r.a a2 = f0.this.a(eVar);
                if (a2 != null) {
                    a2.b(this.f11338a, this.f11339b);
                }
            }
        }
    }

    class j extends com.ironsource.sdk.service.Connectivity.a {
        j(JSONObject jSONObject, Context context) {
            super(jSONObject, context);
        }

        @Override // com.ironsource.sdk.service.Connectivity.a, com.ironsource.sdk.service.Connectivity.c
        public void a() {
            if (f0.this.f11308i) {
                f0.this.m("none");
            }
        }

        @Override // com.ironsource.sdk.service.Connectivity.a, com.ironsource.sdk.service.Connectivity.c
        public void a(String str, JSONObject jSONObject) {
            if (f0.this.f11308i) {
                f0.this.m(str);
            }
        }

        @Override // com.ironsource.sdk.service.Connectivity.a, com.ironsource.sdk.service.Connectivity.c
        public void b(String str, JSONObject jSONObject) {
            if (jSONObject == null || !f0.this.f11308i) {
                return;
            }
            try {
                jSONObject.put("connectionType", str);
                f0.this.e(jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    class k implements h0 {
        k() {
        }

        @Override // com.ironsource.sdk.controller.h0
        public void a(String str, JSONObject jSONObject) {
            f0.this.j(f0.this.c(str, jSONObject.toString()));
        }
    }

    class l implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f11343a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11344b;

        l(JSONObject jSONObject, String str) {
            this.f11343a = jSONObject;
            this.f11344b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            f0.this.setWebDebuggingEnabled(this.f11343a);
            f0.this.l(f0.a0);
            f0.this.l(this.f11344b);
        }
    }

    class m extends CountDownTimer {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f11346a;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f0.this.Q.b(a.c.f11099j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(long j2, long j3, int i2) {
            super(j2, j3);
            this.f11346a = i2;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.i(f0.this.f11301b, "Loading Controller Timer Finish");
            int i2 = this.f11346a;
            if (i2 == 3) {
                f0.this.b(new a());
            } else {
                f0.this.a(i2 + 1);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j2) {
            Logger.i(f0.this.f11301b, "Loading Controller Timer Tick " + j2);
        }
    }

    class n implements w {
        n() {
        }

        @Override // com.ironsource.sdk.controller.f0.w
        public void a(String str, d.e eVar, com.ironsource.sdk.data.c cVar) {
            f0.this.a(str, eVar, cVar);
        }
    }

    class o implements w {
        o() {
        }

        @Override // com.ironsource.sdk.controller.f0.w
        public void a(String str, d.e eVar, com.ironsource.sdk.data.c cVar) {
            f0.this.a(str, eVar, cVar);
        }
    }

    class p implements w {
        p() {
        }

        @Override // com.ironsource.sdk.controller.f0.w
        public void a(String str, d.e eVar, com.ironsource.sdk.data.c cVar) {
            f0.this.a(str, eVar, cVar);
        }
    }

    class q implements w {
        q() {
        }

        @Override // com.ironsource.sdk.controller.f0.w
        public void a(String str, d.e eVar, com.ironsource.sdk.data.c cVar) {
            f0.this.a(str, eVar, cVar);
        }
    }

    class r implements w {
        r() {
        }

        @Override // com.ironsource.sdk.controller.f0.w
        public void a(String str, d.e eVar, com.ironsource.sdk.data.c cVar) {
            f0.this.a(str, eVar, cVar);
        }
    }

    private class s extends WebChromeClient {
        private s() {
        }

        /* synthetic */ s(f0 f0Var, j jVar) {
            this();
        }

        @Override // android.webkit.WebChromeClient
        public View getVideoLoadingProgressView() {
            FrameLayout frameLayout = new FrameLayout(f0.this.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return frameLayout;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Logger.i("MyApplication", consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebChromeClient(this);
            webView2.setWebViewClient(new u(f0.this, null));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            Logger.i("onCreateWindow", "onCreateWindow");
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            Logger.i("Test", "onHideCustomView");
            if (f0.this.f11317r == null) {
                return;
            }
            f0.this.f11317r.setVisibility(8);
            f0.this.f11318s.removeView(f0.this.f11317r);
            f0.this.f11317r = null;
            f0.this.f11318s.setVisibility(8);
            f0.this.t.onCustomViewHidden();
            f0.this.setVisibility(0);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            Logger.i("Test", "onShowCustomView");
            f0.this.setVisibility(8);
            if (f0.this.f11317r != null) {
                Logger.i("Test", "mCustomView != null");
                customViewCallback.onCustomViewHidden();
                return;
            }
            Logger.i("Test", "mCustomView == null");
            f0.this.f11318s.addView(view);
            f0.this.f11317r = view;
            f0.this.t = customViewCallback;
            f0.this.f11318s.setVisibility(0);
        }
    }

    static class t {

        /* renamed from: a, reason: collision with root package name */
        d.e f11355a;

        /* renamed from: b, reason: collision with root package name */
        String f11356b;

        public t(d.e eVar, String str) {
            this.f11355a = eVar;
            this.f11356b = str;
        }

        String a() {
            return this.f11356b;
        }

        d.e b() {
            return this.f11355a;
        }
    }

    private class u extends WebViewClient {
        private u() {
        }

        /* synthetic */ u(f0 f0Var, j jVar) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Logger.e(f0.this.f11301b, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Context currentActivityContext = f0.this.getCurrentActivityContext();
            Intent intent = new Intent(currentActivityContext, (Class<?>) OpenUrlActivity.class);
            intent.putExtra(f0.d0, str);
            intent.putExtra(f0.e0, false);
            currentActivityContext.startActivity(intent);
            return true;
        }
    }

    public class v {

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11359a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f11360b;

            a(String str, String str2) {
                this.f11359a = str;
                this.f11360b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f11359a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(f0.this.f11301b, "onRVInitFail(message:" + str + ")");
                f0.this.x.a(d.e.RewardedVideo, this.f11360b, str);
            }
        }

        class a0 implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11362a;

            a0(String str) {
                this.f11362a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    f0.this.O.a(new JSONObject(this.f11362a), v.this.new e0());
                } catch (Exception e2) {
                    e2.printStackTrace();
                    Logger.i(f0.this.f11301b, "fileSystemAPI failed with exception " + e2.getMessage());
                }
            }
        }

        class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11364a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f11365b;

            b(String str, String str2) {
                this.f11364a = str;
                this.f11365b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f11364a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(f0.this.f11301b, "onRVShowFail(message:" + this.f11364a + ")");
                f0.this.x.d(this.f11365b, str);
            }
        }

        class b0 implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11367a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f11368b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f11369c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f11370d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f11371e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f11372f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ String f11373g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ String f11374h;

            b0(String str, String str2, int i2, boolean z, int i3, boolean z2, String str3, String str4) {
                this.f11367a = str;
                this.f11368b = str2;
                this.f11369c = i2;
                this.f11370d = z;
                this.f11371e = i3;
                this.f11372f = z2;
                this.f11373g = str3;
                this.f11374h = str4;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f11367a.equalsIgnoreCase(d.e.RewardedVideo.toString())) {
                    f0.this.x.a(this.f11368b, this.f11369c);
                    return;
                }
                if (this.f11367a.equalsIgnoreCase(d.e.OfferWall.toString()) && this.f11370d && f0.this.z.onOWAdCredited(this.f11369c, this.f11371e, this.f11372f) && !TextUtils.isEmpty(this.f11373g)) {
                    if (com.ironsource.sdk.utils.b.e().a(this.f11373g, f0.this.f11304e, f0.this.f11305f)) {
                        f0.this.a(this.f11374h, true, (String) null, (String) null);
                    } else {
                        f0.this.a(this.f11374h, false, "Time Stamp could not be stored", (String) null);
                    }
                }
            }
        }

        class c implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11376a;

            c(String str) {
                this.f11376a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                f0.this.z.onOWShowSuccess(this.f11376a);
            }
        }

        class c0 implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11378a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f11379b;

            c0(String str, int i2) {
                this.f11378a = str;
                this.f11379b = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                f0.this.y.onInterstitialAdRewarded(this.f11378a, this.f11379b);
            }
        }

        class d implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11381a;

            d(String str) {
                this.f11381a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f11381a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                f0.this.z.onOWShowFail(str);
            }
        }

        class d0 implements Runnable {
            d0() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f0 f0Var = f0.this;
                f0Var.setOnTouchListener(new z(f0Var, null));
            }
        }

        class e implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11384a;

            e(String str) {
                this.f11384a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(f0.this.f11301b, "onInterstitialInitSuccess()");
                f0.this.y.a(d.e.Interstitial, this.f11384a, (com.ironsource.sdk.data.a) null);
            }
        }

        public class e0 {
            public e0() {
            }

            void a(boolean z, String str, com.ironsource.sdk.data.f fVar) {
                fVar.b(z ? f0.f0 : f0.g0, str);
                f0.this.a(fVar.toString(), z, (String) null, (String) null);
            }

            void a(boolean z, String str, String str2) {
                com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f();
                fVar.b(z ? f0.f0 : f0.g0, str);
                fVar.b("data", str2);
                f0.this.a(fVar.toString(), z, (String) null, (String) null);
            }

            public void a(boolean z, String str, JSONObject jSONObject) {
                try {
                    jSONObject.put(z ? f0.f0 : f0.g0, str);
                    f0.this.a(jSONObject.toString(), z, (String) null, (String) null);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    e2.getMessage();
                }
            }
        }

        class f implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11387a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f11388b;

            f(String str, String str2) {
                this.f11387a = str;
                this.f11388b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f11387a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(f0.this.f11301b, "onInterstitialInitFail(message:" + str + ")");
                f0.this.y.a(d.e.Interstitial, this.f11388b, str);
            }
        }

        class g implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ r.a f11390a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ d.e f11391b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f11392c;

            g(r.a aVar, d.e eVar, String str) {
                this.f11390a = aVar;
                this.f11391b = eVar;
                this.f11392c = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f11390a.c(this.f11391b, this.f11392c);
            }
        }

        class h implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11394a;

            h(String str) {
                this.f11394a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                f0.this.y.a(d.e.Interstitial, this.f11394a);
                f0.this.y.c(this.f11394a);
            }
        }

        class i implements Runnable {
            i() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(f0.this.f11301b, "onOfferWallInitSuccess()");
                f0.this.z.onOfferwallInitSuccess();
            }
        }

        class j implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11397a;

            j(String str) {
                this.f11397a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f11397a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(f0.this.f11301b, "onOfferWallInitFail(message:" + str + ")");
                f0.this.z.onOfferwallInitFail(str);
            }
        }

        class k implements Runnable {
            k() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f0.this.q();
            }
        }

        class l implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11400a;

            l(String str) {
                this.f11400a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                f0.this.y.b(this.f11400a);
            }
        }

        class m implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11402a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f11403b;

            m(String str, String str2) {
                this.f11402a = str;
                this.f11403b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f11402a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                f0.this.y.c(this.f11403b, str);
            }
        }

        class n implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11405a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f11406b;

            n(String str, String str2) {
                this.f11405a = str;
                this.f11406b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f11405a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                f0.this.y.b(this.f11406b, str);
            }
        }

        class o implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11408a;

            o(String str) {
                this.f11408a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(f0.this.f11301b, "onBannerInitSuccess()");
                f0.this.A.a(d.e.Banner, this.f11408a, (com.ironsource.sdk.data.a) null);
            }
        }

        class p implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11410a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f11411b;

            p(String str, String str2) {
                this.f11410a = str;
                this.f11411b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f11410a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(f0.this.f11301b, "onBannerInitFail(message:" + str + ")");
                f0.this.A.a(d.e.Banner, this.f11411b, str);
            }
        }

        class q implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11413a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.ironsource.sdk.WPAD.b f11414b;

            q(String str, com.ironsource.sdk.WPAD.b bVar) {
                this.f11413a = str;
                this.f11414b = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(f0.this.f11301b, "onBannerLoadSuccess()");
                f0.this.A.a(this.f11413a, this.f11414b);
            }
        }

        class r implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11416a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f11417b;

            r(String str, String str2) {
                this.f11416a = str;
                this.f11417b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(f0.this.f11301b, "onLoadBannerFail()");
                String str = this.f11416a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                f0.this.A.a(this.f11417b, str);
            }
        }

        class s implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11419a;

            s(String str) {
                this.f11419a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (new JSONObject(this.f11419a).has(l.b.MSG_ID)) {
                        f0.this.T.a(l.a.a(this.f11419a));
                    } else {
                        f0.this.U.a(com.ironsource.sdk.controller.v.a(this.f11419a));
                    }
                } catch (JSONException e2) {
                    Logger.e(f0.this.f11301b, "failed to parse received message");
                    e2.printStackTrace();
                }
            }
        }

        class t implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11421a;

            t(String str) {
                this.f11421a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f11421a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                f0.this.z.onGetOWCreditsFailed(str);
            }
        }

        class u implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ d.e f11423a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f11424b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f11425c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ JSONObject f11426d;

            u(d.e eVar, String str, String str2, JSONObject jSONObject) {
                this.f11423a = eVar;
                this.f11424b = str;
                this.f11425c = str2;
                this.f11426d = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.e eVar = this.f11423a;
                if (eVar != d.e.Interstitial && eVar != d.e.RewardedVideo && eVar != d.e.Banner) {
                    if (eVar == d.e.OfferWall) {
                        f0.this.z.onOfferwallEventNotificationReceived(this.f11425c, this.f11426d);
                    }
                } else {
                    r.a a2 = f0.this.a(eVar);
                    if (a2 != null) {
                        a2.a(this.f11423a, this.f11424b, this.f11425c, this.f11426d);
                    }
                }
            }
        }

        /* renamed from: com.ironsource.sdk.controller.f0$v$v, reason: collision with other inner class name */
        class RunnableC0241v implements Runnable {
            RunnableC0241v() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f0.this.n();
            }
        }

        class w implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f11429a;

            w(String str) {
                this.f11429a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.i(f0.this.f11301b, "omidAPI(" + this.f11429a + ")");
                    f0.this.J.a(new com.ironsource.sdk.data.f(this.f11429a).toString(), v.this.new e0());
                } catch (Exception e2) {
                    e2.printStackTrace();
                    Logger.i(f0.this.f11301b, "omidAPI failed with exception " + e2.getMessage());
                }
            }
        }

        class x implements Runnable {
            x() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f0.this.removeJavascriptInterface(com.ironsource.sdk.constants.a.f11057f);
            }
        }

        class y implements Runnable {
            y() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f0.this.getSettings().setMixedContentMode(0);
            }
        }

        class z implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f11433a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f11434b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ com.ironsource.sdk.data.a f11435c;

            z(int i2, String str, com.ironsource.sdk.data.a aVar) {
                this.f11433a = i2;
                this.f11434b = str;
                this.f11435c = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f11433a <= 0) {
                    f0.this.x.d(this.f11434b);
                } else {
                    Log.d(f0.this.f11301b, "onRVInitSuccess()");
                    f0.this.x.a(d.e.RewardedVideo, this.f11434b, this.f11435c);
                }
            }
        }

        public v() {
        }

        private void a(String str, int i2) {
            com.ironsource.sdk.data.c a2;
            f0 f0Var = f0.this;
            d.e eVar = d.e.Interstitial;
            if (f0Var.n(eVar.toString()) && (a2 = f0.this.I.a(eVar, str)) != null && a2.k()) {
                f0.this.b(new c0(str, i2));
            }
        }

        private void a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            f0.this.j(f0.this.c(str, str2));
        }

        private void a(String str, boolean z2) {
            com.ironsource.sdk.data.c a2 = f0.this.I.a(d.e.Interstitial, str);
            if (a2 != null) {
                a2.a(z2);
            }
        }

        private void a(JSONObject jSONObject) {
            try {
                jSONObject.put("controllerSourceData", f0.this.D.f());
            } catch (Exception unused) {
            }
        }

        private void a(JSONObject jSONObject, String str) {
            if (a(str)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str);
                    jSONObject.putOpt("testerABGroup", jSONObject2.get("testerABGroup"));
                    jSONObject.putOpt("testFriendlyName", jSONObject2.get("testFriendlyName"));
                } catch (JSONException unused) {
                    Logger.d(f0.this.f11301b, "getControllerConfig Error while parsing Tester AB Group parameters");
                }
            }
        }

        private void b(JSONObject jSONObject) {
            try {
                FeaturesManager featuresManager = FeaturesManager.getInstance();
                if (featuresManager.a().isEmpty()) {
                    return;
                }
                jSONObject.put(a.C0240a.f11076g, new JSONArray((Collection) featuresManager.a()));
            } catch (Exception e2) {
                com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10864p, new com.ironsource.sdk.Events.a().a(com.ironsource.sdk.constants.b.z, e2.getMessage()).a());
                Logger.d(f0.this.f11301b, "getControllerConfig Error while adding supported features data from FeaturesManager");
            }
        }

        private void c(JSONObject jSONObject) {
            b(jSONObject);
            a(jSONObject, SDKUtils.getTesterParameters());
            a(jSONObject);
        }

        boolean a(String str) {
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
            Logger.i(f0.this.f11301b, "adClicked(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String d2 = fVar.d(a.h.f11165m);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                return;
            }
            d.e h2 = f0.this.h(d2);
            r.a a2 = f0.this.a(h2);
            if (h2 == null || a2 == null) {
                return;
            }
            f0.this.b(new g(a2, h2, fetchDemandSourceId));
        }

        @JavascriptInterface
        public void adCredited(String str) {
            String str2;
            boolean z2;
            boolean z3;
            Log.d(f0.this.f11302c, "adCredited(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String d2 = fVar.d(a.h.f11163k);
            boolean z4 = false;
            int parseInt = d2 != null ? Integer.parseInt(d2) : 0;
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
            String d3 = fVar.d(a.h.f11165m);
            if (TextUtils.isEmpty(d3)) {
                Log.d(f0.this.f11302c, "adCredited | product type is missing");
            }
            if (d.e.Interstitial.toString().equalsIgnoreCase(d3)) {
                a(fetchDemandSourceId, parseInt);
                return;
            }
            String d4 = fVar.d(a.h.f11164l);
            int parseInt2 = d4 != null ? Integer.parseInt(d4) : 0;
            if (!d.e.OfferWall.toString().equalsIgnoreCase(d3)) {
                str2 = null;
                z2 = false;
                z3 = false;
            } else {
                if (fVar.e("signature") || fVar.e("timestamp") || fVar.e("totalCreditsFlag")) {
                    f0.this.a(str, false, "One of the keys are missing: signature/timestamp/totalCreditsFlag", (String) null);
                    return;
                }
                if (fVar.d("signature").equalsIgnoreCase(SDKUtils.getMD5(d4 + f0.this.f11304e + f0.this.f11305f))) {
                    z4 = true;
                } else {
                    f0.this.a(str, false, "Controller signature is not equal to SDK signature", (String) null);
                }
                boolean c2 = fVar.c("totalCreditsFlag");
                str2 = fVar.d("timestamp");
                z3 = c2;
                z2 = z4;
            }
            if (f0.this.n(d3)) {
                f0.this.b(new b0(d3, fetchDemandSourceId, parseInt, z2, parseInt2, z3, str2, str));
            }
        }

        @JavascriptInterface
        public void adUnitsReady(String str) {
            Logger.i(f0.this.f11301b, "adUnitsReady(" + str + ")");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new com.ironsource.sdk.data.f(str));
            com.ironsource.sdk.data.a aVar = new com.ironsource.sdk.data.a(str);
            if (!aVar.g()) {
                f0.this.a(str, false, a.c.t, (String) null);
                return;
            }
            f0.this.a(str, true, (String) null, (String) null);
            String d2 = aVar.d();
            if (d.e.RewardedVideo.toString().equalsIgnoreCase(d2) && f0.this.n(d2)) {
                f0.this.b(new z(Integer.parseInt(aVar.c()), fetchDemandSourceId, aVar));
            }
        }

        @JavascriptInterface
        public void adViewAPI(String str) {
            try {
                Logger.i(f0.this.f11301b, "adViewAPI(" + str + ")");
                f0.this.N.a(new com.ironsource.sdk.data.f(str).toString(), new e0());
            } catch (Exception e2) {
                e2.printStackTrace();
                Logger.i(f0.this.f11301b, "adViewAPI failed with exception " + e2.getMessage());
            }
        }

        void b(String str) {
            f0.this.j(f0.this.a(a.g.f11135d, str, (String) null, (String) null));
        }

        @JavascriptInterface
        public void bannerViewAPI(String str) {
            Logger.i(f0.this.f11301b, "bannerViewAPI is not supported in this native version, only adview API");
        }

        @JavascriptInterface
        public void cleanAdInstance(String str) {
            d.e h2;
            try {
                Logger.i(f0.this.f11301b, "cleanAdInstance(" + str + ")");
                com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
                String d2 = fVar.d(a.h.f11165m);
                String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
                if (TextUtils.isEmpty(fetchDemandSourceId) || (h2 = f0.this.h(d2)) == null) {
                    return;
                }
                f0.this.I.b(h2, fetchDemandSourceId);
            } catch (Exception e2) {
                f0.this.a(str, false, e2.getMessage(), (String) null);
                e2.printStackTrace();
            }
        }

        @JavascriptInterface
        public void clearLastUpdateTimeData(String str) {
            try {
                ArrayList<String> a2 = com.ironsource.sdk.utils.b.e().a();
                com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
                if (!a2.isEmpty()) {
                    fVar.b(a.h.x0, a2.toString());
                }
                f0.this.a(fVar.toString(), true, (String) null, (String) null);
            } catch (Exception e2) {
                f0.this.a(str, false, e2.getMessage(), (String) null);
                e2.printStackTrace();
            }
        }

        @JavascriptInterface
        public void deleteFile(String str) {
            try {
                Logger.i(f0.this.f11301b, "deleteFile(" + str + ")");
                com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
                String d2 = fVar.d(a.h.f11154b);
                String d3 = fVar.d("path");
                if (d3 != null && !TextUtils.isEmpty(d2)) {
                    com.ironsource.sdk.fileSystem.d dVar = new com.ironsource.sdk.fileSystem.d(IronSourceStorageUtils.buildAbsolutePathToDirInCache(f0.this.C, d3), d2);
                    IronSourceStorageUtils.ensurePathSafety(dVar, f0.this.C);
                    if (!dVar.exists()) {
                        f0.this.a(str, false, a.c.f11095f, "1");
                        return;
                    } else {
                        f0.this.a(str, IronSourceStorageUtils.deleteFile(dVar), (String) null, (String) null);
                        return;
                    }
                }
                f0.this.a(str, false, a.c.f11096g, "1");
            } catch (Exception e2) {
                f0.this.a(str, false, e2.getMessage(), (String) null);
                e2.printStackTrace();
            }
        }

        @JavascriptInterface
        public void deleteFolder(String str) {
            try {
                Logger.i(f0.this.f11301b, "deleteFolder(" + str + ")");
                String d2 = new com.ironsource.sdk.data.f(str).d("path");
                if (d2 == null) {
                    f0.this.a(str, false, a.c.f11096g, "1");
                    return;
                }
                com.ironsource.sdk.fileSystem.d dVar = new com.ironsource.sdk.fileSystem.d(IronSourceStorageUtils.buildAbsolutePathToDirInCache(f0.this.C, d2));
                IronSourceStorageUtils.ensurePathSafety(dVar, f0.this.C);
                if (!dVar.exists()) {
                    f0.this.a(str, false, a.c.f11094e, "1");
                } else {
                    f0.this.a(str, IronSourceStorageUtils.deleteFolder(dVar.getPath()), (String) null, (String) null);
                }
            } catch (Exception e2) {
                f0.this.a(str, false, e2.getMessage(), (String) null);
                e2.printStackTrace();
            }
        }

        @JavascriptInterface
        public void deviceDataAPI(String str) {
            try {
                Logger.i(f0.this.f11301b, "deviceDataAPI(" + str + ")");
                f0.this.M.a(new com.ironsource.sdk.data.f(str).toString(), new e0());
            } catch (Exception e2) {
                e2.printStackTrace();
                Logger.i(f0.this.f11301b, "deviceDataAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void displayWebView(String str) {
            Logger.i(f0.this.f11301b, "displayWebView(" + str + ")");
            f0.this.a(str, true, (String) null, (String) null);
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            boolean booleanValue = ((Boolean) fVar.b(a.h.f11156d)).booleanValue();
            String d2 = fVar.d(a.h.f11165m);
            boolean c2 = fVar.c(a.h.u);
            String d3 = fVar.d("adViewId");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
            boolean c3 = fVar.c(a.h.z0);
            if (!booleanValue) {
                f0.this.setState(y.Gone);
                f0.this.g();
                return;
            }
            f0.this.H = fVar.c(a.h.v);
            boolean c4 = fVar.c(a.h.y);
            y state = f0.this.getState();
            y yVar = y.Display;
            if (state == yVar) {
                Logger.i(f0.this.f11301b, "State: " + f0.this.v);
                return;
            }
            f0.this.setState(yVar);
            Logger.i(f0.this.f11301b, "State: " + f0.this.v);
            Context currentActivityContext = f0.this.getCurrentActivityContext();
            String orientationState = f0.this.getOrientationState();
            int g2 = com.ironsource.services.a.g(currentActivityContext);
            if (c2) {
                com.ironsource.sdk.controller.n nVar = new com.ironsource.sdk.controller.n(currentActivityContext);
                nVar.addView(f0.this.u);
                nVar.a(f0.this);
                return;
            }
            Intent intent = c4 ? new Intent(currentActivityContext, (Class<?>) InterstitialActivity.class) : new Intent(currentActivityContext, (Class<?>) ControllerActivity.class);
            d.e eVar = d.e.RewardedVideo;
            if (eVar.toString().equalsIgnoreCase(d2)) {
                if ("application".equals(orientationState)) {
                    orientationState = SDKUtils.translateRequestedOrientation(com.ironsource.services.a.b(currentActivityContext));
                }
                intent.putExtra(a.h.f11165m, eVar.toString());
                f0.this.F.a(eVar.ordinal());
                f0.this.F.f(fetchDemandSourceId);
                if (f0.this.n(eVar.toString())) {
                    f0.this.x.a(eVar, fetchDemandSourceId);
                }
            } else {
                d.e eVar2 = d.e.OfferWall;
                if (eVar2.toString().equalsIgnoreCase(d2)) {
                    intent.putExtra(a.h.f11165m, eVar2.toString());
                    f0.this.F.a(eVar2.ordinal());
                } else {
                    d.e eVar3 = d.e.Interstitial;
                    if (eVar3.toString().equalsIgnoreCase(d2)) {
                        if ("application".equals(orientationState)) {
                            orientationState = SDKUtils.translateRequestedOrientation(com.ironsource.services.a.b(currentActivityContext));
                        }
                        intent.putExtra(a.h.f11165m, eVar3.toString());
                    }
                }
            }
            if (d3 != null) {
                intent.putExtra("adViewId", d3);
            }
            intent.putExtra(a.h.z0, c3);
            intent.setFlags(536870912);
            intent.putExtra(a.h.v, f0.this.H);
            intent.putExtra(a.h.A, orientationState);
            intent.putExtra(a.h.B, g2);
            f0 f0Var = f0.this;
            f0Var.f11309j = new t(f0Var.h(d2), fetchDemandSourceId);
            currentActivityContext.startActivity(intent);
        }

        @JavascriptInterface
        public void fileSystemAPI(String str) {
            Logger.i(f0.this.f11301b, "fileSystemAPI(" + str + ")");
            f0.this.a(new a0(str));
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
                com.ironsource.sdk.controller.f0 r0 = com.ironsource.sdk.controller.f0.this
                java.lang.String r0 = com.ironsource.sdk.controller.f0.z(r0)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "getApplicationInfo("
                r1.<init>(r2)
                r1.append(r5)
                java.lang.String r2 = ")"
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                com.ironsource.sdk.utils.Logger.i(r0, r1)
                com.ironsource.sdk.controller.f0 r0 = com.ironsource.sdk.controller.f0.this
                java.lang.String r0 = com.ironsource.sdk.controller.f0.a(r0, r5)
                com.ironsource.sdk.controller.f0 r1 = com.ironsource.sdk.controller.f0.this
                java.lang.String r1 = com.ironsource.sdk.controller.f0.b(r1, r5)
                com.ironsource.sdk.data.f r2 = new com.ironsource.sdk.data.f
                r2.<init>(r5)
                java.lang.String r5 = "productType"
                java.lang.String r5 = r2.d(r5)
                java.lang.String r2 = com.ironsource.sdk.utils.SDKUtils.fetchDemandSourceId(r2)
                com.ironsource.sdk.controller.f0 r3 = com.ironsource.sdk.controller.f0.this
                java.lang.Object[] r5 = com.ironsource.sdk.controller.f0.a(r3, r5, r2)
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
                com.ironsource.sdk.controller.f0 r5 = com.ironsource.sdk.controller.f0.this
                java.lang.String r1 = "onGetApplicationInfoSuccess"
                java.lang.String r3 = "onGetApplicationInfoFail"
                java.lang.String r5 = com.ironsource.sdk.controller.f0.a(r5, r0, r2, r1, r3)
                com.ironsource.sdk.controller.f0 r0 = com.ironsource.sdk.controller.f0.this
                com.ironsource.sdk.controller.f0.e(r0, r5)
            L72:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.f0.v.getApplicationInfo(java.lang.String):void");
        }

        @JavascriptInterface
        public void getCachedFilesMap(String str) {
            f0 f0Var;
            String str2;
            Logger.i(f0.this.f11301b, "getCachedFilesMap(" + str + ")");
            String f2 = f0.this.f(str);
            if (TextUtils.isEmpty(f2)) {
                return;
            }
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            if (fVar.a("path")) {
                String str3 = (String) fVar.b("path");
                if (IronSourceStorageUtils.isPathExist(f0.this.C, str3)) {
                    f0.this.j(f0.this.a(f2, IronSourceStorageUtils.getCachedFilesMap(f0.this.C, str3), a.g.f11149r, a.g.f11148q));
                    return;
                }
                f0Var = f0.this;
                str2 = a.c.v;
            } else {
                f0Var = f0.this;
                str2 = a.c.u;
            }
            f0Var.a(str, false, str2, (String) null);
        }

        @JavascriptInterface
        public void getConnectivityInfo(String str) {
            String c2;
            Logger.i(f0.this.f11301b, "getConnectivityInfo(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String d2 = fVar.d(f0.f0);
            String d3 = fVar.d(f0.g0);
            JSONObject jSONObject = new JSONObject();
            if (f0.this.R != null) {
                jSONObject = f0.this.R.a(f0.this.getContext());
            }
            if (jSONObject.length() > 0) {
                c2 = f0.this.c(d2, jSONObject.toString());
            } else {
                c2 = f0.this.c(d3, f0.this.a("errMsg", a.c.C, null, null, null, null, null, null, null, false));
            }
            f0.this.j(c2);
        }

        @JavascriptInterface
        public void getControllerConfig(String str) {
            Logger.i(f0.this.f11301b, "getControllerConfig(" + str + ")");
            String d2 = new com.ironsource.sdk.data.f(str).d(f0.f0);
            if (TextUtils.isEmpty(d2)) {
                return;
            }
            JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
            c(controllerConfigAsJSONObject);
            f0.this.j(f0.this.c(d2, controllerConfigAsJSONObject.toString()));
        }

        @JavascriptInterface
        public void getDemandSourceState(String str) {
            String e2;
            Logger.i(f0.this.f11301b, "getMediationState(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String d2 = fVar.d("demandSourceName");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
            String d3 = fVar.d(a.h.f11165m);
            if (d3 == null || d2 == null) {
                return;
            }
            try {
                d.e productType = SDKUtils.getProductType(d3);
                if (productType != null) {
                    com.ironsource.sdk.data.c a2 = f0.this.I.a(productType, fetchDemandSourceId);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(a.h.f11165m, d3);
                    jSONObject.put("demandSourceName", d2);
                    jSONObject.put("demandSourceId", fetchDemandSourceId);
                    if (a2 == null || a2.a(-1)) {
                        e2 = f0.this.e(str);
                    } else {
                        e2 = f0.this.f(str);
                        jSONObject.put("state", a2.j());
                    }
                    a(e2, jSONObject.toString());
                }
            } catch (Exception e3) {
                f0.this.a(str, false, e3.getMessage(), (String) null);
                e3.printStackTrace();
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
                com.ironsource.sdk.controller.f0 r0 = com.ironsource.sdk.controller.f0.this
                java.lang.String r0 = com.ironsource.sdk.controller.f0.z(r0)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "getDeviceStatus("
                r1.<init>(r2)
                r1.append(r5)
                java.lang.String r2 = ")"
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                com.ironsource.sdk.utils.Logger.i(r0, r1)
                com.ironsource.sdk.controller.f0 r0 = com.ironsource.sdk.controller.f0.this
                java.lang.String r0 = com.ironsource.sdk.controller.f0.a(r0, r5)
                com.ironsource.sdk.controller.f0 r1 = com.ironsource.sdk.controller.f0.this
                java.lang.String r5 = com.ironsource.sdk.controller.f0.b(r1, r5)
                com.ironsource.sdk.controller.f0 r1 = com.ironsource.sdk.controller.f0.this
                android.content.Context r2 = r1.getContext()
                java.lang.Object[] r1 = com.ironsource.sdk.controller.f0.a(r1, r2)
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
                com.ironsource.sdk.controller.f0 r5 = com.ironsource.sdk.controller.f0.this
                java.lang.String r1 = "onGetDeviceStatusSuccess"
                java.lang.String r3 = "onGetDeviceStatusFail"
                java.lang.String r5 = com.ironsource.sdk.controller.f0.a(r5, r0, r2, r1, r3)
                com.ironsource.sdk.controller.f0 r0 = com.ironsource.sdk.controller.f0.this
                com.ironsource.sdk.controller.f0.e(r0, r5)
            L67:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.f0.v.getDeviceStatus(java.lang.String):void");
        }

        @JavascriptInterface
        public void getDeviceVolume(String str) {
            Logger.i(f0.this.f11301b, "getDeviceVolume(" + str + ")");
            try {
                Context context = f0.this.getContext();
                float a2 = com.ironsource.sdk.utils.a.b(context).a(context);
                com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
                fVar.b("deviceVolume", String.valueOf(a2));
                f0.this.a(fVar.toString(), true, (String) null, (String) null);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @JavascriptInterface
        public void getInitSummery(String str) {
            Logger.i(f0.this.f11301b, "getInitSummery(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            fVar.a(a.i.q0, f0.this.S);
            f0.this.a(fVar.toString(), true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void getOrientation(String str) {
            com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.z, new com.ironsource.sdk.Events.a().a(com.ironsource.sdk.constants.b.x, str).a());
            String f2 = f0.this.f(str);
            String jSONObject = SDKUtils.getOrientation(f0.this.getContext()).toString();
            if (TextUtils.isEmpty(f2)) {
                return;
            }
            f0.this.j(f0.this.a(f2, jSONObject, a.g.c0, a.g.d0));
        }

        @JavascriptInterface
        public void getUserData(String str) {
            Logger.i(f0.this.f11301b, "getUserData(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            if (!fVar.a(a.h.W)) {
                f0.this.a(str, false, a.c.H, (String) null);
                return;
            }
            String f2 = f0.this.f(str);
            String d2 = fVar.d(a.h.W);
            f0.this.j(f0.this.c(f2, f0.this.a(d2, com.ironsource.sdk.utils.b.e().a(d2), null, null, null, null, null, null, null, false)));
        }

        @JavascriptInterface
        public void iabTokenAPI(String str) {
            try {
                Logger.i(f0.this.f11301b, "iabTokenAPI(" + str + ")");
                f0.this.L.a(new com.ironsource.sdk.data.f(str).toString(), new e0());
            } catch (Exception e2) {
                e2.printStackTrace();
                Logger.i(f0.this.f11301b, "iabTokenAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void initController(String str) {
            Logger.i(f0.this.f11301b, "initController(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            CountDownTimer countDownTimer = f0.this.f11312m;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                f0.this.f11312m = null;
            }
            if (fVar.a(a.h.f11169q)) {
                String d2 = fVar.d(a.h.f11169q);
                if (a.h.f11171s.equalsIgnoreCase(d2)) {
                    f0.this.f11308i = true;
                    f0.this.Q.f();
                    return;
                }
                if (a.h.f11170r.equalsIgnoreCase(d2)) {
                    f0.this.Q.a();
                    return;
                }
                if (!a.h.t.equalsIgnoreCase(d2)) {
                    Logger.i(f0.this.f11301b, "No STAGE mentioned! should not get here!");
                    return;
                }
                String d3 = fVar.d("errMsg");
                f0.this.Q.b("controller js failed to initialize : " + d3);
            }
        }

        @JavascriptInterface
        public void omidAPI(String str) {
            f0.this.c(new w(str));
        }

        @JavascriptInterface
        public void onAdWindowsClosed(String str) {
            Logger.i(f0.this.f11301b, "onAdWindowsClosed(" + str + ")");
            f0.this.F.a();
            f0.this.F.f(null);
            f0.this.f11309j = null;
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String d2 = fVar.d(a.h.f11165m);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
            d.e h2 = f0.this.h(d2);
            Log.d(f0.this.f11302c, "onAdClosed() with type " + h2);
            if (f0.this.n(d2)) {
                f0.this.a(h2, fetchDemandSourceId);
            }
        }

        @JavascriptInterface
        public void onCleanUpNonDisplayBannersSuccess(String str) {
            Logger.i(f0.this.f11301b, "onCleanUpNonDisplayBannersSuccess() value=" + str);
        }

        @JavascriptInterface
        public void onGetApplicationInfoFail(String str) {
            Logger.i(f0.this.f11301b, "onGetApplicationInfoFail(" + str + ")");
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.f11145n, str);
        }

        @JavascriptInterface
        public void onGetApplicationInfoSuccess(String str) {
            Logger.i(f0.this.f11301b, "onGetApplicationInfoSuccess(" + str + ")");
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.f11144m, str);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapFail(String str) {
            Logger.i(f0.this.f11301b, "onGetCachedFilesMapFail(" + str + ")");
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.f11148q, str);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapSuccess(String str) {
            Logger.i(f0.this.f11301b, "onGetCachedFilesMapSuccess(" + str + ")");
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.f11149r, str);
        }

        @JavascriptInterface
        public void onGetDeviceStatusFail(String str) {
            Logger.i(f0.this.f11301b, "onGetDeviceStatusFail(" + str + ")");
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.f11143l, str);
        }

        @JavascriptInterface
        public void onGetDeviceStatusSuccess(String str) {
            Logger.i(f0.this.f11301b, "onGetDeviceStatusSuccess(" + str + ")");
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.f11142k, str);
        }

        @JavascriptInterface
        public void onGetUserCreditsFail(String str) {
            Logger.i(f0.this.f11301b, "onGetUserCreditsFail(" + str + ")");
            String d2 = new com.ironsource.sdk.data.f(str).d("errMsg");
            if (f0.this.n(d.e.OfferWall.toString())) {
                f0.this.b(new t(d2));
            }
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.g0, str);
        }

        @JavascriptInterface
        public void onInitBannerFail(String str) {
            Logger.i(f0.this.f11301b, "onInitBannerFail(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String d2 = fVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.i(f0.this.f11301b, "onInitBannerFail failed with no demand source");
                return;
            }
            com.ironsource.sdk.controller.o oVar = f0.this.I;
            d.e eVar = d.e.Banner;
            com.ironsource.sdk.data.c a2 = oVar.a(eVar, fetchDemandSourceId);
            if (a2 != null) {
                a2.b(3);
            }
            if (f0.this.n(eVar.toString())) {
                f0.this.b(new p(d2, fetchDemandSourceId));
            }
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.S, str);
        }

        @JavascriptInterface
        public void onInitBannerSuccess(String str) {
            Logger.i(f0.this.f11301b, "onInitBannerSuccess()");
            f0.this.f(a.g.R, com.ironsource.mediationsdk.metadata.a.f10009e);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new com.ironsource.sdk.data.f(str));
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.i(f0.this.f11301b, "onInitBannerSuccess failed with no demand source");
            } else if (f0.this.n(d.e.Banner.toString())) {
                f0.this.b(new o(fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitInterstitialFail(String str) {
            Logger.i(f0.this.f11301b, "onInitInterstitialFail(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String d2 = fVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.i(f0.this.f11301b, "onInitInterstitialSuccess failed with no demand source");
                return;
            }
            com.ironsource.sdk.controller.o oVar = f0.this.I;
            d.e eVar = d.e.Interstitial;
            com.ironsource.sdk.data.c a2 = oVar.a(eVar, fetchDemandSourceId);
            if (a2 != null) {
                a2.b(3);
            }
            if (f0.this.n(eVar.toString())) {
                f0.this.b(new f(d2, fetchDemandSourceId));
            }
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.J, str);
        }

        @JavascriptInterface
        public void onInitInterstitialSuccess(String str) {
            Logger.i(f0.this.f11301b, "onInitInterstitialSuccess()");
            f0.this.f(a.g.I, com.ironsource.mediationsdk.metadata.a.f10009e);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new com.ironsource.sdk.data.f(str));
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.i(f0.this.f11301b, "onInitInterstitialSuccess failed with no demand source");
            } else if (f0.this.n(d.e.Interstitial.toString())) {
                f0.this.b(new e(fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitOfferWallFail(String str) {
            Logger.i(f0.this.f11301b, "onInitOfferWallFail(" + str + ")");
            f0.this.F.a(false);
            String d2 = new com.ironsource.sdk.data.f(str).d("errMsg");
            if (f0.this.F.l()) {
                f0.this.F.b(false);
                if (f0.this.n(d.e.OfferWall.toString())) {
                    f0.this.b(new j(d2));
                }
            }
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.B, str);
        }

        @JavascriptInterface
        public void onInitOfferWallSuccess(String str) {
            f0.this.f(a.g.A, com.ironsource.mediationsdk.metadata.a.f10009e);
            f0.this.F.a(true);
            if (f0.this.F.l()) {
                f0.this.F.b(false);
                if (f0.this.n(d.e.OfferWall.toString())) {
                    f0.this.b(new i());
                }
            }
        }

        @JavascriptInterface
        public void onInitRewardedVideoFail(String str) {
            Logger.i(f0.this.f11301b, "onInitRewardedVideoFail(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String d2 = fVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
            com.ironsource.sdk.controller.o oVar = f0.this.I;
            d.e eVar = d.e.RewardedVideo;
            com.ironsource.sdk.data.c a2 = oVar.a(eVar, fetchDemandSourceId);
            if (a2 != null) {
                a2.b(3);
            }
            if (f0.this.n(eVar.toString())) {
                f0.this.b(new a(d2, fetchDemandSourceId));
            }
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.f11138g, str);
        }

        @JavascriptInterface
        public void onLoadBannerFail(String str) {
            Logger.i(f0.this.f11301b, "onLoadBannerFail()");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String d2 = fVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
            f0.this.a(str, true, (String) null, (String) null);
            if (!TextUtils.isEmpty(fetchDemandSourceId) && f0.this.n(d.e.Banner.toString())) {
                f0.this.b(new r(d2, fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onLoadBannerSuccess(String str) {
            Logger.i(f0.this.f11301b, "onLoadBannerSuccess()");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
            String d2 = fVar.d("adViewId");
            f0.this.a(str, true, (String) null, (String) null);
            com.ironsource.sdk.WPAD.f a2 = com.ironsource.sdk.WPAD.e.a().a(d2);
            if (a2 == null) {
                f0.this.A.a(fetchDemandSourceId, "not found view for the current adViewId= " + d2);
                return;
            }
            if (a2 instanceof com.ironsource.sdk.WPAD.b) {
                com.ironsource.sdk.WPAD.b bVar = (com.ironsource.sdk.WPAD.b) a2;
                if (f0.this.n(d.e.Banner.toString())) {
                    f0.this.b(new q(fetchDemandSourceId, bVar));
                }
            }
        }

        @JavascriptInterface
        public void onLoadInterstitialFail(String str) {
            Logger.i(f0.this.f11301b, "onLoadInterstitialFail(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String d2 = fVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
            f0.this.a(str, true, (String) null, (String) null);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                return;
            }
            a(fetchDemandSourceId, false);
            if (f0.this.n(d.e.Interstitial.toString())) {
                f0.this.b(new m(d2, fetchDemandSourceId));
            }
            f0.this.f(a.g.M, com.ironsource.mediationsdk.metadata.a.f10009e);
        }

        @JavascriptInterface
        public void onLoadInterstitialSuccess(String str) {
            Logger.i(f0.this.f11301b, "onLoadInterstitialSuccess(" + str + ")");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new com.ironsource.sdk.data.f(str));
            a(fetchDemandSourceId, true);
            f0.this.a(str, true, (String) null, (String) null);
            if (f0.this.n(d.e.Interstitial.toString())) {
                f0.this.b(new l(fetchDemandSourceId));
            }
            f0.this.f(a.g.L, com.ironsource.mediationsdk.metadata.a.f10009e);
        }

        @JavascriptInterface
        public void onOfferWallGeneric(String str) {
            Logger.i(f0.this.f11301b, "onOfferWallGeneric(" + str + ")");
        }

        @JavascriptInterface
        public void onReceivedMessage(String str) {
            Logger.i(f0.this.f11301b, "onReceivedMessage(" + str + ")");
            com.ironsource.environment.thread.b.f9009a.a(new s(str));
        }

        @JavascriptInterface
        public void onShowInterstitialFail(String str) {
            Logger.i(f0.this.f11301b, "onShowInterstitialFail(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String d2 = fVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
            f0.this.a(str, true, (String) null, (String) null);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                return;
            }
            a(fetchDemandSourceId, false);
            if (f0.this.n(d.e.Interstitial.toString())) {
                f0.this.b(new n(d2, fetchDemandSourceId));
            }
            f0.this.f(a.g.P, str);
        }

        @JavascriptInterface
        public void onShowInterstitialSuccess(String str) {
            Logger.i(f0.this.f11301b, "onShowInterstitialSuccess(" + str + ")");
            f0.this.a(str, true, (String) null, (String) null);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new com.ironsource.sdk.data.f(str));
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.i(f0.this.f11301b, "onShowInterstitialSuccess called with no demand");
                return;
            }
            com.ironsource.sdk.data.b bVar = f0.this.F;
            d.e eVar = d.e.Interstitial;
            bVar.a(eVar.ordinal());
            f0.this.F.f(fetchDemandSourceId);
            if (f0.this.n(eVar.toString())) {
                f0.this.b(new h(fetchDemandSourceId));
                f0.this.f(a.g.O, str);
            }
            a(fetchDemandSourceId, false);
        }

        @JavascriptInterface
        public void onShowOfferWallFail(String str) {
            Logger.i(f0.this.f11301b, "onShowOfferWallFail(" + str + ")");
            String d2 = new com.ironsource.sdk.data.f(str).d("errMsg");
            if (f0.this.n(d.e.OfferWall.toString())) {
                f0.this.b(new d(d2));
            }
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.F, str);
        }

        @JavascriptInterface
        public void onShowOfferWallSuccess(String str) {
            Logger.i(f0.this.f11301b, "onShowOfferWallSuccess(" + str + ")");
            com.ironsource.sdk.data.b bVar = f0.this.F;
            d.e eVar = d.e.OfferWall;
            bVar.a(eVar.ordinal());
            String valueFromJsonObject = SDKUtils.getValueFromJsonObject(str, com.ironsource.sdk.constants.a.f11060i);
            if (f0.this.n(eVar.toString())) {
                f0.this.b(new c(valueFromJsonObject));
            }
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.E, str);
        }

        @JavascriptInterface
        public void onShowRewardedVideoFail(String str) {
            Logger.i(f0.this.f11301b, "onShowRewardedVideoFail(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String d2 = fVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
            if (f0.this.n(d.e.RewardedVideo.toString())) {
                f0.this.b(new b(d2, fetchDemandSourceId));
            }
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.f11141j, str);
        }

        @JavascriptInterface
        public void onShowRewardedVideoSuccess(String str) {
            Logger.i(f0.this.f11301b, "onShowRewardedVideoSuccess(" + str + ")");
            f0.this.a(str, true, (String) null, (String) null);
            f0.this.f(a.g.f11140i, str);
        }

        @JavascriptInterface
        public void onVideoStatusChanged(String str) {
            Log.d(f0.this.f11301b, "onVideoStatusChanged(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String d2 = fVar.d(a.h.f11165m);
            if (f0.this.E == null || TextUtils.isEmpty(d2)) {
                return;
            }
            String d3 = fVar.d("status");
            if (a.h.e0.equalsIgnoreCase(d3)) {
                f0.this.E.onVideoStarted();
                return;
            }
            if (a.h.f0.equalsIgnoreCase(d3)) {
                f0.this.E.onVideoPaused();
                return;
            }
            if (a.h.g0.equalsIgnoreCase(d3)) {
                f0.this.E.onVideoResumed();
                return;
            }
            if (a.h.h0.equalsIgnoreCase(d3)) {
                f0.this.E.onVideoEnded();
                return;
            }
            if (a.h.i0.equalsIgnoreCase(d3)) {
                f0.this.E.onVideoStopped();
                return;
            }
            Logger.i(f0.this.f11301b, "onVideoStatusChanged: unknown status: " + d3);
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
                com.ironsource.sdk.controller.f0 r1 = com.ironsource.sdk.controller.f0.this
                java.lang.String r1 = com.ironsource.sdk.controller.f0.z(r1)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "openUrl("
                r2.<init>(r3)
                r2.append(r13)
                java.lang.String r3 = ")"
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                com.ironsource.sdk.utils.Logger.i(r1, r2)
                com.ironsource.sdk.data.f r1 = new com.ironsource.sdk.data.f
                r1.<init>(r13)
                java.lang.String r2 = "url"
                java.lang.String r2 = r1.d(r2)
                java.lang.String r3 = "method"
                java.lang.String r3 = r1.d(r3)
                java.lang.String r4 = "package_name"
                java.lang.String r1 = r1.d(r4)
                r4 = 0
                r5 = 0
                com.ironsource.sdk.controller.f0 r6 = com.ironsource.sdk.controller.f0.this     // Catch: java.lang.Exception -> Ld7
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
                com.ironsource.sdk.controller.f0 r1 = com.ironsource.sdk.controller.f0.this     // Catch: java.lang.Exception -> Ld7
                com.ironsource.sdk.controller.f0.a(r1, r13, r4, r0, r5)     // Catch: java.lang.Exception -> Ld7
                goto Le4
            L93:
                android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Exception -> Ld7
                java.lang.Class<com.ironsource.sdk.controller.OpenUrlActivity> r1 = com.ironsource.sdk.controller.OpenUrlActivity.class
                r0.<init>(r6, r1)     // Catch: java.lang.Exception -> Ld7
                java.lang.String r1 = com.ironsource.sdk.controller.f0.d0     // Catch: java.lang.Exception -> Ld7
                r0.putExtra(r1, r2)     // Catch: java.lang.Exception -> Ld7
                java.lang.String r1 = com.ironsource.sdk.controller.f0.c0     // Catch: java.lang.Exception -> Ld7
                r0.putExtra(r1, r11)     // Catch: java.lang.Exception -> Ld7
                java.lang.String r1 = com.ironsource.sdk.controller.f0.e0     // Catch: java.lang.Exception -> Ld7
                r0.putExtra(r1, r11)     // Catch: java.lang.Exception -> Ld7
                r6.startActivity(r0)     // Catch: java.lang.Exception -> Ld7
            Lac:
                com.ironsource.sdk.controller.f0 r0 = com.ironsource.sdk.controller.f0.this     // Catch: java.lang.Exception -> Ld7
                goto Ld3
            Laf:
                android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Exception -> Ld7
                java.lang.Class<com.ironsource.sdk.controller.OpenUrlActivity> r1 = com.ironsource.sdk.controller.OpenUrlActivity.class
                r0.<init>(r6, r1)     // Catch: java.lang.Exception -> Ld7
                java.lang.String r1 = com.ironsource.sdk.controller.f0.d0     // Catch: java.lang.Exception -> Ld7
                r0.putExtra(r1, r2)     // Catch: java.lang.Exception -> Ld7
                java.lang.String r1 = com.ironsource.sdk.controller.f0.e0     // Catch: java.lang.Exception -> Ld7
                r0.putExtra(r1, r11)     // Catch: java.lang.Exception -> Ld7
                java.lang.String r1 = "immersive"
                com.ironsource.sdk.controller.f0 r2 = com.ironsource.sdk.controller.f0.this     // Catch: java.lang.Exception -> Ld7
                boolean r2 = com.ironsource.sdk.controller.f0.n(r2)     // Catch: java.lang.Exception -> Ld7
                r0.putExtra(r1, r2)     // Catch: java.lang.Exception -> Ld7
                r6.startActivity(r0)     // Catch: java.lang.Exception -> Ld7
                goto Lac
            Lcf:
                com.ironsource.environment.o.a(r6, r2, r1)     // Catch: java.lang.Exception -> Ld7
                goto Lac
            Ld3:
                com.ironsource.sdk.controller.f0.a(r0, r13, r11, r5, r5)     // Catch: java.lang.Exception -> Ld7
                goto Le4
            Ld7:
                r0 = move-exception
                com.ironsource.sdk.controller.f0 r1 = com.ironsource.sdk.controller.f0.this
                java.lang.String r2 = r0.getMessage()
                com.ironsource.sdk.controller.f0.a(r1, r13, r4, r2, r5)
                r0.printStackTrace()
            Le4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.f0.v.openUrl(java.lang.String):void");
        }

        @JavascriptInterface
        public void pauseControllerWebview() {
            f0.this.c(new RunnableC0241v());
        }

        @JavascriptInterface
        public void permissionsAPI(String str) {
            try {
                Logger.i(f0.this.f11301b, "permissionsAPI(" + str + ")");
                f0.this.K.a(new com.ironsource.sdk.data.f(str).toString(), new e0());
            } catch (Exception e2) {
                e2.printStackTrace();
                Logger.i(f0.this.f11301b, "permissionsAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void postAdEventNotification(String str) {
            try {
                Logger.i(f0.this.f11301b, "postAdEventNotification(" + str + ")");
                com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
                String d2 = fVar.d(a.h.k0);
                if (TextUtils.isEmpty(d2)) {
                    f0.this.a(str, false, a.c.y, (String) null);
                    return;
                }
                String d3 = fVar.d(a.h.l0);
                String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(fVar);
                String str2 = !TextUtils.isEmpty(fetchDemandSourceId) ? fetchDemandSourceId : d3;
                JSONObject jSONObject = (JSONObject) fVar.b(a.h.m0);
                String d4 = fVar.d(a.h.f11165m);
                d.e h2 = f0.this.h(d4);
                if (!f0.this.n(d4)) {
                    f0.this.a(str, false, a.c.x, (String) null);
                    return;
                }
                String f2 = f0.this.f(str);
                if (!TextUtils.isEmpty(f2)) {
                    f0.this.j(f0.this.a(f2, f0.this.a(a.h.f11165m, d4, a.h.k0, d2, "demandSourceName", d3, "demandSourceId", str2, null, false), a.g.h0, a.g.i0));
                }
                f0.this.b(new u(h2, str2, d2, jSONObject));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @JavascriptInterface
        public void removeCloseEventHandler(String str) {
            Logger.i(f0.this.f11301b, "removeCloseEventHandler(" + str + ")");
            if (f0.this.f11311l != null) {
                f0.this.f11311l.cancel();
            }
            f0.this.f11310k = true;
        }

        @JavascriptInterface
        public void removeMessagingInterface(String str) {
            f0.this.c(new x());
        }

        @JavascriptInterface
        public void requestToDestroyBanner(String str) {
            Logger.i(f0.this.f11301b, "onCleanUpNonDisplayBannersFail() value=" + str);
        }

        @JavascriptInterface
        public void resumeControllerWebview() {
            f0.this.c(new k());
        }

        @JavascriptInterface
        public void saveFile(String str) {
            try {
                Logger.i(f0.this.f11301b, "saveFile(" + str + ")");
                com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
                String d2 = fVar.d("path");
                String d3 = fVar.d(a.h.f11154b);
                if (TextUtils.isEmpty(d3)) {
                    f0.this.a(str, false, a.c.f11096g, "1");
                    return;
                }
                com.ironsource.sdk.fileSystem.d dVar = new com.ironsource.sdk.fileSystem.d(IronSourceStorageUtils.buildAbsolutePathToDirInCache(f0.this.C, d2), SDKUtils.getFileName(d3));
                IronSourceStorageUtils.ensurePathSafety(dVar, f0.this.C);
                if (com.ironsource.services.a.d(f0.this.C) <= 0) {
                    f0.this.a(str, false, com.ironsource.sdk.precache.a.A, (String) null);
                    return;
                }
                if (!SDKUtils.isExternalStorageAvailable()) {
                    f0.this.a(str, false, com.ironsource.sdk.precache.a.B, (String) null);
                    return;
                }
                if (dVar.exists()) {
                    f0.this.a(str, false, com.ironsource.sdk.precache.a.z, (String) null);
                    return;
                }
                if (!com.ironsource.network.b.g(f0.this.getContext())) {
                    f0.this.a(str, false, com.ironsource.sdk.precache.a.C, (String) null);
                    return;
                }
                f0.this.a(str, true, (String) null, (String) null);
                f0.this.f11307h.a(dVar, d3, fVar.a("connectionTimeout", 0), fVar.a("readTimeout", 0));
            } catch (Exception e2) {
                f0.this.a(str, false, e2.getMessage(), (String) null);
                e2.printStackTrace();
            }
        }

        @JavascriptInterface
        public void setBackButtonState(String str) {
            Logger.i(f0.this.f11301b, "setBackButtonState(" + str + ")");
            com.ironsource.sdk.utils.b.e().c(new com.ironsource.sdk.data.f(str).d("state"));
        }

        @JavascriptInterface
        public void setForceClose(String str) {
            Logger.i(f0.this.f11301b, "setForceClose(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            String d2 = fVar.d("width");
            String d3 = fVar.d("height");
            f0.this.f11313n = Integer.parseInt(d2);
            f0.this.f11314o = Integer.parseInt(d3);
            f0.this.f11315p = fVar.d(a.h.L);
        }

        @JavascriptInterface
        public void setMixedContentAlwaysAllow(String str) {
            Logger.i(f0.this.f11301b, "setMixedContentAlwaysAllow(" + str + ")");
            f0.this.c(new y());
        }

        @JavascriptInterface
        public void setOrientation(String str) {
            Logger.i(f0.this.f11301b, "setOrientation(" + str + ")");
            String d2 = new com.ironsource.sdk.data.f(str).d("orientation");
            f0.this.setOrientationState(d2);
            if (f0.this.W != null) {
                f0.this.W.onOrientationChanged(d2, com.ironsource.services.a.g(f0.this.getContext()));
            }
        }

        @JavascriptInterface
        public void setStoreSearchKeys(String str) {
            Logger.i(f0.this.f11301b, "setStoreSearchKeys(" + str + ")");
            com.ironsource.sdk.utils.b.e().e(str);
        }

        @JavascriptInterface
        public void setTouchListener(String str) {
            Logger.i(f0.this.f11301b, "removeCloseEventHandler(" + str + ")");
            f0.this.c(new d0());
        }

        @JavascriptInterface
        public void setUserData(String str) {
            Logger.i(f0.this.f11301b, "setUserData(" + str + ")");
            com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
            if (!fVar.a(a.h.W)) {
                f0.this.a(str, false, a.c.H, (String) null);
                return;
            }
            if (!fVar.a("value")) {
                f0.this.a(str, false, a.c.I, (String) null);
                return;
            }
            String d2 = fVar.d(a.h.W);
            String d3 = fVar.d("value");
            com.ironsource.sdk.utils.b.e().a(d2, d3);
            f0.this.j(f0.this.c(f0.this.f(str), f0.this.a(d2, d3, null, null, null, null, null, null, null, false)));
        }

        @JavascriptInterface
        public void setWebviewBackgroundColor(String str) {
            Logger.i(f0.this.f11301b, "setWebviewBackgroundColor(" + str + ")");
            f0.this.setWebviewBackground(str);
        }
    }

    private interface w {
        void a(String str, d.e eVar, com.ironsource.sdk.data.c cVar);
    }

    static class x {

        /* renamed from: a, reason: collision with root package name */
        String f11437a;

        /* renamed from: b, reason: collision with root package name */
        String f11438b;

        x() {
        }
    }

    public enum y {
        Display,
        Gone
    }

    private class z implements View.OnTouchListener {

        class a extends CountDownTimer {
            a(long j2, long j3) {
                super(j2, j3);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                Logger.i(f0.this.f11301b, "Close Event Timer Finish");
                if (f0.this.f11310k) {
                    f0.this.f11310k = false;
                } else {
                    f0.this.c(a.h.f11161i);
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
                Logger.i(f0.this.f11301b, "Close Event Timer Tick " + j2);
            }
        }

        private z() {
        }

        /* synthetic */ z(f0 f0Var, j jVar) {
            this();
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                String str = f0.this.f11301b;
                StringBuilder sb = new StringBuilder("X:");
                int i2 = (int) x;
                sb.append(i2);
                sb.append(" Y:");
                int i3 = (int) y;
                sb.append(i3);
                Logger.i(str, sb.toString());
                int o2 = com.ironsource.services.a.o();
                int h2 = com.ironsource.services.a.h();
                Logger.i(f0.this.f11301b, "Width:" + o2 + " Height:" + h2);
                int dpToPx = SDKUtils.dpToPx((long) f0.this.f11313n);
                int dpToPx2 = SDKUtils.dpToPx((long) f0.this.f11314o);
                if (a.e.f11123b.equalsIgnoreCase(f0.this.f11315p)) {
                    i2 = o2 - i2;
                } else if (!a.e.f11124c.equalsIgnoreCase(f0.this.f11315p)) {
                    if (a.e.f11125d.equalsIgnoreCase(f0.this.f11315p)) {
                        i2 = o2 - i2;
                    } else if (!a.e.f11126e.equalsIgnoreCase(f0.this.f11315p)) {
                        i2 = 0;
                        i3 = 0;
                    }
                    i3 = h2 - i3;
                }
                if (i2 <= dpToPx && i3 <= dpToPx2) {
                    f0.this.f11310k = false;
                    if (f0.this.f11311l != null) {
                        f0.this.f11311l.cancel();
                    }
                    f0.this.f11311l = new a(2000L, 500L).start();
                }
            }
            return false;
        }
    }

    public f0(Context context, com.ironsource.sdk.controller.o oVar, com.ironsource.sdk.controller.e eVar, com.ironsource.sdk.controller.i iVar, com.ironsource.environment.thread.b bVar, int i2, com.ironsource.sdk.precache.e eVar2, String str, r.a aVar, r.b bVar2, String str2, String str3) throws Throwable {
        super(context);
        this.f11301b = "f0";
        this.f11302c = IronSourceConstants.IRONSOURCE_CONFIG_NAME;
        this.f11303d = "We're sorry, some error occurred. we will investigate it";
        this.f11313n = 50;
        this.f11314o = 50;
        this.f11315p = a.e.f11123b;
        j jVar = null;
        this.B = null;
        this.G = new Object();
        this.H = false;
        Logger.i("f0", "C'tor");
        this.V = eVar;
        this.Q = iVar;
        this.f11300a = bVar;
        this.I = oVar;
        e(context);
        this.C = str;
        this.F = new com.ironsource.sdk.data.b();
        this.S = new JSONObject();
        this.f11307h = eVar2;
        eVar2.a(this);
        this.T = aVar;
        this.U = bVar2;
        this.D = new com.ironsource.sdk.controller.j(SDKUtils.getNetworkConfiguration(), this.C, SDKUtils.getControllerUrl(), eVar2);
        s sVar = new s(this, jVar);
        this.f11316q = sVar;
        setWebViewClient(new a0(this, jVar));
        setWebChromeClient(sVar);
        com.ironsource.sdk.utils.e.a(this);
        h();
        setDownloadListener(this);
        this.R = c(context);
        b(context);
        setDebugMode(i2);
        this.f11304e = str2;
        this.f11305f = str3;
    }

    private x a(d.e eVar, com.ironsource.sdk.data.c cVar) {
        x xVar = new x();
        if (eVar == d.e.RewardedVideo || eVar == d.e.Interstitial || eVar == d.e.OfferWall || eVar == d.e.Banner) {
            HashMap hashMap = new HashMap();
            hashMap.put("applicationKey", this.f11304e);
            if (!TextUtils.isEmpty(this.f11305f)) {
                hashMap.put("applicationUserId", this.f11305f);
            }
            if (cVar != null) {
                if (cVar.g() != null) {
                    hashMap.putAll(cVar.g());
                    hashMap.put(a.h.y0, String.valueOf(com.ironsource.sdk.service.a.f11943a.c(cVar.h())));
                }
                hashMap.put("demandSourceName", cVar.f());
                hashMap.put("demandSourceId", cVar.h());
            }
            Map<String, String> b2 = b(eVar);
            if (b2 != null) {
                hashMap.putAll(b2);
            }
            String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
            a.g a2 = a.g.a(eVar);
            String a3 = a(a2.f11151a, flatMapToJsonAsString, a2.f11152b, a2.f11153c);
            xVar.f11437a = a2.f11151a;
            xVar.f11438b = a3;
        } else if (eVar == d.e.OfferWallCredits) {
            String a4 = a(a.g.D, a(a.h.f11165m, a.h.a0, "applicationKey", this.f11304e, "applicationUserId", this.f11305f, null, null, null, false), "null", a.g.g0);
            xVar.f11437a = a.g.D;
            xVar.f11438b = a4;
        }
        return xVar;
    }

    private String a(d.e eVar, JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("sessionDepth", Integer.toString(jSONObject.optInt("sessionDepth")));
        String optString = jSONObject.optString("demandSourceName");
        String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(jSONObject);
        com.ironsource.sdk.data.c a2 = this.I.a(eVar, fetchDemandSourceId);
        if (a2 != null) {
            if (a2.g() != null) {
                hashMap.putAll(a2.g());
            }
            if (!TextUtils.isEmpty(optString)) {
                hashMap.put("demandSourceName", optString);
            }
            if (!TextUtils.isEmpty(fetchDemandSourceId)) {
                hashMap.put("demandSourceId", fetchDemandSourceId);
            }
        }
        Map<String, String> b2 = b(eVar);
        if (b2 != null) {
            hashMap.putAll(b2);
        }
        String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
        a.g b3 = a.g.b(eVar);
        return a(b3.f11151a, flatMapToJsonAsString, b3.f11152b, b3.f11153c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, String str2, String str3, String str4) {
        return new u.a(str, str2, str3, str4).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z2) {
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
    public r.a a(d.e eVar) {
        if (eVar == d.e.Interstitial) {
            return this.y;
        }
        if (eVar == d.e.RewardedVideo) {
            return this.x;
        }
        if (eVar == d.e.Banner) {
            return this.A;
        }
        return null;
    }

    private void a(com.ironsource.sdk.data.c cVar, Map<String, String> map) {
        Map<String, String> mergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, cVar.b()});
        this.F.d(cVar.h(), true);
        j(a(a.g.K, SDKUtils.flatMapToJsonAsString(mergeHashMaps), a.g.L, a.g.M));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, d.e eVar, com.ironsource.sdk.data.c cVar) {
        if (n(eVar.toString())) {
            b(new a(eVar, cVar, str));
        }
    }

    private void a(String str, d.e eVar, com.ironsource.sdk.data.c cVar, w wVar) {
        if (TextUtils.isEmpty(str)) {
            wVar.a("Application key are missing", eVar, cVar);
        } else {
            j(a(eVar, cVar).f11438b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (android.text.TextUtils.isEmpty(r1) == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r4, boolean r5, java.lang.String r6, java.lang.String r7) {
        /*
            r3 = this;
            com.ironsource.sdk.data.f r0 = new com.ironsource.sdk.data.f
            r0.<init>(r4)
            java.lang.String r1 = com.ironsource.sdk.controller.f0.f0
            java.lang.String r1 = r0.d(r1)
            java.lang.String r2 = com.ironsource.sdk.controller.f0.g0
            java.lang.String r0 = r0.d(r2)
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
            java.lang.String r4 = r3.c(r1, r4)
            r3.j(r4)
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.f0.a(java.lang.String, boolean, java.lang.String, java.lang.String):void");
    }

    private String b(String str) {
        String str2 = this.C + File.separator;
        return str.contains(str2) ? str.substring(str2.length()) : str;
    }

    private String b(String str, String str2, String str3) {
        return new u.a(str, null, str2, str3).a();
    }

    private Map<String, String> b(d.e eVar) {
        if (eVar == d.e.OfferWall) {
            return this.f11306g;
        }
        return null;
    }

    private com.ironsource.sdk.service.Connectivity.a c(Context context) {
        return new j(SDKUtils.getControllerConfigAsJSONObject(), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(String str, String str2) {
        return new u.a(str, str2).a();
    }

    private void c(JSONObject jSONObject) throws JSONException {
        jSONObject.put(SDKUtils.encodeString("gpi"), com.ironsource.environment.l.d(getContext()));
    }

    private String d(JSONObject jSONObject) {
        com.ironsource.sdk.utils.a b2 = com.ironsource.sdk.utils.a.b(getContext());
        StringBuilder sb = new StringBuilder();
        String sDKVersion = SDKUtils.getSDKVersion();
        if (!TextUtils.isEmpty(sDKVersion)) {
            sb.append("SDKVersion=");
            sb.append(sDKVersion);
            sb.append(a.i.f11174c);
        }
        String e2 = b2.e();
        if (!TextUtils.isEmpty(e2)) {
            sb.append("deviceOs=");
            sb.append(e2);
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
                    String jSONObject2 = new JSONObject(jSONObject, new String[]{a.i.Y, "applicationKey"}).toString();
                    if (!TextUtils.isEmpty(jSONObject2)) {
                        sb.append(a.i.f11174c);
                        sb.append(a.i.M);
                        sb.append(a.i.f11173b);
                        sb.append(jSONObject2);
                    }
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
            }
            sb.append("&debug=");
            sb.append(getDebugMode());
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        evaluateJavascript(str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] d(Context context) {
        boolean z2;
        com.ironsource.sdk.utils.a b2 = com.ironsource.sdk.utils.a.b(context);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appOrientation", "none");
            jSONObject.put(a.i.z, SDKUtils.translateDeviceOrientation(com.ironsource.services.a.m(context)));
            String d2 = b2.d();
            if (d2 != null) {
                jSONObject.put(SDKUtils.encodeString("deviceOEM"), SDKUtils.encodeString(d2));
            }
            String c2 = b2.c();
            if (c2 != null) {
                jSONObject.put(SDKUtils.encodeString("deviceModel"), SDKUtils.encodeString(c2));
                z2 = false;
            } else {
                z2 = true;
            }
            try {
                SDKUtils.loadGoogleAdvertiserInfo(context);
                String advertiserId = SDKUtils.getAdvertiserId();
                if (!TextUtils.isEmpty(advertiserId)) {
                    Logger.i(this.f11301b, "add AID");
                    jSONObject.put(com.ironsource.environment.n.n0, SDKUtils.encodeString(advertiserId));
                }
                String limitAdTracking = SDKUtils.getLimitAdTracking();
                if (!TextUtils.isEmpty(limitAdTracking)) {
                    Logger.i(this.f11301b, "add LAT");
                    jSONObject.put("isLimitAdTrackingEnabled", Boolean.parseBoolean(limitAdTracking));
                }
                String e2 = b2.e();
                if (e2 != null) {
                    jSONObject.put(SDKUtils.encodeString("deviceOs"), SDKUtils.encodeString(e2));
                } else {
                    z2 = true;
                }
                String f2 = b2.f();
                if (f2 != null) {
                    jSONObject.put(SDKUtils.encodeString("deviceOSVersion"), f2.replaceAll("[^0-9/.]", ""));
                } else {
                    z2 = true;
                }
                String f3 = b2.f();
                if (f3 != null) {
                    jSONObject.put(SDKUtils.encodeString("deviceOSVersionFull"), SDKUtils.encodeString(f3));
                }
                String valueOf = String.valueOf(b2.a());
                if (valueOf != null) {
                    jSONObject.put(SDKUtils.encodeString("deviceApiLevel"), valueOf);
                } else {
                    z2 = true;
                }
                jSONObject.put(com.ironsource.environment.globaldata.a.V, String.valueOf(d.a.a()));
                String sDKVersion = SDKUtils.getSDKVersion();
                if (sDKVersion != null) {
                    jSONObject.put(SDKUtils.encodeString("SDKVersion"), SDKUtils.encodeString(sDKVersion));
                }
                if (b2.b() != null && b2.b().length() > 0) {
                    jSONObject.put(SDKUtils.encodeString("mobileCarrier"), SDKUtils.encodeString(b2.b()));
                }
                String b3 = com.ironsource.network.c.b(context);
                if (b3.equals("none")) {
                    z2 = true;
                } else {
                    jSONObject.put(SDKUtils.encodeString("connectionType"), SDKUtils.encodeString(b3));
                }
                if (Build.VERSION.SDK_INT >= 23) {
                    jSONObject.put(SDKUtils.encodeString("hasVPN"), com.ironsource.network.c.d(context));
                }
                jSONObject.put("uxt", IronSourceStorageUtils.isUxt());
                String language = context.getResources().getConfiguration().locale.getLanguage();
                if (!TextUtils.isEmpty(language)) {
                    jSONObject.put(SDKUtils.encodeString("deviceLanguage"), SDKUtils.encodeString(language.toUpperCase()));
                }
                if (SDKUtils.isExternalStorageAvailable()) {
                    jSONObject.put(SDKUtils.encodeString("diskFreeSize"), SDKUtils.encodeString(String.valueOf(com.ironsource.services.a.d(this.C))));
                } else {
                    z2 = true;
                }
                String valueOf2 = String.valueOf(com.ironsource.services.a.o());
                if (TextUtils.isEmpty(valueOf2)) {
                    z2 = true;
                } else {
                    jSONObject.put(SDKUtils.encodeString(a.i.F) + a.i.f11175d + SDKUtils.encodeString("width") + a.i.f11176e, SDKUtils.encodeString(valueOf2));
                }
                jSONObject.put(SDKUtils.encodeString(a.i.F) + a.i.f11175d + SDKUtils.encodeString("height") + a.i.f11176e, SDKUtils.encodeString(String.valueOf(com.ironsource.services.a.h())));
                String g2 = com.ironsource.environment.c.g(getContext());
                if (!TextUtils.isEmpty(g2)) {
                    jSONObject.put(SDKUtils.encodeString("bundleId"), SDKUtils.encodeString(g2));
                }
                String valueOf3 = String.valueOf(com.ironsource.services.a.g());
                if (!TextUtils.isEmpty(valueOf3)) {
                    jSONObject.put(SDKUtils.encodeString("deviceScreenScale"), SDKUtils.encodeString(valueOf3));
                }
                String valueOf4 = String.valueOf(com.ironsource.services.a.s());
                if (!TextUtils.isEmpty(valueOf4)) {
                    jSONObject.put(SDKUtils.encodeString("unLocked"), SDKUtils.encodeString(valueOf4));
                }
                jSONObject.put(SDKUtils.encodeString("deviceVolume"), com.ironsource.sdk.utils.a.b(context).a(context));
                jSONObject.put(SDKUtils.encodeString("batteryLevel"), com.ironsource.services.a.h(context));
                jSONObject.put(SDKUtils.encodeString("mcc"), com.ironsource.network.b.b(context));
                jSONObject.put(SDKUtils.encodeString("mnc"), com.ironsource.network.b.c(context));
                jSONObject.put(SDKUtils.encodeString("phoneType"), com.ironsource.network.b.e(context));
                jSONObject.put(SDKUtils.encodeString("simOperator"), SDKUtils.encodeString(com.ironsource.network.b.f(context)));
                jSONObject.put(SDKUtils.encodeString("lastUpdateTime"), com.ironsource.environment.c.f(context));
                jSONObject.put(SDKUtils.encodeString("firstInstallTime"), com.ironsource.environment.c.d(context));
                jSONObject.put(SDKUtils.encodeString("appVersion"), SDKUtils.encodeString(com.ironsource.environment.c.b(context)));
                String e3 = com.ironsource.environment.c.e(context);
                if (!TextUtils.isEmpty(e3)) {
                    jSONObject.put(SDKUtils.encodeString("installerPackageName"), SDKUtils.encodeString(e3));
                }
                c(jSONObject);
                jSONObject.put(SDKUtils.encodeString(a.i.o0), com.ironsource.services.a.A(context));
            } catch (JSONException e4) {
                e = e4;
                e.printStackTrace();
                return new Object[]{jSONObject.toString(), Boolean.valueOf(z2)};
            }
        } catch (JSONException e5) {
            e = e5;
            z2 = false;
        }
        return new Object[]{jSONObject.toString(), Boolean.valueOf(z2)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] d(String str, String str2) {
        boolean z2;
        JSONObject jSONObject = new JSONObject();
        Map<String, String> map = null;
        if (TextUtils.isEmpty(str)) {
            z2 = true;
        } else {
            d.e h2 = h(str);
            if (h2 == d.e.OfferWall) {
                map = this.f11306g;
            } else {
                com.ironsource.sdk.data.c a2 = this.I.a(h2, str2);
                if (a2 != null) {
                    map = a2.g();
                    map.put("demandSourceName", a2.f());
                    map.put("demandSourceId", a2.h());
                }
            }
            try {
                jSONObject.put(a.h.f11165m, str);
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
        if (!TextUtils.isEmpty(this.f11305f)) {
            try {
                jSONObject.put(SDKUtils.encodeString("applicationUserId"), SDKUtils.encodeString(this.f11305f));
            } catch (JSONException e4) {
                e4.printStackTrace();
            }
        }
        if (TextUtils.isEmpty(this.f11304e)) {
            z2 = true;
        } else {
            try {
                jSONObject.put(SDKUtils.encodeString("applicationKey"), SDKUtils.encodeString(this.f11304e));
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
    public String e(String str) {
        return new com.ironsource.sdk.data.f(str).d(g0);
    }

    private void e(Context context) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.u = new FrameLayout(context);
        this.f11318s = new FrameLayout(context);
        this.f11318s.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f11318s.setVisibility(8);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(this);
        this.u.addView(this.f11318s, layoutParams);
        this.u.addView(frameLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String f(String str) {
        return new com.ironsource.sdk.data.f(str).d(f0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Context context) {
        try {
            com.ironsource.sdk.service.Connectivity.a aVar = this.R;
            if (aVar == null) {
                return;
            }
            aVar.b(context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(String str, String str2) {
        String d2 = new com.ironsource.sdk.data.f(str2).d("errMsg");
        if (TextUtils.isEmpty(d2)) {
            return;
        }
        c(new f(str, d2));
    }

    private String g(String str) {
        return new u.a(str).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        q.g gVar = this.W;
        if (gVar != null) {
            gVar.onCloseRequested();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Context context) {
        try {
            com.ironsource.sdk.service.Connectivity.a aVar = this.R;
            if (aVar == null) {
                return;
            }
            aVar.c(context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private WebView getWebview() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d.e h(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        d.e eVar = d.e.Interstitial;
        if (str.equalsIgnoreCase(eVar.toString())) {
            return eVar;
        }
        d.e eVar2 = d.e.RewardedVideo;
        if (str.equalsIgnoreCase(eVar2.toString())) {
            return eVar2;
        }
        d.e eVar3 = d.e.OfferWall;
        if (str.equalsIgnoreCase(eVar3.toString())) {
            return eVar3;
        }
        d.e eVar4 = d.e.Banner;
        if (str.equalsIgnoreCase(eVar4.toString())) {
            return eVar4;
        }
        return null;
    }

    private void h() {
        com.ironsource.sdk.controller.a0 a0Var = new com.ironsource.sdk.controller.a0(com.ironsource.sdk.controller.a0.a());
        addJavascriptInterface(a(a0Var), "Android");
        addJavascriptInterface(b(a0Var), com.ironsource.sdk.constants.a.f11057f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = (getDebugMode() != d.EnumC0244d.MODE_0.a() && (getDebugMode() < d.EnumC0244d.MODE_1.a() || getDebugMode() > d.EnumC0244d.MODE_3.a())) ? "empty" : "console.log(\"JS exeption: \" + JSON.stringify(e));";
        StringBuilder sb = new StringBuilder();
        sb.append("try{");
        sb.append(str);
        sb.append("}catch(e){");
        sb.append(str2);
        sb.append("}");
        String str3 = "javascript:" + sb.toString();
        Logger.i(this.f11301b, str3);
        c(new b(sb, str3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(String str) {
        try {
            Logger.i(this.f11301b, "load(): " + str);
            loadUrl(str);
        } catch (Throwable th) {
            Logger.e(this.f11301b, "WebViewController::load: " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n(String str) {
        boolean z2 = false;
        if (TextUtils.isEmpty(str)) {
            Logger.d(this.f11301b, "Trying to trigger a listener - no product was found");
            return false;
        }
        if (!str.equalsIgnoreCase(d.e.Interstitial.toString()) ? !str.equalsIgnoreCase(d.e.RewardedVideo.toString()) ? !str.equalsIgnoreCase(d.e.Banner.toString()) ? (str.equalsIgnoreCase(d.e.OfferWall.toString()) || str.equalsIgnoreCase(d.e.OfferWallCredits.toString())) && this.z != null : this.A != null : this.x != null : this.y != null) {
            z2 = true;
        }
        if (!z2) {
            Logger.d(this.f11301b, "Trying to trigger a listener - no listener was found for product " + str);
        }
        return z2;
    }

    private void r() {
        WebView.setWebContentsDebuggingEnabled(true);
    }

    private void setMediaPlaybackJellyBean(WebSettings webSettings) {
        webSettings.setMediaPlaybackRequiresUserGesture(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWebDebuggingEnabled(JSONObject jSONObject) {
        if (jSONObject.optBoolean("inspectWebview")) {
            r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWebviewBackground(String str) {
        WebView webView;
        com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f(str);
        String d2 = fVar.d("color");
        String d3 = fVar.d("adViewId");
        int parseColor = !a.h.T.equalsIgnoreCase(d2) ? Color.parseColor(d2) : 0;
        if (d3 != null) {
            webView = com.ironsource.sdk.WPAD.e.a().a(d3).getPresentingView();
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

    com.ironsource.sdk.controller.m a(com.ironsource.sdk.controller.a0 a0Var) {
        return new com.ironsource.sdk.controller.m(new com.ironsource.sdk.controller.h(new v()), a0Var);
    }

    public void a(int i2) {
        b(i2);
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(Activity activity) {
        this.V.a(activity);
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(Context context) {
        a(new h(context));
    }

    public void a(c0 c0Var) {
        this.L = c0Var;
    }

    public void a(com.ironsource.sdk.controller.c cVar) {
        this.N = cVar;
        cVar.a(getControllerDelegate());
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(l.c cVar, r.a aVar) {
        j(a(cVar.e(), cVar.h(), a.g.Z, a.g.Z));
    }

    public void a(com.ironsource.sdk.controller.p pVar) {
        this.M = pVar;
    }

    public void a(com.ironsource.sdk.controller.q qVar) {
        this.O = qVar;
    }

    public void a(com.ironsource.sdk.controller.x xVar) {
        this.J = xVar;
    }

    public void a(com.ironsource.sdk.controller.y yVar) {
        this.K = yVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0069, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.ironsource.sdk.data.b r11) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.f0.a(com.ironsource.sdk.data.b):void");
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(com.ironsource.sdk.data.c cVar) {
        Map<String, String> b2 = cVar.b();
        if (b2 != null) {
            j(a(a.g.Y, SDKUtils.flatMapToJsonAsString(b2), a.g.V, a.g.W));
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(com.ironsource.sdk.data.c cVar, Map<String, String> map, r.b bVar) {
        Map<String, String> mergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, cVar.b()});
        if (map != null) {
            j(a(a.g.T, SDKUtils.flatMapToJsonAsString(mergeHashMaps), a.g.U, a.g.X));
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(com.ironsource.sdk.data.c cVar, Map<String, String> map, r.c cVar2) {
        j(a(d.e.Interstitial, new JSONObject(SDKUtils.mergeHashMaps(new Map[]{map, cVar.b()}))));
    }

    void a(d.e eVar, String str) {
        b(new i(eVar, str));
    }

    @Override // com.ironsource.sdk.precache.g
    public void a(com.ironsource.sdk.fileSystem.d dVar) {
        if (dVar.getName().contains(com.ironsource.sdk.constants.a.f11058g)) {
            this.D.a(new c());
        } else {
            a(dVar.getName(), dVar.getParent());
        }
    }

    @Override // com.ironsource.sdk.precache.g
    public void a(com.ironsource.sdk.fileSystem.d dVar, com.ironsource.sdk.data.e eVar) {
        if (dVar.getName().contains(com.ironsource.sdk.constants.a.f11058g)) {
            this.D.a(new d(), new e(eVar));
        } else {
            a(dVar.getName(), dVar.getParent(), eVar.b());
        }
    }

    void a(Runnable runnable) {
        com.ironsource.environment.thread.b bVar = this.f11300a;
        if (bVar != null) {
            bVar.a(runnable);
        }
    }

    public void a(String str, String str2) {
        try {
            j(c(a.g.f11146o, a(a.h.f11154b, str, "path", b(str2), null, null, null, null, null, false)));
        } catch (Exception e2) {
            a(str, str2, e2.getMessage());
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, com.ironsource.sdk.data.c cVar, r.b bVar) {
        this.f11304e = str;
        this.f11305f = str2;
        this.A = bVar;
        a(str, d.e.Banner, cVar, new r());
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, com.ironsource.sdk.data.c cVar, r.c cVar2) {
        this.f11304e = str;
        this.f11305f = str2;
        this.y = cVar2;
        this.F.g(str);
        this.F.h(this.f11305f);
        a(this.f11304e, d.e.Interstitial, cVar, new o());
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, com.ironsource.sdk.data.c cVar, r.d dVar) {
        this.f11304e = str;
        this.f11305f = str2;
        this.x = dVar;
        this.F.i(str);
        this.F.j(str2);
        a(str, d.e.RewardedVideo, cVar, new n());
    }

    public void a(String str, String str2, String str3) {
        try {
            j(c(a.g.f11147p, a(a.h.f11154b, str, "path", b(str2), "errMsg", str3, null, null, null, false)));
        } catch (Exception unused) {
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, Map<String, String> map, q.e eVar) {
        this.f11304e = str;
        this.f11305f = str2;
        this.f11306g = map;
        this.z = eVar;
        this.F.b(map);
        this.F.b(true);
        if (TextUtils.isEmpty(str2)) {
            a("UserId missing", d.e.OfferWall, (com.ironsource.sdk.data.c) null);
        } else {
            a(this.f11304e, d.e.OfferWall, (com.ironsource.sdk.data.c) null, new p());
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, q.e eVar) {
        this.f11304e = str;
        this.f11305f = str2;
        this.z = eVar;
        if (TextUtils.isEmpty(str2)) {
            a("UserId missing", d.e.OfferWallCredits, (com.ironsource.sdk.data.c) null);
        } else {
            a(this.f11304e, d.e.OfferWallCredits, (com.ironsource.sdk.data.c) null, new q());
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, r.c cVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("demandSourceName", str);
        String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
        this.F.d(str, true);
        j(a(a.g.K, flatMapToJsonAsString, a.g.L, a.g.M));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(Map<String, String> map, q.e eVar) {
        this.f11306g = map;
        j(b(a.g.C, a.g.E, a.g.F));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(JSONObject jSONObject) {
        j(c(a.g.j0, jSONObject != null ? jSONObject.toString() : null));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(JSONObject jSONObject, r.b bVar) {
        j(a(a.g.T, jSONObject.toString(), a.g.U, a.g.X));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(JSONObject jSONObject, r.c cVar) {
        j(a(d.e.Interstitial, jSONObject));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(JSONObject jSONObject, r.d dVar) {
        j(a(d.e.RewardedVideo, jSONObject));
    }

    public void a(boolean z2, String str) {
        j(c(a.g.a0, a(a.h.K, str, null, null, null, null, null, null, a.h.f11167o, z2)));
    }

    @Override // com.ironsource.sdk.controller.r
    public boolean a(String str) {
        com.ironsource.sdk.data.c a2 = this.I.a(d.e.Interstitial, str);
        return a2 != null && a2.d();
    }

    com.ironsource.sdk.controller.z b(com.ironsource.sdk.controller.a0 a0Var) {
        return new com.ironsource.sdk.controller.z(a0Var);
    }

    @Override // com.ironsource.sdk.controller.r
    public void b() {
        j(g(a.g.f11150s));
    }

    public void b(int i2) {
        if (!this.D.m()) {
            Logger.i(this.f11301b, "load(): Mobile Controller HTML Does not exist");
            return;
        }
        JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
        String d2 = d(controllerConfigAsJSONObject);
        Map<String, String> initSDKParams = SDKUtils.getInitSDKParams();
        if (initSDKParams != null && initSDKParams.containsKey("sessionid")) {
            d2 = String.format("%s&sessionid=%s", d2, initSDKParams.get("sessionid"));
        }
        this.f11300a.c(new l(controllerConfigAsJSONObject, this.D.g().toURI().toString() + "?" + d2));
        this.f11312m = new m(50000L, 1000L, i2).start();
    }

    @Override // com.ironsource.sdk.controller.r
    public void b(Context context) {
        a(new g(context));
    }

    @Override // com.ironsource.sdk.controller.r
    public void b(com.ironsource.sdk.data.c cVar, Map<String, String> map, r.c cVar2) {
        a(cVar, map);
    }

    void b(Runnable runnable) {
        com.ironsource.environment.thread.b bVar = this.f11300a;
        if (bVar != null) {
            bVar.b(runnable);
        }
    }

    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = a.c.B;
        }
        String str3 = str2;
        if (TextUtils.isEmpty(str)) {
            str = a.c.A;
        }
        j(c(a.g.f0, a("errMsg", str, "url", str3, null, null, null, null, null, false)));
    }

    @Override // com.ironsource.sdk.controller.r
    public void b(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.S = jSONObject;
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void c() {
        a(this.F);
    }

    void c(Runnable runnable) {
        com.ironsource.environment.thread.b bVar = this.f11300a;
        if (bVar != null) {
            bVar.c(runnable);
        }
    }

    public void c(String str) {
        if (str.equals(a.h.f11161i)) {
            g();
        }
        j(c(a.g.y, a(a.h.f11160h, str, null, null, null, null, null, null, null, false)));
    }

    @Override // com.ironsource.sdk.controller.r
    public void d() {
        j(g(a.g.t));
    }

    @Override // android.webkit.WebView, com.ironsource.sdk.controller.r
    public void destroy() {
        super.destroy();
        com.ironsource.sdk.precache.e eVar = this.f11307h;
        if (eVar != null) {
            eVar.d();
        }
        com.ironsource.sdk.service.Connectivity.a aVar = this.R;
        if (aVar != null) {
            aVar.b();
        }
        CountDownTimer countDownTimer = this.f11312m;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void e() {
        this.D.a(new com.ironsource.sdk.Events.a());
        if (this.D.k()) {
            a(1);
        }
    }

    public void e(String str, String str2) {
        j(c(a.g.b0, a(a.h.f11168p, str2, a.h.f11165m, str, null, null, null, null, null, false)));
    }

    public void e(JSONObject jSONObject) {
        Logger.i(this.f11301b, "device connection info changed: " + jSONObject.toString());
        j(c(a.g.x, a(a.i.g0, jSONObject.toString(), null, null, null, null, null, null, null, false)));
    }

    public h0 getControllerDelegate() {
        if (this.P == null) {
            this.P = new k();
        }
        return this.P;
    }

    public Context getCurrentActivityContext() {
        return this.V.a();
    }

    public int getDebugMode() {
        return b0;
    }

    public FrameLayout getLayout() {
        return this.u;
    }

    public String getOrientationState() {
        return this.w;
    }

    public com.ironsource.sdk.data.b getSavedState() {
        return this.F;
    }

    public y getState() {
        return this.v;
    }

    @Override // com.ironsource.sdk.controller.r
    public d.c getType() {
        return d.c.Web;
    }

    public void i() {
        if (this.f11309j == null) {
            return;
        }
        g();
        d.e b2 = this.f11309j.b();
        String a2 = this.f11309j.a();
        if (n(b2.toString())) {
            a(b2, a2);
        }
    }

    public boolean i(String str) {
        List<String> d2 = com.ironsource.sdk.utils.b.e().d();
        if (d2 == null) {
            return false;
        }
        try {
            if (d2.isEmpty()) {
                return false;
            }
            Iterator<String> it = d2.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    com.ironsource.environment.o.a(getCurrentActivityContext(), str);
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public void j() {
        this.f11316q.onHideCustomView();
    }

    public void k(String str) {
        j(c(a.g.v, a(a.h.f11160h, str, null, null, null, null, null, null, null, false)));
    }

    public boolean k() {
        return this.f11317r != null;
    }

    public void l() {
        j(g(a.g.e0));
    }

    public void m() {
        j(g(a.g.G));
    }

    public void m(String str) {
        Logger.i(this.f11301b, "device status changed, connection type " + str);
        com.ironsource.sdk.Events.d.a(str);
        j(c(a.g.w, a("connectionType", str, null, null, null, null, null, null, null, false)));
    }

    public void n() {
        try {
            onPause();
        } catch (Throwable th) {
            Logger.i(this.f11301b, "WebViewController: onPause() - " + th);
        }
    }

    public void o() {
        this.E = null;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
        Logger.i(this.f11301b, str + " " + str4);
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        q.g gVar;
        if (i2 == 4 && (gVar = this.W) != null && gVar.onBackButtonPressed()) {
            return true;
        }
        return super.onKeyDown(i2, keyEvent);
    }

    public void p() {
        this.W = null;
    }

    public void q() {
        try {
            onResume();
        } catch (Throwable th) {
            Logger.i(this.f11301b, "WebViewController: onResume() - " + th);
        }
    }

    @Override // android.webkit.WebView
    public WebBackForwardList saveState(Bundle bundle) {
        return super.saveState(bundle);
    }

    public void setDebugMode(int i2) {
        b0 = i2;
    }

    public void setOnWebViewControllerChangeListener(q.g gVar) {
        this.W = gVar;
    }

    public void setOrientationState(String str) {
        this.w = str;
    }

    public void setState(y yVar) {
        this.v = yVar;
    }

    public void setVideoEventsListener(d0 d0Var) {
        this.E = d0Var;
    }
}
