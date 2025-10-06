package com.applovin.exoplayer2.e.g;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.common.base.Splitter;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.g.f.c;
import com.applovin.exoplayer2.l.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes.dex */
final class i {
    private static final Splitter AJ = Splitter.on(AbstractJsonLexerKt.COLON);
    private static final Splitter AK = Splitter.on('*');
    private final List<a> AL = new ArrayList();
    private int AM = 0;
    private int AN;

    public void Y() {
        this.AL.clear();
        this.AM = 0;
    }

    public int a(com.applovin.exoplayer2.e.i iVar, u uVar, List<a.InterfaceC0040a> list) throws IOException {
        int i2 = this.AM;
        long j2 = 0;
        if (i2 == 0) {
            long mo123if = iVar.mo123if();
            if (mo123if != -1 && mo123if >= 8) {
                j2 = mo123if - 8;
            }
            uVar.uc = j2;
            this.AM = 1;
        } else if (i2 == 1) {
            g(iVar, uVar);
        } else if (i2 == 2) {
            h(iVar, uVar);
        } else if (i2 == 3) {
            a(iVar, list);
            uVar.uc = 0L;
        } else {
            throw new IllegalStateException();
        }
        return 1;
    }

    private void g(com.applovin.exoplayer2.e.i iVar, u uVar) throws IOException {
        y yVar = new y(8);
        iVar.a(yVar.hO(), 0, 8);
        this.AN = yVar.py() + 8;
        if (yVar.px() != 1397048916) {
            uVar.uc = 0L;
        } else {
            uVar.uc = iVar.ie() - (this.AN - 12);
            this.AM = 2;
        }
    }

    private void h(com.applovin.exoplayer2.e.i iVar, u uVar) throws IOException {
        long mo123if = iVar.mo123if();
        int i2 = (this.AN - 12) - 8;
        y yVar = new y(i2);
        iVar.a(yVar.hO(), 0, i2);
        for (int i3 = 0; i3 < i2 / 12; i3++) {
            yVar.fz(2);
            short ps = yVar.ps();
            if (ps == 2192 || ps == 2816 || ps == 2817 || ps == 2819 || ps == 2820) {
                this.AL.add(new a(ps, (mo123if - this.AN) - yVar.py(), yVar.py()));
            } else {
                yVar.fz(8);
            }
        }
        if (this.AL.isEmpty()) {
            uVar.uc = 0L;
        } else {
            this.AM = 3;
            uVar.uc = this.AL.get(0).wE;
        }
    }

    private void a(com.applovin.exoplayer2.e.i iVar, List<a.InterfaceC0040a> list) throws IOException {
        long ie = iVar.ie();
        int mo123if = (int) ((iVar.mo123if() - iVar.ie()) - this.AN);
        y yVar = new y(mo123if);
        iVar.a(yVar.hO(), 0, mo123if);
        for (int i2 = 0; i2 < this.AL.size(); i2++) {
            a aVar = this.AL.get(i2);
            yVar.fx((int) (aVar.wE - ie));
            yVar.fz(4);
            int py = yVar.py();
            int I = I(yVar.fB(py));
            int i3 = aVar.oW - (py + 8);
            if (I == 2192) {
                list.add(m(yVar, i3));
            } else if (I != 2816 && I != 2817 && I != 2819 && I != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    private static com.applovin.exoplayer2.g.f.c m(y yVar, int i2) throws ai {
        ArrayList arrayList = new ArrayList();
        List<String> splitToList = AK.splitToList(yVar.fB(i2));
        for (int i3 = 0; i3 < splitToList.size(); i3++) {
            List<String> splitToList2 = AJ.splitToList(splitToList.get(i3));
            if (splitToList2.size() != 3) {
                throw ai.c(null, null);
            }
            try {
                arrayList.add(new c.a(Long.parseLong(splitToList2.get(0)), Long.parseLong(splitToList2.get(1)), 1 << (Integer.parseInt(splitToList2.get(2)) - 1)));
            } catch (NumberFormatException e2) {
                throw ai.c(null, e2);
            }
        }
        return new com.applovin.exoplayer2.g.f.c(arrayList);
    }

    private static int I(String str) throws ai {
        str.hashCode();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw ai.c("Invalid SEF name", null);
        }
    }

    private static final class a {
        public final int gn;
        public final int oW;
        public final long wE;

        public a(int i2, long j2, int i3) {
            this.gn = i2;
            this.wE = j2;
            this.oW = i3;
        }
    }
}
