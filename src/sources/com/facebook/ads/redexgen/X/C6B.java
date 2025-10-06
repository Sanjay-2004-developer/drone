package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.6B, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C6B {
    public static C6C A00;
    public static boolean A01;
    public static byte[] A02;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 25);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-24, -21, -12, -23, -18, -13, -25, -8, -15};
    }

    static {
        A02();
        A01 = false;
        A00 = null;
    }

    public static void A01() {
        synchronized (C6B.class) {
            if (A00 == null) {
                return;
            }
            C05687y c05687y = new C05687y(A00.AEe());
            c05687y.A03(1);
            Y9 A002 = C7R.A00();
            if (A002 != null) {
                A002.A07().A9M(A00(0, 9, 109), 3401, c05687y);
            }
            A00.reset();
        }
    }

    public static void A03(final long j2) {
        if (j2 > 0) {
            A00 = new YJ();
            new Thread(j2) { // from class: com.facebook.ads.redexgen.X.6D
                public final long A00;

                {
                    this.A00 = j2;
                    start();
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    if (K0.A02(this)) {
                        return;
                    }
                    while (true) {
                        try {
                            try {
                                Thread.sleep(this.A00);
                            } catch (Throwable th) {
                                K0.A00(th, this);
                                return;
                            }
                        } catch (InterruptedException unused) {
                        }
                        C6B.A01();
                    }
                }
            };
        }
    }
}
