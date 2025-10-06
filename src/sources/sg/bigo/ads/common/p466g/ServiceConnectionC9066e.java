package sg.bigo.ads.common.p466g;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.p466g.InterfaceC9067f;

/* renamed from: sg.bigo.ads.common.g.e */
/* loaded from: classes4.dex */
class ServiceConnectionC9066e implements ServiceConnection, IBinder.DeathRecipient {

    /* renamed from: c */
    private static volatile ServiceConnectionC9066e f26285c;

    /* renamed from: d */
    private static final Object f26286d = new Object();

    /* renamed from: e */
    private final Context f26289e;

    /* renamed from: b */
    boolean f26288b = false;

    /* renamed from: a */
    final BlockingQueue<IBinder> f26287a = new LinkedBlockingQueue(1);

    private ServiceConnectionC9066e(Context context) {
        this.f26289e = context;
    }

    /* renamed from: a */
    public static ServiceConnectionC9066e m30468a(Context context) {
        if (f26285c == null) {
            synchronized (ServiceConnectionC9066e.class) {
                if (f26285c == null) {
                    f26285c = new ServiceConnectionC9066e(context);
                }
            }
        }
        return f26285c;
    }

    /* renamed from: a */
    private void m30469a(IBinder iBinder) {
        try {
            synchronized (f26286d) {
                this.f26287a.clear();
                this.f26287a.add(iBinder);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private void m30470b() {
        try {
            synchronized (f26286d) {
                this.f26287a.clear();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final InterfaceC9067f m30471a(long j2, TimeUnit timeUnit) {
        try {
            IBinder poll = this.f26287a.poll(j2, timeUnit);
            if (poll == null) {
                return null;
            }
            m30469a(poll);
            return InterfaceC9067f.a.m30475a(poll);
        } catch (InterruptedException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public final synchronized void m30472a() {
        if (this.f26288b) {
            try {
                this.f26288b = false;
                m30470b();
                this.f26289e.unbindService(this);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        m30472a();
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        m30472a();
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        m30472a();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m30469a(iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        m30470b();
    }
}
