package sg.bigo.ads.common.d.b;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes4.dex */
public final class b {
    public static sg.bigo.ads.common.d.a a(String str) {
        a c2 = i.c(str);
        if (c2 != null) {
            return c2.f18442b;
        }
        return null;
    }

    public static void a() {
        g.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void a(T t) {
        if (t == 0) {
            return;
        }
        if (t.getClass() == sg.bigo.ads.common.d.a.class) {
            a((sg.bigo.ads.common.d.a) t);
            return;
        }
        if (!(t instanceof List)) {
            sg.bigo.ads.common.k.a.a(0, "DownloadHandler", "argument is only Downloader or List ");
            return;
        }
        List list = (List) t;
        if (list.size() <= 0 || list.get(0).getClass() != sg.bigo.ads.common.d.a.class) {
            sg.bigo.ads.common.k.a.a(0, "DownloadHandler", "argument of collect is only Downloader");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a((sg.bigo.ads.common.d.a) it.next());
        }
    }

    public static void a(String str, e eVar) {
        CopyOnWriteArrayList<e> copyOnWriteArrayList;
        f a2 = f.a();
        if (a2.f18453a.containsKey(str)) {
            copyOnWriteArrayList = a2.f18453a.get(str);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            }
        } else {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        if (copyOnWriteArrayList.contains(eVar)) {
            return;
        }
        copyOnWriteArrayList.add(eVar);
        a2.f18453a.put(str, copyOnWriteArrayList);
    }

    private static void a(sg.bigo.ads.common.d.a aVar) {
        a c2 = i.c(aVar.f18397a);
        if (c2 != null) {
            if (c2.f18442b.equals(aVar)) {
                c2.b(aVar.f18402f);
                c2.a(aVar.f18404h);
                c2.f18445e = h.f18456a;
                f.a().a(aVar.f18397a);
                return;
            }
            b(aVar.f18397a);
        }
        a aVar2 = new a(aVar);
        aVar2.f18443c = new d(aVar2);
        aVar2.f18445e = h.f18456a;
        i.b(aVar2);
    }

    public static void b() {
        Iterator<a> it = i.b().iterator();
        while (it.hasNext()) {
            i.a(it.next());
        }
        i.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void b(T t) {
        if (t == 0) {
            return;
        }
        if (t.getClass() == String.class) {
            i.b((String) t);
        } else {
            sg.bigo.ads.common.k.a.a(0, "DownloadHandler", "argument is only String or List ");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void c(T t) {
        if (t == 0) {
            return;
        }
        if (t.getClass() == String.class) {
            i.a((String) t);
        } else {
            sg.bigo.ads.common.k.a.a(0, "DownloadHandler", "argument is only String or List ");
        }
    }
}
