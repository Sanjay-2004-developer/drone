package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7745t;

/* loaded from: classes3.dex */
public class MBStarLevelLayoutView extends MBLinearLayout {
    public MBStarLevelLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setRating(int i2) {
        try {
            removeAllViews();
            if (i2 == 0) {
                i2 = 5;
            }
            for (int i3 = 0; i3 < 5; i3++) {
                ImageView imageView = new ImageView(getContext());
                ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                if (i3 < i2) {
                    imageView.setImageResource(C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_download_message_dialog_star_sel", "drawable"));
                } else {
                    imageView.setImageResource(C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_download_message_dilaog_star_nor", "drawable"));
                }
                addView(imageView, layoutParams);
            }
        } catch (Exception e2) {
            C7712aa.m26198d("MBStarLevelLayoutView", e2.getMessage());
        }
    }
}
