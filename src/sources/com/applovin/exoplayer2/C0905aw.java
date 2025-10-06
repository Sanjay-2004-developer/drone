package com.applovin.exoplayer2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.applovin.exoplayer2.C0897ao;
import com.applovin.exoplayer2.C0907ay;
import com.applovin.exoplayer2.C0909b;
import com.applovin.exoplayer2.C0938c;
import com.applovin.exoplayer2.C1353k;
import com.applovin.exoplayer2.InterfaceC0896an;
import com.applovin.exoplayer2.InterfaceC1447q;
import com.applovin.exoplayer2.p022a.C0881a;
import com.applovin.exoplayer2.p023b.C0913d;
import com.applovin.exoplayer2.p023b.InterfaceC0916g;
import com.applovin.exoplayer2.p024c.C0943e;
import com.applovin.exoplayer2.p024c.C0946h;
import com.applovin.exoplayer2.p028e.C1110f;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.InterfaceC1226e;
import com.applovin.exoplayer2.p048h.C1259ad;
import com.applovin.exoplayer2.p048h.C1267f;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p048h.InterfaceC1279r;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.InterfaceC1339l;
import com.applovin.exoplayer2.p061j.AbstractC1351j;
import com.applovin.exoplayer2.p061j.C1344c;
import com.applovin.exoplayer2.p061j.C1349h;
import com.applovin.exoplayer2.p062k.C1369n;
import com.applovin.exoplayer2.p062k.InterfaceC1359d;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1384aa;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1399g;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.InterfaceC1396d;
import com.applovin.exoplayer2.p064m.C1443o;
import com.applovin.exoplayer2.p064m.InterfaceC1439k;
import com.applovin.exoplayer2.p064m.InterfaceC1440l;
import com.applovin.exoplayer2.p064m.InterfaceC1442n;
import com.applovin.exoplayer2.p064m.p065a.C1429i;
import com.applovin.exoplayer2.p064m.p065a.InterfaceC1421a;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* renamed from: com.applovin.exoplayer2.aw */
/* loaded from: classes.dex */
public class C0905aw extends AbstractC1063d implements InterfaceC1447q {

    /* renamed from: N */
    private C0913d f1852N;

    /* renamed from: bB */
    protected final InterfaceC0900ar[] f1853bB;

    /* renamed from: bM */
    private final C0881a f1854bM;

    /* renamed from: hA */
    private final C0937bc f1855hA;

    /* renamed from: hB */
    private final long f1856hB;

    /* renamed from: hC */
    private C1468v f1857hC;

    /* renamed from: hD */
    private C1468v f1858hD;

    /* renamed from: hE */
    private AudioTrack f1859hE;

    /* renamed from: hF */
    private Object f1860hF;

    /* renamed from: hG */
    private Surface f1861hG;

    /* renamed from: hH */
    private SurfaceHolder f1862hH;

    /* renamed from: hI */
    private C1429i f1863hI;

    /* renamed from: hJ */
    private boolean f1864hJ;

    /* renamed from: hK */
    private TextureView f1865hK;

    /* renamed from: hL */
    private int f1866hL;

    /* renamed from: hM */
    private int f1867hM;

    /* renamed from: hN */
    private int f1868hN;

    /* renamed from: hO */
    private int f1869hO;

    /* renamed from: hP */
    private C0943e f1870hP;

    /* renamed from: hQ */
    private C0943e f1871hQ;

    /* renamed from: hR */
    private int f1872hR;

    /* renamed from: hS */
    private float f1873hS;

    /* renamed from: hT */
    private boolean f1874hT;

    /* renamed from: hU */
    private List<C1289a> f1875hU;

    /* renamed from: hV */
    private boolean f1876hV;

    /* renamed from: hW */
    private boolean f1877hW;

    /* renamed from: hX */
    private C1384aa f1878hX;

    /* renamed from: hY */
    private boolean f1879hY;

    /* renamed from: hZ */
    private boolean f1880hZ;

    /* renamed from: hq */
    private final C1399g f1881hq;

    /* renamed from: hr */
    private final Context f1882hr;

    /* renamed from: hs */
    private final C1448r f1883hs;

    /* renamed from: ht */
    private final b f1884ht;

    /* renamed from: hu */
    private final c f1885hu;

    /* renamed from: hv */
    private final CopyOnWriteArraySet<InterfaceC0896an.d> f1886hv;

    /* renamed from: hw */
    private final C0909b f1887hw;

    /* renamed from: hx */
    private final C0938c f1888hx;

    /* renamed from: hy */
    private final C0907ay f1889hy;

    /* renamed from: hz */
    private final C0936bb f1890hz;

    /* renamed from: ia */
    private C1445o f1891ia;

    /* renamed from: ib */
    private C1443o f1892ib;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static int m2812f(boolean z, int i2) {
        return (!z || i2 == 1) ? 1 : 2;
    }

    @Deprecated
    /* renamed from: com.applovin.exoplayer2.aw$a */
    public static final class a {

        /* renamed from: E */
        private final Context f1893E;

        /* renamed from: N */
        private C0913d f1894N;

        /* renamed from: bC */
        private AbstractC1351j f1895bC;

        /* renamed from: bK */
        private boolean f1896bK;

