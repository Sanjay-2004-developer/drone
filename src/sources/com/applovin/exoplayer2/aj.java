package com.applovin.exoplayer2;

import android.os.Bundle;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.g;

/* loaded from: classes.dex */
public final class aj extends aq {
    public static final g.a<aj> br = new g.a() { // from class: com.applovin.exoplayer2.aj$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            aj i2;
            i2 = aj.i(bundle);
            return i2;
        }
    };
    private final float go;

    public aj() {
        this.go = -1.0f;
    }

    public aj(float f2) {
        com.applovin.exoplayer2.l.a.checkArgument(f2 >= 0.0f && f2 <= 100.0f, "percent must be in the range of [0, 100]");
        this.go = f2;
    }

    public int hashCode() {
        return Objects.hashCode(Float.valueOf(this.go));
    }

    public boolean equals(Object obj) {
        return (obj instanceof aj) && this.go == ((aj) obj).go;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static aj i(Bundle bundle) {
        com.applovin.exoplayer2.l.a.checkArgument(bundle.getInt(t(0), -1) == 1);
        float f2 = bundle.getFloat(t(1), -1.0f);
        return f2 == -1.0f ? new aj() : new aj(f2);
    }

    private static String t(int i2) {
        return Integer.toString(i2, 36);
    }
}
