package com.mbridge.msdk.p327e.p328a.p329a;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: PoolingByteArrayOutputStream.java */
/* renamed from: com.mbridge.msdk.e.a.a.j */
/* loaded from: classes3.dex */
public final class C7473j extends ByteArrayOutputStream {

    /* renamed from: a */
    private final C7466c f19870a;

    public C7473j(C7466c c7466c, int i2) {
        this.f19870a = c7466c;
        this.buf = c7466c.m24802a(Math.max(i2, 256));
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f19870a.m24801a(this.buf);
        this.buf = null;
        super.close();
    }

    public final void finalize() {
        this.f19870a.m24801a(this.buf);
    }

    /* renamed from: a */
    private void m24822a(int i2) {
        if (this.count + i2 <= this.buf.length) {
            return;
        }
        byte[] m24802a = this.f19870a.m24802a((this.count + i2) * 2);
        System.arraycopy(this.buf, 0, m24802a, 0, this.count);
        this.f19870a.m24801a(this.buf);
        this.buf = m24802a;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i2, int i3) {
        m24822a(i3);
        if (bArr != null) {
            super.write(bArr, i2, i3);
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i2) {
        m24822a(1);
        super.write(i2);
    }
}
