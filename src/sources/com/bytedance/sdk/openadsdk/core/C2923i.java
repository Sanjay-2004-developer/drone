package com.bytedance.sdk.openadsdk.core;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.C2940m;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2974f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2975g;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;

/* compiled from: H5AdInteractionManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.i */
/* loaded from: classes2.dex */
public class C2923i {

    /* renamed from: a */
    private final C2975g f11187a;

    /* renamed from: b */
    private final C2974f f11188b;

    /* renamed from: c */
    private final View f11189c;

    /* renamed from: a */
    public void m15947a(int i2, C2940m c2940m) {
        C2974f c2974f;
        if (i2 == -1 || c2940m == null) {
            return;
        }
        float f2 = c2940m.f11297a;
        float f3 = c2940m.f11298b;
        float f4 = c2940m.f11299c;
        float f5 = c2940m.f11300d;
        SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray = c2940m.f11310n;
        if (i2 != 1) {
            if (i2 == 2 && (c2974f = this.f11188b) != null) {
                c2974f.m16680a(c2940m);
                this.f11188b.mo13882a(this.f11189c, f2, f3, f4, f5, sparseArray, true);
                return;
            }
            return;
        }
        C2975g c2975g = this.f11187a;
        if (c2975g != null) {
            c2975g.m16681a(c2940m);
            this.f11187a.mo13882a(this.f11189c, f2, f3, f4, f5, sparseArray, true);
        }
    }
}
