package com.bykv.vk.openvk.component.video.a.b;

import com.bykv.vk.openvk.component.video.a.b.i;
import com.bykv.vk.openvk.component.video.a.b.l;
import com.google.common.net.HttpHeaders;
import com.ironsource.mediationsdk.config.VersionInfo;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: AbsTask.java */
/* loaded from: classes.dex */
abstract class a implements k {

    /* renamed from: m, reason: collision with root package name */
    private static final AtomicLong f1414m = new AtomicLong();

    /* renamed from: a, reason: collision with root package name */
    protected volatile com.bykv.vk.openvk.component.video.a.b.a.a f1415a;

    /* renamed from: b, reason: collision with root package name */
    protected final com.bykv.vk.openvk.component.video.a.b.b.c f1416b;

    /* renamed from: e, reason: collision with root package name */
    protected com.bykv.vk.openvk.component.video.a.b.d.a f1419e;

    /* renamed from: f, reason: collision with root package name */
    protected volatile List<i.b> f1420f;

    /* renamed from: g, reason: collision with root package name */
    protected volatile String f1421g;

    /* renamed from: h, reason: collision with root package name */
    protected volatile String f1422h;

    /* renamed from: i, reason: collision with root package name */
    protected volatile i f1423i;

    /* renamed from: j, reason: collision with root package name */
    protected volatile l f1424j;

    /* renamed from: c, reason: collision with root package name */
    protected final AtomicInteger f1417c = new AtomicInteger();

    /* renamed from: d, reason: collision with root package name */
    protected final AtomicLong f1418d = new AtomicLong();

    /* renamed from: k, reason: collision with root package name */
    protected volatile boolean f1425k = false;

    /* renamed from: l, reason: collision with root package name */
    public final long f1426l = f1414m.incrementAndGet();

    /* renamed from: n, reason: collision with root package name */
    private final AtomicInteger f1427n = new AtomicInteger(0);

    /* renamed from: o, reason: collision with root package name */
    private int f1428o = -1;

    protected void a(Boolean bool, String str, Throwable th) {
    }

    public a(com.bykv.vk.openvk.component.video.a.b.a.a aVar, com.bykv.vk.openvk.component.video.a.b.b.c cVar) {
        this.f1415a = aVar;
        this.f1416b = cVar;
    }

    public void a() {
        this.f1427n.compareAndSet(0, 1);
    }

    public boolean b() {
        return this.f1427n.get() == 1;
    }

    protected void c() {
        this.f1427n.compareAndSet(0, 2);
    }

    public boolean d() {
        return this.f1427n.get() == 2;
    }

    protected void e() throws com.bykv.vk.openvk.component.video.a.b.c.a {
        if (b()) {
            throw new com.bykv.vk.openvk.component.video.a.b.c.a();
        }
    }

    protected com.bykv.vk.openvk.component.video.a.b.e.a a(l.a aVar, int i2, int i3, String str) throws IOException {
        com.bykv.vk.openvk.component.video.a.b.e.b b2 = com.bykv.vk.openvk.component.video.a.b.e.c.a().b();
        com.bykv.vk.openvk.component.video.a.b.e.e eVar = new com.bykv.vk.openvk.component.video.a.b.e.e();
        HashMap hashMap = new HashMap();
        eVar.f1530b = aVar.f1612a;
        eVar.f1529a = 0;
        if (VersionInfo.GIT_BRANCH.equalsIgnoreCase(str)) {
            eVar.f1529a = 4;
        }
        List<i.b> list = this.f1420f;
        if (list != null && !list.isEmpty()) {
            for (i.b bVar : list) {
                if (!"Range".equalsIgnoreCase(bVar.f1596a) && !HttpHeaders.CONNECTION.equalsIgnoreCase(bVar.f1596a) && !"Proxy-Connection".equalsIgnoreCase(bVar.f1596a) && !HttpHeaders.HOST.equalsIgnoreCase(bVar.f1596a)) {
                    hashMap.put(bVar.f1596a, bVar.f1597b);
                }
            }
        }
        String a2 = com.bykv.vk.openvk.component.video.a.c.a.a(i2, i3);
        if (a2 != null) {
            hashMap.put("Range", a2);
        }
        if (e.f1519f) {
            hashMap.put(HttpHeaders.CACHE_CONTROL, "no-cache");
        }
        d c2 = d.c();
        f a3 = f.a();
        boolean z = this.f1423i == null;
        c a4 = z ? c2.a() : a3.b();
        c b3 = z ? c2.b() : a3.c();
        if (a4 != null || b3 != null) {
            if (a4 != null) {
                eVar.f1531c = a4.a(aVar.f1613b);
            }
            if (b3 != null) {
                eVar.f1532d = b3.a(aVar.f1613b);
            }
        }
        eVar.f1533e = hashMap;
        if (this.f1425k) {
            this.f1425k = false;
            return null;
        }
        return b2.a(eVar);
    }

    protected int f() {
        if (this.f1423i != null) {
            return this.f1423i.f1588c.f1589a;
        }
        return this.f1415a instanceof com.bykv.vk.openvk.component.video.a.b.a.b ? 1 : 0;
    }

    protected boolean g() {
        return f() == 1;
    }

    protected void a(int i2, int i3) {
        if (i2 <= 0 || i3 < 0) {
            return;
        }
        int i4 = e.f1520g;
        int f2 = f();
        if (i4 == 1 || (i4 == 2 && f2 == 1)) {
            int i5 = (int) ((i3 / i2) * 100.0f);
            if (i5 > 100) {
                i5 = 100;
            }
            synchronized (this) {
                if (i5 <= this.f1428o) {
                    return;
                }
                this.f1428o = i5;
                com.bykv.vk.openvk.component.video.a.c.a.a(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.b.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.f1419e != null) {
                            a.this.f1419e.a(a.this.f1424j, a.this.f1428o);
                        }
                    }
                });
            }
        }
    }
}
