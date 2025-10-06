package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.p165c.C2166a;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.p179d.InterfaceC2401h;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.C2682a;
import com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.C2683b;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2974f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2975g;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.p240b.C2857b;
import com.bytedance.sdk.openadsdk.core.p246g.C2917f;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.p259f.C3065b;
import com.bytedance.sdk.openadsdk.p259f.C3066c;
import com.bytedance.sdk.openadsdk.p259f.C3067d;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.p278n.p279a.C3151e;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3167b;
import com.bytedance.sdk.openadsdk.utils.C3168c;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: PAGExtraFuncationHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.apiImpl.feed.a */
/* loaded from: classes2.dex */
public class C2676a {

    /* renamed from: a */
    protected final AbstractC2944q f9335a;

    /* renamed from: b */
    private final Context f9336b;

    /* renamed from: c */
    private final String f9337c;

    /* renamed from: d */
    private boolean f9338d;

    /* renamed from: e */
    private WeakReference<NativeVideoTsView> f9339e;

    /* renamed from: f */
    private C2677b f9340f;

    /* renamed from: g */
    private C2683b f9341g;

    /* renamed from: h */
    private PAGMediaView f9342h;

    /* renamed from: i */
    private NativeExpressView f9343i;

    /* renamed from: j */
    private PAGMediaView f9344j;

    /* renamed from: k */
    private C2856a f9345k;

    /* renamed from: l */
    private C2857b f9346l;

    /* renamed from: m */
    private boolean f9347m = false;

    /* renamed from: n */
    private WeakReference<C2917f> f9348n;

    public C2676a(Context context, AbstractC2944q abstractC2944q, String str) {
        this.f9336b = context;
        this.f9335a = abstractC2944q;
        this.f9337c = str;
    }

    /* renamed from: a */
    public void m14045a(C2677b c2677b) {
        this.f9340f = c2677b;
    }

    /* renamed from: a */
    public void m14046a(C2683b c2683b) {
        this.f9341g = c2683b;
    }

    /* renamed from: a */
    public void m14050a(NativeVideoTsView nativeVideoTsView) {
        this.f9339e = new WeakReference<>(nativeVideoTsView);
    }

    /* renamed from: a */
    public void m14051a(boolean z) {
        this.f9338d = z;
    }

    /* renamed from: a */
    public PAGMediaView m14043a() {
        return this.f9342h;
    }

    /* renamed from: b */
    public NativeExpressView m14052b() {
        return this.f9343i;
    }

    /* renamed from: a */
    public void m14047a(C2856a c2856a) {
        this.f9345k = c2856a;
    }

    /* renamed from: c */
    public PAGImageItem m14053c() {
        AbstractC2944q abstractC2944q = this.f9335a;
        if (abstractC2944q == null || abstractC2944q.mo16239N() == null) {
            return null;
        }
        return new PAGImageItem(this.f9335a.mo16239N().m16140c(), this.f9335a.mo16239N().m16137b(), this.f9335a.mo16239N().m16133a(), (float) this.f9335a.mo16239N().m16141d());
    }

    /* renamed from: d */
    public String m14054d() {
        AbstractC2944q abstractC2944q = this.f9335a;
        if (abstractC2944q != null) {
            return abstractC2944q.mo16247V();
        }
        return null;
    }

    /* renamed from: e */
    public String m14055e() {
        AbstractC2944q abstractC2944q = this.f9335a;
        if (abstractC2944q != null) {
            return abstractC2944q.mo16248W();
        }
        return null;
    }

    /* renamed from: f */
    public String m14056f() {
        AbstractC2944q abstractC2944q = this.f9335a;
        if (abstractC2944q != null) {
            return abstractC2944q.mo16249X();
        }
        return null;
    }

    /* renamed from: a */
    public void m14048a(C2857b c2857b) {
        this.f9346l = c2857b;
    }

