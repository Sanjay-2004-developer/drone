package sg.bigo.ads.core.player.p511a;

import android.os.SystemClock;
import com.ironsource.sdk.constants.C7198a;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import sg.bigo.ads.common.C9068h;
import sg.bigo.ads.common.p461d.C9039a;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.core.player.C9330a;

/* renamed from: sg.bigo.ads.core.player.a.e */
/* loaded from: classes4.dex */
final class C9336e {

    /* renamed from: b */
    volatile C9334c f27822b;

    /* renamed from: c */
    volatile C9039a f27823c;

    /* renamed from: g */
    private final String f27827g;

    /* renamed from: a */
    final AtomicInteger f27821a = new AtomicInteger(0);

    /* renamed from: d */
    volatile long f27824d = 0;

    /* renamed from: e */
    volatile long f27825e = SystemClock.elapsedRealtime();

    /* renamed from: f */
    final AtomicInteger f27826f = new AtomicInteger(0);

    public C9336e(String str) {
        this.f27827g = (String) C9068h.m30476a(str);
    }

    /* renamed from: a */
    final synchronized boolean m31533a() {
        C9334c c9334c;
        if (this.f27822b == null) {
            String str = this.f27827g;
            HashMap hashMap = new HashMap();
            for (String str2 : str.substring(str.indexOf("?") + 1).split(C7198a.i.f17665c)) {
                String[] split = str2.split(C7198a.i.f17663b);
                if (split.length == 2) {
                    hashMap.put(split[0], split[1]);
                }
            }
            this.f27823c = C9330a.m31513a().f27792e.m30315a((String) hashMap.get("path"), (String) hashMap.get("name"));
            if (this.f27823c == null) {
                C9080a.m30532a(0, "ProxyCache", "downloadInfo = null");
                c9334c = null;
            } else {
                c9334c = new C9334c(this.f27823c);
            }
        } else {
            c9334c = this.f27822b;
        }
        this.f27822b = c9334c;
        return this.f27822b != null;
    }

    /* renamed from: b */
    final synchronized void m31534b() {
        if (this.f27821a.decrementAndGet() <= 0) {
            C9334c c9334c = this.f27822b;
            synchronized (c9334c.f27842c) {
                C9080a.m30531a(0, 3, "ProxyCache", "Shutdown proxy for ");
                c9334c.f27843d = true;
                c9334c.f27841b.mo31525b();
            }
            this.f27822b = null;
        }
    }
}
