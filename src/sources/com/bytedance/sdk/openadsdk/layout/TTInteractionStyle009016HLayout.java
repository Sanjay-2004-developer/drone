package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* loaded from: classes2.dex */
public class TTInteractionStyle009016HLayout extends TTInteractionStyleBaseFrameLayout {
    public TTInteractionStyle009016HLayout(Context context) {
        this(context, null);
    }

    public TTInteractionStyle009016HLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTInteractionStyle009016HLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    /* renamed from: a */
    protected void mo18014a(Context context) {
        int m18372b = C3165ad.m18372b(context, 10.0f);
        int m18372b2 = C3165ad.m18372b(context, 5.0f);
        int m18372b3 = C3165ad.m18372b(context, 6.0f);
        int m18372b4 = C3165ad.m18372b(context, 16.0f);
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
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, C3165ad.m18372b(context, 48.0f));
        layoutParams2.setMargins(m18372b2, m18372b2, m18372b2, m18372b2);
        layoutParams2.addRule(12);
        pAGRelativeLayout2.setBackgroundResource(C2535s.m13529d(context, "center_vertical"));
        pAGRelativeLayout2.setGravity(16);
        pAGRelativeLayout2.setLayoutParams(layoutParams2);
        pAGRelativeLayout.addView(pAGRelativeLayout2);
        this.f12899c = m18020g(context);
        this.f12899c.setId(C3174i.f13156as);
        int m18372b5 = C3165ad.m18372b(context, 25.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(m18372b5, m18372b5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.f12899c.setLayoutParams(layoutParams3);
        pAGRelativeLayout2.addView(this.f12899c);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(17, C3174i.f13156as);
        layoutParams4.addRule(1, C3174i.f13156as);
        pAGLinearLayout.setLayoutParams(layoutParams4);
        pAGLinearLayout.setGravity(16);
        pAGLinearLayout.setOrientation(1);
        pAGRelativeLayout2.addView(pAGLinearLayout);
        this.f12900d = mo18015b(context);
        this.f12900d.setId(C3174i.f13161ax);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = m18372b3;
        layoutParams5.setMarginStart(m18372b3);
        this.f12900d.setLayoutParams(layoutParams5);
        pAGLinearLayout.addView(this.f12900d);
        this.f12901e = mo18016c(context);
        this.f12901e.setId(C3174i.f13162ay);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = m18372b3;
        layoutParams6.setMarginStart(m18372b3);
        this.f12901e.setLayoutParams(layoutParams6);
        pAGLinearLayout.addView(this.f12901e);
        this.f12902f = mo18017d(context);
        this.f12902f.setId(C3174i.f13157at);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(21);
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        this.f12902f.setLayoutParams(layoutParams7);
        int m18372b6 = C3165ad.m18372b(context, 4.0f);
        this.f12902f.setPadding(m18372b6, m18372b6, m18372b6, m18372b6);
        pAGRelativeLayout2.addView(this.f12902f);
        View h2 = m18021h(context);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(2, C3174i.f13155ar);
        layoutParams8.leftMargin = m18372b4;
        layoutParams8.bottomMargin = m18372b;
        h2.setLayoutParams(layoutParams8);
        pAGRelativeLayout.addView(h2);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    /* renamed from: d */
    protected PAGTextView mo18017d(Context context) {
        PAGTextView mo18017d = super.mo18017d(context);
        mo18017d.setBackgroundResource(C2535s.m13529d(context, "tt_download_corner_bg"));
        mo18017d.setTextSize(2, 8.0f);
        return mo18017d;
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    /* renamed from: b */
    protected PAGTextView mo18015b(Context context) {
        PAGTextView mo18015b = super.mo18015b(context);
        mo18015b.setGravity(16);
        mo18015b.setMaxWidth(C3165ad.m18372b(context, 53.0f));
        mo18015b.setTextColor(-1);
        mo18015b.setTextSize(2, 10.0f);
        return mo18015b;
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    /* renamed from: c */
    protected PAGTextView mo18016c(Context context) {
        PAGTextView mo18016c = super.mo18016c(context);
        mo18016c.setGravity(16);
        mo18016c.setMaxWidth(C3165ad.m18372b(context, 53.0f));
        mo18016c.setTextColor(-1);
        mo18016c.setTextSize(2, 8.0f);
        return mo18016c;
    }
}
