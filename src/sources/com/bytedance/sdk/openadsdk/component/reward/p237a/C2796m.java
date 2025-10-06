package com.bytedance.sdk.openadsdk.component.reward.p237a;

import android.R;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1926b;
import com.bykv.p106vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p106vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.adexpress.p165c.C2171f;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.common.C2758f;
import com.bytedance.sdk.openadsdk.core.C2854aa;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C3046x;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2936i;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.p240b.C2857b;
import com.bytedance.sdk.openadsdk.core.video.p253b.C3011a;
import com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b;
import com.bytedance.sdk.openadsdk.core.widget.InterfaceC3042b;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3039c;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2732j;
import com.bytedance.sdk.openadsdk.p221b.C2737o;
import com.bytedance.sdk.openadsdk.p221b.InterfaceC2731i;
import com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2708e;
import com.bytedance.sdk.openadsdk.p257d.C3050b;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3082a;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3083b;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3086e;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3088g;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3090i;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3169d;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.bytedance.sdk.openadsdk.utils.C3177l;
import com.bytedance.sdk.openadsdk.utils.C3180o;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RewardFullWebViewManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.m */
/* loaded from: classes2.dex */
public class C2796m implements InterfaceC3088g {

    /* renamed from: A */
    private long f10246A;

    /* renamed from: F */
    private C2758f f10251F;

    /* renamed from: G */
    private boolean f10252G;

    /* renamed from: H */
    private final C2784a f10253H;

    /* renamed from: J */
    private C3041e f10255J;

    /* renamed from: K */
    private boolean f10256K;

    /* renamed from: L */
    private boolean f10257L;

    /* renamed from: M */
    private boolean f10258M;

    /* renamed from: N */
    private boolean f10259N;

    /* renamed from: P */
    private long f10261P;

    /* renamed from: R */
    private int f10263R;

    /* renamed from: S */
    private int f10264S;

    /* renamed from: T */
    private String f10265T;

    /* renamed from: U */
    private ILoader f10266U;

    /* renamed from: Y */
    private String f10270Y;

    /* renamed from: a */
    C3046x f10272a;

    /* renamed from: b */
    C3046x f10273b;

    /* renamed from: d */
    protected String f10275d;

    /* renamed from: e */
    C2732j f10276e;

    /* renamed from: h */
    protected InterfaceC2708e f10279h;

    /* renamed from: j */
    private final AbstractC2944q f10281j;

    /* renamed from: k */
    private final String f10282k;

    /* renamed from: l */
    private int f10283l;

    /* renamed from: m */
    private final boolean f10284m;

    /* renamed from: n */
    private int f10285n;

    /* renamed from: o */
    private int f10286o;

    /* renamed from: p */
    private SSWebView f10287p;

    /* renamed from: q */
    private SSWebView f10288q;

    /* renamed from: t */
    private boolean f10291t;

    /* renamed from: u */
    private boolean f10292u;

    /* renamed from: v */
    private boolean f10293v;

    /* renamed from: w */
    private View f10294w;

    /* renamed from: x */
    private View f10295x;

    /* renamed from: y */
    private float f10296y;

    /* renamed from: z */
    private float f10297z;

    /* renamed from: c */
    protected boolean f10274c = true;

    /* renamed from: r */
    private boolean f10289r = false;

    /* renamed from: s */
    private final AtomicBoolean f10290s = new AtomicBoolean(true);

    /* renamed from: f */
    int f10277f = 0;

    /* renamed from: g */
    String f10278g = "";

    /* renamed from: i */
    boolean f10280i = false;

    /* renamed from: B */
    private SparseArray<AbstractViewOnClickListenerC2858c.a> f10247B = new SparseArray<>();

    /* renamed from: C */
    private boolean f10248C = true;

    /* renamed from: D */
    private float f10249D = -1.0f;

    /* renamed from: E */
    private float f10250E = -1.0f;

    /* renamed from: I */
    private boolean f10254I = false;

    /* renamed from: O */
    private long f10260O = -1;

    /* renamed from: Q */
    private volatile int f10262Q = 0;

    /* renamed from: V */
    private volatile int f10267V = 0;

    /* renamed from: W */
    private volatile int f10268W = 0;

    /* renamed from: X */
    private long f10269X = 0;

    /* renamed from: Z */
    private int f10271Z = -1;

    /* compiled from: RewardFullWebViewManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.m$d */
    public interface d {
        /* renamed from: a */
        void mo15027a(WebView webView, int i2);

        /* renamed from: a */
        void mo15028a(WebView webView, String str);

        /* renamed from: a */
        void mo15029a(WebView webView, String str, Bitmap bitmap);
    }

    /* renamed from: x */
    public void m15020x() {
    }

    /* renamed from: l */
    static /* synthetic */ int m14956l(C2796m c2796m) {
        int i2 = c2796m.f10267V;
        c2796m.f10267V = i2 + 1;
        return i2;
    }

    /* renamed from: n */
    static /* synthetic */ int m14958n(C2796m c2796m) {
        int i2 = c2796m.f10268W;
        c2796m.f10268W = i2 + 1;
        return i2;
    }

    /* renamed from: o */
    static /* synthetic */ int m14959o(C2796m c2796m) {
        int i2 = c2796m.f10262Q;
        c2796m.f10262Q = i2 + 1;
        return i2;
    }

    public C2796m(C2784a c2784a) {
        this.f10253H = c2784a;
        this.f10281j = c2784a.f10094a;
        this.f10282k = c2784a.f10100g;
        this.f10284m = c2784a.f10099f;
    }

    /* renamed from: a */
    public void m14980a() {
        if (this.f10293v) {
            return;
        }
        this.f10293v = true;
        this.f10283l = this.f10253H.f10103j;
        this.f10285n = this.f10253H.f10105l;
        this.f10286o = this.f10253H.f10106m;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        m14993b();
        this.f10269X = SystemClock.elapsedRealtime() - elapsedRealtime;
    }

