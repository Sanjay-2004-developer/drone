package com.applovin.exoplayer2.m;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.l.v;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.l.z;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class f {
    public final List<byte[]> dB;
    public final String dw;
    public final int wo;

    public static f av(y yVar) throws ai {
        try {
            yVar.fz(21);
            int po = yVar.po() & 3;
            int po2 = yVar.po();
            int il = yVar.il();
            int i2 = 0;
            for (int i3 = 0; i3 < po2; i3++) {
                yVar.fz(1);
                int pp = yVar.pp();
                for (int i4 = 0; i4 < pp; i4++) {
                    int pp2 = yVar.pp();
                    i2 += pp2 + 4;
                    yVar.fz(pp2);
                }
            }
            yVar.fx(il);
            byte[] bArr = new byte[i2];
            String str = null;
            int i5 = 0;
            for (int i6 = 0; i6 < po2; i6++) {
                int po3 = yVar.po() & 127;
                int pp3 = yVar.pp();
                for (int i7 = 0; i7 < pp3; i7++) {
                    int pp4 = yVar.pp();
                    System.arraycopy(v.abK, 0, bArr, i5, v.abK.length);
                    int length = i5 + v.abK.length;
                    System.arraycopy(yVar.hO(), yVar.il(), bArr, length, pp4);
                    if (po3 == 33 && i7 == 0) {
                        str = com.applovin.exoplayer2.l.e.c(new z(bArr, length, length + pp4));
                    }
                    i5 = length + pp4;
                    yVar.fz(pp4);
                }
            }
            return new f(i2 == 0 ? null : Collections.singletonList(bArr), po + 1, str);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw ai.c("Error parsing HEVC config", e2);
        }
    }

    private f(List<byte[]> list, int i2, String str) {
        this.dB = list;
        this.wo = i2;
        this.dw = str;
    }
}
