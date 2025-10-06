package com.applovin.exoplayer2.p028e.p036h;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p028e.C1196z;
import com.applovin.exoplayer2.p028e.p036h.AbstractC1141h;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.e.h.i */
/* loaded from: classes.dex */
final class C1142i extends AbstractC1141h {

    /* renamed from: Cf */
    private a f3289Cf;

    /* renamed from: Cg */
    private int f3290Cg;

    /* renamed from: Ch */
    private boolean f3291Ch;

    /* renamed from: Ci */
    private C1196z.d f3292Ci;

    /* renamed from: Cj */
    private C1196z.b f3293Cj;

    /* renamed from: a */
    static int m4265a(byte b2, int i2, int i3) {
        return (b2 >> i3) & (255 >>> (8 - i2));
    }

    C1142i() {
    }

    /* renamed from: F */
    public static boolean m4264F(C1417y c1417y) {
        try {
            return C1196z.m4518a(1, c1417y, true);
        } catch (C0891ai unused) {
            return false;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p036h.AbstractC1141h
    /* renamed from: e */
    protected void mo4237e(boolean z) {
        super.mo4237e(z);
        if (z) {
            this.f3289Cf = null;
            this.f3292Ci = null;
            this.f3293Cj = null;
        }
        this.f3290Cg = 0;
        this.f3291Ch = false;
    }

    @Override // com.applovin.exoplayer2.p028e.p036h.AbstractC1141h
    /* renamed from: aG */
    protected void mo4261aG(long j2) {
        super.mo4261aG(j2);
        this.f3291Ch = j2 != 0;
        C1196z.d dVar = this.f3292Ci;
        this.f3290Cg = dVar != null ? dVar.f3767vn : 0;
    }

    @Override // com.applovin.exoplayer2.p028e.p036h.AbstractC1141h
    /* renamed from: G */
    protected long mo4235G(C1417y c1417y) {
        if ((c1417y.m6079hO()[0] & 1) == 1) {
            return -1L;
        }
        int m4266a = m4266a(c1417y.m6079hO()[0], (a) C1383a.m5792N(this.f3289Cf));
        long j2 = this.f3291Ch ? (this.f3290Cg + m4266a) / 4 : 0;
        m4267d(c1417y, j2);
        this.f3291Ch = true;
        this.f3290Cg = m4266a;
        return j2;
    }

    @Override // com.applovin.exoplayer2.p028e.p036h.AbstractC1141h
    /* renamed from: a */
    protected boolean mo4236a(C1417y c1417y, long j2, AbstractC1141h.a aVar) throws IOException {
        if (this.f3289Cf != null) {
            C1383a.checkNotNull(aVar.f3288dU);
            return false;
        }
        a m4268J = m4268J(c1417y);
        this.f3289Cf = m4268J;
        if (m4268J == null) {
            return true;
        }
        C1196z.d dVar = m4268J.f3295Ck;
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar.f3763tf);
        arrayList.add(m4268J.f3296Cl);
        aVar.f3288dU = new C1468v.a().m6711m(MimeTypes.AUDIO_VORBIS).m6684G(dVar.f3765vl).m6685H(dVar.f3764vk).m6691N(dVar.f3762mI).m6692O(dVar.f3760dM).m6703c(arrayList).m6702bT();
        return true;
    }

    /* renamed from: J */
    a m4268J(C1417y c1417y) throws IOException {
        C1196z.d dVar = this.f3292Ci;
        if (dVar == null) {
            this.f3292Ci = C1196z.m4522c(c1417y);
            return null;
        }
        C1196z.b bVar = this.f3293Cj;
        if (bVar == null) {
            this.f3293Cj = C1196z.m4525d(c1417y);
            return null;
        }
        byte[] bArr = new byte[c1417y.m6094pk()];
        System.arraycopy(c1417y.m6079hO(), 0, bArr, 0, c1417y.m6094pk());
        return new a(dVar, bVar, bArr, C1196z.m4526d(c1417y, dVar.f3762mI), C1196z.m4521bS(r4.length - 1));
    }

    /* renamed from: d */
    static void m4267d(C1417y c1417y, long j2) {
        if (c1417y.m6095pl() < c1417y.m6094pk() + 4) {
            c1417y.m6068I(Arrays.copyOf(c1417y.m6079hO(), c1417y.m6094pk() + 4));
        } else {
            c1417y.m6074fA(c1417y.m6094pk() + 4);
        }
        byte[] m6079hO = c1417y.m6079hO();
        m6079hO[c1417y.m6094pk() - 4] = (byte) (j2 & 255);
        m6079hO[c1417y.m6094pk() - 3] = (byte) ((j2 >>> 8) & 255);
        m6079hO[c1417y.m6094pk() - 2] = (byte) ((j2 >>> 16) & 255);
        m6079hO[c1417y.m6094pk() - 1] = (byte) ((j2 >>> 24) & 255);
    }

    /* renamed from: a */
    private static int m4266a(byte b2, a aVar) {
        if (!aVar.f3297Cm[m4265a(b2, aVar.f3298Cn, 1)].f3756vg) {
            return aVar.f3295Ck.f3767vn;
        }
        return aVar.f3295Ck.f3768vo;
    }

    /* renamed from: com.applovin.exoplayer2.e.h.i$a */
    static final class a {

        /* renamed from: Cj */
        public final C1196z.b f3294Cj;

        /* renamed from: Ck */
        public final C1196z.d f3295Ck;

        /* renamed from: Cl */
        public final byte[] f3296Cl;

        /* renamed from: Cm */
        public final C1196z.c[] f3297Cm;

        /* renamed from: Cn */
        public final int f3298Cn;

        public a(C1196z.d dVar, C1196z.b bVar, byte[] bArr, C1196z.c[] cVarArr, int i2) {
            this.f3295Ck = dVar;
            this.f3294Cj = bVar;
            this.f3296Cl = bArr;
            this.f3297Cm = cVarArr;
            this.f3298Cn = i2;
        }
    }
}
