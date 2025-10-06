package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.adexpress.p164b.C2162n;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2159k;
import com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b;
import com.bytedance.sdk.component.p159a.C2125r;
import com.bytedance.sdk.component.p159a.InterfaceC2119l;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2527k;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.common.C2753a;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2940m;
import com.bytedance.sdk.openadsdk.core.model.C2945r;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.p240b.InterfaceC2859d;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.core.widget.InterfaceC3042b;
import com.bytedance.sdk.openadsdk.core.widget.p256a.InterfaceC3037a;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2708e;
import com.bytedance.sdk.openadsdk.p260g.C3069a;
import com.bytedance.sdk.openadsdk.p260g.InterfaceC3070b;
import com.bytedance.sdk.openadsdk.p260g.InterfaceC3071c;
import com.bytedance.sdk.openadsdk.p260g.InterfaceC3072d;
import com.bytedance.sdk.openadsdk.p261h.C3073a;
import com.bytedance.sdk.openadsdk.p261h.p262a.C3074a;
import com.bytedance.sdk.openadsdk.p261h.p262a.C3075b;
import com.bytedance.sdk.openadsdk.p261h.p262a.C3076c;
import com.bytedance.sdk.openadsdk.p261h.p262a.C3077d;
import com.bytedance.sdk.openadsdk.p261h.p262a.C3078e;
import com.bytedance.sdk.openadsdk.p261h.p262a.C3079f;
import com.bytedance.sdk.openadsdk.p261h.p262a.C3080g;
import com.bytedance.sdk.openadsdk.p261h.p262a.C3081h;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3082a;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3083b;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3084c;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3085d;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3086e;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3087f;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3090i;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3177l;
import com.bytedance.sdk.openadsdk.utils.C3181p;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.com.bytedance.overseas.sdk.p280a.C3195d;
import com.ironsource.sdk.controller.InterfaceC7227l;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: TTAndroidObject.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.x */
/* loaded from: classes2.dex */
public class C3046x implements InterfaceC2174b, HandlerC2540x.a, InterfaceC3070b {

    /* renamed from: h */
    private static final Map<String, Boolean> f12410h;

    /* renamed from: A */
    private InterfaceC3083b f12411A;

    /* renamed from: B */
    private InterfaceC3090i f12412B;

    /* renamed from: D */
    private List<AbstractC2944q> f12414D;

    /* renamed from: E */
    private HashMap<String, C2923i> f12415E;

    /* renamed from: H */
    private InterfaceC2708e f12418H;

    /* renamed from: I */
    private C2125r f12419I;

    /* renamed from: J */
    private String f12420J;

    /* renamed from: L */
    private InterfaceC3037a f12422L;

    /* renamed from: M */
    private InterfaceC3087f f12423M;

    /* renamed from: N */
    private boolean f12424N;

    /* renamed from: O */
    private boolean f12425O;

    /* renamed from: P */
    private Context f12426P;

    /* renamed from: Q */
    private a f12427Q;

    /* renamed from: a */
    protected Map<String, Object> f12428a;

    /* renamed from: b */
    boolean f12429b;

    /* renamed from: d */
    private WeakReference<SSWebView> f12431d;

    /* renamed from: f */
    private String f12433f;

    /* renamed from: g */
    private InterfaceC3042b f12434g;

    /* renamed from: i */
    private InterfaceC3071c f12435i;

    /* renamed from: j */
    private String f12436j;

    /* renamed from: k */
    private WeakReference<View> f12437k;

    /* renamed from: l */
    private String f12438l;

    /* renamed from: m */
    private int f12439m;

    /* renamed from: n */
    private String f12440n;

    /* renamed from: o */
    private int f12441o;

    /* renamed from: q */
    private AbstractC2944q f12443q;

    /* renamed from: r */
    private InterfaceC2159k f12444r;

    /* renamed from: s */
    private InterfaceC2980l f12445s;

    /* renamed from: t */
    private JSONObject f12446t;

    /* renamed from: u */
    private InterfaceC3072d f12447u;

    /* renamed from: v */
    private InterfaceC3082a f12448v;

    /* renamed from: w */
    private InterfaceC3086e f12449w;

    /* renamed from: x */
    private InterfaceC3085d f12450x;

    /* renamed from: y */
    private JSONObject f12451y;

    /* renamed from: z */
    private InterfaceC2859d f12452z;

    /* renamed from: p */
    private boolean f12442p = true;

    /* renamed from: C */
    private boolean f12413C = true;

    /* renamed from: F */
    private boolean f12416F = false;

    /* renamed from: G */
    private boolean f12417G = false;

    /* renamed from: c */
    boolean f12430c = false;

    /* renamed from: K */
    private boolean f12421K = false;

    /* renamed from: e */
    private final HandlerC2540x f12432e = new HandlerC2540x(Looper.getMainLooper(), this);

    /* compiled from: TTAndroidObject.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.x$a */
    public interface a {
        /* renamed from: a */
        void mo15024a();
    }

    /* compiled from: TTAndroidObject.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.x$b */
    public static class b {

        /* renamed from: a */
        public String f12468a;

        /* renamed from: b */
        public String f12469b;

        /* renamed from: c */
        public String f12470c;

        /* renamed from: d */
        public JSONObject f12471d;

        /* renamed from: e */
        public int f12472e;
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b
    /* renamed from: a */
    public void mo11592a(String str) {
    }

