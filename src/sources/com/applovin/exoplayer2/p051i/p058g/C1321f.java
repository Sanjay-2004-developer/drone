package com.applovin.exoplayer2.p051i.p058g;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.p051i.p055d.C1302a;
import com.applovin.exoplayer2.p051i.p055d.C1304c;
import com.applovin.exoplayer2.p051i.p055d.C1305d;
import com.applovin.exoplayer2.p051i.p055d.C1306e;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import java.util.ArrayDeque;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.i.g.f */
/* loaded from: classes.dex */
final class C1321f {
    /* renamed from: a */
    public static C1322g m5373a(C1322g c1322g, String[] strArr, Map<String, C1322g> map) {
        int i2 = 0;
        if (c1322g == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C1322g c1322g2 = new C1322g();
                int length = strArr.length;
                while (i2 < length) {
                    c1322g2.m5387b(map.get(strArr[i2]));
                    i2++;
                }
                return c1322g2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return c1322g.m5387b(map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i2 < length2) {
                    c1322g.m5387b(map.get(strArr[i2]));
                    i2++;
                }
            }
        }
        return c1322g;
    }

    /* renamed from: a */
    public static void m5374a(Spannable spannable, int i2, int i3, C1322g c1322g, C1319d c1319d, Map<String, C1322g> map, int i4) {
        C1319d m5372a;
        C1322g m5373a;
        int i5;
        int i6;
        if (c1322g.m5395mH() != -1) {
            spannable.setSpan(new StyleSpan(c1322g.m5395mH()), i2, i3, 33);
        }
        if (c1322g.m5396mI()) {
            spannable.setSpan(new StrikethroughSpan(), i2, i3, 33);
        }
        if (c1322g.m5397mJ()) {
            spannable.setSpan(new UnderlineSpan(), i2, i3, 33);
        }
        if (c1322g.m5400mM()) {
            C1305d.m5309a(spannable, new ForegroundColorSpan(c1322g.m5399mL()), i2, i3, 33);
        }
        if (c1322g.m5402mO()) {
            C1305d.m5309a(spannable, new BackgroundColorSpan(c1322g.m5401mN()), i2, i3, 33);
        }
        if (c1322g.m5398mK() != null) {
            C1305d.m5309a(spannable, new TypefaceSpan(c1322g.m5398mK()), i2, i3, 33);
        }
        if (c1322g.m5410mW() != null) {
            C1317b c1317b = (C1317b) C1383a.checkNotNull(c1322g.m5410mW());
            if (c1317b.f4612Rq == -1) {
                i5 = (i4 == 2 || i4 == 1) ? 3 : 1;
                i6 = 1;
            } else {
                i5 = c1317b.f4612Rq;
                i6 = c1317b.f4613Rr;
            }
            C1305d.m5309a(spannable, new C1306e(i5, i6, c1317b.f4614oX == -2 ? 1 : c1317b.f4614oX), i2, i3, 33);
        }
        int m5405mR = c1322g.m5405mR();
        if (m5405mR == 2) {
            C1319d m5376b = m5376b(c1319d, map);
            if (m5376b != null && (m5372a = m5372a(m5376b, map)) != null) {
                if (m5372a.m5369mE() == 1 && m5372a.m5368eC(0).f4632JN != null) {
                    String str = (String) C1392ai.m5848R(m5372a.m5368eC(0).f4632JN);
                    C1322g m5373a2 = m5373a(m5372a.f4642Sz, m5372a.m5371mG(), map);
                    int m5406mS = m5373a2 != null ? m5373a2.m5406mS() : -1;
                    if (m5406mS == -1 && (m5373a = m5373a(m5376b.f4642Sz, m5376b.m5371mG(), map)) != null) {
                        m5406mS = m5373a.m5406mS();
                    }
                    spannable.setSpan(new C1304c(str, m5406mS), i2, i3, 33);
                } else {
                    C1409q.m6000g("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                }
            }
        } else if (m5405mR == 3 || m5405mR == 4) {
            spannable.setSpan(new C1316a(), i2, i3, 33);
        }
        if (c1322g.m5409mV()) {
            C1305d.m5309a(spannable, new C1302a(), i2, i3, 33);
        }
        int m5411mX = c1322g.m5411mX();
        if (m5411mX == 1) {
            C1305d.m5309a(spannable, new AbsoluteSizeSpan((int) c1322g.m5412mY(), true), i2, i3, 33);
        } else if (m5411mX == 2) {
            C1305d.m5309a(spannable, new RelativeSizeSpan(c1322g.m5412mY()), i2, i3, 33);
        } else {
            if (m5411mX != 3) {
                return;
            }
            C1305d.m5309a(spannable, new RelativeSizeSpan(c1322g.m5412mY() / 100.0f), i2, i3, 33);
        }
    }

    /* renamed from: a */
    private static C1319d m5372a(C1319d c1319d, Map<String, C1322g> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c1319d);
        while (!arrayDeque.isEmpty()) {
            C1319d c1319d2 = (C1319d) arrayDeque.pop();
            C1322g m5373a = m5373a(c1319d2.f4642Sz, c1319d2.m5371mG(), map);
            if (m5373a != null && m5373a.m5405mR() == 3) {
                return c1319d2;
            }
            for (int m5369mE = c1319d2.m5369mE() - 1; m5369mE >= 0; m5369mE--) {
                arrayDeque.push(c1319d2.m5368eC(m5369mE));
            }
        }
        return null;
    }

    /* renamed from: b */
    private static C1319d m5376b(C1319d c1319d, Map<String, C1322g> map) {
        while (c1319d != null) {
            C1322g m5373a = m5373a(c1319d.f4642Sz, c1319d.m5371mG(), map);
            if (m5373a != null && m5373a.m5405mR() == 1) {
                return c1319d;
            }
            c1319d = c1319d.f4636SD;
        }
        return null;
    }

    /* renamed from: b */
    static void m5377b(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    /* renamed from: at */
    static String m5375at(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }
}
