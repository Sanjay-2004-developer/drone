package com.bytedance.sdk.openadsdk.common;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.C2518b;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import org.json.JSONObject;

/* compiled from: TTBottomNewStyleManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.common.g */
/* loaded from: classes2.dex */
public class C2759g {

    /* renamed from: a */
    private final LinearLayout f9872a;

    /* renamed from: b */
    private final SSWebView f9873b;

    /* renamed from: c */
    private final AbstractC2944q f9874c;

    /* renamed from: d */
    private final String f9875d;

    /* renamed from: e */
    private final Context f9876e;

    /* renamed from: f */
    private ImageView f9877f;

    /* renamed from: g */
    private ImageView f9878g;

    public C2759g(Context context, LinearLayout linearLayout, SSWebView sSWebView, AbstractC2944q abstractC2944q, String str) {
        this.f9876e = context;
        this.f9872a = linearLayout;
        this.f9873b = sSWebView;
        this.f9874c = abstractC2944q;
        this.f9875d = str;
        m14540c();
    }

    /* renamed from: c */
    private void m14540c() {
        this.f9877f = (ImageView) this.f9872a.findViewById(C3174i.f13146ai);
        this.f9878g = (ImageView) this.f9872a.findViewById(C3174i.f13147aj);
        ImageView imageView = (ImageView) this.f9872a.findViewById(C3174i.f13148ak);
        ImageView imageView2 = (ImageView) this.f9872a.findViewById(C3174i.f13149al);
        this.f9877f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.g.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C2759g.this.f9873b == null || !C2759g.this.f9873b.m13595e()) {
                    return;
                }
                C2759g.this.m14536a("backward");
                C2759g.this.f9873b.m13596f();
            }
        });
        this.f9878g.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.g.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C2759g.this.f9873b == null || !C2759g.this.f9873b.m13597g()) {
                    return;
                }
                C2759g.this.m14536a("forward");
                C2759g.this.f9873b.m13598h();
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.g.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C2759g.this.f9873b != null) {
                    C2759g.this.m14539b("refresh");
                    C2759g.this.f9873b.m13594d();
                }
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.g.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C2759g.this.f9873b != null) {
                    C2759g.this.m14539b("external_btn_click");
                    Intent intent = new Intent("android.intent.action.VIEW");
                    String url = C2759g.this.f9873b.getUrl();
                    if (TextUtils.isEmpty(url)) {
                        return;
                    }
                    intent.setData(Uri.parse(url));
                    C2518b.m13432a(C2759g.this.f9876e, intent, null);
                }
            }
        });
        this.f9872a.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.g.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        this.f9877f.setClickable(false);
        this.f9878g.setClickable(false);
        this.f9877f.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
        this.f9878g.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
    }

    /* renamed from: a */
    public void m14542a(WebView webView) {
        try {
            if (this.f9877f != null) {
                if (webView.canGoBack()) {
                    this.f9877f.setClickable(true);
                    this.f9877f.clearColorFilter();
                } else {
                    this.f9877f.setClickable(false);
                    this.f9877f.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
            if (this.f9878g != null) {
                if (webView.canGoForward()) {
                    this.f9878g.setClickable(true);
                    this.f9878g.clearColorFilter();
                } else {
                    this.f9878g.setClickable(false);
                    this.f9878g.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m14541a() {
        if (this.f9872a.getAlpha() == 0.0f) {
            ObjectAnimator.ofFloat(this.f9872a, "alpha", 0.0f, 1.0f).setDuration(300L).start();
        }
    }

    /* renamed from: b */
    public void m14543b() {
        if (this.f9872a.getAlpha() == 1.0f) {
            ObjectAnimator.ofFloat(this.f9872a, "alpha", 1.0f, 0.0f).setDuration(300L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14536a(String str) {
        WebBackForwardList copyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f9873b.getWebView() != null && (copyBackForwardList = this.f9873b.getWebView().copyBackForwardList()) != null) {
                int currentIndex = copyBackForwardList.getCurrentIndex();
                String url = copyBackForwardList.getItemAtIndex(currentIndex).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.f9873b.getUrl();
                }
                String url2 = str.equals("backward") ? copyBackForwardList.getItemAtIndex(currentIndex - 1).getUrl() : "";
                int i2 = 1;
                if (str.equals("forward")) {
                    url2 = copyBackForwardList.getItemAtIndex(currentIndex + 1).getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("next_url", url2);
                if (copyBackForwardList.getCurrentIndex() != 0) {
                    i2 = 0;
                }
                jSONObject2.putOpt("first_page", Integer.valueOf(i2));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        C2703c.m14245c(this.f9874c, this.f9875d, str, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m14539b(String str) {
        WebBackForwardList copyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f9873b.getWebView() != null && (copyBackForwardList = this.f9873b.getWebView().copyBackForwardList()) != null) {
                String url = copyBackForwardList.getItemAtIndex(copyBackForwardList.getCurrentIndex()).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.f9873b.getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("first_page", Integer.valueOf(copyBackForwardList.getCurrentIndex() == 0 ? 1 : 0));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        C2703c.m14245c(this.f9874c, this.f9875d, str, jSONObject);
    }
}
