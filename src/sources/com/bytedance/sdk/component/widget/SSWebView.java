package com.bytedance.sdk.component.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2536t;
import com.bytedance.sdk.component.widget.p214a.C2547a;
import com.bytedance.sdk.component.widget.p215b.C2549a;
import com.ironsource.sdk.constants.C7198a;
import com.vungle.ads.internal.model.AdPayload;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class SSWebView extends FrameLayout {

    /* renamed from: x */
    private static InterfaceC2545c f8749x;

    /* renamed from: a */
    private C2549a f8750a;

    /* renamed from: b */
    private String f8751b;

    /* renamed from: c */
    private JSONObject f8752c;

    /* renamed from: d */
    private boolean f8753d;

    /* renamed from: e */
    private float f8754e;

    /* renamed from: f */
    private float f8755f;

    /* renamed from: g */
    private long f8756g;

    /* renamed from: h */
    private long f8757h;

    /* renamed from: i */
    private long f8758i;

    /* renamed from: j */
    private boolean f8759j;

    /* renamed from: k */
    private volatile WebView f8760k;

    /* renamed from: l */
    private float f8761l;

    /* renamed from: m */
    private float f8762m;

    /* renamed from: n */
    private float f8763n;

    /* renamed from: o */
    private int f8764o;

    /* renamed from: p */
    private InterfaceC2544b f8765p;

    /* renamed from: q */
    private C2536t f8766q;

    /* renamed from: r */
    private AttributeSet f8767r;

    /* renamed from: s */
    private Context f8768s;

    /* renamed from: t */
    private AtomicBoolean f8769t;

    /* renamed from: u */
    private AtomicBoolean f8770u;

    /* renamed from: v */
    private AtomicBoolean f8771v;

    /* renamed from: w */
    private InterfaceC2546d f8772w;

    /* renamed from: y */
    private long f8773y;

    /* renamed from: z */
    private long f8774z;

    /* renamed from: com.bytedance.sdk.component.widget.SSWebView$b */
    public interface InterfaceC2544b {
    }

    /* renamed from: com.bytedance.sdk.component.widget.SSWebView$c */
    public interface InterfaceC2545c {
        WebView createWebView(Context context, AttributeSet attributeSet, int i2);
    }

    /* renamed from: com.bytedance.sdk.component.widget.SSWebView$d */
    public interface InterfaceC2546d {
        /* renamed from: a */
        void m13605a(boolean z);
    }

    /* renamed from: c */
    private static void m13579c(Context context) {
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public C2549a getMaterialMeta() {
        return this.f8750a;
    }

    public void setMaterialMeta(C2549a c2549a) {
        this.f8750a = c2549a;
    }

    @Override // android.view.View
    public String getTag() {
        return this.f8751b;
    }

    public void setTag(String str) {
        this.f8751b = str;
    }

    public void setLandingPage(boolean z) {
        this.f8753d = z;
    }

    public void setTouchStateListener(InterfaceC2546d interfaceC2546d) {
        this.f8772w = interfaceC2546d;
    }

    public SSWebView(Context context) {
        this(m13574a(context), false);
    }

    public SSWebView(Context context, boolean z) {
        super(m13574a(context));
        this.f8754e = 0.0f;
        this.f8755f = 0.0f;
        this.f8756g = 0L;
        this.f8757h = 0L;
        this.f8758i = 0L;
        this.f8759j = false;
        this.f8761l = 20.0f;
        this.f8763n = 50.0f;
        this.f8769t = new AtomicBoolean();
        this.f8770u = new AtomicBoolean();
        this.f8771v = new AtomicBoolean();
        this.f8768s = context;
        if (z) {
            return;
        }
        try {
            this.f8760k = m13575a((AttributeSet) null, 0);
            m13590b();
        } catch (Throwable unused) {
        }
        m13577b(m13574a(context));
    }

    /* renamed from: c_ */
    public void m13593c_() {
        try {
            this.f8760k = m13575a(this.f8767r, 0);
            m13590b();
            m13577b(m13574a(this.f8768s));
        } catch (Throwable th) {
            C2528l.m13490e("SSWebView.TAG", "initWebview: " + th.getMessage());
        }
    }

    public static void setWebViewProvider(InterfaceC2545c interfaceC2545c) {
        f8749x = interfaceC2545c;
    }

    /* renamed from: a */
    private WebView m13575a(AttributeSet attributeSet, int i2) {
        InterfaceC2545c interfaceC2545c = f8749x;
        if (interfaceC2545c != null) {
            return interfaceC2545c.createWebView(getContext(), attributeSet, i2);
        }
        if (attributeSet == null) {
            return new WebView(m13574a(this.f8768s));
        }
        return new WebView(m13574a(this.f8768s), attributeSet);
    }

    public void setRecycler(boolean z) {
        if (this.f8760k == null || !(this.f8760k instanceof PangleWebView)) {
            return;
        }
        ((PangleWebView) this.f8760k).setRecycler(z);
    }

    /* renamed from: b */
    public void m13590b() {
        if (this.f8760k != null) {
            removeAllViews();
            setBackground(null);
            try {
                this.f8760k.setId(520093704);
            } catch (Throwable unused) {
            }
            addView(this.f8760k, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    /* renamed from: a */
    private static Context m13574a(Context context) {
        return Build.VERSION.SDK_INT < 23 ? context.createConfigurationContext(new Configuration()) : context;
    }

    /* renamed from: b */
    private void m13577b(Context context) {
        m13579c(context);
        m13582p();
        m13581o();
    }

    public void setNetworkAvailable(boolean z) {
        try {
            this.f8760k.setNetworkAvailable(z);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m13587a(String str, Map<String, String> map) {
        try {
            setJavaScriptEnabled(str);
            this.f8760k.loadUrl(str, map);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a_ */
    public void m13589a_(String str) {
        try {
            setJavaScriptEnabled(str);
            this.f8760k.loadUrl(str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m13586a(String str, String str2, String str3, String str4, String str5) {
        try {
            setJavaScriptEnabled(str);
            this.f8760k.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public void m13592c() {
        try {
            this.f8760k.stopLoading();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    public void m13594d() {
        try {
            this.f8760k.reload();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    public boolean m13595e() {
        if (this.f8760k == null) {
            return false;
        }
        try {
            return this.f8760k.canGoBack();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: f */
    public void m13596f() {
        try {
            this.f8760k.goBack();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: g */
    public boolean m13597g() {
        if (this.f8760k == null) {
            return false;
        }
        try {
            return this.f8760k.canGoForward();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: h */
    public void m13598h() {
        try {
            this.f8760k.goForward();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: i */
    public void m13599i() {
        if (this.f8760k != null) {
            this.f8760k.onResume();
        }
    }

    public String getUrl() {
        if (this.f8760k == null) {
            return null;
        }
        try {
            return this.f8760k.getUrl();
        } catch (Throwable unused) {
            return null;
        }
    }

    public String getOriginalUrl() {
        String url;
        if (this.f8760k == null) {
            return null;
        }
        try {
            String originalUrl = this.f8760k.getOriginalUrl();
            return (originalUrl == null || !originalUrl.startsWith("data:text/html") || (url = this.f8760k.getUrl()) == null) ? originalUrl : url.startsWith(AdPayload.FILE_SCHEME) ? url : originalUrl;
        } catch (Throwable unused) {
            return null;
        }
    }

    public int getProgress() {
        if (this.f8760k == null) {
            return 0;
        }
        try {
            return this.f8760k.getProgress();
        } catch (Throwable unused) {
            return 100;
        }
    }

    public int getContentHeight() {
        if (this.f8760k == null) {
            return 0;
        }
        try {
            return this.f8760k.getContentHeight();
        } catch (Throwable unused) {
            return 1;
        }
    }

    /* renamed from: a */
    public void m13588a(boolean z) {
        try {
            this.f8760k.clearCache(z);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: j */
    public void m13600j() {
        try {
            this.f8760k.clearHistory();
        } catch (Throwable unused) {
        }
    }

    public static void setDataDirectorySuffix(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            WebView.setDataDirectorySuffix(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setWebViewClient(WebViewClient webViewClient) {
        try {
            if (webViewClient instanceof InterfaceC2546d) {
                setTouchStateListener((InterfaceC2546d) webViewClient);
            } else {
                setTouchStateListener(null);
            }
            if (webViewClient == 0) {
                webViewClient = new C2543a();
            }
            this.f8760k.setWebViewClient(webViewClient);
        } catch (Throwable unused) {
        }
    }

    public void setDownloadListener(DownloadListener downloadListener) {
        try {
            this.f8760k.setDownloadListener(downloadListener);
        } catch (Throwable unused) {
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        try {
            this.f8760k.setWebChromeClient(webChromeClient);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        try {
            this.f8760k.setBackgroundColor(i2);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f8760k == null) {
            return;
        }
        try {
            this.f8760k.computeScroll();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewParent m13584a;
        try {
            m13576a(motionEvent);
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            if ((motionEvent.getActionMasked() == 2 || motionEvent.getActionMasked() == 0) && this.f8759j && (m13584a = m13584a(this)) != null) {
                m13584a.requestDisallowInterceptTouchEvent(true);
            }
            return onInterceptTouchEvent;
        } catch (Throwable unused) {
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    public void setIsPreventTouchEvent(boolean z) {
        this.f8759j = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    protected ViewParent m13584a(View view) {
        ViewParent parent = view.getParent();
        if ((parent instanceof AbsListView) || (parent instanceof ScrollView) || (parent instanceof HorizontalScrollView) || !(parent instanceof View)) {
            return parent;
        }
        View view2 = (View) parent;
        return (m13578b(view2) || m13580c(view2)) ? parent : m13584a(view2);
    }

    /* renamed from: b */
    private static boolean m13578b(View view) {
        try {
            Class<?> loadClass = view.getClass().getClassLoader().loadClass("android.support.v4.view.ViewPager");
            if (loadClass != null) {
                if (loadClass.isInstance(view)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            Class<?> loadClass2 = view.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");
            if (loadClass2 != null) {
                return loadClass2.isInstance(view);
            }
            return false;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    private static boolean m13580c(View view) {
        try {
            Class<?> loadClass = view.getClass().getClassLoader().loadClass("android.support.v4.view.ScrollingView");
            if (loadClass != null) {
                if (loadClass.isInstance(view)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            Class<?> loadClass2 = view.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");
            if (loadClass2 != null) {
                return loadClass2.isInstance(view);
            }
            return false;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    @Override // android.view.View
    public void setLayerType(int i2, Paint paint) {
        try {
            this.f8760k.setLayerType(i2, paint);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setOverScrollMode(int i2) {
        try {
            this.f8760k.setOverScrollMode(i2);
            super.setOverScrollMode(i2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: o */
    private void m13581o() {
        if (this.f8760k == null) {
            return;
        }
        try {
            this.f8760k.removeJavascriptInterface("searchBoxJavaBridge_");
            this.f8760k.removeJavascriptInterface("accessibility");
            this.f8760k.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m13585a(Object obj, String str) {
        try {
            this.f8760k.addJavascriptInterface(obj, str);
        } catch (Throwable unused) {
        }
    }

    public void setJavaScriptEnabled(boolean z) {
        try {
            this.f8760k.getSettings().setJavaScriptEnabled(z);
        } catch (Throwable unused) {
        }
    }

    public void setDisplayZoomControls(boolean z) {
        try {
            this.f8760k.getSettings().setDisplayZoomControls(z);
        } catch (Throwable unused) {
        }
    }

    public void setCacheMode(int i2) {
        try {
            this.f8760k.getSettings().setCacheMode(i2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: p */
    private void m13582p() {
        try {
            WebSettings settings = this.f8760k.getSettings();
            if (settings != null) {
                settings.setSavePassword(false);
            }
        } catch (Throwable unused) {
        }
    }

    private void setJavaScriptEnabled(String str) {
        WebSettings settings;
        try {
            if (TextUtils.isEmpty(str) || (settings = this.f8760k.getSettings()) == null) {
                return;
            }
            if (Uri.parse(str).getScheme().equals(C7198a.h.f17585b)) {
                settings.setJavaScriptEnabled(false);
            } else {
                settings.setJavaScriptEnabled(true);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: k */
    public void m13601k() {
        if (this.f8760k == null) {
            return;
        }
        try {
            this.f8760k.onPause();
            InterfaceC2546d interfaceC2546d = this.f8772w;
            if (interfaceC2546d != null) {
                interfaceC2546d.m13605a(false);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        InterfaceC2546d interfaceC2546d = this.f8772w;
        if (interfaceC2546d != null) {
            interfaceC2546d.m13605a(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public String getUserAgentString() {
        if (this.f8760k == null) {
            return "";
        }
        try {
            return this.f8760k.getSettings().getUserAgentString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public WebView getWebView() {
        return this.f8760k;
    }

    /* renamed from: l */
    public void mo13602l() {
        if (this.f8760k == null) {
            return;
        }
        try {
            this.f8760k.destroy();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b_ */
    public void m13591b_(String str) {
        try {
            this.f8760k.removeJavascriptInterface(str);
        } catch (Throwable unused) {
        }
    }

    public void setAppCacheEnabled(boolean z) {
        try {
            this.f8760k.getSettings().setAppCacheEnabled(z);
        } catch (Throwable unused) {
        }
    }

    public void setSupportZoom(boolean z) {
        try {
            this.f8760k.getSettings().setSupportZoom(z);
        } catch (Throwable unused) {
        }
    }

    public void setUseWideViewPort(boolean z) {
        try {
            this.f8760k.getSettings().setUseWideViewPort(z);
        } catch (Throwable unused) {
        }
    }

    public void setJavaScriptCanOpenWindowsAutomatically(boolean z) {
        try {
            this.f8760k.getSettings().setJavaScriptCanOpenWindowsAutomatically(z);
        } catch (Throwable unused) {
        }
    }

    public void setDomStorageEnabled(boolean z) {
        try {
            this.f8760k.getSettings().setDomStorageEnabled(z);
        } catch (Throwable unused) {
        }
    }

    public void setBuiltInZoomControls(boolean z) {
        try {
            this.f8760k.getSettings().setBuiltInZoomControls(z);
        } catch (Throwable unused) {
        }
    }

    public void setLayoutAlgorithm(WebSettings.LayoutAlgorithm layoutAlgorithm) {
        try {
            this.f8760k.getSettings().setLayoutAlgorithm(layoutAlgorithm);
        } catch (Throwable unused) {
        }
    }

    public void setLoadWithOverviewMode(boolean z) {
        try {
            this.f8760k.getSettings().setLoadWithOverviewMode(z);
        } catch (Throwable unused) {
        }
    }

    public void setUserAgentString(String str) {
        try {
            this.f8760k.getSettings().setUserAgentString(str);
        } catch (Throwable unused) {
        }
    }

    public void setDefaultTextEncodingName(String str) {
        try {
            this.f8760k.getSettings().setDefaultTextEncodingName(str);
        } catch (Throwable unused) {
        }
    }

    public void setDefaultFontSize(int i2) {
        try {
            this.f8760k.getSettings().setDefaultFontSize(i2);
        } catch (Throwable unused) {
        }
    }

    public void setMixedContentMode(int i2) {
        try {
            this.f8760k.getSettings().setMixedContentMode(i2);
        } catch (Throwable unused) {
        }
    }

    public void setDatabaseEnabled(boolean z) {
        try {
            this.f8760k.getSettings().setDatabaseEnabled(z);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        try {
            super.setVisibility(i2);
            this.f8760k.setVisibility(i2);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setAlpha(float f2) {
        try {
            super.setAlpha(f2);
            this.f8760k.setAlpha(f2);
        } catch (Throwable unused) {
        }
    }

    public void setAllowFileAccess(boolean z) {
        try {
            this.f8760k.getSettings().setAllowFileAccess(z);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: m */
    public void m13603m() {
        try {
            this.f8760k.clearView();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: n */
    public void m13604n() {
        try {
            this.f8760k.pauseTimers();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        try {
            this.f8760k.removeAllViews();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: q */
    private void m13583q() {
        if (this.f8766q == null) {
            this.f8771v.set(false);
            this.f8766q = new C2536t(getContext());
        }
        this.f8766q.m13539a(this.f8761l);
        this.f8766q.m13544c(this.f8762m);
        this.f8766q.m13543b(this.f8763n);
        this.f8766q.m13540a(this.f8764o);
        this.f8766q.m13541a(new C2536t.a() { // from class: com.bytedance.sdk.component.widget.SSWebView.1
        });
        this.f8771v.set(true);
        this.f8766q.m13538a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f8769t.set(true);
        if (!this.f8770u.get() || this.f8771v.get()) {
            return;
        }
        m13583q();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f8769t.set(false);
        C2536t c2536t = this.f8766q;
        if (c2536t != null) {
            c2536t.m13542b();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        C2536t c2536t = this.f8766q;
        if (c2536t != null) {
            if (z) {
                c2536t.m13538a();
            } else {
                c2536t.m13542b();
            }
        }
    }

    public long getLandingPageClickBegin() {
        return this.f8773y;
    }

    public void setLandingPageClickBegin(long j2) {
        this.f8773y = j2;
    }

    public long getLandingPageClickEnd() {
        return this.f8774z;
    }

    public void setLandingPageClickEnd(long j2) {
        this.f8774z = j2;
    }

    /* renamed from: a */
    private void m13576a(MotionEvent motionEvent) {
        if (!this.f8753d || this.f8750a == null) {
            return;
        }
        if ((this.f8751b == null && this.f8752c == null) || motionEvent == null) {
            return;
        }
        try {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f8754e = motionEvent.getRawX();
                this.f8755f = motionEvent.getRawY();
                this.f8756g = System.currentTimeMillis();
                this.f8752c = new JSONObject();
                if (this.f8760k != null) {
                    this.f8773y = this.f8756g;
                    return;
                }
                return;
            }
            if (action == 1 || action == 3) {
                this.f8752c.put("start_x", String.valueOf(this.f8754e));
                this.f8752c.put("start_y", String.valueOf(this.f8755f));
                this.f8752c.put("offset_x", String.valueOf(motionEvent.getRawX() - this.f8754e));
                this.f8752c.put("offset_y", String.valueOf(motionEvent.getRawY() - this.f8755f));
                this.f8752c.put("url", String.valueOf(getUrl()));
                this.f8752c.put("tag", "");
                this.f8757h = System.currentTimeMillis();
                if (this.f8760k != null) {
                    this.f8774z = this.f8757h;
                }
                this.f8752c.put("down_time", this.f8756g);
                this.f8752c.put("up_time", this.f8757h);
                if (C2547a.m13606a().m13608b() != null) {
                    long j2 = this.f8758i;
                    long j3 = this.f8756g;
                    if (j2 != j3) {
                        this.f8758i = j3;
                        C2547a.m13606a().m13608b().mo13609a(this.f8750a, this.f8751b, "in_web_click", this.f8752c, this.f8757h - this.f8756g);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setShakeValue(float f2) {
        this.f8761l = f2;
    }

    public void setDeepShakeValue(float f2) {
        this.f8762m = f2;
    }

    public void setWriggleValue(float f2) {
        this.f8763n = f2;
    }

    public void setCalculationMethod(int i2) {
        this.f8764o = i2;
    }

    public void setOnShakeListener(InterfaceC2544b interfaceC2544b) {
        this.f8765p = interfaceC2544b;
    }

    /* renamed from: com.bytedance.sdk.component.widget.SSWebView$a */
    public static class C2543a extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(final WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (Build.VERSION.SDK_INT < 26) {
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }
            if (webView == null) {
                return true;
            }
            webView.post(new Runnable() { // from class: com.bytedance.sdk.component.widget.SSWebView.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ViewGroup viewGroup = (ViewGroup) webView.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(webView);
                        }
                        webView.destroy();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            });
            return true;
        }
    }
}
