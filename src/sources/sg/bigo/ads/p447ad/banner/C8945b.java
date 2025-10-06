package sg.bigo.ads.p447ad.banner;

import android.os.SystemClock;
import java.util.Map;
import java.util.WeakHashMap;
import sg.bigo.ads.api.InterfaceC8983Ad;

/* renamed from: sg.bigo.ads.ad.banner.b */
/* loaded from: classes4.dex */
public final class C8945b {

    /* renamed from: a */
    private static final Map<b, a> f25340a = new WeakHashMap();

    /* renamed from: sg.bigo.ads.ad.banner.b$a */
    static final class a {

        /* renamed from: a */
        final long[] f25341a;

        private a() {
            this.f25341a = new long[9];
        }

        /* synthetic */ a(byte b2) {
            this();
        }
    }

    /* renamed from: sg.bigo.ads.ad.banner.b$b */
    public interface b {
    }

    /* renamed from: a */
    public static <T extends InterfaceC8983Ad> long m29601a(b bVar, long j2) {
        if (j2 == -1) {
            return -1L;
        }
        return j2 - m29612j(bVar).f25341a[4];
    }

    /* renamed from: a */
    public static <T extends InterfaceC8983Ad> void m29602a(b bVar) {
        m29603a(bVar, 0);
    }

    /* renamed from: a */
    private static <T extends InterfaceC8983Ad> void m29603a(b bVar, int i2) {
        m29612j(bVar).f25341a[i2] = SystemClock.elapsedRealtime();
    }

    /* renamed from: b */
    public static <T extends InterfaceC8983Ad> void m29604b(b bVar) {
        m29603a(bVar, 1);
    }

    /* renamed from: c */
    public static <T extends InterfaceC8983Ad> void m29605c(b bVar) {
        m29603a(bVar, 2);
    }

    /* renamed from: d */
    public static <T extends InterfaceC8983Ad> void m29606d(b bVar) {
        m29603a(bVar, 3);
    }

    /* renamed from: e */
    public static <T extends InterfaceC8983Ad> void m29607e(b bVar) {
        m29603a(bVar, 4);
    }

    /* renamed from: f */
    public static <T extends InterfaceC8983Ad> void m29608f(b bVar) {
        m29603a(bVar, 5);
    }

    /* renamed from: g */
    public static <T extends InterfaceC8983Ad> void m29609g(b bVar) {
        m29603a(bVar, 6);
    }

    /* renamed from: h */
    public static <T extends InterfaceC8983Ad> void m29610h(b bVar) {
        f25340a.remove(bVar);
    }

    /* renamed from: i */
    public static <T extends InterfaceC8983Ad> long m29611i(b bVar) {
        a m29612j = m29612j(bVar);
        return m29612j.f25341a[6] - m29612j.f25341a[4];
    }

    /* renamed from: j */
    private static <T extends InterfaceC8983Ad> a m29612j(b bVar) {
        Map<b, a> map = f25340a;
        a aVar = map.get(bVar);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a((byte) 0);
        map.put(bVar, aVar2);
        return aVar2;
    }
}
