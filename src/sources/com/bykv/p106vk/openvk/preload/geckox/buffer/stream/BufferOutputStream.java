package com.bykv.p106vk.openvk.preload.geckox.buffer.stream;

import com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a;
import java.io.IOException;

/* loaded from: classes.dex */
public class BufferOutputStream extends AbstractC2039b {
    private InterfaceC2034a mBuffer;

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
    }

    public BufferOutputStream(InterfaceC2034a interfaceC2034a) {
        this.mBuffer = interfaceC2034a;
    }

    @Override // java.io.OutputStream
    public void write(int i2) throws IOException {
        this.mBuffer.mo10966a(i2);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.mBuffer.mo10967a(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) throws IOException {
        this.mBuffer.mo10963a(bArr, i2, i3);
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.stream.AbstractC2039b
    public void write(long j2, int i2) throws IOException {
        synchronized (this) {
            this.mBuffer.mo10971b(j2);
            this.mBuffer.mo10966a(i2);
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.stream.AbstractC2039b
    public void write(long j2, byte[] bArr) throws IOException {
        synchronized (this) {
            this.mBuffer.mo10971b(j2);
            this.mBuffer.mo10967a(bArr);
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.stream.AbstractC2039b
    public void write(long j2, byte[] bArr, int i2, int i3) throws IOException {
        synchronized (this) {
            this.mBuffer.mo10971b(j2);
            this.mBuffer.mo10963a(bArr, i2, i3);
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();
    }
}
