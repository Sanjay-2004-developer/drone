package com.adcolony.sdk;

/* renamed from: com.adcolony.sdk.e0 */
/* loaded from: classes.dex */
class C0666e0 {

    /* renamed from: c */
    static C0666e0 f458c;

    /* renamed from: d */
    static C0666e0 f459d;

    /* renamed from: e */
    static C0666e0 f460e;

    /* renamed from: f */
    static C0666e0 f461f;

    /* renamed from: g */
    static C0666e0 f462g;

    /* renamed from: h */
    static C0666e0 f463h;

    /* renamed from: i */
    static C0666e0 f464i;

    /* renamed from: a */
    private final int f465a;

    /* renamed from: b */
    private final boolean f466b;

    /* renamed from: com.adcolony.sdk.e0$a */
    static class a {

        /* renamed from: a */
        StringBuilder f467a = new StringBuilder();

        a() {
        }

        /* renamed from: a */
        a m427a(String str) {
            this.f467a.append(str);
            return this;
        }

        /* renamed from: a */
        a m426a(Object obj) {
            if (obj != null) {
                this.f467a.append(obj.toString());
            } else {
                this.f467a.append("null");
            }
            return this;
        }

        /* renamed from: a */
        a m425a(int i2) {
            this.f467a.append(i2);
            return this;
        }

        /* renamed from: a */
        void m428a(C0666e0 c0666e0) {
            c0666e0.m424a(this.f467a.toString());
        }
    }

    static {
        new C0666e0(3, false);
        f458c = new C0666e0(3, true);
        f459d = new C0666e0(2, false);
        f460e = new C0666e0(2, true);
        f461f = new C0666e0(1, false);
        f462g = new C0666e0(1, true);
        f463h = new C0666e0(0, false);
        f464i = new C0666e0(0, true);
    }

    C0666e0(int i2, boolean z) {
        this.f465a = i2;
        this.f466b = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m424a(String str) {
        C0653a.m159b().m666q().m516a(this.f465a, str, this.f466b);
    }
}
