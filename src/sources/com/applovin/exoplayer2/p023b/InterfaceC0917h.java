package com.applovin.exoplayer2.p023b;

import com.applovin.exoplayer2.C0895am;
import com.applovin.exoplayer2.C1468v;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.b.h */
/* loaded from: classes.dex */
public interface InterfaceC0917h {

    /* renamed from: com.applovin.exoplayer2.b.h$c */
    public interface c {

        /* renamed from: com.applovin.exoplayer2.b.h$c$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$E(c _this, long j2) {
            }

            public static void $default$F(c _this, long j2) {
            }

            public static void $default$b(c _this, Exception exc) {
            }

            public static void $default$dR(c _this) {
            }
        }

        /* renamed from: A */
        void mo2973A(boolean z);

        /* renamed from: E */
        void mo2974E(long j2);

        /* renamed from: F */
        void mo2975F(long j2);

        /* renamed from: b */
        void mo2976b(Exception exc);

        /* renamed from: dQ */
        void mo2977dQ();

        /* renamed from: dR */
        void mo2978dR();

        /* renamed from: e */
        void mo2979e(int i2, long j2, long j3);
    }

    /* renamed from: F */
    long mo2950F(boolean z);

    /* renamed from: G */
    void mo2951G(boolean z);

    /* renamed from: Y */
    void mo2952Y();

    /* renamed from: a */
    void mo2953a(C0895am c0895am);

    /* renamed from: a */
    void mo2954a(C0913d c0913d);

    /* renamed from: a */
    void mo2955a(c cVar);

    /* renamed from: a */
    void mo2956a(C0920k c0920k);

    /* renamed from: a */
    void mo2957a(C1468v c1468v, int i2, int[] iArr) throws a;

    /* renamed from: a */
    boolean mo2958a(ByteBuffer byteBuffer, long j2, int i2) throws b, e;

    /* renamed from: av */
    C0895am mo2959av();

    /* renamed from: aw */
    void mo2960aw(int i2);

    /* renamed from: cR */
    boolean mo2961cR();

    /* renamed from: d */
    boolean mo2962d(C1468v c1468v);

    /* renamed from: dI */
    void mo2963dI();

    /* renamed from: dJ */
    void mo2964dJ();

    /* renamed from: dK */
    void mo2965dK();

    /* renamed from: dL */
    void mo2966dL() throws e;

    /* renamed from: dM */
    boolean mo2967dM();

    /* renamed from: dN */
    void mo2968dN();

    /* renamed from: dO */
    void mo2969dO();

    /* renamed from: dP */
    void mo2970dP();

    /* renamed from: e */
    int mo2971e(C1468v c1468v);

    /* renamed from: h */
    void mo2972h(float f2);

    void pause();

    /* renamed from: com.applovin.exoplayer2.b.h$a */
    public static final class a extends Exception {

        /* renamed from: dU */
        public final C1468v f1993dU;

        public a(Throwable th, C1468v c1468v) {
            super(th);
            this.f1993dU = c1468v;
        }

        public a(String str, C1468v c1468v) {
            super(str);
            this.f1993dU = c1468v;
        }
    }

    /* renamed from: com.applovin.exoplayer2.b.h$b */
    public static final class b extends Exception {

        /* renamed from: by */
        public final boolean f1994by;

        /* renamed from: dU */
        public final C1468v f1995dU;

        /* renamed from: jU */
        public final int f1996jU;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public b(int r3, int r4, int r5, int r6, com.applovin.exoplayer2.C1468v r7, boolean r8, java.lang.Exception r9) {
            /*
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AudioTrack init failed "
                r0.<init>(r1)
                r0.append(r3)
                java.lang.String r1 = " Config("
                r0.append(r1)
                r0.append(r4)
                java.lang.String r4 = ", "
                r0.append(r4)
                r0.append(r5)
                r0.append(r4)
                r0.append(r6)
                java.lang.String r4 = ")"
                r0.append(r4)
                if (r8 == 0) goto L2a
                java.lang.String r4 = " (recoverable)"
                goto L2c
            L2a:
                java.lang.String r4 = ""
            L2c:
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                r2.<init>(r4, r9)
                r2.f1996jU = r3
                r2.f1994by = r8
                r2.f1995dU = r7
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p023b.InterfaceC0917h.b.<init>(int, int, int, int, com.applovin.exoplayer2.v, boolean, java.lang.Exception):void");
        }
    }

    /* renamed from: com.applovin.exoplayer2.b.h$e */
    public static final class e extends Exception {

        /* renamed from: by */
        public final boolean f1999by;

        /* renamed from: dU */
        public final C1468v f2000dU;
        public final int errorCode;

        public e(int i2, C1468v c1468v, boolean z) {
            super("AudioTrack write failed: " + i2);
            this.f1999by = z;
            this.errorCode = i2;
            this.f2000dU = c1468v;
        }
    }

    /* renamed from: com.applovin.exoplayer2.b.h$d */
    public static final class d extends Exception {

        /* renamed from: jV */
        public final long f1997jV;

        /* renamed from: jW */
        public final long f1998jW;

        public d(long j2, long j3) {
            super("Unexpected audio track timestamp discontinuity: expected " + j3 + ", got " + j2);
            this.f1997jV = j2;
            this.f1998jW = j3;
        }
    }
}
