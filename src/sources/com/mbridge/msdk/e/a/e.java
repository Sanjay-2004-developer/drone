package com.mbridge.msdk.e.a;

import android.util.Log;

/* compiled from: DefaultRetryPolicy.java */
/* loaded from: classes3.dex */
public final class e implements r {

    /* renamed from: a, reason: collision with root package name */
    private int f13071a;

    /* renamed from: b, reason: collision with root package name */
    private int f13072b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13073c;

    /* renamed from: d, reason: collision with root package name */
    private final float f13074d;

    public e() {
        this(2500, 1, 1.0f);
    }

    public e(int i2, int i3, float f2) {
        this.f13071a = i2;
        this.f13073c = i3;
        this.f13074d = f2;
    }

    @Override // com.mbridge.msdk.e.a.r
    public final int a() {
        return this.f13071a;
    }

    @Override // com.mbridge.msdk.e.a.r
    public final int b() {
        return this.f13072b;
    }

    @Override // com.mbridge.msdk.e.a.r
    public final void a(u uVar) throws u {
        Log.d("DefaultRetryPolicy", "============= retry: " + uVar);
        int i2 = this.f13072b + 1;
        this.f13072b = i2;
        int i3 = this.f13071a;
        this.f13071a = i3 + ((int) (i3 * this.f13074d));
        if (!(i2 <= this.f13073c)) {
            throw uVar;
        }
    }
}
