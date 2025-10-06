package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;

/* compiled from: BackPointBrowserViewListener.java */
/* renamed from: com.mbridge.msdk.foundation.webview.a */
/* loaded from: classes3.dex */
public class C7759a implements BrowserView.InterfaceC7756a {

    /* renamed from: a */
    private static String f21294a = "a";

    /* renamed from: b */
    private Context f21295b;

    /* renamed from: c */
    private BaseTrackingListener f21296c;

    /* renamed from: d */
    private CampaignEx f21297d;

    /* renamed from: f */
    private BrowserView f21299f;

    /* renamed from: h */
    private C7357a f21301h;

    /* renamed from: i */
    private long f21302i;

    /* renamed from: j */
    private int f21303j;

    /* renamed from: l */
    private JumpLoaderResult f21305l;

    /* renamed from: m */
    private String f21306m;

    /* renamed from: n */
    private boolean f21307n;

    /* renamed from: e */
    private boolean f21298e = true;

    /* renamed from: k */
    private boolean f21304k = false;

    /* renamed from: o */
    private final Runnable f21308o = new Runnable() { // from class: com.mbridge.msdk.foundation.webview.a.1
        @Override // java.lang.Runnable
        public final void run() {
            C7712aa.m26198d(C7759a.f21294a, "webview js！超时上限：" + C7759a.this.f21303j + "ms");
            if (C7759a.this.f21301h != null && C7759a.this.f21305l != null) {
                C7759a.this.f21305l.setSuccess(false);
                C7759a.this.f21305l.setUrl(C7759a.this.f21306m);
                C7759a.this.f21305l.setType(2);
                C7759a.this.f21305l.setExceptionMsg("linktype 8 time out");
                C7759a.this.f21301h.m24481a(C7759a.this.f21305l, C7759a.this.f21297d, 1, false);
            }
            C7759a c7759a = C7759a.this;
            if (c7759a.m26514d(null, c7759a.f21306m) && !C7759a.this.f21304k) {
                C7759a.this.f21304k = true;
                C7759a c7759a2 = C7759a.this;
                c7759a2.m26504a(c7759a2.f21295b, C7759a.this.f21306m, C7759a.this.f21297d);
            }
            if (C7759a.this.f21296c != null) {
                C7759a.this.f21296c.onFinishRedirection(C7759a.this.f21297d, C7759a.this.f21306m);
            }
        }
    };

    /* renamed from: g */
    private Handler f21300g = new Handler(Looper.getMainLooper());

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
    /* renamed from: a */
    public final void mo23976a() {
    }

