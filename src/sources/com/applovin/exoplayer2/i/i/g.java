package com.applovin.exoplayer2.i.i;

import android.text.TextUtils;
import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.l.y;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g extends com.applovin.exoplayer2.i.d {
    private final y TJ;
    private final c TK;

    public g() {
        super("WebvttDecoder");
        this.TJ = new y();
        this.TK = new c();
    }

    @Override // com.applovin.exoplayer2.i.d
    protected com.applovin.exoplayer2.i.f c(byte[] bArr, int i2, boolean z) throws com.applovin.exoplayer2.i.h {
        e a2;
        this.TJ.l(bArr, i2);
        ArrayList arrayList = new ArrayList();
        try {
            h.ap(this.TJ);
            while (!TextUtils.isEmpty(this.TJ.pJ())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int an = an(this.TJ);
                if (an == 0) {
                    return new i(arrayList2);
                }
                if (an == 1) {
                    ao(this.TJ);
                } else if (an == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new com.applovin.exoplayer2.i.h("A style block was found after the first cue.");
                    }
                    this.TJ.pJ();
                    arrayList.addAll(this.TK.ah(this.TJ));
                } else if (an == 3 && (a2 = f.a(this.TJ, arrayList)) != null) {
                    arrayList2.add(a2);
                }
            }
        } catch (ai e2) {
            throw new com.applovin.exoplayer2.i.h(e2);
        }
    }

    private static int an(y yVar) {
        int i2 = -1;
        int i3 = 0;
        while (i2 == -1) {
            i3 = yVar.il();
            String pJ = yVar.pJ();
            if (pJ == null) {
                i2 = 0;
            } else if ("STYLE".equals(pJ)) {
                i2 = 2;
            } else {
                i2 = pJ.startsWith("NOTE") ? 1 : 3;
            }
        }
        yVar.fx(i3);
        return i2;
    }

    private static void ao(y yVar) {
        while (!TextUtils.isEmpty(yVar.pJ())) {
        }
    }
}
