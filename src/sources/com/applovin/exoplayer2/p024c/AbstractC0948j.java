package com.applovin.exoplayer2.p024c;

import com.applovin.exoplayer2.p024c.AbstractC0947i;
import com.applovin.exoplayer2.p024c.C0944f;
import com.applovin.exoplayer2.p024c.C0945g;
import com.applovin.exoplayer2.p063l.C1383a;
import java.util.ArrayDeque;

/* renamed from: com.applovin.exoplayer2.c.j */
/* loaded from: classes.dex */
public abstract class AbstractC0948j<I extends C0945g, O extends AbstractC0947i, E extends C0944f> implements InterfaceC0942d<I, O, E> {

    /* renamed from: cw */
    private boolean f2316cw;

    /* renamed from: rA */
    private int f2317rA;

    /* renamed from: rS */
    private final Thread f2318rS;

    /* renamed from: rT */
    private final Object f2319rT = new Object();

    /* renamed from: rU */
    private final ArrayDeque<I> f2320rU = new ArrayDeque<>();

    /* renamed from: rV */
    private final ArrayDeque<O> f2321rV = new ArrayDeque<>();

    /* renamed from: rW */
    private final I[] f2322rW;

    /* renamed from: rX */
    private final O[] f2323rX;

    /* renamed from: rY */
    private int f2324rY;

    /* renamed from: rZ */
    private int f2325rZ;

    /* renamed from: sa */
    private I f2326sa;

    /* renamed from: sb */
    private E f2327sb;

    /* renamed from: sc */
    private boolean f2328sc;

    /* renamed from: a */
    protected abstract E mo3289a(I i2, O o2, boolean z);

    /* renamed from: a */
    protected abstract E mo3290a(Throwable th);

    /* renamed from: ho */
    protected abstract I mo3295ho();

    /* renamed from: hp */
    protected abstract O mo3296hp();

    protected AbstractC0948j(I[] iArr, O[] oArr) {
        this.f2322rW = iArr;
        this.f2324rY = iArr.length;
        for (int i2 = 0; i2 < this.f2324rY; i2++) {
            this.f2322rW[i2] = mo3295ho();
        }
        this.f2323rX = oArr;
        this.f2325rZ = oArr.length;
        for (int i3 = 0; i3 < this.f2325rZ; i3++) {
            this.f2323rX[i3] = mo3296hp();
        }
        Thread thread = new Thread("ExoPlayer:SimpleDecoder") { // from class: com.applovin.exoplayer2.c.j.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                AbstractC0948j.this.run();
            }
        };
        this.f2318rS = thread;
        thread.start();
    }

    /* renamed from: bA */
    protected final void m3292bA(int i2) {
        C1383a.checkState(this.f2324rY == this.f2322rW.length);
        for (I i3 : this.f2322rW) {
            i3.m3279by(i2);
        }
    }

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: hi, reason: merged with bridge method [inline-methods] */
    public final I mo3271hc() throws C0944f {
        I i2;
        synchronized (this.f2319rT) {
            m3285hk();
            C1383a.checkState(this.f2326sa == null);
            int i3 = this.f2324rY;
            if (i3 == 0) {
                i2 = null;
            } else {
                I[] iArr = this.f2322rW;
                int i4 = i3 - 1;
                this.f2324rY = i4;
                i2 = iArr[i4];
            }
            this.f2326sa = i2;
        }
        return i2;
    }

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void mo3269D(I i2) throws C0944f {
        synchronized (this.f2319rT) {
            m3285hk();
            C1383a.checkArgument(i2 == this.f2326sa);
            this.f2320rU.addLast(i2);
            m3286hl();
            this.f2326sa = null;
        }
    }

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: hj, reason: merged with bridge method [inline-methods] */
    public final O mo3272hd() throws C0944f {
        synchronized (this.f2319rT) {
            m3285hk();
            if (this.f2321rV.isEmpty()) {
                return null;
            }
            return this.f2321rV.removeFirst();
        }
    }

    protected void releaseOutputBuffer(O o2) {
        synchronized (this.f2319rT) {
            m3282a((AbstractC0948j<I, O, E>) o2);
            m3286hl();
        }
    }

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: dI */
    public final void mo3270dI() {
        synchronized (this.f2319rT) {
            this.f2328sc = true;
            this.f2317rA = 0;
            I i2 = this.f2326sa;
            if (i2 != null) {
                m3284c(i2);
                this.f2326sa = null;
            }
            while (!this.f2320rU.isEmpty()) {
                m3284c(this.f2320rU.removeFirst());
            }
            while (!this.f2321rV.isEmpty()) {
                this.f2321rV.removeFirst().release();
            }
        }
    }

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    public void release() {
        synchronized (this.f2319rT) {
            this.f2316cw = true;
            this.f2319rT.notify();
        }
        try {
            this.f2318rS.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: hk */
    private void m3285hk() throws C0944f {
        E e2 = this.f2327sb;
        if (e2 != null) {
            throw e2;
        }
    }

    /* renamed from: hl */
    private void m3286hl() {
        if (m3288hn()) {
            this.f2319rT.notify();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void run() {
        do {
            try {
            } catch (InterruptedException e2) {
                throw new IllegalStateException(e2);
            }
        } while (m3287hm());
    }

    /* renamed from: hm */
    private boolean m3287hm() throws InterruptedException {
        E mo3290a;
        synchronized (this.f2319rT) {
            while (!this.f2316cw && !m3288hn()) {
                this.f2319rT.wait();
            }
            if (this.f2316cw) {
                return false;
            }
            I removeFirst = this.f2320rU.removeFirst();
            O[] oArr = this.f2323rX;
            int i2 = this.f2325rZ - 1;
            this.f2325rZ = i2;
            O o2 = oArr[i2];
            boolean z = this.f2328sc;
            this.f2328sc = false;
            if (removeFirst.m3261gY()) {
                o2.m3257bt(4);
            } else {
                if (removeFirst.m3260gX()) {
                    o2.m3257bt(Integer.MIN_VALUE);
                }
                try {
                    mo3290a = mo3289a(removeFirst, o2, z);
                } catch (OutOfMemoryError e2) {
                    mo3290a = mo3290a(e2);
                } catch (RuntimeException e3) {
                    mo3290a = mo3290a(e3);
                }
                if (mo3290a != null) {
                    synchronized (this.f2319rT) {
                        this.f2327sb = mo3290a;
                    }
                    return false;
                }
            }
            synchronized (this.f2319rT) {
                if (this.f2328sc) {
                    o2.release();
                } else if (o2.m3260gX()) {
                    this.f2317rA++;
                    o2.release();
                } else {
                    o2.f2314rA = this.f2317rA;
                    this.f2317rA = 0;
                    this.f2321rV.addLast(o2);
                }
                m3284c(removeFirst);
            }
            return true;
        }
    }

    /* renamed from: hn */
    private boolean m3288hn() {
        return !this.f2320rU.isEmpty() && this.f2325rZ > 0;
    }

    /* renamed from: c */
    private void m3284c(I i2) {
        i2.clear();
        I[] iArr = this.f2322rW;
        int i3 = this.f2324rY;
        this.f2324rY = i3 + 1;
        iArr[i3] = i2;
    }

    /* renamed from: a */
    private void m3282a(O o2) {
        o2.clear();
        O[] oArr = this.f2323rX;
        int i2 = this.f2325rZ;
        this.f2325rZ = i2 + 1;
        oArr[i2] = o2;
    }
}
