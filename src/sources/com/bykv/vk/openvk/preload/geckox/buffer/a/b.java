package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: FileBuffer.java */
/* loaded from: classes.dex */
final class b implements com.bykv.vk.openvk.preload.geckox.buffer.a {

    /* renamed from: a, reason: collision with root package name */
    private RandomAccessFile f2129a;

    /* renamed from: b, reason: collision with root package name */
    private AtomicBoolean f2130b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    private File f2131c;

    b(File file) throws IOException {
        this.f2131c = file;
        file.getParentFile().mkdirs();
        try {
            this.f2129a = new RandomAccessFile(file, "rw");
        } catch (Exception e2) {
            CloseableUtils.close(this.f2129a);
            throw new IOException("create raf mSwap failed! path: " + file.getAbsolutePath() + " caused by: " + e2.getMessage(), e2);
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a() throws IOException {
        if (this.f2130b.get()) {
            throw new IOException("released!");
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long b() throws IOException {
        return this.f2129a.length();
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a(int i2) throws IOException {
        a(new byte[]{(byte) i2});
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a(byte[] bArr) throws IOException {
        a(bArr, 0, bArr.length);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final synchronized long a(long j2) throws IOException {
        if (this.f2130b.get()) {
            throw new IOException("released!");
        }
        if (((int) j2) != j2) {
            throw new IOException("too large:".concat(String.valueOf(j2)));
        }
        return this.f2129a.skipBytes(r0);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int a(byte[] bArr, int i2, int i3) throws IOException {
        if (this.f2130b.get()) {
            throw new IOException("released!");
        }
        if (bArr == null || bArr.length == 0 || i3 <= 0 || i2 < 0 || i2 >= bArr.length) {
            return 0;
        }
        if (i2 + i3 > bArr.length) {
            i3 = bArr.length - i2;
        }
        synchronized (this) {
            this.f2129a.write(bArr, i2, i3);
        }
        return i3;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long c() throws IOException {
        if (this.f2130b.get()) {
            throw new IOException("released!");
        }
        return this.f2129a.getFilePointer();
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void b(long j2) throws IOException {
        if (this.f2130b.get()) {
            throw new IOException("released!");
        }
        if (j2 < 0) {
            j2 = 0;
        }
        this.f2129a.seek(j2);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int d() throws IOException {
        byte[] bArr = new byte[1];
        if (b(bArr) <= 0) {
            return -1;
        }
        return bArr[0];
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int b(byte[] bArr) throws IOException {
        return b(bArr, 0, bArr.length);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int b(byte[] bArr, int i2, int i3) throws IOException {
        int read;
        if (this.f2130b.get()) {
            throw new IOException("released!");
        }
        if (bArr == null || i3 <= 0 || i2 < 0 || i2 >= bArr.length) {
            return 0;
        }
        if (i2 + i3 > bArr.length) {
            i3 = bArr.length - i2;
        }
        synchronized (this) {
            read = this.f2129a.read(bArr, i2, i3);
        }
        return read;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void e() {
        if (this.f2130b.getAndSet(true)) {
            return;
        }
        CloseableUtils.close(this.f2129a);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final File f() {
        return this.f2131c;
    }
}
