package com.applovin.exoplayer2;

import android.os.Bundle;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.g;

/* loaded from: classes.dex */
public final class x extends aq {
    public static final g.a<x> br = new g.a() { // from class: com.applovin.exoplayer2.x$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            x c2;
            c2 = x.c(bundle);
            return c2;
        }
    };
    private final boolean dV;
    private final boolean dW;

    public x() {
        this.dV = false;
        this.dW = false;
    }

    public x(boolean z) {
        this.dV = true;
        this.dW = z;
    }

    public int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.dV), Boolean.valueOf(this.dW));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.dW == xVar.dW && this.dV == xVar.dV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static x c(Bundle bundle) {
        com.applovin.exoplayer2.l.a.checkArgument(bundle.getInt(t(0), -1) == 0);
        if (bundle.getBoolean(t(1), false)) {
            return new x(bundle.getBoolean(t(2), false));
        }
        return new x();
    }

    private static String t(int i2) {
        return Integer.toString(i2, 36);
    }
}
