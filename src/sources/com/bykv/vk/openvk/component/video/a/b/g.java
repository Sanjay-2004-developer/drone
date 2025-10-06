package com.bykv.vk.openvk.component.video.a.b;

import android.util.Log;
import com.bykv.vk.openvk.component.video.a.b.b;
import com.bykv.vk.openvk.component.video.a.b.h;
import com.bykv.vk.openvk.component.video.a.b.i;
import com.bykv.vk.openvk.component.video.a.b.l;
import com.ironsource.mediationsdk.config.VersionInfo;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;

/* compiled from: ProxyTask.java */
/* loaded from: classes.dex */
class g extends com.bykv.vk.openvk.component.video.a.b.a {

    /* renamed from: m, reason: collision with root package name */
    private final Socket f1570m;

    /* renamed from: n, reason: collision with root package name */
    private final c f1571n;

    /* renamed from: o, reason: collision with root package name */
    private final d f1572o;

    /* renamed from: p, reason: collision with root package name */
    private volatile com.bykv.vk.openvk.component.video.a.b.b f1573p;

    /* renamed from: q, reason: collision with root package name */
    private volatile boolean f1574q;

    /* compiled from: ProxyTask.java */
    public interface c {
        void a(g gVar);

        void b(g gVar);
    }

    private void a(boolean z, int i2, int i3, int i4, int i5) {
    }

    g(a aVar) {
        super(aVar.f1578a, aVar.f1579b);
        this.f1574q = true;
        this.f1570m = aVar.f1580c;
        this.f1571n = aVar.f1581d;
        this.f1572o = d.c();
    }

