package com.bykv.p106vk.openvk.component.video.p107a.p108a.p109a;

import android.content.Context;
import com.bykv.p106vk.openvk.component.video.api.C1924c;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bykv.p106vk.openvk.component.video.p107a.p120e.C1918b;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2340k;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2322b;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;

/* compiled from: MediaDownloadPlayCacheImpl.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.a.a.b */
/* loaded from: classes.dex */
public class C1876b implements InterfaceC1877c {

    /* renamed from: c */
    private File f5838c;

    /* renamed from: d */
    private File f5839d;

    /* renamed from: e */
    private long f5840e;

    /* renamed from: i */
    private RandomAccessFile f5844i;

    /* renamed from: j */
    private final C1927c f5845j;

    /* renamed from: a */
    private volatile long f5836a = -2147483648L;

    /* renamed from: b */
    private final Object f5837b = new Object();

    /* renamed from: f */
    private volatile long f5841f = -1;

    /* renamed from: g */
    private volatile boolean f5842g = false;

    /* renamed from: h */
    private volatile boolean f5843h = false;

    public C1876b(Context context, C1927c c1927c) {
        this.f5840e = 0L;
        this.f5844i = null;
        this.f5845j = c1927c;
        try {
            this.f5838c = C1918b.m10504b(c1927c.m10584b(), c1927c.m10606n());
            this.f5839d = C1918b.m10505c(c1927c.m10584b(), c1927c.m10606n());
            if (m10134d()) {
                this.f5844i = new RandomAccessFile(this.f5839d, "r");
            } else {
                this.f5844i = new RandomAccessFile(this.f5838c, "rw");
            }
            if (m10134d()) {
                return;
            }
            this.f5840e = this.f5838c.length();
            m10143a();
        } catch (Throwable unused) {
            C1935c.m10697b("CSJ_MediaDLPlay", "Error using file ", c1927c.m10605m(), " as disc cache");
        }
    }

    /* renamed from: d */
    private boolean m10134d() {
        return this.f5839d.exists();
    }

    /* renamed from: a */
    public void m10143a() {
        AbstractC2340k.a aVar;
        if (C1924c.m10530d() != null) {
            aVar = C1924c.m10530d().m12432b();
        } else {
            aVar = new AbstractC2340k.a("v_cache");
        }
        aVar.m12433a(this.f5845j.m10608p(), TimeUnit.MILLISECONDS).m12438b(this.f5845j.m10609q(), TimeUnit.MILLISECONDS).m12439c(this.f5845j.m10610r(), TimeUnit.MILLISECONDS);
        AbstractC2340k m12437a = aVar.m12437a();
        C1935c.m10697b("CSJ_MediaDLPlay", "RANGE, bytes=", Long.valueOf(this.f5840e), " file hash=", this.f5845j.m10606n());
        m12437a.mo12316a(new AbstractC2342m.a().m12455a("RANGE", "bytes=" + this.f5840e + "-").m12454a(this.f5845j.m10605m()).m12449a().m12457b()).mo12311a(new InterfaceC2332c() { // from class: com.bykv.vk.openvk.component.video.a.a.a.b.1
            @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c
            /* renamed from: a */
            public void mo10147a(InterfaceC2322b interfaceC2322b, IOException iOException) {
                C1876b.this.f5843h = false;
                C1876b.this.f5836a = -1L;
            }

            /* JADX WARN: Removed duplicated region for block: B:48:0x012d A[Catch: all -> 0x01bd, TryCatch #6 {all -> 0x01bd, blocks: (B:10:0x001b, B:13:0x0025, B:37:0x0075, B:38:0x0081, B:40:0x009c, B:42:0x00a7, B:46:0x00bc, B:48:0x012d, B:49:0x0133, B:59:0x0156, B:63:0x015b, B:66:0x01a1, B:51:0x0134, B:52:0x014f, B:53:0x0150), top: B:9:0x001b, inners: #3 }] */
            /* JADX WARN: Removed duplicated region for block: B:60:0x0157 A[SYNTHETIC] */
            @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void mo10146a(com.bytedance.sdk.component.p173b.p174a.InterfaceC2322b r25, com.bytedance.sdk.component.p173b.p174a.AbstractC2344o r26) throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 660
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.component.video.p107a.p108a.p109a.C1876b.AnonymousClass1.mo10146a(com.bytedance.sdk.component.b.a.b, com.bytedance.sdk.component.b.a.o):void");
            }
        });
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p108a.p109a.InterfaceC1877c
    /* renamed from: a */
    public int mo10142a(long j2, byte[] bArr, int i2, int i3) throws IOException {
        try {
            if (j2 == this.f5836a) {
                return -1;
            }
            int i4 = 0;
            int i5 = 0;
            while (!this.f5842g) {
                synchronized (this.f5837b) {
                    long m10135e = m10135e();
                    if (j2 < m10135e) {
                        C1935c.m10695b("CSJ_MediaDLPlay", "read:  read " + j2 + " success");
                        this.f5844i.seek(j2);
                        i5 = this.f5844i.read(bArr, i2, i3);
                    } else {
                        C1935c.m10697b("CSJ_MediaDLPlay", "read: wait at ", Long.valueOf(j2), "  file size = ", Long.valueOf(m10135e));
                        i4 += 33;
                        this.f5837b.wait(33L);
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

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p108a.p109a.InterfaceC1877c
    /* renamed from: b */
    public void mo10144b() {
        try {
            if (!this.f5842g) {
                this.f5844i.close();
            }
            File file = this.f5838c;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.f5839d;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } finally {
            this.f5842g = true;
        }
        this.f5842g = true;
    }

    /* renamed from: e */
    private long m10135e() {
        if (m10134d()) {
            return this.f5839d.length();
        }
        return this.f5838c.length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m10138f() throws IOException {
        synchronized (this.f5837b) {
            if (m10134d()) {
                C1935c.m10697b("CSJ_MediaDLPlay", "complete: isCompleted ", this.f5845j.m10605m(), this.f5845j.m10606n());
                return;
            }
            try {
            } finally {
            }
            if (!this.f5838c.renameTo(this.f5839d)) {
                throw new IOException("Error renaming file " + this.f5838c + " to " + this.f5839d + " for completion!");
            }
            RandomAccessFile randomAccessFile = this.f5844i;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.f5844i = new RandomAccessFile(this.f5839d, "rw");
            C1935c.m10697b("CSJ_MediaDLPlay", "complete: rename ", this.f5845j.m10606n(), this.f5845j.m10605m());
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p108a.p109a.InterfaceC1877c
    /* renamed from: c */
    public long mo10145c() throws IOException {
        if (m10134d()) {
            this.f5836a = this.f5839d.length();
        } else {
            synchronized (this.f5837b) {
                int i2 = 0;
                while (this.f5836a == -2147483648L) {
                    try {
                        C1935c.m10695b("CSJ_MediaDLPlay", "totalLength: wait");
                        i2 += 15;
                        this.f5837b.wait(5L);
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
        C1935c.m10697b("CSJ_MediaDLPlay", "totalLength= ", Long.valueOf(this.f5836a));
        return this.f5836a;
    }
}
