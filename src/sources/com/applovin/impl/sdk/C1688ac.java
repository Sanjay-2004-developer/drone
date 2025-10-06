package com.applovin.impl.sdk;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Animation;
import com.applovin.impl.mediation.p077b.AbstractC1565e;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.sdk.AppLovinSdkUtils;

/* renamed from: com.applovin.impl.sdk.ac */
/* loaded from: classes.dex */
public class C1688ac {
    private final View aFL;
    private final C1820x logger;
    private final C1760n sdk;

    public C1688ac(View view, C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        this.aFL = view;
    }

    /* renamed from: a */
    public long m8495a(AbstractC1565e abstractC1565e) {
        long j2;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("ViewabilityTracker", "Checking visibility...");
        }
        Point m9661Y = C1799h.m9661Y(this.aFL.getContext());
        if (this.aFL.isShown()) {
            j2 = 0;
        } else {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("ViewabilityTracker", "View is hidden");
            }
            j2 = 2;
        }
        if (this.aFL.getAlpha() < abstractC1565e.m7462ys()) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("ViewabilityTracker", "View is transparent");
            }
            j2 |= 4;
        }
        Animation animation = this.aFL.getAnimation();
        if (animation != null && animation.hasStarted() && !animation.hasEnded()) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("ViewabilityTracker", "View is animating");
            }
            j2 |= 8;
        }
        if (this.aFL.getParent() == null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("ViewabilityTracker", "No parent view found");
            }
            j2 |= 16;
        }
        int pxToDp = AppLovinSdkUtils.pxToDp(this.aFL.getContext(), this.aFL.getWidth());
        if (pxToDp < Math.min(abstractC1565e.m7460yq(), m9661Y.x)) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("ViewabilityTracker", "View has width (" + pxToDp + ") below threshold");
            }
            j2 |= 32;
        }
        int pxToDp2 = AppLovinSdkUtils.pxToDp(this.aFL.getContext(), this.aFL.getHeight());
        if (pxToDp2 < abstractC1565e.m7461yr()) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("ViewabilityTracker", "View has height (" + pxToDp2 + ") below threshold");
            }
            j2 |= 64;
        }
        Rect rect = new Rect(0, 0, m9661Y.x, m9661Y.y);
        int[] iArr = {-1, -1};
        this.aFL.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        Rect rect2 = new Rect(i2, iArr[1], this.aFL.getWidth() + i2, iArr[1] + this.aFL.getHeight());
        if (!Rect.intersects(rect, rect2)) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("ViewabilityTracker", "Rect (" + rect2 + ") outside of screen's bounds (" + rect + ")");
            }
            j2 |= 128;
        }
        Activity m8419Az = this.sdk.m9104BM().m8419Az();
        if (m8419Az != null && !AbstractC1812u.m9925a(this.aFL, m8419Az)) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("ViewabilityTracker", "View is not in top activity's view hierarchy");
            }
            j2 |= 256;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("ViewabilityTracker", "Returning flags: " + Long.toBinaryString(j2));
        }
        return j2;
    }
}
