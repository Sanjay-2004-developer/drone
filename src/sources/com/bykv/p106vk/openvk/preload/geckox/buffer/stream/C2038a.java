package com.bykv.p106vk.openvk.preload.geckox.buffer.stream;

import com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: BufferInputStream.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.buffer.stream.a */
/* loaded from: classes.dex */
public final class C2038a extends InputStream {

    /* renamed from: a */
    private InterfaceC2034a f6642a;

    /* renamed from: b */
    private long f6643b;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    public C2038a(InterfaceC2034a interfaceC2034a) {
        this.f6642a = interfaceC2034a;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return this.f6642a.mo10968b(bArr);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        return this.f6642a.mo10969b(bArr, i2, i3);
    }

    @Override // java.io.InputStream
    public final long skip(long j2) throws IOException {
        return this.f6642a.mo10964a(j2);
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        long mo10970b = this.f6642a.mo10970b() - this.f6642a.mo10972c();
        if (mo10970b > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) mo10970b;
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i2) {
        this.f6643b = i2;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() throws IOException {
        this.f6642a.mo10971b(this.f6643b);
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        return this.f6642a.mo10973d();
    }
}
