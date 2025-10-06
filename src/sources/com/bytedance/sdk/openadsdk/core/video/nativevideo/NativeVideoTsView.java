package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C3047y;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2984p;
import com.bytedance.sdk.openadsdk.core.p246g.C2917f;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.C3029c;
import com.bytedance.sdk.openadsdk.core.video.p252a.C3010b;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3141a;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p221b.p225d.p226a.C2711a;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2726o;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3173h;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.ironsource.sdk.constants.C7198a;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class NativeVideoTsView extends PAGFrameLayout implements InterfaceC1930c.a, HandlerC2540x.a, C3029c.a {

    /* renamed from: u */
    private static final Integer f12064u = 0;

    /* renamed from: v */
    private static final Integer f12065v = 1;

    /* renamed from: A */
    private boolean f12066A;

    /* renamed from: B */
    private long f12067B;

    /* renamed from: C */
    private final boolean f12068C;

    /* renamed from: D */
    private final Handler f12069D;

    /* renamed from: E */
    private boolean f12070E;

    /* renamed from: F */
    private long f12071F;

    /* renamed from: G */
    private boolean f12072G;

    /* renamed from: H */
    private final String f12073H;

    /* renamed from: I */
    private View f12074I;

    /* renamed from: J */
    private InterfaceC1930c.c f12075J;

    /* renamed from: K */
    private ViewTreeObserver.OnGlobalLayoutListener f12076K;

    /* renamed from: L */
    private final AtomicBoolean f12077L;

    /* renamed from: M */
    private final Runnable f12078M;

    /* renamed from: N */
    private boolean f12079N;

    /* renamed from: O */
    private final AtomicBoolean f12080O;

    /* renamed from: P */
    private final ViewTreeObserver.OnScrollChangedListener f12081P;

    /* renamed from: a */
    protected final AbstractC2944q f12082a;

    /* renamed from: b */
    protected InterfaceC1930c f12083b;

    /* renamed from: c */
    protected FrameLayout f12084c;

    /* renamed from: d */
    protected boolean f12085d;

    /* renamed from: e */
    public boolean f12086e;

    /* renamed from: f */
    public C2729g f12087f;

    /* renamed from: g */
    protected RelativeLayout f12088g;

    /* renamed from: h */
    protected ImageView f12089h;

    /* renamed from: i */
    protected ImageView f12090i;

    /* renamed from: j */
    protected ImageView f12091j;

    /* renamed from: k */
    protected boolean f12092k;

    /* renamed from: l */
    protected String f12093l;

    /* renamed from: m */
    protected int f12094m;

    /* renamed from: n */
    boolean f12095n;

    /* renamed from: o */
    public InterfaceC3026b f12096o;

    /* renamed from: p */
    private final Context f12097p;

    /* renamed from: q */
    private ViewGroup f12098q;

    /* renamed from: r */
    private boolean f12099r;

    /* renamed from: s */
    private boolean f12100s;

    /* renamed from: t */
    private String f12101t;

    /* renamed from: w */
    private String f12102w;

    /* renamed from: x */
    private boolean f12103x;

    /* renamed from: y */
    private boolean f12104y;

    /* renamed from: z */
    private boolean f12105z;

    /* renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView$a */
    public interface InterfaceC3025a {
        /* renamed from: a */
        void mo14078a(View view, int i2);
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView$b */
    public interface InterfaceC3026b {
        /* renamed from: a */
        void mo14079a(boolean z, long j2, long j3, long j4, boolean z2);
    }

    public void setAdCreativeClickListener(InterfaceC3025a interfaceC3025a) {
        InterfaceC1930c interfaceC1930c = this.f12083b;
        if (interfaceC1930c != null) {
            ((C3029c) interfaceC1930c).m17346a(interfaceC3025a);
        }
    }

    public void setVideoPlayCallback(InterfaceC3028b interfaceC3028b) {
        InterfaceC1930c interfaceC1930c = this.f12083b;
        if (interfaceC1930c != null) {
            ((C3029c) interfaceC1930c).m17347a(interfaceC3028b);
        }
    }

    public void setControllerStatusCallBack(InterfaceC3026b interfaceC3026b) {
        this.f12096o = interfaceC3026b;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
    /* renamed from: a */
    public void mo10668a(long j2, int i2) {
        C2528l.m13477b("NativeVideoTsView", "onComplete() called with: totalPlayTime = [" + j2 + "], percent = [" + i2 + C7198a.i.f17669e);
        InterfaceC1930c.c cVar = this.f12075J;
        if (cVar != null) {
            cVar.mo10676f_();
        }
    }

    /* renamed from: d */
    private void m17204d() {
        mo10668a(0L, 0);
        this.f12075J = null;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
    /* renamed from: b */
    public void mo10670b(long j2, int i2) {
        C2528l.m13477b("NativeVideoTsView", "onError() called with: totalPlayTime = [" + j2 + "], percent = [" + i2 + C7198a.i.f17669e);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
    /* renamed from: a */
    public void mo10667a() {
        C2528l.m13473a("NativeVideoTsView", "embeded_ad", "onTimeOut、、、、、、、、");
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
    /* renamed from: a */
    public void mo10669a(long j2, long j3) {
        InterfaceC1930c.c cVar = this.f12075J;
        if (cVar != null) {
            cVar.mo10672a(j2, j3);
        }
    }

    public NativeVideoTsView(Context context, AbstractC2944q abstractC2944q, boolean z, C2729g c2729g) {
        this(context, abstractC2944q, z, "embeded_ad", false, false, c2729g);
    }

    public NativeVideoTsView(Context context, AbstractC2944q abstractC2944q, String str, boolean z, boolean z2, C2729g c2729g) {
        this(context, abstractC2944q, false, str, z, z2, c2729g);
    }

    public NativeVideoTsView(Context context, AbstractC2944q abstractC2944q, C2729g c2729g) {
        this(context, abstractC2944q, false, c2729g);
    }

    public NativeVideoTsView(Context context, AbstractC2944q abstractC2944q, boolean z, String str, boolean z2, boolean z3, C2729g c2729g) {
        super(context);
        this.f12099r = true;
        this.f12085d = true;
        this.f12100s = false;
        this.f12086e = false;
        this.f12103x = true;
        this.f12104y = false;
        this.f12105z = true;
        this.f12092k = true;
        this.f12093l = "embeded_ad";
        this.f12094m = 50;
        this.f12066A = true;
        this.f12068C = false;
        this.f12069D = new HandlerC2540x(C2926l.m15960b().getLooper(), this);
        this.f12072G = false;
        this.f12073H = Build.MODEL;
        this.f12095n = false;
        this.f12077L = new AtomicBoolean(false);
        this.f12078M = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.4
            @Override // java.lang.Runnable
            public void run() {
                NativeVideoTsView nativeVideoTsView = NativeVideoTsView.this;
                nativeVideoTsView.m17200a(nativeVideoTsView.f12070E, NativeVideoTsView.f12064u.intValue());
            }
        };
        this.f12079N = true;
        this.f12080O = new AtomicBoolean(false);
        this.f12081P = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.6
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                NativeVideoTsView.this.m17207q();
            }
        };
        try {
            if (abstractC2944q.mo16296aV()) {
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f12102w = CacheDirFactory.getICacheDir(0).mo10123b();
                } else {
                    this.f12102w = C3173h.m18425a();
                }
            }
        } catch (Throwable unused) {
        }
        if (c2729g != null) {
            this.f12087f = c2729g;
        }
        this.f12093l = str;
        this.f12097p = context;
        this.f12082a = abstractC2944q;
        this.f12100s = z;
        setContentDescription("NativeVideoTsView");
        this.f12104y = z2;
        this.f12105z = z3;
        mo16567b();
        m17205e();
    }

    /* renamed from: b */
    protected void mo16567b() {
        AbstractC2944q abstractC2944q = this.f12082a;
        if (abstractC2944q == null) {
            return;
        }
        int mo16300aZ = abstractC2944q.mo16300aZ();
        int mo16875b = C2985o.m16727d().mo16875b(mo16300aZ);
        int m13509c = C2531o.m13509c(C2985o.m16723a());
        if (mo16875b == 1) {
            this.f12099r = C3164ac.m18302d(m13509c);
        } else if (mo16875b == 2) {
            this.f12099r = C3164ac.m18306e(m13509c) || C3164ac.m18302d(m13509c) || C3164ac.m18309f(m13509c);
        } else if (mo16875b == 3) {
            this.f12099r = false;
        } else if (mo16875b == 4) {
            this.f12095n = true;
        } else if (mo16875b == 5) {
            this.f12099r = C3164ac.m18302d(m13509c) || C3164ac.m18309f(m13509c);
        }
        if (!this.f12100s) {
            if (!this.f12086e || !C2984p.m16708b(this.f12093l)) {
                this.f12085d = C2985o.m16727d().mo16881c(String.valueOf(mo16300aZ));
            }
        } else {
            this.f12085d = false;
        }
        if ("open_ad".equals(this.f12093l)) {
            this.f12099r = true;
            this.f12085d = true;
        }
        InterfaceC1930c interfaceC1930c = this.f12083b;
        if (interfaceC1930c != null) {
            interfaceC1930c.mo10652d(this.f12099r);
        }
        this.f12086e = true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        InterfaceC3026b interfaceC3026b;
        InterfaceC1930c interfaceC1930c;
        if (!this.f12100s && (interfaceC3026b = this.f12096o) != null && (interfaceC1930c = this.f12083b) != null) {
            interfaceC3026b.mo14079a(interfaceC1930c.mo10664o(), this.f12083b.mo10657h(), this.f12083b.mo10658i(), this.f12083b.mo10653e(), this.f12099r);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* renamed from: a */
    private View m17194a(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        new FrameLayout.LayoutParams(-1, -1).gravity = 17;
        frameLayout.setVisibility(8);
        this.f12098q = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams);
        frameLayout.addView(frameLayout2);
        this.f12084c = frameLayout2;
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(view);
        this.f12074I = view;
        return frameLayout;
    }

    /* renamed from: b */
    private RelativeLayout m17202b(Context context) {
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        pAGRelativeLayout.setVisibility(8);
        PAGImageView pAGImageView = new PAGImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        pAGImageView.setLayoutParams(layoutParams);
        pAGImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f12089h = pAGImageView;
        PAGImageView pAGImageView2 = new PAGImageView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        pAGImageView2.setLayoutParams(layoutParams2);
        pAGImageView2.setVisibility(8);
        pAGImageView2.setBackground(C2535s.m13528c(context, "tt_new_play_video"));
        this.f12091j = pAGImageView2;
        pAGRelativeLayout.addView(pAGImageView);
        pAGRelativeLayout.addView(pAGImageView2);
        return pAGRelativeLayout;
    }

    /* renamed from: e */
    private void m17205e() {
        addView(m17194a(this.f12097p));
        m17208r();
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                NativeVideoTsView.this.m17207q();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                NativeVideoTsView.this.m17207q();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m17207q() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Handler handler = this.f12069D;
        if (handler == null || elapsedRealtime - this.f12071F <= 500) {
            return;
        }
        this.f12071F = elapsedRealtime;
        handler.sendEmptyMessageDelayed(1, 500L);
    }

    public void setVideoAdClickListenerTTNativeAd(PAGNativeAd pAGNativeAd) {
        InterfaceC1930c interfaceC1930c = this.f12083b;
        if (interfaceC1930c != null) {
            ((C3029c) interfaceC1930c).m17345a(pAGNativeAd);
        }
    }

    /* renamed from: g */
    public void m17222g() {
        View view;
        if (this.f12097p == null || (view = this.f12074I) == null || view.getParent() == null || this.f12082a == null || this.f12088g != null) {
            return;
        }
        ViewParent parent = this.f12074I.getParent();
        RelativeLayout m17202b = m17202b(this.f12097p);
        if (parent != null && (parent instanceof ViewGroup)) {
            m17196a(m17202b, (ViewGroup) parent, this.f12074I);
        }
        this.f12088g = m17202b;
        if (this.f12092k) {
            C3165ad.m18358a((View) this.f12091j, 0);
        }
        if (this.f12082a.mo16236K() != null && this.f12082a.mo16236K().m10563j() != null) {
            C3105c.m17819a().m17823a(this.f12082a.mo16236K().m10563j(), this.f12082a.mo16236K().m10545c(), this.f12082a.mo16236K().m10542b(), this.f12089h, this.f12082a);
        }
        ImageView imageView = this.f12091j;
        if (imageView != null) {
            imageView.setClickable(true);
            this.f12091j.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    NativeVideoTsView.this.mo16568c();
                }
            });
        }
    }

    /* renamed from: a */
    private void m17196a(View view, ViewGroup viewGroup, View view2) {
        int indexOfChild = viewGroup.indexOfChild(view2);
        viewGroup.removeViewInLayout(view2);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, indexOfChild);
        }
    }

    /* renamed from: r */
    private void m17208r() {
        this.f12083b = new C3029c(this.f12097p, this.f12084c, this.f12082a, this.f12093l, !m17192E(), this.f12104y, this.f12105z, this.f12087f);
        m17209s();
        if (this.f12076K == null) {
            this.f12076K = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (NativeVideoTsView.this.f12098q == null || NativeVideoTsView.this.f12098q.getViewTreeObserver() == null || NativeVideoTsView.this.f12083b == null) {
                        return;
                    }
                    ((C3029c) NativeVideoTsView.this.f12083b).m17344a(NativeVideoTsView.this.f12098q.getWidth(), NativeVideoTsView.this.f12098q.getHeight());
                    NativeVideoTsView.this.f12098q.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    NativeVideoTsView.this.f12076K = null;
                }
            };
            this.f12098q.getViewTreeObserver().addOnGlobalLayoutListener(this.f12076K);
        }
    }

    public void setVideoAdLoadListener(InterfaceC1930c.d dVar) {
        InterfaceC1930c interfaceC1930c = this.f12083b;
        if (interfaceC1930c != null) {
            interfaceC1930c.mo10639a(dVar);
        }
    }

    /* renamed from: a */
    public boolean m17219a(long j2, boolean z, boolean z2) {
        boolean z3 = false;
        this.f12098q.setVisibility(0);
        this.f12067B = j2;
        if (!m17192E()) {
            return true;
        }
        this.f12083b.mo10641a(false);
        AbstractC2944q abstractC2944q = this.f12082a;
        if (abstractC2944q != null && abstractC2944q.mo16236K() != null) {
            C3010b m16205a = AbstractC2944q.m16205a(CacheDirFactory.getICacheDir(this.f12082a.mo16285aK()).mo10124c(), this.f12082a);
            m16205a.m10586b(this.f12082a.mo16250Y());
            m16205a.m10579a(this.f12098q.getWidth());
            m16205a.m10585b(this.f12098q.getHeight());
            m16205a.m10589c(this.f12082a.mo16303ac());
            m16205a.m10580a(j2);
            m16205a.m10583a(m17224i());
            m17197a(m16205a);
            if (z2) {
                this.f12083b.mo10646b(m16205a);
                return true;
            }
            z3 = this.f12083b.mo10643a(m16205a);
        }
        if (((j2 > 0 && !z && !z2) || (j2 > 0 && z)) && this.f12083b != null) {
            C2726o.a aVar = new C2726o.a();
            aVar.m14353a(this.f12083b.mo10653e());
            aVar.m14361c(this.f12083b.mo10657h());
            aVar.m14358b(this.f12083b.mo10655f());
            C2711a.m14295b(this.f12083b.mo10662m(), aVar);
        }
        return z3;
    }

    /* renamed from: s */
    private void m17209s() {
        InterfaceC1930c interfaceC1930c = this.f12083b;
        if (interfaceC1930c == null) {
            return;
        }
        interfaceC1930c.mo10652d(this.f12099r);
        ((C3029c) this.f12083b).m17348a((C3029c.a) this);
        this.f12083b.mo10637a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m17210t();
        getViewTreeObserver().addOnScrollChangedListener(this.f12081P);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        m17210t();
    }

    /* renamed from: t */
    private void m17210t() {
        InterfaceC1930c interfaceC1930c = this.f12083b;
        if (interfaceC1930c == null) {
            m17208r();
        } else if ((interfaceC1930c instanceof C3029c) && !m17192E()) {
            ((C3029c) this.f12083b).m17352r();
        }
        if (this.f12083b == null || !this.f12077L.get()) {
            return;
        }
        this.f12077L.set(false);
        mo16567b();
        if (m17223h()) {
            C3165ad.m18358a((View) this.f12088g, 8);
            ImageView imageView = this.f12090i;
            if (imageView != null) {
                C3165ad.m18358a((View) imageView, 8);
            }
            AbstractC2944q abstractC2944q = this.f12082a;
            if (abstractC2944q != null && abstractC2944q.mo16236K() != null) {
                C3010b m16205a = AbstractC2944q.m16205a(CacheDirFactory.getICacheDir(this.f12082a.mo16285aK()).mo10124c(), this.f12082a);
                m16205a.m10586b(this.f12082a.mo16250Y());
                m16205a.m10579a(this.f12098q.getWidth());
                m16205a.m10585b(this.f12098q.getHeight());
                m16205a.m10589c(this.f12082a.mo16303ac());
                m16205a.m10580a(0L);
                m16205a.m10583a(m17224i());
                m17197a(m16205a);
                this.f12083b.mo10643a(m16205a);
                this.f12083b.mo10650c(false);
                return;
            }
            C2528l.m13490e("NativeVideoTsView", "attachTask materialMeta.getVideo() is null !!");
            return;
        }
        if (this.f12083b.mo10664o()) {
            C2528l.m13477b("NativeVideoTsView", "attachTask-mNativeVideoController.isPlayComplete()=" + this.f12083b.mo10664o());
            m17220b(true);
            return;
        }
        C2528l.m13482c("NativeVideoTsView", "attachTask.......mRlImgCover.....VISIBLE");
        m17222g();
        C3165ad.m18358a((View) this.f12088g, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m17211u();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnScrollChangedListener(this.f12081P);
        }
        ViewGroup viewGroup = this.f12098q;
        if (viewGroup == null || this.f12076K == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver2 = viewGroup.getViewTreeObserver();
        if (viewTreeObserver2.isAlive()) {
            viewTreeObserver2.removeOnGlobalLayoutListener(this.f12076K);
            this.f12076K = null;
        }
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        m17211u();
    }

    /* renamed from: u */
    private void m17211u() {
        this.f12096o = null;
        if ((this.f12083b instanceof C3029c) && !m17192E()) {
            ((C3029c) this.f12083b).m17341F();
        }
        m17225j();
        mo16566a(false);
        m17212v();
    }

    /* renamed from: v */
    private void m17212v() {
        if (!this.f12077L.get()) {
            this.f12077L.set(true);
            InterfaceC1930c interfaceC1930c = this.f12083b;
            if (interfaceC1930c != null) {
                interfaceC1930c.mo10642a(true, 3);
            }
        }
        this.f12080O.set(false);
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        if (i2 == 4 || i2 == 8) {
            m17212v();
        }
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC2540x.a
    /* renamed from: a */
    public void mo10470a(Message message) {
        if (message.what == 1) {
            m17213w();
        }
    }

    /* renamed from: w */
    private void m17213w() {
        this.f12070E = m17226k();
        C3162aa.m18253a(this.f12078M);
    }

    /* renamed from: x */
    private boolean m17214x() {
        AbstractC2944q abstractC2944q = this.f12082a;
        if (abstractC2944q == null) {
            return false;
        }
        return abstractC2944q.mo16339bf();
    }

    /* renamed from: y */
    private boolean m17215y() {
        if (m17192E() || !m17214x()) {
            return false;
        }
        return C3141a.m18109a("sp_multi_native_video_data", "key_video_is_from_detail_page", false) || C3141a.m18109a("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
    }

    /* renamed from: z */
    private void m17216z() {
        if (m17192E() || !m17214x()) {
            return;
        }
        C3141a.m18102a("sp_multi_native_video_data", "key_video_isfromvideodetailpage", (Boolean) false);
        C3141a.m18102a("sp_multi_native_video_data", "key_video_is_from_detail_page", (Boolean) false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17200a(boolean z, int i2) {
        if (this.f12082a == null || this.f12083b == null) {
            return;
        }
        boolean m17215y = m17215y();
        m17216z();
        if (m17215y && this.f12083b.mo10664o()) {
            C2528l.m13477b("NativeVideoTsView", "changeVideoStatus---isFromDetailPage()=" + m17215y + "，mNativeVideoController.isPlayComplete()=" + this.f12083b.mo10664o());
            m17220b(true);
            m17204d();
            return;
        }
        if (z && this.f12103x && !this.f12083b.mo10664o() && !this.f12083b.mo10660k()) {
            if (this.f12083b.mo10661l() != null && this.f12083b.mo10661l().mo10484g()) {
                if (this.f12099r || i2 == 1) {
                    InterfaceC1930c interfaceC1930c = this.f12083b;
                    if (interfaceC1930c != null) {
                        setIsQuiet(interfaceC1930c.mo10663n());
                    }
                    if ("ALP-AL00".equals(this.f12073H)) {
                        this.f12083b.mo10644b();
                    } else {
                        if (!C2922h.m15900b().m15939o()) {
                            m17215y = true;
                        }
                        ((C3029c) this.f12083b).m17351h(m17215y);
                    }
                    mo16566a(false);
                    InterfaceC1930c.c cVar = this.f12075J;
                    if (cVar != null) {
                        cVar.mo10675e_();
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.f12099r && this.f12083b.mo10661l() == null) {
                if (!this.f12077L.get()) {
                    this.f12077L.set(true);
                }
                this.f12080O.set(false);
                m17210t();
                return;
            }
            return;
        }
        if (this.f12083b.mo10661l() == null || !this.f12083b.mo10661l().mo10483f()) {
            return;
        }
        this.f12083b.mo10635a();
        mo16566a(true);
        InterfaceC1930c.c cVar2 = this.f12075J;
        if (cVar2 != null) {
            cVar2.mo10674d_();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        InterfaceC1930c interfaceC1930c;
        InterfaceC1930c interfaceC1930c2;
        InterfaceC1930c interfaceC1930c3;
        InterfaceC1930c interfaceC1930c4;
        if (!"open_ad".equals(this.f12093l)) {
            this.f12103x = z;
            super.onWindowFocusChanged(z);
            m17189B();
            if (m17215y() && (interfaceC1930c4 = this.f12083b) != null && interfaceC1930c4.mo10664o()) {
                m17216z();
                C3165ad.m18358a((View) this.f12088g, 8);
                m17220b(true);
                m17204d();
                return;
            }
            mo16567b();
            if (m17192E() || !m17223h() || (interfaceC1930c2 = this.f12083b) == null || interfaceC1930c2.mo10660k()) {
                if (m17223h()) {
                    return;
                }
                if (!z && (interfaceC1930c = this.f12083b) != null && interfaceC1930c.mo10661l() != null && this.f12083b.mo10661l().mo10483f()) {
                    m17188A();
                    m17200a(false, f12064u.intValue());
                    return;
                } else {
                    if (z) {
                        this.f12069D.obtainMessage(1).sendToTarget();
                        return;
                    }
                    return;
                }
            }
            if (this.f12069D != null) {
                if (z && (interfaceC1930c3 = this.f12083b) != null && !interfaceC1930c3.mo10664o()) {
                    this.f12069D.obtainMessage(1).sendToTarget();
                    return;
                } else {
                    m17188A();
                    m17200a(false, f12064u.intValue());
                    return;
                }
            }
            return;
        }
        m17188A();
    }

    /* renamed from: A */
    private void m17188A() {
        this.f12069D.removeMessages(1);
        C2926l.m15961c().removeCallbacks(this.f12078M);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i2) {
        InterfaceC1930c interfaceC1930c;
        AbstractC2944q abstractC2944q;
        InterfaceC1930c interfaceC1930c2;
        InterfaceC1930c interfaceC1930c3;
        super.onWindowVisibilityChanged(i2);
        m17189B();
        if (this.f12079N) {
            this.f12079N = i2 == 0;
        }
        if (m17215y() && (interfaceC1930c3 = this.f12083b) != null && interfaceC1930c3.mo10664o()) {
            m17216z();
            C3165ad.m18358a((View) this.f12088g, 8);
            m17220b(true);
            m17204d();
            return;
        }
        mo16567b();
        if (m17192E() || !m17223h() || (interfaceC1930c = this.f12083b) == null || interfaceC1930c.mo10660k() || (abstractC2944q = this.f12082a) == null) {
            return;
        }
        if (this.f12066A && abstractC2944q.mo16236K() != null) {
            this.f12082a.mo16236K();
            C3010b m16205a = AbstractC2944q.m16205a(CacheDirFactory.getICacheDir(this.f12082a.mo16285aK()).mo10124c(), this.f12082a);
            m16205a.m10586b(this.f12082a.mo16250Y());
            m16205a.m10579a(this.f12098q.getWidth());
            m16205a.m10585b(this.f12098q.getHeight());
            m16205a.m10589c(this.f12082a.mo16303ac());
            m16205a.m10580a(this.f12067B);
            m16205a.m10583a(m17224i());
            m17197a(m16205a);
            this.f12083b.mo10643a(m16205a);
            this.f12066A = false;
            C3165ad.m18358a((View) this.f12088g, 8);
        } else {
            C2528l.m13490e("NativeVideoTsView", "attachTask materialMeta.getVideo() is null !!");
        }
        if (i2 != 0 || this.f12069D == null || (interfaceC1930c2 = this.f12083b) == null || interfaceC1930c2.mo10664o()) {
            return;
        }
        this.f12069D.obtainMessage(1).sendToTarget();
    }

    /* renamed from: B */
    private void m17189B() {
        boolean z = false;
        if (this.f12083b == null || m17192E() || (m17214x() && !C3141a.m18109a("sp_multi_native_video_data", "key_video_is_update_flag", false))) {
            return;
        }
        long mo10657h = this.f12083b.mo10657h() + this.f12083b.mo10655f();
        long mo10657h2 = this.f12083b.mo10657h();
        long j2 = 0;
        if (m17214x()) {
            boolean m18109a = C3141a.m18109a("sp_multi_native_video_data", "key_native_video_complete", false);
            j2 = C3141a.m18098a("sp_multi_native_video_data", "key_video_current_play_position", 0L);
            mo10657h = C3141a.m18098a("sp_multi_native_video_data", "key_video_total_play_duration", this.f12083b.mo10657h() + this.f12083b.mo10655f());
            mo10657h2 = C3141a.m18098a("sp_multi_native_video_data", "key_video_duration", this.f12083b.mo10657h());
            C3141a.m18102a("sp_multi_native_video_data", "key_video_is_update_flag", (Boolean) false);
            this.f12083b.mo10650c(m18109a);
            this.f12083b.mo10636a(j2);
            this.f12083b.mo10645b(mo10657h);
            this.f12083b.mo10649c(mo10657h2);
            z = m18109a;
        }
        C2528l.m13490e("MultiProcess", "onResumeFeedNativeVideoControllerData-isComplete=" + z + ",position=" + j2 + ",totalPlayDuration=" + mo10657h + ",duration=" + mo10657h2);
    }

    public InterfaceC1930c getNativeVideoController() {
        return this.f12083b;
    }

    /* renamed from: h */
    public boolean m17223h() {
        return this.f12099r;
    }

    public void setIsAutoPlay(boolean z) {
        if (this.f12072G) {
            return;
        }
        int mo16875b = C2985o.m16727d().mo16875b(this.f12082a.mo16300aZ());
        if (z && mo16875b != 4 && (!C2531o.m13511e(this.f12097p) ? !(!C2531o.m13512f(this.f12097p) ? C2531o.m13510d(this.f12097p) : m17190C() || m17191D()) : !m17190C())) {
            z = false;
        }
        this.f12099r = z;
        InterfaceC1930c interfaceC1930c = this.f12083b;
        if (interfaceC1930c != null) {
            interfaceC1930c.mo10652d(z);
        }
        if (!this.f12099r) {
            m17222g();
            RelativeLayout relativeLayout = this.f12088g;
            if (relativeLayout != null) {
                C3165ad.m18358a((View) relativeLayout, 0);
                AbstractC2944q abstractC2944q = this.f12082a;
                if (abstractC2944q != null && abstractC2944q.mo16236K() != null) {
                    C3105c.m17819a().m17823a(this.f12082a.mo16236K().m10563j(), this.f12082a.mo16236K().m10545c(), this.f12082a.mo16236K().m10542b(), this.f12089h, this.f12082a);
                }
            }
        } else {
            C3165ad.m18358a((View) this.f12088g, 8);
        }
        this.f12072G = true;
    }

    /* renamed from: C */
    private boolean m17190C() {
        return 2 == C2985o.m16727d().mo16875b(this.f12082a.mo16300aZ());
    }

    /* renamed from: D */
    private boolean m17191D() {
        return 5 == C2985o.m16727d().mo16875b(this.f12082a.mo16300aZ());
    }

    /* renamed from: i */
    public boolean m17224i() {
        return this.f12085d;
    }

    public void setIsQuiet(boolean z) {
        this.f12085d = z;
        InterfaceC1930c interfaceC1930c = this.f12083b;
        if (interfaceC1930c != null) {
            interfaceC1930c.mo10647b(z);
        }
    }

    /* renamed from: E */
    private boolean m17192E() {
        return this.f12100s;
    }

    public void setVideoAdInteractionListener(InterfaceC1930c.c cVar) {
        this.f12075J = cVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3029c.a
    /* renamed from: f */
    public void mo17221f() {
        InterfaceC1930c.c cVar = this.f12075J;
        if (cVar != null) {
            cVar.mo10673a_();
        }
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z) {
        this.f12092k = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3029c.a
    /* renamed from: a */
    public void mo17218a(int i2) {
        mo16567b();
    }

    /* renamed from: c */
    protected void mo16568c() {
        if (m17227l()) {
            return;
        }
        m17229n();
    }

    /* renamed from: a */
    protected void mo16566a(boolean z) {
        if (this.f12090i == null) {
            this.f12090i = new ImageView(getContext());
            if (C2922h.m15900b().m15940p() != null) {
                this.f12090i.setImageBitmap(C2922h.m15900b().m15940p());
            } else {
                this.f12090i.setImageResource(C2535s.m13529d(C2985o.m16723a(), "tt_new_play_video"));
            }
            this.f12090i.setScaleType(ImageView.ScaleType.FIT_XY);
            int m18372b = C3165ad.m18372b(getContext(), this.f12094m);
            int m18372b2 = C3165ad.m18372b(getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(m18372b, m18372b);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = m18372b2;
            layoutParams.bottomMargin = m18372b2;
            this.f12098q.addView(this.f12090i, layoutParams);
            this.f12090i.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NativeVideoTsView.this.m17229n();
                }
            });
        }
        if (z) {
            this.f12090i.setVisibility(0);
        } else {
            this.f12090i.setVisibility(8);
        }
    }

    /* renamed from: b */
    public void m17220b(boolean z) {
        InterfaceC1930c interfaceC1930c = this.f12083b;
        if (interfaceC1930c != null) {
            interfaceC1930c.mo10650c(z);
            InterfaceC1929b mo10662m = this.f12083b.mo10662m();
            if (mo10662m != null) {
                mo10662m.mo10633b();
                View mo10634c = mo10662m.mo10634c();
                if (mo10634c != null) {
                    if (mo10634c.getParent() != null) {
                        ((ViewGroup) mo10634c.getParent()).removeView(mo10634c);
                    }
                    mo10634c.setVisibility(0);
                    addView(mo10634c);
                    mo10662m.mo10631a(this.f12082a, new WeakReference<>(this.f12097p), false);
                }
            }
        }
    }

    /* renamed from: j */
    public void m17225j() {
        InterfaceC1929b mo10662m;
        InterfaceC1930c interfaceC1930c = this.f12083b;
        if (interfaceC1930c == null || (mo10662m = interfaceC1930c.mo10662m()) == null) {
            return;
        }
        mo10662m.mo10629a();
        View mo10634c = mo10662m.mo10634c();
        if (mo10634c != null) {
            mo10634c.setVisibility(8);
            if (mo10634c.getParent() != null) {
                ((ViewGroup) mo10634c.getParent()).removeView(mo10634c);
            }
        }
    }

    /* renamed from: F */
    private void m17193F() {
        C3165ad.m18391e(this.f12090i);
        C3165ad.m18391e(this.f12088g);
    }

    public void setVideoCacheUrl(String str) {
        this.f12101t = str;
    }

    /* renamed from: k */
    boolean m17226k() {
        return C3047y.m17611a(this, 50, C2984p.m16708b(this.f12093l) ? 1 : 5);
    }

    /* renamed from: l */
    public boolean m17227l() {
        boolean z = false;
        if (C2531o.m13509c(C2985o.m16723a()) == 0) {
            return false;
        }
        if (this.f12083b.mo10661l() != null && this.f12083b.mo10661l().mo10483f()) {
            m17200a(false, f12064u.intValue());
            Handler handler = this.f12069D;
            z = true;
            if (handler != null) {
                handler.removeMessages(1);
            }
        }
        return z;
    }

    /* renamed from: m */
    public void m17228m() {
        if (getNativeVideoController() == null || !(getNativeVideoController() instanceof C3029c)) {
            return;
        }
        C3029c c3029c = (C3029c) getNativeVideoController();
        c3029c.mo10619a(c3029c.mo10662m(), this);
    }

    /* renamed from: n */
    public void m17229n() {
        if (C2531o.m13509c(C2985o.m16723a()) != 0 && m17226k()) {
            if (this.f12083b.mo10661l() != null && this.f12083b.mo10661l().mo10484g()) {
                m17200a(true, f12065v.intValue());
                mo16567b();
                Handler handler = this.f12069D;
                if (handler != null) {
                    handler.sendEmptyMessageDelayed(1, 500L);
                    return;
                }
                return;
            }
            if (m17223h() || this.f12080O.get()) {
                return;
            }
            this.f12080O.set(true);
            m17193F();
            AbstractC2944q abstractC2944q = this.f12082a;
            if (abstractC2944q != null && abstractC2944q.mo16236K() != null) {
                m17193F();
                this.f12082a.mo16236K();
                C3010b m16205a = AbstractC2944q.m16205a(CacheDirFactory.getICacheDir(this.f12082a.mo16285aK()).mo10124c(), this.f12082a);
                m16205a.m10586b(this.f12082a.mo16250Y());
                m16205a.m10579a(this.f12098q.getWidth());
                m16205a.m10585b(this.f12098q.getHeight());
                m16205a.m10589c(this.f12082a.mo16303ac());
                m16205a.m10580a(this.f12067B);
                m16205a.m10583a(m17224i());
                m16205a.m10581a(CacheDirFactory.getICacheDir(this.f12082a.mo16285aK()).mo10124c());
                m17197a(m16205a);
                this.f12083b.mo10643a(m16205a);
            }
            Handler handler2 = this.f12069D;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(1, 500L);
            }
            mo16566a(false);
        }
    }

    public double getCurrentPlayTime() {
        if (this.f12083b != null) {
            return (r0.mo10653e() * 1.0d) / 1000.0d;
        }
        return 0.0d;
    }

    /* renamed from: o */
    public void m17230o() {
        AbstractC2944q abstractC2944q = this.f12082a;
        if (abstractC2944q == null || abstractC2944q.mo16321au() == null) {
            return;
        }
        this.f12082a.mo16321au().m15708o();
        this.f12082a.mo16321au().m15680a().m15818e(this.f12067B);
    }

    /* renamed from: a */
    public C2917f m17217a(List<Pair<View, FriendlyObstructionPurpose>> list) {
        InterfaceC1930c interfaceC1930c = this.f12083b;
        if (interfaceC1930c instanceof C3029c) {
            return ((C3029c) interfaceC1930c).m17343a(this, list);
        }
        return null;
    }

    /* renamed from: a */
    private void m17197a(C1927c c1927c) {
        try {
            if (this.f12082a.mo16296aV()) {
                c1927c.m10581a(this.f12102w);
            }
        } catch (Throwable unused) {
        }
    }
}
