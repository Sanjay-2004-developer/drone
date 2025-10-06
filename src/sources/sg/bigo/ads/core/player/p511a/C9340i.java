package sg.bigo.ads.core.player.p511a;

import sg.bigo.ads.common.p461d.C9039a;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.core.player.a.i */
/* loaded from: classes4.dex */
public class C9340i {

    /* renamed from: b */
    InterfaceC9331a f27841b;

    /* renamed from: d */
    volatile boolean f27843d;

    /* renamed from: e */
    public C9039a f27844e;

    /* renamed from: a */
    private final Object f27840a = new Object();

    /* renamed from: c */
    final Object f27842c = new Object();

    /* renamed from: a */
    public final int m31543a(byte[] bArr, long j2) {
        if (j2 < 0) {
            C9080a.m30532a(0, "ProxyCache", "buffer or offset or length is wrong");
            return 0;
        }
        int i2 = 0;
        while (!this.f27841b.mo31526c() && this.f27841b.mo31524a() < 8192 + j2 && !this.f27843d) {
            i2++;
            synchronized (this.f27840a) {
                try {
                    C9080a.m30531a(0, 3, "ProxyCache", "wait for downloading. thread=" + Thread.currentThread().getName() + ",url=" + this.f27844e.f26170b + ",count=" + i2);
                    this.f27840a.wait(1000L);
                } catch (InterruptedException e2) {
                    C9080a.m30532a(0, "ProxyCache", "Waiting source data is interrupted!" + e2.toString());
                }
            }
            if (i2 >= 15) {
                C9080a.m30532a(0, "ProxyCache", "wait for downloading more than 15s.");
                throw new C9341j("Error reading source " + i2 + " times");
            }
        }
        int mo31523a = this.f27841b.mo31523a(bArr, j2);
        if (mo31523a <= 0) {
            C9080a.m30531a(0, 3, "ProxyCache", "read end, size = ".concat(String.valueOf(mo31523a)));
        }
        return mo31523a;
    }
}
