package com.applovin.exoplayer2.p040g.p041a;

import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.p040g.AbstractC1245g;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.C1222d;
import com.applovin.exoplayer2.p063l.C1416x;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: com.applovin.exoplayer2.g.a.b */
/* loaded from: classes.dex */
public final class C1214b extends AbstractC1245g {
    @Override // com.applovin.exoplayer2.p040g.AbstractC1245g
    /* renamed from: a */
    protected C1212a mo4764a(C1222d c1222d, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return m4763k(new C1416x(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }

    /* renamed from: k */
    private static C1212a m4763k(C1416x c1416x) {
        c1416x.m6055bR(12);
        int m6063pg = (c1416x.m6063pg() + c1416x.m6054bQ(12)) - 4;
        c1416x.m6055bR(44);
        c1416x.m6058fz(c1416x.m6054bQ(12));
        c1416x.m6055bR(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String str = null;
            if (c1416x.m6063pg() >= m6063pg) {
                break;
            }
            c1416x.m6055bR(48);
            int m6054bQ = c1416x.m6054bQ(8);
            c1416x.m6055bR(4);
            int m6063pg2 = c1416x.m6063pg() + c1416x.m6054bQ(12);
            String str2 = null;
            while (c1416x.m6063pg() < m6063pg2) {
                int m6054bQ2 = c1416x.m6054bQ(8);
                int m6054bQ3 = c1416x.m6054bQ(8);
                int m6063pg3 = c1416x.m6063pg() + m6054bQ3;
                if (m6054bQ2 == 2) {
                    int m6054bQ4 = c1416x.m6054bQ(16);
                    c1416x.m6055bR(8);
                    if (m6054bQ4 == 3) {
                        while (c1416x.m6063pg() < m6063pg3) {
                            str = c1416x.m6052a(c1416x.m6054bQ(8), Charsets.US_ASCII);
                            int m6054bQ5 = c1416x.m6054bQ(8);
                            for (int i2 = 0; i2 < m6054bQ5; i2++) {
                                c1416x.m6058fz(c1416x.m6054bQ(8));
                            }
                        }
                    }
                } else if (m6054bQ2 == 21) {
                    str2 = c1416x.m6052a(m6054bQ3, Charsets.US_ASCII);
                }
                c1416x.m6056fx(m6063pg3 * 8);
            }
            c1416x.m6056fx(m6063pg2 * 8);
            if (str != null && str2 != null) {
                arrayList.add(new C1213a(m6054bQ, str + str2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C1212a(arrayList);
    }
}
