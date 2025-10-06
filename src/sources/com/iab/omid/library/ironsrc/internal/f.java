package com.iab.omid.library.ironsrc.internal;

import android.content.Context;

/* loaded from: classes3.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    private static f f8518b = new f();

    /* renamed from: a, reason: collision with root package name */
    private Context f8519a;

    private f() {
    }

    public static f b() {
        return f8518b;
    }

    public Context a() {
        return this.f8519a;
    }

    public void a(Context context) {
        this.f8519a = context != null ? context.getApplicationContext() : null;
    }
}
