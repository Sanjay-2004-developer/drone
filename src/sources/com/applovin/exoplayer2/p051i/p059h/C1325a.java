package com.applovin.exoplayer2.p051i.p059h;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.p051i.AbstractC1301d;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.C1324h;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.i.h.a */
/* loaded from: classes.dex */
public final class C1325a extends AbstractC1301d {

    /* renamed from: Tg */
    private final C1417y f4676Tg;

    /* renamed from: Th */
    private final boolean f4677Th;

    /* renamed from: Ti */
    private final int f4678Ti;

    /* renamed from: Tj */
    private final int f4679Tj;

    /* renamed from: Tk */
    private final String f4680Tk;

    /* renamed from: Tl */
    private final float f4681Tl;

    /* renamed from: Tm */
    private final int f4682Tm;

    public C1325a(List<byte[]> list) {
        super("Tx3gDecoder");
        this.f4676Tg = new C1417y();
        int size = list.size();
        String str = C7963C.SANS_SERIF_NAME;
        if (size == 1 && (list.get(0).length == 48 || list.get(0).length == 53)) {
            byte[] bArr = list.get(0);
            this.f4678Ti = bArr[24];
            this.f4679Tj = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
            this.f4680Tk = "Serif".equals(C1392ai.m5927t(bArr, 43, bArr.length - 43)) ? C7963C.SERIF_NAME : str;
            int i2 = bArr[25] * 20;
            this.f4682Tm = i2;
            boolean z = (bArr[0] & 32) != 0;
            this.f4677Th = z;
            if (z) {
                this.f4681Tl = C1392ai.m5849a(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i2, 0.0f, 0.95f);
                return;
            } else {
                this.f4681Tl = 0.85f;
                return;
            }
        }
        this.f4678Ti = 0;
        this.f4679Tj = -1;
        this.f4680Tk = C7963C.SANS_SERIF_NAME;
        this.f4677Th = false;
        this.f4681Tl = 0.85f;
        this.f4682Tm = -1;
    }

    @Override // com.applovin.exoplayer2.p051i.AbstractC1301d
    /* renamed from: c */
    protected InterfaceC1312f mo5271c(byte[] bArr, int i2, boolean z) throws C1324h {
        this.f4676Tg.m6081l(bArr, i2);
        String m5419ag = m5419ag(this.f4676Tg);
        if (m5419ag.isEmpty()) {
            return C1326b.f4683Tn;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m5419ag);
        m5416a(spannableStringBuilder, this.f4678Ti, 0, 0, spannableStringBuilder.length(), 16711680);
        m5420b(spannableStringBuilder, this.f4679Tj, -1, 0, spannableStringBuilder.length(), 16711680);
        m5417a(spannableStringBuilder, this.f4680Tk, 0, spannableStringBuilder.length());
        float f2 = this.f4681Tl;
        while (this.f4676Tg.m6093pj() >= 8) {
            int m6080il = this.f4676Tg.m6080il();
            int m6107px = this.f4676Tg.m6107px();
            int m6107px2 = this.f4676Tg.m6107px();
            if (m6107px2 == 1937013100) {
                m5415X(this.f4676Tg.m6093pj() >= 2);
                int m6099pp = this.f4676Tg.m6099pp();
                for (int i3 = 0; i3 < m6099pp; i3++) {
                    m5418a(this.f4676Tg, spannableStringBuilder);
                }
            } else if (m6107px2 == 1952608120 && this.f4677Th) {
                m5415X(this.f4676Tg.m6093pj() >= 2);
                f2 = C1392ai.m5849a(this.f4676Tg.m6099pp() / this.f4682Tm, 0.0f, 0.95f);
            }
            this.f4676Tg.m6077fx(m6080il + m6107px);
        }
        return new C1326b(new C1289a.a().m5205m(spannableStringBuilder).m5193b(f2, 0).m5196ef(0).m5204lU());
    }

    /* renamed from: ag */
    private static String m5419ag(C1417y c1417y) throws C1324h {
        char m6097pn;
        m5415X(c1417y.m6093pj() >= 2);
        int m6099pp = c1417y.m6099pp();
        if (m6099pp == 0) {
            return "";
        }
        if (c1417y.m6093pj() >= 2 && ((m6097pn = c1417y.m6097pn()) == 65279 || m6097pn == 65534)) {
            return c1417y.m6071b(m6099pp, Charsets.UTF_16);
        }
        return c1417y.m6071b(m6099pp, Charsets.UTF_8);
    }

    /* renamed from: a */
    private void m5418a(C1417y c1417y, SpannableStringBuilder spannableStringBuilder) throws C1324h {
        m5415X(c1417y.m6093pj() >= 12);
        int m6099pp = c1417y.m6099pp();
        int m6099pp2 = c1417y.m6099pp();
        c1417y.m6078fz(2);
        int m6098po = c1417y.m6098po();
        c1417y.m6078fz(1);
        int m6107px = c1417y.m6107px();
        if (m6099pp2 > spannableStringBuilder.length()) {
            C1409q.m6001h("Tx3gDecoder", "Truncating styl end (" + m6099pp2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            m6099pp2 = spannableStringBuilder.length();
        }
        if (m6099pp >= m6099pp2) {
            C1409q.m6001h("Tx3gDecoder", "Ignoring styl with start (" + m6099pp + ") >= end (" + m6099pp2 + ").");
            return;
        }
        int i2 = m6099pp2;
        m5416a(spannableStringBuilder, m6098po, this.f4678Ti, m6099pp, i2, 0);
        m5420b(spannableStringBuilder, m6107px, this.f4679Tj, m6099pp, i2, 0);
    }

    /* renamed from: a */
    private static void m5416a(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            int i7 = i6 | 33;
            boolean z = (i2 & 1) != 0;
            boolean z2 = (i2 & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i4, i5, i7);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i4, i5, i7);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i4, i5, i7);
            }
            boolean z3 = (i2 & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, i5, i7);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i4, i5, i7);
        }
    }

    /* renamed from: b */
    private static void m5420b(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i2 >>> 8) | ((i2 & 255) << 24)), i4, i5, i6 | 33);
        }
    }

    /* renamed from: a */
    private static void m5417a(SpannableStringBuilder spannableStringBuilder, String str, int i2, int i3) {
        if (str != C7963C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i2, i3, 16711713);
        }
    }

    /* renamed from: X */
    private static void m5415X(boolean z) throws C1324h {
        if (!z) {
            throw new C1324h("Unexpected subtitle format.");
        }
    }
}
