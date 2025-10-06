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
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.f;
import com.bytedance.sdk.openadsdk.component.view.ButtonFlash;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenBaseLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenHtmlLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenIconOnlyLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenOneLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenThreeLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenTwoLayout;
import com.bytedance.sdk.openadsdk.core.b.b;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.j;
import java.lang.ref.WeakReference;

/* compiled from: AppOpenAdNativeManager.java */
/* loaded from: classes2.dex */
public class c {
    private static String w = "Skip";

    /* renamed from: a, reason: collision with root package name */
    protected final Activity f5086a;

    /* renamed from: b, reason: collision with root package name */
    protected final q f5087b;

    /* renamed from: c, reason: collision with root package name */
    protected final boolean f5088c;

    /* renamed from: d, reason: collision with root package name */
    protected final FrameLayout f5089d;

    /* renamed from: e, reason: collision with root package name */
    protected final com.bytedance.sdk.openadsdk.component.a f5090e;

    /* renamed from: f, reason: collision with root package name */
    protected final int f5091f;

    /* renamed from: g, reason: collision with root package name */
    protected int f5092g;

    /* renamed from: h, reason: collision with root package name */
    protected FrameLayout f5093h;

    /* renamed from: i, reason: collision with root package name */
    protected final com.bytedance.sdk.openadsdk.component.h.a f5094i;

    /* renamed from: j, reason: collision with root package name */
    private RelativeLayout f5095j;

    /* renamed from: k, reason: collision with root package name */
    private ImageView f5096k;

    /* renamed from: l, reason: collision with root package name */
    private PAGLogoView f5097l;

    /* renamed from: m, reason: collision with root package name */
    private ButtonFlash f5098m;

    /* renamed from: n, reason: collision with root package name */
    private ImageView f5099n;

    /* renamed from: o, reason: collision with root package name */
    private TTRoundRectImageView f5100o;

    /* renamed from: p, reason: collision with root package name */
    private PAGTextView f5101p;

    /* renamed from: q, reason: collision with root package name */
    private PAGTextView f5102q;

    /* renamed from: r, reason: collision with root package name */
    private float f5103r;

    /* renamed from: s, reason: collision with root package name */
    private float f5104s;
    private TextView u;
    private TextView v;
    private boolean y;
    private com.bytedance.sdk.openadsdk.component.h.c z;
    private final com.bytedance.sdk.openadsdk.component.view.a t = new com.bytedance.sdk.openadsdk.component.view.a();
    private boolean x = false;

    public int d() {
        return -1;
    }

    public c(Activity activity, q qVar, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.a aVar, int i2, boolean z, com.bytedance.sdk.openadsdk.component.h.a aVar2) {
        this.f5086a = activity;
        this.f5087b = qVar;
        this.f5089d = frameLayout;
        this.f5092g = i2;
        this.f5088c = z;
        this.f5090e = aVar;
        this.f5091f = qVar.aZ();
        this.f5094i = aVar2;
    }

