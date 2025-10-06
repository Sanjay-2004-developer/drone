package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.graphics.Color;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class PAGAppOpenTopBarView extends PAGRelativeLayout {

    /* renamed from: a */
    private final PAGTextView f10726a;

    /* renamed from: b */
    private final PAGTextView f10727b;

    public PAGAppOpenTopBarView(Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        int m18372b = C3165ad.m18372b(context, 12.0f);
        int m18372b2 = C3165ad.m18372b(context, 16.0f);
        int m18372b3 = C3165ad.m18372b(context, 20.0f);
        int m18372b4 = C3165ad.m18372b(context, 24.0f);
        PAGTextView pAGTextView = new PAGTextView(context);
        this.f10726a = pAGTextView;
        pAGTextView.setId(520093713);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, m18372b4);
        layoutParams.topMargin = m18372b3;
        layoutParams.leftMargin = m18372b2;
        layoutParams.setMarginStart(m18372b2);
        pAGTextView.setLayoutParams(layoutParams);
        pAGTextView.setBackground(C2535s.m13528c(context, "tt_app_open_top_bg"));
        pAGTextView.setGravity(17);
        pAGTextView.setPadding(m18372b, 0, m18372b, 0);
        pAGTextView.setText(C2535s.m13523a(context, "tt_reward_feedback"));
        pAGTextView.setTextColor(Color.parseColor("#ffffff"));
        pAGTextView.setTextSize(1, 14.0f);
        PAGTextView pAGTextView2 = new PAGTextView(context);
        this.f10727b = pAGTextView2;
        pAGTextView2.setId(520093714);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, m18372b4);
        layoutParams2.topMargin = m18372b3;
        layoutParams2.rightMargin = m18372b2;
        layoutParams2.setMarginEnd(m18372b2);
        layoutParams2.addRule(11);
        layoutParams2.addRule(21);
        pAGTextView2.setLayoutParams(layoutParams2);
        pAGTextView2.setBackground(C2535s.m13528c(context, "tt_app_open_top_bg"));
        pAGTextView2.setGravity(17);
        pAGTextView2.setPadding(m18372b, 0, m18372b, 0);
        pAGTextView2.setText(C2535s.m13526b(context, "tt_txt_skip"));
        pAGTextView2.setTextColor(Color.parseColor("#ffffff"));
        pAGTextView2.setTextSize(1, 14.0f);
        addView(pAGTextView);
        addView(pAGTextView2);
    }

    public PAGTextView getTopDislike() {
        return this.f10726a;
    }

    public PAGTextView getTopSkip() {
        return this.f10727b;
    }
}
