package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class PAGAppOpenThreeLayout extends PAGAppOpenOneLayout {
    public PAGAppOpenThreeLayout(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.component.view.PAGAppOpenOneLayout
    /* renamed from: a */
    public View mo15409a(Context context) {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, C3165ad.m18372b(context, 48.0f));
        layoutParams.addRule(12);
        layoutParams.bottomMargin = C3165ad.m18372b(context, 60.0f);
        pAGLinearLayout.setLayoutParams(layoutParams);
        pAGLinearLayout.setOrientation(0);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        layoutParams2.weight = C3165ad.m18372b(context, 53.0f);
        view.setLayoutParams(layoutParams2);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2);
        layoutParams3.weight = C3165ad.m18372b(context, 47.0f);
        pAGLinearLayout2.setLayoutParams(layoutParams3);
        this.f10715e = new ButtonFlash(context);
        this.f10715e.setId(520093717);
        this.f10715e.setLayoutParams(new RelativeLayout.LayoutParams(C3165ad.m18372b(context, 236.0f), C3165ad.m18372b(context, 48.0f)));
        this.f10715e.setBackground(C2535s.m13528c(context, "tt_button_back"));
        this.f10715e.setEllipsize(TextUtils.TruncateAt.END);
        this.f10715e.setGravity(17);
        this.f10715e.setLines(1);
        this.f10715e.setText(C2535s.m13526b(context, "tt_video_download_apk"));
        this.f10715e.setTextColor(Color.parseColor("#FFFFFF"));
        this.f10715e.setTextSize(1, 16.0f);
        this.f10715e.setTag("open_ad_click_button_tag");
        pAGLinearLayout2.addView(this.f10715e);
        pAGLinearLayout.addView(view);
        pAGLinearLayout.addView(pAGLinearLayout2);
        return pAGLinearLayout;
    }
}
