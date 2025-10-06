package com.facebook.ads.redexgen.p284X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Handler;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.JY */
/* loaded from: assets/audience_network.dex */
public final class C4472JY implements InterfaceC4875Q6 {
    public TransitionDrawable A00;
    public TransitionDrawable A01;
    public final int A03;
    public final Drawable A04;
    public final Drawable A05;
    public final View A07;
    public final Handler A06 = new Handler();
    public EnumC4874Q5 A02 = EnumC4874Q5.A05;

    public C4472JY(View view, int i2, Drawable drawable, Drawable drawable2) {
        this.A03 = i2;
        this.A07 = view;
        this.A05 = drawable;
        this.A04 = drawable2;
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawable, drawable2});
        this.A01 = transitionDrawable;
        transitionDrawable.setCrossFadeEnabled(true);
        TransitionDrawable transitionDrawable2 = new TransitionDrawable(new Drawable[]{drawable2, drawable});
        this.A00 = transitionDrawable2;
        transitionDrawable2.setCrossFadeEnabled(true);
        C4590LV.A0S(view, this.A01);
    }

    private void A04(boolean z) {
        this.A06.removeCallbacksAndMessages(null);
        if (z) {
            this.A02 = EnumC4874Q5.A06;
            C4590LV.A0S(this.A07, this.A00);
            this.A00.startTransition(this.A03);
            this.A06.postDelayed(new C4473JZ(this), this.A03);
            return;
        }
        C4590LV.A0S(this.A07, this.A05);
        this.A02 = EnumC4874Q5.A05;
    }

    private void A05(boolean z) {
        this.A06.removeCallbacksAndMessages(null);
        if (z) {
            this.A02 = EnumC4874Q5.A04;
            C4590LV.A0S(this.A07, this.A01);
            this.A01.startTransition(this.A03);
            this.A06.postDelayed(new C4474Ja(this), this.A03);
            return;
        }
        C4590LV.A0S(this.A07, this.A04);
        this.A02 = EnumC4874Q5.A03;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4875Q6
    public final void A3U(boolean z, boolean z2) {
        if (z2) {
            A04(z);
        } else {
            A05(z);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4875Q6
    public final EnumC4874Q5 A7u() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4875Q6
    public final void cancel() {
        EnumC4874Q5 enumC4874Q5;
        this.A06.removeCallbacksAndMessages(null);
        this.A01.resetTransition();
        this.A00.resetTransition();
        if (this.A02 == EnumC4874Q5.A04) {
            enumC4874Q5 = EnumC4874Q5.A05;
        } else {
            enumC4874Q5 = EnumC4874Q5.A03;
        }
        this.A02 = enumC4874Q5;
    }
}
