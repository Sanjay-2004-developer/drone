package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Wr, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1179Wr implements InterfaceC0660Bs {
    public static byte[] A07;
    public static String[] A08 = {"S6y5l6jxI9", "6mnEH66ZFffSlH4yeHJS8qNG", "YOAMbMDgHDJdJlquETda64yXe2Dsnigk", "hsyrHKVntalAWTsGKMDD", "vPfGZ", "fU8euoLNwl", "f8hQ6WKdo4yu3", "0USUeFTSnT76dGHmDwgcSkrJJgtZvyOb"};
    public int A00;
    public int A01;
    public long A02;
    public InterfaceC0661Bu A03;
    public final byte[] A06 = new byte[8];
    public final ArrayDeque<C0659Br> A05 = new ArrayDeque<>();
    public final C0663Bz A04 = new C0663Bz();

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A07, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 40);
        }
        return new String(copyOfRange);
    }

    public static void A05() {
        A07 = new byte[]{124, -95, -87, -108, -97, -100, -105, 83, -104, -97, -104, -96, -104, -95, -89, 83, -89, -84, -93, -104, 83, -100, -63, -55, -76, -65, -68, -73, 115, -71, -65, -62, -76, -57, 115, -58, -68, -51, -72, -115, 115, -27, 10, 18, -3, 8, 5, 0, -68, 5, 10, 16, 1, 3, 1, 14, -68, 15, 5, 22, 1, -42, -68, -127, -94, -96, -105, -100, -107, 78, -109, -102, -109, -101, -109, -100, -94, 78, -95, -105, -88, -109, 104, 78};
    }

    static {
        A05();
    }

    private double A00(InterfaceC0647Bb interfaceC0647Bb, int i2) throws IOException, InterruptedException {
        long A02 = A02(interfaceC0647Bb, i2);
        if (i2 == 4) {
            return Float.intBitsToFloat((int) A02);
        }
        return Double.longBitsToDouble(A02);
    }

    private long A01(InterfaceC0647Bb interfaceC0647Bb) throws IOException, InterruptedException {
        interfaceC0647Bb.AEm();
        while (true) {
            interfaceC0647Bb.ADl(this.A06, 0, 4);
            int A00 = C0663Bz.A00(this.A06[0]);
            if (A00 != -1 && A00 <= 4) {
                int A01 = (int) C0663Bz.A01(this.A06, A00, false);
                if (this.A03.A8v(A01)) {
                    interfaceC0647Bb.AFe(A00);
                    return A01;
                }
            }
            interfaceC0647Bb.AFe(1);
        }
    }

    private long A02(InterfaceC0647Bb interfaceC0647Bb, int i2) throws IOException, InterruptedException {
        interfaceC0647Bb.readFully(this.A06, 0, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            long value = this.A06[i3] & 255;
            j2 = (j2 << 8) | value;
        }
        return j2;
    }

    private String A04(InterfaceC0647Bb interfaceC0647Bb, int i2) throws IOException, InterruptedException {
        if (i2 == 0) {
            return A03(0, 0, 103);
        }
        byte[] bArr = new byte[i2];
        interfaceC0647Bb.readFully(bArr, 0, i2);
        while (i2 > 0 && bArr[i2 - 1] == 0) {
            i2--;
        }
        return new String(bArr, 0, i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0660Bs
    public final void A8f(InterfaceC0661Bu interfaceC0661Bu) {
        this.A03 = interfaceC0661Bu;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0660Bs
    public final boolean AEB(InterfaceC0647Bb interfaceC0647Bb) throws IOException, InterruptedException {
        long j2;
        int i2;
        HI.A04(this.A03 != null);
        while (true) {
            if (!this.A05.isEmpty()) {
                long A7a = interfaceC0647Bb.A7a();
                C0659Br peek = this.A05.peek();
                if (A08[4].length() == 19) {
                    throw new RuntimeException();
                }
                A08[1] = "iTM85rd";
                j2 = peek.A01;
                if (A7a >= j2) {
                    InterfaceC0661Bu interfaceC0661Bu = this.A03;
                    i2 = this.A05.pop().A00;
                    interfaceC0661Bu.A5S(i2);
                    return true;
                }
            }
            if (this.A01 == 0) {
                long A05 = this.A04.A05(interfaceC0647Bb, true, false, 4);
                if (A05 == -2) {
                    A05 = A01(interfaceC0647Bb);
                }
                if (A05 == -1) {
                    return false;
                }
                this.A00 = (int) A05;
                this.A01 = 1;
            }
            if (this.A01 == 1) {
                this.A02 = this.A04.A05(interfaceC0647Bb, false, true, 8);
                this.A01 = 2;
            }
            int A6l = this.A03.A6l(this.A00);
            switch (A6l) {
                case 0:
                    int type = (int) this.A02;
                    interfaceC0647Bb.AFe(type);
                    this.A01 = 0;
                case 1:
                    long elementContentPosition = interfaceC0647Bb.A7a();
                    this.A05.push(new C0659Br(this.A00, elementContentPosition + this.A02));
                    InterfaceC0661Bu interfaceC0661Bu2 = this.A03;
                    int i3 = this.A00;
                    long elementEndPosition = this.A02;
                    interfaceC0661Bu2.AFj(i3, elementContentPosition, elementEndPosition);
                    this.A01 = 0;
                    return true;
                case 2:
                    long j3 = this.A02;
                    if (j3 <= 8) {
                        this.A03.A8j(this.A00, A02(interfaceC0647Bb, (int) j3));
                        this.A01 = 0;
                        return true;
                    }
                    throw new C05989d(A03(41, 22, 116) + this.A02);
                case 3:
                    long j4 = this.A02;
                    if (j4 <= 2147483647L) {
                        this.A03.AFr(this.A00, A04(interfaceC0647Bb, (int) j4));
                        this.A01 = 0;
                        return true;
                    }
                    throw new C05989d(A03(63, 21, 6) + this.A02);
                case 4:
                    this.A03.A3y(this.A00, (int) this.A02, interfaceC0647Bb);
                    if (A08[7].charAt(2) != 'S') {
                        A08[2] = "x8X2xTnJq9Kheln0ABdW7PO8kghsREvE";
                        this.A01 = 0;
                        return true;
                    }
                    A08[4] = "mGqeeb15RRoJ11oGs7LhfnjQvY";
                    this.A01 = 0;
                    return true;
                case 5:
                    long j5 = this.A02;
                    if (j5 == 4 || j5 == 8) {
                        this.A03.A5f(this.A00, A00(interfaceC0647Bb, (int) j5));
                        this.A01 = 0;
                        return true;
                    }
                    throw new C05989d(A03(21, 20, 43) + this.A02);
                default:
                    throw new C05989d(A03(0, 21, 11) + A6l);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0660Bs
    public final void reset() {
        this.A01 = 0;
        this.A05.clear();
        this.A04.A06();
    }
}
