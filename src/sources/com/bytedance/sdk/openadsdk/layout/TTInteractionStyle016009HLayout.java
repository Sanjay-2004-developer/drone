package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* loaded from: classes2.dex */
public class TTInteractionStyle016009HLayout extends TTInteractionStyleBaseFrameLayout {
    public TTInteractionStyle016009HLayout(Context context) {
        this(context, null);
    }

    public TTInteractionStyle016009HLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTInteractionStyle016009HLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    /* renamed from: a */
    protected void mo18014a(Context context) {
        int m18372b = C3165ad.m18372b(context, 10.0f);
        int m18372b2 = C3165ad.m18372b(context, 16.0f);
        int m18372b3 = C3165ad.m18372b(context, 15.0f);
        int m18372b4 = C3165ad.m18372b(context, 20.0f);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        pAGRelativeLayout.setLayoutParams(layoutParams);
        addView(pAGRelativeLayout);
        this.f12897a = m18018e(context);
        this.f12897a.setId(C3174i.f13112aA);
        this.f12897a.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        pAGRelativeLayout.addView(this.f12897a);
        this.f12898b = m18019f(context);
        this.f12898b.setId(C3174i.f13163az);
        this.f12898b.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        pAGRelativeLayout.addView(this.f12898b);
        PAGRelativeLayout pAGRelativeLayout2 = new PAGRelativeLayout(context);
        pAGRelativeLayout2.setId(C3174i.f13155ar);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, C3165ad.m18372b(context, 60.0f));
        layoutParams2.addRule(12);
        layoutParams2.rightMargin = m18372b3;
        layoutParams2.leftMargin = m18372b3;
        layoutParams2.bottomMargin = m18372b3;
        layoutParams2.setMarginEnd(m18372b3);
        layoutParams2.setMarginStart(m18372b3);
        pAGRelativeLayout2.setBackgroundColor(Color.parseColor("#26000000"));
        pAGRelativeLayout2.setLayoutParams(layoutParams2);
        pAGRelativeLayout.addView(pAGRelativeLayout2);
        this.f12899c = m18020g(context);
        this.f12899c.setId(C3174i.f13156as);
        int m18372b5 = C3165ad.m18372b(context, 50.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(m18372b5, m18372b5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.f12899c.setLayoutParams(layoutParams3);
        pAGRelativeLayout2.addView(this.f12899c);
        this.f12900d = mo18015b(context);
        this.f12900d.setId(C3174i.f13161ax);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15);
        layoutParams4.leftMargin = m18372b4;
        layoutParams4.setMarginStart(m18372b4);
        layoutParams4.addRule(1, C3174i.f13156as);
        layoutParams4.addRule(17, C3174i.f13156as);
        this.f12900d.setLayoutParams(layoutParams4);
        pAGRelativeLayout2.addView(this.f12900d);
        this.f12902f = mo18017d(context);
        this.f12902f.setId(C3174i.f13157at);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(C3165ad.m18372b(context, 100.0f), C3165ad.m18372b(context, 30.0f));
        layoutParams5.addRule(21);
        layoutParams5.addRule(11);
        layoutParams5.addRule(15);
        layoutParams5.rightMargin = m18372b;
        layoutParams5.setMarginEnd(m18372b);
        this.f12902f.setLayoutParams(layoutParams5);
        pAGRelativeLayout2.addView(this.f12902f);
        View h2 = m18021h(context);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(2, C3174i.f13155ar);
        layoutParams6.leftMargin = m18372b2;
        layoutParams6.bottomMargin = m18372b;
        h2.setLayoutParams(layoutParams6);
        pAGRelativeLayout.addView(h2);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    /* renamed from: d */
    protected PAGTextView mo18017d(Context context) {
        PAGTextView mo18017d = super.mo18017d(context);
        mo18017d.setBackgroundResource(C2535s.m13529d(context, "tt_download_corner_bg"));
        mo18017d.setTextSize(2, 15.0f);
        return mo18017d;
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    /* renamed from: b */
    protected PAGTextView mo18015b(Context context) {
        PAGTextView mo18015b = super.mo18015b(context);
        mo18015b.setGravity(16);
        mo18015b.setMaxWidth(C3165ad.m18372b(context, 250.0f));
        mo18015b.setTextColor(-1);
        mo18015b.setTextSize(2, 17.0f);
        mo18015b.setText("APP NAME");
        return mo18015b;
    }
}
