package com.bytedance.sdk.component.adexpress.dynamic.animation.p168a;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2199a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AlphaAnimation.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.a */
/* loaded from: classes2.dex */
public class C2181a extends AbstractC2184d {
    public C2181a(View view, C2199a c2199a) {
        super(view, c2199a);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.p168a.AbstractC2184d
    /* renamed from: a */
    List<ObjectAnimator> mo11633a() {
        float m11685r = this.f7142b.m11685r() / 100.0f;
        float m11686s = this.f7142b.m11686s() / 100.0f;
        if ("reverse".equals(this.f7142b.m11683p()) && this.f7142b.m11681n() <= 0.0d) {
            m11686s = m11685r;
            m11685r = m11686s;
        }
        this.f7143c.setAlpha(m11685r);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f7143c, "alpha", m11685r, m11686s).setDuration((int) (this.f7142b.m11677j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m11639a(duration));
        return arrayList;
    }
}
