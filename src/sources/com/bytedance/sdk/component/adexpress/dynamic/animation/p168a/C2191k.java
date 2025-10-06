package com.bytedance.sdk.component.adexpress.dynamic.animation.p168a;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2199a;
import com.bytedance.sdk.component.adexpress.p165c.C2167b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShineAnimation.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.k */
/* loaded from: classes2.dex */
public class C2191k extends AbstractC2184d {
    public C2191k(View view, C2199a c2199a) {
        super(view, c2199a);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.p168a.AbstractC2184d
    /* renamed from: a */
    List<ObjectAnimator> mo11633a() {
        int i2;
        int i3;
        this.f7143c.setTag(C2178a.f7102b, Integer.valueOf(this.f7142b.m11661d()));
        if (this.f7143c == null || !C2167b.m11554a(this.f7143c.getContext())) {
            i2 = 0;
            i3 = 1;
        } else {
            i2 = 1;
            i3 = 0;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f7143c, "shineValue", i2, i3).setDuration((int) (this.f7142b.m11677j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m11639a(duration));
        return arrayList;
    }
}
