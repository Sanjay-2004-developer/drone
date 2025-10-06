package com.applovin.exoplayer2.e.i;

import android.util.SparseArray;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class g implements ad.c {
    private final int jF;
    private final List<com.applovin.exoplayer2.v> zN;

    public g() {
        this(0);
    }

    public g(int i2) {
        this(i2, com.applovin.exoplayer2.common.a.s.ga());
    }

    public g(int i2, List<com.applovin.exoplayer2.v> list) {
        this.jF = i2;
        this.zN = list;
    }

    @Override // com.applovin.exoplayer2.e.i.ad.c
    public SparseArray<ad> jn() {
        return new SparseArray<>();
    }

    @Override // com.applovin.exoplayer2.e.i.ad.c
    public ad a(int i2, ad.b bVar) {
        if (i2 == 2) {
            return new t(new k(b(bVar)));
        }
        if (i2 == 3 || i2 == 4) {
            return new t(new q(bVar.dq));
        }
        if (i2 == 21) {
            return new t(new o());
        }
        if (i2 == 27) {
            if (cv(4)) {
                return null;
            }
            return new t(new m(a(bVar), cv(1), cv(8)));
        }
        if (i2 == 36) {
            return new t(new n(a(bVar)));
        }
        if (i2 != 89) {
            if (i2 != 138) {
                if (i2 == 172) {
                    return new t(new d(bVar.dq));
                }
                if (i2 != 257) {
                    if (i2 != 129) {
                        if (i2 != 130) {
                            if (i2 == 134) {
                                if (cv(16)) {
                                    return null;
                                }
                                return new y(new s(MimeTypes.APPLICATION_SCTE35));
                            }
                            if (i2 != 135) {
                                switch (i2) {
                                    case 15:
                                        if (cv(2)) {
                                            return null;
                                        }
                                        return new t(new f(false, bVar.dq));
                                    case 16:
                                        return new t(new l(b(bVar)));
                                    case 17:
                                        if (cv(2)) {
                                            return null;
                                        }
                                        return new t(new p(bVar.dq));
                                    default:
                                        return null;
                                }
                            }
                        } else if (!cv(64)) {
                            return null;
                        }
                    }
                    return new t(new b(bVar.dq));
                }
                return new y(new s("application/vnd.dvb.ait"));
            }
            return new t(new h(bVar.dq));
        }
        return new t(new i(bVar.FR));
    }

    private z a(ad.b bVar) {
        return new z(c(bVar));
    }

    private af b(ad.b bVar) {
        return new af(c(bVar));
    }

    private List<com.applovin.exoplayer2.v> c(ad.b bVar) {
        String str;
        int i2;
        List<byte[]> list;
        if (cv(32)) {
            return this.zN;
        }
        com.applovin.exoplayer2.l.y yVar = new com.applovin.exoplayer2.l.y(bVar.FT);
        List<com.applovin.exoplayer2.v> list2 = this.zN;
        while (yVar.pj() > 0) {
            int po = yVar.po();
            int il = yVar.il() + yVar.po();
            if (po == 134) {
                list2 = new ArrayList<>();
                int po2 = yVar.po() & 31;
                for (int i3 = 0; i3 < po2; i3++) {
                    String fB = yVar.fB(3);
                    int po3 = yVar.po();
                    boolean z = (po3 & 128) != 0;
                    if (z) {
                        i2 = po3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i2 = 1;
                    }
                    byte po4 = (byte) yVar.po();
                    yVar.fz(1);
                    if (z) {
                        list = com.applovin.exoplayer2.l.e.as((po4 & 64) != 0);
                    } else {
                        list = null;
                    }
                    list2.add(new v.a().m(str).j(fB).S(i2).c(list).bT());
                }
            }
            yVar.fx(il);
        }
        return list2;
    }

    private boolean cv(int i2) {
        return (i2 & this.jF) != 0;
    }
}
