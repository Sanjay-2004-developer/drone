package sg.bigo.ads.controller.p489h;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p479q.C9114c;

/* renamed from: sg.bigo.ads.controller.h.a */
/* loaded from: classes4.dex */
public final class C9205a extends BroadcastReceiver {

    /* renamed from: a */
    private static volatile C9205a f27091a;

    /* renamed from: b */
    private final List<a> f27092b = new ArrayList();

    /* renamed from: sg.bigo.ads.controller.h.a$a */
    public interface a {
        /* renamed from: a */
        void mo30910a(boolean z);
    }

    /* renamed from: a */
    public static synchronized void m30965a(Context context, a aVar) {
        synchronized (C9205a.class) {
            if (f27091a == null) {
                f27091a = new C9205a();
                context.registerReceiver(f27091a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            }
            synchronized (f27091a.f27092b) {
                if (aVar != null) {
                    f27091a.f27092b.add(aVar);
                }
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean m30688b = C9114c.m30688b(context);
        C9080a.m30531a(0, 3, "NetworkStateReceiver", "Network state changed, available: ".concat(String.valueOf(m30688b)));
        synchronized (this.f27092b) {
            for (a aVar : this.f27092b) {
                if (aVar != null) {
                    aVar.mo30910a(m30688b);
                } else {
                    C9080a.m30531a(0, 3, "NetworkStateReceiver", "OnNetworkStateChangeListener is null object reference");
                }
            }
        }
    }
}
