package com.bytedance.sdk.component.e.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.a.a.a.g;
import com.bytedance.sdk.component.e.a.i;
import java.util.Iterator;
import java.util.List;

/* compiled from: DBCacheStrategy.java */
/* loaded from: classes2.dex */
public class c implements d {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.a.a.a.d f3656a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.a.a.a.a f3657b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.a.a.a.b f3658c;

    /* renamed from: d, reason: collision with root package name */
    private g f3659d;

    /* renamed from: e, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.a.a.a.f f3660e;

    /* renamed from: f, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.a.a.a.e f3661f;

    /* renamed from: g, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.d.b.a f3662g;

    /* renamed from: h, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.d.b.a f3663h;

    /* renamed from: i, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.d.b.a f3664i;

    /* renamed from: j, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.d.b.a f3665j;

    /* renamed from: k, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.d.b.a f3666k;

    /* renamed from: l, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.d.b.a f3667l;

    public c() {
        Context f2 = i.g().f();
        if (com.bytedance.sdk.component.e.a.b.a.a()) {
            com.bytedance.sdk.component.e.a.d.b.a l2 = i.g().l();
            this.f3662g = l2;
            this.f3656a = new com.bytedance.sdk.component.e.a.a.a.a.d(f2, l2);
        }
        if (com.bytedance.sdk.component.e.a.b.a.e()) {
            if (i.g().j() != null) {
                this.f3664i = i.g().j();
            } else {
                this.f3664i = i.g().m();
            }
            this.f3658c = new com.bytedance.sdk.component.e.a.a.a.a.b(f2, this.f3664i);
        }
        if (com.bytedance.sdk.component.e.a.b.a.b()) {
            com.bytedance.sdk.component.e.a.d.b.a m2 = i.g().m();
            this.f3663h = m2;
            this.f3657b = new com.bytedance.sdk.component.e.a.a.a.a.a(f2, m2);
        }
        if (com.bytedance.sdk.component.e.a.b.a.c()) {
            com.bytedance.sdk.component.e.a.d.b.a m3 = i.g().m();
            this.f3665j = m3;
            this.f3659d = new g(f2, m3);
        }
        if (com.bytedance.sdk.component.e.a.b.a.d()) {
            com.bytedance.sdk.component.e.a.d.b.a n2 = i.g().n();
            this.f3666k = n2;
            this.f3660e = new com.bytedance.sdk.component.e.a.a.a.a.f(f2, n2);
        }
        if (com.bytedance.sdk.component.e.a.b.a.f()) {
            com.bytedance.sdk.component.e.a.d.b.a o2 = i.g().o();
            this.f3667l = o2;
            this.f3661f = new com.bytedance.sdk.component.e.a.a.a.a.e(f2, o2);
        }
    }

    @Override // com.bytedance.sdk.component.e.a.a.d
    public void a(com.bytedance.sdk.component.e.a.d.a aVar, int i2) {
        if (aVar == null) {
            return;
        }
        try {
            aVar.b(System.currentTimeMillis());
            if (aVar.d() == 0 && aVar.e() == 1) {
                if (com.bytedance.sdk.component.e.a.b.a.a()) {
                    this.f3656a.a(aVar);
                }
            } else if (aVar.d() == 3 && aVar.e() == 2) {
                if (com.bytedance.sdk.component.e.a.b.a.e()) {
                    this.f3658c.a(aVar);
                }
            } else if (aVar.d() == 0 && aVar.e() == 2) {
                if (com.bytedance.sdk.component.e.a.b.a.b()) {
                    this.f3657b.a(aVar);
                }
            } else if (aVar.d() == 1 && aVar.e() == 2) {
                if (com.bytedance.sdk.component.e.a.b.a.c()) {
                    this.f3659d.a(aVar);
                }
            } else if (aVar.d() == 1 && aVar.e() == 3) {
                if (com.bytedance.sdk.component.e.a.b.a.d()) {
                    this.f3660e.a(aVar);
                }
            } else if (aVar.d() == 2 && aVar.e() == 3 && com.bytedance.sdk.component.e.a.b.a.f()) {
                this.f3661f.a(aVar);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.G(), 1);
        }
    }

    @Override // com.bytedance.sdk.component.e.a.a.d
    public void a(int i2, List<com.bytedance.sdk.component.e.a.d.a> list) {
        com.bytedance.sdk.component.e.a.c.c.a("dbCache handleResult start");
        if (list != null && list.size() != 0 && list.get(0) != null) {
            com.bytedance.sdk.component.e.a.d.a aVar = list.get(0);
            if (i2 == 200 || i2 == -1) {
                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.X(), list.size());
                if (i2 != 200) {
                    com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.Z(), list.size());
                }
                if (aVar.d() == 0 && aVar.e() == 1) {
                    if (com.bytedance.sdk.component.e.a.b.a.a()) {
                        this.f3656a.b(list);
                    }
                } else if (aVar.d() == 3 && aVar.e() == 2) {
                    if (com.bytedance.sdk.component.e.a.b.a.e()) {
                        this.f3658c.b(list);
                    }
                } else if (aVar.d() == 0 && aVar.e() == 2) {
                    if (com.bytedance.sdk.component.e.a.b.a.b()) {
                        this.f3657b.b(list);
                    }
                } else if (aVar.d() == 1 && aVar.e() == 2) {
                    if (com.bytedance.sdk.component.e.a.b.a.c()) {
                        this.f3659d.b(list);
                    }
                } else if (aVar.d() == 1 && aVar.e() == 3) {
                    if (com.bytedance.sdk.component.e.a.b.a.d()) {
                        this.f3660e.b(list);
                    }
                } else if (aVar.d() == 2 && aVar.e() == 3 && com.bytedance.sdk.component.e.a.b.a.f()) {
                    this.f3661f.b(list);
                }
            }
        }
        com.bytedance.sdk.component.e.a.c.c.a("dbCache handleResult end");
    }

    public List<com.bytedance.sdk.component.e.a.d.a> b(com.bytedance.sdk.component.e.a.d.a aVar, int i2) {
        if (aVar.d() == 0 && aVar.e() == 1 && com.bytedance.sdk.component.e.a.b.a.a()) {
            if (this.f3662g.b() <= i2) {
                return null;
            }
            List<com.bytedance.sdk.component.e.a.d.a> a2 = this.f3656a.a(this.f3662g.b() - i2, "_id");
            if (a2 != null && a2.size() != 0) {
                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.A(), 1);
            }
            return a2;
        }
        if (aVar.d() == 3 && aVar.e() == 2 && com.bytedance.sdk.component.e.a.b.a.e()) {
            if (this.f3664i.b() > i2) {
                return this.f3658c.a(this.f3664i.b() - i2, "_id");
            }
        } else if (aVar.d() == 0 && aVar.e() == 2 && com.bytedance.sdk.component.e.a.b.a.b()) {
            if (this.f3663h.b() > i2) {
                List<com.bytedance.sdk.component.e.a.d.a> a3 = this.f3657b.a(this.f3663h.b() - i2, "_id");
                if (a3 != null && a3.size() != 0) {
                    com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.B(), 1);
                }
                return a3;
            }
        } else if (aVar.d() == 1 && aVar.e() == 2 && com.bytedance.sdk.component.e.a.b.a.c()) {
            if (this.f3665j.b() > i2) {
                List<com.bytedance.sdk.component.e.a.d.a> a4 = this.f3659d.a(this.f3665j.b() - i2, "_id");
                if (a4 != null && a4.size() != 0) {
                    com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.C(), 1);
                }
                return a4;
            }
        } else if (aVar.d() == 1 && aVar.e() == 3 && com.bytedance.sdk.component.e.a.b.a.d()) {
            if (this.f3666k.b() > i2) {
                List<com.bytedance.sdk.component.e.a.d.a> a5 = this.f3660e.a(this.f3666k.b() - i2, "_id");
                if (a5 != null && a5.size() != 0) {
                    com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.D(), 1);
                }
                return a5;
            }
        } else if (aVar.d() == 2 && aVar.e() == 3 && com.bytedance.sdk.component.e.a.b.a.f() && this.f3667l.b() > i2) {
            return this.f3661f.a(this.f3667l.b() - i2, "_id");
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.e.a.a.d
    public List<com.bytedance.sdk.component.e.a.d.a> a(int i2, int i3, List<String> list) {
        if (com.bytedance.sdk.component.e.a.b.a.a()) {
            List<com.bytedance.sdk.component.e.a.d.a> a2 = this.f3656a.a("_id");
            if (a(a2, list)) {
                com.bytedance.sdk.component.e.a.c.c.a("high db get size:" + a2.size());
                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.w(), 1);
                return a2;
            }
        }
        if (com.bytedance.sdk.component.e.a.b.a.e()) {
            List<com.bytedance.sdk.component.e.a.d.a> a3 = this.f3658c.a("_id");
            if (a(a3, list)) {
                com.bytedance.sdk.component.e.a.c.c.a("v3ad db get :" + a3.size());
                return a3;
            }
        }
        if (com.bytedance.sdk.component.e.a.b.a.b()) {
            List<com.bytedance.sdk.component.e.a.d.a> a4 = this.f3657b.a("_id");
            if (a(a4, list)) {
                com.bytedance.sdk.component.e.a.c.c.a("adevent db get :" + a4.size());
                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.x(), 1);
                return a4;
            }
        }
        if (com.bytedance.sdk.component.e.a.b.a.c()) {
            List<com.bytedance.sdk.component.e.a.d.a> b2 = this.f3659d.b("_id");
            if (a(b2, list)) {
                com.bytedance.sdk.component.e.a.c.c.a("real stats db get :" + b2.size());
                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.y(), 1);
                return b2;
            }
        }
        if (com.bytedance.sdk.component.e.a.b.a.d()) {
            List<com.bytedance.sdk.component.e.a.d.a> b3 = this.f3660e.b("_id");
            if (a(b3, list)) {
                com.bytedance.sdk.component.e.a.c.c.a("batch db get :" + b3.size());
                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.z(), 1);
                return b3;
            }
        }
        if (!com.bytedance.sdk.component.e.a.b.a.f()) {
            return null;
        }
        List<com.bytedance.sdk.component.e.a.d.a> b4 = this.f3661f.b("_id");
        if (!a(b4, list)) {
            return null;
        }
        com.bytedance.sdk.component.e.a.c.c.a("other db get :" + b4.size());
        return b4;
    }

    private boolean a(List<com.bytedance.sdk.component.e.a.d.a> list, List<String> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            try {
                Iterator<com.bytedance.sdk.component.e.a.d.a> it = list.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.e.a.d.a next = it.next();
                    if (next != null) {
                        String c2 = next.c();
                        if (!TextUtils.isEmpty(c2) && list2.contains(c2)) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.e.a.c.c.b("DBCacheStrategy", "deleteMemList: " + th.getMessage());
            }
        }
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.bytedance.sdk.component.e.a.a.d
    public boolean a(int i2, boolean z) {
        com.bytedance.sdk.component.e.a.a.a.a.e eVar;
        com.bytedance.sdk.component.e.a.a.a.a.f fVar;
        g gVar;
        com.bytedance.sdk.component.e.a.a.a.a.a aVar;
        com.bytedance.sdk.component.e.a.a.a.a.b bVar;
        com.bytedance.sdk.component.e.a.a.a.a.d dVar;
        if (com.bytedance.sdk.component.e.a.b.a.a() && (dVar = this.f3656a) != null && dVar.a(i2)) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.n(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.e.a.b.a.e() && (bVar = this.f3658c) != null && bVar.a(i2)) {
            return true;
        }
        if (com.bytedance.sdk.component.e.a.b.a.b() && (aVar = this.f3657b) != null && aVar.a(i2)) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.o(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.e.a.b.a.c() && (gVar = this.f3659d) != null && gVar.a(i2)) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.p(), 1);
            return true;
        }
        if (!com.bytedance.sdk.component.e.a.b.a.d() || (fVar = this.f3660e) == null || !fVar.a(i2)) {
            return com.bytedance.sdk.component.e.a.b.a.f() && (eVar = this.f3661f) != null && eVar.a(i2);
        }
        com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.q(), 1);
        return true;
    }
}
