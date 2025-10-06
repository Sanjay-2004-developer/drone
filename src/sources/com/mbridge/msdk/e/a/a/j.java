package com.mbridge.msdk.e.a.a;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: PoolingByteArrayOutputStream.java */
/* loaded from: classes3.dex */
public final class j extends ByteArrayOutputStream {

    /* renamed from: a, reason: collision with root package name */
    private final c f13062a;

    public j(c cVar, int i2) {
        this.f13062a = cVar;
        this.buf = cVar.a(Math.max(i2, 256));
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f13062a.a(this.buf);
        this.buf = null;
        super.close();
    }

    public final void finalize() {
        this.f13062a.a(this.buf);
    }

    private void a(int i2) {
        if (this.count + i2 <= this.buf.length) {
            return;
        }
        byte[] a2 = this.f13062a.a((this.count + i2) * 2);
        System.arraycopy(this.buf, 0, a2, 0, this.count);
        this.f13062a.a(this.buf);
        this.buf = a2;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i2, int i3) {
        a(i3);
        if (bArr != null) {
            super.write(bArr, i2, i3);
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i2) {
        a(1);
        super.write(i2);
    }
}
