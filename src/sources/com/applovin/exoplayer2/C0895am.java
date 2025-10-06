package com.applovin.exoplayer2;

import android.os.Bundle;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.applovin.exoplayer2.am */
/* loaded from: classes.dex */
public final class C0895am implements InterfaceC1211g {

    /* renamed from: gD */
    public final float f1802gD;

    /* renamed from: gE */
    public final float f1803gE;

    /* renamed from: gF */
    private final int f1804gF;

    /* renamed from: gC */
    public static final C0895am f1801gC = new C0895am(1.0f);

    /* renamed from: br */
    public static final InterfaceC1211g.a<C0895am> f1800br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.am$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C0895am m2667k;
            m2667k = C0895am.m2667k(bundle);
            return m2667k;
        }
    };

    public C0895am(float f2) {
        this(f2, 1.0f);
    }

    public C0895am(float f2, float f3) {
        C1383a.checkArgument(f2 > 0.0f);
        C1383a.checkArgument(f3 > 0.0f);
        this.f1802gD = f2;
        this.f1803gE = f3;
        this.f1804gF = Math.round(f2 * 1000.0f);
    }

    /* renamed from: x */
    public long m2670x(long j2) {
        return j2 * this.f1804gF;
    }

    /* renamed from: f */
    public C0895am m2669f(float f2) {
        return new C0895am(f2, this.f1803gE);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0895am c0895am = (C0895am) obj;
        return this.f1802gD == c0895am.f1802gD && this.f1803gE == c0895am.f1803gE;
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Float.floatToRawIntBits(this.f1802gD)) * 31) + Float.floatToRawIntBits(this.f1803gE);
    }

    public String toString() {
        return C1392ai.m5859a("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f1802gD), Float.valueOf(this.f1803gE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static /* synthetic */ C0895am m2667k(Bundle bundle) {
        return new C0895am(bundle.getFloat(m2668t(0), 1.0f), bundle.getFloat(m2668t(1), 1.0f));
    }

    /* renamed from: t */
    private static String m2668t(int i2) {
        return Integer.toString(i2, 36);
    }
}
