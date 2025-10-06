package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShineAnimation.java */
/* loaded from: classes2.dex */
public class k extends d {
    public k(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a aVar) {
        super(view, aVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.a.d
    List<ObjectAnimator> a() {
        int i2;
        int i3;
        this.f2593c.setTag(com.bytedance.sdk.component.adexpress.dynamic.a.f2556b, Integer.valueOf(this.f2592b.d()));
        if (this.f2593c == null || !com.bytedance.sdk.component.adexpress.c.b.a(this.f2593c.getContext())) {
            i2 = 0;
            i3 = 1;
        } else {
            i2 = 1;
            i3 = 0;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f2593c, "shineValue", i2, i3).setDuration((int) (this.f2592b.j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(a(duration));
        return arrayList;
    }
}
