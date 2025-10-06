package com.applovin.exoplayer2.i.i;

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
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.i.f;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import com.ironsource.sdk.constants.a;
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

/* loaded from: classes.dex */
public final class f {
    private static final Map<String, Integer> TA;
    public static final Pattern Tx = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
    private static final Pattern Ty = Pattern.compile("(\\S+?):(\\S+)");
    private static final Map<String, Integer> Tz;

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
        Tz = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        TA = Collections.unmodifiableMap(hashMap2);
    }

    public static e a(y yVar, List<com.applovin.exoplayer2.i.i.d> list) {
        String pJ = yVar.pJ();
        if (pJ == null) {
            return null;
        }
        Pattern pattern = Tx;
        Matcher matcher = pattern.matcher(pJ);
        if (matcher.matches()) {
            return a((String) null, matcher, yVar, list);
        }
        String pJ2 = yVar.pJ();
        if (pJ2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(pJ2);
        if (matcher2.matches()) {
            return a(pJ.trim(), matcher2, yVar, list);
        }
        return null;
    }

    static a.C0043a aA(String str) {
        d dVar = new d();
        a(str, dVar);
        return dVar.nd();
    }

    static com.applovin.exoplayer2.i.a n(CharSequence charSequence) {
        d dVar = new d();
        dVar.NW = charSequence;
        return dVar.nd().lU();
    }

    static SpannedString a(String str, String str2, List<com.applovin.exoplayer2.i.i.d> list) {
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
                    a(str2.substring(i2, indexOf), spannableStringBuilder);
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
                    i3 = a(str2, i3);
                    int i4 = i3 - 2;
                    boolean z2 = str2.charAt(i4) == '/';
                    int i5 = i2 + (z ? 2 : 1);
                    if (!z2) {
                        i4 = i3 - 1;
                    }
                    String substring = str2.substring(i5, i4);
                    if (!substring.trim().isEmpty()) {
                        String aF = aF(substring);
                        if (aq(aF)) {
                            if (z) {
                                while (!arrayDeque.isEmpty()) {
                                    b bVar = (b) arrayDeque.pop();
                                    a(str, bVar, arrayList, spannableStringBuilder, list);
                                    if (!arrayDeque.isEmpty()) {
                                        arrayList.add(new a(bVar, spannableStringBuilder.length()));
                                    } else {
                                        arrayList.clear();
                                    }
                                    if (bVar.name.equals(aF)) {
                                        break;
                                    }
                                }
                            } else if (!z2) {
                                arrayDeque.push(b.b(substring, spannableStringBuilder.length()));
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
            a(str, (b) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        a(str, b.nb(), (List<a>) Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    private static e a(String str, Matcher matcher, y yVar, List<com.applovin.exoplayer2.i.i.d> list) {
        d dVar = new d();
        try {
            dVar.Gi = h.aG((String) com.applovin.exoplayer2.l.a.checkNotNull(matcher.group(1)));
            dVar.Sy = h.aG((String) com.applovin.exoplayer2.l.a.checkNotNull(matcher.group(2)));
            a((String) com.applovin.exoplayer2.l.a.checkNotNull(matcher.group(3)), dVar);
            StringBuilder sb = new StringBuilder();
            String pJ = yVar.pJ();
            while (!TextUtils.isEmpty(pJ)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(pJ.trim());
                pJ = yVar.pJ();
            }
            dVar.NW = a(str, sb.toString(), list);
            return dVar.nc();
        } catch (NumberFormatException unused) {
            q.h("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    private static void a(String str, d dVar) {
        Matcher matcher = Ty.matcher(str);
        while (matcher.find()) {
            String str2 = (String) com.applovin.exoplayer2.l.a.checkNotNull(matcher.group(1));
            String str3 = (String) com.applovin.exoplayer2.l.a.checkNotNull(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    b(str3, dVar);
                } else if ("align".equals(str2)) {
                    dVar.TI = aE(str3);
                } else if (a.h.L.equals(str2)) {
                    c(str3, dVar);
                } else if ("size".equals(str2)) {
                    dVar.Of = h.aH(str3);
                } else if ("vertical".equals(str2)) {
                    dVar.Ol = aD(str3);
                } else {
                    q.h("WebvttCueParser", "Unknown cue setting " + str2 + ":" + str3);
                }
            } catch (NumberFormatException unused) {
                q.h("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    private static void b(String str, d dVar) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            dVar.Oc = aB(str.substring(indexOf + 1));
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            dVar.Oa = h.aH(str);
            dVar.Ob = 0;
        } else {
            dVar.Oa = Integer.parseInt(str);
            dVar.Ob = 1;
        }
    }

    private static int aB(String str) {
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
                q.h("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    private static void c(String str, d dVar) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            dVar.Oe = aC(str.substring(indexOf + 1));
            str = str.substring(0, indexOf);
        }
        dVar.Od = h.aH(str);
    }

    private static int aC(String str) {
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
                q.h("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    private static int aD(String str) {
        str.hashCode();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        q.h("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return Integer.MIN_VALUE;
    }

    private static int aE(String str) {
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
                q.h("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    private static int a(String str, int i2) {
        int indexOf = str.indexOf(62, i2);
        return indexOf == -1 ? str.length() : indexOf + 1;
    }

    private static void a(String str, SpannableStringBuilder spannableStringBuilder) {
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
                q.h("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    private static boolean aq(String str) {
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

    private static void a(String str, b bVar, List<a> list, SpannableStringBuilder spannableStringBuilder, List<com.applovin.exoplayer2.i.i.d> list2) {
        int i2;
        int length;
        i2 = bVar.oX;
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
                a(spannableStringBuilder, bVar.TF, i2, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i2, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i2, length, 33);
                break;
            case "ruby":
                a(spannableStringBuilder, str, bVar, list, list2);
                break;
            default:
                return;
        }
        List<c> b2 = b(list2, str, bVar);
        for (int i3 = 0; i3 < b2.size(); i3++) {
            a(spannableStringBuilder, b2.get(i3).TH, i2, length);
        }
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, String str, b bVar, List<a> list, List<com.applovin.exoplayer2.i.i.d> list2) {
        int a2 = a(list2, str, bVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, a.TB);
        int i2 = bVar.oX;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (com.ironsource.environment.globaldata.a.D.equals(((a) arrayList.get(i4)).TC.name)) {
                a aVar = (a) arrayList.get(i4);
                int g2 = g(a(list2, str, aVar.TC), a2, 1);
                int i5 = aVar.TC.oX - i3;
                int i6 = aVar.TD - i3;
                CharSequence subSequence = spannableStringBuilder.subSequence(i5, i6);
                spannableStringBuilder.delete(i5, i6);
                spannableStringBuilder.setSpan(new com.applovin.exoplayer2.i.d.c(subSequence.toString(), g2), i2, i5, 33);
                i3 += subSequence.length();
                i2 = i5;
            }
        }
    }

    private static int a(List<com.applovin.exoplayer2.i.i.d> list, String str, b bVar) {
        List<c> b2 = b(list, str, bVar);
        for (int i2 = 0; i2 < b2.size(); i2++) {
            com.applovin.exoplayer2.i.i.d dVar = b2.get(i2).TH;
            if (dVar.mS() != -1) {
                return dVar.mS();
            }
        }
        return -1;
    }

    private static int g(int i2, int i3, int i4) {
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

    private static void a(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i2, int i3) {
        for (String str : set) {
            Map<String, Integer> map = Tz;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str).intValue()), i2, i3, 33);
            } else {
                Map<String, Integer> map2 = TA;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str).intValue()), i2, i3, 33);
                }
            }
        }
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, com.applovin.exoplayer2.i.i.d dVar, int i2, int i3) {
        if (dVar == null) {
            return;
        }
        if (dVar.mH() != -1) {
            com.applovin.exoplayer2.i.d.d.a(spannableStringBuilder, new StyleSpan(dVar.mH()), i2, i3, 33);
        }
        if (dVar.mI()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i2, i3, 33);
        }
        if (dVar.mJ()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i2, i3, 33);
        }
        if (dVar.mM()) {
            com.applovin.exoplayer2.i.d.d.a(spannableStringBuilder, new ForegroundColorSpan(dVar.mL()), i2, i3, 33);
        }
        if (dVar.mO()) {
            com.applovin.exoplayer2.i.d.d.a(spannableStringBuilder, new BackgroundColorSpan(dVar.mN()), i2, i3, 33);
        }
        if (dVar.mK() != null) {
            com.applovin.exoplayer2.i.d.d.a(spannableStringBuilder, new TypefaceSpan(dVar.mK()), i2, i3, 33);
        }
        int mX = dVar.mX();
        if (mX == 1) {
            com.applovin.exoplayer2.i.d.d.a(spannableStringBuilder, new AbsoluteSizeSpan((int) dVar.mY(), true), i2, i3, 33);
        } else if (mX == 2) {
            com.applovin.exoplayer2.i.d.d.a(spannableStringBuilder, new RelativeSizeSpan(dVar.mY()), i2, i3, 33);
        } else if (mX == 3) {
            com.applovin.exoplayer2.i.d.d.a(spannableStringBuilder, new RelativeSizeSpan(dVar.mY() / 100.0f), i2, i3, 33);
        }
        if (dVar.mZ()) {
            spannableStringBuilder.setSpan(new com.applovin.exoplayer2.i.d.a(), i2, i3, 33);
        }
    }

    private static String aF(String str) {
        String trim = str.trim();
        com.applovin.exoplayer2.l.a.checkArgument(!trim.isEmpty());
        return ai.m(trim, "[ \\.]")[0];
    }

    private static List<c> b(List<com.applovin.exoplayer2.i.i.d> list, String str, b bVar) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            com.applovin.exoplayer2.i.i.d dVar = list.get(i2);
            int a2 = dVar.a(str, bVar.name, bVar.TF, bVar.TE);
            if (a2 > 0) {
                arrayList.add(new c(a2, dVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static final class d {
        public CharSequence NW;
        public long Gi = 0;
        public long Sy = 0;
        public int TI = 2;
        public float Oa = -3.4028235E38f;
        public int Ob = 1;
        public int Oc = 0;
        public float Od = -3.4028235E38f;
        public int Oe = Integer.MIN_VALUE;
        public float Of = 1.0f;
        public int Ol = Integer.MIN_VALUE;

        private static float d(float f2, int i2) {
            if (f2 == -3.4028235E38f || i2 != 0 || (f2 >= 0.0f && f2 <= 1.0f)) {
                return f2 != -3.4028235E38f ? f2 : i2 == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        private static float eM(int i2) {
            if (i2 != 4) {
                return i2 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        private static int eN(int i2) {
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

        public e nc() {
            return new e(nd().lU(), this.Gi, this.Sy);
        }

        public a.C0043a nd() {
            float f2 = this.Od;
            if (f2 == -3.4028235E38f) {
                f2 = eM(this.TI);
            }
            int i2 = this.Oe;
            if (i2 == Integer.MIN_VALUE) {
                i2 = eN(this.TI);
            }
            a.C0043a ei = new a.C0043a().a(eO(this.TI)).b(d(this.Oa, this.Ob), this.Ob).ef(this.Oc).o(f2).eg(i2).p(Math.min(this.Of, b(i2, f2))).ei(this.Ol);
            CharSequence charSequence = this.NW;
            if (charSequence != null) {
                ei.m(charSequence);
            }
            return ei;
        }

        private static Layout.Alignment eO(int i2) {
            if (i2 != 1) {
                if (i2 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            q.h("WebvttCueParser", "Unknown textAlignment: " + i2);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        private static float b(int i2, float f2) {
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

    private static final class c implements Comparable<c> {
        public final int TG;
        public final com.applovin.exoplayer2.i.i.d TH;

        public c(int i2, com.applovin.exoplayer2.i.i.d dVar) {
            this.TG = i2;
            this.TH = dVar;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return Integer.compare(this.TG, cVar.TG);
        }
    }

    private static final class b {
        public final String TE;
        public final Set<String> TF;
        public final String name;
        public final int oX;

        private b(String str, int i2, String str2, Set<String> set) {
            this.oX = i2;
            this.name = str;
            this.TE = str2;
            this.TF = set;
        }

        public static b b(String str, int i2) {
            String str2;
            String trim = str.trim();
            com.applovin.exoplayer2.l.a.checkArgument(!trim.isEmpty());
            int indexOf = trim.indexOf(" ");
            if (indexOf == -1) {
                str2 = "";
            } else {
                String trim2 = trim.substring(indexOf).trim();
                trim = trim.substring(0, indexOf);
                str2 = trim2;
            }
            String[] l2 = ai.l(trim, "\\.");
            String str3 = l2[0];
            HashSet hashSet = new HashSet();
            for (int i3 = 1; i3 < l2.length; i3++) {
                hashSet.add(l2[i3]);
            }
            return new b(str3, i2, str2, hashSet);
        }

        public static b nb() {
            return new b("", 0, "", Collections.emptySet());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class a {
        private static final Comparator<a> TB = new Comparator() { // from class: com.applovin.exoplayer2.i.i.f$a$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int a2;
                a2 = f.a.a((f.a) obj, (f.a) obj2);
                return a2;
            }
        };
        private final b TC;
        private final int TD;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int a(a aVar, a aVar2) {
            return Integer.compare(aVar.TC.oX, aVar2.TC.oX);
        }

        private a(b bVar, int i2) {
            this.TC = bVar;
            this.TD = i2;
        }
    }
}
