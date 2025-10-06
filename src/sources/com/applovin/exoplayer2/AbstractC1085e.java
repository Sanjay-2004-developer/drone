package com.applovin.exoplayer2;

import com.applovin.exoplayer2.InterfaceC0900ar;
import com.applovin.exoplayer2.InterfaceC0901as;
import com.applovin.exoplayer2.p024c.C0945g;
import com.applovin.exoplayer2.p048h.InterfaceC1285x;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.InterfaceC1411s;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e */
/* loaded from: classes.dex */
public abstract class AbstractC1085e implements InterfaceC0900ar, InterfaceC0901as {

    /* renamed from: V */
    private final int f2723V;

    /* renamed from: X */
    private C0902at f2725X;

    /* renamed from: Y */
    private int f2726Y;

    /* renamed from: Z */
    private int f2727Z;

    /* renamed from: aa */
    private InterfaceC1285x f2728aa;

    /* renamed from: ab */
    private C1468v[] f2729ab;

    /* renamed from: ac */
    private long f2730ac;

    /* renamed from: ad */
    private long f2731ad;

    /* renamed from: af */
    private boolean f2733af;

    /* renamed from: ag */
    private boolean f2734ag;

    /* renamed from: W */
    private final C1469w f2724W = new C1469w();

    /* renamed from: ae */
    private long f2732ae = Long.MIN_VALUE;

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: N */
    public final InterfaceC0901as mo2753N() {
        return this;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: O */
    public InterfaceC1411s mo2754O() {
        return null;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0901as
    /* renamed from: Z */
    public int mo2774Z() throws C1446p {
        return 0;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: a */
    public /* synthetic */ void mo2765a(float f2, float f3) {
        InterfaceC0900ar.CC.$default$a(this, f2, f3);
    }

    @Override // com.applovin.exoplayer2.C0897ao.b
    /* renamed from: a */
    public void mo2746a(int i2, Object obj) throws C1446p {
    }

    /* renamed from: a */
    protected void mo3118a(long j2, boolean z) throws C1446p {
    }

    /* renamed from: a */
    protected void mo3122a(boolean z, boolean z2) throws C1446p {
    }

    /* renamed from: a */
    protected void mo3806a(C1468v[] c1468vArr, long j2, long j3) throws C1446p {
    }

    /* renamed from: aa */
    protected void mo3124aa() throws C1446p {
    }

    /* renamed from: ab */
    protected void mo3125ab() {
    }

    /* renamed from: ac */
    protected void mo3126ac() {
    }

    /* renamed from: ad */
    protected void mo3127ad() {
    }

    public AbstractC1085e(int i2) {
        this.f2723V = i2;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar, com.applovin.exoplayer2.InterfaceC0901as
    /* renamed from: M */
    public final int mo2752M() {
        return this.f2723V;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: p */
    public final void mo2771p(int i2) {
        this.f2726Y = i2;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: P */
    public final int mo2755P() {
        return this.f2727Z;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: a */
    public final void mo2766a(C0902at c0902at, C1468v[] c1468vArr, InterfaceC1285x interfaceC1285x, long j2, boolean z, boolean z2, long j3, long j4) throws C1446p {
        C1383a.checkState(this.f2727Z == 0);
        this.f2725X = c0902at;
        this.f2727Z = 1;
        this.f2731ad = j2;
        mo3122a(z, z2);
        mo2767a(c1468vArr, interfaceC1285x, j3, j4);
        mo3118a(j2, z);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    public final void start() throws C1446p {
        C1383a.checkState(this.f2727Z == 1);
        this.f2727Z = 2;
        mo3124aa();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: a */
    public final void mo2767a(C1468v[] c1468vArr, InterfaceC1285x interfaceC1285x, long j2, long j3) throws C1446p {
        C1383a.checkState(!this.f2733af);
        this.f2728aa = interfaceC1285x;
        if (this.f2732ae == Long.MIN_VALUE) {
            this.f2732ae = j2;
        }
        this.f2729ab = c1468vArr;
        this.f2730ac = j3;
        mo3806a(c1468vArr, j2, j3);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: Q */
    public final InterfaceC1285x mo2756Q() {
        return this.f2728aa;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: R */
    public final boolean mo2757R() {
        return this.f2732ae == Long.MIN_VALUE;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: S */
    public final long mo2758S() {
        return this.f2732ae;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: T */
    public final void mo2759T() {
        this.f2733af = true;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: U */
    public final boolean mo2760U() {
        return this.f2733af;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: V */
    public final void mo2761V() throws IOException {
        ((InterfaceC1285x) C1383a.checkNotNull(this.f2728aa)).mo4962kR();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: d */
    public final void mo2769d(long j2) throws C1446p {
        this.f2733af = false;
        this.f2731ad = j2;
        this.f2732ae = j2;
        mo3118a(j2, false);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: W */
    public final void mo2762W() {
        C1383a.checkState(this.f2727Z == 2);
        this.f2727Z = 1;
        mo3125ab();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: X */
    public final void mo2763X() {
        C1383a.checkState(this.f2727Z == 1);
        this.f2724W.clear();
        this.f2727Z = 0;
        this.f2728aa = null;
        this.f2729ab = null;
        this.f2733af = false;
        mo3126ac();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: Y */
    public final void mo2764Y() {
        C1383a.checkState(this.f2727Z == 0);
        this.f2724W.clear();
        mo3127ad();
    }

    /* renamed from: ae */
    protected final C1469w m3807ae() {
        this.f2724W.clear();
        return this.f2724W;
    }

    /* renamed from: af */
    protected final C1468v[] m3808af() {
        return (C1468v[]) C1383a.checkNotNull(this.f2729ab);
    }

    /* renamed from: ag */
    protected final C0902at m3809ag() {
        return (C0902at) C1383a.checkNotNull(this.f2725X);
    }

    /* renamed from: ah */
    protected final int m3810ah() {
        return this.f2726Y;
    }

    /* renamed from: a */
    protected final C1446p m3804a(Throwable th, C1468v c1468v, int i2) {
        return m3805a(th, c1468v, false, i2);
    }

    /* renamed from: a */
    protected final C1446p m3805a(Throwable th, C1468v c1468v, boolean z, int i2) {
        int i3;
        if (c1468v != null && !this.f2734ag) {
            this.f2734ag = true;
            try {
                int m2778af = InterfaceC0901as.CC.m2778af(mo2775b(c1468v));
                this.f2734ag = false;
                i3 = m2778af;
            } catch (C1446p unused) {
                this.f2734ag = false;
            } catch (Throwable th2) {
                this.f2734ag = false;
                throw th2;
            }
            return C1446p.m6295a(th, getName(), m3810ah(), c1468v, i3, z, i2);
        }
        i3 = 4;
        return C1446p.m6295a(th, getName(), m3810ah(), c1468v, i3, z, i2);
    }

    /* renamed from: a */
    protected final int m3803a(C1469w c1469w, C0945g c0945g, int i2) {
        int mo4960b = ((InterfaceC1285x) C1383a.checkNotNull(this.f2728aa)).mo4960b(c1469w, c0945g, i2);
        if (mo4960b == -4) {
            if (c0945g.m3261gY()) {
                this.f2732ae = Long.MIN_VALUE;
                return this.f2733af ? -4 : -3;
            }
            c0945g.f2304rJ += this.f2730ac;
            this.f2732ae = Math.max(this.f2732ae, c0945g.f2304rJ);
        } else if (mo4960b == -5) {
            C1468v c1468v = (C1468v) C1383a.checkNotNull(c1469w.f5570dU);
            if (c1468v.f5512dD != Long.MAX_VALUE) {
                c1469w.f5570dU = c1468v.m6649bR().m6712p(c1468v.f5512dD + this.f2730ac).m6702bT();
            }
        }
        return mo4960b;
    }

    /* renamed from: e */
    protected int m3812e(long j2) {
        return ((InterfaceC1285x) C1383a.checkNotNull(this.f2728aa)).mo4959aS(j2 - this.f2730ac);
    }

    /* renamed from: ai */
    protected final boolean m3811ai() {
        return mo2757R() ? this.f2733af : ((InterfaceC1285x) C1383a.checkNotNull(this.f2728aa)).isReady();
    }
}
