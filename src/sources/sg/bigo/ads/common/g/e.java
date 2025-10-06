package sg.bigo.ads.common.g;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.g.f;

/* loaded from: classes4.dex */
class e implements ServiceConnection, IBinder.DeathRecipient {

    /* renamed from: c, reason: collision with root package name */
    private static volatile e f18513c;

    /* renamed from: d, reason: collision with root package name */
    private static final Object f18514d = new Object();

    /* renamed from: e, reason: collision with root package name */
    private final Context f18517e;

    /* renamed from: b, reason: collision with root package name */
    boolean f18516b = false;

    /* renamed from: a, reason: collision with root package name */
    final BlockingQueue<IBinder> f18515a = new LinkedBlockingQueue(1);

    private e(Context context) {
        this.f18517e = context;
    }

    public static e a(Context context) {
        if (f18513c == null) {
            synchronized (e.class) {
                if (f18513c == null) {
                    f18513c = new e(context);
                }
            }
        }
        return f18513c;
    }

    private void a(IBinder iBinder) {
        try {
            synchronized (f18514d) {
                this.f18515a.clear();
                this.f18515a.add(iBinder);
            }
        } catch (Exception unused) {
        }
    }

    private void b() {
        try {
            synchronized (f18514d) {
                this.f18515a.clear();
            }
        } catch (Exception unused) {
        }
    }

    public final f a(long j2, TimeUnit timeUnit) {
        try {
            IBinder poll = this.f18515a.poll(j2, timeUnit);
            if (poll == null) {
                return null;
            }
            a(poll);
            return f.a.a(poll);
        } catch (InterruptedException unused) {
            return null;
        }
    }

    public final synchronized void a() {
        if (this.f18516b) {
            try {
                this.f18516b = false;
                b();
                this.f18517e.unbindService(this);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        a();
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        a();
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        a();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a(iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        b();
    }
}
