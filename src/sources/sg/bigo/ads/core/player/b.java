package sg.bigo.ads.core.player;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: i, reason: collision with root package name */
    public static int f19959i = 3;

    /* renamed from: a, reason: collision with root package name */
    public int f19960a = 1;

    /* renamed from: b, reason: collision with root package name */
    public boolean f19961b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f19962c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f19963d = false;

    /* renamed from: e, reason: collision with root package name */
    public int f19964e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f19965f = false;

    /* renamed from: g, reason: collision with root package name */
    public long f19966g = -1;

    /* renamed from: h, reason: collision with root package name */
    public boolean f19967h = false;

    public static b a(int i2) {
        b bVar = new b();
        if (i2 == 3) {
            bVar.f19967h = true;
            bVar.f19962c = true;
            bVar.f19964e = 2;
            bVar.f19966g = 2000L;
            bVar.f19960a = f19959i;
        } else if (i2 == 4) {
            bVar.f19967h = true;
            bVar.f19962c = true;
            bVar.f19961b = true;
            bVar.f19966g = 2000L;
        } else if (i2 == 12) {
            bVar.f19967h = true;
            bVar.f19962c = true;
            bVar.f19961b = true;
            bVar.f19966g = 2000L;
            bVar.f19960a = 4;
        }
        f19959i = 3;
        return bVar;
    }

    public static void a() {
        f19959i = 1;
    }
}
