package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.widget.FeedBackButton;

/* loaded from: classes3.dex */
public class MBFeedBack extends MBTextView {
    public static String FEEDBACK_BTN_BACKGROUND_COLOR_STR = "#60000000";

    public MBFeedBack(Context context) {
        super(context);
        m24667a();
    }

    public MBFeedBack(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m24667a();
    }

    public MBFeedBack(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m24667a();
    }

    /* renamed from: a */
    private void m24667a() {
        setText(C7745t.m26412a(getContext(), "mbridge_cm_feedback_btn_text", "string"));
        int m26267b = C7717af.m26267b(getContext(), 13.0f);
        setPadding(m26267b, 0, m26267b, 0);
        setTextIsSelectable(false);
        setGravity(17);
        setBackgroundColor(Color.parseColor(FEEDBACK_BTN_BACKGROUND_COLOR_STR));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C7717af.m26267b(r0, 20.0f));
        gradientDrawable.setColor(Color.parseColor(FeedBackButton.FEEDBACK_BTN_BACKGROUND_COLOR_STR));
        setBackground(gradientDrawable);
        setTextColor(-1);
    }
}
