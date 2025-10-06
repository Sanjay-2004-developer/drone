package com.applovin.exoplayer2;

import android.os.Bundle;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.p063l.C1383a;

/* renamed from: com.applovin.exoplayer2.az */
/* loaded from: classes.dex */
public final class C0908az extends AbstractC0899aq {

    /* renamed from: br */
    public static final InterfaceC1211g.a<C0908az> f1937br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.az$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C0908az m2884p;
            m2884p = C0908az.m2884p(bundle);
            return m2884p;
        }
    };

    /* renamed from: dV */
    private final boolean f1938dV;

    /* renamed from: iv */
    private final boolean f1939iv;

    public C0908az() {
        this.f1938dV = false;
        this.f1939iv = false;
    }

    public C0908az(boolean z) {
        this.f1938dV = true;
        this.f1939iv = z;
    }

    public int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.f1938dV), Boolean.valueOf(this.f1939iv));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0908az)) {
            return false;
        }
        C0908az c0908az = (C0908az) obj;
        return this.f1939iv == c0908az.f1939iv && this.f1938dV == c0908az.f1938dV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static C0908az m2884p(Bundle bundle) {
        C1383a.checkArgument(bundle.getInt(m2885t(0), -1) == 3);
        if (bundle.getBoolean(m2885t(1), false)) {
            return new C0908az(bundle.getBoolean(m2885t(2), false));
        }
        return new C0908az();
    }

    /* renamed from: t */
    private static String m2885t(int i2) {
        return Integer.toString(i2, 36);
    }
}
