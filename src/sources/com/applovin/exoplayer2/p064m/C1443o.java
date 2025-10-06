package com.applovin.exoplayer2.p064m;

import android.os.Bundle;
import com.applovin.exoplayer2.InterfaceC1211g;

/* renamed from: com.applovin.exoplayer2.m.o */
/* loaded from: classes.dex */
public final class C1443o implements InterfaceC1211g {
    public static final C1443o afk = new C1443o(0, 0);

    /* renamed from: br */
    public static final InterfaceC1211g.a<C1443o> f5153br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.m.o$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C1443o m6281H;
            m6281H = C1443o.m6281H(bundle);
            return m6281H;
        }
    };
    public final int afl;

    /* renamed from: dE */
    public final int f5154dE;

    /* renamed from: dH */
    public final float f5155dH;
    public final int height;

    public C1443o(int i2, int i3) {
        this(i2, i3, 0, 1.0f);
    }

    public C1443o(int i2, int i3, int i4, float f2) {
        this.f5154dE = i2;
        this.height = i3;
        this.afl = i4;
        this.f5155dH = f2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1443o)) {
            return false;
        }
        C1443o c1443o = (C1443o) obj;
        return this.f5154dE == c1443o.f5154dE && this.height == c1443o.height && this.afl == c1443o.afl && this.f5155dH == c1443o.f5155dH;
    }

    public int hashCode() {
        return ((((((217 + this.f5154dE) * 31) + this.height) * 31) + this.afl) * 31) + Float.floatToRawIntBits(this.f5155dH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public static /* synthetic */ C1443o m6281H(Bundle bundle) {
        return new C1443o(bundle.getInt(m6282t(0), 0), bundle.getInt(m6282t(1), 0), bundle.getInt(m6282t(2), 0), bundle.getFloat(m6282t(3), 1.0f));
    }

    /* renamed from: t */
    private static String m6282t(int i2) {
        return Integer.toString(i2, 36);
    }
}
