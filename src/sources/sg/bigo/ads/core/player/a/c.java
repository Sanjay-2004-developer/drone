package sg.bigo.ads.core.player.a;

import java.io.OutputStream;
import java.util.Locale;

/* loaded from: classes4.dex */
final class c extends i {

    /* renamed from: a, reason: collision with root package name */
    sg.bigo.ads.core.player.a.a.a f19923a;

    public c(sg.bigo.ads.common.d.a aVar) {
        this.f19958e = aVar;
        sg.bigo.ads.core.player.a.a.a aVar2 = new sg.bigo.ads.core.player.a.a.a(aVar);
        this.f19923a = aVar2;
        this.f19955b = aVar2;
    }

    static String a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    final void a(OutputStream outputStream, long j2) {
        byte[] bArr = new byte[8192];
        sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "responseWithCache start thread=" + Thread.currentThread().getName());
        while (true) {
            int a2 = a(bArr, j2);
            if (a2 == -1) {
                sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "responseWithCache end thread=" + Thread.currentThread().getName() + ",offset=" + j2);
                outputStream.flush();
                return;
            }
            outputStream.write(bArr, 0, a2);
            j2 += a2;
        }
    }
}
