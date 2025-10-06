package com.adcolony.sdk;

import android.app.Activity;
import android.content.Context;
import com.adcolony.sdk.e0;

/* loaded from: classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private static Context f154a = null;

    /* renamed from: b, reason: collision with root package name */
    private static k f155b = null;

    /* renamed from: c, reason: collision with root package name */
    static boolean f156c = false;

    /* renamed from: d, reason: collision with root package name */
    static boolean f157d = false;

    /* renamed from: e, reason: collision with root package name */
    static boolean f158e = false;

    static void a(AdColonyAppOptions adColonyAppOptions) {
        f158e = adColonyAppOptions.getIsChildDirectedApp() && (!adColonyAppOptions.isPrivacyFrameworkRequiredSet(AdColonyAppOptions.COPPA) || adColonyAppOptions.getPrivacyFrameworkRequired(AdColonyAppOptions.COPPA));
    }

    static k b() {
        if (!d()) {
            Context a2 = a();
            if (a2 == null) {
                return new k();
            }
            f155b = new k();
            f155b.a(new AdColonyAppOptions().a(c0.h(c0.c(a2.getFilesDir().getAbsolutePath() + "/adc3/AppInfo"), "appId")), false);
        }
        return f155b;
    }

    static boolean c() {
        return f154a != null;
    }

    static boolean d() {
        return f155b != null;
    }

    static boolean e() {
        return f156c;
    }

    static void f() {
        b().r().j();
    }

    static void a(Context context, AdColonyAppOptions adColonyAppOptions, boolean z) {
        a((z && (context instanceof Activity)) ? ((Activity) context).getApplication() : context);
        f157d = true;
        if (f155b == null) {
            f155b = new k();
            adColonyAppOptions.b(context);
            f155b.a(adColonyAppOptions, z);
        } else {
            adColonyAppOptions.b(context);
            f155b.a(adColonyAppOptions);
        }
        a(adColonyAppOptions);
        q n2 = f155b.n();
        n2.a(context);
        n2.b(context);
        new e0.a().a("Configuring AdColony").a(e0.f361d);
        f155b.c(false);
        f155b.x().g(false);
        f155b.d(true);
        f155b.x().c(false);
        f155b.x().d(true);
    }

    static void b(String str, j0 j0Var) {
        b().r().b(str, j0Var);
    }

    static void a(Context context) {
        f154a = context;
    }

    static Context a() {
        return f154a;
    }

    static void a(String str, j0 j0Var) {
        b().r().a(str, j0Var);
    }

    static j0 a(String str, j0 j0Var, boolean z) {
        b().r().a(str, j0Var);
        return j0Var;
    }

    static void a(String str, f1 f1Var) {
        if (f1Var == null) {
            f1Var = c0.b();
        }
        c0.a(f1Var, "m_type", str);
        b().r().c(f1Var);
    }
}
