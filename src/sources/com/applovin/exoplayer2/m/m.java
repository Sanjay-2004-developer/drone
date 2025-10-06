package com.applovin.exoplayer2.m;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
public final class m {
    private boolean GL;
    private Surface Hm;
    private float TU;
    private final com.applovin.exoplayer2.m.e aeN = new com.applovin.exoplayer2.m.e();
    private final b aeO;
    private final e aeP;
    private float aeQ;
    private float aeR;
    private float aeS;
    private int aeT;
    private long aeU;
    private long aeV;
    private long aeW;
    private long aeX;
    private long aeY;
    private long aeZ;
    private long afa;

    /* JADX INFO: Access modifiers changed from: private */
    interface b {

        public interface a {
            void onDefaultDisplayChanged(Display display);
        }

        void a(a aVar);

        void qB();
    }

    public m(Context context) {
        b r2 = r(context);
        this.aeO = r2;
        this.aeP = r2 != null ? e.qD() : null;
        this.aeU = C.TIME_UNSET;
        this.aeV = C.TIME_UNSET;
        this.aeQ = -1.0f;
        this.TU = 1.0f;
        this.aeT = 0;
    }

    public void fS(int i2) {
        if (this.aeT == i2) {
            return;
        }
        this.aeT = i2;
        at(true);
    }

    public void qw() {
        if (this.aeO != null) {
            ((e) com.applovin.exoplayer2.l.a.checkNotNull(this.aeP)).qE();
            this.aeO.a(new b.a() { // from class: com.applovin.exoplayer2.m.m$$ExternalSyntheticLambda0
                @Override // com.applovin.exoplayer2.m.m.b.a
                public final void onDefaultDisplayChanged(Display display) {
                    m.this.a(display);
                }
            });
        }
    }

    public void aa() {
        this.GL = true;
        qy();
        at(false);
    }

    public void c(Surface surface) {
        if (surface instanceof com.applovin.exoplayer2.m.d) {
            surface = null;
        }
        if (this.Hm == surface) {
            return;
        }
        qA();
        this.Hm = surface;
        at(true);
    }

    public void qx() {
        qy();
    }

    public void v(float f2) {
        this.TU = f2;
        qy();
        at(false);
    }

    public void y(float f2) {
        this.aeQ = f2;
        this.aeN.Y();
        qz();
    }

    public void bw(long j2) {
        long j3 = this.aeX;
        if (j3 != -1) {
            this.aeZ = j3;
            this.afa = this.aeY;
        }
        this.aeW++;
        this.aeN.bw(j2 * 1000);
        qz();
    }

    public void ab() {
        this.GL = false;
        qA();
    }

    public void ac() {
        b bVar = this.aeO;
        if (bVar != null) {
            bVar.qB();
            ((e) com.applovin.exoplayer2.l.a.checkNotNull(this.aeP)).qF();
        }
    }

    public long bD(long j2) {
        long j3;
        e eVar;
        if (this.aeZ != -1 && this.aeN.qd()) {
            long qg = this.afa + ((long) ((this.aeN.qg() * (this.aeW - this.aeZ)) / this.TU));
            if (!D(j2, qg)) {
                qy();
            } else {
                j3 = qg;
                this.aeX = this.aeW;
                this.aeY = j3;
                eVar = this.aeP;
                if (eVar != null || this.aeU == C.TIME_UNSET) {
                    return j3;
                }
                long j4 = eVar.afe;
                return j4 == C.TIME_UNSET ? j3 : f(j3, j4, this.aeU) - this.aeV;
            }
        }
        j3 = j2;
        this.aeX = this.aeW;
        this.aeY = j3;
        eVar = this.aeP;
        if (eVar != null) {
        }
        return j3;
    }

    private void qy() {
        this.aeW = 0L;
        this.aeZ = -1L;
        this.aeX = -1L;
    }

