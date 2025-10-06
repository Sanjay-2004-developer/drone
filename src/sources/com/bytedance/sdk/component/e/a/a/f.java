package com.bytedance.sdk.component.e.a.a;

import com.bytedance.sdk.component.e.a.a.b.g;
import com.bytedance.sdk.component.e.a.i;
import java.util.List;
import java.util.Queue;

/* compiled from: RealTimeMemoryCacheStrategy.java */
/* loaded from: classes2.dex */
public class f implements d {

    /* renamed from: a, reason: collision with root package name */
    e f3668a = i.g().d();

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.a.b.e f3669b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.a.b.a f3670c;

    /* renamed from: d, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.a.b.b f3671d;

    /* renamed from: e, reason: collision with root package name */
    private g f3672e;

    /* renamed from: f, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.a.b.c f3673f;

    /* renamed from: g, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.a.b.f f3674g;

    /* renamed from: h, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.d.b.a f3675h;

    /* renamed from: i, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.d.b.a f3676i;

    /* renamed from: j, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.d.b.a f3677j;

    /* renamed from: k, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.d.b.a f3678k;

    /* renamed from: l, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.d.b.a f3679l;

    /* renamed from: m, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.d.b.a f3680m;

    /* renamed from: n, reason: collision with root package name */
    private Queue<String> f3681n;

    public f(Queue<String> queue) {
        this.f3681n = queue;
        if (com.bytedance.sdk.component.e.a.b.a.a()) {
            com.bytedance.sdk.component.e.a.d.b.a l2 = i.g().l();
            this.f3675h = l2;
            this.f3669b = new com.bytedance.sdk.component.e.a.a.b.e(l2, queue);
        }
        if (com.bytedance.sdk.component.e.a.b.a.e()) {
            if (i.g().j() != null) {
                this.f3677j = i.g().j();
            } else {
                this.f3677j = i.g().m();
            }
            this.f3671d = new com.bytedance.sdk.component.e.a.a.b.b(this.f3677j, queue);
        }
        if (com.bytedance.sdk.component.e.a.b.a.b()) {
            com.bytedance.sdk.component.e.a.d.b.a m2 = i.g().m();
            this.f3676i = m2;
            this.f3670c = new com.bytedance.sdk.component.e.a.a.b.a(m2, queue);
        }
        if (com.bytedance.sdk.component.e.a.b.a.c()) {
            com.bytedance.sdk.component.e.a.d.b.a m3 = i.g().m();
            this.f3678k = m3;
            this.f3672e = new g(m3, queue);
        }
        if (com.bytedance.sdk.component.e.a.b.a.d()) {
            com.bytedance.sdk.component.e.a.d.b.a n2 = i.g().n();
            this.f3679l = n2;
            this.f3673f = new com.bytedance.sdk.component.e.a.a.b.c(n2, queue);
        }
        if (com.bytedance.sdk.component.e.a.b.a.f()) {
            com.bytedance.sdk.component.e.a.d.b.a o2 = i.g().o();
            this.f3680m = o2;
            this.f3674g = new com.bytedance.sdk.component.e.a.a.b.f(o2, queue);
        }
    }

