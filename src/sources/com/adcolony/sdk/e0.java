package com.adcolony.sdk;

/* loaded from: classes.dex */
class e0 {

    /* renamed from: c, reason: collision with root package name */
    static e0 f360c;

    /* renamed from: d, reason: collision with root package name */
    static e0 f361d;

    /* renamed from: e, reason: collision with root package name */
    static e0 f362e;

    /* renamed from: f, reason: collision with root package name */
    static e0 f363f;

    /* renamed from: g, reason: collision with root package name */
    static e0 f364g;

    /* renamed from: h, reason: collision with root package name */
    static e0 f365h;

    /* renamed from: i, reason: collision with root package name */
    static e0 f366i;

    /* renamed from: a, reason: collision with root package name */
    private final int f367a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f368b;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        StringBuilder f369a = new StringBuilder();

        a() {
        }

        a a(String str) {
            this.f369a.append(str);
            return this;
        }

        a a(Object obj) {
            if (obj != null) {
                this.f369a.append(obj.toString());
            } else {
                this.f369a.append("null");
            }
            return this;
        }

        a a(int i2) {
            this.f369a.append(i2);
            return this;
        }

        void a(e0 e0Var) {
            e0Var.a(this.f369a.toString());
        }
    }

    static {
        new e0(3, false);
        f360c = new e0(3, true);
        f361d = new e0(2, false);
        f362e = new e0(2, true);
        f363f = new e0(1, false);
        f364g = new e0(1, true);
        f365h = new e0(0, false);
        f366i = new e0(0, true);
    }

    e0(int i2, boolean z) {
        this.f367a = i2;
        this.f368b = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        com.adcolony.sdk.a.b().q().a(this.f367a, str, this.f368b);
    }
}
