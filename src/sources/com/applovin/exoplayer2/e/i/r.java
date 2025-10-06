package com.applovin.exoplayer2.e.i;

import java.util.Arrays;

/* loaded from: classes.dex */
final class r {
    private boolean Dp;
    private final int EH;
    private boolean EI;
    public byte[] EJ;
    public int EK;

    public r(int i2, int i3) {
        this.EH = i2;
        byte[] bArr = new byte[i3 + 3];
        this.EJ = bArr;
        bArr[2] = 1;
    }

    public void Y() {
        this.Dp = false;
        this.EI = false;
    }

    public boolean jq() {
        return this.EI;
    }

    public void cB(int i2) {
        com.applovin.exoplayer2.l.a.checkState(!this.Dp);
        boolean z = i2 == this.EH;
        this.Dp = z;
        if (z) {
            this.EK = 3;
            this.EI = false;
        }
    }

    public void g(byte[] bArr, int i2, int i3) {
        if (this.Dp) {
            int i4 = i3 - i2;
            byte[] bArr2 = this.EJ;
            int length = bArr2.length;
            int i5 = this.EK;
            if (length < i5 + i4) {
                this.EJ = Arrays.copyOf(bArr2, (i5 + i4) * 2);
            }
            System.arraycopy(bArr, i2, this.EJ, this.EK, i4);
            this.EK += i4;
        }
    }

    public boolean cC(int i2) {
        if (!this.Dp) {
            return false;
        }
        this.EK -= i2;
        this.Dp = false;
        this.EI = true;
        return true;
    }
}
