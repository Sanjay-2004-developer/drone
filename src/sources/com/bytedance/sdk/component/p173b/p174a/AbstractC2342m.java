package com.bytedance.sdk.component.p173b.p174a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Request.java */
/* renamed from: com.bytedance.sdk.component.b.a.m */
/* loaded from: classes2.dex */
public abstract class AbstractC2342m {

    /* renamed from: a */
    public AbstractC2340k f8006a;

    /* renamed from: a */
    public abstract Object mo12440a();

    /* renamed from: b */
    public abstract C2336g mo12442b();

    /* renamed from: c */
    public abstract String mo12443c();

    /* renamed from: d */
    public abstract Map<String, List<String>> mo12444d();

    /* renamed from: e */
    public abstract C2313a mo12445e();

    /* renamed from: f */
    public C2343n mo12446f() {
        return null;
    }

    /* renamed from: a */
    public void m12441a(AbstractC2340k abstractC2340k) {
        this.f8006a = abstractC2340k;
    }

    /* renamed from: g */
    public a m12447g() {
        return new a(this);
    }

    /* compiled from: Request.java */
    /* renamed from: com.bytedance.sdk.component.b.a.m$a */
    public static class a {

        /* renamed from: a */
        C2313a f8007a;

        /* renamed from: b */
        Map<String, List<String>> f8008b;

        /* renamed from: c */
        C2336g f8009c;

        /* renamed from: d */
        String f8010d;

        /* renamed from: e */
        Object f8011e;

        /* renamed from: f */
        C2343n f8012f;

        public a() {
            this.f8008b = new HashMap();
        }

        /* renamed from: a */
        public a m12450a(C2313a c2313a) {
            this.f8007a = c2313a;
            return this;
        }

        a(AbstractC2342m abstractC2342m) {
            this.f8009c = abstractC2342m.mo12442b();
            this.f8010d = abstractC2342m.mo12443c();
            this.f8008b = abstractC2342m.mo12444d();
            this.f8011e = abstractC2342m.mo12440a();
            this.f8012f = abstractC2342m.mo12446f();
            this.f8007a = abstractC2342m.mo12445e();
        }

        /* renamed from: a */
        public a m12453a(Object obj) {
            this.f8011e = obj;
            return this;
        }

        /* renamed from: a */
        public a m12454a(String str) {
            return m12451a(C2336g.m12404c(str));
        }

        /* renamed from: a */
        public a m12451a(C2336g c2336g) {
            this.f8009c = c2336g;
            return this;
        }

        /* renamed from: a */
        public a m12455a(String str, String str2) {
            return m12456b(str, str2);
        }

        /* renamed from: b */
        public a m12456b(String str, String str2) {
            if (!this.f8008b.containsKey(str)) {
                this.f8008b.put(str, new ArrayList());
            }
            this.f8008b.get(str).add(str2);
            return this;
        }

        /* renamed from: a */
        public a m12449a() {
            return m12448a("GET", (C2343n) null);
        }

        /* renamed from: a */
        private a m12448a(String str, C2343n c2343n) {
            this.f8010d = str;
            this.f8012f = c2343n;
            return this;
        }

        /* renamed from: a */
        public a m12452a(C2343n c2343n) {
            return m12448a("POST", c2343n);
        }

        /* renamed from: b */
        public AbstractC2342m m12457b() {
            return new AbstractC2342m() { // from class: com.bytedance.sdk.component.b.a.m.a.1
                public String toString() {
                    return "";
                }

                @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2342m
                /* renamed from: a */
                public Object mo12440a() {
                    return a.this.f8011e;
                }

                @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2342m
                /* renamed from: b */
                public C2336g mo12442b() {
                    return a.this.f8009c;
                }

                @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2342m
                /* renamed from: c */
                public String mo12443c() {
                    return a.this.f8010d;
                }

                @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2342m
                /* renamed from: d */
                public Map mo12444d() {
                    return a.this.f8008b;
                }

                @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2342m
                /* renamed from: e */
                public C2313a mo12445e() {
                    return a.this.f8007a;
                }

                @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2342m
                /* renamed from: f */
                public C2343n mo12446f() {
                    return a.this.f8012f;
                }
            };
        }
    }
}
