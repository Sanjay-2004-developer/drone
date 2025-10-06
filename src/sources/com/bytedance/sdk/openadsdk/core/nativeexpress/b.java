package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.google.android.material.badge.BadgeDrawable;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: BrandBannerController.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    q f6573a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f6574b;

    /* renamed from: c, reason: collision with root package name */
    private a f6575c;

    /* renamed from: d, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.b.o f6576d;

    /* renamed from: e, reason: collision with root package name */
    private NativeExpressView f6577e;

    /* renamed from: f, reason: collision with root package name */
    private int f6578f;

    /* renamed from: g, reason: collision with root package name */
    private int f6579g;

    /* renamed from: h, reason: collision with root package name */
    private ScheduledFuture<?> f6580h;

    /* compiled from: BrandBannerController.java */
    interface c {
        void a();

        void a(int i2, int i3);

        void a(String str);

        void b(String str);
    }

    public b(Context context, NativeExpressView nativeExpressView, q qVar, String str) {
        this.f6573a = qVar;
        this.f6574b = context;
        this.f6577e = nativeExpressView;
        a(nativeExpressView);
        this.f6575c = new a(context, qVar, this.f6578f, this.f6579g, str);
    }

    private void a(NativeExpressView nativeExpressView) {
        q qVar = this.f6573a;
        if (qVar != null && qVar.bd()) {
            this.f6578f = -1;
            this.f6579g = -1;
            return;
        }
        m a2 = BannerExpressBackupView.a(nativeExpressView.getExpectExpressWidth(), nativeExpressView.getExpectExpressHeight());
        if (nativeExpressView.getExpectExpressWidth() > 0 && nativeExpressView.getExpectExpressHeight() > 0) {
            this.f6578f = ad.b(this.f6574b, nativeExpressView.getExpectExpressWidth());
            this.f6579g = ad.b(this.f6574b, nativeExpressView.getExpectExpressHeight());
        } else {
            int c2 = ad.c(this.f6574b);
            this.f6578f = c2;
            this.f6579g = Float.valueOf(c2 / a2.f6640b).intValue();
        }
        int i2 = this.f6578f;
        if (i2 <= 0 || i2 <= ad.c(this.f6574b)) {
            return;
        }
        this.f6578f = ad.c(this.f6574b);
        this.f6579g = Float.valueOf(this.f6579g * (ad.c(this.f6574b) / this.f6578f)).intValue();
    }

    public void a(com.bytedance.sdk.component.adexpress.b.o oVar) {
        this.f6576d = oVar;
    }

    public void a() {
        q qVar = this.f6573a;
        if (qVar != null && qVar.bd()) {
            this.f6580h = aa.a().schedule(new RunnableC0144b(this.f6575c.f6594m), com.bytedance.sdk.openadsdk.core.o.d().B(), TimeUnit.MILLISECONDS);
        }
        a aVar = this.f6575c;
        if (aVar != null) {
            aVar.a(new com.bytedance.sdk.component.adexpress.b.g() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.b.1
                @Override // com.bytedance.sdk.component.adexpress.b.g
                public void a(View view, com.bytedance.sdk.component.adexpress.b.n nVar) {
                    if (b.this.f6577e == null || view == null) {
                        if (b.this.f6576d != null) {
                            b.this.f6576d.a_(106);
                        }
                    } else {
                        b.this.f6577e.removeView(view);
                        if (view.getParent() != null) {
                            ((ViewGroup) view.getParent()).removeView(view);
                        }
                        b.this.f6577e.addView(view, new ViewGroup.LayoutParams(-1, -1));
                        if (b.this.f6576d != null) {
                            b.this.f6576d.a(b.this.f6575c, nVar);
                        }
                    }
                    b.this.c();
                }

                @Override // com.bytedance.sdk.component.adexpress.b.g
                public void a(int i2) {
                    if (b.this.f6576d != null) {
                        b.this.f6576d.a_(106);
                    }
                    b.this.c();
                }
            });
            return;
        }
        com.bytedance.sdk.component.adexpress.b.o oVar = this.f6576d;
        if (oVar != null) {
            oVar.a_(106);
        }
    }

    public void b() {
        a aVar = this.f6575c;
        if (aVar != null) {
            aVar.d();
            this.f6575c = null;
        }
        c();
        this.f6576d = null;
        this.f6577e = null;
    }

    public void a(t tVar) {
        a aVar = this.f6575c;
        if (aVar != null) {
            aVar.a(tVar);
        }
    }

    public void a(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        a aVar = this.f6575c;
        if (aVar != null) {
            aVar.a(tTDislikeDialogAbstract);
        }
    }

    public void a(String str) {
        a aVar = this.f6575c;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    public void a(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        a aVar = this.f6575c;
        if (aVar != null) {
            aVar.a(pAGBannerAdWrapperListener);
        }
    }

    /* compiled from: BrandBannerController.java */
    public static class a implements com.bytedance.sdk.component.adexpress.b.d<View>, DspHtmlWebView.b {

        /* renamed from: a, reason: collision with root package name */
        AtomicBoolean f6582a = new AtomicBoolean(false);

        /* renamed from: b, reason: collision with root package name */
        WeakReference<View> f6583b;

        /* renamed from: c, reason: collision with root package name */
        private com.bytedance.sdk.openadsdk.dislike.b f6584c;

        /* renamed from: d, reason: collision with root package name */
        private TTDislikeDialogAbstract f6585d;

        /* renamed from: e, reason: collision with root package name */
        private String f6586e;

        /* renamed from: f, reason: collision with root package name */
        private final Context f6587f;

        /* renamed from: g, reason: collision with root package name */
        private final int f6588g;

        /* renamed from: h, reason: collision with root package name */
        private final int f6589h;

        /* renamed from: i, reason: collision with root package name */
        private FrameLayout f6590i;

        /* renamed from: j, reason: collision with root package name */
        private q f6591j;

        /* renamed from: k, reason: collision with root package name */
        private final int f6592k;

        /* renamed from: l, reason: collision with root package name */
        private String f6593l;

        /* renamed from: m, reason: collision with root package name */
        private DspHtmlWebView f6594m;

        /* renamed from: n, reason: collision with root package name */
        private com.bytedance.sdk.component.adexpress.b.g f6595n;

        /* renamed from: o, reason: collision with root package name */
        private PAGBannerAdWrapperListener f6596o;

        @Override // com.bytedance.sdk.component.adexpress.b.d
        public int c() {
            return 5;
        }

        public a(Context context, q qVar, int i2, int i3, String str) {
            this.f6593l = str;
            if (qVar != null && qVar.bd()) {
                this.f6593l = "fullscreen_interstitial_ad";
            }
            this.f6587f = context;
            this.f6588g = i2;
            this.f6589h = i3;
            this.f6591j = qVar;
            this.f6592k = ad.b(context, 3.0f);
            g();
        }

        private void g() {
            FrameLayout frameLayout = new FrameLayout(this.f6587f);
            this.f6590i = frameLayout;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(this.f6588g, this.f6589h);
            }
            layoutParams.width = this.f6588g;
            layoutParams.height = this.f6589h;
            layoutParams.gravity = 17;
            this.f6590i.setLayoutParams(layoutParams);
            DspHtmlWebView j2 = j();
            this.f6590i.addView(j2);
            View h2 = h();
            this.f6590i.addView(h2);
            q qVar = this.f6591j;
            if (qVar != null && qVar.bd()) {
                j2.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                this.f6583b = new WeakReference<>(((Activity) this.f6587f).findViewById(520093713));
                j2.a(((Activity) this.f6587f).findViewById(com.bytedance.sdk.openadsdk.utils.i.bs), FriendlyObstructionPurpose.OTHER);
            } else {
                ImageView i2 = i();
                this.f6590i.addView(i2);
                this.f6583b = new WeakReference<>(i2);
                j2.a(i2, FriendlyObstructionPurpose.CLOSE_AD);
            }
            j2.a(h2, FriendlyObstructionPurpose.OTHER);
        }

        @Override // com.bytedance.sdk.component.adexpress.b.d
        public void a(com.bytedance.sdk.component.adexpress.b.g gVar) {
            q qVar;
            if (this.f6582a.get()) {
                return;
            }
            if (this.f6587f == null || (qVar = this.f6591j) == null) {
                gVar.a(106);
                return;
            }
            this.f6595n = gVar;
            if (TextUtils.isEmpty(qVar.aw())) {
                gVar.a(106);
            } else {
                this.f6594m.p();
            }
        }

        private View h() {
            PAGLogoView pAGLogoView = new PAGLogoView(this.f6587f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            q qVar = this.f6591j;
            if (qVar != null && qVar.bd()) {
                layoutParams.leftMargin = ad.b(this.f6587f, 20.0f);
                layoutParams.bottomMargin = ad.b(this.f6587f, 20.0f);
                layoutParams.gravity = BadgeDrawable.BOTTOM_START;
            } else {
                layoutParams.topMargin = this.f6592k;
                layoutParams.leftMargin = this.f6592k;
            }
            pAGLogoView.setLayoutParams(layoutParams);
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.b.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebsiteActivity.a(a.this.f6587f, a.this.f6591j, a.this.f6593l);
                }
            });
            return pAGLogoView;
        }

        private ImageView i() {
            PAGImageView pAGImageView = new PAGImageView(this.f6587f);
            pAGImageView.setImageDrawable(ResourcesCompat.getDrawable(this.f6587f.getResources(), s.d(this.f6587f, "tt_dislike_icon2"), null));
            int b2 = ad.b(this.f6587f, 15.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(b2, b2);
            layoutParams.gravity = GravityCompat.END;
            layoutParams.rightMargin = this.f6592k;
            layoutParams.topMargin = this.f6592k;
            pAGImageView.setLayoutParams(layoutParams);
            pAGImageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.b.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    a.this.f();
                }
            });
            return pAGImageView;
        }

        private DspHtmlWebView j() {
            DspHtmlWebView b2 = com.bytedance.sdk.openadsdk.core.nativeexpress.c.a().b();
            this.f6594m = b2;
            if (b2 == null) {
                this.f6594m = new DspHtmlWebView(this.f6587f);
            }
            com.bytedance.sdk.openadsdk.core.nativeexpress.c.a().c(this.f6594m);
            this.f6594m.a(this.f6591j, this, this.f6593l);
            this.f6594m.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return this.f6594m;
        }

        @Override // com.bytedance.sdk.component.adexpress.b.d
        public View e() {
            return this.f6590i;
        }

        public void d() {
            this.f6590i = null;
            this.f6584c = null;
            this.f6585d = null;
            this.f6595n = null;
            this.f6591j = null;
            DspHtmlWebView dspHtmlWebView = this.f6594m;
            if (dspHtmlWebView != null) {
                dspHtmlWebView.l();
                com.bytedance.sdk.openadsdk.core.nativeexpress.c.a().a(this.f6594m);
            }
            this.f6582a.set(true);
        }

        public void a(t tVar) {
            if (tVar instanceof com.bytedance.sdk.openadsdk.dislike.b) {
                this.f6584c = (com.bytedance.sdk.openadsdk.dislike.b) tVar;
            }
        }

        public void a(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
            q qVar;
            if (tTDislikeDialogAbstract != null && (qVar = this.f6591j) != null) {
                tTDislikeDialogAbstract.setMaterialMeta(qVar.ac(), this.f6591j.ae());
            }
            this.f6585d = tTDislikeDialogAbstract;
        }

        public void f() {
            TTDislikeDialogAbstract tTDislikeDialogAbstract = this.f6585d;
            if (tTDislikeDialogAbstract != null) {
                tTDislikeDialogAbstract.show();
                return;
            }
            com.bytedance.sdk.openadsdk.dislike.b bVar = this.f6584c;
            if (bVar != null) {
                bVar.a();
            } else {
                TTDelegateActivity.a(this.f6591j, this.f6586e);
            }
        }

        public void a(String str) {
            this.f6586e = str;
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.b
        public View a() {
            WeakReference<View> weakReference = this.f6583b;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.b
        public View b() {
            FrameLayout frameLayout = this.f6590i;
            if (frameLayout == null) {
                return null;
            }
            return (View) frameLayout.getParent();
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.b
        public void a(View view, int i2) {
            PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.f6596o;
            if (pAGBannerAdWrapperListener != null) {
                pAGBannerAdWrapperListener.onAdClicked(this.f6594m, 2);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.b
        public void b_() {
            if (this.f6595n != null) {
                com.bytedance.sdk.component.adexpress.b.n nVar = new com.bytedance.sdk.component.adexpress.b.n();
                nVar.a(true);
                nVar.a(ad.c(this.f6587f, this.f6588g));
                nVar.b(ad.c(this.f6587f, this.f6589h));
                this.f6595n.a(this.f6590i, nVar);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.b
        public void a(int i2, int i3) {
            com.bytedance.sdk.component.adexpress.b.g gVar = this.f6595n;
            if (gVar != null) {
                gVar.a(i2);
            }
        }

        public void a(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
            this.f6596o = pAGBannerAdWrapperListener;
        }
    }

    /* compiled from: BrandBannerController.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.b$b, reason: collision with other inner class name */
    private static class RunnableC0144b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        c f6599a;

        public RunnableC0144b(c cVar) {
            this.f6599a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = this.f6599a;
            if (cVar != null) {
                cVar.a(107, 107);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            ScheduledFuture<?> scheduledFuture = this.f6580h;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.f6580h.cancel(false);
            this.f6580h = null;
        } catch (Throwable unused) {
        }
    }
}
