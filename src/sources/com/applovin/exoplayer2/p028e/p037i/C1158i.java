package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.e.i.i */
/* loaded from: classes.dex */
public final class C1158i implements InterfaceC1159j {

    /* renamed from: CW */
    private final List<InterfaceC1148ad.a> f3434CW;

    /* renamed from: CX */
    private final InterfaceC1194x[] f3435CX;

    /* renamed from: CY */
    private boolean f3436CY;

    /* renamed from: CZ */
    private int f3437CZ;

    /* renamed from: Da */
    private long f3438Da = C7963C.TIME_UNSET;

    /* renamed from: xJ */
    private int f3439xJ;

    public C1158i(List<InterfaceC1148ad.a> list) {
        this.f3434CW = list;
        this.f3435CX = new InterfaceC1194x[list.size()];
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jb */
    public void mo4325jb() {
        this.f3436CY = false;
        this.f3438Da = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: a */
    public void mo4323a(InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        for (int i2 = 0; i2 < this.f3435CX.length; i2++) {
            InterfaceC1148ad.a aVar = this.f3434CW.get(i2);
            dVar.m4311jy();
            InterfaceC1194x mo3931y = interfaceC1176j.mo3931y(dVar.m4312jz(), 3);
            mo3931y.mo4061j(new C1468v.a().m6706g(dVar.m4310jA()).m6711m(MimeTypes.APPLICATION_DVBSUBS).m6703c(Collections.singletonList(aVar.f3343FQ)).m6708j(aVar.f3345dq).m6702bT());
            this.f3435CX[i2] = mo3931y;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: e */
    public void mo4324e(long j2, int i2) {
        if ((i2 & 4) == 0) {
            return;
        }
        this.f3436CY = true;
        if (j2 != C7963C.TIME_UNSET) {
            this.f3438Da = j2;
        }
        this.f3439xJ = 0;
        this.f3437CZ = 2;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jc */
    public void mo4326jc() {
        if (this.f3436CY) {
            if (this.f3438Da != C7963C.TIME_UNSET) {
                for (InterfaceC1194x interfaceC1194x : this.f3435CX) {
                    interfaceC1194x.mo4058a(this.f3438Da, 1, this.f3439xJ, 0, null);
                }
            }
            this.f3436CY = false;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: K */
    public void mo4322K(C1417y c1417y) {
        if (this.f3436CY) {
            if (this.f3437CZ != 2 || m4362o(c1417y, 32)) {
                if (this.f3437CZ != 1 || m4362o(c1417y, 0)) {
                    int m6080il = c1417y.m6080il();
                    int m6093pj = c1417y.m6093pj();
                    for (InterfaceC1194x interfaceC1194x : this.f3435CX) {
                        c1417y.m6077fx(m6080il);
                        interfaceC1194x.mo4060c(c1417y, m6093pj);
                    }
                    this.f3439xJ += m6093pj;
                }
            }
        }
    }

    /* renamed from: o */
    private boolean m4362o(C1417y c1417y, int i2) {
        if (c1417y.m6093pj() == 0) {
            return false;
        }
        if (c1417y.m6098po() != i2) {
            this.f3436CY = false;
        }
        this.f3437CZ--;
        return this.f3436CY;
    }
}
