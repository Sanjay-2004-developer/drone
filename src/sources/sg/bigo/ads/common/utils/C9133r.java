package sg.bigo.ads.common.utils;

import android.os.SystemClock;
import sg.bigo.ads.common.p477o.C9108a;

/* renamed from: sg.bigo.ads.common.utils.r */
/* loaded from: classes4.dex */
public final class C9133r {

    /* renamed from: a */
    private static a f26513a = null;

    /* renamed from: b */
    private static long f26514b = 1619452800;

    /* renamed from: sg.bigo.ads.common.utils.r$a */
    static class a {

        /* renamed from: a */
        private final long f26515a;

        /* renamed from: b */
        private final long f26516b = SystemClock.elapsedRealtime();

        public a(long j2) {
            this.f26515a = j2;
        }

        /* renamed from: a */
        public final long m30801a() {
            return this.f26515a + (SystemClock.elapsedRealtime() - this.f26516b);
        }
    }

    /* renamed from: a */
    public static long m30798a() {
        long currentTimeMillis = System.currentTimeMillis() - C9108a.m30638e();
        if (currentTimeMillis > 0) {
            return currentTimeMillis;
        }
        C9108a.m30640f();
        return System.currentTimeMillis();
    }

    /* renamed from: a */
    public static void m30799a(long j2) {
        if (j2 < f26514b) {
            return;
        }
        a aVar = new a(j2 * 1000);
        if (f26513a == null) {
            f26513a = aVar;
        } else if (aVar.m30801a() > f26513a.m30801a()) {
            f26513a = aVar;
        }
    }

    /* renamed from: b */
    public static long m30800b() {
        a aVar = f26513a;
        return aVar == null ? System.currentTimeMillis() : aVar.m30801a();
    }
}
