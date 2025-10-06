package com.facebook.ads.redexgen.p284X;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.facebook.ads.redexgen.X.JX */
/* loaded from: assets/audience_network.dex */
public final class C4471JX implements InterfaceC4875Q6 {
    public int A00;
    public ValueAnimator A01;
    public EnumC4874Q5 A02 = EnumC4874Q5.A05;
    public final int A03;
    public final int A04;
    public final View A05;

    public C4471JX(View view, int i2, int i3, int i4) {
        this.A05 = view;
        this.A03 = i2;
        this.A00 = i3;
        this.A04 = i4;
    }

    private ValueAnimator A00(int i2, int i3, View view) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i2, i3);
        ofInt.setDuration(this.A03);
        ofInt.addUpdateListener(new C4878Q9(this, view));
        return ofInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(boolean z) {
        if (z) {
            this.A02 = EnumC4874Q5.A06;
            ValueAnimator A00 = A00(this.A00, this.A04, this.A05);
            this.A01 = A00;
            A00.addListener(new C4877Q8(this));
            this.A01.start();
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.A05.getLayoutParams();
        layoutParams.height = this.A04;
        this.A05.setLayoutParams(layoutParams);
        C4590LV.A0H(this.A05);
        this.A02 = EnumC4874Q5.A05;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A08(boolean z) {
        C4590LV.A0L(this.A05);
        if (z) {
            this.A02 = EnumC4874Q5.A04;
            ValueAnimator A00 = A00(this.A04, this.A00, this.A05);
            this.A01 = A00;
            A00.addListener(new C4876Q7(this));
            this.A01.start();
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.A05.getLayoutParams();
        layoutParams.height = this.A00;
        this.A05.setLayoutParams(layoutParams);
        this.A02 = EnumC4874Q5.A03;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4875Q6
    public final void A3U(boolean z, boolean z2) {
        if (z2) {
            A07(z);
        } else {
            A08(z);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4875Q6
    public final EnumC4874Q5 A7u() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4875Q6
    public final void cancel() {
        ValueAnimator valueAnimator = this.A01;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }
}
