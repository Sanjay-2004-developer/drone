package com.applovin.exoplayer2.c;

import com.applovin.exoplayer2.c.f;
import com.applovin.exoplayer2.c.g;
import com.applovin.exoplayer2.c.i;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public abstract class j<I extends g, O extends i, E extends f> implements d<I, O, E> {
    private boolean cw;
    private int rA;
    private final Thread rS;
    private final Object rT = new Object();
    private final ArrayDeque<I> rU = new ArrayDeque<>();
    private final ArrayDeque<O> rV = new ArrayDeque<>();
    private final I[] rW;
    private final O[] rX;
    private int rY;
    private int rZ;
    private I sa;
    private E sb;
    private boolean sc;

    protected abstract E a(I i2, O o2, boolean z);

    protected abstract E a(Throwable th);

    protected abstract I ho();

    protected abstract O hp();

    protected j(I[] iArr, O[] oArr) {
        this.rW = iArr;
        this.rY = iArr.length;
        for (int i2 = 0; i2 < this.rY; i2++) {
            this.rW[i2] = ho();
        }
        this.rX = oArr;
        this.rZ = oArr.length;
        for (int i3 = 0; i3 < this.rZ; i3++) {
            this.rX[i3] = hp();
        }
        Thread thread = new Thread("ExoPlayer:SimpleDecoder") { // from class: com.applovin.exoplayer2.c.j.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                j.this.run();
            }
        };
        this.rS = thread;
        thread.start();
    }

    protected final void bA(int i2) {
        com.applovin.exoplayer2.l.a.checkState(this.rY == this.rW.length);
        for (I i3 : this.rW) {
            i3.by(i2);
        }
    }

    @Override // com.applovin.exoplayer2.c.d
    /* renamed from: hi, reason: merged with bridge method [inline-methods] */
    public final I hc() throws f {
        I i2;
        synchronized (this.rT) {
            hk();
            com.applovin.exoplayer2.l.a.checkState(this.sa == null);
            int i3 = this.rY;
            if (i3 == 0) {
                i2 = null;
            } else {
                I[] iArr = this.rW;
                int i4 = i3 - 1;
                this.rY = i4;
                i2 = iArr[i4];
            }
            this.sa = i2;
        }
        return i2;
    }

    @Override // com.applovin.exoplayer2.c.d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void D(I i2) throws f {
        synchronized (this.rT) {
            hk();
            com.applovin.exoplayer2.l.a.checkArgument(i2 == this.sa);
            this.rU.addLast(i2);
            hl();
            this.sa = null;
        }
    }

    @Override // com.applovin.exoplayer2.c.d
    /* renamed from: hj, reason: merged with bridge method [inline-methods] */
    public final O hd() throws f {
        synchronized (this.rT) {
            hk();
            if (this.rV.isEmpty()) {
                return null;
            }
            return this.rV.removeFirst();
        }
    }

    protected void releaseOutputBuffer(O o2) {
        synchronized (this.rT) {
            a((j<I, O, E>) o2);
            hl();
        }
    }

    @Override // com.applovin.exoplayer2.c.d
    public final void dI() {
        synchronized (this.rT) {
            this.sc = true;
            this.rA = 0;
            I i2 = this.sa;
            if (i2 != null) {
                c(i2);
                this.sa = null;
            }
            while (!this.rU.isEmpty()) {
                c(this.rU.removeFirst());
            }
            while (!this.rV.isEmpty()) {
                this.rV.removeFirst().release();
            }
        }
    }

    @Override // com.applovin.exoplayer2.c.d
    public void release() {
        synchronized (this.rT) {
            this.cw = true;
            this.rT.notify();
        }
        try {
            this.rS.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    private void hk() throws f {
        E e2 = this.sb;
        if (e2 != null) {
            throw e2;
        }
    }

    private void hl() {
        if (hn()) {
            this.rT.notify();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void run() {
        do {
            try {
            } catch (InterruptedException e2) {
                throw new IllegalStateException(e2);
            }
        } while (hm());
    }

    private boolean hm() throws InterruptedException {
        E a2;
        synchronized (this.rT) {
            while (!this.cw && !hn()) {
                this.rT.wait();
            }
            if (this.cw) {
                return false;
            }
            I removeFirst = this.rU.removeFirst();
            O[] oArr = this.rX;
            int i2 = this.rZ - 1;
            this.rZ = i2;
            O o2 = oArr[i2];
            boolean z = this.sc;
            this.sc = false;
            if (removeFirst.gY()) {
                o2.bt(4);
            } else {
                if (removeFirst.gX()) {
                    o2.bt(Integer.MIN_VALUE);
                }
                try {
                    a2 = a(removeFirst, o2, z);
                } catch (OutOfMemoryError e2) {
                    a2 = a(e2);
                } catch (RuntimeException e3) {
                    a2 = a(e3);
                }
                if (a2 != null) {
                    synchronized (this.rT) {
                        this.sb = a2;
                    }
                    return false;
                }
            }
            synchronized (this.rT) {
                if (this.sc) {
                    o2.release();
                } else if (o2.gX()) {
                    this.rA++;
                    o2.release();
                } else {
                    o2.rA = this.rA;
                    this.rA = 0;
                    this.rV.addLast(o2);
                }
                c(removeFirst);
            }
            return true;
        }
    }

    private boolean hn() {
        return !this.rU.isEmpty() && this.rZ > 0;
    }

    private void c(I i2) {
        i2.clear();
        I[] iArr = this.rW;
        int i3 = this.rY;
        this.rY = i3 + 1;
        iArr[i3] = i2;
    }

    private void a(O o2) {
        o2.clear();
        O[] oArr = this.rX;
        int i2 = this.rZ;
        this.rZ = i2 + 1;
        oArr[i2] = o2;
    }
}
