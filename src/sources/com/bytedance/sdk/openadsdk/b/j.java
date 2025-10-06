package com.bytedance.sdk.openadsdk.b;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.widget.PangleWebView;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.cooingdv.rcufo.tools.IConstants;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.io.IOException;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LandingPageLog.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f4841a = {10, 30, 50, 75, 100};
    private boolean A;
    private i B;
    private volatile long C;
    private final AtomicInteger D;
    private final AtomicInteger E;
    private final AtomicBoolean F;
    private volatile int G;
    private int H;
    private volatile long I;
    private volatile long J;
    private volatile long K;
    private final AtomicBoolean L;
    private String M;
    private long N;

    /* renamed from: b, reason: collision with root package name */
    private int f4842b;

    /* renamed from: c, reason: collision with root package name */
    private long f4843c;

    /* renamed from: d, reason: collision with root package name */
    private int f4844d;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f4845e;

    /* renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f4846f;

    /* renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f4847g;

    /* renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f4848h;

    /* renamed from: i, reason: collision with root package name */
    private int f4849i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f4850j;

    /* renamed from: k, reason: collision with root package name */
    private String f4851k;

    /* renamed from: l, reason: collision with root package name */
    private String f4852l;

    /* renamed from: m, reason: collision with root package name */
    private final Context f4853m;

    /* renamed from: n, reason: collision with root package name */
    private final q f4854n;

    /* renamed from: o, reason: collision with root package name */
    private String f4855o;

    /* renamed from: p, reason: collision with root package name */
    private long f4856p;

    /* renamed from: q, reason: collision with root package name */
    private long f4857q;

    /* renamed from: r, reason: collision with root package name */
    private long f4858r;

    /* renamed from: s, reason: collision with root package name */
    private long f4859s;
    private long t;
    private boolean u;
    private final boolean v;
    private final AtomicInteger w;
    private WebView x;
    private boolean y;
    private com.bytedance.sdk.openadsdk.b.c.e z;

    public void a(WebView webView, WebResourceRequest webResourceRequest) {
    }

    public q a() {
        return this.f4854n;
    }

    public j(q qVar, WebView webView, i iVar, int i2) {
        this(qVar, webView);
        this.B = iVar;
        this.H = i2;
    }

    public j(q qVar, WebView webView) {
        this.f4842b = 0;
        this.f4843c = -1L;
        this.f4844d = 1;
        this.f4845e = new AtomicBoolean(false);
        this.f4846f = new AtomicBoolean(false);
        this.f4847g = new AtomicBoolean(false);
        this.f4848h = new AtomicBoolean(false);
        this.f4849i = -1;
        this.f4855o = "landingpage";
        this.f4856p = 0L;
        this.f4857q = 0L;
        this.f4858r = 0L;
        this.f4859s = 0L;
        this.t = 0L;
        this.u = false;
        this.v = false;
        this.w = new AtomicInteger(0);
        this.y = false;
        this.A = false;
        this.C = 0L;
        this.D = new AtomicInteger(0);
        this.E = new AtomicInteger(0);
        this.F = new AtomicBoolean(false);
        this.G = 0;
        this.H = -1;
        this.L = new AtomicBoolean(false);
        this.f4853m = com.bytedance.sdk.openadsdk.core.o.a();
        this.f4854n = qVar;
        this.x = webView;
        if (webView == null) {
            return;
        }
        if (webView instanceof PangleWebView) {
            this.N = ((PangleWebView) webView).f4046a;
        } else {
            this.N = System.currentTimeMillis();
        }
        try {
            this.x.addJavascriptInterface(new a(), "JS_LANDING_PAGE_LOG_OBJ");
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.l.c("LandingPageLog", "addJavascriptInterface exception", e2);
        }
        if (qVar == null || qVar.aR() == null) {
            return;
        }
        this.f4843c = qVar.aR().optLong("page_id", -1L);
    }

    public void a(long j2) {
        this.f4857q = j2;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f4855o = str;
    }

    public com.bytedance.sdk.openadsdk.b.c.e b() {
        return this.z;
    }

    public void a(com.bytedance.sdk.openadsdk.b.c.e eVar) {
        this.z = eVar;
    }

    public j a(boolean z) {
        this.y = z;
        return this;
    }

    public boolean c() {
        return this.A;
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.M = str;
    }

    public void b(boolean z) {
        this.A = z;
    }

    public void d() {
        if (i()) {
            this.I = SystemClock.elapsedRealtime();
            c.a(this.f4854n, this.M);
        }
    }

    public void e() {
        if (i()) {
            this.J = SystemClock.elapsedRealtime();
            f();
        }
    }

    public void f() {
        if (i() && this.J > 0 && this.K > 0 && !this.L.getAndSet(true)) {
            c.a(this.K - this.J, this.f4854n, this.M);
        }
    }

    public void a(WebView webView, int i2) {
        if (webView == null) {
            return;
        }
        com.bytedance.sdk.component.utils.l.b("LandingPageLog", "onWebProgress: " + i2);
        if (this.C == 0) {
            this.C = SystemClock.elapsedRealtime();
        }
        if (this.f4858r == 0 && i2 > 0) {
            this.f4858r = System.currentTimeMillis();
        } else if (this.f4859s == 0 && i2 == 100) {
            this.f4859s = System.currentTimeMillis();
        }
        if (this.f4842b != f4841a.length && ("landingpage".equals(this.f4855o) || "landingpage_endcard".equals(this.f4855o) || "landingpage_split_screen".equals(this.f4855o) || "landingpage_direct".equals(this.f4855o))) {
            int i3 = this.f4842b;
            while (true) {
                int[] iArr = f4841a;
                if (i3 >= iArr.length || i2 < iArr[this.f4842b]) {
                    break;
                }
                int i4 = i3 + 1;
                this.f4842b = i4;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", webView.getUrl());
                    long j2 = this.f4843c;
                    if (j2 != -1) {
                        jSONObject.put("page_id", j2);
                    }
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("pct", iArr[i3]);
                } catch (Exception unused) {
                }
                a("progress_load_finish", jSONObject);
                i3 = i4;
            }
        }
        if (i2 == 100) {
            a(webView.getUrl(), NotificationCompat.CATEGORY_PROGRESS, Math.min(this.f4859s - this.f4858r, TTAdConstant.AD_MAX_EVENT_TIME));
        }
    }

    private void a(String str, String str2, long j2) {
        if (this.f4847g.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", str);
                jSONObject.put("type", str2);
            } catch (Throwable unused) {
            }
            a("load_finish_progress", jSONObject, j2);
        }
    }

    public void a(WebView webView, String str, Bitmap bitmap) {
        WebView webView2 = this.x;
        if (webView2 != null) {
            try {
                WebBackForwardList copyBackForwardList = webView2.copyBackForwardList();
                if (copyBackForwardList != null && copyBackForwardList.getCurrentIndex() > this.G) {
                    this.D.incrementAndGet();
                }
                this.G = copyBackForwardList.getCurrentIndex();
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.l.c("LandingPageLog", "copyBackForwardList exception", e2);
            }
        }
        if (this.C == 0) {
            this.C = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.b.c.e eVar = this.z;
        if (eVar != null) {
            eVar.e();
        }
        if (this.f4845e.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                int i2 = this.H;
                if (i2 >= 0) {
                    jSONObject.putOpt("preload_status", Integer.valueOf(i2));
                }
            } catch (Exception unused) {
            }
            a("load_start", jSONObject);
        }
    }

    public void a(WebView webView, String str, boolean z) {
        com.bytedance.sdk.openadsdk.b.c.e eVar = this.z;
        if (eVar != null) {
            eVar.f();
        }
        if (webView != null && !this.u && this.y) {
            this.u = true;
            com.bytedance.sdk.component.utils.k.a(webView, "javascript:\nfunction sendScroll(){\n   var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n   var clientH = window.innerHeight || document.documentElement.clientHeight;\n   var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n   var validH = scrollH + clientH;\n   var result = (validH/totalH*100).toFixed(2);\n   console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n   window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n}\nsendScroll();\nwindow.addEventListener('scroll', function(e){\n    sendScroll();\n});");
        }
        if (this.f4846f.compareAndSet(false, true)) {
            if (this.f4844d != 3) {
                this.f4844d = 2;
            }
            this.f4856p = System.currentTimeMillis();
            boolean z2 = this.f4844d == 2;
            int j2 = j();
            if (z2) {
                long j3 = this.f4859s - this.f4858r;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", this.f4849i);
                    jSONObject.put("error_msg", this.f4851k);
                    jSONObject.put("error_url", this.f4852l);
                    int i2 = this.H;
                    if (i2 >= 0) {
                        jSONObject.put("preload_status", i2);
                    }
                    jSONObject.put("first_page", j2);
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("url", this.f4854n.P());
                } catch (Exception unused) {
                }
                a(z, "0");
                long min = Math.min(j3, TTAdConstant.AD_MAX_EVENT_TIME);
                a("load_finish", jSONObject, min);
                if (i()) {
                    this.K = SystemClock.elapsedRealtime();
                    f();
                    c.a(this.f4854n, this.M, this.K - this.I);
                }
                a(str, "load_finish", min);
                i iVar = this.B;
                if (iVar != null) {
                    iVar.a(j2);
                    return;
                }
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("error_code", this.f4849i);
                jSONObject2.put("error_msg", this.f4851k);
                jSONObject2.put("error_url", this.f4852l);
                jSONObject2.put("first_page", j2);
                int i3 = this.H;
                if (i3 >= 0) {
                    jSONObject2.put("preload_status", i3);
                }
                jSONObject2.putOpt("render_type", "h5");
                jSONObject2.putOpt("render_type_2", 0);
                jSONObject2.put("url", this.f4854n.P());
            } catch (Exception unused2) {
            }
            a(z, "2");
            a("load_fail", jSONObject2);
            if (i()) {
                c.a(this.f4854n, this.M, SystemClock.elapsedRealtime() - this.I, this.f4849i, this.f4851k);
            }
            if (this.f4850j) {
                jSONObject2.remove("render_type");
                jSONObject2.remove("render_type_2");
                a("load_fail_main", jSONObject2);
            }
        }
    }

    private boolean i() {
        q qVar;
        return this.A && (qVar = this.f4854n) != null && qVar.bu();
    }

    private String c(String str) {
        return "javascript:" + str;
    }

    public void a(WebView webView, int i2, String str, String str2, String str3, boolean z) {
        com.bytedance.sdk.openadsdk.b.c.e eVar = this.z;
        if (eVar != null) {
            eVar.a((JSONObject) null);
        }
        if (!(str3 != null && str3.startsWith(IConstants.IMAGE)) && this.f4844d != 2) {
            this.f4844d = 3;
        }
        this.f4849i = i2;
        this.f4851k = str;
        this.f4852l = str2;
        this.f4850j = z;
    }

    public void g() {
        com.bytedance.sdk.component.utils.l.b("LandingPageLog", a.h.u0);
        if (this.t == 0) {
            this.t = System.currentTimeMillis();
        }
        this.f4856p = System.currentTimeMillis();
    }

    public void h() {
        com.bytedance.sdk.component.utils.l.b("LandingPageLog", "onStop");
        if ("landingpage".equals(this.f4855o) || "landingpage_endcard".equals(this.f4855o) || "landingpage_split_screen".equals(this.f4855o) || "landingpage_direct".equals(this.f4855o)) {
            if (this.f4844d == 2) {
                if (this.f4857q > 0 || !c()) {
                    long currentTimeMillis = System.currentTimeMillis() - Math.max(this.f4856p, this.f4857q);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("load_status", this.f4844d);
                        jSONObject.put("max_scroll_percent", this.w.get());
                        jSONObject.put("jump_times", this.D.getAndSet(0));
                        jSONObject.put("click_times", this.E.getAndSet(0));
                        jSONObject.putOpt("render_type", "h5");
                        jSONObject.putOpt("render_type_2", 0);
                    } catch (JSONException unused) {
                    }
                    this.f4848h.set(true);
                    a("stay_page", jSONObject, Math.min(currentTimeMillis, TTAdConstant.AD_MAX_EVENT_TIME));
                }
            }
        }
    }

    public void a(SSWebView sSWebView) {
        int ab;
        Bitmap a2;
        q qVar;
        if ((!"landingpage".equals(this.f4855o) && !"landingpage_endcard".equals(this.f4855o) && !"landingpage_split_screen".equals(this.f4855o) && !"landingpage_direct".equals(this.f4855o)) || (ab = com.bytedance.sdk.openadsdk.core.o.d().ab()) == 0 || new Random().nextInt(100) + 1 > ab || sSWebView == null || sSWebView.getWebView() == null || sSWebView.getVisibility() != 0 || (a2 = ad.a(sSWebView)) == null || (qVar = this.f4854n) == null) {
            return;
        }
        ad.a(qVar, this.f4855o, "landing_page_blank", a2, sSWebView.getUrl(), this.f4843c);
    }

    public void c(boolean z) {
        com.bytedance.sdk.component.utils.l.b("LandingPageLog", "onDestroy");
        WebView webView = this.x;
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.l.c("LandingPageLog", "removeJavascriptInterface exception", e2);
            }
        }
        if (this.f4846f.compareAndSet(false, true)) {
            a(z, "1");
            c.a(this.f4854n, this.f4855o, System.currentTimeMillis() - this.t, this.H, j());
        } else if (this.f4844d == 2 && !this.f4848h.get()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("load_status", this.f4844d);
                jSONObject.put("max_scroll_percent", this.w.get());
                jSONObject.put("jump_times", this.D.getAndSet(0));
                jSONObject.put("click_times", this.E.getAndSet(0));
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
            } catch (JSONException unused) {
            }
            a("stay_page", jSONObject, 0L);
        }
        this.x = null;
    }

    private void a(String str, JSONObject jSONObject) {
        a(str, jSONObject, -1L);
    }

    private void a(String str, JSONObject jSONObject, long j2) {
        if (!this.y || this.f4854n == null || TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject2 = null;
        if (jSONObject != null) {
            try {
                int i2 = 1;
                jSONObject.put("is_playable", t.b(this.f4854n) ? 1 : 0);
                if (!com.bytedance.sdk.openadsdk.core.video.b.a.a().a(this.f4854n)) {
                    i2 = 0;
                }
                jSONObject.put("usecache", i2);
            } catch (JSONException unused) {
            }
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("ad_extra_data", jSONObject.toString());
                    if (j2 > 0) {
                        jSONObject3.put(IronSourceConstants.EVENTS_DURATION, j2);
                    }
                } catch (JSONException unused2) {
                }
                jSONObject2 = jSONObject3;
            } catch (JSONException unused3) {
            }
        }
        c.c(this.f4854n, this.f4855o, str, jSONObject2);
    }

    /* compiled from: LandingPageLog.java */
    private class a {
        @JavascriptInterface
        public String getUrl() {
            return "";
        }

        private a() {
        }

        @JavascriptInterface
        public void readPercent(String str) {
            int i2 = 0;
            try {
                int intValue = Float.valueOf(str).intValue();
                if (intValue > 100) {
                    i2 = 100;
                } else if (intValue >= 0) {
                    i2 = intValue;
                }
            } catch (Throwable unused) {
            }
            j.this.w.set(i2);
        }
    }

    public void a(int i2) {
        if (this.C != 0) {
            if (i2 == 1 || i2 == 3) {
                this.E.incrementAndGet();
                if (this.F.getAndSet(true)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", this.f4854n.P());
                } catch (JSONException unused) {
                }
                a("click_time", jSONObject, Math.max(SystemClock.elapsedRealtime() - this.C, 0L));
            }
        }
    }

    private void a(boolean z, final String str) {
        if (z) {
            final int j2 = j();
            c.a(new com.bytedance.sdk.component.g.h("sendPrefLog") { // from class: com.bytedance.sdk.openadsdk.b.j.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.bytedance.sdk.openadsdk.core.settings.f z2 = com.bytedance.sdk.openadsdk.core.o.d().z();
                        boolean a2 = j.this.a(z2, str);
                        if (a2) {
                            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.f.f6759b)) {
                                j.this.a(j2, str);
                                return;
                            }
                            if (TextUtils.isEmpty(z2.f6760c) || !a2) {
                                return;
                            }
                            String str2 = z2.f6760c;
                            com.bytedance.sdk.component.f.b.b c2 = com.bytedance.sdk.openadsdk.k.c.a().b().c();
                            c2.a(str2);
                            HashMap hashMap = new HashMap();
                            hashMap.put("content-type", "application/json; charset=utf-8");
                            c2.d(hashMap);
                            c2.a(new com.bytedance.sdk.component.f.a.a() { // from class: com.bytedance.sdk.openadsdk.b.j.1.1
                                @Override // com.bytedance.sdk.component.f.a.a
                                public void a(com.bytedance.sdk.component.f.b.c cVar, com.bytedance.sdk.component.f.b bVar) {
                                    try {
                                        com.bytedance.sdk.openadsdk.core.settings.f.f6759b = bVar.d();
                                        j.this.a(j2, str);
                                    } catch (Exception e2) {
                                        com.bytedance.sdk.component.utils.l.c("LandingPageLog", "TTWebViewClient : onPageFinished", e2);
                                    }
                                }

                                @Override // com.bytedance.sdk.component.f.a.a
                                public void a(com.bytedance.sdk.component.f.b.c cVar, IOException iOException) {
                                    com.bytedance.sdk.component.utils.l.b("send landing page js error", iOException.toString());
                                }
                            });
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.l.d(th.getMessage());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, String str) {
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.f.f6759b)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder(com.bytedance.sdk.openadsdk.core.settings.f.f6759b);
            jSONObject.putOpt(BidResponsedEx.KEY_CID, a().Y());
            jSONObject.putOpt("ad_id", a().Y());
            jSONObject.put("log_extra", a().ac());
            ac.a(sb, "\"/** adInfo **/\"", jSONObject.toString());
            ac.a(sb, "\"/** first_page **/\"", String.valueOf(i2));
            ac.a(sb, "\"/** ix_to_externalurl **/\"", this.f4843c != -1 ? "1" : "0");
            ac.a(sb, "\"/** preload_status **/\"", this.H == 2 ? "2" : "0");
            ac.a(sb, "\"/** scene_state **/\"", str);
            ac.a(sb, "\"/** web_init_time **/\"", String.valueOf(this.N));
            ac.a(sb, "\"/** channel_name **/\"", "\"" + a().af() + "\"");
            ac.a(sb, "\"/** session_id **/\"", "\"" + UUID.randomUUID().toString() + "\"");
            ac.a(sb, "\"/** web_url **/\"", "\"" + a().P() + "\"");
            String sb2 = sb.toString();
            if (TextUtils.isEmpty(sb2)) {
                return;
            }
            final String c2 = c(sb2);
            if (TextUtils.isEmpty(c2) || this.x == null) {
                return;
            }
            aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.j.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.component.utils.k.a(j.this.x, c2);
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.d(th.getMessage());
        }
    }

    private int j() {
        WebView webView = this.x;
        if (webView == null) {
            return 0;
        }
        try {
            WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
            if (copyBackForwardList != null) {
                return copyBackForwardList.getCurrentIndex() == 0 ? 1 : 0;
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(com.bytedance.sdk.openadsdk.core.settings.f fVar, String str) {
        str.hashCode();
        switch (str) {
            case "0":
                return fVar.f6761d;
            case "1":
                return fVar.f6762e;
            case "2":
                return fVar.f6763f;
            default:
                return false;
        }
    }
}
