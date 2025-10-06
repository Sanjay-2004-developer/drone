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

/* renamed from: com.applovin.exoplayer2.e.i.c */
/* loaded from: classes.dex */
public final class C1152c implements InterfaceC1133h {

    /* renamed from: vq */
    public static final InterfaceC1182l f3369vq = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.i.c$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            InterfaceC1133h[] m4327ih;
            m4327ih = C1152c.m4327ih();
            return m4327ih;
        }
    };

    /* renamed from: Cq */
    private boolean f3371Cq;

    /* renamed from: Cx */
    private final C1153d f3372Cx = new C1153d();

    /* renamed from: Cp */
    private final C1417y f3370Cp = new C1417y(16384);

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public static /* synthetic */ InterfaceC1133h[] m4327ih() {
        return new InterfaceC1133h[]{new C1152c()};
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        r9.mo3953ic();
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if ((r4 - r3) < 8192) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        return false;
     */
    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo3845a(com.applovin.exoplayer2.p028e.InterfaceC1143i r9) throws java.io.IOException {
        /*
            r8 = this;
            com.applovin.exoplayer2.l.y r0 = new com.applovin.exoplayer2.l.y
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L9:
            byte[] r4 = r0.m6079hO()
            r9.mo3951c(r4, r2, r1)
            r0.m6077fx(r2)
            int r4 = r0.m6103pt()
            r5 = 4801587(0x494433, float:6.728456E-39)
            if (r4 == r5) goto L65
            r9.mo3953ic()
            r9.mo3950bI(r3)
            r4 = r3
        L23:
            r1 = 0
        L24:
            byte[] r5 = r0.m6079hO()
            r6 = 7
            r9.mo3951c(r5, r2, r6)
            r0.m6077fx(r2)
            int r5 = r0.m6099pp()
            r6 = 44096(0xac40, float:6.1792E-41)
            if (r5 == r6) goto L4d
            r6 = 44097(0xac41, float:6.1793E-41)
            if (r5 == r6) goto L4d
            r9.mo3953ic()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.14794E-41)
            if (r1 < r5) goto L49
            return r2
        L49:
            r9.mo3950bI(r4)
            goto L23
        L4d:
            r6 = 1
            int r1 = r1 + r6
            r7 = 4
            if (r1 < r7) goto L53
            return r6
        L53:
            byte[] r6 = r0.m6079hO()
            int r5 = com.applovin.exoplayer2.p023b.C0912c.m2904b(r6, r5)
            r6 = -1
            if (r5 != r6) goto L5f
            return r2
        L5f:
            int r5 = r5 + (-7)
            r9.mo3950bI(r5)
            goto L24
        L65:
            r4 = 3
            r0.m6078fz(r4)
            int r4 = r0.m6084pC()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r9.mo3950bI(r4)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p037i.C1152c.mo3845a(com.applovin.exoplayer2.e.i):boolean");
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f3372Cx.mo4323a(interfaceC1176j, new InterfaceC1148ad.d(0, 1));
        interfaceC1176j.mo3930ig();
        interfaceC1176j.mo3929a(new InterfaceC1192v.b(C7963C.TIME_UNSET));
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        this.f3371Cq = false;
        this.f3372Cx.mo4325jb();
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        int read = interfaceC1143i.read(this.f3370Cp.m6079hO(), 0, 16384);
        if (read == -1) {
            return -1;
        }
        this.f3370Cp.m6077fx(0);
        this.f3370Cp.m6074fA(read);
        if (!this.f3371Cq) {
            this.f3372Cx.mo4324e(0L, 4);
            this.f3371Cq = true;
        }
        this.f3372Cx.mo4322K(this.f3370Cp);
        return 0;
    }
}
