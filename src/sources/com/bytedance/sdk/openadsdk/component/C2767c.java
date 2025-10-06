package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.C2521e;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.C2775f;
import com.bytedance.sdk.openadsdk.component.p229a.C2763a;
import com.bytedance.sdk.openadsdk.component.p229a.C2764b;
import com.bytedance.sdk.openadsdk.component.p235g.C2779a;
import com.bytedance.sdk.openadsdk.component.p236h.C2780a;
import com.bytedance.sdk.openadsdk.component.p236h.C2782c;
import com.bytedance.sdk.openadsdk.component.view.ButtonFlash;
import com.bytedance.sdk.openadsdk.component.view.C2847a;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenBaseLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenHtmlLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenIconOnlyLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenOneLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenThreeLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenTwoLayout;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.core.p240b.C2857b;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.p268k.C3100a;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.p268k.p269a.C3102b;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3175j;
import java.lang.ref.WeakReference;

/* compiled from: AppOpenAdNativeManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.c */
/* loaded from: classes2.dex */
public class C2767c {

    /* renamed from: w */
    private static String f9932w = "Skip";

    /* renamed from: a */
    protected final Activity f9933a;

    /* renamed from: b */
    protected final AbstractC2944q f9934b;

    /* renamed from: c */
    protected final boolean f9935c;

    /* renamed from: d */
    protected final FrameLayout f9936d;

    /* renamed from: e */
    protected final C2762a f9937e;

    /* renamed from: f */
    protected final int f9938f;

    /* renamed from: g */
    protected int f9939g;

    /* renamed from: h */
    protected FrameLayout f9940h;

    /* renamed from: i */
    protected final C2780a f9941i;

    /* renamed from: j */
    private RelativeLayout f9942j;

    /* renamed from: k */
    private ImageView f9943k;

    /* renamed from: l */
    private PAGLogoView f9944l;

    /* renamed from: m */
    private ButtonFlash f9945m;

    /* renamed from: n */
    private ImageView f9946n;

    /* renamed from: o */
    private TTRoundRectImageView f9947o;

    /* renamed from: p */
    private PAGTextView f9948p;

    /* renamed from: q */
    private PAGTextView f9949q;

    /* renamed from: r */
    private float f9950r;

    /* renamed from: s */
    private float f9951s;

    /* renamed from: u */
    private TextView f9953u;

    /* renamed from: v */
    private TextView f9954v;

    /* renamed from: y */
    private boolean f9956y;

    /* renamed from: z */
    private C2782c f9957z;

    /* renamed from: t */
    private final C2847a f9952t = new C2847a();

    /* renamed from: x */
    private boolean f9955x = false;

    /* renamed from: d */
    public int mo14577d() {
        return -1;
    }

    public C2767c(Activity activity, AbstractC2944q abstractC2944q, FrameLayout frameLayout, C2762a c2762a, int i2, boolean z, C2780a c2780a) {
        this.f9933a = activity;
        this.f9934b = abstractC2944q;
        this.f9936d = frameLayout;
        this.f9939g = i2;
        this.f9935c = z;
        this.f9937e = c2762a;
        this.f9938f = abstractC2944q.mo16300aZ();
        this.f9941i = c2780a;
    }

