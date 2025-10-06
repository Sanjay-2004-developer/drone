package com.applovin.exoplayer2.e.j;

import android.util.Pair;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import java.io.IOException;

/* loaded from: classes.dex */
final class c {
    public static b aa(i iVar) throws IOException {
        byte[] bArr;
        com.applovin.exoplayer2.l.a.checkNotNull(iVar);
        y yVar = new y(16);
        if (a.a(iVar, yVar).zD != 1380533830) {
            return null;
        }
        iVar.c(yVar.hO(), 0, 4);
        yVar.fx(0);
        int px = yVar.px();
        if (px != 1463899717) {
            q.i("WavHeaderReader", "Unsupported RIFF format: " + px);
            return null;
        }
        a a2 = a.a(iVar, yVar);
        while (a2.zD != 1718449184) {
            iVar.bI((int) a2.Gs);
            a2 = a.a(iVar, yVar);
        }
        com.applovin.exoplayer2.l.a.checkState(a2.Gs >= 16);
        iVar.c(yVar.hO(), 0, 16);
        yVar.fx(0);
        int pq = yVar.pq();
        int pq2 = yVar.pq();
        int pE = yVar.pE();
        int pE2 = yVar.pE();
        int pq3 = yVar.pq();
        int pq4 = yVar.pq();
        int i2 = ((int) a2.Gs) - 16;
        if (i2 > 0) {
            byte[] bArr2 = new byte[i2];
            iVar.c(bArr2, 0, i2);
            bArr = bArr2;
        } else {
            bArr = ai.ada;
        }
        return new b(pq, pq2, pE, pE2, pq3, pq4, bArr);
    }

    public static Pair<Long, Long> ab(i iVar) throws IOException {
        com.applovin.exoplayer2.l.a.checkNotNull(iVar);
        iVar.ic();
        y yVar = new y(8);
        a a2 = a.a(iVar, yVar);
        while (a2.zD != 1684108385) {
            if (a2.zD != 1380533830 && a2.zD != 1718449184) {
                q.h("WavHeaderReader", "Ignoring unknown WAV chunk: " + a2.zD);
            }
            long j2 = a2.Gs + 8;
            if (a2.zD == 1380533830) {
                j2 = 12;
            }
            if (j2 > 2147483647L) {
                throw com.applovin.exoplayer2.ai.p("Chunk is too large (~2GB+) to skip; id: " + a2.zD);
            }
            iVar.bH((int) j2);
            a2 = a.a(iVar, yVar);
        }
        iVar.bH(8);
        long ie = iVar.ie();
        long j3 = a2.Gs + ie;
        long mo123if = iVar.mo123if();
        if (mo123if != -1 && j3 > mo123if) {
            q.h("WavHeaderReader", "Data exceeds input length: " + j3 + ", " + mo123if);
            j3 = mo123if;
        }
        return Pair.create(Long.valueOf(ie), Long.valueOf(j3));
    }

    private static final class a {
        public final long Gs;
        public final int zD;

        private a(int i2, long j2) {
            this.zD = i2;
            this.Gs = j2;
        }

        public static a a(i iVar, y yVar) throws IOException {
            iVar.c(yVar.hO(), 0, 8);
            yVar.fx(0);
            return new a(yVar.px(), yVar.pw());
        }
    }
}
