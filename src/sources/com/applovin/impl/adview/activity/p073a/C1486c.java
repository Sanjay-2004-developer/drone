package com.applovin.impl.adview.activity.p073a;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.applovin.impl.adview.C1508n;
import com.applovin.impl.adview.C1516v;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1794c;

/* renamed from: com.applovin.impl.adview.activity.a.c */
/* loaded from: classes.dex */
public class C1486c extends AbstractC1484a {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ boolean m6783c(View view, MotionEvent motionEvent) {
        return true;
    }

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

    public C1486c(AbstractC1694e abstractC1694e, Activity activity, C1760n c1760n) {
        super(abstractC1694e, activity, c1760n);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x009d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m6784a(android.widget.ImageView r17, com.applovin.impl.adview.C1508n r18, final com.applovin.impl.adview.C1517w r19, com.applovin.impl.adview.C1479a r20, android.widget.ProgressBar r21, com.applovin.impl.adview.C1502h r22, android.view.View r23, com.applovin.adview.AppLovinAdView r24, com.applovin.impl.adview.C1516v r25, android.widget.ImageView r26, android.view.ViewGroup r27) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.adview.activity.p073a.C1486c.m6784a(android.widget.ImageView, com.applovin.impl.adview.n, com.applovin.impl.adview.w, com.applovin.impl.adview.a, android.widget.ProgressBar, com.applovin.impl.adview.h, android.view.View, com.applovin.adview.AppLovinAdView, com.applovin.impl.adview.v, android.widget.ImageView, android.view.ViewGroup):void");
    }

    /* renamed from: a */
    public void m6785a(C1508n c1508n, C1516v c1516v, View view, ProgressBar progressBar) {
        if (view != null) {
            view.setVisibility(0);
        }
        C1794c.m9625a(this.aiM, view);
        if (c1508n != null) {
            m6776a(this.aiL.m8560GN(), (this.aiL.m8564GR() ? 3 : 5) | 48, c1508n);
        }
        if (progressBar != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 20, ((Boolean) this.sdk.m9165a(C1709b.aNw)).booleanValue() ? 80 : 48);
            layoutParams.setMargins(0, 0, 0, ((Integer) this.sdk.m9165a(C1709b.aNx)).intValue());
            this.aiM.addView(progressBar, layoutParams);
        }
        if (c1516v != null) {
            this.aiM.addView(c1516v, this.aiN);
        }
    }
}
