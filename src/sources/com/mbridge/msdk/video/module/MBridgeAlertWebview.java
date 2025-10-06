package com.mbridge.msdk.video.module;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.mbsignalcommon.p379b.C7858b;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.video.signal.factory.C8506b;
import com.mbridge.msdk.videocommon.download.C8528g;
import com.mbridge.msdk.videocommon.download.C8529h;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;

/* loaded from: classes4.dex */
public class MBridgeAlertWebview extends MBridgeH5EndCardView {

    /* renamed from: y */
    private String f23607y;

    public MBridgeAlertWebview(Context context) {
        super(context);
    }

    public MBridgeAlertWebview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    /* renamed from: a */
    protected final String mo28313a() {
        if (TextUtils.isEmpty(this.f23705v)) {
            return "";
        }
        C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f23705v, false);
        String str = C8521c.f24379a;
        this.f23607y = str;
        return !TextUtils.isEmpty(str) ? C8528g.m28933a().m28939b(this.f23607y) : "";
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    public void preLoadData(C8506b c8506b) {
        String mo28313a = mo28313a();
        if (this.f23614f && this.f23610b != null && !TextUtils.isEmpty(mo28313a)) {
            BrowserView.MBDownloadListener mBDownloadListener = new BrowserView.MBDownloadListener(this.f23610b);
            mBDownloadListener.setTitle(this.f23610b.getAppName());
            this.f23700q.setDownloadListener(mBDownloadListener);
            this.f23700q.setCampaignId(this.f23610b.getId());
            setCloseVisible(8);
            this.f23700q.setApiManagerJSFactory(c8506b);
            this.f23700q.setWebViewListener(new C7858b() { // from class: com.mbridge.msdk.video.module.MBridgeAlertWebview.1
                @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                /* renamed from: a */
                public final void mo24038a(WebView webView, String str) {
                    super.mo24038a(webView, str);
                    C7712aa.m26198d("MBridgeAlertWebview", "finish+" + str);
                    C7883g.m27078a().m27080a(webView, "onSignalCommunication", "");
                }

                @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                /* renamed from: a */
                public final void mo24036a(WebView webView, int i2, String str, String str2) {
                    super.mo24036a(webView, i2, str, str2);
                    C7712aa.m26198d("MBridgeAlertWebview", "onReceivedError");
                    if (MBridgeAlertWebview.this.f23704u) {
                        return;
                    }
                    C7712aa.m26192a(MBridgeBaseView.TAG, "onReceivedError,url:" + str2);
                    C7701q.m26136a(MBridgeAlertWebview.this.f23609a, MBridgeAlertWebview.this.f23610b, MBridgeAlertWebview.this.f23607y, MBridgeAlertWebview.this.f23705v, 2, str);
                    MBridgeAlertWebview.this.f23704u = true;
                }

                @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                /* renamed from: a */
                public final void mo24035a(WebView webView, int i2) {
                    String str;
                    super.mo24035a(webView, i2);
                    C7712aa.m26198d("MBridgeAlertWebview", "readyState  :  " + i2);
                    if (MBridgeAlertWebview.this.f23704u) {
                        return;
                    }
                    MBridgeAlertWebview.this.f23703t = i2 == 1;
                    if (MBridgeAlertWebview.this.f23703t) {
                        str = "readyState state is " + i2;
                    } else {
                        str = "";
                    }
                    C7701q.m26136a(MBridgeAlertWebview.this.f23609a, MBridgeAlertWebview.this.f23610b, MBridgeAlertWebview.this.f23607y, MBridgeAlertWebview.this.f23705v, i2, str);
                }
            });
            setHtmlSource(C8529h.m28940a().m28944b(mo28313a));
            this.f23703t = false;
            if (TextUtils.isEmpty(this.f23702s)) {
                C7712aa.m26192a(MBridgeBaseView.TAG, "load url:" + mo28313a);
                this.f23700q.loadUrl(mo28313a);
            } else {
                C7712aa.m26192a(MBridgeBaseView.TAG, "load html...");
                this.f23700q.loadDataWithBaseURL(mo28313a, this.f23702s, "text/html", C7963C.UTF8_NAME, null);
            }
            this.f23700q.setBackgroundColor(0);
            setBackgroundColor(0);
            return;
        }
        this.f23613e.mo28042a(101, "");
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    public void webviewshow() {
        if (this.f23698o != null) {
            this.f23698o.setBackgroundColor(0);
        }
        super.webviewshow();
        C7701q.m26134a(this.f23609a, this.f23610b, this.f23607y, this.f23705v, 2);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    /* renamed from: b */
    protected final RelativeLayout.LayoutParams mo28314b() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        return layoutParams;
    }
}
