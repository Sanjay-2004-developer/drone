package com.bytedance.sdk.component.p189e.p190a.p191a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2418a;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2419b;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2421d;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2422e;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2423f;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2424g;
import com.bytedance.sdk.component.p189e.p190a.p195b.C2444a;
import com.bytedance.sdk.component.p189e.p190a.p195b.C2453d;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2456b;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import com.bytedance.sdk.component.p189e.p190a.p200d.p202b.C2463a;
import java.util.Iterator;
import java.util.List;

/* compiled from: DBCacheStrategy.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.c */
/* loaded from: classes2.dex */
public class C2439c implements InterfaceC2440d {

    /* renamed from: a */
    private C2421d f8312a;

    /* renamed from: b */
    private C2418a f8313b;

    /* renamed from: c */
    private C2419b f8314c;

    /* renamed from: d */
    private C2424g f8315d;

    /* renamed from: e */
    private C2423f f8316e;

    /* renamed from: f */
    private C2422e f8317f;

    /* renamed from: g */
    private C2463a f8318g;

    /* renamed from: h */
    private C2463a f8319h;

    /* renamed from: i */
    private C2463a f8320i;

    /* renamed from: j */
    private C2463a f8321j;

    /* renamed from: k */
    private C2463a f8322k;

    /* renamed from: l */
    private C2463a f8323l;

