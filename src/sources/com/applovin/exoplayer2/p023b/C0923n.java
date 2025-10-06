package com.applovin.exoplayer2.p023b;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import com.applovin.exoplayer2.C0895am;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p023b.C0919j;
import com.applovin.exoplayer2.p023b.InterfaceC0915f;
import com.applovin.exoplayer2.p023b.InterfaceC0917h;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1413u;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;

/* renamed from: com.applovin.exoplayer2.b.n */
/* loaded from: classes.dex */
public final class C0923n implements InterfaceC0917h {

    /* renamed from: kX */
    public static boolean f2055kX = false;

    /* renamed from: N */
    private C0913d f2056N;

    /* renamed from: bk */
    private final boolean f2057bk;

    /* renamed from: bl */
    private final boolean f2058bl;

    /* renamed from: hR */
    private int f2059hR;

    /* renamed from: hS */
    private float f2060hS;

    /* renamed from: hi */
    private boolean f2061hi;

    /* renamed from: kT */
    private ByteBuffer f2062kT;

    /* renamed from: kY */
    private final C0914e f2063kY;

    /* renamed from: kZ */
    private final a f2064kZ;

    /* renamed from: kc */
    private AudioTrack f2065kc;

    /* renamed from: lA */
    private long f2066lA;

    /* renamed from: lB */
    private InterfaceC0915f[] f2067lB;

    /* renamed from: lC */
    private ByteBuffer[] f2068lC;

    /* renamed from: lD */
    private ByteBuffer f2069lD;

    /* renamed from: lE */
    private int f2070lE;

    /* renamed from: lF */
    private byte[] f2071lF;

    /* renamed from: lG */
    private int f2072lG;

    /* renamed from: lH */
    private int f2073lH;

    /* renamed from: lI */
    private boolean f2074lI;

    /* renamed from: lJ */
    private boolean f2075lJ;

    /* renamed from: lK */
    private boolean f2076lK;

    /* renamed from: lL */
    private boolean f2077lL;

    /* renamed from: lM */
    private C0920k f2078lM;

    /* renamed from: lN */
    private long f2079lN;

    /* renamed from: lO */
    private boolean f2080lO;

    /* renamed from: lP */
    private boolean f2081lP;

    /* renamed from: la */
    private final C0922m f2082la;

    /* renamed from: lb */
    private final C0933x f2083lb;

    /* renamed from: lc */
    private final InterfaceC0915f[] f2084lc;

    /* renamed from: ld */
    private final InterfaceC0915f[] f2085ld;

    /* renamed from: le */
    private final ConditionVariable f2086le;

    /* renamed from: lf */
    private final C0919j f2087lf;

    /* renamed from: lg */
    private final ArrayDeque<e> f2088lg;

    /* renamed from: lh */
    private final int f2089lh;

    /* renamed from: li */
    private h f2090li;

    /* renamed from: lj */
    private final f<InterfaceC0917h.b> f2091lj;

    /* renamed from: lk */
    private final f<InterfaceC0917h.e> f2092lk;

    /* renamed from: ll */
    private InterfaceC0917h.c f2093ll;

    /* renamed from: lm */
    private b f2094lm;

    /* renamed from: ln */
    private b f2095ln;

    /* renamed from: lo */
    private e f2096lo;

    /* renamed from: lp */
    private e f2097lp;

    /* renamed from: lq */
    private C0895am f2098lq;

    /* renamed from: lr */
    private ByteBuffer f2099lr;

    /* renamed from: ls */
    private int f2100ls;

    /* renamed from: lt */
    private long f2101lt;

    /* renamed from: lu */
    private long f2102lu;

    /* renamed from: lv */
    private long f2103lv;

    /* renamed from: lw */
    private long f2104lw;

    /* renamed from: lx */
    private int f2105lx;

    /* renamed from: ly */
    private boolean f2106ly;

    /* renamed from: lz */
    private boolean f2107lz;

    /* renamed from: com.applovin.exoplayer2.b.n$a */
    public interface a {
        /* renamed from: H */
        boolean mo3073H(boolean z);

        /* renamed from: U */
        long mo3074U(long j2);

        /* renamed from: ex */
        InterfaceC0915f[] mo3075ex();

        /* renamed from: ey */
        long mo3076ey();

        /* renamed from: f */
        C0895am mo3077f(C0895am c0895am);
    }

    /* renamed from: com.applovin.exoplayer2.b.n$d */
    public static final class d extends RuntimeException {
        private d(String str) {
            super(str);
        }
    }

    /* renamed from: com.applovin.exoplayer2.b.n$c */
    public static class c implements a {

        /* renamed from: lY */
        private final InterfaceC0915f[] f2119lY;

        /* renamed from: lZ */
        private final C0930u f2120lZ;

        /* renamed from: ma */
        private final C0932w f2121ma;

        public c(InterfaceC0915f... interfaceC0915fArr) {
            this(interfaceC0915fArr, new C0930u(), new C0932w());
        }

        public c(InterfaceC0915f[] interfaceC0915fArr, C0930u c0930u, C0932w c0932w) {
            InterfaceC0915f[] interfaceC0915fArr2 = new InterfaceC0915f[interfaceC0915fArr.length + 2];
            this.f2119lY = interfaceC0915fArr2;
            System.arraycopy(interfaceC0915fArr, 0, interfaceC0915fArr2, 0, interfaceC0915fArr.length);
            this.f2120lZ = c0930u;
            this.f2121ma = c0932w;
            interfaceC0915fArr2[interfaceC0915fArr.length] = c0930u;
            interfaceC0915fArr2[interfaceC0915fArr.length + 1] = c0932w;
        }

        @Override // com.applovin.exoplayer2.p023b.C0923n.a
        /* renamed from: ex */
        public InterfaceC0915f[] mo3075ex() {
            return this.f2119lY;
        }

        @Override // com.applovin.exoplayer2.p023b.C0923n.a
        /* renamed from: f */
        public C0895am mo3077f(C0895am c0895am) {
            this.f2121ma.m3190l(c0895am.f1802gD);
            this.f2121ma.m3191m(c0895am.f1803gE);
            return c0895am;
        }

        @Override // com.applovin.exoplayer2.p023b.C0923n.a
        /* renamed from: H */
        public boolean mo3073H(boolean z) {
            this.f2120lZ.setEnabled(z);
            return z;
        }

        @Override // com.applovin.exoplayer2.p023b.C0923n.a
        /* renamed from: U */
        public long mo3074U(long j2) {
            return this.f2121ma.m3189U(j2);
        }

