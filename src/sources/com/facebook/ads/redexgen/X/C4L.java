package com.facebook.ads.redexgen.X;

import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.4L, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C4L {
    public static String[] A01 = {"1CU3iw4Trc3qggngkxP7P26jEGLrLZaR", "qcH7HKgKdAybLTWn0rmK7JyCE0S9C8rn", "oNJ0dA1Zpt4CixMfeWT18n5RxX88Y0E3", "FZ8N3xW3PfzdZjJWrErZ2QIuE13XuJtD", "DvPOKoiXqOiYMgjx6IqCziqOSBLzEcJY", "MpMZeZ7xc490HXAXJonG5r1KTyiIoUHH", "NGMd8PbmdSzgSLgNcWdVjgLa", "jY1Ixh6DMe9BpV8yAbg842YJP45AQ2Eb"};
    public final C4K A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private int A00(List<C04753x> list) {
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
    public final void A05(List<C04753x> list) {
        while (true) {
            int A00 = A00(list);
            if (A00 == -1) {
                return;
            } else {
                A01(list, A00, A00 + 1);
            }
        }
    }

    public C4L(C4K c4k) {
        this.A00 = c4k;
    }

    private void A01(List<C04753x> list, int i2, int i3) {
        C04753x c04753x = list.get(i2);
        C04753x c04753x2 = list.get(i3);
        switch (c04753x2.A00) {
            case 1:
                A02(list, i2, c04753x, i3, c04753x2);
                break;
            case 2:
                A03(list, i2, c04753x, i3, c04753x2);
                break;
            case 4:
                A04(list, i2, c04753x, i3, c04753x2);
                break;
        }
    }

    private void A02(List<C04753x> list, int i2, C04753x c04753x, int i3, C04753x c04753x2) {
        int i4 = 0;
        int i5 = c04753x.A01;
        int offset = c04753x2.A02;
        if (i5 < offset) {
            i4 = 0 - 1;
        }
        int i6 = c04753x.A02;
        int offset2 = c04753x2.A02;
        if (i6 < offset2) {
            i4++;
        }
        int i7 = c04753x2.A02;
        int offset3 = c04753x.A02;
        if (i7 <= offset3) {
            int i8 = c04753x.A02;
            int offset4 = c04753x2.A01;
            c04753x.A02 = i8 + offset4;
        }
        int i9 = c04753x2.A02;
        int offset5 = c04753x.A01;
        if (i9 <= offset5) {
            int i10 = c04753x.A01;
            int offset6 = c04753x2.A01;
            c04753x.A01 = i10 + offset6;
        }
        int offset7 = c04753x2.A02;
        c04753x2.A02 = offset7 + i4;
        list.set(i2, c04753x2);
        list.set(i3, c04753x);
    }

    private final void A03(List<C04753x> list, int i2, C04753x c04753x, int i3, C04753x c04753x2) {
        boolean z;
        C04753x c04753x3 = null;
        boolean z2 = false;
        if (c04753x.A02 < c04753x.A01) {
            z = false;
            if (c04753x2.A02 == c04753x.A02 && c04753x2.A01 == c04753x.A01 - c04753x.A02) {
                z2 = true;
            }
        } else {
            z = true;
            if (c04753x2.A02 == c04753x.A01 + 1) {
                int remaining = c04753x2.A01;
                if (remaining == c04753x.A02 - c04753x.A01) {
                    z2 = true;
                }
            }
        }
        if (c04753x.A01 < c04753x2.A02) {
            c04753x2.A02--;
        } else {
            int remaining2 = c04753x.A01;
            if (remaining2 < c04753x2.A02 + c04753x2.A01) {
                c04753x2.A01--;
                c04753x.A00 = 2;
                c04753x.A01 = 1;
                int remaining3 = c04753x2.A01;
                if (A01[6].length() == 11) {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[2] = "8AUTweiK2qHuqKAjuAP9RAHRjtqC9cI5";
                strArr[3] = "fxjAamJyQJjVOLb9u9QxKoC9co41mLuZ";
                if (remaining3 == 0) {
                    list.remove(i3);
                    this.A00.AEJ(c04753x2);
                    return;
                }
                return;
            }
        }
        if (c04753x.A02 <= c04753x2.A02) {
            c04753x2.A02++;
        } else if (c04753x.A02 < c04753x2.A02 + c04753x2.A01) {
            int remaining4 = (c04753x2.A02 + c04753x2.A01) - c04753x.A02;
            c04753x3 = this.A00.AAI(2, c04753x.A02 + 1, remaining4, null);
            c04753x2.A01 = c04753x.A02 - c04753x2.A02;
        }
        if (z2) {
            list.set(i2, c04753x2);
            list.remove(i3);
            this.A00.AEJ(c04753x);
            return;
        }
        if (z) {
            if (c04753x3 != null) {
                if (c04753x.A02 > c04753x3.A02) {
                    c04753x.A02 -= c04753x3.A01;
                }
                if (c04753x.A01 > c04753x3.A02) {
                    c04753x.A01 -= c04753x3.A01;
                }
            }
            if (c04753x.A02 > c04753x2.A02) {
                c04753x.A02 -= c04753x2.A01;
            }
            if (c04753x.A01 > c04753x2.A02) {
                c04753x.A01 -= c04753x2.A01;
            }
        } else {
            if (c04753x3 != null) {
                if (c04753x.A02 >= c04753x3.A02) {
                    c04753x.A02 -= c04753x3.A01;
                }
                if (c04753x.A01 >= c04753x3.A02) {
                    c04753x.A01 -= c04753x3.A01;
                }
            }
            if (c04753x.A02 >= c04753x2.A02) {
                c04753x.A02 -= c04753x2.A01;
            }
            if (c04753x.A01 >= c04753x2.A02) {
                c04753x.A01 -= c04753x2.A01;
            }
        }
        list.set(i2, c04753x2);
        String[] strArr2 = A01;
        if (strArr2[1].charAt(7) == strArr2[5].charAt(7)) {
            throw new RuntimeException();
        }
        String[] strArr3 = A01;
        strArr3[1] = "R1vl9Esi4EQuoIO0IEs3BYKA9Bp2yfIo";
        strArr3[5] = "ll7MLLjNdpT1F8Cd0W3dCYnGe1w6KT9M";
        if (c04753x.A02 != c04753x.A01) {
            list.set(i3, c04753x);
        } else {
            list.remove(i3);
        }
        if (c04753x3 != null) {
            list.add(i2, c04753x3);
        }
    }

    private final void A04(List<C04753x> list, int i2, C04753x c04753x, int i3, C04753x c04753x2) {
        C04753x c04753x3 = null;
        C04753x c04753x4 = null;
        if (c04753x.A01 < c04753x2.A02) {
            c04753x2.A02--;
        } else {
            int remaining = c04753x.A01;
            if (remaining < c04753x2.A02 + c04753x2.A01) {
                c04753x2.A01--;
                c04753x3 = this.A00.AAI(4, c04753x.A02, 1, c04753x2.A03);
            }
        }
        if (c04753x.A02 <= c04753x2.A02) {
            c04753x2.A02++;
        } else if (c04753x.A02 < c04753x2.A02 + c04753x2.A01) {
            int i4 = (c04753x2.A02 + c04753x2.A01) - c04753x.A02;
            c04753x4 = this.A00.AAI(4, c04753x.A02 + 1, i4, c04753x2.A03);
            c04753x2.A01 -= i4;
        }
        list.set(i3, c04753x);
        if (c04753x2.A01 > 0) {
            list.set(i2, c04753x2);
        } else {
            list.remove(i2);
            this.A00.AEJ(c04753x2);
        }
        if (c04753x3 != null) {
            list.add(i2, c04753x3);
        }
        if (c04753x4 != null) {
            list.add(i2, c04753x4);
        }
    }
}
