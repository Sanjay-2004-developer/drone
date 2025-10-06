package com.iab.omid.library.mmadbridge.internal;

import android.content.Context;

/* renamed from: com.iab.omid.library.mmadbridge.internal.f */
/* loaded from: classes3.dex */
public class C6753f {

    /* renamed from: b */
    private static C6753f f14335b = new C6753f();

    /* renamed from: a */
    private Context f14336a;

    private C6753f() {
    }

    /* renamed from: b */
    public static C6753f m20098b() {
        return f14335b;
    }

    /* renamed from: a */
    public Context m20099a() {
        return this.f14336a;
    }

    /* renamed from: a */
    public void m20100a(Context context) {
        this.f14336a = context != null ? context.getApplicationContext() : null;
    }
}
