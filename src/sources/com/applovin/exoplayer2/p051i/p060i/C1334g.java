package com.applovin.exoplayer2.p051i.p060i;

import android.text.TextUtils;
import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p051i.AbstractC1301d;
import com.applovin.exoplayer2.p051i.C1324h;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p063l.C1417y;
import java.util.ArrayList;

/* renamed from: com.applovin.exoplayer2.i.i.g */
/* loaded from: classes.dex */
public final class C1334g extends AbstractC1301d {

    /* renamed from: TJ */
    private final C1417y f4734TJ;

    /* renamed from: TK */
    private final C1330c f4735TK;

    public C1334g() {
        super("WebvttDecoder");
        this.f4734TJ = new C1417y();
        this.f4735TK = new C1330c();
    }

    @Override // com.applovin.exoplayer2.p051i.AbstractC1301d
    /* renamed from: c */
    protected InterfaceC1312f mo5271c(byte[] bArr, int i2, boolean z) throws C1324h {
        C1332e m5469a;
        this.f4734TJ.m6081l(bArr, i2);
        ArrayList arrayList = new ArrayList();
        try {
            C1335h.m5507ap(this.f4734TJ);
            while (!TextUtils.isEmpty(this.f4734TJ.m6091pJ())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int m5503an = m5503an(this.f4734TJ);
                if (m5503an == 0) {
                    return new C1336i(arrayList2);
                }
                if (m5503an == 1) {
                    m5504ao(this.f4734TJ);
                } else if (m5503an == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new C1324h("A style block was found after the first cue.");
                    }
                    this.f4734TJ.m6091pJ();
                    arrayList.addAll(this.f4735TK.m5437ah(this.f4734TJ));
                } else if (m5503an == 3 && (m5469a = C1333f.m5469a(this.f4734TJ, arrayList)) != null) {
                    arrayList2.add(m5469a);
                }
            }
        } catch (C0891ai e2) {
            throw new C1324h(e2);
        }
    }

    /* renamed from: an */
    private static int m5503an(C1417y c1417y) {
        int i2 = -1;
        int i3 = 0;
        while (i2 == -1) {
            i3 = c1417y.m6080il();
            String m6091pJ = c1417y.m6091pJ();
            if (m6091pJ == null) {
                i2 = 0;
            } else if ("STYLE".equals(m6091pJ)) {
                i2 = 2;
            } else {
                i2 = m6091pJ.startsWith("NOTE") ? 1 : 3;
            }
        }
        c1417y.m6077fx(i3);
        return i2;
    }

    /* renamed from: ao */
    private static void m5504ao(C1417y c1417y) {
        while (!TextUtils.isEmpty(c1417y.m6091pJ())) {
        }
    }
}
