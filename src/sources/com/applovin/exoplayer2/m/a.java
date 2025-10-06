package com.applovin.exoplayer2.m;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.l.v;
import com.applovin.exoplayer2.l.y;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class a {
    public final float acy;
    public final List<byte[]> dB;
    public final int dE;
    public final String dw;
    public final int height;
    public final int wo;

    public static a as(y yVar) throws ai {
        String str;
        int i2;
        int i3;
        float f2;
        try {
            yVar.fz(4);
            int po = (yVar.po() & 3) + 1;
            if (po == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int po2 = yVar.po() & 31;
            for (int i4 = 0; i4 < po2; i4++) {
                arrayList.add(at(yVar));
            }
            int po3 = yVar.po();
            for (int i5 = 0; i5 < po3; i5++) {
                arrayList.add(at(yVar));
            }
            if (po2 > 0) {
                v.b n2 = v.n((byte[]) arrayList.get(0), po, ((byte[]) arrayList.get(0)).length);
                int i6 = n2.dE;
                int i7 = n2.height;
                float f3 = n2.acy;
                str = com.applovin.exoplayer2.l.e.i(n2.acv, n2.acw, n2.acx);
                i2 = i6;
                i3 = i7;
                f2 = f3;
            } else {
                str = null;
                i2 = -1;
                i3 = -1;
                f2 = 1.0f;
            }
            return new a(arrayList, po, i2, i3, f2, str);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw ai.c("Error parsing AVC config", e2);
        }
    }

    private a(List<byte[]> list, int i2, int i3, int i4, float f2, String str) {
        this.dB = list;
        this.wo = i2;
        this.dE = i3;
        this.height = i4;
        this.acy = f2;
        this.dw = str;
    }

    private static byte[] at(y yVar) {
        int pp = yVar.pp();
        int il = yVar.il();
        yVar.fz(pp);
        return com.applovin.exoplayer2.l.e.m(yVar.hO(), il, pp);
    }
}
