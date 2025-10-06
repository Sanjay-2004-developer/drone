package com.applovin.exoplayer2;

import android.os.Bundle;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.p063l.C1383a;

/* renamed from: com.applovin.exoplayer2.aj */
/* loaded from: classes.dex */
public final class C0892aj extends AbstractC0899aq {

    /* renamed from: br */
    public static final InterfaceC1211g.a<C0892aj> f1776br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.aj$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C0892aj m2647i;
            m2647i = C0892aj.m2647i(bundle);
            return m2647i;
        }
    };

    /* renamed from: go */
    private final float f1777go;

    public C0892aj() {
        this.f1777go = -1.0f;
    }

    public C0892aj(float f2) {
        C1383a.checkArgument(f2 >= 0.0f && f2 <= 100.0f, "percent must be in the range of [0, 100]");
        this.f1777go = f2;
    }

    public int hashCode() {
        return Objects.hashCode(Float.valueOf(this.f1777go));
    }

    public boolean equals(Object obj) {
        return (obj instanceof C0892aj) && this.f1777go == ((C0892aj) obj).f1777go;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static C0892aj m2647i(Bundle bundle) {
        C1383a.checkArgument(bundle.getInt(m2648t(0), -1) == 1);
        float f2 = bundle.getFloat(m2648t(1), -1.0f);
        return f2 == -1.0f ? new C0892aj() : new C0892aj(f2);
    }

    /* renamed from: t */
    private static String m2648t(int i2) {
        return Integer.toString(i2, 36);
    }
}
