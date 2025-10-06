package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;

/* loaded from: classes2.dex */
public class DynamicBaseInternalScrollWidgetImp extends DynamicBaseWidgetImp implements InterfaceC2248e {

    /* renamed from: a */
    ObjectAnimator f7373a;

    /* renamed from: b */
    ObjectAnimator f7374b;

    /* renamed from: t */
    private int f7375t;

    /* renamed from: u */
    private boolean f7376u;

    /* renamed from: v */
    private Runnable f7377v;

    public DynamicBaseInternalScrollWidgetImp(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        this.f7375t = 0;
        this.f7376u = false;
        this.f7377v = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseInternalScrollWidgetImp.1
            @Override // java.lang.Runnable
            public void run() {
                DynamicBaseInternalScrollWidgetImp.this.m12051a();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12051a() {
        final View childAt;
        final View childAt2 = getChildAt(this.f7375t);
        int i2 = this.f7375t;
        if (i2 == 0) {
            this.f7376u = false;
        }
        if (i2 + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.f7375t + 1)).getChildCount() <= 0) {
            this.f7376u = true;
            childAt = getChildAt(this.f7375t - 1);
            this.f7373a = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (this.f7400g + getChildAt(this.f7375t).getWidth()) / 2);
        } else {
            childAt = getChildAt(this.f7375t + 1);
            this.f7373a = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (-(this.f7400g + getChildAt(this.f7375t).getWidth())) / 2);
        }
        this.f7373a.setInterpolator(new LinearInterpolator());
        this.f7373a.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseInternalScrollWidgetImp.2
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
                childAt2.setVisibility(8);
            }
        });
        if (this.f7376u) {
            this.f7374b = ObjectAnimator.ofFloat(childAt, "translationX", (-(this.f7400g + childAt.getWidth())) / 2, 0.0f);
        } else {
            this.f7374b = ObjectAnimator.ofFloat(childAt, "translationX", (this.f7400g + childAt.getWidth()) / 2, 0.0f);
        }
        this.f7374b.setInterpolator(new LinearInterpolator());
        this.f7374b.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseInternalScrollWidgetImp.3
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
                childAt.setVisibility(0);
            }
        });
        this.f7373a.setDuration(500L);
        this.f7374b.setDuration(500L);
        this.f7373a.start();
        this.f7374b.start();
        if (this.f7376u) {
            this.f7375t--;
        } else {
            this.f7375t++;
        }
        postDelayed(this.f7377v, 2000L);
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
        postDelayed(this.f7377v, 2500L);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2248e
    /* renamed from: b */
    public void mo11635b() {
        removeCallbacks(this.f7377v);
        ObjectAnimator objectAnimator = this.f7373a;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.f7373a.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f7374b;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.f7374b.cancel();
        }
        super.mo11635b();
    }
}