    @Override // com.bytedance.sdk.component.e.a.a.d
    public void a(com.bytedance.sdk.component.e.a.d.a aVar, int i2) {
        try {
            byte d2 = aVar.d();
            byte e2 = aVar.e();
            if (d2 == 0 && e2 == 1 && com.bytedance.sdk.component.e.a.b.a.a()) {
                this.f3669b.a(aVar);
            } else if (d2 == 3 && e2 == 2 && com.bytedance.sdk.component.e.a.b.a.e()) {
                this.f3671d.a(aVar);
            } else if (d2 == 0 && e2 == 2 && com.bytedance.sdk.component.e.a.b.a.b()) {
                this.f3670c.a(aVar);
            } else if (d2 == 1 && e2 == 2 && com.bytedance.sdk.component.e.a.b.a.c()) {
                this.f3672e.a(aVar);
            } else if (d2 == 1 && e2 == 3 && com.bytedance.sdk.component.e.a.b.a.d()) {
                this.f3673f.a(aVar);
            } else if (d2 == 2 && e2 == 3 && com.bytedance.sdk.component.e.a.b.a.f()) {
                this.f3674g.a(aVar);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.component.e.a.a.d
    public void a(int i2, List<com.bytedance.sdk.component.e.a.d.a> list) {
        if (list == null || list.size() == 0 || list.get(0) == null) {
            return;
        }
        com.bytedance.sdk.component.e.a.d.a aVar = list.get(0);
        byte e2 = aVar.e();
        byte d2 = aVar.d();
        if (d2 == 0 && e2 == 1 && com.bytedance.sdk.component.e.a.b.a.a()) {
            this.f3669b.a(i2, list);
            return;
        }
        if (d2 == 3 && e2 == 2 && com.bytedance.sdk.component.e.a.b.a.e()) {
            this.f3671d.a(i2, list);
            return;
        }
        if (d2 == 0 && e2 == 2 && com.bytedance.sdk.component.e.a.b.a.b()) {
            this.f3670c.a(i2, list);
            return;
        }
        if (d2 == 1 && e2 == 2 && com.bytedance.sdk.component.e.a.b.a.c()) {
            this.f3672e.a(i2, list);
            return;
        }
        if (d2 == 1 && e2 == 3 && com.bytedance.sdk.component.e.a.b.a.d()) {
            this.f3673f.a(i2, list);
        } else if (d2 == 2 && e2 == 3 && com.bytedance.sdk.component.e.a.b.a.f()) {
            this.f3674g.a(i2, list);
        }
    }

    @Override // com.bytedance.sdk.component.e.a.a.d
    public List<com.bytedance.sdk.component.e.a.d.a> a(int i2, int i3, List<String> list) {
        List<com.bytedance.sdk.component.e.a.d.a> a2;
        List<com.bytedance.sdk.component.e.a.d.a> a3;
        List<com.bytedance.sdk.component.e.a.d.a> a4;
        List<com.bytedance.sdk.component.e.a.d.a> a5;
        List<com.bytedance.sdk.component.e.a.d.a> a6;
        List<com.bytedance.sdk.component.e.a.d.a> a7;
        if (com.bytedance.sdk.component.e.a.b.a.a() && this.f3669b.b(i2, i3) && (a7 = this.f3669b.a(i2, i3)) != null && a7.size() != 0) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.r(), 1);
            return a7;
        }
        if (com.bytedance.sdk.component.e.a.b.a.e() && this.f3671d.b(i2, i3) && (a6 = this.f3671d.a(i2, i3)) != null && a6.size() != 0) {
            return a6;
        }
        if (com.bytedance.sdk.component.e.a.b.a.b() && this.f3670c.b(i2, i3) && (a5 = this.f3670c.a(i2, i3)) != null && a5.size() != 0) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.s(), 1);
            return a5;
        }
        if (com.bytedance.sdk.component.e.a.b.a.c() && this.f3672e.b(i2, i3) && (a4 = this.f3672e.a(i2, i3)) != null && a4.size() != 0) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.t(), 1);
            return a4;
        }
        if (com.bytedance.sdk.component.e.a.b.a.d() && this.f3673f.b(i2, i3) && (a3 = this.f3673f.a(i2, i3)) != null && a3.size() != 0) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.u(), 1);
            return a3;
        }
        if (!com.bytedance.sdk.component.e.a.b.a.f() || !this.f3674g.b(i2, i3) || (a2 = this.f3674g.a(i2, i3)) == null || a2.size() == 0) {
            return null;
        }
        return a2;
    }

    @Override // com.bytedance.sdk.component.e.a.a.d
    public boolean a(int i2, boolean z) {
        com.bytedance.sdk.component.e.a.a.b.f fVar;
        com.bytedance.sdk.component.e.a.d.b.a aVar;
        com.bytedance.sdk.component.e.a.a.b.c cVar;
        com.bytedance.sdk.component.e.a.d.b.a aVar2;
        g gVar;
        com.bytedance.sdk.component.e.a.d.b.a aVar3;
        com.bytedance.sdk.component.e.a.a.b.a aVar4;
        com.bytedance.sdk.component.e.a.d.b.a aVar5;
        com.bytedance.sdk.component.e.a.a.b.b bVar;
        com.bytedance.sdk.component.e.a.d.b.a aVar6;
        com.bytedance.sdk.component.e.a.a.b.e eVar;
        com.bytedance.sdk.component.e.a.d.b.a aVar7;
        return (com.bytedance.sdk.component.e.a.b.a.a() && (eVar = this.f3669b) != null && (aVar7 = this.f3675h) != null && eVar.b(i2, aVar7.a())) || (com.bytedance.sdk.component.e.a.b.a.e() && (bVar = this.f3671d) != null && (aVar6 = this.f3677j) != null && bVar.b(i2, aVar6.a())) || ((com.bytedance.sdk.component.e.a.b.a.b() && (aVar4 = this.f3670c) != null && (aVar5 = this.f3676i) != null && aVar4.b(i2, aVar5.a())) || ((com.bytedance.sdk.component.e.a.b.a.c() && (gVar = this.f3672e) != null && (aVar3 = this.f3678k) != null && gVar.b(i2, aVar3.a())) || ((com.bytedance.sdk.component.e.a.b.a.d() && (cVar = this.f3673f) != null && (aVar2 = this.f3679l) != null && cVar.b(i2, aVar2.a())) || (com.bytedance.sdk.component.e.a.b.a.f() && (fVar = this.f3674g) != null && (aVar = this.f3680m) != null && fVar.b(i2, aVar.a())))));
    }
}
