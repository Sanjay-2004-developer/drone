package com.iab.omid.library.applovin.internal;

import android.content.Context;

/* loaded from: classes3.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    private static f f8085b = new f();

    /* renamed from: a, reason: collision with root package name */
    private Context f8086a;

    private f() {
    }

    public static f b() {
        return f8085b;
    }

    public Context a() {
        return this.f8086a;
    }

    public void a(Context context) {
        this.f8086a = context != null ? context.getApplicationContext() : null;
    }
}
