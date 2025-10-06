package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.e.x;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes.dex */
public final class g implements x {
    private final byte[] uv = new byte[4096];

    @Override // com.applovin.exoplayer2.e.x
    public /* synthetic */ int a(com.applovin.exoplayer2.k.g gVar, int i2, boolean z) {
        int a2;
        a2 = a(gVar, i2, z, 0);
        return a2;
    }

    @Override // com.applovin.exoplayer2.e.x
    public void a(long j2, int i2, int i3, int i4, x.a aVar) {
    }

    @Override // com.applovin.exoplayer2.e.x
    public /* synthetic */ void c(com.applovin.exoplayer2.l.y yVar, int i2) {
        a(yVar, i2, 0);
    }

    @Override // com.applovin.exoplayer2.e.x
    public void j(com.applovin.exoplayer2.v vVar) {
    }

    @Override // com.applovin.exoplayer2.e.x
    public int a(com.applovin.exoplayer2.k.g gVar, int i2, boolean z, int i3) throws IOException {
        int read = gVar.read(this.uv, 0, Math.min(this.uv.length, i2));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.applovin.exoplayer2.e.x
    public void a(com.applovin.exoplayer2.l.y yVar, int i2, int i3) {
        yVar.fz(i2);
    }
}
