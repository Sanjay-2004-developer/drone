package com.applovin.exoplayer2.p028e.p035g;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.common.base.Splitter;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.p046f.C1243c;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.applovin.exoplayer2.e.g.i */
/* loaded from: classes.dex */
final class C1127i {

    /* renamed from: AJ */
    private static final Splitter f3181AJ = Splitter.m3619on(AbstractJsonLexerKt.COLON);

    /* renamed from: AK */
    private static final Splitter f3182AK = Splitter.m3619on('*');

    /* renamed from: AL */
    private final List<a> f3183AL = new ArrayList();

    /* renamed from: AM */
    private int f3184AM = 0;

    /* renamed from: AN */
    private int f3185AN;

    /* renamed from: Y */
    public void m4204Y() {
        this.f3183AL.clear();
        this.f3184AM = 0;
    }

    /* renamed from: a */
    public int m4205a(InterfaceC1143i interfaceC1143i, C1191u c1191u, List<C1212a.a> list) throws IOException {
        int i2 = this.f3184AM;
        long j2 = 0;
        if (i2 == 0) {
            long mo3927if = interfaceC1143i.mo3927if();
            if (mo3927if != -1 && mo3927if >= 8) {
                j2 = mo3927if - 8;
            }
            c1191u.f3732uc = j2;
            this.f3184AM = 1;
        } else if (i2 == 1) {
            m4201g(interfaceC1143i, c1191u);
        } else if (i2 == 2) {
            m4202h(interfaceC1143i, c1191u);
        } else if (i2 == 3) {
            m4200a(interfaceC1143i, list);
            c1191u.f3732uc = 0L;
        } else {
            throw new IllegalStateException();
        }
        return 1;
    }

    /* renamed from: g */
    private void m4201g(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        C1417y c1417y = new C1417y(8);
        interfaceC1143i.mo3944a(c1417y.m6079hO(), 0, 8);
        this.f3185AN = c1417y.m6108py() + 8;
        if (c1417y.m6107px() != 1397048916) {
            c1191u.f3732uc = 0L;
        } else {
            c1191u.f3732uc = interfaceC1143i.mo3926ie() - (this.f3185AN - 12);
            this.f3184AM = 2;
        }
    }

    /* renamed from: h */
    private void m4202h(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        long mo3927if = interfaceC1143i.mo3927if();
        int i2 = (this.f3185AN - 12) - 8;
        C1417y c1417y = new C1417y(i2);
        interfaceC1143i.mo3944a(c1417y.m6079hO(), 0, i2);
        for (int i3 = 0; i3 < i2 / 12; i3++) {
            c1417y.m6078fz(2);
            short m6102ps = c1417y.m6102ps();
            if (m6102ps == 2192 || m6102ps == 2816 || m6102ps == 2817 || m6102ps == 2819 || m6102ps == 2820) {
                this.f3183AL.add(new a(m6102ps, (mo3927if - this.f3185AN) - c1417y.m6108py(), c1417y.m6108py()));
            } else {
                c1417y.m6078fz(8);
            }
        }
        if (this.f3183AL.isEmpty()) {
            c1191u.f3732uc = 0L;
        } else {
            this.f3184AM = 3;
            c1191u.f3732uc = this.f3183AL.get(0).f3188wE;
        }
    }

    /* renamed from: a */
    private void m4200a(InterfaceC1143i interfaceC1143i, List<C1212a.a> list) throws IOException {
        long mo3926ie = interfaceC1143i.mo3926ie();
        int mo3927if = (int) ((interfaceC1143i.mo3927if() - interfaceC1143i.mo3926ie()) - this.f3185AN);
        C1417y c1417y = new C1417y(mo3927if);
        interfaceC1143i.mo3944a(c1417y.m6079hO(), 0, mo3927if);
        for (int i2 = 0; i2 < this.f3183AL.size(); i2++) {
            a aVar = this.f3183AL.get(i2);
            c1417y.m6077fx((int) (aVar.f3188wE - mo3926ie));
            c1417y.m6078fz(4);
            int m6108py = c1417y.m6108py();
            int m4199I = m4199I(c1417y.m6075fB(m6108py));
            int i3 = aVar.f3187oW - (m6108py + 8);
            if (m4199I == 2192) {
                list.add(m4203m(c1417y, i3));
            } else if (m4199I != 2816 && m4199I != 2817 && m4199I != 2819 && m4199I != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    /* renamed from: m */
    private static C1243c m4203m(C1417y c1417y, int i2) throws C0891ai {
        ArrayList arrayList = new ArrayList();
        List<String> splitToList = f3182AK.splitToList(c1417y.m6075fB(i2));
        for (int i3 = 0; i3 < splitToList.size(); i3++) {
            List<String> splitToList2 = f3181AJ.splitToList(splitToList.get(i3));
            if (splitToList2.size() != 3) {
                throw C0891ai.m2645c(null, null);
            }
            try {
                arrayList.add(new C1243c.a(Long.parseLong(splitToList2.get(0)), Long.parseLong(splitToList2.get(1)), 1 << (Integer.parseInt(splitToList2.get(2)) - 1)));
            } catch (NumberFormatException e2) {
                throw C0891ai.m2645c(null, e2);
            }
        }
        return new C1243c(arrayList);
    }

    /* renamed from: I */
    private static int m4199I(String str) throws C0891ai {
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
                throw C0891ai.m2645c("Invalid SEF name", null);
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.g.i$a */
    private static final class a {

        /* renamed from: gn */
        public final int f3186gn;

        /* renamed from: oW */
        public final int f3187oW;

        /* renamed from: wE */
        public final long f3188wE;

        public a(int i2, long j2, int i3) {
            this.f3186gn = i2;
            this.f3188wE = j2;
            this.f3187oW = i3;
        }
    }
}
