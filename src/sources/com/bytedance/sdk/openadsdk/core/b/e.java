package com.bytedance.sdk.openadsdk.core.b;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;

/* compiled from: RewardBarClickListener.java */
/* loaded from: classes2.dex */
public abstract class e extends a {
    protected abstract void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, int i2, int i3, int i4, boolean z);

    public e(Context context, q qVar, String str, int i2) {
        super(context, qVar, str, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.b.a, com.bytedance.sdk.openadsdk.core.b.b, com.bytedance.sdk.openadsdk.core.b.c
    public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean z) {
        if (a(view, z)) {
            a(view, f2, f3, f4, f5, sparseArray, this.B, this.z, this.A, z);
        }
        super.a(view, f2, f3, f4, f5, sparseArray, z);
    }
}
