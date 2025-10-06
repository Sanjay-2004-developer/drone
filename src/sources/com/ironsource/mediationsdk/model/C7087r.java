package com.ironsource.mediationsdk.model;

/* renamed from: com.ironsource.mediationsdk.model.r */
/* loaded from: classes3.dex */
public class C7087r {

    /* renamed from: a */
    private boolean f16273a;

    /* renamed from: b */
    private boolean f16274b;

    /* renamed from: c */
    private boolean f16275c;

    /* renamed from: d */
    private EnumC7088s f16276d;

    /* renamed from: e */
    private int f16277e;

    /* renamed from: f */
    private int f16278f;

    /* renamed from: com.ironsource.mediationsdk.model.r$b */
    public static class b {

        /* renamed from: a */
        private boolean f16279a = true;

        /* renamed from: b */
        private boolean f16280b = false;

        /* renamed from: c */
        private boolean f16281c = false;

        /* renamed from: d */
        private EnumC7088s f16282d = null;

        /* renamed from: e */
        private int f16283e = 0;

        /* renamed from: f */
        private int f16284f = 0;

        /* renamed from: a */
        public b m22065a(boolean z) {
            this.f16279a = z;
            return this;
        }

        /* renamed from: a */
        public b m22066a(boolean z, int i2) {
            this.f16281c = z;
            this.f16284f = i2;
            return this;
        }

        /* renamed from: a */
        public b m22067a(boolean z, EnumC7088s enumC7088s, int i2) {
            this.f16280b = z;
            if (enumC7088s == null) {
                enumC7088s = EnumC7088s.PER_DAY;
            }
            this.f16282d = enumC7088s;
            this.f16283e = i2;
            return this;
        }

        /* renamed from: a */
        public C7087r m22068a() {
            return new C7087r(this.f16279a, this.f16280b, this.f16281c, this.f16282d, this.f16283e, this.f16284f);
        }
    }

    private C7087r(boolean z, boolean z2, boolean z3, EnumC7088s enumC7088s, int i2, int i3) {
        this.f16273a = z;
        this.f16274b = z2;
        this.f16275c = z3;
        this.f16276d = enumC7088s;
        this.f16277e = i2;
        this.f16278f = i3;
    }

    /* renamed from: a */
    public EnumC7088s m22059a() {
        return this.f16276d;
    }

    /* renamed from: b */
    public int m22060b() {
        return this.f16277e;
    }

    /* renamed from: c */
    public int m22061c() {
        return this.f16278f;
    }

    /* renamed from: d */
    public boolean m22062d() {
        return this.f16274b;
    }

    /* renamed from: e */
    public boolean m22063e() {
        return this.f16273a;
    }

    /* renamed from: f */
    public boolean m22064f() {
        return this.f16275c;
    }
}
