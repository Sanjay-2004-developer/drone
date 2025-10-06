package com.applovin.impl.adview.activity.p073a;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.applovin.impl.adview.C1508n;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;

/* renamed from: com.applovin.impl.adview.activity.a.a */
/* loaded from: classes.dex */
abstract class AbstractC1484a {
    final Activity ahM;
    final AbstractC1694e aiL;
    final ViewGroup aiM;
    final FrameLayout.LayoutParams aiN;
    final C1760n sdk;

    AbstractC1484a(AbstractC1694e abstractC1694e, Activity activity, C1760n c1760n) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        this.aiN = layoutParams;
        this.aiL = abstractC1694e;
        this.sdk = c1760n;
        this.ahM = activity;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.aiM = frameLayout;
        frameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        frameLayout.setLayoutParams(layoutParams);
    }

    /* renamed from: k */
    public void mo6777k(View view) {
        this.aiM.removeView(view);
    }

    /* renamed from: a */
    public void mo6775a(C1508n c1508n) {
        if (c1508n == null || c1508n.getParent() != null) {
            return;
        }
        m6776a(this.aiL.m8560GN(), (this.aiL.m8564GR() ? 3 : 5) | 48, c1508n);
    }

    /* renamed from: a */
    void m6776a(AbstractC1694e.c cVar, int i2, C1508n c1508n) {
        c1508n.m7047d(cVar.aGN, cVar.aGR, cVar.aGQ, i2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(c1508n.getLayoutParams());
        layoutParams.setMargins(cVar.aGP, cVar.aGO, cVar.aGP, 0);
        layoutParams.gravity = i2;
        this.aiM.addView(c1508n, layoutParams);
    }
}
