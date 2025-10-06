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
public class PressInteractView extends FrameLayout {

    /* renamed from: a */
    private Context f7773a;

    /* renamed from: b */
    private ImageView f7774b;

    /* renamed from: c */
    private SplashDiffuseView f7775c;

    /* renamed from: d */
    private AnimatorSet f7776d;

    /* renamed from: e */
    private boolean f7777e;

    /* renamed from: f */
    private TextView f7778f;

    public PressInteractView(Context context) {
        super(context);
        this.f7777e = true;
        this.f7773a = context;
        this.f7776d = new AnimatorSet();
        m12231c();
        m12232d();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.PressInteractView.1
            @Override // java.lang.Runnable
            public void run() {
                int m11558a = (int) C2170e.m11558a(PressInteractView.this.f7773a, 50.0f);
                int m11558a2 = (int) C2170e.m11558a(PressInteractView.this.f7773a, 50.0f);
                if (PressInteractView.this.f7775c.getMeasuredHeight() > 0) {
                    m11558a = PressInteractView.this.f7775c.getMeasuredHeight();
                }
                if (PressInteractView.this.f7775c.getMeasuredWidth() > 0) {
                    m11558a2 = PressInteractView.this.f7775c.getMeasuredWidth();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) PressInteractView.this.f7774b.getLayoutParams();
                layoutParams.topMargin = ((int) ((m11558a / 2.0f) - C2170e.m11558a(PressInteractView.this.getContext(), 5.0f))) + ((int) C2170e.m11558a(PressInteractView.this.f7773a, 40.0f));
                layoutParams.leftMargin = ((int) ((m11558a2 / 2.0f) - C2170e.m11558a(PressInteractView.this.getContext(), 5.0f))) + ((int) C2170e.m11558a(PressInteractView.this.f7773a, 20.0f));
                layoutParams.bottomMargin = (int) (((-m11558a) / 2.0f) + C2170e.m11558a(PressInteractView.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-m11558a2) / 2.0f) + C2170e.m11558a(PressInteractView.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                PressInteractView.this.f7774b.setLayoutParams(layoutParams);
            }
        });
    }

    /* renamed from: c */
    private void m12231c() {
        this.f7775c = new SplashDiffuseView(this.f7773a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7773a, 50.0f), (int) C2170e.m11558a(this.f7773a, 50.0f));
        layoutParams.gravity = BadgeDrawable.TOP_START;
        layoutParams.topMargin = (int) C2170e.m11558a(this.f7773a, 40.0f);
        layoutParams.leftMargin = (int) C2170e.m11558a(this.f7773a, 20.0f);
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.f7775c, layoutParams);
        this.f7774b = new ImageView(this.f7773a);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7773a, 78.0f), (int) C2170e.m11558a(this.f7773a, 78.0f));
        this.f7774b.setImageResource(C2535s.m13529d(this.f7773a, "tt_splash_hand"));
        addView(this.f7774b, layoutParams2);
        TextView textView = new TextView(this.f7773a);
        this.f7778f = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) C2170e.m11558a(this.f7773a, 10.0f);
        addView(this.f7778f, layoutParams3);
        this.f7778f.setVisibility(8);
    }

    /* renamed from: d */
    private void m12232d() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f7774b, "scaleX", 1.0f, 1.0f, 1.0f, 0.9f);
        ofFloat.setDuration(600L);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.widget.PressInteractView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(PressInteractView.this.f7774b, "alpha", 0.0f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setInterpolator(new LinearInterpolator());
                ofFloat2.start();
                PressInteractView.this.f7774b.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (PressInteractView.this.f7777e) {
                    PressInteractView.this.f7775c.m12265a();
                }
                PressInteractView.this.f7777e = !r2.f7777e;
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f7774b, "scaleY", 1.0f, 1.0f, 1.0f, 0.9f);
        ofFloat2.setDuration(600L);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        this.f7776d.playTogether(ofFloat, ofFloat2);
    }

    public void setGuideText(String str) {
        this.f7778f.setVisibility(0);
        this.f7778f.setText(str);
    }

    public void setGuideTextColor(int i2) {
        this.f7778f.setTextColor(i2);
    }

    /* renamed from: a */
    public void m12234a() {
        this.f7776d.start();
    }

    /* renamed from: b */
    public void m12235b() {
        AnimatorSet animatorSet = this.f7776d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
