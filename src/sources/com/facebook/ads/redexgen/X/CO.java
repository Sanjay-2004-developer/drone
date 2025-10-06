package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* loaded from: assets/audience_network.dex */
public final class CO {
    public static String[] A0J = {"Hx", "VutN6lGbTtI", "", "qYQ0MvWUv8Y", "S03PbS7CBB7Qa9LNqne809kWTfsCcOYT", "wkl2QKty73uWRgng3ylrY2sBCsabW7qE", "iu4lxNjBwDGgTbBIaWVT9T7j7cQi6zNN", "a5Fde8I7YqGVonU3ugZgHcMmcsmCDOtB"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public C7 A07;
    public CN A08;
    public C0788Hh A09;
    public boolean A0A;
    public boolean A0B;
    public int[] A0C;
    public int[] A0D;
    public int[] A0E;
    public long[] A0F;
    public long[] A0G;
    public boolean[] A0H;
    public boolean[] A0I;

    public final long A00(int i2) {
        return this.A0F[i2] + this.A0C[i2];
    }

    public final void A01() {
        this.A02 = 0;
        this.A06 = 0L;
        this.A0A = false;
        this.A0B = false;
        this.A08 = null;
    }

    public final void A02(int i2) {
        C0788Hh c0788Hh = this.A09;
        if (c0788Hh == null || c0788Hh.A07() < i2) {
            this.A09 = new C0788Hh(i2);
        }
        this.A01 = i2;
        this.A0A = true;
        this.A0B = true;
    }

    public final void A03(int i2, int i3) {
        this.A02 = i2;
        this.A00 = i3;
        int[] iArr = this.A0E;
        if (iArr == null || iArr.length < i2) {
            long[] jArr = new long[i2];
            if (A0J[2].length() == 0) {
                String[] strArr = A0J;
                strArr[4] = "ZgUWYZPBUUH4f5IflhoFXt9Z2beMZ7L4";
                strArr[5] = "VeOPEMocQkhcG8xqDUtsqj4H6GWeaBG3";
                this.A0G = jArr;
                this.A0E = new int[i2];
            }
            throw new RuntimeException();
        }
        int[] iArr2 = this.A0D;
        if (iArr2 == null || iArr2.length < i3) {
            int i4 = (i3 * 125) / 100;
            this.A0D = new int[i4];
            if (A0J[0].length() == 2) {
                A0J[1] = "QhoZMJVE40X";
                this.A0C = new int[i4];
                this.A0F = new long[i4];
                this.A0I = new boolean[i4];
                this.A0H = new boolean[i4];
                return;
            }
            throw new RuntimeException();
        }
    }

    public final void A04(InterfaceC0647Bb interfaceC0647Bb) throws IOException, InterruptedException {
        interfaceC0647Bb.readFully(this.A09.A00, 0, this.A01);
        this.A09.A0Y(0);
        this.A0B = false;
    }

    public final void A05(C0788Hh c0788Hh) {
        c0788Hh.A0c(this.A09.A00, 0, this.A01);
        this.A09.A0Y(0);
        this.A0B = false;
    }
}
