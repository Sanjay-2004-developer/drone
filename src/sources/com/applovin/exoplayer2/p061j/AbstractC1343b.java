package com.applovin.exoplayer2.p061j;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p048h.C1258ac;
import com.applovin.exoplayer2.p061j.InterfaceC1345d;
import com.applovin.exoplayer2.p063l.C1383a;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: com.applovin.exoplayer2.j.b */
/* loaded from: classes.dex */
public abstract class AbstractC1343b implements InterfaceC1345d {

    /* renamed from: NF */
    private final C1468v[] f4782NF;

    /* renamed from: Ud */
    protected final C1258ac f4783Ud;

    /* renamed from: Ue */
    protected final int[] f4784Ue;

    /* renamed from: Uf */
    private final long[] f4785Uf;

    /* renamed from: bs */
    private final int f4786bs;

    /* renamed from: dS */
    private int f4787dS;

    /* renamed from: fR */
    protected final int f4788fR;

    @Override // com.applovin.exoplayer2.p061j.InterfaceC1345d
    /* renamed from: X */
    public void mo5527X() {
    }

    @Override // com.applovin.exoplayer2.p061j.InterfaceC1345d
    /* renamed from: am */
    public /* synthetic */ void mo5533am(boolean z) {
        InterfaceC1345d.CC.$default$am(this, z);
    }

    @Override // com.applovin.exoplayer2.p061j.InterfaceC1345d
    public void enable() {
    }

    @Override // com.applovin.exoplayer2.p061j.InterfaceC1345d
    /* renamed from: nn */
    public /* synthetic */ void mo5539nn() {
        InterfaceC1345d.CC.$default$nn(this);
    }

    @Override // com.applovin.exoplayer2.p061j.InterfaceC1345d
    /* renamed from: no */
    public /* synthetic */ void mo5540no() {
        InterfaceC1345d.CC.$default$no(this);
    }

    @Override // com.applovin.exoplayer2.p061j.InterfaceC1345d
    /* renamed from: v */
    public void mo5529v(float f2) {
    }

    public AbstractC1343b(C1258ac c1258ac, int[] iArr, int i2) {
        int i3 = 0;
        C1383a.checkState(iArr.length > 0);
        this.f4786bs = i2;
        this.f4783Ud = (C1258ac) C1383a.checkNotNull(c1258ac);
        int length = iArr.length;
        this.f4788fR = length;
        this.f4782NF = new C1468v[length];
        for (int i4 = 0; i4 < iArr.length; i4++) {
            this.f4782NF[i4] = c1258ac.m4928dZ(iArr[i4]);
        }
        Arrays.sort(this.f4782NF, new Comparator() { // from class: com.applovin.exoplayer2.j.b$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int m5532b;
                m5532b = AbstractC1343b.m5532b((C1468v) obj, (C1468v) obj2);
                return m5532b;
            }
        });
        this.f4784Ue = new int[this.f4788fR];
        while (true) {
            int i5 = this.f4788fR;
            if (i3 < i5) {
                this.f4784Ue[i3] = c1258ac.m4929w(this.f4782NF[i3]);
                i3++;
            } else {
                this.f4785Uf = new long[i5];
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ int m5532b(C1468v c1468v, C1468v c1468v2) {
        return c1468v2.f5535dv - c1468v.f5535dv;
    }

    @Override // com.applovin.exoplayer2.p061j.InterfaceC1348g
    /* renamed from: nf */
    public final C1258ac mo5537nf() {
        return this.f4783Ud;
    }

    @Override // com.applovin.exoplayer2.p061j.InterfaceC1348g
    /* renamed from: kD */
    public final int mo5536kD() {
        return this.f4784Ue.length;
    }

    @Override // com.applovin.exoplayer2.p061j.InterfaceC1348g
    /* renamed from: dZ */
    public final C1468v mo5534dZ(int i2) {
        return this.f4782NF[i2];
    }

    @Override // com.applovin.exoplayer2.p061j.InterfaceC1348g
    /* renamed from: eP */
    public final int mo5535eP(int i2) {
        return this.f4784Ue[i2];
    }

    @Override // com.applovin.exoplayer2.p061j.InterfaceC1345d
    /* renamed from: ng */
    public final C1468v mo5538ng() {
        return this.f4782NF[mo5528ne()];
    }

    public int hashCode() {
        if (this.f4787dS == 0) {
            this.f4787dS = (System.identityHashCode(this.f4783Ud) * 31) + Arrays.hashCode(this.f4784Ue);
        }
        return this.f4787dS;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC1343b abstractC1343b = (AbstractC1343b) obj;
        return this.f4783Ud == abstractC1343b.f4783Ud && Arrays.equals(this.f4784Ue, abstractC1343b.f4784Ue);
    }
}
