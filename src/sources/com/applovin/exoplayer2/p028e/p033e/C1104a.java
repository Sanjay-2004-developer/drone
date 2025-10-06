package com.applovin.exoplayer2.p028e.p033e;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p063l.C1383a;
import java.io.IOException;
import java.util.ArrayDeque;

/* renamed from: com.applovin.exoplayer2.e.e.a */
/* loaded from: classes.dex */
final class C1104a implements InterfaceC1106c {

    /* renamed from: vw */
    private final byte[] f2872vw = new byte[8];

    /* renamed from: wK */
    private final ArrayDeque<a> f2873wK = new ArrayDeque<>();

    /* renamed from: wL */
    private final C1109f f2874wL = new C1109f();

    /* renamed from: wM */
    private InterfaceC1105b f2875wM;

    /* renamed from: wN */
    private int f2876wN;

    /* renamed from: wO */
    private int f2877wO;

    /* renamed from: wP */
    private long f2878wP;

    @Override // com.applovin.exoplayer2.p028e.p033e.InterfaceC1106c
    /* renamed from: a */
    public void mo3960a(InterfaceC1105b interfaceC1105b) {
        this.f2875wM = interfaceC1105b;
    }

    @Override // com.applovin.exoplayer2.p028e.p033e.InterfaceC1106c
    /* renamed from: Y */
    public void mo3959Y() {
        this.f2876wN = 0;
        this.f2873wK.clear();
        this.f2874wL.m4026Y();
    }

    @Override // com.applovin.exoplayer2.p028e.p033e.InterfaceC1106c
    /* renamed from: y */
    public boolean mo3961y(InterfaceC1143i interfaceC1143i) throws IOException {
        C1383a.m5792N(this.f2875wM);
        while (true) {
            a peek = this.f2873wK.peek();
            if (peek == null || interfaceC1143i.mo3926ie() < peek.f2880wQ) {
                if (this.f2876wN == 0) {
                    long m4027a = this.f2874wL.m4027a(interfaceC1143i, true, false, 4);
                    if (m4027a == -2) {
                        m4027a = m3958z(interfaceC1143i);
                    }
                    if (m4027a == -1) {
                        return false;
                    }
                    this.f2877wO = (int) m4027a;
                    this.f2876wN = 1;
                }
                if (this.f2876wN == 1) {
                    this.f2878wP = this.f2874wL.m4027a(interfaceC1143i, false, true, 8);
                    this.f2876wN = 2;
                }
                int mo3967bX = this.f2875wM.mo3967bX(this.f2877wO);
                if (mo3967bX != 0) {
                    if (mo3967bX == 1) {
                        long mo3926ie = interfaceC1143i.mo3926ie();
                        this.f2873wK.push(new a(this.f2877wO, this.f2878wP + mo3926ie));
                        this.f2875wM.mo3971f(this.f2877wO, mo3926ie, this.f2878wP);
                        this.f2876wN = 0;
                        return true;
                    }
                    if (mo3967bX == 2) {
                        long j2 = this.f2878wP;
                        if (j2 > 8) {
                            throw C0891ai.m2645c("Invalid integer size: " + this.f2878wP, null);
                        }
                        this.f2875wM.mo3970e(this.f2877wO, m3955e(interfaceC1143i, (int) j2));
                        this.f2876wN = 0;
                        return true;
                    }
                    if (mo3967bX == 3) {
                        long j3 = this.f2878wP;
                        if (j3 > 2147483647L) {
                            throw C0891ai.m2645c("String element size: " + this.f2878wP, null);
                        }
                        this.f2875wM.mo3966b(this.f2877wO, m3957g(interfaceC1143i, (int) j3));
                        this.f2876wN = 0;
                        return true;
                    }
                    if (mo3967bX == 4) {
                        this.f2875wM.mo3964a(this.f2877wO, (int) this.f2878wP, interfaceC1143i);
                        this.f2876wN = 0;
                        return true;
                    }
                    if (mo3967bX == 5) {
                        long j4 = this.f2878wP;
                        if (j4 != 4 && j4 != 8) {
                            throw C0891ai.m2645c("Invalid float size: " + this.f2878wP, null);
                        }
                        this.f2875wM.mo3965b(this.f2877wO, m3956f(interfaceC1143i, (int) j4));
                        this.f2876wN = 0;
                        return true;
                    }
                    throw C0891ai.m2645c("Invalid element type " + mo3967bX, null);
                }
                interfaceC1143i.mo3949bH((int) this.f2878wP);
                this.f2876wN = 0;
            } else {
                this.f2875wM.mo3969bZ(this.f2873wK.pop().f2879wO);
                return true;
            }
        }
    }

    /* renamed from: z */
    private long m3958z(InterfaceC1143i interfaceC1143i) throws IOException {
        interfaceC1143i.mo3953ic();
        while (true) {
            interfaceC1143i.mo3951c(this.f2872vw, 0, 4);
            int m4025cd = C1109f.m4025cd(this.f2872vw[0]);
            if (m4025cd != -1 && m4025cd <= 4) {
                int m4024b = (int) C1109f.m4024b(this.f2872vw, m4025cd, false);
                if (this.f2875wM.mo3968bY(m4024b)) {
                    interfaceC1143i.mo3949bH(m4025cd);
                    return m4024b;
                }
            }
            interfaceC1143i.mo3949bH(1);
        }
    }

    /* renamed from: e */
    private long m3955e(InterfaceC1143i interfaceC1143i, int i2) throws IOException {
        interfaceC1143i.mo3944a(this.f2872vw, 0, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 = (j2 << 8) | (this.f2872vw[i3] & 255);
        }
        return j2;
    }

    /* renamed from: f */
    private double m3956f(InterfaceC1143i interfaceC1143i, int i2) throws IOException {
        long m3955e = m3955e(interfaceC1143i, i2);
        if (i2 == 4) {
            return Float.intBitsToFloat((int) m3955e);
        }
        return Double.longBitsToDouble(m3955e);
    }

    /* renamed from: g */
    private static String m3957g(InterfaceC1143i interfaceC1143i, int i2) throws IOException {
        if (i2 == 0) {
            return "";
        }
        byte[] bArr = new byte[i2];
        interfaceC1143i.mo3944a(bArr, 0, i2);
        while (i2 > 0 && bArr[i2 - 1] == 0) {
            i2--;
        }
        return new String(bArr, 0, i2);
    }

    /* renamed from: com.applovin.exoplayer2.e.e.a$a */
    private static final class a {

        /* renamed from: wO */
        private final int f2879wO;

        /* renamed from: wQ */
        private final long f2880wQ;

        private a(int i2, long j2) {
            this.f2879wO = i2;
            this.f2880wQ = j2;
        }
    }
}
