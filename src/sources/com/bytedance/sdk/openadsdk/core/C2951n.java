package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2526j;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.apiImpl.feed.C2676a;
import com.bytedance.sdk.openadsdk.apiImpl.feed.InterfaceC2681f;
import com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.C2683b;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2974f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2975g;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.p240b.C2857b;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p278n.p279a.C3151e;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3166ae;
import com.bytedance.sdk.openadsdk.utils.C3185t;
import com.com.bytedance.overseas.sdk.p280a.C3195d;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: InteractionManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.n */
/* loaded from: classes2.dex */
public class C2951n {

    /* renamed from: a */
    private final AbstractC2944q f11543a;

    /* renamed from: b */
    private InterfaceC3194c f11544b;

    /* renamed from: c */
    private final Context f11545c;

    /* renamed from: d */
    private final PAGNativeAd f11546d;

    /* renamed from: f */
    private final String f11548f;

    /* renamed from: g */
    private InterfaceC2681f f11549g;

    /* renamed from: h */
    private long f11550h;

    /* renamed from: j */
    private final C2676a f11552j;

    /* renamed from: k */
    private InterfaceC1930c f11553k;

    /* renamed from: m */
    private C2857b f11555m;

    /* renamed from: n */
    private C2856a f11556n;

    /* renamed from: e */
    private List<View> f11547e = new ArrayList();

    /* renamed from: i */
    private final C2729g f11551i = new C2729g();

    /* renamed from: l */
    private final AtomicBoolean f11554l = new AtomicBoolean(false);

    /* renamed from: a */
    public C2729g m16534a() {
        return this.f11551i;
    }

    public C2951n(Context context, PAGNativeAd pAGNativeAd, AbstractC2944q abstractC2944q, String str, C2676a c2676a) {
        this.f11546d = pAGNativeAd;
        this.f11543a = abstractC2944q;
        this.f11545c = context;
        this.f11548f = str;
        this.f11552j = c2676a;
        if (abstractC2944q.mo16238M() == 4) {
            this.f11544b = C3195d.m18516a(context, abstractC2944q, str);
        }
    }

    /* renamed from: a */
    public void m16535a(View view, int i2) {
        InterfaceC2681f interfaceC2681f = this.f11549g;
        if (interfaceC2681f != null) {
            interfaceC2681f.mo14085b(view, this.f11546d);
        }
    }

    /* renamed from: a */
    public void m16536a(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, InterfaceC2681f interfaceC2681f) {
        m16512a(viewGroup, list, list2, list3, interfaceC2681f);
        m16509a(viewGroup, view);
        m16511a(viewGroup, list2, list3);
    }

