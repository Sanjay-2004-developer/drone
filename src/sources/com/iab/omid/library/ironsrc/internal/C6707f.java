package com.iab.omid.library.ironsrc.internal;

import android.content.Context;

/* renamed from: com.iab.omid.library.ironsrc.internal.f */
/* loaded from: classes3.dex */
public class C6707f {

    /* renamed from: b */
    private static C6707f f14210b = new C6707f();

    /* renamed from: a */
    private Context f14211a;

    private C6707f() {
    }

    /* renamed from: b */
    public static C6707f m19863b() {
        return f14210b;
    }

    /* renamed from: a */
    public Context m19864a() {
        return this.f14211a;
    }

    /* renamed from: a */
    public void m19865a(Context context) {
        this.f14211a = context != null ? context.getApplicationContext() : null;
    }
}