    private b h() {
        try {
            this.f1423i = i.a(this.f1570m.getInputStream());
            OutputStream outputStream = this.f1570m.getOutputStream();
            com.bykv.vk.openvk.component.video.a.b.a.a aVar = this.f1423i.f1588c.f1589a == 1 ? e.f1514a : e.f1515b;
            if (aVar == null) {
                if (e.f1516c) {
                    Log.e("TAG_PROXY_ProxyTask", "cache is null");
                }
                return null;
            }
            this.f1415a = aVar;
            this.f1421g = this.f1423i.f1588c.f1590b;
            this.f1422h = this.f1423i.f1588c.f1591c;
            this.f1424j = new l(this.f1423i.f1588c.f1595g);
            this.f1420f = this.f1423i.f1587b;
            if (e.f1516c) {
                Log.i("TAG_PROXY_ProxyTask", "request from MediaPlayer:    " + this.f1423i.toString());
            }
            return new b(outputStream, this.f1423i.f1588c.f1592d);
        } catch (i.d e2) {
            com.bykv.vk.openvk.component.video.a.c.a.a(this.f1570m);
            if (e.f1516c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
            }
            a(this.f1415a == null ? null : Boolean.valueOf(g()), this.f1421g, e2);
            return null;
        } catch (IOException e3) {
            com.bykv.vk.openvk.component.video.a.c.a.a(this.f1570m);
            if (e.f1516c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e3));
            }
            a(this.f1415a == null ? null : Boolean.valueOf(g()), this.f1421g, e3);
            return null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        com.bykv.vk.openvk.component.video.a.b.b.a a2;
        b h2 = h();
        if (h2 == null) {
            return;
        }
        c cVar = this.f1571n;
        if (cVar != null) {
            cVar.a(this);
        }
        this.f1415a.a(this.f1422h);
        if (e.f1521h != 0 && ((a2 = this.f1416b.a(this.f1422h, this.f1423i.f1588c.f1589a)) == null || this.f1415a.c(this.f1422h).length() < a2.f1470c)) {
            this.f1572o.a(g(), this.f1422h);
        }
        try {
            a(h2);
        } catch (com.bykv.vk.openvk.component.video.a.b.c.a e2) {
            if (e.f1516c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
            }
        } catch (Throwable th) {
            if (e.f1516c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(th));
            }
        }
        this.f1415a.b(this.f1422h);
        this.f1572o.a(g(), null);
        a();
        com.bykv.vk.openvk.component.video.a.c.a.a(this.f1570m);
        c cVar2 = this.f1571n;
        if (cVar2 != null) {
            cVar2.b(this);
        }
    }

    private boolean a(b bVar) throws com.bykv.vk.openvk.component.video.a.b.c.a {
        while (this.f1424j.a()) {
            e();
            l.a b2 = this.f1424j.b();
            try {
                a(bVar, b2);
                return true;
            } catch (com.bykv.vk.openvk.component.video.a.b.c.b e2) {
                if (e.f1516c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
                }
                return false;
            } catch (com.bykv.vk.openvk.component.video.a.b.c.c e3) {
                b2.a();
                a(Boolean.valueOf(g()), this.f1421g, e3);
            } catch (com.bykv.vk.openvk.component.video.a.b.c.d e4) {
                if (e.f1516c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e4));
                }
                return true;
            } catch (h.a e5) {
                if (e.f1516c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e5));
                }
                this.f1574q = false;
                a(Boolean.valueOf(g()), this.f1421g, e5);
            } catch (IOException e6) {
                if (e6 instanceof SocketTimeoutException) {
                    b2.b();
                }
                if (b()) {
                    if (e.f1516c) {
                        if ("Canceled".equalsIgnoreCase(e6.getMessage())) {
                            Log.w("TAG_PROXY_ProxyTask", "okhttp call canceled");
                        } else {
                            Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e6));
                        }
                    }
                } else {
                    a(Boolean.valueOf(g()), this.f1421g, e6);
                }
            } catch (Exception e7) {
                if (e.f1516c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e7));
                }
            }
        }
        return false;
    }

    private void a(b bVar, l.a aVar) throws com.bykv.vk.openvk.component.video.a.b.c.d, IOException, h.a, com.bykv.vk.openvk.component.video.a.b.c.a, com.bykv.vk.openvk.component.video.a.b.c.b {
        if (VersionInfo.GIT_BRANCH.equalsIgnoreCase(this.f1423i.f1586a.f1598a)) {
            b(bVar, aVar);
        } else {
            c(bVar, aVar);
        }
    }

    private void b(b bVar, l.a aVar) throws IOException, com.bykv.vk.openvk.component.video.a.b.c.d {
        byte[] a2 = a(this.f1416b.a(this.f1422h, this.f1423i.f1588c.f1589a), bVar, aVar);
        if (a2 == null) {
            return;
        }
        bVar.a(a2, 0, a2.length);
    }

    private void c(b bVar, l.a aVar) throws h.a, com.bykv.vk.openvk.component.video.a.b.c.d, IOException, com.bykv.vk.openvk.component.video.a.b.c.a, com.bykv.vk.openvk.component.video.a.b.c.b {
        if (this.f1574q) {
            File c2 = this.f1415a.c(this.f1422h);
            long length = c2.length();
            com.bykv.vk.openvk.component.video.a.b.b.a a2 = this.f1416b.a(this.f1422h, this.f1423i.f1588c.f1589a);
            int b2 = bVar.b();
            long j2 = length - b2;
            int i2 = (int) j2;
            int i3 = a2 == null ? -1 : a2.f1470c;
            if (length > bVar.b()) {
                if (e.f1516c) {
                    Log.i("TAG_PROXY_ProxyTask", "cache hit, remainSize: " + j2);
                }
                a(true, i2, i3, (int) length, b2);
                a(a2, c2, bVar, aVar);
                return;
            }
            a(false, i2, i3, (int) length, b2);
        } else {
            a(false, 0, 0, 0, bVar.b());
        }
        d(bVar, aVar);
    }

    private byte[] a(com.bykv.vk.openvk.component.video.a.b.b.a aVar, b bVar, l.a aVar2) throws IOException {
        if (aVar != null) {
            if (e.f1516c) {
                Log.i("TAG_PROXY_ProxyTask", "get header from db");
            }
            return com.bykv.vk.openvk.component.video.a.c.a.a(aVar, bVar.b()).getBytes(com.bykv.vk.openvk.component.video.a.c.a.f1615a);
        }
        com.bykv.vk.openvk.component.video.a.b.e.a a2 = a(aVar2, 0, -1, VersionInfo.GIT_BRANCH);
        if (a2 == null) {
            return null;
        }
        try {
            String a3 = com.bykv.vk.openvk.component.video.a.c.a.a(a2, false, false);
            if (a3 != null) {
                throw new com.bykv.vk.openvk.component.video.a.b.c.c(a3 + ", rawKey: " + this.f1421g + ", url: " + aVar2);
            }
            com.bykv.vk.openvk.component.video.a.b.b.a a4 = com.bykv.vk.openvk.component.video.a.c.a.a(a2, this.f1416b, this.f1422h, this.f1423i.f1588c.f1589a);
            if (e.f1516c) {
                Log.w("TAG_PROXY_ProxyTask", "get header from network");
            }
            return com.bykv.vk.openvk.component.video.a.c.a.a(a4, bVar.b()).getBytes(com.bykv.vk.openvk.component.video.a.c.a.f1615a);
        } finally {
            com.bykv.vk.openvk.component.video.a.c.a.a(a2.d());
        }
    }

    private void a(com.bykv.vk.openvk.component.video.a.b.b.a aVar, File file, b bVar, l.a aVar2) throws IOException, com.bykv.vk.openvk.component.video.a.b.c.d, h.a, com.bykv.vk.openvk.component.video.a.b.c.a, com.bykv.vk.openvk.component.video.a.b.c.b {
        final com.bytedance.sdk.component.g.g gVar;
        h hVar;
        com.bykv.vk.openvk.component.video.a.b.b bVar2;
        if (!bVar.a()) {
            byte[] a2 = a(aVar, bVar, aVar2);
            e();
            if (a2 == null) {
                return;
            } else {
                bVar.a(a2, 0, a2.length);
            }
        }
        h hVar2 = null;
        if (aVar == null && (aVar = this.f1416b.a(this.f1422h, this.f1423i.f1588c.f1589a)) == null) {
            if (e.f1516c) {
                Log.e("TAG_PROXY_ProxyTask", "failed to get video header info from db");
            }
            a((com.bykv.vk.openvk.component.video.a.b.b.a) null, bVar, aVar2);
            aVar = this.f1416b.a(this.f1422h, this.f1423i.f1588c.f1589a);
            if (aVar == null) {
                throw new com.bykv.vk.openvk.component.video.a.b.c.c("failed to get header, rawKey: " + this.f1421g + ", url: " + aVar2);
            }
        }
        if (file.length() >= aVar.f1470c || !((bVar2 = this.f1573p) == null || bVar2.b() || bVar2.d())) {
            gVar = null;
        } else {
            com.bykv.vk.openvk.component.video.a.b.b a3 = new b.a().a(this.f1415a).a(this.f1416b).a(this.f1421g).b(this.f1422h).a(new l(aVar2.f1612a)).a(this.f1420f).a(this.f1423i).a(new b.InterfaceC0093b() { // from class: com.bykv.vk.openvk.component.video.a.b.g.1
                @Override // com.bykv.vk.openvk.component.video.a.b.b.InterfaceC0093b
                public void a(com.bykv.vk.openvk.component.video.a.b.b bVar3) {
                    g.this.f1417c.addAndGet(bVar3.f1417c.get());
                    g.this.f1418d.addAndGet(bVar3.f1418d.get());
                    synchronized (bVar3.f1452m) {
                        bVar3.f1452m.notifyAll();
                    }
                    if (bVar3.d()) {
                        g.this.f1572o.a(g.this.g(), null);
                    }
                }
            }).a();
            this.f1573p = a3;
            gVar = new com.bytedance.sdk.component.g.g(a3, null, 10, 1);
            com.bytedance.sdk.component.g.f.b(new com.bytedance.sdk.component.g.h("processCacheNetWorkConcurrent") { // from class: com.bykv.vk.openvk.component.video.a.b.g.2
                @Override // java.lang.Runnable
                public void run() {
                    gVar.run();
                }
            });
            if (e.f1516c) {
                Log.e("TAG_PROXY_ProxyTask", "fire download in process cache task");
            }
        }
        byte[] bArr = new byte[8192];
        try {
            hVar = new h(file, "r");
        } catch (Throwable th) {
            th = th;
        }
        try {
            hVar.a(bVar.b());
            int min = this.f1423i.f1588c.f1593e > 0 ? Math.min(aVar.f1470c, this.f1423i.f1588c.f1593e) : aVar.f1470c;
            while (bVar.b() < min) {
                e();
                int a4 = hVar.a(bArr);
                if (a4 <= 0) {
                    com.bykv.vk.openvk.component.video.a.b.b bVar3 = this.f1573p;
                    if (bVar3 != null) {
                        com.bykv.vk.openvk.component.video.a.b.c.b i2 = bVar3.i();
                        if (i2 != null) {
                            throw i2;
                        }
                        h.a h2 = bVar3.h();
                        if (h2 != null) {
                            throw h2;
                        }
                    }
                    if (bVar3 != null && !bVar3.b() && !bVar3.d()) {
                        e();
                        synchronized (bVar3.f1452m) {
                            try {
                                bVar3.f1452m.wait(1000L);
                            } catch (InterruptedException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    if (e.f1516c) {
                        Log.e("TAG_PROXY_ProxyTask", "download task has finished!!!");
                    }
                    throw new com.bykv.vk.openvk.component.video.a.b.c.c("illegal state download task has finished, rawKey: " + this.f1421g + ", url: " + aVar2);
                }
                bVar.b(bArr, 0, a4);
                e();
            }
            if (e.f1516c) {
                Log.i("TAG_PROXY_ProxyTask", "read cache file complete: " + bVar.b() + ", " + min);
            }
            c();
            hVar.a();
            if (gVar != null) {
                try {
                    gVar.get();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        } catch (Throwable th3) {
            th = th3;
            hVar2 = hVar;
            if (hVar2 != null) {
                hVar2.a();
            }
            if (gVar != null) {
                try {
                    gVar.get();
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0108 A[Catch: all -> 0x0126, TRY_LEAVE, TryCatch #2 {all -> 0x0126, blocks: (B:35:0x00f3, B:36:0x0104, B:38:0x0108, B:99:0x0100), top: B:30:0x00df }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016c A[Catch: all -> 0x01d8, TryCatch #3 {all -> 0x01d8, blocks: (B:47:0x0166, B:49:0x016c, B:51:0x0171, B:54:0x01a3, B:56:0x01ac, B:62:0x017e, B:79:0x01b0, B:81:0x01b4, B:82:0x01b9, B:58:0x0178), top: B:46:0x0166, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b0 A[EDGE_INSN: B:78:0x01b0->B:79:0x01b0 BREAK  A[LOOP:0: B:46:0x0166->B:56:0x01ac], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b4 A[Catch: all -> 0x01d8, TryCatch #3 {all -> 0x01d8, blocks: (B:47:0x0166, B:49:0x016c, B:51:0x0171, B:54:0x01a3, B:56:0x01ac, B:62:0x017e, B:79:0x01b0, B:81:0x01b4, B:82:0x01b9, B:58:0x0178), top: B:46:0x0166, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015b A[Catch: all -> 0x01dc, TryCatch #6 {all -> 0x01dc, blocks: (B:41:0x014b, B:44:0x015d, B:92:0x015b), top: B:40:0x014b }] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.bykv.vk.openvk.component.video.a.b.h] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v17, types: [com.bykv.vk.openvk.component.video.a.b.h] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.bykv.vk.openvk.component.video.a.b.h] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d(com.bykv.vk.openvk.component.video.a.b.g.b r17, com.bykv.vk.openvk.component.video.a.b.l.a r18) throws com.bykv.vk.openvk.component.video.a.b.c.d, java.io.IOException, com.bykv.vk.openvk.component.video.a.b.c.a, com.bykv.vk.openvk.component.video.a.b.c.b {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.component.video.a.b.g.d(com.bykv.vk.openvk.component.video.a.b.g$b, com.bykv.vk.openvk.component.video.a.b.l$a):void");
    }

    @Override // com.bykv.vk.openvk.component.video.a.b.a
    public void a() {
        super.a();
        i();
    }

    private void i() {
        com.bykv.vk.openvk.component.video.a.b.b bVar = this.f1573p;
        this.f1573p = null;
        if (bVar != null) {
            bVar.a();
        }
    }

    /* compiled from: ProxyTask.java */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private final OutputStream f1582a;

        /* renamed from: b, reason: collision with root package name */
        private int f1583b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f1584c;

        b(OutputStream outputStream, int i2) {
            this.f1582a = outputStream;
            this.f1583b = i2;
        }

        boolean a() {
            return this.f1584c;
        }

        void a(byte[] bArr, int i2, int i3) throws com.bykv.vk.openvk.component.video.a.b.c.d {
            if (this.f1584c) {
                return;
            }
            try {
                this.f1582a.write(bArr, i2, i3);
                this.f1584c = true;
            } catch (IOException e2) {
                throw new com.bykv.vk.openvk.component.video.a.b.c.d(e2);
            }
        }

        void b(byte[] bArr, int i2, int i3) throws com.bykv.vk.openvk.component.video.a.b.c.d {
            try {
                this.f1582a.write(bArr, i2, i3);
                this.f1583b += i3;
            } catch (IOException e2) {
                throw new com.bykv.vk.openvk.component.video.a.b.c.d(e2);
            }
        }

        int b() {
            return this.f1583b;
        }
    }

    /* compiled from: ProxyTask.java */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        com.bykv.vk.openvk.component.video.a.b.a.a f1578a;

        /* renamed from: b, reason: collision with root package name */
        com.bykv.vk.openvk.component.video.a.b.b.c f1579b;

        /* renamed from: c, reason: collision with root package name */
        Socket f1580c;

        /* renamed from: d, reason: collision with root package name */
        c f1581d;

        a() {
        }

        a a(com.bykv.vk.openvk.component.video.a.b.b.c cVar) {
            if (cVar == null) {
                throw new IllegalArgumentException("db == null");
            }
            this.f1579b = cVar;
            return this;
        }

        a a(Socket socket) {
            if (socket == null) {
                throw new IllegalArgumentException("socket == null");
            }
            this.f1580c = socket;
            return this;
        }

        a a(c cVar) {
            this.f1581d = cVar;
            return this;
        }

        g a() {
            if (this.f1579b == null || this.f1580c == null) {
                throw new IllegalArgumentException();
            }
            return new g(this);
        }
    }
}
