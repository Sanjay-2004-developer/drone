package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* loaded from: classes2.dex */
public class LandingPageBrowserTitleBarForDark extends RelativeLayout {
    public LandingPageBrowserTitleBarForDark(Context context) {
        super(context);
        m14460a();
    }

    /* renamed from: a */
    private void m14460a() {
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, C3165ad.m18372b(context, 44.0f)));
        setBackgroundColor(Color.parseColor("#46000000"));
        PAGImageView pAGImageView = new PAGImageView(context);
        pAGImageView.setId(520093720);
        pAGImageView.setClickable(true);
        pAGImageView.setFocusable(true);
        pAGImageView.setImageResource(C2535s.m13529d(context, "tt_leftbackicon_selector_for_dark"));
        pAGImageView.setPadding(C3165ad.m18372b(context, 12.0f), C3165ad.m18372b(context, 5.0f), C3165ad.m18372b(context, 10.0f), C3165ad.m18372b(context, 5.0f));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        addView(pAGImageView, layoutParams);
        PAGImageView pAGImageView2 = new PAGImageView(context);
        pAGImageView2.setId(520093716);
        pAGImageView2.setClickable(true);
        pAGImageView2.setFocusable(true);
        pAGImageView2.setPadding(C3165ad.m18372b(context, 12.0f), C3165ad.m18372b(context, 5.0f), C3165ad.m18372b(context, 10.0f), C3165ad.m18372b(context, 5.0f));
        pAGImageView2.setImageResource(C2535s.m13529d(context, "tt_titlebar_close_seletor_for_dark"));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(1, 520093720);
        addView(pAGImageView2, layoutParams2);
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setId(C3174i.f13151an);
        pAGTextView.setPadding(C3165ad.m18372b(context, 12.0f), C3165ad.m18372b(context, 5.0f), C3165ad.m18372b(context, 10.0f), C3165ad.m18372b(context, 5.0f));
        pAGTextView.setText(C2535s.m13526b(context, "tt_reward_feedback"));
        pAGTextView.setTextColor(Color.parseColor("#222222"));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        addView(pAGTextView, layoutParams3);
        PAGTextView pAGTextView2 = new PAGTextView(context);
        pAGTextView2.setId(C3174i.f13152ao);
        pAGTextView2.setSingleLine(true);
        pAGTextView2.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        pAGTextView2.setGravity(17);
        pAGTextView2.setTextColor(Color.parseColor("#222222"));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(C3165ad.m18372b(context, 240.0f), -2);
        layoutParams4.addRule(15);
        layoutParams4.addRule(1, 520093716);
        layoutParams4.addRule(0, C3174i.f13151an);
        int m18372b = C3165ad.m18372b(context, 25.0f);
        layoutParams4.rightMargin = m18372b;
        layoutParams4.leftMargin = m18372b;
        addView(pAGTextView2, layoutParams4);
    }
}
