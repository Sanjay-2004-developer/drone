package sg.bigo.ads.core.e.a;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.api.core.o;

/* loaded from: classes4.dex */
public final class f {

    static class a {

        /* renamed from: a, reason: collision with root package name */
        public static f f19591a = new f(0);
    }

    private f() {
    }

    /* synthetic */ f(byte b2) {
        this();
    }

    public static List<e> a(long j2, o oVar) {
        sg.bigo.ads.common.c.c.c.b(System.currentTimeMillis() - 86400000);
        Cursor a2 = sg.bigo.ads.common.c.c.c.a(j2);
        ArrayList arrayList = new ArrayList();
        if (a2 == null) {
            return arrayList;
        }
        while (a2.moveToNext()) {
            e eVar = new e(oVar, a2);
            arrayList.add(eVar);
            sg.bigo.ads.common.k.a.a(0, 3, "TrackerManager", "getList:" + eVar.toString());
        }
        a2.close();
        return arrayList;
    }

    public static void a(e eVar) {
        if (sg.bigo.ads.common.c.c.c.c(eVar)) {
            sg.bigo.ads.common.c.c.c.b(eVar);
        } else {
            eVar.f18389a = sg.bigo.ads.common.c.c.c.a(eVar);
        }
    }

    public static void b(e eVar) {
        if (eVar.g()) {
            c(eVar);
        } else {
            sg.bigo.ads.common.c.c.c.b(eVar);
        }
    }

    private static void c(e eVar) {
        sg.bigo.ads.common.c.c.c.a(String.valueOf(eVar.f18389a));
    }
}
