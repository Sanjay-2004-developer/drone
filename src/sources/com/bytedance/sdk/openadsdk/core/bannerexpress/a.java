package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.graphics.Color;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.e;
import com.bytedance.sdk.openadsdk.core.nativeexpress.f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.g;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.core.y;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.w;
import com.com.bytedance.overseas.sdk.a.d;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PAGBannerAdImpl.java */
/* loaded from: classes2.dex */
public class a extends PAGBannerAd implements x.a {

    /* renamed from: a, reason: collision with root package name */
    protected BannerExpressView f5944a;

    /* renamed from: b, reason: collision with root package name */
    protected final Context f5945b;

    /* renamed from: c, reason: collision with root package name */
    protected q f5946c;

    /* renamed from: d, reason: collision with root package name */
    protected AdSlot f5947d;

    /* renamed from: e, reason: collision with root package name */
    TTDislikeDialogAbstract f5948e;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f5950g;

    /* renamed from: h, reason: collision with root package name */
    private PAGBannerAdWrapperListener f5951h;

    /* renamed from: i, reason: collision with root package name */
    private int f5952i;

    /* renamed from: k, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.dislike.b f5954k;

    /* renamed from: l, reason: collision with root package name */
    private com.com.bytedance.overseas.sdk.a.c f5955l;

    /* renamed from: m, reason: collision with root package name */
    private x f5956m;

    /* renamed from: n, reason: collision with root package name */
    private t.a f5957n;

    /* renamed from: p, reason: collision with root package name */
    private boolean f5959p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f5960q;

    /* renamed from: s, reason: collision with root package name */
    private NativeExpressView f5962s;

    /* renamed from: j, reason: collision with root package name */
    private int f5953j = 0;

