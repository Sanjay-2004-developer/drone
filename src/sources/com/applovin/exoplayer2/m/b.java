package com.applovin.exoplayer2.m;

import android.os.Bundle;
import com.applovin.exoplayer2.g;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class b implements com.applovin.exoplayer2.g {
    public static final g.a<b> br = new g.a() { // from class: com.applovin.exoplayer2.m.b$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.g.a
        public final com.applovin.exoplayer2.g fromBundle(Bundle bundle) {
            b G;
            G = b.G(bundle);
            return G;
        }
    };
    public final byte[] adl;
    private int dS;
    public final int yj;
    public final int yk;
    public final int yl;

    public static int fN(int i2) {
        if (i2 == 1) {
            return 1;
        }
        if (i2 != 9) {
            return (i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int fO(int i2) {
        if (i2 == 1) {
            return 3;
        }
        if (i2 == 16) {
            return 6;
        }
        if (i2 != 18) {
            return (i2 == 6 || i2 == 7) ? 3 : -1;
        }
        return 7;
    }

    public b(int i2, int i3, int i4, byte[] bArr) {
        this.yj = i2;
        this.yl = i3;
        this.yk = i4;
        this.adl = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.yj == bVar.yj && this.yl == bVar.yl && this.yk == bVar.yk && Arrays.equals(this.adl, bVar.adl);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(this.yj);
        sb.append(", ");
        sb.append(this.yl);
        sb.append(", ");
        sb.append(this.yk);
        sb.append(", ");
        sb.append(this.adl != null);
        sb.append(")");
        return sb.toString();
    }

    public int hashCode() {
        if (this.dS == 0) {
            this.dS = ((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.yj) * 31) + this.yl) * 31) + this.yk) * 31) + Arrays.hashCode(this.adl);
        }
        return this.dS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b G(Bundle bundle) {
        return new b(bundle.getInt(t(0), -1), bundle.getInt(t(1), -1), bundle.getInt(t(2), -1), bundle.getByteArray(t(3)));
    }

    private static String t(int i2) {
        return Integer.toString(i2, 36);
    }
}
