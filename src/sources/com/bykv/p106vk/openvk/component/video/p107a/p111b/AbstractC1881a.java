package com.bykv.p106vk.openvk.component.video.p107a.p111b;

import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1908i;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1911l;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.AbstractC1882a;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.C1883b;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p113b.C1888c;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p114c.C1891a;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p115d.InterfaceC1896a;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.AbstractC1898a;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.C1900c;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.C1902e;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.InterfaceC1899b;
import com.bykv.p106vk.openvk.component.video.p107a.p118c.C1912a;
import com.google.common.net.HttpHeaders;
import com.ironsource.mediationsdk.config.VersionInfo;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: AbsTask.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.a */
/* loaded from: classes.dex */
abstract class AbstractC1881a implements InterfaceRunnableC1910k {

    /* renamed from: m */
    private static final AtomicLong f5857m = new AtomicLong();

    /* renamed from: a */
    protected volatile AbstractC1882a f5858a;

    /* renamed from: b */
    protected final C1888c f5859b;

    /* renamed from: e */
    protected InterfaceC1896a f5862e;

    /* renamed from: f */
    protected volatile List<C1908i.b> f5863f;

    /* renamed from: g */
    protected volatile String f5864g;

    /* renamed from: h */
    protected volatile String f5865h;

    /* renamed from: i */
    protected volatile C1908i f5866i;

    /* renamed from: j */
    protected volatile C1911l f5867j;

    /* renamed from: c */
    protected final AtomicInteger f5860c = new AtomicInteger();

    /* renamed from: d */
    protected final AtomicLong f5861d = new AtomicLong();

    /* renamed from: k */
    protected volatile boolean f5868k = false;

    /* renamed from: l */
    public final long f5869l = f5857m.incrementAndGet();

    /* renamed from: n */
    private final AtomicInteger f5870n = new AtomicInteger(0);

    /* renamed from: o */
    private int f5871o = -1;

    /* renamed from: a */
    protected void m10175a(Boolean bool, String str, Throwable th) {
    }

    public AbstractC1881a(AbstractC1882a abstractC1882a, C1888c c1888c) {
        this.f5858a = abstractC1882a;
        this.f5859b = c1888c;
    }

    /* renamed from: a */
    public void mo10173a() {
        this.f5870n.compareAndSet(0, 1);
    }

    /* renamed from: b */
    public boolean m10176b() {
        return this.f5870n.get() == 1;
    }

    /* renamed from: c */
    protected void m10177c() {
        this.f5870n.compareAndSet(0, 2);
    }

    /* renamed from: d */
    public boolean m10178d() {
        return this.f5870n.get() == 2;
    }

    /* renamed from: e */
    protected void m10179e() throws C1891a {
        if (m10176b()) {
            throw new C1891a();
        }
    }

    /* renamed from: a */
    protected AbstractC1898a m10172a(C1911l.a aVar, int i2, int i3, String str) throws IOException {
        InterfaceC1899b m10270b = C1900c.m10269a().m10270b();
        C1902e c1902e = new C1902e();
        HashMap hashMap = new HashMap();
        c1902e.f5973b = aVar.f6055a;
        c1902e.f5972a = 0;
        if (VersionInfo.GIT_BRANCH.equalsIgnoreCase(str)) {
            c1902e.f5972a = 4;
        }
        List<C1908i.b> list = this.f5863f;
        if (list != null && !list.isEmpty()) {
            for (C1908i.b bVar : list) {
                if (!"Range".equalsIgnoreCase(bVar.f6039a) && !HttpHeaders.CONNECTION.equalsIgnoreCase(bVar.f6039a) && !"Proxy-Connection".equalsIgnoreCase(bVar.f6039a) && !HttpHeaders.HOST.equalsIgnoreCase(bVar.f6039a)) {
                    hashMap.put(bVar.f6039a, bVar.f6040b);
                }
            }
        }
        String m10355a = C1912a.m10355a(i2, i3);
        if (m10355a != null) {
            hashMap.put("Range", m10355a);
        }
        if (C1897e.f5962f) {
            hashMap.put(HttpHeaders.CACHE_CONTROL, "no-cache");
        }
        C1895d m10235c = C1895d.m10235c();
        C1904f m10274a = C1904f.m10274a();
        boolean z = this.f5866i == null;
        C1890c m10236a = z ? m10235c.m10236a() : m10274a.m10295b();
        C1890c m10246b = z ? m10235c.m10246b() : m10274a.m10296c();
        if (m10236a != null || m10246b != null) {
            if (m10236a != null) {
                c1902e.f5974c = m10236a.m10231a(aVar.f6056b);
            }
            if (m10246b != null) {
                c1902e.f5975d = m10246b.m10231a(aVar.f6056b);
            }
        }
        c1902e.f5976e = hashMap;
        if (this.f5868k) {
            this.f5868k = false;
            return null;
        }
        return m10270b.mo10268a(c1902e);
    }

    /* renamed from: f */
    protected int m10180f() {
        if (this.f5866i != null) {
            return this.f5866i.f6031c.f6032a;
        }
        return this.f5858a instanceof C1883b ? 1 : 0;
    }

    /* renamed from: g */
    protected boolean m10181g() {
        return m10180f() == 1;
    }

    /* renamed from: a */
    protected void m10174a(int i2, int i3) {
        if (i2 <= 0 || i3 < 0) {
            return;
        }
        int i4 = C1897e.f5963g;
        int m10180f = m10180f();
        if (i4 == 1 || (i4 == 2 && m10180f == 1)) {
            int i5 = (int) ((i3 / i2) * 100.0f);
            if (i5 > 100) {
                i5 = 100;
            }
            synchronized (this) {
                if (i5 <= this.f5871o) {
                    return;
                }
                this.f5871o = i5;
                C1912a.m10365a(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.b.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AbstractC1881a.this.f5862e != null) {
                            AbstractC1881a.this.f5862e.m10248a(AbstractC1881a.this.f5867j, AbstractC1881a.this.f5871o);
                        }
                    }
                });
            }
        }
    }
}
