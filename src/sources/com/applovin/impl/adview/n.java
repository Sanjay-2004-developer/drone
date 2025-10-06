package com.applovin.impl.adview;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.impl.adview.j;

/* loaded from: classes.dex */
public class n extends FrameLayout {
    private j ahQ;
    private int ahS;

    public n(j.a aVar, Activity activity) {
        super(activity);
        setBackgroundColor(0);
        j a2 = j.a(aVar, activity);
        this.ahQ = a2;
        addView(a2);
    }

    public void b(j.a aVar) {
        if (aVar == null || aVar == this.ahQ.getStyle()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.ahQ.getLayoutParams();
        removeView(this.ahQ);
        j a2 = j.a(aVar, getContext());
        this.ahQ = a2;
        addView(a2);
        this.ahQ.setLayoutParams(layoutParams);
        this.ahQ.fZ(this.ahS);
    }

    public void d(int i2, int i3, int i4, int i5) {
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
        this.ahQ.fZ(i2);
    }
}
