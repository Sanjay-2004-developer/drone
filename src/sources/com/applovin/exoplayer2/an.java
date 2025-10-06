package com.applovin.exoplayer2;

import android.os.Bundle;
import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import com.applovin.exoplayer2.an;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.l.m;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public interface an {

    @Deprecated
    public interface b {

        /* renamed from: com.applovin.exoplayer2.an$b$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$Z(b _this, int i2) {
            }

            public static void $default$a(b _this, ab abVar, int i2) {
            }

            public static void $default$a(b _this, ac acVar) {
            }

            public static void $default$a(b _this, ak akVar) {
            }

            public static void $default$a(b _this, e eVar, e eVar2, int i2) {
            }

            public static void $default$a(b _this, an anVar, c cVar) {
            }

            public static void $default$a(b _this, com.applovin.exoplayer2.h.ad adVar, com.applovin.exoplayer2.j.h hVar) {
            }

            public static void $default$aa(b _this, int i2) {
            }

            public static void $default$ab(b _this, int i2) {
            }

            @Deprecated
            public static void $default$ac(b _this, int i2) {
            }

            public static void $default$b(b _this, ak akVar) {
            }

            public static void $default$b(b _this, am amVar) {
            }

            public static void $default$b(b _this, ba baVar, int i2) {
            }

            @Deprecated
            public static void $default$cD(b _this) {
            }

            public static void $default$d(b _this, a aVar) {
            }

            @Deprecated
            public static void $default$d(b _this, boolean z, int i2) {
            }

            public static void $default$e(b _this, boolean z, int i2) {
            }

            public static void $default$w(b _this, boolean z) {
            }

            @Deprecated
            public static void $default$x(b _this, boolean z) {
            }

            public static void $default$y(b _this, boolean z) {
            }

            public static void $default$z(b _this, boolean z) {
            }
        }

        void Z(int i2);

        void a(ab abVar, int i2);

        void a(ac acVar);

        void a(ak akVar);

        void a(e eVar, e eVar2, int i2);

        void a(an anVar, c cVar);

        void a(com.applovin.exoplayer2.h.ad adVar, com.applovin.exoplayer2.j.h hVar);

        void aa(int i2);

        void ab(int i2);

        @Deprecated
        void ac(int i2);

        void b(ak akVar);

        void b(am amVar);

        void b(ba baVar, int i2);

        @Deprecated
        void cD();

        void d(a aVar);

        @Deprecated
        void d(boolean z, int i2);

        void e(boolean z, int i2);

        void w(boolean z);

        @Deprecated
        void x(boolean z);

        void y(boolean z);

        void z(boolean z);
    }

    public interface d extends b {

        /* renamed from: com.applovin.exoplayer2.an$d$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$A(d _this, boolean z) {
            }

            public static void $default$Z(d _this, int i2) {
            }

            public static void $default$a(d _this, ab abVar, int i2) {
            }

            public static void $default$a(d _this, ac acVar) {
            }

            public static void $default$a(d _this, ak akVar) {
            }

            public static void $default$a(d _this, e eVar, e eVar2, int i2) {
            }

            public static void $default$a(d _this, an anVar, c cVar) {
            }

            public static void $default$a(d _this, com.applovin.exoplayer2.g.a aVar) {
            }

            public static void $default$a(d _this, com.applovin.exoplayer2.h.ad adVar, com.applovin.exoplayer2.j.h hVar) {
            }

            public static void $default$a(d _this, com.applovin.exoplayer2.m.o oVar) {
            }

            public static void $default$a(d _this, o oVar) {
            }

            public static void $default$aa(d _this, int i2) {
            }

            public static void $default$ab(d _this, int i2) {
            }

            public static void $default$b(d _this, ak akVar) {
            }

            public static void $default$b(d _this, am amVar) {
            }

            public static void $default$b(d _this, ba baVar, int i2) {
            }

            public static void $default$cE(d _this) {
            }

            public static void $default$d(d _this, a aVar) {
            }

            public static void $default$e(d _this, int i2, boolean z) {
            }

            public static void $default$e(d _this, List list) {
            }

            public static void $default$e(d _this, boolean z, int i2) {
            }

            public static void $default$f(d _this, int i2, int i3) {
            }

            public static void $default$g(d _this, float f2) {
            }

            public static void $default$w(d _this, boolean z) {
            }

            public static void $default$y(d _this, boolean z) {
            }

            public static void $default$z(d _this, boolean z) {
            }
        }

        void A(boolean z);

        @Override // com.applovin.exoplayer2.an.b
        void Z(int i2);

        @Override // com.applovin.exoplayer2.an.b
        void a(ab abVar, int i2);

        @Override // com.applovin.exoplayer2.an.b
        void a(ac acVar);

        @Override // com.applovin.exoplayer2.an.b
        void a(ak akVar);

        @Override // com.applovin.exoplayer2.an.b
        void a(e eVar, e eVar2, int i2);

        @Override // com.applovin.exoplayer2.an.b
        void a(an anVar, c cVar);

        void a(com.applovin.exoplayer2.g.a aVar);

        @Override // com.applovin.exoplayer2.an.b
        void a(com.applovin.exoplayer2.h.ad adVar, com.applovin.exoplayer2.j.h hVar);

        void a(com.applovin.exoplayer2.m.o oVar);

        void a(o oVar);

        @Override // com.applovin.exoplayer2.an.b
        void aa(int i2);

        @Override // com.applovin.exoplayer2.an.b
        void ab(int i2);

        @Override // com.applovin.exoplayer2.an.b
        void b(ak akVar);

        @Override // com.applovin.exoplayer2.an.b
        void b(am amVar);

        @Override // com.applovin.exoplayer2.an.b
        void b(ba baVar, int i2);

        void cE();

        @Override // com.applovin.exoplayer2.an.b
        void d(a aVar);

        void e(int i2, boolean z);

        void e(List<com.applovin.exoplayer2.i.a> list);

        @Override // com.applovin.exoplayer2.an.b
        void e(boolean z, int i2);

        void f(int i2, int i3);

        void g(float f2);

        @Override // com.applovin.exoplayer2.an.b
        void w(boolean z);

        @Override // com.applovin.exoplayer2.an.b
        void y(boolean z);

        @Override // com.applovin.exoplayer2.an.b
        void z(boolean z);
    }

    void B();

    void E();

    boolean J();

    void a(int i2, long j2);

    void a(SurfaceView surfaceView);

    void a(TextureView textureView);

    void a(d dVar);

    a aA();

    int aB();

    int aC();

    void aD();

    boolean aE();

    int aF();

    boolean aG();

    long aH();

    long aI();

    long aJ();

    int aK();

    int aL();

    long aM();

    long aN();

    long aO();

    boolean aP();

    int aQ();

    int aR();

    long aS();

    long aT();

    com.applovin.exoplayer2.h.ad aU();

    com.applovin.exoplayer2.j.h aV();

    ac aW();

    ba aX();

    com.applovin.exoplayer2.m.o aY();

    am av();

    ak ax();

    Looper az();

    void b(long j2);

    void b(SurfaceView surfaceView);

    void b(TextureView textureView);

    void b(d dVar);

    List<com.applovin.exoplayer2.i.a> bd();

    void k(boolean z);

    void l(boolean z);

    boolean n(int i2);

    void u(int i2);

    boolean v();

    void x();

    void y();

    public static final class c {
        private final com.applovin.exoplayer2.l.m gH;

        public c(com.applovin.exoplayer2.l.m mVar) {
            this.gH = mVar;
        }

        public boolean X(int i2) {
            return this.gH.X(i2);
        }

        public boolean b(int... iArr) {
            return this.gH.b(iArr);
        }

        public int hashCode() {
            return this.gH.hashCode();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.gH.equals(((c) obj).gH);
            }
            return false;
        }
    }

    public static final class e implements g {
        public static final g.a<e> br = new g.a() { // from class: com.applovin.exoplayer2.an$e$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.g.a
            public final g fromBundle(Bundle bundle) {
                an.e m2;
                m2 = an.e.m(bundle);
                return m2;
            }
        };
        public final int cN;
        public final long dX;
        public final Object gK;
        public final ab gL;
        public final Object gM;
        public final int gN;
        public final long gO;
        public final int gP;
        public final int gQ;

        public e(Object obj, int i2, ab abVar, Object obj2, int i3, long j2, long j3, int i4, int i5) {
            this.gK = obj;
            this.cN = i2;
            this.gL = abVar;
            this.gM = obj2;
            this.gN = i3;
            this.dX = j2;
            this.gO = j3;
            this.gP = i4;
            this.gQ = i5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.cN == eVar.cN && this.gN == eVar.gN && this.dX == eVar.dX && this.gO == eVar.gO && this.gP == eVar.gP && this.gQ == eVar.gQ && Objects.equal(this.gK, eVar.gK) && Objects.equal(this.gM, eVar.gM) && Objects.equal(this.gL, eVar.gL);
        }

        public int hashCode() {
            return Objects.hashCode(this.gK, Integer.valueOf(this.cN), this.gL, this.gM, Integer.valueOf(this.gN), Integer.valueOf(this.cN), Long.valueOf(this.dX), Long.valueOf(this.gO), Integer.valueOf(this.gP), Integer.valueOf(this.gQ));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static e m(Bundle bundle) {
            return new e(null, bundle.getInt(t(0), -1), (ab) com.applovin.exoplayer2.l.c.a(ab.br, bundle.getBundle(t(1))), null, bundle.getInt(t(2), -1), bundle.getLong(t(3), C.TIME_UNSET), bundle.getLong(t(4), C.TIME_UNSET), bundle.getInt(t(5), -1), bundle.getInt(t(6), -1));
        }

        private static String t(int i2) {
            return Integer.toString(i2, 36);
        }
    }

    public static final class a implements g {
        private final com.applovin.exoplayer2.l.m gH;
        public static final a gG = new C0019a().cC();
        public static final g.a<a> br = new g.a() { // from class: com.applovin.exoplayer2.an$a$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.g.a
            public final g fromBundle(Bundle bundle) {
                an.a l2;
                l2 = an.a.l(bundle);
                return l2;
            }
        };

        /* renamed from: com.applovin.exoplayer2.an$a$a, reason: collision with other inner class name */
        public static final class C0019a {
            private static final int[] gI = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28};
            private final m.a gJ = new m.a();

            public C0019a Y(int i2) {
                this.gJ.fo(i2);
                return this;
            }

            public C0019a d(int i2, boolean z) {
                this.gJ.o(i2, z);
                return this;
            }

            public C0019a a(int... iArr) {
                this.gJ.h(iArr);
                return this;
            }

            public C0019a c(a aVar) {
                this.gJ.a(aVar.gH);
                return this;
            }

            public a cC() {
                return new a(this.gJ.oV());
            }
        }

        private a(com.applovin.exoplayer2.l.m mVar) {
            this.gH = mVar;
        }

        public boolean X(int i2) {
            return this.gH.X(i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                return this.gH.equals(((a) obj).gH);
            }
            return false;
        }

        public int hashCode() {
            return this.gH.hashCode();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static a l(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(t(0));
            if (integerArrayList == null) {
                return gG;
            }
            C0019a c0019a = new C0019a();
            for (int i2 = 0; i2 < integerArrayList.size(); i2++) {
                c0019a.Y(integerArrayList.get(i2).intValue());
            }
            return c0019a.cC();
        }

        private static String t(int i2) {
            return Integer.toString(i2, 36);
        }
    }
}
