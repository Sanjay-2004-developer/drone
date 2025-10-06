package com.iab.omid.library.mmadbridge.internal;

import android.content.Context;

/* loaded from: classes3.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    private static f f8643b = new f();

    /* renamed from: a, reason: collision with root package name */
    private Context f8644a;

    private f() {
    }

    public static f b() {
        return f8643b;
    }

    public Context a() {
        return this.f8644a;
    }

    public void a(Context context) {
        this.f8644a = context != null ? context.getApplicationContext() : null;
    }
}
