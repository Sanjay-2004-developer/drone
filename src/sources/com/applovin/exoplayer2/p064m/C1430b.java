package com.applovin.exoplayer2.p064m;

import android.os.Bundle;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.m.b */
/* loaded from: classes.dex */
public final class C1430b implements InterfaceC1211g {

    /* renamed from: br */
    public static final InterfaceC1211g.a<C1430b> f5128br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.m.b$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C1430b m6162G;
            m6162G = C1430b.m6162G(bundle);
            return m6162G;
        }
    };
    public final byte[] adl;

    /* renamed from: dS */
    private int f5129dS;

    /* renamed from: yj */
    public final int f5130yj;

    /* renamed from: yk */
    public final int f5131yk;

    /* renamed from: yl */
    public final int f5132yl;

    /* renamed from: fN */
    public static int m6163fN(int i2) {
        if (i2 == 1) {
            return 1;
        }
        if (i2 != 9) {
            return (i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) ? 2 : -1;
        }
        return 6;
    }

    /* renamed from: fO */
    public static int m6164fO(int i2) {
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

    public C1430b(int i2, int i3, int i4, byte[] bArr) {
        this.f5130yj = i2;
        this.f5132yl = i3;
        this.f5131yk = i4;
        this.adl = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1430b c1430b = (C1430b) obj;
        return this.f5130yj == c1430b.f5130yj && this.f5132yl == c1430b.f5132yl && this.f5131yk == c1430b.f5131yk && Arrays.equals(this.adl, c1430b.adl);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(this.f5130yj);
        sb.append(", ");
        sb.append(this.f5132yl);
        sb.append(", ");
        sb.append(this.f5131yk);
        sb.append(", ");
        sb.append(this.adl != null);
        sb.append(")");
        return sb.toString();
    }

    public int hashCode() {
        if (this.f5129dS == 0) {
            this.f5129dS = ((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f5130yj) * 31) + this.f5132yl) * 31) + this.f5131yk) * 31) + Arrays.hashCode(this.adl);
        }
        return this.f5129dS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G */
    public static /* synthetic */ C1430b m6162G(Bundle bundle) {
        return new C1430b(bundle.getInt(m6165t(0), -1), bundle.getInt(m6165t(1), -1), bundle.getInt(m6165t(2), -1), bundle.getByteArray(m6165t(3)));
    }

    /* renamed from: t */
    private static String m6165t(int i2) {
        return Integer.toString(i2, 36);
    }
}
