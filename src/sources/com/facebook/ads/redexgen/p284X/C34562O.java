package com.facebook.ads.redexgen.p284X;

import android.os.Build;

/* renamed from: com.facebook.ads.redexgen.X.2O */
/* loaded from: assets/audience_network.dex */
public class C34562O extends C4149ED {
    public C34562O(C5371YA c5371ya) {
        super(c5371ya);
        setCarouselLayoutManager(c5371ya);
    }

    public C4992Rz getFullscreenCarouselRecyclerViewAdapter() {
        if (getAdapter() instanceof C4992Rz) {
            return (C4992Rz) getAdapter();
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.p284X.C4149ED
    public C5434ZC getLayoutManager() {
        return (C5434ZC) super.getLayoutManager();
    }

    public AbstractC35964h getOnScrollListener() {
        return new C5100Tk(this);
    }

    private void setCarouselLayoutManager(C5371YA c5371ya) {
        C5434ZC c5434zc = new C5434ZC(c5371ya, 0, false);
        if (Build.VERSION.SDK_INT >= 24) {
            c5434zc.A1V(true);
        }
        super.setLayoutManager(c5434zc);
    }

    @Override // com.facebook.ads.redexgen.p284X.C4149ED
    public void setLayoutManager(AbstractC35914c abstractC35914c) {
    }
}
