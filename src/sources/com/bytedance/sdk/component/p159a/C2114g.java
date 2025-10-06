package com.bytedance.sdk.component.p159a;

import com.bytedance.sdk.component.p159a.AbstractC2111d;
import com.bytedance.sdk.component.p159a.C2127t;
import com.bytedance.sdk.component.p159a.C2129v;
import com.bytedance.sdk.component.p159a.C2130w;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

/* compiled from: CallHandler.java */
/* renamed from: com.bytedance.sdk.component.a.g */
/* loaded from: classes2.dex */
class C2114g implements C2130w.a {

    /* renamed from: a */
    private final C2115h f6817a;

    /* renamed from: b */
    private final C2128u f6818b;

    /* renamed from: c */
    private final Map<String, AbstractC2109b> f6819c = new HashMap();

    /* renamed from: d */
    private final Map<String, AbstractC2111d.b> f6820d = new HashMap();

    /* renamed from: e */
    private final List<C2124q> f6821e = new ArrayList();

    /* renamed from: f */
    private final Set<AbstractC2111d> f6822f = new HashSet();

    /* renamed from: g */
    private final InterfaceC2120m f6823g;

    /* renamed from: h */
    private final boolean f6824h;

    /* renamed from: i */
    private final boolean f6825i;

    /* renamed from: j */
    private final AbstractC2108a f6826j;

    C2114g(C2117j c2117j, AbstractC2108a abstractC2108a, C2129v c2129v) {
        this.f6826j = abstractC2108a;
        this.f6817a = c2117j.f6839d;
        C2128u c2128u = new C2128u(c2129v, c2117j.f6847l, c2117j.f6848m);
        this.f6818b = c2128u;
        c2128u.m11182a(this);
        c2128u.m11181a(c2117j.f6851p);
        this.f6823g = c2117j.f6844i;
        this.f6824h = c2117j.f6843h;
        this.f6825i = c2117j.f6850o;
    }

    /* renamed from: a */
    a m11115a(C2124q c2124q, C2113f c2113f) throws Exception {
        AbstractC2109b abstractC2109b = this.f6819c.get(c2124q.f6856d);
        if (abstractC2109b != null) {
            try {
                EnumC2131x m11113b = m11113b(c2113f.f6814b, abstractC2109b);
                c2113f.f6816d = m11113b;
                if (m11113b == null) {
                    InterfaceC2120m interfaceC2120m = this.f6823g;
                    if (interfaceC2120m != null) {
                        interfaceC2120m.m11147a(c2113f.f6814b, c2124q.f6856d, 1);
                    }
                    C2116i.m11124a("Permission denied, call: " + c2124q);
                    throw new C2126s(-1);
                }
                if (abstractC2109b instanceof AbstractC2112e) {
                    C2116i.m11124a("Processing stateless call: " + c2124q);
                    return m11110a(c2124q, (AbstractC2112e) abstractC2109b, c2113f);
                }
                if (abstractC2109b instanceof AbstractC2110c) {
                    C2116i.m11124a("Processing raw call: " + c2124q);
                    return m11108a(c2124q, (AbstractC2110c) abstractC2109b, m11113b);
                }
            } catch (C2129v.a e2) {
                C2116i.m11125a("No remote permission config fetched, call pending: " + c2124q, e2);
                this.f6821e.add(c2124q);
                return new a(false, C2132y.m11198a());
            }
        }
        AbstractC2111d.b bVar = this.f6820d.get(c2124q.f6856d);
        if (bVar != null) {
            AbstractC2111d mo11105a = bVar.mo11105a();
            mo11105a.m11093a(c2124q.f6856d);
            EnumC2131x m11113b2 = m11113b(c2113f.f6814b, mo11105a);
            c2113f.f6816d = m11113b2;
            if (m11113b2 == null) {
                C2116i.m11124a("Permission denied, call: " + c2124q);
                mo11105a.m11102e();
                throw new C2126s(-1);
            }
            C2116i.m11124a("Processing stateful call: " + c2124q);
            return m11109a(c2124q, mo11105a, c2113f);
        }
        InterfaceC2120m interfaceC2120m2 = this.f6823g;
        if (interfaceC2120m2 != null) {
            interfaceC2120m2.m11147a(c2113f.f6814b, c2124q.f6856d, 2);
        }
        C2116i.m11127b("Received call: " + c2124q + ", but not registered.");
        return null;
    }

