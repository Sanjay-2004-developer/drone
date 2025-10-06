package com.bykv.p106vk.openvk.component.video.p107a.p111b;

import android.util.Log;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1885b;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1907h;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1908i;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1911l;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.AbstractC1882a;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p113b.C1886a;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p113b.C1888c;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p114c.C1891a;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p114c.C1892b;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p114c.C1893c;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p114c.C1894d;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.AbstractC1898a;
import com.bykv.p106vk.openvk.component.video.p107a.p118c.C1912a;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.p211g.C2511f;
import com.bytedance.sdk.component.p211g.C2512g;
import com.ironsource.mediationsdk.config.VersionInfo;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;

/* compiled from: ProxyTask.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.g */
/* loaded from: classes.dex */
class C1906g extends AbstractC1881a {

    /* renamed from: m */
    private final Socket f6013m;

    /* renamed from: n */
    private final c f6014n;

    /* renamed from: o */
    private final C1895d f6015o;

    /* renamed from: p */
    private volatile C1885b f6016p;

    /* renamed from: q */
    private volatile boolean f6017q;

    /* compiled from: ProxyTask.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.g$c */
    public interface c {
        /* renamed from: a */
        void mo10298a(C1906g c1906g);

        /* renamed from: b */
        void mo10299b(C1906g c1906g);
    }

    /* renamed from: a */
    private void m10318a(boolean z, int i2, int i3, int i4, int i5) {
    }

    C1906g(a aVar) {
        super(aVar.f6021a, aVar.f6022b);
        this.f6017q = true;
        this.f6013m = aVar.f6023c;
        this.f6014n = aVar.f6024d;
        this.f6015o = C1895d.m10235c();
    }

