package com.facebook.ads.redexgen.p284X;

import android.os.Bundle;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Ze */
/* loaded from: assets/audience_network.dex */
public final class C5460Ze implements InterfaceC4573LE<Bundle> {
    public static byte[] A06;
    public static String[] A07 = {"SAMNpPFpITUhS5O2wArhouwTSBZGJm", "j9883o", "ez1Iu7S0g9Y3okmD0rAeLGMZx9C5J", "cx0ufmmqihH41YoN2BIvmgQC03N5OWKz", "xpotzx92kYS", "WaPg1x3uwEHiu", "28liF7Ug1fq7LT93Jkda", "DJaApxMs4P8Fw5vQM3hjBZIJlCayXT4o"};
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final AbstractC34452D A03;
    public final C34472F A04;
    public final C34472F A05;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 7);
        }
        return new String(copyOfRange);
    }

    public static void A04() {
        A06 = new byte[]{43, 39, 37, 56, 36, 45, 60, 45, 84, 95, 85, 84, 85, 21, 4, 22, 22, 0, 1, 100, 117, 99, 100, 67, 100, 113, 100, 99, 111, 112, 124, 110, 120, 123, 117, 124, 74, 109, 120, 109, 106};
    }

    static {
        A04();
    }

    public C5460Ze(AbstractC34452D abstractC34452D) {
        this.A01 = false;
        this.A02 = false;
        this.A00 = false;
        this.A03 = abstractC34452D;
        this.A04 = new C34472F(abstractC34452D.A01);
        this.A05 = new C34472F(abstractC34452D.A01);
    }

    public C5460Ze(AbstractC34452D abstractC34452D, Bundle bundle) {
        this.A01 = false;
        this.A02 = false;
        this.A00 = false;
        this.A03 = abstractC34452D;
        this.A04 = (C34472F) C4567L8.A00(bundle.getByteArray(A00(19, 9, 23)));
        this.A05 = (C34472F) C4567L8.A00(bundle.getByteArray(A00(28, 13, 30)));
        this.A01 = bundle.getBoolean(A00(8, 5, 54));
        this.A02 = bundle.getBoolean(A00(13, 6, 98));
        this.A00 = bundle.getBoolean(A00(0, 8, 79));
    }

    private void A01() {
        this.A00 = true;
        A02();
    }

    private void A02() {
        this.A01 = true;
        boolean z = this.A02;
        this.A03.A00(this.A00, z, z ? this.A05 : this.A04);
    }

    private void A03() {
        this.A02 = true;
        A01();
    }

    public final Bundle A05() {
        Bundle bundle = new Bundle();
        bundle.putByteArray(A00(28, 13, 30), C4567L8.A01(this.A05));
        bundle.putByteArray(A00(19, 9, 23), C4567L8.A01(this.A04));
        bundle.putBoolean(A00(8, 5, 54), this.A01);
        bundle.putBoolean(A00(13, 6, 98), this.A02);
        bundle.putBoolean(A00(0, 8, 79), this.A00);
        return bundle;
    }

    public final void A06() {
        if (!this.A01) {
            this.A05.A03();
        }
    }

    public final void A07(double d2, double d3) {
        double A01;
        if (this.A01) {
            return;
        }
        C34472F c34472f = this.A04;
        if (A07[5].length() != 13) {
            throw new RuntimeException();
        }
        A07[4] = "MN6YiANN1x8";
        c34472f.A04(d2, d3);
        this.A05.A04(d2, d3);
        if (this.A03.A03) {
            A01 = this.A05.A00().A03();
        } else {
            A01 = this.A05.A00().A01();
        }
        if (this.A03.A00 >= 0.0d && this.A04.A00().A04() > this.A03.A00 && A01 == 0.0d) {
            A01();
        } else if (A01 >= this.A03.A02) {
            A03();
        }
    }
}
