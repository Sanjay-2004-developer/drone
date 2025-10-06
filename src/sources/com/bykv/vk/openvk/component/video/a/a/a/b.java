package com.bykv.vk.openvk.component.video.a.a.a;

import android.content.Context;
import com.bytedance.sdk.component.b.a.k;
import com.bytedance.sdk.component.b.a.m;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;

/* compiled from: MediaDownloadPlayCacheImpl.java */
/* loaded from: classes.dex */
public class b implements c {

    /* renamed from: c, reason: collision with root package name */
    private File f1395c;

    /* renamed from: d, reason: collision with root package name */
    private File f1396d;

    /* renamed from: e, reason: collision with root package name */
    private long f1397e;

    /* renamed from: i, reason: collision with root package name */
    private RandomAccessFile f1401i;

    /* renamed from: j, reason: collision with root package name */
    private final com.bykv.vk.openvk.component.video.api.c.c f1402j;

    /* renamed from: a, reason: collision with root package name */
    private volatile long f1393a = -2147483648L;

    /* renamed from: b, reason: collision with root package name */
    private final Object f1394b = new Object();

    /* renamed from: f, reason: collision with root package name */
    private volatile long f1398f = -1;

    /* renamed from: g, reason: collision with root package name */
    private volatile boolean f1399g = false;

    /* renamed from: h, reason: collision with root package name */
    private volatile boolean f1400h = false;

    public b(Context context, com.bykv.vk.openvk.component.video.api.c.c cVar) {
        this.f1397e = 0L;
        this.f1401i = null;
        this.f1402j = cVar;
        try {
            this.f1395c = com.bykv.vk.openvk.component.video.a.e.b.b(cVar.b(), cVar.n());
            this.f1396d = com.bykv.vk.openvk.component.video.a.e.b.c(cVar.b(), cVar.n());
            if (d()) {
                this.f1401i = new RandomAccessFile(this.f1396d, "r");
            } else {
                this.f1401i = new RandomAccessFile(this.f1395c, "rw");
            }
            if (d()) {
                return;
            }
            this.f1397e = this.f1395c.length();
            a();
        } catch (Throwable unused) {
            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_MediaDLPlay", "Error using file ", cVar.m(), " as disc cache");
        }
    }

    private boolean d() {
        return this.f1396d.exists();
    }

    public void a() {
        k.a aVar;
        if (com.bykv.vk.openvk.component.video.api.c.d() != null) {
            aVar = com.bykv.vk.openvk.component.video.api.c.d().b();
        } else {
            aVar = new k.a("v_cache");
        }
        aVar.a(this.f1402j.p(), TimeUnit.MILLISECONDS).b(this.f1402j.q(), TimeUnit.MILLISECONDS).c(this.f1402j.r(), TimeUnit.MILLISECONDS);
        k a2 = aVar.a();
        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_MediaDLPlay", "RANGE, bytes=", Long.valueOf(this.f1397e), " file hash=", this.f1402j.n());
        a2.a(new m.a().a("RANGE", "bytes=" + this.f1397e + "-").a(this.f1402j.m()).a().b()).a(new com.bytedance.sdk.component.b.a.c() { // from class: com.bykv.vk.openvk.component.video.a.a.a.b.1
            @Override // com.bytedance.sdk.component.b.a.c
            public void a(com.bytedance.sdk.component.b.a.b bVar, IOException iOException) {
                b.this.f1400h = false;
                b.this.f1393a = -1L;
            }

            /* JADX WARN: Removed duplicated region for block: B:48:0x012d A[Catch: all -> 0x01bd, TryCatch #6 {all -> 0x01bd, blocks: (B:10:0x001b, B:13:0x0025, B:37:0x0075, B:38:0x0081, B:40:0x009c, B:42:0x00a7, B:46:0x00bc, B:48:0x012d, B:49:0x0133, B:59:0x0156, B:63:0x015b, B:66:0x01a1, B:51:0x0134, B:52:0x014f, B:53:0x0150), top: B:9:0x001b, inners: #3 }] */
            /* JADX WARN: Removed duplicated region for block: B:60:0x0157 A[SYNTHETIC] */
            @Override // com.bytedance.sdk.component.b.a.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void a(com.bytedance.sdk.component.b.a.b r25, com.bytedance.sdk.component.b.a.o r26) throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 660
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.component.video.a.a.a.b.AnonymousClass1.a(com.bytedance.sdk.component.b.a.b, com.bytedance.sdk.component.b.a.o):void");
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.a.a.a.c
    public int a(long j2, byte[] bArr, int i2, int i3) throws IOException {
        try {
            if (j2 == this.f1393a) {
                return -1;
            }
            int i4 = 0;
            int i5 = 0;
            while (!this.f1399g) {
                synchronized (this.f1394b) {
                    long e2 = e();
                    if (j2 < e2) {
                        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_MediaDLPlay", "read:  read " + j2 + " success");
                        this.f1401i.seek(j2);
                        i5 = this.f1401i.read(bArr, i2, i3);
                    } else {
                        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_MediaDLPlay", "read: wait at ", Long.valueOf(j2), "  file size = ", Long.valueOf(e2));
                        i4 += 33;
                        this.f1394b.wait(33L);
                    }
                }
                if (i5 > 0) {
                    return i5;
                }
                if (i4 >= 20000) {
                    throw new SocketTimeoutException();
                }
            }
            return -1;
        } catch (Throwable th) {
            if (th instanceof IOException) {
                throw th;
            }
            throw new IOException();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.a.a.a.c
    public void b() {
        try {
            if (!this.f1399g) {
                this.f1401i.close();
            }
            File file = this.f1395c;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.f1396d;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } finally {
            this.f1399g = true;
        }
        this.f1399g = true;
    }

    private long e() {
        if (d()) {
            return this.f1396d.length();
        }
        return this.f1395c.length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() throws IOException {
        synchronized (this.f1394b) {
            if (d()) {
                com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_MediaDLPlay", "complete: isCompleted ", this.f1402j.m(), this.f1402j.n());
                return;
            }
            try {
            } finally {
            }
            if (!this.f1395c.renameTo(this.f1396d)) {
                throw new IOException("Error renaming file " + this.f1395c + " to " + this.f1396d + " for completion!");
            }
            RandomAccessFile randomAccessFile = this.f1401i;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.f1401i = new RandomAccessFile(this.f1396d, "rw");
            com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_MediaDLPlay", "complete: rename ", this.f1402j.n(), this.f1402j.m());
        }
    }

    @Override // com.bykv.vk.openvk.component.video.a.a.a.c
    public long c() throws IOException {
        if (d()) {
            this.f1393a = this.f1396d.length();
        } else {
            synchronized (this.f1394b) {
                int i2 = 0;
                while (this.f1393a == -2147483648L) {
                    try {
                        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_MediaDLPlay", "totalLength: wait");
                        i2 += 15;
                        this.f1394b.wait(5L);
                        if (i2 > 20000) {
                            return -1L;
                        }
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                        throw new IOException("total length InterruptException");
                    }
                }
            }
        }
        com.bykv.vk.openvk.component.video.api.f.c.b("CSJ_MediaDLPlay", "totalLength= ", Long.valueOf(this.f1393a));
        return this.f1393a;
    }
}
