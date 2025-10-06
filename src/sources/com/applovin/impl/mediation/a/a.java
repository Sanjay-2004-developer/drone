package com.applovin.impl.mediation.a;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.applovin.impl.adview.s;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.material.badge.BadgeDrawable;

/* loaded from: classes.dex */
public class a extends FrameLayout implements View.OnClickListener {
    private InterfaceC0061a auo;

    /* renamed from: com.applovin.impl.mediation.a.a$a, reason: collision with other inner class name */
    interface InterfaceC0061a {
        void a(a aVar);
    }

    public void setListener(InterfaceC0061a interfaceC0061a) {
        this.auo = interfaceC0061a;
    }

    public a(c cVar, Context context) {
        super(context);
        setOnClickListener(this);
        s sVar = new s(context);
        int dpToPx = AppLovinSdkUtils.dpToPx(context, cVar.xp());
        sVar.setLayoutParams(new FrameLayout.LayoutParams(dpToPx, dpToPx, 17));
        sVar.fZ(dpToPx);
        addView(sVar);
        int dpToPx2 = AppLovinSdkUtils.dpToPx(context, cVar.xp() + (cVar.xq() * 2));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dpToPx2, dpToPx2, BadgeDrawable.TOP_END);
        int dpToPx3 = AppLovinSdkUtils.dpToPx(context, cVar.xn());
        int dpToPx4 = AppLovinSdkUtils.dpToPx(context, cVar.xo());
        layoutParams.setMargins(dpToPx4, dpToPx3, dpToPx4, 0);
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.auo.a(this);
    }
}
