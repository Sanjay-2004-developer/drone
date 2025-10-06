package sg.bigo.ads.core.landing;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.TextView;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.core.BaseAdActivityImpl;
import sg.bigo.ads.api.core.C9009e;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9136u;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.p509h.AbstractC9305d;
import sg.bigo.ads.core.p509h.C9304c;
import sg.bigo.ads.core.p509h.C9306e;

/* loaded from: classes4.dex */
public class WebViewActivityImpl extends BaseAdActivityImpl implements View.OnClickListener {

    /* renamed from: a */
    protected TextView f27593a;

    /* renamed from: b */
    protected ProgressBar f27594b;

    /* renamed from: c */
    protected WebView f27595c;

    /* renamed from: d */
    protected String f27596d;

    /* renamed from: e */
    protected long f27597e;

    /* renamed from: f */
    private boolean f27598f;

    /* renamed from: g */
    private boolean f27599g;

    /* renamed from: h */
    private FileChooser f27600h;

    class CustomWebChromeClient extends C9304c {
        private CustomWebChromeClient() {
        }

        /* synthetic */ CustomWebChromeClient(WebViewActivityImpl webViewActivityImpl, byte b2) {
            this();
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i2) {
            super.onProgressChanged(webView, i2);
            if (WebViewActivityImpl.this.f27594b != null) {
                WebViewActivityImpl.this.f27594b.setProgress(i2);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            WebViewActivityImpl.this.m31371c(str);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            if (WebViewActivityImpl.this.f27600h == null) {
                WebViewActivityImpl webViewActivityImpl = WebViewActivityImpl.this;
                webViewActivityImpl.f27600h = new FileChooser(webViewActivityImpl.f26047C);
            }
            FileChooser fileChooser = WebViewActivityImpl.this.f27600h;
            C9080a.m30531a(0, 3, "FileChooser", "onShowFileChooser");
            if (fileChooser.f27592c != null) {
                fileChooser.f27592c.onReceiveValue(null);
            }
            fileChooser.f27592c = valueCallback;
            fileChooser.m31354a(fileChooserParams.getAcceptTypes());
            return true;
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
            if (WebViewActivityImpl.this.f27600h == null) {
                WebViewActivityImpl webViewActivityImpl = WebViewActivityImpl.this;
                webViewActivityImpl.f27600h = new FileChooser(webViewActivityImpl.f26047C);
            }
            WebViewActivityImpl.this.f27600h.openFileChooser(valueCallback, str, str2);
        }
    }

    /* renamed from: sg.bigo.ads.core.landing.WebViewActivityImpl$a */
    class C9308a extends AbstractC9305d {
        private C9308a() {
        }

        /* synthetic */ C9308a(WebViewActivityImpl webViewActivityImpl, byte b2) {
            this();
        }

        /* renamed from: a */
        private void m31372a(WebView webView, String str) {
            onPageFinished(webView, str);
            WebViewActivityImpl.this.m31361c(0);
        }

        /* renamed from: a */
        private boolean m31373a(WebView webView, String str, boolean z) {
            boolean z2;
            if (WebViewActivityImpl.this.f27598f) {
                return true;
            }
            C9080a.m30531a(0, 3, "WebView", "shouldOverrideUrlLoading url= ".concat(String.valueOf(str)));
            if (C9309a.m31380a(str)) {
                boolean m31374a = m31374a(str);
                if (m31374a && z) {
                    m31372a(webView, str);
                }
                return m31374a;
            }
            if (str.startsWith("intent://")) {
                try {
                    Intent parseUri = Intent.parseUri(str, 1);
                    Uri data = parseUri.getData();
                    if (data != null && WebViewActivityImpl.this.m31356a(data)) {
                        if (z) {
                            m31372a(webView, str);
                        }
                        return true;
                    }
                    parseUri.addCategory("android.intent.category.BROWSABLE");
                    parseUri.setComponent(null);
                    parseUri.setSelector(null);
                    if (WebViewActivityImpl.this.f26047C.startActivityIfNeeded(parseUri, -1)) {
                        if (z) {
                            m31372a(webView, str);
                        }
                        return true;
                    }
                    C9080a.m30535b("WebView", "queryIntentActivities: null");
                    String stringExtra = parseUri.getStringExtra("browser_fallback_url");
                    if (!TextUtils.isEmpty(stringExtra)) {
                        if (C9309a.m31380a(stringExtra)) {
                            z2 = m31374a(stringExtra);
                            if (z2 && z) {
                                m31372a(webView, stringExtra);
                            }
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            webView.loadUrl(stringExtra);
                        }
                        return true;
                    }
                } catch (Exception e2) {
                    C9080a.m30532a(0, "WebView", "shouldOverrideUrlLoading: " + e2.getMessage());
                }
            } else if (!URLUtil.isValidUrl(str)) {
                if (WebViewActivityImpl.this.m31364d(str) && z) {
                    m31372a(webView, str);
                }
                return true;
            }
            String mo30952b = WebViewActivityImpl.this.mo30952b(str);
            if (str.equals(mo30952b)) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            webView.loadUrl(mo30952b);
            return true;
        }

