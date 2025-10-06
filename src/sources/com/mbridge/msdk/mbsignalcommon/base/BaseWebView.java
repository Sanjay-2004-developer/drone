package com.mbridge.msdk.mbsignalcommon.base;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class BaseWebView extends WebView {

    /* renamed from: a */
    protected Context f21854a;

    /* renamed from: b */
    private View.OnTouchListener f21855b;

    /* renamed from: c */
    private View.OnTouchListener f21856c;
    public long lastTouchTime;
    public C7862b mWebViewClient;

    public BaseWebView(Context context) {
        super(context);
        this.lastTouchTime = 0L;
        this.f21856c = new View.OnTouchListener() { // from class: com.mbridge.msdk.mbsignalcommon.base.BaseWebView.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0) {
                    BaseWebView.this.lastTouchTime = System.currentTimeMillis();
                }
                if (BaseWebView.this.f21855b != null) {
                    return BaseWebView.this.f21855b.onTouch(view, motionEvent);
                }
                return false;
            }
        };
        this.f21854a = context;
        mo27016a();
    }

    public BaseWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.lastTouchTime = 0L;
        this.f21856c = new View.OnTouchListener() { // from class: com.mbridge.msdk.mbsignalcommon.base.BaseWebView.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0) {
                    BaseWebView.this.lastTouchTime = System.currentTimeMillis();
                }
                if (BaseWebView.this.f21855b != null) {
                    return BaseWebView.this.f21855b.onTouch(view, motionEvent);
                }
                return false;
            }
        };
        this.f21854a = context;
        mo27016a();
    }

    public BaseWebView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.lastTouchTime = 0L;
        this.f21856c = new View.OnTouchListener() { // from class: com.mbridge.msdk.mbsignalcommon.base.BaseWebView.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0) {
                    BaseWebView.this.lastTouchTime = System.currentTimeMillis();
                }
                if (BaseWebView.this.f21855b != null) {
                    return BaseWebView.this.f21855b.onTouch(view, motionEvent);
                }
                return false;
            }
        };
        this.f21854a = context;
        mo27016a();
    }

    public void setFilter(InterfaceC7861a interfaceC7861a) {
        C7862b c7862b = this.mWebViewClient;
        if (c7862b != null) {
            c7862b.m27018a(interfaceC7861a);
        }
    }

    /* renamed from: a */
    protected void mo27016a() {
        if (this.mWebViewClient == null) {
            C7862b c7862b = new C7862b();
            this.mWebViewClient = c7862b;
            setWebViewClient(c7862b);
        }
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        WebSettings settings = getSettings();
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
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                settings.setSafeBrowsingEnabled(false);
            }
        } catch (Throwable th) {
            C7712aa.m26198d("BaseWebView", th.getMessage());
        }
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        try {
            settings.setMixedContentMode(0);
        } catch (Exception e2) {
            C7712aa.m26198d("BaseWebView", e2.getMessage());
        }
        settings.setDatabaseEnabled(true);
        String path = this.f21854a.getDir("database", 0).getPath();
        settings.setDatabasePath(path);
        settings.setGeolocationEnabled(true);
        settings.setGeolocationDatabasePath(path);
        try {
            Method declaredMethod = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(settings, false);
        } catch (Exception e3) {
            C7712aa.m26198d("BaseWebView", e3.getMessage());
        }
        super.setOnTouchListener(this.f21856c);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f21855b = onTouchListener;
    }

    public void setTransparent() {
        setLayerType(1, null);
        setBackgroundColor(0);
    }

    @Override // android.webkit.WebView
    public void reload() {
        super.reload();
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof C7862b) {
            this.mWebViewClient = (C7862b) webViewClient;
        }
    }
}
