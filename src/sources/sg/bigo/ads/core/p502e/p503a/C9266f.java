package sg.bigo.ads.core.p502e.p503a;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.api.core.C9019o;
import sg.bigo.ads.common.p457c.p460c.C9037c;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.core.e.a.f */
/* loaded from: classes4.dex */
public final class C9266f {

    /* renamed from: sg.bigo.ads.core.e.a.f$a */
    static class a {

        /* renamed from: a */
        public static C9266f f27457a = new C9266f(0);
    }

    private C9266f() {
    }

    /* synthetic */ C9266f(byte b2) {
        this();
    }

    /* renamed from: a */
    public static List<C9265e> m31246a(long j2, C9019o c9019o) {
        C9037c.m30297b(System.currentTimeMillis() - 86400000);
        Cursor m30295a = C9037c.m30295a(j2);
        ArrayList arrayList = new ArrayList();
        if (m30295a == null) {
            return arrayList;
        }
        while (m30295a.moveToNext()) {
            C9265e c9265e = new C9265e(c9019o, m30295a);
            arrayList.add(c9265e);
            C9080a.m30531a(0, 3, "TrackerManager", "getList:" + c9265e.toString());
        }
        m30295a.close();
        return arrayList;
    }

    /* renamed from: a */
    public static void m31247a(C9265e c9265e) {
        if (C9037c.m30299c(c9265e)) {
            C9037c.m30298b(c9265e);
        } else {
            c9265e.f26161a = C9037c.m30294a(c9265e);
        }
    }

    /* renamed from: b */
    public static void m31248b(C9265e c9265e) {
        if (c9265e.m31241g()) {
            m31249c(c9265e);
        } else {
            C9037c.m30298b(c9265e);
        }
    }

    /* renamed from: c */
    private static void m31249c(C9265e c9265e) {
        C9037c.m30292a(String.valueOf(c9265e.f26161a));
    }
}
