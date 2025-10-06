package com.applovin.exoplayer2;

import android.os.Bundle;
import com.applovin.exoplayer2.InterfaceC1211g;

/* renamed from: com.applovin.exoplayer2.aq */
/* loaded from: classes.dex */
public abstract class AbstractC0899aq implements InterfaceC1211g {

    /* renamed from: br */
    public static final InterfaceC1211g.a<AbstractC0899aq> f1842br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.aq$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            AbstractC0899aq m2750n;
            m2750n = AbstractC0899aq.m2750n(bundle);
            return m2750n;
        }
    };

    AbstractC0899aq() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static AbstractC0899aq m2750n(Bundle bundle) {
        int i2 = bundle.getInt(m2751t(0), -1);
        if (i2 == 0) {
            return C1470x.f5571br.fromBundle(bundle);
        }
        if (i2 == 1) {
            return C0892aj.f1776br.fromBundle(bundle);
        }
        if (i2 == 2) {
            return C0906ax.f1925br.fromBundle(bundle);
        }
        if (i2 == 3) {
            return C0908az.f1937br.fromBundle(bundle);
        }
        throw new IllegalArgumentException("Encountered unknown rating type: " + i2);
    }

    /* renamed from: t */
    private static String m2751t(int i2) {
        return Integer.toString(i2, 36);
    }
}
