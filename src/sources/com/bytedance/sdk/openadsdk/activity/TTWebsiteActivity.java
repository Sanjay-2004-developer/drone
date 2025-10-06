package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C2518b;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.DialogC2760h;
import com.bytedance.sdk.openadsdk.core.C2854aa;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3039c;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.google.common.net.HttpHeaders;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class TTWebsiteActivity extends TTBaseActivity {

    /* renamed from: a */
    private String f9200a = null;

    /* renamed from: b */
    private DialogC2760h f9201b;

    /* renamed from: c */
    private WebView f9202c;

    /* renamed from: a */
    public static void m13959a(Context context, AbstractC2944q abstractC2944q, String str) {
        if (context == null) {
            return;
        }
        C2703c.m14219a(abstractC2944q, str, "open_policy");
        if (TextUtils.isEmpty(C2985o.m16727d().mo16842J())) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) TTWebsiteActivity.class);
        if (abstractC2944q != null) {
            intent.putExtra("_extra_meta", abstractC2944q.mo16315ao().toString());
            intent.putExtra("_extra_glo_d", abstractC2944q.mo16349bp());
        }
        C2518b.m13432a(context, intent, null);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C2985o.m16724a(getApplicationContext());
        if (!C2926l.m15963e()) {
            finish();
            return;
        }
        final String stringExtra = getIntent().getStringExtra("_extra_meta");
        String stringExtra2 = getIntent().getStringExtra("_extra_glo_d");
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(this);
        pAGLinearLayout.setBackgroundColor(-1);
        pAGLinearLayout.setId(520093726);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        try {
            setContentView(pAGLinearLayout);
            int m18372b = C3165ad.m18372b(this, 5.0f);
            int m18372b2 = C3165ad.m18372b(this, 8.0f);
            int m18372b3 = C3165ad.m18372b(this, 10.0f);
            int m18372b4 = C3165ad.m18372b(this, 12.0f);
            int m18372b5 = C3165ad.m18372b(this, 14.0f);
            int m18372b6 = C3165ad.m18372b(this, 20.0f);
            int m18372b7 = C3165ad.m18372b(this, 24.0f);
            int m18372b8 = C3165ad.m18372b(this, 40.0f);
            int m18372b9 = C3165ad.m18372b(this, 44.0f);
            int m18372b10 = C3165ad.m18372b(this, 191.0f);
            PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(this);
            pAGRelativeLayout.setGravity(15);
            pAGRelativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, m18372b9));
            PAGImageView pAGImageView = new PAGImageView(this);
            pAGImageView.setId(520093720);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(m18372b8, m18372b9);
            layoutParams.setMarginStart(m18372b2);
            pAGImageView.setLayoutParams(layoutParams);
            pAGImageView.setClickable(true);
            pAGImageView.setFocusable(true);
            pAGImageView.setPadding(m18372b5, m18372b4, m18372b5, m18372b4);
            pAGImageView.setImageDrawable(C2535s.m13528c(this, "tt_ad_arrow_backward_wrapper"));
            final PAGImageView pAGImageView2 = new PAGImageView(this);
            pAGImageView2.setId(520093716);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(m18372b8, m18372b9);
            layoutParams2.addRule(17, 520093720);
            pAGImageView2.setLayoutParams(layoutParams2);
            pAGImageView2.setClickable(true);
            pAGImageView2.setFocusable(true);
            pAGImageView2.setPadding(m18372b4, m18372b5, m18372b4, m18372b5);
            pAGImageView2.setImageDrawable(C2535s.m13528c(this, "tt_ad_xmark"));
            PAGTextView pAGTextView = new PAGTextView(this);
            pAGTextView.setId(C3174i.f13152ao);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(m18372b10, m18372b7);
            layoutParams3.setMarginStart(m18372b);
            layoutParams3.addRule(15);
            layoutParams3.addRule(16, 520093741);
            layoutParams3.addRule(17, 520093716);
            pAGTextView.setLayoutParams(layoutParams3);
            pAGTextView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            pAGTextView.setGravity(17);
            pAGTextView.setSingleLine(true);
            pAGTextView.setTextColor(Color.parseColor("#222222"));
            pAGTextView.setTextSize(17.0f);
            PAGImageView pAGImageView3 = new PAGImageView(this);
            pAGImageView3.setId(520093741);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(m18372b8, m18372b9);
            layoutParams4.addRule(16, 520093742);
            pAGImageView3.setLayoutParams(layoutParams4);
            pAGImageView3.setPadding(m18372b3, m18372b4, m18372b3, m18372b4);
            pAGImageView3.setImageDrawable(C2535s.m13528c(this, "tt_ad_link"));
            PAGImageView pAGImageView4 = new PAGImageView(this);
            pAGImageView4.setId(520093742);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(m18372b8, m18372b9);
            layoutParams5.addRule(21);
            layoutParams5.setMarginEnd(m18372b2);
            pAGImageView4.setLayoutParams(layoutParams5);
            pAGImageView4.setPadding(m18372b4, m18372b6, m18372b4, m18372b6);
            pAGImageView4.setImageDrawable(C2535s.m13528c(this, "tt_ad_threedots"));
            final PAGProgressBar pAGProgressBar = new PAGProgressBar(this, null, R.style.Widget.ProgressBar.Horizontal);
            pAGProgressBar.setId(520093743);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, C3165ad.m18372b(this, 2.0f));
            layoutParams6.addRule(12);
            pAGProgressBar.setLayoutParams(layoutParams6);
            pAGProgressBar.setProgress(1);
            pAGProgressBar.setProgressDrawable(C2535s.m13528c(this, "tt_privacy_progress_style"));
            View view = new View(this);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, C3165ad.m18372b(this, 1.0f));
            layoutParams7.addRule(12);
            view.setLayoutParams(layoutParams7);
            pAGRelativeLayout.addView(pAGImageView);
            pAGRelativeLayout.addView(pAGImageView2);
            pAGRelativeLayout.addView(pAGTextView);
            pAGRelativeLayout.addView(pAGImageView3);
            pAGRelativeLayout.addView(pAGImageView4);
            pAGRelativeLayout.addView(pAGProgressBar);
            pAGRelativeLayout.addView(view);
            pAGLinearLayout.addView(pAGRelativeLayout);
            try {
                WebView webView = new WebView(this);
                this.f9202c = webView;
                webView.setBackgroundColor(-1);
                pAGLinearLayout.addView(this.f9202c, new ViewGroup.LayoutParams(-1, -1));
                pAGImageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.f9202c.canGoBack()) {
                            TTWebsiteActivity.this.f9202c.goBack();
                        } else {
                            TTWebsiteActivity.this.finish();
                        }
                    }
                });
                pAGImageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.this.finish();
                    }
                });
                pAGImageView2.setVisibility(4);
                pAGImageView2.setClickable(false);
                pAGTextView.setText(C2535s.m13523a(this, "tt_privacy_title"));
                pAGImageView3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        String url = TTWebsiteActivity.this.f9202c.getUrl();
                        if (TextUtils.isEmpty(url)) {
                            return;
                        }
                        intent.setData(Uri.parse(url));
                        C2518b.m13432a(TTWebsiteActivity.this, intent, null);
                    }
                });
                pAGImageView4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.f9201b == null) {
                            TTWebsiteActivity.this.f9201b = new DialogC2760h(TTWebsiteActivity.this);
                            TTWebsiteActivity.this.f9201b.m14551a(stringExtra);
                            TTWebsiteActivity.this.f9201b.setCanceledOnTouchOutside(false);
                        }
                        TTWebsiteActivity.this.f9201b.show();
                    }
                });
                if (C2985o.m16727d() != null) {
                    this.f9200a = C2985o.m16727d().mo16842J();
                    if (!TextUtils.isEmpty(stringExtra2)) {
                        String encode = URLEncoder.encode(stringExtra2);
                        if (this.f9200a.contains("?")) {
                            this.f9200a += "&gdid_encrypted=" + encode;
                        } else {
                            this.f9200a += "?gdid_encrypted=" + encode;
                        }
                    }
                }
                if (this.f9200a != null) {
                    WebSettings settings = this.f9202c.getSettings();
                    settings.setMixedContentMode(0);
                    try {
                        settings.setJavaScriptEnabled(true);
                        settings.setDomStorageEnabled(true);
                        settings.setSavePassword(false);
                        settings.setAllowFileAccess(false);
                    } catch (Throwable unused) {
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put(HttpHeaders.REFERER, TTAdConstant.REQUEST_HEAD_REFERER);
                    try {
                        this.f9202c.loadUrl(this.f9200a, hashMap);
                    } catch (Throwable unused2) {
                        this.f9202c.loadUrl(this.f9200a);
                    }
                    this.f9202c.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.5
                        @Override // android.webkit.WebChromeClient
                        public void onProgressChanged(WebView webView2, int i2) {
                            super.onProgressChanged(webView2, i2);
                            if (pAGProgressBar == null || TTWebsiteActivity.this.isFinishing()) {
                                return;
                            }
                            if (i2 == 100) {
                                pAGProgressBar.setVisibility(8);
                                if (webView2.canGoBack()) {
                                    pAGImageView2.setVisibility(0);
                                    pAGImageView2.setClickable(true);
                                    return;
                                } else {
                                    pAGImageView2.setVisibility(4);
                                    pAGImageView2.setClickable(false);
                                    return;
                                }
                            }
                            pAGProgressBar.setVisibility(0);
                            pAGProgressBar.setProgress(i2);
                        }
                    });
                    this.f9202c.setWebViewClient(new SSWebView.C2543a() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.6
                        @Override // android.webkit.WebViewClient
                        public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                            if (webView2 == null || webResourceRequest == null) {
                                return false;
                            }
                            webView2.loadUrl(webResourceRequest.getUrl().toString());
                            return true;
                        }

                        @Override // android.webkit.WebViewClient
                        public void onPageFinished(WebView webView2, String str) {
                            super.onPageFinished(webView2, str);
                        }

                        @Override // android.webkit.WebViewClient
                        public void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                            super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                            C2528l.m13490e("TTAD.TTWebsiteActivity", "onReceivedHttpError invoke....errorResponse=" + webResourceResponse);
                        }

                        @Override // android.webkit.WebViewClient
                        public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                            super.onReceivedError(webView2, webResourceRequest, webResourceError);
                            C2528l.m13490e("TTAD.TTWebsiteActivity", "onReceivedError invoke....onReceivedError=" + webResourceError.getErrorCode());
                        }

                        @Override // android.webkit.WebViewClient
                        public void onReceivedError(WebView webView2, int i2, String str, String str2) {
                            super.onReceivedError(webView2, i2, str, str2);
                        }
                    });
                    C3039c.m17450b(this.f9202c);
                    return;
                }
                finish();
            } catch (Exception e2) {
                C2528l.m13483c("TTAD.TTWebsiteActivity", "onCreate: ", e2);
                finish();
            }
        } catch (Throwable unused3) {
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        C2854aa.m15438a(this.f9202c);
    }
}
