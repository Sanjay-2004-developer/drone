package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RippleAnimation.java */
/* loaded from: classes2.dex */
public class g extends d {
    public g(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a aVar) {
        super(view, aVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.a.d
    List<ObjectAnimator> a() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f2593c, "rippleValue", 0.0f, 1.0f).setDuration((int) (this.f2592b.j() * 1000.0d));
        ((ViewGroup) this.f2593c.getParent()).setClipChildren(false);
        ((ViewGroup) this.f2593c.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) this.f2593c.getParent().getParent().getParent()).setClipChildren(false);
        this.f2593c.setTag(com.bytedance.sdk.component.adexpress.dynamic.a.f2559e, this.f2592b.h());
        ArrayList arrayList = new ArrayList();
        arrayList.add(a(duration));
        return arrayList;
    }
}