    private static boolean D(long j2, long j3) {
        return Math.abs(j2 - j3) <= 20000000;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        if (java.lang.Math.abs(r0 - r8.aeR) >= (r8.aeN.qd() && (r8.aeN.qf() > 5000000000L ? 1 : (r8.aeN.qf() == 5000000000L ? 0 : -1)) >= 0 ? 0.02f : 1.0f)) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
    
        if (r8.aeN.qe() >= 30) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void qz() {
        /*
            r8 = this;
            int r0 = com.applovin.exoplayer2.l.ai.acV
            r1 = 30
            if (r0 < r1) goto L73
            android.view.Surface r0 = r8.Hm
            if (r0 != 0) goto Lc
            goto L73
        Lc:
            com.applovin.exoplayer2.m.e r0 = r8.aeN
            boolean r0 = r0.qd()
            if (r0 == 0) goto L1b
            com.applovin.exoplayer2.m.e r0 = r8.aeN
            float r0 = r0.qh()
            goto L1d
        L1b:
            float r0 = r8.aeQ
        L1d:
            float r2 = r8.aeR
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 != 0) goto L24
            return
        L24:
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r4 = 0
            r5 = 1
            int r6 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r6 == 0) goto L61
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 == 0) goto L61
            com.applovin.exoplayer2.m.e r1 = r8.aeN
            boolean r1 = r1.qd()
            if (r1 == 0) goto L49
            com.applovin.exoplayer2.m.e r1 = r8.aeN
            long r1 = r1.qf()
            r6 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 < 0) goto L49
            r1 = 1
            goto L4a
        L49:
            r1 = 0
        L4a:
            if (r1 == 0) goto L50
            r1 = 1017370378(0x3ca3d70a, float:0.02)
            goto L52
        L50:
            r1 = 1065353216(0x3f800000, float:1.0)
        L52:
            float r2 = r8.aeR
            float r2 = r0 - r2
            float r2 = java.lang.Math.abs(r2)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 < 0) goto L5f
            goto L6c
        L5f:
            r5 = 0
            goto L6c
        L61:
            if (r6 == 0) goto L64
            goto L6c
        L64:
            com.applovin.exoplayer2.m.e r2 = r8.aeN
            int r2 = r2.qe()
            if (r2 < r1) goto L5f
        L6c:
            if (r5 == 0) goto L73
            r8.aeR = r0
            r8.at(r4)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.m.m.qz():void");
    }

    private void at(boolean z) {
        Surface surface;
        float f2;
        if (ai.acV < 30 || (surface = this.Hm) == null || this.aeT == Integer.MIN_VALUE) {
            return;
        }
        if (this.GL) {
            float f3 = this.aeR;
            if (f3 != -1.0f) {
                f2 = f3 * this.TU;
                if (z && this.aeS == f2) {
                    return;
                }
                this.aeS = f2;
                a.a(surface, f2);
            }
        }
        f2 = 0.0f;
        if (z) {
        }
        this.aeS = f2;
        a.a(surface, f2);
    }

    private void qA() {
        Surface surface;
        if (ai.acV < 30 || (surface = this.Hm) == null || this.aeT == Integer.MIN_VALUE || this.aeS == 0.0f) {
            return;
        }
        this.aeS = 0.0f;
        a.a(surface, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            this.aeU = refreshRate;
            this.aeV = (refreshRate * 80) / 100;
        } else {
            q.h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.aeU = C.TIME_UNSET;
            this.aeV = C.TIME_UNSET;
        }
    }

    private static long f(long j2, long j3, long j4) {
        long j5;
        long j6 = j3 + (((j2 - j3) / j4) * j4);
        if (j2 <= j6) {
            j5 = j6 - j4;
        } else {
            j6 = j4 + j6;
            j5 = j6;
        }
        return j6 - j2 < j2 - j5 ? j6 : j5;
    }

    private static b r(Context context) {
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        b s2 = ai.acV >= 17 ? d.s(applicationContext) : null;
        return s2 == null ? c.s(applicationContext) : s2;
    }

    private static final class a {
        public static void a(Surface surface, float f2) {
            try {
                surface.setFrameRate(f2, f2 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e2) {
                q.c("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e2);
            }
        }
    }

    private static final class c implements b {
        private final WindowManager afb;

        @Override // com.applovin.exoplayer2.m.m.b
        public void qB() {
        }

        public static b s(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new c(windowManager);
            }
            return null;
        }

        private c(WindowManager windowManager) {
            this.afb = windowManager;
        }

        @Override // com.applovin.exoplayer2.m.m.b
        public void a(b.a aVar) {
            aVar.onDefaultDisplayChanged(this.afb.getDefaultDisplay());
        }
    }

    private static final class d implements DisplayManager.DisplayListener, b {
        private final DisplayManager afc;
        private b.a afd;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i2) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i2) {
        }

        public static b s(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService(a.h.f11156d);
            if (displayManager != null) {
                return new d(displayManager);
            }
            return null;
        }

        private d(DisplayManager displayManager) {
            this.afc = displayManager;
        }

        @Override // com.applovin.exoplayer2.m.m.b
        public void a(b.a aVar) {
            this.afd = aVar;
            this.afc.registerDisplayListener(this, ai.pX());
            aVar.onDefaultDisplayChanged(qC());
        }

        @Override // com.applovin.exoplayer2.m.m.b
        public void qB() {
            this.afc.unregisterDisplayListener(this);
            this.afd = null;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i2) {
            b.a aVar = this.afd;
            if (aVar == null || i2 != 0) {
                return;
            }
            aVar.onDefaultDisplayChanged(qC());
        }

        private Display qC() {
            return this.afc.getDisplay(0);
        }
    }

    private static final class e implements Handler.Callback, Choreographer.FrameCallback {
        private static final e aff = new e();
        public volatile long afe = C.TIME_UNSET;
        private final HandlerThread afg;
        private Choreographer afh;
        private int afi;
        private final Handler jS;

        public static e qD() {
            return aff;
        }

        private e() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.afg = handlerThread;
            handlerThread.start();
            Handler b2 = ai.b(handlerThread.getLooper(), this);
            this.jS = b2;
            b2.sendEmptyMessage(0);
        }

        public void qE() {
            this.jS.sendEmptyMessage(1);
        }

        public void qF() {
            this.jS.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j2) {
            this.afe = j2;
            ((Choreographer) com.applovin.exoplayer2.l.a.checkNotNull(this.afh)).postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 0) {
                qG();
                return true;
            }
            if (i2 == 1) {
                qH();
                return true;
            }
            if (i2 != 2) {
                return false;
            }
            qI();
            return true;
        }

        private void qG() {
            this.afh = Choreographer.getInstance();
        }

        private void qH() {
            int i2 = this.afi + 1;
            this.afi = i2;
            if (i2 == 1) {
                ((Choreographer) com.applovin.exoplayer2.l.a.checkNotNull(this.afh)).postFrameCallback(this);
            }
        }

        private void qI() {
            int i2 = this.afi - 1;
            this.afi = i2;
            if (i2 == 0) {
                ((Choreographer) com.applovin.exoplayer2.l.a.checkNotNull(this.afh)).removeFrameCallback(this);
                this.afe = C.TIME_UNSET;
            }
        }
    }
}
