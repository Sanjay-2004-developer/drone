package com.applovin.exoplayer2.j;

import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.h.ac;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.v;

/* loaded from: classes.dex */
public interface d extends g {

    /* renamed from: com.applovin.exoplayer2.j.d$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$am(d _this, boolean z) {
        }

        public static void $default$nn(d _this) {
        }

        public static void $default$no(d _this) {
        }
    }

    public interface b {
        d[] a(a[] aVarArr, com.applovin.exoplayer2.k.d dVar, p.a aVar, ba baVar);
    }

    void X();

    void am(boolean z);

    void enable();

    int ne();

    v ng();

    void nn();

    void no();

    void v(float f2);

    public static final class a {
        public final ac Ud;
        public final int[] Ue;
        public final int bs;

        public a(ac acVar, int... iArr) {
            this(acVar, iArr, 0);
        }

        public a(ac acVar, int[] iArr, int i2) {
            this.Ud = acVar;
            this.Ue = iArr;
            this.bs = i2;
        }
    }
}
