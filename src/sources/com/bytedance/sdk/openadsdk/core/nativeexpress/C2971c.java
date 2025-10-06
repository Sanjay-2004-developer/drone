package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.view.ViewGroup;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BrandBannerWebViewPool.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.c */
/* loaded from: classes2.dex */
public class C2971c {

    /* renamed from: b */
    private static int f11706b;

    /* renamed from: c */
    private static volatile C2971c f11707c;

    /* renamed from: a */
    private final List<DspHtmlWebView> f11708a = new ArrayList();

    /* renamed from: a */
    public static C2971c m16645a() {
        if (f11707c == null) {
            synchronized (C2971c.class) {
                if (f11707c == null) {
                    f11707c = new C2971c();
                }
            }
        }
        return f11707c;
    }

    /* renamed from: b */
    public DspHtmlWebView m16647b() {
        DspHtmlWebView remove;
        if (m16649c() > 0 && (remove = this.f11708a.remove(0)) != null) {
            return remove;
        }
        return null;
    }

    /* renamed from: a */
    public void m16646a(DspHtmlWebView dspHtmlWebView) {
        if (dspHtmlWebView != null) {
            m16648b(dspHtmlWebView);
        }
    }

    /* renamed from: b */
    public void m16648b(DspHtmlWebView dspHtmlWebView) {
        if (dspHtmlWebView != null) {
            if (this.f11708a.size() >= f11706b) {
                dspHtmlWebView.mo13602l();
            } else {
                if (this.f11708a.contains(dspHtmlWebView)) {
                    return;
                }
                m16650c(dspHtmlWebView);
                this.f11708a.add(dspHtmlWebView);
            }
        }
    }

    /* renamed from: c */
    public int m16649c() {
        return this.f11708a.size();
    }

    /* renamed from: c */
    public void m16650c(DspHtmlWebView dspHtmlWebView) {
        if (dspHtmlWebView == null || dspHtmlWebView.getWebView() == null) {
            return;
        }
        if (dspHtmlWebView.getParent() != null) {
            ((ViewGroup) dspHtmlWebView.getParent()).removeView(dspHtmlWebView);
        }
        try {
            dspHtmlWebView.removeAllViews();
            dspHtmlWebView.m13592c();
            dspHtmlWebView.setWebChromeClient(null);
            dspHtmlWebView.setWebViewClient(null);
            dspHtmlWebView.setDownloadListener(null);
            dspHtmlWebView.setDefaultTextEncodingName(C7963C.UTF8_NAME);
            dspHtmlWebView.setAllowFileAccess(false);
            dspHtmlWebView.setJavaScriptEnabled(true);
            dspHtmlWebView.setAppCacheEnabled(true);
            dspHtmlWebView.setDatabaseEnabled(true);
            dspHtmlWebView.setSupportZoom(false);
            dspHtmlWebView.getWebView().setLayerType(0, null);
            dspHtmlWebView.setBackgroundColor(0);
            dspHtmlWebView.getWebView().setHorizontalScrollBarEnabled(false);
            dspHtmlWebView.getWebView().setHorizontalScrollbarOverlay(false);
            dspHtmlWebView.getWebView().setVerticalScrollBarEnabled(false);
            dspHtmlWebView.getWebView().setVerticalScrollbarOverlay(false);
            dspHtmlWebView.m13588a(true);
            dspHtmlWebView.m13600j();
            dspHtmlWebView.setMixedContentMode(0);
        } catch (Exception unused) {
        }
    }
}
