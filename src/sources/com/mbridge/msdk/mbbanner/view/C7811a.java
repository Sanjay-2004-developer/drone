package com.mbridge.msdk.mbbanner.view;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.mbridge.msdk.click.p316b.C7362a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7792a;
import com.mbridge.msdk.mbsignalcommon.base.BaseWebView;
import com.mbridge.msdk.mbsignalcommon.base.C7862b;
import com.mbridge.msdk.p312c.p314b.C7349a;
import java.util.List;

/* compiled from: BannerWebViewClient.java */
/* renamed from: com.mbridge.msdk.mbbanner.view.a */
/* loaded from: classes3.dex */
public final class C7811a extends C7862b {

    /* renamed from: a */
    String f21596a;

    /* renamed from: b */
    List<CampaignEx> f21597b;

    /* renamed from: c */
    InterfaceC7792a f21598c;

    /* renamed from: d */
    private final String f21599d = "BannerWebViewClient";

    public C7811a(String str, List<CampaignEx> list, InterfaceC7792a interfaceC7792a) {
        this.f21596a = str;
        this.f21597b = list;
        this.f21598c = interfaceC7792a;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        try {
            webView.evaluateJavascript("javascript:" + C7349a.m24210a().m24215b(), new ValueCallback<String>() { // from class: com.mbridge.msdk.mbbanner.view.a.1
                @Override // android.webkit.ValueCallback
                public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                }
            });
        } catch (Throwable th) {
            C7712aa.m26196b("BannerWebViewClient", "onPageStarted", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.base.C7862b, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            BaseWebView baseWebView = (BaseWebView) webView;
            if (System.currentTimeMillis() - baseWebView.lastTouchTime > C7362a.f19188c && C7362a.m24538a(this.f21597b.get(0), baseWebView.getUrl(), C7362a.f19187b)) {
                return false;
            }
            if (this.f21597b.size() > 1) {
                C7535b.m25216d().m25238g().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                str = null;
            }
            InterfaceC7792a interfaceC7792a = this.f21598c;
            if (interfaceC7792a != null) {
                interfaceC7792a.mo26699a(false, str);
            }
            return true;
        } catch (Throwable th) {
            C7712aa.m26196b("BannerWebViewClient", "shouldOverrideUrlLoading", th);
            return false;
        }
    }
}
