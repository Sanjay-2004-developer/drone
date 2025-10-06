package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.E3 */
/* loaded from: assets/audience_network.dex */
public final class C4139E3 {
    public final InterfaceC4291GZ A00;
    public final InterfaceC4293Gb A01;
    public final InterfaceC4293Gb A02;
    public final InterfaceC4320H2 A03;
    public final C4365Hl A04;

    public C4139E3(InterfaceC4320H2 interfaceC4320H2, InterfaceC4293Gb interfaceC4293Gb) {
        this(interfaceC4320H2, interfaceC4293Gb, null, null, null);
    }

    public C4139E3(InterfaceC4320H2 interfaceC4320H2, InterfaceC4293Gb interfaceC4293Gb, InterfaceC4293Gb interfaceC4293Gb2, InterfaceC4291GZ interfaceC4291GZ, C4365Hl c4365Hl) {
        C4336HI.A01(interfaceC4293Gb);
        this.A03 = interfaceC4320H2;
        this.A02 = interfaceC4293Gb;
        this.A01 = interfaceC4293Gb2;
        this.A00 = interfaceC4291GZ;
        this.A04 = c4365Hl;
    }

    public final InterfaceC4320H2 A00() {
        return this.A03;
    }

    public final C5178V0 A01(boolean z) {
        InterfaceC4294Gc c5191vd;
        C5179V1 c5179v1;
        InterfaceC4293Gb interfaceC4293Gb = this.A01;
        if (interfaceC4293Gb != null) {
            c5191vd = interfaceC4293Gb.A4U();
        } else {
            c5191vd = new C5191VD();
        }
        if (z) {
            return new C5178V0(this.A03, C5192VE.A02, c5191vd, null, 1, null);
        }
        InterfaceC4291GZ interfaceC4291GZ = this.A00;
        if (interfaceC4291GZ != null) {
            c5179v1 = interfaceC4291GZ.createDataSink();
        } else {
            c5179v1 = new C5179V1(this.A03, 2097152L);
        }
        InterfaceC4294Gc A4U = this.A02.A4U();
        C4365Hl c4365Hl = this.A04;
        if (c4365Hl != null) {
            A4U = new C5183V5(A4U, c4365Hl, -1000);
        }
        InterfaceC4294Gc upstream = c5191vd;
        return new C5178V0(this.A03, A4U, upstream, c5179v1, 1, null);
    }

    public final C4365Hl A02() {
        C4365Hl c4365Hl = this.A04;
        return c4365Hl != null ? c4365Hl : new C4365Hl();
    }
}
