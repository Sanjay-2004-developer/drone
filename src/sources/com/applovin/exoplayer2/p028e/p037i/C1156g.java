package com.applovin.exoplayer2.p028e.p037i;

import android.util.SparseArray;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1397e;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.e.i.g */
/* loaded from: classes.dex */
public final class C1156g implements InterfaceC1148ad.c {

    /* renamed from: jF */
    private final int f3421jF;

    /* renamed from: zN */
    private final List<C1468v> f3422zN;

    public C1156g() {
        this(0);
    }

    public C1156g(int i2) {
        this(i2, AbstractC0992s.m3514ga());
    }

    public C1156g(int i2, List<C1468v> list) {
        this.f3421jF = i2;
        this.f3422zN = list;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad.c
    /* renamed from: jn */
    public SparseArray<InterfaceC1148ad> mo4308jn() {
        return new SparseArray<>();
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad.c
    /* renamed from: a */
    public InterfaceC1148ad mo4307a(int i2, InterfaceC1148ad.b bVar) {
        if (i2 == 2) {
            return new C1169t(new C1160k(m4356b(bVar)));
        }
        if (i2 == 3 || i2 == 4) {
            return new C1169t(new C1166q(bVar.f3348dq));
        }
        if (i2 == 21) {
            return new C1169t(new C1164o());
        }
        if (i2 == 27) {
            if (m4358cv(4)) {
                return null;
            }
            return new C1169t(new C1162m(m4355a(bVar), m4358cv(1), m4358cv(8)));
        }
        if (i2 == 36) {
            return new C1169t(new C1163n(m4355a(bVar)));
        }
        if (i2 != 89) {
            if (i2 != 138) {
                if (i2 == 172) {
                    return new C1169t(new C1153d(bVar.f3348dq));
                }
                if (i2 != 257) {
                    if (i2 != 129) {
                        if (i2 != 130) {
                            if (i2 == 134) {
                                if (m4358cv(16)) {
                                    return null;
                                }
                                return new C1174y(new C1168s(MimeTypes.APPLICATION_SCTE35));
                            }
                            if (i2 != 135) {
                                switch (i2) {
                                    case 15:
                                        if (m4358cv(2)) {
                                            return null;
                                        }
                                        return new C1169t(new C1155f(false, bVar.f3348dq));
                                    case 16:
                                        return new C1169t(new C1161l(m4356b(bVar)));
                                    case 17:
                                        if (m4358cv(2)) {
                                            return null;
                                        }
                                        return new C1169t(new C1165p(bVar.f3348dq));
                                    default:
                                        return null;
                                }
                            }
                        } else if (!m4358cv(64)) {
                            return null;
                        }
                    }
                    return new C1169t(new C1151b(bVar.f3348dq));
                }
                return new C1174y(new C1168s("application/vnd.dvb.ait"));
            }
            return new C1169t(new C1157h(bVar.f3348dq));
        }
        return new C1169t(new C1158i(bVar.f3346FR));
    }

    /* renamed from: a */
    private C1175z m4355a(InterfaceC1148ad.b bVar) {
        return new C1175z(m4357c(bVar));
    }

    /* renamed from: b */
    private C1150af m4356b(InterfaceC1148ad.b bVar) {
        return new C1150af(m4357c(bVar));
    }

    /* renamed from: c */
    private List<C1468v> m4357c(InterfaceC1148ad.b bVar) {
        String str;
        int i2;
        List<byte[]> list;
        if (m4358cv(32)) {
            return this.f3422zN;
        }
        C1417y c1417y = new C1417y(bVar.f3347FT);
        List<C1468v> list2 = this.f3422zN;
        while (c1417y.m6093pj() > 0) {
            int m6098po = c1417y.m6098po();
            int m6080il = c1417y.m6080il() + c1417y.m6098po();
            if (m6098po == 134) {
                list2 = new ArrayList<>();
                int m6098po2 = c1417y.m6098po() & 31;
                for (int i3 = 0; i3 < m6098po2; i3++) {
                    String m6075fB = c1417y.m6075fB(3);
                    int m6098po3 = c1417y.m6098po();
                    boolean z = (m6098po3 & 128) != 0;
                    if (z) {
                        i2 = m6098po3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i2 = 1;
                    }
                    byte m6098po4 = (byte) c1417y.m6098po();
                    c1417y.m6078fz(1);
                    if (z) {
                        list = C1397e.m5941as((m6098po4 & 64) != 0);
                    } else {
                        list = null;
                    }
                    list2.add(new C1468v.a().m6711m(str).m6708j(m6075fB).m6696S(i2).m6703c(list).m6702bT());
                }
            }
            c1417y.m6077fx(m6080il);
        }
        return list2;
    }

    /* renamed from: cv */
    private boolean m4358cv(int i2) {
        return (i2 & this.f3421jF) != 0;
    }
}
