package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.out.BaseTrackingListener;

/* compiled from: BackPointBrowserViewListener.java */
/* loaded from: classes3.dex */
public class a implements BrowserView.a {

    /* renamed from: a, reason: collision with root package name */
    private static String f14367a = "a";

    /* renamed from: b, reason: collision with root package name */
    private Context f14368b;

    /* renamed from: c, reason: collision with root package name */
    private BaseTrackingListener f14369c;

    /* renamed from: d, reason: collision with root package name */
    private CampaignEx f14370d;

    /* renamed from: f, reason: collision with root package name */
    private BrowserView f14372f;

    /* renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.click.a f14374h;

    /* renamed from: i, reason: collision with root package name */
    private long f14375i;

    /* renamed from: j, reason: collision with root package name */
    private int f14376j;

    /* renamed from: l, reason: collision with root package name */
    private JumpLoaderResult f14378l;

    /* renamed from: m, reason: collision with root package name */
    private String f14379m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f14380n;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14371e = true;

    /* renamed from: k, reason: collision with root package name */
    private boolean f14377k = false;

    /* renamed from: o, reason: collision with root package name */
    private final Runnable f14381o = new Runnable() { // from class: com.mbridge.msdk.foundation.webview.a.1
        @Override // java.lang.Runnable
        public final void run() {
            aa.d(a.f14367a, "webview js！超时上限：" + a.this.f14376j + "ms");
            if (a.this.f14374h != null && a.this.f14378l != null) {
                a.this.f14378l.setSuccess(false);
                a.this.f14378l.setUrl(a.this.f14379m);
                a.this.f14378l.setType(2);
                a.this.f14378l.setExceptionMsg("linktype 8 time out");
                a.this.f14374h.a(a.this.f14378l, a.this.f14370d, 1, false);
            }
            a aVar = a.this;
            if (aVar.d(null, aVar.f14379m) && !a.this.f14377k) {
                a.this.f14377k = true;
                a aVar2 = a.this;
                aVar2.a(aVar2.f14368b, a.this.f14379m, a.this.f14370d);
            }
            if (a.this.f14369c != null) {
                a.this.f14369c.onFinishRedirection(a.this.f14370d, a.this.f14379m);
            }
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private Handler f14373g = new Handler(Looper.getMainLooper());

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.a
    public final void a() {
    }

    public a(Context context, CampaignEx campaignEx, com.mbridge.msdk.click.a aVar, BrowserView browserView, BaseTrackingListener baseTrackingListener) {
        this.f14376j = 10000;
        this.f14378l = null;
        this.f14368b = context;
        this.f14370d = campaignEx;
        this.f14372f = browserView;
        this.f14369c = baseTrackingListener;
        e b2 = f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        b2 = b2 == null ? f.a().b() : b2;
        this.f14374h = aVar;
        this.f14378l = new JumpLoaderResult();
        this.f14376j = (int) b2.aa();
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.a
    public final void a(WebView webView, String str) {
        if (this.f14375i == 0) {
            this.f14375i = System.currentTimeMillis();
            if (!this.f14380n) {
                this.f14380n = true;
                c();
            }
        }
        this.f14379m = str;
        this.f14371e = true;
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.a
    public final void a(WebView webView, String str, Bitmap bitmap) {
        if (this.f14375i == 0) {
            this.f14375i = System.currentTimeMillis();
            if (!this.f14380n) {
                this.f14380n = true;
                c();
            }
            this.f14377k = false;
        }
        this.f14379m = str;
        this.f14371e = true;
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.a
    public final boolean b(WebView webView, final String str) {
        aa.d(f14367a, "shouldOverrideUrlLoading1  " + str);
        this.f14371e = false;
        if (ae.a.a(str) && ae.a.a(this.f14368b, str, null)) {
            this.f14377k = true;
        }
        boolean e2 = e(webView, str);
        if (e2) {
            this.f14375i = 0L;
            this.f14371e = false;
            d();
            com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.webview.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (a.this.f14374h != null && a.this.f14378l != null) {
                        a.this.f14378l.setSuccess(true);
                        a.this.f14378l.setUrl(str);
                        a.this.f14378l.setType(2);
                        a.this.f14374h.a(a.this.f14378l, a.this.f14370d, 1, true);
                    }
                    if (a.this.f14369c != null) {
                        a.this.f14369c.onFinishRedirection(a.this.f14370d, str);
                    }
                }
            });
        }
        return e2;
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.a
    public final void c(WebView webView, final String str) {
        aa.d(f14367a, "onPageFinished1  " + str);
        if (this.f14371e) {
            this.f14375i = 0L;
            this.f14371e = false;
            com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.webview.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (a.this.f14369c != null) {
                        a.this.f14369c.onFinishRedirection(a.this.f14370d, str);
                    }
                    if (a.this.f14374h == null || a.this.f14378l == null) {
                        return;
                    }
                    a.this.f14378l.setSuccess(true);
                    a.this.f14378l.setUrl(str);
                    a.this.f14378l.setType(2);
                    a.this.f14374h.a(a.this.f14378l, a.this.f14370d, 1, true);
                }
            });
            if (TextUtils.isEmpty(str)) {
                return;
            }
            d();
            Uri parse = Uri.parse(str);
            if (!(parse.getScheme().equals("http") || parse.getScheme().equals("https")) || this.f14377k) {
                return;
            }
            this.f14377k = true;
            a(this.f14368b, str, this.f14370d);
        }
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.a
    public final void a(WebView webView, int i2, final String str, final String str2) {
        aa.c(f14367a, str);
        d();
        com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.webview.a.4
            @Override // java.lang.Runnable
            public final void run() {
                if (a.this.f14369c != null) {
                    a.this.f14369c.onFinishRedirection(a.this.f14370d, str2);
                }
                if (a.this.f14374h == null || a.this.f14378l == null) {
                    return;
                }
                a.this.f14378l.setSuccess(false);
                a.this.f14378l.setUrl(str2);
                a.this.f14378l.setType(2);
                a.this.f14378l.setExceptionMsg(str);
                a.this.f14374h.a(a.this.f14378l, a.this.f14370d, 1, true);
            }
        });
        if (!d(webView, str2) || this.f14377k) {
            return;
        }
        this.f14377k = true;
        a(this.f14368b, str2, this.f14370d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, CampaignEx campaignEx) {
        if (context == null) {
            return;
        }
        String currentLRid = campaignEx != null ? campaignEx.getCurrentLRid() : "";
        try {
            Class.forName("com.mbridge.msdk.activity.MBCommonActivity");
            Intent intent = new Intent(context, Class.forName("com.mbridge.msdk.activity.MBCommonActivity"));
            if (TextUtils.isEmpty(str)) {
                return;
            }
            b.f14390a.put(str, this.f14372f);
            if (ae.a.b(str)) {
                str = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
            }
            intent.putExtra("url", str);
            aa.b("url", "webview url = " + str);
            intent.setFlags(805306368);
            intent.putExtra("mvcommon", campaignEx);
            context.startActivity(intent);
        } catch (Exception unused) {
            ae.a(context, str, this.f14369c, currentLRid);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c A[Catch: all -> 0x00a5, TryCatch #1 {all -> 0x00a5, blocks: (B:3:0x0003, B:7:0x000a, B:10:0x001b, B:16:0x002c, B:18:0x0038, B:40:0x008b, B:42:0x0054, B:43:0x0094, B:45:0x009c, B:20:0x003c, B:22:0x0046, B:27:0x005d, B:29:0x0069, B:31:0x0077), top: B:2:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean d(android.webkit.WebView r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r7 = "http"
            r0 = 1
            boolean r1 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Throwable -> La5
            if (r1 == 0) goto La
            return r0
        La:
            android.net.Uri r1 = android.net.Uri.parse(r8)     // Catch: java.lang.Throwable -> La5
            java.lang.String r2 = r1.getScheme()     // Catch: java.lang.Throwable -> La5
            boolean r2 = r2.equals(r7)     // Catch: java.lang.Throwable -> La5
            java.lang.String r3 = "https"
            r4 = 0
            if (r2 != 0) goto L28
            java.lang.String r2 = r1.getScheme()     // Catch: java.lang.Throwable -> La5
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> La5
            if (r2 == 0) goto L26
            goto L28
        L26:
            r2 = 0
            goto L29
        L28:
            r2 = 1
        L29:
            if (r2 == 0) goto L2c
            return r0
        L2c:
            java.lang.String r1 = r1.getScheme()     // Catch: java.lang.Throwable -> La5
            java.lang.String r2 = "intent"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> La5
            if (r1 == 0) goto L94
            android.content.Intent r1 = android.content.Intent.parseUri(r8, r0)     // Catch: java.lang.Throwable -> La5
            java.lang.String r2 = r1.getPackage()     // Catch: java.lang.Throwable -> L53
            boolean r5 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L53
            if (r5 != 0) goto L5d
            android.content.Context r5 = r6.f14368b     // Catch: java.lang.Throwable -> L53
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.lang.Throwable -> L53
            android.content.Intent r2 = r5.getLaunchIntentForPackage(r2)     // Catch: java.lang.Throwable -> L53
            if (r2 == 0) goto L5d
            return r4
        L53:
            r2 = move-exception
            java.lang.String r5 = com.mbridge.msdk.foundation.webview.a.f14367a     // Catch: java.lang.Throwable -> La5
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> La5
            com.mbridge.msdk.foundation.tools.aa.d(r5, r2)     // Catch: java.lang.Throwable -> La5
        L5d:
            java.lang.String r2 = "browser_fallback_url"
            java.lang.String r1 = r1.getStringExtra(r2)     // Catch: java.lang.Throwable -> L8a
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L8a
            if (r2 != 0) goto L94
            android.net.Uri r2 = android.net.Uri.parse(r8)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r5 = r2.getScheme()     // Catch: java.lang.Throwable -> L8a
            boolean r7 = r5.equals(r7)     // Catch: java.lang.Throwable -> L8a
            if (r7 != 0) goto L84
            java.lang.String r7 = r2.getScheme()     // Catch: java.lang.Throwable -> L8a
            boolean r7 = r7.equals(r3)     // Catch: java.lang.Throwable -> L8a
            if (r7 == 0) goto L82
            goto L84
        L82:
            r7 = 0
            goto L85
        L84:
            r7 = 1
        L85:
            if (r7 == 0) goto L88
            return r0
        L88:
            r8 = r1
            goto L94
        L8a:
            r7 = move-exception
            java.lang.String r1 = com.mbridge.msdk.foundation.webview.a.f14367a     // Catch: java.lang.Throwable -> La5
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> La5
            com.mbridge.msdk.foundation.tools.aa.d(r1, r7)     // Catch: java.lang.Throwable -> La5
        L94:
            android.content.Context r7 = r6.f14368b     // Catch: java.lang.Throwable -> La5
            boolean r7 = com.mbridge.msdk.click.b.d(r7, r8)     // Catch: java.lang.Throwable -> La5
            if (r7 == 0) goto La4
            java.lang.String r7 = com.mbridge.msdk.foundation.webview.a.f14367a     // Catch: java.lang.Throwable -> La5
            java.lang.String r8 = "openDeepLink"
            com.mbridge.msdk.foundation.tools.aa.d(r7, r8)     // Catch: java.lang.Throwable -> La5
            return r4
        La4:
            return r0
        La5:
            r7 = move-exception
            java.lang.String r8 = com.mbridge.msdk.foundation.webview.a.f14367a
            java.lang.String r7 = r7.getMessage()
            com.mbridge.msdk.foundation.tools.aa.d(r8, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.webview.a.d(android.webkit.WebView, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c A[Catch: all -> 0x00b6, TryCatch #0 {all -> 0x00b6, blocks: (B:3:0x0003, B:7:0x000a, B:10:0x001b, B:16:0x002c, B:18:0x0038, B:43:0x009a, B:45:0x0060, B:46:0x00a3, B:48:0x00ab, B:28:0x0069, B:30:0x0075, B:32:0x0083, B:37:0x0093, B:20:0x003c, B:22:0x0046, B:24:0x0052), top: B:2:0x0003, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0093 A[Catch: all -> 0x0099, TRY_LEAVE, TryCatch #1 {all -> 0x0099, blocks: (B:28:0x0069, B:30:0x0075, B:32:0x0083, B:37:0x0093), top: B:27:0x0069, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean e(android.webkit.WebView r8, java.lang.String r9) {
        /*
            r7 = this;
            java.lang.String r0 = "http"
            r1 = 0
            boolean r2 = android.text.TextUtils.isEmpty(r9)     // Catch: java.lang.Throwable -> Lb6
            if (r2 == 0) goto La
            return r1
        La:
            android.net.Uri r2 = android.net.Uri.parse(r9)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r3 = r2.getScheme()     // Catch: java.lang.Throwable -> Lb6
            boolean r3 = r3.equals(r0)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r4 = "https"
            r5 = 1
            if (r3 != 0) goto L28
            java.lang.String r3 = r2.getScheme()     // Catch: java.lang.Throwable -> Lb6
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> Lb6
            if (r3 == 0) goto L26
            goto L28
        L26:
            r3 = 0
            goto L29
        L28:
            r3 = 1
        L29:
            if (r3 == 0) goto L2c
            return r1
        L2c:
            java.lang.String r2 = r2.getScheme()     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r3 = "intent"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> Lb6
            if (r2 == 0) goto La3
            android.content.Intent r2 = android.content.Intent.parseUri(r9, r5)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r3 = r2.getPackage()     // Catch: java.lang.Throwable -> L5f
            boolean r6 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L5f
            if (r6 != 0) goto L69
            android.content.Context r6 = r7.f14368b     // Catch: java.lang.Throwable -> L5f
            android.content.pm.PackageManager r6 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L5f
            android.content.Intent r3 = r6.getLaunchIntentForPackage(r3)     // Catch: java.lang.Throwable -> L5f
            if (r3 == 0) goto L69
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            r2.setFlags(r3)     // Catch: java.lang.Throwable -> L5f
            android.content.Context r3 = r7.f14368b     // Catch: java.lang.Throwable -> L5f
            r3.startActivity(r2)     // Catch: java.lang.Throwable -> L5f
            r7.f14377k = r5     // Catch: java.lang.Throwable -> L5f
            return r5
        L5f:
            r3 = move-exception
            java.lang.String r6 = com.mbridge.msdk.foundation.webview.a.f14367a     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Throwable -> Lb6
            com.mbridge.msdk.foundation.tools.aa.d(r6, r3)     // Catch: java.lang.Throwable -> Lb6
        L69:
            java.lang.String r3 = "browser_fallback_url"
            java.lang.String r2 = r2.getStringExtra(r3)     // Catch: java.lang.Throwable -> L99
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L99
            if (r3 != 0) goto La3
            android.net.Uri r3 = android.net.Uri.parse(r9)     // Catch: java.lang.Throwable -> L99
            java.lang.String r6 = r3.getScheme()     // Catch: java.lang.Throwable -> L99
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L99
            if (r0 != 0) goto L90
            java.lang.String r0 = r3.getScheme()     // Catch: java.lang.Throwable -> L99
            boolean r0 = r0.equals(r4)     // Catch: java.lang.Throwable -> L99
            if (r0 == 0) goto L8e
            goto L90
        L8e:
            r0 = 0
            goto L91
        L90:
            r0 = 1
        L91:
            if (r0 == 0) goto L97
            r8.loadUrl(r2)     // Catch: java.lang.Throwable -> L99
            return r1
        L97:
            r9 = r2
            goto La3
        L99:
            r8 = move-exception
            java.lang.String r0 = com.mbridge.msdk.foundation.webview.a.f14367a     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> Lb6
            com.mbridge.msdk.foundation.tools.aa.d(r0, r8)     // Catch: java.lang.Throwable -> Lb6
        La3:
            android.content.Context r8 = r7.f14368b     // Catch: java.lang.Throwable -> Lb6
            boolean r8 = com.mbridge.msdk.click.b.d(r8, r9)     // Catch: java.lang.Throwable -> Lb6
            if (r8 == 0) goto Lb5
            java.lang.String r8 = com.mbridge.msdk.foundation.webview.a.f14367a     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r9 = "openDeepLink"
            com.mbridge.msdk.foundation.tools.aa.d(r8, r9)     // Catch: java.lang.Throwable -> Lb6
            r7.f14377k = r5     // Catch: java.lang.Throwable -> Lb6
            return r5
        Lb5:
            return r1
        Lb6:
            r8 = move-exception
            java.lang.String r9 = com.mbridge.msdk.foundation.webview.a.f14367a
            java.lang.String r8 = r8.getMessage()
            com.mbridge.msdk.foundation.tools.aa.d(r9, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.webview.a.e(android.webkit.WebView, java.lang.String):boolean");
    }

    private void c() {
        this.f14373g.postDelayed(this.f14381o, this.f14376j);
    }

    private void d() {
        this.f14373g.removeCallbacks(this.f14381o);
    }
}
