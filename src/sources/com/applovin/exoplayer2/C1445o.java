package com.applovin.exoplayer2;

import android.os.Bundle;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.applovin.exoplayer2.o */
/* loaded from: classes.dex */
public final class C1445o implements InterfaceC1211g {

    /* renamed from: bn */
    public static final C1445o f5167bn = new C1445o(0, 0, 0);

    /* renamed from: br */
    public static final InterfaceC1211g.a<C1445o> f5168br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.o$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C1445o m6290a;
            m6290a = C1445o.m6290a(bundle);
            return m6290a;
        }
    };

    /* renamed from: bo */
    public final int f5169bo;

    /* renamed from: bp */
    public final int f5170bp;

    /* renamed from: bq */
    public final int f5171bq;

    public C1445o(int i2, int i3, int i4) {
        this.f5169bo = i2;
        this.f5170bp = i3;
        this.f5171bq = i4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1445o)) {
            return false;
        }
        C1445o c1445o = (C1445o) obj;
        return this.f5169bo == c1445o.f5169bo && this.f5170bp == c1445o.f5170bp && this.f5171bq == c1445o.f5171bq;
    }

    public int hashCode() {
        return ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f5169bo) * 31) + this.f5170bp) * 31) + this.f5171bq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ C1445o m6290a(Bundle bundle) {
        return new C1445o(bundle.getInt(m6291t(0), 0), bundle.getInt(m6291t(1), 0), bundle.getInt(m6291t(2), 0));
    }

    /* renamed from: t */
    private static String m6291t(int i2) {
        return Integer.toString(i2, 36);
    }
}
