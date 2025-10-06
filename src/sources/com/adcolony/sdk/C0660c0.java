package com.adcolony.sdk;

import com.adcolony.sdk.C0666e0;
import java.io.IOException;
import org.json.JSONException;

/* renamed from: com.adcolony.sdk.c0 */
/* loaded from: classes.dex */
class C0660c0 {
    /* renamed from: a */
    static C0670f1 m313a(String str, String str2) {
        String str3;
        try {
            return new C0670f1(str);
        } catch (JSONException e2) {
            if (str2 == null) {
                str3 = "";
            } else {
                str3 = str2 + ": " + e2.toString();
            }
            new C0666e0.a().m427a(str3).m428a(C0666e0.f464i);
            return new C0670f1();
        }
    }

    /* renamed from: b */
    static C0670f1 m323b() {
        return new C0670f1();
    }

    /* renamed from: c */
    static double m331c(C0670f1 c0670f1, String str) {
        return c0670f1.m458a(str, 0.0d);
    }

    /* renamed from: d */
    static int m333d(C0670f1 c0670f1, String str) {
        return c0670f1.m487j(str);
    }

    /* renamed from: e */
    static C0667e1 m334e(C0670f1 c0670f1, String str) {
        return c0670f1.m489l(str);
    }

    /* renamed from: f */
    static C0670f1 m335f(C0670f1 c0670f1, String str) {
        return c0670f1.m490m(str);
    }

    /* renamed from: g */
    static Object m336g(C0670f1 c0670f1, String str) {
        Object m492o = c0670f1.m492o(str);
        return m492o == null ? Boolean.FALSE : m492o;
    }

    /* renamed from: h */
    static String m337h(C0670f1 c0670f1, String str) {
        return c0670f1.m493p(str);
    }

    /* renamed from: i */
    static String m338i(C0670f1 c0670f1, String str) {
        return c0670f1.m494q(str);
    }

    /* renamed from: j */
    static boolean m339j(C0670f1 c0670f1, String str) {
        try {
            C0653a.m159b().m665p().m989a(str, c0670f1.toString(), false);
            return true;
        } catch (IOException e2) {
            new C0666e0.a().m427a("IOException in ADCJSON's saveObject: ").m427a(e2.toString()).m428a(C0666e0.f464i);
            return false;
        }
    }

    /* renamed from: b */
    static C0670f1 m324b(String str) {
        return m313a(str, (String) null);
    }

    /* renamed from: c */
    static C0670f1 m332c(String str) {
        try {
            return m313a(C0653a.m159b().m665p().m988a(str, false).toString(), "loadObject from filepath " + str);
        } catch (IOException e2) {
            new C0666e0.a().m427a("IOException in ADCJSON's loadObject: ").m427a(e2.toString()).m428a(C0666e0.f464i);
            return m323b();
        }
    }

    /* renamed from: b */
    static String m325b(C0667e1 c0667e1, int i2) {
        return c0667e1.m438d(i2);
    }

    /* renamed from: b */
    static boolean m326b(C0670f1 c0670f1, String str) {
        return c0670f1.m483f(str);
    }

    /* renamed from: b */
    static boolean m327b(C0670f1 c0670f1, String str, int i2) {
        try {
            c0670f1.m472b(str, i2);
            return true;
        } catch (JSONException e2) {
            new C0666e0.a().m427a("JSON error in ADCJSON putInteger(): ").m427a(e2.toString()).m427a(" with key: " + str).m427a(" and value: " + i2).m428a(C0666e0.f464i);
            return false;
        }
    }

    /* renamed from: a */
    static C0667e1 m309a() {
        return new C0667e1();
    }

    /* renamed from: a */
    static C0667e1 m311a(String str) {
        try {
            return new C0667e1(str);
        } catch (JSONException e2) {
            new C0666e0.a().m427a(e2.toString()).m428a(C0666e0.f464i);
            return new C0667e1();
        }
    }

