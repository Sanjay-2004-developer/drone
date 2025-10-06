package com.bytedance.sdk.component.adexpress.dynamic.animation.p168a;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2199a;
import com.bytedance.sdk.component.adexpress.p165c.C2167b;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TranslateAnimation.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.n */
/* loaded from: classes2.dex */
public class C2194n extends AbstractC2184d {
    public C2194n(View view, C2199a c2199a) {
        super(view, c2199a);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.p168a.AbstractC2184d
    /* renamed from: a */
    List<ObjectAnimator> mo11633a() {
        float f2;
        float m11558a = C2170e.m11558a(C2172d.m11568a(), this.f7142b.m11669f());
        float m11558a2 = C2170e.m11558a(C2172d.m11568a(), this.f7142b.m11672g());
        float f3 = 0.0f;
        if ("reverse".equals(this.f7142b.m11683p())) {
            f3 = m11558a;
            f2 = m11558a2;
            m11558a = 0.0f;
            m11558a2 = 0.0f;
        } else {
            f2 = 0.0f;
        }
        if (C2167b.m11554a(this.f7143c.getContext())) {
            m11558a = -m11558a;
            f3 = -f3;
        }
        this.f7143c.setTranslationX(m11558a);
        this.f7143c.setTranslationY(m11558a2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f7143c, "translationX", m11558a, f3).setDuration((int) (this.f7142b.m11677j() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f7143c, "translationY", m11558a2, f2).setDuration((int) (this.f7142b.m11677j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m11639a(duration));
        arrayList.add(m11639a(duration2));
        return arrayList;
    }
}
