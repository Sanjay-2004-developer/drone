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
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.model.q;
import org.json.JSONObject;

/* compiled from: TTBottomNewStyleManager.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private final LinearLayout f5026a;

    /* renamed from: b, reason: collision with root package name */
    private final SSWebView f5027b;

    /* renamed from: c, reason: collision with root package name */
    private final q f5028c;

    /* renamed from: d, reason: collision with root package name */
    private final String f5029d;

    /* renamed from: e, reason: collision with root package name */
    private final Context f5030e;

    /* renamed from: f, reason: collision with root package name */
    private ImageView f5031f;

    /* renamed from: g, reason: collision with root package name */
    private ImageView f5032g;

    public g(Context context, LinearLayout linearLayout, SSWebView sSWebView, q qVar, String str) {
        this.f5030e = context;
        this.f5026a = linearLayout;
        this.f5027b = sSWebView;
        this.f5028c = qVar;
        this.f5029d = str;
        c();
    }

    private void c() {
        this.f5031f = (ImageView) this.f5026a.findViewById(com.bytedance.sdk.openadsdk.utils.i.ai);
        this.f5032g = (ImageView) this.f5026a.findViewById(com.bytedance.sdk.openadsdk.utils.i.aj);
        ImageView imageView = (ImageView) this.f5026a.findViewById(com.bytedance.sdk.openadsdk.utils.i.ak);
        ImageView imageView2 = (ImageView) this.f5026a.findViewById(com.bytedance.sdk.openadsdk.utils.i.al);
        this.f5031f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.g.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (g.this.f5027b == null || !g.this.f5027b.e()) {
                    return;
                }
                g.this.a("backward");
                g.this.f5027b.f();
            }
        });
        this.f5032g.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.g.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (g.this.f5027b == null || !g.this.f5027b.g()) {
                    return;
                }
                g.this.a("forward");
                g.this.f5027b.h();
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.g.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (g.this.f5027b != null) {
                    g.this.b("refresh");
                    g.this.f5027b.d();
                }
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.g.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (g.this.f5027b != null) {
                    g.this.b("external_btn_click");
                    Intent intent = new Intent("android.intent.action.VIEW");
                    String url = g.this.f5027b.getUrl();
                    if (TextUtils.isEmpty(url)) {
                        return;
                    }
                    intent.setData(Uri.parse(url));
                    com.bytedance.sdk.component.utils.b.a(g.this.f5030e, intent, null);
                }
            }
        });
        this.f5026a.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.g.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        this.f5031f.setClickable(false);
        this.f5032g.setClickable(false);
        this.f5031f.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
        this.f5032g.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
    }

    public void a(WebView webView) {
        try {
            if (this.f5031f != null) {
                if (webView.canGoBack()) {
                    this.f5031f.setClickable(true);
                    this.f5031f.clearColorFilter();
                } else {
                    this.f5031f.setClickable(false);
                    this.f5031f.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
            if (this.f5032g != null) {
                if (webView.canGoForward()) {
                    this.f5032g.setClickable(true);
                    this.f5032g.clearColorFilter();
                } else {
                    this.f5032g.setClickable(false);
                    this.f5032g.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void a() {
        if (this.f5026a.getAlpha() == 0.0f) {
            ObjectAnimator.ofFloat(this.f5026a, "alpha", 0.0f, 1.0f).setDuration(300L).start();
        }
    }

    public void b() {
        if (this.f5026a.getAlpha() == 1.0f) {
            ObjectAnimator.ofFloat(this.f5026a, "alpha", 1.0f, 0.0f).setDuration(300L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        WebBackForwardList copyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f5027b.getWebView() != null && (copyBackForwardList = this.f5027b.getWebView().copyBackForwardList()) != null) {
                int currentIndex = copyBackForwardList.getCurrentIndex();
                String url = copyBackForwardList.getItemAtIndex(currentIndex).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.f5027b.getUrl();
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
        com.bytedance.sdk.openadsdk.b.c.c(this.f5028c, this.f5029d, str, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        WebBackForwardList copyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f5027b.getWebView() != null && (copyBackForwardList = this.f5027b.getWebView().copyBackForwardList()) != null) {
                String url = copyBackForwardList.getItemAtIndex(copyBackForwardList.getCurrentIndex()).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.f5027b.getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("first_page", Integer.valueOf(copyBackForwardList.getCurrentIndex() == 0 ? 1 : 0));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.b.c.c(this.f5028c, this.f5029d, str, jSONObject);
    }
}
