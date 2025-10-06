package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CutInAnimation.java */
/* loaded from: classes2.dex */
public class e extends d {
    public e(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a aVar) {
        super(view, aVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.a.d
    List<ObjectAnimator> a() {
        float f2 = this.f2593c.getLayoutParams().width;
        this.f2593c.setTranslationX(f2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f2593c, "translationX", f2, 0.0f).setDuration((int) (this.f2592b.j() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f2593c, "alpha", 0.0f, 1.0f).setDuration((int) (this.f2592b.j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(a(duration));
        arrayList.add(a(duration2));
        return arrayList;
    }
}
