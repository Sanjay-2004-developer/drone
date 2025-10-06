package com.facebook.ads.redexgen.p284X;

import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.4L */
/* loaded from: assets/audience_network.dex */
public final class C35744L {
    public static String[] A01 = {"1CU3iw4Trc3qggngkxP7P26jEGLrLZaR", "qcH7HKgKdAybLTWn0rmK7JyCE0S9C8rn", "oNJ0dA1Zpt4CixMfeWT18n5RxX88Y0E3", "FZ8N3xW3PfzdZjJWrErZ2QIuE13XuJtD", "DvPOKoiXqOiYMgjx6IqCziqOSBLzEcJY", "MpMZeZ7xc490HXAXJonG5r1KTyiIoUHH", "NGMd8PbmdSzgSLgNcWdVjgLa", "jY1Ixh6DMe9BpV8yAbg842YJP45AQ2Eb"};
    public final InterfaceC35734K A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private int A00(List<C35513x> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).A00 != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A05(List<C35513x> list) {
        while (true) {
            int A00 = A00(list);
            if (A00 == -1) {
                return;
            } else {
                A01(list, A00, A00 + 1);
            }
        }
    }

    public C35744L(InterfaceC35734K interfaceC35734K) {
        this.A00 = interfaceC35734K;
    }

    private void A01(List<C35513x> list, int i2, int i3) {
        C35513x c35513x = list.get(i2);
        C35513x c35513x2 = list.get(i3);
        switch (c35513x2.A00) {
            case 1:
                A02(list, i2, c35513x, i3, c35513x2);
                break;
            case 2:
                A03(list, i2, c35513x, i3, c35513x2);
                break;
            case 4:
                A04(list, i2, c35513x, i3, c35513x2);
                break;
        }
    }

    private void A02(List<C35513x> list, int i2, C35513x c35513x, int i3, C35513x c35513x2) {
        int i4 = 0;
        int i5 = c35513x.A01;
        int offset = c35513x2.A02;
        if (i5 < offset) {
            i4 = 0 - 1;
        }
        int i6 = c35513x.A02;
        int offset2 = c35513x2.A02;
        if (i6 < offset2) {
            i4++;
        }
        int i7 = c35513x2.A02;
        int offset3 = c35513x.A02;
        if (i7 <= offset3) {
            int i8 = c35513x.A02;
            int offset4 = c35513x2.A01;
            c35513x.A02 = i8 + offset4;
        }
        int i9 = c35513x2.A02;
        int offset5 = c35513x.A01;
        if (i9 <= offset5) {
            int i10 = c35513x.A01;
            int offset6 = c35513x2.A01;
            c35513x.A01 = i10 + offset6;
        }
        int offset7 = c35513x2.A02;
        c35513x2.A02 = offset7 + i4;
        list.set(i2, c35513x2);
        list.set(i3, c35513x);
    }