    public C7759a(Context context, CampaignEx campaignEx, C7357a c7357a, BrowserView browserView, BaseTrackingListener baseTrackingListener) {
        this.f21303j = 10000;
        this.f21305l = null;
        this.f21295b = context;
        this.f21297d = campaignEx;
        this.f21299f = browserView;
        this.f21296c = baseTrackingListener;
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        m24393b = m24393b == null ? C7354f.m24384a().m24392b() : m24393b;
        this.f21301h = c7357a;
        this.f21305l = new JumpLoaderResult();
        this.f21303j = (int) m24393b.m24285aa();
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
    /* renamed from: a */
    public final void mo23978a(WebView webView, String str) {
        if (this.f21302i == 0) {
            this.f21302i = System.currentTimeMillis();
            if (!this.f21307n) {
                this.f21307n = true;
                m26511c();
            }
        }
        this.f21306m = str;
        this.f21298e = true;
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
    /* renamed from: a */
    public final void mo23979a(WebView webView, String str, Bitmap bitmap) {
        if (this.f21302i == 0) {
            this.f21302i = System.currentTimeMillis();
            if (!this.f21307n) {
                this.f21307n = true;
                m26511c();
            }
            this.f21304k = false;
        }
        this.f21306m = str;
        this.f21298e = true;
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
    /* renamed from: b */
    public final boolean mo23980b(WebView webView, final String str) {
        C7712aa.m26198d(f21294a, "shouldOverrideUrlLoading1  " + str);
        this.f21298e = false;
        if (C7716ae.a.m26238a(str) && C7716ae.a.m26237a(this.f21295b, str, null)) {
            this.f21304k = true;
        }
        boolean m26516e = m26516e(webView, str);
        if (m26516e) {
            this.f21302i = 0L;
            this.f21298e = false;
            m26513d();
            C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.webview.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C7759a.this.f21301h != null && C7759a.this.f21305l != null) {
                        C7759a.this.f21305l.setSuccess(true);
                        C7759a.this.f21305l.setUrl(str);
                        C7759a.this.f21305l.setType(2);
                        C7759a.this.f21301h.m24481a(C7759a.this.f21305l, C7759a.this.f21297d, 1, true);
                    }
                    if (C7759a.this.f21296c != null) {
                        C7759a.this.f21296c.onFinishRedirection(C7759a.this.f21297d, str);
                    }
                }
            });
        }
        return m26516e;
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
    /* renamed from: c */
    public final void mo23981c(WebView webView, final String str) {
        C7712aa.m26198d(f21294a, "onPageFinished1  " + str);
        if (this.f21298e) {
            this.f21302i = 0L;
            this.f21298e = false;
            C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.webview.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (C7759a.this.f21296c != null) {
                        C7759a.this.f21296c.onFinishRedirection(C7759a.this.f21297d, str);
                    }
                    if (C7759a.this.f21301h == null || C7759a.this.f21305l == null) {
                        return;
                    }
                    C7759a.this.f21305l.setSuccess(true);
                    C7759a.this.f21305l.setUrl(str);
                    C7759a.this.f21305l.setType(2);
                    C7759a.this.f21301h.m24481a(C7759a.this.f21305l, C7759a.this.f21297d, 1, true);
                }
            });
            if (TextUtils.isEmpty(str)) {
                return;
            }
            m26513d();
            Uri parse = Uri.parse(str);
            if (!(parse.getScheme().equals("http") || parse.getScheme().equals("https")) || this.f21304k) {
                return;
            }
            this.f21304k = true;
            m26504a(this.f21295b, str, this.f21297d);
        }
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
    /* renamed from: a */
    public final void mo23977a(WebView webView, int i2, final String str, final String str2) {
        C7712aa.m26197c(f21294a, str);
        m26513d();
        C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.webview.a.4
            @Override // java.lang.Runnable
            public final void run() {
                if (C7759a.this.f21296c != null) {
                    C7759a.this.f21296c.onFinishRedirection(C7759a.this.f21297d, str2);
                }
                if (C7759a.this.f21301h == null || C7759a.this.f21305l == null) {
                    return;
                }
                C7759a.this.f21305l.setSuccess(false);
                C7759a.this.f21305l.setUrl(str2);
                C7759a.this.f21305l.setType(2);
                C7759a.this.f21305l.setExceptionMsg(str);
                C7759a.this.f21301h.m24481a(C7759a.this.f21305l, C7759a.this.f21297d, 1, true);
            }
        });
        if (!m26514d(webView, str2) || this.f21304k) {
            return;
        }
        this.f21304k = true;
        m26504a(this.f21295b, str2, this.f21297d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26504a(Context context, String str, CampaignEx campaignEx) {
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
            C7760b.f21317a.put(str, this.f21299f);
            if (C7716ae.a.m26240b(str)) {
                str = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
            }
            intent.putExtra("url", str);
            C7712aa.m26195b("url", "webview url = " + str);
            intent.setFlags(805306368);
            intent.putExtra("mvcommon", campaignEx);
            context.startActivity(intent);
        } catch (Exception unused) {
            C7716ae.m26230a(context, str, this.f21296c, currentLRid);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c A[Catch: all -> 0x00a5, TryCatch #1 {all -> 0x00a5, blocks: (B:3:0x0003, B:7:0x000a, B:10:0x001b, B:16:0x002c, B:18:0x0038, B:40:0x008b, B:42:0x0054, B:43:0x0094, B:45:0x009c, B:20:0x003c, B:22:0x0046, B:27:0x005d, B:29:0x0069, B:31:0x0077), top: B:2:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m26514d(android.webkit.WebView r7, java.lang.String r8) {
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
            android.content.Context r5 = r6.f21295b     // Catch: java.lang.Throwable -> L53
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.lang.Throwable -> L53
            android.content.Intent r2 = r5.getLaunchIntentForPackage(r2)     // Catch: java.lang.Throwable -> L53
            if (r2 == 0) goto L5d
            return r4
        L53:
            r2 = move-exception
            java.lang.String r5 = com.mbridge.msdk.foundation.webview.C7759a.f21294a     // Catch: java.lang.Throwable -> La5
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> La5
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r5, r2)     // Catch: java.lang.Throwable -> La5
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
            java.lang.String r1 = com.mbridge.msdk.foundation.webview.C7759a.f21294a     // Catch: java.lang.Throwable -> La5
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> La5
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r1, r7)     // Catch: java.lang.Throwable -> La5
        L94:
            android.content.Context r7 = r6.f21295b     // Catch: java.lang.Throwable -> La5
            boolean r7 = com.mbridge.msdk.click.C7361b.m24536d(r7, r8)     // Catch: java.lang.Throwable -> La5
            if (r7 == 0) goto La4
            java.lang.String r7 = com.mbridge.msdk.foundation.webview.C7759a.f21294a     // Catch: java.lang.Throwable -> La5
            java.lang.String r8 = "openDeepLink"
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r7, r8)     // Catch: java.lang.Throwable -> La5
            return r4
        La4:
            return r0
        La5:
            r7 = move-exception
            java.lang.String r8 = com.mbridge.msdk.foundation.webview.C7759a.f21294a
            java.lang.String r7 = r7.getMessage()
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r8, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.webview.C7759a.m26514d(android.webkit.WebView, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c A[Catch: all -> 0x00b6, TryCatch #0 {all -> 0x00b6, blocks: (B:3:0x0003, B:7:0x000a, B:10:0x001b, B:16:0x002c, B:18:0x0038, B:43:0x009a, B:45:0x0060, B:46:0x00a3, B:48:0x00ab, B:28:0x0069, B:30:0x0075, B:32:0x0083, B:37:0x0093, B:20:0x003c, B:22:0x0046, B:24:0x0052), top: B:2:0x0003, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0093 A[Catch: all -> 0x0099, TRY_LEAVE, TryCatch #1 {all -> 0x0099, blocks: (B:28:0x0069, B:30:0x0075, B:32:0x0083, B:37:0x0093), top: B:27:0x0069, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m26516e(android.webkit.WebView r8, java.lang.String r9) {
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
            android.content.Context r6 = r7.f21295b     // Catch: java.lang.Throwable -> L5f
            android.content.pm.PackageManager r6 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L5f
            android.content.Intent r3 = r6.getLaunchIntentForPackage(r3)     // Catch: java.lang.Throwable -> L5f
            if (r3 == 0) goto L69
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            r2.setFlags(r3)     // Catch: java.lang.Throwable -> L5f
            android.content.Context r3 = r7.f21295b     // Catch: java.lang.Throwable -> L5f
            r3.startActivity(r2)     // Catch: java.lang.Throwable -> L5f
            r7.f21304k = r5     // Catch: java.lang.Throwable -> L5f
            return r5
        L5f:
            r3 = move-exception
            java.lang.String r6 = com.mbridge.msdk.foundation.webview.C7759a.f21294a     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Throwable -> Lb6
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r6, r3)     // Catch: java.lang.Throwable -> Lb6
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
            java.lang.String r0 = com.mbridge.msdk.foundation.webview.C7759a.f21294a     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> Lb6
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r0, r8)     // Catch: java.lang.Throwable -> Lb6
        La3:
            android.content.Context r8 = r7.f21295b     // Catch: java.lang.Throwable -> Lb6
            boolean r8 = com.mbridge.msdk.click.C7361b.m24536d(r8, r9)     // Catch: java.lang.Throwable -> Lb6
            if (r8 == 0) goto Lb5
            java.lang.String r8 = com.mbridge.msdk.foundation.webview.C7759a.f21294a     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r9 = "openDeepLink"
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r8, r9)     // Catch: java.lang.Throwable -> Lb6
            r7.f21304k = r5     // Catch: java.lang.Throwable -> Lb6
            return r5
        Lb5:
            return r1
        Lb6:
            r8 = move-exception
            java.lang.String r9 = com.mbridge.msdk.foundation.webview.C7759a.f21294a
            java.lang.String r8 = r8.getMessage()
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r9, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.webview.C7759a.m26516e(android.webkit.WebView, java.lang.String):boolean");
    }

    /* renamed from: c */
    private void m26511c() {
        this.f21300g.postDelayed(this.f21308o, this.f21303j);
    }

    /* renamed from: d */
    private void m26513d() {
        this.f21300g.removeCallbacks(this.f21308o);
    }
}
