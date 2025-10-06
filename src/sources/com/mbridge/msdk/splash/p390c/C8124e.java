package com.mbridge.msdk.splash.p390c;

import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbsignalcommon.p379b.C7858b;
import com.mbridge.msdk.splash.p387a.C8117b;
import com.mbridge.msdk.splash.p392e.C8129a;
import com.mbridge.msdk.splash.signal.C8139b;
import com.mbridge.msdk.splash.signal.C8140c;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.splash.view.MBSplashWebview;
import java.util.ArrayList;

/* compiled from: WebViewRenderManager.java */
/* renamed from: com.mbridge.msdk.splash.c.e */
/* loaded from: classes3.dex */
public final class C8124e {

    /* renamed from: a */
    private boolean f22833a;

    /* renamed from: b */
    private boolean f22834b;

    /* compiled from: WebViewRenderManager.java */
    /* renamed from: com.mbridge.msdk.splash.c.e$b */
    public interface b {
        /* renamed from: a */
        void mo27675a();

        /* renamed from: a */
        void mo27676a(int i2);

        /* renamed from: a */
        void mo27677a(String str);
    }

    private C8124e() {
        this.f22833a = false;
        this.f22834b = false;
    }

    /* compiled from: WebViewRenderManager.java */
    /* renamed from: com.mbridge.msdk.splash.c.e$a */
    static class a {

        /* renamed from: a */
        private static final C8124e f22841a = new C8124e();
    }

    /* renamed from: a */
    public final void m27722a() {
        this.f22833a = false;
        this.f22834b = false;
    }

    /* renamed from: a */
    public final void m27723a(final MBSplashView mBSplashView, c cVar, final b bVar) {
        String requestId;
        if (mBSplashView == null || cVar == null) {
            return;
        }
        final String m27732c = cVar.m27732c();
        String m27730b = cVar.m27730b();
        final CampaignEx m27734d = cVar.m27734d();
        String m27725a = cVar.m27725a();
        boolean m27735e = cVar.m27735e();
        int m27736f = cVar.m27736f();
        MBSplashWebview splashWebview = mBSplashView.getSplashWebview();
        if (splashWebview == null) {
            return;
        }
        C8139b c8139b = new C8139b(mBSplashView.getContext(), m27730b, m27732c);
        ArrayList arrayList = new ArrayList();
        arrayList.add(m27734d);
        c8139b.m27821a(arrayList);
        c8139b.m27817a(m27735e ? 1 : 0);
        c8139b.m27823b(m27736f);
        mBSplashView.setSplashSignalCommunicationImpl(c8139b);
        if (TextUtils.isEmpty(m27734d.getRequestId())) {
            requestId = m27734d.getRequestIdNotice();
        } else {
            requestId = m27734d.getRequestId();
        }
        String requestId2 = splashWebview.getRequestId();
        C7712aa.m26198d("WebViewRenderManager", "CampaignEx RequestId = " + requestId + " WebView RequestId = " + requestId2);
        if (!TextUtils.isEmpty(requestId2) && requestId2.equals(requestId) && (this.f22833a || this.f22834b)) {
            mBSplashView.setH5Ready(true);
            if (bVar != null) {
                bVar.mo27676a(1);
                return;
            }
            return;
        }
        m27722a();
        splashWebview.setRequestId(requestId);
        C8117b m27561a = C8117b.m27559a().m27566c(m27734d.getId()).m27567d(m27734d.getRequestId()).m27570g(m27734d.getRequestIdNotice()).m27564b(m27732c).m27561a(m27734d.isBidCampaign());
        if (m27561a != null) {
            m27561a.m27560a("2000067");
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(m27561a.m27565b());
            } else {
                C7698n.m26105a(m27561a.m27565b(), C7535b.m25216d().m25238g(), m27732c);
            }
        }
        final long currentTimeMillis = System.currentTimeMillis();
        splashWebview.setWebViewListener(new C7858b() { // from class: com.mbridge.msdk.splash.c.e.1
            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24035a(WebView webView, int i2) {
                super.mo24035a(webView, i2);
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.mo27676a(i2);
                }
                if (i2 == 1) {
                    C8124e.this.f22833a = true;
                    mBSplashView.setH5Ready(true);
                    C8129a.m27791a(C7535b.m25216d().m25238g(), m27734d, m27732c, "", currentTimeMillis, 1);
                    C8129a.m27792a(m27734d, m27732c);
                    return;
                }
                C8124e.this.f22833a = false;
                mBSplashView.setH5Ready(false);
                C8129a.m27794a(m27734d, "readyState 2", m27732c);
                C8129a.m27791a(C7535b.m25216d().m25238g(), m27734d, m27732c, "readyState 2", currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24036a(WebView webView, int i2, String str, String str2) {
                super.mo24036a(webView, i2, str, str2);
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.mo27677a(str);
                }
                C8124e.this.m27722a();
                mBSplashView.setH5Ready(false);
                C8129a.m27794a(m27734d, "error code:" + i2 + str, m27732c);
                C8129a.m27791a(C7535b.m25216d().m25238g(), m27734d, m27732c, "error code:" + i2 + str, currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24037a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.mo24037a(webView, sslErrorHandler, sslError);
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.mo27677a(sslError.toString());
                }
                C8124e.this.m27722a();
                mBSplashView.setH5Ready(false);
                C8129a.m27794a(m27734d, "error url:" + sslError.getUrl(), m27732c);
                C8129a.m27791a(C7535b.m25216d().m25238g(), m27734d, m27732c, "error url:" + sslError.getUrl(), currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24038a(WebView webView, String str) {
                super.mo24038a(webView, str);
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.mo27675a();
                }
                C8124e.this.f22834b = true;
                if (!m27734d.isHasMBTplMark()) {
                    mBSplashView.setH5Ready(true);
                    C8129a.m27792a(m27734d, m27732c);
                    C8129a.m27791a(C7535b.m25216d().m25238g(), m27734d, m27732c, "", currentTimeMillis, 1);
                }
                C8140c.m27837a(webView);
            }
        });
        if (!splashWebview.isDestoryed()) {
            splashWebview.loadUrl(m27725a);
        } else {
            mBSplashView.setH5Ready(false);
            C8129a.m27791a(C7535b.m25216d().m25238g(), m27734d, m27732c, "webview had destory", currentTimeMillis, 3);
        }
    }

