package com.applovin.exoplayer2.m;

import android.os.Bundle;
import com.applovin.exoplayer2.g;

/* loaded from: classes.dex */
public final class o implements com.applovin.exoplayer2.g {
    public static final o afk = new o(0, 0);
    public static final g.a<o> br = new g.a() { // from class: com.applovin.exoplayer2.m.o$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.g.a
        public final com.applovin.exoplayer2.g fromBundle(Bundle bundle) {
            o H;
            H = o.H(bundle);
            return H;
        }
    };
    public final int afl;
    public final int dE;
    public final float dH;
    public final int height;

    public o(int i2, int i3) {
        this(i2, i3, 0, 1.0f);
    }

    public o(int i2, int i3, int i4, float f2) {
        this.dE = i2;
        this.height = i3;
        this.afl = i4;
        this.dH = f2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.dE == oVar.dE && this.height == oVar.height && this.afl == oVar.afl && this.dH == oVar.dH;
    }

    public int hashCode() {
        return ((((((217 + this.dE) * 31) + this.height) * 31) + this.afl) * 31) + Float.floatToRawIntBits(this.dH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ o H(Bundle bundle) {
        return new o(bundle.getInt(t(0), 0), bundle.getInt(t(1), 0), bundle.getInt(t(2), 0), bundle.getFloat(t(3), 1.0f));
    }

    private static String t(int i2) {
        return Integer.toString(i2, 36);
    }
}
