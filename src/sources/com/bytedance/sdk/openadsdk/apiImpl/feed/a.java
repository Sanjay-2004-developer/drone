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
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: PAGExtraFuncationHelper.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    protected final q f4514a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f4515b;

    /* renamed from: c, reason: collision with root package name */
    private final String f4516c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f4517d;

    /* renamed from: e, reason: collision with root package name */
    private WeakReference<NativeVideoTsView> f4518e;

    /* renamed from: f, reason: collision with root package name */
    private b f4519f;

    /* renamed from: g, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b f4520g;

    /* renamed from: h, reason: collision with root package name */
    private PAGMediaView f4521h;

    /* renamed from: i, reason: collision with root package name */
    private NativeExpressView f4522i;

    /* renamed from: j, reason: collision with root package name */
    private PAGMediaView f4523j;

    /* renamed from: k, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.b.a f4524k;

    /* renamed from: l, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.b.b f4525l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f4526m = false;

    /* renamed from: n, reason: collision with root package name */
    private WeakReference<com.bytedance.sdk.openadsdk.core.g.f> f4527n;

    public a(Context context, q qVar, String str) {
        this.f4515b = context;
        this.f4514a = qVar;
        this.f4516c = str;
    }

    public void a(b bVar) {
        this.f4519f = bVar;
    }

    public void a(com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b bVar) {
        this.f4520g = bVar;
    }

    public void a(NativeVideoTsView nativeVideoTsView) {
        this.f4518e = new WeakReference<>(nativeVideoTsView);
    }

    public void a(boolean z) {
        this.f4517d = z;
    }

    public PAGMediaView a() {
        return this.f4521h;
    }

    public NativeExpressView b() {
        return this.f4522i;
    }

    public void a(com.bytedance.sdk.openadsdk.core.b.a aVar) {
        this.f4524k = aVar;
    }

    public PAGImageItem c() {
        q qVar = this.f4514a;
        if (qVar == null || qVar.N() == null) {
            return null;
        }
        return new PAGImageItem(this.f4514a.N().c(), this.f4514a.N().b(), this.f4514a.N().a(), (float) this.f4514a.N().d());
    }

    public String d() {
        q qVar = this.f4514a;
        if (qVar != null) {
            return qVar.V();
        }
        return null;
    }

    public String e() {
        q qVar = this.f4514a;
        if (qVar != null) {
            return qVar.W();
        }
        return null;
    }

    public String f() {
        q qVar = this.f4514a;
        if (qVar != null) {
            return qVar.X();
        }
        return null;
    }

    public void a(com.bytedance.sdk.openadsdk.core.b.b bVar) {
        this.f4525l = bVar;
    }

    public PAGMediaView g() {
        PAGMediaView i2;
        com.bytedance.sdk.openadsdk.utils.b.a(this.f4514a);
        if (this.f4514a.u() == 2) {
            i2 = o();
            a(i2);
        } else {
            i2 = i();
        }
        if (i2 != null) {
            i2.setMrcTrackerKey(com.bytedance.sdk.openadsdk.n.a.e.b(this.f4514a));
        } else {
            i2 = new PAGMediaView(this.f4515b) { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.a.1
                @Override // android.view.ViewGroup, android.view.View
                protected void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    com.bytedance.sdk.openadsdk.utils.c.a(this, a.this.f4514a);
                }
            };
        }
        if (i2 instanceof PAGVideoMediaView) {
            ((PAGVideoMediaView) i2).setMaterialMeta(this.f4514a);
        }
        this.f4523j = i2;
        return i2;
    }

    public PAGMediaView h() {
        return this.f4523j;
    }

    private String n() {
        n nVar;
        List<n> Q = this.f4514a.Q();
        if (Q.isEmpty() || (nVar = Q.get(0)) == null) {
            return null;
        }
        return nVar.a();
    }

    private void a(final PAGMediaView pAGMediaView) {
        if (pAGMediaView == null) {
            return;
        }
        try {
            String n2 = n();
            if (TextUtils.isEmpty(n2)) {
                return;
            }
            com.bytedance.sdk.openadsdk.f.d.a(n2).a(200).b(200).d(ad.d(o.a())).c(ad.c(o.a())).a(u.BITMAP).a(new com.bytedance.sdk.component.d.h() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.a.3
                @Override // com.bytedance.sdk.component.d.h
                public Bitmap a(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.c.a.a(o.a(), bitmap, 25);
                }
            }).a(new com.bytedance.sdk.openadsdk.f.b(this.f4514a, n2, new com.bytedance.sdk.component.d.o<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.a.2
                @Override // com.bytedance.sdk.component.d.o
                public void a(int i2, String str, Throwable th) {
                }

                @Override // com.bytedance.sdk.component.d.o
                public void a(k<Bitmap> kVar) {
                    pAGMediaView.setBackground(new BitmapDrawable(kVar.b()));
                }
            }));
        } catch (Exception unused) {
        }
    }

    private PAGMediaView o() {
        if (q.c(this.f4514a)) {
            com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b bVar = this.f4520g;
            if (bVar == null || !(bVar instanceof com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.a)) {
                return null;
            }
            NativeExpressVideoView nativeExpressVideoView = (NativeExpressVideoView) bVar.d();
            nativeExpressVideoView.setTag(520093762, true);
            if (!this.f4526m) {
                this.f4520g.e();
            }
            this.f4526m = true;
            return a(nativeExpressVideoView);
        }
        com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b bVar2 = this.f4520g;
        if (bVar2 == null) {
            return null;
        }
        NativeExpressView d2 = bVar2.d();
        d2.setTag(520093762, true);
        if (!this.f4526m) {
            this.f4520g.e();
        }
        this.f4526m = true;
        return a(d2);
    }

    public PAGMediaView i() {
        if (q.c(this.f4514a)) {
            b bVar = this.f4519f;
            if (bVar != null) {
                View f2 = bVar.f();
                if (f2 != null) {
                    if (f2.getParent() instanceof ViewGroup) {
                        ((ViewGroup) f2.getParent()).removeView(f2);
                    }
                    PAGMediaView pAGMediaView = this.f4521h;
                    if (pAGMediaView != null) {
                        pAGMediaView.setOnClickListener(null);
                        this.f4521h.setOnTouchListener(null);
                    }
                    PAGVideoMediaView pAGVideoMediaView = new PAGVideoMediaView(this.f4515b, f2, this);
                    pAGVideoMediaView.setTag(520093762, true);
                    if (this.f4524k != null && com.bytedance.sdk.openadsdk.core.settings.o.aj().d(String.valueOf(this.f4514a.aZ()))) {
                        pAGVideoMediaView.setOnClickListener(this.f4524k);
                        pAGVideoMediaView.setOnTouchListener(this.f4524k);
                    } else {
                        com.bytedance.sdk.openadsdk.core.b.c cVar = new com.bytedance.sdk.openadsdk.core.b.c() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.a.4
                            @Override // com.bytedance.sdk.openadsdk.core.b.c
                            protected void a(View view, float f3, float f4, float f5, float f6, SparseArray<c.a> sparseArray, boolean z) {
                                try {
                                    ((PAGVideoMediaView) view).handleInterruptVideo();
                                } catch (Exception unused) {
                                }
                            }
                        };
                        pAGVideoMediaView.setOnClickListener(cVar);
                        pAGVideoMediaView.setOnTouchListener(cVar);
                    }
                    this.f4521h = pAGVideoMediaView;
                    pAGVideoMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    return pAGVideoMediaView;
                }
                ApmHelper.reportCustomError("adVideoView null", "getMediaView return null", new RuntimeException());
                return null;
            }
            ApmHelper.reportCustomError("mPAGFeedVideoAdImpl null", "getMediaView return null", new RuntimeException());
            return null;
        }
        List<n> Q = this.f4514a.Q();
        if (Q != null && !Q.isEmpty()) {
            ImageView imageView = new ImageView(this.f4515b);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            n nVar = Q.get(0);
            if (nVar != null) {
                com.bytedance.sdk.openadsdk.f.d.a(nVar).a(u.BITMAP).a(com.bytedance.sdk.openadsdk.f.c.a(this.f4514a, nVar.a(), imageView));
            }
            PAGMediaView a2 = a(imageView);
            if (this.f4524k != null && com.bytedance.sdk.openadsdk.core.settings.o.aj().d(String.valueOf(this.f4514a.aZ()))) {
                a2.setOnClickListener(this.f4524k);
                a2.setOnTouchListener(this.f4524k);
            } else {
                a2.setOnClickListener(null);
                a2.setOnTouchListener(null);
            }
            a2.setTag(520093762, true);
            PAGMediaView pAGMediaView2 = this.f4521h;
            if (pAGMediaView2 != null) {
                pAGMediaView2.setOnClickListener(null);
                this.f4521h.setOnTouchListener(null);
            }
            this.f4521h = a2;
            return a2;
        }
        ApmHelper.reportCustomError("images empty", "getMediaView return null", new RuntimeException());
        return null;
    }

    private PAGMediaView a(final View view) {
        int i2;
        if (view == null) {
            return null;
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        NativeExpressView nativeExpressView = this.f4522i;
        if (nativeExpressView != null) {
            nativeExpressView.setClickListener(null);
            this.f4522i.setClickCreativeListener(null);
        }
        com.bytedance.sdk.openadsdk.core.b.b bVar = this.f4525l;
        if (bVar != null && (bVar instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.g) && (view instanceof NativeExpressView)) {
            ((NativeExpressView) view).setClickListener((com.bytedance.sdk.openadsdk.core.nativeexpress.g) bVar);
        }
        com.bytedance.sdk.openadsdk.core.b.a aVar = this.f4524k;
        if (aVar != null && (aVar instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.f) && (view instanceof NativeExpressView)) {
            ((NativeExpressView) view).setClickCreativeListener((com.bytedance.sdk.openadsdk.core.nativeexpress.f) aVar);
        }
        PAGMediaView pAGMediaView = new PAGMediaView(this.f4515b) { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.a.5
            @Override // android.view.View
            public void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                if (view instanceof NativeExpressView) {
                    return;
                }
                a(z);
            }

            private void a(boolean z) {
                if (this.f4474a != null) {
                    com.bytedance.sdk.openadsdk.n.a.e.a(com.bytedance.sdk.openadsdk.n.a.e.a(this.f4474a), z ? 4 : 8);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
            public void setVideoAdListener(PAGVideoAdListener pAGVideoAdListener) {
                super.setVideoAdListener(pAGVideoAdListener);
                a.this.a(pAGVideoAdListener);
            }

            @Override // android.view.ViewGroup, android.view.View
            protected void onAttachedToWindow() {
                super.onAttachedToWindow();
                com.bytedance.sdk.openadsdk.utils.c.a(this, a.this.f4514a);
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
            this.f4522i = (NativeExpressView) view;
        }
        return pAGMediaView;
    }

    public View j() {
        if (o.a() == null) {
            l.e("TTNativeAdImpl", "getAdLogoView mContext == null");
            return null;
        }
        ImageView imageView = new ImageView(o.a());
        imageView.setImageResource(s.d(o.a(), "tt_ad_logo_new"));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.a.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.l();
            }
        });
        return imageView;
    }

    public View k() {
        q qVar;
        if (o.a() == null || (qVar = this.f4514a) == null) {
            l.e("TTNativeAdImpl", "getAdChoicesView mContext == null");
            return null;
        }
        if (!qVar.at() || !this.f4514a.h()) {
            return null;
        }
        ImageView imageView = new ImageView(o.a());
        com.bytedance.sdk.openadsdk.k.c.a().a((int) ad.a(o.a(), 14.0f, true), imageView, this.f4514a);
        return imageView;
    }

    public void l() {
        Context context = this.f4515b;
        if (context != null) {
            TTWebsiteActivity.a(context, this.f4514a, this.f4516c);
        }
    }

    public void a(PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b bVar;
        if (this.f4514a.u() == 2 && q.c(this.f4514a) && (bVar = this.f4520g) != null && (bVar instanceof com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.a)) {
            NativeExpressVideoView nativeExpressVideoView = (NativeExpressVideoView) bVar.d();
            if (nativeExpressVideoView != null) {
                nativeExpressVideoView.setVideoAdListener(b(pAGVideoAdListener));
                return;
            }
            return;
        }
        b bVar2 = this.f4519f;
        if (bVar2 != null) {
            bVar2.a(b(pAGVideoAdListener));
        }
    }

    private c b(final PAGVideoAdListener pAGVideoAdListener) {
        return new c() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.a.7
            @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.c
            public void a(long j2, long j3) {
            }

            @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.c
            public void a(PAGNativeAd pAGNativeAd) {
            }

            @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.c
            public void d(PAGNativeAd pAGNativeAd) {
            }

            @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.c
            public void a(int i2, int i3) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.c
            public void b(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.c
            public void c(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.c
            public void e(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }
        };
    }

    public void m() {
        com.bytedance.sdk.openadsdk.core.g.f fVar;
        WeakReference<com.bytedance.sdk.openadsdk.core.g.f> weakReference = this.f4527n;
        if (weakReference == null || (fVar = weakReference.get()) == null) {
            return;
        }
        fVar.a(13);
    }

    public void a(com.bytedance.sdk.openadsdk.core.g.f fVar) {
        this.f4527n = new WeakReference<>(fVar);
    }
}
