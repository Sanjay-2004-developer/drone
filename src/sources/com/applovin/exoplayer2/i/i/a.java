package com.applovin.exoplayer2.i.i;

import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class a extends com.applovin.exoplayer2.i.d {
    private final y Cp;

    public a() {
        super("Mp4WebvttDecoder");
        this.Cp = new y();
    }

    @Override // com.applovin.exoplayer2.i.d
    protected com.applovin.exoplayer2.i.f c(byte[] bArr, int i2, boolean z) throws com.applovin.exoplayer2.i.h {
        this.Cp.l(bArr, i2);
        ArrayList arrayList = new ArrayList();
        while (this.Cp.pj() > 0) {
            if (this.Cp.pj() < 8) {
                throw new com.applovin.exoplayer2.i.h("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int px = this.Cp.px();
            if (this.Cp.px() == 1987343459) {
                arrayList.add(D(this.Cp, px - 8));
            } else {
                this.Cp.fz(px - 8);
            }
        }
        return new b(arrayList);
    }

    private static com.applovin.exoplayer2.i.a D(y yVar, int i2) throws com.applovin.exoplayer2.i.h {
        CharSequence charSequence = null;
        a.C0043a c0043a = null;
        while (i2 > 0) {
            if (i2 < 8) {
                throw new com.applovin.exoplayer2.i.h("Incomplete vtt cue box header found.");
            }
            int px = yVar.px();
            int px2 = yVar.px();
            int i3 = px - 8;
            String t = ai.t(yVar.hO(), yVar.il(), i3);
            yVar.fz(i3);
            i2 = (i2 - 8) - i3;
            if (px2 == 1937011815) {
                c0043a = f.aA(t);
            } else if (px2 == 1885436268) {
                charSequence = f.a((String) null, t.trim(), (List<d>) Collections.emptyList());
            }
        }
        if (charSequence == null) {
            charSequence = "";
        }
        if (c0043a != null) {
            return c0043a.m(charSequence).lU();
        }
        return f.n(charSequence);
    }
}
