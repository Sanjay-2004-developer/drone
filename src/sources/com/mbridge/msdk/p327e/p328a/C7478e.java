package com.mbridge.msdk.p327e.p328a;

import android.util.Log;

/* compiled from: DefaultRetryPolicy.java */
/* renamed from: com.mbridge.msdk.e.a.e */
/* loaded from: classes3.dex */
public final class C7478e implements InterfaceC7491r {

    /* renamed from: a */
    private int f19879a;

    /* renamed from: b */
    private int f19880b;

    /* renamed from: c */
    private final int f19881c;

    /* renamed from: d */
    private final float f19882d;

    public C7478e() {
        this(2500, 1, 1.0f);
    }

    public C7478e(int i2, int i3, float f2) {
        this.f19879a = i2;
        this.f19881c = i3;
        this.f19882d = f2;
    }

    @Override // com.mbridge.msdk.p327e.p328a.InterfaceC7491r
    /* renamed from: a */
    public final int mo24826a() {
        return this.f19879a;
    }

    @Override // com.mbridge.msdk.p327e.p328a.InterfaceC7491r
    /* renamed from: b */
    public final int mo24828b() {
        return this.f19880b;
    }

    @Override // com.mbridge.msdk.p327e.p328a.InterfaceC7491r
    /* renamed from: a */
    public final void mo24827a(C7494u c7494u) throws C7494u {
        Log.d("DefaultRetryPolicy", "============= retry: " + c7494u);
        int i2 = this.f19880b + 1;
        this.f19880b = i2;
        int i3 = this.f19879a;
        this.f19879a = i3 + ((int) (i3 * this.f19882d));
        if (!(i2 <= this.f19881c)) {
            throw c7494u;
        }
    }
}
