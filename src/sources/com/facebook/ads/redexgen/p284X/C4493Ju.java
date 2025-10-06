package com.facebook.ads.redexgen.p284X;

import android.animation.AnimatorListenerAdapter;
import android.os.Handler;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Ju */
/* loaded from: assets/audience_network.dex */
public final class C4493Ju implements InterfaceC4853Pk {
    public static String[] A0B = {"82Zz8oCZg8zkkbzw8opl2Yz4CtrF2SDp", "9Qv", "sj5N5SmrmBRQmWue5o8rJw6ys3alFtJa", "lBA7odrZYL425", "CSSBUKaIJSWMhqfJuWGnuyX4cipoTk5I", "IDQP5gLMbSSnC18VVbdsGZXvkzghwpNg", "Yf1MSxzKxHs57zUlY7hI2xykX4pHUq1P", "T3bn0lMwtbok5v0PvXD6574OGDOrX6LS"};
    public View A00;
    public C4964RX A01;
    public EnumC4865Pw A02;
    public boolean A03;
    public final Handler A04;
    public final AbstractC4782Ob A05;
    public final AbstractC4651MU A06;
    public final AbstractC4639MI A07;
    public final AbstractC4560L1 A08;
    public final boolean A09;
    public final boolean A0A;

    public C4493Ju(View view, EnumC4865Pw enumC4865Pw, boolean z) {
        this(view, enumC4865Pw, z, false);
    }

    public C4493Ju(View view, EnumC4865Pw enumC4865Pw, boolean z, boolean z2) {
        this.A06 = new AbstractC4651MU() { // from class: com.facebook.ads.redexgen.X.6o
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373372 c373372) {
                C4493Ju.this.A06(1, 0);
            }
        };
        this.A07 = new AbstractC4639MI() { // from class: com.facebook.ads.redexgen.X.6n
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4640MJ c4640mj) {
                boolean z3;
                EnumC4865Pw enumC4865Pw2;
                boolean z4;
                z3 = C4493Ju.this.A03;
                if (!z3) {
                    return;
                }
                enumC4865Pw2 = C4493Ju.this.A02;
                if (enumC4865Pw2 != EnumC4865Pw.A03) {
                    z4 = C4493Ju.this.A09;
                    if (!z4) {
                        C4493Ju.this.A06(0, 8);
                        return;
                    }
                }
                C4493Ju.this.A02 = null;
                C4493Ju.this.A05();
            }
        };
        this.A05 = new AbstractC4782Ob() { // from class: com.facebook.ads.redexgen.X.6m
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373575 c373575) {
                EnumC4865Pw enumC4865Pw2;
                View view2;
                View view3;
                enumC4865Pw2 = C4493Ju.this.A02;
                if (enumC4865Pw2 == EnumC4865Pw.A04) {
                    return;
                }
                view2 = C4493Ju.this.A00;
                view2.setAlpha(1.0f);
                view3 = C4493Ju.this.A00;
                view3.setVisibility(0);
            }
        };
        this.A08 = new C37196l(this);
        this.A03 = true;
        this.A04 = new Handler();
        this.A09 = z;
        this.A0A = z2;
        A08(view, enumC4865Pw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05() {
        this.A00.animate().alpha(0.0f).setDuration(500L).setListener(new C4864Pv(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A06(int i2, int i3) {
        this.A04.removeCallbacksAndMessages(null);
        this.A00.clearAnimation();
        this.A00.setAlpha(i2);
        this.A00.setVisibility(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(AnimatorListenerAdapter animatorListenerAdapter) {
        this.A00.setVisibility(0);
        this.A00.animate().alpha(1.0f).setDuration(500L).setListener(animatorListenerAdapter);
    }

    private final void A08(View view, EnumC4865Pw enumC4865Pw) {
        this.A02 = enumC4865Pw;
        this.A00 = view;
        view.clearAnimation();
        if (enumC4865Pw == EnumC4865Pw.A04) {
            this.A00.setAlpha(0.0f);
            String[] strArr = A0B;
            if (strArr[5].charAt(26) == strArr[0].charAt(26)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0B;
            strArr2[5] = "3OWa54Sl5zOXBo6RskK22JrE4LW5JWKj";
            strArr2[0] = "lt7hksMEFpJVhV2333OBcIopOVPW9bfy";
            this.A00.setVisibility(8);
            return;
        }
        this.A00.setAlpha(1.0f);
        this.A00.setVisibility(0);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4853Pk
    public final void A9D(C4964RX c4964rx) {
        this.A01 = c4964rx;
        c4964rx.getEventBus().A03(this.A06, this.A07, this.A08, this.A05);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4853Pk
    public final void AG0(C4964RX c4964rx) {
        A06(1, 0);
        c4964rx.getEventBus().A04(this.A05, this.A08, this.A07, this.A06);
        this.A01 = null;
    }
}
