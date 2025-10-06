package sg.bigo.ads.ad.banner;

import android.os.SystemClock;
import java.util.Map;
import java.util.WeakHashMap;
import sg.bigo.ads.api.Ad;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<InterfaceC0328b, a> f17629a = new WeakHashMap();

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        final long[] f17630a;

        private a() {
            this.f17630a = new long[9];
        }

        /* synthetic */ a(byte b2) {
            this();
        }
    }

    /* renamed from: sg.bigo.ads.ad.banner.b$b, reason: collision with other inner class name */
    public interface InterfaceC0328b {
    }

    public static <T extends Ad> long a(InterfaceC0328b interfaceC0328b, long j2) {
        if (j2 == -1) {
            return -1L;
        }
        return j2 - j(interfaceC0328b).f17630a[4];
    }

    public static <T extends Ad> void a(InterfaceC0328b interfaceC0328b) {
        a(interfaceC0328b, 0);
    }

    private static <T extends Ad> void a(InterfaceC0328b interfaceC0328b, int i2) {
        j(interfaceC0328b).f17630a[i2] = SystemClock.elapsedRealtime();
    }

    public static <T extends Ad> void b(InterfaceC0328b interfaceC0328b) {
        a(interfaceC0328b, 1);
    }

    public static <T extends Ad> void c(InterfaceC0328b interfaceC0328b) {
        a(interfaceC0328b, 2);
    }

    public static <T extends Ad> void d(InterfaceC0328b interfaceC0328b) {
        a(interfaceC0328b, 3);
    }

    public static <T extends Ad> void e(InterfaceC0328b interfaceC0328b) {
        a(interfaceC0328b, 4);
    }

    public static <T extends Ad> void f(InterfaceC0328b interfaceC0328b) {
        a(interfaceC0328b, 5);
    }

    public static <T extends Ad> void g(InterfaceC0328b interfaceC0328b) {
        a(interfaceC0328b, 6);
    }

    public static <T extends Ad> void h(InterfaceC0328b interfaceC0328b) {
        f17629a.remove(interfaceC0328b);
    }

    public static <T extends Ad> long i(InterfaceC0328b interfaceC0328b) {
        a j2 = j(interfaceC0328b);
        return j2.f17630a[6] - j2.f17630a[4];
    }

    private static <T extends Ad> a j(InterfaceC0328b interfaceC0328b) {
        Map<InterfaceC0328b, a> map = f17629a;
        a aVar = map.get(interfaceC0328b);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a((byte) 0);
        map.put(interfaceC0328b, aVar2);
        return aVar2;
    }
}
