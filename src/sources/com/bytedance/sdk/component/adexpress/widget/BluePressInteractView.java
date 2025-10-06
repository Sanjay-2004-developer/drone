package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class BluePressInteractView extends FrameLayout {

    /* renamed from: a */
    private AnimatorSet f7655a;

    /* renamed from: b */
    private ObjectAnimator f7656b;

    /* renamed from: c */
    private boolean f7657c;

    /* renamed from: d */
    private View f7658d;

    /* renamed from: e */
    private View f7659e;

    /* renamed from: f */
    private View f7660f;

    /* renamed from: g */
    private ImageView f7661g;

    /* renamed from: h */
    private int f7662h;

    /* renamed from: i */
    private int f7663i;

    /* renamed from: j */
    private Context f7664j;

    public BluePressInteractView(Context context, int i2, int i3) {
        super(context);
        this.f7657c = false;
        this.f7655a = new AnimatorSet();
        this.f7662h = i2;
        this.f7663i = i3;
        this.f7664j = context;
        m12157c();
        m12158d();
    }

    /* renamed from: c */
    private void m12157c() {
        View view = new View(this.f7664j);
        this.f7658d = view;
        view.setBackground(m12152a("#1A7BBEFF", "#337BBEFF"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (this.f7662h * 0.45d), (int) (this.f7663i * 0.45d));
        layoutParams.gravity = 17;
        this.f7658d.setLayoutParams(layoutParams);
        addView(this.f7658d);
        View view2 = new View(this.f7664j);
        this.f7659e = view2;
        view2.setBackground(m12152a("#337BBEFF", "#807BBEFF"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (this.f7662h * 0.25d), (int) (this.f7663i * 0.25d));
        layoutParams2.gravity = 17;
        this.f7659e.setLayoutParams(layoutParams2);
        addView(this.f7659e);
        View view3 = new View(this.f7664j);
        this.f7660f = view3;
        view3.setBackground(m12152a("#807BBEFF", "#FF7BBEFF"));
        int i2 = this.f7662h;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (i2 * 0.25d), (int) (i2 * 0.25d));
        layoutParams3.gravity = 17;
        this.f7660f.setLayoutParams(layoutParams3);
        addView(this.f7660f);
        ImageView imageView = new ImageView(this.f7664j);
        this.f7661g = imageView;
        imageView.setImageResource(C2535s.m13529d(getContext(), "tt_blue_hand"));
        this.f7661g.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams((int) (this.f7662h * 0.62d), (int) (this.f7663i * 0.53d));
        layoutParams4.gravity = 17;
        layoutParams4.topMargin = (layoutParams4.width / 2) - 5;
        layoutParams4.leftMargin = (layoutParams4.height / 2) - 5;
        this.f7661g.setLayoutParams(layoutParams4);
        addView(this.f7661g);
    }

    /* renamed from: d */
    private void m12158d() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f7658d, "scaleX", 1.0f, 2.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f7658d, "scaleY", 1.0f, 2.0f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f7659e, "scaleX", 1.0f, 2.5f, 1.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.f7659e, "scaleY", 1.0f, 2.5f, 1.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f7660f, "scaleX", 1.0f, 1.5f, 1.0f);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.f7660f, "scaleY", 1.0f, 1.5f, 1.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.f7661g, "rotation", 0.0f, -20.0f, 0.0f);
        this.f7656b = ofFloat7;
        ofFloat7.setDuration(1000L);
        this.f7655a.setDuration(1500L);
        this.f7655a.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f7655a.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4).with(ofFloat5).with(ofFloat6);
        this.f7655a.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.widget.BluePressInteractView.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (BluePressInteractView.this.f7657c) {
                    return;
                }
                BluePressInteractView.this.f7656b.start();
                BluePressInteractView.this.f7655a.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                BluePressInteractView.this.f7657c = true;
            }
        });
    }

    /* renamed from: a */
    private GradientDrawable m12152a(String str, String str2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setStroke(1, Color.parseColor(str2));
        return gradientDrawable;
    }

    /* renamed from: a */
    public void m12159a() {
        this.f7657c = false;
        ObjectAnimator objectAnimator = this.f7656b;
        if (objectAnimator == null || this.f7655a == null) {
            return;
        }
        objectAnimator.start();
        this.f7655a.start();
    }

    /* renamed from: b */
    public void m12160b() {
        this.f7657c = true;
        ObjectAnimator objectAnimator = this.f7656b;
        if (objectAnimator == null || this.f7655a == null) {
            return;
        }
        objectAnimator.cancel();
        this.f7655a.cancel();
    }
}
