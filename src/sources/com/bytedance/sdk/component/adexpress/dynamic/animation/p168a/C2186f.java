package com.bytedance.sdk.component.adexpress.dynamic.animation.p168a;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2199a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MarqueeAnimation.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.f */
/* loaded from: classes2.dex */
public class C2186f extends AbstractC2184d {
    public C2186f(View view, C2199a c2199a) {
        super(view, c2199a);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.p168a.AbstractC2184d
    /* renamed from: a */
    List<ObjectAnimator> mo11633a() {
        this.f7143c.setTag(C2178a.f7103c, Integer.valueOf(this.f7142b.m11657c()));
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f7143c, "marqueeValue", 0.0f, 1.0f).setDuration((int) (this.f7142b.m11677j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m11639a(duration));
        return arrayList;
    }
}
