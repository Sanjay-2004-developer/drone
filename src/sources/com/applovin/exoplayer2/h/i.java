package com.applovin.exoplayer2.h;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class i implements com.applovin.exoplayer2.k.i {
    private final com.applovin.exoplayer2.k.i Lk;
    private final int Ll;
    private final a Lm;
    private final byte[] Ln;
    private int Lo;

    public interface a {
        void ab(com.applovin.exoplayer2.l.y yVar);
    }

    public i(com.applovin.exoplayer2.k.i iVar, int i2, a aVar) {
        com.applovin.exoplayer2.l.a.checkArgument(i2 > 0);
        this.Lk = iVar;
        this.Ll = i2;
        this.Lm = aVar;
        this.Ln = new byte[1];
        this.Lo = i2;
    }

    @Override // com.applovin.exoplayer2.k.i
    public void c(com.applovin.exoplayer2.k.aa aaVar) {
        com.applovin.exoplayer2.l.a.checkNotNull(aaVar);
        this.Lk.c(aaVar);
    }

    @Override // com.applovin.exoplayer2.k.i
    public long a(com.applovin.exoplayer2.k.l lVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.applovin.exoplayer2.k.g
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        if (this.Lo == 0) {
            if (!kU()) {
                return -1;
            }
            this.Lo = this.Ll;
        }
        int read = this.Lk.read(bArr, i2, Math.min(this.Lo, i3));
        if (read != -1) {
            this.Lo -= read;
        }
        return read;
    }

    @Override // com.applovin.exoplayer2.k.i
    public Uri getUri() {
        return this.Lk.getUri();
    }

    @Override // com.applovin.exoplayer2.k.i
    public Map<String, List<String>> kT() {
        return this.Lk.kT();
    }

    @Override // com.applovin.exoplayer2.k.i
    public void close() {
        throw new UnsupportedOperationException();
    }

    private boolean kU() throws IOException {
        if (this.Lk.read(this.Ln, 0, 1) == -1) {
            return false;
        }
        int i2 = (this.Ln[0] & 255) << 4;
        if (i2 == 0) {
            return true;
        }
        byte[] bArr = new byte[i2];
        int i3 = i2;
        int i4 = 0;
        while (i3 > 0) {
            int read = this.Lk.read(bArr, i4, i3);
            if (read == -1) {
                return false;
            }
            i4 += read;
            i3 -= read;
        }
        while (i2 > 0 && bArr[i2 - 1] == 0) {
            i2--;
        }
        if (i2 > 0) {
            this.Lm.ab(new com.applovin.exoplayer2.l.y(bArr, i2));
        }
        return true;
    }
}
