package com.applovin.exoplayer2.p040g.p047g;

import com.applovin.exoplayer2.p040g.AbstractC1245g;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.C1222d;
import com.applovin.exoplayer2.p063l.C1390ag;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.g.g.c */
/* loaded from: classes.dex */
public final class C1248c extends AbstractC1245g {

    /* renamed from: Fk */
    private final C1417y f4040Fk = new C1417y();

    /* renamed from: Kr */
    private final C1416x f4041Kr = new C1416x();

    /* renamed from: zS */
    private C1390ag f4042zS;

    @Override // com.applovin.exoplayer2.p040g.AbstractC1245g
    /* renamed from: a */
    protected C1212a mo4764a(C1222d c1222d, ByteBuffer byteBuffer) {
        C1212a.a c1250e;
        if (this.f4042zS == null || c1222d.f3958dD != this.f4042zS.m5837pU()) {
            C1390ag c1390ag = new C1390ag(c1222d.f2304rJ);
            this.f4042zS = c1390ag;
            c1390ag.m5834bs(c1222d.f2304rJ - c1222d.f3958dD);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.f4040Fk.m6081l(array, limit);
        this.f4041Kr.m6061l(array, limit);
        this.f4041Kr.m6055bR(39);
        long m6054bQ = (this.f4041Kr.m6054bQ(1) << 32) | this.f4041Kr.m6054bQ(32);
        this.f4041Kr.m6055bR(20);
        int m6054bQ2 = this.f4041Kr.m6054bQ(12);
        int m6054bQ3 = this.f4041Kr.m6054bQ(8);
        this.f4040Fk.m6078fz(14);
        if (m6054bQ3 == 0) {
            c1250e = new C1250e();
        } else if (m6054bQ3 == 255) {
            c1250e = C1246a.m4851a(this.f4040Fk, m6054bQ2, m6054bQ);
        } else if (m6054bQ3 == 4) {
            c1250e = C1251f.m4861Y(this.f4040Fk);
        } else if (m6054bQ3 == 5) {
            c1250e = C1249d.m4854a(this.f4040Fk, m6054bQ, this.f4042zS);
        } else {
            c1250e = m6054bQ3 != 6 ? null : C1252g.m4874b(this.f4040Fk, m6054bQ, this.f4042zS);
        }
        return c1250e == null ? new C1212a(new C1212a.a[0]) : new C1212a(c1250e);
    }
}
