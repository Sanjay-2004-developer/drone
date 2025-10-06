package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.facebook.ads.redexgen.X.Ol */
/* loaded from: assets/audience_network.dex */
public final class C4792Ol extends InputStream {
    public int A00;
    public long A01;
    public InterfaceC4294Gc A02;
    public final Uri A03;
    public final C5370Y9 A04;
    public final InterfaceC4293Gb A05;
    public final String A06;

    public C4792Ol(C5370Y9 c5370y9, Uri uri, InterfaceC4293Gb interfaceC4293Gb) throws IOException {
        this.A04 = c5370y9;
        this.A05 = interfaceC4293Gb;
        this.A03 = uri;
        this.A06 = C4892QN.A08(c5370y9, uri);
        A00(0);
    }

    private void A00(int i2) throws IOException {
        InterfaceC4294Gc interfaceC4294Gc = this.A02;
        if (interfaceC4294Gc != null) {
            interfaceC4294Gc.close();
        }
        this.A02 = this.A05.A4U();
        this.A01 = (int) this.A02.ADb(new C4298Gg(this.A03, i2, -1L, this.A06));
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
