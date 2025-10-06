package com.applovin.exoplayer2.p039f;

import java.util.NoSuchElementException;

/* renamed from: com.applovin.exoplayer2.f.f */
/* loaded from: classes.dex */
final class C1203f {

    /* renamed from: Hj */
    private int f3821Hj;

    /* renamed from: Hg */
    private int f3818Hg = 0;

    /* renamed from: Hh */
    private int f3819Hh = -1;

    /* renamed from: oW */
    private int f3822oW = 0;

    /* renamed from: Hi */
    private int[] f3820Hi = new int[16];

    public C1203f() {
        this.f3821Hj = r0.length - 1;
    }

    /* renamed from: cR */
    public void m4605cR(int i2) {
        if (this.f3822oW == this.f3820Hi.length) {
            m4604jU();
        }
        int i3 = (this.f3819Hh + 1) & this.f3821Hj;
        this.f3819Hh = i3;
        this.f3820Hi[i3] = i2;
        this.f3822oW++;
    }

    /* renamed from: jT */
    public int m4606jT() {
        int i2 = this.f3822oW;
        if (i2 == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.f3820Hi;
        int i3 = this.f3818Hg;
        int i4 = iArr[i3];
        this.f3818Hg = (i3 + 1) & this.f3821Hj;
        this.f3822oW = i2 - 1;
        return i4;
    }

    public boolean isEmpty() {
        return this.f3822oW == 0;
    }

    public void clear() {
        this.f3818Hg = 0;
        this.f3819Hh = -1;
        this.f3822oW = 0;
    }

    /* renamed from: jU */
    private void m4604jU() {
        int[] iArr = this.f3820Hi;
        int length = iArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        int[] iArr2 = new int[length];
        int length2 = iArr.length;
        int i2 = this.f3818Hg;
        int i3 = length2 - i2;
        System.arraycopy(iArr, i2, iArr2, 0, i3);
        System.arraycopy(this.f3820Hi, 0, iArr2, i3, i2);
        this.f3818Hg = 0;
        this.f3819Hh = this.f3822oW - 1;
        this.f3820Hi = iArr2;
        this.f3821Hj = iArr2.length - 1;
    }
}
