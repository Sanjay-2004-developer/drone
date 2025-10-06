package sg.bigo.ads.common.utils;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;

/* renamed from: sg.bigo.ads.common.utils.n */
/* loaded from: classes4.dex */
public abstract class AbstractC9129n {

    /* renamed from: a */
    private long f26496a;

    /* renamed from: d */
    final long f26498d;

    /* renamed from: e */
    long f26499e;

    /* renamed from: f */
    long f26500f;

    /* renamed from: g */
    long f26501g;

    /* renamed from: h */
    boolean f26502h = false;

    /* renamed from: i */
    boolean f26503i = false;

    /* renamed from: b */
    private final Handler f26497b = new Handler() { // from class: sg.bigo.ads.common.utils.n.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            long j2;
            synchronized (AbstractC9129n.this) {
                if (!AbstractC9129n.this.f26502h && !AbstractC9129n.this.f26503i) {
                    long elapsedRealtime = AbstractC9129n.this.f26499e - SystemClock.elapsedRealtime();
                    if (elapsedRealtime <= 0) {
                        AbstractC9129n.this.f26503i = true;
                        AbstractC9129n.this.mo29706a();
                    } else {
                        if (AbstractC9129n.this.f26500f <= 0 || AbstractC9129n.this.f26501g <= 0) {
                            j2 = AbstractC9129n.this.f26498d;
                        } else {
                            j2 = AbstractC9129n.this.f26498d - (AbstractC9129n.this.f26501g - AbstractC9129n.this.f26500f);
                            AbstractC9129n.this.f26501g = 0L;
                        }
                        while (j2 < 0) {
                            j2 += AbstractC9129n.this.f26498d;
                        }
                        AbstractC9129n.this.mo29707a(elapsedRealtime);
                        AbstractC9129n.this.f26500f = SystemClock.elapsedRealtime();
                        sendMessageDelayed(obtainMessage(1), j2);
                    }
                }
            }
        }
    };

    public AbstractC9129n(long j2, long j3) {
        this.f26498d = j3;
        this.f26496a = j2;
    }

    /* renamed from: a */
    public abstract void mo29706a();

    /* renamed from: a */
    public abstract void mo29707a(long j2);

    /* renamed from: b */
    public final synchronized void m30756b() {
        this.f26502h = true;
        this.f26497b.removeMessages(1);
    }

    /* renamed from: c */
    public final synchronized AbstractC9129n m30757c() {
        this.f26502h = false;
        if (this.f26496a <= 0) {
            if (!this.f26503i) {
                this.f26503i = true;
                mo29706a();
            }
            return this;
        }
        this.f26499e = SystemClock.elapsedRealtime() + this.f26496a;
        Handler handler = this.f26497b;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    /* renamed from: d */
    public final void m30758d() {
        if (this.f26503i || this.f26502h) {
            return;
        }
        m30756b();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f26501g = elapsedRealtime;
        this.f26496a = this.f26499e - elapsedRealtime;
    }

    /* renamed from: e */
    public final boolean m30759e() {
        return !this.f26503i && this.f26502h;
    }
}
