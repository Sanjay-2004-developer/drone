package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.i;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.ad;
import org.json.JSONObject;

/* compiled from: ExpressClickCreativeListener.java */
/* loaded from: classes2.dex */
public class f extends com.bytedance.sdk.openadsdk.core.b.a {
    public f(Context context, q qVar, String str, int i2) {
        super(context, qVar, str, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.b.b
    protected com.bytedance.sdk.openadsdk.core.model.i a(float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, long j2, long j3, View view, View view2, String str, float f6, int i2, float f7, int i3, JSONObject jSONObject) {
        float f8;
        float f9;
        float f10;
        float f11;
        int i4;
        int i5;
        long j4;
        long j5;
        char c2;
        char c3;
        int i6;
        int i7;
        int[] a2 = ad.a(view);
        int i8 = 0;
        if (a2 == null || a2.length != 2) {
            f8 = f2;
            f9 = f3;
            f10 = f4;
            f11 = f5;
            i4 = 0;
            i5 = 0;
        } else {
            i4 = a2[0];
            i5 = a2[1];
            if (this.f5855s == 0) {
                f11 = (ad.b(this.f5839c, f5) + i5) - 0.5f;
                f10 = (ad.b(this.f5839c, f4) + i4) - 0.5f;
                f8 = (ad.b(this.f5839c, f2) + i4) - 0.5f;
                f9 = (ad.b(this.f5839c, f3) + i5) - 0.5f;
            } else {
                f8 = f2;
                f9 = f3;
                f10 = f4;
                f11 = f5;
            }
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        if (this.f5840d != null) {
            j4 = this.f5840d.f6340e;
            j5 = this.f5840d.f6341f;
            if (this.f5855s == 0) {
                iArr[0] = ad.b(this.f5839c, this.f5840d.f6342g) + i4;
                iArr[1] = ad.b(this.f5839c, this.f5840d.f6343h) + i5;
                i6 = ad.b(this.f5839c, this.f5840d.f6344i);
                i7 = ad.b(this.f5839c, this.f5840d.f6345j);
                c2 = 0;
                c3 = 1;
            } else {
                c2 = 0;
                iArr[0] = this.f5840d.f6342g;
                c3 = 1;
                iArr[1] = this.f5840d.f6343h;
                i6 = this.f5840d.f6344i;
                i7 = this.f5840d.f6345j;
            }
            iArr2[c2] = i6;
            iArr2[c3] = i7;
            if (i6 == 0 && i7 == 0 && view2 != null) {
                iArr = ad.a(view2);
                iArr2 = ad.c(view2);
            }
            i8 = 0;
        } else {
            j4 = j2;
            j5 = j3;
        }
        this.f5855s = i8;
        return new i.a().f(f8).e(f9).d(f10).c(f11).b(j4).a(j5).b(a2).a(iArr).c(ad.c(view)).d(iArr2).d(this.z).e(this.A).f(this.B).b(com.bytedance.sdk.openadsdk.core.h.b().a() ? 1 : 2).a(sparseArray).a(str).a(f6).c(i2).b(f7).a(i3).a(jSONObject).a();
    }

    public void a(com.bytedance.sdk.openadsdk.core.model.m mVar) {
        this.f5840d = mVar;
    }
}
