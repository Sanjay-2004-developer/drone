package com.facebook.ads.redexgen.p284X;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.facebook.ads.redexgen.X.9z */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC39089z {
    public static String[] A00 = {"PM7DSx0y0lrec1UT4WPnkT9xVE7xO4Q3", "BEgdeY8scYjWDgLVGs4ZUut3Hirr2MX3", "ZAPPhI63uMybzXuqxrZ5dKdt3S18BPE9", "MM2rXOZDxF7k2VlV9Dcr24aSmfbMyxXV", "eywYp4IUfN7s09w4sjk3CdaIEMxiykZ2", "eISkZjTp9yJ8vcJJgc2cD29HnvZjEHrc", "bxIeMq2jLgGDMU", "MX4WpiU2EnoJ87vmil9r758WOfjNIsLN"};
    public static final AbstractC39089z A01 = new C5325XQ();

    public abstract int A00();

    public abstract int A01();

    public abstract int A04(Object obj);

    public abstract C39069x A0A(int i2, C39069x c39069x, boolean z);

    public abstract C39079y A0D(int i2, C39079y c39079y, boolean z, long j2);

    public int A02(int i2, int i3, boolean z) {
        switch (i3) {
            case 0:
                if (i2 == A06(z)) {
                    return -1;
                }
                return i2 + 1;
            case 1:
                return i2;
            case 2:
                if (i2 == A06(z)) {
                    return A05(z);
                }
                return i2 + 1;
            default:
                throw new IllegalStateException();
        }
    }

    public final int A03(int i2, C39069x c39069x, C39079y c39079y, int i3, boolean z) {
        int i4 = A09(i2, c39069x).A00;
        int windowIndex = A0B(i4, c39079y).A01;
        if (windowIndex == i2) {
            int A02 = A02(i4, i3, z);
            if (A00[1].charAt(27) != 'r') {
                throw new RuntimeException();
            }
            A00[5] = "vHlQRfGLACzPc9SqhGGMQS9yx8mDrtQw";
            if (A02 == -1) {
                return -1;
            }
            C39079y A0B = A0B(A02, c39079y);
            int nextWindowIndex = A00[6].length();
            if (nextWindowIndex == 14) {
                A00[5] = "g3EvwHO3x67yk3ScCmOHXM9FC4inpbOU";
                int windowIndex2 = A0B.A00;
                return windowIndex2;
            }
            String[] strArr = A00;
            strArr[4] = "oJT8BcC7iC9ashzghnGVZpN5rOviRVye";
            strArr[3] = "BXJ5tQfk704SS2XTm0iOlKfvNFhc4WVf";
            int windowIndex3 = A0B.A00;
            return windowIndex3;
        }
        int windowIndex4 = i2 + 1;
        return windowIndex4;
    }

    public int A05(boolean z) {
        return A0E() ? -1 : 0;
    }

    public int A06(boolean z) {
        if (A0E()) {
            return -1;
        }
        return A01() - 1;
    }

    public final Pair<Integer, Long> A07(C39079y c39079y, C39069x c39069x, int i2, long j2) {
        return A08(c39079y, c39069x, i2, j2, 0L);
    }

    public final Pair<Integer, Long> A08(C39079y c39079y, C39069x c39069x, int i2, long j2, long j3) {
        C4336HI.A00(i2, 0, A01());
        A0D(i2, c39079y, false, j3);
        if (j2 == C7963C.TIME_UNSET) {
            j2 = c39079y.A01();
            if (A00[5].charAt(22) != '9') {
                throw new RuntimeException();
            }
            A00[0] = "jYNh2aRlntxjcST03zipQODHWrcZ3Q9N";
            if (j2 == C7963C.TIME_UNSET) {
                return null;
            }
        }
        int i3 = c39079y.A00;
        long A03 = c39079y.A03() + j2;
        long A07 = A09(i3, c39069x).A07();
        while (A07 != C7963C.TIME_UNSET && A03 >= A07) {
            int i4 = c39079y.A01;
            if (A00[1].charAt(27) == 'r') {
                String[] strArr = A00;
                strArr[7] = "IuvzXoPM3cIs3JU7ThgGmV6LQ39mYtz4";
                strArr[2] = "DGRaGmTIVAXEwTC12jYPgBDTgoVWDlIc";
                if (i3 >= i4) {
                    break;
                }
                A03 -= A07;
                i3++;
                A07 = A09(i3, c39069x).A07();
            } else {
                throw new RuntimeException();
            }
        }
        return Pair.create(Integer.valueOf(i3), Long.valueOf(A03));
    }

    public final C39069x A09(int i2, C39069x c39069x) {
        return A0A(i2, c39069x, false);
    }

    public final C39079y A0B(int i2, C39079y c39079y) {
        return A0C(i2, c39079y, false);
    }

    public final C39079y A0C(int i2, C39079y c39079y, boolean z) {
        return A0D(i2, c39079y, z, 0L);
    }

    public final boolean A0E() {
        return A01() == 0;
    }

    public final boolean A0F(int i2, C39069x c39069x, C39079y c39079y, int i3, boolean z) {
        return A03(i2, c39069x, c39079y, i3, z) == -1;
    }
}
