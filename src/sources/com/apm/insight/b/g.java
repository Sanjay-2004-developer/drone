package com.apm.insight.b;

import android.content.Context;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static volatile g f855a;

    /* renamed from: c, reason: collision with root package name */
    private static h f856c;

    /* renamed from: b, reason: collision with root package name */
    private final b f857b;

    private g(Context context) {
        this.f857b = new b(context);
        h hVar = new h(0);
        f856c = hVar;
        hVar.b();
    }

    public static g a(Context context) {
        if (f855a == null) {
            synchronized (g.class) {
                if (f855a == null) {
                    f855a = new g(context);
                }
            }
        }
        return f855a;
    }

    public static h b() {
        return f856c;
    }

    public b a() {
        return this.f857b;
    }

    public void c() {
        this.f857b.a();
    }

    public void d() {
        this.f857b.b();
    }
}
