package com.applovin.impl.mediation.p076a;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.applovin.impl.adview.C1513s;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.material.badge.BadgeDrawable;

/* renamed from: com.applovin.impl.mediation.a.a */
/* loaded from: classes.dex */
public class ViewOnClickListenerC1543a extends FrameLayout implements View.OnClickListener {
    private a auo;

    /* renamed from: com.applovin.impl.mediation.a.a$a */
    interface a {
        /* renamed from: a */
        void mo7300a(ViewOnClickListenerC1543a viewOnClickListenerC1543a);
    }

    public void setListener(a aVar) {
        this.auo = aVar;
    }

    public ViewOnClickListenerC1543a(C1545c c1545c, Context context) {
        super(context);
        setOnClickListener(this);
        C1513s c1513s = new C1513s(context);
        int dpToPx = AppLovinSdkUtils.dpToPx(context, c1545c.m7307xp());
        c1513s.setLayoutParams(new FrameLayout.LayoutParams(dpToPx, dpToPx, 17));
        c1513s.mo7022fZ(dpToPx);
        addView(c1513s);
        int dpToPx2 = AppLovinSdkUtils.dpToPx(context, c1545c.m7307xp() + (c1545c.m7308xq() * 2));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dpToPx2, dpToPx2, BadgeDrawable.TOP_END);
        int dpToPx3 = AppLovinSdkUtils.dpToPx(context, c1545c.m7305xn());
        int dpToPx4 = AppLovinSdkUtils.dpToPx(context, c1545c.m7306xo());
        layoutParams.setMargins(dpToPx4, dpToPx3, dpToPx4, 0);
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.auo.mo7300a(this);
    }
}
