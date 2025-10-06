package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* loaded from: classes2.dex */
public class TTInteractionStyle002003Layout extends TTInteractionStyleBaseFrameLayout {
    public TTInteractionStyle002003Layout(Context context) {
        this(context, null);
    }

    public TTInteractionStyle002003Layout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTInteractionStyle002003Layout(Context context, AttributeSet attributeSet, int i2) {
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
        layoutParams.weight = 337.0f;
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
        layoutParams3.weight = 263.0f;
        pAGLinearLayout2.setLayoutParams(layoutParams3);
        pAGLinearLayout2.setOrientation(1);
        pAGLinearLayout2.setGravity(81);
        int m18372b2 = C3165ad.m18372b(context, 16.0f);
        pAGLinearLayout2.setPadding(m18372b2, m18372b2, m18372b2, m18372b2);
        pAGLinearLayout.addView(pAGLinearLayout2);
        this.f12899c = m18020g(context);
        this.f12899c.setId(C3174i.f13156as);
        int m18372b3 = C3165ad.m18372b(context, 45.0f);
        this.f12899c.setLayoutParams(new LinearLayout.LayoutParams(m18372b3, m18372b3));
        pAGLinearLayout2.addView(this.f12899c);
        this.f12900d = mo18015b(context);
        this.f12900d.setId(C3174i.f13161ax);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = C3165ad.m18372b(context, 4.0f);
        this.f12900d.setLayoutParams(layoutParams4);
        pAGLinearLayout2.addView(this.f12900d);
        this.f12901e = mo18016c(context);
        this.f12901e.setId(C3174i.f13162ay);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = m18372b;
        layoutParams5.bottomMargin = C3165ad.m18372b(context, 25.0f);
        this.f12901e.setLayoutParams(layoutParams5);
        pAGLinearLayout2.addView(this.f12901e);
        this.f12902f = mo18017d(context);
        this.f12902f.setId(C3174i.f13157at);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, C3165ad.m18372b(context, 32.0f));
        layoutParams6.topMargin = m18372b2;
        this.f12902f.setLayoutParams(layoutParams6);
        pAGLinearLayout2.addView(this.f12902f);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    /* renamed from: b */
    protected PAGTextView mo18015b(Context context) {
        PAGTextView mo18015b = super.mo18015b(context);
        mo18015b.setTextColor(-1);
        return mo18015b;
    }
}
