package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicImageView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: StretchAnimation.java */
/* loaded from: classes2.dex */
public class l extends d {
    public l(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a aVar) {
        super(view, aVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.a.d
    List<ObjectAnimator> a() {
        if ((this.f2593c instanceof ImageView) && (this.f2593c.getParent() instanceof DynamicImageView)) {
            this.f2593c = (View) this.f2593c.getParent();
            ((ViewGroup) this.f2593c).setClipChildren(true);
            ((ViewGroup) this.f2593c.getParent()).setClipChildren(true);
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f2593c, "stretchValue", 0.0f, 1.0f).setDuration((int) (this.f2592b.j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(a(duration));
        return arrayList;
    }
}
