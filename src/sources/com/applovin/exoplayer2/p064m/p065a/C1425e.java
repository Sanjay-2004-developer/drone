package com.applovin.exoplayer2.p064m.p065a;

import com.applovin.exoplayer2.p063l.C1383a;

/* renamed from: com.applovin.exoplayer2.m.a.e */
/* loaded from: classes.dex */
final class C1425e {
    public final a afx;
    public final a afy;
    public final boolean afz;

    /* renamed from: dJ */
    public final int f5125dJ;

    /* renamed from: fT */
    public static C1425e m6145fT(int i2) {
        return m6144a(50.0f, 36, 72, 180.0f, 360.0f, i2);
    }

    /* renamed from: a */
    public static C1425e m6144a(float f2, int i2, int i3, float f3, float f4, int i4) {
        int i5;
        float f5;
        int i6;
        int i7;
        int i8;
        float[] fArr;
        int i9 = i2;
        int i10 = i3;
        C1383a.checkArgument(f2 > 0.0f);
        C1383a.checkArgument(i9 >= 1);
        C1383a.checkArgument(i10 >= 1);
        C1383a.checkArgument(f3 > 0.0f && f3 <= 180.0f);
        C1383a.checkArgument(f4 > 0.0f && f4 <= 360.0f);
        float radians = (float) Math.toRadians(f3);
        float radians2 = (float) Math.toRadians(f4);
        float f6 = radians / i9;
        float f7 = radians2 / i10;
        int i11 = i10 + 1;
        int i12 = ((i11 * 2) + 2) * i9;
        float[] fArr2 = new float[i12 * 3];
        float[] fArr3 = new float[i12 * 2];
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < i9) {
            float f8 = radians / 2.0f;
            float f9 = (i13 * f6) - f8;
            int i16 = i13 + 1;
            float f10 = (i16 * f6) - f8;
            int i17 = 0;
            while (i17 < i11) {
                float f11 = f9;
                int i18 = i16;
                int i19 = 0;
                int i20 = 2;
                while (i19 < i20) {
                    if (i19 == 0) {
                        f5 = f11;
                        i5 = i11;
                    } else {
                        i5 = i11;
                        f5 = f10;
                    }
                    float f12 = i17 * f7;
                    float f13 = f7;
                    int i21 = i14 + 1;
                    int i22 = i17;
                    double d2 = f2;
                    float f14 = f6;
                    double d3 = (f12 + 3.1415927f) - (radians2 / 2.0f);
                    int i23 = i19;
                    double d4 = f5;
                    float[] fArr4 = fArr3;
                    float f15 = f10;
                    fArr2[i14] = -((float) (Math.sin(d3) * d2 * Math.cos(d4)));
                    int i24 = i21 + 1;
                    int i25 = i13;
                    fArr2[i21] = (float) (d2 * Math.sin(d4));
                    int i26 = i24 + 1;
                    fArr2[i24] = (float) (d2 * Math.cos(d3) * Math.cos(d4));
                    int i27 = i15 + 1;
                    fArr4[i15] = f12 / radians2;
                    int i28 = i27 + 1;
                    fArr4[i27] = ((i25 + i23) * f14) / radians;
                    if (i22 == 0 && i23 == 0) {
                        i6 = i3;
                        i7 = i22;
                        i8 = i23;
                    } else {
                        i6 = i3;
                        i7 = i22;
                        i8 = i23;
                        if (i7 != i6 || i8 != 1) {
                            fArr = fArr4;
                            i15 = i28;
                            i14 = i26;
                            int i29 = i8 + 1;
                            fArr3 = fArr;
                            i13 = i25;
                            i11 = i5;
                            f7 = f13;
                            f6 = f14;
                            f10 = f15;
                            i20 = 2;
                            i10 = i6;
                            i17 = i7;
                            i19 = i29;
                        }
                    }
                    System.arraycopy(fArr2, i26 - 3, fArr2, i26, 3);
                    i26 += 3;
                    fArr = fArr4;
                    System.arraycopy(fArr, i28 - 2, fArr, i28, 2);
                    i28 += 2;
                    i15 = i28;
                    i14 = i26;
                    int i292 = i8 + 1;
                    fArr3 = fArr;
                    i13 = i25;
                    i11 = i5;
                    f7 = f13;
                    f6 = f14;
                    f10 = f15;
                    i20 = 2;
                    i10 = i6;
                    i17 = i7;
                    i19 = i292;
                }
                int i30 = i17;
                int i31 = i10;
                int i32 = i30 + 1;
                f9 = f11;
                i16 = i18;
                i11 = i11;
                f7 = f7;
                f10 = f10;
                i10 = i31;
                i17 = i32;
            }
            i9 = i2;
            i13 = i16;
        }
        return new C1425e(new a(new b(0, fArr2, fArr3, 1)), i4);
    }

    public C1425e(a aVar, int i2) {
        this(aVar, aVar, i2);
    }

    public C1425e(a aVar, a aVar2, int i2) {
        this.afx = aVar;
        this.afy = aVar2;
        this.f5125dJ = i2;
        this.afz = aVar == aVar2;
    }

    /* renamed from: com.applovin.exoplayer2.m.a.e$b */
    public static final class b {
        public final int afB;
        public final float[] afC;
        public final float[] afD;

        /* renamed from: rm */
        public final int f5126rm;

        public b(int i2, float[] fArr, float[] fArr2, int i3) {
            this.afB = i2;
            C1383a.checkArgument(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.afC = fArr;
            this.afD = fArr2;
            this.f5126rm = i3;
        }
    }

    /* renamed from: com.applovin.exoplayer2.m.a.e$a */
    public static final class a {
        private final b[] afA;

        public a(b... bVarArr) {
            this.afA = bVarArr;
        }

        /* renamed from: qK */
        public int m6147qK() {
            return this.afA.length;
        }

        /* renamed from: fU */
        public b m6146fU(int i2) {
            return this.afA[i2];
        }
    }
}
