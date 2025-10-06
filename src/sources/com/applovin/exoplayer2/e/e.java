package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.l.ai;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class e implements i {
    private final com.applovin.exoplayer2.k.g ua;
    private final long ub;
    private long uc;
    private int ue;
    private int uf;
    private byte[] ud = new byte[65536];
    private final byte[] tZ = new byte[4096];

    public e(com.applovin.exoplayer2.k.g gVar, long j2, long j3) {
        this.ua = gVar;
        this.uc = j2;
        this.ub = j3;
    }

    @Override // com.applovin.exoplayer2.e.i, com.applovin.exoplayer2.k.g
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int d2 = d(bArr, i2, i3);
        if (d2 == 0) {
            d2 = a(bArr, i2, i3, 0, true);
        }
        bM(d2);
        return d2;
    }

    @Override // com.applovin.exoplayer2.e.i
    public boolean a(byte[] bArr, int i2, int i3, boolean z) throws IOException {
        int d2 = d(bArr, i2, i3);
        while (d2 < i3 && d2 != -1) {
            d2 = a(bArr, i2, i3, d2, z);
        }
        bM(d2);
        return d2 != -1;
    }

    @Override // com.applovin.exoplayer2.e.i
    public void a(byte[] bArr, int i2, int i3) throws IOException {
        a(bArr, i2, i3, false);
    }

    @Override // com.applovin.exoplayer2.e.i
    public int bG(int i2) throws IOException {
        int bK = bK(i2);
        if (bK == 0) {
            byte[] bArr = this.tZ;
            bK = a(bArr, 0, Math.min(i2, bArr.length), 0, true);
        }
        bM(bK);
        return bK;
    }

    public boolean i(int i2, boolean z) throws IOException {
        int bK = bK(i2);
        while (bK < i2 && bK != -1) {
            bK = a(this.tZ, -bK, Math.min(i2, this.tZ.length + bK), bK, z);
        }
        bM(bK);
        return bK != -1;
    }

    @Override // com.applovin.exoplayer2.e.i
    public void bH(int i2) throws IOException {
        i(i2, false);
    }

    @Override // com.applovin.exoplayer2.e.i
    public int b(byte[] bArr, int i2, int i3) throws IOException {
        int min;
        bJ(i3);
        int i4 = this.uf;
        int i5 = this.ue;
        int i6 = i4 - i5;
        if (i6 == 0) {
            min = a(this.ud, i5, i3, 0, true);
            if (min == -1) {
                return -1;
            }
            this.uf += min;
        } else {
            min = Math.min(i3, i6);
        }
        System.arraycopy(this.ud, this.ue, bArr, i2, min);
        this.ue += min;
        return min;
    }

    @Override // com.applovin.exoplayer2.e.i
    public boolean b(byte[] bArr, int i2, int i3, boolean z) throws IOException {
        if (!j(i3, z)) {
            return false;
        }
        System.arraycopy(this.ud, this.ue - i3, bArr, i2, i3);
        return true;
    }

    @Override // com.applovin.exoplayer2.e.i
    public void c(byte[] bArr, int i2, int i3) throws IOException {
        b(bArr, i2, i3, false);
    }

    @Override // com.applovin.exoplayer2.e.i
    public boolean j(int i2, boolean z) throws IOException {
        bJ(i2);
        int i3 = this.uf - this.ue;
        while (i3 < i2) {
            i3 = a(this.ud, this.ue, i2, i3, z);
            if (i3 == -1) {
                return false;
            }
            this.uf = this.ue + i3;
        }
        this.ue += i2;
        return true;
    }

    @Override // com.applovin.exoplayer2.e.i
    public void bI(int i2) throws IOException {
        j(i2, false);
    }

    @Override // com.applovin.exoplayer2.e.i
    public void ic() {
        this.ue = 0;
    }

    @Override // com.applovin.exoplayer2.e.i
    public long id() {
        return this.uc + this.ue;
    }

    @Override // com.applovin.exoplayer2.e.i
    public long ie() {
        return this.uc;
    }

    @Override // com.applovin.exoplayer2.e.i
    /* renamed from: if */
    public long mo123if() {
        return this.ub;
    }

    private void bJ(int i2) {
        int i3 = this.ue + i2;
        byte[] bArr = this.ud;
        if (i3 > bArr.length) {
            this.ud = Arrays.copyOf(this.ud, ai.k(bArr.length * 2, 65536 + i3, i3 + 524288));
        }
    }

    private int bK(int i2) {
        int min = Math.min(this.uf, i2);
        bL(min);
        return min;
    }

    private int d(byte[] bArr, int i2, int i3) {
        int i4 = this.uf;
        if (i4 == 0) {
            return 0;
        }
        int min = Math.min(i4, i3);
        System.arraycopy(this.ud, 0, bArr, i2, min);
        bL(min);
        return min;
    }

    private void bL(int i2) {
        int i3 = this.uf - i2;
        this.uf = i3;
        this.ue = 0;
        byte[] bArr = this.ud;
        byte[] bArr2 = i3 < bArr.length - 524288 ? new byte[65536 + i3] : bArr;
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        this.ud = bArr2;
    }

    private int a(byte[] bArr, int i2, int i3, int i4, boolean z) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int read = this.ua.read(bArr, i2 + i4, i3 - i4);
        if (read != -1) {
            return i4 + read;
        }
        if (i4 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    private void bM(int i2) {
        if (i2 != -1) {
            this.uc += i2;
        }
    }
}
