package sg.bigo.ads.common.utils;

import android.os.SystemClock;

/* loaded from: classes4.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    private static a f18741a = null;

    /* renamed from: b, reason: collision with root package name */
    private static long f18742b = 1619452800;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final long f18743a;

        /* renamed from: b, reason: collision with root package name */
        private final long f18744b = SystemClock.elapsedRealtime();

        public a(long j2) {
            this.f18743a = j2;
        }

        public final long a() {
            return this.f18743a + (SystemClock.elapsedRealtime() - this.f18744b);
        }
    }

    public static long a() {
        long currentTimeMillis = System.currentTimeMillis() - sg.bigo.ads.common.o.a.e();
        if (currentTimeMillis > 0) {
            return currentTimeMillis;
        }
        sg.bigo.ads.common.o.a.f();
        return System.currentTimeMillis();
    }

    public static void a(long j2) {
        if (j2 < f18742b) {
            return;
        }
        a aVar = new a(j2 * 1000);
        if (f18741a == null) {
            f18741a = aVar;
        } else if (aVar.a() > f18741a.a()) {
            f18741a = aVar;
        }
    }

    public static long b() {
        a aVar = f18741a;
        return aVar == null ? System.currentTimeMillis() : aVar.a();
    }
}
