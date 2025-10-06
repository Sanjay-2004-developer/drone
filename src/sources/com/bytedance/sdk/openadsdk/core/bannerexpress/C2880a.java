package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.graphics.Color;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2151c;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C3047y;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.InterfaceC3005t;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2973e;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2974f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2975g;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.dislike.C3056b;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3166ae;
import com.bytedance.sdk.openadsdk.utils.C3167b;
import com.bytedance.sdk.openadsdk.utils.C3183r;
import com.bytedance.sdk.openadsdk.utils.C3188w;
import com.com.bytedance.overseas.sdk.p280a.C3195d;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PAGBannerAdImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.bannerexpress.a */
/* loaded from: classes2.dex */
public class C2880a extends PAGBannerAd implements HandlerC2540x.a {

    /* renamed from: a */
    protected BannerExpressView f10897a;

    /* renamed from: b */
    protected final Context f10898b;

    /* renamed from: c */
    protected AbstractC2944q f10899c;

    /* renamed from: d */
    protected AdSlot f10900d;

    /* renamed from: e */
    TTDislikeDialogAbstract f10901e;

    /* renamed from: g */
    private final boolean f10903g;

    /* renamed from: h */
    private PAGBannerAdWrapperListener f10904h;

    /* renamed from: i */
    private int f10905i;

    /* renamed from: k */
    private C3056b f10907k;

    /* renamed from: l */
    private InterfaceC3194c f10908l;

    /* renamed from: m */
    private HandlerC2540x f10909m;

    /* renamed from: n */
    private InterfaceC3005t.a f10910n;

    /* renamed from: p */
    private boolean f10912p;

    /* renamed from: q */
    private boolean f10913q;

    /* renamed from: s */
    private NativeExpressView f10915s;

    /* renamed from: j */
    private int f10906j = 0;

    /* renamed from: o */
    private final Queue<Long> f10911o = new LinkedList();

    /* renamed from: r */
    private String f10914r = "banner_ad";

    /* renamed from: t */
    private final AtomicBoolean f10916t = new AtomicBoolean(false);

