package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public final class E3 {
    public final GZ A00;
    public final InterfaceC0758Gb A01;
    public final InterfaceC0758Gb A02;
    public final H2 A03;
    public final C0792Hl A04;

    public E3(H2 h2, InterfaceC0758Gb interfaceC0758Gb) {
        this(h2, interfaceC0758Gb, null, null, null);
    }

    public E3(H2 h2, InterfaceC0758Gb interfaceC0758Gb, InterfaceC0758Gb interfaceC0758Gb2, GZ gz, C0792Hl c0792Hl) {
        HI.A01(interfaceC0758Gb);
        this.A03 = h2;
        this.A02 = interfaceC0758Gb;
        this.A01 = interfaceC0758Gb2;
        this.A00 = gz;
        this.A04 = c0792Hl;
    }

    public final H2 A00() {
        return this.A03;
    }

    public final V0 A01(boolean z) {
        InterfaceC0759Gc vd;
        V1 v1;
        InterfaceC0758Gb interfaceC0758Gb = this.A01;
        if (interfaceC0758Gb != null) {
            vd = interfaceC0758Gb.A4U();
        } else {
            vd = new VD();
        }
        if (z) {
            return new V0(this.A03, VE.A02, vd, null, 1, null);
        }
        GZ gz = this.A00;
        if (gz != null) {
            v1 = gz.createDataSink();
        } else {
            v1 = new V1(this.A03, 2097152L);
        }
        InterfaceC0759Gc A4U = this.A02.A4U();
        C0792Hl c0792Hl = this.A04;
        if (c0792Hl != null) {
            A4U = new V5(A4U, c0792Hl, -1000);
        }
        InterfaceC0759Gc upstream = vd;
        return new V0(this.A03, A4U, upstream, v1, 1, null);
    }

    public final C0792Hl A02() {
        C0792Hl c0792Hl = this.A04;
        return c0792Hl != null ? c0792Hl : new C0792Hl();
    }
}
