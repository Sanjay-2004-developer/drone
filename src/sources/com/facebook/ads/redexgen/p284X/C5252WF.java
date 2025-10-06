package com.facebook.ads.redexgen.p284X;

import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;

/* renamed from: com.facebook.ads.redexgen.X.WF */
/* loaded from: assets/audience_network.dex */
public final class C5252WF implements InterfaceC4060Cg {
    public static byte[] A0K;
    public static String[] A0L = {"UXkay4rUGskktYzxNvudWKkCsEVxw", "TbZCK2AobFbud3dzlhL4ME6xz6dWV35u", "g54hQOaX", "Hzwenjp7P2fY81mJ8QBm2GDgQOuz90wV", "pL9ldBQtoqrc20elRWolxWe4zjdgoW6T", "TPLjBFOallz6251M1W6TB1HqEI4wd", "DLwQdeQQFfiBx7iMVYuUh1sumwfdr4oM", "y7d3scFL40rvPqI5TaUsSswOsLgzDZPi"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public long A09;
    public long A0A;
    public long A0B;
    public Format A0C;
    public InterfaceC4015Bm A0D;
    public String A0E;
    public boolean A0F;
    public boolean A0G;
    public final C4360Hg A0H;
    public final C4361Hh A0I;
    public final String A0J;

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0K, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = copyOfRange.length;
            if (A0L[1].charAt(8) != 'b') {
                throw new RuntimeException();
            }
            String[] strArr = A0L;
            strArr[6] = "y88DdvbFX6MPRa9z5ZeTPeJlbkGd2RA6";
            strArr[4] = "7eDKdIkFThzm8wa04NY5bFVXWVarNGHW";
            if (i5 >= length) {
                return new String(copyOfRange);
            }
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 112);
            i5++;
        }
    }

    public static void A04() {
        A0K = new byte[]{57, 45, 60, 49, 55, 119, 53, 40, 108, 57, 117, 52, 57, 44, 53};
    }

    static {
        A04();
    }

    public C5252WF(String str) {
        this.A0J = str;
        C4361Hh c4361Hh = new C4361Hh(1024);
        this.A0I = c4361Hh;
        this.A0H = new C4360Hg(c4361Hh.A00);
    }

    private int A00(C4360Hg c4360Hg) throws C38869d {
        int A01 = c4360Hg.A01();
        Pair<Integer, Integer> config = C4340HM.A02(c4360Hg, true);
        int bitsLeft = ((Integer) config.first).intValue();
        this.A05 = bitsLeft;
        int bitsLeft2 = ((Integer) config.second).intValue();
        this.A02 = bitsLeft2;
        int bitsLeft3 = c4360Hg.A01();
        return A01 - bitsLeft3;
    }

    private int A01(C4360Hg c4360Hg) throws C38869d {
        int tmp;
        int i2 = 0;
        int muxSlotLengthBytes = this.A03;
        if (muxSlotLengthBytes == 0) {
            do {
                tmp = c4360Hg.A04(8);
                i2 += tmp;
            } while (tmp == 255);
            return i2;
        }
        throw new C38869d();
    }

    public static long A02(C4360Hg c4360Hg) {
        int bytesForValue = c4360Hg.A04(2);
        return c4360Hg.A04((bytesForValue + 1) * 8);
    }

    private void A05(int i2) {
        this.A0I.A0W(i2);
        this.A0H.A0B(this.A0I.A00);
    }

    private void A06(C4360Hg c4360Hg) throws C38869d {
        boolean useSameStreamMux = c4360Hg.A0F();
        if (!useSameStreamMux) {
            this.A0G = true;
            A08(c4360Hg);
        } else {
            boolean useSameStreamMux2 = this.A0G;
            if (!useSameStreamMux2) {
                return;
            }
        }
        int i2 = this.A00;
        if (A0L[2].length() != 8) {
            throw new RuntimeException();
        }
        A0L[1] = "yEjpzXBGbjL6zW81s4nwg5Kx41FgkglX";
        if (i2 == 0) {
            if (this.A04 == 0) {
                A09(c4360Hg, A01(c4360Hg));
                boolean useSameStreamMux3 = this.A0F;
                if (useSameStreamMux3) {
                    c4360Hg.A08((int) this.A09);
                    return;
                }
                return;
            }
            throw new C38869d();
        }
        throw new C38869d();
    }

    private void A07(C4360Hg c4360Hg) {
        int A04 = c4360Hg.A04(3);
        this.A03 = A04;
        switch (A04) {
            case 0:
                c4360Hg.A08(8);
                break;
            case 1:
                c4360Hg.A08(9);
                break;
            case 3:
            case 4:
            case 5:
                c4360Hg.A08(6);
                break;
            case 6:
            case 7:
                c4360Hg.A08(1);
                break;
        }
    }

    private void A08(C4360Hg c4360Hg) throws C38869d {
        boolean otherDataLenEsc;
        int A04 = c4360Hg.A04(1);
        int A042 = A04 == 1 ? c4360Hg.A04(1) : 0;
        this.A00 = A042;
        if (A042 == 0) {
            if (A04 == 1) {
                A02(c4360Hg);
            }
            if (c4360Hg.A0F()) {
                this.A04 = c4360Hg.A04(6);
                int A043 = c4360Hg.A04(4);
                int A044 = c4360Hg.A04(3);
                if (A043 == 0 && A044 == 0) {
                    if (A04 == 0) {
                        int A03 = c4360Hg.A03();
                        int A00 = A00(c4360Hg);
                        c4360Hg.A07(A03);
                        byte[] bArr = new byte[(A00 + 7) / 8];
                        c4360Hg.A0D(bArr, 0, A00);
                        Format A07 = Format.A07(this.A0E, A03(0, 15, 40), null, -1, -1, this.A02, this.A05, Collections.singletonList(bArr), null, 0, this.A0J);
                        if (!A07.equals(this.A0C)) {
                            this.A0C = A07;
                            this.A0A = 1024000000 / A07.A0C;
                            this.A0D.A5j(A07);
                        }
                    } else {
                        c4360Hg.A08(((int) A02(c4360Hg)) - A00(c4360Hg));
                    }
                    A07(c4360Hg);
                    boolean A0F = c4360Hg.A0F();
                    this.A0F = A0F;
                    this.A09 = 0L;
                    if (A0F) {
                        if (A04 == 1) {
                            this.A09 = A02(c4360Hg);
                        } else {
                            do {
                                otherDataLenEsc = c4360Hg.A0F();
                                this.A09 = (this.A09 << 8) + c4360Hg.A04(8);
                            } while (otherDataLenEsc);
                        }
                    }
                    if (c4360Hg.A0F()) {
                        c4360Hg.A08(8);
                        return;
                    }
                    return;
                }
                throw new C38869d();
            }
            throw new C38869d();
        }
        throw new C38869d();
    }

    private void A09(C4360Hg c4360Hg, int i2) {
        int A03 = c4360Hg.A03();
        int bitPosition = A03 & 7;
        if (bitPosition == 0) {
            int bitPosition2 = A03 >> 3;
            this.A0I.A0Y(bitPosition2);
        } else {
            int bitPosition3 = i2 * 8;
            c4360Hg.A0D(this.A0I.A00, 0, bitPosition3);
            C4361Hh c4361Hh = this.A0I;
            String[] strArr = A0L;
            String str = strArr[6];
            String str2 = strArr[4];
            int charAt = str.charAt(4);
            int bitPosition4 = str2.charAt(4);
            if (charAt != bitPosition4) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0L;
            strArr2[6] = "hISKdmFcBvkt3UkKbTRUxOfzbLN5RWYH";
            strArr2[4] = "PVNedBTwWz01jOulB5OdqyWGI6cUIeHW";
            c4361Hh.A0Y(0);
        }
        this.A0D.AEr(this.A0I, i2);
        this.A0D.AEs(this.A0B, 1, i2, 0, null);
        this.A0B += this.A0A;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void A4O(C4361Hh c4361Hh) throws C38869d {
        while (true) {
            int A04 = c4361Hh.A04();
            if (A0L[1].charAt(8) != 'b') {
                throw new RuntimeException();
            }
            String[] strArr = A0L;
            strArr[3] = "OUH24t4ef0Bd1TNZZrzghovIx2sIzWi9";
            strArr[7] = "WHKixNlsxExZUks5bFrxsUMqOnC83dmQ";
            if (A04 > 0) {
                switch (this.A08) {
                    case 0:
                        int A0E = c4361Hh.A0E();
                        if (A0L[2].length() == 8) {
                            A0L[2] = "lkshyeX1";
                            if (A0E != 86) {
                                break;
                            } else {
                                this.A08 = 1;
                            }
                        } else {
                            A0L[2] = "GS3bIWmA";
                            if (A0E != 86) {
                                break;
                            } else {
                                this.A08 = 1;
                                break;
                            }
                        }
                    case 1:
                        int A0E2 = c4361Hh.A0E();
                        if ((A0E2 & 224) == 224) {
                            this.A07 = A0E2;
                            if (A0L[2].length() == 8) {
                                A0L[2] = "GLemk9OP";
                                this.A08 = 2;
                                break;
                            } else {
                                throw new RuntimeException();
                            }
                        } else if (A0E2 == 86) {
                            break;
                        } else {
                            this.A08 = 0;
                            break;
                        }
                    case 2:
                        int secondByte = this.A07;
                        int A0E3 = ((secondByte & (-225)) << 8) | c4361Hh.A0E();
                        this.A06 = A0E3;
                        if (A0E3 > this.A0I.A00.length) {
                            A05(this.A06);
                        }
                        this.A01 = 0;
                        this.A08 = 3;
                        break;
                    case 3:
                        int min = Math.min(c4361Hh.A04(), this.A06 - this.A01);
                        byte[] bArr = this.A0H.A00;
                        int bytesToRead = this.A01;
                        c4361Hh.A0c(bArr, bytesToRead, min);
                        int i2 = this.A01 + min;
                        this.A01 = i2;
                        int bytesToRead2 = this.A06;
                        if (i2 != bytesToRead2) {
                            break;
                        } else {
                            this.A0H.A07(0);
                            A06(this.A0H);
                            this.A08 = 0;
                            break;
                        }
                }
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void A4l(InterfaceC4005Bc interfaceC4005Bc, C4073Cu c4073Cu) {
        c4073Cu.A05();
        this.A0D = interfaceC4005Bc.AFx(c4073Cu.A03(), 1);
        this.A0E = c4073Cu.A04();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void ADi() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void ADj(long j2, boolean z) {
        this.A0B = j2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void AEv() {
        this.A08 = 0;
        this.A0G = false;
    }
}
