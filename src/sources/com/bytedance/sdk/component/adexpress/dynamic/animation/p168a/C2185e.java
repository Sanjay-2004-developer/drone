package com.bytedance.sdk.component.adexpress.dynamic.animation.p168a;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2199a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CutInAnimation.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.e */
/* loaded from: classes2.dex */
public class C2185e extends AbstractC2184d {
    public C2185e(View view, C2199a c2199a) {
        super(view, c2199a);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.p168a.AbstractC2184d
    /* renamed from: a */
    List<ObjectAnimator> mo11633a() {
        float f2 = this.f7143c.getLayoutParams().width;
        this.f7143c.setTranslationX(f2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f7143c, "translationX", f2, 0.0f).setDuration((int) (this.f7142b.m11677j() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f7143c, "alpha", 0.0f, 1.0f).setDuration((int) (this.f7142b.m11677j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m11639a(duration));
        arrayList.add(m11639a(duration2));
        return arrayList;
    }
}