    /* renamed from: h */
    private b m10324h() {
        try {
            this.f5866i = C1908i.m10338a(this.f6013m.getInputStream());
            OutputStream outputStream = this.f6013m.getOutputStream();
            AbstractC1882a abstractC1882a = this.f5866i.f6031c.f6032a == 1 ? C1897e.f5957a : C1897e.f5958b;
            if (abstractC1882a == null) {
                if (C1897e.f5959c) {
                    Log.e("TAG_PROXY_ProxyTask", "cache is null");
                }
                return null;
            }
            this.f5858a = abstractC1882a;
            this.f5864g = this.f5866i.f6031c.f6033b;
            this.f5865h = this.f5866i.f6031c.f6034c;
            this.f5867j = new C1911l(this.f5866i.f6031c.f6038g);
            this.f5863f = this.f5866i.f6030b;
            if (C1897e.f5959c) {
                Log.i("TAG_PROXY_ProxyTask", "request from MediaPlayer:    " + this.f5866i.toString());
            }
            return new b(outputStream, this.f5866i.f6031c.f6035d);
        } catch (C1908i.d e2) {
            C1912a.m10367a(this.f6013m);
            if (C1897e.f5959c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
            }
            m10175a(this.f5858a == null ? null : Boolean.valueOf(m10181g()), this.f5864g, e2);
            return null;
        } catch (IOException e3) {
            C1912a.m10367a(this.f6013m);
            if (C1897e.f5959c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e3));
            }
            m10175a(this.f5858a == null ? null : Boolean.valueOf(m10181g()), this.f5864g, e3);
            return null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        C1886a m10227a;
        b m10324h = m10324h();
        if (m10324h == null) {
            return;
        }
        c cVar = this.f6014n;
        if (cVar != null) {
            cVar.mo10298a(this);
        }
        this.f5858a.mo10182a(this.f5865h);
        if (C1897e.f5964h != 0 && ((m10227a = this.f5859b.m10227a(this.f5865h, this.f5866i.f6031c.f6032a)) == null || this.f5858a.mo10184c(this.f5865h).length() < m10227a.f5913c)) {
            this.f6015o.m10242a(m10181g(), this.f5865h);
        }
        try {
            m10319a(m10324h);
        } catch (C1891a e2) {
            if (C1897e.f5959c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
            }
        } catch (Throwable th) {
            if (C1897e.f5959c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(th));
            }
        }
        this.f5858a.mo10183b(this.f5865h);
        this.f6015o.m10242a(m10181g(), null);
        mo10173a();
        C1912a.m10367a(this.f6013m);
        c cVar2 = this.f6014n;
        if (cVar2 != null) {
            cVar2.mo10299b(this);
        }
    }

    /* renamed from: a */
    private boolean m10319a(b bVar) throws C1891a {
        while (this.f5867j.m10347a()) {
            m10179e();
            C1911l.a m10348b = this.f5867j.m10348b();
            try {
                m10317a(bVar, m10348b);
                return true;
            } catch (C1892b e2) {
                if (C1897e.f5959c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
                }
                return false;
            } catch (C1893c e3) {
                m10348b.m10349a();
                m10175a(Boolean.valueOf(m10181g()), this.f5864g, e3);
            } catch (C1894d e4) {
                if (C1897e.f5959c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e4));
                }
                return true;
            } catch (C1907h.a e5) {
                if (C1897e.f5959c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e5));
                }
                this.f6017q = false;
                m10175a(Boolean.valueOf(m10181g()), this.f5864g, e5);
            } catch (IOException e6) {
                if (e6 instanceof SocketTimeoutException) {
                    m10348b.m10350b();
                }
                if (m10176b()) {
                    if (C1897e.f5959c) {
                        if ("Canceled".equalsIgnoreCase(e6.getMessage())) {
                            Log.w("TAG_PROXY_ProxyTask", "okhttp call canceled");
                        } else {
                            Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e6));
                        }
                    }
                } else {
                    m10175a(Boolean.valueOf(m10181g()), this.f5864g, e6);
                }
            } catch (Exception e7) {
                if (C1897e.f5959c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e7));
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m10317a(b bVar, C1911l.a aVar) throws C1894d, IOException, C1907h.a, C1891a, C1892b {
        if (VersionInfo.GIT_BRANCH.equalsIgnoreCase(this.f5866i.f6029a.f6041a)) {
            m10321b(bVar, aVar);
        } else {
            m10322c(bVar, aVar);
        }
    }

    /* renamed from: b */
    private void m10321b(b bVar, C1911l.a aVar) throws IOException, C1894d {
        byte[] m10320a = m10320a(this.f5859b.m10227a(this.f5865h, this.f5866i.f6031c.f6032a), bVar, aVar);
        if (m10320a == null) {
            return;
        }
        bVar.m10330a(m10320a, 0, m10320a.length);
    }

    /* renamed from: c */
    private void m10322c(b bVar, C1911l.a aVar) throws C1907h.a, C1894d, IOException, C1891a, C1892b {
        if (this.f6017q) {
            File mo10184c = this.f5858a.mo10184c(this.f5865h);
            long length = mo10184c.length();
            C1886a m10227a = this.f5859b.m10227a(this.f5865h, this.f5866i.f6031c.f6032a);
            int m10332b = bVar.m10332b();
            long j2 = length - m10332b;
            int i2 = (int) j2;
            int i3 = m10227a == null ? -1 : m10227a.f5913c;
            if (length > bVar.m10332b()) {
                if (C1897e.f5959c) {
                    Log.i("TAG_PROXY_ProxyTask", "cache hit, remainSize: " + j2);
                }
                m10318a(true, i2, i3, (int) length, m10332b);
                m10316a(m10227a, mo10184c, bVar, aVar);
                return;
            }
            m10318a(false, i2, i3, (int) length, m10332b);
        } else {
            m10318a(false, 0, 0, 0, bVar.m10332b());
        }
        m10323d(bVar, aVar);
    }

    /* renamed from: a */
    private byte[] m10320a(C1886a c1886a, b bVar, C1911l.a aVar) throws IOException {
        if (c1886a != null) {
            if (C1897e.f5959c) {
                Log.i("TAG_PROXY_ProxyTask", "get header from db");
            }
            return C1912a.m10356a(c1886a, bVar.m10332b()).getBytes(C1912a.f6058a);
        }
        AbstractC1898a a2 = m10172a(aVar, 0, -1, VersionInfo.GIT_BRANCH);
        if (a2 == null) {
            return null;
        }
        try {
            String m10358a = C1912a.m10358a(a2, false, false);
            if (m10358a != null) {
                throw new C1893c(m10358a + ", rawKey: " + this.f5864g + ", url: " + aVar);
            }
            C1886a m10354a = C1912a.m10354a(a2, this.f5859b, this.f5865h, this.f5866i.f6031c.f6032a);
            if (C1897e.f5959c) {
                Log.w("TAG_PROXY_ProxyTask", "get header from network");
            }
            return C1912a.m10356a(m10354a, bVar.m10332b()).getBytes(C1912a.f6058a);
        } finally {
            C1912a.m10363a(a2.mo10264d());
        }
    }

    /* renamed from: a */
    private void m10316a(C1886a c1886a, File file, b bVar, C1911l.a aVar) throws IOException, C1894d, C1907h.a, C1891a, C1892b {
        final C2512g c2512g;
        C1907h c1907h;
        C1885b c1885b;
        if (!bVar.m10331a()) {
            byte[] m10320a = m10320a(c1886a, bVar, aVar);
            m10179e();
            if (m10320a == null) {
                return;
            } else {
                bVar.m10330a(m10320a, 0, m10320a.length);
            }
        }
        C1907h c1907h2 = null;
        if (c1886a == null && (c1886a = this.f5859b.m10227a(this.f5865h, this.f5866i.f6031c.f6032a)) == null) {
            if (C1897e.f5959c) {
                Log.e("TAG_PROXY_ProxyTask", "failed to get video header info from db");
            }
            m10320a((C1886a) null, bVar, aVar);
            c1886a = this.f5859b.m10227a(this.f5865h, this.f5866i.f6031c.f6032a);
            if (c1886a == null) {
                throw new C1893c("failed to get header, rawKey: " + this.f5864g + ", url: " + aVar);
            }
        }
        if (file.length() >= c1886a.f5913c || !((c1885b = this.f6016p) == null || c1885b.m10176b() || c1885b.m10178d())) {
            c2512g = null;
        } else {
            C1885b m10218a = new C1885b.a().m10210a(this.f5858a).m10212a(this.f5859b).m10216a(this.f5864g).m10219b(this.f5865h).m10214a(new C1911l(aVar.f6055a)).m10217a(this.f5863f).m10213a(this.f5866i).m10211a(new C1885b.b() { // from class: com.bykv.vk.openvk.component.video.a.b.g.1
                @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.C1885b.b
                /* renamed from: a */
                public void mo10220a(C1885b c1885b2) {
                    C1906g.this.f5860c.addAndGet(c1885b2.f5860c.get());
                    C1906g.this.f5861d.addAndGet(c1885b2.f5861d.get());
                    synchronized (c1885b2.f5895m) {
                        c1885b2.f5895m.notifyAll();
                    }
                    if (c1885b2.m10178d()) {
                        C1906g.this.f6015o.m10242a(C1906g.this.m10181g(), null);
                    }
                }
            }).m10218a();
            this.f6016p = m10218a;
            c2512g = new C2512g(m10218a, null, 10, 1);
            C2511f.m13401b(new AbstractRunnableC2513h("processCacheNetWorkConcurrent") { // from class: com.bykv.vk.openvk.component.video.a.b.g.2
                @Override // java.lang.Runnable
                public void run() {
                    c2512g.run();
                }
            });
            if (C1897e.f5959c) {
                Log.e("TAG_PROXY_ProxyTask", "fire download in process cache task");
            }
        }
        byte[] bArr = new byte[8192];
        try {
            c1907h = new C1907h(file, "r");
        } catch (Throwable th) {
            th = th;
        }
        try {
            c1907h.m10336a(bVar.m10332b());
            int min = this.f5866i.f6031c.f6036e > 0 ? Math.min(c1886a.f5913c, this.f5866i.f6031c.f6036e) : c1886a.f5913c;
            while (bVar.m10332b() < min) {
                m10179e();
                int m10334a = c1907h.m10334a(bArr);
                if (m10334a <= 0) {
                    C1885b c1885b2 = this.f6016p;
                    if (c1885b2 != null) {
                        C1892b m10208i = c1885b2.m10208i();
                        if (m10208i != null) {
                            throw m10208i;
                        }
                        C1907h.a m10207h = c1885b2.m10207h();
                        if (m10207h != null) {
                            throw m10207h;
                        }
                    }
                    if (c1885b2 != null && !c1885b2.m10176b() && !c1885b2.m10178d()) {
                        m10179e();
                        synchronized (c1885b2.f5895m) {
                            try {
                                c1885b2.f5895m.wait(1000L);
                            } catch (InterruptedException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    if (C1897e.f5959c) {
                        Log.e("TAG_PROXY_ProxyTask", "download task has finished!!!");
                    }
                    throw new C1893c("illegal state download task has finished, rawKey: " + this.f5864g + ", url: " + aVar);
                }
                bVar.m10333b(bArr, 0, m10334a);
                m10179e();
            }
            if (C1897e.f5959c) {
                Log.i("TAG_PROXY_ProxyTask", "read cache file complete: " + bVar.m10332b() + ", " + min);
            }
            m10177c();
            c1907h.m10335a();
            if (c2512g != null) {
                try {
                    c2512g.get();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        } catch (Throwable th3) {
            th = th3;
            c1907h2 = c1907h;
            if (c1907h2 != null) {
                c1907h2.m10335a();
            }
            if (c2512g != null) {
                try {
                    c2512g.get();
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
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m10323d(com.bykv.p106vk.openvk.component.video.p107a.p111b.C1906g.b r17, com.bykv.p106vk.openvk.component.video.p107a.p111b.C1911l.a r18) throws com.bykv.p106vk.openvk.component.video.p107a.p111b.p114c.C1894d, java.io.IOException, com.bykv.p106vk.openvk.component.video.p107a.p111b.p114c.C1891a, com.bykv.p106vk.openvk.component.video.p107a.p111b.p114c.C1892b {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.component.video.p107a.p111b.C1906g.m10323d(com.bykv.vk.openvk.component.video.a.b.g$b, com.bykv.vk.openvk.component.video.a.b.l$a):void");
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.AbstractC1881a
    /* renamed from: a */
    public void mo10173a() {
        super.mo10173a();
        m10325i();
    }

    /* renamed from: i */
    private void m10325i() {
        C1885b c1885b = this.f6016p;
        this.f6016p = null;
        if (c1885b != null) {
            c1885b.mo10173a();
        }
    }

    /* compiled from: ProxyTask.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.g$b */
    private static class b {

        /* renamed from: a */
        private final OutputStream f6025a;

        /* renamed from: b */
        private int f6026b;

        /* renamed from: c */
        private boolean f6027c;

        b(OutputStream outputStream, int i2) {
            this.f6025a = outputStream;
            this.f6026b = i2;
        }

        /* renamed from: a */
        boolean m10331a() {
            return this.f6027c;
        }

        /* renamed from: a */
        void m10330a(byte[] bArr, int i2, int i3) throws C1894d {
            if (this.f6027c) {
                return;
            }
            try {
                this.f6025a.write(bArr, i2, i3);
                this.f6027c = true;
            } catch (IOException e2) {
                throw new C1894d(e2);
            }
        }

        /* renamed from: b */
        void m10333b(byte[] bArr, int i2, int i3) throws C1894d {
            try {
                this.f6025a.write(bArr, i2, i3);
                this.f6026b += i3;
            } catch (IOException e2) {
                throw new C1894d(e2);
            }
        }

        /* renamed from: b */
        int m10332b() {
            return this.f6026b;
        }
    }

    /* compiled from: ProxyTask.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.g$a */
    static final class a {

        /* renamed from: a */
        AbstractC1882a f6021a;

        /* renamed from: b */
        C1888c f6022b;

        /* renamed from: c */
        Socket f6023c;

        /* renamed from: d */
        c f6024d;

        a() {
        }

        /* renamed from: a */
        a m10326a(C1888c c1888c) {
            if (c1888c == null) {
                throw new IllegalArgumentException("db == null");
            }
            this.f6022b = c1888c;
            return this;
        }

        /* renamed from: a */
        a m10328a(Socket socket) {
            if (socket == null) {
                throw new IllegalArgumentException("socket == null");
            }
            this.f6023c = socket;
            return this;
        }

        /* renamed from: a */
        a m10327a(c cVar) {
            this.f6024d = cVar;
            return this;
        }

        /* renamed from: a */
        C1906g m10329a() {
            if (this.f6022b == null || this.f6023c == null) {
                throw new IllegalArgumentException();
            }
            return new C1906g(this);
        }
    }
}
