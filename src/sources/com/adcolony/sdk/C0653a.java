package com.adcolony.sdk;

import android.app.Activity;
import android.content.Context;
import com.adcolony.sdk.C0666e0;

/* renamed from: com.adcolony.sdk.a */
/* loaded from: classes.dex */
class C0653a {

    /* renamed from: a */
    private static Context f206a = null;

    /* renamed from: b */
    private static C0680k f207b = null;

    /* renamed from: c */
    static boolean f208c = false;

    /* renamed from: d */
    static boolean f209d = false;

    /* renamed from: e */
    static boolean f210e = false;

    /* renamed from: a */
    static void m156a(AdColonyAppOptions adColonyAppOptions) {
        f210e = adColonyAppOptions.getIsChildDirectedApp() && (!adColonyAppOptions.isPrivacyFrameworkRequiredSet(AdColonyAppOptions.COPPA) || adColonyAppOptions.getPrivacyFrameworkRequired(AdColonyAppOptions.COPPA));
    }

    /* renamed from: b */
    static C0680k m159b() {
        if (!m162d()) {
            Context m152a = m152a();
            if (m152a == null) {
                return new C0680k();
            }
            f207b = new C0680k();
            f207b.m639a(new AdColonyAppOptions().m89a(C0660c0.m337h(C0660c0.m332c(m152a.getFilesDir().getAbsolutePath() + "/adc3/AppInfo"), "appId")), false);
        }
        return f207b;
    }

    /* renamed from: c */
    static boolean m161c() {
        return f206a != null;
    }

    /* renamed from: d */
    static boolean m162d() {
        return f207b != null;
    }

    /* renamed from: e */
    static boolean m163e() {
        return f208c;
    }

    /* renamed from: f */
    static void m164f() {
        m159b().m667r().m567j();
    }

    /* renamed from: a */
    static void m155a(Context context, AdColonyAppOptions adColonyAppOptions, boolean z) {
        m154a((z && (context instanceof Activity)) ? ((Activity) context).getApplication() : context);
        f209d = true;
        if (f207b == null) {
            f207b = new C0680k();
            adColonyAppOptions.m92b(context);
            f207b.m639a(adColonyAppOptions, z);
        } else {
            adColonyAppOptions.m92b(context);
            f207b.m638a(adColonyAppOptions);
        }
        m156a(adColonyAppOptions);
        C0692q m663n = f207b.m663n();
        m663n.m816a(context);
        m663n.m823b(context);
        new C0666e0.a().m427a("Configuring AdColony").m428a(C0666e0.f459d);
        f207b.m648c(false);
        f207b.m673x().m914g(false);
        f207b.m651d(true);
        f207b.m673x().m907c(false);
        f207b.m673x().m909d(true);
    }

    /* renamed from: b */
    static void m160b(String str, InterfaceC0679j0 interfaceC0679j0) {
        m159b().m667r().m557b(str, interfaceC0679j0);
    }

    /* renamed from: a */
    static void m154a(Context context) {
        f206a = context;
    }

    /* renamed from: a */
    static Context m152a() {
        return f206a;
    }

    /* renamed from: a */
    static void m158a(String str, InterfaceC0679j0 interfaceC0679j0) {
        m159b().m667r().m556a(str, interfaceC0679j0);
    }

    /* renamed from: a */
    static InterfaceC0679j0 m153a(String str, InterfaceC0679j0 interfaceC0679j0, boolean z) {
        m159b().m667r().m556a(str, interfaceC0679j0);
        return interfaceC0679j0;
    }

    /* renamed from: a */
    static void m157a(String str, C0670f1 c0670f1) {
        if (c0670f1 == null) {
            c0670f1 = C0660c0.m323b();
        }
        C0660c0.m320a(c0670f1, "m_type", str);
        m159b().m667r().m561c(c0670f1);
    }
}
