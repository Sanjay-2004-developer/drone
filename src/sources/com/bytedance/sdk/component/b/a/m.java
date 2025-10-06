package com.bytedance.sdk.component.b.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Request.java */
/* loaded from: classes2.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public k f3364a;

    public abstract Object a();

    public abstract g b();

    public abstract String c();

    public abstract Map<String, List<String>> d();

    public abstract com.bytedance.sdk.component.b.a.a e();

    public n f() {
        return null;
    }

    public void a(k kVar) {
        this.f3364a = kVar;
    }

    public a g() {
        return new a(this);
    }

    /* compiled from: Request.java */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        com.bytedance.sdk.component.b.a.a f3365a;

        /* renamed from: b, reason: collision with root package name */
        Map<String, List<String>> f3366b;

        /* renamed from: c, reason: collision with root package name */
        g f3367c;

        /* renamed from: d, reason: collision with root package name */
        String f3368d;

        /* renamed from: e, reason: collision with root package name */
        Object f3369e;

        /* renamed from: f, reason: collision with root package name */
        n f3370f;

        public a() {
            this.f3366b = new HashMap();
        }

        public a a(com.bytedance.sdk.component.b.a.a aVar) {
            this.f3365a = aVar;
            return this;
        }

        a(m mVar) {
            this.f3367c = mVar.b();
            this.f3368d = mVar.c();
            this.f3366b = mVar.d();
            this.f3369e = mVar.a();
            this.f3370f = mVar.f();
            this.f3365a = mVar.e();
        }

        public a a(Object obj) {
            this.f3369e = obj;
            return this;
        }

        public a a(String str) {
            return a(g.c(str));
        }

        public a a(g gVar) {
            this.f3367c = gVar;
            return this;
        }

        public a a(String str, String str2) {
            return b(str, str2);
        }

        public a b(String str, String str2) {
            if (!this.f3366b.containsKey(str)) {
                this.f3366b.put(str, new ArrayList());
            }
            this.f3366b.get(str).add(str2);
            return this;
        }

        public a a() {
            return a("GET", (n) null);
        }

        private a a(String str, n nVar) {
            this.f3368d = str;
            this.f3370f = nVar;
            return this;
        }

        public a a(n nVar) {
            return a("POST", nVar);
        }

        public m b() {
            return new m() { // from class: com.bytedance.sdk.component.b.a.m.a.1
                public String toString() {
                    return "";
                }

                @Override // com.bytedance.sdk.component.b.a.m
                public Object a() {
                    return a.this.f3369e;
                }

                @Override // com.bytedance.sdk.component.b.a.m
                public g b() {
                    return a.this.f3367c;
                }

                @Override // com.bytedance.sdk.component.b.a.m
                public String c() {
                    return a.this.f3368d;
                }

                @Override // com.bytedance.sdk.component.b.a.m
                public Map d() {
                    return a.this.f3366b;
                }

                @Override // com.bytedance.sdk.component.b.a.m
                public com.bytedance.sdk.component.b.a.a e() {
                    return a.this.f3365a;
                }

                @Override // com.bytedance.sdk.component.b.a.m
                public n f() {
                    return a.this.f3370f;
                }
            };
        }
    }
}
