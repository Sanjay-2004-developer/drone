package com.applovin.impl.adview.activity.p073a;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.C1479a;
import com.applovin.impl.adview.C1508n;
import com.applovin.impl.adview.C1516v;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.sdk.AppLovinSdkUtils;

/* renamed from: com.applovin.impl.adview.activity.a.d */
/* loaded from: classes.dex */
public class C1487d extends AbstractC1484a {
    @Override // com.applovin.impl.adview.activity.p073a.AbstractC1484a
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo6775a(C1508n c1508n) {
        super.mo6775a(c1508n);
    }

    @Override // com.applovin.impl.adview.activity.p073a.AbstractC1484a
    /* renamed from: k */
    public /* bridge */ /* synthetic */ void mo6777k(View view) {
        super.mo6777k(view);
    }

    public C1487d(AbstractC1694e abstractC1694e, Activity activity, C1760n c1760n) {
        super(abstractC1694e, activity, c1760n);
    }

    /* renamed from: a */
    public void m6786a(ImageView imageView, C1508n c1508n, C1508n c1508n2, C1479a c1479a, C1516v c1516v, AppLovinAdView appLovinAdView, ViewGroup viewGroup) {
        this.aiM.addView(appLovinAdView);
        if (c1508n != null) {
            m6776a(this.aiL.m8560GN(), (this.aiL.m8565GS() ? 3 : 5) | 48, c1508n);
        }
        if (c1508n2 != null) {
            m6776a(this.aiL.m8560GN(), (this.aiL.m8564GR() ? 3 : 5) | 48, c1508n2);
        }
        if (imageView != null) {
            int dpToPx = AppLovinSdkUtils.dpToPx(this.ahM, ((Integer) this.sdk.m9165a(C1709b.aNj)).intValue());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dpToPx, dpToPx, ((Integer) this.sdk.m9165a(C1709b.aNl)).intValue());
            int dpToPx2 = AppLovinSdkUtils.dpToPx(this.ahM, ((Integer) this.sdk.m9165a(C1709b.aNk)).intValue());
            layoutParams.setMargins(dpToPx2, dpToPx2, dpToPx2, dpToPx2);
            this.aiM.addView(imageView, layoutParams);
        }
        if (c1479a != null) {
            this.aiM.addView(c1479a, this.aiN);
        }
        if (c1516v != null) {
            this.aiM.addView(c1516v, new ViewGroup.LayoutParams(-1, -1));
        }
        if (viewGroup != null) {
            viewGroup.addView(this.aiM);
        } else {
            this.ahM.setContentView(this.aiM);
        }
    }
}
