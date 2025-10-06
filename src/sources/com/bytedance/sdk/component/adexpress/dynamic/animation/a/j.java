package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ScaleAnimation.java */
/* loaded from: classes2.dex */
public class j extends d {
    public j(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a aVar) {
        super(view, aVar);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 == null || !(viewGroup2 instanceof DynamicBaseWidget)) {
                return;
            }
            viewGroup2.setClipChildren(false);
            viewGroup2.setClipToPadding(false);
            ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
            if (viewGroup3 == null || !(viewGroup3 instanceof DynamicBaseWidget)) {
                return;
            }
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.a.d
    List<ObjectAnimator> a() {
        float f2;
        float k2 = (float) this.f2592b.k();
        float l2 = (float) this.f2592b.l();
        String p2 = this.f2592b.p();
        float f3 = 1.0f;
        if ("reverse".equals(p2) || "alternate-reverse".equals(p2)) {
            f2 = 1.0f;
        } else {
            f3 = k2;
            f2 = l2;
            k2 = 1.0f;
            l2 = 1.0f;
        }
        this.f2593c.setTag(com.bytedance.sdk.component.adexpress.dynamic.a.f2558d, this.f2592b.b());
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f2593c, "scaleX", k2, f3).setDuration((int) (this.f2592b.j() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f2593c, "scaleY", l2, f2).setDuration((int) (this.f2592b.j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(a(duration));
        arrayList.add(a(duration2));
        return arrayList;
    }
}
