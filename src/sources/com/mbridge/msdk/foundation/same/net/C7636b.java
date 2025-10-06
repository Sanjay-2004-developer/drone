package com.mbridge.msdk.foundation.same.net;

import com.mbridge.msdk.foundation.same.net.p346b.C7637a;

/* compiled from: DefaultRetryPolicy.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.b */
/* loaded from: classes3.dex */
public final class C7636b implements InterfaceC7670m {

    /* renamed from: a */
    private int f20654a;

    /* renamed from: b */
    private int f20655b;

    /* renamed from: c */
    private final int f20656c;

    /* renamed from: d */
    private int f20657d;

    /* renamed from: e */
    private int f20658e;

    /* renamed from: f */
    private int f20659f;

    /* renamed from: g */
    private int f20660g;

    /* renamed from: h */
    private int f20661h;

    public C7636b() {
        this(30000, 0);
    }

    public C7636b(int i2, int i3) {
        this.f20657d = 2;
        this.f20658e = 0;
        this.f20659f = 0;
        this.f20660g = 0;
        this.f20661h = 0;
        this.f20654a = i2 <= 0 ? 30000 : i2;
        this.f20656c = i3;
    }

    public C7636b(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f20657d = 2;
        this.f20658e = 0;
        this.f20659f = 0;
        this.f20660g = 0;
        this.f20661h = 0;
        this.f20658e = Math.max(i2, 0);
        this.f20659f = Math.max(i3, 0);
        this.f20660g = Math.max(i4, 0);
        this.f20661h = Math.max(i5, 0);
        this.f20656c = Math.max(i6, 0);
        this.f20657d = i7;
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7670m
    /* renamed from: a */
    public final int mo25779a() {
        return this.f20656c;
    }

    public C7636b(int i2, int i3, int i4, int i5, int i6) {
        this.f20657d = 2;
        this.f20658e = 0;
        this.f20659f = 0;
        this.f20660g = 0;
        this.f20661h = 0;
        this.f20658e = Math.max(i2, 0);
        this.f20659f = Math.max(i3, 0);
        this.f20660g = Math.max(i4, 0);
        this.f20661h = Math.max(i5, 0);
        this.f20656c = Math.max(i6, 0);
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7670m
    /* renamed from: b */
    public final int mo25781b() {
        return this.f20654a;
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7670m
    /* renamed from: a */
    public final boolean mo25780a(C7637a c7637a) {
        int i2 = this.f20655b + 1;
        this.f20655b = i2;
        return i2 <= this.f20656c;
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7670m
    /* renamed from: c */
    public final int mo25782c() {
        return this.f20658e;
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7670m
    /* renamed from: d */
    public final int mo25783d() {
        return this.f20659f;
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7670m
    /* renamed from: e */
    public final int mo25784e() {
        return this.f20660g;
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7670m
    /* renamed from: f */
    public final int mo25785f() {
        return this.f20661h;
    }
}
