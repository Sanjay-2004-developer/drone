package com.ironsource.sdk.controller;

import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.view.InputDeviceCompat;
import com.ironsource.sdk.agent.C7193b;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.utils.C7292b;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class OpenUrlActivity extends Activity {

    /* renamed from: j */
    private static final String f17776j = "OpenUrlActivity";

    /* renamed from: k */
    private static final int f17777k = SDKUtils.generateViewId();

    /* renamed from: l */
    private static final int f17778l = SDKUtils.generateViewId();

    /* renamed from: b */
    private C7219f0 f17780b;

    /* renamed from: c */
    private ProgressBar f17781c;

    /* renamed from: d */
    boolean f17782d;

    /* renamed from: e */
    private RelativeLayout f17783e;

    /* renamed from: f */
    private String f17784f;

    /* renamed from: a */
    private WebView f17779a = null;

    /* renamed from: g */
    private Handler f17785g = new Handler();

    /* renamed from: h */
    private boolean f17786h = false;

    /* renamed from: i */
    private final Runnable f17787i = new RunnableC7206b();

    /* renamed from: com.ironsource.sdk.controller.OpenUrlActivity$a */
    class ViewOnSystemUiVisibilityChangeListenerC7205a implements View.OnSystemUiVisibilityChangeListener {
        ViewOnSystemUiVisibilityChangeListenerC7205a() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i2) {
            if ((i2 & InputDeviceCompat.SOURCE_TOUCHSCREEN) == 0) {
                OpenUrlActivity.this.f17785g.removeCallbacks(OpenUrlActivity.this.f17787i);
                OpenUrlActivity.this.f17785g.postDelayed(OpenUrlActivity.this.f17787i, 500L);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.OpenUrlActivity$b */
    class RunnableC7206b implements Runnable {
        RunnableC7206b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OpenUrlActivity.this.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags(OpenUrlActivity.this.f17786h));
        }
    }

    /* renamed from: com.ironsource.sdk.controller.OpenUrlActivity$c */
    private class C7207c extends WebViewClient {
        private C7207c() {
        }

        /* synthetic */ C7207c(OpenUrlActivity openUrlActivity, ViewOnSystemUiVisibilityChangeListenerC7205a viewOnSystemUiVisibilityChangeListenerC7205a) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            OpenUrlActivity.this.f17781c.setVisibility(4);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            OpenUrlActivity.this.f17781c.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            super.onReceivedError(webView, i2, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Logger.m23806e(OpenUrlActivity.f17776j, "Chromium process crashed - detail.didCrash():" + renderProcessGoneDetail.didCrash());
            OpenUrlActivity.this.finish();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            List<String> m23834d = C7292b.m23826e().m23834d();
            if (m23834d != null && !m23834d.isEmpty()) {
                Iterator<String> it = m23834d.iterator();
                while (it.hasNext()) {
                    if (str.contains(it.next())) {
                        try {
                            OpenUrlActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                            OpenUrlActivity.this.f17780b.m23288l();
                        } catch (Exception e2) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(e2 instanceof ActivityNotFoundException ? C7198a.c.f17458z : C7198a.c.f17425A);
                            if (OpenUrlActivity.this.f17780b != null) {
                                OpenUrlActivity.this.f17780b.m23274b(sb.toString(), str);
                            }
                        }
                        OpenUrlActivity.this.finish();
                        return true;
                    }
                }
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* renamed from: a */
    private void m23086a() {
        if (this.f17781c == null) {
            ProgressBar progressBar = new ProgressBar(new ContextThemeWrapper(this, R.style.Theme.Holo.Light.Dialog));
            this.f17781c = progressBar;
            progressBar.setId(f17778l);
        }
        if (findViewById(f17778l) == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            this.f17781c.setLayoutParams(layoutParams);
            this.f17781c.setVisibility(4);
            this.f17783e.addView(this.f17781c);
        }
    }

    /* renamed from: b */
    private void m23088b() {
        if (this.f17779a == null) {
            WebView webView = new WebView(getApplicationContext());
            this.f17779a = webView;
            webView.setId(f17777k);
            this.f17779a.getSettings().setJavaScriptEnabled(true);
            this.f17779a.setWebViewClient(new C7207c(this, null));
            loadUrl(this.f17784f);
        }
        if (findViewById(f17777k) == null) {
            this.f17783e.addView(this.f17779a, new RelativeLayout.LayoutParams(-1, -1));
        }
        m23086a();
        C7219f0 c7219f0 = this.f17780b;
        if (c7219f0 != null) {
            c7219f0.m23266a(true, C7198a.h.f17582Y);
        }
    }

    /* renamed from: c */
    private void m23090c() {
        WebView webView = this.f17779a;
        if (webView != null) {
            webView.destroy();
        }
    }

    /* renamed from: d */
    private void m23092d() {
        getWindow().addFlags(16);
    }

    /* renamed from: e */
    private void m23093e() {
        requestWindowFeature(1);
    }

    /* renamed from: f */
    private void m23095f() {
        getWindow().setFlags(1024, 1024);
    }

    /* renamed from: g */
    private void m23096g() {
        ViewGroup viewGroup;
        C7219f0 c7219f0 = this.f17780b;
        if (c7219f0 != null) {
            c7219f0.m23266a(false, C7198a.h.f17582Y);
            if (this.f17783e == null || (viewGroup = (ViewGroup) this.f17779a.getParent()) == null) {
                return;
            }
            if (viewGroup.findViewById(f17777k) != null) {
                viewGroup.removeView(this.f17779a);
            }
            if (viewGroup.findViewById(f17778l) != null) {
                viewGroup.removeView(this.f17781c);
            }
        }
    }

    @Override // android.app.Activity
    public void finish() {
        C7219f0 c7219f0;
        if (this.f17782d && (c7219f0 = this.f17780b) != null) {
            c7219f0.m23278c(C7198a.h.f17601j);
        }
        super.finish();
    }

    public void loadUrl(String str) {
        this.f17779a.stopLoading();
        this.f17779a.clearHistory();
        try {
            this.f17779a.loadUrl(str);
        } catch (Throwable th) {
            Logger.m23806e(f17776j, "OpenUrlActivity:: loadUrl: " + th.toString());
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f17779a.canGoBack()) {
            this.f17779a.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.m23808i(f17776j, "onCreate()");
        try {
            this.f17780b = (C7219f0) C7193b.m22987b((Context) this).mo22999a().m23385i();
            m23093e();
            m23095f();
            Bundle extras = getIntent().getExtras();
            this.f17784f = extras.getString(C7219f0.f17842d0);
            this.f17782d = extras.getBoolean(C7219f0.f17843e0);
            boolean booleanExtra = getIntent().getBooleanExtra(C7198a.h.f17625v, false);
            this.f17786h = booleanExtra;
            if (booleanExtra) {
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC7205a());
                runOnUiThread(this.f17787i);
            }
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f17783e = relativeLayout;
            setContentView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
        } catch (Exception e2) {
            e2.printStackTrace();
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        m23090c();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (this.f17786h && (i2 == 25 || i2 == 24)) {
            this.f17785g.postDelayed(this.f17787i, 500L);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        m23096g();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        m23088b();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.f17786h && z) {
            runOnUiThread(this.f17787i);
        }
    }
}
