package com.apm.insight.p008b;

import android.content.Context;

/* renamed from: com.apm.insight.b.g */
/* loaded from: classes.dex */
public class C0756g {

    /* renamed from: a */
    private static volatile C0756g f1016a;

    /* renamed from: c */
    private static C0757h f1017c;

    /* renamed from: b */
    private final C0751b f1018b;

    private C0756g(Context context) {
        this.f1018b = new C0751b(context);
        C0757h c0757h = new C0757h(0);
        f1017c = c0757h;
        c0757h.m1233b();
    }

    /* renamed from: a */
    public static C0756g m1208a(Context context) {
        if (f1016a == null) {
            synchronized (C0756g.class) {
                if (f1016a == null) {
                    f1016a = new C0756g(context);
                }
            }
        }
        return f1016a;
    }

    /* renamed from: b */
    public static C0757h m1209b() {
        return f1017c;
    }

    /* renamed from: a */
    public C0751b m1210a() {
        return this.f1018b;
    }

    /* renamed from: c */
    public void m1211c() {
        this.f1018b.m1180a();
    }

    /* renamed from: d */
    public void m1212d() {
        this.f1018b.m1182b();
    }
}
