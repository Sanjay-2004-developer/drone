package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2936i;
import com.bytedance.sdk.openadsdk.core.model.C2940m;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import org.json.JSONObject;

/* compiled from: ExpressClickCreativeListener.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.f */
/* loaded from: classes2.dex */
public class C2974f extends C2856a {
    public C2974f(Context context, AbstractC2944q abstractC2944q, String str, int i2) {
        super(context, abstractC2944q, str, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p240b.C2857b
    /* renamed from: a */
    protected C2936i mo15476a(float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, long j2, long j3, View view, View view2, String str, float f6, int i2, float f7, int i3, JSONObject jSONObject) {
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
        int[] m18371a = C3165ad.m18371a(view);
        int i8 = 0;
        if (m18371a == null || m18371a.length != 2) {
            f8 = f2;
            f9 = f3;
            f10 = f4;
            f11 = f5;
            i4 = 0;
            i5 = 0;
        } else {
            i4 = m18371a[0];
            i5 = m18371a[1];
            if (this.f10795s == 0) {
                f11 = (C3165ad.m18372b(this.f10779c, f5) + i5) - 0.5f;
                f10 = (C3165ad.m18372b(this.f10779c, f4) + i4) - 0.5f;
                f8 = (C3165ad.m18372b(this.f10779c, f2) + i4) - 0.5f;
                f9 = (C3165ad.m18372b(this.f10779c, f3) + i5) - 0.5f;
            } else {
                f8 = f2;
                f9 = f3;
                f10 = f4;
                f11 = f5;
            }
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        if (this.f10780d != null) {
            j4 = this.f10780d.f11301e;
            j5 = this.f10780d.f11302f;
            if (this.f10795s == 0) {
                iArr[0] = C3165ad.m18372b(this.f10779c, this.f10780d.f11303g) + i4;
                iArr[1] = C3165ad.m18372b(this.f10779c, this.f10780d.f11304h) + i5;
                i6 = C3165ad.m18372b(this.f10779c, this.f10780d.f11305i);
                i7 = C3165ad.m18372b(this.f10779c, this.f10780d.f11306j);
                c2 = 0;
                c3 = 1;
            } else {
                c2 = 0;
                iArr[0] = this.f10780d.f11303g;
                c3 = 1;
                iArr[1] = this.f10780d.f11304h;
                i6 = this.f10780d.f11305i;
                i7 = this.f10780d.f11306j;
            }
            iArr2[c2] = i6;
            iArr2[c3] = i7;
            if (i6 == 0 && i7 == 0 && view2 != null) {
                iArr = C3165ad.m18371a(view2);
                iArr2 = C3165ad.m18386c(view2);
            }
            i8 = 0;
        } else {
            j4 = j2;
            j5 = j3;
        }
        this.f10795s = i8;
        return new C2936i.a().m16084f(f8).m16082e(f9).m16079d(f10).m16076c(f11).m16074b(j4).m16066a(j5).m16075b(m18371a).m16070a(iArr).m16078c(C3165ad.m18386c(view)).m16081d(iArr2).m16080d(this.f10815z).m16083e(this.f10802A).m16085f(this.f10803B).m16073b(C2922h.m15900b().m15915a() ? 1 : 2).m16067a(sparseArray).m16068a(str).m16064a(f6).m16077c(i2).m16072b(f7).m16065a(i3).m16069a(jSONObject).m16071a();
    }

    /* renamed from: a */
    public void m16680a(C2940m c2940m) {
        this.f10780d = c2940m;
    }
}
