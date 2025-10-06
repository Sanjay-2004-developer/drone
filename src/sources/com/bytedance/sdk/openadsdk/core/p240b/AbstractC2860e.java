package com.bytedance.sdk.openadsdk.core.p240b;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;

/* compiled from: RewardBarClickListener.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.b.e */
/* loaded from: classes2.dex */
public abstract class AbstractC2860e extends C2856a {
    /* renamed from: a */
    protected abstract void mo14823a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, int i2, int i3, int i4, boolean z);

    public AbstractC2860e(Context context, AbstractC2944q abstractC2944q, String str, int i2) {
        super(context, abstractC2944q, str, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p240b.C2856a, com.bytedance.sdk.openadsdk.core.p240b.C2857b, com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
    /* renamed from: a */
    public void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
        if (m15489a(view, z)) {
            mo14823a(view, f2, f3, f4, f5, sparseArray, this.f10803B, this.f10815z, this.f10802A, z);
        }
        super.mo13882a(view, f2, f3, f4, f5, sparseArray, z);
    }
}
