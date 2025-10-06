package com.facebook.ads.redexgen.X;

import android.os.Build;

/* renamed from: com.facebook.ads.redexgen.X.2O, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public class C2O extends ED {
    public C2O(YA ya) {
        super(ya);
        setCarouselLayoutManager(ya);
    }

    public C1061Rz getFullscreenCarouselRecyclerViewAdapter() {
        if (getAdapter() instanceof C1061Rz) {
            return (C1061Rz) getAdapter();
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.ED
    public ZC getLayoutManager() {
        return (ZC) super.getLayoutManager();
    }

    public AbstractC04854h getOnScrollListener() {
        return new C1097Tk(this);
    }

    private void setCarouselLayoutManager(YA ya) {
        ZC zc = new ZC(ya, 0, false);
        if (Build.VERSION.SDK_INT >= 24) {
            zc.A1V(true);
        }
        super.setLayoutManager(zc);
    }

    @Override // com.facebook.ads.redexgen.X.ED
    public void setLayoutManager(AbstractC04804c abstractC04804c) {
    }
}
