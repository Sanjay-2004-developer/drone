package com.bytedance.sdk.component.adexpress.widget;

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
import com.bytedance.sdk.component.adexpress.layout.TTHandWriggleGuide;
import com.bytedance.sdk.component.utils.C2536t;

/* loaded from: classes2.dex */
public class WriggleGuideAnimationView extends LinearLayout {

    /* renamed from: a */
    private TextView f7870a;

    /* renamed from: b */
    private ImageView f7871b;

    /* renamed from: c */
    private C2536t f7872c;

    /* renamed from: d */
    private TextView f7873d;

    /* renamed from: e */
    private InterfaceC2309a f7874e;

    /* renamed from: f */
    private LinearLayout f7875f;

    /* renamed from: g */
    private WriggleGuideView f7876g;

    /* renamed from: h */
    private int f7877h;

    /* renamed from: com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView$a */
    public interface InterfaceC2309a {
    }

    public WriggleGuideAnimationView(Context context, View view, int i2) {
        super(context);
        this.f7877h = i2;
        m12269a(context, view);
    }

    /* renamed from: a */
    private void m12269a(Context context, View view) {
        setClipChildren(false);
        addView(view);
        if (view instanceof TTHandWriggleGuide) {
            TTHandWriggleGuide tTHandWriggleGuide = (TTHandWriggleGuide) view;
            this.f7875f = tTHandWriggleGuide.getWriggleLayout();
            this.f7871b = tTHandWriggleGuide.getTopImage();
            this.f7876g = tTHandWriggleGuide.getProgressImg();
            this.f7870a = tTHandWriggleGuide.getTopText();
            this.f7873d = tTHandWriggleGuide.getBarText();
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.f7875f.setBackground(gradientDrawable);
    }

    public void setShakeText(String str) {
        this.f7873d.setText(str);
    }

    public LinearLayout getWriggleLayout() {
        return this.f7875f;
    }

    public WriggleGuideView getWriggleProgressIv() {
        return this.f7876g;
    }

    public TextView getTopTextView() {
        return this.f7870a;
    }

    public void setOnShakeViewListener(InterfaceC2309a interfaceC2309a) {
        this.f7874e = interfaceC2309a;
    }

    /* renamed from: com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView$1 */
    class RunnableC23071 implements Runnable {
        RunnableC23071() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (WriggleGuideAnimationView.this.f7871b != null) {
                final RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -35.0f, 1, 0.5f, 1, 0.5f);
                rotateAnimation.setInterpolator(new InterpolatorC2310b(null));
                rotateAnimation.setDuration(1500L);
                rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView.1.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        WriggleGuideAnimationView.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                WriggleGuideAnimationView.this.f7871b.startAnimation(rotateAnimation);
                            }
                        }, 300L);
                    }
                });
                WriggleGuideAnimationView.this.f7871b.startAnimation(rotateAnimation);
            }
        }
    }

    /* renamed from: a */
    public void m12270a() {
        postDelayed(new RunnableC23071(), 500L);
    }

    /* renamed from: com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView$b */
    private static class InterpolatorC2310b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            return f2 <= 0.4f ? f2 * 2.5f : f2 <= 0.8f ? (f2 * (-2.2f)) + 1.86f : (f2 * (-0.7f)) + 0.7f;
        }

        private InterpolatorC2310b() {
        }

        /* synthetic */ InterpolatorC2310b(RunnableC23071 runnableC23071) {
            this();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.f7872c == null) {
                this.f7872c = new C2536t(getContext().getApplicationContext());
            }
            this.f7872c.m13541a(new C2536t.a() { // from class: com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView.2
            });
            this.f7872c.m13543b(this.f7877h);
            this.f7872c.m13538a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2536t c2536t = this.f7872c;
        if (c2536t != null) {
            c2536t.m13542b();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        C2536t c2536t = this.f7872c;
        if (c2536t != null) {
            if (z) {
                c2536t.m13538a();
            } else {
                c2536t.m13542b();
            }
        }
    }
}
