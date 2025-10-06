package com.bytedance.sdk.openadsdk.component.p229a;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.component.p236h.C2780a;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenAdExpressView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2974f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2975g;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.core.p240b.C2857b;
import com.com.bytedance.overseas.sdk.p280a.C3195d;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

/* compiled from: TTAppOpenAdClickManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.a.b */
/* loaded from: classes2.dex */
public class C2764b {
    /* renamed from: a */
    public static C2763a m14562a(AbstractC2944q abstractC2944q, Activity activity, C2780a c2780a) {
        C2763a c2763a = new C2763a(activity.getApplicationContext(), abstractC2944q, "open_ad", 4, c2780a);
        c2763a.m15479a(activity.findViewById(R.id.content));
        c2763a.m15492b(activity.findViewById(520093713));
        m14564a(activity.getApplicationContext(), abstractC2944q, c2763a);
        m14565a(c2763a, abstractC2944q);
        return c2763a;
    }

    /* renamed from: a */
    public static C2975g m14563a(AbstractC2944q abstractC2944q, Activity activity, final C2780a c2780a, PAGAppOpenAdExpressView pAGAppOpenAdExpressView) {
        C2975g c2975g = new C2975g(activity.getApplicationContext(), abstractC2944q, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.a.b.1
            @Override // com.bytedance.sdk.openadsdk.core.p240b.C2857b, com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
            /* renamed from: a */
            public void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
                HashMap hashMap = new HashMap();
                hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(c2780a.m14699b()));
                m15487a(hashMap);
                super.mo13882a(view, f2, f3, f4, f5, sparseArray, z);
            }
        };
        c2975g.m15479a(pAGAppOpenAdExpressView);
        m14564a(activity.getApplicationContext(), abstractC2944q, c2975g);
        m14565a(c2975g, abstractC2944q);
        return c2975g;
    }

    /* renamed from: b */
    public static C2974f m14566b(AbstractC2944q abstractC2944q, Activity activity, final C2780a c2780a, PAGAppOpenAdExpressView pAGAppOpenAdExpressView) {
        C2974f c2974f = new C2974f(activity.getApplicationContext(), abstractC2944q, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.a.b.2
            @Override // com.bytedance.sdk.openadsdk.core.p240b.C2856a, com.bytedance.sdk.openadsdk.core.p240b.C2857b, com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
            /* renamed from: a */
            public void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
                HashMap hashMap = new HashMap();
                hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(c2780a.m14699b()));
                m15487a(hashMap);
                super.mo13882a(view, f2, f3, f4, f5, sparseArray, z);
            }
        };
        c2974f.m15479a((View) pAGAppOpenAdExpressView);
        m14564a(activity.getApplicationContext(), abstractC2944q, c2974f);
        m14565a(c2974f, abstractC2944q);
        return c2974f;
    }

    /* renamed from: a */
    public static void m14565a(C2857b c2857b, AbstractC2944q abstractC2944q) {
        HashMap hashMap = new HashMap();
        hashMap.put("click_area", Integer.valueOf(abstractC2944q.mo16386k()));
        hashMap.put("openad_creative_type", AbstractC2944q.m16212c(abstractC2944q) ? "video_normal_ad" : "image_normal_ad");
        hashMap.put("click_scence", Integer.valueOf(C2947t.m16469k(abstractC2944q) ? 3 : 1));
        c2857b.m15487a(hashMap);
    }

    /* renamed from: a */
    private static void m14564a(Context context, AbstractC2944q abstractC2944q, C2857b c2857b) {
        if (abstractC2944q == null || abstractC2944q.mo16238M() != 4) {
            return;
        }
        c2857b.m15485a(C3195d.m18516a(context, abstractC2944q, "open_ad"));
    }
}
