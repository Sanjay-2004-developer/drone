package com.bytedance.sdk.openadsdk.common;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.utils.ad;

/* compiled from: LandingPageLoadingDefaultStyle.java */
/* loaded from: classes2.dex */
public class c extends e {

    /* renamed from: a, reason: collision with root package name */
    ObjectAnimator f4999a;

    /* renamed from: h, reason: collision with root package name */
    private AnimatorSet f5000h;

    /* renamed from: i, reason: collision with root package name */
    private LinearLayout f5001i;

    @Override // com.bytedance.sdk.openadsdk.common.e
    public void a(int i2) {
    }

    public c(Context context, String str, String[] strArr, n nVar, p pVar) {
        super(context, str, strArr, nVar, pVar);
    }

    @Override // com.bytedance.sdk.openadsdk.common.e
    protected void a() {
        this.f5015e = f();
    }

    private View f() {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(this.f5016f);
        pAGLinearLayout.setGravity(17);
        pAGLinearLayout.setOrientation(1);
        this.f5001i = new LinearLayout(this.f5016f);
        this.f5001i.setLayoutDirection(0);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, ad.b(this.f5016f, 60.0f));
        this.f5001i.setGravity(17);
        this.f5001i.setOrientation(0);
        pAGLinearLayout.addView(this.f5001i, layoutParams);
        int b2 = ad.b(this.f5016f, 17.0f);
        int b3 = ad.b(this.f5016f, 35.0f);
        int b4 = ad.b(this.f5016f, 1.5f);
        View view = new View(this.f5016f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(b2, b3);
        int i2 = -b4;
        layoutParams2.rightMargin = i2;
        view.setBackgroundResource(s.d(this.f5016f, "tt_ad_landing_loading_three_left"));
        this.f5001i.addView(view, layoutParams2);
        View view2 = new View(this.f5016f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(b2, b3);
        layoutParams3.rightMargin = i2;
        view2.setBackgroundResource(s.d(this.f5016f, "tt_ad_landing_loading_three_mid"));
        this.f5001i.addView(view2, layoutParams3);
        View view3 = new View(this.f5016f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(b2, b3);
        view3.setBackgroundResource(s.d(this.f5016f, "tt_ad_landing_loading_three_mid"));
        this.f5001i.addView(view3, layoutParams4);
        View view4 = new View(this.f5016f);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(b2, b3);
        layoutParams5.leftMargin = i2;
        view4.setBackgroundResource(s.d(this.f5016f, "tt_ad_landing_loading_three_mid"));
        this.f5001i.addView(view4, layoutParams5);
        View view5 = new View(this.f5016f);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(b2, b3);
        layoutParams6.leftMargin = i2;
        view5.setBackgroundResource(s.d(this.f5016f, "tt_ad_landing_loading_three_right"));
        this.f5001i.addView(view5, layoutParams6);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(this.f5016f);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams7.topMargin = ad.b(this.f5016f, 10.0f);
        pAGLinearLayout2.setGravity(17);
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout.addView(pAGLinearLayout2, layoutParams7);
        PAGTextView pAGTextView = new PAGTextView(this.f5016f);
        pAGTextView.setId(com.bytedance.sdk.openadsdk.utils.i.bt);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams8.gravity = 17;
        pAGTextView.setGravity(17);
        pAGTextView.setPadding(ad.b(this.f5016f, 10.0f), 0, 0, 0);
        pAGTextView.setText(s.a(this.f5016f, "tt_loading_language"));
        pAGTextView.setTextColor(Color.parseColor("#80161823"));
        pAGTextView.setTextSize(14.0f);
        pAGLinearLayout2.addView(pAGTextView, layoutParams8);
        if (this.f5017g != null) {
            pAGTextView.setText(this.f5017g.c());
        }
        return pAGLinearLayout;
    }

    @Override // com.bytedance.sdk.openadsdk.common.e
    public void b() {
        this.f5000h = new AnimatorSet();
        LinearLayout linearLayout = this.f5001i;
        if (linearLayout != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(linearLayout.getChildAt(0), "translationY", -9.0f, 9.0f).setDuration(300L);
            this.f4999a = duration;
            duration.setRepeatMode(2);
            this.f4999a.setRepeatCount(-1);
            AnimatorSet.Builder play = this.f5000h.play(this.f4999a);
            for (int i2 = 1; i2 < this.f5001i.getChildCount(); i2++) {
                float f2 = i2 % 2 == 0 ? 9.0f : -9.0f;
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f5001i.getChildAt(i2), "translationY", -f2, f2).setDuration(300L);
                duration2.setRepeatMode(2);
                duration2.setRepeatCount(-1);
                play = play.with(duration2);
            }
            this.f5000h.start();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.common.e
    public void c() {
        ObjectAnimator objectAnimator = this.f4999a;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        AnimatorSet animatorSet = this.f5000h;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.common.e
    public void d() {
        super.d();
    }
}
