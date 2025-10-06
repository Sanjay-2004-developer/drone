package com.applovin.exoplayer2.p061j;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.j.h */
/* loaded from: classes.dex */
public final class C1349h {

    /* renamed from: Vc */
    private final InterfaceC1348g[] f4873Vc;

    /* renamed from: dS */
    private int f4874dS;

    /* renamed from: fR */
    public final int f4875fR;

    public C1349h(InterfaceC1348g... interfaceC1348gArr) {
        this.f4873Vc = interfaceC1348gArr;
        this.f4875fR = interfaceC1348gArr.length;
    }

    /* renamed from: eU */
    public InterfaceC1348g m5627eU(int i2) {
        return this.f4873Vc[i2];
    }

    public int hashCode() {
        if (this.f4874dS == 0) {
            this.f4874dS = IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Arrays.hashCode(this.f4873Vc);
        }
        return this.f4874dS;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f4873Vc, ((C1349h) obj).f4873Vc);
    }
}
