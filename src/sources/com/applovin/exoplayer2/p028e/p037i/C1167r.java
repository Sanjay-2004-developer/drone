package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.p063l.C1383a;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.e.i.r */
/* loaded from: classes.dex */
final class C1167r {

    /* renamed from: Dp */
    private boolean f3603Dp;

    /* renamed from: EH */
    private final int f3604EH;

    /* renamed from: EI */
    private boolean f3605EI;

    /* renamed from: EJ */
    public byte[] f3606EJ;

    /* renamed from: EK */
    public int f3607EK;

    public C1167r(int i2, int i3) {
        this.f3604EH = i2;
        byte[] bArr = new byte[i3 + 3];
        this.f3606EJ = bArr;
        bArr[2] = 1;
    }

    /* renamed from: Y */
    public void m4417Y() {
        this.f3603Dp = false;
        this.f3605EI = false;
    }

    /* renamed from: jq */
    public boolean m4421jq() {
        return this.f3605EI;
    }

    /* renamed from: cB */
    public void m4418cB(int i2) {
        C1383a.checkState(!this.f3603Dp);
        boolean z = i2 == this.f3604EH;
        this.f3603Dp = z;
        if (z) {
            this.f3607EK = 3;
            this.f3605EI = false;
        }
    }

    /* renamed from: g */
    public void m4420g(byte[] bArr, int i2, int i3) {
        if (this.f3603Dp) {
            int i4 = i3 - i2;
            byte[] bArr2 = this.f3606EJ;
            int length = bArr2.length;
            int i5 = this.f3607EK;
            if (length < i5 + i4) {
                this.f3606EJ = Arrays.copyOf(bArr2, (i5 + i4) * 2);
            }
            System.arraycopy(bArr, i2, this.f3606EJ, this.f3607EK, i4);
            this.f3607EK += i4;
        }
    }

    /* renamed from: cC */
    public boolean m4419cC(int i2) {
        if (!this.f3603Dp) {
            return false;
        }
        this.f3607EK -= i2;
        this.f3603Dp = false;
        this.f3605EI = true;
        return true;
    }
}