        /* renamed from: a */
        private boolean m31374a(String str) {
            C9009e c9009e = new C9009e();
            boolean m31378a = C9309a.m31378a(Uri.parse(str), WebViewActivityImpl.this.f26047C, c9009e);
            WebViewActivityImpl.this.mo30951a(c9009e);
            return m31378a;
        }

        @Override // sg.bigo.ads.core.p509h.AbstractC9305d
        /* renamed from: a */
        public final void mo29866a(RenderProcessGoneDetail renderProcessGoneDetail) {
            C9252a.m31116a(3002, 10105, "The render process was gone.");
            WebViewActivityImpl.this.m31361c(0);
        }

        @Override // sg.bigo.ads.core.p509h.AbstractC9305d, android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (WebViewActivityImpl.this.f27594b != null) {
                WebViewActivityImpl.this.f27594b.setAlpha(0.0f);
            }
            C9080a.m30531a(0, 3, "WebView", "onPageFinished  ".concat(String.valueOf(str)));
            WebViewActivityImpl.this.mo30949a(str);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            boolean z = false;
            C9080a.m30531a(0, 3, "WebView", "onPageStarted ".concat(String.valueOf(str)));
            if (WebViewActivityImpl.this.f27594b != null) {
                WebViewActivityImpl.this.f27594b.animate().alpha(1.0f).setDuration(100L).setListener(null);
                WebViewActivityImpl.this.f27594b.setProgress(0);
            }
            if (WebViewActivityImpl.this.f27597e < 0) {
                WebViewActivityImpl.this.f27597e = SystemClock.elapsedRealtime();
                z = true;
            }
            WebViewActivityImpl.this.mo30950a(str, z);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, int i2, String str, String str2) {
            super.onReceivedError(webView, i2, str, str2);
            C9080a.m30535b("WebView", "onReceivedError: " + i2 + " " + str);
            WebViewActivityImpl.this.mo30947a(i2, str, str2);
        }

