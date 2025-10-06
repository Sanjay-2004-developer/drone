package sg.bigo.ads.common.d.b;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private static Map<String, a> f18464a = new HashMap();

    protected static void a() {
        f18464a.clear();
    }

    public static void a(String str) {
        a c2 = c(str);
        if (c2 == null) {
            sg.bigo.ads.common.k.a.a(0, "TaskManager", "you add " + str + " to TaskQueue ?");
            return;
        }
        if (c2.f18445e == h.f18459d || c2.f18445e == h.f18461f) {
            sg.bigo.ads.common.k.a.a(0, 3, "TaskManager", "start downloadBean = ".concat(String.valueOf(c2)));
            return;
        }
        c2.f18445e = h.f18457b;
        f.a().a(c2.f18441a);
        g.f18455a.execute(c2.f18443c);
    }

    protected static void a(a aVar) {
        aVar.f18446f = "It's remove !!!";
        if (aVar.f18445e != h.f18461f) {
            aVar.f18445e = h.f18462g;
            f.a().a(aVar.f18441a);
        }
        f.a().b(aVar.f18441a);
        g.a(aVar.f18443c);
    }

    protected static Collection<a> b() {
        return f18464a.values();
    }

    protected static void b(String str) {
        a c2 = c(str);
        if (c2 != null) {
            a(c2);
        } else {
            sg.bigo.ads.common.k.a.a(0, "TaskManager", "you add " + str + " to TaskQueue ?");
        }
        if (f18464a.containsKey(str)) {
            f18464a.remove(str);
        }
    }

    public static void b(a aVar) {
        if (f18464a.containsKey(aVar.f18441a)) {
            return;
        }
        sg.bigo.ads.common.k.a.a(0, 3, "TaskManager", " " + f18464a.keySet().size());
        f18464a.put(aVar.f18441a, aVar);
    }

    public static a c(String str) {
        if (f18464a.containsKey(str)) {
            return f18464a.get(str);
        }
        return null;
    }
}
