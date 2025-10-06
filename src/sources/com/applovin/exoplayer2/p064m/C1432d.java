package com.applovin.exoplayer2.p064m;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1406n;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.RunnableC1402j;

/* renamed from: com.applovin.exoplayer2.m.d */
/* loaded from: classes.dex */
public final class C1432d extends Surface {
    private static int ado;
    private static boolean adp;

    /* renamed from: Hu */
    public final boolean f5134Hu;
    private final a adq;
    private boolean adr;

    /* renamed from: p */
    public static synchronized boolean m6168p(Context context) {
        boolean z;
        synchronized (C1432d.class) {
            if (!adp) {
                ado = m6169q(context);
                adp = true;
            }
            z = ado != 0;
        }
        return z;
    }

    /* renamed from: c */
    public static C1432d m6167c(Context context, boolean z) {
        C1383a.checkState(!z || m6168p(context));
        return new a().m6172fP(z ? ado : 0);
    }

    private C1432d(a aVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.adq = aVar;
        this.f5134Hu = z;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.adq) {
            if (!this.adr) {
                this.adq.release();
                this.adr = true;
            }
        }
    }

    /* renamed from: q */
    private static int m6169q(Context context) {
        if (C1406n.m5983j(context)) {
            return C1406n.m5984oW() ? 1 : 2;
        }
        return 0;
    }

    /* renamed from: com.applovin.exoplayer2.m.d$a */
    private static class a extends HandlerThread implements Handler.Callback {
        private RunnableC1402j ads;
        private Error adt;
        private RuntimeException adu;
        private C1432d adv;

        /* renamed from: jS */
        private Handler f5135jS;

        public a() {
            super("ExoPlayer:DummySurface");
        }

        /* renamed from: fP */
        public C1432d m6172fP(int i2) {
            boolean z;
            start();
            this.f5135jS = new Handler(getLooper(), this);
            this.ads = new RunnableC1402j(this.f5135jS);
            synchronized (this) {
                z = false;
                this.f5135jS.obtainMessage(1, i2, 0).sendToTarget();
                while (this.adv == null && this.adu == null && this.adt == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.adu;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.adt;
            if (error != null) {
                throw error;
            }
            return (C1432d) C1383a.checkNotNull(this.adv);
        }

        public void release() {
            C1383a.checkNotNull(this.f5135jS);
            this.f5135jS.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i2 = message.what;
            try {
                if (i2 != 1) {
                    if (i2 != 2) {
                        return true;
                    }
                    try {
                        m6170bt();
                    } finally {
                        try {
                            return true;
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    m6171fQ(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e2) {
                    C1409q.m5997c("DummySurface", "Failed to initialize dummy surface", e2);
                    this.adt = e2;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e3) {
                    C1409q.m5997c("DummySurface", "Failed to initialize dummy surface", e3);
                    this.adu = e3;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th) {
                synchronized (this) {
                    notify();
                    throw th;
                }
            }
        }

        /* renamed from: fQ */
        private void m6171fQ(int i2) {
            C1383a.checkNotNull(this.ads);
            this.ads.m5963fm(i2);
            this.adv = new C1432d(this, this.ads.m5964oR(), i2 != 0);
        }

        /* renamed from: bt */
        private void m6170bt() {
            C1383a.checkNotNull(this.ads);
            this.ads.release();
        }
    }
}
