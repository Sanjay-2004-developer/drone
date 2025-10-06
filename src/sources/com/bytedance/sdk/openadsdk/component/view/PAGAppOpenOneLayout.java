package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class PAGAppOpenOneLayout extends PAGAppOpenBaseLayout {
    public PAGAppOpenOneLayout(Context context) {
        super(context);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(Color.parseColor("#000000"));
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        pAGLinearLayout.setOrientation(1);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setId(520093753);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 84.0f;
        pAGRelativeLayout.setLayoutParams(layoutParams);
        this.f10711a = new PAGImageView(context);
        this.f10711a.setId(520093754);
        this.f10711a.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.f10711a.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f10712b = new PAGFrameLayout(context);
        this.f10712b.setId(520093755);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(13);
        this.f10712b.setLayoutParams(layoutParams2);
        this.f10713c = new PAGImageView(context);
        this.f10713c.setId(520093756);
        this.f10713c.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f10714d = new PAGLogoView(context);
        this.f10714d.setId(520093757);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, C3165ad.m18372b(context, 14.0f));
        layoutParams3.addRule(12);
        this.f10714d.setLayoutParams(layoutParams3);
        View mo15409a = mo15409a(context);
        pAGRelativeLayout.addView(this.f10711a);
        pAGRelativeLayout.addView(this.f10712b);
        pAGRelativeLayout.addView(this.f10713c);
        pAGRelativeLayout.addView(this.f10714d);
        pAGRelativeLayout.addView(mo15409a);
        pAGRelativeLayout.addView(this.f10719i);
        int m18372b = C3165ad.m18372b(context, 2.0f);
        int m18372b2 = C3165ad.m18372b(context, 20.0f);
        int m18372b3 = C3165ad.m18372b(context, 22.0f);
        int m18372b4 = C3165ad.m18372b(context, 40.0f);
        this.f10716f = new PAGLinearLayout(context);
        this.f10716f.setId(520093758);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 16.0f;
        this.f10716f.setLayoutParams(layoutParams4);
        this.f10716f.setBackgroundColor(Color.parseColor("#FFFFFF"));
        this.f10716f.setClickable(false);
        this.f10716f.setGravity(17);
        this.f10716f.setOrientation(0);
        this.f10716f.setPadding(m18372b2, 0, m18372b2, 0);
        this.f10717g = new TTRoundRectImageView(context);
        this.f10717g.setId(520093759);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(m18372b4, m18372b4);
        layoutParams5.leftMargin = m18372b;
        layoutParams5.rightMargin = m18372b3;
        layoutParams5.setMarginStart(m18372b);
        layoutParams5.setMarginEnd(m18372b3);
        this.f10717g.setLayoutParams(layoutParams5);
        this.f10718h = new PAGTextView(context);
        this.f10718h.setId(520093761);
        this.f10718h.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f10718h.setEllipsize(TextUtils.TruncateAt.END);
        this.f10718h.setMaxLines(2);
        this.f10718h.setTextColor(Color.parseColor("#161823"));
        this.f10718h.setTextSize(1, 22.0f);
        this.f10716f.addView(this.f10717g);
        this.f10716f.addView(this.f10718h);
        pAGLinearLayout.addView(pAGRelativeLayout);
        pAGLinearLayout.addView(this.f10716f);
        addView(pAGLinearLayout);
    }

    /* renamed from: a */
    public View mo15409a(Context context) {
        this.f10715e = new ButtonFlash(context);
        this.f10715e.setId(520093717);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C3165ad.m18372b(context, 180.0f), C3165ad.m18372b(context, 43.0f));
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        layoutParams.bottomMargin = C3165ad.m18372b(context, 24.0f);
        this.f10715e.setLayoutParams(layoutParams);
        this.f10715e.setBackground(C2535s.m13528c(context, "tt_button_back"));
        this.f10715e.setEllipsize(TextUtils.TruncateAt.END);
        this.f10715e.setGravity(17);
        this.f10715e.setLines(1);
        this.f10715e.setText(C2535s.m13526b(context, "tt_video_download_apk"));
        this.f10715e.setTextColor(Color.parseColor("#FFFFFF"));
        this.f10715e.setTextSize(1, 16.0f);
        this.f10715e.setTag("open_ad_click_button_tag");
        return this.f10715e;
    }
}
