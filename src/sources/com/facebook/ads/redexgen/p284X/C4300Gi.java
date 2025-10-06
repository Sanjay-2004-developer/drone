package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.facebook.ads.redexgen.X.Gi */
/* loaded from: assets/audience_network.dex */
public final class C4300Gi implements InterfaceC4943RC {
    public static boolean A04;
    public static byte[] A05;
    public static final InterfaceC4941RA A06;
    public static final String A07;
    public long A00 = 0;
    public final InterfaceC4945RE A01;
    public final InterfaceC4942RB A02;
    public final InterfaceC4948RH A03;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 53);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{Byte.MAX_VALUE, -88, -85, -100, -94, -89, -96, 89, -89, -98, -79, -83, 89, -84, -78, -89, -100, 89, -102, -83, 89, -77, -57, -40, -47, -122, -57, -39, -122, -44, -43, -122, -39, -33, -44, -55, -50, -40, -43, -44, -49, -32, -57, -38, -49, -43, -44, -122, -39, -55, -50, -53, -54, -37, -46, -53, -54, -108, -122, -78, -57, -39, -38, -122, -39, -33, -44, -55, -122, -57, -38, -122, -117, -54, -108, -122, -76, -53, -34, -38, -122, -39, -33, -44, -55, -122, -57, -38, -122, -117, -54, -108, -51, -26, -33, -33, -22, -102, -32, -23, -20, -102, -97, -34, -102, -25, -29, -26, -26, -29, -19, -88, -14, -15, -43, -8, -15, -55, -20, -15, -20, -10, -21, -24, -25};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4943RC
    public final synchronized void A5g(int i2) {
        long A4v = this.A03.A4v() + (i2 * 1000000 * (A04 ? 1 : 1000));
        long j2 = this.A00;
        if (j2 == 0 || j2 > A4v) {
            this.A00 = A4v;
            notifyAll();
        }
    }

    static {
        A02();
        A07 = C4300Gi.class.getSimpleName();
        A06 = new C4302Gk();
        A04 = false;
    }

    public C4300Gi(InterfaceC4942RB interfaceC4942RB, InterfaceC4948RH interfaceC4948RH) {
        this.A02 = interfaceC4942RB;
        this.A03 = interfaceC4948RH;
        Thread scheduler = new Thread(new RunnableC4944RD(this));
        scheduler.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A01() {
        while (true) {
            synchronized (this) {
                if (this.A00 == 0) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } else {
                    long A4v = this.A03.A4v();
                    long j2 = this.A00;
                    if (A4v < j2) {
                        int millisToSleep = (int) ((j2 - A4v) / 1000000);
                        if (millisToSleep >= 1) {
                            String.format(Locale.US, A00(92, 20, 69), Integer.valueOf(millisToSleep));
                            try {
                                long current = millisToSleep;
                                this.A03.AFf(this, current);
                            } catch (InterruptedException unused2) {
                            }
                        }
                    }
                    this.A00 = 0L;
                    this.A02.AEp();
                    long A4v2 = this.A03.A4v();
                    if (this.A01 != null) {
                        throw new NullPointerException(A00(112, 13, 78));
                    }
                    synchronized (this) {
                        if (this.A00 < A4v2) {
                            Locale locale = Locale.US;
                            String A00 = A00(21, 71, 49);
                            long current2 = this.A00;
                            String.format(locale, A00, Long.valueOf(A4v2), Long.valueOf(current2));
                            this.A00 = 0L;
                        }
                    }
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4943RC
    public final synchronized void A5h() {
        this.A00 = this.A03.A4v();
        String str = A00(0, 21, 4) + this.A00;
        notifyAll();
    }
}
