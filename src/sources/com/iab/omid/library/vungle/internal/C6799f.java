package com.iab.omid.library.vungle.internal;

import android.content.Context;

/* renamed from: com.iab.omid.library.vungle.internal.f */
/* loaded from: classes3.dex */
public class C6799f {

    /* renamed from: b */
    private static C6799f f14460b = new C6799f();

    /* renamed from: a */
    private Context f14461a;

    private C6799f() {
    }

    /* renamed from: b */
    public static C6799f m20333b() {
        return f14460b;
    }

    /* renamed from: a */
    public Context m20334a() {
        return this.f14461a;
    }

    /* renamed from: a */
    public void m20335a(Context context) {
        this.f14461a = context != null ? context.getApplicationContext() : null;
    }
}