    /* compiled from: WebViewRenderManager.java */
    /* renamed from: com.mbridge.msdk.splash.c.e$c */
    public static class c {

        /* renamed from: a */
        private String f22842a;

        /* renamed from: b */
        private String f22843b;

        /* renamed from: c */
        private CampaignEx f22844c;

        /* renamed from: d */
        private String f22845d;

        /* renamed from: e */
        private boolean f22846e;

        /* renamed from: f */
        private int f22847f;

        /* renamed from: a */
        public final String m27725a() {
            return this.f22845d;
        }

        /* renamed from: a */
        public final void m27728a(String str) {
            this.f22845d = str;
        }

        /* renamed from: b */
        public final String m27730b() {
            return this.f22842a;
        }

        /* renamed from: b */
        public final void m27731b(String str) {
            this.f22842a = str;
        }

        /* renamed from: c */
        public final String m27732c() {
            return this.f22843b;
        }

        /* renamed from: c */
        public final void m27733c(String str) {
            this.f22843b = str;
        }

        /* renamed from: d */
        public final CampaignEx m27734d() {
            return this.f22844c;
        }

        /* renamed from: a */
        public final void m27727a(CampaignEx campaignEx) {
            this.f22844c = campaignEx;
        }

        /* renamed from: e */
        public final boolean m27735e() {
            return this.f22846e;
        }

        /* renamed from: a */
        public final void m27729a(boolean z) {
            this.f22846e = z;
        }

        /* renamed from: f */
        public final int m27736f() {
            return this.f22847f;
        }

        /* renamed from: a */
        public final void m27726a(int i2) {
            this.f22847f = i2;
        }
    }
}
