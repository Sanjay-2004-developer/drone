package com.bytedance.sdk.component.adexpress.dynamic.animation.p168a;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2199a;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import java.util.ArrayList;
import java.util.List;

/* compiled from: WaggleAnimation.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.o */
/* loaded from: classes2.dex */
public class C2195o extends AbstractC2184d {
    public C2195o(View view, C2199a c2199a) {
        super(view, c2199a);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.p168a.AbstractC2184d
    /* renamed from: a */
    List<ObjectAnimator> mo11633a() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f7143c, "translationX", 0.0f, C2170e.m11558a(C2172d.m11568a(), 20.0f), 0.0f, -C2170e.m11558a(C2172d.m11568a(), 20.0f), 0.0f).setDuration((int) (this.f7142b.m11677j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m11639a(duration));
        return arrayList;
    }
}
