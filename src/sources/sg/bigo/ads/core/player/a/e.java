package sg.bigo.ads.core.player.a;

import android.os.SystemClock;
import com.ironsource.sdk.constants.a;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
final class e {

    /* renamed from: b, reason: collision with root package name */
    volatile c f19936b;

    /* renamed from: c, reason: collision with root package name */
    volatile sg.bigo.ads.common.d.a f19937c;

    /* renamed from: g, reason: collision with root package name */
    private final String f19941g;

    /* renamed from: a, reason: collision with root package name */
    final AtomicInteger f19935a = new AtomicInteger(0);

    /* renamed from: d, reason: collision with root package name */
    volatile long f19938d = 0;

    /* renamed from: e, reason: collision with root package name */
    volatile long f19939e = SystemClock.elapsedRealtime();

    /* renamed from: f, reason: collision with root package name */
    final AtomicInteger f19940f = new AtomicInteger(0);

    public e(String str) {
        this.f19941g = (String) sg.bigo.ads.common.h.a(str);
    }

    final synchronized boolean a() {
        c cVar;
        if (this.f19936b == null) {
            String str = this.f19941g;
            HashMap hashMap = new HashMap();
            for (String str2 : str.substring(str.indexOf("?") + 1).split(a.i.f11174c)) {
                String[] split = str2.split(a.i.f11173b);
                if (split.length == 2) {
                    hashMap.put(split[0], split[1]);
                }
            }
            this.f19937c = sg.bigo.ads.core.player.a.a().f19906e.a((String) hashMap.get("path"), (String) hashMap.get("name"));
            if (this.f19937c == null) {
                sg.bigo.ads.common.k.a.a(0, "ProxyCache", "downloadInfo = null");
                cVar = null;
            } else {
                cVar = new c(this.f19937c);
            }
        } else {
            cVar = this.f19936b;
        }
        this.f19936b = cVar;
        return this.f19936b != null;
    }

    final synchronized void b() {
        if (this.f19935a.decrementAndGet() <= 0) {
            c cVar = this.f19936b;
            synchronized (cVar.f19956c) {
                sg.bigo.ads.common.k.a.a(0, 3, "ProxyCache", "Shutdown proxy for ");
                cVar.f19957d = true;
                cVar.f19955b.b();
            }
            this.f19936b = null;
        }
    }
}
