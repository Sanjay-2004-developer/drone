package com.bykv.p106vk.openvk.preload.geckox.buffer.p142a;

import com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a;
import com.bykv.p106vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: FileBuffer.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.buffer.a.b */
/* loaded from: classes.dex */
final class C2036b implements InterfaceC2034a {

    /* renamed from: a */
    private RandomAccessFile f6634a;

    /* renamed from: b */
    private AtomicBoolean f6635b = new AtomicBoolean(false);

    /* renamed from: c */
    private File f6636c;

    C2036b(File file) throws IOException {
        this.f6636c = file;
        file.getParentFile().mkdirs();
        try {
            this.f6634a = new RandomAccessFile(file, "rw");
        } catch (Exception e2) {
            CloseableUtils.close(this.f6634a);
            throw new IOException("create raf mSwap failed! path: " + file.getAbsolutePath() + " caused by: " + e2.getMessage(), e2);
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: a */
    public final void mo10965a() throws IOException {
        if (this.f6635b.get()) {
            throw new IOException("released!");
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: b */
    public final long mo10970b() throws IOException {
        return this.f6634a.length();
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
        if (this.f6635b.get()) {
            throw new IOException("released!");
        }
        if (((int) j2) != j2) {
            throw new IOException("too large:".concat(String.valueOf(j2)));
        }
        return this.f6634a.skipBytes(r0);
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: a */
    public final int mo10963a(byte[] bArr, int i2, int i3) throws IOException {
        if (this.f6635b.get()) {
            throw new IOException("released!");
        }
        if (bArr == null || bArr.length == 0 || i3 <= 0 || i2 < 0 || i2 >= bArr.length) {
            return 0;
        }
        if (i2 + i3 > bArr.length) {
            i3 = bArr.length - i2;
        }
        synchronized (this) {
            this.f6634a.write(bArr, i2, i3);
        }
        return i3;
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: c */
    public final long mo10972c() throws IOException {
        if (this.f6635b.get()) {
            throw new IOException("released!");
        }
        return this.f6634a.getFilePointer();
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: b */
    public final void mo10971b(long j2) throws IOException {
        if (this.f6635b.get()) {
            throw new IOException("released!");
        }
        if (j2 < 0) {
            j2 = 0;
        }
        this.f6634a.seek(j2);
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: d */
    public final int mo10973d() throws IOException {
        byte[] bArr = new byte[1];
        if (mo10968b(bArr) <= 0) {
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
        int read;
        if (this.f6635b.get()) {
            throw new IOException("released!");
        }
        if (bArr == null || i3 <= 0 || i2 < 0 || i2 >= bArr.length) {
            return 0;
        }
        if (i2 + i3 > bArr.length) {
            i3 = bArr.length - i2;
        }
        synchronized (this) {
            read = this.f6634a.read(bArr, i2, i3);
        }
        return read;
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: e */
    public final void mo10974e() {
        if (this.f6635b.getAndSet(true)) {
            return;
        }
        CloseableUtils.close(this.f6634a);
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a
    /* renamed from: f */
    public final File mo10975f() {
        return this.f6636c;
    }
}
