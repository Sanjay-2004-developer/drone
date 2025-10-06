package com.iab.omid.library.bytedance2.internal;

import android.content.Context;

/* loaded from: classes3.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    private static f f8392b = new f();

    /* renamed from: a, reason: collision with root package name */
    private Context f8393a;

    private f() {
    }

    public static f b() {
        return f8392b;
    }

    public Context a() {
        return this.f8393a;
    }

    public void a(Context context) {
        this.f8393a = context != null ? context.getApplicationContext() : null;
    }
}
