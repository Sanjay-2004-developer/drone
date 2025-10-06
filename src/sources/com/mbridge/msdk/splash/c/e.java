package com.mbridge.msdk.splash.c;

import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.n;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.splash.view.MBSplashWebview;
import java.util.ArrayList;

/* compiled from: WebViewRenderManager.java */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private boolean f15660a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f15661b;

    /* compiled from: WebViewRenderManager.java */
    public interface b {
        void a();

        void a(int i2);

        void a(String str);
    }

    private e() {
        this.f15660a = false;
        this.f15661b = false;
    }

    /* compiled from: WebViewRenderManager.java */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final e f15668a = new e();
    }

    public final void a() {
        this.f15660a = false;
        this.f15661b = false;
    }

    public final void a(final MBSplashView mBSplashView, c cVar, final b bVar) {
        String requestId;
        if (mBSplashView == null || cVar == null) {
            return;
        }
        final String c2 = cVar.c();
        String b2 = cVar.b();
        final CampaignEx d2 = cVar.d();
        String a2 = cVar.a();
        boolean e2 = cVar.e();
        int f2 = cVar.f();
        MBSplashWebview splashWebview = mBSplashView.getSplashWebview();
        if (splashWebview == null) {
            return;
        }
        com.mbridge.msdk.splash.signal.b bVar2 = new com.mbridge.msdk.splash.signal.b(mBSplashView.getContext(), b2, c2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(d2);
        bVar2.a(arrayList);
        bVar2.a(e2 ? 1 : 0);
        bVar2.b(f2);
        mBSplashView.setSplashSignalCommunicationImpl(bVar2);
        if (TextUtils.isEmpty(d2.getRequestId())) {
            requestId = d2.getRequestIdNotice();
        } else {
            requestId = d2.getRequestId();
        }
        String requestId2 = splashWebview.getRequestId();
        aa.d("WebViewRenderManager", "CampaignEx RequestId = " + requestId + " WebView RequestId = " + requestId2);
        if (!TextUtils.isEmpty(requestId2) && requestId2.equals(requestId) && (this.f15660a || this.f15661b)) {
            mBSplashView.setH5Ready(true);
            if (bVar != null) {
                bVar.a(1);
                return;
            }
            return;
        }
        a();
        splashWebview.setRequestId(requestId);
        com.mbridge.msdk.splash.a.b a3 = com.mbridge.msdk.splash.a.b.a().c(d2.getId()).d(d2.getRequestId()).g(d2.getRequestIdNotice()).b(c2).a(d2.isBidCampaign());
        if (a3 != null) {
            a3.a("2000067");
            if (k.a().c()) {
                k.a().a(a3.b());
            } else {
                n.a(a3.b(), com.mbridge.msdk.foundation.controller.b.d().g(), c2);
            }
        }
        final long currentTimeMillis = System.currentTimeMillis();
        splashWebview.setWebViewListener(new com.mbridge.msdk.mbsignalcommon.b.b() { // from class: com.mbridge.msdk.splash.c.e.1
            @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
            public final void a(WebView webView, int i2) {
                super.a(webView, i2);
                b bVar3 = bVar;
                if (bVar3 != null) {
                    bVar3.a(i2);
                }
                if (i2 == 1) {
                    e.this.f15660a = true;
                    mBSplashView.setH5Ready(true);
                    com.mbridge.msdk.splash.e.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), d2, c2, "", currentTimeMillis, 1);
                    com.mbridge.msdk.splash.e.a.a(d2, c2);
                    return;
                }
                e.this.f15660a = false;
                mBSplashView.setH5Ready(false);
                com.mbridge.msdk.splash.e.a.a(d2, "readyState 2", c2);
                com.mbridge.msdk.splash.e.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), d2, c2, "readyState 2", currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
            public final void a(WebView webView, int i2, String str, String str2) {
                super.a(webView, i2, str, str2);
                b bVar3 = bVar;
                if (bVar3 != null) {
                    bVar3.a(str);
                }
                e.this.a();
                mBSplashView.setH5Ready(false);
                com.mbridge.msdk.splash.e.a.a(d2, "error code:" + i2 + str, c2);
                com.mbridge.msdk.splash.e.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), d2, c2, "error code:" + i2 + str, currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
            public final void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.a(webView, sslErrorHandler, sslError);
                b bVar3 = bVar;
                if (bVar3 != null) {
                    bVar3.a(sslError.toString());
                }
                e.this.a();
                mBSplashView.setH5Ready(false);
                com.mbridge.msdk.splash.e.a.a(d2, "error url:" + sslError.getUrl(), c2);
                com.mbridge.msdk.splash.e.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), d2, c2, "error url:" + sslError.getUrl(), currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
            public final void a(WebView webView, String str) {
                super.a(webView, str);
                b bVar3 = bVar;
                if (bVar3 != null) {
                    bVar3.a();
                }
                e.this.f15661b = true;
                if (!d2.isHasMBTplMark()) {
                    mBSplashView.setH5Ready(true);
                    com.mbridge.msdk.splash.e.a.a(d2, c2);
                    com.mbridge.msdk.splash.e.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), d2, c2, "", currentTimeMillis, 1);
                }
                com.mbridge.msdk.splash.signal.c.a(webView);
            }
        });
        if (!splashWebview.isDestoryed()) {
            splashWebview.loadUrl(a2);
        } else {
            mBSplashView.setH5Ready(false);
            com.mbridge.msdk.splash.e.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), d2, c2, "webview had destory", currentTimeMillis, 3);
        }
    }

    /* compiled from: WebViewRenderManager.java */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private String f15669a;

        /* renamed from: b, reason: collision with root package name */
        private String f15670b;

        /* renamed from: c, reason: collision with root package name */
        private CampaignEx f15671c;

        /* renamed from: d, reason: collision with root package name */
        private String f15672d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f15673e;

        /* renamed from: f, reason: collision with root package name */
        private int f15674f;

        public final String a() {
            return this.f15672d;
        }

        public final void a(String str) {
            this.f15672d = str;
        }

        public final String b() {
            return this.f15669a;
        }

        public final void b(String str) {
            this.f15669a = str;
        }

        public final String c() {
            return this.f15670b;
        }

        public final void c(String str) {
            this.f15670b = str;
        }

        public final CampaignEx d() {
            return this.f15671c;
        }

        public final void a(CampaignEx campaignEx) {
            this.f15671c = campaignEx;
        }

        public final boolean e() {
            return this.f15673e;
        }

        public final void a(boolean z) {
            this.f15673e = z;
        }

        public final int f() {
            return this.f15674f;
        }

        public final void a(int i2) {
            this.f15674f = i2;
        }
    }
}
