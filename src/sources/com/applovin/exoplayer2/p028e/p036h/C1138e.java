package com.applovin.exoplayer2.p028e.p036h;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p028e.C1181k;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.h.e */
/* loaded from: classes.dex */
final class C1138e {

    /* renamed from: BM */
    public int f3261BM;

    /* renamed from: BN */
    public long f3262BN;

    /* renamed from: BO */
    public long f3263BO;

    /* renamed from: BP */
    public long f3264BP;

    /* renamed from: BQ */
    public long f3265BQ;

    /* renamed from: BR */
    public int f3266BR;

    /* renamed from: BT */
    public int f3267BT;

    /* renamed from: BU */
    public int f3268BU;

    /* renamed from: bs */
    public int f3270bs;

    /* renamed from: BV */
    public final int[] f3269BV = new int[255];

    /* renamed from: uO */
    private final C1417y f3271uO = new C1417y(255);

    C1138e() {
    }

    /* renamed from: Y */
    public void m4249Y() {
        this.f3261BM = 0;
        this.f3270bs = 0;
        this.f3262BN = 0L;
        this.f3263BO = 0L;
        this.f3264BP = 0L;
        this.f3265BQ = 0L;
        this.f3266BR = 0;
        this.f3267BT = 0;
        this.f3268BU = 0;
    }

    /* renamed from: T */
    public boolean m4248T(InterfaceC1143i interfaceC1143i) throws IOException {
        return m4250c(interfaceC1143i, -1L);
    }

    /* renamed from: c */
    public boolean m4250c(InterfaceC1143i interfaceC1143i, long j2) throws IOException {
        C1383a.checkArgument(interfaceC1143i.mo3926ie() == interfaceC1143i.mo3925id());
        this.f3271uO.m6069U(4);
        while (true) {
            if ((j2 == -1 || interfaceC1143i.mo3926ie() + 4 < j2) && C1181k.m4470a(interfaceC1143i, this.f3271uO.m6079hO(), 0, 4, true)) {
                this.f3271uO.m6077fx(0);
                if (this.f3271uO.m6105pv() == 1332176723) {
                    interfaceC1143i.mo3953ic();
                    return true;
                }
                interfaceC1143i.mo3949bH(1);
            }
        }
        do {
            if (j2 != -1 && interfaceC1143i.mo3926ie() >= j2) {
                break;
            }
        } while (interfaceC1143i.mo3948bG(1) != -1);
        return false;
    }

    /* renamed from: f */
    public boolean m4251f(InterfaceC1143i interfaceC1143i, boolean z) throws IOException {
        m4249Y();
        this.f3271uO.m6069U(27);
        if (!C1181k.m4470a(interfaceC1143i, this.f3271uO.m6079hO(), 0, 27, z) || this.f3271uO.m6105pv() != 1332176723) {
            return false;
        }
        int m6098po = this.f3271uO.m6098po();
        this.f3261BM = m6098po;
        if (m6098po != 0) {
            if (z) {
                return false;
            }
            throw C0891ai.m2646p("unsupported bit stream revision");
        }
        this.f3270bs = this.f3271uO.m6098po();
        this.f3262BN = this.f3271uO.m6082pA();
        this.f3263BO = this.f3271uO.m6106pw();
        this.f3264BP = this.f3271uO.m6106pw();
        this.f3265BQ = this.f3271uO.m6106pw();
        int m6098po2 = this.f3271uO.m6098po();
        this.f3266BR = m6098po2;
        this.f3267BT = m6098po2 + 27;
        this.f3271uO.m6069U(m6098po2);
        if (!C1181k.m4470a(interfaceC1143i, this.f3271uO.m6079hO(), 0, this.f3266BR, z)) {
            return false;
        }
        for (int i2 = 0; i2 < this.f3266BR; i2++) {
            this.f3269BV[i2] = this.f3271uO.m6098po();
            this.f3268BU += this.f3269BV[i2];
        }
        return true;
    }
}
