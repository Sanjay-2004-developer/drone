package com.applovin.exoplayer2;

import android.os.Looper;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.InterfaceC1396d;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.concurrent.TimeoutException;

/* renamed from: com.applovin.exoplayer2.ao */
/* loaded from: classes.dex */
public final class C0897ao {

    /* renamed from: bR */
    private final InterfaceC1396d f1821bR;

    /* renamed from: bs */
    private int f1822bs;

    /* renamed from: cN */
    private int f1823cN;

    /* renamed from: ci */
    private final AbstractC0935ba f1824ci;

    /* renamed from: gR */
    private final b f1826gR;

    /* renamed from: gS */
    private final a f1827gS;

    /* renamed from: gT */
    private Object f1828gT;

    /* renamed from: gU */
    private Looper f1829gU;

    /* renamed from: gW */
    private boolean f1831gW;

    /* renamed from: gX */
    private boolean f1832gX;

    /* renamed from: gY */
    private boolean f1833gY;

    /* renamed from: gZ */
    private boolean f1834gZ;

    /* renamed from: dX */
    private long f1825dX = C7963C.TIME_UNSET;

    /* renamed from: gV */
    private boolean f1830gV = true;

    /* renamed from: com.applovin.exoplayer2.ao$a */
    public interface a {
        /* renamed from: a */
        void mo2745a(C0897ao c0897ao);
    }

    /* renamed from: com.applovin.exoplayer2.ao$b */
    public interface b {
        /* renamed from: a */
        void mo2746a(int i2, Object obj) throws C1446p;
    }

    public C0897ao(a aVar, b bVar, AbstractC0935ba abstractC0935ba, int i2, InterfaceC1396d interfaceC1396d, Looper looper) {
        this.f1827gS = aVar;
        this.f1826gR = bVar;
        this.f1824ci = abstractC0935ba;
        this.f1829gU = looper;
        this.f1821bR = interfaceC1396d;
        this.f1823cN = i2;
    }

    /* renamed from: bf */
    public AbstractC0935ba m2733bf() {
        return this.f1824ci;
    }

    /* renamed from: cF */
    public b m2734cF() {
        return this.f1826gR;
    }

    /* renamed from: ad */
    public C0897ao m2732ad(int i2) {
        C1383a.checkState(!this.f1831gW);
        this.f1822bs = i2;
        return this;
    }

    /* renamed from: cG */
    public int m2735cG() {
        return this.f1822bs;
    }

    /* renamed from: h */
    public C0897ao m2743h(Object obj) {
        C1383a.checkState(!this.f1831gW);
        this.f1828gT = obj;
        return this;
    }

    /* renamed from: cH */
    public Object m2736cH() {
        return this.f1828gT;
    }

    /* renamed from: cI */
    public Looper m2737cI() {
        return this.f1829gU;
    }

    /* renamed from: cJ */
    public long m2738cJ() {
        return this.f1825dX;
    }

    /* renamed from: cK */
    public int m2739cK() {
        return this.f1823cN;
    }

    /* renamed from: cL */
    public boolean m2740cL() {
        return this.f1830gV;
    }

    /* renamed from: cM */
    public C0897ao m2741cM() {
        C1383a.checkState(!this.f1831gW);
        if (this.f1825dX == C7963C.TIME_UNSET) {
            C1383a.checkArgument(this.f1830gV);
        }
        this.f1831gW = true;
        this.f1827gS.mo2745a(this);
        return this;
    }

    /* renamed from: cN */
    public synchronized boolean m2742cN() {
        return this.f1834gZ;
    }

    /* renamed from: B */
    public synchronized void m2731B(boolean z) {
        this.f1832gX = z | this.f1832gX;
        this.f1833gY = true;
        notifyAll();
    }

    /* renamed from: y */
    public synchronized boolean m2744y(long j2) throws InterruptedException, TimeoutException {
        boolean z;
        C1383a.checkState(this.f1831gW);
        C1383a.checkState(this.f1829gU.getThread() != Thread.currentThread());
        long mo5803oK = this.f1821bR.mo5803oK() + j2;
        while (true) {
            z = this.f1833gY;
            if (z || j2 <= 0) {
                break;
            }
            this.f1821bR.mo5805oM();
            wait(j2);
            j2 = mo5803oK - this.f1821bR.mo5803oK();
        }
        if (!z) {
            throw new TimeoutException("Message delivery timed out.");
        }
        return this.f1832gX;
    }
}