    /* renamed from: a */
    public void mo14574a(ViewGroup viewGroup) {
        try {
            f9932w = C2535s.m13523a(C2985o.m16723a(), "tt_txt_skip");
        } catch (Throwable th) {
            C2528l.m13490e("AppOpenAdNativeManager", th.getMessage());
        }
        PAGAppOpenBaseLayout pAGAppOpenTwoLayout = new PAGAppOpenTwoLayout(this.f9933a);
        int mo16389l = this.f9934b.mo16389l();
        C2528l.m13477b("AppOpenAdNativeManager", "attachExpressView: splashLayoutId=" + mo16389l);
        if (this.f9934b.mo16351br()) {
            pAGAppOpenTwoLayout = new PAGAppOpenIconOnlyLayout(this.f9933a);
        } else if (mo16389l == 1) {
            pAGAppOpenTwoLayout = new PAGAppOpenOneLayout(this.f9933a);
        } else if (mo16389l == 3) {
            pAGAppOpenTwoLayout = new PAGAppOpenThreeLayout(this.f9933a);
        } else if (mo16389l == 4) {
            pAGAppOpenTwoLayout = new PAGAppOpenHtmlLayout(this.f9933a, this.f9934b);
        }
        if (this.f9934b.mo16389l() == 3 && this.f9939g != 2) {
            this.f9939g = 2;
            this.f9937e.mo13740f();
        }
        this.f9942j = pAGAppOpenTwoLayout;
        viewGroup.addView(pAGAppOpenTwoLayout);
        this.f9946n = pAGAppOpenTwoLayout.getBackImage();
        this.f9940h = pAGAppOpenTwoLayout.getVideoContainer();
        this.f9943k = pAGAppOpenTwoLayout.getImageView();
        this.f9945m = pAGAppOpenTwoLayout.getClickButton();
        this.f9944l = pAGAppOpenTwoLayout.getAdLogo();
        if (this.f9934b.mo16351br()) {
            this.f9947o = pAGAppOpenTwoLayout.getIconOnlyView();
            this.f9948p = pAGAppOpenTwoLayout.getTitle();
            this.f9949q = pAGAppOpenTwoLayout.getContent();
        }
        if (pAGAppOpenTwoLayout.getDspAdChoice() != null) {
            pAGAppOpenTwoLayout.getDspAdChoice().m17417a(14, this.f9934b);
        }
        if (!this.f9934b.mo16322av()) {
            this.f9952t.m15413a(pAGAppOpenTwoLayout, this.f9934b, this.f9951s, this.f9950r, this.f9935c);
        }
        this.f9953u = pAGAppOpenTwoLayout.getTopDisLike();
        this.f9954v = pAGAppOpenTwoLayout.getTopSkip();
        if (pAGAppOpenTwoLayout instanceof PAGAppOpenHtmlLayout) {
            ((PAGAppOpenHtmlLayout) pAGAppOpenTwoLayout).setRenderListener(new PAGAppOpenHtmlLayout.InterfaceC2846a() { // from class: com.bytedance.sdk.openadsdk.component.c.1
                @Override // com.bytedance.sdk.openadsdk.component.view.PAGAppOpenHtmlLayout.InterfaceC2846a
                /* renamed from: a */
                public void mo14596a() {
                }

                @Override // com.bytedance.sdk.openadsdk.component.view.PAGAppOpenHtmlLayout.InterfaceC2846a
                /* renamed from: b */
                public void mo14598b() {
                }

                @Override // com.bytedance.sdk.openadsdk.component.view.PAGAppOpenHtmlLayout.InterfaceC2846a
                /* renamed from: a */
                public void mo14597a(View view, int i2) {
                    C2767c.this.f9937e.mo13739e();
                }
            });
        }
    }