    public void a(ViewGroup viewGroup) {
        try {
            w = s.a(o.a(), "tt_txt_skip");
        } catch (Throwable th) {
            l.e("AppOpenAdNativeManager", th.getMessage());
        }
        PAGAppOpenBaseLayout pAGAppOpenTwoLayout = new PAGAppOpenTwoLayout(this.f5086a);
        int l2 = this.f5087b.l();
        l.b("AppOpenAdNativeManager", "attachExpressView: splashLayoutId=" + l2);
        if (this.f5087b.br()) {
            pAGAppOpenTwoLayout = new PAGAppOpenIconOnlyLayout(this.f5086a);
        } else if (l2 == 1) {
            pAGAppOpenTwoLayout = new PAGAppOpenOneLayout(this.f5086a);
        } else if (l2 == 3) {
            pAGAppOpenTwoLayout = new PAGAppOpenThreeLayout(this.f5086a);
        } else if (l2 == 4) {
            pAGAppOpenTwoLayout = new PAGAppOpenHtmlLayout(this.f5086a, this.f5087b);
        }
        if (this.f5087b.l() == 3 && this.f5092g != 2) {
            this.f5092g = 2;
            this.f5090e.f();
        }
        this.f5095j = pAGAppOpenTwoLayout;
        viewGroup.addView(pAGAppOpenTwoLayout);
        this.f5099n = pAGAppOpenTwoLayout.getBackImage();
        this.f5093h = pAGAppOpenTwoLayout.getVideoContainer();
        this.f5096k = pAGAppOpenTwoLayout.getImageView();
        this.f5098m = pAGAppOpenTwoLayout.getClickButton();
        this.f5097l = pAGAppOpenTwoLayout.getAdLogo();
        if (this.f5087b.br()) {
            this.f5100o = pAGAppOpenTwoLayout.getIconOnlyView();
            this.f5101p = pAGAppOpenTwoLayout.getTitle();
            this.f5102q = pAGAppOpenTwoLayout.getContent();
        }
        if (pAGAppOpenTwoLayout.getDspAdChoice() != null) {
            pAGAppOpenTwoLayout.getDspAdChoice().a(14, this.f5087b);
        }
        if (!this.f5087b.av()) {
            this.t.a(pAGAppOpenTwoLayout, this.f5087b, this.f5104s, this.f5103r, this.f5088c);
        }
        this.u = pAGAppOpenTwoLayout.getTopDisLike();
        this.v = pAGAppOpenTwoLayout.getTopSkip();
        if (pAGAppOpenTwoLayout instanceof PAGAppOpenHtmlLayout) {
            ((PAGAppOpenHtmlLayout) pAGAppOpenTwoLayout).setRenderListener(new PAGAppOpenHtmlLayout.a() { // from class: com.bytedance.sdk.openadsdk.component.c.1
                @Override // com.bytedance.sdk.openadsdk.component.view.PAGAppOpenHtmlLayout.a
                public void a() {
                }

                @Override // com.bytedance.sdk.openadsdk.component.view.PAGAppOpenHtmlLayout.a
                public void b() {
                }

                @Override // com.bytedance.sdk.openadsdk.component.view.PAGAppOpenHtmlLayout.a
                public void a(View view, int i2) {
                    c.this.f5090e.e();
                }
            });
        }
    }

