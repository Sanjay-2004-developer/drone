package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7748w;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class BrowserView extends LinearLayout {

    /* renamed from: a */
    private String f21255a;

    /* renamed from: b */
    private ProgressBar f21256b;

    /* renamed from: c */
    private WebView f21257c;

    /* renamed from: d */
    private ToolBar f21258d;

    /* renamed from: e */
    private InterfaceC7756a f21259e;

    /* renamed from: f */
    private CampaignEx f21260f;

    /* renamed from: com.mbridge.msdk.foundation.webview.BrowserView$a */
    public interface InterfaceC7756a {
        /* renamed from: a */
        void mo23976a();

        /* renamed from: a */
        void mo23977a(WebView webView, int i2, String str, String str2);

        /* renamed from: a */
        void mo23978a(WebView webView, String str);

        /* renamed from: a */
        void mo23979a(WebView webView, String str, Bitmap bitmap);

        /* renamed from: b */
        boolean mo23980b(WebView webView, String str);

        /* renamed from: c */
        void mo23981c(WebView webView, String str);
    }

    public BrowserView(Context context, CampaignEx campaignEx) {
        super(context);
        this.f21260f = campaignEx;
        init();
    }

    public BrowserView(Context context) {
        super(context);
        init();
    }

    public BrowserView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public void setListener(InterfaceC7756a interfaceC7756a) {
        this.f21259e = interfaceC7756a;
    }

    public void loadUrl(String str) {
        WebView webView = this.f21257c;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    public void setWebView(WebView webView) {
        this.f21257c = webView;
    }

    public void init() {
        setOrientation(1);
        setGravity(17);
        ProgressBar progressBar = new ProgressBar(getContext());
        this.f21256b = progressBar;
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, 4));
        try {
            if (this.f21257c == null) {
                this.f21257c = m26494a();
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.weight = 1.0f;
            this.f21257c.setLayoutParams(layoutParams);
        } catch (Throwable th) {
            C7712aa.m26196b("BrowserView", "webview is error", th);
        }
        this.f21258d = new ToolBar(getContext());
        this.f21258d.setLayoutParams(new LinearLayout.LayoutParams(-1, C7717af.m26267b(getContext(), 40.0f)));
        this.f21258d.setBackgroundColor(-1);
        addView(this.f21256b);
        WebView webView = this.f21257c;
        if (webView != null) {
            addView(webView);
        }
        addView(this.f21258d);
        this.f21256b.initResource(true);
        this.f21258d.getItem("backward").setEnabled(false);
        this.f21258d.getItem("forward").setEnabled(false);
        this.f21258d.setOnItemClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.foundation.webview.BrowserView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (BrowserView.this.f21257c != null) {
                    BrowserView.this.f21257c.stopLoading();
                }
                String str = (String) view.getTag();
                boolean z = false;
                if (TextUtils.equals(str, "backward")) {
                    BrowserView.this.f21258d.getItem("forward").setEnabled(true);
                    if (BrowserView.this.f21257c != null && BrowserView.this.f21257c.canGoBack()) {
                        BrowserView.this.f21257c.goBack();
                    }
                    View item = BrowserView.this.f21258d.getItem("backward");
                    if (BrowserView.this.f21257c != null && BrowserView.this.f21257c.canGoBack()) {
                        z = true;
                    }
                    item.setEnabled(z);
                    return;
                }
                if (TextUtils.equals(str, "forward")) {
                    BrowserView.this.f21258d.getItem("backward").setEnabled(true);
                    if (BrowserView.this.f21257c != null && BrowserView.this.f21257c.canGoForward()) {
                        BrowserView.this.f21257c.goForward();
                    }
                    View item2 = BrowserView.this.f21258d.getItem("forward");
                    if (BrowserView.this.f21257c != null && BrowserView.this.f21257c.canGoForward()) {
                        z = true;
                    }
                    item2.setEnabled(z);
                    return;
                }
                if (TextUtils.equals(str, "refresh")) {
                    BrowserView.this.f21258d.getItem("backward").setEnabled(BrowserView.this.f21257c != null && BrowserView.this.f21257c.canGoBack());
                    View item3 = BrowserView.this.f21258d.getItem("forward");
                    if (BrowserView.this.f21257c != null && BrowserView.this.f21257c.canGoForward()) {
                        z = true;
                    }
                    item3.setEnabled(z);
                    if (BrowserView.this.f21257c != null) {
                        BrowserView.this.f21257c.loadUrl(BrowserView.this.f21255a);
                        return;
                    }
                    return;
                }
                if (!TextUtils.equals(str, "exits") || BrowserView.this.f21259e == null) {
                    return;
                }
                BrowserView.this.f21259e.mo23976a();
            }
        });
    }

    /* renamed from: a */
    private WebView m26494a() {
        WebChromeClient webChromeClient;
        WebView webView = new WebView(getContext());
        try {
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setAppCacheEnabled(true);
            settings.setAppCacheMaxSize(5242880L);
            settings.setAllowFileAccess(true);
            settings.setBuiltInZoomControls(true);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setDomStorageEnabled(true);
            settings.setSupportZoom(false);
            settings.setSavePassword(false);
            settings.setDatabaseEnabled(true);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    settings.setSafeBrowsingEnabled(false);
                } catch (Throwable th) {
                    C7712aa.m26198d("BrowserView", th.getMessage());
                }
            }
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
            try {
                settings.setMixedContentMode(0);
            } catch (Exception e2) {
                C7712aa.m26198d("BrowserView", e2.getMessage());
            }
            settings.setDatabaseEnabled(true);
            String path = getContext().getDir("database", 0).getPath();
            settings.setDatabasePath(path);
            settings.setGeolocationEnabled(true);
            settings.setGeolocationDatabasePath(path);
            try {
                Method declaredMethod = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", Boolean.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(settings, false);
            } catch (Exception e3) {
                C7712aa.m26198d("BrowserView", e3.getMessage());
            }
        } catch (Throwable th2) {
            C7712aa.m26198d("BrowserView", th2.getMessage());
        }
        webView.setDownloadListener(new MBDownloadListener(this.f21260f));
        webView.setWebViewClient(new WebViewClient() { // from class: com.mbridge.msdk.foundation.webview.BrowserView.2
            @Override // android.webkit.WebViewClient
            public final void onLoadResource(WebView webView2, String str) {
                super.onLoadResource(webView2, str);
                C7712aa.m26195b("BrowserView", "onLoadResource 开始! = " + str);
                if (BrowserView.this.f21259e != null) {
                    BrowserView.this.f21259e.mo23978a(webView2, str);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                C7712aa.m26195b("BrowserView", "开始! = " + str);
                BrowserView.this.f21255a = str;
                if (BrowserView.this.f21259e != null) {
                    BrowserView.this.f21259e.mo23979a(webView2, str, bitmap);
                }
                BrowserView.this.f21256b.setVisible(true);
                BrowserView.this.f21256b.setProgressState(5);
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                C7712aa.m26195b("BrowserView", "js大跳! = " + str);
                BrowserView.this.f21258d.getItem("backward").setEnabled(true);
                BrowserView.this.f21258d.getItem("forward").setEnabled(false);
                if (BrowserView.this.f21259e != null) {
                    return BrowserView.this.f21259e.mo23980b(webView2, str);
                }
                return false;
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView2, String str) {
                if (BrowserView.this.f21259e != null) {
                    BrowserView.this.f21259e.mo23981c(webView2, str);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView2, int i2, String str, String str2) {
                if (BrowserView.this.f21259e != null) {
                    BrowserView.this.f21259e.mo23977a(webView2, i2, str, str2);
                }
            }
        });
        if (C7748w.m26450o() <= 10) {
            webChromeClient = new WebChromeClient() { // from class: com.mbridge.msdk.foundation.webview.BrowserView.3
                @Override // android.webkit.WebChromeClient
                public final boolean onJsAlert(WebView webView2, String str, String str2, JsResult jsResult) {
                    return true;
                }

                @Override // android.webkit.WebChromeClient
                public final boolean onJsConfirm(WebView webView2, String str, String str2, JsResult jsResult) {
                    return true;
                }

                @Override // android.webkit.WebChromeClient
                public final boolean onJsPrompt(WebView webView2, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                    return true;
                }

                @Override // android.webkit.WebChromeClient
                public final void onProgressChanged(WebView webView2, int i2) {
                    if (i2 == 100) {
                        BrowserView.this.f21256b.setProgressState(7);
                        new Handler().postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.webview.BrowserView.3.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                BrowserView.this.f21256b.setVisible(false);
                            }
                        }, 200L);
                    }
                }
            };
        } else {
            webChromeClient = new WebChromeClient() { // from class: com.mbridge.msdk.foundation.webview.BrowserView.4
                @Override // android.webkit.WebChromeClient
                public final void onProgressChanged(WebView webView2, int i2) {
                    if (i2 == 100) {
                        BrowserView.this.f21256b.setProgressState(7);
                        new Handler().postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.webview.BrowserView.4.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                BrowserView.this.f21256b.setVisible(false);
                            }
                        }, 200L);
                    }
                }
            };
        }
        webView.setWebChromeClient(webChromeClient);
        return webView;
    }

    public static final class MBDownloadListener implements DownloadListener {
        private CampaignEx campaignEx;
        private String title;

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
        }

        public MBDownloadListener(CampaignEx campaignEx) {
            this.campaignEx = campaignEx;
        }

        public MBDownloadListener() {
        }

        public final void setTitle(String str) {
            this.title = str;
        }
    }

    public void destroy() {
        WebView webView = this.f21257c;
        if (webView != null) {
            webView.stopLoading();
            this.f21257c.setWebViewClient(null);
            this.f21257c.destroy();
            this.f21257c = null;
            removeAllViews();
        }
    }
}
