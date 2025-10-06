package sg.bigo.ads.core.player.a;

/* loaded from: classes4.dex */
public class i {

    /* renamed from: b, reason: collision with root package name */
    a f19955b;

    /* renamed from: d, reason: collision with root package name */
    volatile boolean f19957d;

    /* renamed from: e, reason: collision with root package name */
    public sg.bigo.ads.common.d.a f19958e;

    /* renamed from: a, reason: collision with root package name */
    private final Object f19954a = new Object();

    /* renamed from: c, reason: collision with root package name */
    final Object f19956c = new Object();

    public final int a(byte[] bArr, long j2) {
        if (j2 < 0) {
            sg.bigo.ads.common.k.a.a(0, "ProxyCache", "buffer or offset or length is wrong");
            return 0;
        }
        int i2 = 0;
        while (!this.f19955b.c() && this.f19955b.a() < 8192 + j2 && !this.f19957d) {
            i2++;
            synchronized (this.f19954a) {
                try {
                    sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "wait for downloading. thread=" + Thread.currentThread().getName() + ",url=" + this.f19958e.f18398b + ",count=" + i2);
                    this.f19954a.wait(1000L);
                } catch (InterruptedException e2) {
                    sg.bigo.ads.common.k.a.a(0, "ProxyCache", "Waiting source data is interrupted!" + e2.toString());
                }
            }
            if (i2 >= 15) {
                sg.bigo.ads.common.k.a.a(0, "ProxyCache", "wait for downloading more than 15s.");
                throw new j("Error reading source " + i2 + " times");
            }
        }
        int a2 = this.f19955b.a(bArr, j2);
        if (a2 <= 0) {
            sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "read end, size = ".concat(String.valueOf(a2)));
        }
        return a2;
    }
}