    @JProtect
    /* renamed from: a */
    public void m17577a(JSONObject jSONObject, InterfaceC3084c interfaceC3084c) {
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b
    /* renamed from: b */
    public void mo11593b(String str) {
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f12410h = concurrentHashMap;
        concurrentHashMap.put("log_event", Boolean.TRUE);
        concurrentHashMap.put("private", Boolean.TRUE);
        concurrentHashMap.put("dispatch_message", Boolean.TRUE);
        concurrentHashMap.put("custom_event", Boolean.TRUE);
        concurrentHashMap.put("log_event_v3", Boolean.TRUE);
    }

    /* renamed from: a */
    public C3046x m17561a(InterfaceC3037a interfaceC3037a) {
        this.f12422L = interfaceC3037a;
        return this;
    }

    public C3046x(Context context) {
        this.f12426P = context;
    }

    /* renamed from: c */
    public C3046x m17586c(String str) {
        this.f12433f = str;
        return this;
    }

    /* renamed from: a */
    public C3046x m17562a(InterfaceC3042b interfaceC3042b) {
        this.f12434g = interfaceC3042b;
        return this;
    }

    /* renamed from: a */
    public C3046x m17556a(SSWebView sSWebView) {
        WebView webView = sSWebView.getWebView();
        if (webView == null) {
            return this;
        }
        try {
            C2125r m11136b = C2125r.m11171a(webView).m11131a(new C3073a()).m11133a("ToutiaoJSBridge").m11132a(new InterfaceC2119l() { // from class: com.bytedance.sdk.openadsdk.core.x.1
                @Override // com.bytedance.sdk.component.p159a.InterfaceC2119l
                /* renamed from: a */
                public <T> T mo11144a(String str, Type type) {
                    return null;
                }

                @Override // com.bytedance.sdk.component.p159a.InterfaceC2119l
                /* renamed from: a */
                public <T> String mo11145a(T t) {
                    return null;
                }
            }).m11134a(C2922h.m15900b().m15941q()).m11135b(true).m11130a().m11136b();
            this.f12419I = m11136b;
            C3078e.m17740a(m11136b, this);
            C3074a.m17736a(this.f12419I, this);
            C3075b.m17737a(this.f12419I, this);
            C3076c.m17738a(this.f12419I, this);
            C3077d.m17739a(this.f12419I, this);
            C3079f.m17741a(this.f12419I, this);
            C3081h.m17743a(this.f12419I, this);
            C3080g.m17742a(this.f12419I, sSWebView);
        } catch (Exception unused) {
        }
        return this;
    }

    /* renamed from: a */
    public C2125r m17552a() {
        return this.f12419I;
    }

    /* renamed from: o */
    private WebView m17538o() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.f12431d;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return null;
        }
        return sSWebView.getWebView();
    }

    /* renamed from: b */
    public C3046x m17580b(SSWebView sSWebView) {
        this.f12431d = new WeakReference<>(sSWebView);
        return this;
    }

    /* renamed from: a */
    public C3046x m17557a(InterfaceC2708e interfaceC2708e) {
        this.f12418H = interfaceC2708e;
        return this;
    }

    /* renamed from: a */
    public C3046x m17573a(boolean z) {
        this.f12429b = z;
        return this;
    }

    /* renamed from: b */
    public C3046x m17581b(boolean z) {
        this.f12417G = z;
        return this;
    }

    /* renamed from: d */
    public C3046x m17590d(String str) {
        this.f12436j = str;
        return this;
    }

    /* renamed from: a */
    public C3046x m17554a(View view) {
        this.f12437k = new WeakReference<>(view);
        return this;
    }

