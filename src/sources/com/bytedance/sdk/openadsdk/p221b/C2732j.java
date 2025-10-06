package com.bytedance.sdk.openadsdk.p221b;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.p206f.C2483b;
import com.bytedance.sdk.component.p206f.p207a.AbstractC2482a;
import com.bytedance.sdk.component.p206f.p208b.AbstractC2486c;
import com.bytedance.sdk.component.p206f.p208b.C2485b;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2527k;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.widget.PangleWebView;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.settings.C2995f;
import com.bytedance.sdk.openadsdk.core.video.p253b.C3011a;
import com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2708e;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.cooingdv.rcufo.tools.IConstants;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7198a;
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
/* renamed from: com.bytedance.sdk.openadsdk.b.j */
/* loaded from: classes2.dex */
public class C2732j {

    /* renamed from: a */
    private static final int[] f9666a = {10, 30, 50, 75, 100};

    /* renamed from: A */
    private boolean f9667A;

    /* renamed from: B */
    private InterfaceC2731i f9668B;

    /* renamed from: C */
    private volatile long f9669C;

    /* renamed from: D */
    private final AtomicInteger f9670D;

    /* renamed from: E */
    private final AtomicInteger f9671E;

    /* renamed from: F */
    private final AtomicBoolean f9672F;

    /* renamed from: G */
    private volatile int f9673G;

    /* renamed from: H */
    private int f9674H;

    /* renamed from: I */
    private volatile long f9675I;

    /* renamed from: J */
    private volatile long f9676J;

    /* renamed from: K */
    private volatile long f9677K;

    /* renamed from: L */
    private final AtomicBoolean f9678L;

    /* renamed from: M */
    private String f9679M;

    /* renamed from: N */
    private long f9680N;

    /* renamed from: b */
    private int f9681b;

    /* renamed from: c */
    private long f9682c;

    /* renamed from: d */
    private int f9683d;

    /* renamed from: e */
    private final AtomicBoolean f9684e;

    /* renamed from: f */
    private final AtomicBoolean f9685f;

    /* renamed from: g */
    private final AtomicBoolean f9686g;

    /* renamed from: h */
    private final AtomicBoolean f9687h;

    /* renamed from: i */
    private int f9688i;

    /* renamed from: j */
    private boolean f9689j;

    /* renamed from: k */
    private String f9690k;

    /* renamed from: l */
    private String f9691l;

    /* renamed from: m */
    private final Context f9692m;

    /* renamed from: n */
    private final AbstractC2944q f9693n;

    /* renamed from: o */
    private String f9694o;

    /* renamed from: p */
    private long f9695p;

    /* renamed from: q */
    private long f9696q;

    /* renamed from: r */
    private long f9697r;

    /* renamed from: s */
    private long f9698s;

    /* renamed from: t */
    private long f9699t;

    /* renamed from: u */
    private boolean f9700u;

    /* renamed from: v */
    private final boolean f9701v;

    /* renamed from: w */
    private final AtomicInteger f9702w;

    /* renamed from: x */
    private WebView f9703x;

    /* renamed from: y */
    private boolean f9704y;

    /* renamed from: z */
    private InterfaceC2708e f9705z;

    /* renamed from: a */
    public void m14402a(WebView webView, WebResourceRequest webResourceRequest) {
    }

    /* renamed from: a */
    public AbstractC2944q m14397a() {
        return this.f9693n;
    }

    public C2732j(AbstractC2944q abstractC2944q, WebView webView, InterfaceC2731i interfaceC2731i, int i2) {
        this(abstractC2944q, webView);
        this.f9668B = interfaceC2731i;
        this.f9674H = i2;
    }

    public C2732j(AbstractC2944q abstractC2944q, WebView webView) {
        this.f9681b = 0;
        this.f9682c = -1L;
        this.f9683d = 1;
        this.f9684e = new AtomicBoolean(false);
        this.f9685f = new AtomicBoolean(false);
        this.f9686g = new AtomicBoolean(false);
        this.f9687h = new AtomicBoolean(false);
        this.f9688i = -1;
        this.f9694o = "landingpage";
        this.f9695p = 0L;
        this.f9696q = 0L;
        this.f9697r = 0L;
        this.f9698s = 0L;
        this.f9699t = 0L;
        this.f9700u = false;
        this.f9701v = false;
        this.f9702w = new AtomicInteger(0);
        this.f9704y = false;
        this.f9667A = false;
        this.f9669C = 0L;
        this.f9670D = new AtomicInteger(0);
        this.f9671E = new AtomicInteger(0);
        this.f9672F = new AtomicBoolean(false);
        this.f9673G = 0;
        this.f9674H = -1;
        this.f9678L = new AtomicBoolean(false);
        this.f9692m = C2985o.m16723a();
        this.f9693n = abstractC2944q;
        this.f9703x = webView;
        if (webView == null) {
            return;
        }
        if (webView instanceof PangleWebView) {
            this.f9680N = ((PangleWebView) webView).f8744a;
        } else {
            this.f9680N = System.currentTimeMillis();
        }
        try {
            this.f9703x.addJavascriptInterface(new a(), "JS_LANDING_PAGE_LOG_OBJ");
        } catch (Exception e2) {
            C2528l.m13483c("LandingPageLog", "addJavascriptInterface exception", e2);
        }
        if (abstractC2944q == null || abstractC2944q.mo16292aR() == null) {
            return;
        }
        this.f9682c = abstractC2944q.mo16292aR().optLong("page_id", -1L);
    }

