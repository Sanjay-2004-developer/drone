package com.applovin.exoplayer2.p028e.p029a;

import android.net.Uri;
import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p028e.C1097d;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1133h;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p062k.InterfaceC1362g;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.e.a.a */
/* loaded from: classes.dex */
public final class C1087a implements InterfaceC1133h {

    /* renamed from: vs */
    private static final int[] f2748vs;

    /* renamed from: vv */
    private static final int f2751vv;

    /* renamed from: jF */
    private final int f2752jF;

    /* renamed from: vA */
    private int f2753vA;

    /* renamed from: vB */
    private boolean f2754vB;

    /* renamed from: vC */
    private long f2755vC;

    /* renamed from: vD */
    private int f2756vD;

    /* renamed from: vE */
    private int f2757vE;

    /* renamed from: vF */
    private long f2758vF;

    /* renamed from: vG */
    private InterfaceC1176j f2759vG;

    /* renamed from: vH */
    private InterfaceC1194x f2760vH;

    /* renamed from: vI */
    private InterfaceC1192v f2761vI;

    /* renamed from: vJ */
    private boolean f2762vJ;

    /* renamed from: vw */
    private final byte[] f2763vw;

    /* renamed from: vx */
    private boolean f2764vx;

    /* renamed from: vy */
    private long f2765vy;

    /* renamed from: vz */
    private int f2766vz;

