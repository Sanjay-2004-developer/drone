package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RubInAnimation.java */
/* loaded from: classes2.dex */
public class i extends d {

    /* renamed from: d, reason: collision with root package name */
    private a f2603d;

    /* renamed from: e, reason: collision with root package name */
    private float f2604e;

    /* renamed from: f, reason: collision with root package name */
    private float f2605f;

    public i(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a aVar) {
        super(view, aVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.a.d
    List<ObjectAnimator> a() {
        int i2;
        String str;
        if ((this.f2593c instanceof ImageView) && (this.f2593c.getParent() instanceof DynamicBaseWidget)) {
            this.f2593c = (View) this.f2593c.getParent();
        }
        this.f2593c.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f2593c, "alpha", 0.0f, 1.0f).setDuration((int) (this.f2592b.j() * 1000.0d));
        this.f2603d = new a(this.f2593c);
        final int i3 = this.f2593c.getLayoutParams().height;
        this.f2604e = i3;
        this.f2605f = this.f2593c.getLayoutParams().width;
        if (TtmlNode.LEFT.equals(this.f2592b.a()) || TtmlNode.RIGHT.equals(this.f2592b.a())) {
            i2 = (int) this.f2605f;
            str = "width";
        } else {
            str = "height";
            i2 = i3;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.f2603d, str, 0, i2).setDuration((int) (this.f2592b.j() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(a(duration));
        arrayList.add(a(duration2));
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
                i.this.f2603d.a(i3);
            }
        });
        return arrayList;
    }

    /* compiled from: RubInAnimation.java */
    private class a {

        /* renamed from: b, reason: collision with root package name */
        private View f2609b;

        public a(View view) {
            this.f2609b = view;
        }

        public void a(int i2) {
            if ("top".equals(i.this.f2592b.a())) {
                if (i.this.f2593c instanceof ViewGroup) {
                    for (int i3 = 0; i3 < ((ViewGroup) i.this.f2593c).getChildCount(); i3++) {
                        ((ViewGroup) i.this.f2593c).getChildAt(i3).setTranslationY(i2 - i.this.f2604e);
                    }
                }
                i.this.f2593c.setTranslationY(i.this.f2604e - i2);
                return;
            }
            ViewGroup.LayoutParams layoutParams = this.f2609b.getLayoutParams();
            layoutParams.height = i2;
            this.f2609b.setLayoutParams(layoutParams);
            this.f2609b.requestLayout();
        }
    }
}
