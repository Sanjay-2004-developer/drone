package com.applovin.exoplayer2.p062k;

import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.k.m */
/* loaded from: classes.dex */
public final class C1368m implements InterfaceC1357b {

    /* renamed from: ZD */
    private final boolean f5012ZD;

    /* renamed from: ZE */
    private final int f5013ZE;

    /* renamed from: ZF */
    private final byte[] f5014ZF;

    /* renamed from: ZG */
    private final C1354a[] f5015ZG;

    /* renamed from: ZH */
    private int f5016ZH;

    /* renamed from: ZI */
    private int f5017ZI;

    /* renamed from: ZJ */
    private int f5018ZJ;

    /* renamed from: ZK */
    private C1354a[] f5019ZK;

    public C1368m(boolean z, int i2) {
        this(z, i2, 0);
    }

    public C1368m(boolean z, int i2, int i3) {
        C1383a.checkArgument(i2 > 0);
        C1383a.checkArgument(i3 >= 0);
        this.f5012ZD = z;
        this.f5013ZE = i2;
        this.f5018ZJ = i3;
        this.f5019ZK = new C1354a[i3 + 100];
        if (i3 > 0) {
            this.f5014ZF = new byte[i3 * i2];
            for (int i4 = 0; i4 < i3; i4++) {
                this.f5019ZK[i4] = new C1354a(this.f5014ZF, i4 * i2);
            }
        } else {
            this.f5014ZF = null;
        }
        this.f5015ZG = new C1354a[1];
    }

    /* renamed from: Y */
    public synchronized void m5711Y() {
        if (this.f5012ZD) {
            m5712fj(0);
        }
    }

    /* renamed from: fj */
    public synchronized void m5712fj(int i2) {
        boolean z = i2 < this.f5016ZH;
        this.f5016ZH = i2;
        if (z) {
            mo5678ob();
        }
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1357b
    /* renamed from: oa */
    public synchronized C1354a mo5677oa() {
        C1354a c1354a;
        this.f5017ZI++;
        int i2 = this.f5018ZJ;
        if (i2 > 0) {
            C1354a[] c1354aArr = this.f5019ZK;
            int i3 = i2 - 1;
            this.f5018ZJ = i3;
            c1354a = (C1354a) C1383a.checkNotNull(c1354aArr[i3]);
            this.f5019ZK[this.f5018ZJ] = null;
        } else {
            c1354a = new C1354a(new byte[this.f5013ZE], 0);
        }
        return c1354a;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1357b
    /* renamed from: a */
    public synchronized void mo5675a(C1354a c1354a) {
        C1354a[] c1354aArr = this.f5015ZG;
        c1354aArr[0] = c1354a;
        mo5676a(c1354aArr);
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1357b
    /* renamed from: a */
    public synchronized void mo5676a(C1354a[] c1354aArr) {
        int i2 = this.f5018ZJ;
        int length = c1354aArr.length + i2;
        C1354a[] c1354aArr2 = this.f5019ZK;
        if (length >= c1354aArr2.length) {
            this.f5019ZK = (C1354a[]) Arrays.copyOf(c1354aArr2, Math.max(c1354aArr2.length * 2, i2 + c1354aArr.length));
        }
        for (C1354a c1354a : c1354aArr) {
            C1354a[] c1354aArr3 = this.f5019ZK;
            int i3 = this.f5018ZJ;
            this.f5018ZJ = i3 + 1;
            c1354aArr3[i3] = c1354a;
        }
        this.f5017ZI -= c1354aArr.length;
        notifyAll();
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1357b
    /* renamed from: ob */
    public synchronized void mo5678ob() {
        int i2 = 0;
        int max = Math.max(0, C1392ai.m5845N(this.f5016ZH, this.f5013ZE) - this.f5017ZI);
        int i3 = this.f5018ZJ;
        if (max >= i3) {
            return;
        }
        if (this.f5014ZF != null) {
            int i4 = i3 - 1;
            while (i2 <= i4) {
                C1354a c1354a = (C1354a) C1383a.checkNotNull(this.f5019ZK[i2]);
                if (c1354a.f4958tf == this.f5014ZF) {
                    i2++;
                } else {
                    C1354a c1354a2 = (C1354a) C1383a.checkNotNull(this.f5019ZK[i4]);
                    if (c1354a2.f4958tf != this.f5014ZF) {
                        i4--;
                    } else {
                        C1354a[] c1354aArr = this.f5019ZK;
                        c1354aArr[i2] = c1354a2;
                        c1354aArr[i4] = c1354a;
                        i4--;
                        i2++;
                    }
                }
            }
            max = Math.max(max, i2);
            if (max >= this.f5018ZJ) {
                return;
            }
        }
        Arrays.fill(this.f5019ZK, max, this.f5018ZJ, (Object) null);
        this.f5018ZJ = max;
    }

    /* renamed from: ok */
    public synchronized int m5713ok() {
        return this.f5017ZI * this.f5013ZE;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1357b
    /* renamed from: oc */
    public int mo5679oc() {
        return this.f5013ZE;
    }
}
