package com.applovin.exoplayer2.p051i.p060i;

import com.applovin.exoplayer2.p051i.AbstractC1301d;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.C1324h;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.i.i.a */
/* loaded from: classes.dex */
public final class C1328a extends AbstractC1301d {

    /* renamed from: Cp */
    private final C1417y f4686Cp;

    public C1328a() {
        super("Mp4WebvttDecoder");
        this.f4686Cp = new C1417y();
    }

    @Override // com.applovin.exoplayer2.p051i.AbstractC1301d
    /* renamed from: c */
    protected InterfaceC1312f mo5271c(byte[] bArr, int i2, boolean z) throws C1324h {
        this.f4686Cp.m6081l(bArr, i2);
        ArrayList arrayList = new ArrayList();
        while (this.f4686Cp.m6093pj() > 0) {
            if (this.f4686Cp.m6093pj() < 8) {
                throw new C1324h("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int m6107px = this.f4686Cp.m6107px();
            if (this.f4686Cp.m6107px() == 1987343459) {
                arrayList.add(m5423D(this.f4686Cp, m6107px - 8));
            } else {
                this.f4686Cp.m6078fz(m6107px - 8);
            }
        }
        return new C1329b(arrayList);
    }

    /* renamed from: D */
    private static C1289a m5423D(C1417y c1417y, int i2) throws C1324h {
        CharSequence charSequence = null;
        C1289a.a aVar = null;
        while (i2 > 0) {
            if (i2 < 8) {
                throw new C1324h("Incomplete vtt cue box header found.");
            }
            int m6107px = c1417y.m6107px();
            int m6107px2 = c1417y.m6107px();
            int i3 = m6107px - 8;
            String m5927t = C1392ai.m5927t(c1417y.m6079hO(), c1417y.m6080il(), i3);
            c1417y.m6078fz(i3);
            i2 = (i2 - 8) - i3;
            if (m6107px2 == 1937011815) {
                aVar = C1333f.m5477aA(m5927t);
            } else if (m6107px2 == 1885436268) {
                charSequence = C1333f.m5468a((String) null, m5927t.trim(), (List<C1331d>) Collections.emptyList());
            }
        }
        if (charSequence == null) {
            charSequence = "";
        }
        if (aVar != null) {
            return aVar.m5205m(charSequence).m5204lU();
        }
        return C1333f.m5488n(charSequence);
    }
}