    /* renamed from: vq */
    public static final InterfaceC1182l f2746vq = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.a.a$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            InterfaceC1133h[] m3841ih;
            m3841ih = C1087a.m3841ih();
            return m3841ih;
        }
    };

    /* renamed from: vr */
    private static final int[] f2747vr = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: vt */
    private static final byte[] f2749vt = C1392ai.m5887bk("#!AMR\n");

    /* renamed from: vu */
    private static final byte[] f2750vu = C1392ai.m5887bk("#!AMR-WB\n");

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public void release() {
    }

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f2748vs = iArr;
        f2751vv = iArr[8];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public static /* synthetic */ InterfaceC1133h[] m3841ih() {
        return new InterfaceC1133h[]{new C1087a()};
    }

    public C1087a() {
        this(0);
    }

    public C1087a(int i2) {
        this.f2752jF = (i2 & 2) != 0 ? i2 | 1 : i2;
        this.f2763vw = new byte[1];
        this.f2756vD = -1;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public boolean mo3845a(InterfaceC1143i interfaceC1143i) throws IOException {
        return m3838f(interfaceC1143i);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f2759vG = interfaceC1176j;
        this.f2760vH = interfaceC1176j.mo3931y(0, 1);
        interfaceC1176j.mo3930ig();
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        m3843io();
        if (interfaceC1143i.mo3926ie() == 0 && !m3838f(interfaceC1143i)) {
            throw C0891ai.m2645c("Could not find AMR header.", null);
        }
        m3842in();
        int m3839g = m3839g(interfaceC1143i);
        m3837d(interfaceC1143i.mo3927if(), m3839g);
        return m3839g;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        this.f2765vy = 0L;
        this.f2766vz = 0;
        this.f2753vA = 0;
        if (j2 != 0) {
            InterfaceC1192v interfaceC1192v = this.f2761vI;
            if (interfaceC1192v instanceof C1097d) {
                this.f2758vF = ((C1097d) interfaceC1192v).m3913al(j2);
                return;
            }
        }
        this.f2758vF = 0L;
    }

    /* renamed from: f */
    private boolean m3838f(InterfaceC1143i interfaceC1143i) throws IOException {
        byte[] bArr = f2749vt;
        if (m3830a(interfaceC1143i, bArr)) {
            this.f2764vx = false;
            interfaceC1143i.mo3949bH(bArr.length);
            return true;
        }
        byte[] bArr2 = f2750vu;
        if (!m3830a(interfaceC1143i, bArr2)) {
            return false;
        }
        this.f2764vx = true;
        interfaceC1143i.mo3949bH(bArr2.length);
        return true;
    }

    /* renamed from: a */
    private static boolean m3830a(InterfaceC1143i interfaceC1143i, byte[] bArr) throws IOException {
        interfaceC1143i.mo3953ic();
        byte[] bArr2 = new byte[bArr.length];
        interfaceC1143i.mo3951c(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* renamed from: in */
    private void m3842in() {
        if (this.f2762vJ) {
            return;
        }
        this.f2762vJ = true;
        boolean z = this.f2764vx;
        this.f2760vH.mo4061j(new C1468v.a().m6711m(z ? MimeTypes.AUDIO_AMR_WB : MimeTypes.AUDIO_AMR_NB).m6686I(f2751vv).m6691N(1).m6692O(z ? 16000 : 8000).m6702bT());
    }

    /* renamed from: g */
    private int m3839g(InterfaceC1143i interfaceC1143i) throws IOException {
        if (this.f2753vA == 0) {
            try {
                int m3840h = m3840h(interfaceC1143i);
                this.f2766vz = m3840h;
                this.f2753vA = m3840h;
                if (this.f2756vD == -1) {
                    this.f2755vC = interfaceC1143i.mo3926ie();
                    this.f2756vD = this.f2766vz;
                }
                if (this.f2756vD == this.f2766vz) {
                    this.f2757vE++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int mo4056a = this.f2760vH.mo4056a((InterfaceC1362g) interfaceC1143i, this.f2753vA, true);
        if (mo4056a == -1) {
            return -1;
        }
        int i2 = this.f2753vA - mo4056a;
        this.f2753vA = i2;
        if (i2 > 0) {
            return 0;
        }
        this.f2760vH.mo4058a(this.f2758vF + this.f2765vy, 1, this.f2766vz, 0, null);
        this.f2765vy += 20000;
        return 0;
    }

    /* renamed from: h */
    private int m3840h(InterfaceC1143i interfaceC1143i) throws IOException {
        interfaceC1143i.mo3953ic();
        interfaceC1143i.mo3951c(this.f2763vw, 0, 1);
        byte b2 = this.f2763vw[0];
        if ((b2 & 131) > 0) {
            throw C0891ai.m2645c("Invalid padding bits for frame header " + ((int) b2), null);
        }
        return m3832bT((b2 >> 3) & 15);
    }

    /* renamed from: bT */
    private int m3832bT(int i2) throws C0891ai {
        if (m3833bU(i2)) {
            return this.f2764vx ? f2748vs[i2] : f2747vr[i2];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.f2764vx ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i2);
        throw C0891ai.m2645c(sb.toString(), null);
    }

    /* renamed from: bU */
    private boolean m3833bU(int i2) {
        return i2 >= 0 && i2 <= 15 && (m3834bV(i2) || m3835bW(i2));
    }

    /* renamed from: bV */
    private boolean m3834bV(int i2) {
        return this.f2764vx && (i2 < 10 || i2 > 13);
    }

    /* renamed from: bW */
    private boolean m3835bW(int i2) {
        return !this.f2764vx && (i2 < 12 || i2 > 14);
    }

    /* renamed from: d */
    private void m3837d(long j2, int i2) {
        int i3;
        if (this.f2754vB) {
            return;
        }
        int i4 = this.f2752jF;
        if ((i4 & 1) == 0 || j2 == -1 || ((i3 = this.f2756vD) != -1 && i3 != this.f2766vz)) {
            InterfaceC1192v.b bVar = new InterfaceC1192v.b(C7963C.TIME_UNSET);
            this.f2761vI = bVar;
            this.f2759vG.mo3929a(bVar);
            this.f2754vB = true;
            return;
        }
        if (this.f2757vE >= 20 || i2 == -1) {
            InterfaceC1192v m3831b = m3831b(j2, (i4 & 2) != 0);
            this.f2761vI = m3831b;
            this.f2759vG.mo3929a(m3831b);
            this.f2754vB = true;
        }
    }

    /* renamed from: b */
    private InterfaceC1192v m3831b(long j2, boolean z) {
        return new C1097d(j2, this.f2755vC, m3836d(this.f2756vD, 20000L), this.f2756vD, z);
    }

    /* renamed from: io */
    private void m3843io() {
        C1383a.m5792N(this.f2760vH);
        C1392ai.m5848R(this.f2759vG);
    }

    /* renamed from: d */
    private static int m3836d(int i2, long j2) {
        return (int) (((i2 * 8) * 1000000) / j2);
    }
}
