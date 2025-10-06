package com.applovin.exoplayer2.p028e.p037i;

import android.net.Uri;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1133h;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.e.i.a */
/* loaded from: classes.dex */
public final class C1144a implements InterfaceC1133h {

    /* renamed from: vq */
    public static final InterfaceC1182l f3299vq = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.i.a$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            InterfaceC1133h[] m4269ih;
            m4269ih = C1144a.m4269ih();
            return m4269ih;
        }
    };

    /* renamed from: Co */
    private final C1151b f3300Co = new C1151b();

    /* renamed from: Cp */
    private final C1417y f3301Cp = new C1417y(2786);

    /* renamed from: Cq */
    private boolean f3302Cq;

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public static /* synthetic */ InterfaceC1133h[] m4269ih() {
        return new InterfaceC1133h[]{new C1144a()};
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0037, code lost:
    
        r8.mo3953ic();
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        if ((r4 - r3) < 8192) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
    
        return false;
     */
    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo3845a(com.applovin.exoplayer2.p028e.InterfaceC1143i r8) throws java.io.IOException {
        /*
            r7 = this;
            com.applovin.exoplayer2.l.y r0 = new com.applovin.exoplayer2.l.y
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L9:
            byte[] r4 = r0.m6079hO()
            r8.mo3951c(r4, r2, r1)
            r0.m6077fx(r2)
            int r4 = r0.m6103pt()
            r5 = 4801587(0x494433, float:6.728456E-39)
            if (r4 == r5) goto L5f
            r8.mo3953ic()
            r8.mo3950bI(r3)
            r4 = r3
        L23:
            r1 = 0
        L24:
            byte[] r5 = r0.m6079hO()
            r6 = 6
            r8.mo3951c(r5, r2, r6)
            r0.m6077fx(r2)
            int r5 = r0.m6099pp()
            r6 = 2935(0xb77, float:4.113E-42)
            if (r5 == r6) goto L47
            r8.mo3953ic()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.14794E-41)
            if (r1 < r5) goto L43
            return r2
        L43:
            r8.mo3950bI(r4)
            goto L23
        L47:
            r5 = 1
            int r1 = r1 + r5
            r6 = 4
            if (r1 < r6) goto L4d
            return r5
        L4d:
            byte[] r5 = r0.m6079hO()
            int r5 = com.applovin.exoplayer2.p023b.C0911b.m2898c(r5)
            r6 = -1
            if (r5 != r6) goto L59
            return r2
        L59:
            int r5 = r5 + (-6)
            r8.mo3950bI(r5)
            goto L24
        L5f:
            r4 = 3
            r0.m6078fz(r4)
            int r4 = r0.m6084pC()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r8.mo3950bI(r4)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p037i.C1144a.mo3845a(com.applovin.exoplayer2.e.i):boolean");
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f3300Co.mo4323a(interfaceC1176j, new InterfaceC1148ad.d(0, 1));
        interfaceC1176j.mo3930ig();
        interfaceC1176j.mo3929a(new InterfaceC1192v.b(C7963C.TIME_UNSET));
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        this.f3302Cq = false;
        this.f3300Co.mo4325jb();
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        int read = interfaceC1143i.read(this.f3301Cp.m6079hO(), 0, 2786);
        if (read == -1) {
            return -1;
        }
        this.f3301Cp.m6077fx(0);
        this.f3301Cp.m6074fA(read);
        if (!this.f3302Cq) {
            this.f3300Co.mo4324e(0L, 4);
            this.f3302Cq = true;
        }
        this.f3300Co.mo4322K(this.f3301Cp);
        return 0;
    }
}
