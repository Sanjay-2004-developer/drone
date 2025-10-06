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
public class DynamicVerticalScrollWidgetImp extends DynamicBaseWidgetImp implements InterfaceC2248e {

    /* renamed from: a */
    ObjectAnimator f7475a;

    /* renamed from: b */
    ObjectAnimator f7476b;

    /* renamed from: t */
    private int f7477t;

    /* renamed from: u */
    private boolean f7478u;

    /* renamed from: v */
    private Runnable f7479v;

    public DynamicVerticalScrollWidgetImp(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        this.f7477t = 0;
        this.f7478u = false;
        this.f7479v = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicVerticalScrollWidgetImp.1
            @Override // java.lang.Runnable
            public void run() {
                DynamicVerticalScrollWidgetImp.this.m12095a();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12095a() {
        View childAt;
        final View view;
        final View childAt2 = getChildAt(this.f7477t);
        int i2 = this.f7477t;
        if (i2 == 0) {
            this.f7478u = false;
        }
        boolean z = i2 + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.f7477t + 1)).getChildCount() <= 0;
        if (!this.f7406m.m11963j().m11700e().m11742a() && z) {
            this.f7478u = true;
            view = getChildAt(this.f7477t - 1);
            this.f7475a = ObjectAnimator.ofFloat(childAt2, "translationY", 0.0f, (this.f7401h + getChildAt(this.f7477t).getHeight()) / 2);
        } else {
            if (z) {
                childAt = getChildAt((this.f7477t + 2) % getChildCount());
            } else {
                childAt = getChildAt((this.f7477t + 1) % getChildCount());
            }
            this.f7475a = ObjectAnimator.ofFloat(childAt2, "translationY", 0.0f, (-(this.f7401h + getChildAt(this.f7477t).getHeight())) / 2);
            if (z) {
                this.f7477t++;
            }
            view = childAt;
        }
        this.f7475a.setInterpolator(new LinearInterpolator());
        this.f7475a.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicVerticalScrollWidgetImp.2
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
        if (this.f7478u) {
            this.f7476b = ObjectAnimator.ofFloat(view, "translationY", (-(this.f7401h + view.getHeight())) / 2, 0.0f);
        } else {
            this.f7476b = ObjectAnimator.ofFloat(view, "translationY", (this.f7401h + view.getHeight()) / 2, 0.0f);
        }
        this.f7476b.setInterpolator(new LinearInterpolator());
        this.f7476b.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicVerticalScrollWidgetImp.3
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
                view.setVisibility(0);
            }
        });
        this.f7475a.setDuration(500L);
        this.f7476b.setDuration(500L);
        this.f7475a.start();
        this.f7476b.start();
        if (this.f7478u) {
            this.f7477t--;
        } else {
            int i3 = this.f7477t + 1;
            this.f7477t = i3;
            this.f7477t = i3 % getChildCount();
        }
        postDelayed(this.f7479v, 3000L);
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
        postDelayed(this.f7479v, 2500L);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2248e
    /* renamed from: b */
    public void mo11635b() {
        removeCallbacks(this.f7479v);
        ObjectAnimator objectAnimator = this.f7475a;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.f7475a.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f7476b;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.f7476b.cancel();
        }
        super.mo11635b();
    }
}
