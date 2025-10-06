package com.bytedance.sdk.openadsdk.common;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.core.model.C2943p;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* compiled from: LandingPageLoadingDefaultStyle.java */
/* renamed from: com.bytedance.sdk.openadsdk.common.c */
/* loaded from: classes2.dex */
public class C2755c extends AbstractC2757e {

    /* renamed from: a */
    ObjectAnimator f9845a;

    /* renamed from: h */
    private AnimatorSet f9846h;

    /* renamed from: i */
    private LinearLayout f9847i;

    @Override // com.bytedance.sdk.openadsdk.common.AbstractC2757e
    /* renamed from: a */
    public void mo14509a(int i2) {
    }

    public C2755c(Context context, String str, String[] strArr, C2941n c2941n, C2943p c2943p) {
        super(context, str, strArr, c2941n, c2943p);
    }

    @Override // com.bytedance.sdk.openadsdk.common.AbstractC2757e
    /* renamed from: a */
    protected void mo14508a() {
        this.f9861e = m14507f();
    }

    /* renamed from: f */
    private View m14507f() {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(this.f9862f);
        pAGLinearLayout.setGravity(17);
        pAGLinearLayout.setOrientation(1);
        this.f9847i = new LinearLayout(this.f9862f);
        this.f9847i.setLayoutDirection(0);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, C3165ad.m18372b(this.f9862f, 60.0f));
        this.f9847i.setGravity(17);
        this.f9847i.setOrientation(0);
        pAGLinearLayout.addView(this.f9847i, layoutParams);
        int m18372b = C3165ad.m18372b(this.f9862f, 17.0f);
        int m18372b2 = C3165ad.m18372b(this.f9862f, 35.0f);
        int m18372b3 = C3165ad.m18372b(this.f9862f, 1.5f);
        View view = new View(this.f9862f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(m18372b, m18372b2);
        int i2 = -m18372b3;
        layoutParams2.rightMargin = i2;
        view.setBackgroundResource(C2535s.m13529d(this.f9862f, "tt_ad_landing_loading_three_left"));
        this.f9847i.addView(view, layoutParams2);
        View view2 = new View(this.f9862f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(m18372b, m18372b2);
        layoutParams3.rightMargin = i2;
        view2.setBackgroundResource(C2535s.m13529d(this.f9862f, "tt_ad_landing_loading_three_mid"));
        this.f9847i.addView(view2, layoutParams3);
        View view3 = new View(this.f9862f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(m18372b, m18372b2);
        view3.setBackgroundResource(C2535s.m13529d(this.f9862f, "tt_ad_landing_loading_three_mid"));
        this.f9847i.addView(view3, layoutParams4);
        View view4 = new View(this.f9862f);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(m18372b, m18372b2);
        layoutParams5.leftMargin = i2;
        view4.setBackgroundResource(C2535s.m13529d(this.f9862f, "tt_ad_landing_loading_three_mid"));
        this.f9847i.addView(view4, layoutParams5);
        View view5 = new View(this.f9862f);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(m18372b, m18372b2);
        layoutParams6.leftMargin = i2;
        view5.setBackgroundResource(C2535s.m13529d(this.f9862f, "tt_ad_landing_loading_three_right"));
        this.f9847i.addView(view5, layoutParams6);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(this.f9862f);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams7.topMargin = C3165ad.m18372b(this.f9862f, 10.0f);
        pAGLinearLayout2.setGravity(17);
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout.addView(pAGLinearLayout2, layoutParams7);
        PAGTextView pAGTextView = new PAGTextView(this.f9862f);
        pAGTextView.setId(C3174i.f13184bt);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams8.gravity = 17;
        pAGTextView.setGravity(17);
        pAGTextView.setPadding(C3165ad.m18372b(this.f9862f, 10.0f), 0, 0, 0);
        pAGTextView.setText(C2535s.m13523a(this.f9862f, "tt_loading_language"));
        pAGTextView.setTextColor(Color.parseColor("#80161823"));
        pAGTextView.setTextSize(14.0f);
        pAGLinearLayout2.addView(pAGTextView, layoutParams8);
        if (this.f9863g != null) {
            pAGTextView.setText(this.f9863g.m16202c());
        }
        return pAGLinearLayout;
    }

    @Override // com.bytedance.sdk.openadsdk.common.AbstractC2757e
    /* renamed from: b */
    public void mo14510b() {
        this.f9846h = new AnimatorSet();
        LinearLayout linearLayout = this.f9847i;
        if (linearLayout != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(linearLayout.getChildAt(0), "translationY", -9.0f, 9.0f).setDuration(300L);
            this.f9845a = duration;
            duration.setRepeatMode(2);
            this.f9845a.setRepeatCount(-1);
            AnimatorSet.Builder play = this.f9846h.play(this.f9845a);
            for (int i2 = 1; i2 < this.f9847i.getChildCount(); i2++) {
                float f2 = i2 % 2 == 0 ? 9.0f : -9.0f;
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f9847i.getChildAt(i2), "translationY", -f2, f2).setDuration(300L);
                duration2.setRepeatMode(2);
                duration2.setRepeatCount(-1);
                play = play.with(duration2);
            }
            this.f9846h.start();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.common.AbstractC2757e
    /* renamed from: c */
    public void mo14511c() {
        ObjectAnimator objectAnimator = this.f9845a;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        AnimatorSet animatorSet = this.f9846h;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.common.AbstractC2757e
    /* renamed from: d */
    public void mo14512d() {
        super.mo14512d();
    }
}