    /* renamed from: a */
    public void m14399a(long j2) {
        this.f9696q = j2;
    }

    /* renamed from: a */
    public void m14407a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f9694o = str;
    }

    /* renamed from: b */
    public InterfaceC2708e m14408b() {
        return this.f9705z;
    }

    /* renamed from: a */
    public void m14406a(InterfaceC2708e interfaceC2708e) {
        this.f9705z = interfaceC2708e;
    }

    /* renamed from: a */
    public C2732j m14396a(boolean z) {
        this.f9704y = z;
        return this;
    }

    /* renamed from: c */
    public boolean m14412c() {
        return this.f9667A;
    }

    /* renamed from: b */
    public void m14409b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f9679M = str;
    }

    /* renamed from: b */
    public void m14410b(boolean z) {
        this.f9667A = z;
    }

    /* renamed from: d */
    public void m14413d() {
        if (m14394i()) {
            this.f9675I = SystemClock.elapsedRealtime();
            C2703c.m14207a(this.f9693n, this.f9679M);
        }
    }

    /* renamed from: e */
    public void m14414e() {
        if (m14394i()) {
            this.f9676J = SystemClock.elapsedRealtime();
            m14415f();
        }
    }

    /* renamed from: f */
    public void m14415f() {
        if (m14394i() && this.f9676J > 0 && this.f9677K > 0 && !this.f9678L.getAndSet(true)) {
            C2703c.m14200a(this.f9677K - this.f9676J, this.f9693n, this.f9679M);
        }
    }

    /* renamed from: a */
    public void m14400a(WebView webView, int i2) {
        if (webView == null) {
            return;
        }
        C2528l.m13477b("LandingPageLog", "onWebProgress: " + i2);
        if (this.f9669C == 0) {
            this.f9669C = SystemClock.elapsedRealtime();
        }
        if (this.f9697r == 0 && i2 > 0) {
            this.f9697r = System.currentTimeMillis();
        } else if (this.f9698s == 0 && i2 == 100) {
            this.f9698s = System.currentTimeMillis();
        }
        if (this.f9681b != f9666a.length && ("landingpage".equals(this.f9694o) || "landingpage_endcard".equals(this.f9694o) || "landingpage_split_screen".equals(this.f9694o) || "landingpage_direct".equals(this.f9694o))) {
            int i3 = this.f9681b;
            while (true) {
                int[] iArr = f9666a;
                if (i3 >= iArr.length || i2 < iArr[this.f9681b]) {
                    break;
                }
                int i4 = i3 + 1;
                this.f9681b = i4;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", webView.getUrl());
                    long j2 = this.f9682c;
                    if (j2 != -1) {
                        jSONObject.put("page_id", j2);
                    }
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("pct", iArr[i3]);
                } catch (Exception unused) {
                }
                m14387a("progress_load_finish", jSONObject);
                i3 = i4;
            }
        }
        if (i2 == 100) {
            m14386a(webView.getUrl(), NotificationCompat.CATEGORY_PROGRESS, Math.min(this.f9698s - this.f9697r, TTAdConstant.AD_MAX_EVENT_TIME));
        }
    }

    /* renamed from: a */
    private void m14386a(String str, String str2, long j2) {
        if (this.f9686g.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", str);
                jSONObject.put("type", str2);
            } catch (Throwable unused) {
            }
            m14388a("load_finish_progress", jSONObject, j2);
        }
    }

    /* renamed from: a */
    public void m14403a(WebView webView, String str, Bitmap bitmap) {
        WebView webView2 = this.f9703x;
        if (webView2 != null) {
            try {
                WebBackForwardList copyBackForwardList = webView2.copyBackForwardList();
                if (copyBackForwardList != null && copyBackForwardList.getCurrentIndex() > this.f9673G) {
                    this.f9670D.incrementAndGet();
                }
                this.f9673G = copyBackForwardList.getCurrentIndex();
            } catch (Exception e2) {
                C2528l.m13483c("LandingPageLog", "copyBackForwardList exception", e2);
            }
        }
        if (this.f9669C == 0) {
            this.f9669C = SystemClock.elapsedRealtime();
        }
        InterfaceC2708e interfaceC2708e = this.f9705z;
        if (interfaceC2708e != null) {
            interfaceC2708e.mo14278e();
        }
        if (this.f9684e.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                int i2 = this.f9674H;
                if (i2 >= 0) {
                    jSONObject.putOpt("preload_status", Integer.valueOf(i2));
                }
            } catch (Exception unused) {
            }
            m14387a("load_start", jSONObject);
        }
    }

    /* renamed from: a */
    public void m14404a(WebView webView, String str, boolean z) {
        InterfaceC2708e interfaceC2708e = this.f9705z;
        if (interfaceC2708e != null) {
            interfaceC2708e.mo14279f();
        }
        if (webView != null && !this.f9700u && this.f9704y) {
            this.f9700u = true;
            C2527k.m13465a(webView, "javascript:\nfunction sendScroll(){\n   var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n   var clientH = window.innerHeight || document.documentElement.clientHeight;\n   var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n   var validH = scrollH + clientH;\n   var result = (validH/totalH*100).toFixed(2);\n   console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n   window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n}\nsendScroll();\nwindow.addEventListener('scroll', function(e){\n    sendScroll();\n});");
        }
        if (this.f9685f.compareAndSet(false, true)) {
            if (this.f9683d != 3) {
                this.f9683d = 2;
            }
            this.f9695p = System.currentTimeMillis();
            boolean z2 = this.f9683d == 2;
            int m14395j = m14395j();
            if (z2) {
                long j2 = this.f9698s - this.f9697r;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", this.f9688i);
                    jSONObject.put("error_msg", this.f9690k);
                    jSONObject.put("error_url", this.f9691l);
                    int i2 = this.f9674H;
                    if (i2 >= 0) {
                        jSONObject.put("preload_status", i2);
                    }
                    jSONObject.put("first_page", m14395j);
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("url", this.f9693n.mo16241P());
                } catch (Exception unused) {
                }
                m14389a(z, "0");
                long min = Math.min(j2, TTAdConstant.AD_MAX_EVENT_TIME);
                m14388a("load_finish", jSONObject, min);
                if (m14394i()) {
                    this.f9677K = SystemClock.elapsedRealtime();
                    m14415f();
                    C2703c.m14213a(this.f9693n, this.f9679M, this.f9677K - this.f9675I);
                }
                m14386a(str, "load_finish", min);
                InterfaceC2731i interfaceC2731i = this.f9668B;
                if (interfaceC2731i != null) {
                    interfaceC2731i.mo13828a(m14395j);
                    return;
                }
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("error_code", this.f9688i);
                jSONObject2.put("error_msg", this.f9690k);
                jSONObject2.put("error_url", this.f9691l);
                jSONObject2.put("first_page", m14395j);
                int i3 = this.f9674H;
                if (i3 >= 0) {
                    jSONObject2.put("preload_status", i3);
                }
                jSONObject2.putOpt("render_type", "h5");
                jSONObject2.putOpt("render_type_2", 0);
                jSONObject2.put("url", this.f9693n.mo16241P());
            } catch (Exception unused2) {
            }
            m14389a(z, "2");
            m14387a("load_fail", jSONObject2);
            if (m14394i()) {
                C2703c.m14215a(this.f9693n, this.f9679M, SystemClock.elapsedRealtime() - this.f9675I, this.f9688i, this.f9690k);
            }
            if (this.f9689j) {
                jSONObject2.remove("render_type");
                jSONObject2.remove("render_type_2");
                m14387a("load_fail_main", jSONObject2);
            }
        }
    }

    /* renamed from: i */
    private boolean m14394i() {
        AbstractC2944q abstractC2944q;
        return this.f9667A && (abstractC2944q = this.f9693n) != null && abstractC2944q.mo16354bu();
    }

    /* renamed from: c */
    private String m14393c(String str) {
        return "javascript:" + str;
    }

    /* renamed from: a */
    public void m14401a(WebView webView, int i2, String str, String str2, String str3, boolean z) {
        InterfaceC2708e interfaceC2708e = this.f9705z;
        if (interfaceC2708e != null) {
            interfaceC2708e.mo14274a((JSONObject) null);
        }
        if (!(str3 != null && str3.startsWith(IConstants.IMAGE)) && this.f9683d != 2) {
            this.f9683d = 3;
        }
        this.f9688i = i2;
        this.f9690k = str;
        this.f9691l = str2;
        this.f9689j = z;
    }

    /* renamed from: g */
    public void m14416g() {
        C2528l.m13477b("LandingPageLog", C7198a.h.f17624u0);
        if (this.f9699t == 0) {
            this.f9699t = System.currentTimeMillis();
        }
        this.f9695p = System.currentTimeMillis();
    }

    /* renamed from: h */
    public void m14417h() {
        C2528l.m13477b("LandingPageLog", "onStop");
        if ("landingpage".equals(this.f9694o) || "landingpage_endcard".equals(this.f9694o) || "landingpage_split_screen".equals(this.f9694o) || "landingpage_direct".equals(this.f9694o)) {
            if (this.f9683d == 2) {
                if (this.f9696q > 0 || !m14412c()) {
                    long currentTimeMillis = System.currentTimeMillis() - Math.max(this.f9695p, this.f9696q);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("load_status", this.f9683d);
                        jSONObject.put("max_scroll_percent", this.f9702w.get());
                        jSONObject.put("jump_times", this.f9670D.getAndSet(0));
                        jSONObject.put("click_times", this.f9671E.getAndSet(0));
                        jSONObject.putOpt("render_type", "h5");
                        jSONObject.putOpt("render_type_2", 0);
                    } catch (JSONException unused) {
                    }
                    this.f9687h.set(true);
                    m14388a("stay_page", jSONObject, Math.min(currentTimeMillis, TTAdConstant.AD_MAX_EVENT_TIME));
                }
            }
        }
    }

    /* renamed from: a */
    public void m14405a(SSWebView sSWebView) {
        int mo16868ab;
        Bitmap m18353a;
        AbstractC2944q abstractC2944q;
        if ((!"landingpage".equals(this.f9694o) && !"landingpage_endcard".equals(this.f9694o) && !"landingpage_split_screen".equals(this.f9694o) && !"landingpage_direct".equals(this.f9694o)) || (mo16868ab = C2985o.m16727d().mo16868ab()) == 0 || new Random().nextInt(100) + 1 > mo16868ab || sSWebView == null || sSWebView.getWebView() == null || sSWebView.getVisibility() != 0 || (m18353a = C3165ad.m18353a(sSWebView)) == null || (abstractC2944q = this.f9693n) == null) {
            return;
        }
        C3165ad.m18368a(abstractC2944q, this.f9694o, "landing_page_blank", m18353a, sSWebView.getUrl(), this.f9682c);
    }

    /* renamed from: c */
    public void m14411c(boolean z) {
        C2528l.m13477b("LandingPageLog", "onDestroy");
        WebView webView = this.f9703x;
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
            } catch (Exception e2) {
                C2528l.m13483c("LandingPageLog", "removeJavascriptInterface exception", e2);
            }
        }
        if (this.f9685f.compareAndSet(false, true)) {
            m14389a(z, "1");
            C2703c.m14214a(this.f9693n, this.f9694o, System.currentTimeMillis() - this.f9699t, this.f9674H, m14395j());
        } else if (this.f9683d == 2 && !this.f9687h.get()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("load_status", this.f9683d);
                jSONObject.put("max_scroll_percent", this.f9702w.get());
                jSONObject.put("jump_times", this.f9670D.getAndSet(0));
                jSONObject.put("click_times", this.f9671E.getAndSet(0));
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
            } catch (JSONException unused) {
            }
            m14388a("stay_page", jSONObject, 0L);
        }
        this.f9703x = null;
    }

    /* renamed from: a */
    private void m14387a(String str, JSONObject jSONObject) {
        m14388a(str, jSONObject, -1L);
    }

    /* renamed from: a */
    private void m14388a(String str, JSONObject jSONObject, long j2) {
        if (!this.f9704y || this.f9693n == null || TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject2 = null;
        if (jSONObject != null) {
            try {
                int i2 = 1;
                jSONObject.put("is_playable", C2947t.m16460b(this.f9693n) ? 1 : 0);
                if (!C3011a.m17032a().m17054a(this.f9693n)) {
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
        C2703c.m14245c(this.f9693n, this.f9694o, str, jSONObject2);
    }

    /* compiled from: LandingPageLog.java */
    /* renamed from: com.bytedance.sdk.openadsdk.b.j$a */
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
            C2732j.this.f9702w.set(i2);
        }
    }

    /* renamed from: a */
    public void m14398a(int i2) {
        if (this.f9669C != 0) {
            if (i2 == 1 || i2 == 3) {
                this.f9671E.incrementAndGet();
                if (this.f9672F.getAndSet(true)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", this.f9693n.mo16241P());
                } catch (JSONException unused) {
                }
                m14388a("click_time", jSONObject, Math.max(SystemClock.elapsedRealtime() - this.f9669C, 0L));
            }
        }
    }

    /* renamed from: a */
    private void m14389a(boolean z, final String str) {
        if (z) {
            final int m14395j = m14395j();
            C2703c.m14204a(new AbstractRunnableC2513h("sendPrefLog") { // from class: com.bytedance.sdk.openadsdk.b.j.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C2995f mo16928z = C2985o.m16727d().mo16928z();
                        boolean m14391a = C2732j.this.m14391a(mo16928z, str);
                        if (m14391a) {
                            if (!TextUtils.isEmpty(C2995f.f11889b)) {
                                C2732j.this.m14384a(m14395j, str);
                                return;
                            }
                            if (TextUtils.isEmpty(mo16928z.f11890c) || !m14391a) {
                                return;
                            }
                            String str2 = mo16928z.f11890c;
                            C2485b m13207c = C3105c.m17819a().m17824b().m13207c();
                            m13207c.m13248a(str2);
                            HashMap hashMap = new HashMap();
                            hashMap.put("content-type", "application/json; charset=utf-8");
                            m13207c.m13252d(hashMap);
                            m13207c.m13244a(new AbstractC2482a() { // from class: com.bytedance.sdk.openadsdk.b.j.1.1
                                @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
                                /* renamed from: a */
                                public void mo13211a(AbstractC2486c abstractC2486c, C2483b c2483b) {
                                    try {
                                        C2995f.f11889b = c2483b.m13227d();
                                        C2732j.this.m14384a(m14395j, str);
                                    } catch (Exception e2) {
                                        C2528l.m13483c("LandingPageLog", "TTWebViewClient : onPageFinished", e2);
                                    }
                                }

                                @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
                                /* renamed from: a */
                                public void mo13212a(AbstractC2486c abstractC2486c, IOException iOException) {
                                    C2528l.m13477b("send landing page js error", iOException.toString());
                                }
                            });
                        }
                    } catch (Throwable th) {
                        C2528l.m13485d(th.getMessage());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14384a(int i2, String str) {
        try {
            if (TextUtils.isEmpty(C2995f.f11889b)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder(C2995f.f11889b);
            jSONObject.putOpt(BidResponsedEx.KEY_CID, m14397a().mo16250Y());
            jSONObject.putOpt("ad_id", m14397a().mo16250Y());
            jSONObject.put("log_extra", m14397a().mo16303ac());
            C3164ac.m18283a(sb, "\"/** adInfo **/\"", jSONObject.toString());
            C3164ac.m18283a(sb, "\"/** first_page **/\"", String.valueOf(i2));
            C3164ac.m18283a(sb, "\"/** ix_to_externalurl **/\"", this.f9682c != -1 ? "1" : "0");
            C3164ac.m18283a(sb, "\"/** preload_status **/\"", this.f9674H == 2 ? "2" : "0");
            C3164ac.m18283a(sb, "\"/** scene_state **/\"", str);
            C3164ac.m18283a(sb, "\"/** web_init_time **/\"", String.valueOf(this.f9680N));
            C3164ac.m18283a(sb, "\"/** channel_name **/\"", "\"" + m14397a().mo16306af() + "\"");
            C3164ac.m18283a(sb, "\"/** session_id **/\"", "\"" + UUID.randomUUID().toString() + "\"");
            C3164ac.m18283a(sb, "\"/** web_url **/\"", "\"" + m14397a().mo16241P() + "\"");
            String sb2 = sb.toString();
            if (TextUtils.isEmpty(sb2)) {
                return;
            }
            final String m14393c = m14393c(sb2);
            if (TextUtils.isEmpty(m14393c) || this.f9703x == null) {
                return;
            }
            C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.j.2
                @Override // java.lang.Runnable
                public void run() {
                    C2527k.m13465a(C2732j.this.f9703x, m14393c);
                }
            });
        } catch (Throwable th) {
            C2528l.m13485d(th.getMessage());
        }
    }

    /* renamed from: j */
    private int m14395j() {
        WebView webView = this.f9703x;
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
    /* renamed from: a */
    public boolean m14391a(C2995f c2995f, String str) {
        str.hashCode();
        switch (str) {
            case "0":
                return c2995f.f11891d;
            case "1":
                return c2995f.f11892e;
            case "2":
                return c2995f.f11893f;
            default:
                return false;
        }
    }
}