    /* renamed from: f */
    protected final View.OnAttachStateChangeListener f10902f = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.a.1
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            C2880a c2880a = C2880a.this;
            c2880a.m15584a(c2880a.f10897a.getCurView(), C2880a.this.f10899c);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            C2880a.this.f10897a.m15532c();
        }
    };

    /* compiled from: PAGBannerAdImpl.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.bannerexpress.a$a */
    public interface a {
        /* renamed from: a */
        void mo14111a();
    }

    public C2880a(Context context, AbstractC2944q abstractC2944q, AdSlot adSlot) {
        this.f10898b = context;
        this.f10899c = abstractC2944q;
        this.f10900d = adSlot;
        mo15583a(context, abstractC2944q, adSlot);
        this.f10903g = false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d2) {
        if (this.f10912p) {
            return;
        }
        C3188w.m18489a(this.f10899c, d2);
        this.f10912p = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d2, String str, String str2) {
        if (this.f10913q) {
            return;
        }
        C3188w.m18490a(this.f10899c, d2, str, str2);
        this.f10913q = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        AbstractC2944q abstractC2944q = this.f10899c;
        if (abstractC2944q != null) {
            return abstractC2944q.mo16309ai();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionCallback(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        C2881b c2881b = new C2881b(pAGBannerAdInteractionCallback);
        this.f10904h = c2881b;
        this.f10897a.setExpressInteractionListener(c2881b);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionListener(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        C2881b c2881b = new C2881b(pAGBannerAdInteractionListener);
        this.f10904h = c2881b;
        this.f10897a.setExpressInteractionListener(c2881b);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public View getBannerView() {
        C3167b.m18408a(this.f10899c);
        return this.f10897a;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void destroy() {
        if (this.f10897a != null) {
            C2528l.m13477b("PAGBannerAdImpl", "PAGBanner destroy");
            try {
                this.f10897a.m15532c();
                this.f10897a.removeOnAttachStateChangeListener(this.f10902f);
            } catch (Throwable unused) {
            }
        }
        m15574e();
    }

    /* renamed from: a */
    public void mo15583a(Context context, AbstractC2944q abstractC2944q, AdSlot adSlot) {
        BannerExpressView bannerExpressView = new BannerExpressView(context, abstractC2944q, adSlot);
        this.f10897a = bannerExpressView;
        bannerExpressView.addOnAttachStateChangeListener(this.f10902f);
    }

    /* renamed from: a */
    protected void m15584a(final NativeExpressView nativeExpressView, final AbstractC2944q abstractC2944q) {
        final EmptyView emptyView;
        if (nativeExpressView == null || abstractC2944q == null) {
            return;
        }
        this.f10899c = abstractC2944q;
        this.f10908l = m15555a(abstractC2944q);
        this.f10915s = nativeExpressView;
        final String m18451a = C3183r.m18451a();
        final a m15582a = m15582a();
        nativeExpressView.setClosedListenerKey(m18451a);
        nativeExpressView.setBannerClickClosedListener(m15582a);
        nativeExpressView.setBackupListener(new InterfaceC2151c() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.a.2
            @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2151c
            /* renamed from: a */
            public boolean mo11420a(ViewGroup viewGroup, int i2) {
                try {
                    nativeExpressView.m16603m();
                    if (C2880a.this.f10899c.mo16320at()) {
                        VastBannerBackupView vastBannerBackupView = new VastBannerBackupView(nativeExpressView.getContext());
                        vastBannerBackupView.setClosedListenerKey(m18451a);
                        vastBannerBackupView.m15551a(C2880a.this.f10899c, nativeExpressView, C2880a.this.f10908l);
                        vastBannerBackupView.setDislikeInner(C2880a.this.f10907k);
                        vastBannerBackupView.setDislikeOuter(C2880a.this.f10901e);
                        vastBannerBackupView.setAdInteractionListener(C2880a.this.f10904h);
                        nativeExpressView.setVastVideoHelper(vastBannerBackupView);
                        return true;
                    }
                    BannerExpressBackupView bannerExpressBackupView = new BannerExpressBackupView(nativeExpressView.getContext());
                    bannerExpressBackupView.setClosedListenerKey(m18451a);
                    bannerExpressBackupView.m15522a(C2880a.this.f10899c, nativeExpressView, C2880a.this.f10908l);
                    bannerExpressBackupView.setDislikeInner(C2880a.this.f10907k);
                    bannerExpressBackupView.setDislikeOuter(C2880a.this.f10901e);
                    bannerExpressBackupView.setAdInteractionListener(C2880a.this.f10904h);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
        if (!this.f10903g) {
            EmptyView m15552a = m15552a(nativeExpressView);
            if (m15552a == null) {
                m15552a = new EmptyView(this.f10898b, nativeExpressView);
                nativeExpressView.addView(m15552a);
            }
            emptyView = m15552a;
            emptyView.setCallback(new EmptyView.InterfaceC2851a() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.a.3
                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.InterfaceC2851a
                /* renamed from: a */
                public void mo15432a(boolean z) {
                    C2880a.this.m15562a(z, abstractC2944q);
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.InterfaceC2851a
                /* renamed from: a */
                public void mo15430a() {
                    C2880a.this.m15569c();
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.InterfaceC2851a
                /* renamed from: b */
                public void mo15433b() {
                    C2880a.this.m15557a(emptyView, false, abstractC2944q);
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.InterfaceC2851a
                /* renamed from: a */
                public void mo15431a(View view) {
                    if (C2880a.this.f10916t.compareAndSet(false, true)) {
                        C2880a.this.m15556a(view, nativeExpressView, abstractC2944q, m18451a, m15582a);
                    }
                }
            });
        } else {
            C3166ae.m18404a(nativeExpressView, true, 1, new C3166ae.b() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.a.4
                @Override // com.bytedance.sdk.openadsdk.utils.C3166ae.b
                /* renamed from: a */
                public void mo15588a(boolean z) {
                    C2880a.this.m15562a(z, abstractC2944q);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.C3166ae.b
                /* renamed from: a */
                public void mo15586a() {
                    C2880a.this.m15569c();
                }

                @Override // com.bytedance.sdk.openadsdk.utils.C3166ae.b
                /* renamed from: b */
                public void mo15589b() {
                    C2880a.this.m15557a((EmptyView) null, true, abstractC2944q);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.C3166ae.b
                /* renamed from: a */
                public void mo15587a(View view, boolean z) {
                    if (z && C2880a.this.f10916t.compareAndSet(false, true)) {
                        C2880a.this.m15556a(view, nativeExpressView, abstractC2944q, m18451a, m15582a);
                    }
                }
            }, null);
            emptyView = null;
        }
        C2975g c2975g = new C2975g(this.f10898b, abstractC2944q, this.f10914r, 2);
        c2975g.m15479a(nativeExpressView);
        c2975g.m15481a(this);
        c2975g.m15485a(this.f10908l);
        nativeExpressView.setClickListener(c2975g);
        C2974f c2974f = new C2974f(this.f10898b, abstractC2944q, this.f10914r, 2);
        c2974f.m15479a((View) nativeExpressView);
        c2974f.m15481a(this);
        NativeExpressView nativeExpressView2 = this.f10915s;
        if (nativeExpressView2 instanceof NativeExpressVideoView) {
            c2974f.m15480a(((NativeExpressVideoView) nativeExpressView2).getVideoController());
        }
        c2974f.m15485a(this.f10908l);
        nativeExpressView.setClickCreativeListener(c2974f);
        if (this.f10903g) {
            return;
        }
        emptyView.setNeedCheckingShow(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15562a(boolean z, AbstractC2944q abstractC2944q) {
        if (z) {
            if (this.f10899c.mo16343bj() && !this.f10899c.mo16348bo()) {
                this.f10899c.mo16373f(true);
                AbstractC2944q abstractC2944q2 = this.f10899c;
                C2703c.m14218a(abstractC2944q2, this.f10914r, abstractC2944q2.mo16344bk());
            }
            m15576f();
            C2528l.m13473a("PAGBannerAdImpl", "banner_ad", "Get focus, start timing");
        } else {
            m15574e();
            C2528l.m13473a("PAGBannerAdImpl", "banner_ad", "Lose focus, stop timing");
        }
        C3162aa.m18256b(new b(z, abstractC2944q, this), 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m15569c() {
        m15585b();
        m15576f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15557a(EmptyView emptyView, boolean z, AbstractC2944q abstractC2944q) {
        BannerExpressView bannerExpressView = this.f10897a;
        if (bannerExpressView != null) {
            if (!z && emptyView != null && emptyView == m15552a(bannerExpressView.getCurView())) {
                m15574e();
            } else if (z) {
                m15574e();
            }
        }
        m15565b(abstractC2944q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15556a(View view, NativeExpressView nativeExpressView, AbstractC2944q abstractC2944q, String str, a aVar) {
        C2922h.m15900b().m15913a(str, aVar);
        C2528l.m13473a("PAGBannerAdImpl", "banner_ad", "ExpressView SHOW");
        Queue<Long> queue = this.f10911o;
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
            C2703c.m14226a(abstractC2944q, this.f10914r, jSONObject);
        } catch (JSONException unused2) {
            C2528l.m13490e("PAGBannerAdImpl", "onShowFun json error");
        }
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.f10904h;
        if (pAGBannerAdWrapperListener != null) {
            pAGBannerAdWrapperListener.onAdShow(view, abstractC2944q.mo16238M());
        }
        if (abstractC2944q.mo16308ah()) {
            C3164ac.m18280a(abstractC2944q, view);
        }
        m15576f();
        BannerExpressView bannerExpressView = this.f10897a;
        if (bannerExpressView == null || bannerExpressView.getCurView() == null) {
            return;
        }
        this.f10897a.getCurView().m16601k();
        this.f10897a.getCurView().m16599i();
    }

    /* renamed from: a */
    private InterfaceC3194c m15555a(AbstractC2944q abstractC2944q) {
        if (abstractC2944q.mo16238M() == 4) {
            return C3195d.m18516a(this.f10898b, abstractC2944q, this.f10914r);
        }
        return null;
    }

    /* compiled from: PAGBannerAdImpl.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.bannerexpress.a$b */
    private static class b extends AbstractRunnableC2513h {

        /* renamed from: a */
        boolean f10935a;

        /* renamed from: b */
        AbstractC2944q f10936b;

        /* renamed from: c */
        WeakReference<C2880a> f10937c;

        b(boolean z, AbstractC2944q abstractC2944q, C2880a c2880a) {
            super("ReportWindowFocusChangedAdShow");
            this.f10935a = z;
            this.f10936b = abstractC2944q;
            this.f10937c = new WeakReference<>(c2880a);
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<C2880a> weakReference = this.f10937c;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f10937c.get().m15567b(this.f10935a, this.f10936b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m15567b(boolean z, AbstractC2944q abstractC2944q) {
        Long poll;
        try {
            if (z) {
                this.f10911o.offer(Long.valueOf(System.currentTimeMillis()));
            } else if (this.f10911o.size() > 0 && this.f10915s != null && (poll = this.f10911o.poll()) != null) {
                C2703c.m14231a(String.valueOf(System.currentTimeMillis() - poll.longValue()), abstractC2944q, this.f10914r, this.f10915s.getAdShowTime());
            }
        } catch (Exception e2) {
            C2528l.m13490e("PAGBannerAdImpl", e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public EmptyView m15552a(ViewGroup viewGroup) {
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

    /* renamed from: b */
    private void m15565b(AbstractC2944q abstractC2944q) {
        Queue<Long> queue = this.f10911o;
        if (queue == null || queue.size() <= 0 || abstractC2944q == null) {
            return;
        }
        try {
            long longValue = this.f10911o.poll().longValue();
            if (longValue <= 0 || this.f10915s == null) {
                return;
            }
            C2703c.m14231a(String.valueOf(System.currentTimeMillis() - longValue), abstractC2944q, this.f10914r, this.f10915s.getAdShowTime());
        } catch (Exception e2) {
            C2528l.m13490e("PAGBannerAdImpl", e2.getMessage());
        }
    }

    /* renamed from: a */
    public a m15582a() {
        return new a() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.a.5
            @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.C2880a.a
            /* renamed from: a */
            public void mo14111a() {
                EmptyView emptyView;
                int width = C2880a.this.f10915s.getWidth();
                int height = C2880a.this.f10915s.getHeight();
                View m15590a = m15590a(((double) height) >= Math.floor((((double) width) * 450.0d) / 600.0d));
                C2880a.this.f10915s.m16605o();
                if (C2880a.this.f10903g) {
                    emptyView = null;
                } else {
                    C2880a c2880a = C2880a.this;
                    emptyView = c2880a.m15552a(c2880a.f10915s);
                }
                C2880a.this.f10915s.removeAllViews();
                C2880a.this.f10915s.addView(m15590a, new ViewGroup.LayoutParams(width, height));
                C2880a.this.f10915s.setClickCreativeListener(null);
                C2880a.this.f10915s.setClickListener(null);
                if (C2985o.m16727d().mo16837E() == 1) {
                    C2880a.this.m15574e();
                } else if (C2880a.this.f10905i != 0 && !C2880a.this.f10903g && emptyView != null) {
                    C2880a.this.f10915s.addView(emptyView);
                }
                if (C2880a.this.f10904h != null) {
                    C2880a.this.f10904h.onAdDismissed();
                }
            }

            /* renamed from: a */
            private View m15590a(boolean z) {
                PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(C2880a.this.f10898b);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                pAGFrameLayout.setBackgroundColor(-1);
                pAGFrameLayout.setLayoutParams(layoutParams);
                View view = new View(C2880a.this.f10898b);
                ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                view.setAlpha(0.3f);
                view.setBackgroundColor(Color.parseColor("#F3F7F8"));
                pAGFrameLayout.addView(view, layoutParams2);
                PAGFrameLayout pAGFrameLayout2 = new PAGFrameLayout(C2880a.this.f10898b);
                ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                if (z) {
                    pAGFrameLayout2.setBackground(C2535s.m13528c(C2880a.this.f10898b, "tt_ad_closed_background_300_250"));
                } else {
                    pAGFrameLayout2.setBackground(C2535s.m13528c(C2880a.this.f10898b, "tt_ad_closed_background_320_50"));
                }
                pAGFrameLayout.addView(pAGFrameLayout2, layoutParams3);
                PAGImageView pAGImageView = new PAGImageView(C2880a.this.f10898b);
                pAGImageView.setId(520093739);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                if (z) {
                    int m18372b = C3165ad.m18372b(C2880a.this.f10898b, 16.0f);
                    layoutParams4.width = C3165ad.m18372b(C2880a.this.f10898b, 77.0f);
                    layoutParams4.height = C3165ad.m18372b(C2880a.this.f10898b, 14.0f);
                    layoutParams4.leftMargin = m18372b;
                    layoutParams4.topMargin = m18372b;
                } else {
                    int m18372b2 = C3165ad.m18372b(C2880a.this.f10898b, 8.0f);
                    layoutParams4.width = C3165ad.m18372b(C2880a.this.f10898b, 45.0f);
                    layoutParams4.height = C3165ad.m18372b(C2880a.this.f10898b, 8.18f);
                    layoutParams4.leftMargin = m18372b2;
                    layoutParams4.topMargin = m18372b2;
                }
                pAGImageView.setImageResource(C2535s.m13529d(C2880a.this.f10898b, "tt_ad_closed_logo_red"));
                pAGFrameLayout2.addView(pAGImageView, layoutParams4);
                PAGTextView pAGTextView = new PAGTextView(C2880a.this.f10898b);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams5.gravity = 17;
                pAGTextView.setAlpha(0.5f);
                pAGTextView.setLines(1);
                pAGTextView.setText(C2535s.m13523a(C2880a.this.f10898b, "tt_ad_is_closed"));
                if (z) {
                    pAGTextView.setTextSize(18.0f);
                } else {
                    pAGTextView.setTextSize(12.0f);
                }
                pAGFrameLayout2.addView(pAGTextView, layoutParams5);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.a.5.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.m13959a(C2880a.this.f10898b, C2880a.this.f10899c, C2880a.this.f10914r);
                    }
                };
                pAGImageView.setOnClickListener(onClickListener);
                pAGTextView.setOnClickListener(onClickListener);
                return pAGFrameLayout;
            }
        };
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC2540x.a
    /* renamed from: a */
    public void mo10470a(Message message) {
        if (message.what == 112202) {
            if (C3047y.m17611a(this.f10897a, 50, 1)) {
                this.f10906j += 1000;
            }
            if (this.f10906j >= this.f10905i) {
                m15571d();
                AdSlot adSlot = this.f10900d;
                adSlot.setRotateOrder(adSlot.getRotateOrder() + 1);
                this.f10906j = 0;
                m15574e();
                return;
            }
            m15576f();
        }
    }

    /* renamed from: d */
    private void m15571d() {
        C2973e.m16656a(this.f10898b).m16679a(this.f10900d, 1, null, new C2973e.a() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.a.6
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.C2973e.a
            /* renamed from: a */
            public void mo15592a(List<AbstractC2944q> list) {
                if (list == null || list.isEmpty()) {
                    C2880a.this.m15576f();
                    return;
                }
                AbstractC2944q abstractC2944q = list.get(0);
                C2880a.this.f10897a.mo15525a(abstractC2944q, C2880a.this.f10900d);
                C2880a.this.m15570c(abstractC2944q);
                C2880a.this.f10897a.m15533d();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.C2973e.a
            /* renamed from: a */
            public void mo15591a() {
                C2880a.this.m15576f();
            }
        }, 5000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m15570c(AbstractC2944q abstractC2944q) {
        if (this.f10897a.getNextView() == null || !this.f10897a.m15535f()) {
            return;
        }
        m15566b(this.f10897a.getNextView(), abstractC2944q);
        m15584a(this.f10897a.getNextView(), abstractC2944q);
    }

    /* renamed from: b */
    private void m15566b(NativeExpressView nativeExpressView, AbstractC2944q abstractC2944q) {
        if (nativeExpressView == null || abstractC2944q == null) {
            return;
        }
        if (this.f10910n != null) {
            this.f10907k.m17657a(abstractC2944q.mo16303ac(), abstractC2944q.mo16305ae());
            nativeExpressView.setDislike(this.f10907k);
        }
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.f10901e;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.setMaterialMeta(abstractC2944q.mo16303ac(), abstractC2944q.mo16305ae());
            nativeExpressView.setOuterDislike(this.f10901e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m15574e() {
        HandlerC2540x handlerC2540x = this.f10909m;
        if (handlerC2540x != null) {
            handlerC2540x.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m15576f() {
        HandlerC2540x handlerC2540x = this.f10909m;
        if (handlerC2540x != null) {
            handlerC2540x.removeCallbacksAndMessages(null);
            this.f10909m.sendEmptyMessageDelayed(112202, 1000L);
        }
    }

    /* renamed from: b */
    public void m15585b() {
        this.f10899c.m16257a(SystemClock.elapsedRealtime());
        this.f10897a.m15531b();
    }
}
