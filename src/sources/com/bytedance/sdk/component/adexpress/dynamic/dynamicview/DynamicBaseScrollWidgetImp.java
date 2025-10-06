package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;

/* loaded from: classes2.dex */
public class DynamicBaseScrollWidgetImp extends DynamicBaseWidgetImp implements InterfaceC2248e {

    /* renamed from: a */
    ObjectAnimator f7383a;

    /* renamed from: b */
    ObjectAnimator f7384b;

    /* renamed from: t */
    private int f7385t;

    /* renamed from: u */
    private Runnable f7386u;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12053a() {
        final View childAt = getChildAt(this.f7385t);
        final View childAt2 = getChildAt((this.f7385t + 1) % getChildCount());
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, "translationY", 0.0f, (-(this.f7401h + getChildAt(this.f7385t).getHeight())) / 2);
        this.f7383a = ofFloat;
        ofFloat.setInterpolator(new LinearInterpolator());
        this.f7383a.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseScrollWidgetImp.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt.setVisibility(8);
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt2, "translationY", (this.f7401h + childAt2.getHeight()) / 2, 0.0f);
        this.f7384b = ofFloat2;
        ofFloat2.setInterpolator(new LinearInterpolator());
        this.f7384b.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseScrollWidgetImp.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                childAt2.setVisibility(0);
            }
        });
        this.f7383a.setDuration(500L);
        this.f7384b.setDuration(500L);
        this.f7383a.start();
        this.f7384b.start();
        int i2 = this.f7385t + 1;
        this.f7385t = i2;
        this.f7385t = i2 % getChildCount();
        postDelayed(this.f7386u, 2000L);
    }

    public DynamicBaseScrollWidgetImp(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        this.f7385t = 0;
        this.f7386u = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseScrollWidgetImp.1
            @Override // java.lang.Runnable
            public void run() {
                DynamicBaseScrollWidgetImp.this.m12053a();
            }
        };
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.topMargin = (this.f7401h - layoutParams.height) / 2;
            childAt.setLayoutParams(layoutParams);
            if (i2 != 0) {
                childAt.setVisibility(8);
            }
        }
        postDelayed(this.f7386u, 2500L);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2248e
    /* renamed from: b */
    public void mo11635b() {
        removeCallbacks(this.f7386u);
        ObjectAnimator objectAnimator = this.f7383a;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.f7383a.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f7384b;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.f7384b.cancel();
        }
        super.mo11635b();
    }
}
