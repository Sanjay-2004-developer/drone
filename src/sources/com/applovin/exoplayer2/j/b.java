package com.applovin.exoplayer2.j;

import com.applovin.exoplayer2.h.ac;
import com.applovin.exoplayer2.j.d;
import com.applovin.exoplayer2.v;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes.dex */
public abstract class b implements d {
    private final v[] NF;
    protected final ac Ud;
    protected final int[] Ue;
    private final long[] Uf;
    private final int bs;
    private int dS;
    protected final int fR;

    @Override // com.applovin.exoplayer2.j.d
    public void X() {
    }

    @Override // com.applovin.exoplayer2.j.d
    public /* synthetic */ void am(boolean z) {
        d.CC.$default$am(this, z);
    }

    @Override // com.applovin.exoplayer2.j.d
    public void enable() {
    }

    @Override // com.applovin.exoplayer2.j.d
    public /* synthetic */ void nn() {
        d.CC.$default$nn(this);
    }

    @Override // com.applovin.exoplayer2.j.d
    public /* synthetic */ void no() {
        d.CC.$default$no(this);
    }

    @Override // com.applovin.exoplayer2.j.d
    public void v(float f2) {
    }

    public b(ac acVar, int[] iArr, int i2) {
        int i3 = 0;
        com.applovin.exoplayer2.l.a.checkState(iArr.length > 0);
        this.bs = i2;
        this.Ud = (ac) com.applovin.exoplayer2.l.a.checkNotNull(acVar);
        int length = iArr.length;
        this.fR = length;
        this.NF = new v[length];
        for (int i4 = 0; i4 < iArr.length; i4++) {
            this.NF[i4] = acVar.dZ(iArr[i4]);
        }
        Arrays.sort(this.NF, new Comparator() { // from class: com.applovin.exoplayer2.j.b$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int b2;
                b2 = b.b((v) obj, (v) obj2);
                return b2;
            }
        });
        this.Ue = new int[this.fR];
        while (true) {
            int i5 = this.fR;
            if (i3 < i5) {
                this.Ue[i3] = acVar.w(this.NF[i3]);
                i3++;
            } else {
                this.Uf = new long[i5];
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int b(v vVar, v vVar2) {
        return vVar2.dv - vVar.dv;
    }

    @Override // com.applovin.exoplayer2.j.g
    public final ac nf() {
        return this.Ud;
    }

    @Override // com.applovin.exoplayer2.j.g
    public final int kD() {
        return this.Ue.length;
    }

    @Override // com.applovin.exoplayer2.j.g
    public final v dZ(int i2) {
        return this.NF[i2];
    }

    @Override // com.applovin.exoplayer2.j.g
    public final int eP(int i2) {
        return this.Ue[i2];
    }

    @Override // com.applovin.exoplayer2.j.d
    public final v ng() {
        return this.NF[ne()];
    }

    public int hashCode() {
        if (this.dS == 0) {
            this.dS = (System.identityHashCode(this.Ud) * 31) + Arrays.hashCode(this.Ue);
        }
        return this.dS;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.Ud == bVar.Ud && Arrays.equals(this.Ue, bVar.Ue);
    }
}
