package com.applovin.exoplayer2;

import com.applovin.exoplayer2.p048h.C1259ad;
import com.applovin.exoplayer2.p061j.InterfaceC1345d;
import com.applovin.exoplayer2.p062k.C1368m;
import com.applovin.exoplayer2.p062k.InterfaceC1357b;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.l */
/* loaded from: classes.dex */
public class C1382l implements InterfaceC0883aa {

    /* renamed from: aM */
    private final C1368m f5067aM;

    /* renamed from: aN */
    private final long f5068aN;

    /* renamed from: aO */
    private final long f5069aO;

    /* renamed from: aP */
    private final long f5070aP;

    /* renamed from: aQ */
    private final long f5071aQ;

    /* renamed from: aR */
    private final int f5072aR;

    /* renamed from: aS */
    private final boolean f5073aS;

    /* renamed from: aT */
    private final long f5074aT;

    /* renamed from: aU */
    private final boolean f5075aU;

    /* renamed from: aV */
    private int f5076aV;

    /* renamed from: aW */
    private boolean f5077aW;

    public C1382l() {
        this(new C1368m(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    protected C1382l(C1368m c1368m, int i2, int i3, int i4, int i5, int i6, boolean z, int i7, boolean z2) {
        m5788a(i4, 0, "bufferForPlaybackMs", "0");
        m5788a(i5, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m5788a(i2, i4, "minBufferMs", "bufferForPlaybackMs");
        m5788a(i2, i5, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m5788a(i3, i2, "maxBufferMs", "minBufferMs");
        m5788a(i7, 0, "backBufferDurationMs", "0");
        this.f5067aM = c1368m;
        this.f5068aN = C1253h.m4880g(i2);
        this.f5069aO = C1253h.m4880g(i3);
        this.f5070aP = C1253h.m4880g(i4);
        this.f5071aQ = C1253h.m4880g(i5);
        this.f5072aR = i6;
        this.f5076aV = i6 == -1 ? C7963C.DEFAULT_VIDEO_BUFFER_SIZE : i6;
        this.f5073aS = z;
        this.f5074aT = C1253h.m4880g(i7);
        this.f5075aU = z2;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0883aa
    /* renamed from: ap */
    public void mo2445ap() {
        m5789e(false);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0883aa
    /* renamed from: a */
    public void mo2442a(InterfaceC0900ar[] interfaceC0900arArr, C1259ad c1259ad, InterfaceC1345d[] interfaceC1345dArr) {
        int i2 = this.f5072aR;
        if (i2 == -1) {
            i2 = m5791a(interfaceC0900arArr, interfaceC1345dArr);
        }
        this.f5076aV = i2;
        this.f5067aM.m5712fj(i2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0883aa
    /* renamed from: ab */
    public void mo2444ab() {
        m5789e(true);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0883aa
    /* renamed from: aq */
    public void mo2446aq() {
        m5789e(true);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0883aa
    /* renamed from: ar */
    public InterfaceC1357b mo2447ar() {
        return this.f5067aM;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0883aa
    /* renamed from: as */
    public long mo2448as() {
        return this.f5074aT;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0883aa
    /* renamed from: at */
    public boolean mo2449at() {
        return this.f5075aU;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0883aa
    /* renamed from: b */
    public boolean mo2450b(long j2, long j3, float f2) {
        boolean z = true;
        boolean z2 = this.f5067aM.m5713ok() >= this.f5076aV;
        long j4 = this.f5068aN;
        if (f2 > 1.0f) {
            j4 = Math.min(C1392ai.m5854a(j4, f2), this.f5069aO);
        }
        if (j3 < Math.max(j4, 500000L)) {
            if (!this.f5073aS && z2) {
                z = false;
            }
            this.f5077aW = z;
            if (!z && j3 < 500000) {
                C1409q.m6001h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j3 >= this.f5069aO || z2) {
            this.f5077aW = false;
        }
        return this.f5077aW;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0883aa
    /* renamed from: a */
    public boolean mo2443a(long j2, float f2, boolean z, long j3) {
        long m5878b = C1392ai.m5878b(j2, f2);
        long j4 = z ? this.f5071aQ : this.f5070aP;
        if (j3 != C7963C.TIME_UNSET) {
            j4 = Math.min(j3 / 2, j4);
        }
        return j4 <= 0 || m5878b >= j4 || (!this.f5073aS && this.f5067aM.m5713ok() >= this.f5076aV);
    }

    /* renamed from: a */
    protected int m5791a(InterfaceC0900ar[] interfaceC0900arArr, InterfaceC1345d[] interfaceC1345dArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < interfaceC0900arArr.length; i3++) {
            if (interfaceC1345dArr[i3] != null) {
                i2 += m5790s(interfaceC0900arArr[i3].mo2752M());
            }
        }
        return Math.max(C7963C.DEFAULT_VIDEO_BUFFER_SIZE, i2);
    }

    /* renamed from: e */
    private void m5789e(boolean z) {
        int i2 = this.f5072aR;
        if (i2 == -1) {
            i2 = C7963C.DEFAULT_VIDEO_BUFFER_SIZE;
        }
        this.f5076aV = i2;
        this.f5077aW = false;
        if (z) {
            this.f5067aM.m5711Y();
        }
    }

    /* renamed from: s */
    private static int m5790s(int i2) {
        switch (i2) {
            case -2:
                return 0;
            case -1:
            default:
                throw new IllegalArgumentException();
            case 0:
                return 144310272;
            case 1:
                return C7963C.DEFAULT_VIDEO_BUFFER_SIZE;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    /* renamed from: a */
    private static void m5788a(int i2, int i3, String str, String str2) {
        C1383a.checkArgument(i2 >= i3, str + " cannot be less than " + str2);
    }
}
