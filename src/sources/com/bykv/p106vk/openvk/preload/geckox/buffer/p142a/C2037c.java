package com.bykv.p106vk.openvk.preload.geckox.buffer.p142a;

import com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a;
import com.bykv.p106vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RAFBuffer.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.buffer.a.c */
/* loaded from: classes.dex */
final class C2037c implements InterfaceC2034a {

    /* renamed from: a */
    private long f6637a;

    /* renamed from: b */
    private long f6638b;

    /* renamed from: c */
    private RandomAccessFile f6639c;

    /* renamed from: d */
    private AtomicBoolean f6640d = new AtomicBoolean(false);

    /* renamed from: e */
    private File f6641e;

    C2037c(long j2, File file) throws IOException {
        this.f6637a = j2;
        this.f6641e = file;
        file.getParentFile().mkdirs();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            this.f6639c = randomAccessFile;
            randomAccessFile.setLength(j2);
        } catch (Exception e2) {
            CloseableUtils.close(this.f6639c);
            throw new IOException("create raf swap failed! path: " + file.getAbsolutePath() + " caused by: " + e2.getMessage(), e2);
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: a */
    public final void mo10965a() throws IOException {
        if (this.f6640d.get()) {
            throw new IOException("released!");
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: b */
    public final long mo10970b() {
        return this.f6637a;
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: a */
    public final void mo10966a(int i2) throws IOException {
        mo10967a(new byte[]{(byte) i2});
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: a */
    public final void mo10967a(byte[] bArr) throws IOException {
        mo10963a(bArr, 0, bArr.length);
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: a */
    public final synchronized long mo10964a(long j2) throws IOException {
        int skipBytes;
        if (this.f6640d.get()) {
            throw new IOException("released!");
        }
        int i2 = (int) j2;
        if (i2 != j2) {
            throw new IOException("too large:".concat(String.valueOf(j2)));
        }
        skipBytes = this.f6639c.skipBytes(i2);
        this.f6638b = this.f6639c.getFilePointer();
        return skipBytes;
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: a */
    public final int mo10963a(byte[] bArr, int i2, int i3) throws IOException {
        if (this.f6640d.get()) {
            throw new IOException("released!");
        }
        if (bArr == null || bArr.length == 0 || i3 <= 0 || i2 < 0 || i2 >= bArr.length) {
            return 0;
        }
        if (i2 + i3 > bArr.length) {
            i3 = bArr.length - i2;
        }
        synchronized (this) {
            long j2 = this.f6638b;
            long j3 = this.f6637a;
            if (j2 == j3) {
                return 0;
            }
            if (i3 + j2 > j3) {
                i3 = (int) (j3 - j2);
            }
            this.f6639c.write(bArr, i2, i3);
            this.f6638b += i3;
            return i3;
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: c */
    public final long mo10972c() throws IOException {
        if (this.f6640d.get()) {
            throw new IOException("released!");
        }
        return this.f6638b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        if (r4 > r0) goto L6;
     */
    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo10971b(long r4) throws java.io.IOException {
        /*
            r3 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f6640d
            boolean r0 = r0.get()
            if (r0 != 0) goto L1f
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 >= 0) goto L10
        Le:
            r4 = r0
            goto L17
        L10:
            long r0 = r3.f6637a
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 <= 0) goto L17
            goto Le
        L17:
            r3.f6638b = r4
            java.io.RandomAccessFile r0 = r3.f6639c
            r0.seek(r4)
            return
        L1f:
            java.io.IOException r4 = new java.io.IOException
            java.lang.String r5 = "released!"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.preload.geckox.buffer.p142a.C2037c.mo10971b(long):void");
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: d */
    public final int mo10973d() throws IOException {
        byte[] bArr = new byte[1];
        if (mo10968b(bArr) == 0) {
            return -1;
        }
        return bArr[0];
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: b */
    public final int mo10968b(byte[] bArr) throws IOException {
        return mo10969b(bArr, 0, bArr.length);
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: b */
    public final int mo10969b(byte[] bArr, int i2, int i3) throws IOException {
        if (this.f6640d.get()) {
            throw new IOException("released!");
        }
        if (bArr == null || i3 <= 0 || i2 < 0 || i2 >= bArr.length) {
            return 0;
        }
        if (i2 + i3 > bArr.length) {
            i3 = bArr.length - i2;
        }
        synchronized (this) {
            long j2 = this.f6638b;
            long j3 = this.f6637a;
            if (j2 == j3) {
                return -1;
            }
            if (i3 + j2 > j3) {
                i3 = (int) (j3 - j2);
            }
            int read = this.f6639c.read(bArr, i2, i3);
            if (read == -1) {
                return -1;
            }
            this.f6638b += read;
            return read;
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: e */
    public final void mo10974e() {
        if (this.f6640d.getAndSet(true)) {
            return;
        }
        CloseableUtils.close(this.f6639c);
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: f */
    public final File mo10975f() {
        return this.f6641e;
    }
}
