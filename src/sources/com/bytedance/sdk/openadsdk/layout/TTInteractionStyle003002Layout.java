package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* loaded from: classes2.dex */
public class TTInteractionStyle003002Layout extends TTInteractionStyleBaseFrameLayout {

    /* renamed from: g */
    private PAGImageView f12895g;

    /* renamed from: h */
    private PAGTextView f12896h;

    public TTInteractionStyle003002Layout(Context context) {
        this(context, null);
    }

    public TTInteractionStyle003002Layout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTInteractionStyle003002Layout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    /* renamed from: a */
    protected void mo18014a(Context context) {
        int m18372b = C3165ad.m18372b(context, 6.0f);
        setPadding(m18372b, m18372b, m18372b, m18372b);
        this.f12897a = m18018e(context);
        this.f12897a.setId(C3174i.f13112aA);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        int m18372b2 = C3165ad.m18372b(context, 26.0f);
        layoutParams.topMargin = m18372b2;
        this.f12897a.setLayoutParams(layoutParams);
        addView(this.f12897a);
        PAGImageView pAGImageView = new PAGImageView(context);
        this.f12895g = pAGImageView;
        pAGImageView.setId(C3174i.f13113aB);
        this.f12895g.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.topMargin = m18372b2;
        this.f12895g.setLayoutParams(layoutParams2);
        addView(this.f12895g);
        PAGLogoView h2 = m18021h(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        int m18372b3 = C3165ad.m18372b(context, 10.0f);
        layoutParams3.leftMargin = m18372b3;
        layoutParams3.topMargin = m18372b3;
        layoutParams3.bottomMargin = m18372b3;
        h2.setLayoutParams(layoutParams3);
        addView(h2);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        pAGLinearLayout.setOrientation(0);
        pAGLinearLayout.setGravity(17);
        addView(pAGLinearLayout);
        PAGTextView pAGTextView = new PAGTextView(context);
        this.f12896h = pAGTextView;
        pAGTextView.setId(C3174i.f13114aC);
        this.f12896h.setEllipsize(TextUtils.TruncateAt.END);
        this.f12896h.setMaxLines(1);
        this.f12896h.setTextColor(-1);
        this.f12896h.setTextSize(2, 12.0f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        this.f12896h.setLayoutParams(layoutParams4);
        pAGLinearLayout.addView(this.f12896h);
    }

    public PAGImageView getTtBuImg() {
        return this.f12895g;
    }

    public PAGTextView getTtBuDescTV() {
        return this.f12896h;
    }
}
