package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class PressButtonInteractView extends FrameLayout {

    /* renamed from: a */
    private Context f7766a;

    /* renamed from: b */
    private ImageView f7767b;

    /* renamed from: c */
    private SplashDiffuseView f7768c;

    /* renamed from: d */
    private AnimatorSet f7769d;

    /* renamed from: e */
    private boolean f7770e;

    public PressButtonInteractView(Context context) {
        super(context);
        this.f7770e = true;
        this.f7766a = context;
        this.f7769d = new AnimatorSet();
        m12222c();
        m12224d();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.PressButtonInteractView.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) PressButtonInteractView.this.f7767b.getLayoutParams();
                layoutParams.topMargin = (int) ((PressButtonInteractView.this.f7768c.getMeasuredHeight() / 2.0f) - C2170e.m11558a(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.leftMargin = (int) ((PressButtonInteractView.this.f7768c.getMeasuredWidth() / 2.0f) - C2170e.m11558a(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.bottomMargin = (int) (((-PressButtonInteractView.this.f7768c.getMeasuredHeight()) / 2.0f) + C2170e.m11558a(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-PressButtonInteractView.this.f7768c.getMeasuredWidth()) / 2.0f) + C2170e.m11558a(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                PressButtonInteractView.this.f7767b.setLayoutParams(layoutParams);
            }
        });
    }

    /* renamed from: c */
    private void m12222c() {
        this.f7768c = new SplashDiffuseView(this.f7766a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7766a, 40.0f), (int) C2170e.m11558a(this.f7766a, 40.0f));
        layoutParams.gravity = 8388627;
        addView(this.f7768c, layoutParams);
        this.f7767b = new ImageView(this.f7766a);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7766a, 62.0f), (int) C2170e.m11558a(this.f7766a, 62.0f));
        layoutParams2.gravity = 16;
        this.f7767b.setImageResource(C2535s.m13529d(this.f7766a, "tt_splash_hand"));
        addView(this.f7767b, layoutParams2);
    }

    /* renamed from: d */
    private void m12224d() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f7767b, "scaleX", 1.0f, 0.9f);
        ofFloat.setDuration(800L);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.widget.PressButtonInteractView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(PressButtonInteractView.this.f7767b, "alpha", 0.0f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                ofFloat2.start();
                PressButtonInteractView.this.f7767b.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (PressButtonInteractView.this.f7770e) {
                    PressButtonInteractView.this.f7768c.m12265a();
                }
                PressButtonInteractView.this.f7770e = !r2.f7770e;
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f7767b, "scaleY", 1.0f, 0.9f);
        ofFloat2.setDuration(800L);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f7769d.playTogether(ofFloat, ofFloat2);
    }

    /* renamed from: a */
    public void m12225a() {
        this.f7769d.start();
    }

    /* renamed from: b */
    public void m12226b() {
        AnimatorSet animatorSet = this.f7769d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
