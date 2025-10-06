package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2140b;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class SlideRightView extends FrameLayout {

    /* renamed from: a */
    private Context f7818a;

    /* renamed from: b */
    private ImageView f7819b;

    /* renamed from: c */
    private ImageView f7820c;

    /* renamed from: d */
    private ImageView f7821d;

    /* renamed from: e */
    private TextView f7822e;

    /* renamed from: f */
    private AnimatorSet f7823f;

    /* renamed from: g */
    private AnimatorSet f7824g;

    /* renamed from: h */
    private AnimatorSet f7825h;

    /* renamed from: i */
    private AnimatorSet f7826i;

    public SlideRightView(Context context) {
        super(context);
        this.f7823f = new AnimatorSet();
        this.f7824g = new AnimatorSet();
        this.f7825h = new AnimatorSet();
        this.f7826i = new AnimatorSet();
        this.f7818a = context;
        m12249b();
    }

    /* renamed from: b */
    private void m12249b() {
        ImageView imageView = new ImageView(this.f7818a);
        this.f7821d = imageView;
        imageView.setBackgroundResource(C2535s.m13529d(this.f7818a, "tt_splash_slide_right_bg"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        layoutParams.gravity = 48;
        addView(this.f7821d, layoutParams);
        setClipChildren(false);
        setClipToPadding(false);
        ImageView imageView2 = new ImageView(this.f7818a);
        this.f7820c = imageView2;
        imageView2.setImageResource(C2535s.m13529d(this.f7818a, "tt_splash_slide_right_circle"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7818a, 50.0f), (int) C2170e.m11558a(this.f7818a, 50.0f));
        layoutParams2.gravity = 48;
        addView(this.f7820c, layoutParams2);
        ImageView imageView3 = new ImageView(this.f7818a);
        this.f7819b = imageView3;
        imageView3.setImageResource(C2535s.m13529d(this.f7818a, "tt_splash_hand2"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7818a, 80.0f), (int) C2170e.m11558a(this.f7818a, 80.0f));
        layoutParams3.gravity = 48;
        addView(this.f7819b, layoutParams3);
        TextView textView = new TextView(this.f7818a);
        this.f7822e = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 80;
        addView(this.f7822e, layoutParams4);
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.SlideRightView.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) SlideRightView.this.f7819b.getLayoutParams();
                layoutParams5.topMargin = (int) ((SlideRightView.this.f7820c.getMeasuredHeight() / 2.0f) - C2170e.m11558a(SlideRightView.this.getContext(), 7.0f));
                layoutParams5.leftMargin = -SlideRightView.this.f7820c.getMeasuredWidth();
                layoutParams5.setMarginStart(layoutParams5.leftMargin);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                SlideRightView.this.f7819b.setLayoutParams(layoutParams5);
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) SlideRightView.this.f7821d.getLayoutParams();
                layoutParams6.topMargin = (int) ((SlideRightView.this.f7820c.getMeasuredHeight() / 2.0f) - C2170e.m11558a(SlideRightView.this.getContext(), 5.0f));
                layoutParams6.leftMargin = (int) (SlideRightView.this.f7820c.getMeasuredWidth() / 2.0f);
                layoutParams5.setMarginStart(layoutParams5.leftMargin);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                SlideRightView.this.f7821d.setLayoutParams(layoutParams6);
            }
        });
    }

    /* renamed from: c */
    private void m12251c() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f7819b, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f7820c, "scaleX", 0.0f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f7820c, "scaleY", 0.0f, 1.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.f7821d, "alpha", 0.0f, 1.0f);
        this.f7825h.setDuration(300L);
        this.f7825h.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f7819b, "translationX", 0.0f, C2170e.m11558a(getContext(), 80.0f));
        ofFloat5.setInterpolator(C2140b.m11247a(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, (int) C2170e.m11558a(getContext(), 80.0f));
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.widget.SlideRightView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Integer num = (Integer) valueAnimator.getAnimatedValue();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) SlideRightView.this.f7821d.getLayoutParams();
                layoutParams.width = num.intValue();
                SlideRightView.this.f7821d.setLayoutParams(layoutParams);
            }
        });
        ofInt.setInterpolator(C2140b.m11247a(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.f7820c, "translationX", 0.0f, C2170e.m11558a(getContext(), 80.0f));
        ofFloat6.setInterpolator(C2140b.m11247a(0.2f, 0.0f, 0.3f, 1.0f));
        this.f7826i.setDuration(1500L);
        this.f7826i.playTogether(ofFloat5, ofInt, ofFloat6);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.f7819b, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.f7821d, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.f7820c, "alpha", 1.0f, 0.0f);
        this.f7824g.setDuration(50L);
        this.f7824g.playTogether(ofFloat7, ofFloat8, ofFloat9);
        this.f7823f.playSequentially(this.f7825h, this.f7826i, this.f7824g);
    }

    /* renamed from: a */
    public void m12253a() {
        m12251c();
        this.f7823f.start();
        this.f7823f.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.widget.SlideRightView.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                SlideRightView.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.SlideRightView.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SlideRightView.this.f7823f.start();
                    }
                }, 200L);
            }
        });
    }

    public void setGuideText(String str) {
        this.f7822e.setText(str);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
    }
}
