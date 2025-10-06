package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* loaded from: classes2.dex */
public class LandingPageBrowserNewTitleBar extends RelativeLayout {
    public LandingPageBrowserNewTitleBar(Context context) {
        super(context);
        m14458a();
    }

    /* renamed from: a */
    private void m14458a() {
        setId(C3174i.f13140ac);
        setBackgroundColor(-1);
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, C3165ad.m18372b(context, 44.0f)));
        PAGImageView pAGImageView = new PAGImageView(context);
        pAGImageView.setId(C3174i.f13141ad);
        pAGImageView.setClickable(true);
        pAGImageView.setFocusable(true);
        pAGImageView.setPadding(C3165ad.m18372b(context, 12.0f), C3165ad.m18372b(context, 14.0f), C3165ad.m18372b(context, 12.0f), C3165ad.m18372b(context, 14.0f));
        pAGImageView.setImageResource(C2535s.m13529d(context, "tt_ad_xmark"));
        addView(pAGImageView, new RelativeLayout.LayoutParams(C3165ad.m18372b(context, 40.0f), C3165ad.m18372b(context, 44.0f)));
        PAGImageView pAGImageView2 = new PAGImageView(context);
        pAGImageView2.setId(C3174i.f13143af);
        pAGImageView2.setPadding(C3165ad.m18372b(context, 8.0f), C3165ad.m18372b(context, 10.0f), C3165ad.m18372b(context, 8.0f), C3165ad.m18372b(context, 10.0f));
        pAGImageView2.setImageResource(C2535s.m13529d(context, "tt_ad_feedback"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C3165ad.m18372b(context, 40.0f), C3165ad.m18372b(context, 44.0f));
        layoutParams.addRule(11);
        addView(pAGImageView2, layoutParams);
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setId(C3174i.f13142ae);
        pAGTextView.setSingleLine(true);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setGravity(17);
        pAGTextView.setTextColor(Color.parseColor("#222222"));
        pAGTextView.setTextSize(2, 17.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C3165ad.m18372b(context, 191.0f), C3165ad.m18372b(context, 24.0f));
        layoutParams2.addRule(15);
        layoutParams2.addRule(0, C3174i.f13143af);
        layoutParams2.addRule(1, C3174i.f13141ad);
        int m18372b = C3165ad.m18372b(context, 10.0f);
        layoutParams2.leftMargin = m18372b;
        layoutParams2.rightMargin = m18372b;
        addView(pAGTextView, layoutParams2);
        PAGProgressBar pAGProgressBar = new PAGProgressBar(context, null, R.style.Widget.ProgressBar.Horizontal);
        pAGProgressBar.setId(C3174i.f13144ag);
        pAGProgressBar.setProgress(1);
        pAGProgressBar.setProgressDrawable(C2535s.m13528c(context, "tt_privacy_progress_style"));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, C3165ad.m18372b(context, 2.0f));
        layoutParams3.addRule(12);
        addView(pAGProgressBar, layoutParams3);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, C3165ad.m18372b(context, 0.5f));
        layoutParams4.addRule(12);
        addView(view, layoutParams4);
    }
}
