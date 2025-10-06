package com.applovin.exoplayer2.p064m;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.m.m */
/* loaded from: classes.dex */
public final class C1441m {

    /* renamed from: GL */
    private boolean f5148GL;

    /* renamed from: Hm */
    private Surface f5149Hm;

    /* renamed from: TU */
    private float f5150TU;
    private final C1433e aeN = new C1433e();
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
    /* renamed from: com.applovin.exoplayer2.m.m$b */
    interface b {

        /* renamed from: com.applovin.exoplayer2.m.m$b$a */
        public interface a {
            void onDefaultDisplayChanged(Display display);
        }

        /* renamed from: a */
        void mo6250a(a aVar);

        /* renamed from: qB */
        void mo6251qB();
    }

    public C1441m(Context context) {
        b m6237r = m6237r(context);
        this.aeO = m6237r;
        this.aeP = m6237r != null ? e.m6255qD() : null;
        this.aeU = C7963C.TIME_UNSET;
        this.aeV = C7963C.TIME_UNSET;
        this.aeQ = -1.0f;
        this.f5150TU = 1.0f;
        this.aeT = 0;
    }

    /* renamed from: fS */
    public void m6244fS(int i2) {
        if (this.aeT == i2) {
            return;
        }
        this.aeT = i2;
        m6232at(true);
    }

    /* renamed from: qw */
    public void m6245qw() {
        if (this.aeO != null) {
            ((e) C1383a.checkNotNull(this.aeP)).m6259qE();
            this.aeO.mo6250a(new b.a() { // from class: com.applovin.exoplayer2.m.m$$ExternalSyntheticLambda0
                @Override // com.applovin.exoplayer2.p064m.C1441m.b.a
                public final void onDefaultDisplayChanged(Display display) {
                    C1441m.this.m6231a(display);
                }
            });
        }
    }

    /* renamed from: aa */
    public void m6238aa() {
        this.f5148GL = true;
        m6235qy();
        m6232at(false);
    }

    /* renamed from: c */
    public void m6243c(Surface surface) {
        if (surface instanceof C1432d) {
            surface = null;
        }
        if (this.f5149Hm == surface) {
            return;
        }
        m6234qA();
        this.f5149Hm = surface;
        m6232at(true);
    }

    /* renamed from: qx */
    public void m6246qx() {
        m6235qy();
    }

    /* renamed from: v */
    public void m6247v(float f2) {
        this.f5150TU = f2;
        m6235qy();
        m6232at(false);
    }

    /* renamed from: y */
    public void m6248y(float f2) {
        this.aeQ = f2;
        this.aeN.m6173Y();
        m6236qz();
    }

    /* renamed from: bw */
    public void m6242bw(long j2) {
        long j3 = this.aeX;
        if (j3 != -1) {
            this.aeZ = j3;
            this.afa = this.aeY;
        }
        this.aeW++;
        this.aeN.m6174bw(j2 * 1000);
        m6236qz();
    }

    /* renamed from: ab */
    public void m6239ab() {
        this.f5148GL = false;
        m6234qA();
    }

    /* renamed from: ac */
    public void m6240ac() {
        b bVar = this.aeO;
        if (bVar != null) {
            bVar.mo6251qB();
            ((e) C1383a.checkNotNull(this.aeP)).m6260qF();
        }
    }

