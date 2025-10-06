package com.iab.omid.library.applovin.internal;

import android.content.Context;

/* renamed from: com.iab.omid.library.applovin.internal.f */
/* loaded from: classes3.dex */
public class C6561f {

    /* renamed from: b */
    private static C6561f f13777b = new C6561f();

    /* renamed from: a */
    private Context f13778a;

    private C6561f() {
    }

    /* renamed from: b */
    public static C6561f m19280b() {
        return f13777b;
    }

    /* renamed from: a */
    public Context m19281a() {
        return this.f13778a;
    }

    /* renamed from: a */
    public void m19282a(Context context) {
        this.f13778a = context != null ? context.getApplicationContext() : null;
    }
}
