package com.applovin.impl.adview;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.impl.adview.AbstractC1504j;

/* renamed from: com.applovin.impl.adview.n */
/* loaded from: classes.dex */
public class C1508n extends FrameLayout {
    private AbstractC1504j ahQ;
    private int ahS;

    public C1508n(AbstractC1504j.a aVar, Activity activity) {
        super(activity);
        setBackgroundColor(0);
        AbstractC1504j m7021a = AbstractC1504j.m7021a(aVar, activity);
        this.ahQ = m7021a;
        addView(m7021a);
    }

    /* renamed from: b */
    public void m7046b(AbstractC1504j.a aVar) {
        if (aVar == null || aVar == this.ahQ.getStyle()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.ahQ.getLayoutParams();
        removeView(this.ahQ);
        AbstractC1504j m7021a = AbstractC1504j.m7021a(aVar, getContext());
        this.ahQ = m7021a;
        addView(m7021a);
        this.ahQ.setLayoutParams(layoutParams);
        this.ahQ.mo7022fZ(this.ahS);
    }

    /* renamed from: d */
    public void m7047d(int i2, int i3, int i4, int i5) {
        this.ahS = i2;
        int i6 = i3 + i2 + i4;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i6;
            layoutParams.width = i6;
        } else {
            setLayoutParams(new FrameLayout.LayoutParams(i6, i6));
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i2, i5);
        layoutParams2.setMargins(i4, i4, i4, 0);
        this.ahQ.setLayoutParams(layoutParams2);
        this.ahQ.mo7022fZ(i2);
    }
}