    @JProtect
    /* renamed from: p */
    private JSONObject m17540p() {
        try {
            View view = this.f12437k.get();
            SSWebView sSWebView = this.f12431d.get();
            if (view != null && sSWebView != null) {
                int[] m18381b = C3165ad.m18381b(view);
                int[] m18381b2 = C3165ad.m18381b((View) sSWebView);
                if (m18381b != null && m18381b2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("x", C3165ad.m18383c(C2985o.m16723a(), m18381b[0] - m18381b2[0]));
                    jSONObject.put("y", C3165ad.m18383c(C2985o.m16723a(), m18381b[1] - m18381b2[1]));
                    jSONObject.put("w", C3165ad.m18383c(C2985o.m16723a(), view.getWidth()));
                    jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, C3165ad.m18383c(C2985o.m16723a(), view.getHeight()));
                    jSONObject.put("isExist", true);
                    return jSONObject;
                }
                C2528l.m13490e("TTAD.AndroidObject", "setCloseButtonInfo error position or webViewPosition is null");
                return null;
            }
            C2528l.m13490e("TTAD.AndroidObject", "setCloseButtonInfo error closeButton is null");
            return null;
        } catch (Throwable th) {
            C2528l.m13472a("TTAD.AndroidObject", "setCloseButtonInfo error", th);
            return null;
        }
    }

    /* renamed from: a */
    public C3046x m17553a(int i2) {
        this.f12441o = i2;
        return this;
    }

    /* renamed from: b */
    public void m17582b() {
        C2125r c2125r = this.f12419I;
        if (c2125r == null) {
            return;
        }
        c2125r.m11177a();
        this.f12419I = null;
    }

    /* renamed from: a */
    public C3046x m17559a(AbstractC2944q abstractC2944q) {
        this.f12443q = abstractC2944q;
        return this;
    }

    /* renamed from: a */
    public C3046x m17565a(InterfaceC3083b interfaceC3083b) {
        this.f12411A = interfaceC3083b;
        return this;
    }

    /* renamed from: a */
    public C3046x m17569a(InterfaceC3090i interfaceC3090i) {
        this.f12412B = interfaceC3090i;
        return this;
    }

    /* renamed from: c */
    public AbstractC2944q m17585c() {
        return this.f12443q;
    }

    /* renamed from: d */
    public boolean m17593d() {
        AbstractC2944q abstractC2944q = this.f12443q;
        return abstractC2944q != null && abstractC2944q.mo16421v();
    }

    /* renamed from: e */
    public C3046x m17594e(String str) {
        this.f12438l = str;
        return this;
    }

    /* renamed from: b */
    public C3046x m17579b(int i2) {
        this.f12439m = i2;
        return this;
    }

    /* renamed from: f */
    public C3046x m17597f(String str) {
        this.f12440n = str;
        return this;
    }

    /* renamed from: q */
    private List<String> m17542q() {
        return Arrays.asList("appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds");
    }

    /* renamed from: a */
    public C3046x m17571a(Map<String, Object> map) {
        this.f12428a = map;
        return this;
    }

    /* renamed from: a */
    public C3046x m17555a(InterfaceC2159k interfaceC2159k) {
        this.f12444r = interfaceC2159k;
        return this;
    }

    /* renamed from: a */
    public C3046x m17560a(InterfaceC2980l interfaceC2980l) {
        this.f12445s = interfaceC2980l;
        return this;
    }

    /* renamed from: a */
    public C3046x m17563a(InterfaceC3072d interfaceC3072d) {
        this.f12447u = interfaceC3072d;
        return this;
    }

    /* renamed from: a */
    public C3046x m17558a(InterfaceC2859d interfaceC2859d) {
        this.f12452z = interfaceC2859d;
        return this;
    }

    /* renamed from: c */
    public C3046x m17587c(boolean z) {
        this.f12413C = z;
        return this;
    }

    /* renamed from: a */
    public C3046x m17572a(JSONObject jSONObject) {
        this.f12446t = jSONObject;
        return this;
    }

    /* renamed from: a */
    public C3046x m17564a(InterfaceC3082a interfaceC3082a) {
        this.f12448v = interfaceC3082a;
        return this;
    }

    /* renamed from: a */
    public C3046x m17567a(InterfaceC3086e interfaceC3086e) {
        this.f12449w = interfaceC3086e;
        return this;
    }

    /* renamed from: a */
    public C3046x m17566a(InterfaceC3085d interfaceC3085d) {
        this.f12450x = interfaceC3085d;
        return this;
    }

    /* renamed from: a */
    public C3046x m17570a(List<AbstractC2944q> list) {
        this.f12414D = list;
        return this;
    }

    /* renamed from: a */
    public C3046x m17568a(InterfaceC3087f interfaceC3087f) {
        this.f12423M = interfaceC3087f;
        return this;
    }

    /* renamed from: e */
    public boolean m17596e() {
        return this.f12430c;
    }

    @JProtect
    /* renamed from: a */
    private void m17510a(JSONObject jSONObject, int i2) throws Exception {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = m17542q().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("appName", C2753a.m14498a());
        jSONObject.put("innerAppName", C2753a.m14504e());
        jSONObject.put("aid", C2753a.m14501b());
        jSONObject.put("sdkEdition", C2753a.m14502c());
        jSONObject.put("appVersion", C2753a.m14503d());
        jSONObject.put("netType", C2753a.m14505f());
        jSONObject.put("supportList", jSONArray);
        jSONObject.put("deviceId", C2753a.m14499a(C2985o.m16723a()));
        if (DeviceUtils.m18197a(C2985o.m16723a())) {
            jSONObject.put("device_platform", "Android_Pad");
        } else {
            jSONObject.put("device_platform", "Android");
        }
        jSONObject.put("device_type", Build.VERSION.RELEASE);
    }

    /* renamed from: e */
    private void m17524e(JSONObject jSONObject) throws Exception {
        if (this.f12424N) {
            AbstractC2944q abstractC2944q = this.f12443q;
            if ((abstractC2944q instanceof C2945r) && ((C2945r) abstractC2944q).m16455bw()) {
                JSONArray jSONArray = new JSONArray();
                jSONObject.put("adInfos", jSONArray);
                for (AbstractC2944q abstractC2944q2 : ((C2945r) this.f12443q).m16457by()) {
                    JSONObject jSONObject2 = new JSONObject();
                    m17511a(jSONObject2, abstractC2944q2);
                    jSONArray.put(jSONObject2);
                }
                return;
            }
        }
        m17511a(jSONObject, this.f12443q);
    }

    /* renamed from: a */
    private static void m17511a(JSONObject jSONObject, AbstractC2944q abstractC2944q) throws Exception {
        String mo16250Y = abstractC2944q.mo16250Y();
        if (!TextUtils.isEmpty(mo16250Y)) {
            jSONObject.put(BidResponsedEx.KEY_CID, mo16250Y);
        }
        String mo16303ac = abstractC2944q.mo16303ac();
        if (!TextUtils.isEmpty(mo16303ac)) {
            jSONObject.put("log_extra", mo16303ac);
        }
        String mo16335bb = abstractC2944q.mo16335bb();
        if (!TextUtils.isEmpty(mo16335bb)) {
            jSONObject.put(DownloadModel.DOWNLOAD_URL, mo16335bb);
        }
        jSONObject.put("dc", TextUtils.isEmpty(C2985o.m16727d().mo16845M()) ? C2985o.m16727d().mo16845M() : "SG");
        jSONObject.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, C2924j.m15948a());
        jSONObject.put("isRTL", C3004o.m16961aj().mo16871ae());
    }

    /* renamed from: f */
    private void m17525f(JSONObject jSONObject) throws Exception {
        if (TextUtils.isEmpty(C2947t.m16462d(this.f12443q))) {
            return;
        }
        jSONObject.put("playable_style", C2947t.m16462d(this.f12443q));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0365, code lost:
    
        if (r4 != null) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x03b0, code lost:
    
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x03ae, code lost:
    
        if (r4 != null) goto L228;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @com.bytedance.JProtect
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject m17574a(com.bytedance.sdk.openadsdk.core.C3046x.b r23, int r24) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.C3046x.m17574a(com.bytedance.sdk.openadsdk.core.x$b, int):org.json.JSONObject");
    }

    /* renamed from: f */
    public void m17598f() {
        InterfaceC3083b interfaceC3083b;
        if (this.f12425O && (interfaceC3083b = this.f12411A) != null) {
            interfaceC3083b.mo15025a();
            return;
        }
        Context context = this.f12426P;
        if ((context instanceof Activity) && C3181p.m18447a((Activity) context)) {
            ((Activity) this.f12426P).finish();
        }
    }

    /* renamed from: b */
    public void m17584b(JSONObject jSONObject) {
        int optInt = jSONObject.optInt("landingStyle");
        String optString = jSONObject.optString("url");
        String optString2 = jSONObject.optString("fallback_url");
        boolean z = this.f12426P instanceof Activity;
        try {
            jSONObject.put("is_activity", z);
        } catch (JSONException unused) {
        }
        boolean z2 = true;
        C2703c.m14212a(this.f12443q, this.f12420J, 1, jSONObject);
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        if (optInt == 0) {
            WebView m17538o = m17538o();
            if (m17538o != null) {
                m17538o.loadUrl(optString);
                C2703c.m14212a(this.f12443q, this.f12420J, 2, (JSONObject) null);
            } else {
                C2703c.m14212a(this.f12443q, this.f12420J, -1, (JSONObject) null);
            }
        } else if (optInt == 1) {
            if (z) {
                C3181p.m18446a((Activity) this.f12426P, optString, this.f12443q, this.f12420J);
            }
        } else if (optInt == 2) {
            if (z && !C3181p.m18449b((Activity) this.f12426P, optString, this.f12443q, this.f12420J)) {
                C3181p.m18446a((Activity) this.f12426P, optString2, this.f12443q, this.f12420J);
            }
        } else if (optInt != 3) {
            z2 = false;
        } else if (z) {
            if (C3048z.m17626b(this.f12426P, optString, this.f12443q, this.f12439m, this.f12420J, false)) {
                C2703c.m14212a(this.f12443q, this.f12420J, 3, (JSONObject) null);
            } else {
                C2703c.m14212a(this.f12443q, this.f12420J, -2, (JSONObject) null);
            }
        }
        InterfaceC3042b interfaceC3042b = this.f12434g;
        if (interfaceC3042b == null || !z2) {
            return;
        }
        interfaceC3042b.mo15023a();
    }

    /* renamed from: g */
    private void m17526g(JSONObject jSONObject) {
        InterfaceC2708e interfaceC2708e;
        if (jSONObject == null || (interfaceC2708e = this.f12418H) == null) {
            return;
        }
        interfaceC2708e.mo14277b(jSONObject);
    }

    /* renamed from: a */
    private void m17509a(String str, boolean z) {
        if (this.f12418H == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            this.f12418H.mo14272a(str);
        } else {
            this.f12418H.mo14275b(str);
        }
    }

    /* renamed from: r */
    private void m17545r() {
        InterfaceC3090i interfaceC3090i = this.f12412B;
        if (interfaceC3090i == null) {
            return;
        }
        interfaceC3090i.mo15032a();
    }

    /* renamed from: s */
    private void m17546s() {
        InterfaceC3090i interfaceC3090i = this.f12412B;
        if (interfaceC3090i == null) {
            return;
        }
        interfaceC3090i.mo15033b();
    }

    /* renamed from: h */
    private void m17528h(JSONObject jSONObject) {
        InterfaceC3083b interfaceC3083b = this.f12411A;
        if (interfaceC3083b == null || jSONObject == null) {
            return;
        }
        interfaceC3083b.mo15026a(jSONObject.optBoolean("isRenderSuc", false), jSONObject.optInt("code", -1), jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE, ""));
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b
    @JavascriptInterface
    public String adInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            m17524e(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b
    @JavascriptInterface
    public String appInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            m17510a(jSONObject, 0);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b
    @JavascriptInterface
    public String getTemplateInfo() {
        m17509a("getTemplateInfo", true);
        try {
            JSONObject jSONObject = this.f12446t;
            if (jSONObject != null) {
                jSONObject.put("setting", m17549v());
                AbstractC2944q abstractC2944q = this.f12443q;
                if (abstractC2944q != null) {
                    this.f12446t.put("extension", abstractC2944q.mo16325ay());
                }
            }
            m17509a("getTemplateInfo", false);
            return this.f12446t.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b
    @JavascriptInterface
    public void renderDidFinish(String str) {
        try {
            m17535l(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b
    @JavascriptInterface
    public void muteVideo(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.x.2
                @Override // java.lang.Runnable
                public void run() {
                    C3046x.this.m17529i(jSONObject);
                }
            });
        } catch (Exception unused) {
            C2528l.m13490e("TTAD.AndroidObject", "");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b
    @JavascriptInterface
    public void dynamicTrack(String str) {
        try {
            m17537n(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b
    @JavascriptInterface
    public void changeVideoState(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.x.3
                @Override // java.lang.Runnable
                public void run() {
                    C3046x.this.m17532j(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b
    @JavascriptInterface
    public void clickEvent(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.x.4
                @Override // java.lang.Runnable
                public void run() {
                    C3046x.this.m17589c(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b
    @JavascriptInterface
    public void skipVideo() {
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.x.5
            @Override // java.lang.Runnable
            public void run() {
                C3046x.this.m17547t();
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b
    @JavascriptInterface
    public String getCurrentVideoState() {
        JSONObject jSONObject = new JSONObject();
        m17534k(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b
    @JavascriptInterface
    public void initRenderFinish() {
        C2528l.m13477b("TTAD.AndroidObject", "initRenderFinish");
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.x.6
            @Override // java.lang.Runnable
            public void run() {
                if (C3046x.this.f12422L != null) {
                    C3046x.this.f12422L.mo17444a();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m17547t() {
        InterfaceC2980l interfaceC2980l = this.f12445s;
        if (interfaceC2980l != null) {
            interfaceC2980l.mo14749a();
        }
    }

    /* renamed from: u */
    private void m17548u() {
        if (this.f12426P == null || TextUtils.isEmpty(C2985o.m16727d().mo16842J())) {
            return;
        }
        TTWebsiteActivity.m13959a(this.f12426P, this.f12443q, this.f12420J);
    }

    /* renamed from: g */
    public void m17600g() {
        InterfaceC2980l interfaceC2980l = this.f12445s;
        if (interfaceC2980l != null) {
            interfaceC2980l.mo14752b();
        }
    }

    /* renamed from: g */
    public void m17601g(String str) {
        this.f12420J = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m17529i(JSONObject jSONObject) {
        if (this.f12445s == null || jSONObject == null) {
            return;
        }
        try {
            this.f12445s.mo14751a(jSONObject.optBoolean(CampaignEx.JSON_NATIVE_VIDEO_MUTE, false));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m17532j(JSONObject jSONObject) {
        if (this.f12445s == null || jSONObject == null) {
            return;
        }
        try {
            this.f12445s.mo14750a(jSONObject.optInt("stateType", -1));
        } catch (Exception unused) {
        }
    }

    /* renamed from: k */
    private boolean m17534k(JSONObject jSONObject) {
        InterfaceC2980l interfaceC2980l = this.f12445s;
        if (interfaceC2980l != null && jSONObject != null) {
            double mo14754c = interfaceC2980l.mo14754c();
            int mo14755d = this.f12445s.mo14755d();
            try {
                jSONObject.put("currentTime", mo14754c / 1000.0d);
                jSONObject.put("state", mo14755d);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ab A[Catch: Exception -> 0x00b7, TryCatch #0 {Exception -> 0x00b7, blocks: (B:6:0x000c, B:8:0x0011, B:9:0x0017, B:11:0x001b, B:12:0x0021, B:14:0x004e, B:22:0x0067, B:23:0x0080, B:25:0x009a, B:28:0x00a2, B:30:0x00ab, B:31:0x00af, B:35:0x0074), top: B:5:0x000c }] */
    @com.bytedance.JProtect
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONObject m17549v() {
        /*
            r10 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            com.bytedance.sdk.openadsdk.core.settings.e r1 = com.bytedance.sdk.openadsdk.core.C2985o.m16727d()
            if (r1 != 0) goto Lc
            return r0
        Lc:
            com.bytedance.sdk.openadsdk.core.model.q r1 = r10.f12443q     // Catch: java.lang.Exception -> Lb7
            r2 = 0
            if (r1 == 0) goto L16
            int r1 = r1.mo16300aZ()     // Catch: java.lang.Exception -> Lb7
            goto L17
        L16:
            r1 = 0
        L17:
            com.bytedance.sdk.openadsdk.core.model.q r3 = r10.f12443q     // Catch: java.lang.Exception -> Lb7
            if (r3 == 0) goto L20
            int r3 = r3.mo16293aS()     // Catch: java.lang.Exception -> Lb7
            goto L21
        L20:
            r3 = 0
        L21:
            com.bytedance.sdk.openadsdk.core.settings.e r4 = com.bytedance.sdk.openadsdk.core.C2985o.m16727d()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r5 = java.lang.String.valueOf(r1)     // Catch: java.lang.Exception -> Lb7
            int r4 = r4.mo16895j(r5)     // Catch: java.lang.Exception -> Lb7
            com.bytedance.sdk.openadsdk.core.settings.e r5 = com.bytedance.sdk.openadsdk.core.C2985o.m16727d()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r6 = java.lang.String.valueOf(r1)     // Catch: java.lang.Exception -> Lb7
            int r5 = r5.mo16909q(r6)     // Catch: java.lang.Exception -> Lb7
            com.bytedance.sdk.openadsdk.core.settings.e r6 = com.bytedance.sdk.openadsdk.core.C2985o.m16727d()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r7 = java.lang.String.valueOf(r1)     // Catch: java.lang.Exception -> Lb7
            boolean r6 = r6.mo16888f(r7)     // Catch: java.lang.Exception -> Lb7
            com.bytedance.sdk.openadsdk.core.model.q r7 = r10.f12443q     // Catch: java.lang.Exception -> Lb7
            boolean r7 = com.bytedance.sdk.openadsdk.core.model.AbstractC2944q.m16212c(r7)     // Catch: java.lang.Exception -> Lb7
            r8 = 1
            if (r7 != 0) goto L5e
            com.bytedance.sdk.openadsdk.core.settings.e r7 = com.bytedance.sdk.openadsdk.core.C2985o.m16727d()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r9 = java.lang.String.valueOf(r1)     // Catch: java.lang.Exception -> Lb7
            int r7 = r7.mo16899l(r9)     // Catch: java.lang.Exception -> Lb7
            if (r7 != r8) goto L5e
            r7 = 1
            goto L5f
        L5e:
            r7 = 0
        L5f:
            r9 = 7
            if (r3 == r9) goto L74
            r9 = 8
            if (r3 != r9) goto L67
            goto L74
        L67:
            com.bytedance.sdk.openadsdk.core.settings.e r3 = com.bytedance.sdk.openadsdk.core.C2985o.m16727d()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Exception -> Lb7
            boolean r1 = r3.mo16881c(r1)     // Catch: java.lang.Exception -> Lb7
            goto L80
        L74:
            com.bytedance.sdk.openadsdk.core.settings.e r3 = com.bytedance.sdk.openadsdk.core.C2985o.m16727d()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Exception -> Lb7
            boolean r1 = r3.mo16908p(r1)     // Catch: java.lang.Exception -> Lb7
        L80:
            java.lang.String r3 = "voice_control"
            r0.put(r3, r1)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = "rv_skip_time"
            r0.put(r1, r4)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = "fv_skip_show"
            r0.put(r1, r6)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = "iv_skip_time"
            r0.put(r1, r5)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = "show_dislike"
            com.bytedance.sdk.openadsdk.core.model.q r3 = r10.f12443q     // Catch: java.lang.Exception -> Lb7
            if (r3 == 0) goto La1
            boolean r3 = r3.mo16314an()     // Catch: java.lang.Exception -> Lb7
            if (r3 == 0) goto La1
            goto La2
        La1:
            r8 = 0
        La2:
            r0.put(r1, r8)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = "video_adaptation"
            com.bytedance.sdk.openadsdk.core.model.q r3 = r10.f12443q     // Catch: java.lang.Exception -> Lb7
            if (r3 == 0) goto Laf
            int r2 = r3.mo16216A()     // Catch: java.lang.Exception -> Lb7
        Laf:
            r0.put(r1, r2)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = "skip_change_to_close"
            r0.put(r1, r7)     // Catch: java.lang.Exception -> Lb7
        Lb7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.C3046x.m17549v():org.json.JSONObject");
    }

    /* renamed from: c */
    public void m17589c(JSONObject jSONObject) {
        String str;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        double d9;
        double d10;
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        C2528l.m13477b("TTAD.AndroidObject", "TTAndroidObject handleClickEvent");
        try {
            String optString = jSONObject.optString(InterfaceC7227l.b.AD_ID);
            int optInt = jSONObject.optInt("areaType", 1);
            String optString2 = jSONObject.optString("clickAreaType");
            JSONObject optJSONObject = jSONObject.optJSONObject("clickInfo");
            double d11 = 0.0d;
            if (optJSONObject != null) {
                double optDouble = optJSONObject.optDouble("down_x", 0.0d);
                d4 = optJSONObject.optDouble("down_y", 0.0d);
                double optDouble2 = optJSONObject.optDouble("up_x", 0.0d);
                double optDouble3 = optJSONObject.optDouble("up_y", 0.0d);
                double optDouble4 = optJSONObject.optDouble("down_time", 0.0d);
                double optDouble5 = optJSONObject.optDouble("up_time", 0.0d);
                double optDouble6 = optJSONObject.optDouble("button_x", 0.0d);
                double optDouble7 = optJSONObject.optDouble("button_y", 0.0d);
                double optDouble8 = optJSONObject.optDouble("button_width", 0.0d);
                double optDouble9 = optJSONObject.optDouble("button_height", 0.0d);
                jSONObject2 = optJSONObject.optJSONObject("rectInfo");
                d10 = optDouble9;
                d11 = optDouble;
                d3 = optDouble2;
                d5 = optDouble4;
                d6 = optDouble5;
                d7 = optDouble6;
                d8 = optDouble7;
                d9 = optDouble8;
                str = optString;
                d2 = optDouble3;
            } else {
                str = optString;
                d2 = 0.0d;
                d3 = 0.0d;
                d4 = 0.0d;
                d5 = 0.0d;
                d6 = 0.0d;
                d7 = 0.0d;
                d8 = 0.0d;
                d9 = 0.0d;
                d10 = 0.0d;
                jSONObject2 = null;
            }
            C2940m m16123a = new C2940m.a().m16129d((float) d11).m16127c((float) d4).m16124b((float) d3).m16116a((float) d2).m16126b((long) d5).m16118a((long) d6).m16128c((int) d7).m16130d((int) d8).m16131e((int) d9).m16132f((int) d10).m16120a(optString2).m16119a((SparseArray<AbstractViewOnClickListenerC2858c.a>) null).m16122a(true).m16125b(optInt).m16121a(jSONObject2).m16117a(jSONObject.optInt("clickAreaCategory", -1)).m16123a();
            InterfaceC2159k interfaceC2159k = this.f12444r;
            if (interfaceC2159k != null) {
                interfaceC2159k.mo11451a(null, optInt, m16123a);
            }
            m17512a(str, optInt, m16123a);
        } catch (Exception unused) {
            InterfaceC2159k interfaceC2159k2 = this.f12444r;
            if (interfaceC2159k2 != null) {
                interfaceC2159k2.mo11451a(null, -1, null);
            }
        }
    }

    @JProtect
    /* renamed from: l */
    private void m17535l(JSONObject jSONObject) {
        int i2;
        double d2;
        double d3;
        boolean z;
        double d4;
        InterfaceC3087f interfaceC3087f;
        C3046x c3046x = this;
        if (c3046x.f12444r == null || jSONObject == null) {
            return;
        }
        C2162n c2162n = new C2162n();
        c2162n.m11518a(1);
        try {
            boolean optBoolean = jSONObject.optBoolean("isRenderSuc");
            JSONObject optJSONObject = jSONObject.optJSONObject("AdSize");
            if (optJSONObject != null) {
                d2 = optJSONObject.optDouble("width");
                d3 = optJSONObject.optDouble("height");
            } else {
                d2 = 0.0d;
                d3 = 0.0d;
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("videoInfo");
            if (optJSONObject2 != null) {
                try {
                    double optDouble = optJSONObject2.optDouble("x");
                    double optDouble2 = optJSONObject2.optDouble("y");
                    z = optBoolean;
                    double optDouble3 = optJSONObject2.optDouble("width");
                    double optDouble4 = optJSONObject2.optDouble("height");
                    if (c3046x.m17536m(optJSONObject2)) {
                        d4 = d3;
                        c2162n.m11517a((float) optJSONObject2.optDouble("borderRadiusTopLeft"));
                        c2162n.m11524b((float) optJSONObject2.optDouble("borderRadiusTopRight"));
                        c2162n.m11528c((float) optJSONObject2.optDouble("borderRadiusBottomLeft"));
                        c2162n.m11532d((float) optJSONObject2.optDouble("borderRadiusBottomRight"));
                    } else {
                        d4 = d3;
                    }
                    c2162n.m11527c(optDouble);
                    c2162n.m11531d(optDouble2);
                    c2162n.m11534e(optDouble3);
                    c2162n.m11536f(optDouble4);
                } catch (Exception unused) {
                    i2 = 101;
                    c3046x = this;
                    c2162n.m11525b(i2);
                    c2162n.m11520a(C2897g.m15677a(i2));
                    c3046x.f12444r.mo11452a(c2162n);
                }
            } else {
                z = optBoolean;
                d4 = d3;
            }
            try {
                String optString = jSONObject.optString("message", C2897g.m15677a(101));
                int optInt = jSONObject.optInt("code", 101);
                c2162n.m11521a(z);
                c2162n.m11516a(d2);
                c2162n.m11523b(d4);
                c2162n.m11520a(optString);
                c2162n.m11525b(optInt);
                c3046x = this;
                c3046x.f12444r.mo11452a(c2162n);
                if (optJSONObject2 == null || (interfaceC3087f = c3046x.f12423M) == null) {
                    return;
                }
                interfaceC3087f.mo15103a(c2162n);
            } catch (Exception unused2) {
                c3046x = this;
                i2 = 101;
                c2162n.m11525b(i2);
                c2162n.m11520a(C2897g.m15677a(i2));
                c3046x.f12444r.mo11452a(c2162n);
            }
        } catch (Exception unused3) {
        }
    }

    /* renamed from: m */
    private boolean m17536m(JSONObject jSONObject) {
        return jSONObject.has("borderRadiusTopLeft") && jSONObject.has("borderRadiusBottomLeft") && jSONObject.has("borderRadiusTopRight") && jSONObject.has("borderRadiusBottomRight");
    }

    /* renamed from: n */
    private void m17537n(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C2528l.m13477b("TTAD.AndroidObject", "TTAndroidObject handlerDynamicTrack");
        try {
            Uri parse = Uri.parse(jSONObject.optString("trackData"));
            if ("bytedance".equals(parse.getScheme().toLowerCase())) {
                C3177l.m18434a(parse, this);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: o */
    private void m17539o(JSONObject jSONObject) {
        if (jSONObject == null || this.f12447u == null) {
            return;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("temaiProductIds");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                this.f12447u.mo13827a(true, optJSONArray);
            } else {
                this.f12447u.mo13827a(false, null);
            }
        } catch (Exception unused) {
            this.f12447u.mo13827a(false, null);
        }
    }

    /* renamed from: p */
    private boolean m17541p(JSONObject jSONObject) {
        try {
            jSONObject.put("creatives", m17514b(this.f12414D));
        } catch (Exception unused) {
        }
        return true;
    }

    /* renamed from: a */
    private void m17506a(final b bVar, final JSONObject jSONObject) {
        if (bVar == null) {
            return;
        }
        try {
            m17577a(bVar.f12471d, new InterfaceC3084c() { // from class: com.bytedance.sdk.openadsdk.core.x.7
            });
        } catch (Exception unused) {
        }
    }

    @JProtect
    /* renamed from: h */
    public void m17602h() {
        m17577a((JSONObject) null, new InterfaceC3084c() { // from class: com.bytedance.sdk.openadsdk.core.x.8
        });
    }

    @JProtect
    /* renamed from: a */
    private boolean m17512a(String str, int i2, C2940m c2940m) {
        HashMap<String, C2923i> hashMap;
        C2923i c2923i;
        if (TextUtils.isEmpty(str) || (hashMap = this.f12415E) == null || (c2923i = hashMap.get(str)) == null) {
            return false;
        }
        c2923i.m15947a(i2, c2940m);
        return true;
    }

    /* renamed from: b */
    public static JSONArray m17514b(List<AbstractC2944q> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null) {
            return jSONArray;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            jSONArray.put(list.get(i2).mo16315ao());
        }
        return jSONArray;
    }

    /* renamed from: w */
    private boolean m17550w() {
        AbstractC2944q abstractC2944q = this.f12443q;
        if (abstractC2944q == null || abstractC2944q.mo16310aj() == null || C2947t.m16460b(this.f12443q) || this.f12416F || this.f12443q.mo16310aj().optInt("parent_type") != 2) {
            return false;
        }
        int mo16293aS = this.f12443q.mo16293aS();
        if (mo16293aS != 8 && mo16293aS != 7) {
            return false;
        }
        this.f12416F = true;
        return true;
    }

    /* renamed from: d */
    public void m17592d(boolean z) {
        this.f12430c = z;
    }

    /* renamed from: i */
    public boolean m17603i() {
        return this.f12421K;
    }

    /* renamed from: b */
    private void m17516b(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            m17543q(jSONObject2);
        } catch (Exception unused) {
        }
    }

    /* renamed from: q */
    private void m17543q(JSONObject jSONObject) {
        WebView m17538o;
        if (jSONObject == null || (m17538o = m17538o()) == null) {
            return;
        }
        String str = "javascript:ToutiaoJSBridge._handleMessageFromToutiao(" + jSONObject + ")";
        C2527k.m13465a(m17538o, str);
        if (C2528l.m13474a()) {
            C2528l.m13470a("TTAD.AndroidObject", "js_msg " + str);
        }
    }

    /* renamed from: c */
    private void m17521c(String str, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", NotificationCompat.CATEGORY_EVENT);
            jSONObject2.put("__event_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            m17543q(jSONObject2);
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    private void m17527h(String str) {
        try {
            String str2 = new String(Base64.decode(str, 2));
            C2528l.m13477b("TTAD.AndroidObject", str2);
            JSONArray jSONArray = new JSONArray(str2);
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                b bVar = new b();
                try {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    if (optJSONObject != null) {
                        bVar.f12468a = optJSONObject.optString("__msg_type", null);
                        bVar.f12469b = optJSONObject.optString("__callback_id", null);
                        bVar.f12470c = optJSONObject.optString("func");
                        bVar.f12471d = optJSONObject.optJSONObject("params");
                        bVar.f12472e = optJSONObject.optInt("JSSDK");
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(bVar.f12468a) && !TextUtils.isEmpty(bVar.f12470c)) {
                    Message obtainMessage = this.f12432e.obtainMessage(11);
                    obtainMessage.obj = bVar;
                    this.f12432e.sendMessage(obtainMessage);
                }
            }
        } catch (Exception unused2) {
            if (C2528l.m13474a()) {
                C2528l.m13486d("TTAD.AndroidObject", "failed to parse jsbridge msg queue " + str);
                return;
            }
            C2528l.m13486d("TTAD.AndroidObject", "failed to parse jsbridge msg queue");
        }
    }

    /* renamed from: a */
    public boolean m17578a(Uri uri) {
        if (uri == null) {
            return false;
        }
        if ("bytedance".equals(uri.getScheme())) {
            return f12410h.containsKey(uri.getHost());
        }
        return false;
    }

    /* renamed from: b */
    public void m17583b(final Uri uri) {
        try {
            String host = uri.getHost();
            if (!"log_event".equals(host) && !"custom_event".equals(host) && !"log_event_v3".equals(host)) {
                if (!"private".equals(host) && !"dispatch_message".equals(host)) {
                    C2528l.m13486d("TTAD.AndroidObject", "handlrUir: not match schema host");
                }
                m17533k(uri.toString());
            }
            C2703c.m14204a(new AbstractRunnableC2513h("log_event_handleUri") { // from class: com.bytedance.sdk.openadsdk.core.x.9
                @Override // java.lang.Runnable
                public void run() {
                    long j2;
                    String str;
                    String queryParameter = uri.getQueryParameter("category");
                    String queryParameter2 = uri.getQueryParameter("tag");
                    C3046x.this.f12420J = queryParameter2;
                    String queryParameter3 = uri.getQueryParameter("label");
                    if (C3046x.this.m17530i(queryParameter3)) {
                        long j3 = 0;
                        try {
                            j2 = Long.parseLong(uri.getQueryParameter("value"));
                        } catch (Exception unused) {
                            j2 = 0;
                        }
                        try {
                            j3 = Long.parseLong(uri.getQueryParameter("ext_value"));
                        } catch (Exception unused2) {
                        }
                        long j4 = j3;
                        String queryParameter4 = uri.getQueryParameter("extra");
                        JSONObject jSONObject = null;
                        if (!TextUtils.isEmpty(queryParameter4)) {
                            try {
                                JSONObject jSONObject2 = new JSONObject(queryParameter4);
                                try {
                                    jSONObject2.putOpt("ua_policy", Integer.valueOf(C3046x.this.f12441o));
                                } catch (Exception unused3) {
                                }
                                jSONObject = jSONObject2;
                            } catch (Exception unused4) {
                            }
                        }
                        if (CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(queryParameter3)) {
                            jSONObject = C3046x.this.m17544r(jSONObject);
                        }
                        if (!"landing_perf_error".equals(queryParameter3) && !"landing_perf_stats".equals(queryParameter3)) {
                            str = C3046x.this.m17531j(queryParameter2);
                        } else {
                            try {
                                JSONObject jSONObject3 = new JSONObject();
                                for (String str2 : uri.getQueryParameterNames()) {
                                    try {
                                        if ("extra".equals(str2)) {
                                            jSONObject3.put("ad_extra_data", new JSONObject(uri.getQueryParameter(str2)).optString("ad_extra_data"));
                                        } else {
                                            jSONObject3.put(str2, uri.getQueryParameter(str2));
                                        }
                                    } catch (Exception unused5) {
                                    }
                                }
                                str = C3046x.this.f12433f;
                                jSONObject = jSONObject3;
                            } catch (Exception unused6) {
                                return;
                            }
                        }
                        C2703c.m14222a(C3046x.this.f12443q, queryParameter, str, queryParameter3, j2, j4, jSONObject);
                    }
                }
            });
        } catch (Exception e2) {
            C2528l.m13478b("TTAD.AndroidObject", "handleUri exception: ", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public boolean m17530i(String str) {
        if (!TextUtils.isEmpty(str) && "click_other".equals(str)) {
            return m17604j();
        }
        return true;
    }

    /* renamed from: j */
    boolean m17604j() {
        AbstractC2944q abstractC2944q = this.f12443q;
        return abstractC2944q != null && abstractC2944q.mo16234J() == 1;
    }

    /* renamed from: c */
    public void m17588c(int i2) {
        InterfaceC2980l interfaceC2980l = this.f12445s;
        if (interfaceC2980l != null) {
            interfaceC2980l.mo14753b(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public JSONObject m17544r(JSONObject jSONObject) {
        if (this.f12428a != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String optString = jSONObject.optString("ad_extra_data", null);
                if (optString != null) {
                    jSONObject2 = new JSONObject(optString);
                }
                for (Map.Entry<String, Object> entry : this.f12428a.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception e2) {
                C2528l.m13485d(e2.toString());
            }
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public String m17531j(String str) {
        if (this.f12411A != null) {
            return C3164ac.m18274a(this.f12439m);
        }
        return this.f12444r == null ? C3164ac.m18290b(this.f12439m) : str;
    }

    /* renamed from: k */
    private void m17533k(String str) {
        if (str != null && str.startsWith("bytedance://")) {
            try {
                if (str.equals("bytedance://dispatch_message/")) {
                    WebView m17538o = m17538o();
                    if (m17538o != null) {
                        C2527k.m13465a(m17538o, "javascript:ToutiaoJSBridge._fetchQueue()");
                    }
                } else if (str.startsWith("bytedance://private/setresult/")) {
                    int indexOf = str.indexOf(38, 30);
                    if (indexOf <= 0) {
                        return;
                    }
                    String substring = str.substring(30, indexOf);
                    String substring2 = str.substring(indexOf + 1);
                    if (substring.equals("SCENE_FETCHQUEUE") && substring2.length() > 0) {
                        m17527h(substring2);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: k */
    public void m17605k() {
        InterfaceC3071c interfaceC3071c = this.f12435i;
        if (interfaceC3071c != null) {
            interfaceC3071c.mo17729a();
        }
        if (m17550w()) {
            m17602h();
        }
    }

    /* renamed from: l */
    public void m17606l() {
        InterfaceC3071c interfaceC3071c = this.f12435i;
        if (interfaceC3071c != null) {
            interfaceC3071c.mo17733b();
        }
    }

    /* renamed from: m */
    public void m17607m() {
        InterfaceC3071c interfaceC3071c = this.f12435i;
        if (interfaceC3071c != null) {
            interfaceC3071c.mo17735c();
        }
        this.f12426P = null;
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC2540x.a
    /* renamed from: a */
    public void mo10470a(Message message) {
        if (message != null && message.what == 11 && (message.obj instanceof b)) {
            try {
                m17574a((b) message.obj, 1);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: x */
    private void m17551x() {
        if (this.f12435i == null) {
            this.f12435i = C3069a.m17724a(this, this.f12443q);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p260g.InterfaceC3070b
    /* renamed from: a */
    public void mo17576a(String str, JSONObject jSONObject) {
        m17521c(str, jSONObject);
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.InterfaceC2174b
    @JavascriptInterface
    public void chooseAdResult(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("video_choose");
            long optLong = jSONObject.optLong("video_choose_duration");
            InterfaceC3087f interfaceC3087f = this.f12423M;
            if (interfaceC3087f != null) {
                interfaceC3087f.mo15102a(optInt, optLong);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: n */
    public void m17608n() {
        a aVar = this.f12427Q;
        if (aVar != null) {
            aVar.mo15024a();
        }
    }

    /* renamed from: e */
    public void m17595e(boolean z) {
        this.f12424N = z;
    }

    /* renamed from: f */
    public void m17599f(boolean z) {
        this.f12425O = z;
    }

    /* renamed from: d */
    public void m17591d(JSONObject jSONObject) {
        AbstractC2944q m15447a = C2855b.m15447a(jSONObject);
        if (m15447a != null) {
            C2856a c2856a = new C2856a(C2985o.m16723a(), m15447a, this.f12420J, this.f12439m);
            c2856a.m15485a(C3195d.m18516a(C2985o.m16723a(), m15447a, this.f12420J));
            c2856a.onClick(null);
        }
    }

    /* renamed from: a */
    public void m17575a(a aVar) {
        this.f12427Q = aVar;
    }
}
