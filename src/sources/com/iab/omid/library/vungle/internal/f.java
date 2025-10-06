package com.iab.omid.library.vungle.internal;

import android.content.Context;

/* loaded from: classes3.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    private static f f8768b = new f();

    /* renamed from: a, reason: collision with root package name */
    private Context f8769a;

    private f() {
    }

    public static f b() {
        return f8768b;
    }

    public Context a() {
        return this.f8769a;
    }

    public void a(Context context) {
        this.f8769a = context != null ? context.getApplicationContext() : null;
    }
}
