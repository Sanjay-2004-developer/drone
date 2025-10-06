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
import com.bytedance.sdk.component.adexpress.p164b.C2162n;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2155g;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2163o;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.InterfaceC3005t;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.dislike.C3056b;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.google.android.material.badge.BadgeDrawable;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: BrandBannerController.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.b */
/* loaded from: classes2.dex */
public class C2970b {

    /* renamed from: a */
    AbstractC2944q f11679a;

    /* renamed from: b */
    private final Context f11680b;

    /* renamed from: c */
    private a f11681c;

    /* renamed from: d */
    private InterfaceC2163o f11682d;

    /* renamed from: e */
    private NativeExpressView f11683e;

    /* renamed from: f */
    private int f11684f;

    /* renamed from: g */
    private int f11685g;

    /* renamed from: h */
    private ScheduledFuture<?> f11686h;

    /* compiled from: BrandBannerController.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.b$c */
    interface c {
        /* renamed from: a */
        void mo16549a();

        /* renamed from: a */
        void mo16550a(int i2, int i3);

        /* renamed from: a */
        void mo16553a(String str);

        /* renamed from: b */
        void mo16554b(String str);
    }

    public C2970b(Context context, NativeExpressView nativeExpressView, AbstractC2944q abstractC2944q, String str) {
        this.f11679a = abstractC2944q;
        this.f11680b = context;
        this.f11683e = nativeExpressView;
        m16619a(nativeExpressView);
        this.f11681c = new a(context, abstractC2944q, this.f11684f, this.f11685g, str);
    }

    /* renamed from: a */
    private void m16619a(NativeExpressView nativeExpressView) {
        AbstractC2944q abstractC2944q = this.f11679a;
        if (abstractC2944q != null && abstractC2944q.mo16337bd()) {
            this.f11684f = -1;
            this.f11685g = -1;
            return;
        }
        C2981m m15504a = BannerExpressBackupView.m15504a(nativeExpressView.getExpectExpressWidth(), nativeExpressView.getExpectExpressHeight());
        if (nativeExpressView.getExpectExpressWidth() > 0 && nativeExpressView.getExpectExpressHeight() > 0) {
            this.f11684f = C3165ad.m18372b(this.f11680b, nativeExpressView.getExpectExpressWidth());
            this.f11685g = C3165ad.m18372b(this.f11680b, nativeExpressView.getExpectExpressHeight());
        } else {
            int m18382c = C3165ad.m18382c(this.f11680b);
            this.f11684f = m18382c;
            this.f11685g = Float.valueOf(m18382c / m15504a.f11746b).intValue();
        }
        int i2 = this.f11684f;
        if (i2 <= 0 || i2 <= C3165ad.m18382c(this.f11680b)) {
            return;
        }
        this.f11684f = C3165ad.m18382c(this.f11680b);
        this.f11685g = Float.valueOf(this.f11685g * (C3165ad.m18382c(this.f11680b) / this.f11684f)).intValue();
    }

    /* renamed from: a */
    public void m16625a(InterfaceC2163o interfaceC2163o) {
        this.f11682d = interfaceC2163o;
    }

