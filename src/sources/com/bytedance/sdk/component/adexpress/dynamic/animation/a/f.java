package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MarqueeAnimation.java */
/* loaded from: classes2.dex */
public class f extends d {
    public f(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a aVar) {
        super(view, aVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.a.d
    List<ObjectAnimator> a() {
        this.f2593c.setTag(com.bytedance.sdk.component.adexpress.dynamic.a.f2557c, Integer.valueOf(this.f2592b.c()));
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f2593c, "marqueeValue", 0.0f, 1.0f).setDuration((int) (this.f2592b.j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(a(duration));
        return arrayList;
    }
}
