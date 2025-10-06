package com.facebook.ads.redexgen.p284X;

import androidx.core.view.InputDeviceCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.objectweb.asm.Opcodes;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.facebook.ads.redexgen.X.3A */
/* loaded from: assets/audience_network.dex */
public final class C35033A extends AbstractC3987BI {
    public static byte[] A0C;
    public static String[] A0D = {"", "UOqHcTLtEs7RiTmy1QusyMeFEB23VRO4", "RTk1kBX5PmCwF3vSKDHM5RpxSToEVllh", "JV0f3puRHBuDT0TwlUq0wFp", "x2su64Hvd39hRMCT3aa5nJ2s0reV8jFq", "Uq5EuILG8kpYquwld9Hd2RiG7wrTKtDW", "n7d5UKOeFpSokQbO2p0B5", "QmvZ7EzKQdyrN87iPZyE0qt0G2nn9i3V"};
    public static final int[] A0E;
    public static final int[] A0F;
    public static final int[] A0G;
    public static final int[] A0H;
    public static final int[] A0I;
    public static final int[] A0J;
    public static final int[] A0K;
    public byte A00;
    public byte A01;
    public int A02;
    public int A03;
    public List<C4227FV> A05;
    public List<C4227FV> A06;
    public boolean A07;
    public final int A08;
    public final int A09;
    public final C4361Hh A0A = new C4361Hh();
    public final ArrayList<C4234Fc> A0B = new ArrayList<>();
    public C4234Fc A04 = new C4234Fc(0, 4);