        @Override // sg.bigo.ads.core.p509h.AbstractC9305d, android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame()) {
                onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
            }
        }

        @Override // sg.bigo.ads.core.p509h.AbstractC9305d, android.webkit.WebViewClient
        public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest.isForMainFrame()) {
                onReceivedError(webView, webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase(), webResourceRequest.getUrl().toString());
            }
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return m31373a(webView, str, !(WebViewActivityImpl.this.f27597e >= 0 && WebViewActivityImpl.this.f27599g));
        }
    }

    protected WebViewActivityImpl(Activity activity) {
        super(activity);
        this.f27597e = -1L;
        this.f27598f = false;
        this.f27599g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m31356a(Uri uri) {
        C9009e c9009e = new C9009e();
        boolean m31379a = C9309a.m31379a(uri, this.f26047C, c9009e, "");
        if ((c9009e.f26058b == 0 && c9009e.f26059c == 0) ? false : true) {
            mo30951a(c9009e);
        }
        return m31379a;
    }

    /* renamed from: a */
    static /* synthetic */ boolean m31357a(WebViewActivityImpl webViewActivityImpl) {
        webViewActivityImpl.f27599g = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m31361c(int i2) {
        this.f27598f = true;
        mo30954b(i2);
        WebView webView = this.f27595c;
        if (webView != null) {
            webView.stopLoading();
        }
        super.mo30056M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public boolean m31364d(String str) {
        return m31356a(Uri.parse(str));
    }

    /* renamed from: f */
    private void m31367f(int i2) {
        if (this.f27595c == null || !mo30956f()) {
            mo30946a(i2);
        } else {
            this.f27595c.goBack();
        }
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: A */
    public void mo29587A() {
        m30058d(C8922R.layout.bigo_ad_activity_webview);
        Intent intent = this.f26047C.getIntent();
        byte b2 = 0;
        if (intent == null) {
            m31361c(0);
            return;
        }
        String stringExtra = intent.getStringExtra("url");
        this.f27596d = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            C9080a.m30532a(0, "WebView", "url is null.");
            m31361c(0);
            return;
        }
        mo30948a(intent);
        try {
            this.f27594b = (ProgressBar) m30059e(C8922R.id.webview_progress_bar);
            this.f27593a = (TextView) m30059e(C8922R.id.webview_title);
            View e2 = m30059e(C8922R.id.webview_back);
            View e3 = m30059e(C8922R.id.webview_close);
            if (e2 != null) {
                e2.setOnClickListener(this);
            }
            if (e3 != null) {
                e3.setOnClickListener(this);
            }
            WebView mo30945a = mo30945a();
            this.f27595c = mo30945a;
            if (mo30945a != null) {
                mo30945a.setWebViewClient(new C9308a(this, b2));
                this.f27595c.setWebChromeClient(new CustomWebChromeClient(this, b2));
                C9136u.m30810a(this.f27595c, (ViewGroup) m30059e(C8922R.id.webview_container), new ViewGroup.LayoutParams(-1, -1), -1);
                this.f27595c.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.core.landing.WebViewActivityImpl.1
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() != 1) {
                            return false;
                        }
                        WebViewActivityImpl.m31357a(WebViewActivityImpl.this);
                        return false;
                    }
                });
            }
        } catch (RuntimeException unused) {
        }
        mo30953b();
        if (C9132q.m30789a((CharSequence) this.f27596d) || m31364d(this.f27596d)) {
            m31361c(0);
        } else {
            mo30955c();
        }
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: F */
    public final void mo29588F() {
        m31367f(1);
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: G */
    public final void mo29804G() {
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    @Deprecated
    /* renamed from: M */
    public final void mo30056M() {
        mo30946a(0);
    }

    /* renamed from: a */
    protected WebView mo30945a() {
        return C9306e.m31353a(this.f26047C);
    }

    /* renamed from: a */
    protected void mo30946a(int i2) {
        m31361c(i2);
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: a */
    public final void mo30057a(int i2, int i3, Intent intent) {
        String dataString;
        FileChooser fileChooser = this.f27600h;
        if (fileChooser != null) {
            Uri[] uriArr = (i3 != -1 || i2 != 101 || intent == null || intent.getData() == null || (dataString = intent.getDataString()) == null) ? null : new Uri[]{Uri.parse(dataString)};
            if (fileChooser.f27592c != null) {
                fileChooser.f27592c.onReceiveValue(uriArr);
                fileChooser.f27592c = null;
            }
        }
    }

    /* renamed from: a */
    protected void mo30947a(int i2, String str, String str2) {
    }

    /* renamed from: a */
    protected void mo30948a(Intent intent) {
    }

    /* renamed from: a */
    protected void mo30949a(String str) {
    }

    /* renamed from: a */
    protected void mo30950a(String str, boolean z) {
    }

    /* renamed from: a */
    protected void mo30951a(C9009e c9009e) {
    }

    /* renamed from: b */
    protected String mo30952b(String str) {
        return str;
    }

    /* renamed from: b */
    protected void mo30953b() {
    }

    /* renamed from: b */
    protected void mo30954b(int i2) {
    }

    /* renamed from: c */
    protected void mo30955c() {
        WebView webView = this.f27595c;
        if (webView != null) {
            webView.loadUrl(this.f27596d);
        }
    }

    /* renamed from: c */
    protected final void m31371c(String str) {
        TextView textView = this.f27593a;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: d */
    public final void mo29727d() {
        WebView webView = this.f27595c;
        if (webView != null) {
            webView.onResume();
        }
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: d */
    public final void mo29807d(boolean z) {
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: e */
    public final void mo29728e() {
        WebView webView = this.f27595c;
        if (webView != null) {
            webView.onResume();
        }
    }

    /* renamed from: f */
    protected boolean mo30956f() {
        WebView webView = this.f27595c;
        return webView != null && webView.canGoBack();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof String) {
            if (tag.equals(C9116a.m30693a(this.f26047C, C8922R.string.bigo_ad_tag_close, new Object[0]))) {
                mo30946a(3);
            } else if (tag.equals(C9116a.m30693a(this.f26047C, C8922R.string.bigo_ad_tag_back, new Object[0]))) {
                m31367f(2);
            }
        }
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: x */
    public void mo29744x() {
        WebView webView = this.f27595c;
        if (webView != null) {
            webView.destroy();
            this.f27595c = null;
        }
    }
}
