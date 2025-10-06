package com.bytedance.sdk.openadsdk.component.reward.a;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.work.WorkRequest;
import com.bytedance.sdk.component.a.r;
import com.bytedance.sdk.component.utils.HomeWatcherReceiver;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.l.g;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* compiled from: RewardFullPlayableManager.java */
/* loaded from: classes2.dex */
public class g implements Handler.Callback, com.bytedance.sdk.openadsdk.i.g {

    /* renamed from: h, reason: collision with root package name */
    private static final g.a f5260h = new g.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.1
        @Override // com.bytedance.sdk.openadsdk.l.g.a
        public void a(String str, String str2) {
            com.bytedance.sdk.component.utils.l.b(str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.l.g.a
        public void a(String str, String str2, Throwable th) {
            com.bytedance.sdk.component.utils.l.c(str, str2, th);
        }
    };

    /* renamed from: i, reason: collision with root package name */
    private volatile boolean f5268i;

    /* renamed from: j, reason: collision with root package name */
    private final Activity f5269j;

    /* renamed from: k, reason: collision with root package name */
    private final q f5270k;

    /* renamed from: l, reason: collision with root package name */
    private final String f5271l;

    /* renamed from: m, reason: collision with root package name */
    private final a f5272m;

    /* renamed from: o, reason: collision with root package name */
    private m f5274o;

    /* renamed from: q, reason: collision with root package name */
    private PlayableLoadingView f5276q;

    /* renamed from: s, reason: collision with root package name */
    private HomeWatcherReceiver f5278s;
    private com.bytedance.sdk.openadsdk.l.h t;
    private boolean u;
    private boolean v;

    /* renamed from: a, reason: collision with root package name */
    protected final AtomicBoolean f5261a = new AtomicBoolean(false);

    /* renamed from: n, reason: collision with root package name */
    private final Handler f5273n = new Handler(this);

    /* renamed from: b, reason: collision with root package name */
    boolean f5262b = false;

    /* renamed from: c, reason: collision with root package name */
    boolean f5263c = false;

    /* renamed from: d, reason: collision with root package name */
    long f5264d = 0;

    /* renamed from: e, reason: collision with root package name */
    int f5265e = 0;

    /* renamed from: f, reason: collision with root package name */
    int f5266f = 0;

    /* renamed from: g, reason: collision with root package name */
    int f5267g = 0;

    /* renamed from: p, reason: collision with root package name */
    private int f5275p = 1;

    /* renamed from: r, reason: collision with root package name */
    private boolean f5277r = true;
    private final com.bytedance.sdk.openadsdk.i.d w = new com.bytedance.sdk.openadsdk.i.d() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.8
        @Override // com.bytedance.sdk.openadsdk.i.d
        public void a(int i2) {
        }

        @Override // com.bytedance.sdk.openadsdk.i.d
        public void b() {
        }

        @Override // com.bytedance.sdk.openadsdk.i.d
        public void a() {
            if (g.this.f5272m.V.isFinishing() || !g.this.f5272m.f5216a.aQ() || t.i(g.this.f5272m.f5216a)) {
                return;
            }
            g.this.f5273n.removeMessages(800);
            g.this.f5273n.sendMessage(g.b(1));
        }
    };

    public g(a aVar) {
        this.f5272m = aVar;
        this.f5269j = aVar.V;
        this.f5271l = aVar.f5222g;
        this.f5270k = aVar.f5216a;
    }

    public static Message b(int i2) {
        Message obtain = Message.obtain();
        obtain.what = 800;
        obtain.arg1 = i2;
        return obtain;
    }

    public void a() {
        if (this.u) {
            return;
        }
        this.u = true;
        this.f5274o = this.f5272m.Q;
        this.f5275p = this.f5272m.f5225j;
        p();
        if (t.b(this.f5270k)) {
            DeviceUtils.AudioInfoReceiver.a(this);
        }
        if (q() && t.k(this.f5270k) && t.i(this.f5270k)) {
            Handler handler = this.f5273n;
            handler.sendMessageDelayed(handler.obtainMessage(800, 2, 0), WorkRequest.MIN_BACKOFF_MILLIS);
        }
    }

