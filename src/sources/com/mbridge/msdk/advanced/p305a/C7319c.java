package com.mbridge.msdk.advanced.p305a;

import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.advanced.common.C7326b;
import com.mbridge.msdk.advanced.common.C7327c;
import com.mbridge.msdk.advanced.p307c.C7324a;
import com.mbridge.msdk.advanced.p309js.C7336a;
import com.mbridge.msdk.advanced.p309js.C7337b;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7544f;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbsignalcommon.p379b.C7858b;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ResManager.java */
/* renamed from: com.mbridge.msdk.advanced.a.c */
/* loaded from: classes3.dex */
public final class C7319c {

    /* renamed from: a */
    public static C7544f f18762a = C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g()));

    /* renamed from: b */
    private static String f18763b = "ResManager";

    /* renamed from: c */
    private static int f18764c = 1;

    /* renamed from: a */
    public static CampaignEx m24075a(MBNativeAdvancedView mBNativeAdvancedView, String str, String str2, String str3, int i2, boolean z, boolean z2) {
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b == null) {
            m24393b = C7354f.m24384a().m24392b();
        }
        long m24263W = m24393b.m24263W() * 1000;
        long m24257Q = m24393b.m24257Q() * 1000;
        if (f18762a == null) {
            f18762a = C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g()));
        }
        f18762a.m25322b(m24257Q, str2);
        if (f18762a == null) {
            f18762a = C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g()));
        }
        List<CampaignEx> m25320b = f18762a.m25320b(str2, 0, 0, f18764c);
        if (m25320b == null || m25320b.size() <= 0) {
            return null;
        }
        CampaignEx campaignEx = m25320b.get(0);
        if (TextUtils.isEmpty(campaignEx.getAdZip()) && TextUtils.isEmpty(campaignEx.getAdHtml())) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - m24263W;
        if (!z) {
            if ((campaignEx.getPlct() > 0 && (campaignEx.getPlct() * 1000) + campaignEx.getTimestamp() >= currentTimeMillis) || (campaignEx.getPlct() <= 0 && campaignEx.getTimestamp() >= j2)) {
                if (!m24081a(mBNativeAdvancedView, campaignEx, str, str2, i2, z2)) {
                    return null;
                }
                C7712aa.m26198d(f18763b, "cache campain is picked:" + campaignEx.getAppName());
                return m24076a(campaignEx);
            }
            if (campaignEx.isSpareOffer(m24263W, m24257Q) || mBNativeAdvancedView == null) {
                return null;
            }
            mBNativeAdvancedView.setVisibility(8);
            return null;
        }
        if ((campaignEx.getPlct() > 0 && (campaignEx.getPlct() * 1000) + campaignEx.getTimestamp() >= currentTimeMillis) || (campaignEx.getPlct() <= 0 && campaignEx.getTimestamp() >= j2)) {
            if (!m24081a(mBNativeAdvancedView, campaignEx, str, str2, i2, z2)) {
                return null;
            }
            C7712aa.m26198d(f18763b, "cache campain is picked:" + campaignEx.getAppName());
            return m24076a(campaignEx);
        }
        if (m24081a(mBNativeAdvancedView, campaignEx, str, str2, i2, z2) && campaignEx.isSpareOffer(m24263W, m24257Q)) {
            return m24076a(campaignEx);
        }
        if (campaignEx.isSpareOffer(m24263W, m24257Q) || mBNativeAdvancedView == null) {
            return null;
        }
        mBNativeAdvancedView.setVisibility(8);
        return null;
    }

    /* renamed from: a */
    private static CampaignEx m24076a(CampaignEx campaignEx) {
        if (!TextUtils.isEmpty(campaignEx.getAdZip()) || (!TextUtils.isEmpty(campaignEx.getAdHtml()) && campaignEx.getAdHtml().contains("<MBTPLMARK>"))) {
            campaignEx.setHasMBTplMark(true);
            campaignEx.setIsMraid(false);
        } else {
            campaignEx.setHasMBTplMark(false);
            campaignEx.setIsMraid(true);
        }
        return campaignEx;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009a, code lost:
    
        if (r17 == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0022, code lost:
    
        if (r0 != false) goto L10;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m24081a(com.mbridge.msdk.advanced.view.MBNativeAdvancedView r12, com.mbridge.msdk.foundation.entity.CampaignEx r13, java.lang.String r14, java.lang.String r15, int r16, boolean r17) {
        /*
            r6 = r12
            r7 = r14
            r8 = r15
            r9 = 0
            if (r13 == 0) goto Lfc
            r12.clearResState()
            java.lang.String r0 = r13.getVideoUrlEncode()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r10 = 1
            if (r0 != 0) goto L25
            com.mbridge.msdk.videocommon.download.c r0 = com.mbridge.msdk.videocommon.download.C8524c.getInstance()
            r1 = 298(0x12a, float:4.18E-43)
            boolean r2 = r13.isBidCampaign()
            boolean r0 = r0.m28923a(r1, r15, r2)
            if (r0 == 0) goto L29
            goto L26
        L25:
            r0 = 1
        L26:
            r12.setVideoReady(r10)
        L29:
            r11 = r0
            java.lang.String r0 = r13.getendcard_url()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4f
            boolean r0 = r12.isEndCardReady()
            if (r0 != 0) goto L4f
            com.mbridge.msdk.videocommon.download.g r0 = com.mbridge.msdk.videocommon.download.C8528g.m28933a()
            java.lang.String r1 = r13.getendcard_url()
            java.lang.String r0 = r0.m28939b(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4f
            r12.setEndCardReady(r10)
        L4f:
            java.lang.String r0 = r13.getAdZip()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L9d
            boolean r0 = r12.isH5Ready()
            if (r0 != 0) goto L9d
            com.mbridge.msdk.videocommon.download.g r0 = com.mbridge.msdk.videocommon.download.C8528g.m28933a()
            java.lang.String r1 = r13.getAdZip()
            java.lang.String r1 = r0.m28939b(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L9c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r14)
            r0.append(r15)
            java.lang.String r2 = r13.getRequestId()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            boolean r0 = com.mbridge.msdk.advanced.common.C7326b.m24137a(r0)
            if (r0 == 0) goto L91
            r12.setH5Ready(r10)
            goto L9d
        L91:
            r0 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            m24077a(r0, r1, r2, r3, r4, r5)
            if (r17 != 0) goto L9d
        L9c:
            r11 = 0
        L9d:
            java.lang.String r0 = r13.getAdZip()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Lfb
            java.lang.String r0 = r13.getAdHtml()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lfb
            boolean r0 = r12.isH5Ready()
            if (r0 != 0) goto Lfb
            java.lang.String r0 = r13.getAdHtml()
            java.lang.String r1 = m24082b(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Lfc
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r14)
            r0.append(r15)
            java.lang.String r2 = r13.getRequestId()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            boolean r0 = com.mbridge.msdk.advanced.common.C7326b.m24137a(r0)
            if (r0 == 0) goto Lef
            r12.setH5Ready(r10)
            boolean r0 = r13.isMraid()
            if (r0 == 0) goto Led
            r12.setVideoReady(r10)
        Led:
            r9 = 1
            goto Lfc
        Lef:
            r0 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            m24077a(r0, r1, r2, r3, r4, r5)
            if (r17 != 0) goto Lfb
            goto Lfc
        Lfb:
            r9 = r11
        Lfc:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.advanced.p305a.C7319c.m24081a(com.mbridge.msdk.advanced.view.MBNativeAdvancedView, com.mbridge.msdk.foundation.entity.CampaignEx, java.lang.String, java.lang.String, int, boolean):boolean");
    }

    /* renamed from: a */
    private static void m24077a(final MBNativeAdvancedView mBNativeAdvancedView, final String str, final CampaignEx campaignEx, final String str2, final String str3, int i2) {
        if (mBNativeAdvancedView == null || mBNativeAdvancedView.getAdvancedNativeWebview() == null) {
            return;
        }
        C7324a.m24130a(C7327c.m24139a().m24146c(campaignEx.getId()).m24147d(campaignEx.getRequestId()).m24150g(campaignEx.getRequestIdNotice()).m24144b(str3).m24141a(campaignEx.isBidCampaign()), str3);
        C7337b c7337b = new C7337b(mBNativeAdvancedView.getContext(), str2, str3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        c7337b.m24175a(arrayList);
        c7337b.m24172a(i2);
        mBNativeAdvancedView.setAdvancedNativeSignalCommunicationImpl(c7337b);
        final MBNativeAdvancedWebview advancedNativeWebview = mBNativeAdvancedView.getAdvancedNativeWebview();
        final long currentTimeMillis = System.currentTimeMillis();
        advancedNativeWebview.setWebViewListener(new C7858b() { // from class: com.mbridge.msdk.advanced.a.c.1
            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24035a(WebView webView, int i3) {
                super.mo24035a(webView, i3);
                if (i3 == 1) {
                    C7326b.m24136a(str2 + str3 + campaignEx.getRequestId(), true);
                    mBNativeAdvancedView.setH5Ready(true);
                    C7324a.m24129a(C7535b.m25216d().m25238g(), campaignEx, str3, "", currentTimeMillis, 1);
                    return;
                }
                mBNativeAdvancedView.setH5Ready(false);
                C7324a.m24129a(C7535b.m25216d().m25238g(), campaignEx, str3, "readyState 2", currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24036a(WebView webView, int i3, String str4, String str5) {
                super.mo24036a(webView, i3, str4, str5);
                mBNativeAdvancedView.setH5Ready(false);
                C7324a.m24129a(C7535b.m25216d().m25238g(), campaignEx, str3, "error code:" + i3 + str4, currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24037a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.mo24037a(webView, sslErrorHandler, sslError);
                mBNativeAdvancedView.setH5Ready(false);
                C7324a.m24129a(C7535b.m25216d().m25238g(), campaignEx, str3, "error url:" + sslError.getUrl(), currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24038a(WebView webView, String str4) {
                super.mo24038a(webView, str4);
                if (!campaignEx.isHasMBTplMark()) {
                    C7326b.m24136a(str2 + str3 + campaignEx.getRequestId(), true);
                    mBNativeAdvancedView.setH5Ready(true);
                    C7324a.m24129a(C7535b.m25216d().m25238g(), campaignEx, str3, "", currentTimeMillis, 1);
                }
                C7336a.m24165a(webView);
            }
        });
        if (!advancedNativeWebview.isDestoryed()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mbridge.msdk.advanced.a.c.2
                @Override // java.lang.Runnable
                public final void run() {
                    MBNativeAdvancedWebview.this.loadUrl(str);
                }
            });
        } else {
            mBNativeAdvancedView.setH5Ready(false);
            C7324a.m24129a(C7535b.m25216d().m25238g(), campaignEx, str3, "webview had destory", currentTimeMillis, 3);
        }
    }

    /* renamed from: b */
    private static String m24082b(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return "";
            }
            return "file:///" + file.getAbsolutePath();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Exception e2) {
                e2.getMessage();
                return "";
            }
        }
    }

    /* renamed from: a */
    public static boolean m24080a(MBNativeAdvancedView mBNativeAdvancedView, CampaignEx campaignEx, String str, String str2) {
        boolean z;
        boolean z2 = false;
        if (mBNativeAdvancedView == null) {
            C7712aa.m26198d(f18763b, "mbAdvancedNativeView  is null");
            return false;
        }
        if (TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            z = true;
        } else {
            z = mBNativeAdvancedView.isVideoReady();
            C7712aa.m26198d(f18763b, "isReady isVideoReady:" + z);
        }
        if (z && !TextUtils.isEmpty(campaignEx.getAdZip())) {
            z = C7326b.m24137a(str + str2 + campaignEx.getRequestId());
            String str3 = f18763b;
            StringBuilder sb = new StringBuilder("isReady getAdZip:");
            sb.append(z);
            C7712aa.m26198d(str3, sb.toString());
        }
        if (z && TextUtils.isEmpty(campaignEx.getAdZip()) && !TextUtils.isEmpty(campaignEx.getAdHtml())) {
            z = C7326b.m24137a(str + str2 + campaignEx.getRequestId());
            String str4 = f18763b;
            StringBuilder sb2 = new StringBuilder("isReady getAdHtml:");
            sb2.append(z);
            C7712aa.m26198d(str4, sb2.toString());
        }
        if (TextUtils.isEmpty(campaignEx.getAdZip()) && TextUtils.isEmpty(campaignEx.getAdHtml())) {
            C7712aa.m26198d(f18763b, "isReady getAdHtml  getAdZip all are empty");
        } else {
            z2 = z;
        }
        if (!z2 || TextUtils.isEmpty(campaignEx.getendcard_url())) {
            return z2;
        }
        boolean isEndCardReady = mBNativeAdvancedView.isEndCardReady();
        C7712aa.m26198d(f18763b, "isReady isEndCardReady:" + isEndCardReady);
        return isEndCardReady;
    }

    /* renamed from: a */
    public static void m24078a(CampaignEx campaignEx, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        if (f18762a == null) {
            f18762a = C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g()));
        }
        f18762a.m25325b(arrayList, str);
    }

    /* renamed from: a */
    public static void m24079a(String str) {
        if (f18762a == null) {
            f18762a = C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g()));
        }
        f18762a.m25305a(str, 0, f18764c);
    }
}