    /* renamed from: b */
    static boolean m328b(C0670f1 c0670f1, String str, long j2) {
        try {
            c0670f1.m473b(str, j2);
            return true;
        } catch (JSONException e2) {
            new C0666e0.a().m427a("JSON error in ADCJSON putLong(): ").m427a(e2.toString()).m427a(" with key: " + str).m427a(" and value: " + j2).m428a(C0666e0.f464i);
            return false;
        }
    }

    /* renamed from: a */
    static int m307a(C0670f1 c0670f1, String str, int i2) {
        return c0670f1.m459a(str, i2);
    }

    /* renamed from: a */
    static long m308a(C0670f1 c0670f1, String str, long j2) {
        return c0670f1.m460a(str, j2);
    }

    /* renamed from: a */
    static boolean m321a(C0670f1 c0670f1, String str, boolean z) {
        return c0670f1.m469a(str, z);
    }

    /* renamed from: a */
    static C0670f1 m312a(C0667e1 c0667e1, int i2) {
        return c0667e1.m436c(i2);
    }

    /* renamed from: a */
    static C0667e1 m310a(C0670f1 c0670f1, String str) {
        return c0670f1.m488k(str);
    }

    /* renamed from: b */
    static boolean m329b(C0670f1 c0670f1, String str, boolean z) {
        try {
            c0670f1.m474b(str, z);
            return true;
        } catch (JSONException e2) {
            new C0666e0.a().m427a("JSON error in ADCJSON putBoolean(): ").m427a(e2.toString()).m427a(" with key: " + str).m427a(" and value: " + z).m428a(C0666e0.f464i);
            return false;
        }
    }

    /* renamed from: a */
    static boolean m320a(C0670f1 c0670f1, String str, String str2) {
        try {
            c0670f1.m463a(str, str2);
            return true;
        } catch (JSONException e2) {
            new C0666e0.a().m427a("JSON error in ADCJSON putString(): ").m427a(e2.toString()).m427a(" with key: " + str).m427a(" and value: " + str2).m428a(C0666e0.f464i);
            return false;
        }
    }

    /* renamed from: b */
    static C0670f1[] m330b(C0667e1 c0667e1) {
        return c0667e1.m437c();
    }

    /* renamed from: a */
    static boolean m318a(C0670f1 c0670f1, String str, C0667e1 c0667e1) {
        try {
            c0670f1.m461a(str, c0667e1);
            return true;
        } catch (JSONException e2) {
            new C0666e0.a().m427a("JSON error in ADCJSON putArray(): ").m427a(e2.toString()).m427a(" with key: " + str).m427a(" and value: " + c0667e1).m428a(C0666e0.f464i);
            return false;
        }
    }

    /* renamed from: a */
    static boolean m319a(C0670f1 c0670f1, String str, C0670f1 c0670f12) {
        try {
            c0670f1.m462a(str, c0670f12);
            return true;
        } catch (JSONException e2) {
            new C0666e0.a().m427a("JSON error in ADCJSON putObject(): ").m427a(e2.toString()).m427a(" with key: " + str).m427a(" and value: " + c0670f12).m428a(C0666e0.f464i);
            return false;
        }
    }

    /* renamed from: a */
    static boolean m317a(C0670f1 c0670f1, String str, double d2) {
        try {
            c0670f1.m471b(str, d2);
            return true;
        } catch (JSONException unused) {
            new C0666e0.a().m427a("JSON error in ADCJSON putDouble(): ").m427a(" with key: " + str).m427a(" and value: " + d2).m428a(C0666e0.f464i);
            return false;
        }
    }

    /* renamed from: a */
    static void m316a(C0667e1 c0667e1, String str) {
        c0667e1.m435b(str);
    }

    /* renamed from: a */
    static void m315a(C0667e1 c0667e1, C0670f1 c0670f1) {
        c0667e1.m429a(c0670f1);
    }

    /* renamed from: a */
    static String[] m322a(C0667e1 c0667e1) {
        return c0667e1.m439d();
    }

    /* renamed from: a */
    static C0670f1 m314a(C0670f1... c0670f1Arr) {
        C0670f1 c0670f1 = new C0670f1();
        for (C0670f1 c0670f12 : c0670f1Arr) {
            c0670f1.m466a(c0670f12);
        }
        return c0670f1;
    }
}
