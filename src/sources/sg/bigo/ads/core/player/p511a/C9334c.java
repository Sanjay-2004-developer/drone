package sg.bigo.ads.core.player.p511a;

import java.io.OutputStream;
import java.util.Locale;
import sg.bigo.ads.common.p461d.C9039a;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.core.player.p511a.p512a.C9332a;

/* renamed from: sg.bigo.ads.core.player.a.c */
/* loaded from: classes4.dex */
final class C9334c extends C9340i {

    /* renamed from: a */
    C9332a f27809a;

    public C9334c(C9039a c9039a) {
        this.f27844e = c9039a;
        C9332a c9332a = new C9332a(c9039a);
        this.f27809a = c9332a;
        this.f27841b = c9332a;
    }

    /* renamed from: a */
    static String m31528a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: a */
    final void m31529a(OutputStream outputStream, long j2) {
        byte[] bArr = new byte[8192];
        C9080a.m30531a(0, 3, "ProxyCache", "responseWithCache start thread=" + Thread.currentThread().getName());
        while (true) {
            int a2 = m31543a(bArr, j2);
            if (a2 == -1) {
                C9080a.m30531a(0, 3, "ProxyCache", "responseWithCache end thread=" + Thread.currentThread().getName() + ",offset=" + j2);
                outputStream.flush();
                return;
            }
            outputStream.write(bArr, 0, a2);
            j2 += a2;
        }
    }
}
