package com.applovin.exoplayer2;

import android.os.Bundle;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.p063l.C1383a;

/* renamed from: com.applovin.exoplayer2.ax */
/* loaded from: classes.dex */
public final class C0906ax extends AbstractC0899aq {

    /* renamed from: br */
    public static final InterfaceC1211g.a<C0906ax> f1925br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.ax$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C0906ax m2873o;
            m2873o = C0906ax.m2873o(bundle);
            return m2873o;
        }
    };

    /* renamed from: in */
    private final int f1926in;

    /* renamed from: io */
    private final float f1927io;

    public C0906ax(int i2) {
        C1383a.checkArgument(i2 > 0, "maxStars must be a positive integer");
        this.f1926in = i2;
        this.f1927io = -1.0f;
    }

    public C0906ax(int i2, float f2) {
        C1383a.checkArgument(i2 > 0, "maxStars must be a positive integer");
        C1383a.checkArgument(f2 >= 0.0f && f2 <= ((float) i2), "starRating is out of range [0, maxStars]");
        this.f1926in = i2;
        this.f1927io = f2;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f1926in), Float.valueOf(this.f1927io));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0906ax)) {
            return false;
        }
        C0906ax c0906ax = (C0906ax) obj;
        return this.f1926in == c0906ax.f1926in && this.f1927io == c0906ax.f1927io;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static C0906ax m2873o(Bundle bundle) {
        C1383a.checkArgument(bundle.getInt(m2874t(0), -1) == 2);
        int i2 = bundle.getInt(m2874t(1), 5);
        float f2 = bundle.getFloat(m2874t(2), -1.0f);
        if (f2 == -1.0f) {
            return new C0906ax(i2);
        }
        return new C0906ax(i2, f2);
    }

    /* renamed from: t */
    private static String m2874t(int i2) {
        return Integer.toString(i2, 36);
    }
}
