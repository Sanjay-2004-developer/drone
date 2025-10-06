package com.applovin.exoplayer2.k;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.applovin.exoplayer2.l.ah;
import com.applovin.exoplayer2.l.ai;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class w {
    public static final b aaV;
    public static final b aaW;
    public static final b aaX;
    public static final b aaY;
    private final ExecutorService aaZ;
    private c<? extends d> aba;
    private IOException abb;

    public interface a<T extends d> {
        b a(T t, long j2, long j3, IOException iOException, int i2);

        void a(T t, long j2, long j3);

        void a(T t, long j2, long j3, boolean z);
    }

    public interface d {
        void lq();

        void lr() throws IOException;
    }

    public interface e {
        void ld();
    }

    public static final class g extends IOException {
        public g(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    static {
        long j2 = C.TIME_UNSET;
        aaV = c(false, C.TIME_UNSET);
        aaW = c(true, C.TIME_UNSET);
        aaX = new b(2, j2);
        aaY = new b(3, j2);
    }

    public static final class b {
        private final long abc;
        private final int bs;

        private b(int i2, long j2) {
            this.bs = i2;
            this.abc = j2;
        }

        public boolean oC() {
            int i2 = this.bs;
            return i2 == 0 || i2 == 1;
        }
    }

    public w(String str) {
        this.aaZ = ai.bi("ExoPlayer:Loader:" + str);
    }

    public static b c(boolean z, long j2) {
        return new b(z ? 1 : 0, j2);
    }

    public boolean oz() {
        return this.abb != null;
    }

    public void oA() {
        this.abb = null;
    }

    public <T extends d> long a(T t, a<T> aVar, int i2) {
        Looper looper = (Looper) com.applovin.exoplayer2.l.a.N(Looper.myLooper());
        this.abb = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new c(looper, t, aVar, i2, elapsedRealtime).bn(0L);
        return elapsedRealtime;
    }

    public boolean kO() {
        return this.aba != null;
    }

    public void oB() {
        ((c) com.applovin.exoplayer2.l.a.N(this.aba)).ar(false);
    }

    public void a(e eVar) {
        c<? extends d> cVar = this.aba;
        if (cVar != null) {
            cVar.ar(true);
        }
        if (eVar != null) {
            this.aaZ.execute(new f(eVar));
        }
        this.aaZ.shutdown();
    }

    public void dK(int i2) throws IOException {
        IOException iOException = this.abb;
        if (iOException != null) {
            throw iOException;
        }
        c<? extends d> cVar = this.aba;
        if (cVar != null) {
            if (i2 == Integer.MIN_VALUE) {
                i2 = cVar.abd;
            }
            cVar.dK(i2);
        }
    }

    private final class c<T extends d> extends Handler implements Runnable {
        public final int abd;
        private final T abe;
        private a<T> abf;
        private IOException abg;
        private Thread abh;
        private boolean abi;
        private volatile boolean cw;
        private final long sC;
        private int sE;

        public c(Looper looper, T t, a<T> aVar, int i2, long j2) {
            super(looper);
            this.abe = t;
            this.abf = aVar;
            this.abd = i2;
            this.sC = j2;
        }

        public void dK(int i2) throws IOException {
            IOException iOException = this.abg;
            if (iOException != null && this.sE > i2) {
                throw iOException;
            }
        }

        public void bn(long j2) {
            com.applovin.exoplayer2.l.a.checkState(w.this.aba == null);
            w.this.aba = this;
            if (j2 > 0) {
                sendEmptyMessageDelayed(0, j2);
            } else {
                oD();
            }
        }

        public void ar(boolean z) {
            this.cw = z;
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
                    this.abe.lq();
                    Thread thread = this.abh;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z) {
                finish();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                ((a) com.applovin.exoplayer2.l.a.checkNotNull(this.abf)).a(this.abe, elapsedRealtime, elapsedRealtime - this.sC, true);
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
                    ah.bg("load:" + this.abe.getClass().getSimpleName());
                    try {
                        this.abe.lr();
                        ah.pV();
                    } catch (Throwable th) {
                        ah.pV();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.abh = null;
                    Thread.interrupted();
                }
                if (this.cw) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e2) {
                if (this.cw) {
                    return;
                }
                obtainMessage(2, e2).sendToTarget();
            } catch (Exception e3) {
                if (this.cw) {
                    return;
                }
                com.applovin.exoplayer2.l.q.c("LoadTask", "Unexpected exception loading stream", e3);
                obtainMessage(2, new g(e3)).sendToTarget();
            } catch (OutOfMemoryError e4) {
                if (this.cw) {
                    return;
                }
                com.applovin.exoplayer2.l.q.c("LoadTask", "OutOfMemory error loading stream", e4);
                obtainMessage(2, new g(e4)).sendToTarget();
            } catch (Error e5) {
                if (!this.cw) {
                    com.applovin.exoplayer2.l.q.c("LoadTask", "Unexpected error loading stream", e5);
                    obtainMessage(3, e5).sendToTarget();
                }
                throw e5;
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long oE;
            if (this.cw) {
                return;
            }
            if (message.what == 0) {
                oD();
                return;
            }
            if (message.what == 3) {
                throw ((Error) message.obj);
            }
            finish();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.sC;
            a aVar = (a) com.applovin.exoplayer2.l.a.checkNotNull(this.abf);
            if (this.abi) {
                aVar.a(this.abe, elapsedRealtime, j2, false);
                return;
            }
            int i2 = message.what;
            if (i2 == 1) {
                try {
                    aVar.a(this.abe, elapsedRealtime, j2);
                    return;
                } catch (RuntimeException e2) {
                    com.applovin.exoplayer2.l.q.c("LoadTask", "Unexpected exception handling load completed", e2);
                    w.this.abb = new g(e2);
                    return;
                }
            }
            if (i2 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.abg = iOException;
            int i3 = this.sE + 1;
            this.sE = i3;
            b a2 = aVar.a(this.abe, elapsedRealtime, j2, iOException, i3);
            if (a2.bs != 3) {
                if (a2.bs != 2) {
                    if (a2.bs == 1) {
                        this.sE = 1;
                    }
                    if (a2.abc != C.TIME_UNSET) {
                        oE = a2.abc;
                    } else {
                        oE = oE();
                    }
                    bn(oE);
                    return;
                }
                return;
            }
            w.this.abb = this.abg;
        }

        private void oD() {
            this.abg = null;
            w.this.aaZ.execute((Runnable) com.applovin.exoplayer2.l.a.checkNotNull(w.this.aba));
        }

        private void finish() {
            w.this.aba = null;
        }

        private long oE() {
            return Math.min((this.sE - 1) * 1000, 5000);
        }
    }

    private static final class f implements Runnable {
        private final e abk;

        public f(e eVar) {
            this.abk = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.abk.ld();
        }
    }
}
