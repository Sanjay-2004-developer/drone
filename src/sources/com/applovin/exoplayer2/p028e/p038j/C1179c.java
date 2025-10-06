package com.applovin.exoplayer2.p028e.p038j;

import android.util.Pair;
import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.j.c */
/* loaded from: classes.dex */
final class C1179c {
    /* renamed from: aa */
    public static C1178b m4463aa(InterfaceC1143i interfaceC1143i) throws IOException {
        byte[] bArr;
        C1383a.checkNotNull(interfaceC1143i);
        C1417y c1417y = new C1417y(16);
        if (a.m4465a(interfaceC1143i, c1417y).f3698zD != 1380533830) {
            return null;
        }
        interfaceC1143i.mo3951c(c1417y.m6079hO(), 0, 4);
        c1417y.m6077fx(0);
        int m6107px = c1417y.m6107px();
        if (m6107px != 1463899717) {
            C1409q.m6002i("WavHeaderReader", "Unsupported RIFF format: " + m6107px);
            return null;
        }
        a m4465a = a.m4465a(interfaceC1143i, c1417y);
        while (m4465a.f3698zD != 1718449184) {
            interfaceC1143i.mo3950bI((int) m4465a.f3697Gs);
            m4465a = a.m4465a(interfaceC1143i, c1417y);
        }
        C1383a.checkState(m4465a.f3697Gs >= 16);
        interfaceC1143i.mo3951c(c1417y.m6079hO(), 0, 16);
        c1417y.m6077fx(0);
        int m6100pq = c1417y.m6100pq();
        int m6100pq2 = c1417y.m6100pq();
        int m6086pE = c1417y.m6086pE();
        int m6086pE2 = c1417y.m6086pE();
        int m6100pq3 = c1417y.m6100pq();
        int m6100pq4 = c1417y.m6100pq();
        int i2 = ((int) m4465a.f3697Gs) - 16;
        if (i2 > 0) {
            byte[] bArr2 = new byte[i2];
            interfaceC1143i.mo3951c(bArr2, 0, i2);
            bArr = bArr2;
        } else {
            bArr = C1392ai.ada;
        }
        return new C1178b(m6100pq, m6100pq2, m6086pE, m6086pE2, m6100pq3, m6100pq4, bArr);
    }

    /* renamed from: ab */
    public static Pair<Long, Long> m4464ab(InterfaceC1143i interfaceC1143i) throws IOException {
        C1383a.checkNotNull(interfaceC1143i);
        interfaceC1143i.mo3953ic();
        C1417y c1417y = new C1417y(8);
        a m4465a = a.m4465a(interfaceC1143i, c1417y);
        while (m4465a.f3698zD != 1684108385) {
            if (m4465a.f3698zD != 1380533830 && m4465a.f3698zD != 1718449184) {
                C1409q.m6001h("WavHeaderReader", "Ignoring unknown WAV chunk: " + m4465a.f3698zD);
            }
            long j2 = m4465a.f3697Gs + 8;
            if (m4465a.f3698zD == 1380533830) {
                j2 = 12;
            }
            if (j2 > 2147483647L) {
                throw C0891ai.m2646p("Chunk is too large (~2GB+) to skip; id: " + m4465a.f3698zD);
            }
            interfaceC1143i.mo3949bH((int) j2);
            m4465a = a.m4465a(interfaceC1143i, c1417y);
        }
        interfaceC1143i.mo3949bH(8);
        long mo3926ie = interfaceC1143i.mo3926ie();
        long j3 = m4465a.f3697Gs + mo3926ie;
        long mo3927if = interfaceC1143i.mo3927if();
        if (mo3927if != -1 && j3 > mo3927if) {
            C1409q.m6001h("WavHeaderReader", "Data exceeds input length: " + j3 + ", " + mo3927if);
            j3 = mo3927if;
        }
        return Pair.create(Long.valueOf(mo3926ie), Long.valueOf(j3));
    }

    /* renamed from: com.applovin.exoplayer2.e.j.c$a */
    private static final class a {

        /* renamed from: Gs */
        public final long f3697Gs;

        /* renamed from: zD */
        public final int f3698zD;

        private a(int i2, long j2) {
            this.f3698zD = i2;
            this.f3697Gs = j2;
        }

        /* renamed from: a */
        public static a m4465a(InterfaceC1143i interfaceC1143i, C1417y c1417y) throws IOException {
            interfaceC1143i.mo3951c(c1417y.m6079hO(), 0, 8);
            c1417y.m6077fx(0);
            return new a(c1417y.m6107px(), c1417y.m6106pw());
        }
    }
}
