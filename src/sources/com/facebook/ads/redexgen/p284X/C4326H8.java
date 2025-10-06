package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.H8 */
/* loaded from: assets/audience_network.dex */
public final class C4326H8 {
    public static String[] A00 = {"QVkvGuTrNYCOXAoNAePTggpZ9p9y8rjH", "Ru98bprrD7b3UUfLrlKs", "", "dJgVNsDePsDRNqW", "8CeCwhAARX5BeZctdCHITAez339E1kKv", "TdcchyCe9I3Btqth6iKX4VQ7acLjRTHE", "dxVA2OdEqxN0v6bZFx4Cf7LzvY6ZoBAr", "aJerxmZYtdmBHI5cIDnwKt2ezc6XXR2j"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x009e: INVOKE (r3 I:com.facebook.ads.redexgen.X.Gc) STATIC call: com.facebook.ads.redexgen.X.Hx.A0W(com.facebook.ads.redexgen.X.Gc):void A[MD:(com.facebook.ads.redexgen.X.Gc):void (m)], block:B:44:0x009e */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00ae: INVOKE (r3 I:com.facebook.ads.redexgen.X.Gc) STATIC call: com.facebook.ads.redexgen.X.Hx.A0W(com.facebook.ads.redexgen.X.Gc):void A[MD:(com.facebook.ads.redexgen.X.Gc):void (m)], block:B:46:0x00ae */
    public static long A00(C4298Gg c4298Gg, long j2, long j3, InterfaceC4294Gc interfaceC4294Gc, byte[] bArr, C4365Hl c4365Hl, int i2, C4325H7 c4325h7) throws IOException, InterruptedException {
        InterfaceC4294Gc interfaceC4294Gc2;
        while (true) {
            if (c4365Hl != null) {
                c4365Hl.A01(i2);
            }
            try {
                break;
            } catch (C4364Hk unused) {
            } finally {
                C4377Hx.A0W(interfaceC4294Gc2);
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        C4298Gg c4298Gg2 = new C4298Gg(c4298Gg.A04, c4298Gg.A06, j2, (c4298Gg.A03 + j2) - c4298Gg.A01, -1L, c4298Gg.A05, c4298Gg.A00 | 2);
        long ADb = interfaceC4294Gc2.ADb(c4298Gg2);
        if (c4325h7.A01 == -1 && ADb != -1) {
            c4325h7.A01 = c4298Gg2.A01 + ADb;
        }
        long j4 = 0;
        while (true) {
            if (j4 == j3) {
                break;
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            int read = interfaceC4294Gc2.read(bArr, 0, j3 != -1 ? (int) Math.min(bArr.length, j3 - j4) : bArr.length);
            if (A00[3].length() != 15) {
                throw new RuntimeException();
            }
            A00[1] = "Mr4dmhY4u";
            if (read != -1) {
                j4 += read;
                c4325h7.A02 += read;
            } else if (c4325h7.A01 == -1) {
                c4325h7.A01 = c4298Gg2.A01 + j4;
            }
        }
        return j4;
    }

    public static String A01(Uri uri) {
        return uri.toString();
    }

    public static String A02(C4298Gg c4298Gg) {
        if (c4298Gg.A05 != null) {
            return c4298Gg.A05;
        }
        Uri uri = c4298Gg.A04;
        if (A00[0].charAt(11) != 'O') {
            throw new RuntimeException();
        }
        String[] strArr = A00;
        strArr[5] = "cu8QQJDviMrw4mI2sOy5Vu7yKrvbPHoQ";
        strArr[7] = "0ihZqD29ZbZOvC3sCo5KdBScvHoXIGQ7";
        return A01(uri);
    }

    public static void A03(C4298Gg c4298Gg, InterfaceC4320H2 interfaceC4320H2, C5178V0 c5178v0, byte[] bArr, C4365Hl c4365Hl, int i2, C4325H7 c4325h7, AtomicBoolean atomicBoolean, boolean z) throws IOException, InterruptedException {
        long start;
        C4325H7 c4325h72 = c4325h7;
        C4336HI.A01(c5178v0);
        C4336HI.A01(bArr);
        if (c4325h72 != null) {
            A04(c4298Gg, interfaceC4320H2, c4325h72);
        } else {
            c4325h72 = new C4325H7();
        }
        String A02 = A02(c4298Gg);
        long j2 = c4298Gg.A01;
        long start2 = c4298Gg.A02;
        if (start2 != -1) {
            start = c4298Gg.A02;
        } else {
            start = interfaceC4320H2.A6Q(A02);
        }
        while (true) {
            long j3 = 0;
            if (start != 0) {
                if (atomicBoolean == null || !atomicBoolean.get()) {
                    long A6B = interfaceC4320H2.A6B(A02, j2, start != -1 ? start : Long.MAX_VALUE);
                    if (A6B <= 0) {
                        long j4 = -A6B;
                        A6B = j4;
                        if (A00(c4298Gg, j2, j4, c5178v0, bArr, c4365Hl, i2, c4325h72) < A6B) {
                            if (!z || start == -1) {
                                return;
                            } else {
                                throw new EOFException();
                            }
                        }
                    }
                    j2 += A6B;
                    if (start != -1) {
                        j3 = A6B;
                    }
                    start -= j3;
                } else {
                    throw new InterruptedException();
                }
            } else {
                return;
            }
        }
    }

    public static void A04(C4298Gg c4298Gg, InterfaceC4320H2 interfaceC4320H2, C4325H7 c4325h7) {
        long left;
        String A02 = A02(c4298Gg);
        long j2 = c4298Gg.A01;
        if (c4298Gg.A02 != -1) {
            left = c4298Gg.A02;
        } else {
            left = interfaceC4320H2.A6Q(A02);
        }
        c4325h7.A01 = left;
        c4325h7.A00 = 0L;
        c4325h7.A02 = 0L;
        while (left != 0) {
            long A6B = interfaceC4320H2.A6B(A02, j2, left != -1 ? left : Long.MAX_VALUE);
            if (A6B > 0) {
                c4325h7.A00 += A6B;
            } else {
                A6B = -A6B;
                if (A6B == Long.MAX_VALUE) {
                    return;
                }
            }
            j2 += A6B;
            if (left == -1) {
                A6B = 0;
            }
            left -= A6B;
        }
    }

    public static void A05(InterfaceC4320H2 interfaceC4320H2, String str) {
        Iterator<C4324H6> it = interfaceC4320H2.A6C(str).iterator();
        while (it.hasNext()) {
            try {
                interfaceC4320H2.AEZ(it.next());
            } catch (C4318H0 unused) {
            }
        }
    }
}
