package com.bytedance.sdk.component.adexpress.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class CircleLongPressView extends FrameLayout {

    /* renamed from: a */
    private Context f7679a;

    /* renamed from: b */
    private ImageView f7680b;

    /* renamed from: c */
    private ImageView f7681c;

    /* renamed from: d */
    private TextView f7682d;

    /* renamed from: e */
    private RingProgressView f7683e;

    /* renamed from: f */
    private AnimatorSet f7684f;

    public CircleLongPressView(Context context) {
        super(context);
        this.f7684f = new AnimatorSet();
        this.f7679a = context;
        m12171e();
        m12172f();
    }

    /* renamed from: e */
    private void m12171e() {
        FrameLayout frameLayout = new FrameLayout(this.f7679a);
        this.f7683e = new RingProgressView(this.f7679a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7679a, 95.0f), (int) C2170e.m11558a(this.f7679a, 95.0f));
        layoutParams.gravity = 17;
        frameLayout.addView(this.f7683e, layoutParams);
        ImageView imageView = new ImageView(this.f7679a);
        this.f7680b = imageView;
        imageView.setImageResource(C2535s.m13529d(this.f7679a, "tt_interact_circle"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7679a, 75.0f), (int) C2170e.m11558a(this.f7679a, 75.0f));
        layoutParams2.gravity = 17;
        frameLayout.addView(this.f7680b, layoutParams2);
        ImageView imageView2 = new ImageView(this.f7679a);
        this.f7681c = imageView2;
        imageView2.setImageResource(C2535s.m13529d(this.f7679a, "tt_interact_oval"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7679a, 63.0f), (int) C2170e.m11558a(this.f7679a, 63.0f));
        layoutParams3.gravity = 17;
        frameLayout.addView(this.f7681c, layoutParams3);
        addView(frameLayout);
        TextView textView = new TextView(this.f7679a);
        this.f7682d = textView;
        textView.setTextColor(-1);
        this.f7682d.setMaxLines(1);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 81;
        addView(this.f7682d, layoutParams4);
    }

    /* renamed from: f */
    private void m12172f() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f7681c, "scaleX", 1.0f, 0.9f);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.setRepeatMode(2);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f7681c, "scaleY", 1.0f, 0.9f);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f7684f.setDuration(800L);
        this.f7684f.playTogether(ofFloat, ofFloat2);
    }

    public void setGuideText(String str) {
        this.f7682d.setText(str);
    }

    /* renamed from: a */
    public void m12173a() {
        this.f7684f.start();
    }

    /* renamed from: b */
    public void m12174b() {
        this.f7684f.cancel();
    }

    /* renamed from: c */
    public void m12175c() {
        this.f7683e.m12237a();
    }

    /* renamed from: d */
    public void m12176d() {
        this.f7683e.m12238b();
        this.f7683e.m12239c();
    }
}
