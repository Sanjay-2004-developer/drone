package sg.bigo.ads.common.p461d.p463b;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import sg.bigo.ads.common.p461d.C9039a;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.common.d.b.b */
/* loaded from: classes4.dex */
public final class C9043b {
    /* renamed from: a */
    public static C9039a m30329a(String str) {
        C9042a m30356c = C9050i.m30356c(str);
        if (m30356c != null) {
            return m30356c.f26214b;
        }
        return null;
    }

    /* renamed from: a */
    public static void m30330a() {
        C9048g.m30347a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T> void m30331a(T t) {
        if (t == 0) {
            return;
        }
        if (t.getClass() == C9039a.class) {
            m30333a((C9039a) t);
            return;
        }
        if (!(t instanceof List)) {
            C9080a.m30532a(0, "DownloadHandler", "argument is only Downloader or List ");
            return;
        }
        List list = (List) t;
        if (list.size() <= 0 || list.get(0).getClass() != C9039a.class) {
            C9080a.m30532a(0, "DownloadHandler", "argument of collect is only Downloader");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m30333a((C9039a) it.next());
        }
    }

    /* renamed from: a */
    public static void m30332a(String str, InterfaceC9046e interfaceC9046e) {
        CopyOnWriteArrayList<InterfaceC9046e> copyOnWriteArrayList;
        C9047f m30342a = C9047f.m30342a();
        if (m30342a.f26225a.containsKey(str)) {
            copyOnWriteArrayList = m30342a.f26225a.get(str);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            }
        } else {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        if (copyOnWriteArrayList.contains(interfaceC9046e)) {
            return;
        }
        copyOnWriteArrayList.add(interfaceC9046e);
        m30342a.f26225a.put(str, copyOnWriteArrayList);
    }

    /* renamed from: a */
    private static void m30333a(C9039a c9039a) {
        C9042a m30356c = C9050i.m30356c(c9039a.f26169a);
        if (m30356c != null) {
            if (m30356c.f26214b.equals(c9039a)) {
                m30356c.m30324b(c9039a.f26174f);
                m30356c.m30323a(c9039a.f26176h);
                m30356c.f26217e = C9049h.f26228a;
                C9047f.m30342a().m30345a(c9039a.f26169a);
                return;
            }
            m30335b(c9039a.f26169a);
        }
        C9042a c9042a = new C9042a(c9039a);
        c9042a.f26215c = new RunnableC9045d(c9042a);
        c9042a.f26217e = C9049h.f26228a;
        C9050i.m30355b(c9042a);
    }

    /* renamed from: b */
    public static void m30334b() {
        Iterator<C9042a> it = C9050i.m30353b().iterator();
        while (it.hasNext()) {
            C9050i.m30352a(it.next());
        }
        C9050i.m30350a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static <T> void m30335b(T t) {
        if (t == 0) {
            return;
        }
        if (t.getClass() == String.class) {
            C9050i.m30354b((String) t);
        } else {
            C9080a.m30532a(0, "DownloadHandler", "argument is only String or List ");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static <T> void m30336c(T t) {
        if (t == 0) {
            return;
        }
        if (t.getClass() == String.class) {
            C9050i.m30351a((String) t);
        } else {
            C9080a.m30532a(0, "DownloadHandler", "argument is only String or List ");
        }
    }
}
