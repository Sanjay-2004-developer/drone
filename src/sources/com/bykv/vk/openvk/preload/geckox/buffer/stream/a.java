package com.bykv.vk.openvk.preload.geckox.buffer.stream;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: BufferInputStream.java */
/* loaded from: classes.dex */
public final class a extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.geckox.buffer.a f2137a;

    /* renamed from: b, reason: collision with root package name */
    private long f2138b;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    public a(com.bykv.vk.openvk.preload.geckox.buffer.a aVar) {
        this.f2137a = aVar;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return this.f2137a.b(bArr);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        return this.f2137a.b(bArr, i2, i3);
    }

    @Override // java.io.InputStream
    public final long skip(long j2) throws IOException {
        return this.f2137a.a(j2);
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        long b2 = this.f2137a.b() - this.f2137a.c();
        if (b2 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) b2;
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i2) {
        this.f2138b = i2;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() throws IOException {
        this.f2137a.b(this.f2138b);
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        return this.f2137a.d();
    }
}
