package com.bytedance.sdk.openadsdk.component.reward.p237a;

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
import com.bytedance.sdk.component.p159a.AbstractC2112e;
import com.bytedance.sdk.component.p159a.C2113f;
import com.bytedance.sdk.component.p159a.C2125r;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.utils.HomeWatcherReceiver;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.common.C2753a;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractC2860e;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3085d;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3086e;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3088g;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.p264j.p265a.InterfaceC3092a;
import com.bytedance.sdk.openadsdk.p270l.AbstractC3106a;
import com.bytedance.sdk.openadsdk.p270l.C3112g;
import com.bytedance.sdk.openadsdk.p270l.C3113h;
import com.bytedance.sdk.openadsdk.p270l.EnumC3109d;
import com.bytedance.sdk.openadsdk.p270l.InterfaceC3108c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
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
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.g */
/* loaded from: classes2.dex */
public class C2790g implements Handler.Callback, InterfaceC3088g {

    /* renamed from: h */
    private static final C3112g.a f10145h = new C3112g.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.1
        @Override // com.bytedance.sdk.openadsdk.p270l.C3112g.a
        /* renamed from: a */
        public void mo13879a(String str, String str2) {
            C2528l.m13477b(str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.p270l.C3112g.a
        /* renamed from: a */
        public void mo13880a(String str, String str2, Throwable th) {
            C2528l.m13483c(str, str2, th);
        }
    };

    /* renamed from: i */
    private volatile boolean f10153i;

    /* renamed from: j */
    private final Activity f10154j;

    /* renamed from: k */
    private final AbstractC2944q f10155k;

    /* renamed from: l */
    private final String f10156l;

    /* renamed from: m */
    private final C2784a f10157m;

    /* renamed from: o */
    private C2796m f10159o;

    /* renamed from: q */
    private PlayableLoadingView f10161q;

    /* renamed from: s */
    private HomeWatcherReceiver f10163s;

    /* renamed from: t */
    private C3113h f10164t;

    /* renamed from: u */
    private boolean f10165u;

    /* renamed from: v */
    private boolean f10166v;

    /* renamed from: a */
    protected final AtomicBoolean f10146a = new AtomicBoolean(false);

    /* renamed from: n */
    private final Handler f10158n = new Handler(this);

    /* renamed from: b */
    boolean f10147b = false;

    /* renamed from: c */
    boolean f10148c = false;

    /* renamed from: d */
    long f10149d = 0;

    /* renamed from: e */
    int f10150e = 0;

    /* renamed from: f */
    int f10151f = 0;

    /* renamed from: g */
    int f10152g = 0;

    /* renamed from: p */
    private int f10160p = 1;

    /* renamed from: r */
    private boolean f10162r = true;

    /* renamed from: w */
    private final InterfaceC3085d f10167w = new InterfaceC3085d() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.8
        @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3085d
        /* renamed from: a */
        public void mo13884a(int i2) {
        }

        @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3085d
        /* renamed from: b */
        public void mo13885b() {
        }

        @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3085d
        /* renamed from: a */
        public void mo13883a() {
            if (C2790g.this.f10157m.f10090V.isFinishing() || !C2790g.this.f10157m.f10094a.mo16291aQ() || C2947t.m16467i(C2790g.this.f10157m.f10094a)) {
                return;
            }
            C2790g.this.f10158n.removeMessages(800);
            C2790g.this.f10158n.sendMessage(C2790g.m14760b(1));
        }
    };

    public C2790g(C2784a c2784a) {
        this.f10157m = c2784a;
        this.f10154j = c2784a.f10090V;
        this.f10156l = c2784a.f10100g;
        this.f10155k = c2784a.f10094a;
    }

    /* renamed from: b */
    public static Message m14760b(int i2) {
        Message obtain = Message.obtain();
        obtain.what = 800;
        obtain.arg1 = i2;
        return obtain;
    }

    /* renamed from: a */
    public void m14768a() {
        if (this.f10165u) {
            return;
        }
        this.f10165u = true;
        this.f10159o = this.f10157m.f10085Q;
        this.f10160p = this.f10157m.f10103j;
        m14765p();
        if (C2947t.m16460b(this.f10155k)) {
            DeviceUtils.AudioInfoReceiver.m18236a(this);
        }
        if (m14766q() && C2947t.m16469k(this.f10155k) && C2947t.m16467i(this.f10155k)) {
            Handler handler = this.f10158n;
            handler.sendMessageDelayed(handler.obtainMessage(800, 2, 0), WorkRequest.MIN_BACKOFF_MILLIS);
        }
    }

