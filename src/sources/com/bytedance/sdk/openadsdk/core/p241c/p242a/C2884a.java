package com.bytedance.sdk.openadsdk.core.p241c.p242a;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.adexpress.dynamic.p171d.InterfaceC2220a;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2159k;
import com.bytedance.sdk.openadsdk.core.model.C2940m;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import java.lang.ref.WeakReference;

/* compiled from: DynamicClickListener.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.c.a.a */
/* loaded from: classes2.dex */
public class C2884a extends AbstractViewOnClickListenerC2858c implements InterfaceC2220a {

    /* renamed from: a */
    protected WeakReference<View> f10940a;

    /* renamed from: b */
    protected WeakReference<View> f10941b;

    /* renamed from: c */
    private InterfaceC2159k f10942c;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p171d.InterfaceC2220a
    /* renamed from: a */
    public void mo12049a(InterfaceC2159k interfaceC2159k) {
        this.f10942c = interfaceC2159k;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p171d.InterfaceC2220a
    /* renamed from: a */
    public void mo12048a(View view) {
        this.f10940a = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p171d.InterfaceC2220a
    /* renamed from: b */
    public void mo12050b(View view) {
        this.f10941b = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
    /* renamed from: a */
    public void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
        m15601a(view, ((Integer) view.getTag()).intValue(), f2, f3, f4, f5, sparseArray);
    }

    /* renamed from: a */
    private void m15601a(View view, int i2, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray) {
        if (this.f10942c != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            WeakReference<View> weakReference = this.f10941b;
            if (weakReference != null) {
                int[] m18371a = C3165ad.m18371a(weakReference.get());
                if (m18371a != null) {
                    iArr = m18371a;
                }
                int[] m18386c = C3165ad.m18386c(this.f10941b.get());
                if (m18386c != null) {
                    iArr2 = m18386c;
                }
            }
            String str = "";
            try {
                if (view.getTag(C2178a.f7121u) != null) {
                    str = String.valueOf(view.getTag(C2178a.f7121u));
                }
            } catch (Exception unused) {
            }
            this.f10942c.mo11451a(view, i2, new C2940m.a().m16129d(f2).m16127c(f3).m16124b(f4).m16116a(f5).m16126b(this.f10813x).m16118a(this.f10814y).m16128c(iArr[0]).m16130d(iArr[1]).m16131e(iArr2[0]).m16132f(iArr2[1]).m16119a(sparseArray).m16122a(this.f10804D).m16120a(str).m16123a());
        }
    }
}
