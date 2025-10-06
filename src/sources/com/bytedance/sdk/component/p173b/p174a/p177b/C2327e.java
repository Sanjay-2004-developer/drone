package com.bytedance.sdk.component.p173b.p174a.p177b;

/* compiled from: Segment.java */
/* renamed from: com.bytedance.sdk.component.b.a.b.e */
/* loaded from: classes2.dex */
final class C2327e {

    /* renamed from: a */
    final byte[] f7943a;

    /* renamed from: b */
    int f7944b;

    /* renamed from: c */
    int f7945c;

    /* renamed from: d */
    boolean f7946d;

    /* renamed from: e */
    boolean f7947e;

    /* renamed from: f */
    C2327e f7948f;

    /* renamed from: g */
    C2327e f7949g;

    C2327e() {
        this.f7943a = new byte[8192];
        this.f7947e = true;
        this.f7946d = false;
    }

    C2327e(byte[] bArr, int i2, int i3, boolean z, boolean z2) {
        this.f7943a = bArr;
        this.f7944b = i2;
        this.f7945c = i3;
        this.f7946d = z;
        this.f7947e = z2;
    }

    /* renamed from: a */
    final C2327e m12368a() {
        this.f7946d = true;
        return new C2327e(this.f7943a, this.f7944b, this.f7945c, true, false);
    }

    /* renamed from: b */
    public final C2327e m12370b() {
        C2327e c2327e = this.f7948f;
        C2327e c2327e2 = c2327e != this ? c2327e : null;
        C2327e c2327e3 = this.f7949g;
        if (c2327e3 != null) {
            c2327e3.f7948f = c2327e;
        }
        C2327e c2327e4 = this.f7948f;
        if (c2327e4 != null) {
            c2327e4.f7949g = c2327e3;
        }
        this.f7948f = null;
        this.f7949g = null;
        return c2327e2;
    }

    /* renamed from: a */
    public final C2327e m12369a(C2327e c2327e) {
        c2327e.f7949g = this;
        c2327e.f7948f = this.f7948f;
        this.f7948f.f7949g = c2327e;
        this.f7948f = c2327e;
        return c2327e;
    }
}
