package com.iab.omid.library.amazon.internal;

import android.content.Context;

/* renamed from: com.iab.omid.library.amazon.internal.f */
/* loaded from: classes3.dex */
public class C6515f {

    /* renamed from: b */
    private static C6515f f13651b = new C6515f();

    /* renamed from: a */
    private Context f13652a;

    private C6515f() {
    }

    /* renamed from: b */
    public static C6515f m19045b() {
        return f13651b;
    }

    /* renamed from: a */
    public Context m19046a() {
        return this.f13652a;
    }

    /* renamed from: a */
    public void m19047a(Context context) {
        this.f13652a = context != null ? context.getApplicationContext() : null;
    }
}
