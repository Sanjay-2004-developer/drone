package com.bytedance.sdk.component.adexpress.dynamic.animation.p168a;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicImageView;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2199a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: StretchAnimation.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.l */
/* loaded from: classes2.dex */
public class C2192l extends AbstractC2184d {
    public C2192l(View view, C2199a c2199a) {
        super(view, c2199a);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.p168a.AbstractC2184d
    /* renamed from: a */
    List<ObjectAnimator> mo11633a() {
        if ((this.f7143c instanceof ImageView) && (this.f7143c.getParent() instanceof DynamicImageView)) {
            this.f7143c = (View) this.f7143c.getParent();
            ((ViewGroup) this.f7143c).setClipChildren(true);
            ((ViewGroup) this.f7143c.getParent()).setClipChildren(true);
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f7143c, "stretchValue", 0.0f, 1.0f).setDuration((int) (this.f7142b.m11677j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m11639a(duration));
        return arrayList;
    }
}
