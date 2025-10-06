package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.widget.TwoSemicirclesView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class PAGLoadingBaseLayout extends PAGRelativeLayout {

    /* renamed from: a */
    TTRoundRectImageView f10614a;

    /* renamed from: b */
    PAGTextView f10615b;

    /* renamed from: c */
    PAGProgressBar f10616c;

    /* renamed from: d */
    PAGTextView f10617d;

    /* renamed from: e */
    PAGLogoView f10618e;

    /* renamed from: f */
    PAGLinearLayout f10619f;

    /* renamed from: g */
    TwoSemicirclesView f10620g;

    /* renamed from: h */
    TwoSemicirclesView f10621h;

    public PAGLoadingBaseLayout(Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        setBackgroundColor(Color.parseColor("#161823"));
    }

    /* renamed from: a */
    public void m15299a(Context context) {
        this.f10618e = new PAGLogoView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, C3165ad.m18372b(context, 14.0f));
        layoutParams.setMarginStart(C3165ad.m18372b(context, 20.0f));
        layoutParams.leftMargin = C3165ad.m18372b(context, 20.0f);
        layoutParams.bottomMargin = C3165ad.m18372b(context, 20.0f);
        layoutParams.addRule(12);
        this.f10618e.setLayoutParams(layoutParams);
    }

    public TTRoundRectImageView getLoadingIcon() {
        return this.f10614a;
    }

    public PAGTextView getLoadingAppName() {
        return this.f10615b;
    }

    public PAGProgressBar getLoadingProgressBar() {
        return this.f10616c;
    }

    public PAGTextView getLoadingProgressNumber() {
        return this.f10617d;
    }

    public PAGLogoView getLoadingLogo() {
        return this.f10618e;
    }

    public PAGLinearLayout getWaveContainer() {
        return this.f10619f;
    }

    public TwoSemicirclesView getInnerCircle() {
        return this.f10620g;
    }

    public TwoSemicirclesView getOuterCircle() {
        return this.f10621h;
    }
}