    /* renamed from: a */
    public void m14774a(final InterfaceC3086e interfaceC3086e, boolean z) {
        InterfaceC3091a interfaceC3091a;
        C2125r m17552a;
        C3113h m17934a;
        if (C2947t.m16460b(this.f10155k)) {
            if (C2922h.m15900b().m15941q()) {
                C3112g.m17885a(f10145h);
            }
            AbstractC3106a abstractC3106a = new AbstractC3106a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.2
                @Override // com.bytedance.sdk.openadsdk.p270l.AbstractC3106a
                /* renamed from: a */
                public EnumC3109d mo13886a() {
                    String m14505f = C2753a.m14505f();
                    m14505f.hashCode();
                    switch (m14505f) {
                        case "2g":
                            return EnumC3109d.TYPE_2G;
                        case "3g":
                            return EnumC3109d.TYPE_3G;
                        case "4g":
                            return EnumC3109d.TYPE_4G;
                        case "5g":
                            return EnumC3109d.TYPE_5G;
                        case "wifi":
                            return EnumC3109d.TYPE_WIFI;
                        default:
                            return EnumC3109d.TYPE_UNKNOWN;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.p270l.AbstractC3106a
                /* renamed from: b */
                public void mo14804b() {
                    C2790g.this.f10157m.f10085Q.m15006j().m17592d(true);
                    InterfaceC3086e interfaceC3086e2 = interfaceC3086e;
                    if (interfaceC3086e2 != null) {
                        interfaceC3086e2.mo13771a();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.p270l.AbstractC3106a
                /* renamed from: a */
                public void mo13887a(JSONObject jSONObject) {
                    C2703c.m14240b(C2790g.this.f10155k, C2790g.this.f10156l, "playable_track", jSONObject);
                }
            };
            InterfaceC3108c interfaceC3108c = new InterfaceC3108c() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.3
                @Override // com.bytedance.sdk.openadsdk.p270l.InterfaceC3108c
                /* renamed from: a */
                public void mo13881a(String str, JSONObject jSONObject) {
                    C2790g.this.f10157m.f10085Q.m15006j().mo17576a(str, jSONObject);
                }
            };
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(BidResponsedEx.KEY_CID, this.f10155k.mo16250Y());
                jSONObject.put("log_extra", this.f10155k.mo16303ac());
                m17934a = C3113h.m17893a(C2985o.m16723a(), this.f10157m.f10085Q.m15004h().getWebView(), interfaceC3108c, abstractC3106a).m17961f(this.f10157m.f10085Q.m15018v()).m17958e(C2753a.m14499a(C2985o.m16723a())).m17932a(C2753a.m14498a()).m17959e(jSONObject).m17933a("sdkEdition", C2753a.m14502c()).m17941b(C2753a.m14504e()).m17954d(C2753a.m14503d()).m17949c(false).m17934a(z);
                this.f10164t = m17934a;
            } catch (Exception unused) {
                if (this.f10164t == null) {
                    interfaceC3091a = new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.4
                        @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
                        public InterfaceC3092a getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return C3093b.m17751b().m17755a("PlayablePlugin_init").m17757b(jSONObject2.toString());
                        }
                    };
                }
            } catch (Throwable th) {
                if (this.f10164t == null) {
                    C3095b.m17790a("PlayablePlugin_init", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.4
                        @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
                        public InterfaceC3092a getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return C3093b.m17751b().m17755a("PlayablePlugin_init").m17757b(jSONObject2.toString());
                        }
                    });
                }
                throw th;
            }
            if (m17934a == null) {
                interfaceC3091a = new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.4
                    @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
                    public InterfaceC3092a getLogStats() throws Exception {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("PlayablePlugin_is_null", true);
                        return C3093b.m17751b().m17755a("PlayablePlugin_init").m17757b(jSONObject2.toString());
                    }
                };
                C3095b.m17790a("PlayablePlugin_init", false, interfaceC3091a);
            }
            if (this.f10164t != null && !TextUtils.isEmpty(C2947t.m16462d(this.f10155k))) {
                this.f10164t.m17948c(C2947t.m16462d(this.f10155k));
            }
            C3113h c3113h = this.f10164t;
            if (c3113h != null) {
                Set<String> m17976k = c3113h.m17976k();
                final WeakReference weakReference = new WeakReference(this.f10164t);
                for (String str : m17976k) {
                    if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (m17552a = this.f10157m.f10085Q.m15006j().m17552a()) != null) {
                        m17552a.m11174a(str, new AbstractC2112e<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.5
                            @Override // com.bytedance.sdk.component.p159a.AbstractC2112e
                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public JSONObject mo11106a(JSONObject jSONObject2, C2113f c2113f) {
                                try {
                                    C3113h c3113h2 = (C3113h) weakReference.get();
                                    if (c3113h2 == null) {
                                        return null;
                                    }
                                    return c3113h2.m17956d(mo11092a(), jSONObject2);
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

    /* renamed from: p */
    private void m14765p() {
        this.f10161q = (PlayableLoadingView) this.f10154j.findViewById(C3174i.f13173bi);
    }

    /* renamed from: q */
    private boolean m14766q() {
        if (this.f10161q == null) {
            return false;
        }
        if (this.f10155k.mo16291aQ() && C2947t.m16469k(this.f10155k)) {
            this.f10161q.m17421b();
            return true;
        }
        this.f10161q.m17420a();
        return false;
    }

    /* renamed from: b */
    public void m14779b() {
        if (this.f10146a.getAndSet(true)) {
            return;
        }
        this.f10159o.m14976F();
        if (C2947t.m16461c(this.f10155k)) {
            this.f10159o.m15002f();
        }
    }

    /* renamed from: a */
    public void m14772a(DownloadListener downloadListener) {
        SSWebView m15005i = this.f10159o.m15005i();
        if (m15005i == null) {
            return;
        }
        String m14767r = m14767r();
        if (TextUtils.isEmpty(m14767r)) {
            return;
        }
        m15005i.setWebViewClient(new C3041e(this.f10154j, this.f10159o.m15007k(), this.f10155k.mo16250Y(), null, false) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                if (C2790g.this.f10162r) {
                    C2703c.m14245c(C2790g.this.f10155k, C2790g.this.f10156l, "loading_h5_success", null);
                }
                super.onPageFinished(webView, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                C2790g.this.f10162r = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                C2790g.this.f10162r = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i2, String str, String str2) {
                super.onReceivedError(webView, i2, str, str2);
                C2790g.this.f10162r = false;
            }
        });
        C2528l.m13477b("TTAD.RFPM", "startWebViewLoading: " + m14767r);
        m15005i.m13589a_(m14767r);
        m15005i.setDisplayZoomControls(false);
        m15005i.setWebChromeClient(new C3040d(this.f10159o.m15007k(), this.f10159o.m15008l()));
        m15005i.setDownloadListener(downloadListener);
    }

    /* renamed from: r */
    private String m14767r() {
        String mo16832A = C2985o.m16727d().mo16832A();
        C2528l.m13482c("Playable", "getPlayableLoadH5Url->loadH5Url=" + mo16832A);
        if (TextUtils.isEmpty(mo16832A) || this.f10155k.mo16301aa() == null) {
            return mo16832A;
        }
        String m16016b = this.f10155k.mo16301aa().m16016b();
        double m16021d = this.f10155k.mo16301aa().m16021d();
        int m16022e = this.f10155k.mo16301aa().m16022e();
        String m16133a = (this.f10155k.mo16239N() == null || TextUtils.isEmpty(this.f10155k.mo16239N().m16133a())) ? "" : this.f10155k.mo16239N().m16133a();
        String mo16250Y = this.f10155k.mo16250Y();
        String m16019c = this.f10155k.mo16301aa().m16019c();
        String m16012a = this.f10155k.mo16301aa().m16012a();
        String m16016b2 = this.f10155k.mo16301aa().m16016b();
        String mo16247V = this.f10155k.mo16247V();
        StringBuilder sb = new StringBuilder("appname=");
        sb.append(URLEncoder.encode(m16016b));
        sb.append("&stars=");
        sb.append(m16021d);
        sb.append("&comments=");
        sb.append(m16022e);
        sb.append("&icon=");
        sb.append(URLEncoder.encode(m16133a));
        sb.append("&downloading=true&id=");
        sb.append(URLEncoder.encode(mo16250Y));
        sb.append("&packageName=");
        sb.append(URLEncoder.encode(m16019c));
        sb.append("&downloadUrl=");
        sb.append(URLEncoder.encode(m16012a));
        sb.append("&name=");
        sb.append(URLEncoder.encode(m16016b2));
        sb.append("&orientation=");
        sb.append(this.f10160p == 1 ? "portrait" : "landscape");
        sb.append("&apptitle=");
        sb.append(URLEncoder.encode(mo16247V));
        String str = mo16832A + "?" + ((Object) sb);
        C2528l.m13482c("Playable", "Playable-loadH5Url=" + str);
        return str;
    }

    /* renamed from: c */
    public void m14782c() {
        this.f10147b = true;
    }

    /* renamed from: d */
    public boolean m14788d() {
        return this.f10147b;
    }

    /* renamed from: e */
    public void m14789e() {
        if (this.f10166v) {
            return;
        }
        this.f10166v = true;
        m14785c(false);
        m14758a(this.f10154j.getApplicationContext());
        C3113h c3113h = this.f10164t;
        if (c3113h != null) {
            c3113h.m17928L();
        }
        this.f10158n.removeCallbacksAndMessages(null);
        DeviceUtils.AudioInfoReceiver.m18238b(this);
    }

    /* renamed from: a */
    public void m14777a(boolean z) {
        if (z) {
            this.f10159o.m15004h().setDomStorageEnabled(true);
        }
    }

    /* renamed from: b */
    public void m14781b(boolean z) {
        if (z) {
            try {
                if (!TextUtils.isEmpty(this.f10159o.m15018v()) && this.f10159o.m15016t() != 0) {
                    C3095b.m17787a().m17797a(this.f10159o.m15018v(), this.f10159o.m15016t(), this.f10159o.m15017u());
                }
            } catch (Throwable unused) {
            }
        }
        if (z) {
            try {
                if (TextUtils.isEmpty(this.f10159o.m15018v())) {
                    return;
                }
                C3095b.m17787a().m17803b(this.f10159o.m15018v());
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: f */
    public void m14792f() {
        try {
            HomeWatcherReceiver homeWatcherReceiver = new HomeWatcherReceiver();
            this.f10163s = homeWatcherReceiver;
            homeWatcherReceiver.m13419a(new HomeWatcherReceiver.InterfaceC2516a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.g.7
                @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.InterfaceC2516a
                /* renamed from: a */
                public void mo13420a() {
                    C2790g.this.f10148c = true;
                }

                @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.InterfaceC2516a
                /* renamed from: b */
                public void mo13421b() {
                    C2790g.this.f10148c = true;
                }
            });
            this.f10154j.getApplicationContext().registerReceiver(this.f10163s, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m14758a(Context context) {
        try {
            this.f10163s.m13419a(null);
            context.getApplicationContext().unregisterReceiver(this.f10163s);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m14775a(String str) {
        if (this.f10148c) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, System.currentTimeMillis() - this.f10149d);
            } catch (JSONException e2) {
                C2528l.m13483c("TTAD.RFPM", "sendPlayableEvent error", e2);
            }
            C2703c.m14240b(this.f10155k, this.f10156l, str, jSONObject);
            if ("return_foreground".equals(str)) {
                this.f10148c = false;
            }
        }
    }

    /* renamed from: g */
    public void m14795g() {
        this.f10149d = System.currentTimeMillis();
        Handler handler = this.f10158n;
        handler.sendMessage(handler.obtainMessage(IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR, m14798j(), 0));
        m14785c(true);
    }

    /* renamed from: a */
    public void m14776a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, System.currentTimeMillis() - this.f10149d);
            } catch (JSONException e2) {
                C2528l.m13483c("TTAD.RFPM", "endShow json error", e2);
            }
        }
    }

    /* renamed from: c */
    public void m14783c(int i2) {
        PlayableLoadingView playableLoadingView = this.f10161q;
        if (playableLoadingView != null) {
            playableLoadingView.setProgress(i2);
        }
    }

    /* renamed from: a */
    public void m14773a(AbstractC2860e abstractC2860e) {
        PlayableLoadingView playableLoadingView = this.f10161q;
        if (playableLoadingView == null || playableLoadingView.getPlayView() == null || !C2947t.m16469k(this.f10155k)) {
            return;
        }
        this.f10161q.getPlayView().setOnClickListener(abstractC2860e);
        this.f10161q.getPlayView().setOnTouchListener(abstractC2860e);
    }

    /* renamed from: h */
    public void m14796h() {
        PlayableLoadingView playableLoadingView = this.f10161q;
        if (playableLoadingView != null) {
            playableLoadingView.m17420a();
        }
    }

    /* renamed from: i */
    public boolean m14797i() {
        return this.f10153i;
    }

    /* renamed from: c */
    public void m14785c(boolean z) {
        this.f10153i = z;
        if (z) {
            return;
        }
        this.f10158n.removeMessages(IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR);
    }

    /* renamed from: d */
    public int m14786d(int i2) {
        return this.f10152g - (this.f10151f - i2);
    }

    /* renamed from: j */
    public int m14798j() {
        return this.f10151f;
    }

    /* renamed from: k */
    public int m14799k() {
        return this.f10150e;
    }

    /* renamed from: a */
    public void m14769a(int i2, AbstractC2944q abstractC2944q, boolean z) {
        if (abstractC2944q == null) {
            return;
        }
        this.f10151f = abstractC2944q.mo16317aq();
        this.f10152g = C2985o.m16727d().mo16861a(String.valueOf(i2), z);
    }

    /* renamed from: e */
    public void m14790e(int i2) {
        this.f10150e = i2 - 1;
    }

    /* renamed from: f */
    public void m14793f(int i2) {
        this.f10150e = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3088g
    /* renamed from: a */
    public void mo13874a(int i2) {
        if (!C2947t.m16470l(this.f10157m.f10094a) || this.f10157m.f10114u.get()) {
            if (C2947t.m16469k(this.f10157m.f10094a) || C2947t.m16470l(this.f10157m.f10094a)) {
                if (this.f10157m.f10083O.m17749b()) {
                    C2528l.m13477b("TTAD.RFPM", "onVolumeChanged by SDK mIsMute=" + this.f10157m.f10097d + " mVolume=" + i2 + " mLastVolume=" + this.f10157m.f10083O.m17745a());
                    if (i2 == 0) {
                        this.f10157m.f10086R.m14846b(true);
                        this.f10157m.f10075G.m14892b(true);
                        return;
                    } else {
                        this.f10157m.f10086R.m14846b(false);
                        this.f10157m.f10075G.m14892b(false);
                        return;
                    }
                }
                this.f10157m.f10083O.m17746a(-1);
                C2528l.m13477b("TTAD.RFPM", "onVolumeChanged by User mIsMute=" + this.f10157m.f10097d + " mVolume=" + i2 + " mLastVolume=" + this.f10157m.f10083O.m17745a());
                if (this.f10157m.f10098e) {
                    if (i2 == 0) {
                        this.f10157m.f10097d = true;
                        this.f10157m.f10086R.m14846b(true);
                        this.f10157m.f10075G.m14892b(true);
                    } else {
                        this.f10157m.f10097d = false;
                        this.f10157m.f10086R.m14846b(false);
                        this.f10157m.f10075G.m14892b(false);
                    }
                }
            }
        }
    }

    /* renamed from: l */
    public void m14800l() {
        C3113h c3113h = this.f10164t;
        if (c3113h != null) {
            c3113h.m17923G();
            if (C3165ad.m18389d(this.f10157m.f10085Q.m15004h())) {
                this.f10164t.m17942b(true);
            }
        }
    }

    /* renamed from: m */
    public void m14801m() {
        C3113h c3113h = this.f10164t;
        if (c3113h != null) {
            c3113h.m17922F();
            this.f10164t.m17942b(false);
        }
        this.f10158n.removeMessages(IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR);
    }

    /* renamed from: d */
    public void m14787d(boolean z) {
        C3113h c3113h = this.f10164t;
        if (c3113h != null) {
            c3113h.m17942b(z);
        }
    }

    /* renamed from: e */
    public void m14791e(boolean z) {
        C3113h c3113h = this.f10164t;
        if (c3113h != null) {
            c3113h.m17934a(z);
        }
    }

    /* renamed from: a */
    public void m14770a(int i2, String str, String str2) {
        try {
            C3113h c3113h = this.f10164t;
            if (c3113h != null) {
                c3113h.m17936a(i2, str, str2);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m14778a(boolean z, String str, int i2) {
        try {
            C3113h c3113h = this.f10164t;
            if (c3113h != null) {
                c3113h.m17940a(z, str, i2);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public void m14780b(String str) {
        C3113h c3113h = this.f10164t;
        if (c3113h != null) {
            c3113h.m17967h(str);
        }
    }

    /* renamed from: c */
    public void m14784c(String str) {
        C3113h c3113h = this.f10164t;
        if (c3113h != null) {
            c3113h.m17965g(str);
        }
    }

    /* renamed from: n */
    public void m14802n() {
        this.f10158n.removeMessages(IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR);
        this.f10158n.removeMessages(600);
    }

    /* renamed from: a */
    public void m14771a(long j2) {
        Message obtain = Message.obtain();
        obtain.what = IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR;
        obtain.arg1 = m14799k();
        this.f10158n.sendMessageDelayed(obtain, j2);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 900) {
            if (!this.f10153i || !C2947t.m16469k(this.f10157m.f10094a)) {
                return true;
            }
            int i2 = message.arg1;
            if (i2 > 0) {
                this.f10157m.f10086R.m14850d(true);
                int m14786d = this.f10157m.f10077I.m14786d(i2);
                if (m14786d == i2) {
                    this.f10157m.f10086R.m14842a(String.valueOf(i2), null);
                } else if (m14786d > 0) {
                    this.f10157m.f10086R.m14842a(String.valueOf(i2), String.format(C2535s.m13523a(this.f10157m.f10090V.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(m14786d)));
                } else {
                    this.f10157m.f10086R.m14842a(String.valueOf(i2), C2535s.m13523a(this.f10157m.f10090V.getApplicationContext(), "tt_txt_skip"));
                    this.f10157m.f10086R.m14852e(true);
                }
                Message obtain = Message.obtain();
                obtain.what = IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR;
                obtain.arg1 = i2 - 1;
                this.f10158n.sendMessageDelayed(obtain, 1000L);
                this.f10157m.f10077I.m14790e(i2);
            } else if (C2947t.m16461c(this.f10155k)) {
                this.f10157m.f10086R.m14847c();
                this.f10157m.f10086R.m14852e(true);
            } else {
                this.f10157m.f10086R.m14850d(false);
                this.f10157m.f10072D.set(true);
                this.f10157m.f10093Y.m15082p();
            }
            this.f10157m.f10090V.mo13763j();
        } else if (message.what == 800) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                if (this.f10157m.f10094a.mo16236K() != null) {
                    jSONObject.put("playable_url", this.f10157m.f10094a.mo16236K().m10566l());
                }
            } catch (JSONException e2) {
                C2528l.m13483c("TTAD.RFPM", "handleMessage json error", e2);
            }
            C2703c.m14240b(this.f10157m.f10094a, this.f10157m.f10090V.f8924a, "remove_loading_page", jSONObject);
            this.f10158n.removeMessages(800);
            this.f10157m.f10077I.m14796h();
        }
        return true;
    }

    /* renamed from: o */
    public InterfaceC3085d m14803o() {
        return this.f10167w;
    }

    /* renamed from: f */
    public void m14794f(boolean z) {
        if (z) {
            boolean m16469k = C2947t.m16469k(this.f10155k);
            if (m16469k && this.f10155k.mo16291aQ() && !C2947t.m16467i(this.f10155k)) {
                Handler handler = this.f10158n;
                handler.sendMessageDelayed(handler.obtainMessage(800, 0, 0), 1000L);
            }
            if (m16469k) {
                this.f10157m.f10077I.m14779b();
                this.f10157m.f10085Q.m14996b(true);
                this.f10157m.f10085Q.m14997c(true);
                C2703c.m14245c(this.f10157m.f10094a, this.f10156l, "py_loading_success", null);
            }
        }
    }
}
