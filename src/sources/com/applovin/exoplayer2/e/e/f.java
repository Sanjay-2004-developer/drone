package com.applovin.exoplayer2.e.e;

import com.applovin.exoplayer2.e.i;
import java.io.IOException;

/* loaded from: classes.dex */
final class f {
    private static final long[] yN = {128, 64, 32, 16, 8, 4, 2, 1};
    private int Z;
    private int fR;
    private final byte[] vw = new byte[8];

    public void Y() {
        this.Z = 0;
        this.fR = 0;
    }

    public long a(i iVar, boolean z, boolean z2, int i2) throws IOException {
        if (this.Z == 0) {
            if (!iVar.a(this.vw, 0, 1, z)) {
                return -1L;
            }
            int cd = cd(this.vw[0] & 255);
            this.fR = cd;
            if (cd == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.Z = 1;
        }
        int i3 = this.fR;
        if (i3 > i2) {
            this.Z = 0;
            return -2L;
        }
        if (i3 != 1) {
            iVar.a(this.vw, 1, i3 - 1);
        }
        this.Z = 0;
        return b(this.vw, this.fR, z2);
    }

    public int iE() {
        return this.fR;
    }

    public static int cd(int i2) {
        int i3 = 0;
        while (true) {
            long[] jArr = yN;
            if (i3 >= jArr.length) {
                return -1;
            }
            if ((jArr[i3] & i2) != 0) {
                return i3 + 1;
            }
            i3++;
        }
    }

    public static long b(byte[] bArr, int i2, boolean z) {
        long j2 = bArr[0] & 255;
        if (z) {
            j2 &= ~yN[i2 - 1];
        }
        for (int i3 = 1; i3 < i2; i3++) {
            j2 = (j2 << 8) | (bArr[i3] & 255);
        }
        return j2;
    }
}
