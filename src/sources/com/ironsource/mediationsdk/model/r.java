package com.ironsource.mediationsdk.model;

/* loaded from: classes3.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    private boolean f10156a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f10157b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f10158c;

    /* renamed from: d, reason: collision with root package name */
    private s f10159d;

    /* renamed from: e, reason: collision with root package name */
    private int f10160e;

    /* renamed from: f, reason: collision with root package name */
    private int f10161f;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private boolean f10162a = true;

        /* renamed from: b, reason: collision with root package name */
        private boolean f10163b = false;

        /* renamed from: c, reason: collision with root package name */
        private boolean f10164c = false;

        /* renamed from: d, reason: collision with root package name */
        private s f10165d = null;

        /* renamed from: e, reason: collision with root package name */
        private int f10166e = 0;

        /* renamed from: f, reason: collision with root package name */
        private int f10167f = 0;

        public b a(boolean z) {
            this.f10162a = z;
            return this;
        }

        public b a(boolean z, int i2) {
            this.f10164c = z;
            this.f10167f = i2;
            return this;
        }

        public b a(boolean z, s sVar, int i2) {
            this.f10163b = z;
            if (sVar == null) {
                sVar = s.PER_DAY;
            }
            this.f10165d = sVar;
            this.f10166e = i2;
            return this;
        }

        public r a() {
            return new r(this.f10162a, this.f10163b, this.f10164c, this.f10165d, this.f10166e, this.f10167f);
        }
    }

    private r(boolean z, boolean z2, boolean z3, s sVar, int i2, int i3) {
        this.f10156a = z;
        this.f10157b = z2;
        this.f10158c = z3;
        this.f10159d = sVar;
        this.f10160e = i2;
        this.f10161f = i3;
    }

    public s a() {
        return this.f10159d;
    }

    public int b() {
        return this.f10160e;
    }

    public int c() {
        return this.f10161f;
    }

    public boolean d() {
        return this.f10157b;
    }

    public boolean e() {
        return this.f10156a;
    }

    public boolean f() {
        return this.f10158c;
    }
}
