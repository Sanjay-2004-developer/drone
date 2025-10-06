package com.facebook.ads.redexgen.p284X;

import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* renamed from: com.facebook.ads.redexgen.X.Sa */
/* loaded from: assets/audience_network.dex */
public final class C5029Sa extends FrameLayout implements InterfaceC4615Lu {
    public String A00;
    public final InterfaceC4614Lt A01;
    public final C4788Oh A02;

    public C5029Sa(C5371YA c5371ya, InterfaceC4614Lt interfaceC4614Lt, C4788Oh c4788Oh, String str) {
        super(c5371ya);
        this.A02 = c4788Oh;
        this.A01 = interfaceC4614Lt;
        this.A00 = str;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void A9C(Intent intent, Bundle bundle, C36345J c36345j) {
        C4788Oh.A0B().incrementAndGet();
        this.A02.A0V();
        C4590LV.A0J(this.A02.A0O());
        addView(this.A02.A0O(), new FrameLayout.LayoutParams(-1, -1));
        this.A01.A3Q(this, new RelativeLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACJ(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACj(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void AEt(Bundle bundle) {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public String getCurrentClientToken() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final boolean onActivityResult(int i2, int i3, Intent intent) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void onDestroy() {
        this.A02.A0U();
        if (this.A02.A0N() != null) {
            this.A02.A0N().ABT();
        }
        C4788Oh.A0B().decrementAndGet();
    }

    public void setListener(InterfaceC4614Lt interfaceC4614Lt) {
    }
}
