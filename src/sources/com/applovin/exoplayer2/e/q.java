package com.applovin.exoplayer2.e;

import java.io.IOException;

/* loaded from: classes.dex */
public class q implements i {
    private final i uM;

    public q(i iVar) {
        this.uM = iVar;
    }

    @Override // com.applovin.exoplayer2.e.i, com.applovin.exoplayer2.k.g
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        return this.uM.read(bArr, i2, i3);
    }

    @Override // com.applovin.exoplayer2.e.i
    public boolean a(byte[] bArr, int i2, int i3, boolean z) throws IOException {
        return this.uM.a(bArr, i2, i3, z);
    }

    @Override // com.applovin.exoplayer2.e.i
    public void a(byte[] bArr, int i2, int i3) throws IOException {
        this.uM.a(bArr, i2, i3);
    }

    @Override // com.applovin.exoplayer2.e.i
    public int bG(int i2) throws IOException {
        return this.uM.bG(i2);
    }

    @Override // com.applovin.exoplayer2.e.i
    public void bH(int i2) throws IOException {
        this.uM.bH(i2);
    }

    @Override // com.applovin.exoplayer2.e.i
    public int b(byte[] bArr, int i2, int i3) throws IOException {
        return this.uM.b(bArr, i2, i3);
    }

    @Override // com.applovin.exoplayer2.e.i
    public boolean b(byte[] bArr, int i2, int i3, boolean z) throws IOException {
        return this.uM.b(bArr, i2, i3, z);
    }

    @Override // com.applovin.exoplayer2.e.i
    public void c(byte[] bArr, int i2, int i3) throws IOException {
        this.uM.c(bArr, i2, i3);
    }

    @Override // com.applovin.exoplayer2.e.i
    public boolean j(int i2, boolean z) throws IOException {
        return this.uM.j(i2, z);
    }

    @Override // com.applovin.exoplayer2.e.i
    public void bI(int i2) throws IOException {
        this.uM.bI(i2);
    }

    @Override // com.applovin.exoplayer2.e.i
    public void ic() {
        this.uM.ic();
    }

    @Override // com.applovin.exoplayer2.e.i
    public long id() {
        return this.uM.id();
    }

    @Override // com.applovin.exoplayer2.e.i
    public long ie() {
        return this.uM.ie();
    }

    @Override // com.applovin.exoplayer2.e.i
    /* renamed from: if */
    public long mo123if() {
        return this.uM.mo123if();
    }
}