    /* renamed from: a */
    private void m16512a(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, InterfaceC2681f interfaceC2681f) {
        this.f11549g = interfaceC2681f;
        viewGroup.addOnLayoutChangeListener(new a(this.f11551i, viewGroup));
        this.f11547e = list;
        m16519a(list2, (AbstractViewOnClickListenerC2858c) null);
        if (list != null) {
            for (View view : this.f11547e) {
                if (view != null) {
                    view.setTag(520093762, true);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        m16519a(list3, (AbstractViewOnClickListenerC2858c) null);
    }

    /* renamed from: a */
    private void m16519a(List<View> list, AbstractViewOnClickListenerC2858c abstractViewOnClickListenerC2858c) {
        if (C2526j.m13464b(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(abstractViewOnClickListenerC2858c);
                    view.setOnTouchListener(abstractViewOnClickListenerC2858c);
                }
            }
        }
    }

    /* renamed from: b */
    private EmptyView m16522b(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, InterfaceC2681f interfaceC2681f) {
        this.f11549g = interfaceC2681f;
        viewGroup.addOnLayoutChangeListener(new a(this.f11551i, viewGroup));
        this.f11547e = list;
        EmptyView m16532d = m16532d(viewGroup);
        if (m16532d == null) {
            m16532d = new EmptyView(this.f11545c, viewGroup);
            viewGroup.addView(m16532d);
        }
        m16532d.m15428a();
        m16532d.setRefClickViews(list2);
        if (list != null) {
            for (View view : this.f11547e) {
                if (view != null) {
                    view.setTag(520093762, true);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        m16532d.setRefCreativeViews(list3);
        return m16532d;
    }

    /* renamed from: a */
    public void m16537a(InterfaceC1930c interfaceC1930c) {
        this.f11553k = interfaceC1930c;
        C2857b c2857b = this.f11555m;
        if (c2857b != null) {
            c2857b.m15480a(interfaceC1930c);
        }
        C2856a c2856a = this.f11556n;
        if (c2856a != null) {
            c2856a.m15480a(interfaceC1930c);
        }
    }

    /* compiled from: InteractionManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.n$a */
    private static class a implements View.OnLayoutChangeListener {

        /* renamed from: a */
        private final C2729g f11567a;

        /* renamed from: b */
        private final ViewGroup f11568b;

        public a(C2729g c2729g, ViewGroup viewGroup) {
            this.f11567a = c2729g;
            this.f11568b = viewGroup;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.f11567a.m14374a(System.currentTimeMillis(), C3047y.m17609a(this.f11568b));
        }
    }

    /* renamed from: a */
    private void m16509a(ViewGroup viewGroup, View view) {
        HashMap hashMap = new HashMap();
        hashMap.put("click_scence", 1);
        if (this.f11543a.mo16416u() == 2) {
            Context context = this.f11545c;
            AbstractC2944q abstractC2944q = this.f11543a;
            String str = this.f11548f;
            this.f11555m = new C2975g(context, abstractC2944q, str, C3164ac.m18271a(str));
        } else {
            Context context2 = this.f11545c;
            AbstractC2944q abstractC2944q2 = this.f11543a;
            String str2 = this.f11548f;
            this.f11555m = new C2857b(context2, abstractC2944q2, str2, C3164ac.m18271a(str2));
        }
        this.f11555m.m15479a(viewGroup);
        this.f11555m.m15480a(this.f11553k);
        this.f11555m.m15492b(view);
        this.f11555m.m15485a(this.f11544b);
        this.f11555m.m15482a(this.f11546d);
        this.f11555m.m15487a(hashMap);
        this.f11555m.m15483a(new C2857b.a() { // from class: com.bytedance.sdk.openadsdk.core.n.1
            @Override // com.bytedance.sdk.openadsdk.core.p240b.C2857b.a
            /* renamed from: a */
            public void mo14578a(View view2, int i2) {
                if (C2951n.this.f11549g != null) {
                    C2951n.this.f11549g.mo14083a(view2, C2951n.this.f11546d);
                }
            }
        });
        if (this.f11543a.mo16416u() == 2) {
            Context context3 = this.f11545c;
            AbstractC2944q abstractC2944q3 = this.f11543a;
            String str3 = this.f11548f;
            this.f11556n = new C2974f(context3, abstractC2944q3, str3, C3164ac.m18271a(str3));
        } else {
            Context context4 = this.f11545c;
            AbstractC2944q abstractC2944q4 = this.f11543a;
            String str4 = this.f11548f;
            this.f11556n = new C2856a(context4, abstractC2944q4, str4, C3164ac.m18271a(str4));
        }
        this.f11556n.m15479a(viewGroup);
        this.f11556n.m15480a(this.f11553k);
        this.f11556n.m15492b(view);
        this.f11556n.m15485a(this.f11544b);
        this.f11556n.m15482a(this.f11546d);
        this.f11556n.m15487a(hashMap);
        this.f11556n.m15483a(new C2857b.a() { // from class: com.bytedance.sdk.openadsdk.core.n.2
            @Override // com.bytedance.sdk.openadsdk.core.p240b.C2857b.a
            /* renamed from: a */
            public void mo14578a(View view2, int i2) {
                if (C2951n.this.f11549g != null) {
                    C2951n.this.f11549g.mo14085b(view2, C2951n.this.f11546d);
                }
                C3151e.m18175a(C2951n.this.f11543a, 9);
                C2951n.this.f11552j.m14063m();
            }
        });
    }

    /* renamed from: a */
    private void m16510a(ViewGroup viewGroup, EmptyView emptyView, List<View> list, List<View> list2) {
        C2857b c2857b = this.f11555m;
        if (c2857b == null || this.f11556n == null) {
            return;
        }
        emptyView.m15429a(list, c2857b);
        emptyView.m15429a(list2, this.f11556n);
        m16515a(this.f11555m, this.f11556n);
        m16513a(emptyView, viewGroup);
    }

    /* renamed from: a */
    private void m16511a(ViewGroup viewGroup, List<View> list, List<View> list2) {
        C2857b c2857b = this.f11555m;
        if (c2857b == null || this.f11556n == null) {
            return;
        }
        m16519a(list, c2857b);
        m16519a(list2, this.f11556n);
        m16515a(this.f11555m, this.f11556n);
        m16508a(viewGroup);
    }

    /* renamed from: a */
    private void m16515a(C2857b c2857b, C2856a c2856a) {
        if (this.f11543a.mo16416u() == 2) {
            m16526b(c2857b, c2856a);
        } else {
            m16514a(c2856a);
        }
    }

    /* renamed from: b */
    private void m16526b(C2857b c2857b, C2856a c2856a) {
        C2676a c2676a = this.f11552j;
        if (c2676a != null && c2676a.m14052b() != null) {
            NativeExpressView m14052b = this.f11552j.m14052b();
            if ((c2857b instanceof C2975g) && (c2856a instanceof C2974f)) {
                m14052b.setClickListener((C2975g) c2857b);
                m14052b.setClickCreativeListener((C2974f) c2856a);
            }
        }
        C2676a c2676a2 = this.f11552j;
        if (c2676a2 != null && c2676a2.m14043a() != null) {
            this.f11552j.m14043a().setOnClickListener(c2856a);
            this.f11552j.m14043a().setOnTouchListener(c2856a);
        }
        C2676a c2676a3 = this.f11552j;
        if (c2676a3 != null) {
            c2676a3.m14047a(c2856a);
            this.f11552j.m14048a(c2857b);
        }
    }

    /* renamed from: a */
    private void m16514a(C2856a c2856a) {
        if (C3004o.m16961aj().mo16884d(String.valueOf(this.f11543a.mo16300aZ()))) {
            C2676a c2676a = this.f11552j;
            if (c2676a != null && c2676a.m14043a() != null) {
                this.f11552j.m14043a().setOnClickListener(c2856a);
                this.f11552j.m14043a().setOnTouchListener(c2856a);
            }
            C2676a c2676a2 = this.f11552j;
            if (c2676a2 != null) {
                c2676a2.m14047a(c2856a);
                return;
            }
            return;
        }
        C2676a c2676a3 = this.f11552j;
        if (c2676a3 != null && c2676a3.m14043a() != null) {
            PAGMediaView m14043a = this.f11552j.m14043a();
            AbstractViewOnClickListenerC2858c abstractViewOnClickListenerC2858c = new AbstractViewOnClickListenerC2858c() { // from class: com.bytedance.sdk.openadsdk.core.n.3
                @Override // com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
                /* renamed from: a */
                protected void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
                    if (view instanceof PAGVideoMediaView) {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    }
                }
            };
            m14043a.setOnClickListener(abstractViewOnClickListenerC2858c);
            m14043a.setOnTouchListener(abstractViewOnClickListenerC2858c);
        }
        C2676a c2676a4 = this.f11552j;
        if (c2676a4 != null) {
            c2676a4.m14047a((C2856a) null);
        }
    }

    /* renamed from: a */
    private void m16513a(EmptyView emptyView, final ViewGroup viewGroup) {
        emptyView.setCallback(new EmptyView.InterfaceC2851a() { // from class: com.bytedance.sdk.openadsdk.core.n.4
            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.InterfaceC2851a
            /* renamed from: a */
            public void mo15432a(boolean z) {
                C2951n.this.m16520a(z, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.InterfaceC2851a
            /* renamed from: a */
            public void mo15430a() {
                C2951n.this.m16524b(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.InterfaceC2851a
            /* renamed from: b */
            public void mo15433b() {
                C2951n.this.m16523b();
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.InterfaceC2851a
            @JProtect
            /* renamed from: a */
            public void mo15431a(View view) {
                C2951n.this.m16525b(viewGroup, view);
            }
        });
    }

    /* renamed from: a */
    private void m16508a(final ViewGroup viewGroup) {
        C3166ae.m18404a(viewGroup, true, 5, new C3166ae.b() { // from class: com.bytedance.sdk.openadsdk.core.n.5
            @Override // com.bytedance.sdk.openadsdk.utils.C3166ae.b
            /* renamed from: a */
            public void mo15588a(boolean z) {
                C2951n.this.m16520a(z, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.C3166ae.b
            /* renamed from: a */
            public void mo15586a() {
                C2951n.this.m16524b(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.C3166ae.b
            /* renamed from: b */
            public void mo15589b() {
                C2951n.this.m16523b();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.C3166ae.b
            /* renamed from: a */
            public void mo15587a(View view, boolean z) {
                if (z) {
                    C2951n.this.m16525b(viewGroup, view);
                }
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16520a(final boolean z, final ViewGroup viewGroup) {
        if (C3185t.m18478u()) {
            C3162aa.m18258c(new AbstractRunnableC2513h("on_window_focus_changed_fun") { // from class: com.bytedance.sdk.openadsdk.core.n.6
                @Override // java.lang.Runnable
                public void run() {
                    C2951n.this.m16528b(z, viewGroup);
                }
            });
        } else {
            m16528b(z, viewGroup);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m16528b(boolean z, ViewGroup viewGroup) {
        AbstractC2944q abstractC2944q;
        if (z && (abstractC2944q = this.f11543a) != null && abstractC2944q.mo16343bj() && !this.f11543a.mo16348bo()) {
            this.f11543a.mo16373f(true);
            AbstractC2944q abstractC2944q2 = this.f11543a;
            C2703c.m14218a(abstractC2944q2, this.f11548f, abstractC2944q2.mo16344bk());
        }
        if (!z && this.f11550h > 0) {
            String valueOf = String.valueOf(SystemClock.elapsedRealtime() - this.f11550h);
            this.f11551i.m14374a(System.currentTimeMillis(), C3047y.m17609a(viewGroup));
            C2703c.m14231a(valueOf, this.f11543a, this.f11548f, this.f11551i);
            this.f11550h = 0L;
            return;
        }
        this.f11551i.m14374a(System.currentTimeMillis(), C3047y.m17609a(viewGroup));
        this.f11550h = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m16524b(ViewGroup viewGroup) {
        this.f11551i.m14374a(System.currentTimeMillis(), C3047y.m17609a(viewGroup));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m16523b() {
        if (this.f11550h > 0) {
            C2703c.m14231a(String.valueOf(SystemClock.elapsedRealtime() - this.f11550h), this.f11543a, this.f11548f, this.f11551i);
            this.f11550h = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m16525b(ViewGroup viewGroup, View view) {
        if (this.f11554l.get()) {
            return;
        }
        this.f11554l.set(true);
        if (this.f11546d instanceof C2683b) {
            NativeExpressView m14052b = this.f11552j.m14052b();
            if (m14052b != null) {
                m14052b.m16599i();
            }
            ((C2683b) this.f11546d).m14101a(true);
        }
        this.f11551i.m14374a(System.currentTimeMillis(), C3047y.m17609a(viewGroup));
        this.f11550h = SystemClock.elapsedRealtime();
        m16530c(viewGroup);
        InterfaceC2681f interfaceC2681f = this.f11549g;
        if (interfaceC2681f != null) {
            interfaceC2681f.mo14084a(this.f11546d);
        }
        if (this.f11543a.mo16308ah()) {
            C3164ac.m18280a(this.f11543a, view);
        }
        if (this.f11543a.mo16321au() != null) {
            this.f11543a.mo16321au().m15680a().m15802a(0L);
        }
    }

    /* renamed from: c */
    private void m16530c(ViewGroup viewGroup) {
        AbstractC2944q abstractC2944q;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f11547e != null) {
                JSONArray jSONArray = new JSONArray();
                for (View view : this.f11547e) {
                    if (view != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("width", view.getWidth());
                            jSONObject2.put("height", view.getHeight());
                            jSONObject2.put("alpha", view.getAlpha());
                        } catch (Throwable unused) {
                        }
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("image_view", jSONArray.toString());
            }
            if (viewGroup != null) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("width", viewGroup.getWidth());
                    jSONObject3.put("height", viewGroup.getHeight());
                    jSONObject3.put("alpha", viewGroup.getAlpha());
                } catch (Throwable unused2) {
                }
                jSONObject.put("root_view", jSONObject3.toString());
            }
            if (this.f11552j.m14058h() != null) {
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("width", C3165ad.m18383c(this.f11545c, r11.getWidth()) * 1.0f);
                    jSONObject4.put("height", C3165ad.m18383c(this.f11545c, r11.getHeight()) * 1.0f);
                } catch (Throwable unused3) {
                }
                jSONObject.put("media_view", jSONObject4.toString());
            }
            if (this.f11552j.m14052b() != null && (abstractC2944q = this.f11543a) != null) {
                jSONObject.put("dynamic_show_type", abstractC2944q.mo16425x());
            }
            C2703c.m14226a(this.f11543a, this.f11548f, jSONObject);
        } catch (JSONException e2) {
            C2528l.m13483c("InteractionManager", "onShowFun json error", e2);
        }
    }

    /* renamed from: d */
    private EmptyView m16532d(ViewGroup viewGroup) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }
}