    public static String A04(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0C, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 55);
        }
        return new String(copyOfRange);
    }

    public static void A07() {
        byte[] bArr = {-18, -3, -3, -7, -10, -16, -18, 1, -10, -4, -5, -68, 5, -70, -6, -3, -63, -70, -16, -14, -18, -70, -61, -67, -59};
        if (A0D[3].length() == 21) {
            throw new RuntimeException();
        }
        A0D[5] = "Dii1DZOZQfkEzXA6fYCCVz7kQ8ZnR11r";
        A0C = bArr;
    }

    static {
        A07();
        A0G = new int[]{11, 1, 3, 12, 14, 5, 7, 9};
        A0F = new int[]{0, 4, 8, 12, 16, 20, 24, 28};
        A0K = new int[]{-1, -16711936, -16776961, -16711681, -65536, InputDeviceCompat.SOURCE_ANY, -65281};
        A0E = new int[]{32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
        A0H = new int[]{Opcodes.FRETURN, Opcodes.ARETURN, 189, Opcodes.ATHROW, 8482, Opcodes.IF_ICMPGE, Opcodes.IF_ICMPGT, 9834, 224, 32, 232, 226, 234, 238, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 251};
        A0I = new int[]{Opcodes.INSTANCEOF, 201, 211, 218, 220, 252, 8216, Opcodes.IF_ICMPLT, 42, 39, 8212, Opcodes.RET, 8480, 8226, 8220, 8221, 192, Opcodes.MONITORENTER, Opcodes.IFNONNULL, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, Opcodes.LOOKUPSWITCH, Opcodes.NEW};
        A0J = new int[]{Opcodes.MONITOREXIT, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, Opcodes.IF_ACMPEQ, Opcodes.IF_ICMPLE, 9474, Opcodes.MULTIANEWARRAY, 229, 216, 248, 9484, 9488, 9492, 9496};
    }

    public C35033A(String str, int i2) {
        this.A08 = A04(0, 25, 86).equals(str) ? 2 : 3;
        switch (i2) {
            case 3:
            case 4:
                this.A09 = 2;
                break;
            default:
                this.A09 = 1;
                break;
        }
        A0B(0);
        A06();
    }

    public static char A00(byte b2) {
        int index = A0E[(b2 & Byte.MAX_VALUE) - 32];
        return (char) index;
    }

    public static char A01(byte b2) {
        int index = A0I[b2 & 31];
        return (char) index;
    }

    public static char A02(byte b2) {
        int index = A0J[b2 & 31];
        return (char) index;
    }

    public static char A03(byte b2) {
        int index = A0H[b2 & 15];
        return (char) index;
    }

    private List<C4227FV> A05() {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.A0B.size(); i2++) {
            C4227FV A05 = this.A0B.get(i2).A05();
            if (A05 != null) {
                arrayList.add(A05);
            }
        }
        return arrayList;
    }

    private void A06() {
        this.A04.A09(this.A02);
        this.A0B.clear();
        this.A0B.add(this.A04);
    }

    private void A08(byte b2) {
        this.A04.A08(' ');
        int style = (b2 >> 1) & 7;
        this.A04.A0E(style, (b2 & 1) == 1);
    }

    private void A09(byte b2) {
        switch (b2) {
            case 32:
                A0B(2);
                return;
            case 33:
            case 34:
            case 35:
            case 36:
            case 40:
            default:
                int i2 = this.A02;
                if (i2 == 0) {
                    return;
                }
                switch (b2) {
                    case 33:
                        this.A04.A06();
                        return;
                    case 36:
                    default:
                        return;
                    case 44:
                        this.A05 = null;
                        if (i2 != 1 && i2 != 3) {
                            return;
                        }
                        A06();
                        return;
                    case 45:
                        if (i2 != 1 || this.A04.A0F()) {
                            return;
                        }
                        this.A04.A07();
                        return;
                    case 46:
                        A06();
                        return;
                    case 47:
                        this.A05 = A05();
                        A06();
                        return;
                }
            case 37:
                A0B(1);
                A0C(2);
                return;
            case 38:
                A0B(1);
                String[] strArr = A0D;
                if (strArr[7].charAt(23) != strArr[1].charAt(23)) {
                    A0D[3] = "7AFdC54jnBMcb1fQALYn1FmxfK";
                    A0C(3);
                    return;
                } else {
                    String[] strArr2 = A0D;
                    strArr2[6] = "j0BFBVzEby1MIwgBQMEQk";
                    strArr2[0] = "";
                    A0C(3);
                    return;
                }
            case 39:
                A0B(1);
                A0C(4);
                return;
            case 41:
                A0B(3);
                if (A0D[5].charAt(21) == 'k') {
                    throw new RuntimeException();
                }
                A0D[3] = "pIRkBqgh";
                return;
        }
    }

    private void A0A(byte b2, byte b3) {
        int i2 = A0G[b2 & 7];
        int row = b3 & 32;
        int row2 = row != 0 ? 1 : 0;
        if (row2 != 0) {
            i2++;
        }
        int row3 = this.A04.A04();
        if (i2 != row3) {
            int row4 = this.A02;
            if (row4 != 1 && !this.A04.A0F()) {
                int i3 = this.A02;
                int row5 = this.A03;
                C4234Fc c4234Fc = new C4234Fc(i3, row5);
                this.A04 = c4234Fc;
                this.A0B.add(c4234Fc);
            }
            this.A04.A0C(i2);
        }
        int cursorOrStyle = (b3 & 16) == 16 ? 1 : 0;
        int row6 = b3 & 1;
        boolean isCursor = row6 == 1;
        int row7 = b3 >> 1;
        int i4 = row7 & 7;
        C4234Fc c4234Fc2 = this.A04;
        int row8 = cursorOrStyle != 0 ? 8 : i4;
        c4234Fc2.A0E(row8, isCursor);
        if (cursorOrStyle != 0) {
            C4234Fc c4234Fc3 = this.A04;
            int row9 = A0F[i4];
            c4234Fc3.A0B(row9);
        }
    }

    private void A0B(int i2) {
        if (this.A02 == i2) {
            return;
        }
        int i3 = this.A02;
        this.A02 = i2;
        A06();
        String[] strArr = A0D;
        String str = strArr[6];
        String str2 = strArr[0];
        int length = str.length();
        int oldCaptionMode = str2.length();
        if (length == oldCaptionMode) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0D;
        strArr2[7] = "ABJBOr9tpuOfw3WTn1dkaeDCVhgUjFFd";
        strArr2[1] = "d4G6TzBMILcpXDpqIyaB8VlXWHVbvB7r";
        if (i3 == 3 || i2 == 1 || i2 == 0) {
            this.A05 = null;
        }
    }

    private void A0C(int i2) {
        this.A03 = i2;
        this.A04.A0A(i2);
    }

    public static boolean A0D(byte b2) {
        return (b2 & 240) == 16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007b, code lost:
    
        if (r3 != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        A09(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008d, code lost:
    
        if (r3 != false) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A0E(byte r6, byte r7) {
        /*
            r5 = this;
            boolean r4 = A0D(r6)
            if (r4 == 0) goto L3c
            boolean r0 = r5.A07
            r3 = 1
            if (r0 == 0) goto L36
            byte r0 = r5.A00
            if (r0 != r6) goto L36
            byte r0 = r5.A01
            if (r0 != r7) goto L36
            r0 = 0
            r5.A07 = r0
            java.lang.String[] r1 = com.facebook.ads.redexgen.p284X.C35033A.A0D
            r0 = 3
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 21
            if (r1 == r0) goto L30
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C35033A.A0D
            java.lang.String r1 = "tLHt8UhnxX3deh7O9w8vVVmAo0sQxALm"
            r0 = 7
            r2[r0] = r1
            java.lang.String r1 = "EbP4Ke60ENtBy2kbmKo88ltRhFojrrj9"
            r0 = 1
            r2[r0] = r1
            return r3
        L30:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L36:
            r5.A07 = r3
            r5.A00 = r6
            r5.A01 = r7
        L3c:
            boolean r0 = A0F(r6, r7)
            if (r0 == 0) goto L46
            r5.A08(r7)
        L45:
            return r4
        L46:
            boolean r0 = A0H(r6, r7)
            if (r0 == 0) goto L50
            r5.A0A(r6, r7)
            goto L45
        L50:
            boolean r0 = A0I(r6, r7)
            if (r0 == 0) goto L5e
            com.facebook.ads.redexgen.X.Fc r1 = r5.A04
            int r0 = r7 + (-32)
            r1.A0D(r0)
            goto L45
        L5e:
            boolean r3 = A0G(r6, r7)
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C35033A.A0D
            r0 = 6
            r1 = r2[r0]
            r0 = 0
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L81
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C35033A.A0D
            java.lang.String r1 = "swbvKOmcGgaLmVTPPwnrE4ARixZyKCFo"
            r0 = 5
            r2[r0] = r1
            if (r3 == 0) goto L45
        L7d:
            r5.A09(r7)
            goto L45
        L81:
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C35033A.A0D
            java.lang.String r1 = "bB00fVvIMETGp28QmAgSrtQi1elcPeSe"
            r0 = 7
            r2[r0] = r1
            java.lang.String r1 = "LRx4WR8VImivhrBFvPxZGhVFm5yp8QMB"
            r0 = 1
            r2[r0] = r1
            if (r3 == 0) goto L45
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C35033A.A0E(byte, byte):boolean");
    }

    public static boolean A0F(byte b2, byte b3) {
        return (b2 & 247) == 17 && (b3 & 240) == 32;
    }

    public static boolean A0G(byte b2, byte b3) {
        return (b2 & 247) == 20 && (b3 & 240) == 32;
    }

    public static boolean A0H(byte b2, byte b3) {
        return (b2 & 240) == 16 && (b3 & 192) == 64;
    }

    public static boolean A0I(byte b2, byte b3) {
        return (b2 & 247) == 23 && b3 >= 33 && b3 <= 35;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC3987BI
    /* renamed from: A0L */
    public final /* bridge */ /* synthetic */ C3993BO A50() throws C4229FX {
        return super.A50();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC3987BI
    /* renamed from: A0M */
    public final /* bridge */ /* synthetic */ AbstractC3992BN A51() throws C4229FX {
        return super.A51();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC3987BI
    public final C5213VZ A0N() {
        List<C4227FV> list = this.A05;
        this.A06 = list;
        return new C5213VZ(list);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC3987BI
    /* renamed from: A0O */
    public final /* bridge */ /* synthetic */ void AE8(C3993BO c3993bo) throws C4229FX {
        super.AE8(c3993bo);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC3987BI
    public final void A0P(C3993BO c3993bo) {
        int i2;
        this.A0A.A0b(c3993bo.A01.array(), c3993bo.A01.limit());
        boolean z = false;
        boolean z2 = false;
        while (true) {
            int A04 = this.A0A.A04();
            int i3 = this.A08;
            if (A04 >= i3) {
                byte ccData2 = i3 == 2 ? (byte) -4 : (byte) this.A0A.A0E();
                byte ccData1 = (byte) (this.A0A.A0E() & 127);
                byte ccDataHeader = (byte) (this.A0A.A0E() & 127);
                if ((ccData2 & 6) == 4 && ((i2 = this.A09) != 1 || (ccData2 & 1) == 0)) {
                    if (i2 != 2 || (ccData2 & 1) == 1) {
                        if (ccData1 != 0 || ccDataHeader != 0) {
                            z = true;
                            if ((ccData1 & 247) == 17) {
                                int i4 = ccDataHeader & 240;
                                if (A0D[3].length() == 21) {
                                    break;
                                }
                                A0D[5] = "eaZSvvtKQ377g5qz65V0guECH3aHDc35";
                                if (i4 == 48) {
                                    this.A04.A08(A03(ccDataHeader));
                                }
                            }
                            if ((ccData1 & 246) == 18 && (ccDataHeader & 224) == 32) {
                                C4234Fc c4234Fc = this.A04;
                                if (A0D[3].length() == 21) {
                                    break;
                                }
                                String[] strArr = A0D;
                                strArr[6] = "seUeLqtTdSBoap5Vmsj4c";
                                strArr[0] = "";
                                c4234Fc.A06();
                                if ((ccData1 & 1) == 0) {
                                    this.A04.A08(A01(ccDataHeader));
                                } else {
                                    this.A04.A08(A02(ccDataHeader));
                                }
                            } else if ((ccData1 & 224) == 0) {
                                z2 = A0E(ccData1, ccDataHeader);
                            } else {
                                this.A04.A08(A00(ccData1));
                                if ((ccDataHeader & 224) != 0) {
                                    this.A04.A08(A00(ccDataHeader));
                                }
                            }
                        }
                    }
                }
            } else {
                if (z) {
                    if (!z2) {
                        this.A07 = false;
                    }
                    int i5 = this.A02;
                    if (i5 == 1 || i5 == 3) {
                        this.A05 = A05();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC3987BI
    public final boolean A0R() {
        return this.A05 != this.A06;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC3987BI, com.facebook.ads.redexgen.p284X.InterfaceC3964At
    public final void AEO() {
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC3987BI, com.facebook.ads.redexgen.p284X.InterfaceC5216Vc
    public final /* bridge */ /* synthetic */ void AFQ(long j2) {
        super.AFQ(j2);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC3987BI, com.facebook.ads.redexgen.p284X.InterfaceC3964At
    public final void flush() {
        super.flush();
        this.A05 = null;
        this.A06 = null;
        A0B(0);
        A0C(4);
        A06();
        this.A07 = false;
        this.A00 = (byte) 0;
        this.A01 = (byte) 0;
    }
}
