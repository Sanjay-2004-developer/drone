package com.applovin.exoplayer2.p048h;

import android.os.Bundle;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.p063l.C1395c;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.h.ad */
/* loaded from: classes.dex */
public final class C1259ad implements InterfaceC1211g {

    /* renamed from: NG */
    public static final C1259ad f4125NG = new C1259ad(new C1258ac[0]);

    /* renamed from: br */
    public static final InterfaceC1211g.a<C1259ad> f4126br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.h.ad$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C1259ad m4931w;
            m4931w = C1259ad.m4931w(bundle);
            return m4931w;
        }
    };

    /* renamed from: NH */
    private final C1258ac[] f4127NH;

    /* renamed from: dS */
    private int f4128dS;

    /* renamed from: fR */
    public final int f4129fR;

    public C1259ad(C1258ac... c1258acArr) {
        this.f4127NH = c1258acArr;
        this.f4129fR = c1258acArr.length;
    }

    /* renamed from: eb */
    public C1258ac m4933eb(int i2) {
        return this.f4127NH[i2];
    }

    /* renamed from: a */
    public int m4932a(C1258ac c1258ac) {
        for (int i2 = 0; i2 < this.f4129fR; i2++) {
            if (this.f4127NH[i2] == c1258ac) {
                return i2;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.f4129fR == 0;
    }

    public int hashCode() {
        if (this.f4128dS == 0) {
            this.f4128dS = Arrays.hashCode(this.f4127NH);
        }
        return this.f4128dS;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1259ad c1259ad = (C1259ad) obj;
        return this.f4129fR == c1259ad.f4129fR && Arrays.equals(this.f4127NH, c1259ad.f4127NH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public static /* synthetic */ C1259ad m4931w(Bundle bundle) {
        return new C1259ad((C1258ac[]) C1395c.m5939a(C1258ac.f4121br, bundle.getParcelableArrayList(m4930t(0)), AbstractC0992s.m3514ga()).toArray(new C1258ac[0]));
    }

    /* renamed from: t */
    private static String m4930t(int i2) {
        return Integer.toString(i2, 36);
    }
}