        /* renamed from: bL */
        private InterfaceC1279r f1897bL;

        /* renamed from: bM */
        private C0881a f1898bM;

        /* renamed from: bO */
        private InterfaceC1359d f1899bO;

        /* renamed from: bP */
        private long f1900bP;

        /* renamed from: bQ */
        private long f1901bQ;

        /* renamed from: bR */
        private InterfaceC1396d f1902bR;

        /* renamed from: bY */
        private C0904av f1903bY;

        /* renamed from: bZ */
        private boolean f1904bZ;

        /* renamed from: cl */
        private InterfaceC0883aa f1905cl;

        /* renamed from: ct */
        private InterfaceC1472z f1906ct;

        /* renamed from: cu */
        private long f1907cu;

        /* renamed from: gU */
        private Looper f1908gU;

        /* renamed from: hB */
        private long f1909hB;

        /* renamed from: hL */
        private int f1910hL;

        /* renamed from: hM */
        private int f1911hM;

        /* renamed from: hT */
        private boolean f1912hT;

        /* renamed from: hX */
        private C1384aa f1913hX;

        /* renamed from: ic */
        private final InterfaceC0903au f1914ic;

        /* renamed from: id */
        private long f1915id;

        /* renamed from: ie */
        private boolean f1916ie;

        /* renamed from: if */
        private int f1917if;

        /* renamed from: ig */
        private boolean f1918ig;

        /* renamed from: ih */
        private boolean f1919ih;

        @Deprecated
        public a(Context context) {
            this(context, new C1444n(context), new C1110f());
        }

        @Deprecated
        public a(Context context, InterfaceC0903au interfaceC0903au, InterfaceC1182l interfaceC1182l) {
            this(context, interfaceC0903au, new C1344c(context), new C1267f(context, interfaceC1182l), new C1382l(), C1369n.m5717i(context), new C0881a(InterfaceC1396d.abJ));
        }

        @Deprecated
        public a(Context context, InterfaceC0903au interfaceC0903au, AbstractC1351j abstractC1351j, InterfaceC1279r interfaceC1279r, InterfaceC0883aa interfaceC0883aa, InterfaceC1359d interfaceC1359d, C0881a c0881a) {
            this.f1893E = context;
            this.f1914ic = interfaceC0903au;
            this.f1895bC = abstractC1351j;
            this.f1897bL = interfaceC1279r;
            this.f1905cl = interfaceC0883aa;
            this.f1899bO = interfaceC1359d;
            this.f1898bM = c0881a;
            this.f1908gU = C1392ai.m5920pZ();
            this.f1894N = C0913d.f1970jD;
            this.f1917if = 0;
            this.f1910hL = 1;
            this.f1911hM = 0;
            this.f1896bK = true;
            this.f1903bY = C0904av.f1849hn;
            this.f1900bP = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
            this.f1901bQ = MBInterstitialActivity.WEB_LOAD_TIME;
            this.f1906ct = new C1353k.a().m5670ao();
            this.f1902bR = InterfaceC1396d.abJ;
            this.f1907cu = 500L;
            this.f1909hB = 2000L;
        }

        @Deprecated
        /* renamed from: cY */
        public C0905aw m2859cY() {
            C1383a.checkState(!this.f1919ih);
            this.f1919ih = true;
            return new C0905aw(this);
        }
    }

