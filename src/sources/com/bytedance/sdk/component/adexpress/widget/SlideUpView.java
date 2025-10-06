package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicSplashSlideUp;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicSplashSlideUp5;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2140b;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2528l;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* loaded from: classes2.dex */
public class SlideUpView extends RelativeLayout {

    /* renamed from: a */
    private ImageView f7836a;

    /* renamed from: b */
    private ImageView f7837b;

    /* renamed from: c */
    private ImageView f7838c;

    /* renamed from: d */
    private TextView f7839d;

    /* renamed from: e */
    private TextView f7840e;

    /* renamed from: f */
    private AnimatorSet f7841f;

    /* renamed from: g */
    private AnimatorSet f7842g;

    /* renamed from: h */
    private AnimatorSet f7843h;

    /* renamed from: i */
    private AnimatorSet f7844i;

    /* renamed from: j */
    private String f7845j;

    /* renamed from: k */
    private int f7846k;

    public SlideUpView(Context context) {
        super(context);
        this.f7841f = new AnimatorSet();
        this.f7842g = new AnimatorSet();
        this.f7843h = new AnimatorSet();
        this.f7844i = new AnimatorSet();
        this.f7846k = 100;
        mo12184a(context);
    }

    public SlideUpView(Context context, String str) {
        super(context);
        this.f7841f = new AnimatorSet();
        this.f7842g = new AnimatorSet();
        this.f7843h = new AnimatorSet();
        this.f7844i = new AnimatorSet();
        this.f7846k = 100;
        setClipChildren(false);
        this.f7845j = str;
        mo12184a(context);
    }

    /* renamed from: a */
    protected void mo12184a(Context context) {
        if (context == null) {
            context = C2172d.m11568a();
        }
        if (CampaignEx.CLICKMODE_ON.equals(this.f7845j)) {
            addView(new TTDynamicSplashSlideUp5(context));
            this.f7846k = (int) (this.f7846k * 1.25d);
        } else {
            addView(new TTDynamicSplashSlideUp(context));
        }
        this.f7836a = (ImageView) findViewById(C2178a.f7115o);
        this.f7837b = (ImageView) findViewById(C2178a.f7114n);
        this.f7839d = (TextView) findViewById(C2178a.f7119s);
        this.f7838c = (ImageView) findViewById(C2178a.f7116p);
        this.f7840e = (TextView) findViewById(C2178a.f7118r);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.f7841f;
    }

    /* renamed from: a */
    public void mo12183a() {
        m12261c();
        this.f7841f.start();
        this.f7841f.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.widget.SlideUpView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                SlideUpView.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.SlideUpView.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SlideUpView.this.f7841f.start();
                    }
                }, 200L);
            }
        });
    }

    /* renamed from: c */
    public void m12261c() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f7836a, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f7836a, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f7836a, "translationY", 0.0f, C2170e.m11558a(getContext(), -this.f7846k));
        ofFloat3.setInterpolator(C2140b.m11247a(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, (int) C2170e.m11558a(getContext(), this.f7846k));
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.widget.SlideUpView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Integer num = (Integer) valueAnimator.getAnimatedValue();
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) SlideUpView.this.f7838c.getLayoutParams();
                layoutParams.height = num.intValue();
                SlideUpView.this.f7838c.setLayoutParams(layoutParams);
            }
        });
        ofInt.setInterpolator(C2140b.m11247a(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.f7838c, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f7838c, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.f7837b, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.f7837b, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.f7837b, "scaleX", 0.0f, 1.0f);
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.f7837b, "scaleY", 0.0f, 1.0f);
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(this.f7837b, "translationY", 0.0f, C2170e.m11558a(getContext(), -this.f7846k));
        ofFloat10.setInterpolator(C2140b.m11247a(0.2f, 0.0f, 0.3f, 1.0f));
        this.f7842g.setDuration(50L);
        this.f7844i.setDuration(1500L);
        this.f7843h.setDuration(50L);
        this.f7842g.playTogether(ofFloat2, ofFloat7, ofFloat5);
        this.f7843h.playTogether(ofFloat, ofFloat6, ofFloat8, ofFloat9, ofFloat4);
        this.f7844i.playTogether(ofFloat3, ofInt, ofFloat10);
        this.f7841f.playSequentially(this.f7843h, this.f7844i, this.f7842g);
    }

    /* renamed from: b */
    public void mo12185b() {
        try {
            AnimatorSet animatorSet = this.f7841f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.f7843h;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.f7842g;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.f7844i;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Exception e2) {
            C2528l.m13485d(e2.getMessage());
        }
    }

    public void setGuideText(String str) {
        TextView textView = this.f7839d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setSlideText(String str) {
        if (this.f7840e != null) {
            if (TextUtils.isEmpty(str)) {
                this.f7840e.setText("");
            } else {
                this.f7840e.setText(str);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mo12185b();
    }
}
