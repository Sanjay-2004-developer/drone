package com.bytedance.sdk.openadsdk.core;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.b.c;

/* compiled from: H5AdInteractionManager.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.nativeexpress.g f6228a;

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.nativeexpress.f f6229b;

    /* renamed from: c, reason: collision with root package name */
    private final View f6230c;

    public void a(int i2, com.bytedance.sdk.openadsdk.core.model.m mVar) {
        com.bytedance.sdk.openadsdk.core.nativeexpress.f fVar;
        if (i2 == -1 || mVar == null) {
            return;
        }
        float f2 = mVar.f6336a;
        float f3 = mVar.f6337b;
        float f4 = mVar.f6338c;
        float f5 = mVar.f6339d;
        SparseArray<c.a> sparseArray = mVar.f6349n;
        if (i2 != 1) {
            if (i2 == 2 && (fVar = this.f6229b) != null) {
                fVar.a(mVar);
                this.f6229b.a(this.f6230c, f2, f3, f4, f5, sparseArray, true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.nativeexpress.g gVar = this.f6228a;
        if (gVar != null) {
            gVar.a(mVar);
            this.f6228a.a(this.f6230c, f2, f3, f4, f5, sparseArray, true);
        }
    }
}
