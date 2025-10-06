package com.applovin.exoplayer2;

import android.os.Bundle;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.p063l.C1383a;

/* renamed from: com.applovin.exoplayer2.x */
/* loaded from: classes.dex */
public final class C1470x extends AbstractC0899aq {

    /* renamed from: br */
    public static final InterfaceC1211g.a<C1470x> f5571br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.x$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C1470x m6713c;
            m6713c = C1470x.m6713c(bundle);
            return m6713c;
        }
    };

    /* renamed from: dV */
    private final boolean f5572dV;

    /* renamed from: dW */
    private final boolean f5573dW;

    public C1470x() {
        this.f5572dV = false;
        this.f5573dW = false;
    }

    public C1470x(boolean z) {
        this.f5572dV = true;
        this.f5573dW = z;
    }

    public int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.f5572dV), Boolean.valueOf(this.f5573dW));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1470x)) {
            return false;
        }
        C1470x c1470x = (C1470x) obj;
        return this.f5573dW == c1470x.f5573dW && this.f5572dV == c1470x.f5572dV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static C1470x m6713c(Bundle bundle) {
        C1383a.checkArgument(bundle.getInt(m6714t(0), -1) == 0);
        if (bundle.getBoolean(m6714t(1), false)) {
            return new C1470x(bundle.getBoolean(m6714t(2), false));
        }
        return new C1470x();
    }

    /* renamed from: t */
    private static String m6714t(int i2) {
        return Integer.toString(i2, 36);
    }
}
