package sg.bigo.ads.controller.h;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.common.q.c;

/* loaded from: classes4.dex */
public final class a extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private static volatile a f19227a;

    /* renamed from: b, reason: collision with root package name */
    private final List<InterfaceC0358a> f19228b = new ArrayList();

    /* renamed from: sg.bigo.ads.controller.h.a$a, reason: collision with other inner class name */
    public interface InterfaceC0358a {
        void a(boolean z);
    }

    public static synchronized void a(Context context, InterfaceC0358a interfaceC0358a) {
        synchronized (a.class) {
            if (f19227a == null) {
                f19227a = new a();
                context.registerReceiver(f19227a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            }
            synchronized (f19227a.f19228b) {
                if (interfaceC0358a != null) {
                    f19227a.f19228b.add(interfaceC0358a);
                }
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean b2 = c.b(context);
        sg.bigo.ads.common.k.a.a(0, 3, "NetworkStateReceiver", "Network state changed, available: ".concat(String.valueOf(b2)));
        synchronized (this.f19228b) {
            for (InterfaceC0358a interfaceC0358a : this.f19228b) {
                if (interfaceC0358a != null) {
                    interfaceC0358a.a(b2);
                } else {
                    sg.bigo.ads.common.k.a.a(0, 3, "NetworkStateReceiver", "OnNetworkStateChangeListener is null object reference");
                }
            }
        }
    }
}
