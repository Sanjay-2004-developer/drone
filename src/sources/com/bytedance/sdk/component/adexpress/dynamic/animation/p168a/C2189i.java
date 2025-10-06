package com.bytedance.sdk.component.adexpress.dynamic.animation.p168a;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2199a;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RubInAnimation.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.i */
/* loaded from: classes2.dex */
public class C2189i extends AbstractC2184d {

    /* renamed from: d */
    private a f7153d;

    /* renamed from: e */
    private float f7154e;

    /* renamed from: f */
    private float f7155f;

    public C2189i(View view, C2199a c2199a) {
        super(view, c2199a);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.p168a.AbstractC2184d
    /* renamed from: a */
    List<ObjectAnimator> mo11633a() {
        int i2;
        String str;
        if ((this.f7143c instanceof ImageView) && (this.f7143c.getParent() instanceof DynamicBaseWidget)) {
            this.f7143c = (View) this.f7143c.getParent();
        }
        this.f7143c.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f7143c, "alpha", 0.0f, 1.0f).setDuration((int) (this.f7142b.m11677j() * 1000.0d));
        this.f7153d = new a(this.f7143c);
        final int i3 = this.f7143c.getLayoutParams().height;
        this.f7154e = i3;
        this.f7155f = this.f7143c.getLayoutParams().width;
        if (TtmlNode.LEFT.equals(this.f7142b.m11648a()) || TtmlNode.RIGHT.equals(this.f7142b.m11648a())) {
            i2 = (int) this.f7155f;
            str = "width";
        } else {
            str = "height";
            i2 = i3;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.f7153d, str, 0, i2).setDuration((int) (this.f7142b.m11677j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m11639a(duration));
        arrayList.add(m11639a(duration2));
        ((ObjectAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.a.i.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C2189i.this.f7153d.m11644a(i3);
            }
        });
        return arrayList;
    }

    /* compiled from: RubInAnimation.java */
    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.i$a */
    private class a {

        /* renamed from: b */
        private View f7159b;

        public a(View view) {
            this.f7159b = view;
        }

        /* renamed from: a */
        public void m11644a(int i2) {
            if ("top".equals(C2189i.this.f7142b.m11648a())) {
                if (C2189i.this.f7143c instanceof ViewGroup) {
                    for (int i3 = 0; i3 < ((ViewGroup) C2189i.this.f7143c).getChildCount(); i3++) {
                        ((ViewGroup) C2189i.this.f7143c).getChildAt(i3).setTranslationY(i2 - C2189i.this.f7154e);
                    }
                }
                C2189i.this.f7143c.setTranslationY(C2189i.this.f7154e - i2);
                return;
            }
            ViewGroup.LayoutParams layoutParams = this.f7159b.getLayoutParams();
            layoutParams.height = i2;
            this.f7159b.setLayoutParams(layoutParams);
            this.f7159b.requestLayout();
        }
    }
}
