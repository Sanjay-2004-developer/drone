package com.bytedance.sdk.component.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.widget.SSWebView;
import com.ironsource.sdk.constants.C7198a;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public class PangleWebView extends WebView {

    /* renamed from: a */
    public long f8744a;

    /* renamed from: b */
    private final HashSet<String> f8745b;

    /* renamed from: c */
    private boolean f8746c;

    /* renamed from: d */
    private boolean f8747d;

    /* renamed from: e */
    private boolean f8748e;

    public PangleWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8745b = new HashSet<>();
        this.f8744a = System.currentTimeMillis();
        m13572a();
    }

    public PangleWebView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f8745b = new HashSet<>();
        this.f8744a = System.currentTimeMillis();
        m13572a();
    }

    /* renamed from: a */
    private void m13572a() {
        C2528l.m13477b("TTAD.PangleWebView", "init: ");
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setDisplayZoomControls(false);
        settings.setBuiltInZoomControls(false);
        settings.setSupportMultipleWindows(false);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        setWebViewClient(new SSWebView.C2543a());
    }

    @Override // android.webkit.WebView
    public void addJavascriptInterface(Object obj, String str) {
        C2528l.m13477b("TTAD.PangleWebView", "addJavascriptInterface: " + str + ", " + this);
        if (!this.f8746c && !this.f8748e) {
            super.addJavascriptInterface(obj, str);
            this.f8745b.add(str);
        } else {
            C2528l.m13490e("TTAD.PangleWebView", "addJavascriptInterface: has destroyed or has recycler");
        }
    }

    @Override // android.webkit.WebView
    public void removeJavascriptInterface(String str) {
        if (!this.f8746c && !this.f8748e) {
            super.removeJavascriptInterface(str);
            this.f8745b.remove(str);
        } else {
            C2528l.m13477b("TTAD.PangleWebView", "removeJavascriptInterface: has destroyed or recycler, name=" + str);
        }
    }

    @Override // android.webkit.WebView
    public void onPause() {
        if (!this.f8746c && !this.f8748e) {
            try {
                super.onPause();
                return;
            } catch (Exception e2) {
                C2528l.m13483c("TTAD.PangleWebView", "onPause: ", e2);
                return;
            }
        }
        C2528l.m13490e("TTAD.PangleWebView", "onPause: has destroyed or recycler");
    }

    @Override // android.webkit.WebView
    public void onResume() {
        if (!this.f8746c && !this.f8748e) {
            try {
                super.onResume();
                return;
            } catch (Exception e2) {
                C2528l.m13483c("TTAD.PangleWebView", "onResume: ", e2);
                return;
            }
        }
        C2528l.m13490e("TTAD.PangleWebView", "onResume: has destroyed or recycler");
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        if (!this.f8746c && !this.f8748e) {
            try {
                super.stopLoading();
                return;
            } catch (Exception e2) {
                C2528l.m13483c("TTAD.PangleWebView", "stopLoading: ", e2);
                return;
            }
        }
        C2528l.m13490e("TTAD.PangleWebView", "stopLoading: has destroyed or recycler");
    }

    @Override // android.webkit.WebView
    public void reload() {
        if (!this.f8746c && !this.f8748e) {
            super.reload();
        } else {
            C2528l.m13490e("TTAD.PangleWebView", "reload: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void goBack() {
        if (!this.f8746c && !this.f8748e) {
            super.goBack();
        } else {
            C2528l.m13490e("TTAD.PangleWebView", "goBack: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void goForward() {
        if (!this.f8746c && !this.f8748e) {
            super.goForward();
        } else {
            C2528l.m13490e("TTAD.PangleWebView", "goForward: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void goBackOrForward(int i2) {
        if (!this.f8746c && !this.f8748e) {
            super.goBackOrForward(i2);
        } else {
            C2528l.m13490e("TTAD.PangleWebView", "goBackOrForward: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void clearCache(boolean z) {
        if (!this.f8746c && !this.f8748e) {
            super.clearCache(z);
        } else {
            C2528l.m13490e("TTAD.PangleWebView", "clearCache: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (!this.f8746c && !this.f8748e) {
            try {
                super.loadUrl(str);
                return;
            } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError e2) {
                C2528l.m13483c("TTAD.PangleWebView", "loadUrl: ", e2);
                return;
            }
        }
        C2528l.m13490e("TTAD.PangleWebView", "loadUrl: has destroyed or recycler");
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (!this.f8746c && !this.f8748e) {
            try {
                super.loadUrl(str, map);
                return;
            } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError e2) {
                C2528l.m13483c("TTAD.PangleWebView", "loadUrl: ", e2);
                return;
            }
        }
        C2528l.m13490e("TTAD.PangleWebView", "loadUrl: has destroyed or recycler");
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        if (this.f8746c || this.f8748e) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(i2, i3);
        }
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!this.f8746c && !this.f8748e) {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            C2528l.m13490e("TTAD.PangleWebView", "loadDataWithBaseURL: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (!this.f8746c && !this.f8748e) {
            super.evaluateJavascript(str, valueCallback);
        } else if (valueCallback != null) {
            C2528l.m13490e("TTAD.PangleWebView", "evaluateJavascript: has destroyed or recycler, " + str);
            valueCallback.onReceiveValue("");
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2528l.m13477b("TTAD.PangleWebView", "onAttachedToWindow: " + this);
    }

    public void setDestroyOnDetached(boolean z) {
        C2528l.m13477b("TTAD.PangleWebView", "setDestroyOnDetached() called with: destroyOnDetached = [" + z + C7198a.i.f17669e);
        this.f8747d = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2528l.m13477b("TTAD.PangleWebView", "onDetachedFromWindow: " + this);
        if (this.f8747d) {
            destroy();
        }
    }

    @Override // android.webkit.WebView
    public void resumeTimers() {
        C2528l.m13477b("TTAD.PangleWebView", "resumeTimers: ");
        if (this.f8746c || this.f8748e) {
            return;
        }
        super.resumeTimers();
    }

    @Override // android.webkit.WebView
    public void pauseTimers() {
        C2528l.m13477b("TTAD.PangleWebView", "pauseTimers: ");
        if (this.f8746c || this.f8748e) {
            return;
        }
        super.pauseTimers();
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f8746c || this.f8748e) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        C2528l.m13477b("TTAD.PangleWebView", "destroy() called, " + this);
        if (this.f8746c) {
            return;
        }
        this.f8746c = true;
        m13573b();
        super.destroy();
    }

    /* renamed from: b */
    private void m13573b() {
        if (this.f8746c) {
            return;
        }
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
        setOnClickListener(null);
        setOnTouchListener(null);
        Iterator<String> it = this.f8745b.iterator();
        while (it.hasNext()) {
            String next = it.next();
            C2528l.m13477b("TTAD.PangleWebView", "destroy: auto remove js obj " + next);
            super.removeJavascriptInterface(next);
        }
    }

    public void setRecycler(boolean z) {
        this.f8748e = z;
    }
}