    public void a() {
        this.f5097l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.c.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.a(c.this.f5086a, c.this.f5087b, "open_ad");
                } catch (Throwable th) {
                    l.e("AppOpenAdNativeManager", th.getMessage());
                }
            }
        });
        this.u.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.c.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (c.this.f5090e != null) {
                    c.this.f5090e.b(view);
                }
            }
        });
        this.v.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.c.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (c.this.f5090e == null || !c.this.x) {
                    return;
                }
                c.this.f5090e.a(view);
            }
        });
        if (this.f5087b.av()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.a.a a2 = com.bytedance.sdk.openadsdk.component.a.b.a(this.f5087b, this.f5086a, this.f5094i);
        a2.a(new b.a() { // from class: com.bytedance.sdk.openadsdk.component.c.5
            @Override // com.bytedance.sdk.openadsdk.core.b.b.a
            public void a(View view, int i2) {
                c.this.f5090e.e();
            }
        });
        a2.a(this.z);
        if (this.f5087b.k() == 1) {
            this.f5095j.setOnClickListener(a2);
            this.f5095j.setOnTouchListener(a2);
        }
        this.f5098m.setOnClickListener(a2);
        this.f5098m.setOnTouchListener(a2);
    }

    public void b() {
        this.y = com.bytedance.sdk.openadsdk.core.settings.o.aj().v(String.valueOf(this.f5091f));
        if (!this.f5087b.av()) {
            f();
        } else {
            this.f5090e.c();
        }
    }

    private void f() {
        this.t.a();
        this.f5098m.setText(this.f5087b.X());
        if (this.f5087b.br()) {
            g();
            return;
        }
        if (this.f5088c) {
            b(0);
            a(8);
            if (a(this.f5093h)) {
                this.f5090e.c();
            } else {
                this.f5090e.d();
            }
            f.a(this.f5087b, new a(this.f5086a), 25);
            return;
        }
        b(8);
        a(0);
        h();
        this.f5090e.c();
    }

    protected boolean a(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.h.c cVar = new com.bytedance.sdk.openadsdk.component.h.c(this.f5086a);
        this.z = cVar;
        cVar.a(frameLayout, this.f5087b);
        this.z.a(this.f5090e);
        try {
            return this.z.a();
        } catch (Throwable th) {
            l.d("AppOpenAdNativeManager", "open_ad", "ttAppOpenAd playVideo error: " + th.getMessage());
            return false;
        }
    }

    private void b(int i2) {
        ad.a((View) this.f5093h, i2);
    }

    private void g() {
        PAGTextView pAGTextView = this.f5101p;
        if (pAGTextView != null) {
            pAGTextView.setText(this.f5087b.V());
        }
        PAGTextView pAGTextView2 = this.f5102q;
        if (pAGTextView2 != null) {
            pAGTextView2.setText(this.f5087b.W());
        }
        if (this.f5100o != null && this.f5087b.N() != null && !TextUtils.isEmpty(this.f5087b.N().a())) {
            com.bytedance.sdk.openadsdk.k.c.a().a(this.f5087b.N().a(), this.f5087b.N().b(), this.f5087b.N().c(), this.f5100o, this.f5087b);
        }
        this.f5090e.c();
    }

    private void h() {
        n nVar = this.f5087b.Q().get(0);
        j.a(new com.bytedance.sdk.openadsdk.k.a(nVar.a(), nVar.g()), nVar.b(), nVar.c(), new j.a() { // from class: com.bytedance.sdk.openadsdk.component.c.6
            @Override // com.bytedance.sdk.openadsdk.utils.j.a
            public void a() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.j.a
            public void b() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.j.a
            public void a(com.bytedance.sdk.openadsdk.k.a.b bVar) {
                if (bVar.d()) {
                    c.this.a(bVar);
                    if (bVar.b() != null) {
                        c.this.a(bVar.a());
                    }
                }
            }
        }, com.bytedance.sdk.openadsdk.component.g.a.b(TextUtils.isEmpty(nVar.g()) ? com.bytedance.sdk.component.utils.e.a(nVar.a()) : nVar.g()).getParent(), 25);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                this.f5099n.setImageDrawable(new BitmapDrawable(o.a().getResources(), bitmap));
            } catch (Throwable unused) {
                l.d("AppOpenAdNativeManager", "open_ad", "bindBackGroundImage error");
            }
        }
    }

    void a(com.bytedance.sdk.openadsdk.k.a.b bVar) {
        if (bVar.b() != null) {
            this.f5096k.setImageBitmap(bVar.b());
            return;
        }
        if (this.f5087b.Q() == null || this.f5087b.Q().get(0) == null) {
            return;
        }
        Drawable a2 = j.a(bVar.c(), this.f5087b.Q().get(0).b());
        this.f5096k.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.f5096k.setImageDrawable(a2);
    }

    void a(int i2) {
        ad.a((View) this.f5096k, i2);
    }

    /* compiled from: AppOpenAdNativeManager.java */
    public class a implements f.d {

        /* renamed from: a, reason: collision with root package name */
        WeakReference<Activity> f5112a;

        @Override // com.bytedance.sdk.openadsdk.component.f.d
        public void a() {
        }

        a(Activity activity) {
            this.f5112a = new WeakReference<>(activity);
        }

        @Override // com.bytedance.sdk.openadsdk.component.f.d
        public void a(Bitmap bitmap) {
            if (this.f5112a.get() == null || this.f5112a.get().isFinishing()) {
                return;
            }
            c.this.a(bitmap);
        }
    }

    public void a(float f2, float f3) {
        this.f5104s = f2;
        this.f5103r = f3;
    }

    public void a(int i2, int i3, boolean z) {
        if (this.v != null) {
            String valueOf = String.valueOf(i2);
            if (z) {
                this.x = z;
                if (this.y) {
                    valueOf = w;
                } else {
                    valueOf = ((Object) valueOf) + " | " + w;
                }
            }
            this.v.setText(valueOf);
        }
    }

    public com.bytedance.sdk.openadsdk.component.h.c e() {
        return this.z;
    }

    public void c() {
        ButtonFlash buttonFlash = this.f5098m;
        if (buttonFlash != null) {
            buttonFlash.a();
        }
        com.bytedance.sdk.openadsdk.component.h.c cVar = this.z;
        if (cVar != null) {
            cVar.f();
        }
    }
}