    /* renamed from: bD */
    public long m6241bD(long j2) {
        long j3;
        e eVar;
        if (this.aeZ != -1 && this.aeN.m6175qd()) {
            long m6178qg = this.afa + ((long) ((this.aeN.m6178qg() * (this.aeW - this.aeZ)) / this.f5150TU));
            if (!m6230D(j2, m6178qg)) {
                m6235qy();
            } else {
                j3 = m6178qg;
                this.aeX = this.aeW;
                this.aeY = j3;
                eVar = this.aeP;
                if (eVar != null || this.aeU == C7963C.TIME_UNSET) {
                    return j3;
                }
                long j4 = eVar.afe;
                return j4 == C7963C.TIME_UNSET ? j3 : m6233f(j3, j4, this.aeU) - this.aeV;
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

    /* renamed from: qy */
    private void m6235qy() {
        this.aeW = 0L;
        this.aeZ = -1L;
        this.aeX = -1L;
    }

    /* renamed from: D */
    private static boolean m6230D(long j2, long j3) {
        return Math.abs(j2 - j3) <= 20000000;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        if (java.lang.Math.abs(r0 - r8.aeR) >= (r8.aeN.m6175qd() && (r8.aeN.m6177qf() > 5000000000L ? 1 : (r8.aeN.m6177qf() == 5000000000L ? 0 : -1)) >= 0 ? 0.02f : 1.0f)) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
    
        if (r8.aeN.m6176qe() >= 30) goto L35;
     */
    /* renamed from: qz */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m6236qz() {
        /*
            r8 = this;
            int r0 = com.applovin.exoplayer2.p063l.C1392ai.acV
            r1 = 30
            if (r0 < r1) goto L73
            android.view.Surface r0 = r8.f5149Hm
            if (r0 != 0) goto Lc
            goto L73
        Lc:
            com.applovin.exoplayer2.m.e r0 = r8.aeN
            boolean r0 = r0.m6175qd()
            if (r0 == 0) goto L1b
            com.applovin.exoplayer2.m.e r0 = r8.aeN
            float r0 = r0.m6179qh()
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
            boolean r1 = r1.m6175qd()
            if (r1 == 0) goto L49
            com.applovin.exoplayer2.m.e r1 = r8.aeN
            long r1 = r1.m6177qf()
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
            int r2 = r2.m6176qe()
            if (r2 < r1) goto L5f
        L6c:
            if (r5 == 0) goto L73
            r8.aeR = r0
            r8.m6232at(r4)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p064m.C1441m.m6236qz():void");
    }

    /* renamed from: at */
    private void m6232at(boolean z) {
        Surface surface;
        float f2;
        if (C1392ai.acV < 30 || (surface = this.f5149Hm) == null || this.aeT == Integer.MIN_VALUE) {
            return;
        }
        if (this.f5148GL) {
            float f3 = this.aeR;
            if (f3 != -1.0f) {
                f2 = f3 * this.f5150TU;
                if (z && this.aeS == f2) {
                    return;
                }
                this.aeS = f2;
                a.m6249a(surface, f2);
            }
        }
        f2 = 0.0f;
        if (z) {
        }
        this.aeS = f2;
        a.m6249a(surface, f2);
    }

    /* renamed from: qA */
    private void m6234qA() {
        Surface surface;
        if (C1392ai.acV < 30 || (surface = this.f5149Hm) == null || this.aeT == Integer.MIN_VALUE || this.aeS == 0.0f) {
            return;
        }
        this.aeS = 0.0f;
        a.m6249a(surface, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6231a(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            this.aeU = refreshRate;
            this.aeV = (refreshRate * 80) / 100;
        } else {
            C1409q.m6001h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.aeU = C7963C.TIME_UNSET;
            this.aeV = C7963C.TIME_UNSET;
        }
    }

    /* renamed from: f */
    private static long m6233f(long j2, long j3, long j4) {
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

    /* renamed from: r */
    private static b m6237r(Context context) {
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        b m6254s = C1392ai.acV >= 17 ? d.m6254s(applicationContext) : null;
        return m6254s == null ? c.m6252s(applicationContext) : m6254s;
    }

    /* renamed from: com.applovin.exoplayer2.m.m$a */
    private static final class a {
        /* renamed from: a */
        public static void m6249a(Surface surface, float f2) {
            try {
                surface.setFrameRate(f2, f2 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e2) {
                C1409q.m5997c("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e2);
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.m.m$c */
    private static final class c implements b {
        private final WindowManager afb;

        @Override // com.applovin.exoplayer2.p064m.C1441m.b
        /* renamed from: qB */
        public void mo6251qB() {
        }

        /* renamed from: s */
        public static b m6252s(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new c(windowManager);
            }
            return null;
        }

        private c(WindowManager windowManager) {
            this.afb = windowManager;
        }

        @Override // com.applovin.exoplayer2.p064m.C1441m.b
        /* renamed from: a */
        public void mo6250a(b.a aVar) {
            aVar.onDefaultDisplayChanged(this.afb.getDefaultDisplay());
        }
    }

    /* renamed from: com.applovin.exoplayer2.m.m$d */
    private static final class d implements DisplayManager.DisplayListener, b {
        private final DisplayManager afc;
        private b.a afd;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i2) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i2) {
        }

        /* renamed from: s */
        public static b m6254s(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService(C7198a.h.f17589d);
            if (displayManager != null) {
                return new d(displayManager);
            }
            return null;
        }

        private d(DisplayManager displayManager) {
            this.afc = displayManager;
        }

        @Override // com.applovin.exoplayer2.p064m.C1441m.b
        /* renamed from: a */
        public void mo6250a(b.a aVar) {
            this.afd = aVar;
            this.afc.registerDisplayListener(this, C1392ai.m5918pX());
            aVar.onDefaultDisplayChanged(m6253qC());
        }

        @Override // com.applovin.exoplayer2.p064m.C1441m.b
        /* renamed from: qB */
        public void mo6251qB() {
            this.afc.unregisterDisplayListener(this);
            this.afd = null;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i2) {
            b.a aVar = this.afd;
            if (aVar == null || i2 != 0) {
                return;
            }
            aVar.onDefaultDisplayChanged(m6253qC());
        }

        /* renamed from: qC */
        private Display m6253qC() {
            return this.afc.getDisplay(0);
        }
    }

    /* renamed from: com.applovin.exoplayer2.m.m$e */
    private static final class e implements Handler.Callback, Choreographer.FrameCallback {
        private static final e aff = new e();
        public volatile long afe = C7963C.TIME_UNSET;
        private final HandlerThread afg;
        private Choreographer afh;
        private int afi;

        /* renamed from: jS */
        private final Handler f5151jS;

        /* renamed from: qD */
        public static e m6255qD() {
            return aff;
        }

        private e() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.afg = handlerThread;
            handlerThread.start();
            Handler m5881b = C1392ai.m5881b(handlerThread.getLooper(), this);
            this.f5151jS = m5881b;
            m5881b.sendEmptyMessage(0);
        }

        /* renamed from: qE */
        public void m6259qE() {
            this.f5151jS.sendEmptyMessage(1);
        }

        /* renamed from: qF */
        public void m6260qF() {
            this.f5151jS.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j2) {
            this.afe = j2;
            ((Choreographer) C1383a.checkNotNull(this.afh)).postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 0) {
                m6256qG();
                return true;
            }
            if (i2 == 1) {
                m6257qH();
                return true;
            }
            if (i2 != 2) {
                return false;
            }
            m6258qI();
            return true;
        }

        /* renamed from: qG */
        private void m6256qG() {
            this.afh = Choreographer.getInstance();
        }

        /* renamed from: qH */
        private void m6257qH() {
            int i2 = this.afi + 1;
            this.afi = i2;
            if (i2 == 1) {
                ((Choreographer) C1383a.checkNotNull(this.afh)).postFrameCallback(this);
            }
        }

        /* renamed from: qI */
        private void m6258qI() {
            int i2 = this.afi - 1;
            this.afi = i2;
            if (i2 == 0) {
                ((Choreographer) C1383a.checkNotNull(this.afh)).removeFrameCallback(this);
                this.afe = C7963C.TIME_UNSET;
            }
        }
    }
}
