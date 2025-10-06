package com.applovin.exoplayer2.p028e.p036h;

import android.net.Uri;
import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1133h;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.e.h.c */
/* loaded from: classes.dex */
public class C1136c implements InterfaceC1133h {

    /* renamed from: vq */
    public static final InterfaceC1182l f3252vq = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.h.c$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            InterfaceC1133h[] m4241ih;
            m4241ih = C1136c.m4241ih();
            return m4241ih;
        }
    };

    /* renamed from: BG */
    private InterfaceC1176j f3253BG;

    /* renamed from: BH */
    private boolean f3254BH;

    /* renamed from: Bu */
    private AbstractC1141h f3255Bu;

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public static /* synthetic */ InterfaceC1133h[] m4241ih() {
        return new InterfaceC1133h[]{new C1136c()};
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public boolean mo3845a(InterfaceC1143i interfaceC1143i) throws IOException {
        try {
            return m4240R(interfaceC1143i);
        } catch (C0891ai unused) {
            return false;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f3253BG = interfaceC1176j;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        AbstractC1141h abstractC1141h = this.f3255Bu;
        if (abstractC1141h != null) {
            abstractC1141h.m4263o(j2, j3);
        }
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        C1383a.m5792N(this.f3253BG);
        if (this.f3255Bu == null) {
            if (!m4240R(interfaceC1143i)) {
                throw C0891ai.m2645c("Failed to determine bitstream type", null);
            }
            interfaceC1143i.mo3953ic();
        }
        if (!this.f3254BH) {
            InterfaceC1194x mo3931y = this.f3253BG.mo3931y(0, 1);
            this.f3253BG.mo3930ig();
            this.f3255Bu.m4258a(this.f3253BG, mo3931y);
            this.f3254BH = true;
        }
        return this.f3255Bu.m4262b(interfaceC1143i, c1191u);
    }

    /* renamed from: R */
    private boolean m4240R(InterfaceC1143i interfaceC1143i) throws IOException {
        C1138e c1138e = new C1138e();
        if (c1138e.m4251f(interfaceC1143i, true) && (c1138e.f3270bs & 2) == 2) {
            int min = Math.min(c1138e.f3268BU, 8);
            C1417y c1417y = new C1417y(min);
            interfaceC1143i.mo3951c(c1417y.m6079hO(), 0, min);
            if (C1135b.m4233F(m4239I(c1417y))) {
                this.f3255Bu = new C1135b();
            } else if (C1142i.m4264F(m4239I(c1417y))) {
                this.f3255Bu = new C1142i();
            } else if (C1140g.m4253F(m4239I(c1417y))) {
                this.f3255Bu = new C1140g();
            }
            return true;
        }
        return false;
    }

    /* renamed from: I */
    private static C1417y m4239I(C1417y c1417y) {
        c1417y.m6077fx(0);
        return c1417y;
    }
}
