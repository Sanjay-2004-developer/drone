package com.applovin.exoplayer2.h;

import android.os.Bundle;
import com.applovin.exoplayer2.g;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ad implements com.applovin.exoplayer2.g {
    public static final ad NG = new ad(new ac[0]);
    public static final g.a<ad> br = new g.a() { // from class: com.applovin.exoplayer2.h.ad$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.g.a
        public final com.applovin.exoplayer2.g fromBundle(Bundle bundle) {
            ad w;
            w = ad.w(bundle);
            return w;
        }
    };
    private final ac[] NH;
    private int dS;
    public final int fR;

    public ad(ac... acVarArr) {
        this.NH = acVarArr;
        this.fR = acVarArr.length;
    }

    public ac eb(int i2) {
        return this.NH[i2];
    }

    public int a(ac acVar) {
        for (int i2 = 0; i2 < this.fR; i2++) {
            if (this.NH[i2] == acVar) {
                return i2;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.fR == 0;
    }

    public int hashCode() {
        if (this.dS == 0) {
            this.dS = Arrays.hashCode(this.NH);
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
        ad adVar = (ad) obj;
        return this.fR == adVar.fR && Arrays.equals(this.NH, adVar.NH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ad w(Bundle bundle) {
        return new ad((ac[]) com.applovin.exoplayer2.l.c.a(ac.br, bundle.getParcelableArrayList(t(0)), com.applovin.exoplayer2.common.a.s.ga()).toArray(new ac[0]));
    }

    private static String t(int i2) {
        return Integer.toString(i2, 36);
    }
}
