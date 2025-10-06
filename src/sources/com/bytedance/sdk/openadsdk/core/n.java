package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.b.b;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: InteractionManager.java */
/* loaded from: classes2.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.model.q f6475a;

    /* renamed from: b, reason: collision with root package name */
    private com.com.bytedance.overseas.sdk.a.c f6476b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f6477c;

    /* renamed from: d, reason: collision with root package name */
    private final PAGNativeAd f6478d;

    /* renamed from: f, reason: collision with root package name */
    private final String f6480f;

    /* renamed from: g, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.apiImpl.feed.f f6481g;

    /* renamed from: h, reason: collision with root package name */
    private long f6482h;

    /* renamed from: j, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.apiImpl.feed.a f6484j;

    /* renamed from: k, reason: collision with root package name */
    private com.bykv.vk.openvk.component.video.api.d.c f6485k;

    /* renamed from: m, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.b.b f6487m;

    /* renamed from: n, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.b.a f6488n;

    /* renamed from: e, reason: collision with root package name */
    private List<View> f6479e = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.b.g f6483i = new com.bytedance.sdk.openadsdk.b.g();

    /* renamed from: l, reason: collision with root package name */
    private final AtomicBoolean f6486l = new AtomicBoolean(false);

    public com.bytedance.sdk.openadsdk.b.g a() {
        return this.f6483i;
    }

    public n(Context context, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.model.q qVar, String str, com.bytedance.sdk.openadsdk.apiImpl.feed.a aVar) {
        this.f6478d = pAGNativeAd;
        this.f6475a = qVar;
        this.f6477c = context;
        this.f6480f = str;
        this.f6484j = aVar;
        if (qVar.M() == 4) {
            this.f6476b = com.com.bytedance.overseas.sdk.a.d.a(context, qVar, str);
        }
    }

    public void a(View view, int i2) {
        com.bytedance.sdk.openadsdk.apiImpl.feed.f fVar = this.f6481g;
        if (fVar != null) {
            fVar.b(view, this.f6478d);
        }
    }

    public void a(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, com.bytedance.sdk.openadsdk.apiImpl.feed.f fVar) {
        a(viewGroup, list, list2, list3, fVar);
        a(viewGroup, view);
        a(viewGroup, list2, list3);
    }

    private void a(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.sdk.openadsdk.apiImpl.feed.f fVar) {
        this.f6481g = fVar;
        viewGroup.addOnLayoutChangeListener(new a(this.f6483i, viewGroup));
        this.f6479e = list;
        a(list2, (com.bytedance.sdk.openadsdk.core.b.c) null);
        if (list != null) {
            for (View view : this.f6479e) {
                if (view != null) {
                    view.setTag(520093762, true);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        a(list3, (com.bytedance.sdk.openadsdk.core.b.c) null);
    }

    private void a(List<View> list, com.bytedance.sdk.openadsdk.core.b.c cVar) {
        if (com.bytedance.sdk.component.utils.j.b(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(cVar);
                    view.setOnTouchListener(cVar);
                }
            }
        }
    }

    private EmptyView b(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.sdk.openadsdk.apiImpl.feed.f fVar) {
        this.f6481g = fVar;
        viewGroup.addOnLayoutChangeListener(new a(this.f6483i, viewGroup));
        this.f6479e = list;
        EmptyView d2 = d(viewGroup);
        if (d2 == null) {
            d2 = new EmptyView(this.f6477c, viewGroup);
            viewGroup.addView(d2);
        }
        d2.a();
        d2.setRefClickViews(list2);
        if (list != null) {
            for (View view : this.f6479e) {
                if (view != null) {
                    view.setTag(520093762, true);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        d2.setRefCreativeViews(list3);
        return d2;
    }

    public void a(com.bykv.vk.openvk.component.video.api.d.c cVar) {
        this.f6485k = cVar;
        com.bytedance.sdk.openadsdk.core.b.b bVar = this.f6487m;
        if (bVar != null) {
            bVar.a(cVar);
        }
        com.bytedance.sdk.openadsdk.core.b.a aVar = this.f6488n;
        if (aVar != null) {
            aVar.a(cVar);
        }
    }

    /* compiled from: InteractionManager.java */
    private static class a implements View.OnLayoutChangeListener {

        /* renamed from: a, reason: collision with root package name */
        private final com.bytedance.sdk.openadsdk.b.g f6499a;

        /* renamed from: b, reason: collision with root package name */
        private final ViewGroup f6500b;

        public a(com.bytedance.sdk.openadsdk.b.g gVar, ViewGroup viewGroup) {
            this.f6499a = gVar;
            this.f6500b = viewGroup;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.f6499a.a(System.currentTimeMillis(), y.a(this.f6500b));
        }
    }

    private void a(ViewGroup viewGroup, View view) {
        HashMap hashMap = new HashMap();
        hashMap.put("click_scence", 1);
        if (this.f6475a.u() == 2) {
            Context context = this.f6477c;
            com.bytedance.sdk.openadsdk.core.model.q qVar = this.f6475a;
            String str = this.f6480f;
            this.f6487m = new com.bytedance.sdk.openadsdk.core.nativeexpress.g(context, qVar, str, ac.a(str));
        } else {
            Context context2 = this.f6477c;
            com.bytedance.sdk.openadsdk.core.model.q qVar2 = this.f6475a;
            String str2 = this.f6480f;
            this.f6487m = new com.bytedance.sdk.openadsdk.core.b.b(context2, qVar2, str2, ac.a(str2));
        }
        this.f6487m.a(viewGroup);
        this.f6487m.a(this.f6485k);
        this.f6487m.b(view);
        this.f6487m.a(this.f6476b);
        this.f6487m.a(this.f6478d);
        this.f6487m.a(hashMap);
        this.f6487m.a(new b.a() { // from class: com.bytedance.sdk.openadsdk.core.n.1
            @Override // com.bytedance.sdk.openadsdk.core.b.b.a
            public void a(View view2, int i2) {
                if (n.this.f6481g != null) {
                    n.this.f6481g.a(view2, n.this.f6478d);
                }
            }
        });
        if (this.f6475a.u() == 2) {
            Context context3 = this.f6477c;
            com.bytedance.sdk.openadsdk.core.model.q qVar3 = this.f6475a;
            String str3 = this.f6480f;
            this.f6488n = new com.bytedance.sdk.openadsdk.core.nativeexpress.f(context3, qVar3, str3, ac.a(str3));
        } else {
            Context context4 = this.f6477c;
            com.bytedance.sdk.openadsdk.core.model.q qVar4 = this.f6475a;
            String str4 = this.f6480f;
            this.f6488n = new com.bytedance.sdk.openadsdk.core.b.a(context4, qVar4, str4, ac.a(str4));
        }
        this.f6488n.a(viewGroup);
        this.f6488n.a(this.f6485k);
        this.f6488n.b(view);
        this.f6488n.a(this.f6476b);
        this.f6488n.a(this.f6478d);
        this.f6488n.a(hashMap);
        this.f6488n.a(new b.a() { // from class: com.bytedance.sdk.openadsdk.core.n.2
            @Override // com.bytedance.sdk.openadsdk.core.b.b.a
            public void a(View view2, int i2) {
                if (n.this.f6481g != null) {
                    n.this.f6481g.b(view2, n.this.f6478d);
                }
                com.bytedance.sdk.openadsdk.n.a.e.a(n.this.f6475a, 9);
                n.this.f6484j.m();
            }
        });
    }

    private void a(ViewGroup viewGroup, EmptyView emptyView, List<View> list, List<View> list2) {
        com.bytedance.sdk.openadsdk.core.b.b bVar = this.f6487m;
        if (bVar == null || this.f6488n == null) {
            return;
        }
        emptyView.a(list, bVar);
        emptyView.a(list2, this.f6488n);
        a(this.f6487m, this.f6488n);
        a(emptyView, viewGroup);
    }

    private void a(ViewGroup viewGroup, List<View> list, List<View> list2) {
        com.bytedance.sdk.openadsdk.core.b.b bVar = this.f6487m;
        if (bVar == null || this.f6488n == null) {
            return;
        }
        a(list, bVar);
        a(list2, this.f6488n);
        a(this.f6487m, this.f6488n);
        a(viewGroup);
    }

    private void a(com.bytedance.sdk.openadsdk.core.b.b bVar, com.bytedance.sdk.openadsdk.core.b.a aVar) {
        if (this.f6475a.u() == 2) {
            b(bVar, aVar);
        } else {
            a(aVar);
        }
    }

    private void b(com.bytedance.sdk.openadsdk.core.b.b bVar, com.bytedance.sdk.openadsdk.core.b.a aVar) {
        com.bytedance.sdk.openadsdk.apiImpl.feed.a aVar2 = this.f6484j;
        if (aVar2 != null && aVar2.b() != null) {
            NativeExpressView b2 = this.f6484j.b();
            if ((bVar instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.g) && (aVar instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.f)) {
                b2.setClickListener((com.bytedance.sdk.openadsdk.core.nativeexpress.g) bVar);
                b2.setClickCreativeListener((com.bytedance.sdk.openadsdk.core.nativeexpress.f) aVar);
            }
        }
        com.bytedance.sdk.openadsdk.apiImpl.feed.a aVar3 = this.f6484j;
        if (aVar3 != null && aVar3.a() != null) {
            this.f6484j.a().setOnClickListener(aVar);
            this.f6484j.a().setOnTouchListener(aVar);
        }
        com.bytedance.sdk.openadsdk.apiImpl.feed.a aVar4 = this.f6484j;
        if (aVar4 != null) {
            aVar4.a(aVar);
            this.f6484j.a(bVar);
        }
    }

    private void a(com.bytedance.sdk.openadsdk.core.b.a aVar) {
        if (com.bytedance.sdk.openadsdk.core.settings.o.aj().d(String.valueOf(this.f6475a.aZ()))) {
            com.bytedance.sdk.openadsdk.apiImpl.feed.a aVar2 = this.f6484j;
            if (aVar2 != null && aVar2.a() != null) {
                this.f6484j.a().setOnClickListener(aVar);
                this.f6484j.a().setOnTouchListener(aVar);
            }
            com.bytedance.sdk.openadsdk.apiImpl.feed.a aVar3 = this.f6484j;
            if (aVar3 != null) {
                aVar3.a(aVar);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.apiImpl.feed.a aVar4 = this.f6484j;
        if (aVar4 != null && aVar4.a() != null) {
            PAGMediaView a2 = this.f6484j.a();
            com.bytedance.sdk.openadsdk.core.b.c cVar = new com.bytedance.sdk.openadsdk.core.b.c() { // from class: com.bytedance.sdk.openadsdk.core.n.3
                @Override // com.bytedance.sdk.openadsdk.core.b.c
                protected void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean z) {
                    if (view instanceof PAGVideoMediaView) {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    }
                }
            };
            a2.setOnClickListener(cVar);
            a2.setOnTouchListener(cVar);
        }
        com.bytedance.sdk.openadsdk.apiImpl.feed.a aVar5 = this.f6484j;
        if (aVar5 != null) {
            aVar5.a((com.bytedance.sdk.openadsdk.core.b.a) null);
        }
    }

    private void a(EmptyView emptyView, final ViewGroup viewGroup) {
        emptyView.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.core.n.4
            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(boolean z) {
                n.this.a(z, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a() {
                n.this.b(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void b() {
                n.this.b();
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            @JProtect
            public void a(View view) {
                n.this.b(viewGroup, view);
            }
        });
    }

    private void a(final ViewGroup viewGroup) {
        ae.a(viewGroup, true, 5, new ae.b() { // from class: com.bytedance.sdk.openadsdk.core.n.5
            @Override // com.bytedance.sdk.openadsdk.utils.ae.b
            public void a(boolean z) {
                n.this.a(z, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.ae.b
            public void a() {
                n.this.b(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.ae.b
            public void b() {
                n.this.b();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.ae.b
            public void a(View view, boolean z) {
                if (z) {
                    n.this.b(viewGroup, view);
                }
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final boolean z, final ViewGroup viewGroup) {
        if (com.bytedance.sdk.openadsdk.utils.t.u()) {
            com.bytedance.sdk.openadsdk.utils.aa.c(new com.bytedance.sdk.component.g.h("on_window_focus_changed_fun") { // from class: com.bytedance.sdk.openadsdk.core.n.6
                @Override // java.lang.Runnable
                public void run() {
                    n.this.b(z, viewGroup);
                }
            });
        } else {
            b(z, viewGroup);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z, ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.core.model.q qVar;
        if (z && (qVar = this.f6475a) != null && qVar.bj() && !this.f6475a.bo()) {
            this.f6475a.f(true);
            com.bytedance.sdk.openadsdk.core.model.q qVar2 = this.f6475a;
            com.bytedance.sdk.openadsdk.b.c.a(qVar2, this.f6480f, qVar2.bk());
        }
        if (!z && this.f6482h > 0) {
            String valueOf = String.valueOf(SystemClock.elapsedRealtime() - this.f6482h);
            this.f6483i.a(System.currentTimeMillis(), y.a(viewGroup));
            com.bytedance.sdk.openadsdk.b.c.a(valueOf, this.f6475a, this.f6480f, this.f6483i);
            this.f6482h = 0L;
            return;
        }
        this.f6483i.a(System.currentTimeMillis(), y.a(viewGroup));
        this.f6482h = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(ViewGroup viewGroup) {
        this.f6483i.a(System.currentTimeMillis(), y.a(viewGroup));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f6482h > 0) {
            com.bytedance.sdk.openadsdk.b.c.a(String.valueOf(SystemClock.elapsedRealtime() - this.f6482h), this.f6475a, this.f6480f, this.f6483i);
            this.f6482h = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(ViewGroup viewGroup, View view) {
        if (this.f6486l.get()) {
            return;
        }
        this.f6486l.set(true);
        if (this.f6478d instanceof com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b) {
            NativeExpressView b2 = this.f6484j.b();
            if (b2 != null) {
                b2.i();
            }
            ((com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b) this.f6478d).a(true);
        }
        this.f6483i.a(System.currentTimeMillis(), y.a(viewGroup));
        this.f6482h = SystemClock.elapsedRealtime();
        c(viewGroup);
        com.bytedance.sdk.openadsdk.apiImpl.feed.f fVar = this.f6481g;
        if (fVar != null) {
            fVar.a(this.f6478d);
        }
        if (this.f6475a.ah()) {
            ac.a(this.f6475a, view);
        }
        if (this.f6475a.au() != null) {
            this.f6475a.au().a().a(0L);
        }
    }

    private void c(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.core.model.q qVar;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f6479e != null) {
                JSONArray jSONArray = new JSONArray();
                for (View view : this.f6479e) {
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
            if (this.f6484j.h() != null) {
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("width", ad.c(this.f6477c, r11.getWidth()) * 1.0f);
                    jSONObject4.put("height", ad.c(this.f6477c, r11.getHeight()) * 1.0f);
                } catch (Throwable unused3) {
                }
                jSONObject.put("media_view", jSONObject4.toString());
            }
            if (this.f6484j.b() != null && (qVar = this.f6475a) != null) {
                jSONObject.put("dynamic_show_type", qVar.x());
            }
            com.bytedance.sdk.openadsdk.b.c.a(this.f6475a, this.f6480f, jSONObject);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.l.c("InteractionManager", "onShowFun json error", e2);
        }
    }

    private EmptyView d(ViewGroup viewGroup) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }
}
