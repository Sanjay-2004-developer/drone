package com.bytedance.sdk.component.p189e.p190a.p191a;

import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.p191a.p194b.C2432a;
import com.bytedance.sdk.component.p189e.p190a.p191a.p194b.C2433b;
import com.bytedance.sdk.component.p189e.p190a.p191a.p194b.C2434c;
import com.bytedance.sdk.component.p189e.p190a.p191a.p194b.C2436e;
import com.bytedance.sdk.component.p189e.p190a.p191a.p194b.C2437f;
import com.bytedance.sdk.component.p189e.p190a.p191a.p194b.C2438g;
import com.bytedance.sdk.component.p189e.p190a.p195b.C2444a;
import com.bytedance.sdk.component.p189e.p190a.p195b.C2453d;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2456b;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import com.bytedance.sdk.component.p189e.p190a.p200d.p202b.C2463a;
import java.util.List;
import java.util.Queue;

/* compiled from: RealTimeMemoryCacheStrategy.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.f */
/* loaded from: classes2.dex */
public class C2442f implements InterfaceC2440d {

    /* renamed from: a */
    InterfaceC2441e f8324a = C2480i.m13173g().m13189d();

    /* renamed from: b */
    private C2436e f8325b;

    /* renamed from: c */
    private C2432a f8326c;

    /* renamed from: d */
    private C2433b f8327d;

    /* renamed from: e */
    private C2438g f8328e;

    /* renamed from: f */
    private C2434c f8329f;

    /* renamed from: g */
    private C2437f f8330g;

    /* renamed from: h */
    private C2463a f8331h;

    /* renamed from: i */
    private C2463a f8332i;

    /* renamed from: j */
    private C2463a f8333j;

    /* renamed from: k */
    private C2463a f8334k;

    /* renamed from: l */
    private C2463a f8335l;

    /* renamed from: m */
    private C2463a f8336m;

    /* renamed from: n */
    private Queue<String> f8337n;