        @Override // com.applovin.exoplayer2.p023b.C0923n.a
        /* renamed from: ey */
        public long mo3076ey() {
            return this.f2120lZ.m3165eM();
        }
    }

    public C0923n(C0914e c0914e, a aVar, boolean z, boolean z2, int i2) {
        this.f2063kY = c0914e;
        this.f2064kZ = (a) C1383a.checkNotNull(aVar);
        this.f2057bk = C1392ai.acV >= 21 && z;
        this.f2058bl = C1392ai.acV >= 23 && z2;
        this.f2089lh = C1392ai.acV >= 29 ? i2 : 0;
        this.f2086le = new ConditionVariable(true);
        this.f2087lf = new C0919j(new g());
        C0922m c0922m = new C0922m();
        this.f2082la = c0922m;
        C0933x c0933x = new C0933x();
        this.f2083lb = c0933x;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new C0929t(), c0922m, c0933x);
        Collections.addAll(arrayList, aVar.mo3075ex());
        this.f2084lc = (InterfaceC0915f[]) arrayList.toArray(new InterfaceC0915f[0]);
        this.f2085ld = new InterfaceC0915f[]{new C0925p()};
        this.f2060hS = 1.0f;
        this.f2056N = C0913d.f1970jD;
        this.f2059hR = 0;
        this.f2078lM = new C0920k(0, 0.0f);
        this.f2097lp = new e(C0895am.f1801gC, false, 0L, 0L);
        this.f2098lq = C0895am.f1801gC;
        this.f2073lH = -1;
        this.f2067lB = new InterfaceC0915f[0];
        this.f2068lC = new ByteBuffer[0];
        this.f2088lg = new ArrayDeque<>();
        this.f2091lj = new f<>(100L);
        this.f2092lk = new f<>(100L);
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: a */
    public void mo2955a(InterfaceC0917h.c cVar) {
        this.f2093ll = cVar;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: d */
    public boolean mo2962d(C1468v c1468v) {
        return mo2971e(c1468v) != 0;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: e */
    public int mo2971e(C1468v c1468v) {
        if (!MimeTypes.AUDIO_RAW.equals(c1468v.f5539dz)) {
            return ((this.f2080lO || !m3036a(c1468v, this.f2056N)) && !m3037a(c1468v, this.f2063kY)) ? 0 : 2;
        }
        if (C1392ai.m5904fJ(c1468v.f5522dN)) {
            return (c1468v.f5522dN == 2 || (this.f2057bk && c1468v.f5522dN == 4)) ? 2 : 1;
        }
        C1409q.m6001h("DefaultAudioSink", "Invalid PCM encoding: " + c1468v.f5522dN);
        return 0;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: F */
    public long mo2950F(boolean z) {
        if (!m3065et() || this.f2107lz) {
            return Long.MIN_VALUE;
        }
        return m3027T(m3026S(Math.min(this.f2087lf.m3000F(z), this.f2095ln.m3087O(m3067ev()))));
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: a */
    public void mo2957a(C1468v c1468v, int i2, int[] iArr) throws InterfaceC0917h.a {
        int i3;
        InterfaceC0915f[] interfaceC0915fArr;
        int intValue;
        int i4;
        int i5;
        int i6;
        int i7;
        InterfaceC0915f[] interfaceC0915fArr2;
        int[] iArr2;
        if (MimeTypes.AUDIO_RAW.equals(c1468v.f5539dz)) {
            C1383a.checkArgument(C1392ai.m5904fJ(c1468v.f5522dN));
            int m5847P = C1392ai.m5847P(c1468v.f5522dN, c1468v.f5520dL);
            if (m3039aB(c1468v.f5522dN)) {
                interfaceC0915fArr2 = this.f2085ld;
            } else {
                interfaceC0915fArr2 = this.f2084lc;
            }
            this.f2083lb.m3194o(c1468v.f5523dO, c1468v.f5524dP);
            if (C1392ai.acV < 21 && c1468v.f5520dL == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i8 = 0; i8 < 6; i8++) {
                    iArr2[i8] = i8;
                }
            } else {
                iArr2 = iArr;
            }
            this.f2082la.m3023c(iArr2);
            InterfaceC0915f.a aVar = new InterfaceC0915f.a(c1468v.f5521dM, c1468v.f5520dL, c1468v.f5522dN);
            for (InterfaceC0915f interfaceC0915f : interfaceC0915fArr2) {
                try {
                    InterfaceC0915f.a mo2924a = interfaceC0915f.mo2924a(aVar);
                    if (interfaceC0915f.isActive()) {
                        aVar = mo2924a;
                    }
                } catch (InterfaceC0915f.b e2) {
                    throw new InterfaceC0917h.a(e2, c1468v);
                }
            }
            int i9 = aVar.f1989jQ;
            i6 = aVar.f1988dM;
            intValue = C1392ai.m5906fL(aVar.f1987dL);
            interfaceC0915fArr = interfaceC0915fArr2;
            i4 = i9;
            i7 = m5847P;
            i3 = C1392ai.m5847P(i9, aVar.f1987dL);
            i5 = 0;
        } else {
            InterfaceC0915f[] interfaceC0915fArr3 = new InterfaceC0915f[0];
            int i10 = c1468v.f5521dM;
            i3 = -1;
            if (m3036a(c1468v, this.f2056N)) {
                interfaceC0915fArr = interfaceC0915fArr3;
                i4 = C1413u.m6025k((String) C1383a.checkNotNull(c1468v.f5539dz), c1468v.f5536dw);
                intValue = C1392ai.m5906fL(c1468v.f5520dL);
                i5 = 1;
            } else {
                Pair<Integer, Integer> m3044b = m3044b(c1468v, this.f2063kY);
                if (m3044b == null) {
                    throw new InterfaceC0917h.a("Unable to configure passthrough for: " + c1468v, c1468v);
                }
                int intValue2 = ((Integer) m3044b.first).intValue();
                interfaceC0915fArr = interfaceC0915fArr3;
                intValue = ((Integer) m3044b.second).intValue();
                i4 = intValue2;
                i5 = 2;
            }
            i6 = i10;
            i7 = -1;
        }
        if (i4 == 0) {
            throw new InterfaceC0917h.a("Invalid output encoding (mode=" + i5 + ") for: " + c1468v, c1468v);
        }
        if (intValue == 0) {
            throw new InterfaceC0917h.a("Invalid output channel config (mode=" + i5 + ") for: " + c1468v, c1468v);
        }
        this.f2080lO = false;
        b bVar = new b(c1468v, i7, i5, i3, i6, intValue, i4, i2, this.f2058bl, interfaceC0915fArr);
        if (m3065et()) {
            this.f2094lm = bVar;
        } else {
            this.f2095ln = bVar;
        }
    }

    /* renamed from: eh */
    private void m3054eh() {
        InterfaceC0915f[] interfaceC0915fArr = this.f2095ln.f2118lX;
        ArrayList arrayList = new ArrayList();
        for (InterfaceC0915f interfaceC0915f : interfaceC0915fArr) {
            if (interfaceC0915f.isActive()) {
                arrayList.add(interfaceC0915f);
            } else {
                interfaceC0915f.mo2929dI();
            }
        }
        int size = arrayList.size();
        this.f2067lB = (InterfaceC0915f[]) arrayList.toArray(new InterfaceC0915f[size]);
        this.f2068lC = new ByteBuffer[size];
        m3055ei();
    }

    /* renamed from: ei */
    private void m3055ei() {
        int i2 = 0;
        while (true) {
            InterfaceC0915f[] interfaceC0915fArr = this.f2067lB;
            if (i2 >= interfaceC0915fArr.length) {
                return;
            }
            InterfaceC0915f interfaceC0915f = interfaceC0915fArr[i2];
            interfaceC0915f.mo2929dI();
            this.f2068lC[i2] = interfaceC0915f.mo2928dH();
            i2++;
        }
    }

    /* renamed from: ej */
    private void m3056ej() throws InterfaceC0917h.b {
        this.f2086le.block();
        AudioTrack m3057ek = m3057ek();
        this.f2065kc = m3057ek;
        if (m3047b(m3057ek)) {
            m3033a(this.f2065kc);
            if (this.f2089lh != 3) {
                this.f2065kc.setOffloadDelayPadding(this.f2095ln.f2113lS.f5523dO, this.f2095ln.f2113lS.f5524dP);
            }
        }
        this.f2059hR = this.f2065kc.getAudioSessionId();
        this.f2087lf.m3008a(this.f2065kc, this.f2095ln.f2115lU == 2, this.f2095ln.f2117lW, this.f2095ln.f2110kj, this.f2095ln.f2111kk);
        m3060eo();
        if (this.f2078lM.f2044kM != 0) {
            this.f2065kc.attachAuxEffect(this.f2078lM.f2044kM);
            this.f2065kc.setAuxEffectSendLevel(this.f2078lM.f2045kN);
        }
        this.f2107lz = true;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: dJ */
    public void mo2964dJ() {
        this.f2076lK = true;
        if (m3065et()) {
            this.f2087lf.start();
            this.f2065kc.play();
        }
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: dK */
    public void mo2965dK() {
        this.f2106ly = true;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: a */
    public boolean mo2958a(ByteBuffer byteBuffer, long j2, int i2) throws InterfaceC0917h.b, InterfaceC0917h.e {
        ByteBuffer byteBuffer2 = this.f2069lD;
        C1383a.checkArgument(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f2094lm != null) {
            if (!m3059em()) {
                return false;
            }
            if (!this.f2094lm.m3091a(this.f2095ln)) {
                m3068ew();
                if (mo2967dM()) {
                    return false;
                }
                mo2963dI();
            } else {
                this.f2095ln = this.f2094lm;
                this.f2094lm = null;
                if (m3047b(this.f2065kc) && this.f2089lh != 3) {
                    this.f2065kc.setOffloadEndOfStream();
                    this.f2065kc.setOffloadDelayPadding(this.f2095ln.f2113lS.f5523dO, this.f2095ln.f2113lS.f5524dP);
                    this.f2081lP = true;
                }
            }
            m3025R(j2);
        }
        if (!m3065et()) {
            try {
                m3056ej();
            } catch (InterfaceC0917h.b e2) {
                if (e2.f1994by) {
                    throw e2;
                }
                this.f2091lj.m3093h(e2);
                return false;
            }
        }
        this.f2091lj.clear();
        if (this.f2107lz) {
            this.f2066lA = Math.max(0L, j2);
            this.f2106ly = false;
            this.f2107lz = false;
            if (this.f2058bl && C1392ai.acV >= 23) {
                m3053e(this.f2098lq);
            }
            m3025R(j2);
            if (this.f2076lK) {
                mo2964dJ();
            }
        }
        if (!this.f2087lf.m3001H(m3067ev())) {
            return false;
        }
        if (this.f2069lD == null) {
            C1383a.checkArgument(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (this.f2095ln.f2115lU != 0 && this.f2105lx == 0) {
                int m3028a = m3028a(this.f2095ln.f2117lW, byteBuffer);
                this.f2105lx = m3028a;
                if (m3028a == 0) {
                    return true;
                }
            }
            if (this.f2096lo != null) {
                if (!m3059em()) {
                    return false;
                }
                m3025R(j2);
                this.f2096lo = null;
            }
            long m3088V = this.f2066lA + this.f2095ln.m3088V(m3066eu() - this.f2083lb.m3193eR());
            if (!this.f2106ly && Math.abs(m3088V - j2) > 200000) {
                this.f2093ll.mo2976b(new InterfaceC0917h.d(j2, m3088V));
                this.f2106ly = true;
            }
            if (this.f2106ly) {
                if (!m3059em()) {
                    return false;
                }
                long j3 = j2 - m3088V;
                this.f2066lA += j3;
                this.f2106ly = false;
                m3025R(j2);
                InterfaceC0917h.c cVar = this.f2093ll;
                if (cVar != null && j3 != 0) {
                    cVar.mo2977dQ();
                }
            }
            if (this.f2095ln.f2115lU == 0) {
                this.f2101lt += byteBuffer.remaining();
            } else {
                this.f2102lu += this.f2105lx * i2;
            }
            this.f2069lD = byteBuffer;
            this.f2070lE = i2;
        }
        m3024Q(j2);
        if (!this.f2069lD.hasRemaining()) {
            this.f2069lD = null;
            this.f2070lE = 0;
            return true;
        }
        if (!this.f2087lf.m3004K(m3067ev())) {
            return false;
        }
        C1409q.m6001h("DefaultAudioSink", "Resetting stalled audio track");
        mo2963dI();
        return true;
    }

    /* renamed from: ek */
    private AudioTrack m3057ek() throws InterfaceC0917h.b {
        try {
            return ((b) C1383a.checkNotNull(this.f2095ln)).m3090a(this.f2061hi, this.f2056N, this.f2059hR);
        } catch (InterfaceC0917h.b e2) {
            m3058el();
            InterfaceC0917h.c cVar = this.f2093ll;
            if (cVar != null) {
                cVar.mo2976b(e2);
            }
            throw e2;
        }
    }

    /* renamed from: a */
    private void m3033a(AudioTrack audioTrack) {
        if (this.f2090li == null) {
            this.f2090li = new h();
        }
        this.f2090li.m3094c(audioTrack);
    }

    /* renamed from: Q */
    private void m3024Q(long j2) throws InterfaceC0917h.e {
        ByteBuffer byteBuffer;
        int length = this.f2067lB.length;
        int i2 = length;
        while (i2 >= 0) {
            if (i2 > 0) {
                byteBuffer = this.f2068lC[i2 - 1];
            } else {
                byteBuffer = this.f2069lD;
                if (byteBuffer == null) {
                    byteBuffer = InterfaceC0915f.f1985jO;
                }
            }
            if (i2 == length) {
                m3035a(byteBuffer, j2);
            } else {
                InterfaceC0915f interfaceC0915f = this.f2067lB[i2];
                if (i2 > this.f2073lH) {
                    interfaceC0915f.mo2926d(byteBuffer);
                }
                ByteBuffer mo2928dH = interfaceC0915f.mo2928dH();
                this.f2068lC[i2] = mo2928dH;
                if (mo2928dH.hasRemaining()) {
                    i2++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i2--;
            }
        }
    }

    /* renamed from: a */
    private void m3035a(ByteBuffer byteBuffer, long j2) throws InterfaceC0917h.e {
        int m3030a;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.f2062kT;
            if (byteBuffer2 != null) {
                C1383a.checkArgument(byteBuffer2 == byteBuffer);
            } else {
                this.f2062kT = byteBuffer;
                if (C1392ai.acV < 21) {
                    int remaining = byteBuffer.remaining();
                    byte[] bArr = this.f2071lF;
                    if (bArr == null || bArr.length < remaining) {
                        this.f2071lF = new byte[remaining];
                    }
                    int position = byteBuffer.position();
                    byteBuffer.get(this.f2071lF, 0, remaining);
                    byteBuffer.position(position);
                    this.f2072lG = 0;
                }
            }
            int remaining2 = byteBuffer.remaining();
            if (C1392ai.acV < 21) {
                int m3002I = this.f2087lf.m3002I(this.f2103lv);
                if (m3002I > 0) {
                    m3030a = this.f2065kc.write(this.f2071lF, this.f2072lG, Math.min(remaining2, m3002I));
                    if (m3030a > 0) {
                        this.f2072lG += m3030a;
                        byteBuffer.position(byteBuffer.position() + m3030a);
                    }
                } else {
                    m3030a = 0;
                }
            } else if (this.f2061hi) {
                C1383a.checkState(j2 != C7963C.TIME_UNSET);
                m3030a = m3031a(this.f2065kc, byteBuffer, remaining2, j2);
            } else {
                m3030a = m3030a(this.f2065kc, byteBuffer, remaining2);
            }
            this.f2079lN = SystemClock.elapsedRealtime();
            if (m3030a < 0) {
                boolean m3038aA = m3038aA(m3030a);
                if (m3038aA) {
                    m3058el();
                }
                InterfaceC0917h.e eVar = new InterfaceC0917h.e(m3030a, this.f2095ln.f2113lS, m3038aA);
                InterfaceC0917h.c cVar = this.f2093ll;
                if (cVar != null) {
                    cVar.mo2976b(eVar);
                }
                if (eVar.f1999by) {
                    throw eVar;
                }
                this.f2092lk.m3093h(eVar);
                return;
            }
            this.f2092lk.clear();
            if (m3047b(this.f2065kc)) {
                long j3 = this.f2104lw;
                if (j3 > 0) {
                    this.f2081lP = false;
                }
                if (this.f2076lK && this.f2093ll != null && m3030a < remaining2 && !this.f2081lP) {
                    this.f2093ll.mo2975F(this.f2087lf.m3003J(j3));
                }
            }
            if (this.f2095ln.f2115lU == 0) {
                this.f2103lv += m3030a;
            }
            if (m3030a == remaining2) {
                if (this.f2095ln.f2115lU != 0) {
                    C1383a.checkState(byteBuffer == this.f2069lD);
                    this.f2104lw += this.f2105lx * this.f2070lE;
                }
                this.f2062kT = null;
            }
        }
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: dL */
    public void mo2966dL() throws InterfaceC0917h.e {
        if (!this.f2074lI && m3065et() && m3059em()) {
            m3068ew();
            this.f2074lI = true;
        }
    }

    /* renamed from: el */
    private void m3058el() {
        if (this.f2095ln.m3092eA()) {
            this.f2080lO = true;
        }
    }

    /* renamed from: aA */
    private static boolean m3038aA(int i2) {
        return (C1392ai.acV >= 24 && i2 == -6) || i2 == -32;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0029 -> B:4:0x0009). Please report as a decompilation issue!!! */
    /* renamed from: em */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m3059em() throws com.applovin.exoplayer2.p023b.InterfaceC0917h.e {
        /*
            r9 = this;
            int r0 = r9.f2073lH
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.f2073lH = r2
        L9:
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            int r4 = r9.f2073lH
            com.applovin.exoplayer2.b.f[] r5 = r9.f2067lB
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.mo2927dG()
        L1f:
            r9.m3024Q(r7)
            boolean r0 = r4.mo2925cR()
            if (r0 != 0) goto L29
            return r2
        L29:
            int r0 = r9.f2073lH
            int r0 = r0 + r1
            r9.f2073lH = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.f2062kT
            if (r0 == 0) goto L3b
            r9.m3035a(r0, r7)
            java.nio.ByteBuffer r0 = r9.f2062kT
            if (r0 == 0) goto L3b
            return r2
        L3b:
            r9.f2073lH = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p023b.C0923n.m3059em():boolean");
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: cR */
    public boolean mo2961cR() {
        return !m3065et() || (this.f2074lI && !mo2967dM());
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: dM */
    public boolean mo2967dM() {
        return m3065et() && this.f2087lf.m3006M(m3067ev());
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: a */
    public void mo2953a(C0895am c0895am) {
        C0895am c0895am2 = new C0895am(C1392ai.m5849a(c0895am.f1802gD, 0.1f, 8.0f), C1392ai.m5849a(c0895am.f1803gE, 0.1f, 8.0f));
        if (this.f2058bl && C1392ai.acV >= 23) {
            m3053e(c0895am2);
        } else {
            m3046b(c0895am2, m3072en());
        }
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: av */
    public C0895am mo2959av() {
        if (this.f2058bl) {
            return this.f2098lq;
        }
        return m3062eq();
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: G */
    public void mo2951G(boolean z) {
        m3046b(m3062eq(), z);
    }

    /* renamed from: en */
    public boolean m3072en() {
        return m3063er().f2123mb;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: a */
    public void mo2954a(C0913d c0913d) {
        if (this.f2056N.equals(c0913d)) {
            return;
        }
        this.f2056N = c0913d;
        if (this.f2061hi) {
            return;
        }
        mo2963dI();
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: aw */
    public void mo2960aw(int i2) {
        if (this.f2059hR != i2) {
            this.f2059hR = i2;
            this.f2077lL = i2 != 0;
            mo2963dI();
        }
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: a */
    public void mo2956a(C0920k c0920k) {
        if (this.f2078lM.equals(c0920k)) {
            return;
        }
        int i2 = c0920k.f2044kM;
        float f2 = c0920k.f2045kN;
        if (this.f2065kc != null) {
            if (this.f2078lM.f2044kM != i2) {
                this.f2065kc.attachAuxEffect(i2);
            }
            if (i2 != 0) {
                this.f2065kc.setAuxEffectSendLevel(f2);
            }
        }
        this.f2078lM = c0920k;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: dN */
    public void mo2968dN() {
        C1383a.checkState(C1392ai.acV >= 21);
        C1383a.checkState(this.f2077lL);
        if (this.f2061hi) {
            return;
        }
        this.f2061hi = true;
        mo2963dI();
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: dO */
    public void mo2969dO() {
        if (this.f2061hi) {
            this.f2061hi = false;
            mo2963dI();
        }
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: h */
    public void mo2972h(float f2) {
        if (this.f2060hS != f2) {
            this.f2060hS = f2;
            m3060eo();
        }
    }

    /* renamed from: eo */
    private void m3060eo() {
        if (m3065et()) {
            if (C1392ai.acV >= 21) {
                m3034a(this.f2065kc, this.f2060hS);
            } else {
                m3045b(this.f2065kc, this.f2060hS);
            }
        }
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    public void pause() {
        this.f2076lK = false;
        if (m3065et() && this.f2087lf.m3009dY()) {
            this.f2065kc.pause();
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.applovin.exoplayer2.b.n$1] */
    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: dI */
    public void mo2963dI() {
        if (m3065et()) {
            m3061ep();
            if (this.f2087lf.m3011v()) {
                this.f2065kc.pause();
            }
            if (m3047b(this.f2065kc)) {
                ((h) C1383a.checkNotNull(this.f2090li)).m3095d(this.f2065kc);
            }
            final AudioTrack audioTrack = this.f2065kc;
            this.f2065kc = null;
            if (C1392ai.acV < 21 && !this.f2077lL) {
                this.f2059hR = 0;
            }
            b bVar = this.f2094lm;
            if (bVar != null) {
                this.f2095ln = bVar;
                this.f2094lm = null;
            }
            this.f2087lf.m3007Y();
            this.f2086le.close();
            new Thread("ExoPlayer:AudioTrackReleaseThread") { // from class: com.applovin.exoplayer2.b.n.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        audioTrack.flush();
                        audioTrack.release();
                    } finally {
                        C0923n.this.f2086le.open();
                    }
                }
            }.start();
        }
        this.f2092lk.clear();
        this.f2091lj.clear();
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: dP */
    public void mo2970dP() {
        if (C1392ai.acV < 25) {
            mo2963dI();
            return;
        }
        this.f2092lk.clear();
        this.f2091lj.clear();
        if (m3065et()) {
            m3061ep();
            if (this.f2087lf.m3011v()) {
                this.f2065kc.pause();
            }
            this.f2065kc.flush();
            this.f2087lf.m3007Y();
            this.f2087lf.m3008a(this.f2065kc, this.f2095ln.f2115lU == 2, this.f2095ln.f2117lW, this.f2095ln.f2110kj, this.f2095ln.f2111kk);
            this.f2107lz = true;
        }
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0917h
    /* renamed from: Y */
    public void mo2952Y() {
        mo2963dI();
        for (InterfaceC0915f interfaceC0915f : this.f2084lc) {
            interfaceC0915f.mo2923Y();
        }
        for (InterfaceC0915f interfaceC0915f2 : this.f2085ld) {
            interfaceC0915f2.mo2923Y();
        }
        this.f2076lK = false;
        this.f2080lO = false;
    }

    /* renamed from: ep */
    private void m3061ep() {
        this.f2101lt = 0L;
        this.f2102lu = 0L;
        this.f2103lv = 0L;
        this.f2104lw = 0L;
        this.f2081lP = false;
        this.f2105lx = 0;
        this.f2097lp = new e(m3062eq(), m3072en(), 0L, 0L);
        this.f2066lA = 0L;
        this.f2096lo = null;
        this.f2088lg.clear();
        this.f2069lD = null;
        this.f2070lE = 0;
        this.f2062kT = null;
        this.f2075lJ = false;
        this.f2074lI = false;
        this.f2073lH = -1;
        this.f2099lr = null;
        this.f2100ls = 0;
        this.f2083lb.m3192eQ();
        m3055ei();
    }

    /* renamed from: e */
    private void m3053e(C0895am c0895am) {
        if (m3065et()) {
            try {
                this.f2065kc.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(c0895am.f1802gD).setPitch(c0895am.f1803gE).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e2) {
                C1409q.m5996b("DefaultAudioSink", "Failed to set playback params", e2);
            }
            c0895am = new C0895am(this.f2065kc.getPlaybackParams().getSpeed(), this.f2065kc.getPlaybackParams().getPitch());
            this.f2087lf.m3010i(c0895am.f1802gD);
        }
        this.f2098lq = c0895am;
    }

    /* renamed from: b */
    private void m3046b(C0895am c0895am, boolean z) {
        e m3063er = m3063er();
        if (c0895am.equals(m3063er.f2122gy) && z == m3063er.f2123mb) {
            return;
        }
        e eVar = new e(c0895am, z, C7963C.TIME_UNSET, C7963C.TIME_UNSET);
        if (m3065et()) {
            this.f2096lo = eVar;
        } else {
            this.f2097lp = eVar;
        }
    }

    /* renamed from: eq */
    private C0895am m3062eq() {
        return m3063er().f2122gy;
    }

    /* renamed from: er */
    private e m3063er() {
        e eVar = this.f2096lo;
        if (eVar != null) {
            return eVar;
        }
        if (!this.f2088lg.isEmpty()) {
            return this.f2088lg.getLast();
        }
        return this.f2097lp;
    }

    /* renamed from: R */
    private void m3025R(long j2) {
        C0895am c0895am;
        if (m3064es()) {
            c0895am = this.f2064kZ.mo3077f(m3062eq());
        } else {
            c0895am = C0895am.f1801gC;
        }
        C0895am c0895am2 = c0895am;
        boolean mo3073H = m3064es() ? this.f2064kZ.mo3073H(m3072en()) : false;
        this.f2088lg.add(new e(c0895am2, mo3073H, Math.max(0L, j2), this.f2095ln.m3087O(m3067ev())));
        m3054eh();
        InterfaceC0917h.c cVar = this.f2093ll;
        if (cVar != null) {
            cVar.mo2973A(mo3073H);
        }
    }

    /* renamed from: es */
    private boolean m3064es() {
        return (this.f2061hi || !MimeTypes.AUDIO_RAW.equals(this.f2095ln.f2113lS.f5539dz) || m3039aB(this.f2095ln.f2113lS.f5522dN)) ? false : true;
    }

    /* renamed from: aB */
    private boolean m3039aB(int i2) {
        return this.f2057bk && C1392ai.m5905fK(i2);
    }

    /* renamed from: S */
    private long m3026S(long j2) {
        while (!this.f2088lg.isEmpty() && j2 >= this.f2088lg.getFirst().f2125md) {
            this.f2097lp = this.f2088lg.remove();
        }
        long j3 = j2 - this.f2097lp.f2125md;
        if (this.f2097lp.f2122gy.equals(C0895am.f1801gC)) {
            return this.f2097lp.f2124mc + j3;
        }
        if (this.f2088lg.isEmpty()) {
            return this.f2097lp.f2124mc + this.f2064kZ.mo3074U(j3);
        }
        e first = this.f2088lg.getFirst();
        return first.f2124mc - C1392ai.m5854a(first.f2125md - j2, this.f2097lp.f2122gy.f1802gD);
    }

    /* renamed from: T */
    private long m3027T(long j2) {
        return j2 + this.f2095ln.m3087O(this.f2064kZ.mo3076ey());
    }

    /* renamed from: et */
    private boolean m3065et() {
        return this.f2065kc != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: eu */
    public long m3066eu() {
        if (this.f2095ln.f2115lU == 0) {
            return this.f2101lt / this.f2095ln.f2114lT;
        }
        return this.f2102lu;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ev */
    public long m3067ev() {
        if (this.f2095ln.f2115lU == 0) {
            return this.f2103lv / this.f2095ln.f2110kj;
        }
        return this.f2104lw;
    }

    /* renamed from: a */
    private static boolean m3037a(C1468v c1468v, C0914e c0914e) {
        return m3044b(c1468v, c0914e) != null;
    }

    /* renamed from: b */
    private static Pair<Integer, Integer> m3044b(C1468v c1468v, C0914e c0914e) {
        if (c0914e == null) {
            return null;
        }
        int m6025k = C1413u.m6025k((String) C1383a.checkNotNull(c1468v.f5539dz), c1468v.f5536dw);
        int i2 = 6;
        if (!(m6025k == 5 || m6025k == 6 || m6025k == 18 || m6025k == 17 || m6025k == 7 || m6025k == 8 || m6025k == 14)) {
            return null;
        }
        if (m6025k == 18 && !c0914e.m2920av(18)) {
            m6025k = 6;
        } else if (m6025k == 8 && !c0914e.m2920av(8)) {
            m6025k = 7;
        }
        if (!c0914e.m2920av(m6025k)) {
            return null;
        }
        if (m6025k == 18) {
            if (C1392ai.acV >= 29 && (i2 = m3071k(18, c1468v.f5521dM)) == 0) {
                C1409q.m6001h("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
                return null;
            }
        } else {
            i2 = c1468v.f5520dL;
            if (i2 > c0914e.m2921dC()) {
                return null;
            }
        }
        int m3040aC = m3040aC(i2);
        if (m3040aC == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(m6025k), Integer.valueOf(m3040aC));
    }

    /* renamed from: k */
    private static int m3071k(int i2, int i3) {
        AudioAttributes build = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        for (int i4 = 8; i4 > 0; i4--) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i2).setSampleRate(i3).setChannelMask(C1392ai.m5906fL(i4)).build(), build)) {
                return i4;
            }
        }
        return 0;
    }

    /* renamed from: aC */
    private static int m3040aC(int i2) {
        if (C1392ai.acV <= 28) {
            if (i2 == 7) {
                i2 = 8;
            } else if (i2 == 3 || i2 == 4 || i2 == 5) {
                i2 = 6;
            }
        }
        if (C1392ai.acV <= 26 && "fugu".equals(C1392ai.acW) && i2 == 1) {
            i2 = 2;
        }
        return C1392ai.m5906fL(i2);
    }

    /* renamed from: a */
    private boolean m3036a(C1468v c1468v, C0913d c0913d) {
        int m6025k;
        int m5906fL;
        int m3029a;
        if (C1392ai.acV < 29 || this.f2089lh == 0 || (m6025k = C1413u.m6025k((String) C1383a.checkNotNull(c1468v.f5539dz), c1468v.f5536dw)) == 0 || (m5906fL = C1392ai.m5906fL(c1468v.f5520dL)) == 0 || (m3029a = m3029a(m3048c(c1468v.f5521dM, m5906fL, m6025k), c0913d.m2910dA())) == 0) {
            return false;
        }
        if (m3029a == 1) {
            return ((c1468v.f5523dO != 0 || c1468v.f5524dP != 0) && (this.f2089lh == 1)) ? false : true;
        }
        if (m3029a == 2) {
            return true;
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    private int m3029a(AudioFormat audioFormat, AudioAttributes audioAttributes) {
        if (C1392ai.acV >= 31) {
            return AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        }
        if (AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return (C1392ai.acV == 30 && C1392ai.acY.startsWith("Pixel")) ? 2 : 1;
        }
        return 0;
    }

    /* renamed from: b */
    private static boolean m3047b(AudioTrack audioTrack) {
        return C1392ai.acV >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aD */
    public static int m3041aD(int i2) {
        switch (i2) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return DefaultOggSeeker.MATCH_BYTE_RANGE;
            case 11:
                return 16000;
            case 12:
                return 7000;
            case 13:
            default:
                throw new IllegalArgumentException();
            case 14:
                return 3062500;
            case 15:
                return 8000;
            case 16:
                return 256000;
            case 17:
                return 336000;
        }
    }

    /* renamed from: a */
    private static int m3028a(int i2, ByteBuffer byteBuffer) {
        switch (i2) {
            case 5:
            case 6:
            case 18:
                return C0911b.m2893a(byteBuffer);
            case 7:
            case 8:
                return C0924o.m3098e(byteBuffer);
            case 9:
                int m3138aH = C0927r.m3138aH(C1392ai.m5874b(byteBuffer, byteBuffer.position()));
                if (m3138aH != -1) {
                    return m3138aH;
                }
                throw new IllegalArgumentException();
            case 10:
                return 1024;
            case 11:
            case 12:
                return 2048;
            case 13:
            default:
                throw new IllegalStateException("Unexpected audio encoding: " + i2);
            case 14:
                int m2896b = C0911b.m2896b(byteBuffer);
                if (m2896b == -1) {
                    return 0;
                }
                return C0911b.m2894a(byteBuffer, m2896b) * 16;
            case 15:
                return 512;
            case 16:
                return 1024;
            case 17:
                return C0912c.m2905c(byteBuffer);
        }
    }

    /* renamed from: a */
    private static int m3030a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i2) {
        return audioTrack.write(byteBuffer, i2, 1);
    }

    /* renamed from: a */
    private int m3031a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i2, long j2) {
        if (C1392ai.acV >= 26) {
            return audioTrack.write(byteBuffer, i2, 1, j2 * 1000);
        }
        if (this.f2099lr == null) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            this.f2099lr = allocate;
            allocate.order(ByteOrder.BIG_ENDIAN);
            this.f2099lr.putInt(1431633921);
        }
        if (this.f2100ls == 0) {
            this.f2099lr.putInt(4, i2);
            this.f2099lr.putLong(8, j2 * 1000);
            this.f2099lr.position(0);
            this.f2100ls = i2;
        }
        int remaining = this.f2099lr.remaining();
        if (remaining > 0) {
            int write = audioTrack.write(this.f2099lr, remaining, 1);
            if (write < 0) {
                this.f2100ls = 0;
                return write;
            }
            if (write < remaining) {
                return 0;
            }
        }
        int m3030a = m3030a(audioTrack, byteBuffer, i2);
        if (m3030a < 0) {
            this.f2100ls = 0;
            return m3030a;
        }
        this.f2100ls -= m3030a;
        return m3030a;
    }

    /* renamed from: a */
    private static void m3034a(AudioTrack audioTrack, float f2) {
        audioTrack.setVolume(f2);
    }

    /* renamed from: b */
    private static void m3045b(AudioTrack audioTrack, float f2) {
        audioTrack.setStereoVolume(f2, f2);
    }

    /* renamed from: ew */
    private void m3068ew() {
        if (this.f2075lJ) {
            return;
        }
        this.f2075lJ = true;
        this.f2087lf.m3005L(m3067ev());
        this.f2065kc.stop();
        this.f2100ls = 0;
    }

    /* renamed from: com.applovin.exoplayer2.b.n$h */
    private final class h {

        /* renamed from: jS */
        private final Handler f2130jS = new Handler();

        /* renamed from: mh */
        private final AudioTrack.StreamEventCallback f2132mh;

        public h() {
            this.f2132mh = new AudioTrack.StreamEventCallback() { // from class: com.applovin.exoplayer2.b.n.h.1
                @Override // android.media.AudioTrack.StreamEventCallback
                public void onDataRequest(AudioTrack audioTrack, int i2) {
                    C1383a.checkState(audioTrack == C0923n.this.f2065kc);
                    if (C0923n.this.f2093ll == null || !C0923n.this.f2076lK) {
                        return;
                    }
                    C0923n.this.f2093ll.mo2978dR();
                }

                @Override // android.media.AudioTrack.StreamEventCallback
                public void onTearDown(AudioTrack audioTrack) {
                    C1383a.checkState(audioTrack == C0923n.this.f2065kc);
                    if (C0923n.this.f2093ll == null || !C0923n.this.f2076lK) {
                        return;
                    }
                    C0923n.this.f2093ll.mo2978dR();
                }
            };
        }

        /* renamed from: c */
        public void m3094c(AudioTrack audioTrack) {
            final Handler handler = this.f2130jS;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new Executor() { // from class: com.applovin.exoplayer2.b.n$h$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    handler.post(runnable);
                }
            }, this.f2132mh);
        }

        /* renamed from: d */
        public void m3095d(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f2132mh);
            this.f2130jS.removeCallbacksAndMessages(null);
        }
    }

    /* renamed from: com.applovin.exoplayer2.b.n$e */
    private static final class e {

        /* renamed from: gy */
        public final C0895am f2122gy;

        /* renamed from: mb */
        public final boolean f2123mb;

        /* renamed from: mc */
        public final long f2124mc;

        /* renamed from: md */
        public final long f2125md;

        private e(C0895am c0895am, boolean z, long j2, long j3) {
            this.f2122gy = c0895am;
            this.f2123mb = z;
            this.f2124mc = j2;
            this.f2125md = j3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static AudioFormat m3048c(int i2, int i3, int i4) {
        return new AudioFormat.Builder().setSampleRate(i2).setChannelMask(i3).setEncoding(i4).build();
    }

    /* renamed from: com.applovin.exoplayer2.b.n$g */
    private final class g implements C0919j.a {
        private g() {
        }

        @Override // com.applovin.exoplayer2.p023b.C0919j.a
        /* renamed from: a */
        public void mo3014a(long j2, long j3, long j4, long j5) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j2 + ", " + j3 + ", " + j4 + ", " + j5 + ", " + C0923n.this.m3066eu() + ", " + C0923n.this.m3067ev();
            if (C0923n.f2055kX) {
                throw new d(str);
            }
            C1409q.m6001h("DefaultAudioSink", str);
        }

        @Override // com.applovin.exoplayer2.p023b.C0919j.a
        /* renamed from: b */
        public void mo3015b(long j2, long j3, long j4, long j5) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j2 + ", " + j3 + ", " + j4 + ", " + j5 + ", " + C0923n.this.m3066eu() + ", " + C0923n.this.m3067ev();
            if (C0923n.f2055kX) {
                throw new d(str);
            }
            C1409q.m6001h("DefaultAudioSink", str);
        }

        @Override // com.applovin.exoplayer2.p023b.C0919j.a
        /* renamed from: P */
        public void mo3013P(long j2) {
            C1409q.m6001h("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j2);
        }

        @Override // com.applovin.exoplayer2.p023b.C0919j.a
        /* renamed from: E */
        public void mo3012E(long j2) {
            if (C0923n.this.f2093ll != null) {
                C0923n.this.f2093ll.mo2974E(j2);
            }
        }

        @Override // com.applovin.exoplayer2.p023b.C0919j.a
        /* renamed from: c */
        public void mo3016c(int i2, long j2) {
            if (C0923n.this.f2093ll != null) {
                C0923n.this.f2093ll.mo2979e(i2, j2, SystemClock.elapsedRealtime() - C0923n.this.f2079lN);
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.b.n$b */
    private static final class b {

        /* renamed from: kj */
        public final int f2110kj;

        /* renamed from: kk */
        public final int f2111kk;

        /* renamed from: km */
        public final int f2112km;

        /* renamed from: lS */
        public final C1468v f2113lS;

        /* renamed from: lT */
        public final int f2114lT;

        /* renamed from: lU */
        public final int f2115lU;

        /* renamed from: lV */
        public final int f2116lV;

        /* renamed from: lW */
        public final int f2117lW;

        /* renamed from: lX */
        public final InterfaceC0915f[] f2118lX;

        public b(C1468v c1468v, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, InterfaceC0915f[] interfaceC0915fArr) {
            this.f2113lS = c1468v;
            this.f2114lT = i2;
            this.f2115lU = i3;
            this.f2110kj = i4;
            this.f2112km = i5;
            this.f2116lV = i6;
            this.f2117lW = i7;
            this.f2118lX = interfaceC0915fArr;
            this.f2111kk = m3085g(i8, z);
        }

        /* renamed from: a */
        public boolean m3091a(b bVar) {
            return bVar.f2115lU == this.f2115lU && bVar.f2117lW == this.f2117lW && bVar.f2112km == this.f2112km && bVar.f2116lV == this.f2116lV && bVar.f2110kj == this.f2110kj;
        }

        /* renamed from: V */
        public long m3088V(long j2) {
            return (j2 * 1000000) / this.f2113lS.f5521dM;
        }

        /* renamed from: O */
        public long m3087O(long j2) {
            return (j2 * 1000000) / this.f2112km;
        }

        /* renamed from: W */
        public long m3089W(long j2) {
            return (j2 * this.f2112km) / 1000000;
        }

        /* renamed from: a */
        public AudioTrack m3090a(boolean z, C0913d c0913d, int i2) throws InterfaceC0917h.b {
            try {
                AudioTrack m3081b = m3081b(z, c0913d, i2);
                int state = m3081b.getState();
                if (state == 1) {
                    return m3081b;
                }
                try {
                    m3081b.release();
                } catch (Exception unused) {
                }
                throw new InterfaceC0917h.b(state, this.f2112km, this.f2116lV, this.f2111kk, this.f2113lS, m3092eA(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e2) {
                throw new InterfaceC0917h.b(0, this.f2112km, this.f2116lV, this.f2111kk, this.f2113lS, m3092eA(), e2);
            }
        }

        /* renamed from: b */
        private AudioTrack m3081b(boolean z, C0913d c0913d, int i2) {
            if (C1392ai.acV >= 29) {
                return m3082c(z, c0913d, i2);
            }
            if (C1392ai.acV >= 21) {
                return m3083d(z, c0913d, i2);
            }
            return m3080a(c0913d, i2);
        }

        /* renamed from: c */
        private AudioTrack m3082c(boolean z, C0913d c0913d, int i2) {
            return new AudioTrack.Builder().setAudioAttributes(m3079a(c0913d, z)).setAudioFormat(C0923n.m3048c(this.f2112km, this.f2116lV, this.f2117lW)).setTransferMode(1).setBufferSizeInBytes(this.f2111kk).setSessionId(i2).setOffloadedPlayback(this.f2115lU == 1).build();
        }

        /* renamed from: d */
        private AudioTrack m3083d(boolean z, C0913d c0913d, int i2) {
            return new AudioTrack(m3079a(c0913d, z), C0923n.m3048c(this.f2112km, this.f2116lV, this.f2117lW), this.f2111kk, 1, i2);
        }

        /* renamed from: a */
        private AudioTrack m3080a(C0913d c0913d, int i2) {
            int m5907fM = C1392ai.m5907fM(c0913d.f1973jG);
            if (i2 == 0) {
                return new AudioTrack(m5907fM, this.f2112km, this.f2116lV, this.f2117lW, this.f2111kk, 1);
            }
            return new AudioTrack(m5907fM, this.f2112km, this.f2116lV, this.f2117lW, this.f2111kk, 1, i2);
        }

        /* renamed from: g */
        private int m3085g(int i2, boolean z) {
            if (i2 != 0) {
                return i2;
            }
            int i3 = this.f2115lU;
            if (i3 == 0) {
                return m3086j(z ? 8.0f : 1.0f);
            }
            if (i3 == 1) {
                return m3078X(50000000L);
            }
            if (i3 == 2) {
                return m3078X(250000L);
            }
            throw new IllegalStateException();
        }

        /* renamed from: X */
        private int m3078X(long j2) {
            int m3041aD = C0923n.m3041aD(this.f2117lW);
            if (this.f2117lW == 5) {
                m3041aD *= 2;
            }
            return (int) ((j2 * m3041aD) / 1000000);
        }

        /* renamed from: j */
        private int m3086j(float f2) {
            int minBufferSize = AudioTrack.getMinBufferSize(this.f2112km, this.f2116lV, this.f2117lW);
            C1383a.checkState(minBufferSize != -2);
            int m5912k = C1392ai.m5912k(minBufferSize * 4, ((int) m3089W(250000L)) * this.f2110kj, Math.max(minBufferSize, ((int) m3089W(750000L)) * this.f2110kj));
            return f2 != 1.0f ? Math.round(m5912k * f2) : m5912k;
        }

        /* renamed from: a */
        private static AudioAttributes m3079a(C0913d c0913d, boolean z) {
            if (z) {
                return m3084ez();
            }
            return c0913d.m2910dA();
        }

        /* renamed from: ez */
        private static AudioAttributes m3084ez() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        /* renamed from: eA */
        public boolean m3092eA() {
            return this.f2115lU == 1;
        }
    }

    /* renamed from: com.applovin.exoplayer2.b.n$f */
    private static final class f<T extends Exception> {

        /* renamed from: me */
        private final long f2126me;

        /* renamed from: mf */
        private T f2127mf;

        /* renamed from: mg */
        private long f2128mg;

        public f(long j2) {
            this.f2126me = j2;
        }

        /* renamed from: h */
        public void m3093h(T t) throws Exception {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f2127mf == null) {
                this.f2127mf = t;
                this.f2128mg = this.f2126me + elapsedRealtime;
            }
            if (elapsedRealtime >= this.f2128mg) {
                T t2 = this.f2127mf;
                if (t2 != t) {
                    t2.addSuppressed(t);
                }
                T t3 = this.f2127mf;
                clear();
                throw t3;
            }
        }

        public void clear() {
            this.f2127mf = null;
        }
    }
}
