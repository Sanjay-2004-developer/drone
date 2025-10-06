package com.mbridge.msdk.activity;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.Toast;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.tools.C7726ao;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.foundation.webview.C7760b;

/* loaded from: classes3.dex */
public class DomainMBCommonActivity extends Activity {

    /* renamed from: b */
    private CampaignEx f18659b;
    protected BrowserView browserView;

    /* renamed from: a */
    String f18658a = "";

    /* renamed from: c */
    private BrowserView.InterfaceC7756a f18660c = new BrowserView.InterfaceC7756a() { // from class: com.mbridge.msdk.activity.DomainMBCommonActivity.1
        @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
        /* renamed from: a */
        public final void mo23977a(WebView webView, int i2, String str, String str2) {
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
        /* renamed from: a */
        public final void mo23978a(WebView webView, String str) {
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
        /* renamed from: a */
        public final void mo23976a() {
            DomainMBCommonActivity.this.finish();
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
        /* renamed from: a */
        public final void mo23979a(WebView webView, String str, Bitmap bitmap) {
            C7712aa.m26198d("MBCommonActivity", "onPageStarted  " + str);
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
        /* renamed from: b */
        public final boolean mo23980b(WebView webView, String str) {
            C7712aa.m26198d("MBCommonActivity", "shouldOverrideUrlLoading  " + str);
            if (C7716ae.a.m26238a(str) && C7716ae.a.m26237a(DomainMBCommonActivity.this, str, null)) {
                DomainMBCommonActivity.this.finish();
            }
            return DomainMBCommonActivity.this.m23974a(webView, str);
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
        /* renamed from: c */
        public final void mo23981c(WebView webView, String str) {
            C7712aa.m26198d("MBCommonActivity", "onPageFinished  " + str);
        }
    };

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            requestWindowFeature(1);
        } catch (Throwable th) {
            C7712aa.m26198d("MBCommonActivity", th.getMessage());
        }
        if (C7535b.m25216d().m25238g() == null) {
            C7535b.m25216d().m25229b(getApplicationContext());
        }
        C7535b.m25216d().m25221a((Context) this);
        String stringExtra = getIntent().getStringExtra("url");
        this.f18658a = stringExtra;
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f18659b = (CampaignEx) getIntent().getSerializableExtra("mvcommon");
            if (C7760b.f21317a.containsKey(this.f18658a)) {
                BrowserView browserView = C7760b.f21317a.get(this.f18658a);
                this.browserView = browserView;
                if (browserView != null) {
                    browserView.setListener(this.f18660c);
                }
            } else {
                BrowserView browserView2 = new BrowserView(this, this.f18659b);
                this.browserView = browserView2;
                browserView2.setListener(this.f18660c);
                this.browserView.loadUrl(this.f18658a);
            }
            BrowserView browserView3 = this.browserView;
            if (browserView3 != null) {
                C7726ao.m26337a(browserView3);
                setContentView(this.browserView);
                return;
            }
            return;
        }
        Toast.makeText(this, "Error: no data", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002e A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:3:0x0005, B:7:0x000c, B:10:0x001d, B:16:0x002e, B:18:0x003a, B:43:0x0097, B:45:0x005f, B:46:0x009e, B:48:0x00a4, B:50:0x00ad, B:52:0x00b3, B:54:0x00b9, B:28:0x0066, B:30:0x0072, B:32:0x0080, B:37:0x0090, B:20:0x003e, B:22:0x0048, B:24:0x0052), top: B:2:0x0005, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090 A[Catch: all -> 0x0096, TRY_LEAVE, TryCatch #1 {all -> 0x0096, blocks: (B:28:0x0066, B:30:0x0072, B:32:0x0080, B:37:0x0090), top: B:27:0x0066, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0094  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m23974a(android.webkit.WebView r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = "http"
            java.lang.String r1 = "MBCommonActivity"
            r2 = 0
            boolean r3 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Throwable -> Lc4
            if (r3 == 0) goto Lc
            return r2
        Lc:
            android.net.Uri r3 = android.net.Uri.parse(r10)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r4 = r3.getScheme()     // Catch: java.lang.Throwable -> Lc4
            boolean r4 = r4.equals(r0)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r5 = "https"
            r6 = 1
            if (r4 != 0) goto L2a
            java.lang.String r4 = r3.getScheme()     // Catch: java.lang.Throwable -> Lc4
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> Lc4
            if (r4 == 0) goto L28
            goto L2a
        L28:
            r4 = 0
            goto L2b
        L2a:
            r4 = 1
        L2b:
            if (r4 == 0) goto L2e
            return r2
        L2e:
            java.lang.String r3 = r3.getScheme()     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r4 = "intent"
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> Lc4
            if (r3 == 0) goto L9e
            android.content.Intent r3 = android.content.Intent.parseUri(r10, r6)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r4 = r3.getPackage()     // Catch: java.lang.Throwable -> L5e
            boolean r7 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L5e
            if (r7 != 0) goto L66
            android.content.pm.PackageManager r7 = r8.getPackageManager()     // Catch: java.lang.Throwable -> L5e
            android.content.Intent r4 = r7.getLaunchIntentForPackage(r4)     // Catch: java.lang.Throwable -> L5e
            if (r4 == 0) goto L66
            r4 = 268435456(0x10000000, float:2.5243549E-29)
            r3.setFlags(r4)     // Catch: java.lang.Throwable -> L5e
            r8.startActivityForResult(r3, r2)     // Catch: java.lang.Throwable -> L5e
            r8.finish()     // Catch: java.lang.Throwable -> L5e
            return r6
        L5e:
            r4 = move-exception
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> Lc4
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r1, r4)     // Catch: java.lang.Throwable -> Lc4
        L66:
            java.lang.String r4 = "browser_fallback_url"
            java.lang.String r3 = r3.getStringExtra(r4)     // Catch: java.lang.Throwable -> L96
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L96
            if (r4 != 0) goto L9e
            android.net.Uri r4 = android.net.Uri.parse(r10)     // Catch: java.lang.Throwable -> L96
            java.lang.String r7 = r4.getScheme()     // Catch: java.lang.Throwable -> L96
            boolean r7 = r7.equals(r0)     // Catch: java.lang.Throwable -> L96
            if (r7 != 0) goto L8d
            java.lang.String r4 = r4.getScheme()     // Catch: java.lang.Throwable -> L96
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L96
            if (r4 == 0) goto L8b
            goto L8d
        L8b:
            r4 = 0
            goto L8e
        L8d:
            r4 = 1
        L8e:
            if (r4 == 0) goto L94
            r9.loadUrl(r3)     // Catch: java.lang.Throwable -> L96
            return r2
        L94:
            r10 = r3
            goto L9e
        L96:
            r9 = move-exception
            java.lang.String r9 = r9.getMessage()     // Catch: java.lang.Throwable -> Lc4
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r1, r9)     // Catch: java.lang.Throwable -> Lc4
        L9e:
            boolean r9 = com.mbridge.msdk.click.C7361b.m24536d(r8, r10)     // Catch: java.lang.Throwable -> Lc4
            if (r9 == 0) goto Lad
            java.lang.String r9 = "openDeepLink"
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r1, r9)     // Catch: java.lang.Throwable -> Lc4
            r8.finish()     // Catch: java.lang.Throwable -> Lc4
            return r6
        Lad:
            boolean r9 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Throwable -> Lc4
            if (r9 != 0) goto Lc3
            boolean r9 = r10.startsWith(r0)     // Catch: java.lang.Throwable -> Lc4
            if (r9 != 0) goto Lbf
            boolean r9 = r10.startsWith(r5)     // Catch: java.lang.Throwable -> Lc4
            if (r9 == 0) goto Lc0
        Lbf:
            r2 = 1
        Lc0:
            r9 = r2 ^ 1
            return r9
        Lc3:
            return r2
        Lc4:
            r9 = move-exception
            java.lang.String r9 = r9.getMessage()
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r1, r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.activity.DomainMBCommonActivity.m23974a(android.webkit.WebView, java.lang.String):boolean");
    }
}
