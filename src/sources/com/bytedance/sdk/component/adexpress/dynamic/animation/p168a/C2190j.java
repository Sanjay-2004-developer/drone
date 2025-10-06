package com.bytedance.sdk.component.adexpress.dynamic.animation.p168a;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2199a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ScaleAnimation.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.j */
/* loaded from: classes2.dex */
public class C2190j extends AbstractC2184d {
    public C2190j(View view, C2199a c2199a) {
        super(view, c2199a);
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

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.p168a.AbstractC2184d
    /* renamed from: a */
    List<ObjectAnimator> mo11633a() {
        float f2;
        float m11678k = (float) this.f7142b.m11678k();
        float m11679l = (float) this.f7142b.m11679l();
        String m11683p = this.f7142b.m11683p();
        float f3 = 1.0f;
        if ("reverse".equals(m11683p) || "alternate-reverse".equals(m11683p)) {
            f2 = 1.0f;
        } else {
            f3 = m11678k;
            f2 = m11679l;
            m11678k = 1.0f;
            m11679l = 1.0f;
        }
        this.f7143c.setTag(C2178a.f7104d, this.f7142b.m11653b());
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f7143c, "scaleX", m11678k, f3).setDuration((int) (this.f7142b.m11677j() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f7143c, "scaleY", m11679l, f2).setDuration((int) (this.f7142b.m11677j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m11639a(duration));
        arrayList.add(m11639a(duration2));
        return arrayList;
    }
}