    /* renamed from: g */
    public PAGMediaView m14057g() {
        PAGMediaView m14059i;
        C3167b.m18408a(this.f9335a);
        if (this.f9335a.mo16416u() == 2) {
            m14059i = m14042o();
            m14039a(m14059i);
        } else {
            m14059i = m14059i();
        }
        if (m14059i != null) {
            m14059i.setMrcTrackerKey(C3151e.m18178b(this.f9335a));
        } else {
            m14059i = new PAGMediaView(this.f9336b) { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.a.1
                @Override // android.view.ViewGroup, android.view.View
                protected void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    C3168c.m18411a(this, C2676a.this.f9335a);
                }
            };
        }
        if (m14059i instanceof PAGVideoMediaView) {
            ((PAGVideoMediaView) m14059i).setMaterialMeta(this.f9335a);
        }
        this.f9344j = m14059i;
        return m14059i;
    }

    /* renamed from: h */
    public PAGMediaView m14058h() {
        return this.f9344j;
    }

    /* renamed from: n */
    private String m14041n() {
        C2941n c2941n;
        List<C2941n> mo16242Q = this.f9335a.mo16242Q();
        if (mo16242Q.isEmpty() || (c2941n = mo16242Q.get(0)) == null) {
            return null;
        }
        return c2941n.m16133a();
    }

    /* renamed from: a */
    private void m14039a(final PAGMediaView pAGMediaView) {
        if (pAGMediaView == null) {
            return;
        }
        try {
            String m14041n = m14041n();
            if (TextUtils.isEmpty(m14041n)) {
                return;
            }
            C3067d.m17704a(m14041n).mo12670a(200).mo12678b(200).mo12682d(C3165ad.m18387d(C2985o.m16723a())).mo12680c(C3165ad.m18382c(C2985o.m16723a())).mo12675a(EnumC2414u.BITMAP).mo12673a(new InterfaceC2401h() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.a.3
                @Override // com.bytedance.sdk.component.p179d.InterfaceC2401h
                /* renamed from: a */
                public Bitmap mo12077a(Bitmap bitmap) {
                    return C2166a.m11553a(C2985o.m16723a(), bitmap, 25);
                }
            }).mo12668a(new C3065b(this.f9335a, m14041n, new InterfaceC2408o<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.a.2
                @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                /* renamed from: a */
                public void mo12075a(int i2, String str, Throwable th) {
                }

                @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                /* renamed from: a */
                public void mo12076a(InterfaceC2404k<Bitmap> interfaceC2404k) {
                    pAGMediaView.setBackground(new BitmapDrawable(interfaceC2404k.mo12690b()));
                }
            }));
        } catch (Exception unused) {
        }
    }

    /* renamed from: o */
    private PAGMediaView m14042o() {
        if (AbstractC2944q.m16212c(this.f9335a)) {
            C2683b c2683b = this.f9341g;
            if (c2683b == null || !(c2683b instanceof C2682a)) {
                return null;
            }
            NativeExpressVideoView nativeExpressVideoView = (NativeExpressVideoView) c2683b.m14103d();
            nativeExpressVideoView.setTag(520093762, true);
            if (!this.f9347m) {
                this.f9341g.m14104e();
            }
            this.f9347m = true;
            return m14038a(nativeExpressVideoView);
        }
        C2683b c2683b2 = this.f9341g;
        if (c2683b2 == null) {
            return null;
        }
        NativeExpressView m14103d = c2683b2.m14103d();
        m14103d.setTag(520093762, true);
        if (!this.f9347m) {
            this.f9341g.m14104e();
        }
        this.f9347m = true;
        return m14038a(m14103d);
    }

    /* renamed from: i */
    public PAGMediaView m14059i() {
        if (AbstractC2944q.m16212c(this.f9335a)) {
            C2677b c2677b = this.f9340f;
            if (c2677b != null) {
                View m14076f = c2677b.m14076f();
                if (m14076f != null) {
                    if (m14076f.getParent() instanceof ViewGroup) {
                        ((ViewGroup) m14076f.getParent()).removeView(m14076f);
                    }
                    PAGMediaView pAGMediaView = this.f9342h;
                    if (pAGMediaView != null) {
                        pAGMediaView.setOnClickListener(null);
                        this.f9342h.setOnTouchListener(null);
                    }
                    PAGVideoMediaView pAGVideoMediaView = new PAGVideoMediaView(this.f9336b, m14076f, this);
                    pAGVideoMediaView.setTag(520093762, true);
                    if (this.f9345k != null && C3004o.m16961aj().mo16884d(String.valueOf(this.f9335a.mo16300aZ()))) {
                        pAGVideoMediaView.setOnClickListener(this.f9345k);
                        pAGVideoMediaView.setOnTouchListener(this.f9345k);
                    } else {
                        AbstractViewOnClickListenerC2858c abstractViewOnClickListenerC2858c = new AbstractViewOnClickListenerC2858c() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.a.4
                            @Override // com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
                            /* renamed from: a */
                            protected void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
                                try {
                                    ((PAGVideoMediaView) view).handleInterruptVideo();
                                } catch (Exception unused) {
                                }
                            }
                        };
                        pAGVideoMediaView.setOnClickListener(abstractViewOnClickListenerC2858c);
                        pAGVideoMediaView.setOnTouchListener(abstractViewOnClickListenerC2858c);
                    }
                    this.f9342h = pAGVideoMediaView;
                    pAGVideoMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    return pAGVideoMediaView;
                }
                ApmHelper.reportCustomError("adVideoView null", "getMediaView return null", new RuntimeException());
                return null;
            }
            ApmHelper.reportCustomError("mPAGFeedVideoAdImpl null", "getMediaView return null", new RuntimeException());
            return null;
        }
        List<C2941n> mo16242Q = this.f9335a.mo16242Q();
        if (mo16242Q != null && !mo16242Q.isEmpty()) {
            ImageView imageView = new ImageView(this.f9336b);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            C2941n c2941n = mo16242Q.get(0);
            if (c2941n != null) {
                C3067d.m17703a(c2941n).mo12675a(EnumC2414u.BITMAP).mo12668a(C3066c.m17702a(this.f9335a, c2941n.m16133a(), imageView));
            }
            PAGMediaView m14038a = m14038a(imageView);
            if (this.f9345k != null && C3004o.m16961aj().mo16884d(String.valueOf(this.f9335a.mo16300aZ()))) {
                m14038a.setOnClickListener(this.f9345k);
                m14038a.setOnTouchListener(this.f9345k);
            } else {
                m14038a.setOnClickListener(null);
                m14038a.setOnTouchListener(null);
            }
            m14038a.setTag(520093762, true);
            PAGMediaView pAGMediaView2 = this.f9342h;
            if (pAGMediaView2 != null) {
                pAGMediaView2.setOnClickListener(null);
                this.f9342h.setOnTouchListener(null);
            }
            this.f9342h = m14038a;
            return m14038a;
        }
        ApmHelper.reportCustomError("images empty", "getMediaView return null", new RuntimeException());
        return null;
    }

    /* renamed from: a */
    private PAGMediaView m14038a(final View view) {
        int i2;
        if (view == null) {
            return null;
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        NativeExpressView nativeExpressView = this.f9343i;
        if (nativeExpressView != null) {
            nativeExpressView.setClickListener(null);
            this.f9343i.setClickCreativeListener(null);
        }
        C2857b c2857b = this.f9346l;
        if (c2857b != null && (c2857b instanceof C2975g) && (view instanceof NativeExpressView)) {
            ((NativeExpressView) view).setClickListener((C2975g) c2857b);
        }
        C2856a c2856a = this.f9345k;
        if (c2856a != null && (c2856a instanceof C2974f) && (view instanceof NativeExpressView)) {
            ((NativeExpressView) view).setClickCreativeListener((C2974f) c2856a);
        }
        PAGMediaView pAGMediaView = new PAGMediaView(this.f9336b) { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.a.5
            @Override // android.view.View
            public void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                if (view instanceof NativeExpressView) {
                    return;
                }
                m14064a(z);
            }

            /* renamed from: a */
            private void m14064a(boolean z) {
                if (this.f9295a != null) {
                    C3151e.m18177a(C3151e.m18172a(this.f9295a), z ? 4 : 8);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
            public void setVideoAdListener(PAGVideoAdListener pAGVideoAdListener) {
                super.setVideoAdListener(pAGVideoAdListener);
                C2676a.this.m14044a(pAGVideoAdListener);
            }

            @Override // android.view.ViewGroup, android.view.View
            protected void onAttachedToWindow() {
                super.onAttachedToWindow();
                C3168c.m18411a(this, C2676a.this.f9335a);
            }
        };
        int i3 = -1;
        pAGMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i3 = layoutParams.width;
            i2 = layoutParams.height;
        } else {
            i2 = -1;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i3, i2);
        layoutParams2.gravity = 17;
        pAGMediaView.addView(view, layoutParams2);
        if (view instanceof NativeExpressView) {
            this.f9343i = (NativeExpressView) view;
        }
        return pAGMediaView;
    }

    /* renamed from: j */
    public View m14060j() {
        if (C2985o.m16723a() == null) {
            C2528l.m13490e("TTNativeAdImpl", "getAdLogoView mContext == null");
            return null;
        }
        ImageView imageView = new ImageView(C2985o.m16723a());
        imageView.setImageResource(C2535s.m13529d(C2985o.m16723a(), "tt_ad_logo_new"));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.a.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C2676a.this.m14062l();
            }
        });
        return imageView;
    }

    /* renamed from: k */
    public View m14061k() {
        AbstractC2944q abstractC2944q;
        if (C2985o.m16723a() == null || (abstractC2944q = this.f9335a) == null) {
            C2528l.m13490e("TTNativeAdImpl", "getAdChoicesView mContext == null");
            return null;
        }
        if (!abstractC2944q.mo16320at() || !this.f9335a.mo16379h()) {
            return null;
        }
        ImageView imageView = new ImageView(C2985o.m16723a());
        C3105c.m17819a().m17821a((int) C3165ad.m18348a(C2985o.m16723a(), 14.0f, true), imageView, this.f9335a);
        return imageView;
    }

    /* renamed from: l */
    public void m14062l() {
        Context context = this.f9336b;
        if (context != null) {
            TTWebsiteActivity.m13959a(context, this.f9335a, this.f9337c);
        }
    }

    /* renamed from: a */
    public void m14044a(PAGVideoAdListener pAGVideoAdListener) {
        C2683b c2683b;
        if (this.f9335a.mo16416u() == 2 && AbstractC2944q.m16212c(this.f9335a) && (c2683b = this.f9341g) != null && (c2683b instanceof C2682a)) {
            NativeExpressVideoView nativeExpressVideoView = (NativeExpressVideoView) c2683b.m14103d();
            if (nativeExpressVideoView != null) {
                nativeExpressVideoView.setVideoAdListener(m14040b(pAGVideoAdListener));
                return;
            }
            return;
        }
        C2677b c2677b = this.f9340f;
        if (c2677b != null) {
            c2677b.m14074a(m14040b(pAGVideoAdListener));
        }
    }

    /* renamed from: b */
    private InterfaceC2678c m14040b(final PAGVideoAdListener pAGVideoAdListener) {
        return new InterfaceC2678c() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.a.7
            @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.InterfaceC2678c
            /* renamed from: a */
            public void mo14066a(long j2, long j3) {
            }

            @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.InterfaceC2678c
            /* renamed from: a */
            public void mo14067a(PAGNativeAd pAGNativeAd) {
            }

            @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.InterfaceC2678c
            /* renamed from: d */
            public void mo14070d(PAGNativeAd pAGNativeAd) {
            }

            @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.InterfaceC2678c
            /* renamed from: a */
            public void mo14065a(int i2, int i3) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.InterfaceC2678c
            /* renamed from: b */
            public void mo14068b(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.InterfaceC2678c
            /* renamed from: c */
            public void mo14069c(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.InterfaceC2678c
            /* renamed from: e */
            public void mo14071e(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }
        };
    }

    /* renamed from: m */
    public void m14063m() {
        C2917f c2917f;
        WeakReference<C2917f> weakReference = this.f9348n;
        if (weakReference == null || (c2917f = weakReference.get()) == null) {
            return;
        }
        c2917f.m15859a(13);
    }

    /* renamed from: a */
    public void m14049a(C2917f c2917f) {
        this.f9348n = new WeakReference<>(c2917f);
    }
}
