package com.applovin.exoplayer2.k;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class z implements i {
    private final i LR;
    private long aaE;
    private Uri aby = Uri.EMPTY;
    private Map<String, List<String>> abz = Collections.emptyMap();

    public z(i iVar) {
        this.LR = (i) com.applovin.exoplayer2.l.a.checkNotNull(iVar);
    }

    public long oH() {
        return this.aaE;
    }

    public Uri oI() {
        return this.aby;
    }

    public Map<String, List<String>> oJ() {
        return this.abz;
    }

    @Override // com.applovin.exoplayer2.k.i
    public void c(aa aaVar) {
        com.applovin.exoplayer2.l.a.checkNotNull(aaVar);
        this.LR.c(aaVar);
    }

    @Override // com.applovin.exoplayer2.k.i
    public long a(l lVar) throws IOException {
        this.aby = lVar.ef;
        this.abz = Collections.emptyMap();
        long a2 = this.LR.a(lVar);
        this.aby = (Uri) com.applovin.exoplayer2.l.a.checkNotNull(getUri());
        this.abz = kT();
        return a2;
    }

    @Override // com.applovin.exoplayer2.k.g
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int read = this.LR.read(bArr, i2, i3);
        if (read != -1) {
            this.aaE += read;
        }
        return read;
    }

    @Override // com.applovin.exoplayer2.k.i
    public Uri getUri() {
        return this.LR.getUri();
    }

    @Override // com.applovin.exoplayer2.k.i
    public Map<String, List<String>> kT() {
        return this.LR.kT();
    }

    @Override // com.applovin.exoplayer2.k.i
    public void close() throws IOException {
        this.LR.close();
    }
}