    public C2442f(Queue<String> queue) {
        this.f8337n = queue;
        if (C2444a.m12866a()) {
            C2463a m13197l = C2480i.m13173g().m13197l();
            this.f8331h = m13197l;
            this.f8325b = new C2436e(m13197l, queue);
        }
        if (C2444a.m12871e()) {
            if (C2480i.m13173g().m13195j() != null) {
                this.f8333j = C2480i.m13173g().m13195j();
            } else {
                this.f8333j = C2480i.m13173g().m13198m();
            }
            this.f8327d = new C2433b(this.f8333j, queue);
        }
        if (C2444a.m12868b()) {
            C2463a m13198m = C2480i.m13173g().m13198m();
            this.f8332i = m13198m;
            this.f8326c = new C2432a(m13198m, queue);
        }
        if (C2444a.m12869c()) {
            C2463a m13198m2 = C2480i.m13173g().m13198m();
            this.f8334k = m13198m2;
            this.f8328e = new C2438g(m13198m2, queue);
        }
        if (C2444a.m12870d()) {
            C2463a m13199n = C2480i.m13173g().m13199n();
            this.f8335l = m13199n;
            this.f8329f = new C2434c(m13199n, queue);
        }
        if (C2444a.m12872f()) {
            C2463a m13200o = C2480i.m13173g().m13200o();
            this.f8336m = m13200o;
            this.f8330g = new C2437f(m13200o, queue);
        }
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2440d
    /* renamed from: a */
    public void mo12846a(InterfaceC2459a interfaceC2459a, int i2) {
        try {
            byte mo13083d = interfaceC2459a.mo13083d();
            byte mo13084e = interfaceC2459a.mo13084e();
            if (mo13083d == 0 && mo13084e == 1 && C2444a.m12866a()) {
                this.f8325b.m12850a(interfaceC2459a);
            } else if (mo13083d == 3 && mo13084e == 2 && C2444a.m12871e()) {
                this.f8327d.m12850a(interfaceC2459a);
            } else if (mo13083d == 0 && mo13084e == 2 && C2444a.m12868b()) {
                this.f8326c.m12850a(interfaceC2459a);
            } else if (mo13083d == 1 && mo13084e == 2 && C2444a.m12869c()) {
                this.f8328e.m12850a(interfaceC2459a);
            } else if (mo13083d == 1 && mo13084e == 3 && C2444a.m12870d()) {
                this.f8329f.m12850a(interfaceC2459a);
            } else if (mo13083d == 2 && mo13084e == 3 && C2444a.m12872f()) {
                this.f8330g.m12850a(interfaceC2459a);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2440d
    /* renamed from: a */
    public void mo12845a(int i2, List<InterfaceC2459a> list) {
        if (list == null || list.size() == 0 || list.get(0) == null) {
            return;
        }
        InterfaceC2459a interfaceC2459a = list.get(0);
        byte mo13084e = interfaceC2459a.mo13084e();
        byte mo13083d = interfaceC2459a.mo13083d();
        if (mo13083d == 0 && mo13084e == 1 && C2444a.m12866a()) {
            this.f8325b.m12849a(i2, list);
            return;
        }
        if (mo13083d == 3 && mo13084e == 2 && C2444a.m12871e()) {
            this.f8327d.m12849a(i2, list);
            return;
        }
        if (mo13083d == 0 && mo13084e == 2 && C2444a.m12868b()) {
            this.f8326c.m12849a(i2, list);
            return;
        }
        if (mo13083d == 1 && mo13084e == 2 && C2444a.m12869c()) {
            this.f8328e.m12849a(i2, list);
            return;
        }
        if (mo13083d == 1 && mo13084e == 3 && C2444a.m12870d()) {
            this.f8329f.m12849a(i2, list);
        } else if (mo13083d == 2 && mo13084e == 3 && C2444a.m12872f()) {
            this.f8330g.m12849a(i2, list);
        }
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2440d
    /* renamed from: a */
    public List<InterfaceC2459a> mo12844a(int i2, int i3, List<String> list) {
        List<InterfaceC2459a> a2;
        List<InterfaceC2459a> a3;
        List<InterfaceC2459a> a4;
        List<InterfaceC2459a> a5;
        List<InterfaceC2459a> a6;
        List<InterfaceC2459a> a7;
        if (C2444a.m12866a() && this.f8325b.m12851b(i2, i3) && (a7 = this.f8325b.m12848a(i2, i3)) != null && a7.size() != 0) {
            C2456b.m13040a(C2453d.f8438d.m12926r(), 1);
            return a7;
        }
        if (C2444a.m12871e() && this.f8327d.m12851b(i2, i3) && (a6 = this.f8327d.m12848a(i2, i3)) != null && a6.size() != 0) {
            return a6;
        }
        if (C2444a.m12868b() && this.f8326c.m12851b(i2, i3) && (a5 = this.f8326c.m12848a(i2, i3)) != null && a5.size() != 0) {
            C2456b.m13040a(C2453d.f8438d.m12927s(), 1);
            return a5;
        }
        if (C2444a.m12869c() && this.f8328e.m12851b(i2, i3) && (a4 = this.f8328e.m12848a(i2, i3)) != null && a4.size() != 0) {
            C2456b.m13040a(C2453d.f8438d.m12928t(), 1);
            return a4;
        }
        if (C2444a.m12870d() && this.f8329f.m12851b(i2, i3) && (a3 = this.f8329f.m12848a(i2, i3)) != null && a3.size() != 0) {
            C2456b.m13040a(C2453d.f8438d.m12929u(), 1);
            return a3;
        }
        if (!C2444a.m12872f() || !this.f8330g.m12851b(i2, i3) || (a2 = this.f8330g.m12848a(i2, i3)) == null || a2.size() == 0) {
            return null;
        }
        return a2;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2440d
    /* renamed from: a */
    public boolean mo12847a(int i2, boolean z) {
        C2437f c2437f;
        C2463a c2463a;
        C2434c c2434c;
        C2463a c2463a2;
        C2438g c2438g;
        C2463a c2463a3;
        C2432a c2432a;
        C2463a c2463a4;
        C2433b c2433b;
        C2463a c2463a5;
        C2436e c2436e;
        C2463a c2463a6;
        return (C2444a.m12866a() && (c2436e = this.f8325b) != null && (c2463a6 = this.f8331h) != null && c2436e.m12851b(i2, c2463a6.m13102a())) || (C2444a.m12871e() && (c2433b = this.f8327d) != null && (c2463a5 = this.f8333j) != null && c2433b.m12851b(i2, c2463a5.m13102a())) || ((C2444a.m12868b() && (c2432a = this.f8326c) != null && (c2463a4 = this.f8332i) != null && c2432a.m12851b(i2, c2463a4.m13102a())) || ((C2444a.m12869c() && (c2438g = this.f8328e) != null && (c2463a3 = this.f8334k) != null && c2438g.m12851b(i2, c2463a3.m13102a())) || ((C2444a.m12870d() && (c2434c = this.f8329f) != null && (c2463a2 = this.f8335l) != null && c2434c.m12851b(i2, c2463a2.m13102a())) || (C2444a.m12872f() && (c2437f = this.f8330g) != null && (c2463a = this.f8336m) != null && c2437f.m12851b(i2, c2463a.m13102a())))));
    }
}