    /* renamed from: b */
    void m14993b() {
        C2758f c2758f;
        this.f10294w = this.f10253H.f10090V.findViewById(R.id.content);
        boolean z = this.f10253H.f10112s;
        this.f10252G = z;
        if (z && (c2758f = this.f10251F) != null) {
            this.f10287p = c2758f.m14532d();
        } else {
            SSWebView sSWebView = (SSWebView) this.f10253H.f10090V.findViewById(C3174i.f13202n);
            this.f10287p = sSWebView;
            if (sSWebView != null && !AbstractC2944q.m16206a(this.f10281j)) {
                this.f10287p.m13593c_();
            } else {
                C3165ad.m18358a((View) this.f10287p, 8);
            }
        }
        SSWebView sSWebView2 = (SSWebView) this.f10253H.f10090V.findViewById(C3174i.f13203o);
        this.f10288q = sSWebView2;
        if (sSWebView2 != null && C2947t.m16460b(this.f10281j)) {
            this.f10288q.m13593c_();
            this.f10288q.setDisplayZoomControls(false);
        } else {
            C3165ad.m18358a((View) this.f10288q, 8);
        }
        SSWebView sSWebView3 = this.f10287p;
        if (sSWebView3 != null) {
            sSWebView3.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (C2796m.this.f10287p == null || C2796m.this.f10287p.getViewTreeObserver() == null) {
                        return;
                    }
                    C2796m.this.f10287p.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int measuredWidth = C2796m.this.f10287p.getMeasuredWidth();
                    int measuredHeight = C2796m.this.f10287p.getMeasuredHeight();
                    if (C2796m.this.f10287p.getVisibility() == 0) {
                        C2796m.this.m14982a(measuredWidth, measuredHeight);
                    }
                }
            });
        }
        SSWebView sSWebView4 = this.f10288q;
        if (sSWebView4 != null) {
            sSWebView4.setLandingPage(true);
            this.f10288q.setTag(C2947t.m16460b(this.f10281j) ? this.f10282k : "landingpage_endcard");
            this.f10288q.setWebViewClient(new SSWebView.C2543a());
            this.f10288q.setMaterialMeta(this.f10281j.mo16284aJ());
        }
    }

    /* renamed from: a */
    public void m14989a(String str, final InterfaceC3015b interfaceC3015b) {
        m14933a(str, new d() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.8
            @Override // com.bytedance.sdk.openadsdk.component.reward.p237a.C2796m.d
            /* renamed from: a */
            public void mo15028a(WebView webView, String str2) {
                if (C2796m.this.f10253H.f10090V.isFinishing()) {
                    return;
                }
                C2796m.this.f10253H.f10077I.m14794f(C2796m.this.m15012p());
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.p237a.C2796m.d
            /* renamed from: a */
            public void mo15029a(WebView webView, String str2, Bitmap bitmap) {
                if (C2796m.this.f10254I || !C2947t.m16469k(C2796m.this.f10253H.f10094a)) {
                    return;
                }
                C2796m.this.f10254I = true;
                C2796m.this.f10253H.f10077I.m14769a(C2796m.this.f10253H.f10108o, C2796m.this.f10253H.f10094a, C2796m.this.f10253H.f10090V.mo13768o());
                if (!C2947t.m16461c(C2796m.this.f10281j)) {
                    C2796m.this.f10253H.f10092X.sendEmptyMessageDelayed(600, C2796m.this.f10253H.f10077I.m14798j() * 1000);
                }
                C2796m.this.f10253H.f10077I.m14795g();
                C2796m.this.f10253H.f10090V.mo13755b();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.p237a.C2796m.d
            /* renamed from: a */
            public void mo15027a(WebView webView, int i2) {
                try {
                    if (!C2947t.m16469k(C2796m.this.f10253H.f10094a) || !C2796m.this.f10253H.f10094a.mo16291aQ() || C2796m.this.f10253H.f10090V.isFinishing()) {
                        if (!C2796m.this.f10253H.f10112s || C2796m.this.f10253H.f10084P == null) {
                            return;
                        }
                        C2796m.this.f10253H.f10084P.m14529a(webView, i2);
                        return;
                    }
                    C2796m.this.f10253H.f10077I.m14783c(i2);
                } catch (Exception unused) {
                }
            }
        });
        if (C2947t.m16469k(this.f10253H.f10094a)) {
            m14984a(this.f10288q);
            this.f10253H.f10077I.m14772a(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.9
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str2, String str3, String str4, String str5, long j2) {
                    C2796m.this.f10253H.f10076H.m14733b();
                    InterfaceC3015b interfaceC3015b2 = interfaceC3015b;
                    if (interfaceC3015b2 != null) {
                        interfaceC3015b2.mo13791r();
                    }
                }
            });
        }
        this.f10253H.f10077I.m14777a(this.f10253H.f10110q);
        m14983a(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.10
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str2, String str3, String str4, String str5, long j2) {
                C2796m.this.f10253H.f10076H.m14733b();
                InterfaceC3015b interfaceC3015b2 = interfaceC3015b;
                if (interfaceC3015b2 != null) {
                    interfaceC3015b2.mo13791r();
                }
            }
        });
    }

    /* renamed from: a */
    public void m14988a(Boolean bool, InterfaceC3086e interfaceC3086e, String str) {
        if (this.f10287p == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (C2947t.m16460b(this.f10281j)) {
            hashMap.put("click_scence", 3);
        } else {
            hashMap.put("click_scence", 2);
        }
        this.f10279h = m14925K();
        this.f10272a = new C3046x(this.f10253H.f10090V);
        String mo16335bb = this.f10281j.mo16335bb();
        this.f10272a.m17580b(this.f10287p).m17559a(this.f10281j).m17590d(this.f10281j.mo16250Y()).m17594e(this.f10281j.mo16303ac()).m17579b(bool.booleanValue() ? 7 : 5).m17564a(new b(this.f10287p)).m17597f(mo16335bb).m17556a(this.f10287p).m17586c(m15011o() ? "landingpage_endcard" : str).m17571a(hashMap).m17557a(this.f10279h).m17562a(new InterfaceC3042b() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.11
            @Override // com.bytedance.sdk.openadsdk.core.widget.InterfaceC3042b
            /* renamed from: a */
            public void mo15023a() {
                if (C2796m.this.f10255J != null) {
                    C2796m.this.f10255J.m17458a();
                }
            }
        });
        HashMap hashMap2 = new HashMap();
        if (C2947t.m16461c(this.f10281j)) {
            hashMap2.put("click_scence", 2);
        }
        C3046x c3046x = new C3046x(this.f10253H.f10090V);
        this.f10273b = c3046x;
        C3046x m17597f = c3046x.m17580b(this.f10288q).m17559a(this.f10281j).m17590d(this.f10281j.mo16250Y()).m17594e(this.f10281j.mo16303ac()).m17579b(bool.booleanValue() ? 7 : 5).m17564a(new b(this.f10288q)).m17556a(this.f10288q).m17597f(mo16335bb);
        if (m15011o()) {
            str = "landingpage_endcard";
        }
        m17597f.m17586c(str).m17571a(hashMap2).m17557a(this.f10279h).m17562a(new InterfaceC3042b() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.13
            @Override // com.bytedance.sdk.openadsdk.core.widget.InterfaceC3042b
            /* renamed from: a */
            public void mo15023a() {
                if (C2796m.this.f10255J != null) {
                    C2796m.this.f10255J.m17458a();
                }
            }
        }).m17575a(new C3046x.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.12
            @Override // com.bytedance.sdk.openadsdk.core.C3046x.a
            /* renamed from: a */
            public void mo15024a() {
                C2796m.this.f10256K = true;
                C2796m.this.f10253H.f10092X.removeMessages(600);
                C2796m.this.f10253H.f10086R.m14850d(false);
                C2796m.this.f10253H.f10072D.set(true);
                C2796m.this.f10253H.f10093Y.m15082p();
                C2528l.m13477b("TTAD.RFWVM", "onOverlayRendFinish: hasClicked=" + C2796m.this.f10281j.mo16343bj());
                if (C2796m.this.f10281j.mo16343bj() || !C3164ac.m18317h(C2947t.m16459a(C2796m.this.f10281j))) {
                    return;
                }
                View m15381j = C2796m.this.f10253H.f10088T.m15381j();
                View.OnClickListener onClickListener = (View.OnClickListener) m15381j.getTag(m15381j.getId());
                if (onClickListener != null) {
                    a aVar = new a(C2796m.this.f10253H, m15381j, onClickListener);
                    m15381j.setOnClickListener(aVar);
                    m15381j.setOnTouchListener(aVar);
                }
            }
        });
        this.f10272a.m17569a(new c(this.f10287p));
        this.f10273b.m17569a(new c(this.f10288q));
        this.f10272a.m17554a(this.f10253H.f10088T.m15381j()).m17573a(this.f10253H.f10110q).m17567a(interfaceC3086e).m17566a(this.f10253H.f10077I.m14803o()).m17565a(new InterfaceC3083b() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.14
            @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3083b
            /* renamed from: a */
            public void mo15026a(boolean z, int i2, String str2) {
                if (z) {
                    C2796m.this.f10253H.f10077I.m14782c();
                }
                if (!AbstractC2944q.m16210b(C2796m.this.f10253H.f10094a) || C2947t.m16460b(C2796m.this.f10253H.f10094a)) {
                    return;
                }
                C2528l.m13477b("TTAD.RFWVM", "TimeTrackLog report from js " + z);
                C2796m.this.m14991a(z, i2, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3083b
            /* renamed from: a */
            public void mo15025a() {
                C2796m.this.f10259N = true;
                C2796m.this.f10253H.f10088T.m15381j().performClick();
            }
        });
        this.f10272a.m17599f(this.f10257L);
        this.f10273b.m17554a(this.f10253H.f10088T.m15381j()).m17565a(new InterfaceC3083b() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.15
            @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3083b
            /* renamed from: a */
            public void mo15026a(boolean z, int i2, String str2) {
            }

            @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3083b
            /* renamed from: a */
            public void mo15025a() {
                C2796m.this.f10259N = true;
                C2796m.this.f10253H.f10088T.m15381j().performClick();
            }
        });
    }

    /* renamed from: c */
    public boolean m14998c() {
        return this.f10259N;
    }

    /* renamed from: d */
    public boolean m15000d() {
        return this.f10258M;
    }

    /* renamed from: a */
    public void m14982a(int i2, int i3) {
        if (this.f10272a == null || this.f10253H.f10090V.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", i2);
            jSONObject.put("height", i3);
            this.f10272a.mo17576a("resize", jSONObject);
        } catch (Exception e2) {
            Log.e("TTAD.RFWVM", "", e2);
        }
    }

    /* renamed from: a */
    public void m14990a(boolean z) {
        this.f10274c = z;
    }

    /* renamed from: e */
    public void m15001e() {
        AbstractC2944q abstractC2944q = this.f10281j;
        if (abstractC2944q != null && !abstractC2944q.mo16354bu() && this.f10266U == null && m15011o()) {
            this.f10265T = this.f10281j.mo16306af();
            this.f10266U = C3050b.m17628a().m17637b();
            int m17633a = C3050b.m17628a().m17633a(this.f10266U, this.f10265T);
            this.f10263R = m17633a;
            this.f10264S = m17633a > 0 ? 2 : 0;
            if (!TextUtils.isEmpty(this.f10265T)) {
                C2703c.a.m14252a(this.f10269X, this.f10281j, "landingpage_endcard", this.f10266U, this.f10265T);
            }
        }
        if ((!TextUtils.isEmpty(this.f10275d) && this.f10275d.contains("play.google.com/store")) || C2942o.m16154d(this.f10281j)) {
            this.f10280i = true;
            return;
        }
        if (this.f10287p == null || !this.f10274c || TextUtils.isEmpty(this.f10275d) || AbstractC2944q.m16206a(this.f10281j)) {
            return;
        }
        String str = this.f10275d + "&is_pre_render=1";
        C2528l.m13477b("TTAD.RFWVM", "preLoadEndCard: " + str);
        C2732j c2732j = this.f10276e;
        if (c2732j != null) {
            c2732j.m14413d();
        }
        C3180o.m18445a(this.f10287p, str);
    }

    /* renamed from: f */
    public void m15002f() {
        C1926b mo16236K = this.f10281j.mo16236K();
        if (mo16236K == null) {
            return;
        }
        String m10566l = mo16236K.m10566l();
        this.f10270Y = m10566l;
        if (TextUtils.isEmpty(m10566l)) {
            return;
        }
        this.f10270Y = m14932a(this.f10270Y, this.f10281j, this.f10283l, this.f10286o, this.f10285n);
        this.f10288q.setWebViewClient(new C3041e(C2985o.m16723a(), this.f10273b, this.f10281j.mo16250Y(), this.f10276e, this.f10281j.mo16229G() || C2947t.m16460b(this.f10281j)) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.2
            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i2, String str, String str2) {
                if (C2796m.this.m14936a(str2)) {
                    return;
                }
                C2796m.this.f10292u = false;
                C2796m.this.f10277f = i2;
                C2796m.this.f10278g = str;
                if (C2796m.this.f10279h != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (Build.VERSION.SDK_INT >= 23) {
                            jSONObject.put("code", i2);
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str);
                        }
                        C2796m.this.f10279h.mo14274a(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedError(webView, i2, str, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest == null || webResourceRequest.getUrl() == null || !C2796m.this.m14936a(webResourceRequest.getUrl().toString())) {
                    C2796m.this.f10292u = false;
                    if (C2796m.this.f10279h != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (Build.VERSION.SDK_INT >= 23 && webResourceError != null) {
                                jSONObject.put("code", webResourceError.getErrorCode());
                                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceError.getDescription());
                            }
                            C2796m.this.f10279h.mo14274a(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    if (webResourceError != null) {
                        C2796m.this.f10277f = webResourceError.getErrorCode();
                        C2796m.this.f10278g = String.valueOf(webResourceError.getDescription());
                    }
                    if (webResourceRequest == null) {
                        return;
                    }
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (webResourceRequest != null && !TextUtils.isEmpty(C2796m.this.f10270Y) && C2796m.this.f10270Y.equals(String.valueOf(webResourceRequest.getUrl()))) {
                    C2796m.this.f10292u = false;
                    if (webResourceResponse != null) {
                        C2796m.this.f10277f = webResourceResponse.getStatusCode();
                        C2796m.this.f10278g = "onReceivedHttpError";
                    }
                }
                if (C2796m.this.f10279h != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (webResourceResponse != null) {
                            jSONObject.put("code", webResourceResponse.getStatusCode());
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceResponse.getReasonPhrase());
                        }
                        C2796m.this.f10279h.mo14274a(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                if (webResourceRequest != null) {
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (C2796m.this.f10279h != null) {
                    C2796m.this.f10279h.mo14279f();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                if (C2796m.this.f10279h != null) {
                    C2796m.this.f10279h.mo14278e();
                }
            }
        });
        this.f10288q.setWebChromeClient(new C3040d(this.f10273b, this.f10276e) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i2) {
                super.onProgressChanged(webView, i2);
                if (!C2796m.this.f10253H.f10112s || C2796m.this.f10253H.f10084P == null) {
                    return;
                }
                C2796m.this.f10253H.f10084P.m14529a(webView, i2);
            }
        });
        C3180o.m18445a(this.f10288q, this.f10270Y);
        this.f10292u = true;
    }

    /* renamed from: g */
    public void m15003g() {
        this.f10290s.set(this.f10292u);
        if (this.f10288q.getVisibility() == 0 && this.f10292u) {
            m14924J();
            return;
        }
        this.f10253H.f10086R.m14848c(false);
        this.f10253H.f10077I.m14789e();
        m14987a(this.f10272a, true, false);
        m14995b(this.f10272a, false);
        m14986a(this.f10272a, false);
        this.f10287p.mo13602l();
        if (this.f10292u) {
            this.f10288q.setVisibility(0);
            m14987a(this.f10273b, this.f10253H.f10097d, true);
            m14995b(this.f10273b, true);
            m14986a(this.f10273b, true);
            this.f10253H.f10092X.removeMessages(600);
            if (this.f10253H.f10087S.m14742a(this.f10253H.f10093Y)) {
                return;
            }
            this.f10253H.f10093Y.m15090x();
            return;
        }
        this.f10253H.f10087S.m14745d();
    }

    /* renamed from: J */
    private void m14924J() {
        this.f10273b.mo17576a("showPlayableEndCardOverlay", (JSONObject) null);
        this.f10253H.f10092X.sendEmptyMessageDelayed(600, 1000L);
    }

    /* renamed from: h */
    public SSWebView m15004h() {
        return this.f10287p;
    }

    /* renamed from: i */
    public SSWebView m15005i() {
        return this.f10288q;
    }

    /* renamed from: j */
    public C3046x m15006j() {
        return this.f10272a;
    }

    /* renamed from: k */
    public C3046x m15007k() {
        return this.f10273b;
    }

    /* renamed from: l */
    public C2732j m15008l() {
        return this.f10276e;
    }

    /* renamed from: m */
    public void m15009m() {
        String m16464f = C2947t.m16464f(this.f10281j);
        this.f10275d = m16464f;
        String m14932a = m14932a(m16464f, this.f10281j, this.f10283l, this.f10286o, this.f10285n);
        this.f10275d = m14932a;
        if (TextUtils.isEmpty(m14932a)) {
            return;
        }
        this.f10257L = this.f10275d.contains("use_second_endcard=1");
    }

    /* renamed from: a */
    private static String m14932a(String str, AbstractC2944q abstractC2944q, int i2, int i3, int i4) {
        String str2;
        String str3;
        float mo16312al = abstractC2944q.mo16312al();
        if (!TextUtils.isEmpty(str)) {
            if (i2 == 1) {
                if (str.contains("?")) {
                    str3 = str + C7198a.i.f17665c;
                } else {
                    str3 = str + "?";
                }
                str = str3 + "orientation=portrait";
            }
            if (str.contains("?")) {
                str2 = str + C7198a.i.f17665c;
            } else {
                str2 = str + "?";
            }
            str = str2 + "height=" + i3 + "&width=" + i4 + "&aspect_ratio=" + mo16312al;
        }
        return !C2947t.m16460b(abstractC2944q) ? C3169d.m18412a(str) : str;
    }

    /* renamed from: n */
    public void m15010n() {
        SSWebView sSWebView = this.f10287p;
        if (sSWebView != null) {
            C2854aa.m15438a(sSWebView.getWebView());
        }
        SSWebView sSWebView2 = this.f10288q;
        if (sSWebView2 != null) {
            C2854aa.m15438a(sSWebView2.getWebView());
        }
        long j2 = this.f10261P;
        if (j2 > 0) {
            if (this.f10260O > 0) {
                this.f10261P = j2 + (SystemClock.elapsedRealtime() - this.f10260O);
            }
            C2703c.m14225a(this.f10253H.f10094a, this.f10282k, "second_endcard_duration", (JSONObject) null, this.f10261P);
        }
        this.f10287p = null;
        boolean z = true;
        if (this.f10279h != null && !C2942o.m16152c(this.f10281j)) {
            this.f10279h.mo14268a(true);
            this.f10279h.mo14270l();
        }
        C3046x c3046x = this.f10272a;
        if (c3046x != null) {
            c3046x.m17607m();
        }
        C3046x c3046x2 = this.f10273b;
        if (c3046x2 != null) {
            c3046x2.m17607m();
        }
        C2732j c2732j = this.f10276e;
        if (c2732j != null) {
            if (!this.f10281j.mo16229G() && !C2947t.m16460b(this.f10281j)) {
                z = false;
            }
            c2732j.m14411c(z);
        }
        DeviceUtils.AudioInfoReceiver.m18238b(this);
    }

    /* renamed from: b */
    public void m14994b(int i2) {
        C3165ad.m18358a((View) this.f10287p, i2);
        SSWebView sSWebView = this.f10287p;
        if (sSWebView != null) {
            C3165ad.m18358a((View) sSWebView.getWebView(), i2);
        }
        if (this.f10287p != null && (this.f10281j.mo16229G() || C2947t.m16460b(this.f10281j))) {
            this.f10287p.setLandingPage(true);
            this.f10287p.setTag(C2947t.m16460b(this.f10281j) ? this.f10282k : "landingpage_endcard");
            this.f10287p.setMaterialMeta(this.f10281j.mo16284aJ());
        }
        if (i2 == 0 && C2947t.m16461c(this.f10281j)) {
            m15002f();
        }
    }

    /* renamed from: a */
    public void m14985a(C2758f c2758f) {
        this.f10251F = c2758f;
    }

    /* renamed from: a */
    public void m14981a(float f2) {
        C3165ad.m18357a(this.f10287p, f2);
    }

    /* renamed from: b */
    public void m14996b(boolean z) {
        m14986a(this.f10272a, z);
    }

    /* renamed from: a */
    public void m14986a(C3046x c3046x, boolean z) {
        if (this.f10272a == null || this.f10253H.f10090V.isFinishing()) {
            return;
        }
        c3046x.m17581b(z);
    }

    /* renamed from: a */
    private void m14933a(String str, final d dVar) {
        SSWebView sSWebView;
        SSWebView sSWebView2 = this.f10287p;
        if (sSWebView2 != null && sSWebView2.getWebView() != null) {
            C2732j m14396a = new C2732j(this.f10281j, this.f10287p.getWebView(), new InterfaceC2731i() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.4
                @Override // com.bytedance.sdk.openadsdk.p221b.InterfaceC2731i
                /* renamed from: a */
                public void mo13828a(int i2) {
                    if (TextUtils.isEmpty(C2796m.this.f10265T)) {
                        return;
                    }
                    C2703c.a.m14250a(C2796m.this.f10263R, C2796m.this.f10262Q, C2796m.this.f10268W, C2796m.this.f10267V - C2796m.this.f10268W, C2796m.this.f10281j, "landingpage_endcard", i2);
                }
            }, this.f10264S).m14396a(true);
            this.f10276e = m14396a;
            if (m15011o()) {
                str = "landingpage_endcard";
            }
            m14396a.m14407a(str);
            this.f10276e.m14409b(this.f10282k);
            this.f10276e.m14410b(true);
            C3041e c3041e = new C3041e(C2985o.m16723a(), this.f10272a, this.f10281j.mo16250Y(), this.f10276e, this.f10281j.mo16229G() || C2947t.m16460b(this.f10281j)) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                    if (!C2947t.m16460b(C2796m.this.f10281j)) {
                        try {
                            if (TextUtils.isEmpty(C2796m.this.f10265T)) {
                                return super.shouldInterceptRequest(webView, str2);
                            }
                            C2796m.m14956l(C2796m.this);
                            WebResourceResponseModel m17634a = C3050b.m17628a().m17634a(C2796m.this.f10266U, C2796m.this.f10265T, str2);
                            if (m17634a != null && m17634a.getWebResourceResponse() != null) {
                                C2796m.m14958n(C2796m.this);
                                C2528l.m13477b("TTAD.RFWVM", "GeckoLog: hit++");
                                return m17634a.getWebResourceResponse();
                            }
                            if (m17634a != null && m17634a.getMsg() == 2) {
                                C2796m.m14959o(C2796m.this);
                            }
                            return super.shouldInterceptRequest(webView, str2);
                        } catch (Throwable th) {
                            C2528l.m13483c("TTAD.RFWVM", "shouldInterceptRequest url error", th);
                            return super.shouldInterceptRequest(webView, str2);
                        }
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    WebResourceResponse m17052a = C3011a.m17032a().m17052a(C2796m.this.f10281j.mo16236K().m10567m(), C2796m.this.f10281j.mo16236K().m10566l(), str2);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (C2796m.this.f10279h != null) {
                        C2171f.a m11566a = C2171f.m11566a(str2);
                        int i2 = m17052a != null ? 1 : 2;
                        if (m11566a == C2171f.a.HTML) {
                            C2796m.this.f10279h.mo14273a(str2, currentTimeMillis, currentTimeMillis2, i2);
                        } else if (m11566a == C2171f.a.JS) {
                            C2796m.this.f10279h.mo14276b(str2, currentTimeMillis, currentTimeMillis2, i2);
                        }
                    }
                    return m17052a;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                    try {
                        return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
                    } catch (Throwable th) {
                        C2528l.m13483c("TTAD.RFWVM", "shouldInterceptRequest error1", th);
                        return super.shouldInterceptRequest(webView, webResourceRequest);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i2, String str2, String str3) {
                    Log.i("TTAD.RFWVM", "onReceivedError: description=" + str2 + "  url =" + str3);
                    if (C2796m.this.m14936a(str3)) {
                        return;
                    }
                    C2796m.this.f10290s.set(false);
                    C2796m.this.f10277f = i2;
                    C2796m.this.f10278g = str2;
                    C2796m.this.f10253H.f10077I.m14770a(i2, str2, str3);
                    if (C2796m.this.f10279h != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (Build.VERSION.SDK_INT >= 23) {
                                jSONObject.put("code", i2);
                                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str2);
                            }
                            C2796m.this.f10279h.mo14274a(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    super.onReceivedError(webView, i2, str2, str3);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    if (webResourceError != null && webResourceRequest != null && webResourceRequest.getUrl() != null) {
                        Log.i("TTAD.RFWVM", "onReceivedError WebResourceError : description=" + ((Object) webResourceError.getDescription()) + "  url =" + webResourceRequest.getUrl().toString());
                    }
                    if (webResourceRequest == null || webResourceRequest.getUrl() == null || !C2796m.this.m14936a(webResourceRequest.getUrl().toString())) {
                        C2796m.this.f10290s.set(false);
                        if (C2796m.this.f10279h != null) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                if (Build.VERSION.SDK_INT >= 23 && webResourceError != null) {
                                    jSONObject.put("code", webResourceError.getErrorCode());
                                    jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceError.getDescription());
                                }
                                C2796m.this.f10279h.mo14274a(jSONObject);
                            } catch (JSONException unused) {
                            }
                        }
                        if (webResourceError != null) {
                            C2796m.this.f10277f = webResourceError.getErrorCode();
                            C2796m.this.f10278g = String.valueOf(webResourceError.getDescription());
                        }
                        if (webResourceRequest == null) {
                            return;
                        }
                        super.onReceivedError(webView, webResourceRequest, webResourceError);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    C2796m.this.f10253H.f10077I.m14778a(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                        Log.i("TTAD.RFWVM", "onReceivedHttpError:url =" + webResourceRequest.getUrl().toString());
                    }
                    if (webResourceRequest != null && !TextUtils.isEmpty(C2796m.this.f10275d) && C2796m.this.f10275d.equals(String.valueOf(webResourceRequest.getUrl()))) {
                        C2796m.this.f10290s.set(false);
                        if (webResourceResponse != null) {
                            C2796m.this.f10277f = webResourceResponse.getStatusCode();
                            C2796m.this.f10278g = "onReceivedHttpError";
                        }
                    }
                    if (C2796m.this.f10279h != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (webResourceResponse != null) {
                                jSONObject.put("code", webResourceResponse.getStatusCode());
                                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceResponse.getReasonPhrase());
                            }
                            C2796m.this.f10279h.mo14274a(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    if (webResourceRequest != null) {
                        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str2) {
                    super.onPageFinished(webView, str2);
                    C2796m.this.f10291t = true;
                    DeviceUtils.AudioInfoReceiver.m18236a(C2796m.this);
                    C2796m.this.f10271Z = DeviceUtils.m18211f();
                    if (C2796m.this.f10279h != null) {
                        C2796m.this.f10279h.mo14279f();
                    }
                    C2796m.this.f10253H.f10077I.m14780b(str2);
                    d dVar2 = dVar;
                    if (dVar2 != null) {
                        dVar2.mo15028a(webView, str2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                    super.onPageStarted(webView, str2, bitmap);
                    if (C2796m.this.f10279h != null) {
                        C2796m.this.f10279h.mo14278e();
                    }
                    C2796m.this.f10253H.f10077I.m14784c(str2);
                    d dVar2 = dVar;
                    if (dVar2 != null) {
                        dVar2.mo15029a(webView, str2, bitmap);
                    }
                }
            };
            this.f10255J = c3041e;
            this.f10287p.setWebViewClient(c3041e);
            this.f10255J.m17460a(this.f10281j);
            this.f10255J.m17461a(this.f10284m ? "rewarded_video" : "fullscreen_interstitial_ad");
            if (this.f10281j.mo16229G() && (sSWebView = this.f10287p) != null && sSWebView.getWebView() != null) {
                this.f10287p.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.6

                    /* renamed from: b */
                    private final int f10312b = C2985o.m16725b();

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        int i2;
                        if (C2796m.this.f10276e != null) {
                            C2796m.this.f10276e.m14398a(motionEvent.getActionMasked());
                        }
                        try {
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                C2796m.this.f10248C = true;
                                C2796m.this.f10247B = new SparseArray();
                                C2796m.this.f10296y = motionEvent.getRawX();
                                C2796m.this.f10297z = motionEvent.getRawY();
                                C2796m.this.f10246A = System.currentTimeMillis();
                                try {
                                    long landingPageClickBegin = C2796m.this.f10287p.getLandingPageClickBegin();
                                    if (landingPageClickBegin > 0 && landingPageClickBegin < C2796m.this.f10246A) {
                                        C2796m.this.f10246A = landingPageClickBegin;
                                        C2796m.this.f10287p.setLandingPageClickBegin(-1L);
                                    }
                                } catch (Exception unused) {
                                }
                                C2796m.this.f10249D = -1.0f;
                                C2796m.this.f10250E = -1.0f;
                                i2 = 0;
                            } else if (actionMasked == 1) {
                                i2 = 3;
                            } else if (actionMasked != 2) {
                                i2 = actionMasked != 3 ? -1 : 4;
                            } else {
                                float rawX = motionEvent.getRawX();
                                float rawY = motionEvent.getRawY();
                                if (Math.abs(rawX - C2796m.this.f10296y) >= this.f10312b || Math.abs(rawY - C2796m.this.f10297z) >= this.f10312b) {
                                    C2796m.this.f10248C = false;
                                }
                                C2796m.this.f10249D += Math.abs(motionEvent.getX() - C2796m.this.f10296y);
                                C2796m.this.f10250E += Math.abs(motionEvent.getY() - C2796m.this.f10297z);
                                int i3 = (System.currentTimeMillis() - C2796m.this.f10246A <= 200 || (C2796m.this.f10249D <= 8.0f && C2796m.this.f10250E <= 8.0f)) ? 2 : 1;
                                if (C2796m.this.f10252G) {
                                    if (rawY - C2796m.this.f10297z > 8.0f) {
                                        C2796m.this.f10251F.m14528a();
                                    }
                                    if (rawY - C2796m.this.f10297z < -8.0f) {
                                        C2796m.this.f10251F.m14530b();
                                    }
                                }
                                i2 = i3;
                            }
                            C2796m.this.f10247B.put(motionEvent.getActionMasked(), new AbstractViewOnClickListenerC2858c.a(i2, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
                            if (motionEvent.getAction() != 1 || view.getVisibility() != 0 || Float.valueOf(view.getAlpha()).intValue() != 1) {
                                return false;
                            }
                            if ((C2796m.this.f10289r && !C2942o.m16158f(C2796m.this.f10281j)) || !C2796m.this.f10248C) {
                                return false;
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("down_x", C2796m.this.f10296y);
                            jSONObject.put("down_y", C2796m.this.f10297z);
                            jSONObject.put("down_time", C2796m.this.f10246A);
                            jSONObject.put("up_x", motionEvent.getRawX());
                            jSONObject.put("up_y", motionEvent.getRawY());
                            long currentTimeMillis = System.currentTimeMillis();
                            try {
                                long landingPageClickEnd = C2796m.this.f10287p.getLandingPageClickEnd();
                                if (landingPageClickEnd > 0 && landingPageClickEnd < currentTimeMillis) {
                                    try {
                                        C2796m.this.f10287p.setLandingPageClickEnd(-1L);
                                    } catch (Exception unused2) {
                                    }
                                    currentTimeMillis = landingPageClickEnd;
                                }
                            } catch (Exception unused3) {
                            }
                            jSONObject.put("up_time", currentTimeMillis);
                            int[] iArr = new int[2];
                            if (C2796m.this.f10252G) {
                                C2796m c2796m = C2796m.this;
                                c2796m.f10295x = c2796m.f10253H.f10090V.findViewById(C3174i.f13143af);
                            } else {
                                C2796m c2796m2 = C2796m.this;
                                c2796m2.f10295x = c2796m2.f10253H.f10090V.findViewById(520093713);
                            }
                            if (C2796m.this.f10295x != null) {
                                C2796m.this.f10295x.getLocationOnScreen(iArr);
                                jSONObject.put("button_x", iArr[0]);
                                jSONObject.put("button_y", iArr[1]);
                                jSONObject.put("button_width", C2796m.this.f10295x.getWidth());
                                jSONObject.put("button_height", C2796m.this.f10295x.getHeight());
                            }
                            if (C2796m.this.f10294w != null) {
                                int[] iArr2 = new int[2];
                                C2796m.this.f10294w.getLocationOnScreen(iArr2);
                                jSONObject.put("ad_x", iArr2[0]);
                                jSONObject.put("ad_y", iArr2[1]);
                                jSONObject.put("width", C2796m.this.f10294w.getWidth());
                                jSONObject.put("height", C2796m.this.f10294w.getHeight());
                            }
                            jSONObject.put("toolType", motionEvent.getToolType(0));
                            jSONObject.put("deviceId", motionEvent.getDeviceId());
                            jSONObject.put("source", motionEvent.getSource());
                            jSONObject.put("ft", C2936i.m16044a(C2796m.this.f10247B, C2922h.m15900b().m15915a() ? 1 : 2));
                            jSONObject.put("user_behavior_type", C2796m.this.f10248C ? 1 : 2);
                            jSONObject.put("click_scence", 2);
                            if (C2796m.this.f10255J != null) {
                                C2796m.this.f10255J.m17463a(jSONObject);
                            }
                            if (!C2796m.this.f10289r && !C2942o.m16156e(C2796m.this.f10281j)) {
                                if (C2796m.this.f10284m) {
                                    C2703c.m14224a(C2796m.this.f10281j, "rewarded_video", CampaignEx.JSON_NATIVE_VIDEO_CLICK, jSONObject);
                                } else {
                                    C2703c.m14224a(C2796m.this.f10281j, "fullscreen_interstitial_ad", CampaignEx.JSON_NATIVE_VIDEO_CLICK, jSONObject);
                                }
                                C2796m.this.f10289r = true;
                                return false;
                            }
                            return false;
                        } catch (Throwable th) {
                            Log.e("TTAD.RFWVM", "TouchRecordTool onTouch error", th);
                            return false;
                        }
                    }
                });
            }
            SSWebView sSWebView3 = this.f10287p;
            if (sSWebView3 != null) {
                sSWebView3.setWebChromeClient(new C3040d(this.f10272a, this.f10276e) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.7
                    @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d, android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i2) {
                        super.onProgressChanged(webView, i2);
                        d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.mo15027a(webView, i2);
                        }
                    }
                });
            }
            m14984a(this.f10287p);
            if (Build.VERSION.SDK_INT >= 24) {
                this.f10287p.setLayerType(1, null);
            }
            this.f10287p.setBackgroundColor(-1);
            this.f10287p.setDisplayZoomControls(false);
        }
        m15001e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m14936a(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return this.f10281j.mo16229G() && str.endsWith(".mp4");
    }

    /* renamed from: o */
    public boolean m15011o() {
        String str = this.f10275d;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public void m14983a(DownloadListener downloadListener) {
        SSWebView sSWebView = this.f10287p;
        if (sSWebView == null || downloadListener == null) {
            return;
        }
        sSWebView.setDownloadListener(downloadListener);
    }

    /* renamed from: p */
    public boolean m15012p() {
        return this.f10290s.get();
    }

    /* renamed from: a */
    public void m14984a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        C3039c.m17448a(this.f10253H.f10090V).m17451a(false).m17453b(false).m17452a(sSWebView.getWebView());
        sSWebView.setUserAgentString(C3177l.m18433a(sSWebView.getWebView(), BuildConfig.VERSION_CODE));
        sSWebView.setMixedContentMode(0);
    }

    /* renamed from: q */
    public void m15013q() {
        InterfaceC2708e interfaceC2708e = this.f10279h;
        if (interfaceC2708e != null) {
            interfaceC2708e.mo14262i();
        }
        C2732j c2732j = this.f10276e;
        if (c2732j != null) {
            c2732j.m14417h();
        }
    }

    /* renamed from: r */
    public void m15014r() {
        SSWebView sSWebView = this.f10287p;
        if (sSWebView != null) {
            sSWebView.m13601k();
        }
        SSWebView sSWebView2 = this.f10288q;
        if (sSWebView2 != null) {
            sSWebView2.m13601k();
        }
        if (this.f10260O > 0) {
            this.f10261P += SystemClock.elapsedRealtime() - this.f10260O;
            this.f10260O = 0L;
        }
        C3046x c3046x = this.f10272a;
        if (c3046x != null) {
            c3046x.m17606l();
            this.f10272a.m17581b(false);
            m14995b(this.f10272a, false);
            m14987a(this.f10272a, true, false);
        }
        if (this.f10273b == null || !C2947t.m16461c(this.f10281j)) {
            return;
        }
        this.f10273b.m17606l();
        this.f10273b.m17581b(false);
        m14995b(this.f10273b, false);
        m14987a(this.f10273b, true, false);
    }

    /* renamed from: c */
    public void m14997c(boolean z) {
        m14995b(this.f10272a, z);
    }

    /* renamed from: b */
    public void m14995b(C3046x c3046x, boolean z) {
        try {
            this.f10253H.f10077I.m14787d(z);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z ? 1 : 0);
            c3046x.mo17576a(C7198a.g.f17511a0, jSONObject);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m14992a(boolean z, boolean z2) {
        m14987a(this.f10272a, z, z2);
    }

    /* renamed from: a */
    public void m14987a(C3046x c3046x, boolean z, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD_SHOW, z2);
            c3046x.mo17576a("endcard_control_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    public void m14999d(boolean z) {
        if (this.f10272a == null || this.f10253H.f10090V.isFinishing()) {
            return;
        }
        this.f10253H.f10077I.m14791e(z);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            this.f10272a.mo17576a("volumeChange", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* renamed from: s */
    public void m15015s() {
        SSWebView sSWebView = this.f10287p;
        if (sSWebView != null) {
            sSWebView.m13599i();
        }
        SSWebView sSWebView2 = this.f10288q;
        if (sSWebView2 != null) {
            sSWebView2.m13599i();
        }
        if (this.f10260O == 0) {
            this.f10260O = SystemClock.elapsedRealtime();
        }
        C3046x c3046x = this.f10272a;
        if (c3046x != null) {
            c3046x.m17605k();
            SSWebView sSWebView3 = this.f10287p;
            if (sSWebView3 != null) {
                if (sSWebView3.getVisibility() == 0) {
                    this.f10272a.m17581b(true);
                    m14995b(this.f10272a, true);
                    m14987a(this.f10272a, false, true);
                } else {
                    this.f10272a.m17581b(false);
                    m14995b(this.f10272a, false);
                    m14987a(this.f10272a, true, false);
                }
            }
        }
        if (this.f10273b != null && C2947t.m16461c(this.f10281j)) {
            this.f10273b.m17605k();
            SSWebView sSWebView4 = this.f10288q;
            if (sSWebView4 != null) {
                if (sSWebView4.getVisibility() == 0) {
                    this.f10273b.m17581b(true);
                    m14995b(this.f10273b, true);
                    m14987a(this.f10273b, false, true);
                    if (!this.f10256K && this.f10253H.f10094a.mo16343bj()) {
                        m14924J();
                    }
                } else {
                    this.f10273b.m17581b(false);
                    m14995b(this.f10273b, false);
                    m14987a(this.f10273b, true, false);
                }
            }
        }
        C2732j c2732j = this.f10276e;
        if (c2732j != null) {
            c2732j.m14416g();
        }
    }

    /* renamed from: t */
    public int m15016t() {
        return this.f10277f;
    }

    /* renamed from: u */
    public String m15017u() {
        return this.f10278g;
    }

    /* renamed from: v */
    public String m15018v() {
        return this.f10275d;
    }

    /* renamed from: w */
    public boolean m15019w() {
        return this.f10257L && !this.f10258M && this.f10290s.get() && this.f10291t;
    }

    /* renamed from: y */
    public void m15021y() {
        InterfaceC2708e interfaceC2708e = this.f10279h;
        if (interfaceC2708e != null) {
            interfaceC2708e.mo14261h();
        }
    }

    /* renamed from: a */
    public void m14991a(boolean z, int i2, String str) {
        InterfaceC2708e interfaceC2708e = this.f10279h;
        if (interfaceC2708e == null) {
            return;
        }
        if (z) {
            interfaceC2708e.mo14266b();
        } else {
            interfaceC2708e.mo14265a(i2, str);
        }
    }

    /* renamed from: z */
    public void m15022z() {
        InterfaceC2708e interfaceC2708e = this.f10279h;
        if (interfaceC2708e != null) {
            interfaceC2708e.mo14260g();
        }
    }

    /* renamed from: A */
    public void m14971A() {
        C2732j c2732j = this.f10276e;
        if (c2732j != null) {
            c2732j.m14399a(System.currentTimeMillis());
        }
    }

    /* renamed from: B */
    public boolean m14972B() {
        return this.f10280i;
    }

    /* renamed from: C */
    public void m14973C() {
        InterfaceC2708e interfaceC2708e = this.f10279h;
        if (interfaceC2708e != null) {
            interfaceC2708e.mo14256c();
            this.f10279h.mo14259d();
        }
    }

    /* renamed from: D */
    public void m14974D() {
        InterfaceC2708e interfaceC2708e = this.f10279h;
        if (interfaceC2708e != null) {
            interfaceC2708e.mo14263j();
        }
    }

    /* renamed from: K */
    private InterfaceC2708e m14925K() {
        return new C2737o(C2947t.m16460b(this.f10281j) ? 3 : 2, this.f10284m ? "rewarded_video" : "fullscreen_interstitial_ad", this.f10281j);
    }

    /* renamed from: E */
    public boolean m14975E() {
        C3046x c3046x = this.f10272a;
        if (c3046x == null) {
            return false;
        }
        return c3046x.m17603i();
    }

    @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3088g
    /* renamed from: a */
    public void mo13874a(int i2) {
        int i3 = this.f10271Z;
        if (i3 <= 0 && i2 > 0) {
            C2528l.m13477b("TTAD.RFWVM", "onVolumeChanged >>>> become unmuted, notify h5");
            m14999d(false);
        } else if (i3 > 0 && i2 == 0) {
            C2528l.m13477b("TTAD.RFWVM", "onVolumeChanged >>>> become mute notification h5");
            m14999d(true);
        }
        this.f10271Z = i2;
    }

    /* renamed from: F */
    public void m14976F() {
        C3165ad.m18358a((View) this.f10287p, 0);
        C3165ad.m18358a((View) this.f10288q, 8);
    }

    /* renamed from: G */
    public void m14977G() {
        C2703c.m14240b(this.f10281j, this.f10282k, "use_second_endcard", (JSONObject) null);
        this.f10258M = true;
        this.f10260O = SystemClock.elapsedRealtime();
        try {
            this.f10272a.mo17576a("click_endcard_close", (JSONObject) null);
        } catch (Exception unused) {
        }
    }

    /* renamed from: H */
    public boolean m14978H() {
        SSWebView sSWebView = this.f10287p;
        return sSWebView == null || sSWebView.getWebView() == null;
    }

    /* compiled from: RewardFullWebViewManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.m$b */
    private static class b implements InterfaceC3082a {

        /* renamed from: a */
        private final View f10321a;

        public b(View view) {
            this.f10321a = view;
        }

        @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3082a
        /* renamed from: a */
        public int mo15030a() {
            View view = this.f10321a;
            int measuredHeight = view != null ? view.getMeasuredHeight() : -1;
            C2528l.m13482c("TTAndroidObject", "mWebView height is " + measuredHeight);
            return measuredHeight <= 0 ? C3165ad.m18387d(C2985o.m16723a()) : measuredHeight;
        }

        @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3082a
        /* renamed from: b */
        public int mo15031b() {
            View view = this.f10321a;
            int measuredWidth = view != null ? view.getMeasuredWidth() : -1;
            C2528l.m13482c("TTAndroidObject", "mWebView width is " + measuredWidth);
            return measuredWidth <= 0 ? C3165ad.m18382c(C2985o.m16723a()) : measuredWidth;
        }
    }

    /* compiled from: RewardFullWebViewManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.m$c */
    private static class c implements InterfaceC3090i {

        /* renamed from: a */
        private final SSWebView f10322a;

        private c(SSWebView sSWebView) {
            this.f10322a = sSWebView;
        }

        @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3090i
        /* renamed from: a */
        public void mo15032a() {
            SSWebView sSWebView = this.f10322a;
            if (sSWebView == null) {
                C2528l.m13477b("TTAD.RFWVM", "webView has destroy when onPauseWebView");
            } else {
                sSWebView.m13601k();
                C2528l.m13477b("TTAD.RFWVM", "js make webView onPause OK");
            }
        }

        @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3090i
        /* renamed from: b */
        public void mo15033b() {
            SSWebView sSWebView = this.f10322a;
            if (sSWebView == null) {
                C2528l.m13477b("TTAD.RFWVM", "webView has destroy when onPauseWebViewTimers");
            } else {
                sSWebView.m13604n();
                C2528l.m13477b("TTAD.RFWVM", "js make webView pauseTimers OK");
            }
        }
    }

    /* renamed from: I */
    public void m14979I() {
        C2732j c2732j = this.f10276e;
        if (c2732j != null) {
            c2732j.m14414e();
        }
    }

    /* compiled from: RewardFullWebViewManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.m$a */
    private static class a extends C2856a implements C2857b.a {

        /* renamed from: G */
        private final View.OnClickListener f10318G;

        /* renamed from: a */
        private final C2784a f10319a;

        /* renamed from: b */
        private final View f10320b;

        public a(C2784a c2784a, View view, View.OnClickListener onClickListener) {
            super(c2784a.f10090V, c2784a.f10094a, c2784a.f10100g, c2784a.f10099f ? 7 : 5);
            this.f10319a = c2784a;
            this.f10320b = view;
            this.f10318G = onClickListener;
            HashMap hashMap = new HashMap();
            hashMap.put("close_auto_click", true);
            hashMap.put("click_scence", 2);
            m15487a(hashMap);
            m15485a(c2784a.f10076H.m14734c());
            m15483a(this);
        }

        @Override // com.bytedance.sdk.openadsdk.core.p240b.C2856a, com.bytedance.sdk.openadsdk.core.p240b.C2857b, com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
        /* renamed from: a */
        public void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
            if (this.f10781e.mo16343bj()) {
                this.f10318G.onClick(view);
                this.f10320b.setOnTouchListener(null);
                this.f10320b.setOnClickListener(this.f10318G);
            } else {
                super.mo13882a(view, f2, f3, f4, f5, sparseArray, z);
                this.f10319a.f10090V.onRewardBarClick(view);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.p240b.C2857b.a
        /* renamed from: a */
        public void mo14578a(View view, int i2) {
            this.f10320b.setOnTouchListener(null);
            this.f10320b.setOnClickListener(this.f10318G);
        }
    }
}
