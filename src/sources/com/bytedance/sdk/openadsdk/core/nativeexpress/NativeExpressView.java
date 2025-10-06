package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.InterfaceC2165c;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2219d;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.C2214f;
import com.bytedance.sdk.component.adexpress.p164b.C2150b;
import com.bytedance.sdk.component.adexpress.p164b.C2154f;
import com.bytedance.sdk.component.adexpress.p164b.C2160l;
import com.bytedance.sdk.component.adexpress.p164b.C2161m;
import com.bytedance.sdk.component.adexpress.p164b.C2162n;
import com.bytedance.sdk.component.adexpress.p164b.C2164p;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2151c;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2156h;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2163o;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.C2897g;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C3046x;
import com.bytedance.sdk.openadsdk.core.C3047y;
import com.bytedance.sdk.openadsdk.core.C3048z;
import com.bytedance.sdk.openadsdk.core.bannerexpress.C2880a;
import com.bytedance.sdk.openadsdk.core.bannerexpress.VastBannerBackupView;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2940m;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.p241c.p242a.C2884a;
import com.bytedance.sdk.openadsdk.dislike.C3056b;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2708e;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p278n.p279a.C3151e;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class NativeExpressView extends PAGFrameLayout implements InterfaceC2156h, InterfaceC2163o, InterfaceC2219d, C2856a.a, InterfaceC2980l {

    /* renamed from: p */
    public static int f11622p = 500;

    /* renamed from: A */
    private float f11623A;

    /* renamed from: B */
    private InterfaceC2708e f11624B;

    /* renamed from: C */
    private String f11625C;

    /* renamed from: D */
    private C2880a.a f11626D;

    /* renamed from: E */
    private final AtomicBoolean f11627E;

    /* renamed from: F */
    private C2970b f11628F;

    /* renamed from: G */
    private final ViewTreeObserver.OnScrollChangedListener f11629G;

    /* renamed from: H */
    private final Runnable f11630H;

    /* renamed from: I */
    private final Runnable f11631I;

    /* renamed from: J */
    private final Runnable f11632J;

    /* renamed from: K */
    private ThemeStatusBroadcastReceiver f11633K;

    /* renamed from: L */
    private C2984p f11634L;

    /* renamed from: M */
    private InterfaceC2158j.a f11635M;

    /* renamed from: N */
    private List<InterfaceC2158j> f11636N;

    /* renamed from: O */
    private C2164p f11637O;

    /* renamed from: P */
    private C2154f f11638P;

    /* renamed from: Q */
    private InterfaceC2157i f11639Q;

    /* renamed from: R */
    private C2161m f11640R;

    /* renamed from: S */
    private int f11641S;

    /* renamed from: T */
    private final SparseArray<AbstractViewOnClickListenerC2858c.a> f11642T;

    /* renamed from: U */
    private float f11643U;

    /* renamed from: V */
    private float f11644V;

    /* renamed from: W */
    private float f11645W;

    /* renamed from: a */
    private boolean f11646a;

    /* renamed from: aa */
    private float f11647aa;

    /* renamed from: ab */
    private long f11648ab;

    /* renamed from: ac */
    private VastBannerBackupView f11649ac;

    /* renamed from: b */
    private int f11650b;

    /* renamed from: c */
    private C3056b f11651c;

    /* renamed from: d */
    private TTDislikeDialogAbstract f11652d;

    /* renamed from: e */
    private PAGBannerAdWrapperListener f11653e;

    /* renamed from: f */
    private C2974f f11654f;

    /* renamed from: g */
    protected final Context f11655g;

    /* renamed from: h */
    protected String f11656h;

    /* renamed from: i */
    protected AdSlot f11657i;

    /* renamed from: j */
    protected AbstractC2944q f11658j;

    /* renamed from: k */
    public FrameLayout f11659k;

    /* renamed from: l */
    protected boolean f11660l;

    /* renamed from: m */
    protected boolean f11661m;

    /* renamed from: n */
    protected InterfaceC2151c f11662n;

    /* renamed from: o */
    protected boolean f11663o;

    /* renamed from: q */
    public boolean f11664q;

    /* renamed from: r */
    int f11665r;

    /* renamed from: s */
    boolean f11666s;

    /* renamed from: t */
    public C2729g f11667t;

    /* renamed from: u */
    long f11668u;

    /* renamed from: v */
    protected C2150b f11669v;

    /* renamed from: w */
    public InterfaceC2152d<? extends View> f11670w;

    /* renamed from: x */
    private C2975g f11671x;

    /* renamed from: y */
    private String f11672y;

    /* renamed from: z */
    private float f11673z;

    /* renamed from: a */
    public void mo14749a() {
    }

    /* renamed from: a */
    public void mo14750a(int i2) {
    }

    /* renamed from: a */
    protected void mo15400a(C2161m.a aVar) {
    }

    /* renamed from: a */
    protected void mo15401a(JSONObject jSONObject) {
    }

    /* renamed from: a */
    public void mo14751a(boolean z) {
    }

    /* renamed from: a */
    protected boolean mo15296a(C2162n c2162n) {
        return true;
    }

    /* renamed from: b */
    public void mo14752b() {
    }

    /* renamed from: b */
    public void mo14753b(int i2) {
    }

    /* renamed from: c */
    public long mo14754c() {
        return 0L;
    }

    /* renamed from: d */
    public int mo14755d() {
        return 0;
    }

    /* renamed from: e */
    public void mo14756e() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2219d
    /* renamed from: f */
    public void mo12047f() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2219d
    public void setTimeUpdate(int i2) {
    }

    public C2729g getAdShowTime() {
        return this.f11667t;
    }

    public void setClosedListenerKey(String str) {
        this.f11625C = str;
        C2970b c2970b = this.f11628F;
        if (c2970b != null) {
            c2970b.m16629a(str);
        }
    }

    public String getClosedListenerKey() {
        return this.f11625C;
    }

    public void setBannerClickClosedListener(C2880a.a aVar) {
        this.f11626D = aVar;
    }

    public NativeExpressView(Context context, AbstractC2944q abstractC2944q, AdSlot adSlot, String str) {
        super(context);
        this.f11646a = true;
        this.f11650b = 0;
        this.f11656h = "embeded_ad";
        this.f11672y = null;
        this.f11661m = false;
        this.f11663o = false;
        this.f11664q = false;
        this.f11665r = -1;
        this.f11667t = new C2729g();
        this.f11668u = 0L;
        this.f11627E = new AtomicBoolean(false);
        this.f11629G = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                NativeExpressView.this.m16592v();
                NativeExpressView nativeExpressView = NativeExpressView.this;
                nativeExpressView.removeCallbacks(nativeExpressView.f11630H);
                NativeExpressView nativeExpressView2 = NativeExpressView.this;
                nativeExpressView2.postDelayed(nativeExpressView2.f11630H, 500L);
            }
        };
        this.f11630H = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.2
            @Override // java.lang.Runnable
            public void run() {
                if (C3047y.m17611a(NativeExpressView.this, 0, 5)) {
                    NativeExpressView nativeExpressView = NativeExpressView.this;
                    nativeExpressView.m16598d(nativeExpressView.getVisibility());
                } else {
                    NativeExpressView.this.m16598d(8);
                }
            }
        };
        this.f11631I = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.3
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.m16598d(0);
            }
        };
        this.f11632J = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.4
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.m16598d(8);
            }
        };
        this.f11641S = 8;
        this.f11642T = new SparseArray<>();
        this.f11643U = -1.0f;
        this.f11644V = -1.0f;
        this.f11645W = -1.0f;
        this.f11647aa = -1.0f;
        this.f11648ab = 0L;
        this.f11656h = str;
        this.f11655g = context;
        this.f11658j = abstractC2944q;
        this.f11657i = adSlot;
        this.f11664q = false;
        mo15298g();
    }

    public NativeExpressView(Context context, AbstractC2944q abstractC2944q, AdSlot adSlot, String str, boolean z) {
        super(context);
        this.f11646a = true;
        this.f11650b = 0;
        this.f11656h = "embeded_ad";
        this.f11672y = null;
        this.f11661m = false;
        this.f11663o = false;
        this.f11664q = false;
        this.f11665r = -1;
        this.f11667t = new C2729g();
        this.f11668u = 0L;
        this.f11627E = new AtomicBoolean(false);
        this.f11629G = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                NativeExpressView.this.m16592v();
                NativeExpressView nativeExpressView = NativeExpressView.this;
                nativeExpressView.removeCallbacks(nativeExpressView.f11630H);
                NativeExpressView nativeExpressView2 = NativeExpressView.this;
                nativeExpressView2.postDelayed(nativeExpressView2.f11630H, 500L);
            }
        };
        this.f11630H = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.2
            @Override // java.lang.Runnable
            public void run() {
                if (C3047y.m17611a(NativeExpressView.this, 0, 5)) {
                    NativeExpressView nativeExpressView = NativeExpressView.this;
                    nativeExpressView.m16598d(nativeExpressView.getVisibility());
                } else {
                    NativeExpressView.this.m16598d(8);
                }
            }
        };
        this.f11631I = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.3
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.m16598d(0);
            }
        };
        this.f11632J = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.4
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.m16598d(8);
            }
        };
        this.f11641S = 8;
        this.f11642T = new SparseArray<>();
        this.f11643U = -1.0f;
        this.f11644V = -1.0f;
        this.f11645W = -1.0f;
        this.f11647aa = -1.0f;
        this.f11648ab = 0L;
        this.f11656h = str;
        this.f11655g = context;
        this.f11658j = abstractC2944q;
        this.f11657i = adSlot;
        this.f11664q = z;
        mo15298g();
    }

    /* renamed from: g */
    protected void mo15298g() {
        this.f11633K = new ThemeStatusBroadcastReceiver();
        AdSlot adSlot = this.f11657i;
        if (adSlot != null) {
            this.f11673z = adSlot.getExpressViewAcceptedWidth();
            this.f11623A = this.f11657i.getExpressViewAcceptedHeight();
            m16586h();
            this.f11672y = this.f11657i.getCodeId();
            if (TextUtils.equals(this.f11656h, "fullscreen_interstitial_ad")) {
                this.f11665r = C2985o.m16727d().mo16909q(this.f11672y);
            } else if (TextUtils.equals(this.f11656h, "rewarded_video")) {
                this.f11665r = C2985o.m16727d().mo16895j(this.f11672y);
            } else if (TextUtils.equals(this.f11656h, "open_ad")) {
                int mo16915t = C2985o.m16727d().mo16915t(this.f11672y);
                this.f11665r = mo16915t;
                if (mo16915t < 0) {
                    this.f11665r = 5;
                }
            }
        }
        setBackgroundColor(0);
        if (this.f11658j.mo16322av()) {
            this.f11628F = new C2970b(this.f11655g, this, this.f11658j, this.f11656h);
            return;
        }
        m16587q();
        this.f11636N = new ArrayList();
        m16588r();
        C2164p c2164p = this.f11637O;
        if (c2164p != null) {
            this.f11634L = (C2984p) c2164p.m11552d();
        }
        C3046x jsObject = getJsObject();
        if (jsObject != null) {
            jsObject.m17601g(this.f11656h);
        }
    }

    /* renamed from: h */
    private void m16586h() {
        AbstractC2944q.a mo16232I = this.f11658j.mo16232I();
        if (!TextUtils.equals(this.f11656h, "embeded_ad") || mo16232I == null) {
            return;
        }
        String m16452k = mo16232I.m16452k();
        if (TextUtils.isEmpty(m16452k)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(m16452k);
            int optInt = jSONObject.optInt("width");
            int optInt2 = jSONObject.optInt("height");
            if (optInt == 0 || optInt2 == 0) {
                return;
            }
            this.f11623A = optInt2;
            this.f11673z = optInt;
        } catch (Exception unused) {
        }
    }

    public SSWebView getWebView() {
        C2984p c2984p = this.f11634L;
        if (c2984p == null) {
            return null;
        }
        return c2984p.mo11576a();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m16587q() {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.m16587q():void");
    }

    protected int getRenderTimeout() {
        return C2985o.m16727d().mo16834B();
    }

    /* renamed from: r */
    private void m16588r() {
        if (this.f11658j.mo16293aS() == 1 && this.f11658j.mo16320at()) {
            C2154f c2154f = new C2154f(this.f11655g, this.f11640R, new C2982n(this, this.f11633K, this.f11640R));
            this.f11638P = c2154f;
            this.f11636N.add(c2154f);
            this.f11635M = new C2160l(this.f11636N, this.f11639Q);
            return;
        }
        if (m16596z()) {
            m16589s();
            return;
        }
        try {
            m16590t();
            C2984p c2984p = new C2984p(this.f11655g, this.f11640R, this.f11633K, this.f11624B, this.f11658j);
            this.f11634L = c2984p;
            C2164p c2164p = new C2164p(this.f11655g, this.f11640R, c2984p, this);
            this.f11637O = c2164p;
            this.f11636N.add(c2164p);
        } catch (Exception e2) {
            C2528l.m13483c("NativeExpressView", "NativeExpressView dynamicRender fail", e2);
        }
        C2154f c2154f2 = new C2154f(this.f11655g, this.f11640R, new C2982n(this, this.f11633K, this.f11640R));
        this.f11638P = c2154f2;
        this.f11636N.add(c2154f2);
        this.f11635M = new C2160l(this.f11636N, this.f11639Q);
    }

    /* renamed from: s */
    private void m16589s() {
        this.f11650b = this.f11658j.mo16425x();
        try {
            m16590t();
            m16591u();
        } catch (Exception e2) {
            C2528l.m13483c("NativeExpressView", "NativeExpressView dynamicRender fail", e2);
        }
        boolean z = this.f11658j.mo16428y() == 1;
        this.f11646a = z;
        if (z) {
            C2154f c2154f = new C2154f(this.f11655g, this.f11640R, new C2982n(this, this.f11633K, this.f11640R));
            this.f11638P = c2154f;
            this.f11636N.add(c2154f);
        }
        C2528l.m13477b("NativeExpressView", "initRender: mRenderSequenceType is " + this.f11650b + ", mInterceptors is " + this.f11636N);
        this.f11635M = new C2160l(this.f11636N, this.f11639Q);
    }

    /* renamed from: t */
    private void m16590t() {
        if (C2926l.m15963e()) {
            return;
        }
        C2978j.m16687a();
    }

    /* renamed from: u */
    private void m16591u() {
        C2884a c2884a = new C2884a();
        if (this.f11650b == 3) {
            C2214f c2214f = new C2214f();
            Context applicationContext = this.f11655g.getApplicationContext();
            C2161m c2161m = this.f11640R;
            ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver = this.f11633K;
            boolean z = this.f11664q;
            C2150b c2150b = new C2150b(applicationContext, c2161m, themeStatusBroadcastReceiver, z, c2214f, this, c2884a, new C2972d(this.f11655g, themeStatusBroadcastReceiver, z, c2214f, c2161m, c2884a));
            this.f11669v = c2150b;
            this.f11636N.add(c2150b);
            return;
        }
        C2984p c2984p = new C2984p(this.f11655g, this.f11640R, this.f11633K, this.f11624B, this.f11658j);
        this.f11634L = c2984p;
        C2164p c2164p = new C2164p(this.f11655g, this.f11640R, c2984p, this);
        this.f11637O = c2164p;
        this.f11636N.add(c2164p);
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        BackupView backupView;
        InterfaceC2152d<? extends View> interfaceC2152d = this.f11670w;
        if (interfaceC2152d != null && (interfaceC2152d instanceof C2982n) && (backupView = (BackupView) interfaceC2152d.mo11422e()) != null) {
            backupView.setDislikeOuter(tTDislikeDialogAbstract);
        }
        C2970b c2970b = this.f11628F;
        if (c2970b != null) {
            c2970b.m16626a(tTDislikeDialogAbstract);
        }
        this.f11652d = tTDislikeDialogAbstract;
    }

    public void setDislike(C3056b c3056b) {
        BackupView backupView;
        InterfaceC2152d<? extends View> interfaceC2152d = this.f11670w;
        if (interfaceC2152d != null && (interfaceC2152d instanceof C2982n) && (backupView = (BackupView) interfaceC2152d.mo11422e()) != null) {
            backupView.setDislikeInner(c3056b);
        }
        C2970b c2970b = this.f11628F;
        if (c2970b != null) {
            c2970b.m16628a(c3056b);
        }
        this.f11651c = c3056b;
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.f11653e = pAGBannerAdWrapperListener;
        C2970b c2970b = this.f11628F;
        if (c2970b != null) {
            c2970b.m16627a(pAGBannerAdWrapperListener);
        }
    }

    public void setClickCreativeListener(C2974f c2974f) {
        this.f11654f = c2974f;
        if (c2974f != null) {
            c2974f.m15467a((C2856a.a) this);
        }
    }

    public C2974f getClickCreativeListener() {
        return this.f11654f;
    }

    public C2975g getClickListener() {
        return this.f11671x;
    }

    public void setClickListener(C2975g c2975g) {
        this.f11671x = c2975g;
    }

    public void setBackupListener(InterfaceC2151c interfaceC2151c) {
        this.f11662n = interfaceC2151c;
        C2154f c2154f = this.f11638P;
        if (c2154f != null) {
            c2154f.m11425a(interfaceC2151c);
        }
    }

    /* renamed from: i */
    public void m16599i() {
        InterfaceC2152d<? extends View> interfaceC2152d = this.f11670w;
        if (interfaceC2152d instanceof C2984p) {
            if (interfaceC2152d == null) {
                return;
            } else {
                ((C2984p) interfaceC2152d).mo11588j();
            }
        }
        AbstractC2944q abstractC2944q = this.f11658j;
        if (abstractC2944q == null || abstractC2944q.mo16321au() == null || this.f11658j.mo16321au().m15680a() == null) {
            return;
        }
        this.f11658j.mo16321au().m15680a().m15802a(0L);
    }

    /* renamed from: d */
    public void m16598d(int i2) {
        InterfaceC2152d<? extends View> interfaceC2152d = this.f11670w;
        if (interfaceC2152d == null || !(interfaceC2152d instanceof C2984p)) {
            return;
        }
        ((C2984p) interfaceC2152d).mo11577a(i2);
        this.f11641S = i2;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        removeCallbacks(this.f11632J);
        removeCallbacks(this.f11631I);
        if (i2 == 0) {
            postDelayed(this.f11631I, 50L);
        } else {
            postDelayed(this.f11632J, 50L);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (Build.VERSION.SDK_INT < 28) {
            onWindowVisibilityChanged(z ? getVisibility() : 8);
        }
        m16592v();
        if (z) {
            C3151e.m18175a(this.f11658j, 4);
        } else {
            C3151e.m18175a(this.f11658j, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m16592v() {
        if (this.f11627E.get()) {
            this.f11667t.m14374a(System.currentTimeMillis(), C3047y.m17609a(this));
        }
    }

    /* renamed from: j */
    public void m16600j() {
        this.f11668u = SystemClock.elapsedRealtime();
        if (this.f11658j.mo16322av()) {
            C2970b c2970b = this.f11628F;
            if (c2970b == null) {
                mo11546a_(106);
                return;
            } else {
                c2970b.m16625a((InterfaceC2163o) this);
                this.f11628F.m16624a();
                return;
            }
        }
        this.f11624B.mo14264a();
        InterfaceC2158j.a aVar = this.f11635M;
        if (aVar != null) {
            aVar.mo11446a(this);
        }
        try {
            this.f11635M.mo11444a();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i2;
        C2974f c2974f = this.f11654f;
        if (c2974f != null) {
            c2974f.m15491b(motionEvent.getDeviceId());
            this.f11654f.m15477a(motionEvent.getSource());
            this.f11654f.m15493c(motionEvent.getToolType(0));
        }
        C2975g c2975g = this.f11671x;
        if (c2975g != null) {
            c2975g.m15491b(motionEvent.getDeviceId());
            this.f11671x.m15477a(motionEvent.getSource());
            this.f11671x.m15493c(motionEvent.getToolType(0));
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f11643U = motionEvent.getRawX();
            this.f11644V = motionEvent.getRawY();
            this.f11648ab = System.currentTimeMillis();
            i2 = 0;
        } else if (actionMasked == 1) {
            i2 = 3;
        } else if (actionMasked != 2) {
            i2 = actionMasked != 3 ? -1 : 4;
        } else {
            this.f11645W += Math.abs(motionEvent.getX() - this.f11643U);
            this.f11647aa += Math.abs(motionEvent.getY() - this.f11644V);
            this.f11643U = motionEvent.getX();
            this.f11644V = motionEvent.getY();
            i2 = (System.currentTimeMillis() - this.f11648ab <= 200 || (this.f11645W <= 8.0f && this.f11647aa <= 8.0f)) ? 2 : 1;
        }
        SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray = this.f11642T;
        if (sparseArray != null) {
            sparseArray.put(motionEvent.getActionMasked(), new AbstractViewOnClickListenerC2858c.a(i2, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: a */
    public void mo11426a(View view, int i2, InterfaceC2165c interfaceC2165c) {
        View view2;
        if (i2 == -1 || interfaceC2165c == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (C2947t.m16469k(this.f11658j)) {
            hashMap.put("click_scence", 3);
        } else {
            hashMap.put("click_scence", 1);
        }
        C2940m c2940m = (C2940m) interfaceC2165c;
        C2974f c2974f = this.f11654f;
        if (c2974f != null) {
            c2974f.m15495d(getDynamicShowType());
            this.f11654f.m15487a(hashMap);
        }
        C2975g c2975g = this.f11671x;
        if (c2975g != null) {
            c2975g.m15495d(getDynamicShowType());
            this.f11671x.m15487a(hashMap);
        }
        float f2 = c2940m.f11297a;
        float f3 = c2940m.f11298b;
        float f4 = c2940m.f11299c;
        float f5 = c2940m.f11300d;
        boolean z = c2940m.f11311o;
        SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray = c2940m.f11310n;
        if (sparseArray == null || sparseArray.size() == 0) {
            sparseArray = this.f11642T;
        }
        SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray2 = sparseArray;
        String str = c2940m.f11307k;
        if (view == null) {
            view2 = this;
        } else {
            r5 = view != this ? m16581a(view) : null;
            view2 = view;
        }
        if (c2940m != null) {
            c2940m.f11308l = i2;
            if (r5 != null && c2940m.f11309m == null) {
                c2940m.f11309m = r5;
            }
        }
        switch (i2) {
            case 1:
                FrameLayout frameLayout = this.f11659k;
                if (frameLayout != null) {
                    frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                AbstractC2944q abstractC2944q = this.f11658j;
                if (abstractC2944q == null || abstractC2944q.mo16404q() != 1 || z) {
                    C2975g c2975g2 = this.f11671x;
                    if (c2975g2 != null) {
                        c2975g2.m16681a(c2940m);
                        this.f11671x.m15486a(str);
                        this.f11671x.mo13882a(view2, f2, f3, f4, f5, sparseArray2, z);
                    }
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.f11653e;
                    if (pAGBannerAdWrapperListener != null) {
                        pAGBannerAdWrapperListener.onAdClicked(this, this.f11658j.mo16238M());
                        break;
                    }
                }
                break;
            case 2:
                if (c2940m.f11312p > 0) {
                    C3048z.m17620a(true);
                }
                C2974f c2974f2 = this.f11654f;
                if (c2974f2 != null) {
                    c2974f2.m16680a(c2940m);
                    this.f11654f.m15486a(str);
                    this.f11654f.mo13882a(view2, f2, f3, f4, f5, sparseArray2, z);
                }
                PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = this.f11653e;
                if (pAGBannerAdWrapperListener2 != null) {
                    pAGBannerAdWrapperListener2.onAdClicked(this, this.f11658j.mo16238M());
                }
                C3048z.m17620a(false);
                C3151e.m18175a(this.f11658j, 9);
                break;
            case 3:
                TTDislikeDialogAbstract tTDislikeDialogAbstract = this.f11652d;
                if (tTDislikeDialogAbstract != null) {
                    tTDislikeDialogAbstract.show();
                    break;
                } else {
                    C3056b c3056b = this.f11651c;
                    if (c3056b != null) {
                        c3056b.mo16980a();
                        break;
                    } else {
                        TTDelegateActivity.m13775a(this.f11658j, this.f11625C);
                        break;
                    }
                }
            case 4:
                FrameLayout frameLayout2 = this.f11659k;
                if (frameLayout2 != null) {
                    frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                AbstractC2944q abstractC2944q2 = this.f11658j;
                if (abstractC2944q2 == null || abstractC2944q2.mo16404q() != 1 || z) {
                    StringBuilder sb = new StringBuilder("Creativity....mAdType=");
                    sb.append(this.f11656h);
                    sb.append(",!mVideoPause=");
                    sb.append(!this.f11660l);
                    sb.append("，isAutoPlay=");
                    sb.append(C3164ac.m18293b(this.f11658j));
                    C2528l.m13477b("ClickCreativeListener", sb.toString());
                    if ("embeded_ad".equals(this.f11656h) && m16593w() && !this.f11660l && C3164ac.m18293b(this.f11658j)) {
                        C2528l.m13477b("ClickCreativeListener", "Creative....");
                        C2974f c2974f3 = this.f11654f;
                        if (c2974f3 != null) {
                            c2974f3.m16680a(c2940m);
                            this.f11654f.m15486a(str);
                            this.f11654f.mo13882a(view2, f2, f3, f4, f5, sparseArray2, z);
                        }
                    } else {
                        C2528l.m13477b("ClickCreativeListener", "normal....");
                        C2975g c2975g3 = this.f11671x;
                        if (c2975g3 != null) {
                            c2975g3.m16681a(c2940m);
                            this.f11671x.m15486a(str);
                            this.f11671x.mo13882a(view2, f2, f3, f4, f5, sparseArray2, z);
                        }
                    }
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener3 = this.f11653e;
                    if (pAGBannerAdWrapperListener3 != null) {
                        pAGBannerAdWrapperListener3.onAdClicked(this, this.f11658j.mo16238M());
                        break;
                    }
                }
                break;
            case 5:
                mo14751a(!this.f11664q);
                break;
            case 6:
                mo14749a();
                break;
            case 7:
                TTWebsiteActivity.m13959a(this.f11655g, this.f11658j, this.f11656h);
                break;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p240b.C2856a.a
    public long getVideoProgress() {
        VastBannerBackupView vastBannerBackupView = this.f11649ac;
        if (vastBannerBackupView != null) {
            return vastBannerBackupView.getVideoProgress();
        }
        return 0L;
    }

    /* renamed from: a */
    public static JSONObject m16581a(View view) {
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put(TtmlNode.LEFT, iArr[0]);
            jSONObject.put("top", iArr[1]);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: w */
    private boolean m16593w() {
        return AbstractC2944q.m16212c(this.f11658j);
    }

    private int getAdSlotType() {
        String str = this.f11656h;
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return 1;
            case "rewarded_video":
                return 7;
            case "open_ad":
                return 3;
            case "fullscreen_interstitial_ad":
                return 8;
            case "interaction":
                return 2;
            default:
                return 5;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m16592v();
        m16594x();
        C2528l.m13490e("webviewpool", "onAttachedToWindow+++");
        getViewTreeObserver().addOnScrollChangedListener(this.f11629G);
        C2922h.m15900b().m15913a(this.f11625C, this.f11626D);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        m16592v();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        C2528l.m13490e("webviewpool", "onFinishTemporaryDetach+++");
    }

    /* renamed from: x */
    private void m16594x() {
        List<InterfaceC2158j> list = this.f11636N;
        if (list == null) {
            return;
        }
        for (InterfaceC2158j interfaceC2158j : list) {
            if (interfaceC2158j != null) {
                interfaceC2158j.mo11415b();
            }
        }
    }

    /* renamed from: y */
    private void m16595y() {
        List<InterfaceC2158j> list = this.f11636N;
        if (list == null) {
            return;
        }
        for (InterfaceC2158j interfaceC2158j : list) {
            if (interfaceC2158j != null) {
                interfaceC2158j.mo11416c();
            }
        }
    }

    /* renamed from: k */
    public void m16601k() {
        C2984p c2984p = this.f11634L;
        if (c2984p == null || c2984p.mo11422e() == null) {
            return;
        }
        this.f11634L.mo11584f();
    }

    /* renamed from: l */
    public void m16602l() {
        try {
            C2970b c2970b = this.f11628F;
            if (c2970b != null) {
                c2970b.m16630b();
            }
            m16605o();
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            List<InterfaceC2158j> list = this.f11636N;
            if (list != null) {
                Iterator<InterfaceC2158j> it = list.iterator();
                while (it.hasNext()) {
                    it.next().mo11413a();
                }
            }
            C3151e.m18174a(this.f11658j);
            this.f11651c = null;
            this.f11652d = null;
            this.f11657i = null;
            this.f11658j = null;
            this.f11653e = null;
            this.f11654f = null;
            this.f11662n = null;
            this.f11671x = null;
        } catch (Throwable th) {
            C2528l.m13483c("NativeExpressView", "detach error", th);
        }
    }

    /* renamed from: m */
    public void m16603m() {
        try {
            FrameLayout frameLayout = this.f11659k;
            if (frameLayout == null || frameLayout.getParent() == null) {
                return;
            }
            removeView(this.f11659k);
        } catch (Throwable th) {
            C2528l.m13472a("NativeExpressView", "backupDestroy remove video container error", th);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.f11629G);
        C2922h.m15900b().m15925d(this.f11625C);
        m16595y();
        C2528l.m13490e("webviewpool", "onDetachedFromWindow===");
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        C2528l.m13490e("webviewpool", "onStartTemporaryDetach===");
    }

    /* renamed from: a */
    public void mo11545a(InterfaceC2152d<? extends View> interfaceC2152d, C2162n c2162n) {
        AbstractC2944q abstractC2944q;
        this.f11627E.set(true);
        this.f11670w = interfaceC2152d;
        if (this.f11641S != getWindowVisibility()) {
            m16598d(getWindowVisibility());
        }
        C2528l.m13473a("NativeExpressView", "render type is  ", Integer.valueOf(interfaceC2152d.mo11409c()));
        if (interfaceC2152d.mo11409c() == 3 && (abstractC2944q = this.f11658j) != null && abstractC2944q.mo16398o() == 1) {
            this.f11658j.mo16328b(0);
        }
        if (interfaceC2152d.mo11409c() == 2 || interfaceC2152d.mo11409c() == 0 || interfaceC2152d.mo11409c() == 3) {
            View mo11422e = interfaceC2152d.mo11422e();
            if (mo11422e.getParent() != null) {
                ((ViewGroup) mo11422e.getParent()).removeView(mo11422e);
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                arrayList.add(getChildAt(i2));
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (arrayList.get(i3) instanceof SSWebView) {
                    removeView((View) arrayList.get(i3));
                }
            }
            addView(interfaceC2152d.mo11422e());
        }
        AbstractC2944q abstractC2944q2 = this.f11658j;
        if (abstractC2944q2 != null) {
            C3095b.m17788a(abstractC2944q2.m16252a(), this.f11668u, this.f11656h, interfaceC2152d.mo11409c());
        }
        InterfaceC2157i interfaceC2157i = this.f11639Q;
        if (interfaceC2157i != null) {
            ((C2979k) interfaceC2157i).m16692i();
        }
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.f11653e;
        if (pAGBannerAdWrapperListener != null) {
            pAGBannerAdWrapperListener.onRenderSuccess(this, (float) c2162n.m11530d(), (float) c2162n.m11533e());
        }
        if (mo15296a(c2162n)) {
            C3151e.m18173a(this, this.f11658j, getDynamicShowType());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2163o
    /* renamed from: a_ */
    public void mo11546a_(int i2) {
        InterfaceC2157i interfaceC2157i = this.f11639Q;
        if (interfaceC2157i != null) {
            if (!this.f11646a) {
                interfaceC2157i.mo11439f();
            }
            this.f11639Q.mo11441g();
            ((C2979k) this.f11639Q).m16692i();
        }
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.f11653e;
        if (pAGBannerAdWrapperListener != null) {
            pAGBannerAdWrapperListener.onRenderFail(this, C2897g.m15677a(i2), i2);
        }
    }

    /* renamed from: n */
    public boolean m16604n() {
        InterfaceC2152d<? extends View> interfaceC2152d = this.f11670w;
        return interfaceC2152d != null && interfaceC2152d.mo11409c() == 1;
    }

    public int getDynamicShowType() {
        InterfaceC2152d<? extends View> interfaceC2152d = this.f11670w;
        if (interfaceC2152d != null) {
            return interfaceC2152d.mo11409c();
        }
        return 0;
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.f11673z).intValue();
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.f11623A).intValue();
    }

    public C3046x getJsObject() {
        C2984p c2984p = this.f11634L;
        if (c2984p != null) {
            return c2984p.m16722q();
        }
        return null;
    }

    /* renamed from: z */
    private boolean m16596z() {
        return TextUtils.equals(this.f11656h, "fullscreen_interstitial_ad") || TextUtils.equals(this.f11656h, "rewarded_video") || TextUtils.equals("open_ad", this.f11656h) || C2984p.m16708b(this.f11656h) || TextUtils.equals(this.f11656h, "embeded_ad");
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2219d
    /* renamed from: a */
    public void mo12046a(CharSequence charSequence, int i2, int i3, boolean z) {
        m16597b(Integer.parseInt(String.valueOf(charSequence)), i2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2219d
    public void setSoundMute(boolean z) {
        this.f11664q = z;
        C2150b c2150b = this.f11669v;
        if (c2150b == null || c2150b.m11417d() == null) {
            return;
        }
        this.f11669v.m11417d().setSoundMute(z);
    }

    /* renamed from: b */
    protected void m16597b(int i2, int i3) {
        int i4;
        if (TextUtils.equals(this.f11656h, "banner_ad")) {
            return;
        }
        int i5 = this.f11665r;
        int i6 = ((i3 < i5 || i5 < 0 || !(this.f11666s || TextUtils.equals(this.f11656h, "open_ad"))) && mo14755d() != 5) ? 0 : 1;
        if (i3 > this.f11665r) {
            i4 = 0;
        } else if (this.f11658j.mo16236K() != null) {
            i4 = (int) (Math.min(this.f11665r, this.f11658j.mo16236K().m10554f() * this.f11658j.mo16236K().m10577w()) - i3);
        } else {
            i4 = this.f11665r - i3;
        }
        C2150b c2150b = this.f11669v;
        if (c2150b == null || c2150b.m11417d() == null) {
            return;
        }
        this.f11669v.m11417d().mo12046a(String.valueOf(i2), i6, i4, false);
    }

    /* renamed from: o */
    public void m16605o() {
        AbstractC2944q abstractC2944q = this.f11658j;
        if (abstractC2944q == null || abstractC2944q.mo16321au() == null || this.f11658j.mo16321au().m15680a() == null) {
            return;
        }
        this.f11658j.mo16321au().m15680a().m15818e(getVideoProgress());
    }

    public void setVastVideoHelper(VastBannerBackupView vastBannerBackupView) {
        this.f11649ac = vastBannerBackupView;
    }

    /* renamed from: p */
    public boolean m16606p() {
        return this.f11627E.get();
    }
}
