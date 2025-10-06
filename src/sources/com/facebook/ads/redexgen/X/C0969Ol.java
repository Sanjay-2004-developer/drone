package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.facebook.ads.redexgen.X.Ol, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0969Ol extends InputStream {
    public int A00;
    public long A01;
    public InterfaceC0759Gc A02;
    public final Uri A03;
    public final Y9 A04;
    public final InterfaceC0758Gb A05;
    public final String A06;

    public C0969Ol(Y9 y9, Uri uri, InterfaceC0758Gb interfaceC0758Gb) throws IOException {
        this.A04 = y9;
        this.A05 = interfaceC0758Gb;
        this.A03 = uri;
        this.A06 = QN.A08(y9, uri);
        A00(0);
    }

    private void A00(int i2) throws IOException {
        InterfaceC0759Gc interfaceC0759Gc = this.A02;
        if (interfaceC0759Gc != null) {
            interfaceC0759Gc.close();
        }
        this.A02 = this.A05.A4U();
        this.A01 = (int) this.A02.ADb(new C0763Gg(this.A03, i2, -1L, this.A06));
    }

    @Override // java.io.InputStream
    public final int available() {
        return ((int) this.A01) - this.A00;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.A02.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] b2 = new byte[1];
        return read(b2);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int read = this.A02.read(bArr, i2, i3);
        int read2 = this.A00;
        this.A00 = read2 + read;
        return read;
    }

    @Override // java.io.InputStream
    public final long skip(long j2) throws IOException {
        long j3 = this.A01;
        int i2 = this.A00;
        long skipped = j3 - i2;
        if (skipped <= 0) {
            return 0L;
        }
        if (j2 > skipped) {
            j2 = skipped;
        }
        int i3 = (int) (i2 + j2);
        this.A00 = i3;
        A00(i3);
        return j2;
    }
}
