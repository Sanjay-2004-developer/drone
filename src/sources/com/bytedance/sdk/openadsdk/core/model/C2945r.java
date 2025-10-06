package com.bytedance.sdk.openadsdk.core.model;

import com.bykv.p106vk.openvk.component.video.api.p123c.C1926b;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.widget.p215b.C2549a;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.core.p246g.C2898a;
import com.bytedance.sdk.openadsdk.utils.C3163ab;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: MixedMaterialMeta.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.model.r */
/* loaded from: classes2.dex */
public class C2945r extends AbstractC2944q {

    /* renamed from: a */
    private final C2928a f11409a;

    /* renamed from: b */
    private AbstractC2944q f11410b;

    /* renamed from: c */
    private boolean f11411c;

    public C2945r(C2928a c2928a) {
        this.f11409a = c2928a;
        this.f11410b = c2928a.m15989e();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: f */
    public String mo16370f() {
        return this.f11410b.mo16370f();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: e */
    public void mo16367e(String str) {
        this.f11410b.mo16367e(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: g */
    public String mo16374g() {
        return this.f11410b.mo16374g();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: f */
    public void mo16372f(String str) {
        this.f11410b.mo16372f(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: h */
    public boolean mo16379h() {
        return this.f11410b.mo16379h();
    }

    /* renamed from: bv */
    public C2928a m16454bv() {
        return this.f11409a;
    }

    /* renamed from: bw */
    public boolean m16455bw() {
        return this.f11409a.m15990f();
    }

    /* renamed from: bx */
    public C2928a.a m16456bx() {
        return this.f11409a.m15992h();
    }

    /* renamed from: by */
    public List<AbstractC2944q> m16457by() {
        List<AbstractC2944q> m15986c = this.f11409a.m15986c();
        return m15986c != null ? m15986c : new ArrayList();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: i */
    public C2943p mo16380i() {
        return this.f11410b.mo16380i();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16269a(C2943p c2943p) {
        this.f11410b.mo16269a(c2943p);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: j */
    public C2931d mo16383j() {
        return this.f11410b.mo16383j();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16263a(C2931d c2931d) {
        this.f11410b.mo16263a(c2931d);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: k */
    public int mo16386k() {
        return this.f11410b.mo16386k();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: l */
    public int mo16389l() {
        return this.f11410b.mo16389l();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: m */
    public long mo16392m() {
        return this.f11410b.mo16392m();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: n */
    public C2947t mo16395n() {
        return this.f11410b.mo16395n();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16271a(C2947t c2947t) {
        this.f11410b.mo16271a(c2947t);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: o */
    public int mo16398o() {
        return this.f11410b.mo16398o();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16255a(int i2) {
        this.f11410b.mo16255a(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: p */
    public int mo16401p() {
        return this.f11410b.mo16401p();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: b */
    public void mo16328b(int i2) {
        this.f11410b.mo16328b(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16256a(int i2, int i3) {
        this.f11410b.mo16256a(i2, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: q */
    public int mo16404q() {
        return this.f11410b.mo16404q();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16253a(double d2) {
        this.f11410b.mo16253a(d2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: r */
    public int mo16407r() {
        return this.f11410b.mo16407r();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: b */
    public void mo16327b(double d2) {
        this.f11410b.mo16327b(d2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: s */
    public String mo16410s() {
        return this.f11410b.mo16410s();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: g */
    public void mo16376g(String str) {
        this.f11410b.mo16376g(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: t */
    public int mo16413t() {
        return this.f11410b.mo16413t();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: c */
    public void mo16355c(int i2) {
        this.f11410b.mo16355c(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: u */
    public int mo16416u() {
        return this.f11410b.mo16416u();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: d */
    public void mo16362d(int i2) {
        this.f11410b.mo16362d(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: e */
    public void mo16366e(int i2) {
        this.f11410b.mo16366e(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: h */
    public void mo16378h(String str) {
        this.f11410b.mo16378h(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: v */
    public boolean mo16421v() {
        return this.f11410b.mo16421v();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: w */
    public int mo16422w() {
        return this.f11410b.mo16422w();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: f */
    public void mo16371f(int i2) {
        this.f11410b.mo16371f(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: x */
    public int mo16425x() {
        return this.f11410b.mo16425x();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: g */
    public void mo16375g(int i2) {
        this.f11410b.mo16375g(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: y */
    public int mo16428y() {
        return this.f11410b.mo16428y();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: h */
    public void mo16377h(int i2) {
        this.f11410b.mo16377h(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: z */
    public String mo16431z() {
        return this.f11410b.mo16431z();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: i */
    public void mo16382i(String str) {
        this.f11410b.mo16382i(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: A */
    public int mo16216A() {
        return this.f11410b.mo16216A();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: i */
    public void mo16381i(int i2) {
        this.f11410b.mo16381i(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: j */
    public void mo16384j(int i2) {
        this.f11410b.mo16384j(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: B */
    public int mo16218B() {
        return this.f11410b.mo16218B();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: k */
    public void mo16387k(int i2) {
        this.f11410b.mo16387k(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: C */
    public C2935h mo16220C() {
        return this.f11410b.mo16220C();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16264a(C2935h c2935h) {
        this.f11410b.mo16264a(c2935h);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: D */
    public AdSlot mo16222D() {
        return this.f11410b.mo16222D();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16259a(AdSlot adSlot) {
        this.f11410b.mo16259a(adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: l */
    public void mo16390l(int i2) {
        this.f11410b.mo16390l(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: E */
    public int mo16224E() {
        return this.f11410b.mo16224E();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: m */
    public void mo16393m(int i2) {
        this.f11410b.mo16393m(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: n */
    public void mo16396n(int i2) {
        this.f11410b.mo16396n(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: o */
    public void mo16399o(int i2) {
        this.f11410b.mo16399o(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: p */
    public void mo16402p(int i2) {
        this.f11410b.mo16402p(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: F */
    public String mo16226F() {
        return this.f11410b.mo16226F();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: j */
    public void mo16385j(String str) {
        this.f11410b.mo16385j(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: G */
    public boolean mo16229G() {
        return this.f11410b.mo16229G();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: H */
    public int mo16230H() {
        return this.f11410b.mo16230H();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: q */
    public void mo16405q(int i2) {
        this.f11410b.mo16405q(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: I */
    public AbstractC2944q.a mo16232I() {
        return this.f11410b.mo16232I();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16270a(AbstractC2944q.a aVar) {
        this.f11410b.mo16270a(aVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: J */
    public int mo16234J() {
        return this.f11410b.mo16234J();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: K */
    public C1926b mo16236K() {
        return this.f11410b.mo16236K();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16258a(C1926b c1926b) {
        this.f11410b.mo16258a(c1926b);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16266a(C2938k c2938k) {
        this.f11410b.mo16266a(c2938k);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: L */
    public String mo16237L() {
        return this.f11410b.mo16237L();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: k */
    public void mo16388k(String str) {
        this.f11410b.mo16388k(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: M */
    public int mo16238M() {
        return this.f11410b.mo16238M();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: r */
    public void mo16408r(int i2) {
        this.f11410b.mo16408r(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: N */
    public C2941n mo16239N() {
        return this.f11410b.mo16239N();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16268a(C2941n c2941n) {
        this.f11410b.mo16268a(c2941n);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: O */
    public C2941n mo16240O() {
        return this.f11410b.mo16240O();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: b */
    public void mo16331b(C2941n c2941n) {
        this.f11410b.mo16331b(c2941n);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: P */
    public String mo16241P() {
        return this.f11410b.mo16241P();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: l */
    public void mo16391l(String str) {
        this.f11410b.mo16391l(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: Q */
    public List<C2941n> mo16242Q() {
        return this.f11410b.mo16242Q();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: c */
    public void mo16358c(C2941n c2941n) {
        this.f11410b.mo16358c(c2941n);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: R */
    public String mo16243R() {
        return this.f11410b.mo16243R();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: m */
    public void mo16394m(String str) {
        this.f11410b.mo16394m(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aU */
    public long mo16295aU() {
        return this.f11410b.mo16295aU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: S */
    public List<String> mo16244S() {
        return this.f11410b.mo16244S();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: T */
    public List<String> mo16245T() {
        return this.f11410b.mo16245T();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: U */
    public List<String> mo16246U() {
        return this.f11410b.mo16246U();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: V */
    public String mo16247V() {
        return this.f11410b.mo16247V();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: n */
    public void mo16397n(String str) {
        this.f11410b.mo16397n(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: W */
    public String mo16248W() {
        return this.f11410b.mo16248W();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: o */
    public void mo16400o(String str) {
        this.f11410b.mo16400o(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: X */
    public String mo16249X() {
        return this.f11410b.mo16249X();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: p */
    public void mo16403p(String str) {
        this.f11410b.mo16403p(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: Y */
    public String mo16250Y() {
        return this.f11410b.mo16250Y();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: q */
    public void mo16406q(String str) {
        this.f11410b.mo16406q(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: Z */
    public String mo16251Z() {
        return this.f11410b.mo16251Z();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: r */
    public void mo16409r(String str) {
        this.f11410b.mo16409r(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aa */
    public C2930c mo16301aa() {
        return this.f11410b.mo16301aa();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16262a(C2930c c2930c) {
        this.f11410b.mo16262a(c2930c);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ab */
    public C2937j mo16302ab() {
        return this.f11410b.mo16302ab();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16265a(C2937j c2937j) {
        this.f11410b.mo16265a(c2937j);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ac */
    public String mo16303ac() {
        return this.f11410b.mo16303ac();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: s */
    public void mo16412s(String str) {
        this.f11410b.mo16412s(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ad */
    public int mo16304ad() {
        return this.f11410b.mo16304ad();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: s */
    public void mo16411s(int i2) {
        this.f11410b.mo16411s(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ae */
    public List<FilterWord> mo16305ae() {
        return this.f11410b.mo16305ae();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16260a(FilterWord filterWord) {
        this.f11410b.mo16260a(filterWord);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: af */
    public String mo16306af() {
        return this.f11410b.mo16306af();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: t */
    public void mo16415t(String str) {
        this.f11410b.mo16415t(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ag */
    public long mo16307ag() {
        return this.f11410b.mo16307ag();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: b */
    public void mo16329b(long j2) {
        this.f11410b.mo16329b(j2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: t */
    public void mo16414t(int i2) {
        this.f11410b.mo16414t(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ah */
    public boolean mo16308ah() {
        return this.f11410b.mo16308ah();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: d */
    public void mo16364d(boolean z) {
        this.f11410b.mo16364d(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ai */
    public Map<String, Object> mo16309ai() {
        return this.f11410b.mo16309ai();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16272a(Map<String, Object> map) {
        this.f11410b.mo16272a(map);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aj */
    public JSONObject mo16310aj() {
        return this.f11410b.mo16310aj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: b */
    public void mo16332b(JSONObject jSONObject) {
        this.f11410b.mo16332b(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: u */
    public void mo16418u(String str) {
        this.f11410b.mo16418u(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ak */
    public int mo16311ak() {
        return this.f11410b.mo16311ak();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: u */
    public void mo16417u(int i2) {
        this.f11410b.mo16417u(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: al */
    public float mo16312al() {
        return this.f11410b.mo16312al();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16254a(float f2) {
        this.f11410b.mo16254a(f2);
    }

    public boolean equals(Object obj) {
        return this.f11410b.equals(obj);
    }

    public int hashCode() {
        return this.f11410b.hashCode();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: am */
    public boolean mo16313am() {
        return this.f11410b.mo16313am();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: an */
    public boolean mo16314an() {
        return this.f11410b.mo16314an();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: v */
    public void mo16419v(int i2) {
        this.f11410b.mo16419v(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: c */
    public void mo16359c(JSONObject jSONObject) {
        this.f11410b.mo16359c(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ao */
    public JSONObject mo16315ao() {
        return this.f11410b.mo16315ao();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ap */
    public int mo16316ap() {
        return this.f11410b.mo16316ap();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: w */
    public void mo16423w(int i2) {
        this.f11410b.mo16423w(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aq */
    public int mo16317aq() {
        return this.f11410b.mo16317aq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: x */
    public void mo16427x(int i2) {
        this.f11410b.mo16427x(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ar */
    public int mo16318ar() {
        return this.f11410b.mo16318ar();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: y */
    public void mo16429y(int i2) {
        this.f11410b.mo16429y(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: as */
    public int mo16319as() {
        return this.f11410b.mo16319as();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: z */
    public void mo16432z(int i2) {
        this.f11410b.mo16432z(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: at */
    public boolean mo16320at() {
        return this.f11410b.mo16320at();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: au */
    public C2898a mo16321au() {
        return this.f11410b.mo16321au();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16261a(C2898a c2898a) {
        this.f11410b.mo16261a(c2898a);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: av */
    public boolean mo16322av() {
        return this.f11410b.mo16322av();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aw */
    public String mo16323aw() {
        return this.f11410b.mo16323aw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: v */
    public void mo16420v(String str) {
        this.f11410b.mo16420v(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ax */
    public int mo16324ax() {
        return this.f11410b.mo16324ax();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ay */
    public JSONObject mo16325ay() {
        return this.f11410b.mo16325ay();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: d */
    public void mo16363d(JSONObject jSONObject) {
        this.f11410b.mo16363d(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: az */
    public boolean mo16326az() {
        return this.f11410b.mo16326az();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: A */
    public void mo16217A(int i2) {
        this.f11410b.mo16217A(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aA */
    public void mo16275aA() {
        this.f11410b.mo16275aA();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aB */
    public boolean mo16276aB() {
        return this.f11410b.mo16276aB();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aC */
    public int mo16277aC() {
        return this.f11410b.mo16277aC();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: B */
    public void mo16219B(int i2) {
        this.f11410b.mo16219B(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aD */
    public int mo16278aD() {
        return this.f11410b.mo16278aD();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: C */
    public void mo16221C(int i2) {
        this.f11410b.mo16221C(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aE */
    public int mo16279aE() {
        return this.f11410b.mo16279aE();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: D */
    public void mo16223D(int i2) {
        this.f11410b.mo16223D(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aF */
    public String mo16280aF() {
        return this.f11410b.mo16280aF();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aG */
    public String[] mo16281aG() {
        return this.f11410b.mo16281aG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16274a(String[] strArr) {
        this.f11410b.mo16274a(strArr);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16267a(C2939l c2939l) {
        this.f11410b.mo16267a(c2939l);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aH */
    public C2939l mo16282aH() {
        return this.f11410b.mo16282aH();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aJ */
    public C2549a mo16284aJ() {
        return this.f11410b.mo16284aJ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aK */
    public int mo16285aK() {
        return this.f11410b.mo16285aK();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: F */
    public void mo16227F(int i2) {
        this.f11410b.mo16227F(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aL */
    public int mo16286aL() {
        return this.f11410b.mo16286aL();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: G */
    public void mo16228G(int i2) {
        this.f11410b.mo16228G(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aM */
    public C1926b mo16287aM() {
        return this.f11410b.mo16287aM();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: b */
    public void mo16330b(C1926b c1926b) {
        this.f11410b.mo16330b(c1926b);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aN */
    public C1926b mo16288aN() {
        return this.f11410b.mo16288aN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: c */
    public void mo16357c(C1926b c1926b) {
        this.f11410b.mo16357c(c1926b);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aO */
    public String mo16289aO() {
        return this.f11410b.mo16289aO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: w */
    public void mo16424w(String str) {
        this.f11410b.mo16424w(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aP */
    public int mo16290aP() {
        return this.f11410b.mo16290aP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: H */
    public void mo16231H(int i2) {
        this.f11410b.mo16231H(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aQ */
    public boolean mo16291aQ() {
        return this.f11410b.mo16291aQ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aR */
    public JSONObject mo16292aR() {
        return this.f11410b.mo16292aR();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aS */
    public int mo16293aS() {
        return this.f11410b.mo16293aS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aT */
    public int mo16294aT() {
        return this.f11410b.mo16294aT();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aV */
    public boolean mo16296aV() {
        return this.f11410b.mo16296aV();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aW */
    public boolean mo16297aW() {
        return this.f11410b.mo16297aW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aX */
    public boolean mo16298aX() {
        return this.f11410b.mo16298aX();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aY */
    public boolean mo16299aY() {
        return this.f11410b.mo16299aY();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aZ */
    public int mo16300aZ() {
        return this.f11410b.mo16300aZ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: ba */
    public double mo16334ba() {
        return this.f11410b.mo16334ba();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: x */
    public String mo16426x(String str) {
        return this.f11410b.mo16426x(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bb */
    public String mo16335bb() {
        return this.f11410b.mo16335bb();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bc */
    public String mo16336bc() {
        return this.f11410b.mo16336bc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bd */
    public boolean mo16337bd() {
        return this.f11410b.mo16337bd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: be */
    public int mo16338be() {
        return this.f11410b.mo16338be();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: I */
    public void mo16233I(int i2) {
        this.f11410b.mo16233I(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bf */
    public boolean mo16339bf() {
        return this.f11410b.mo16339bf();
    }

    /* renamed from: K */
    public void m16453K(int i2) {
        List<AbstractC2944q> m15986c = this.f11409a.m15986c();
        C2528l.m13477b("MixedMaterialMeta", "chooseAd: " + i2 + ", " + m15986c.size());
        if (i2 >= m15986c.size()) {
            i2 = 0;
        } else if (i2 < 0) {
            return;
        }
        this.f11410b = m15986c.get(i2);
        this.f11411c = true;
    }

    /* renamed from: bz */
    public boolean m16458bz() {
        return this.f11411c;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: c */
    public boolean mo16361c() {
        return this.f11410b.mo16361c();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: a */
    public void mo16273a(boolean z) {
        this.f11410b.mo16273a(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: d */
    public boolean mo16365d() {
        return this.f11410b.mo16365d();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: b */
    public void mo16333b(boolean z) {
        this.f11410b.mo16333b(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: e */
    public boolean mo16369e() {
        return this.f11410b.mo16369e();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: c */
    public void mo16360c(boolean z) {
        this.f11410b.mo16360c(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bg */
    public boolean mo16340bg() {
        return this.f11410b.mo16340bg();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bh */
    public boolean mo16341bh() {
        return this.f11410b.mo16341bh();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bi */
    public boolean mo16342bi() {
        return this.f11410b.mo16342bi();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: E */
    public void mo16225E(int i2) {
        this.f11410b.mo16225E(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: aI */
    public int mo16283aI() {
        return this.f11410b.mo16283aI();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bj */
    public boolean mo16343bj() {
        return this.f11410b.mo16343bj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bk */
    public C3163ab mo16344bk() {
        return this.f11410b.mo16344bk();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bm */
    public long mo16346bm() {
        return this.f11410b.mo16346bm();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: c */
    public void mo16356c(long j2) {
        this.f11410b.mo16356c(j2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bn */
    public boolean mo16347bn() {
        return this.f11410b.mo16347bn();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: e */
    public void mo16368e(boolean z) {
        this.f11410b.mo16368e(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bo */
    public boolean mo16348bo() {
        return this.f11410b.mo16348bo();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: f */
    public void mo16373f(boolean z) {
        this.f11410b.mo16373f(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: y */
    public void mo16430y(String str) {
        this.f11410b.mo16430y(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bp */
    public String mo16349bp() {
        return this.f11410b.mo16349bp();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: J */
    public void mo16235J(int i2) {
        this.f11410b.mo16235J(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: z */
    public void mo16433z(String str) {
        this.f11410b.mo16433z(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bq */
    public String mo16350bq() {
        return this.f11410b.mo16350bq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bs */
    public String mo16352bs() {
        return this.f11410b.mo16352bs();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bt */
    public void mo16353bt() {
        this.f11410b.mo16353bt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bu */
    public boolean mo16354bu() {
        return this.f11410b.mo16354bu();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: br */
    public boolean mo16351br() {
        return this.f11410b.mo16351br();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.AbstractC2944q
    /* renamed from: bl */
    public void mo16345bl() {
        this.f11410b.mo16345bl();
    }
}
