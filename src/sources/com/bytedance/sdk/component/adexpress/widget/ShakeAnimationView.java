package com.bytedance.sdk.component.adexpress.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.layout.InterfaceC2277a;
import com.bytedance.sdk.component.utils.C2536t;

/* loaded from: classes2.dex */
public class ShakeAnimationView extends LinearLayout {

    /* renamed from: a */
    private TextView f7803a;

    /* renamed from: b */
    private ImageView f7804b;

    /* renamed from: c */
    private C2536t f7805c;

    /* renamed from: d */
    private TextView f7806d;

    /* renamed from: e */
    private InterfaceC2298a f7807e;

    /* renamed from: f */
    private LinearLayout f7808f;

    /* renamed from: g */
    private int f7809g;

    /* renamed from: h */
    private int f7810h;

    /* renamed from: i */
    private int f7811i;

    /* renamed from: com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView$a */
    public interface InterfaceC2298a {
    }

    public ShakeAnimationView(Context context, View view, int i2, int i3, int i4) {
        super(context);
        this.f7809g = i2;
        this.f7810h = i3;
        this.f7811i = i4;
        mo12246a(context, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    protected void mo12246a(Context context, View view) {
        addView(view);
        if (view instanceof InterfaceC2277a) {
            InterfaceC2277a interfaceC2277a = (InterfaceC2277a) view;
            this.f7808f = interfaceC2277a.getHandContainer();
            this.f7804b = interfaceC2277a.getRockImg();
            this.f7803a = interfaceC2277a.getRockTopText();
            this.f7806d = interfaceC2277a.getRockText();
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.f7808f.setBackground(gradientDrawable);
    }

    public void setShakeText(String str) {
        this.f7806d.setText(str);
    }

    public LinearLayout getShakeLayout() {
        return this.f7808f;
    }

    public void setOnShakeViewListener(InterfaceC2298a interfaceC2298a) {
        this.f7807e = interfaceC2298a;
    }

    /* renamed from: a */
    public void m12245a() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        ofFloat.start();
        postDelayed(new RunnableC22961(), 500L);
    }

    /* renamed from: com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView$1 */
    class RunnableC22961 implements Runnable {
        RunnableC22961() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ShakeAnimationView.this.f7804b != null) {
                final RotateAnimation rotateAnimation = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
                rotateAnimation.setInterpolator(new InterpolatorC2299b(null));
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView.1.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        ShakeAnimationView.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ShakeAnimationView.this.f7804b.startAnimation(rotateAnimation);
                            }
                        }, 250L);
                    }
                });
                ShakeAnimationView.this.f7804b.startAnimation(rotateAnimation);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView$b */
    private static class InterpolatorC2299b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            return f2 <= 0.25f ? (f2 * (-2.0f)) + 0.5f : f2 <= 0.5f ? (f2 * 4.0f) - 1.0f : f2 <= 0.75f ? (f2 * (-4.0f)) + 3.0f : (f2 * 2.0f) - 1.5f;
        }

        private InterpolatorC2299b() {
        }

        /* synthetic */ InterpolatorC2299b(RunnableC22961 runnableC22961) {
            this();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.f7805c == null) {
                this.f7805c = new C2536t(getContext().getApplicationContext());
            }
            this.f7805c.m13541a(new C2536t.a() { // from class: com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView.2
            });
            this.f7805c.m13539a(this.f7809g);
            this.f7805c.m13544c(this.f7810h);
            this.f7805c.m13540a(this.f7811i);
            this.f7805c.m13538a();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        C2536t c2536t = this.f7805c;
        if (c2536t != null) {
            if (z) {
                c2536t.m13538a();
            } else {
                c2536t.m13542b();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2536t c2536t = this.f7805c;
        if (c2536t != null) {
            c2536t.m13542b();
        }
    }
}
