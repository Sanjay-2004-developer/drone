package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;
import com.google.android.material.badge.BadgeDrawable;

/* loaded from: classes2.dex */
public class HandLongPressView extends FrameLayout {

    /* renamed from: a */
    private Context f7758a;

    /* renamed from: b */
    private ImageView f7759b;

    /* renamed from: c */
    private CircleRippleView f7760c;

    /* renamed from: d */
    private AnimatorSet f7761d;

    /* renamed from: e */
    private boolean f7762e;

    /* renamed from: f */
    private TextView f7763f;

    public HandLongPressView(Context context) {
        super(context);
        this.f7762e = true;
        this.f7758a = context;
        this.f7761d = new AnimatorSet();
        m12214c();
        m12215d();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.HandLongPressView.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) HandLongPressView.this.f7759b.getLayoutParams();
                layoutParams.topMargin = ((int) ((HandLongPressView.this.f7760c.getMeasuredHeight() / 2.0f) - C2170e.m11558a(HandLongPressView.this.getContext(), 5.0f))) + ((int) C2170e.m11558a(HandLongPressView.this.f7758a, 20.0f));
                layoutParams.leftMargin = ((int) ((HandLongPressView.this.f7760c.getMeasuredWidth() / 2.0f) - C2170e.m11558a(HandLongPressView.this.getContext(), 5.0f))) + ((int) C2170e.m11558a(HandLongPressView.this.f7758a, 20.0f));
                layoutParams.bottomMargin = (int) (((-HandLongPressView.this.f7760c.getMeasuredHeight()) / 2.0f) + C2170e.m11558a(HandLongPressView.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-HandLongPressView.this.f7760c.getMeasuredWidth()) / 2.0f) + C2170e.m11558a(HandLongPressView.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                HandLongPressView.this.f7759b.setLayoutParams(layoutParams);
            }
        });
    }

    /* renamed from: c */
    private void m12214c() {
        this.f7760c = new CircleRippleView(this.f7758a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7758a, 80.0f), (int) C2170e.m11558a(this.f7758a, 80.0f));
        layoutParams.gravity = BadgeDrawable.TOP_START;
        layoutParams.topMargin = (int) C2170e.m11558a(this.f7758a, 20.0f);
        layoutParams.leftMargin = (int) C2170e.m11558a(this.f7758a, 20.0f);
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.f7760c, layoutParams);
        this.f7760c.m12178a();
        this.f7759b = new ImageView(this.f7758a);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7758a, 80.0f), (int) C2170e.m11558a(this.f7758a, 80.0f));
        this.f7759b.setImageResource(C2535s.m13529d(this.f7758a, "tt_splash_hand"));
        addView(this.f7759b, layoutParams2);
        TextView textView = new TextView(this.f7758a);
        this.f7763f = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) C2170e.m11558a(this.f7758a, 10.0f);
        addView(this.f7763f, layoutParams3);
    }

    /* renamed from: d */
    private void m12215d() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f7759b, "scaleX", 1.0f, 0.8f);
        ofFloat.setDuration(1000L);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.widget.HandLongPressView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(HandLongPressView.this.f7759b, "alpha", 0.0f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setInterpolator(new LinearInterpolator());
                ofFloat2.start();
                HandLongPressView.this.f7759b.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (HandLongPressView.this.f7762e) {
                    HandLongPressView.this.f7760c.m12178a();
                    HandLongPressView.this.f7760c.setAlpha(1.0f);
                } else {
                    HandLongPressView.this.f7760c.m12179b();
                    HandLongPressView.this.f7760c.setAlpha(0.0f);
                }
                HandLongPressView.this.f7762e = !r2.f7762e;
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f7759b, "scaleY", 1.0f, 0.8f);
        ofFloat2.setDuration(1000L);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        this.f7761d.playTogether(ofFloat, ofFloat2);
    }

    public void setGuideText(String str) {
        this.f7763f.setText(str);
    }

    public void setGuideTextColor(int i2) {
        this.f7763f.setTextColor(i2);
    }

    /* renamed from: a */
    public void m12217a() {
        this.f7761d.start();
    }

    /* renamed from: b */
    public void m12218b() {
        AnimatorSet animatorSet = this.f7761d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        CircleRippleView circleRippleView = this.f7760c;
        if (circleRippleView != null) {
            circleRippleView.m12179b();
        }
    }
}
