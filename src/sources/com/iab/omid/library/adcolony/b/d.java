package com.iab.omid.library.adcolony.b;

import android.content.Context;

/* loaded from: classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static d f7829a = new d();

    /* renamed from: b, reason: collision with root package name */
    private Context f7830b;

    private d() {
    }

    public static d a() {
        return f7829a;
    }

    public void a(Context context) {
        this.f7830b = context != null ? context.getApplicationContext() : null;
    }

    public Context b() {
        return this.f7830b;
    }
}
