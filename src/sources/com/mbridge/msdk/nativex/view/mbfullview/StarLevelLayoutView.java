package com.mbridge.msdk.nativex.view.mbfullview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7745t;

/* loaded from: classes3.dex */
public class StarLevelLayoutView extends LinearLayout {
    public StarLevelLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public StarLevelLayoutView(Context context) {
        super(context);
    }

    public StarLevelLayoutView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public void setRating(int i2) {
        removeAllViews();
        if (i2 == 0) {
            i2 = 5;
        }
        for (int i3 = 0; i3 < 5; i3++) {
            ImageView imageView = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i3 < i2) {
                imageView.setBackgroundResource(C7745t.m26412a(getContext(), "mbridge_demo_star_sel", "drawable"));
            } else {
                imageView.setBackgroundResource(C7745t.m26412a(getContext(), "mbridge_demo_star_nor", "drawable"));
            }
            layoutParams.leftMargin = C7717af.m26267b(getContext(), 7.0f);
            addView(imageView, layoutParams);
        }
    }
}
