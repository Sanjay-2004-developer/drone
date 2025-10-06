package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class ZE implements C4K {
    public static byte[] A08;
    public static String[] A09 = {"X1JWoRd1RTsi5LXg3YfkE890Z0SkAp6s", "8cHG76lMVFwKxBGRg2kgut24eHhxfbd", "G9TzZa55JFGh4eGgvGtqHGY1m3qrW6LM", "T7A4lgHZzGr7V1uQcw7LfDSO4lerGRH7", "wT7nveBXif1G6UL4LkiEJi9kfhK", "XR1Jqmc9zxsTs7lfyBsyi3NvUHLKhP3K", "pVA6ZWYUVwE4UScIoRBBosOqE3FsfWwK", "nWmw"};
    public int A00;
    public InterfaceC04412n<C04753x> A01;
    public final InterfaceC04743w A02;
    public final C4L A03;
    public final Runnable A04;
    public final ArrayList<C04753x> A05;
    public final ArrayList<C04753x> A06;
    public final boolean A07;

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A08, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 66);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A08 = new byte[]{-100, -75, -78, -75, -74, -66, -75, 103, -68, -73, -85, -88, -69, -84, 103, -74, -73, 103, -69, -64, -73, -84, 103, -83, -74, -71, 103, -44, -45, -47, -34, -123, -41, -54, -46, -44, -37, -54, -123, -58, -45, -55, -123, -38, -43, -55, -58, -39, -54, -123, -44, -43, -40, -123, -56, -58, -45, -123, -57, -54, -123, -55, -50, -40, -43, -58, -39, -56, -51, -54, -55, -123, -50, -45, -123, -53, -50, -41, -40, -39, -123, -43, -58, -40, -40, -24, -23, -103, -20, -31, -24, -18, -27, -35, -103, -37, -34, -103, -21, -34, -26, -24, -17, -34, -103, -24, -21, -103, -18, -23, -35, -38, -19, -34, -89, 30, 19, 26, 32, 23, 15, -53, 25, 26, 31, -53, 15, 20, 30, 27, 12, 31, 14, 19, -53, 12, 15, 15, -53, 26, 29, -53, 24, 26, 33, 16, -53, 17, 26, 29, -53, 27, 29, 16, -53, 23, 12, 36, 26, 32, 31};
    }

    static {
        A03();
    }

    public ZE(InterfaceC04743w interfaceC04743w) {
        this(interfaceC04743w, false);
    }

    public ZE(InterfaceC04743w interfaceC04743w, boolean z) {
        this.A01 = new ZU(30);
        this.A05 = new ArrayList<>();
        this.A06 = new ArrayList<>();
        this.A00 = 0;
        this.A02 = interfaceC04743w;
        this.A07 = z;
        this.A03 = new C4L(this);
    }

    private int A00(int i2, int i3) {
        int i4;
        int count;
        int count2 = this.A06.size();
        for (int i5 = count2 - 1; i5 >= 0; i5--) {
            C04753x c04753x = this.A06.get(i5);
            int count3 = c04753x.A00;
            if (count3 == 8) {
                int i6 = c04753x.A02;
                int count4 = c04753x.A01;
                if (i6 < count4) {
                    i4 = c04753x.A02;
                    count = c04753x.A01;
                } else {
                    i4 = c04753x.A01;
                    count = c04753x.A02;
                }
                if (i2 >= i4 && i2 <= count) {
                    int count5 = c04753x.A02;
                    if (i4 == count5) {
                        if (i3 == 1) {
                            int count6 = c04753x.A01;
                            c04753x.A01 = count6 + 1;
                        } else if (i3 == 2) {
                            int count7 = c04753x.A01;
                            c04753x.A01 = count7 - 1;
                        }
                        i2++;
                    } else {
                        if (i3 == 1) {
                            int count8 = c04753x.A02;
                            c04753x.A02 = count8 + 1;
                        } else if (i3 == 2) {
                            int count9 = c04753x.A02;
                            c04753x.A02 = count9 - 1;
                        }
                        i2--;
                    }
                } else {
                    int count10 = c04753x.A02;
                    if (i2 < count10) {
                        if (i3 == 1) {
                            int count11 = c04753x.A02;
                            c04753x.A02 = count11 + 1;
                            int count12 = c04753x.A01;
                            c04753x.A01 = count12 + 1;
                        } else if (i3 == 2) {
                            int count13 = c04753x.A02;
                            c04753x.A02 = count13 - 1;
                            int count14 = c04753x.A01;
                            c04753x.A01 = count14 - 1;
                        }
                    }
                }
            } else {
                int count15 = c04753x.A02;
                if (count15 <= i2) {
                    int count16 = c04753x.A00;
                    if (count16 == 1) {
                        int i7 = c04753x.A01;
                        int i8 = A09[7].length();
                        if (i8 != 4) {
                            throw new RuntimeException();
                        }
                        A09[7] = "N0sU";
                        i2 -= i7;
                    } else {
                        int count17 = c04753x.A00;
                        if (count17 == 2) {
                            int count18 = c04753x.A01;
                            i2 += count18;
                        }
                    }
                } else if (i3 == 1) {
                    int count19 = c04753x.A02;
                    c04753x.A02 = count19 + 1;
                } else if (i3 == 2) {
                    int count20 = c04753x.A02;
                    c04753x.A02 = count20 - 1;
                }
            }
        }
        for (int size = this.A06.size() - 1; size >= 0; size--) {
            C04753x c04753x2 = this.A06.get(size);
            int count21 = c04753x2.A00;
            if (count21 == 8) {
                int i9 = c04753x2.A01;
                int count22 = c04753x2.A02;
                if (i9 != count22) {
                    int count23 = c04753x2.A01;
                    if (count23 >= 0) {
                    }
                }
                this.A06.remove(size);
                AEJ(c04753x2);
            } else {
                int count24 = c04753x2.A01;
                if (count24 <= 0) {
                    this.A06.remove(size);
                    AEJ(c04753x2);
                }
            }
        }
        return i2;
    }

    private final int A01(int i2, int i3) {
        int size = this.A06.size();
        while (i3 < size) {
            C04753x c04753x = this.A06.get(i3);
            int i4 = c04753x.A00;
            if (i4 == 8) {
                int count = c04753x.A02;
                if (count == i2) {
                    i2 = c04753x.A01;
                } else {
                    int count2 = c04753x.A02;
                    if (count2 < i2) {
                        i2--;
                    }
                    int count3 = c04753x.A01;
                    if (count3 <= i2) {
                        i2++;
                    }
                }
            } else {
                int count4 = c04753x.A02;
                if (count4 <= i2) {
                    int i5 = c04753x.A00;
                    if (i5 == 2) {
                        int i6 = c04753x.A02;
                        int count5 = c04753x.A01;
                        if (i2 < i6 + count5) {
                            return -1;
                        }
                        int count6 = c04753x.A01;
                        i2 -= count6;
                    } else {
                        int i7 = c04753x.A00;
                        String[] strArr = A09;
                        String str = strArr[6];
                        String str2 = strArr[5];
                        int i8 = str.charAt(31);
                        int count7 = str2.charAt(31);
                        if (i8 != count7) {
                            throw new RuntimeException();
                        }
                        A09[1] = "6d2Cvy1MfGwOem3AHh21iiz4RwVuOhP";
                        if (i7 == 1) {
                            int count8 = c04753x.A01;
                            i2 += count8;
                        }
                    }
                } else {
                    continue;
                }
            }
            i3++;
        }
        return i2;
    }

    private void A04(C04753x c04753x) {
        A09(c04753x);
    }

    private void A05(C04753x c04753x) {
        A09(c04753x);
    }

    private void A06(C04753x c04753x) {
        int i2 = c04753x.A02;
        int i3 = 0;
        int i4 = c04753x.A02;
        int tmpStart = c04753x.A01;
        int i5 = i4 + tmpStart;
        char c2 = 65535;
        int i6 = c04753x.A02;
        while (i6 < i5) {
            int tmpEnd = 0;
            if (this.A02.A5e(i6) != null || A0C(i6)) {
                if (c2 == 0) {
                    A08(AAI(2, i2, i3, null));
                    tmpEnd = 1;
                }
                c2 = 1;
            } else {
                if (c2 == 1) {
                    A09(AAI(2, i2, i3, null));
                    tmpEnd = 1;
                }
                c2 = 0;
            }
            if (tmpEnd != 0) {
                i6 -= i3;
                i5 -= i3;
                i3 = 1;
            } else {
                i3++;
            }
            i6++;
        }
        int tmpStart2 = c04753x.A01;
        if (i3 != tmpStart2) {
            AEJ(c04753x);
            c04753x = AAI(2, i2, i3, null);
        }
        if (c2 == 0) {
            A08(c04753x);
        } else {
            A09(c04753x);
        }
    }

    private void A07(C04753x c04753x) {
        int i2 = c04753x.A02;
        int i3 = 0;
        int i4 = c04753x.A02;
        int tmpStart = c04753x.A01;
        int position = i4 + tmpStart;
        char c2 = 65535;
        int type = c04753x.A02;
        while (true) {
            String[] strArr = A09;
            String str = strArr[6];
            String str2 = strArr[5];
            int tmpCount = str.charAt(31);
            int tmpStart2 = str2.charAt(31);
            if (tmpCount != tmpStart2) {
                throw new RuntimeException();
            }
            A09[0] = "QVMb2fRXyzWHiAZPpRD1aZXDVthvAAWC";
            if (type < position) {
                if (this.A02.A5e(type) != null || A0C(type)) {
                    if (c2 == 0) {
                        A08(AAI(4, i2, i3, c04753x.A03));
                        i3 = 0;
                        i2 = type;
                    }
                    c2 = 1;
                } else {
                    if (c2 == 1) {
                        A09(AAI(4, i2, i3, c04753x.A03));
                        i3 = 0;
                        i2 = type;
                    }
                    c2 = 0;
                }
                i3++;
                type++;
            } else {
                int tmpStart3 = c04753x.A01;
                if (i3 != tmpStart3) {
                    Object obj = c04753x.A03;
                    AEJ(c04753x);
                    c04753x = AAI(4, i2, i3, obj);
                }
                if (c2 == 0) {
                    A08(c04753x);
                    return;
                } else {
                    A09(c04753x);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:15:0x0056 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A08(com.facebook.ads.redexgen.X.C04753x r10) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.ZE.A08(com.facebook.ads.redexgen.X.3x):void");
    }

    private void A09(C04753x c04753x) {
        this.A06.add(c04753x);
        switch (c04753x.A00) {
            case 1:
                this.A02.AAJ(c04753x.A02, c04753x.A01);
                return;
            case 2:
                this.A02.AAM(c04753x.A02, c04753x.A01);
                return;
            case 3:
            case 5:
            case 6:
            case 7:
            default:
                throw new IllegalArgumentException(A02(0, 27, 5) + c04753x);
            case 4:
                this.A02.A9z(c04753x.A02, c04753x.A01, c04753x.A03);
                return;
            case 8:
                this.A02.AAK(c04753x.A02, c04753x.A01);
                return;
        }
    }

    private final void A0A(C04753x c04753x, int i2) {
        this.A02.AB4(c04753x);
        switch (c04753x.A00) {
            case 2:
                this.A02.AAL(i2, c04753x.A01);
                return;
            case 3:
            default:
                throw new IllegalArgumentException(A02(27, 58, 35));
            case 4:
                this.A02.A9z(i2, c04753x.A01, c04753x.A03);
                return;
        }
    }

    private final void A0B(List<C04753x> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            AEJ(list.get(i2));
        }
        list.clear();
    }

    private boolean A0C(int i2) {
        int size = this.A06.size();
        for (int pos = 0; pos < size; pos++) {
            C04753x c04753x = this.A06.get(pos);
            int i3 = c04753x.A00;
            if (i3 == 8) {
                int i4 = c04753x.A01;
                int count = pos + 1;
                if (A01(i4, count) == i2) {
                    return true;
                }
            } else {
                int i5 = c04753x.A00;
                int i6 = A09[4].length();
                if (i6 == 28) {
                    throw new RuntimeException();
                }
                A09[7] = "h3FT";
                if (i5 == 1) {
                    int i7 = c04753x.A02;
                    int count2 = c04753x.A01;
                    int i8 = i7 + count2;
                    for (int i9 = c04753x.A02; i9 < i8; i9++) {
                        int count3 = pos + 1;
                        if (A01(i9, count3) == i2) {
                            return true;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public final int A0D(int i2) {
        return A01(i2, 0);
    }

    public final int A0E(int i2) {
        int size = this.A05.size();
        for (int i3 = 0; i3 < size; i3++) {
            C04753x op = this.A05.get(i3);
            int size2 = op.A00;
            switch (size2) {
                case 1:
                    int size3 = op.A02;
                    if (size3 <= i2) {
                        int size4 = op.A01;
                        i2 += size4;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    int size5 = op.A02;
                    if (size5 <= i2) {
                        int i4 = op.A02;
                        int size6 = op.A01;
                        if (i4 + size6 > i2) {
                            return -1;
                        }
                        int size7 = op.A01;
                        i2 -= size7;
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    int size8 = op.A02;
                    if (size8 == i2) {
                        i2 = op.A01;
                        break;
                    } else {
                        int size9 = op.A02;
                        if (size9 < i2) {
                            i2--;
                        }
                        int size10 = op.A01;
                        if (size10 <= i2) {
                            i2++;
                            break;
                        } else {
                            break;
                        }
                    }
            }
        }
        return i2;
    }

    public final void A0F() {
        int size = this.A06.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.A02.AB6(this.A06.get(i2));
        }
        A0B(this.A06);
        this.A00 = 0;
    }

    public final void A0G() {
        A0F();
        int size = this.A05.size();
        for (int i2 = 0; i2 < size; i2++) {
            C04753x c04753x = this.A05.get(i2);
            int count = c04753x.A00;
            switch (count) {
                case 1:
                    this.A02.AB6(c04753x);
                    InterfaceC04743w interfaceC04743w = this.A02;
                    int i3 = c04753x.A02;
                    int count2 = c04753x.A01;
                    interfaceC04743w.AAJ(i3, count2);
                    break;
                case 2:
                    this.A02.AB6(c04753x);
                    InterfaceC04743w interfaceC04743w2 = this.A02;
                    int i4 = c04753x.A02;
                    int count3 = c04753x.A01;
                    interfaceC04743w2.AAL(i4, count3);
                    break;
                case 4:
                    this.A02.AB6(c04753x);
                    InterfaceC04743w interfaceC04743w3 = this.A02;
                    int i5 = c04753x.A02;
                    int i6 = c04753x.A01;
                    interfaceC04743w3.A9z(i5, i6, c04753x.A03);
                    break;
                case 8:
                    this.A02.AB6(c04753x);
                    InterfaceC04743w interfaceC04743w4 = this.A02;
                    int i7 = c04753x.A02;
                    int count4 = c04753x.A01;
                    interfaceC04743w4.AAK(i7, count4);
                    break;
            }
            Runnable runnable = this.A04;
            if (runnable != null) {
                runnable.run();
            }
        }
        A0B(this.A05);
        this.A00 = 0;
        if (A09[0].charAt(28) != 'A') {
            throw new RuntimeException();
        }
        A09[1] = "6Qpi3zwbHCTXm3nhA4JhLro11ECL3LU";
    }

    public final void A0H() {
        this.A03.A05(this.A05);
        int size = this.A05.size();
        for (int i2 = 0; i2 < size; i2++) {
            C04753x c04753x = this.A05.get(i2);
            int i3 = c04753x.A00;
            String[] strArr = A09;
            String str = strArr[6];
            String str2 = strArr[5];
            int i4 = str.charAt(31);
            int count = str2.charAt(31);
            if (i4 != count) {
                throw new RuntimeException();
            }
            A09[1] = "1BDdKJQJlsgxETOK14Gjs1hC7fjbuKK";
            switch (i3) {
                case 1:
                    A04(c04753x);
                    break;
                case 2:
                    A06(c04753x);
                    break;
                case 4:
                    A07(c04753x);
                    break;
                case 8:
                    A05(c04753x);
                    break;
            }
            Runnable runnable = this.A04;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.A05.clear();
    }

    public final void A0I() {
        A0B(this.A05);
        A0B(this.A06);
        this.A00 = 0;
    }

    public final boolean A0J() {
        return this.A05.size() > 0;
    }

    public final boolean A0K() {
        return (this.A06.isEmpty() || this.A05.isEmpty()) ? false : true;
    }

    public final boolean A0L(int i2) {
        return (this.A00 & i2) != 0;
    }

    @Override // com.facebook.ads.redexgen.X.C4K
    public final C04753x AAI(int i2, int i3, int i4, Object obj) {
        C04753x op = this.A01.A2W();
        if (op == null) {
            return new C04753x(i2, i3, i4, obj);
        }
        op.A00 = i2;
        op.A02 = i3;
        op.A01 = i4;
        op.A03 = obj;
        return op;
    }

    @Override // com.facebook.ads.redexgen.X.C4K
    public final void AEJ(C04753x c04753x) {
        if (!this.A07) {
            c04753x.A03 = null;
            this.A01.AER(c04753x);
        }
    }
}
