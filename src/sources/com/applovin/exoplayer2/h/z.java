package com.applovin.exoplayer2.h;

import java.util.Arrays;
import java.util.Random;

/* loaded from: classes.dex */
public interface z {
    z E(int i2, int i3);

    z F(int i2, int i3);

    int dV(int i2);

    int dW(int i2);

    int lG();

    int lH();

    int lI();

    z lJ();

    public static class a implements z {
        private final Random Ns;
        private final int[] Nt;
        private final int[] Nu;

        public a(int i2) {
            this(i2, new Random());
        }

        private a(int i2, Random random) {
            this(a(i2, random), random);
        }

        private a(int[] iArr, Random random) {
            this.Nt = iArr;
            this.Ns = random;
            this.Nu = new int[iArr.length];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                this.Nu[iArr[i2]] = i2;
            }
        }

        @Override // com.applovin.exoplayer2.h.z
        public int lG() {
            return this.Nt.length;
        }

        @Override // com.applovin.exoplayer2.h.z
        public int dV(int i2) {
            int i3 = this.Nu[i2] + 1;
            int[] iArr = this.Nt;
            if (i3 < iArr.length) {
                return iArr[i3];
            }
            return -1;
        }

        @Override // com.applovin.exoplayer2.h.z
        public int dW(int i2) {
            int i3 = this.Nu[i2] - 1;
            if (i3 >= 0) {
                return this.Nt[i3];
            }
            return -1;
        }

        @Override // com.applovin.exoplayer2.h.z
        public int lH() {
            int[] iArr = this.Nt;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // com.applovin.exoplayer2.h.z
        public int lI() {
            int[] iArr = this.Nt;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.applovin.exoplayer2.h.z
        public z E(int i2, int i3) {
            int[] iArr = new int[i3];
            int[] iArr2 = new int[i3];
            int i4 = 0;
            int i5 = 0;
            while (i5 < i3) {
                iArr[i5] = this.Ns.nextInt(this.Nt.length + 1);
                int i6 = i5 + 1;
                int nextInt = this.Ns.nextInt(i6);
                iArr2[i5] = iArr2[nextInt];
                iArr2[nextInt] = i5 + i2;
                i5 = i6;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.Nt.length + i3];
            int i7 = 0;
            int i8 = 0;
            while (true) {
                int[] iArr4 = this.Nt;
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
                    return new a(iArr3, new Random(this.Ns.nextLong()));
                }
            }
        }

        @Override // com.applovin.exoplayer2.h.z
        public z F(int i2, int i3) {
            int i4 = i3 - i2;
            int[] iArr = new int[this.Nt.length - i4];
            int i5 = 0;
            int i6 = 0;
            while (true) {
                int[] iArr2 = this.Nt;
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
                    return new a(iArr, new Random(this.Ns.nextLong()));
                }
            }
        }

        @Override // com.applovin.exoplayer2.h.z
        public z lJ() {
            return new a(0, new Random(this.Ns.nextLong()));
        }

        private static int[] a(int i2, Random random) {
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