    /* renamed from: a */
    void m11118a(String str, AbstractC2112e<?, ?> abstractC2112e) {
        abstractC2112e.m11093a(str);
        this.f6819c.put(str, abstractC2112e);
        C2116i.m11124a("JsBridge stateless method registered: " + str);
    }

    /* renamed from: a */
    void m11117a(String str, AbstractC2111d.b bVar) {
        this.f6820d.put(str, bVar);
        C2116i.m11124a("JsBridge stateful method registered: " + str);
    }

    /* renamed from: a */
    void m11116a() {
        Iterator<AbstractC2111d> it = this.f6822f.iterator();
        while (it.hasNext()) {
            it.next().m11103f();
        }
        this.f6822f.clear();
        this.f6819c.clear();
        this.f6820d.clear();
        this.f6818b.m11184b(this);
    }

    /* renamed from: a */
    private a m11110a(C2124q c2124q, AbstractC2112e abstractC2112e, C2113f c2113f) throws Exception {
        return new a(true, C2132y.m11199a(this.f6817a.m11122a((C2115h) abstractC2112e.mo11106a(m11111a(c2124q.f6857e, (AbstractC2109b) abstractC2112e), c2113f))));
    }

    /* renamed from: a */
    private a m11109a(final C2124q c2124q, final AbstractC2111d abstractC2111d, C2113f c2113f) throws Exception {
        this.f6822f.add(abstractC2111d);
        abstractC2111d.m11098a(m11111a(c2124q.f6857e, abstractC2111d), c2113f, new AbstractC2111d.a() { // from class: com.bytedance.sdk.component.a.g.1
            @Override // com.bytedance.sdk.component.p159a.AbstractC2111d.a
            /* renamed from: a */
            public void mo11104a(Throwable th) {
                if (C2114g.this.f6826j == null) {
                    return;
                }
                C2114g.this.f6826j.m11091b(C2132y.m11200a(th), c2124q);
                C2114g.this.f6822f.remove(abstractC2111d);
            }
        });
        return new a(false, C2132y.m11198a());
    }

    /* renamed from: a */
    private a m11108a(final C2124q c2124q, AbstractC2110c abstractC2110c, EnumC2131x enumC2131x) throws Exception {
        abstractC2110c.m11095a(c2124q, new C2127t(c2124q.f6856d, enumC2131x, new C2127t.a() { // from class: com.bytedance.sdk.component.a.g.2
        }));
        return new a(false, C2132y.m11198a());
    }

    /* renamed from: a */
    private Object m11111a(String str, AbstractC2109b abstractC2109b) throws JSONException {
        return this.f6817a.m11121a(str, m11112a(abstractC2109b)[0]);
    }

    /* renamed from: b */
    private EnumC2131x m11113b(String str, AbstractC2109b abstractC2109b) {
        if (this.f6825i) {
            return EnumC2131x.PRIVATE;
        }
        return this.f6818b.m11180a(this.f6824h, str, abstractC2109b);
    }

    /* renamed from: a */
    private static Type[] m11112a(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass == null) {
            throw new IllegalStateException("Method is not parameterized?!");
        }
        return ((ParameterizedType) genericSuperclass).getActualTypeArguments();
    }

    /* compiled from: CallHandler.java */
    /* renamed from: com.bytedance.sdk.component.a.g$a */
    static final class a {

        /* renamed from: a */
        boolean f6832a;

        /* renamed from: b */
        String f6833b;

        private a(boolean z, String str) {
            this.f6832a = z;
            this.f6833b = str;
        }
    }
}
