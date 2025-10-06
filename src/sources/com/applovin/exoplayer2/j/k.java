package com.applovin.exoplayer2.j;

import com.applovin.exoplayer2.at;
import com.applovin.exoplayer2.l.ai;

/* loaded from: classes.dex */
public final class k {
    public final at[] VD;
    public final d[] VE;
    public final Object VF;
    public final int fR;

    public k(at[] atVarArr, d[] dVarArr, Object obj) {
        this.VD = atVarArr;
        this.VE = (d[]) dVarArr.clone();
        this.VF = obj;
        this.fR = atVarArr.length;
    }

    public boolean eW(int i2) {
        return this.VD[i2] != null;
    }

    public boolean b(k kVar) {
        if (kVar == null || kVar.VE.length != this.VE.length) {
            return false;
        }
        for (int i2 = 0; i2 < this.VE.length; i2++) {
            if (!a(kVar, i2)) {
                return false;
            }
        }
        return true;
    }

    public boolean a(k kVar, int i2) {
        return kVar != null && ai.r(this.VD[i2], kVar.VD[i2]) && ai.r(this.VE[i2], kVar.VE[i2]);
    }
}
