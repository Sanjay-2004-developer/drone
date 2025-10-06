package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.a;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.ab;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: MixedMaterialMeta.java */
/* loaded from: classes2.dex */
public class r extends q {

    /* renamed from: a, reason: collision with root package name */
    private final a f6423a;

    /* renamed from: b, reason: collision with root package name */
    private q f6424b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6425c;

    public r(a aVar) {
        this.f6423a = aVar;
        this.f6424b = aVar.e();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String f() {
        return this.f6424b.f();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void e(String str) {
        this.f6424b.e(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String g() {
        return this.f6424b.g();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void f(String str) {
        this.f6424b.f(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean h() {
        return this.f6424b.h();
    }

    public a bv() {
        return this.f6423a;
    }

    public boolean bw() {
        return this.f6423a.f();
    }

    public a.C0143a bx() {
        return this.f6423a.h();
    }

    public List<q> by() {
        List<q> c2 = this.f6423a.c();
        return c2 != null ? c2 : new ArrayList();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public p i() {
        return this.f6424b.i();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(p pVar) {
        this.f6424b.a(pVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public d j() {
        return this.f6424b.j();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(d dVar) {
        this.f6424b.a(dVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int k() {
        return this.f6424b.k();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int l() {
        return this.f6424b.l();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public long m() {
        return this.f6424b.m();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public t n() {
        return this.f6424b.n();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(t tVar) {
        this.f6424b.a(tVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int o() {
        return this.f6424b.o();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(int i2) {
        this.f6424b.a(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int p() {
        return this.f6424b.p();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void b(int i2) {
        this.f6424b.b(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(int i2, int i3) {
        this.f6424b.a(i2, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int q() {
        return this.f6424b.q();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(double d2) {
        this.f6424b.a(d2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int r() {
        return this.f6424b.r();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void b(double d2) {
        this.f6424b.b(d2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String s() {
        return this.f6424b.s();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void g(String str) {
        this.f6424b.g(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int t() {
        return this.f6424b.t();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void c(int i2) {
        this.f6424b.c(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int u() {
        return this.f6424b.u();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void d(int i2) {
        this.f6424b.d(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void e(int i2) {
        this.f6424b.e(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void h(String str) {
        this.f6424b.h(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean v() {
        return this.f6424b.v();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int w() {
        return this.f6424b.w();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void f(int i2) {
        this.f6424b.f(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int x() {
        return this.f6424b.x();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void g(int i2) {
        this.f6424b.g(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int y() {
        return this.f6424b.y();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void h(int i2) {
        this.f6424b.h(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String z() {
        return this.f6424b.z();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void i(String str) {
        this.f6424b.i(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int A() {
        return this.f6424b.A();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void i(int i2) {
        this.f6424b.i(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void j(int i2) {
        this.f6424b.j(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int B() {
        return this.f6424b.B();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void k(int i2) {
        this.f6424b.k(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public h C() {
        return this.f6424b.C();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(h hVar) {
        this.f6424b.a(hVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public AdSlot D() {
        return this.f6424b.D();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(AdSlot adSlot) {
        this.f6424b.a(adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void l(int i2) {
        this.f6424b.l(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int E() {
        return this.f6424b.E();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void m(int i2) {
        this.f6424b.m(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void n(int i2) {
        this.f6424b.n(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void o(int i2) {
        this.f6424b.o(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void p(int i2) {
        this.f6424b.p(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String F() {
        return this.f6424b.F();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void j(String str) {
        this.f6424b.j(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean G() {
        return this.f6424b.G();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int H() {
        return this.f6424b.H();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void q(int i2) {
        this.f6424b.q(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public q.a I() {
        return this.f6424b.I();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(q.a aVar) {
        this.f6424b.a(aVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int J() {
        return this.f6424b.J();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public com.bykv.vk.openvk.component.video.api.c.b K() {
        return this.f6424b.K();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(com.bykv.vk.openvk.component.video.api.c.b bVar) {
        this.f6424b.a(bVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(k kVar) {
        this.f6424b.a(kVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String L() {
        return this.f6424b.L();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void k(String str) {
        this.f6424b.k(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int M() {
        return this.f6424b.M();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void r(int i2) {
        this.f6424b.r(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public n N() {
        return this.f6424b.N();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(n nVar) {
        this.f6424b.a(nVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public n O() {
        return this.f6424b.O();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void b(n nVar) {
        this.f6424b.b(nVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String P() {
        return this.f6424b.P();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void l(String str) {
        this.f6424b.l(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public List<n> Q() {
        return this.f6424b.Q();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void c(n nVar) {
        this.f6424b.c(nVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String R() {
        return this.f6424b.R();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void m(String str) {
        this.f6424b.m(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public long aU() {
        return this.f6424b.aU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public List<String> S() {
        return this.f6424b.S();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public List<String> T() {
        return this.f6424b.T();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public List<String> U() {
        return this.f6424b.U();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String V() {
        return this.f6424b.V();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void n(String str) {
        this.f6424b.n(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String W() {
        return this.f6424b.W();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void o(String str) {
        this.f6424b.o(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String X() {
        return this.f6424b.X();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void p(String str) {
        this.f6424b.p(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String Y() {
        return this.f6424b.Y();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void q(String str) {
        this.f6424b.q(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String Z() {
        return this.f6424b.Z();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void r(String str) {
        this.f6424b.r(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public c aa() {
        return this.f6424b.aa();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(c cVar) {
        this.f6424b.a(cVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public j ab() {
        return this.f6424b.ab();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(j jVar) {
        this.f6424b.a(jVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String ac() {
        return this.f6424b.ac();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void s(String str) {
        this.f6424b.s(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int ad() {
        return this.f6424b.ad();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void s(int i2) {
        this.f6424b.s(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public List<FilterWord> ae() {
        return this.f6424b.ae();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(FilterWord filterWord) {
        this.f6424b.a(filterWord);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String af() {
        return this.f6424b.af();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void t(String str) {
        this.f6424b.t(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public long ag() {
        return this.f6424b.ag();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void b(long j2) {
        this.f6424b.b(j2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void t(int i2) {
        this.f6424b.t(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean ah() {
        return this.f6424b.ah();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void d(boolean z) {
        this.f6424b.d(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public Map<String, Object> ai() {
        return this.f6424b.ai();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(Map<String, Object> map) {
        this.f6424b.a(map);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public JSONObject aj() {
        return this.f6424b.aj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void b(JSONObject jSONObject) {
        this.f6424b.b(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void u(String str) {
        this.f6424b.u(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int ak() {
        return this.f6424b.ak();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void u(int i2) {
        this.f6424b.u(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public float al() {
        return this.f6424b.al();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(float f2) {
        this.f6424b.a(f2);
    }

    public boolean equals(Object obj) {
        return this.f6424b.equals(obj);
    }

    public int hashCode() {
        return this.f6424b.hashCode();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean am() {
        return this.f6424b.am();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean an() {
        return this.f6424b.an();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void v(int i2) {
        this.f6424b.v(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void c(JSONObject jSONObject) {
        this.f6424b.c(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public JSONObject ao() {
        return this.f6424b.ao();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int ap() {
        return this.f6424b.ap();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void w(int i2) {
        this.f6424b.w(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aq() {
        return this.f6424b.aq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void x(int i2) {
        this.f6424b.x(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int ar() {
        return this.f6424b.ar();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void y(int i2) {
        this.f6424b.y(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int as() {
        return this.f6424b.as();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void z(int i2) {
        this.f6424b.z(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean at() {
        return this.f6424b.at();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public com.bytedance.sdk.openadsdk.core.g.a au() {
        return this.f6424b.au();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(com.bytedance.sdk.openadsdk.core.g.a aVar) {
        this.f6424b.a(aVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean av() {
        return this.f6424b.av();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String aw() {
        return this.f6424b.aw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void v(String str) {
        this.f6424b.v(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int ax() {
        return this.f6424b.ax();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public JSONObject ay() {
        return this.f6424b.ay();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void d(JSONObject jSONObject) {
        this.f6424b.d(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean az() {
        return this.f6424b.az();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void A(int i2) {
        this.f6424b.A(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void aA() {
        this.f6424b.aA();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean aB() {
        return this.f6424b.aB();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aC() {
        return this.f6424b.aC();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void B(int i2) {
        this.f6424b.B(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aD() {
        return this.f6424b.aD();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void C(int i2) {
        this.f6424b.C(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aE() {
        return this.f6424b.aE();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void D(int i2) {
        this.f6424b.D(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String aF() {
        return this.f6424b.aF();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String[] aG() {
        return this.f6424b.aG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(String[] strArr) {
        this.f6424b.a(strArr);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(l lVar) {
        this.f6424b.a(lVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public l aH() {
        return this.f6424b.aH();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public com.bytedance.sdk.component.widget.b.a aJ() {
        return this.f6424b.aJ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aK() {
        return this.f6424b.aK();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void F(int i2) {
        this.f6424b.F(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aL() {
        return this.f6424b.aL();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void G(int i2) {
        this.f6424b.G(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public com.bykv.vk.openvk.component.video.api.c.b aM() {
        return this.f6424b.aM();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void b(com.bykv.vk.openvk.component.video.api.c.b bVar) {
        this.f6424b.b(bVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public com.bykv.vk.openvk.component.video.api.c.b aN() {
        return this.f6424b.aN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void c(com.bykv.vk.openvk.component.video.api.c.b bVar) {
        this.f6424b.c(bVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String aO() {
        return this.f6424b.aO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void w(String str) {
        this.f6424b.w(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aP() {
        return this.f6424b.aP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void H(int i2) {
        this.f6424b.H(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean aQ() {
        return this.f6424b.aQ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public JSONObject aR() {
        return this.f6424b.aR();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aS() {
        return this.f6424b.aS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aT() {
        return this.f6424b.aT();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean aV() {
        return this.f6424b.aV();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean aW() {
        return this.f6424b.aW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean aX() {
        return this.f6424b.aX();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean aY() {
        return this.f6424b.aY();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aZ() {
        return this.f6424b.aZ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public double ba() {
        return this.f6424b.ba();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String x(String str) {
        return this.f6424b.x(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String bb() {
        return this.f6424b.bb();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String bc() {
        return this.f6424b.bc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bd() {
        return this.f6424b.bd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int be() {
        return this.f6424b.be();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void I(int i2) {
        this.f6424b.I(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bf() {
        return this.f6424b.bf();
    }

    public void K(int i2) {
        List<q> c2 = this.f6423a.c();
        com.bytedance.sdk.component.utils.l.b("MixedMaterialMeta", "chooseAd: " + i2 + ", " + c2.size());
        if (i2 >= c2.size()) {
            i2 = 0;
        } else if (i2 < 0) {
            return;
        }
        this.f6424b = c2.get(i2);
        this.f6425c = true;
    }

    public boolean bz() {
        return this.f6425c;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean c() {
        return this.f6424b.c();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void a(boolean z) {
        this.f6424b.a(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean d() {
        return this.f6424b.d();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void b(boolean z) {
        this.f6424b.b(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean e() {
        return this.f6424b.e();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void c(boolean z) {
        this.f6424b.c(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bg() {
        return this.f6424b.bg();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bh() {
        return this.f6424b.bh();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bi() {
        return this.f6424b.bi();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void E(int i2) {
        this.f6424b.E(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public int aI() {
        return this.f6424b.aI();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bj() {
        return this.f6424b.bj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public ab bk() {
        return this.f6424b.bk();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public long bm() {
        return this.f6424b.bm();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void c(long j2) {
        this.f6424b.c(j2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bn() {
        return this.f6424b.bn();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void e(boolean z) {
        this.f6424b.e(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bo() {
        return this.f6424b.bo();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void f(boolean z) {
        this.f6424b.f(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void y(String str) {
        this.f6424b.y(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String bp() {
        return this.f6424b.bp();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void J(int i2) {
        this.f6424b.J(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void z(String str) {
        this.f6424b.z(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String bq() {
        return this.f6424b.bq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public String bs() {
        return this.f6424b.bs();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void bt() {
        this.f6424b.bt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean bu() {
        return this.f6424b.bu();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public boolean br() {
        return this.f6424b.br();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.q
    public void bl() {
        this.f6424b.bl();
    }
}