    /* renamed from: o, reason: collision with root package name */
    private final Queue<Long> f5958o = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    private String f5961r = "banner_ad";
    private final AtomicBoolean t = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    protected final View.OnAttachStateChangeListener f5949f = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.a.1
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            a aVar = a.this;
            aVar.a(aVar.f5944a.getCurView(), a.this.f5946c);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a.this.f5944a.c();
        }
    };

    /* compiled from: PAGBannerAdImpl.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.bannerexpress.a$a, reason: collision with other inner class name */
    public interface InterfaceC0138a {
        void a();
    }

    public a(Context context, q qVar, AdSlot adSlot) {
        this.f5945b = context;
        this.f5946c = qVar;
        this.f5947d = adSlot;
        a(context, qVar, adSlot);
        this.f5950g = false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d2) {
        if (this.f5959p) {
            return;
        }
        w.a(this.f5946c, d2);
        this.f5959p = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d2, String str, String str2) {
        if (this.f5960q) {
            return;
        }
        w.a(this.f5946c, d2, str, str2);
        this.f5960q = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        q qVar = this.f5946c;
        if (qVar != null) {
            return qVar.ai();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionCallback(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        com.bytedance.sdk.openadsdk.core.bannerexpress.b bVar = new com.bytedance.sdk.openadsdk.core.bannerexpress.b(pAGBannerAdInteractionCallback);
        this.f5951h = bVar;
        this.f5944a.setExpressInteractionListener(bVar);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionListener(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        com.bytedance.sdk.openadsdk.core.bannerexpress.b bVar = new com.bytedance.sdk.openadsdk.core.bannerexpress.b(pAGBannerAdInteractionListener);
        this.f5951h = bVar;
        this.f5944a.setExpressInteractionListener(bVar);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public View getBannerView() {
        com.bytedance.sdk.openadsdk.utils.b.a(this.f5946c);
        return this.f5944a;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void destroy() {
        if (this.f5944a != null) {
            l.b("PAGBannerAdImpl", "PAGBanner destroy");
            try {
                this.f5944a.c();
                this.f5944a.removeOnAttachStateChangeListener(this.f5949f);
            } catch (Throwable unused) {
            }
        }
        e();
    }

    public void a(Context context, q qVar, AdSlot adSlot) {
        BannerExpressView bannerExpressView = new BannerExpressView(context, qVar, adSlot);
        this.f5944a = bannerExpressView;
        bannerExpressView.addOnAttachStateChangeListener(this.f5949f);
    }

    protected void a(final NativeExpressView nativeExpressView, final q qVar) {
        final EmptyView emptyView;
        if (nativeExpressView == null || qVar == null) {
            return;
        }
        this.f5946c = qVar;
        this.f5955l = a(qVar);
        this.f5962s = nativeExpressView;
        final String a2 = r.a();
        final InterfaceC0138a a3 = a();
        nativeExpressView.setClosedListenerKey(a2);
        nativeExpressView.setBannerClickClosedListener(a3);
        nativeExpressView.setBackupListener(new com.bytedance.sdk.component.adexpress.b.c() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.a.2
            @Override // com.bytedance.sdk.component.adexpress.b.c
            public boolean a(ViewGroup viewGroup, int i2) {
                try {
                    nativeExpressView.m();
                    if (a.this.f5946c.at()) {
                        VastBannerBackupView vastBannerBackupView = new VastBannerBackupView(nativeExpressView.getContext());
                        vastBannerBackupView.setClosedListenerKey(a2);
                        vastBannerBackupView.a(a.this.f5946c, nativeExpressView, a.this.f5955l);
                        vastBannerBackupView.setDislikeInner(a.this.f5954k);
                        vastBannerBackupView.setDislikeOuter(a.this.f5948e);
                        vastBannerBackupView.setAdInteractionListener(a.this.f5951h);
                        nativeExpressView.setVastVideoHelper(vastBannerBackupView);
                        return true;
                    }
                    BannerExpressBackupView bannerExpressBackupView = new BannerExpressBackupView(nativeExpressView.getContext());
                    bannerExpressBackupView.setClosedListenerKey(a2);
                    bannerExpressBackupView.a(a.this.f5946c, nativeExpressView, a.this.f5955l);
                    bannerExpressBackupView.setDislikeInner(a.this.f5954k);
                    bannerExpressBackupView.setDislikeOuter(a.this.f5948e);
                    bannerExpressBackupView.setAdInteractionListener(a.this.f5951h);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
        if (!this.f5950g) {
            EmptyView a4 = a(nativeExpressView);
            if (a4 == null) {
                a4 = new EmptyView(this.f5945b, nativeExpressView);
                nativeExpressView.addView(a4);
            }
            emptyView = a4;
            emptyView.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.a.3
                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void a(boolean z) {
                    a.this.a(z, qVar);
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void a() {
                    a.this.c();
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void b() {
                    a.this.a(emptyView, false, qVar);
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void a(View view) {
                    if (a.this.t.compareAndSet(false, true)) {
                        a.this.a(view, nativeExpressView, qVar, a2, a3);
                    }
                }
            });
        } else {
            ae.a(nativeExpressView, true, 1, new ae.b() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.a.4
                @Override // com.bytedance.sdk.openadsdk.utils.ae.b
                public void a(boolean z) {
                    a.this.a(z, qVar);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.ae.b
                public void a() {
                    a.this.c();
                }

                @Override // com.bytedance.sdk.openadsdk.utils.ae.b
                public void b() {
                    a.this.a((EmptyView) null, true, qVar);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.ae.b
                public void a(View view, boolean z) {
                    if (z && a.this.t.compareAndSet(false, true)) {
                        a.this.a(view, nativeExpressView, qVar, a2, a3);
                    }
                }
            }, null);
            emptyView = null;
        }
        g gVar = new g(this.f5945b, qVar, this.f5961r, 2);
        gVar.a(nativeExpressView);
        gVar.a(this);
        gVar.a(this.f5955l);
        nativeExpressView.setClickListener(gVar);
        f fVar = new f(this.f5945b, qVar, this.f5961r, 2);
        fVar.a((View) nativeExpressView);
        fVar.a(this);
        NativeExpressView nativeExpressView2 = this.f5962s;
        if (nativeExpressView2 instanceof NativeExpressVideoView) {
            fVar.a(((NativeExpressVideoView) nativeExpressView2).getVideoController());
        }
        fVar.a(this.f5955l);
        nativeExpressView.setClickCreativeListener(fVar);
        if (this.f5950g) {
            return;
        }
        emptyView.setNeedCheckingShow(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, q qVar) {
        if (z) {
            if (this.f5946c.bj() && !this.f5946c.bo()) {
                this.f5946c.f(true);
                q qVar2 = this.f5946c;
                com.bytedance.sdk.openadsdk.b.c.a(qVar2, this.f5961r, qVar2.bk());
            }
            f();
            l.a("PAGBannerAdImpl", "banner_ad", "Get focus, start timing");
        } else {
            e();
            l.a("PAGBannerAdImpl", "banner_ad", "Lose focus, stop timing");
        }
        aa.b(new b(z, qVar, this), 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        b();
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(EmptyView emptyView, boolean z, q qVar) {
        BannerExpressView bannerExpressView = this.f5944a;
        if (bannerExpressView != null) {
            if (!z && emptyView != null && emptyView == a(bannerExpressView.getCurView())) {
                e();
            } else if (z) {
                e();
            }
        }
        b(qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, NativeExpressView nativeExpressView, q qVar, String str, InterfaceC0138a interfaceC0138a) {
        h.b().a(str, interfaceC0138a);
        l.a("PAGBannerAdImpl", "banner_ad", "ExpressView SHOW");
        Queue<Long> queue = this.f5958o;
        if (queue != null) {
            queue.offer(Long.valueOf(System.currentTimeMillis()));
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (nativeExpressView != null) {
                jSONObject.put("dynamic_show_type", nativeExpressView.getDynamicShowType());
            }
            if (view != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("width", view.getWidth());
                    jSONObject2.put("height", view.getHeight());
                    jSONObject2.put("alpha", view.getAlpha());
                } catch (Throwable unused) {
                }
                jSONObject.put("root_view", jSONObject2.toString());
            }
            com.bytedance.sdk.openadsdk.b.c.a(qVar, this.f5961r, jSONObject);
        } catch (JSONException unused2) {
            l.e("PAGBannerAdImpl", "onShowFun json error");
        }
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.f5951h;
        if (pAGBannerAdWrapperListener != null) {
            pAGBannerAdWrapperListener.onAdShow(view, qVar.M());
        }
        if (qVar.ah()) {
            ac.a(qVar, view);
        }
        f();
        BannerExpressView bannerExpressView = this.f5944a;
        if (bannerExpressView == null || bannerExpressView.getCurView() == null) {
            return;
        }
        this.f5944a.getCurView().k();
        this.f5944a.getCurView().i();
    }

    private com.com.bytedance.overseas.sdk.a.c a(q qVar) {
        if (qVar.M() == 4) {
            return d.a(this.f5945b, qVar, this.f5961r);
        }
        return null;
    }

    /* compiled from: PAGBannerAdImpl.java */
    private static class b extends com.bytedance.sdk.component.g.h {

        /* renamed from: a, reason: collision with root package name */
        boolean f5981a;

        /* renamed from: b, reason: collision with root package name */
        q f5982b;

        /* renamed from: c, reason: collision with root package name */
        WeakReference<a> f5983c;

        b(boolean z, q qVar, a aVar) {
            super("ReportWindowFocusChangedAdShow");
            this.f5981a = z;
            this.f5982b = qVar;
            this.f5983c = new WeakReference<>(aVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<a> weakReference = this.f5983c;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f5983c.get().b(this.f5981a, this.f5982b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z, q qVar) {
        Long poll;
        try {
            if (z) {
                this.f5958o.offer(Long.valueOf(System.currentTimeMillis()));
            } else if (this.f5958o.size() > 0 && this.f5962s != null && (poll = this.f5958o.poll()) != null) {
                com.bytedance.sdk.openadsdk.b.c.a(String.valueOf(System.currentTimeMillis() - poll.longValue()), qVar, this.f5961r, this.f5962s.getAdShowTime());
            }
        } catch (Exception e2) {
            l.e("PAGBannerAdImpl", e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EmptyView a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            try {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof EmptyView) {
                    return (EmptyView) childAt;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private void b(q qVar) {
        Queue<Long> queue = this.f5958o;
        if (queue == null || queue.size() <= 0 || qVar == null) {
            return;
        }
        try {
            long longValue = this.f5958o.poll().longValue();
            if (longValue <= 0 || this.f5962s == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.b.c.a(String.valueOf(System.currentTimeMillis() - longValue), qVar, this.f5961r, this.f5962s.getAdShowTime());
        } catch (Exception e2) {
            l.e("PAGBannerAdImpl", e2.getMessage());
        }
    }

    public InterfaceC0138a a() {
        return new InterfaceC0138a() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.a.5
            @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.a.InterfaceC0138a
            public void a() {
                EmptyView emptyView;
                int width = a.this.f5962s.getWidth();
                int height = a.this.f5962s.getHeight();
                View a2 = a(((double) height) >= Math.floor((((double) width) * 450.0d) / 600.0d));
                a.this.f5962s.o();
                if (a.this.f5950g) {
                    emptyView = null;
                } else {
                    a aVar = a.this;
                    emptyView = aVar.a(aVar.f5962s);
                }
                a.this.f5962s.removeAllViews();
                a.this.f5962s.addView(a2, new ViewGroup.LayoutParams(width, height));
                a.this.f5962s.setClickCreativeListener(null);
                a.this.f5962s.setClickListener(null);
                if (o.d().E() == 1) {
                    a.this.e();
                } else if (a.this.f5952i != 0 && !a.this.f5950g && emptyView != null) {
                    a.this.f5962s.addView(emptyView);
                }
                if (a.this.f5951h != null) {
                    a.this.f5951h.onAdDismissed();
                }
            }

            private View a(boolean z) {
                PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(a.this.f5945b);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                pAGFrameLayout.setBackgroundColor(-1);
                pAGFrameLayout.setLayoutParams(layoutParams);
                View view = new View(a.this.f5945b);
                ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                view.setAlpha(0.3f);
                view.setBackgroundColor(Color.parseColor("#F3F7F8"));
                pAGFrameLayout.addView(view, layoutParams2);
                PAGFrameLayout pAGFrameLayout2 = new PAGFrameLayout(a.this.f5945b);
                ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                if (z) {
                    pAGFrameLayout2.setBackground(s.c(a.this.f5945b, "tt_ad_closed_background_300_250"));
                } else {
                    pAGFrameLayout2.setBackground(s.c(a.this.f5945b, "tt_ad_closed_background_320_50"));
                }
                pAGFrameLayout.addView(pAGFrameLayout2, layoutParams3);
                PAGImageView pAGImageView = new PAGImageView(a.this.f5945b);
                pAGImageView.setId(520093739);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                if (z) {
                    int b2 = ad.b(a.this.f5945b, 16.0f);
                    layoutParams4.width = ad.b(a.this.f5945b, 77.0f);
                    layoutParams4.height = ad.b(a.this.f5945b, 14.0f);
                    layoutParams4.leftMargin = b2;
                    layoutParams4.topMargin = b2;
                } else {
                    int b3 = ad.b(a.this.f5945b, 8.0f);
                    layoutParams4.width = ad.b(a.this.f5945b, 45.0f);
                    layoutParams4.height = ad.b(a.this.f5945b, 8.18f);
                    layoutParams4.leftMargin = b3;
                    layoutParams4.topMargin = b3;
                }
                pAGImageView.setImageResource(s.d(a.this.f5945b, "tt_ad_closed_logo_red"));
                pAGFrameLayout2.addView(pAGImageView, layoutParams4);
                PAGTextView pAGTextView = new PAGTextView(a.this.f5945b);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams5.gravity = 17;
                pAGTextView.setAlpha(0.5f);
                pAGTextView.setLines(1);
                pAGTextView.setText(s.a(a.this.f5945b, "tt_ad_is_closed"));
                if (z) {
                    pAGTextView.setTextSize(18.0f);
                } else {
                    pAGTextView.setTextSize(12.0f);
                }
                pAGFrameLayout2.addView(pAGTextView, layoutParams5);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.a.5.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.a(a.this.f5945b, a.this.f5946c, a.this.f5961r);
                    }
                };
                pAGImageView.setOnClickListener(onClickListener);
                pAGTextView.setOnClickListener(onClickListener);
                return pAGFrameLayout;
            }
        };
    }

    @Override // com.bytedance.sdk.component.utils.x.a
    public void a(Message message) {
        if (message.what == 112202) {
            if (y.a(this.f5944a, 50, 1)) {
                this.f5953j += 1000;
            }
            if (this.f5953j >= this.f5952i) {
                d();
                AdSlot adSlot = this.f5947d;
                adSlot.setRotateOrder(adSlot.getRotateOrder() + 1);
                this.f5953j = 0;
                e();
                return;
            }
            f();
        }
    }

    private void d() {
        e.a(this.f5945b).a(this.f5947d, 1, null, new e.a() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.a.6
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e.a
            public void a(List<q> list) {
                if (list == null || list.isEmpty()) {
                    a.this.f();
                    return;
                }
                q qVar = list.get(0);
                a.this.f5944a.a(qVar, a.this.f5947d);
                a.this.c(qVar);
                a.this.f5944a.d();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e.a
            public void a() {
                a.this.f();
            }
        }, 5000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(q qVar) {
        if (this.f5944a.getNextView() == null || !this.f5944a.f()) {
            return;
        }
        b(this.f5944a.getNextView(), qVar);
        a(this.f5944a.getNextView(), qVar);
    }

    private void b(NativeExpressView nativeExpressView, q qVar) {
        if (nativeExpressView == null || qVar == null) {
            return;
        }
        if (this.f5957n != null) {
            this.f5954k.a(qVar.ac(), qVar.ae());
            nativeExpressView.setDislike(this.f5954k);
        }
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.f5948e;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.setMaterialMeta(qVar.ac(), qVar.ae());
            nativeExpressView.setOuterDislike(this.f5948e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        x xVar = this.f5956m;
        if (xVar != null) {
            xVar.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        x xVar = this.f5956m;
        if (xVar != null) {
            xVar.removeCallbacksAndMessages(null);
            this.f5956m.sendEmptyMessageDelayed(112202, 1000L);
        }
    }

    public void b() {
        this.f5946c.a(SystemClock.elapsedRealtime());
        this.f5944a.b();
    }
}
