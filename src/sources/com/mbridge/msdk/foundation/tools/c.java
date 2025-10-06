package com.mbridge.msdk.foundation.tools;

/* compiled from: Container.java */
/* loaded from: classes3.dex */
final class c {

    /* compiled from: Container.java */
    static abstract class b {

        /* renamed from: a, reason: collision with root package name */
        int f14219a;

        abstract byte a();

        b() {
        }
    }

    /* compiled from: Container.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.c$c, reason: collision with other inner class name */
    static class C0271c extends b {

        /* renamed from: b, reason: collision with root package name */
        boolean f14220b;

        @Override // com.mbridge.msdk.foundation.tools.c.b
        final byte a() {
            return (byte) 1;
        }

        C0271c(int i2, boolean z) {
            this.f14219a = i2;
            this.f14220b = z;
        }
    }

    /* compiled from: Container.java */
    static class f extends b {

        /* renamed from: b, reason: collision with root package name */
        int f14223b;

        @Override // com.mbridge.msdk.foundation.tools.c.b
        final byte a() {
            return (byte) 2;
        }

        f(int i2, int i3) {
            this.f14219a = i2;
            this.f14223b = i3;
        }
    }

    /* compiled from: Container.java */
    static class e extends b {

        /* renamed from: b, reason: collision with root package name */
        float f14222b;

        @Override // com.mbridge.msdk.foundation.tools.c.b
        final byte a() {
            return (byte) 3;
        }

        e(int i2, float f2) {
            this.f14219a = i2;
            this.f14222b = f2;
        }
    }

    /* compiled from: Container.java */
    static class g extends b {

        /* renamed from: b, reason: collision with root package name */
        long f14224b;

        @Override // com.mbridge.msdk.foundation.tools.c.b
        final byte a() {
            return (byte) 4;
        }

        g(int i2, long j2) {
            this.f14219a = i2;
            this.f14224b = j2;
        }
    }

    /* compiled from: Container.java */
    static class d extends b {

        /* renamed from: b, reason: collision with root package name */
        double f14221b;

        @Override // com.mbridge.msdk.foundation.tools.c.b
        final byte a() {
            return (byte) 5;
        }

        d(int i2, double d2) {
            this.f14219a = i2;
            this.f14221b = d2;
        }
    }

    /* compiled from: Container.java */
    static abstract class j extends b {

        /* renamed from: b, reason: collision with root package name */
        Object f14225b;

        /* renamed from: c, reason: collision with root package name */
        int f14226c;

        /* renamed from: d, reason: collision with root package name */
        int f14227d;

        /* renamed from: e, reason: collision with root package name */
        boolean f14228e;

        j(int i2, int i3, Object obj, int i4, boolean z) {
            this.f14226c = i2;
            this.f14219a = i3;
            this.f14225b = obj;
            this.f14227d = i4;
            this.f14228e = z;
        }
    }

    /* compiled from: Container.java */
    static class i extends j {
        @Override // com.mbridge.msdk.foundation.tools.c.b
        final byte a() {
            return (byte) 6;
        }

        i(int i2, int i3, String str, int i4, boolean z) {
            super(i2, i3, str, i4, z);
        }
    }

    /* compiled from: Container.java */
    static class a extends j {
        @Override // com.mbridge.msdk.foundation.tools.c.b
        final byte a() {
            return (byte) 7;
        }

        a(int i2, int i3, Object obj, int i4, boolean z) {
            super(i2, i3, obj, i4, z);
        }
    }

    /* compiled from: Container.java */
    static class h extends j {
        @Override // com.mbridge.msdk.foundation.tools.c.b
        final byte a() {
            return (byte) 8;
        }

        h(int i2, int i3, Object obj, int i4, boolean z) {
            super(i2, i3, obj, i4, z);
        }
    }
}