    private final void A03(List<C35513x> list, int i2, C35513x c35513x, int i3, C35513x c35513x2) {
        boolean z;
        C35513x c35513x3 = null;
        boolean z2 = false;
        if (c35513x.A02 < c35513x.A01) {
            z = false;
            if (c35513x2.A02 == c35513x.A02 && c35513x2.A01 == c35513x.A01 - c35513x.A02) {
                z2 = true;
            }
        } else {
            z = true;
            if (c35513x2.A02 == c35513x.A01 + 1) {
                int remaining = c35513x2.A01;
                if (remaining == c35513x.A02 - c35513x.A01) {
                    z2 = true;
                }
            }
        }
        if (c35513x.A01 < c35513x2.A02) {
            c35513x2.A02--;
        } else {
            int remaining2 = c35513x.A01;
            if (remaining2 < c35513x2.A02 + c35513x2.A01) {
                c35513x2.A01--;
                c35513x.A00 = 2;
                c35513x.A01 = 1;
                int remaining3 = c35513x2.A01;
                if (A01[6].length() == 11) {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[2] = "8AUTweiK2qHuqKAjuAP9RAHRjtqC9cI5";
                strArr[3] = "fxjAamJyQJjVOLb9u9QxKoC9co41mLuZ";
                if (remaining3 == 0) {
                    list.remove(i3);
                    this.A00.AEJ(c35513x2);
                    return;
                }
                return;
            }
        }
        if (c35513x.A02 <= c35513x2.A02) {
            c35513x2.A02++;
        } else if (c35513x.A02 < c35513x2.A02 + c35513x2.A01) {
            int remaining4 = (c35513x2.A02 + c35513x2.A01) - c35513x.A02;
            c35513x3 = this.A00.AAI(2, c35513x.A02 + 1, remaining4, null);
            c35513x2.A01 = c35513x.A02 - c35513x2.A02;
        }
        if (z2) {
            list.set(i2, c35513x2);
            list.remove(i3);
            this.A00.AEJ(c35513x);
            return;
        }
        if (z) {
            if (c35513x3 != null) {
                if (c35513x.A02 > c35513x3.A02) {
                    c35513x.A02 -= c35513x3.A01;
                }
                if (c35513x.A01 > c35513x3.A02) {
                    c35513x.A01 -= c35513x3.A01;
                }
            }
            if (c35513x.A02 > c35513x2.A02) {
                c35513x.A02 -= c35513x2.A01;
            }
            if (c35513x.A01 > c35513x2.A02) {
                c35513x.A01 -= c35513x2.A01;
            }
        } else {
            if (c35513x3 != null) {
                if (c35513x.A02 >= c35513x3.A02) {
                    c35513x.A02 -= c35513x3.A01;
                }
                if (c35513x.A01 >= c35513x3.A02) {
                    c35513x.A01 -= c35513x3.A01;
                }
            }
            if (c35513x.A02 >= c35513x2.A02) {
                c35513x.A02 -= c35513x2.A01;
            }
            if (c35513x.A01 >= c35513x2.A02) {
                c35513x.A01 -= c35513x2.A01;
            }
        }
        list.set(i2, c35513x2);
        String[] strArr2 = A01;
        if (strArr2[1].charAt(7) == strArr2[5].charAt(7)) {
            throw new RuntimeException();
        }
        String[] strArr3 = A01;
        strArr3[1] = "R1vl9Esi4EQuoIO0IEs3BYKA9Bp2yfIo";
        strArr3[5] = "ll7MLLjNdpT1F8Cd0W3dCYnGe1w6KT9M";
        if (c35513x.A02 != c35513x.A01) {
            list.set(i3, c35513x);
        } else {
            list.remove(i3);
        }
        if (c35513x3 != null) {
            list.add(i2, c35513x3);
        }
    }

    private final void A04(List<C35513x> list, int i2, C35513x c35513x, int i3, C35513x c35513x2) {
        C35513x c35513x3 = null;
        C35513x c35513x4 = null;
        if (c35513x.A01 < c35513x2.A02) {
            c35513x2.A02--;
        } else {
            int remaining = c35513x.A01;
            if (remaining < c35513x2.A02 + c35513x2.A01) {
                c35513x2.A01--;
                c35513x3 = this.A00.AAI(4, c35513x.A02, 1, c35513x2.A03);
            }
        }
        if (c35513x.A02 <= c35513x2.A02) {
            c35513x2.A02++;
        } else if (c35513x.A02 < c35513x2.A02 + c35513x2.A01) {
            int i4 = (c35513x2.A02 + c35513x2.A01) - c35513x.A02;
            c35513x4 = this.A00.AAI(4, c35513x.A02 + 1, i4, c35513x2.A03);
            c35513x2.A01 -= i4;
        }
        list.set(i3, c35513x);
        if (c35513x2.A01 > 0) {
            list.set(i2, c35513x2);
        } else {
            list.remove(i2);
            this.A00.AEJ(c35513x2);
        }
        if (c35513x3 != null) {
            list.add(i2, c35513x3);
        }
        if (c35513x4 != null) {
            list.add(i2, c35513x4);
        }
    }
}
