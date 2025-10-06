package sg.bigo.ads.common.utils;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;

/* loaded from: classes4.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    private long f18724a;

    /* renamed from: d, reason: collision with root package name */
    final long f18726d;

    /* renamed from: e, reason: collision with root package name */
    long f18727e;

    /* renamed from: f, reason: collision with root package name */
    long f18728f;

    /* renamed from: g, reason: collision with root package name */
    long f18729g;

    /* renamed from: h, reason: collision with root package name */
    boolean f18730h = false;

    /* renamed from: i, reason: collision with root package name */
    boolean f18731i = false;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f18725b = new Handler() { // from class: sg.bigo.ads.common.utils.n.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            long j2;
            synchronized (n.this) {
                if (!n.this.f18730h && !n.this.f18731i) {
                    long elapsedRealtime = n.this.f18727e - SystemClock.elapsedRealtime();
                    if (elapsedRealtime <= 0) {
                        n.this.f18731i = true;
                        n.this.a();
                    } else {
                        if (n.this.f18728f <= 0 || n.this.f18729g <= 0) {
                            j2 = n.this.f18726d;
                        } else {
                            j2 = n.this.f18726d - (n.this.f18729g - n.this.f18728f);
                            n.this.f18729g = 0L;
                        }
                        while (j2 < 0) {
                            j2 += n.this.f18726d;
                        }
                        n.this.a(elapsedRealtime);
                        n.this.f18728f = SystemClock.elapsedRealtime();
                        sendMessageDelayed(obtainMessage(1), j2);
                    }
                }
            }
        }
    };

    public n(long j2, long j3) {
        this.f18726d = j3;
        this.f18724a = j2;
    }

    public abstract void a();

    public abstract void a(long j2);

    public final synchronized void b() {
        this.f18730h = true;
        this.f18725b.removeMessages(1);
    }

    public final synchronized n c() {
        this.f18730h = false;
        if (this.f18724a <= 0) {
            if (!this.f18731i) {
                this.f18731i = true;
                a();
            }
            return this;
        }
        this.f18727e = SystemClock.elapsedRealtime() + this.f18724a;
        Handler handler = this.f18725b;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    public final void d() {
        if (this.f18731i || this.f18730h) {
            return;
        }
        b();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f18729g = elapsedRealtime;
        this.f18724a = this.f18727e - elapsedRealtime;
    }

    public final boolean e() {
        return !this.f18731i && this.f18730h;
    }
}
