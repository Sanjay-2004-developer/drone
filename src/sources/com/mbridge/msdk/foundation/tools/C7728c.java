package com.mbridge.msdk.foundation.tools;

/* compiled from: Container.java */
/* renamed from: com.mbridge.msdk.foundation.tools.c */
/* loaded from: classes3.dex */
final class C7728c {

    /* compiled from: Container.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.c$b */
    static abstract class b {

        /* renamed from: a */
        int f21128a;

        /* renamed from: a */
        abstract byte mo26344a();

        b() {
        }
    }

    /* compiled from: Container.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.c$c */
    static class c extends b {

        /* renamed from: b */
        boolean f21129b;

        @Override // com.mbridge.msdk.foundation.tools.C7728c.b
        /* renamed from: a */
        final byte mo26344a() {
            return (byte) 1;
        }

        c(int i2, boolean z) {
            this.f21128a = i2;
            this.f21129b = z;
        }
    }

    /* compiled from: Container.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.c$f */
    static class f extends b {

        /* renamed from: b */
        int f21132b;

        @Override // com.mbridge.msdk.foundation.tools.C7728c.b
        /* renamed from: a */
        final byte mo26344a() {
            return (byte) 2;
        }

        f(int i2, int i3) {
            this.f21128a = i2;
            this.f21132b = i3;
        }
    }

    /* compiled from: Container.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.c$e */
    static class e extends b {

        /* renamed from: b */
        float f21131b;

        @Override // com.mbridge.msdk.foundation.tools.C7728c.b
        /* renamed from: a */
        final byte mo26344a() {
            return (byte) 3;
        }

        e(int i2, float f2) {
            this.f21128a = i2;
            this.f21131b = f2;
        }
    }

    /* compiled from: Container.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.c$g */
    static class g extends b {

        /* renamed from: b */
        long f21133b;

        @Override // com.mbridge.msdk.foundation.tools.C7728c.b
        /* renamed from: a */
        final byte mo26344a() {
            return (byte) 4;
        }

        g(int i2, long j2) {
            this.f21128a = i2;
            this.f21133b = j2;
        }
    }

    /* compiled from: Container.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.c$d */
    static class d extends b {

        /* renamed from: b */
        double f21130b;

        @Override // com.mbridge.msdk.foundation.tools.C7728c.b
        /* renamed from: a */
        final byte mo26344a() {
            return (byte) 5;
        }

        d(int i2, double d2) {
            this.f21128a = i2;
            this.f21130b = d2;
        }
    }

    /* compiled from: Container.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.c$j */
    static abstract class j extends b {

        /* renamed from: b */
        Object f21134b;

        /* renamed from: c */
        int f21135c;

        /* renamed from: d */
        int f21136d;

        /* renamed from: e */
        boolean f21137e;

        j(int i2, int i3, Object obj, int i4, boolean z) {
            this.f21135c = i2;
            this.f21128a = i3;
            this.f21134b = obj;
            this.f21136d = i4;
            this.f21137e = z;
        }
    }

    /* compiled from: Container.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.c$i */
    static class i extends j {
        @Override // com.mbridge.msdk.foundation.tools.C7728c.b
        /* renamed from: a */
        final byte mo26344a() {
            return (byte) 6;
        }

        i(int i2, int i3, String str, int i4, boolean z) {
            super(i2, i3, str, i4, z);
        }
    }

    /* compiled from: Container.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.c$a */
    static class a extends j {
        @Override // com.mbridge.msdk.foundation.tools.C7728c.b
        /* renamed from: a */
        final byte mo26344a() {
            return (byte) 7;
        }

        a(int i2, int i3, Object obj, int i4, boolean z) {
            super(i2, i3, obj, i4, z);
        }
    }

    /* compiled from: Container.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.c$h */
    static class h extends j {
        @Override // com.mbridge.msdk.foundation.tools.C7728c.b
        /* renamed from: a */
        final byte mo26344a() {
            return (byte) 8;
        }

        h(int i2, int i3, Object obj, int i4, boolean z) {
            super(i2, i3, obj, i4, z);
        }
    }
}