    /* renamed from: a */
    public void mo14572a() {
        this.f9944l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.c.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.m13959a(C2767c.this.f9933a, C2767c.this.f9934b, "open_ad");
                } catch (Throwable th) {
                    C2528l.m13490e("AppOpenAdNativeManager", th.getMessage());
                }
            }
        });
        this.f9953u.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.c.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C2767c.this.f9937e != null) {
                    C2767c.this.f9937e.mo13736b(view);
                }
            }
        });
        this.f9954v.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.c.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C2767c.this.f9937e == null || !C2767c.this.f9955x) {
                    return;
                }
                C2767c.this.f9937e.mo13734a(view);
            }
        });
        if (this.f9934b.mo16322av()) {
            return;
        }
        C2763a m14562a = C2764b.m14562a(this.f9934b, this.f9933a, this.f9941i);
        m14562a.m15483a(new C2857b.a() { // from class: com.bytedance.sdk.openadsdk.component.c.5
            @Override // com.bytedance.sdk.openadsdk.core.p240b.C2857b.a
            /* renamed from: a */
            public void mo14578a(View view, int i2) {
                C2767c.this.f9937e.mo13739e();
            }
        });
        m14562a.m15467a(this.f9957z);
        if (this.f9934b.mo16386k() == 1) {
            this.f9942j.setOnClickListener(m14562a);
            this.f9942j.setOnTouchListener(m14562a);
        }
        this.f9945m.setOnClickListener(m14562a);
        this.f9945m.setOnTouchListener(m14562a);
    }

    /* renamed from: b */
    public void mo14575b() {
        this.f9956y = C3004o.m16961aj().mo16920v(String.valueOf(this.f9938f));
        if (!this.f9934b.mo16322av()) {
            m14588f();
        } else {
            this.f9937e.mo13737c();
        }
    }

    /* renamed from: f */
    private void m14588f() {
        this.f9952t.m15412a();
        this.f9945m.setText(this.f9934b.mo16249X());
        if (this.f9934b.mo16351br()) {
            m14589g();
            return;
        }
        if (this.f9935c) {
            m14587b(0);
            m14592a(8);
            if (m14594a(this.f9940h)) {
                this.f9937e.mo13737c();
            } else {
                this.f9937e.mo13738d();
            }
            C2775f.m14633a(this.f9934b, new a(this.f9933a), 25);
            return;
        }
        m14587b(8);
        m14592a(0);
        m14590h();
        this.f9937e.mo13737c();
    }

    /* renamed from: a */
    protected boolean m14594a(FrameLayout frameLayout) {
        C2782c c2782c = new C2782c(this.f9933a);
        this.f9957z = c2782c;
        c2782c.m14703a(frameLayout, this.f9934b);
        this.f9957z.m14704a(this.f9937e);
        try {
            return this.f9957z.m14705a();
        } catch (Throwable th) {
            C2528l.m13487d("AppOpenAdNativeManager", "open_ad", "ttAppOpenAd playVideo error: " + th.getMessage());
            return false;
        }
    }

    /* renamed from: b */
    private void m14587b(int i2) {
        C3165ad.m18358a((View) this.f9940h, i2);
    }

    /* renamed from: g */
    private void m14589g() {
        PAGTextView pAGTextView = this.f9948p;
        if (pAGTextView != null) {
            pAGTextView.setText(this.f9934b.mo16247V());
        }
        PAGTextView pAGTextView2 = this.f9949q;
        if (pAGTextView2 != null) {
            pAGTextView2.setText(this.f9934b.mo16248W());
        }
        if (this.f9947o != null && this.f9934b.mo16239N() != null && !TextUtils.isEmpty(this.f9934b.mo16239N().m16133a())) {
            C3105c.m17819a().m17823a(this.f9934b.mo16239N().m16133a(), this.f9934b.mo16239N().m16137b(), this.f9934b.mo16239N().m16140c(), this.f9947o, this.f9934b);
        }
        this.f9937e.mo13737c();
    }

    /* renamed from: h */
    private void m14590h() {
        C2941n c2941n = this.f9934b.mo16242Q().get(0);
        C3175j.m18430a(new C3100a(c2941n.m16133a(), c2941n.m16144g()), c2941n.m16137b(), c2941n.m16140c(), new C3175j.a() { // from class: com.bytedance.sdk.openadsdk.component.c.6
            @Override // com.bytedance.sdk.openadsdk.utils.C3175j.a
            /* renamed from: a */
            public void mo14599a() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.C3175j.a
            /* renamed from: b */
            public void mo14601b() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.C3175j.a
            /* renamed from: a */
            public void mo14600a(C3102b c3102b) {
                if (c3102b.m17818d()) {
                    C2767c.this.m14593a(c3102b);
                    if (c3102b.m17816b() != null) {
                        C2767c.this.m14584a(c3102b.m17815a());
                    }
                }
            }
        }, C2779a.m14694b(TextUtils.isEmpty(c2941n.m16144g()) ? C2521e.m13443a(c2941n.m16133a()) : c2941n.m16144g()).getParent(), 25);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14584a(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                this.f9946n.setImageDrawable(new BitmapDrawable(C2985o.m16723a().getResources(), bitmap));
            } catch (Throwable unused) {
                C2528l.m13487d("AppOpenAdNativeManager", "open_ad", "bindBackGroundImage error");
            }
        }
    }

    /* renamed from: a */
    void m14593a(C3102b c3102b) {
        if (c3102b.m17816b() != null) {
            this.f9943k.setImageBitmap(c3102b.m17816b());
            return;
        }
        if (this.f9934b.mo16242Q() == null || this.f9934b.mo16242Q().get(0) == null) {
            return;
        }
        Drawable m18428a = C3175j.m18428a(c3102b.m17817c(), this.f9934b.mo16242Q().get(0).m16137b());
        this.f9943k.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.f9943k.setImageDrawable(m18428a);
    }

    /* renamed from: a */
    void m14592a(int i2) {
        C3165ad.m18358a((View) this.f9943k, i2);
    }

    /* compiled from: AppOpenAdNativeManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.c$a */
    public class a implements C2775f.d {

        /* renamed from: a */
        WeakReference<Activity> f9965a;

        @Override // com.bytedance.sdk.openadsdk.component.C2775f.d
        /* renamed from: a */
        public void mo14602a() {
        }

        a(Activity activity) {
            this.f9965a = new WeakReference<>(activity);
        }

        @Override // com.bytedance.sdk.openadsdk.component.C2775f.d
        /* renamed from: a */
        public void mo14603a(Bitmap bitmap) {
            if (this.f9965a.get() == null || this.f9965a.get().isFinishing()) {
                return;
            }
            C2767c.this.m14584a(bitmap);
        }
    }

    /* renamed from: a */
    public void m14591a(float f2, float f3) {
        this.f9951s = f2;
        this.f9950r = f3;
    }

    /* renamed from: a */
    public void mo14573a(int i2, int i3, boolean z) {
        if (this.f9954v != null) {
            String valueOf = String.valueOf(i2);
            if (z) {
                this.f9955x = z;
                if (this.f9956y) {
                    valueOf = f9932w;
                } else {
                    valueOf = ((Object) valueOf) + " | " + f9932w;
                }
            }
            this.f9954v.setText(valueOf);
        }
    }

    /* renamed from: e */
    public C2782c m14595e() {
        return this.f9957z;
    }

    /* renamed from: c */
    public void mo14576c() {
        ButtonFlash buttonFlash = this.f9945m;
        if (buttonFlash != null) {
            buttonFlash.m15396a();
        }
        C2782c c2782c = this.f9957z;
        if (c2782c != null) {
            c2782c.m14710f();
        }
    }
}