    protected C0905aw(a aVar) {
        C0905aw c0905aw;
        C1399g c1399g = new C1399g();
        this.f1881hq = c1399g;
        try {
            Context applicationContext = aVar.f1893E.getApplicationContext();
            this.f1882hr = applicationContext;
            C0881a c0881a = aVar.f1898bM;
            this.f1854bM = c0881a;
            this.f1878hX = aVar.f1913hX;
            this.f1852N = aVar.f1894N;
            this.f1866hL = aVar.f1910hL;
            this.f1867hM = aVar.f1911hM;
            this.f1874hT = aVar.f1912hT;
            this.f1856hB = aVar.f1909hB;
            b bVar = new b();
            this.f1884ht = bVar;
            c cVar = new c();
            this.f1885hu = cVar;
            this.f1886hv = new CopyOnWriteArraySet<>();
            Handler handler = new Handler(aVar.f1908gU);
            InterfaceC0900ar[] mo2780a = aVar.f1914ic.mo2780a(handler, bVar, bVar, bVar, bVar);
            this.f1853bB = mo2780a;
            this.f1873hS = 1.0f;
            if (C1392ai.acV < 21) {
                this.f1872hR = m2796ah(0);
            } else {
                this.f1872hR = C1253h.m4878c(applicationContext);
            }
            this.f1875hU = Collections.emptyList();
            this.f1876hV = true;
            try {
                C1448r c1448r = new C1448r(mo2780a, aVar.f1895bC, aVar.f1897bL, aVar.f1905cl, aVar.f1899bO, c0881a, aVar.f1896bK, aVar.f1903bY, aVar.f1900bP, aVar.f1901bQ, aVar.f1906ct, aVar.f1907cu, aVar.f1904bZ, aVar.f1902bR, aVar.f1908gU, this, new InterfaceC0896an.a.C9408a().m2723a(20, 21, 22, 23, 24, 25, 26, 27).m2725cC());
                c0905aw = this;
                try {
                    c0905aw.f1883hs = c1448r;
                    c1448r.m6340a((InterfaceC0896an.b) bVar);
                    c1448r.m6343a((InterfaceC1447q.a) bVar);
                    if (aVar.f1915id > 0) {
                        c1448r.m6352j(aVar.f1915id);
                    }
                    C0909b c0909b = new C0909b(aVar.f1893E, handler, bVar);
                    c0905aw.f1887hw = c0909b;
                    c0909b.setEnabled(aVar.f1918ig);
                    C0938c c0938c = new C0938c(aVar.f1893E, handler, bVar);
                    c0905aw.f1888hx = c0938c;
                    c0938c.m3253a(aVar.f1916ie ? c0905aw.f1852N : null);
                    C0907ay c0907ay = new C0907ay(aVar.f1893E, handler, bVar);
                    c0905aw.f1889hy = c0907ay;
                    c0907ay.m2880aj(C1392ai.m5907fM(c0905aw.f1852N.f1973jG));
                    C0936bb c0936bb = new C0936bb(aVar.f1893E);
                    c0905aw.f1890hz = c0936bb;
                    c0936bb.setEnabled(aVar.f1917if != 0);
                    C0937bc c0937bc = new C0937bc(aVar.f1893E);
                    c0905aw.f1855hA = c0937bc;
                    c0937bc.setEnabled(aVar.f1917if == 2);
                    c0905aw.f1891ia = m2786a(c0907ay);
                    c0905aw.f1892ib = C1443o.afk;
                    c0905aw.m2789a(1, 10, Integer.valueOf(c0905aw.f1872hR));
                    c0905aw.m2789a(2, 10, Integer.valueOf(c0905aw.f1872hR));
                    c0905aw.m2789a(1, 3, c0905aw.f1852N);
                    c0905aw.m2789a(2, 4, Integer.valueOf(c0905aw.f1866hL));
                    c0905aw.m2789a(2, 5, Integer.valueOf(c0905aw.f1867hM));
                    c0905aw.m2789a(1, 9, Boolean.valueOf(c0905aw.f1874hT));
                    c0905aw.m2789a(2, 7, cVar);
                    c0905aw.m2789a(6, 8, cVar);
                    c1399g.m5950oN();
                } catch (Throwable th) {
                    th = th;
                    c0905aw.f1881hq.m5950oN();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                c0905aw = this;
            }
        } catch (Throwable th3) {
            th = th3;
            c0905aw = this;
        }
    }

    /* renamed from: ay */
    public boolean m2827ay() {
        m2809cX();
        return this.f1883hs.m6349ay();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aY */
    public C1443o mo2702aY() {
        return this.f1892ib;
    }

    /* renamed from: cS */
    public void m2829cS() {
        m2809cX();
        m2805cT();
        m2819i((Object) null);
        m2815g(0, 0);
    }

    /* renamed from: a */
    public void m2824a(SurfaceHolder surfaceHolder) {
        m2809cX();
        if (surfaceHolder == null) {
            m2829cS();
            return;
        }
        m2805cT();
        this.f1864hJ = true;
        this.f1862hH = surfaceHolder;
        surfaceHolder.addCallback(this.f1884ht);
        Surface surface = surfaceHolder.getSurface();
        if (surface != null && surface.isValid()) {
            m2819i(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            m2815g(surfaceFrame.width(), surfaceFrame.height());
        } else {
            m2819i((Object) null);
            m2815g(0, 0);
        }
    }

    /* renamed from: b */
    public void m2828b(SurfaceHolder surfaceHolder) {
        m2809cX();
        if (surfaceHolder == null || surfaceHolder != this.f1862hH) {
            return;
        }
        m2829cS();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: a */
    public void mo2675a(SurfaceView surfaceView) {
        m2809cX();
        if (surfaceView instanceof InterfaceC1439k) {
            m2805cT();
            m2819i(surfaceView);
            m2804c(surfaceView.getHolder());
        } else {
            if (surfaceView instanceof C1429i) {
                m2805cT();
                this.f1863hI = (C1429i) surfaceView;
                this.f1883hs.m6339a(this.f1885hu).m2732ad(10000).m2743h(this.f1863hI).m2741cM();
                this.f1863hI.m6160a(this.f1884ht);
                m2819i(this.f1863hI.getVideoSurface());
                m2804c(surfaceView.getHolder());
                return;
            }
            m2824a(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: b */
    public void mo2707b(SurfaceView surfaceView) {
        m2809cX();
        m2828b(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: a */
    public void mo2676a(TextureView textureView) {
        m2809cX();
        if (textureView == null) {
            m2829cS();
            return;
        }
        m2805cT();
        this.f1865hK = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            C1409q.m6001h("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f1884ht);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            m2819i((Object) null);
            m2815g(0, 0);
        } else {
            m2790a(surfaceTexture);
            m2815g(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: b */
    public void mo2708b(TextureView textureView) {
        m2809cX();
        if (textureView == null || textureView != this.f1865hK) {
            return;
        }
        m2829cS();
    }

    /* renamed from: h */
    public void m2832h(float f2) {
        m2809cX();
        float m5849a = C1392ai.m5849a(f2, 0.0f, 1.0f);
        if (this.f1873hS == m5849a) {
            return;
        }
        this.f1873hS = m5849a;
        m2806cU();
        this.f1854bM.mo2352g(m5849a);
        Iterator<InterfaceC0896an.d> it = this.f1886hv.iterator();
        while (it.hasNext()) {
            it.next().mo2352g(m5849a);
        }
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: bd */
    public List<C1289a> mo2710bd() {
        m2809cX();
        return this.f1875hU;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: az */
    public Looper mo2705az() {
        return this.f1883hs.mo2705az();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: a */
    public void mo2677a(InterfaceC0896an.d dVar) {
        C1383a.checkNotNull(dVar);
        this.f1886hv.add(dVar);
        m2830f(dVar);
    }

    @Deprecated
    /* renamed from: f */
    public void m2830f(InterfaceC0896an.b bVar) {
        C1383a.checkNotNull(bVar);
        this.f1883hs.m6340a(bVar);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: b */
    public void mo2709b(InterfaceC0896an.d dVar) {
        C1383a.checkNotNull(dVar);
        this.f1886hv.remove(dVar);
        m2831g(dVar);
    }

    @Deprecated
    /* renamed from: g */
    public void m2831g(InterfaceC0896an.b bVar) {
        this.f1883hs.m6350b(bVar);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aB */
    public int mo2679aB() {
        m2809cX();
        return this.f1883hs.mo2679aB();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aC */
    public int mo2680aC() {
        m2809cX();
        return this.f1883hs.mo2680aC();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an, com.applovin.exoplayer2.InterfaceC1447q
    /* renamed from: aw, reason: merged with bridge method [inline-methods] */
    public C1446p mo2704ax() {
        m2809cX();
        return this.f1883hs.mo2704ax();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aA */
    public InterfaceC0896an.a mo2678aA() {
        m2809cX();
        return this.f1883hs.mo2678aA();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aD */
    public void mo2681aD() {
        m2809cX();
        boolean mo2682aE = mo2682aE();
        int m3252a = this.f1888hx.m3252a(mo2682aE, 2);
        m2801b(mo2682aE, m3252a, m2812f(mo2682aE, m3252a));
        this.f1883hs.mo2681aD();
    }

    /* renamed from: a */
    public void m2825a(InterfaceC1277p interfaceC1277p) {
        m2809cX();
        this.f1883hs.m6342a(interfaceC1277p);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: k */
    public void mo2711k(boolean z) {
        m2809cX();
        int m3252a = this.f1888hx.m3252a(z, mo2679aB());
        m2801b(z, m3252a, m2812f(z, m3252a));
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aE */
    public boolean mo2682aE() {
        m2809cX();
        return this.f1883hs.mo2682aE();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aF */
    public int mo2683aF() {
        m2809cX();
        return this.f1883hs.mo2683aF();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: u */
    public void mo2714u(int i2) {
        m2809cX();
        this.f1883hs.mo2714u(i2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: l */
    public void mo2712l(boolean z) {
        m2809cX();
        this.f1883hs.mo2712l(z);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aG */
    public boolean mo2684aG() {
        m2809cX();
        return this.f1883hs.mo2684aG();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: a */
    public void mo2674a(int i2, long j2) {
        m2809cX();
        this.f1854bM.m2346dq();
        this.f1883hs.mo2674a(i2, j2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aH */
    public long mo2685aH() {
        m2809cX();
        return this.f1883hs.mo2685aH();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aI */
    public long mo2686aI() {
        m2809cX();
        return this.f1883hs.mo2686aI();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aJ */
    public long mo2687aJ() {
        m2809cX();
        return this.f1883hs.mo2687aJ();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: av */
    public C0895am mo2703av() {
        m2809cX();
        return this.f1883hs.mo2703av();
    }

    public void release() {
        AudioTrack audioTrack;
        m2809cX();
        if (C1392ai.acV < 21 && (audioTrack = this.f1859hE) != null) {
            audioTrack.release();
            this.f1859hE = null;
        }
        this.f1887hw.setEnabled(false);
        this.f1889hy.release();
        this.f1890hz.m3236C(false);
        this.f1855hA.m3238C(false);
        this.f1888hx.release();
        this.f1883hs.release();
        this.f1854bM.release();
        m2805cT();
        Surface surface = this.f1861hG;
        if (surface != null) {
            surface.release();
            this.f1861hG = null;
        }
        if (this.f1879hY) {
            ((C1384aa) C1383a.checkNotNull(this.f1878hX)).m5797fF(0);
            this.f1879hY = false;
        }
        this.f1875hU = Collections.emptyList();
        this.f1880hZ = true;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aU */
    public C1259ad mo2698aU() {
        m2809cX();
        return this.f1883hs.mo2698aU();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aV */
    public C1349h mo2699aV() {
        m2809cX();
        return this.f1883hs.mo2699aV();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aW */
    public C0885ac mo2700aW() {
        return this.f1883hs.mo2700aW();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aX */
    public AbstractC0935ba mo2701aX() {
        m2809cX();
        return this.f1883hs.mo2701aX();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aK */
    public int mo2688aK() {
        m2809cX();
        return this.f1883hs.mo2688aK();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aL */
    public int mo2689aL() {
        m2809cX();
        return this.f1883hs.mo2689aL();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aM */
    public long mo2690aM() {
        m2809cX();
        return this.f1883hs.mo2690aM();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aN */
    public long mo2691aN() {
        m2809cX();
        return this.f1883hs.mo2691aN();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aO */
    public long mo2692aO() {
        m2809cX();
        return this.f1883hs.mo2692aO();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aP */
    public boolean mo2693aP() {
        m2809cX();
        return this.f1883hs.mo2693aP();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aQ */
    public int mo2694aQ() {
        m2809cX();
        return this.f1883hs.mo2694aQ();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aR */
    public int mo2695aR() {
        m2809cX();
        return this.f1883hs.mo2695aR();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aS */
    public long mo2696aS() {
        m2809cX();
        return this.f1883hs.mo2696aS();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aT */
    public long mo2697aT() {
        m2809cX();
        return this.f1883hs.mo2697aT();
    }

    /* renamed from: cT */
    private void m2805cT() {
        if (this.f1863hI != null) {
            this.f1883hs.m6339a(this.f1885hu).m2732ad(10000).m2743h(null).m2741cM();
            this.f1863hI.m6161b(this.f1884ht);
            this.f1863hI = null;
        }
        TextureView textureView = this.f1865hK;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f1884ht) {
                C1409q.m6001h("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f1865hK.setSurfaceTextureListener(null);
            }
            this.f1865hK = null;
        }
        SurfaceHolder surfaceHolder = this.f1862hH;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f1884ht);
            this.f1862hH = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2790a(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        m2819i(surface);
        this.f1861hG = surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m2819i(Object obj) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        InterfaceC0900ar[] interfaceC0900arArr = this.f1853bB;
        int length = interfaceC0900arArr.length;
        int i2 = 0;
        while (true) {
            z = true;
            if (i2 >= length) {
                break;
            }
            InterfaceC0900ar interfaceC0900ar = interfaceC0900arArr[i2];
            if (interfaceC0900ar.mo2752M() == 2) {
                arrayList.add(this.f1883hs.m6339a(interfaceC0900ar).m2732ad(1).m2743h(obj).m2741cM());
            }
            i2++;
        }
        Object obj2 = this.f1860hF;
        if (obj2 == null || obj2 == obj) {
            z = false;
        } else {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C0897ao) it.next()).m2744y(this.f1856hB);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
            }
            z = false;
            Object obj3 = this.f1860hF;
            Surface surface = this.f1861hG;
            if (obj3 == surface) {
                surface.release();
                this.f1861hG = null;
            }
        }
        this.f1860hF = obj;
        if (z) {
            this.f1883hs.m6346a(false, C1446p.m6294a(new C1451u(3), 1003));
        }
    }

    /* renamed from: c */
    private void m2804c(SurfaceHolder surfaceHolder) {
        this.f1864hJ = false;
        this.f1862hH = surfaceHolder;
        surfaceHolder.addCallback(this.f1884ht);
        Surface surface = this.f1862hH.getSurface();
        if (surface != null && surface.isValid()) {
            Rect surfaceFrame = this.f1862hH.getSurfaceFrame();
            m2815g(surfaceFrame.width(), surfaceFrame.height());
        } else {
            m2815g(0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m2815g(int i2, int i3) {
        if (i2 == this.f1868hN && i3 == this.f1869hO) {
            return;
        }
        this.f1868hN = i2;
        this.f1869hO = i3;
        this.f1854bM.mo2351f(i2, i3);
        Iterator<InterfaceC0896an.d> it = this.f1886hv.iterator();
        while (it.hasNext()) {
            it.next().mo2351f(i2, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cU */
    public void m2806cU() {
        m2789a(1, 2, Float.valueOf(this.f1873hS * this.f1888hx.m3254n()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cV */
    public void m2807cV() {
        this.f1854bM.mo2293A(this.f1874hT);
        Iterator<InterfaceC0896an.d> it = this.f1886hv.iterator();
        while (it.hasNext()) {
            it.next().mo2293A(this.f1874hT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m2801b(boolean z, int i2, int i3) {
        int i4 = 0;
        boolean z2 = z && i2 != -1;
        if (z2 && i2 != 1) {
            i4 = 1;
        }
        this.f1883hs.m6345a(z2, i4, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cW */
    public void m2808cW() {
        int mo2679aB = mo2679aB();
        if (mo2679aB != 1) {
            if (mo2679aB == 2 || mo2679aB == 3) {
                this.f1890hz.m3236C(mo2682aE() && !m2827ay());
                this.f1855hA.m3238C(mo2682aE());
                return;
            } else if (mo2679aB != 4) {
                throw new IllegalStateException();
            }
        }
        this.f1890hz.m3236C(false);
        this.f1855hA.m3238C(false);
    }

    /* renamed from: cX */
    private void m2809cX() {
        this.f1881hq.m5953oQ();
        if (Thread.currentThread() != mo2705az().getThread()) {
            String m5859a = C1392ai.m5859a("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), mo2705az().getThread().getName());
            if (this.f1876hV) {
                throw new IllegalStateException(m5859a);
            }
            C1409q.m5996b("SimpleExoPlayer", m5859a, this.f1877hW ? null : new IllegalStateException());
            this.f1877hW = true;
        }
    }

    /* renamed from: a */
    private void m2789a(int i2, int i3, Object obj) {
        for (InterfaceC0900ar interfaceC0900ar : this.f1853bB) {
            if (interfaceC0900ar.mo2752M() == i2) {
                this.f1883hs.m6339a(interfaceC0900ar).m2732ad(i3).m2743h(obj).m2741cM();
            }
        }
    }

    /* renamed from: ah */
    private int m2796ah(int i2) {
        AudioTrack audioTrack = this.f1859hE;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i2) {
            this.f1859hE.release();
            this.f1859hE = null;
        }
        if (this.f1859hE == null) {
            this.f1859hE = new AudioTrack(3, 4000, 4, 2, 2, 0, i2);
        }
        return this.f1859hE.getAudioSessionId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static C1445o m2786a(C0907ay c0907ay) {
        return new C1445o(0, c0907ay.m2881da(), c0907ay.m2882db());
    }

    /* renamed from: com.applovin.exoplayer2.aw$b */
    private final class b implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, InterfaceC0896an.b, C0907ay.a, C0909b.b, InterfaceC0916g, C0938c.b, InterfaceC1226e, InterfaceC1339l, C1429i.a, InterfaceC1442n, InterfaceC1447q.a {
        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2305a(C0884ab c0884ab, int i2) {
            InterfaceC0896an.b.CC.$default$a(this, c0884ab, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2306a(C0885ac c0885ac) {
            InterfaceC0896an.b.CC.$default$a(this, c0885ac);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2307a(C0893ak c0893ak) {
            InterfaceC0896an.b.CC.$default$a(this, c0893ak);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2308a(InterfaceC0896an.e eVar, InterfaceC0896an.e eVar2, int i2) {
            InterfaceC0896an.b.CC.$default$a(this, eVar, eVar2, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2310a(InterfaceC0896an interfaceC0896an, InterfaceC0896an.c cVar) {
            InterfaceC0896an.b.CC.$default$a(this, interfaceC0896an, cVar);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2313a(C1259ad c1259ad, C1349h c1349h) {
            InterfaceC0896an.b.CC.$default$a(this, c1259ad, c1349h);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: aa */
        public /* synthetic */ void mo2321aa(int i2) {
            InterfaceC0896an.b.CC.$default$aa(this, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: ab */
        public /* synthetic */ void mo2322ab(int i2) {
            InterfaceC0896an.b.CC.$default$ab(this, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: ac */
        public /* synthetic */ void mo2323ac(int i2) {
            InterfaceC0896an.b.CC.$default$ac(this, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: b */
        public /* synthetic */ void mo2328b(C0893ak c0893ak) {
            InterfaceC0896an.b.CC.$default$b(this, c0893ak);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: b */
        public /* synthetic */ void mo2329b(C0895am c0895am) {
            InterfaceC0896an.b.CC.$default$b(this, c0895am);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: b */
        public /* synthetic */ void mo2330b(AbstractC0935ba abstractC0935ba, int i2) {
            InterfaceC0896an.b.CC.$default$b(this, abstractC0935ba, i2);
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
        /* renamed from: c */
        public /* synthetic */ void mo2338c(C1468v c1468v) {
            InterfaceC0916g.CC.$default$c(this, c1468v);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: cD */
        public /* synthetic */ void mo2340cD() {
            InterfaceC0896an.b.CC.$default$cD(this);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: d */
        public /* synthetic */ void mo2343d(InterfaceC0896an.a aVar) {
            InterfaceC0896an.b.CC.$default$d(this, aVar);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: d */
        public /* synthetic */ void mo2345d(boolean z, int i2) {
            InterfaceC0896an.b.CC.$default$d(this, z, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC1447q.a
        /* renamed from: i */
        public /* synthetic */ void mo2866i(boolean z) {
            InterfaceC1447q.a.CC.$default$i(this, z);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: x */
        public /* synthetic */ void mo2357x(boolean z) {
            InterfaceC0896an.b.CC.$default$x(this, z);
        }

        @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
        /* renamed from: y */
        public /* synthetic */ void mo2358y(C1468v c1468v) {
            InterfaceC1442n.CC.$default$y(this, c1468v);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: y */
        public /* synthetic */ void mo2359y(boolean z) {
            InterfaceC0896an.b.CC.$default$y(this, z);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: z */
        public /* synthetic */ void mo2361z(boolean z) {
            InterfaceC0896an.b.CC.$default$z(this, z);
        }

        private b() {
        }

        @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
        /* renamed from: a */
        public void mo2311a(C0943e c0943e) {
            C0905aw.this.f1870hP = c0943e;
            C0905aw.this.f1854bM.mo2311a(c0943e);
        }

        @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
        /* renamed from: a */
        public void mo2319a(String str, long j2, long j3) {
            C0905aw.this.f1854bM.mo2319a(str, j2, j3);
        }

        @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
        /* renamed from: a */
        public void mo2316a(C1468v c1468v, C0946h c0946h) {
            C0905aw.this.f1857hC = c1468v;
            C0905aw.this.f1854bM.mo2316a(c1468v, c0946h);
        }

        @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
        /* renamed from: b */
        public void mo2324b(int i2, long j2) {
            C0905aw.this.f1854bM.mo2324b(i2, j2);
        }

        @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
        /* renamed from: a */
        public void mo2314a(C1443o c1443o) {
            C0905aw.this.f1892ib = c1443o;
            C0905aw.this.f1854bM.mo2314a(c1443o);
            Iterator it = C0905aw.this.f1886hv.iterator();
            while (it.hasNext()) {
                ((InterfaceC0896an.d) it.next()).mo2314a(c1443o);
            }
        }

        @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
        /* renamed from: a */
        public void mo2318a(Object obj, long j2) {
            C0905aw.this.f1854bM.mo2318a(obj, j2);
            if (C0905aw.this.f1860hF == obj) {
                Iterator it = C0905aw.this.f1886hv.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0896an.d) it.next()).mo2341cE();
                }
            }
        }

        @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
        /* renamed from: r */
        public void mo2354r(String str) {
            C0905aw.this.f1854bM.mo2354r(str);
        }

        @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
        /* renamed from: b */
        public void mo2331b(C0943e c0943e) {
            C0905aw.this.f1854bM.mo2331b(c0943e);
            C0905aw.this.f1857hC = null;
            C0905aw.this.f1870hP = null;
        }

        @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
        /* renamed from: a */
        public void mo2303a(long j2, int i2) {
            C0905aw.this.f1854bM.mo2303a(j2, i2);
        }

        @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
        /* renamed from: a */
        public void mo2317a(Exception exc) {
            C0905aw.this.f1854bM.mo2317a(exc);
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
        /* renamed from: c */
        public void mo2337c(C0943e c0943e) {
            C0905aw.this.f1871hQ = c0943e;
            C0905aw.this.f1854bM.mo2337c(c0943e);
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
        /* renamed from: b */
        public void mo2334b(String str, long j2, long j3) {
            C0905aw.this.f1854bM.mo2334b(str, j2, j3);
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
        /* renamed from: b */
        public void mo2332b(C1468v c1468v, C0946h c0946h) {
            C0905aw.this.f1858hD = c1468v;
            C0905aw.this.f1854bM.mo2332b(c1468v, c0946h);
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
        /* renamed from: z */
        public void mo2360z(long j2) {
            C0905aw.this.f1854bM.mo2360z(j2);
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
        /* renamed from: a */
        public void mo2296a(int i2, long j2, long j3) {
            C0905aw.this.f1854bM.mo2296a(i2, j2, j3);
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
        /* renamed from: s */
        public void mo2355s(String str) {
            C0905aw.this.f1854bM.mo2355s(str);
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
        /* renamed from: d */
        public void mo2344d(C0943e c0943e) {
            C0905aw.this.f1854bM.mo2344d(c0943e);
            C0905aw.this.f1858hD = null;
            C0905aw.this.f1871hQ = null;
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
        /* renamed from: A */
        public void mo2293A(boolean z) {
            if (C0905aw.this.f1874hT == z) {
                return;
            }
            C0905aw.this.f1874hT = z;
            C0905aw.this.m2807cV();
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
        /* renamed from: b */
        public void mo2333b(Exception exc) {
            C0905aw.this.f1854bM.mo2333b(exc);
        }

        @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
        /* renamed from: c */
        public void mo2339c(Exception exc) {
            C0905aw.this.f1854bM.mo2339c(exc);
        }

        @Override // com.applovin.exoplayer2.p051i.InterfaceC1339l
        /* renamed from: e */
        public void mo2864e(List<C1289a> list) {
            C0905aw.this.f1875hU = list;
            Iterator it = C0905aw.this.f1886hv.iterator();
            while (it.hasNext()) {
                ((InterfaceC0896an.d) it.next()).mo2349e(list);
            }
        }

        @Override // com.applovin.exoplayer2.p040g.InterfaceC1226e
        /* renamed from: a */
        public void mo2861a(C1212a c1212a) {
            C0905aw.this.f1854bM.mo2312a(c1212a);
            C0905aw.this.f1883hs.m6341a(c1212a);
            Iterator it = C0905aw.this.f1886hv.iterator();
            while (it.hasNext()) {
                ((InterfaceC0896an.d) it.next()).mo2312a(c1212a);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (C0905aw.this.f1864hJ) {
                C0905aw.this.m2819i(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
            C0905aw.this.m2815g(i3, i4);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (C0905aw.this.f1864hJ) {
                C0905aw.this.m2819i((Object) null);
            }
            C0905aw.this.m2815g(0, 0);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
            C0905aw.this.m2790a(surfaceTexture);
            C0905aw.this.m2815g(i2, i3);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
            C0905aw.this.m2815g(i2, i3);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C0905aw.this.m2819i((Object) null);
            C0905aw.this.m2815g(0, 0);
            return true;
        }

        @Override // com.applovin.exoplayer2.p064m.p065a.C1429i.a
        /* renamed from: a */
        public void mo2860a(Surface surface) {
            C0905aw.this.m2819i((Object) null);
        }

        @Override // com.applovin.exoplayer2.C0938c.b
        /* renamed from: b */
        public void mo2863b(float f2) {
            C0905aw.this.m2806cU();
        }

        @Override // com.applovin.exoplayer2.C0938c.b
        /* renamed from: l */
        public void mo2868l(int i2) {
            boolean mo2682aE = C0905aw.this.mo2682aE();
            C0905aw.this.m2801b(mo2682aE, i2, C0905aw.m2812f(mo2682aE, i2));
        }

        @Override // com.applovin.exoplayer2.C0909b.b
        /* renamed from: m */
        public void mo2869m() {
            C0905aw.this.m2801b(false, -1, 3);
        }

        @Override // com.applovin.exoplayer2.C0907ay.a
        /* renamed from: ai */
        public void mo2862ai(int i2) {
            C1445o m2786a = C0905aw.m2786a(C0905aw.this.f1889hy);
            if (m2786a.equals(C0905aw.this.f1891ia)) {
                return;
            }
            C0905aw.this.f1891ia = m2786a;
            Iterator it = C0905aw.this.f1886hv.iterator();
            while (it.hasNext()) {
                ((InterfaceC0896an.d) it.next()).mo2315a(m2786a);
            }
        }

        @Override // com.applovin.exoplayer2.C0907ay.a
        /* renamed from: f */
        public void mo2865f(int i2, boolean z) {
            Iterator it = C0905aw.this.f1886hv.iterator();
            while (it.hasNext()) {
                ((InterfaceC0896an.d) it.next()).mo2348e(i2, z);
            }
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: w */
        public void mo2356w(boolean z) {
            if (C0905aw.this.f1878hX != null) {
                if (!z || C0905aw.this.f1879hY) {
                    if (z || !C0905aw.this.f1879hY) {
                        return;
                    }
                    C0905aw.this.f1878hX.m5797fF(0);
                    C0905aw.this.f1879hY = false;
                    return;
                }
                C0905aw.this.f1878hX.m5796cR(0);
                C0905aw.this.f1879hY = true;
            }
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: Z */
        public void mo2294Z(int i2) {
            C0905aw.this.m2808cW();
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: e */
        public void mo2350e(boolean z, int i2) {
            C0905aw.this.m2808cW();
        }

        @Override // com.applovin.exoplayer2.InterfaceC1447q.a
        /* renamed from: j */
        public void mo2867j(boolean z) {
            C0905aw.this.m2808cW();
        }
    }

    /* renamed from: com.applovin.exoplayer2.aw$c */
    private static final class c implements C0897ao.b, InterfaceC1421a, InterfaceC1440l {

        /* renamed from: ij */
        private InterfaceC1440l f1921ij;

        /* renamed from: ik */
        private InterfaceC1421a f1922ik;

        /* renamed from: il */
        private InterfaceC1440l f1923il;

        /* renamed from: im */
        private InterfaceC1421a f1924im;

        private c() {
        }

        @Override // com.applovin.exoplayer2.C0897ao.b
        /* renamed from: a */
        public void mo2746a(int i2, Object obj) {
            if (i2 == 7) {
                this.f1921ij = (InterfaceC1440l) obj;
                return;
            }
            if (i2 == 8) {
                this.f1922ik = (InterfaceC1421a) obj;
                return;
            }
            if (i2 != 10000) {
                return;
            }
            C1429i c1429i = (C1429i) obj;
            if (c1429i == null) {
                this.f1923il = null;
                this.f1924im = null;
            } else {
                this.f1923il = c1429i.getVideoFrameMetadataListener();
                this.f1924im = c1429i.getCameraMotionListener();
            }
        }

        @Override // com.applovin.exoplayer2.p064m.InterfaceC1440l
        /* renamed from: a */
        public void mo2870a(long j2, long j3, C1468v c1468v, MediaFormat mediaFormat) {
            InterfaceC1440l interfaceC1440l = this.f1923il;
            if (interfaceC1440l != null) {
                interfaceC1440l.mo2870a(j2, j3, c1468v, mediaFormat);
            }
            InterfaceC1440l interfaceC1440l2 = this.f1921ij;
            if (interfaceC1440l2 != null) {
                interfaceC1440l2.mo2870a(j2, j3, c1468v, mediaFormat);
            }
        }

        @Override // com.applovin.exoplayer2.p064m.p065a.InterfaceC1421a
        /* renamed from: a */
        public void mo2871a(long j2, float[] fArr) {
            InterfaceC1421a interfaceC1421a = this.f1924im;
            if (interfaceC1421a != null) {
                interfaceC1421a.mo2871a(j2, fArr);
            }
            InterfaceC1421a interfaceC1421a2 = this.f1922ik;
            if (interfaceC1421a2 != null) {
                interfaceC1421a2.mo2871a(j2, fArr);
            }
        }

        @Override // com.applovin.exoplayer2.p064m.p065a.InterfaceC1421a
        /* renamed from: cZ */
        public void mo2872cZ() {
            InterfaceC1421a interfaceC1421a = this.f1924im;
            if (interfaceC1421a != null) {
                interfaceC1421a.mo2872cZ();
            }
            InterfaceC1421a interfaceC1421a2 = this.f1922ik;
            if (interfaceC1421a2 != null) {
                interfaceC1421a2.mo2872cZ();
            }
        }
    }
}