    public void a(final com.bytedance.sdk.openadsdk.i.e eVar, boolean z) {
        com.bytedance.sdk.openadsdk.j.a aVar;
        r a2;
        com.bytedance.sdk.openadsdk.l.h a3;
        if (t.b(this.f5270k)) {
            if (com.bytedance.sdk.openadsdk.core.h.b().q()) {
                com.bytedance.sdk.openadsdk.l.g.a(f5260h);
            }
            com.bytedance.sdk.openadsdk.l.a aVar2 = new com.bytedance.sdk.openadsdk.l.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.2
                @Override // com.bytedance.sdk.openadsdk.l.a
                public com.bytedance.sdk.openadsdk.l.d a() {
                    String f2 = com.bytedance.sdk.openadsdk.common.a.f();
                    f2.hashCode();
                    switch (f2) {
                        case "2g":
                            return com.bytedance.sdk.openadsdk.l.d.TYPE_2G;
                        case "3g":
                            return com.bytedance.sdk.openadsdk.l.d.TYPE_3G;
                        case "4g":
                            return com.bytedance.sdk.openadsdk.l.d.TYPE_4G;
                        case "5g":
                            return com.bytedance.sdk.openadsdk.l.d.TYPE_5G;
                        case "wifi":
                            return com.bytedance.sdk.openadsdk.l.d.TYPE_WIFI;
                        default:
                            return com.bytedance.sdk.openadsdk.l.d.TYPE_UNKNOWN;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.l.a
                public void b() {
                    g.this.f5272m.Q.j().d(true);
                    com.bytedance.sdk.openadsdk.i.e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.a();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.l.a
                public void a(JSONObject jSONObject) {
                    com.bytedance.sdk.openadsdk.b.c.b(g.this.f5270k, g.this.f5271l, "playable_track", jSONObject);
                }
            };
            com.bytedance.sdk.openadsdk.l.c cVar = new com.bytedance.sdk.openadsdk.l.c() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.3
                @Override // com.bytedance.sdk.openadsdk.l.c
                public void a(String str, JSONObject jSONObject) {
                    g.this.f5272m.Q.j().a(str, jSONObject);
                }
            };
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(BidResponsedEx.KEY_CID, this.f5270k.Y());
                jSONObject.put("log_extra", this.f5270k.ac());
                a3 = com.bytedance.sdk.openadsdk.l.h.a(o.a(), this.f5272m.Q.h().getWebView(), cVar, aVar2).f(this.f5272m.Q.v()).e(com.bytedance.sdk.openadsdk.common.a.a(o.a())).a(com.bytedance.sdk.openadsdk.common.a.a()).e(jSONObject).a("sdkEdition", com.bytedance.sdk.openadsdk.common.a.c()).b(com.bytedance.sdk.openadsdk.common.a.e()).d(com.bytedance.sdk.openadsdk.common.a.d()).c(false).a(z);
                this.t = a3;
            } catch (Exception unused) {
                if (this.t == null) {
                    aVar = new com.bytedance.sdk.openadsdk.j.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.4
                        @Override // com.bytedance.sdk.openadsdk.j.a
                        public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.j.a.b.b().a("PlayablePlugin_init").b(jSONObject2.toString());
                        }
                    };
                }
            } catch (Throwable th) {
                if (this.t == null) {
                    com.bytedance.sdk.openadsdk.j.b.a("PlayablePlugin_init", false, new com.bytedance.sdk.openadsdk.j.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.4
                        @Override // com.bytedance.sdk.openadsdk.j.a
                        public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.j.a.b.b().a("PlayablePlugin_init").b(jSONObject2.toString());
                        }
                    });
                }
                throw th;
            }
            if (a3 == null) {
                aVar = new com.bytedance.sdk.openadsdk.j.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.4
                    @Override // com.bytedance.sdk.openadsdk.j.a
                    public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("PlayablePlugin_is_null", true);
                        return com.bytedance.sdk.openadsdk.j.a.b.b().a("PlayablePlugin_init").b(jSONObject2.toString());
                    }
                };
                com.bytedance.sdk.openadsdk.j.b.a("PlayablePlugin_init", false, aVar);
            }
            if (this.t != null && !TextUtils.isEmpty(t.d(this.f5270k))) {
                this.t.c(t.d(this.f5270k));
            }
            com.bytedance.sdk.openadsdk.l.h hVar = this.t;
            if (hVar != null) {
                Set<String> k2 = hVar.k();
                final WeakReference weakReference = new WeakReference(this.t);
                for (String str : k2) {
                    if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (a2 = this.f5272m.Q.j().a()) != null) {
                        a2.a(str, new com.bytedance.sdk.component.a.e<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.5
                            @Override // com.bytedance.sdk.component.a.e
                            public JSONObject a(JSONObject jSONObject2, com.bytedance.sdk.component.a.f fVar) {
                                try {
                                    com.bytedance.sdk.openadsdk.l.h hVar2 = (com.bytedance.sdk.openadsdk.l.h) weakReference.get();
                                    if (hVar2 == null) {
                                        return null;
                                    }
                                    return hVar2.d(a(), jSONObject2);
                                } catch (Throwable unused2) {
                                    return null;
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    private void p() {
        this.f5276q = (PlayableLoadingView) this.f5269j.findViewById(com.bytedance.sdk.openadsdk.utils.i.bi);
    }

    private boolean q() {
        if (this.f5276q == null) {
            return false;
        }
        if (this.f5270k.aQ() && t.k(this.f5270k)) {
            this.f5276q.b();
            return true;
        }
        this.f5276q.a();
        return false;
    }

    public void b() {
        if (this.f5261a.getAndSet(true)) {
            return;
        }
        this.f5274o.F();
        if (t.c(this.f5270k)) {
            this.f5274o.f();
        }
    }

    public void a(DownloadListener downloadListener) {
        SSWebView i2 = this.f5274o.i();
        if (i2 == null) {
            return;
        }
        String r2 = r();
        if (TextUtils.isEmpty(r2)) {
            return;
        }
        i2.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.a.e(this.f5269j, this.f5274o.k(), this.f5270k.Y(), null, false) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                if (g.this.f5277r) {
                    com.bytedance.sdk.openadsdk.b.c.c(g.this.f5270k, g.this.f5271l, "loading_h5_success", null);
                }
                super.onPageFinished(webView, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                g.this.f5277r = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                g.this.f5277r = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i3, String str, String str2) {
                super.onReceivedError(webView, i3, str, str2);
                g.this.f5277r = false;
            }
        });
        com.bytedance.sdk.component.utils.l.b("TTAD.RFPM", "startWebViewLoading: " + r2);
        i2.a_(r2);
        i2.setDisplayZoomControls(false);
        i2.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.a.d(this.f5274o.k(), this.f5274o.l()));
        i2.setDownloadListener(downloadListener);
    }

    private String r() {
        String A = o.d().A();
        com.bytedance.sdk.component.utils.l.c("Playable", "getPlayableLoadH5Url->loadH5Url=" + A);
        if (TextUtils.isEmpty(A) || this.f5270k.aa() == null) {
            return A;
        }
        String b2 = this.f5270k.aa().b();
        double d2 = this.f5270k.aa().d();
        int e2 = this.f5270k.aa().e();
        String a2 = (this.f5270k.N() == null || TextUtils.isEmpty(this.f5270k.N().a())) ? "" : this.f5270k.N().a();
        String Y = this.f5270k.Y();
        String c2 = this.f5270k.aa().c();
        String a3 = this.f5270k.aa().a();
        String b3 = this.f5270k.aa().b();
        String V = this.f5270k.V();
        StringBuilder sb = new StringBuilder("appname=");
        sb.append(URLEncoder.encode(b2));
        sb.append("&stars=");
        sb.append(d2);
        sb.append("&comments=");
        sb.append(e2);
        sb.append("&icon=");
        sb.append(URLEncoder.encode(a2));
        sb.append("&downloading=true&id=");
        sb.append(URLEncoder.encode(Y));
        sb.append("&packageName=");
        sb.append(URLEncoder.encode(c2));
        sb.append("&downloadUrl=");
        sb.append(URLEncoder.encode(a3));
        sb.append("&name=");
        sb.append(URLEncoder.encode(b3));
        sb.append("&orientation=");
        sb.append(this.f5275p == 1 ? "portrait" : "landscape");
        sb.append("&apptitle=");
        sb.append(URLEncoder.encode(V));
        String str = A + "?" + ((Object) sb);
        com.bytedance.sdk.component.utils.l.c("Playable", "Playable-loadH5Url=" + str);
        return str;
    }

    public void c() {
        this.f5262b = true;
    }

    public boolean d() {
        return this.f5262b;
    }

    public void e() {
        if (this.v) {
            return;
        }
        this.v = true;
        c(false);
        a(this.f5269j.getApplicationContext());
        com.bytedance.sdk.openadsdk.l.h hVar = this.t;
        if (hVar != null) {
            hVar.L();
        }
        this.f5273n.removeCallbacksAndMessages(null);
        DeviceUtils.AudioInfoReceiver.b(this);
    }

    public void a(boolean z) {
        if (z) {
            this.f5274o.h().setDomStorageEnabled(true);
        }
    }

    public void b(boolean z) {
        if (z) {
            try {
                if (!TextUtils.isEmpty(this.f5274o.v()) && this.f5274o.t() != 0) {
                    com.bytedance.sdk.openadsdk.j.b.a().a(this.f5274o.v(), this.f5274o.t(), this.f5274o.u());
                }
            } catch (Throwable unused) {
            }
        }
        if (z) {
            try {
                if (TextUtils.isEmpty(this.f5274o.v())) {
                    return;
                }
                com.bytedance.sdk.openadsdk.j.b.a().b(this.f5274o.v());
            } catch (Throwable unused2) {
            }
        }
    }

    public void f() {
        try {
            HomeWatcherReceiver homeWatcherReceiver = new HomeWatcherReceiver();
            this.f5278s = homeWatcherReceiver;
            homeWatcherReceiver.a(new HomeWatcherReceiver.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.7
                @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.a
                public void a() {
                    g.this.f5263c = true;
                }

                @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.a
                public void b() {
                    g.this.f5263c = true;
                }
            });
            this.f5269j.getApplicationContext().registerReceiver(this.f5278s, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        } catch (Throwable unused) {
        }
    }

    private void a(Context context) {
        try {
            this.f5278s.a(null);
            context.getApplicationContext().unregisterReceiver(this.f5278s);
        } catch (Throwable unused) {
        }
    }

    public void a(String str) {
        if (this.f5263c) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, System.currentTimeMillis() - this.f5264d);
            } catch (JSONException e2) {
                com.bytedance.sdk.component.utils.l.c("TTAD.RFPM", "sendPlayableEvent error", e2);
            }
            com.bytedance.sdk.openadsdk.b.c.b(this.f5270k, this.f5271l, str, jSONObject);
            if ("return_foreground".equals(str)) {
                this.f5263c = false;
            }
        }
    }

    public void g() {
        this.f5264d = System.currentTimeMillis();
        Handler handler = this.f5273n;
        handler.sendMessage(handler.obtainMessage(IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR, j(), 0));
        c(true);
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, System.currentTimeMillis() - this.f5264d);
            } catch (JSONException e2) {
                com.bytedance.sdk.component.utils.l.c("TTAD.RFPM", "endShow json error", e2);
            }
        }
    }

    public void c(int i2) {
        PlayableLoadingView playableLoadingView = this.f5276q;
        if (playableLoadingView != null) {
            playableLoadingView.setProgress(i2);
        }
    }

    public void a(com.bytedance.sdk.openadsdk.core.b.e eVar) {
        PlayableLoadingView playableLoadingView = this.f5276q;
        if (playableLoadingView == null || playableLoadingView.getPlayView() == null || !t.k(this.f5270k)) {
            return;
        }
        this.f5276q.getPlayView().setOnClickListener(eVar);
        this.f5276q.getPlayView().setOnTouchListener(eVar);
    }

    public void h() {
        PlayableLoadingView playableLoadingView = this.f5276q;
        if (playableLoadingView != null) {
            playableLoadingView.a();
        }
    }

    public boolean i() {
        return this.f5268i;
    }

    public void c(boolean z) {
        this.f5268i = z;
        if (z) {
            return;
        }
        this.f5273n.removeMessages(IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR);
    }

    public int d(int i2) {
        return this.f5267g - (this.f5266f - i2);
    }

    public int j() {
        return this.f5266f;
    }

    public int k() {
        return this.f5265e;
    }

    public void a(int i2, q qVar, boolean z) {
        if (qVar == null) {
            return;
        }
        this.f5266f = qVar.aq();
        this.f5267g = o.d().a(String.valueOf(i2), z);
    }

    public void e(int i2) {
        this.f5265e = i2 - 1;
    }

    public void f(int i2) {
        this.f5265e = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.i.g
    public void a(int i2) {
        if (!t.l(this.f5272m.f5216a) || this.f5272m.u.get()) {
            if (t.k(this.f5272m.f5216a) || t.l(this.f5272m.f5216a)) {
                if (this.f5272m.O.b()) {
                    com.bytedance.sdk.component.utils.l.b("TTAD.RFPM", "onVolumeChanged by SDK mIsMute=" + this.f5272m.f5219d + " mVolume=" + i2 + " mLastVolume=" + this.f5272m.O.a());
                    if (i2 == 0) {
                        this.f5272m.R.b(true);
                        this.f5272m.G.b(true);
                        return;
                    } else {
                        this.f5272m.R.b(false);
                        this.f5272m.G.b(false);
                        return;
                    }
                }
                this.f5272m.O.a(-1);
                com.bytedance.sdk.component.utils.l.b("TTAD.RFPM", "onVolumeChanged by User mIsMute=" + this.f5272m.f5219d + " mVolume=" + i2 + " mLastVolume=" + this.f5272m.O.a());
                if (this.f5272m.f5220e) {
                    if (i2 == 0) {
                        this.f5272m.f5219d = true;
                        this.f5272m.R.b(true);
                        this.f5272m.G.b(true);
                    } else {
                        this.f5272m.f5219d = false;
                        this.f5272m.R.b(false);
                        this.f5272m.G.b(false);
                    }
                }
            }
        }
    }

    public void l() {
        com.bytedance.sdk.openadsdk.l.h hVar = this.t;
        if (hVar != null) {
            hVar.G();
            if (ad.d(this.f5272m.Q.h())) {
                this.t.b(true);
            }
        }
    }

    public void m() {
        com.bytedance.sdk.openadsdk.l.h hVar = this.t;
        if (hVar != null) {
            hVar.F();
            this.t.b(false);
        }
        this.f5273n.removeMessages(IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR);
    }

    public void d(boolean z) {
        com.bytedance.sdk.openadsdk.l.h hVar = this.t;
        if (hVar != null) {
            hVar.b(z);
        }
    }

    public void e(boolean z) {
        com.bytedance.sdk.openadsdk.l.h hVar = this.t;
        if (hVar != null) {
            hVar.a(z);
        }
    }

    public void a(int i2, String str, String str2) {
        try {
            com.bytedance.sdk.openadsdk.l.h hVar = this.t;
            if (hVar != null) {
                hVar.a(i2, str, str2);
            }
        } catch (Exception unused) {
        }
    }

    public void a(boolean z, String str, int i2) {
        try {
            com.bytedance.sdk.openadsdk.l.h hVar = this.t;
            if (hVar != null) {
                hVar.a(z, str, i2);
            }
        } catch (Exception unused) {
        }
    }

    public void b(String str) {
        com.bytedance.sdk.openadsdk.l.h hVar = this.t;
        if (hVar != null) {
            hVar.h(str);
        }
    }

    public void c(String str) {
        com.bytedance.sdk.openadsdk.l.h hVar = this.t;
        if (hVar != null) {
            hVar.g(str);
        }
    }

    public void n() {
        this.f5273n.removeMessages(IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR);
        this.f5273n.removeMessages(600);
    }

    public void a(long j2) {
        Message obtain = Message.obtain();
        obtain.what = IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR;
        obtain.arg1 = k();
        this.f5273n.sendMessageDelayed(obtain, j2);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 900) {
            if (!this.f5268i || !t.k(this.f5272m.f5216a)) {
                return true;
            }
            int i2 = message.arg1;
            if (i2 > 0) {
                this.f5272m.R.d(true);
                int d2 = this.f5272m.I.d(i2);
                if (d2 == i2) {
                    this.f5272m.R.a(String.valueOf(i2), null);
                } else if (d2 > 0) {
                    this.f5272m.R.a(String.valueOf(i2), String.format(s.a(this.f5272m.V.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(d2)));
                } else {
                    this.f5272m.R.a(String.valueOf(i2), s.a(this.f5272m.V.getApplicationContext(), "tt_txt_skip"));
                    this.f5272m.R.e(true);
                }
                Message obtain = Message.obtain();
                obtain.what = IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR;
                obtain.arg1 = i2 - 1;
                this.f5273n.sendMessageDelayed(obtain, 1000L);
                this.f5272m.I.e(i2);
            } else if (t.c(this.f5270k)) {
                this.f5272m.R.c();
                this.f5272m.R.e(true);
            } else {
                this.f5272m.R.d(false);
                this.f5272m.D.set(true);
                this.f5272m.Y.p();
            }
            this.f5272m.V.j();
        } else if (message.what == 800) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                if (this.f5272m.f5216a.K() != null) {
                    jSONObject.put("playable_url", this.f5272m.f5216a.K().l());
                }
            } catch (JSONException e2) {
                com.bytedance.sdk.component.utils.l.c("TTAD.RFPM", "handleMessage json error", e2);
            }
            com.bytedance.sdk.openadsdk.b.c.b(this.f5272m.f5216a, this.f5272m.V.f4195a, "remove_loading_page", jSONObject);
            this.f5273n.removeMessages(800);
            this.f5272m.I.h();
        }
        return true;
    }

    public com.bytedance.sdk.openadsdk.i.d o() {
        return this.w;
    }

    public void f(boolean z) {
        if (z) {
            boolean k2 = t.k(this.f5270k);
            if (k2 && this.f5270k.aQ() && !t.i(this.f5270k)) {
                Handler handler = this.f5273n;
                handler.sendMessageDelayed(handler.obtainMessage(800, 0, 0), 1000L);
            }
            if (k2) {
                this.f5272m.I.b();
                this.f5272m.Q.b(true);
                this.f5272m.Q.c(true);
                com.bytedance.sdk.openadsdk.b.c.c(this.f5272m.f5216a, this.f5271l, "py_loading_success", null);
            }
        }
    }
}
