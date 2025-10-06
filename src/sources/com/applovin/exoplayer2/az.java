package com.applovin.exoplayer2;

import android.os.Bundle;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.g;

/* loaded from: classes.dex */
public final class az extends aq {
    public static final g.a<az> br = new g.a() { // from class: com.applovin.exoplayer2.az$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            az p2;
            p2 = az.p(bundle);
            return p2;
        }
    };
    private final boolean dV;
    private final boolean iv;

    public az() {
        this.dV = false;
        this.iv = false;
    }

    public az(boolean z) {
        this.dV = true;
        this.iv = z;
    }

    public int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.dV), Boolean.valueOf(this.iv));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof az)) {
            return false;
        }
        az azVar = (az) obj;
        return this.iv == azVar.iv && this.dV == azVar.dV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static az p(Bundle bundle) {
        com.applovin.exoplayer2.l.a.checkArgument(bundle.getInt(t(0), -1) == 3);
        if (bundle.getBoolean(t(1), false)) {
            return new az(bundle.getBoolean(t(2), false));
        }
        return new az();
    }

    private static String t(int i2) {
        return Integer.toString(i2, 36);
    }
}
