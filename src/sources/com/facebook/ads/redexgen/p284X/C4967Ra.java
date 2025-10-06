package com.facebook.ads.redexgen.p284X;

import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.Ra */
/* loaded from: assets/audience_network.dex */
public class C4967Ra extends AbstractRunnableC4507K8 {
    public static String[] A04 = {"pUIboC8CwdUMtM1tPR8iEtPz8p", "ladzvmq", "gZiIZXhhpFNWaRiPv", "vQtAVDGFp8M", "7j30UYRlUEXcM4Kd2wK", "XchzO9Mtzl1GyvdPdWlZd1J0iwZmFx3H", "VTwPVxpRcW0", "YPnzN72MuP4y3lnuBhqZ0NoSyY"};
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C4964RX A02;
    public final /* synthetic */ EnumC4903QY A03;

    public C4967Ra(C4964RX c4964rx, EnumC4903QY enumC4903QY, int i2, int i3) {
        this.A02 = c4964rx;
        this.A03 = enumC4903QY;
        this.A00 = i2;
        this.A01 = i3;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C5371YA c5371ya;
        Handler handler;
        C38218Z c38218z;
        C5371YA c5371ya2;
        C38218Z c38218z2;
        C4583LO c4583lo;
        Handler handler2;
        C5371YA c5371ya3;
        C38218Z c38218z3;
        Handler handler3;
        C5371YA c5371ya4;
        C5371YA c5371ya5;
        C38218Z c38218z4;
        C4640MJ c4640mj;
        Handler handler4;
        C5371YA c5371ya6;
        C5371YA c5371ya7;
        Handler handler5;
        C38218Z c38218z5;
        C38218Z c38218z6;
        C4765OK c4765ok;
        C5371YA c5371ya8;
        C38218Z c38218z7;
        if (this.A03 == EnumC4903QY.A07) {
            this.A02.A0L(EnumC4426Im.A0q);
            c5371ya8 = this.A02.A0A;
            c5371ya8.A0E().A34();
            c38218z7 = this.A02.A0B;
            c38218z7.A02(C4964RX.A0C());
            return;
        }
        if (this.A03 == EnumC4903QY.A03) {
            this.A02.A0L(EnumC4426Im.A0l);
            this.A02.A03 = true;
            c38218z6 = this.A02.A0B;
            c4765ok = C4964RX.A0G;
            c38218z6.A02(c4765ok);
            this.A02.A0K(this.A00);
            return;
        }
        EnumC4903QY enumC4903QY = this.A03;
        EnumC4903QY enumC4903QY2 = EnumC4903QY.A06;
        String[] strArr = A04;
        if (strArr[0].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        A04[5] = "Wlqb3PCyph61UkVVxo7ng7VZa1hYfmo4";
        if (enumC4903QY == enumC4903QY2) {
            this.A02.A0L(EnumC4426Im.A0k);
            c5371ya7 = this.A02.A0A;
            c5371ya7.A0E().A2w();
            this.A02.A03 = true;
            handler5 = this.A02.A07;
            handler5.removeCallbacksAndMessages(null);
            c38218z5 = this.A02.A0B;
            int i2 = this.A01;
            c38218z5.A02(new C373575(i2, i2));
            this.A02.A0K(this.A01);
            return;
        }
        if (this.A03 == EnumC4903QY.A0A) {
            c5371ya4 = this.A02.A0A;
            if (C4403IP.A1X(c5371ya4)) {
                c5371ya6 = this.A02.A0A;
                c5371ya6.A0A().ADW();
            }
            this.A02.A0L(EnumC4426Im.A0o);
            c5371ya5 = this.A02.A0A;
            c5371ya5.A0E().A3B();
            c38218z4 = this.A02.A0B;
            c4640mj = C4964RX.A0H;
            c38218z4.A02(c4640mj);
            handler4 = this.A02.A07;
            handler4.removeCallbacksAndMessages(null);
            this.A02.A0H();
            return;
        }
        if (this.A03 == EnumC4903QY.A05) {
            this.A02.A0L(EnumC4426Im.A0n);
            c5371ya3 = this.A02.A0A;
            c5371ya3.A0E().A30();
            c38218z3 = this.A02.A0B;
            final int i3 = this.A00;
            c38218z3.A02(new AbstractC4814P7(i3) { // from class: com.facebook.ads.redexgen.X.72
            });
            handler3 = this.A02.A07;
            handler3.removeCallbacksAndMessages(null);
            this.A02.A0K(this.A00);
            return;
        }
        if (this.A03 == EnumC4903QY.A04) {
            this.A02.A0L(EnumC4426Im.A0m);
            c5371ya2 = this.A02.A0A;
            c5371ya2.A0E().A2x();
            c38218z2 = this.A02.A0B;
            c4583lo = C4964RX.A0K;
            c38218z2.A02(c4583lo);
            handler2 = this.A02.A07;
            handler2.removeCallbacksAndMessages(null);
            return;
        }
        if (this.A03 == EnumC4903QY.A09) {
            this.A02.A0L(EnumC4426Im.A0k);
            c5371ya = this.A02.A0A;
            c5371ya.A0E().A36();
            this.A02.A03 = true;
            handler = this.A02.A07;
            handler.removeCallbacksAndMessages(null);
            c38218z = this.A02.A0B;
            c38218z.A02(new C373575(this.A00, this.A01));
            this.A02.A0K(this.A00);
        }
    }
}
