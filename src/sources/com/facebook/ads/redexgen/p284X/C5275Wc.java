package com.facebook.ads.redexgen.p284X;

import android.support.v4.media.session.PlaybackStateCompat;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Wc */
/* loaded from: assets/audience_network.dex */
public final class C5275Wc implements InterfaceC4003Ba, InterfaceC4012Bj {
    public static byte[] A0J;
    public static String[] A0K = {"NMENm2VVY4CjFU7qkzTmTxviYk7AnS7Z", "JBVFfjWytxpjUnZZ6lInsU7tzfFzOPaX", "YaevPinMBRqhVFzNm59vwI8bFO4cI8AD", "52TqclTutshaaFkrwJ4nyJTeA2xWvRpu", "JGseDZtum4mqdbq3nSxMUnsGXrSMUYmk", "xuKwDkc3QqvJvTm3i1k9vAbPWWVSjov2", "2GdyUNwnHd6eSNq3THJOdF5Wjs3u7UdX", "VVA8bJ0ju0kVaqoWpNH4VPWsYewebzZE"};
    public static final InterfaceC4006Bd A0L;
    public static final int A0M;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public InterfaceC4005Bc A09;
    public C4361Hh A0A;
    public boolean A0B;
    public C4038CG[] A0C;
    public long[][] A0D;
    public final int A0E;
    public final C4361Hh A0F;
    public final C4361Hh A0G;
    public final C4361Hh A0H;
    public final ArrayDeque<C5283Wk> A0I;