    /* renamed from: a */
    public void m16624a() {
        AbstractC2944q abstractC2944q = this.f11679a;
        if (abstractC2944q != null && abstractC2944q.mo16337bd()) {
            this.f11686h = C3162aa.m18250a().schedule(new b(this.f11681c.f11700m), C2985o.m16727d().mo16834B(), TimeUnit.MILLISECONDS);
        }
        a aVar = this.f11681c;
        if (aVar != null) {
            aVar.mo11421a(new InterfaceC2155g() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.b.1
                @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2155g
                /* renamed from: a */
                public void mo11419a(View view, C2162n c2162n) {
                    if (C2970b.this.f11683e == null || view == null) {
                        if (C2970b.this.f11682d != null) {
                            C2970b.this.f11682d.mo11546a_(106);
                        }
                    } else {
                        C2970b.this.f11683e.removeView(view);
                        if (view.getParent() != null) {
                            ((ViewGroup) view.getParent()).removeView(view);
                        }
                        C2970b.this.f11683e.addView(view, new ViewGroup.LayoutParams(-1, -1));
                        if (C2970b.this.f11682d != null) {
                            C2970b.this.f11682d.mo11545a(C2970b.this.f11681c, c2162n);
                        }
                    }
                    C2970b.this.m16622c();
                }

                @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2155g
                /* renamed from: a */
                public void mo11418a(int i2) {
                    if (C2970b.this.f11682d != null) {
                        C2970b.this.f11682d.mo11546a_(106);
                    }
                    C2970b.this.m16622c();
                }
            });
            return;
        }
        InterfaceC2163o interfaceC2163o = this.f11682d;
        if (interfaceC2163o != null) {
            interfaceC2163o.mo11546a_(106);
        }
    }

    /* renamed from: b */
    public void m16630b() {
        a aVar = this.f11681c;
        if (aVar != null) {
            aVar.m16643d();
            this.f11681c = null;
        }
        m16622c();
        this.f11682d = null;
        this.f11683e = null;
    }

    /* renamed from: a */
    public void m16628a(InterfaceC3005t interfaceC3005t) {
        a aVar = this.f11681c;
        if (aVar != null) {
            aVar.m16641a(interfaceC3005t);
        }
    }

    /* renamed from: a */
    public void m16626a(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        a aVar = this.f11681c;
        if (aVar != null) {
            aVar.m16639a(tTDislikeDialogAbstract);
        }
    }

    /* renamed from: a */
    public void m16629a(String str) {
        a aVar = this.f11681c;
        if (aVar != null) {
            aVar.m16642a(str);
        }
    }

    /* renamed from: a */
    public void m16627a(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        a aVar = this.f11681c;
        if (aVar != null) {
            aVar.m16640a(pAGBannerAdWrapperListener);
        }
    }

    /* compiled from: BrandBannerController.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.b$a */
    public static class a implements InterfaceC2152d<View>, DspHtmlWebView.InterfaceC2958b {

        /* renamed from: a */
        AtomicBoolean f11688a = new AtomicBoolean(false);

        /* renamed from: b */
        WeakReference<View> f11689b;

        /* renamed from: c */
        private C3056b f11690c;

        /* renamed from: d */
        private TTDislikeDialogAbstract f11691d;

        /* renamed from: e */
        private String f11692e;

        /* renamed from: f */
        private final Context f11693f;

        /* renamed from: g */
        private final int f11694g;

        /* renamed from: h */
        private final int f11695h;

        /* renamed from: i */
        private FrameLayout f11696i;

        /* renamed from: j */
        private AbstractC2944q f11697j;

        /* renamed from: k */
        private final int f11698k;

        /* renamed from: l */
        private String f11699l;

        /* renamed from: m */
        private DspHtmlWebView f11700m;

        /* renamed from: n */
        private InterfaceC2155g f11701n;

        /* renamed from: o */
        private PAGBannerAdWrapperListener f11702o;

        @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d
        /* renamed from: c */
        public int mo11409c() {
            return 5;
        }

        public a(Context context, AbstractC2944q abstractC2944q, int i2, int i3, String str) {
            this.f11699l = str;
            if (abstractC2944q != null && abstractC2944q.mo16337bd()) {
                this.f11699l = "fullscreen_interstitial_ad";
            }
            this.f11693f = context;
            this.f11694g = i2;
            this.f11695h = i3;
            this.f11697j = abstractC2944q;
            this.f11698k = C3165ad.m18372b(context, 3.0f);
            m16635g();
        }

        /* renamed from: g */
        private void m16635g() {
            FrameLayout frameLayout = new FrameLayout(this.f11693f);
            this.f11696i = frameLayout;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(this.f11694g, this.f11695h);
            }
            layoutParams.width = this.f11694g;
            layoutParams.height = this.f11695h;
            layoutParams.gravity = 17;
            this.f11696i.setLayoutParams(layoutParams);
            DspHtmlWebView m16638j = m16638j();
            this.f11696i.addView(m16638j);
            View m16636h = m16636h();
            this.f11696i.addView(m16636h);
            AbstractC2944q abstractC2944q = this.f11697j;
            if (abstractC2944q != null && abstractC2944q.mo16337bd()) {
                m16638j.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                this.f11689b = new WeakReference<>(((Activity) this.f11693f).findViewById(520093713));
                m16638j.m16551a(((Activity) this.f11693f).findViewById(C3174i.f13183bs), FriendlyObstructionPurpose.OTHER);
            } else {
                ImageView m16637i = m16637i();
                this.f11696i.addView(m16637i);
                this.f11689b = new WeakReference<>(m16637i);
                m16638j.m16551a(m16637i, FriendlyObstructionPurpose.CLOSE_AD);
            }
            m16638j.m16551a(m16636h, FriendlyObstructionPurpose.OTHER);
        }

        @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d
        /* renamed from: a */
        public void mo11421a(InterfaceC2155g interfaceC2155g) {
            AbstractC2944q abstractC2944q;
            if (this.f11688a.get()) {
                return;
            }
            if (this.f11693f == null || (abstractC2944q = this.f11697j) == null) {
                interfaceC2155g.mo11418a(106);
                return;
            }
            this.f11701n = interfaceC2155g;
            if (TextUtils.isEmpty(abstractC2944q.mo16323aw())) {
                interfaceC2155g.mo11418a(106);
            } else {
                this.f11700m.m16556p();
            }
        }

        /* renamed from: h */
        private View m16636h() {
            PAGLogoView pAGLogoView = new PAGLogoView(this.f11693f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            AbstractC2944q abstractC2944q = this.f11697j;
            if (abstractC2944q != null && abstractC2944q.mo16337bd()) {
                layoutParams.leftMargin = C3165ad.m18372b(this.f11693f, 20.0f);
                layoutParams.bottomMargin = C3165ad.m18372b(this.f11693f, 20.0f);
                layoutParams.gravity = BadgeDrawable.BOTTOM_START;
            } else {
                layoutParams.topMargin = this.f11698k;
                layoutParams.leftMargin = this.f11698k;
            }
            pAGLogoView.setLayoutParams(layoutParams);
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.b.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebsiteActivity.m13959a(a.this.f11693f, a.this.f11697j, a.this.f11699l);
                }
            });
            return pAGLogoView;
        }

        /* renamed from: i */
        private ImageView m16637i() {
            PAGImageView pAGImageView = new PAGImageView(this.f11693f);
            pAGImageView.setImageDrawable(ResourcesCompat.getDrawable(this.f11693f.getResources(), C2535s.m13529d(this.f11693f, "tt_dislike_icon2"), null));
            int m18372b = C3165ad.m18372b(this.f11693f, 15.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(m18372b, m18372b);
            layoutParams.gravity = GravityCompat.END;
            layoutParams.rightMargin = this.f11698k;
            layoutParams.topMargin = this.f11698k;
            pAGImageView.setLayoutParams(layoutParams);
            pAGImageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.b.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    a.this.m16644f();
                }
            });
            return pAGImageView;
        }

        /* renamed from: j */
        private DspHtmlWebView m16638j() {
            DspHtmlWebView m16647b = C2971c.m16645a().m16647b();
            this.f11700m = m16647b;
            if (m16647b == null) {
                this.f11700m = new DspHtmlWebView(this.f11693f);
            }
            C2971c.m16645a().m16650c(this.f11700m);
            this.f11700m.m16552a(this.f11697j, this, this.f11699l);
            this.f11700m.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return this.f11700m;
        }

        @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d
        /* renamed from: e */
        public View mo11422e() {
            return this.f11696i;
        }

        /* renamed from: d */
        public void m16643d() {
            this.f11696i = null;
            this.f11690c = null;
            this.f11691d = null;
            this.f11701n = null;
            this.f11697j = null;
            DspHtmlWebView dspHtmlWebView = this.f11700m;
            if (dspHtmlWebView != null) {
                dspHtmlWebView.mo13602l();
                C2971c.m16645a().m16646a(this.f11700m);
            }
            this.f11688a.set(true);
        }

        /* renamed from: a */
        public void m16641a(InterfaceC3005t interfaceC3005t) {
            if (interfaceC3005t instanceof C3056b) {
                this.f11690c = (C3056b) interfaceC3005t;
            }
        }

        /* renamed from: a */
        public void m16639a(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
            AbstractC2944q abstractC2944q;
            if (tTDislikeDialogAbstract != null && (abstractC2944q = this.f11697j) != null) {
                tTDislikeDialogAbstract.setMaterialMeta(abstractC2944q.mo16303ac(), this.f11697j.mo16305ae());
            }
            this.f11691d = tTDislikeDialogAbstract;
        }

        /* renamed from: f */
        public void m16644f() {
            TTDislikeDialogAbstract tTDislikeDialogAbstract = this.f11691d;
            if (tTDislikeDialogAbstract != null) {
                tTDislikeDialogAbstract.show();
                return;
            }
            C3056b c3056b = this.f11690c;
            if (c3056b != null) {
                c3056b.mo16980a();
            } else {
                TTDelegateActivity.m13775a(this.f11697j, this.f11692e);
            }
        }

        /* renamed from: a */
        public void m16642a(String str) {
            this.f11692e = str;
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.InterfaceC2958b
        /* renamed from: a */
        public View mo15404a() {
            WeakReference<View> weakReference = this.f11689b;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.InterfaceC2958b
        /* renamed from: b */
        public View mo15407b() {
            FrameLayout frameLayout = this.f11696i;
            if (frameLayout == null) {
                return null;
            }
            return (View) frameLayout.getParent();
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.InterfaceC2958b
        /* renamed from: a */
        public void mo15406a(View view, int i2) {
            PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.f11702o;
            if (pAGBannerAdWrapperListener != null) {
                pAGBannerAdWrapperListener.onAdClicked(this.f11700m, 2);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.InterfaceC2958b
        /* renamed from: b_ */
        public void mo15408b_() {
            if (this.f11701n != null) {
                C2162n c2162n = new C2162n();
                c2162n.m11521a(true);
                c2162n.m11516a(C3165ad.m18383c(this.f11693f, this.f11694g));
                c2162n.m11523b(C3165ad.m18383c(this.f11693f, this.f11695h));
                this.f11701n.mo11419a(this.f11696i, c2162n);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.InterfaceC2958b
        /* renamed from: a */
        public void mo15405a(int i2, int i3) {
            InterfaceC2155g interfaceC2155g = this.f11701n;
            if (interfaceC2155g != null) {
                interfaceC2155g.mo11418a(i2);
            }
        }

        /* renamed from: a */
        public void m16640a(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
            this.f11702o = pAGBannerAdWrapperListener;
        }
    }

    /* compiled from: BrandBannerController.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.b$b */
    private static class b implements Runnable {

        /* renamed from: a */
        c f11705a;

        public b(c cVar) {
            this.f11705a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = this.f11705a;
            if (cVar != null) {
                cVar.mo16550a(107, 107);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m16622c() {
        try {
            ScheduledFuture<?> scheduledFuture = this.f11686h;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.f11686h.cancel(false);
            this.f11686h = null;
        } catch (Throwable unused) {
        }
    }
}
