package com.ironsource.sdk.utils;

import android.content.Context;
import com.ironsource.services.C7300a;

/* renamed from: com.ironsource.sdk.utils.a */
/* loaded from: classes3.dex */
public class C7291a {

    /* renamed from: g */
    private static C7291a f18579g;

    /* renamed from: a */
    private String f18580a = C7300a.m23922k();

    /* renamed from: b */
    private String f18581b = C7300a.m23921j();

    /* renamed from: c */
    private String f18582c = C7300a.m23924l();

    /* renamed from: d */
    private String f18583d = C7300a.m23904c();

    /* renamed from: e */
    private int f18584e = C7300a.m23900b();

    /* renamed from: f */
    private String f18585f;

    private C7291a(Context context) {
        this.f18585f = C7300a.m23944x(context);
    }

    /* renamed from: b */
    public static C7291a m23815b(Context context) {
        if (f18579g == null) {
            f18579g = new C7291a(context);
        }
        return f18579g;
    }

    /* renamed from: g */
    public static void m23816g() {
        f18579g = null;
    }

    /* renamed from: a */
    public float m23817a(Context context) {
        return C7300a.m23878B(context);
    }

    /* renamed from: a */
    public int m23818a() {
        return this.f18584e;
    }

    /* renamed from: b */
    public String m23819b() {
        return this.f18585f;
    }

    /* renamed from: c */
    public String m23820c() {
        return this.f18581b;
    }

    /* renamed from: d */
    public String m23821d() {
        return this.f18580a;
    }

    /* renamed from: e */
    public String m23822e() {
        return this.f18582c;
    }

    /* renamed from: f */
    public String m23823f() {
        return this.f18583d;
    }
}
