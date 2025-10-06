package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.customview.C2886a;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class PAGLogoView extends LinearLayout {
    public PAGLogoView(Context context) {
        this(context, null);
    }

    public PAGLogoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PAGLogoView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m17418a(context);
    }

    /* renamed from: a */
    private void m17418a(Context context) {
        PAGImageView pAGImageView = new PAGImageView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C3165ad.m18372b(context, 14.0f), C3165ad.m18372b(context, 5.0f));
        int m18372b = C3165ad.m18372b(context, 4.0f);
        int m18372b2 = C3165ad.m18372b(context, 2.0f);
        layoutParams.topMargin = m18372b;
        layoutParams.bottomMargin = m18372b;
        layoutParams.leftMargin = m18372b2;
        pAGImageView.setLayoutParams(layoutParams);
        pAGImageView.setImageDrawable(C2535s.m13528c(context, "tt_ad_logo"));
        PAGTextView pAGTextView = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams2.leftMargin = m18372b2;
        layoutParams2.rightMargin = m18372b2;
        pAGTextView.setLayoutParams(layoutParams2);
        pAGTextView.setText(C2535s.m13523a(context, "tt_logo_en"));
        pAGTextView.setTextSize(1, 8.0f);
        pAGTextView.setGravity(17);
        pAGTextView.setTextColor(Color.parseColor("#BFFFFFFF"));
        addView(pAGImageView);
        addView(pAGTextView);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#1F161823"));
        gradientDrawable.setCornerRadius(C3165ad.m18372b(context, 2.0f));
        setBackground(gradientDrawable);
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = -2;
        layoutParams.height = C3165ad.m18372b(getContext(), 13.0f);
        C2886a.m15610a(layoutParams);
        super.setLayoutParams(layoutParams);
    }
}
