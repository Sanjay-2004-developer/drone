package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* loaded from: classes2.dex */
public class LandingPageBrowserNewBottomBar extends LinearLayout {
    public LandingPageBrowserNewBottomBar(Context context) {
        super(context);
        m14457a();
    }

    /* renamed from: a */
    private static ImageView m14456a(Context context, float f2, float f3, float f4, float f5) {
        PAGImageView pAGImageView = new PAGImageView(context);
        pAGImageView.setClickable(true);
        pAGImageView.setFocusable(true);
        pAGImageView.setPadding(C3165ad.m18372b(context, f4), C3165ad.m18372b(context, f5), C3165ad.m18372b(context, f4), C3165ad.m18372b(context, f5));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C3165ad.m18372b(context, 40.0f), C3165ad.m18372b(context, 44.0f));
        if (f2 > 0.0f) {
            layoutParams.leftMargin = C3165ad.m18372b(context, f2);
        }
        if (f3 > 0.0f) {
            layoutParams.rightMargin = C3165ad.m18372b(context, f3);
        }
        pAGImageView.setLayoutParams(layoutParams);
        return pAGImageView;
    }

    /* renamed from: a */
    private void m14457a() {
        Context context = getContext();
        setId(C3174i.f13145ah);
        setLayoutParams(new ViewGroup.LayoutParams(-1, C3165ad.m18372b(context, 44.5f)));
        setBackgroundColor(-1);
        setClickable(true);
        setFocusable(true);
        setOrientation(1);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        addView(view, new LinearLayout.LayoutParams(-1, C3165ad.m18372b(context, 0.5f)));
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setOrientation(0);
        addView(pAGLinearLayout, new LinearLayout.LayoutParams(-1, C3165ad.m18372b(context, 44.0f)));
        ImageView m14456a = m14456a(context, 16.0f, 0.0f, 14.75f, 12.5f);
        m14456a.setId(C3174i.f13146ai);
        m14456a.setImageResource(C2535s.m13529d(context, "tt_ad_arrow_backward_wrapper"));
        pAGLinearLayout.addView(m14456a);
        View view2 = new View(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        pAGLinearLayout.addView(view2, layoutParams);
        ImageView m14456a2 = m14456a(context, 8.0f, 0.0f, 14.75f, 12.5f);
        m14456a2.setId(C3174i.f13147aj);
        m14456a2.setImageResource(C2535s.m13529d(context, "tt_ad_arrow_forward_wrapper"));
        pAGLinearLayout.addView(m14456a2);
        View view3 = new View(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, 0);
        layoutParams2.weight = 1.0f;
        pAGLinearLayout.addView(view3, layoutParams2);
        ImageView m14456a3 = m14456a(context, 8.0f, 0.0f, 10.0f, 12.0f);
        m14456a3.setId(C3174i.f13148ak);
        m14456a3.setImageResource(C2535s.m13529d(context, "tt_ad_refresh"));
        pAGLinearLayout.addView(m14456a3);
        View view4 = new View(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        pAGLinearLayout.addView(view4, layoutParams3);
        ImageView m14456a4 = m14456a(context, 0.0f, 16.0f, 9.0f, 11.0f);
        m14456a4.setId(C3174i.f13149al);
        m14456a4.setImageResource(C2535s.m13529d(context, "tt_ad_link"));
        pAGLinearLayout.addView(m14456a4);
    }
}
