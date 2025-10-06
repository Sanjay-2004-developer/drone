package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Ab */
/* loaded from: assets/audience_network.dex */
public final class C3946Ab extends C5434ZC {
    public static String[] A08 = {"bHvO3zM", "7z8VpEP", "iw2Y0c", "LME8njBPiXs011hhslbtp", "9K0lNzbR5X2b0vS5", "Pt0EnZUFnGQLsNks8pQcEgn0FivkNzUh", "t6anbflpJj2CGicCnIMdWTRCydsD", "D9TL9YTSSd0lWzGeUvgWfvwaUF0YdAOx"};
    public float A00;
    public int A01;
    public int A02;
    public C3953Ai A03;
    public int[] A04;
    public final C5371YA A05;
    public final C4812P5 A06;
    public final C4813P6 A07;

    public C3946Ab(C5371YA c5371ya, C4813P6 c4813p6, C4812P5 c4812p5) {
        super(c5371ya);
        this.A02 = 0;
        this.A00 = 50.0f;
        this.A05 = c5371ya;
        this.A07 = c4813p6;
        this.A06 = c4812p5;
        this.A01 = -1;
        this.A03 = new C3953Ai(this, c5371ya);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35914c
    public final void A1J(C35994k c35994k, C36064r c36064r, int i2, int widthMode) {
        int[] iArr;
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(widthMode);
        if ((mode == 1073741824 && A2A() == 1) || (mode2 == 1073741824 && A2A() == 0)) {
            super.A1J(c35994k, c36064r, i2, widthMode);
            return;
        }
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(widthMode);
        if (this.A06.A01(this.A01)) {
            iArr = this.A06.A02(this.A01);
        } else {
            iArr = new int[]{0, 0};
            if (c36064r.A03() >= 1) {
                int A0W = A0W() > 0 ? 1 : A0W();
                for (int i3 = 0; i3 < A0W; i3++) {
                    View A1q = A1q(i3);
                    if (A08[5].length() != 32) {
                        throw new RuntimeException();
                    }
                    A08[4] = "FajaHWp";
                    if (A1q == null) {
                        break;
                    }
                    this.A04 = this.A07.A00(A1q, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    if (A2A() == 0) {
                        int heightMode = iArr[0];
                        int[] iArr2 = this.A04;
                        iArr[0] = heightMode + iArr2[0];
                        if (i3 == 0) {
                            int A0g = iArr2[1] + A0g();
                            if (A08[6].length() != 1) {
                                A08[6] = "o1L5u";
                                iArr[1] = A0g + A0d();
                            } else {
                                throw new RuntimeException();
                            }
                        } else {
                            continue;
                        }
                    } else {
                        int i4 = iArr[1];
                        int[] iArr3 = this.A04;
                        if (A08[6].length() != 1) {
                            A08[5] = "6nCDHSOFLCCkeDdRDThHGlolS6KLs45E";
                            iArr[1] = i4 + iArr3[1];
                            if (i3 != 0) {
                            }
                            iArr[0] = iArr3[0] + A0e() + A0f();
                        } else {
                            A08[3] = "KFvpvLkhCjqU9hzA1pvFB";
                            iArr[1] = i4 + iArr3[1];
                            if (i3 != 0) {
                            }
                            iArr[0] = iArr3[0] + A0e() + A0f();
                        }
                    }
                }
                int widthMode2 = this.A01;
                if (widthMode2 != -1) {
                    this.A06.A00(widthMode2, iArr);
                }
            }
        }
        if (mode == 1073741824) {
            iArr[0] = size;
        }
        if (mode2 == 1073741824) {
            iArr[1] = size2;
        }
        A13(iArr[0], iArr[1]);
    }

    @Override // com.facebook.ads.redexgen.p284X.C5434ZC, com.facebook.ads.redexgen.p284X.AbstractC35914c
    public final void A1t(int i2) {
        A2F(i2, this.A02);
    }

    @Override // com.facebook.ads.redexgen.p284X.C5434ZC, com.facebook.ads.redexgen.p284X.AbstractC35914c
    public final void A21(C4149ED c4149ed, C36064r c36064r, int i2) {
        this.A03.A0A(i2);
        A1L(this.A03);
    }

    public final void A2K(double d2) {
        if (d2 <= 0.0d) {
            d2 = 1.0d;
        }
        this.A00 = (float) (50.0d / d2);
        this.A03 = new C3953Ai(this, this.A05);
    }

    public final void A2L(int i2) {
        this.A01 = i2;
    }

    public final void A2M(int i2) {
        this.A02 = i2;
    }
}
