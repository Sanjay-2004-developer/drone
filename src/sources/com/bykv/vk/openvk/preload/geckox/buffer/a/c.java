package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RAFBuffer.java */
/* loaded from: classes.dex */
final class c implements com.bykv.vk.openvk.preload.geckox.buffer.a {

    /* renamed from: a, reason: collision with root package name */
    private long f2132a;

    /* renamed from: b, reason: collision with root package name */
    private long f2133b;

    /* renamed from: c, reason: collision with root package name */
    private RandomAccessFile f2134c;

    /* renamed from: d, reason: collision with root package name */
    private AtomicBoolean f2135d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    private File f2136e;

    c(long j2, File file) throws IOException {
        this.f2132a = j2;
        this.f2136e = file;
        file.getParentFile().mkdirs();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            this.f2134c = randomAccessFile;
            randomAccessFile.setLength(j2);
        } catch (Exception e2) {
            CloseableUtils.close(this.f2134c);
            throw new IOException("create raf swap failed! path: " + file.getAbsolutePath() + " caused by: " + e2.getMessage(), e2);
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a() throws IOException {
        if (this.f2135d.get()) {
            throw new IOException("released!");
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long b() {
        return this.f2132a;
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
        int skipBytes;
        if (this.f2135d.get()) {
            throw new IOException("released!");
        }
        int i2 = (int) j2;
        if (i2 != j2) {
            throw new IOException("too large:".concat(String.valueOf(j2)));
        }
        skipBytes = this.f2134c.skipBytes(i2);
        this.f2133b = this.f2134c.getFilePointer();
        return skipBytes;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int a(byte[] bArr, int i2, int i3) throws IOException {
        if (this.f2135d.get()) {
            throw new IOException("released!");
        }
        if (bArr == null || bArr.length == 0 || i3 <= 0 || i2 < 0 || i2 >= bArr.length) {
            return 0;
        }
        if (i2 + i3 > bArr.length) {
            i3 = bArr.length - i2;
        }
        synchronized (this) {
            long j2 = this.f2133b;
            long j3 = this.f2132a;
            if (j2 == j3) {
                return 0;
            }
            if (i3 + j2 > j3) {
                i3 = (int) (j3 - j2);
            }
            this.f2134c.write(bArr, i2, i3);
            this.f2133b += i3;
            return i3;
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long c() throws IOException {
        if (this.f2135d.get()) {
            throw new IOException("released!");
        }
        return this.f2133b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        if (r4 > r0) goto L6;
     */
    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(long r4) throws java.io.IOException {
        /*
            r3 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f2135d
            boolean r0 = r0.get()
            if (r0 != 0) goto L1f
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 >= 0) goto L10
        Le:
            r4 = r0
            goto L17
        L10:
            long r0 = r3.f2132a
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 <= 0) goto L17
            goto Le
        L17:
            r3.f2133b = r4
            java.io.RandomAccessFile r0 = r3.f2134c
            r0.seek(r4)
            return
        L1f:
            java.io.IOException r4 = new java.io.IOException
            java.lang.String r5 = "released!"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.geckox.buffer.a.c.b(long):void");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int d() throws IOException {
        byte[] bArr = new byte[1];
        if (b(bArr) == 0) {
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
        if (this.f2135d.get()) {
            throw new IOException("released!");
        }
        if (bArr == null || i3 <= 0 || i2 < 0 || i2 >= bArr.length) {
            return 0;
        }
        if (i2 + i3 > bArr.length) {
            i3 = bArr.length - i2;
        }
        synchronized (this) {
            long j2 = this.f2133b;
            long j3 = this.f2132a;
            if (j2 == j3) {
                return -1;
            }
            if (i3 + j2 > j3) {
                i3 = (int) (j3 - j2);
            }
            int read = this.f2134c.read(bArr, i2, i3);
            if (read == -1) {
                return -1;
            }
            this.f2133b += read;
            return read;
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void e() {
        if (this.f2135d.getAndSet(true)) {
            return;
        }
        CloseableUtils.close(this.f2134c);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final File f() {
        return this.f2136e;
    }
}
