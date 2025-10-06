package com.applovin.exoplayer2.p048h;

import java.util.Arrays;
import java.util.Random;

/* renamed from: com.applovin.exoplayer2.h.z */
/* loaded from: classes.dex */
public interface InterfaceC1287z {
    /* renamed from: E */
    InterfaceC1287z mo5133E(int i2, int i3);

    /* renamed from: F */
    InterfaceC1287z mo5134F(int i2, int i3);

    /* renamed from: dV */
    int mo5135dV(int i2);

    /* renamed from: dW */
    int mo5136dW(int i2);

    /* renamed from: lG */
    int mo5137lG();

    /* renamed from: lH */
    int mo5138lH();

    /* renamed from: lI */
    int mo5139lI();

    /* renamed from: lJ */
    InterfaceC1287z mo5140lJ();

    /* renamed from: com.applovin.exoplayer2.h.z$a */
    public static class a implements InterfaceC1287z {

        /* renamed from: Ns */
        private final Random f4348Ns;

        /* renamed from: Nt */
        private final int[] f4349Nt;

        /* renamed from: Nu */
        private final int[] f4350Nu;

        public a(int i2) {
            this(i2, new Random());
        }

        private a(int i2, Random random) {
            this(m5141a(i2, random), random);
        }

        private a(int[] iArr, Random random) {
            this.f4349Nt = iArr;
            this.f4348Ns = random;
            this.f4350Nu = new int[iArr.length];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                this.f4350Nu[iArr[i2]] = i2;
            }
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1287z
        /* renamed from: lG */
        public int mo5137lG() {
            return this.f4349Nt.length;
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1287z
        /* renamed from: dV */
        public int mo5135dV(int i2) {
            int i3 = this.f4350Nu[i2] + 1;
            int[] iArr = this.f4349Nt;
            if (i3 < iArr.length) {
                return iArr[i3];
            }
            return -1;
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1287z
        /* renamed from: dW */
        public int mo5136dW(int i2) {
            int i3 = this.f4350Nu[i2] - 1;
            if (i3 >= 0) {
                return this.f4349Nt[i3];
            }
            return -1;
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1287z
        /* renamed from: lH */
        public int mo5138lH() {
            int[] iArr = this.f4349Nt;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1287z
        /* renamed from: lI */
        public int mo5139lI() {
            int[] iArr = this.f4349Nt;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1287z
        /* renamed from: E */
        public InterfaceC1287z mo5133E(int i2, int i3) {
            int[] iArr = new int[i3];
            int[] iArr2 = new int[i3];
            int i4 = 0;
            int i5 = 0;
            while (i5 < i3) {
                iArr[i5] = this.f4348Ns.nextInt(this.f4349Nt.length + 1);
                int i6 = i5 + 1;
                int nextInt = this.f4348Ns.nextInt(i6);
                iArr2[i5] = iArr2[nextInt];
                iArr2[nextInt] = i5 + i2;
                i5 = i6;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f4349Nt.length + i3];
            int i7 = 0;
            int i8 = 0;
            while (true) {
                int[] iArr4 = this.f4349Nt;
                if (i4 < iArr4.length + i3) {
                    if (i7 < i3 && i8 == iArr[i7]) {
                        iArr3[i4] = iArr2[i7];
                        i7++;
                    } else {
                        int i9 = i8 + 1;
                        int i10 = iArr4[i8];
                        iArr3[i4] = i10;
                        if (i10 >= i2) {
                            iArr3[i4] = i10 + i3;
                        }
                        i8 = i9;
                    }
                    i4++;
                } else {
                    return new a(iArr3, new Random(this.f4348Ns.nextLong()));
                }
            }
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1287z
        /* renamed from: F */
        public InterfaceC1287z mo5134F(int i2, int i3) {
            int i4 = i3 - i2;
            int[] iArr = new int[this.f4349Nt.length - i4];
            int i5 = 0;
            int i6 = 0;
            while (true) {
                int[] iArr2 = this.f4349Nt;
                if (i5 < iArr2.length) {
                    int i7 = iArr2[i5];
                    if (i7 < i2 || i7 >= i3) {
                        int i8 = i5 - i6;
                        if (i7 >= i2) {
                            i7 -= i4;
                        }
                        iArr[i8] = i7;
                    } else {
                        i6++;
                    }
                    i5++;
                } else {
                    return new a(iArr, new Random(this.f4348Ns.nextLong()));
                }
            }
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1287z
        /* renamed from: lJ */
        public InterfaceC1287z mo5140lJ() {
            return new a(0, new Random(this.f4348Ns.nextLong()));
        }

        /* renamed from: a */
        private static int[] m5141a(int i2, Random random) {
            int[] iArr = new int[i2];
            int i3 = 0;
            while (i3 < i2) {
                int i4 = i3 + 1;
                int nextInt = random.nextInt(i4);
                iArr[i3] = iArr[nextInt];
                iArr[nextInt] = i3;
                i3 = i4;
            }
            return iArr;
        }
    }
}
