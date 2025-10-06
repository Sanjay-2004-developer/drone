package com.bytedance.sdk.component.b.a.b;

/* compiled from: Segment.java */
/* loaded from: classes2.dex */
final class e {

    /* renamed from: a, reason: collision with root package name */
    final byte[] f3301a;

    /* renamed from: b, reason: collision with root package name */
    int f3302b;

    /* renamed from: c, reason: collision with root package name */
    int f3303c;

    /* renamed from: d, reason: collision with root package name */
    boolean f3304d;

    /* renamed from: e, reason: collision with root package name */
    boolean f3305e;

    /* renamed from: f, reason: collision with root package name */
    e f3306f;

    /* renamed from: g, reason: collision with root package name */
    e f3307g;

    e() {
        this.f3301a = new byte[8192];
        this.f3305e = true;
        this.f3304d = false;
    }

    e(byte[] bArr, int i2, int i3, boolean z, boolean z2) {
        this.f3301a = bArr;
        this.f3302b = i2;
        this.f3303c = i3;
        this.f3304d = z;
        this.f3305e = z2;
    }

    final e a() {
        this.f3304d = true;
        return new e(this.f3301a, this.f3302b, this.f3303c, true, false);
    }

    public final e b() {
        e eVar = this.f3306f;
        e eVar2 = eVar != this ? eVar : null;
        e eVar3 = this.f3307g;
        if (eVar3 != null) {
            eVar3.f3306f = eVar;
        }
        e eVar4 = this.f3306f;
        if (eVar4 != null) {
            eVar4.f3307g = eVar3;
        }
        this.f3306f = null;
        this.f3307g = null;
        return eVar2;
    }

    public final e a(e eVar) {
        eVar.f3307g = this;
        eVar.f3306f = this.f3306f;
        this.f3306f.f3307g = eVar;
        this.f3306f = eVar;
        return eVar;
    }
}
