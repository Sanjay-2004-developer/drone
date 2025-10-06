package com.applovin.exoplayer2.p062k;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1391ah;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* renamed from: com.applovin.exoplayer2.k.w */
/* loaded from: classes.dex */
public final class C1378w {
    public static final b aaV;
    public static final b aaW;
    public static final b aaX;
    public static final b aaY;
    private final ExecutorService aaZ;
    private c<? extends d> aba;
    private IOException abb;

    /* renamed from: com.applovin.exoplayer2.k.w$a */
    public interface a<T extends d> {
        /* renamed from: a */
        b mo5050a(T t, long j2, long j3, IOException iOException, int i2);

        /* renamed from: a */
        void mo5051a(T t, long j2, long j3);

        /* renamed from: a */
        void mo5052a(T t, long j2, long j3, boolean z);
    }

    /* renamed from: com.applovin.exoplayer2.k.w$d */
    public interface d {
        /* renamed from: lq */
        void mo5068lq();

        /* renamed from: lr */
        void mo5069lr() throws IOException;
    }

    /* renamed from: com.applovin.exoplayer2.k.w$e */
    public interface e {
        /* renamed from: ld */
        void mo5057ld();
    }

    /* renamed from: com.applovin.exoplayer2.k.w$g */
    public static final class g extends IOException {
        public g(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    static {
        long j2 = C7963C.TIME_UNSET;
        aaV = m5762c(false, C7963C.TIME_UNSET);
        aaW = m5762c(true, C7963C.TIME_UNSET);
        aaX = new b(2, j2);
        aaY = new b(3, j2);
    }

    /* renamed from: com.applovin.exoplayer2.k.w$b */
    public static final class b {
        private final long abc;

        /* renamed from: bs */
        private final int f5056bs;

        private b(int i2, long j2) {
            this.f5056bs = i2;
            this.abc = j2;
        }

        /* renamed from: oC */
        public boolean m5772oC() {
            int i2 = this.f5056bs;
            return i2 == 0 || i2 == 1;
        }
    }

    public C1378w(String str) {
        this.aaZ = C1392ai.m5885bi("ExoPlayer:Loader:" + str);
    }

    /* renamed from: c */
    public static b m5762c(boolean z, long j2) {
        return new b(z ? 1 : 0, j2);
    }

    /* renamed from: oz */
    public boolean m5769oz() {
        return this.abb != null;
    }

    /* renamed from: oA */
    public void m5767oA() {
        this.abb = null;
    }

    /* renamed from: a */
    public <T extends d> long m5763a(T t, a<T> aVar, int i2) {
        Looper looper = (Looper) C1383a.m5792N(Looper.myLooper());
        this.abb = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new c(looper, t, aVar, i2, elapsedRealtime).m5776bn(0L);
        return elapsedRealtime;
    }

    /* renamed from: kO */
    public boolean m5766kO() {
        return this.aba != null;
    }

    /* renamed from: oB */
    public void m5768oB() {
        ((c) C1383a.m5792N(this.aba)).m5775ar(false);
    }

    /* renamed from: a */
    public void m5764a(e eVar) {
        c<? extends d> cVar = this.aba;
        if (cVar != null) {
            cVar.m5775ar(true);
        }
        if (eVar != null) {
            this.aaZ.execute(new f(eVar));
        }
        this.aaZ.shutdown();
    }

    /* renamed from: dK */
    public void m5765dK(int i2) throws IOException {
        IOException iOException = this.abb;
        if (iOException != null) {
            throw iOException;
        }
        c<? extends d> cVar = this.aba;
        if (cVar != null) {
            if (i2 == Integer.MIN_VALUE) {
                i2 = cVar.abd;
            }
            cVar.m5777dK(i2);
        }
    }

    /* renamed from: com.applovin.exoplayer2.k.w$c */
    private final class c<T extends d> extends Handler implements Runnable {
        public final int abd;
        private final T abe;
        private a<T> abf;
        private IOException abg;
        private Thread abh;
        private boolean abi;

        /* renamed from: cw */
        private volatile boolean f5057cw;

        /* renamed from: sC */
        private final long f5058sC;

        /* renamed from: sE */
        private int f5059sE;

        public c(Looper looper, T t, a<T> aVar, int i2, long j2) {
            super(looper);
            this.abe = t;
            this.abf = aVar;
            this.abd = i2;
            this.f5058sC = j2;
        }

        /* renamed from: dK */
        public void m5777dK(int i2) throws IOException {
            IOException iOException = this.abg;
            if (iOException != null && this.f5059sE > i2) {
                throw iOException;
            }
        }

        /* renamed from: bn */
        public void m5776bn(long j2) {
            C1383a.checkState(C1378w.this.aba == null);
            C1378w.this.aba = this;
            if (j2 > 0) {
                sendEmptyMessageDelayed(0, j2);
            } else {
                m5773oD();
            }
        }

        /* renamed from: ar */
        public void m5775ar(boolean z) {
            this.f5057cw = z;
            this.abg = null;
            if (hasMessages(0)) {
                this.abi = true;
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    this.abi = true;
                    this.abe.mo5068lq();
                    Thread thread = this.abh;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z) {
                finish();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                ((a) C1383a.checkNotNull(this.abf)).mo5052a(this.abe, elapsedRealtime, elapsedRealtime - this.f5058sC, true);
                this.abf = null;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                synchronized (this) {
                    z = !this.abi;
                    this.abh = Thread.currentThread();
                }
                if (z) {
                    C1391ah.m5838bg("load:" + this.abe.getClass().getSimpleName());
                    try {
                        this.abe.mo5069lr();
                        C1391ah.m5840pV();
                    } catch (Throwable th) {
                        C1391ah.m5840pV();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.abh = null;
                    Thread.interrupted();
                }
                if (this.f5057cw) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e2) {
                if (this.f5057cw) {
                    return;
                }
                obtainMessage(2, e2).sendToTarget();
            } catch (Exception e3) {
                if (this.f5057cw) {
                    return;
                }
                C1409q.m5997c("LoadTask", "Unexpected exception loading stream", e3);
                obtainMessage(2, new g(e3)).sendToTarget();
            } catch (OutOfMemoryError e4) {
                if (this.f5057cw) {
                    return;
                }
                C1409q.m5997c("LoadTask", "OutOfMemory error loading stream", e4);
                obtainMessage(2, new g(e4)).sendToTarget();
            } catch (Error e5) {
                if (!this.f5057cw) {
                    C1409q.m5997c("LoadTask", "Unexpected error loading stream", e5);
                    obtainMessage(3, e5).sendToTarget();
                }
                throw e5;
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long m5774oE;
            if (this.f5057cw) {
                return;
            }
            if (message.what == 0) {
                m5773oD();
                return;
            }
            if (message.what == 3) {
                throw ((Error) message.obj);
            }
            finish();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.f5058sC;
            a aVar = (a) C1383a.checkNotNull(this.abf);
            if (this.abi) {
                aVar.mo5052a(this.abe, elapsedRealtime, j2, false);
                return;
            }
            int i2 = message.what;
            if (i2 == 1) {
                try {
                    aVar.mo5051a(this.abe, elapsedRealtime, j2);
                    return;
                } catch (RuntimeException e2) {
                    C1409q.m5997c("LoadTask", "Unexpected exception handling load completed", e2);
                    C1378w.this.abb = new g(e2);
                    return;
                }
            }
            if (i2 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.abg = iOException;
            int i3 = this.f5059sE + 1;
            this.f5059sE = i3;
            b mo5050a = aVar.mo5050a(this.abe, elapsedRealtime, j2, iOException, i3);
            if (mo5050a.f5056bs != 3) {
                if (mo5050a.f5056bs != 2) {
                    if (mo5050a.f5056bs == 1) {
                        this.f5059sE = 1;
                    }
                    if (mo5050a.abc != C7963C.TIME_UNSET) {
                        m5774oE = mo5050a.abc;
                    } else {
                        m5774oE = m5774oE();
                    }
                    m5776bn(m5774oE);
                    return;
                }
                return;
            }
            C1378w.this.abb = this.abg;
        }

        /* renamed from: oD */
        private void m5773oD() {
            this.abg = null;
            C1378w.this.aaZ.execute((Runnable) C1383a.checkNotNull(C1378w.this.aba));
        }

        private void finish() {
            C1378w.this.aba = null;
        }

        /* renamed from: oE */
        private long m5774oE() {
            return Math.min((this.f5059sE - 1) * 1000, 5000);
        }
    }

    /* renamed from: com.applovin.exoplayer2.k.w$f */
    private static final class f implements Runnable {
        private final e abk;

        public f(e eVar) {
            this.abk = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.abk.mo5057ld();
        }
    }
}
