package com.bytedance.sdk.component.adexpress.dynamic.animation.p168a;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2199a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RippleAnimation.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.g */
/* loaded from: classes2.dex */
public class C2187g extends AbstractC2184d {
    public C2187g(View view, C2199a c2199a) {
        super(view, c2199a);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.p168a.AbstractC2184d
    /* renamed from: a */
    List<ObjectAnimator> mo11633a() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f7143c, "rippleValue", 0.0f, 1.0f).setDuration((int) (this.f7142b.m11677j() * 1000.0d));
        ((ViewGroup) this.f7143c.getParent()).setClipChildren(false);
        ((ViewGroup) this.f7143c.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) this.f7143c.getParent().getParent().getParent()).setClipChildren(false);
        this.f7143c.setTag(C2178a.f7105e, this.f7142b.m11674h());
        ArrayList arrayList = new ArrayList();
        arrayList.add(m11639a(duration));
        return arrayList;
    }
}
