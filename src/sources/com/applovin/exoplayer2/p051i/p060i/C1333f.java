package com.applovin.exoplayer2.p051i.p060i;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.p055d.C1302a;
import com.applovin.exoplayer2.p051i.p055d.C1304c;
import com.applovin.exoplayer2.p051i.p055d.C1305d;
import com.applovin.exoplayer2.p051i.p060i.C1333f;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.sdk.constants.C7198a;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Typography;

/* renamed from: com.applovin.exoplayer2.i.i.f */
/* loaded from: classes.dex */
public final class C1333f {

    /* renamed from: TA */
    private static final Map<String, Integer> f4711TA;

    /* renamed from: Tx */
    public static final Pattern f4712Tx = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: Ty */
    private static final Pattern f4713Ty = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: Tz */
    private static final Map<String, Integer> f4714Tz;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f4714Tz = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f4711TA = Collections.unmodifiableMap(hashMap2);
    }

    /* renamed from: a */
    public static C1332e m5469a(C1417y c1417y, List<C1331d> list) {
        String m6091pJ = c1417y.m6091pJ();
        if (m6091pJ == null) {
            return null;
        }
        Pattern pattern = f4712Tx;
        Matcher matcher = pattern.matcher(m6091pJ);
        if (matcher.matches()) {
            return m5470a((String) null, matcher, c1417y, list);
        }
        String m6091pJ2 = c1417y.m6091pJ();
        if (m6091pJ2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(m6091pJ2);
        if (matcher2.matches()) {
            return m5470a(m6091pJ.trim(), matcher2, c1417y, list);
        }
        return null;
    }

    /* renamed from: aA */
    static C1289a.a m5477aA(String str) {
        d dVar = new d();
        m5476a(str, dVar);
        return dVar.m5502nd();
    }

    /* renamed from: n */
    static C1289a m5488n(CharSequence charSequence) {
        d dVar = new d();
        dVar.f4724NW = charSequence;
        return dVar.m5502nd().m5204lU();
    }

    /* renamed from: a */
    static SpannedString m5468a(String str, String str2, List<C1331d> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < str2.length()) {
            char charAt = str2.charAt(i2);
            if (charAt == '&') {
                i2++;
                int indexOf = str2.indexOf(59, i2);
                int indexOf2 = str2.indexOf(32, i2);
                if (indexOf == -1) {
                    indexOf = indexOf2;
                } else if (indexOf2 != -1) {
                    indexOf = Math.min(indexOf, indexOf2);
                }
                if (indexOf != -1) {
                    m5474a(str2.substring(i2, indexOf), spannableStringBuilder);
                    if (indexOf == indexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i2 = indexOf + 1;
                } else {
                    spannableStringBuilder.append(charAt);
                }
            } else if (charAt == '<') {
                int i3 = i2 + 1;
                if (i3 < str2.length()) {
                    boolean z = str2.charAt(i3) == '/';
                    i3 = m5466a(str2, i3);
                    int i4 = i3 - 2;
                    boolean z2 = str2.charAt(i4) == '/';
                    int i5 = i2 + (z ? 2 : 1);
                    if (!z2) {
                        i4 = i3 - 1;
                    }
                    String substring = str2.substring(i5, i4);
                    if (!substring.trim().isEmpty()) {
                        String m5482aF = m5482aF(substring);
                        if (m5483aq(m5482aF)) {
                            if (z) {
                                while (!arrayDeque.isEmpty()) {
                                    b bVar = (b) arrayDeque.pop();
                                    m5475a(str, bVar, arrayList, spannableStringBuilder, list);
                                    if (!arrayDeque.isEmpty()) {
                                        arrayList.add(new a(bVar, spannableStringBuilder.length()));
                                    } else {
                                        arrayList.clear();
                                    }
                                    if (bVar.name.equals(m5482aF)) {
                                        break;
                                    }
                                }
                            } else if (!z2) {
                                arrayDeque.push(b.m5493b(substring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i2 = i3;
            } else {
                spannableStringBuilder.append(charAt);
                i2++;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m5475a(str, (b) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m5475a(str, b.m5494nb(), (List<a>) Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* renamed from: a */
    private static C1332e m5470a(String str, Matcher matcher, C1417y c1417y, List<C1331d> list) {
        d dVar = new d();
        try {
            dVar.f4723Gi = C1335h.m5505aG((String) C1383a.checkNotNull(matcher.group(1)));
            dVar.f4732Sy = C1335h.m5505aG((String) C1383a.checkNotNull(matcher.group(2)));
            m5476a((String) C1383a.checkNotNull(matcher.group(3)), dVar);
            StringBuilder sb = new StringBuilder();
            String m6091pJ = c1417y.m6091pJ();
            while (!TextUtils.isEmpty(m6091pJ)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(m6091pJ.trim());
                m6091pJ = c1417y.m6091pJ();
            }
            dVar.f4724NW = m5468a(str, sb.toString(), list);
            return dVar.m5501nc();
        } catch (NumberFormatException unused) {
            C1409q.m6001h("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* renamed from: a */
    private static void m5476a(String str, d dVar) {
        Matcher matcher = f4713Ty.matcher(str);
        while (matcher.find()) {
            String str2 = (String) C1383a.checkNotNull(matcher.group(1));
            String str3 = (String) C1383a.checkNotNull(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    m5485b(str3, dVar);
                } else if ("align".equals(str2)) {
                    dVar.f4733TI = m5481aE(str3);
                } else if (C7198a.h.f17569L.equals(str2)) {
                    m5486c(str3, dVar);
                } else if ("size".equals(str2)) {
                    dVar.f4730Of = C1335h.m5506aH(str3);
                } else if ("vertical".equals(str2)) {
                    dVar.f4731Ol = m5480aD(str3);
                } else {
                    C1409q.m6001h("WebvttCueParser", "Unknown cue setting " + str2 + ":" + str3);
                }
            } catch (NumberFormatException unused) {
                C1409q.m6001h("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* renamed from: b */
    private static void m5485b(String str, d dVar) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            dVar.f4727Oc = m5478aB(str.substring(indexOf + 1));
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            dVar.f4725Oa = C1335h.m5506aH(str);
            dVar.f4726Ob = 0;
        } else {
            dVar.f4725Oa = Integer.parseInt(str);
            dVar.f4726Ob = 1;
        }
    }

    /* renamed from: aB */
    private static int m5478aB(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                C1409q.m6001h("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* renamed from: c */
    private static void m5486c(String str, d dVar) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            dVar.f4729Oe = m5479aC(str.substring(indexOf + 1));
            str = str.substring(0, indexOf);
        }
        dVar.f4728Od = C1335h.m5506aH(str);
    }

    /* renamed from: aC */
    private static int m5479aC(String str) {
        str.hashCode();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                C1409q.m6001h("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* renamed from: aD */
    private static int m5480aD(String str) {
        str.hashCode();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        C1409q.m6001h("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return Integer.MIN_VALUE;
    }

    /* renamed from: aE */
    private static int m5481aE(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                C1409q.m6001h("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    /* renamed from: a */
    private static int m5466a(String str, int i2) {
        int indexOf = str.indexOf(62, i2);
        return indexOf == -1 ? str.length() : indexOf + 1;
    }

    /* renamed from: a */
    private static void m5474a(String str, SpannableStringBuilder spannableStringBuilder) {
        str.hashCode();
        switch (str) {
            case "gt":
                spannableStringBuilder.append(Typography.greater);
                break;
            case "lt":
                spannableStringBuilder.append(Typography.less);
                break;
            case "amp":
                spannableStringBuilder.append(Typography.amp);
                break;
            case "nbsp":
                spannableStringBuilder.append(' ');
                break;
            default:
                C1409q.m6001h("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    /* renamed from: aq */
    private static boolean m5483aq(String str) {
        str.hashCode();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    /* renamed from: a */
    private static void m5475a(String str, b bVar, List<a> list, SpannableStringBuilder spannableStringBuilder, List<C1331d> list2) {
        int i2;
        int length;
        i2 = bVar.f4720oX;
        length = spannableStringBuilder.length();
        String str2 = bVar.name;
        str2.hashCode();
        switch (str2) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i2, length, 33);
                break;
            case "c":
                m5473a(spannableStringBuilder, bVar.f4719TF, i2, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i2, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i2, length, 33);
                break;
            case "ruby":
                m5472a(spannableStringBuilder, str, bVar, list, list2);
                break;
            default:
                return;
        }
        List<c> m5484b = m5484b(list2, str, bVar);
        for (int i3 = 0; i3 < m5484b.size(); i3++) {
            m5471a(spannableStringBuilder, m5484b.get(i3).f4722TH, i2, length);
        }
    }

    /* renamed from: a */
    private static void m5472a(SpannableStringBuilder spannableStringBuilder, String str, b bVar, List<a> list, List<C1331d> list2) {
        int m5467a = m5467a(list2, str, bVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, a.f4715TB);
        int i2 = bVar.f4720oX;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (C6894a.f14605D.equals(((a) arrayList.get(i4)).f4716TC.name)) {
                a aVar = (a) arrayList.get(i4);
                int m5487g = m5487g(m5467a(list2, str, aVar.f4716TC), m5467a, 1);
                int i5 = aVar.f4716TC.f4720oX - i3;
                int i6 = aVar.f4717TD - i3;
                CharSequence subSequence = spannableStringBuilder.subSequence(i5, i6);
                spannableStringBuilder.delete(i5, i6);
                spannableStringBuilder.setSpan(new C1304c(subSequence.toString(), m5487g), i2, i5, 33);
                i3 += subSequence.length();
                i2 = i5;
            }
        }
    }

    /* renamed from: a */
    private static int m5467a(List<C1331d> list, String str, b bVar) {
        List<c> m5484b = m5484b(list, str, bVar);
        for (int i2 = 0; i2 < m5484b.size(); i2++) {
            C1331d c1331d = m5484b.get(i2).f4722TH;
            if (c1331d.m5461mS() != -1) {
                return c1331d.m5461mS();
            }
        }
        return -1;
    }

    /* renamed from: g */
    private static int m5487g(int i2, int i3, int i4) {
        if (i2 != -1) {
            return i2;
        }
        if (i3 != -1) {
            return i3;
        }
        if (i4 != -1) {
            return i4;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    private static void m5473a(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i2, int i3) {
        for (String str : set) {
            Map<String, Integer> map = f4714Tz;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str).intValue()), i2, i3, 33);
            } else {
                Map<String, Integer> map2 = f4711TA;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str).intValue()), i2, i3, 33);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m5471a(SpannableStringBuilder spannableStringBuilder, C1331d c1331d, int i2, int i3) {
        if (c1331d == null) {
            return;
        }
        if (c1331d.m5453mH() != -1) {
            C1305d.m5309a(spannableStringBuilder, new StyleSpan(c1331d.m5453mH()), i2, i3, 33);
        }
        if (c1331d.m5454mI()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i2, i3, 33);
        }
        if (c1331d.m5455mJ()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i2, i3, 33);
        }
        if (c1331d.m5458mM()) {
            C1305d.m5309a(spannableStringBuilder, new ForegroundColorSpan(c1331d.m5457mL()), i2, i3, 33);
        }
        if (c1331d.m5460mO()) {
            C1305d.m5309a(spannableStringBuilder, new BackgroundColorSpan(c1331d.m5459mN()), i2, i3, 33);
        }
        if (c1331d.m5456mK() != null) {
            C1305d.m5309a(spannableStringBuilder, new TypefaceSpan(c1331d.m5456mK()), i2, i3, 33);
        }
        int m5462mX = c1331d.m5462mX();
        if (m5462mX == 1) {
            C1305d.m5309a(spannableStringBuilder, new AbsoluteSizeSpan((int) c1331d.m5463mY(), true), i2, i3, 33);
        } else if (m5462mX == 2) {
            C1305d.m5309a(spannableStringBuilder, new RelativeSizeSpan(c1331d.m5463mY()), i2, i3, 33);
        } else if (m5462mX == 3) {
            C1305d.m5309a(spannableStringBuilder, new RelativeSizeSpan(c1331d.m5463mY() / 100.0f), i2, i3, 33);
        }
        if (c1331d.m5464mZ()) {
            spannableStringBuilder.setSpan(new C1302a(), i2, i3, 33);
        }
    }

    /* renamed from: aF */
    private static String m5482aF(String str) {
        String trim = str.trim();
        C1383a.checkArgument(!trim.isEmpty());
        return C1392ai.m5915m(trim, "[ \\.]")[0];
    }

    /* renamed from: b */
    private static List<c> m5484b(List<C1331d> list, String str, b bVar) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C1331d c1331d = list.get(i2);
            int m5441a = c1331d.m5441a(str, bVar.name, bVar.f4719TF, bVar.f4718TE);
            if (m5441a > 0) {
                arrayList.add(new c(m5441a, c1331d));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: com.applovin.exoplayer2.i.i.f$d */
    private static final class d {

        /* renamed from: NW */
        public CharSequence f4724NW;

        /* renamed from: Gi */
        public long f4723Gi = 0;

        /* renamed from: Sy */
        public long f4732Sy = 0;

        /* renamed from: TI */
        public int f4733TI = 2;

        /* renamed from: Oa */
        public float f4725Oa = -3.4028235E38f;

        /* renamed from: Ob */
        public int f4726Ob = 1;

        /* renamed from: Oc */
        public int f4727Oc = 0;

        /* renamed from: Od */
        public float f4728Od = -3.4028235E38f;

        /* renamed from: Oe */
        public int f4729Oe = Integer.MIN_VALUE;

        /* renamed from: Of */
        public float f4730Of = 1.0f;

        /* renamed from: Ol */
        public int f4731Ol = Integer.MIN_VALUE;

        /* renamed from: d */
        private static float m5497d(float f2, int i2) {
            if (f2 == -3.4028235E38f || i2 != 0 || (f2 >= 0.0f && f2 <= 1.0f)) {
                return f2 != -3.4028235E38f ? f2 : i2 == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        /* renamed from: eM */
        private static float m5498eM(int i2) {
            if (i2 != 4) {
                return i2 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        /* renamed from: eN */
        private static int m5499eN(int i2) {
            if (i2 == 1) {
                return 0;
            }
            if (i2 == 3) {
                return 2;
            }
            if (i2 != 4) {
                return i2 != 5 ? 1 : 2;
            }
            return 0;
        }

        /* renamed from: nc */
        public C1332e m5501nc() {
            return new C1332e(m5502nd().m5204lU(), this.f4723Gi, this.f4732Sy);
        }

        /* renamed from: nd */
        public C1289a.a m5502nd() {
            float f2 = this.f4728Od;
            if (f2 == -3.4028235E38f) {
                f2 = m5498eM(this.f4733TI);
            }
            int i2 = this.f4729Oe;
            if (i2 == Integer.MIN_VALUE) {
                i2 = m5499eN(this.f4733TI);
            }
            C1289a.a m5199ei = new C1289a.a().m5192a(m5500eO(this.f4733TI)).m5193b(m5497d(this.f4725Oa, this.f4726Ob), this.f4726Ob).m5196ef(this.f4727Oc).m5206o(f2).m5197eg(i2).m5207p(Math.min(this.f4730Of, m5496b(i2, f2))).m5199ei(this.f4731Ol);
            CharSequence charSequence = this.f4724NW;
            if (charSequence != null) {
                m5199ei.m5205m(charSequence);
            }
            return m5199ei;
        }

        /* renamed from: eO */
        private static Layout.Alignment m5500eO(int i2) {
            if (i2 != 1) {
                if (i2 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            C1409q.m6001h("WebvttCueParser", "Unknown textAlignment: " + i2);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        /* renamed from: b */
        private static float m5496b(int i2, float f2) {
            if (i2 == 0) {
                return 1.0f - f2;
            }
            if (i2 == 1) {
                return f2 <= 0.5f ? f2 * 2.0f : (1.0f - f2) * 2.0f;
            }
            if (i2 == 2) {
                return f2;
            }
            throw new IllegalStateException(String.valueOf(i2));
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.i.f$c */
    private static final class c implements Comparable<c> {

        /* renamed from: TG */
        public final int f4721TG;

        /* renamed from: TH */
        public final C1331d f4722TH;

        public c(int i2, C1331d c1331d) {
            this.f4721TG = i2;
            this.f4722TH = c1331d;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return Integer.compare(this.f4721TG, cVar.f4721TG);
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.i.f$b */
    private static final class b {

        /* renamed from: TE */
        public final String f4718TE;

        /* renamed from: TF */
        public final Set<String> f4719TF;
        public final String name;

        /* renamed from: oX */
        public final int f4720oX;

        private b(String str, int i2, String str2, Set<String> set) {
            this.f4720oX = i2;
            this.name = str;
            this.f4718TE = str2;
            this.f4719TF = set;
        }

        /* renamed from: b */
        public static b m5493b(String str, int i2) {
            String str2;
            String trim = str.trim();
            C1383a.checkArgument(!trim.isEmpty());
            int indexOf = trim.indexOf(" ");
            if (indexOf == -1) {
                str2 = "";
            } else {
                String trim2 = trim.substring(indexOf).trim();
                trim = trim.substring(0, indexOf);
                str2 = trim2;
            }
            String[] m5914l = C1392ai.m5914l(trim, "\\.");
            String str3 = m5914l[0];
            HashSet hashSet = new HashSet();
            for (int i3 = 1; i3 < m5914l.length; i3++) {
                hashSet.add(m5914l[i3]);
            }
            return new b(str3, i2, str2, hashSet);
        }

        /* renamed from: nb */
        public static b m5494nb() {
            return new b("", 0, "", Collections.emptySet());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.exoplayer2.i.i.f$a */
    static class a {

        /* renamed from: TB */
        private static final Comparator<a> f4715TB = new Comparator() { // from class: com.applovin.exoplayer2.i.i.f$a$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int m5489a;
                m5489a = C1333f.a.m5489a((C1333f.a) obj, (C1333f.a) obj2);
                return m5489a;
            }
        };

        /* renamed from: TC */
        private final b f4716TC;

        /* renamed from: TD */
        private final int f4717TD;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ int m5489a(a aVar, a aVar2) {
            return Integer.compare(aVar.f4716TC.f4720oX, aVar2.f4716TC.f4720oX);
        }

        private a(b bVar, int i2) {
            this.f4716TC = bVar;
            this.f4717TD = i2;
        }
    }
}
