package com.bytedance.sdk.openadsdk.component.p229a;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.component.p236h.C2780a;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.p278n.p279a.C3151e;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

/* compiled from: TTAppOpenAdClickListener.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.a.a */
/* loaded from: classes2.dex */
public class C2763a extends C2856a {

    /* renamed from: a */
    private final C2780a f9917a;

    public C2763a(Context context, AbstractC2944q abstractC2944q, String str, int i2, C2780a c2780a) {
        super(context, abstractC2944q, str, i2);
        this.f9917a = c2780a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p240b.C2856a, com.bytedance.sdk.openadsdk.core.p240b.C2857b, com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
    /* renamed from: a */
    public void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
        if (view.getTag() == "open_ad_click_button_tag") {
            m15486a("click_bar");
        } else {
            m15486a("click_material");
        }
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.f9917a.m14699b()));
        m15487a(hashMap);
        super.mo13882a(view, f2, f3, f4, f5, sparseArray, z);
        C3151e.m18175a(this.f10781e, 9);
    }
}
