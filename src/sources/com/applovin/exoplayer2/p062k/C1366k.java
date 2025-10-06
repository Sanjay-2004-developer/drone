package com.applovin.exoplayer2.p062k;

import com.applovin.exoplayer2.p063l.C1383a;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.applovin.exoplayer2.k.k */
/* loaded from: classes.dex */
public final class C1366k extends InputStream {

    /* renamed from: LR */
    private final InterfaceC1364i f4985LR;

    /* renamed from: Zw */
    private long f4989Zw;

    /* renamed from: tw */
    private final C1367l f4990tw;

    /* renamed from: Zk */
    private boolean f4986Zk = false;

    /* renamed from: Zv */
    private boolean f4988Zv = false;

    /* renamed from: Zu */
    private final byte[] f4987Zu = new byte[1];

    public C1366k(InterfaceC1364i interfaceC1364i, C1367l c1367l) {
        this.f4985LR = interfaceC1364i;
        this.f4990tw = c1367l;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f4987Zu) == -1) {
            return -1;
        }
        return this.f4987Zu[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        C1383a.checkState(!this.f4988Zv);
        m5697og();
        int read = this.f4985LR.read(bArr, i2, i3);
        if (read == -1) {
            return -1;
        }
        this.f4989Zw += read;
        return read;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f4988Zv) {
            return;
        }
        this.f4985LR.close();
        this.f4988Zv = true;
    }

    /* renamed from: og */
    private void m5697og() throws IOException {
        if (this.f4986Zk) {
            return;
        }
        this.f4985LR.mo4974a(this.f4990tw);
        this.f4986Zk = true;
    }
}
