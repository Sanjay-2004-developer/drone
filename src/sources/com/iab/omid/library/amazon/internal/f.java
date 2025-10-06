package com.iab.omid.library.amazon.internal;

import android.content.Context;

/* loaded from: classes3.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    private static f f7959b = new f();

    /* renamed from: a, reason: collision with root package name */
    private Context f7960a;

    private f() {
    }

    public static f b() {
        return f7959b;
    }

    public Context a() {
        return this.f7960a;
    }

    public void a(Context context) {
        this.f7960a = context != null ? context.getApplicationContext() : null;
    }
}