    public static String A04(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0J, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 32);
        }
        return new String(copyOfRange);
    }

    public static void A07() {
        A0J = new byte[]{107, 94, 69, 71, 10, 89, 67, 80, 79, 10, 70, 79, 89, 89, 10, 94, 66, 75, 68, 10, 66, 79, 75, 78, 79, 88, 10, 70, 79, 68, 77, 94, 66, 10, 2, 95, 68, 89, 95, 90, 90, 69, 88, 94, 79, 78, 3, 4, 104, 109, 57, 57};
    }

    static {
        A07();
        A0L = new C5276Wd();
        A0M = C4377Hx.A08(A04(48, 4, 57));
    }

    public C5275Wc() {
        this(0);
    }

    public C5275Wc(int i2) {
        this.A0E = i2;
        this.A0F = new C4361Hh(16);
        this.A0I = new ArrayDeque<>();
        this.A0H = new C4361Hh(C4357Hd.A03);
        this.A0G = new C4361Hh(4);
        this.A06 = -1;
    }

    private int A00(long j2) {
        long sampleAccumulatedBytes = Long.MAX_VALUE;
        int i2 = 1;
        int i3 = -1;
        long j3 = Long.MAX_VALUE;
        long j4 = Long.MAX_VALUE;
        int trackIndex = 1;
        int minAccumulatedBytesTrackIndex = -1;
        int i4 = 0;
        while (true) {
            C4038CG[] c4038cgArr = this.A0C;
            if (i4 >= c4038cgArr.length) {
                if (j4 == Long.MAX_VALUE || trackIndex == 0) {
                    return i3;
                }
                long preferredSkipAmount = 10485760 + j4;
                if (j3 < preferredSkipAmount) {
                    return i3;
                }
                return minAccumulatedBytesTrackIndex;
            }
            C4038CG c4038cg = c4038cgArr[i4];
            int i5 = c4038cg.A00;
            if (i5 != c4038cg.A03.A01) {
                long j5 = c4038cg.A03.A06[i5];
                String[] strArr = A0K;
                if (strArr[2].charAt(0) == strArr[4].charAt(0)) {
                    throw new RuntimeException();
                }
                A0K[7] = "SNUxNBsUQVazn7VwiZNUPsjETt3vlrb9";
                long j6 = this.A0D[i4][i5];
                long j7 = j5 - j2;
                int i6 = (j7 < 0 || j7 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) ? 1 : 0;
                if ((i6 == 0 && i2 != 0) || (i6 == i2 && j7 < sampleAccumulatedBytes)) {
                    i2 = i6;
                    sampleAccumulatedBytes = j7;
                    i3 = i4;
                    j3 = j6;
                }
                if (j6 < j4) {
                    j4 = j6;
                    trackIndex = i6;
                    minAccumulatedBytesTrackIndex = i4;
                }
            }
            i4++;
        }
    }

    private int A01(InterfaceC4004Bb interfaceC4004Bb, C4010Bh c4010Bh) throws IOException, InterruptedException {
        int i2;
        long A7a = interfaceC4004Bb.A7a();
        if (this.A06 == -1) {
            int A00 = A00(A7a);
            this.A06 = A00;
            if (A00 == -1) {
                return -1;
            }
        }
        C4038CG c4038cg = this.A0C[this.A06];
        InterfaceC4015Bm trackOutput = c4038cg.A01;
        int i3 = c4038cg.A00;
        long j2 = c4038cg.A03.A06[i3];
        int i4 = c4038cg.A03.A05[i3];
        long j3 = (j2 - A7a) + this.A04;
        if (j3 < 0 || j3 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            c4010Bh.A00 = j2;
            return 1;
        }
        if (c4038cg.A02.A02 == 1) {
            j3 += 8;
            i4 -= 8;
        }
        interfaceC4004Bb.AFe((int) j3);
        int sampleSize = c4038cg.A02.A01;
        String[] strArr = A0K;
        if (strArr[5].charAt(6) == strArr[3].charAt(6)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0K;
        strArr2[2] = "Kr0RNkXRcq3MKFcdyeDViEL730qvS1Or";
        strArr2[4] = "dsHpYadjIesMKkl8nKWo5Xy2zI1EHMvq";
        if (sampleSize != 0) {
            byte[] bArr = this.A0G.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int nalUnitLengthFieldLength = c4038cg.A02.A01;
            int i5 = 4 - c4038cg.A02.A01;
            while (this.A04 < i4) {
                int i6 = this.A05;
                if (i6 == 0) {
                    interfaceC4004Bb.readFully(this.A0G.A00, i5, nalUnitLengthFieldLength);
                    this.A0G.A0Y(0);
                    this.A05 = this.A0G.A0H();
                    this.A0H.A0Y(0);
                    trackOutput.AEr(this.A0H, 4);
                    this.A04 += 4;
                    i4 += i5;
                } else {
                    int AEq = trackOutput.AEq(interfaceC4004Bb, i6, false);
                    this.A04 += AEq;
                    this.A05 -= AEq;
                }
            }
            i2 = 0;
        } else {
            while (true) {
                int i7 = this.A04;
                if (i7 >= i4) {
                    break;
                }
                int AEq2 = trackOutput.AEq(interfaceC4004Bb, i4 - i7, false);
                this.A04 += AEq2;
                this.A05 -= AEq2;
            }
            i2 = 0;
        }
        long[] jArr = c4038cg.A03.A07;
        String[] strArr3 = A0K;
        if (strArr3[0].charAt(11) != strArr3[1].charAt(11)) {
            A0K[6] = "rOKgrdqhHdXOkXubOIefZGVtdh7cvyNY";
            trackOutput.AEs(jArr[i3], c4038cg.A03.A04[i3], i4, 0, null);
            c4038cg.A00 += 0;
            this.A06 = -1;
            this.A04 = i2;
            this.A05 = i2;
            return i2;
        }
        A0K[6] = "wHchi0wLq1ErSeSpKTFcZRDvkUCQV0RS";
        trackOutput.AEs(jArr[i3], c4038cg.A03.A04[i3], i4, 0, null);
        c4038cg.A00++;
        this.A06 = -1;
        this.A04 = i2;
        this.A05 = i2;
        return i2;
    }

    public static int A02(C4045CP c4045cp, long j2) {
        int A00 = c4045cp.A00(j2);
        if (A00 == -1) {
            return c4045cp.A01(j2);
        }
        return A00;
    }

    public static long A03(C4045CP c4045cp, long j2, long j3) {
        int A02 = A02(c4045cp, j2);
        if (A02 == -1) {
            return j3;
        }
        long min = Math.min(c4045cp.A06[A02], j3);
        if (A0K[6].charAt(20) == 'b') {
            throw new RuntimeException();
        }
        String[] strArr = A0K;
        strArr[5] = "p3vbyKglgBhvg6ga7RihuDYjPakbSwaT";
        strArr[3] = "aiiDKqFmbgCXZZv8uVJN0mXFbRvDRlE6";
        return min;
    }

    private ArrayList<C4045CP> A05(C5283Wk c5283Wk, C4007Be c4007Be, boolean z) throws C38869d {
        C4042CM A0C;
        ArrayList<C4045CP> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < c5283Wk.A01.size(); i2++) {
            C5283Wk c5283Wk2 = c5283Wk.A01.get(i2);
            int i3 = ((AbstractC4025C1) c5283Wk2).A00;
            if (i3 == AbstractC4025C1.A1M && (A0C = C4030C6.A0C(c5283Wk2, c5283Wk.A07(AbstractC4025C1.A0o), C7963C.TIME_UNSET, null, z, this.A0B)) != null) {
                C4045CP A0E = C4030C6.A0E(A0C, c5283Wk2.A06(AbstractC4025C1.A0e).A06(AbstractC4025C1.A0i).A06(AbstractC4025C1.A17), c4007Be);
                if (A0E.A01 != 0) {
                    arrayList.add(A0E);
                }
            }
        }
        return arrayList;
    }

    private void A06() {
        this.A03 = 0;
        this.A00 = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (r5.A03 == 2) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        A06();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A08(long r6) throws com.facebook.ads.redexgen.p284X.C38869d {
        /*
            r5 = this;
        L0:
            java.util.ArrayDeque<com.facebook.ads.redexgen.X.Wk> r0 = r5.A0I
            boolean r4 = r0.isEmpty()
            r3 = 2
            java.lang.String[] r1 = com.facebook.ads.redexgen.p284X.C5275Wc.A0K
            r0 = 7
            r1 = r1[r0]
            r0 = 14
            char r1 = r1.charAt(r0)
            r0 = 114(0x72, float:1.6E-43)
            if (r1 == r0) goto L67
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5275Wc.A0K
            java.lang.String r1 = "xKK31fned0mjTVppOAxzoNj9viNrlryO"
            r0 = 0
            r2[r0] = r1
            java.lang.String r1 = "3HkC7zoZl6jjTlZPcBHC3lXiUTtQlSXh"
            r0 = 1
            r2[r0] = r1
            if (r4 != 0) goto L5f
            java.util.ArrayDeque<com.facebook.ads.redexgen.X.Wk> r0 = r5.A0I
            java.lang.Object r0 = r0.peek()
            com.facebook.ads.redexgen.X.Wk r0 = (com.facebook.ads.redexgen.p284X.C5283Wk) r0
            long r1 = r0.A00
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L5f
            java.util.ArrayDeque<com.facebook.ads.redexgen.X.Wk> r0 = r5.A0I
            java.lang.Object r2 = r0.pop()
            com.facebook.ads.redexgen.X.Wk r2 = (com.facebook.ads.redexgen.p284X.C5283Wk) r2
            int r1 = r2.A00
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A0k
            if (r1 != r0) goto L4b
            r5.A0A(r2)
            java.util.ArrayDeque<com.facebook.ads.redexgen.X.Wk> r0 = r5.A0I
            r0.clear()
            r5.A03 = r3
            goto L0
        L4b:
            java.util.ArrayDeque<com.facebook.ads.redexgen.X.Wk> r0 = r5.A0I
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L0
            java.util.ArrayDeque<com.facebook.ads.redexgen.X.Wk> r0 = r5.A0I
            java.lang.Object r0 = r0.peek()
            com.facebook.ads.redexgen.X.Wk r0 = (com.facebook.ads.redexgen.p284X.C5283Wk) r0
            r0.A08(r2)
            goto L0
        L5f:
            int r0 = r5.A03
            if (r0 == r3) goto L66
            r5.A06()
        L66:
            return
        L67:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5275Wc.A08(long):void");
    }

    private void A09(long j2) {
        for (C4038CG c4038cg : this.A0C) {
            C4045CP c4045cp = c4038cg.A03;
            int A00 = c4045cp.A00(j2);
            if (A00 == -1) {
                A00 = c4045cp.A01(j2);
            }
            c4038cg.A00 = A00;
            if (A0K[6].charAt(20) == 'b') {
                throw new RuntimeException();
            }
            String[] strArr = A0K;
            strArr[5] = "MNnvCsSYuz9FkO9KQczdYnABN7zTLwyu";
            strArr[3] = "oflUn1lXrJVPIzwz3GYNJmaWxDOTuoWv";
        }
    }

    private void A0A(C5283Wk c5283Wk) throws C38869d {
        ArrayList<C4045CP> A05;
        int trackCount = -1;
        long j2 = C7963C.TIME_UNSET;
        ArrayList arrayList = new ArrayList();
        Metadata metadata = null;
        C4007Be c4007Be = new C4007Be();
        C5282Wj A07 = c5283Wk.A07(AbstractC4025C1.A1Q);
        if (A07 != null && (metadata = C4030C6.A0F(A07, this.A0B)) != null) {
            c4007Be.A05(metadata);
        }
        try {
            A05 = A05(c5283Wk, c4007Be, (this.A0E & 1) != 0);
        } catch (C5279Wg unused) {
            c4007Be = new C4007Be();
            A05 = A05(c5283Wk, c4007Be, true);
        }
        int size = A05.size();
        for (int i2 = 0; i2 < size; i2++) {
            C4045CP c4045cp = A05.get(i2);
            C4042CM c4042cm = c4045cp.A03;
            C4038CG c4038cg = new C4038CG(c4042cm, c4045cp, this.A09.AFx(i2, c4042cm.A03));
            Format A0F = c4042cm.A07.A0F(c4045cp.A00 + 30);
            if (c4042cm.A03 == 1) {
                if (c4007Be.A03()) {
                    A0F = A0F.A0G(c4007Be.A00, c4007Be.A01);
                }
                if (metadata != null) {
                    A0F = A0F.A0J(metadata);
                }
            }
            c4038cg.A01.A5j(A0F);
            j2 = Math.max(j2, c4042cm.A04 != C7963C.TIME_UNSET ? c4042cm.A04 : c4045cp.A02);
            if (c4042cm.A03 == 2 && trackCount == -1) {
                trackCount = arrayList.size();
            }
            arrayList.add(c4038cg);
        }
        this.A02 = trackCount;
        this.A08 = j2;
        C4038CG[] c4038cgArr = (C4038CG[]) arrayList.toArray(new C4038CG[arrayList.size()]);
        this.A0C = c4038cgArr;
        this.A0D = A0G(c4038cgArr);
        this.A09.A5T();
        this.A09.AEx(this);
    }

    public static boolean A0B(int i2) {
        return i2 == AbstractC4025C1.A0k || i2 == AbstractC4025C1.A1M || i2 == AbstractC4025C1.A0e || i2 == AbstractC4025C1.A0i || i2 == AbstractC4025C1.A17 || i2 == AbstractC4025C1.A0O;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r4 != r3) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (r4 == com.facebook.ads.redexgen.p284X.AbstractC4025C1.A0P) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        if (r4 == com.facebook.ads.redexgen.p284X.AbstractC4025C1.A1A) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        if (r4 == com.facebook.ads.redexgen.p284X.AbstractC4025C1.A1D) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        if (r4 == com.facebook.ads.redexgen.p284X.AbstractC4025C1.A1F) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        if (r4 == com.facebook.ads.redexgen.p284X.AbstractC4025C1.A18) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        if (r4 == com.facebook.ads.redexgen.p284X.AbstractC4025C1.A0C) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        if (r4 == com.facebook.ads.redexgen.p284X.AbstractC4025C1.A1K) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0074, code lost:
    
        if (r4 == com.facebook.ads.redexgen.p284X.AbstractC4025C1.A0V) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        if (r4 != com.facebook.ads.redexgen.p284X.AbstractC4025C1.A1Q) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0085, code lost:
    
        if (r4 != r3) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean A0C(int r4) {
        /*
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A0d
            if (r4 == r0) goto L7a
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A0o
            if (r4 == r0) goto L7a
            int r3 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A0W
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5275Wc.A0K
            r0 = 2
            r1 = r2[r0]
            r0 = 4
            r2 = r2[r0]
            r0 = 0
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto L88
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5275Wc.A0K
            java.lang.String r1 = "Lbfp0NvNFR61AEm901fhAiQEZdUAojSN"
            r0 = 7
            r2[r0] = r1
            if (r4 == r3) goto L7a
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A1B
            if (r4 == r0) goto L7a
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A1E
            if (r4 == r0) goto L7a
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A1C
            if (r4 == r0) goto L7a
            int r3 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A0D
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5275Wc.A0K
            r0 = 0
            r1 = r2[r0]
            r0 = 1
            r2 = r2[r0]
            r0 = 11
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto L7e
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5275Wc.A0K
            java.lang.String r1 = "AcWpjtb96ZMDu8ZbPmw7y3S9ldwHNTMG"
            r0 = 2
            r2[r0] = r1
            java.lang.String r1 = "liNDCAzQcSMqwn5YpITrjlM20opaDBZf"
            r0 = 4
            r2[r0] = r1
            if (r4 == r3) goto L7a
        L56:
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A0P
            if (r4 == r0) goto L7a
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A1A
            if (r4 == r0) goto L7a
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A1D
            if (r4 == r0) goto L7a
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A1F
            if (r4 == r0) goto L7a
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A18
            if (r4 == r0) goto L7a
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A0C
            if (r4 == r0) goto L7a
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A1K
            if (r4 == r0) goto L7a
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A0V
            if (r4 == r0) goto L7a
            int r0 = com.facebook.ads.redexgen.p284X.AbstractC4025C1.A1Q
            if (r4 != r0) goto L7c
        L7a:
            r0 = 1
        L7b:
            return r0
        L7c:
            r0 = 0
            goto L7b
        L7e:
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5275Wc.A0K
            java.lang.String r1 = "Et4fiiNPrE1ktHaAFcacRxoSMiMckR7G"
            r0 = 6
            r2[r0] = r1
            if (r4 == r3) goto L7a
            goto L56
        L88:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5275Wc.A0C(int):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x012a, code lost:
    
        if (r2 != (-1)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x012c, code lost:
    
        r11.A07 = (r2 - r12.A7a()) + r11.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0145, code lost:
    
        if (r2 != (-1)) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A0D(com.facebook.ads.redexgen.p284X.InterfaceC4004Bb r12) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5275Wc.A0D(com.facebook.ads.redexgen.X.Bb):boolean");
    }

    private boolean A0E(InterfaceC4004Bb interfaceC4004Bb, C4010Bh c4010Bh) throws IOException, InterruptedException {
        long j2 = this.A07 - this.A00;
        long atomEndPosition = interfaceC4004Bb.A7a() + j2;
        boolean z = false;
        C4361Hh c4361Hh = this.A0A;
        if (c4361Hh != null) {
            interfaceC4004Bb.readFully(c4361Hh.A00, this.A00, (int) j2);
            if (this.A01 == AbstractC4025C1.A0V) {
                this.A0B = A0F(this.A0A);
            } else if (!this.A0I.isEmpty()) {
                this.A0I.peek().A09(new C5282Wj(this.A01, this.A0A));
            }
        } else if (j2 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            interfaceC4004Bb.AFe((int) j2);
        } else {
            long atomPayloadSize = interfaceC4004Bb.A7a();
            c4010Bh.A00 = atomPayloadSize + j2;
            z = true;
        }
        A08(atomEndPosition);
        return z && this.A03 != 2;
    }

    public static boolean A0F(C4361Hh c4361Hh) {
        int A08;
        int majorBrand;
        c4361Hh.A0Y(8);
        int A082 = c4361Hh.A08();
        int majorBrand2 = A0M;
        if (A082 == majorBrand2) {
            return true;
        }
        c4361Hh.A0Z(4);
        do {
            int A04 = c4361Hh.A04();
            String[] strArr = A0K;
            String str = strArr[0];
            String str2 = strArr[1];
            int charAt = str.charAt(11);
            int majorBrand3 = str2.charAt(11);
            if (charAt != majorBrand3) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0K;
            strArr2[5] = "HZNBHqeXKlwJLRyY4R1ZazClo3jLxgS8";
            strArr2[3] = "ULnGw1bPzwMM6OF7GcjqoSbIBNnkFp5Y";
            if (A04 > 0) {
                A08 = c4361Hh.A08();
                majorBrand = A0M;
            } else {
                return false;
            }
        } while (A08 != majorBrand);
        return true;
    }

    public static long[][] A0G(C4038CG[] c4038cgArr) {
        long[][] jArr = new long[c4038cgArr.length][];
        int[] iArr = new int[c4038cgArr.length];
        long[] jArr2 = new long[c4038cgArr.length];
        boolean[] tracksFinished = new boolean[c4038cgArr.length];
        for (int i2 = 0; i2 < c4038cgArr.length; i2++) {
            jArr[i2] = new long[c4038cgArr[i2].A03.A01];
            jArr2[i2] = c4038cgArr[i2].A03.A07[0];
        }
        long j2 = 0;
        int i3 = 0;
        while (true) {
            int length = c4038cgArr.length;
            String[] strArr = A0K;
            if (strArr[0].charAt(11) != strArr[1].charAt(11)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0K;
            strArr2[5] = "yJ2jD62HfH2jQTY3DSfm8DixkPqWTM6R";
            strArr2[3] = "ERCQlGdy7dAXpXma9fK0CLCiAFSx2az3";
            if (i3 < length) {
                long j3 = Long.MAX_VALUE;
                int minTimeTrackIndex = -1;
                for (int i4 = 0; i4 < c4038cgArr.length; i4++) {
                    if (!tracksFinished[i4]) {
                        long minTimeUs = jArr2[i4];
                        if (minTimeUs <= j3) {
                            minTimeTrackIndex = i4;
                            j3 = jArr2[i4];
                        }
                    }
                }
                int i5 = iArr[minTimeTrackIndex];
                jArr[minTimeTrackIndex][i5] = j2;
                j2 += c4038cgArr[minTimeTrackIndex].A03.A05[i5];
                int i6 = i5 + 1;
                iArr[minTimeTrackIndex] = i6;
                if (i6 < jArr[minTimeTrackIndex].length) {
                    jArr2[minTimeTrackIndex] = c4038cgArr[minTimeTrackIndex].A03.A07[i6];
                } else {
                    tracksFinished[minTimeTrackIndex] = true;
                    i3++;
                }
            } else {
                return jArr;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final long A6k() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final C4011Bi A7l(long j2) {
        long j3;
        long j4;
        int A01;
        C4038CG[] c4038cgArr = this.A0C;
        if (c4038cgArr.length == 0) {
            return new C4011Bi(C4013Bk.A03);
        }
        long j5 = C7963C.TIME_UNSET;
        long j6 = -1;
        int i2 = this.A02;
        if (i2 != -1) {
            C4045CP c4045cp = c4038cgArr[i2].A03;
            int A02 = A02(c4045cp, j2);
            if (A02 == -1) {
                return new C4011Bi(C4013Bk.A03);
            }
            j3 = c4045cp.A07[A02];
            j4 = c4045cp.A06[A02];
            if (j3 < j2 && A02 < c4045cp.A01 - 1 && (A01 = c4045cp.A01(j2)) != -1 && A01 != A02) {
                j5 = c4045cp.A07[A01];
                j6 = c4045cp.A06[A01];
            }
        } else {
            j3 = j2;
            j4 = Long.MAX_VALUE;
        }
        int secondSampleIndex = 0;
        while (true) {
            C4038CG[] c4038cgArr2 = this.A0C;
            if (secondSampleIndex >= c4038cgArr2.length) {
                break;
            }
            if (secondSampleIndex != this.A02) {
                C4045CP c4045cp2 = c4038cgArr2[secondSampleIndex].A03;
                j4 = A03(c4045cp2, j3, j4);
                if (j5 != C7963C.TIME_UNSET) {
                    j6 = A03(c4045cp2, j5, j6);
                }
            }
            secondSampleIndex++;
        }
        C4013Bk c4013Bk = new C4013Bk(j3, j4);
        if (j5 == C7963C.TIME_UNSET) {
            return new C4011Bi(c4013Bk);
        }
        return new C4011Bi(c4013Bk, new C4013Bk(j5, j6));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final void A8e(InterfaceC4005Bc interfaceC4005Bc) {
        this.A09 = interfaceC4005Bc;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final boolean A95() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final int AE9(InterfaceC4004Bb interfaceC4004Bb, C4010Bh c4010Bh) throws IOException, InterruptedException {
        while (true) {
            switch (this.A03) {
                case 0:
                    if (!A0D(interfaceC4004Bb)) {
                        return -1;
                    }
                    break;
                case 1:
                    if (!A0E(interfaceC4004Bb, c4010Bh)) {
                        break;
                    } else {
                        return 1;
                    }
                case 2:
                    return A01(interfaceC4004Bb, c4010Bh);
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final void AEw(long j2, long j3) {
        this.A0I.clear();
        this.A00 = 0;
        this.A06 = -1;
        this.A04 = 0;
        this.A05 = 0;
        if (j2 == 0) {
            A06();
        } else {
            if (this.A0C == null) {
                return;
            }
            A09(j3);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final boolean AFg(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        return C4041CK.A04(interfaceC4004Bb);
    }
}
