package com.applovin.exoplayer2.p023b;

import android.media.AudioAttributes;
import android.os.Bundle;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.applovin.exoplayer2.b.d */
/* loaded from: classes.dex */
public final class C0913d implements InterfaceC1211g {

    /* renamed from: jE */
    public final int f1971jE;

    /* renamed from: jF */
    public final int f1972jF;

    /* renamed from: jG */
    public final int f1973jG;

    /* renamed from: jH */
    public final int f1974jH;

    /* renamed from: jI */
    private AudioAttributes f1975jI;

    /* renamed from: jD */
    public static final C0913d f1970jD = new a().m2915dB();

    /* renamed from: br */
    public static final InterfaceC1211g.a<C0913d> f1969br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.b.d$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C0913d m2908t;
            m2908t = C0913d.m2908t(bundle);
            return m2908t;
        }
    };

    /* renamed from: com.applovin.exoplayer2.b.d$a */
    public static final class a {

        /* renamed from: jE */
        private int f1976jE = 0;

        /* renamed from: jF */
        private int f1977jF = 0;

        /* renamed from: jG */
        private int f1978jG = 1;

        /* renamed from: jH */
        private int f1979jH = 1;

        /* renamed from: ar */
        public a m2911ar(int i2) {
            this.f1976jE = i2;
            return this;
        }

        /* renamed from: as */
        public a m2912as(int i2) {
            this.f1977jF = i2;
            return this;
        }

        /* renamed from: at */
        public a m2913at(int i2) {
            this.f1978jG = i2;
            return this;
        }

        /* renamed from: au */
        public a m2914au(int i2) {
            this.f1979jH = i2;
            return this;
        }

        /* renamed from: dB */
        public C0913d m2915dB() {
            return new C0913d(this.f1976jE, this.f1977jF, this.f1978jG, this.f1979jH);
        }
    }

    private C0913d(int i2, int i3, int i4, int i5) {
        this.f1971jE = i2;
        this.f1972jF = i3;
        this.f1973jG = i4;
        this.f1974jH = i5;
    }

    /* renamed from: dA */
    public AudioAttributes m2910dA() {
        if (this.f1975jI == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f1971jE).setFlags(this.f1972jF).setUsage(this.f1973jG);
            if (C1392ai.acV >= 29) {
                usage.setAllowedCapturePolicy(this.f1974jH);
            }
            this.f1975jI = usage.build();
        }
        return this.f1975jI;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0913d c0913d = (C0913d) obj;
        return this.f1971jE == c0913d.f1971jE && this.f1972jF == c0913d.f1972jF && this.f1973jG == c0913d.f1973jG && this.f1974jH == c0913d.f1974jH;
    }

    public int hashCode() {
        return ((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f1971jE) * 31) + this.f1972jF) * 31) + this.f1973jG) * 31) + this.f1974jH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public static /* synthetic */ C0913d m2908t(Bundle bundle) {
        a aVar = new a();
        if (bundle.containsKey(m2909t(0))) {
            aVar.m2911ar(bundle.getInt(m2909t(0)));
        }
        if (bundle.containsKey(m2909t(1))) {
            aVar.m2912as(bundle.getInt(m2909t(1)));
        }
        if (bundle.containsKey(m2909t(2))) {
            aVar.m2913at(bundle.getInt(m2909t(2)));
        }
        if (bundle.containsKey(m2909t(3))) {
            aVar.m2914au(bundle.getInt(m2909t(3)));
        }
        return aVar.m2915dB();
    }

    /* renamed from: t */
    private static String m2909t(int i2) {
        return Integer.toString(i2, 36);
    }
}
