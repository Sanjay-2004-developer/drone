package sg.bigo.ads.common.p461d.p463b;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.common.d.b.i */
/* loaded from: classes4.dex */
public final class C9050i {

    /* renamed from: a */
    private static Map<String, C9042a> f26236a = new HashMap();

    /* renamed from: a */
    protected static void m30350a() {
        f26236a.clear();
    }

    /* renamed from: a */
    public static void m30351a(String str) {
        C9042a m30356c = m30356c(str);
        if (m30356c == null) {
            C9080a.m30532a(0, "TaskManager", "you add " + str + " to TaskQueue ?");
            return;
        }
        if (m30356c.f26217e == C9049h.f26231d || m30356c.f26217e == C9049h.f26233f) {
            C9080a.m30531a(0, 3, "TaskManager", "start downloadBean = ".concat(String.valueOf(m30356c)));
            return;
        }
        m30356c.f26217e = C9049h.f26229b;
        C9047f.m30342a().m30345a(m30356c.f26213a);
        C9048g.f26227a.execute(m30356c.f26215c);
    }

    /* renamed from: a */
    protected static void m30352a(C9042a c9042a) {
        c9042a.f26218f = "It's remove !!!";
        if (c9042a.f26217e != C9049h.f26233f) {
            c9042a.f26217e = C9049h.f26234g;
            C9047f.m30342a().m30345a(c9042a.f26213a);
        }
        C9047f.m30342a().m30346b(c9042a.f26213a);
        C9048g.m30348a(c9042a.f26215c);
    }

    /* renamed from: b */
    protected static Collection<C9042a> m30353b() {
        return f26236a.values();
    }

    /* renamed from: b */
    protected static void m30354b(String str) {
        C9042a m30356c = m30356c(str);
        if (m30356c != null) {
            m30352a(m30356c);
        } else {
            C9080a.m30532a(0, "TaskManager", "you add " + str + " to TaskQueue ?");
        }
        if (f26236a.containsKey(str)) {
            f26236a.remove(str);
        }
    }

    /* renamed from: b */
    public static void m30355b(C9042a c9042a) {
        if (f26236a.containsKey(c9042a.f26213a)) {
            return;
        }
        C9080a.m30531a(0, 3, "TaskManager", " " + f26236a.keySet().size());
        f26236a.put(c9042a.f26213a, c9042a);
    }

    /* renamed from: c */
    public static C9042a m30356c(String str) {
        if (f26236a.containsKey(str)) {
            return f26236a.get(str);
        }
        return null;
    }
}
