package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* loaded from: classes2.dex */
public class TTInteractionStyle002003HLayout extends TTInteractionStyleBaseFrameLayout {
    public TTInteractionStyle002003HLayout(Context context) {
        this(context, null);
    }

    public TTInteractionStyle002003HLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTInteractionStyle002003HLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    /* renamed from: a */
    protected void mo18014a(Context context) {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        pAGLinearLayout.setOrientation(1);
        addView(pAGLinearLayout);
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 2.0f;
        pAGFrameLayout.setLayoutParams(layoutParams);
        pAGLinearLayout.addView(pAGFrameLayout);
        this.f12897a = m18018e(context);
        this.f12897a.setId(C3174i.f13112aA);
        this.f12897a.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        pAGFrameLayout.addView(this.f12897a);
        this.f12898b = m18019f(context);
        this.f12898b.setId(C3174i.f13163az);
        this.f12898b.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        pAGFrameLayout.addView(this.f12898b);
        PAGLogoView h2 = m18021h(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 80;
        int m18372b = C3165ad.m18372b(context, 10.0f);
        layoutParams2.leftMargin = m18372b;
        layoutParams2.topMargin = m18372b;
        layoutParams2.bottomMargin = m18372b;
        h2.setLayoutParams(layoutParams2);
        pAGFrameLayout.addView(h2);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 1.0f;
        pAGLinearLayout2.setLayoutParams(layoutParams3);
        pAGLinearLayout2.setOrientation(1);
        pAGLinearLayout2.setGravity(81);
        int m18372b2 = C3165ad.m18372b(context, 16.0f);
        pAGLinearLayout2.setPadding(m18372b2, m18372b2, m18372b2, m18372b2);
        pAGLinearLayout.addView(pAGLinearLayout2);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setId(C3174i.f13159av);
        pAGRelativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, C3165ad.m18372b(context, 40.0f)));
        pAGRelativeLayout.setGravity(17);
        pAGLinearLayout2.addView(pAGRelativeLayout);
        this.f12899c = m18020g(context);
        this.f12899c.setId(C3174i.f13156as);
        int m18372b3 = C3165ad.m18372b(context, 35.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(m18372b3, m18372b3);
        layoutParams4.addRule(20);
        layoutParams4.addRule(9);
        layoutParams4.addRule(15);
        this.f12899c.setLayoutParams(layoutParams4);
        pAGRelativeLayout.addView(this.f12899c);
        this.f12900d = mo18015b(context);
        this.f12900d.setId(C3174i.f13161ax);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, m18372b * 2);
        int m18372b4 = C3165ad.m18372b(context, 6.0f);
        layoutParams5.leftMargin = m18372b4;
        layoutParams5.setMarginStart(m18372b4);
        layoutParams5.addRule(1, this.f12899c.getId());
        layoutParams5.addRule(17, this.f12899c.getId());
        this.f12900d.setLayoutParams(layoutParams5);
        pAGRelativeLayout.addView(this.f12900d);
        this.f12901e = mo18016c(context);
        this.f12901e.setId(C3174i.f13162ay);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, C3165ad.m18372b(context, 20.0f));
        layoutParams6.addRule(3, this.f12900d.getId());
        layoutParams6.addRule(8, this.f12899c.getId());
        layoutParams6.addRule(17, this.f12899c.getId());
        layoutParams6.addRule(1, this.f12899c.getId());
        layoutParams6.leftMargin = m18372b4;
        layoutParams6.setMarginStart(m18372b4);
        this.f12901e.setLayoutParams(layoutParams6);
        pAGRelativeLayout.addView(this.f12901e);
        this.f12902f = mo18017d(context);
        this.f12902f.setId(C3174i.f13157at);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, C3165ad.m18372b(context, 22.0f));
        layoutParams7.topMargin = m18372b2;
        this.f12902f.setLayoutParams(layoutParams7);
        pAGLinearLayout2.addView(this.f12902f);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    /* renamed from: b */
    protected PAGTextView mo18015b(Context context) {
        PAGTextView mo18015b = super.mo18015b(context);
        mo18015b.setTextColor(-1);
        mo18015b.setTextSize(2, 13.0f);
        mo18015b.setText("Pangle");
        return mo18015b;
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    /* renamed from: c */
    protected PAGTextView mo18016c(Context context) {
        PAGTextView mo18016c = super.mo18016c(context);
        mo18016c.setTextColor(-1);
        return mo18016c;
    }
}
