package com.applovin.exoplayer2.p028e.p036h;

import com.applovin.exoplayer2.p028e.C1181k;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.e.h.d */
/* loaded from: classes.dex */
final class C1137d {

    /* renamed from: BK */
    private int f3258BK;

    /* renamed from: BL */
    private boolean f3259BL;

    /* renamed from: Br */
    private final C1138e f3260Br = new C1138e();

    /* renamed from: BI */
    private final C1417y f3256BI = new C1417y(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);

    /* renamed from: BJ */
    private int f3257BJ = -1;

    C1137d() {
    }

    /* renamed from: Y */
    public void m4244Y() {
        this.f3260Br.m4249Y();
        this.f3256BI.m6069U(0);
        this.f3257BJ = -1;
        this.f3259BL = false;
    }

    /* renamed from: S */
    public boolean m4243S(InterfaceC1143i interfaceC1143i) throws IOException {
        int i2;
        C1383a.checkState(interfaceC1143i != null);
        if (this.f3259BL) {
            this.f3259BL = false;
            this.f3256BI.m6069U(0);
        }
        while (!this.f3259BL) {
            if (this.f3257BJ < 0) {
                if (!this.f3260Br.m4248T(interfaceC1143i) || !this.f3260Br.m4251f(interfaceC1143i, true)) {
                    return false;
                }
                int i3 = this.f3260Br.f3267BT;
                if ((this.f3260Br.f3270bs & 1) == 1 && this.f3256BI.m6094pk() == 0) {
                    i3 += m4242ct(0);
                    i2 = this.f3258BK + 0;
                } else {
                    i2 = 0;
                }
                if (!C1181k.m4469a(interfaceC1143i, i3)) {
                    return false;
                }
                this.f3257BJ = i2;
            }
            int m4242ct = m4242ct(this.f3257BJ);
            int i4 = this.f3257BJ + this.f3258BK;
            if (m4242ct > 0) {
                C1417y c1417y = this.f3256BI;
                c1417y.m6072bj(c1417y.m6094pk() + m4242ct);
                if (!C1181k.m4471b(interfaceC1143i, this.f3256BI.m6079hO(), this.f3256BI.m6094pk(), m4242ct)) {
                    return false;
                }
                C1417y c1417y2 = this.f3256BI;
                c1417y2.m6074fA(c1417y2.m6094pk() + m4242ct);
                this.f3259BL = this.f3260Br.f3269BV[i4 + (-1)] != 255;
            }
            if (i4 == this.f3260Br.f3266BR) {
                i4 = -1;
            }
            this.f3257BJ = i4;
        }
        return true;
    }

    /* renamed from: iY */
    public C1138e m4245iY() {
        return this.f3260Br;
    }

    /* renamed from: iZ */
    public C1417y m4246iZ() {
        return this.f3256BI;
    }

    /* renamed from: ja */
    public void m4247ja() {
        if (this.f3256BI.m6079hO().length == 65025) {
            return;
        }
        C1417y c1417y = this.f3256BI;
        c1417y.m6081l(Arrays.copyOf(c1417y.m6079hO(), Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, this.f3256BI.m6094pk())), this.f3256BI.m6094pk());
    }

    /* renamed from: ct */
    private int m4242ct(int i2) {
        int i3 = 0;
        this.f3258BK = 0;
        while (this.f3258BK + i2 < this.f3260Br.f3266BR) {
            int[] iArr = this.f3260Br.f3269BV;
            int i4 = this.f3258BK;
            this.f3258BK = i4 + 1;
            int i5 = iArr[i4 + i2];
            i3 += i5;
            if (i5 != 255) {
                break;
            }
        }
        return i3;
    }
}