    public C2439c() {
        Context m13192f = C2480i.m13173g().m13192f();
        if (C2444a.m12866a()) {
            C2463a m13197l = C2480i.m13173g().m13197l();
            this.f8318g = m13197l;
            this.f8312a = new C2421d(m13192f, m13197l);
        }
        if (C2444a.m12871e()) {
            if (C2480i.m13173g().m13195j() != null) {
                this.f8320i = C2480i.m13173g().m13195j();
            } else {
                this.f8320i = C2480i.m13173g().m13198m();
            }
            this.f8314c = new C2419b(m13192f, this.f8320i);
        }
        if (C2444a.m12868b()) {
            C2463a m13198m = C2480i.m13173g().m13198m();
            this.f8319h = m13198m;
            this.f8313b = new C2418a(m13192f, m13198m);
        }
        if (C2444a.m12869c()) {
            C2463a m13198m2 = C2480i.m13173g().m13198m();
            this.f8321j = m13198m2;
            this.f8315d = new C2424g(m13192f, m13198m2);
        }
        if (C2444a.m12870d()) {
            C2463a m13199n = C2480i.m13173g().m13199n();
            this.f8322k = m13199n;
            this.f8316e = new C2423f(m13192f, m13199n);
        }
        if (C2444a.m12872f()) {
            C2463a m13200o = C2480i.m13173g().m13200o();
            this.f8323l = m13200o;
            this.f8317f = new C2422e(m13192f, m13200o);
        }
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2440d
    /* renamed from: a */
    public void mo12846a(InterfaceC2459a interfaceC2459a, int i2) {
        if (interfaceC2459a == null) {
            return;
        }
        try {
            interfaceC2459a.mo13079b(System.currentTimeMillis());
            if (interfaceC2459a.mo13083d() == 0 && interfaceC2459a.mo13084e() == 1) {
                if (C2444a.m12866a()) {
                    this.f8312a.m12800a(interfaceC2459a);
                }
            } else if (interfaceC2459a.mo13083d() == 3 && interfaceC2459a.mo13084e() == 2) {
                if (C2444a.m12871e()) {
                    this.f8314c.m12800a(interfaceC2459a);
                }
            } else if (interfaceC2459a.mo13083d() == 0 && interfaceC2459a.mo13084e() == 2) {
                if (C2444a.m12868b()) {
                    this.f8313b.m12800a(interfaceC2459a);
                }
            } else if (interfaceC2459a.mo13083d() == 1 && interfaceC2459a.mo13084e() == 2) {
                if (C2444a.m12869c()) {
                    this.f8315d.m12800a(interfaceC2459a);
                }
            } else if (interfaceC2459a.mo13083d() == 1 && interfaceC2459a.mo13084e() == 3) {
                if (C2444a.m12870d()) {
                    this.f8316e.m12800a(interfaceC2459a);
                }
            } else if (interfaceC2459a.mo13083d() == 2 && interfaceC2459a.mo13084e() == 3 && C2444a.m12872f()) {
                this.f8317f.m12800a(interfaceC2459a);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            C2456b.m13040a(C2453d.f8438d.m12879G(), 1);
        }
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2440d
    /* renamed from: a */
    public void mo12845a(int i2, List<InterfaceC2459a> list) {
        C2457c.m13041a("dbCache handleResult start");
        if (list != null && list.size() != 0 && list.get(0) != null) {
            InterfaceC2459a interfaceC2459a = list.get(0);
            if (i2 == 200 || i2 == -1) {
                C2456b.m13040a(C2453d.f8438d.m12896X(), list.size());
                if (i2 != 200) {
                    C2456b.m13040a(C2453d.f8438d.m12898Z(), list.size());
                }
                if (interfaceC2459a.mo13083d() == 0 && interfaceC2459a.mo13084e() == 1) {
                    if (C2444a.m12866a()) {
                        this.f8312a.m12795b(list);
                    }
                } else if (interfaceC2459a.mo13083d() == 3 && interfaceC2459a.mo13084e() == 2) {
                    if (C2444a.m12871e()) {
                        this.f8314c.m12795b(list);
                    }
                } else if (interfaceC2459a.mo13083d() == 0 && interfaceC2459a.mo13084e() == 2) {
                    if (C2444a.m12868b()) {
                        this.f8313b.m12795b(list);
                    }
                } else if (interfaceC2459a.mo13083d() == 1 && interfaceC2459a.mo13084e() == 2) {
                    if (C2444a.m12869c()) {
                        this.f8315d.m12815b(list);
                    }
                } else if (interfaceC2459a.mo13083d() == 1 && interfaceC2459a.mo13084e() == 3) {
                    if (C2444a.m12870d()) {
                        this.f8316e.m12815b(list);
                    }
                } else if (interfaceC2459a.mo13083d() == 2 && interfaceC2459a.mo13084e() == 3 && C2444a.m12872f()) {
                    this.f8317f.m12815b(list);
                }
            }
        }
        C2457c.m13041a("dbCache handleResult end");
    }

    /* renamed from: b */
    public List<InterfaceC2459a> m12853b(InterfaceC2459a interfaceC2459a, int i2) {
        if (interfaceC2459a.mo13083d() == 0 && interfaceC2459a.mo13084e() == 1 && C2444a.m12866a()) {
            if (this.f8318g.m13103b() <= i2) {
                return null;
            }
            List<InterfaceC2459a> a2 = this.f8312a.m12790a(this.f8318g.m13103b() - i2, "_id");
            if (a2 != null && a2.size() != 0) {
                C2456b.m13040a(C2453d.f8438d.m12873A(), 1);
            }
            return a2;
        }
        if (interfaceC2459a.mo13083d() == 3 && interfaceC2459a.mo13084e() == 2 && C2444a.m12871e()) {
            if (this.f8320i.m13103b() > i2) {
                return this.f8314c.m12790a(this.f8320i.m13103b() - i2, "_id");
            }
        } else if (interfaceC2459a.mo13083d() == 0 && interfaceC2459a.mo13084e() == 2 && C2444a.m12868b()) {
            if (this.f8319h.m13103b() > i2) {
                List<InterfaceC2459a> m12790a = this.f8313b.m12790a(this.f8319h.m13103b() - i2, "_id");
                if (m12790a != null && m12790a.size() != 0) {
                    C2456b.m13040a(C2453d.f8438d.m12874B(), 1);
                }
                return m12790a;
            }
        } else if (interfaceC2459a.mo13083d() == 1 && interfaceC2459a.mo13084e() == 2 && C2444a.m12869c()) {
            if (this.f8321j.m13103b() > i2) {
                List<InterfaceC2459a> m12811a = this.f8315d.m12811a(this.f8321j.m13103b() - i2, "_id");
                if (m12811a != null && m12811a.size() != 0) {
                    C2456b.m13040a(C2453d.f8438d.m12875C(), 1);
                }
                return m12811a;
            }
        } else if (interfaceC2459a.mo13083d() == 1 && interfaceC2459a.mo13084e() == 3 && C2444a.m12870d()) {
            if (this.f8322k.m13103b() > i2) {
                List<InterfaceC2459a> a3 = this.f8316e.m12811a(this.f8322k.m13103b() - i2, "_id");
                if (a3 != null && a3.size() != 0) {
                    C2456b.m13040a(C2453d.f8438d.m12876D(), 1);
                }
                return a3;
            }
        } else if (interfaceC2459a.mo13083d() == 2 && interfaceC2459a.mo13084e() == 3 && C2444a.m12872f() && this.f8323l.m13103b() > i2) {
            return this.f8317f.m12811a(this.f8323l.m13103b() - i2, "_id");
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2440d
    /* renamed from: a */
    public List<InterfaceC2459a> mo12844a(int i2, int i3, List<String> list) {
        if (C2444a.m12866a()) {
            List<InterfaceC2459a> a2 = this.f8312a.m12791a("_id");
            if (m12852a(a2, list)) {
                C2457c.m13041a("high db get size:" + a2.size());
                C2456b.m13040a(C2453d.f8438d.m12931w(), 1);
                return a2;
            }
        }
        if (C2444a.m12871e()) {
            List<InterfaceC2459a> a3 = this.f8314c.m12791a("_id");
            if (m12852a(a3, list)) {
                C2457c.m13041a("v3ad db get :" + a3.size());
                return a3;
            }
        }
        if (C2444a.m12868b()) {
            List<InterfaceC2459a> m12791a = this.f8313b.m12791a("_id");
            if (m12852a(m12791a, list)) {
                C2457c.m13041a("adevent db get :" + m12791a.size());
                C2456b.m13040a(C2453d.f8438d.m12932x(), 1);
                return m12791a;
            }
        }
        if (C2444a.m12869c()) {
            List<InterfaceC2459a> m12814b = this.f8315d.m12814b("_id");
            if (m12852a(m12814b, list)) {
                C2457c.m13041a("real stats db get :" + m12814b.size());
                C2456b.m13040a(C2453d.f8438d.m12933y(), 1);
                return m12814b;
            }
        }
        if (C2444a.m12870d()) {
            List<InterfaceC2459a> b2 = this.f8316e.m12814b("_id");
            if (m12852a(b2, list)) {
                C2457c.m13041a("batch db get :" + b2.size());
                C2456b.m13040a(C2453d.f8438d.m12934z(), 1);
                return b2;
            }
        }
        if (!C2444a.m12872f()) {
            return null;
        }
        List<InterfaceC2459a> b3 = this.f8317f.m12814b("_id");
        if (!m12852a(b3, list)) {
            return null;
        }
        C2457c.m13041a("other db get :" + b3.size());
        return b3;
    }

    /* renamed from: a */
    private boolean m12852a(List<InterfaceC2459a> list, List<String> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            try {
                Iterator<InterfaceC2459a> it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC2459a next = it.next();
                    if (next != null) {
                        String mo13081c = next.mo13081c();
                        if (!TextUtils.isEmpty(mo13081c) && list2.contains(mo13081c)) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                C2457c.m13044b("DBCacheStrategy", "deleteMemList: " + th.getMessage());
            }
        }
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2440d
    /* renamed from: a */
    public boolean mo12847a(int i2, boolean z) {
        C2422e c2422e;
        C2423f c2423f;
        C2424g c2424g;
        C2418a c2418a;
        C2419b c2419b;
        C2421d c2421d;
        if (C2444a.m12866a() && (c2421d = this.f8312a) != null && c2421d.m12793a(i2)) {
            C2456b.m13040a(C2453d.f8438d.m12922n(), 1);
            return true;
        }
        if (C2444a.m12871e() && (c2419b = this.f8314c) != null && c2419b.m12793a(i2)) {
            return true;
        }
        if (C2444a.m12868b() && (c2418a = this.f8313b) != null && c2418a.m12793a(i2)) {
            C2456b.m13040a(C2453d.f8438d.m12923o(), 1);
            return true;
        }
        if (C2444a.m12869c() && (c2424g = this.f8315d) != null && c2424g.m12813a(i2)) {
            C2456b.m13040a(C2453d.f8438d.m12924p(), 1);
            return true;
        }
        if (!C2444a.m12870d() || (c2423f = this.f8316e) == null || !c2423f.m12813a(i2)) {
            return C2444a.m12872f() && (c2422e = this.f8317f) != null && c2422e.m12813a(i2);
        }
        C2456b.m13040a(C2453d.f8438d.m12925q(), 1);
        return true;
    }
}
