package com.applovin.exoplayer2;

import android.os.Bundle;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.g;

/* loaded from: classes.dex */
public final class ax extends aq {
    public static final g.a<ax> br = new g.a() { // from class: com.applovin.exoplayer2.ax$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            ax o2;
            o2 = ax.o(bundle);
            return o2;
        }
    };
    private final int in;
    private final float io;

    public ax(int i2) {
        com.applovin.exoplayer2.l.a.checkArgument(i2 > 0, "maxStars must be a positive integer");
        this.in = i2;
        this.io = -1.0f;
    }

    public ax(int i2, float f2) {
        com.applovin.exoplayer2.l.a.checkArgument(i2 > 0, "maxStars must be a positive integer");
        com.applovin.exoplayer2.l.a.checkArgument(f2 >= 0.0f && f2 <= ((float) i2), "starRating is out of range [0, maxStars]");
        this.in = i2;
        this.io = f2;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.in), Float.valueOf(this.io));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ax)) {
            return false;
        }
        ax axVar = (ax) obj;
        return this.in == axVar.in && this.io == axVar.io;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ax o(Bundle bundle) {
        com.applovin.exoplayer2.l.a.checkArgument(bundle.getInt(t(0), -1) == 2);
        int i2 = bundle.getInt(t(1), 5);
        float f2 = bundle.getFloat(t(2), -1.0f);
        if (f2 == -1.0f) {
            return new ax(i2);
        }
        return new ax(i2, f2);
    }

    private static String t(int i2) {
        return Integer.toString(i2, 36);
    }
}
