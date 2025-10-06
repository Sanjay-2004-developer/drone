package com.applovin.exoplayer2.ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.a.u;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.ui.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
final class h {
    private static final Pattern Yj = Pattern.compile("(&#13;)?&#10;");

    private static String fb(int i2) {
        return i2 != 2 ? "over right" : "under left";
    }

    public static a a(CharSequence charSequence, float f2) {
        if (charSequence == null) {
            return new a("", u.gi());
        }
        if (!(charSequence instanceof Spanned)) {
            return new a(o(charSequence), u.gi());
        }
        Spanned spanned = (Spanned) charSequence;
        HashSet hashSet = new HashSet();
        int i2 = 0;
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap hashMap = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int intValue = ((Integer) it.next()).intValue();
            hashMap.put(e.aJ("bg_" + intValue), ai.a("background-color:%s;", e.eX(intValue)));
        }
        SparseArray<c> a2 = a(spanned, f2);
        StringBuilder sb = new StringBuilder(spanned.length());
        int i3 = 0;
        while (i2 < a2.size()) {
            int keyAt = a2.keyAt(i2);
            sb.append(o(spanned.subSequence(i3, keyAt)));
            c cVar = a2.get(keyAt);
            Collections.sort(cVar.Yr, b.Yn);
            Iterator it2 = cVar.Yr.iterator();
            while (it2.hasNext()) {
                sb.append(((b) it2.next()).Yp);
            }
            Collections.sort(cVar.Yq, b.Ym);
            Iterator it3 = cVar.Yq.iterator();
            while (it3.hasNext()) {
                sb.append(((b) it3.next()).Yo);
            }
            i2++;
            i3 = keyAt;
        }
        sb.append(o(spanned.subSequence(i3, spanned.length())));
        return new a(sb.toString(), hashMap);
    }

    private static SparseArray<c> a(Spanned spanned, float f2) {
        SparseArray<c> sparseArray = new SparseArray<>();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String a2 = a(obj, f2);
            String K = K(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (a2 != null) {
                com.applovin.exoplayer2.l.a.checkNotNull(K);
                b bVar = new b(spanStart, spanEnd, a2, K);
                b(sparseArray, spanStart).Yq.add(bVar);
                b(sparseArray, spanEnd).Yr.add(bVar);
            }
        }
        return sparseArray;
    }

    private static String a(Object obj, float f2) {
        float size;
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return ai.a("<span style='color:%s;'>", e.eX(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return ai.a("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof com.applovin.exoplayer2.i.d.a) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            if (absoluteSizeSpan.getDip()) {
                size = absoluteSizeSpan.getSize();
            } else {
                size = absoluteSizeSpan.getSize() / f2;
            }
            return ai.a("<span style='font-size:%.2fpx;'>", Float.valueOf(size));
        }
        if (obj instanceof RelativeSizeSpan) {
            return ai.a("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return ai.a("<span style='font-family:\"%s\";'>", family);
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "<b>";
            }
            if (style == 2) {
                return "<i>";
            }
            if (style != 3) {
                return null;
            }
            return "<b><i>";
        }
        if (obj instanceof com.applovin.exoplayer2.i.d.c) {
            int i2 = ((com.applovin.exoplayer2.i.d.c) obj).oX;
            if (i2 == -1) {
                return "<ruby style='ruby-position:unset;'>";
            }
            if (i2 == 1) {
                return "<ruby style='ruby-position:over;'>";
            }
            if (i2 != 2) {
                return null;
            }
            return "<ruby style='ruby-position:under;'>";
        }
        if (obj instanceof UnderlineSpan) {
            return "<u>";
        }
        if (!(obj instanceof com.applovin.exoplayer2.i.d.e)) {
            return null;
        }
        com.applovin.exoplayer2.i.d.e eVar = (com.applovin.exoplayer2.i.d.e) obj;
        return ai.a("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", I(eVar.Rq, eVar.Rr), fb(eVar.oX));
    }

    private static String K(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof com.applovin.exoplayer2.i.d.a) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof com.applovin.exoplayer2.i.d.e)) {
            return "</span>";
        }
        if (obj instanceof TypefaceSpan) {
            if (((TypefaceSpan) obj).getFamily() != null) {
                return "</span>";
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else {
            if (obj instanceof com.applovin.exoplayer2.i.d.c) {
                return "<rt>" + o(((com.applovin.exoplayer2.i.d.c) obj).Rp) + "</rt></ruby>";
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    private static String I(int i2, int i3) {
        StringBuilder sb = new StringBuilder();
        if (i3 == 1) {
            sb.append("filled ");
        } else if (i3 == 2) {
            sb.append("open ");
        }
        if (i2 == 0) {
            sb.append("none");
        } else if (i2 == 1) {
            sb.append("circle");
        } else if (i2 == 2) {
            sb.append("dot");
        } else if (i2 == 3) {
            sb.append("sesame");
        } else {
            sb.append("unset");
        }
        return sb.toString();
    }

    private static c b(SparseArray<c> sparseArray, int i2) {
        c cVar = sparseArray.get(i2);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        sparseArray.put(i2, cVar2);
        return cVar2;
    }

    private static String o(CharSequence charSequence) {
        return Yj.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    public static class a {
        public final String Yk;
        public final Map<String, String> Yl;

        private a(String str, Map<String, String> map) {
            this.Yk = str;
            this.Yl = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b {
        private static final Comparator<b> Ym = new Comparator() { // from class: com.applovin.exoplayer2.ui.h$b$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int b2;
                b2 = h.b.b((h.b) obj, (h.b) obj2);
                return b2;
            }
        };
        private static final Comparator<b> Yn = new Comparator() { // from class: com.applovin.exoplayer2.ui.h$b$$ExternalSyntheticLambda1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int a2;
                a2 = h.b.a((h.b) obj, (h.b) obj2);
                return a2;
            }
        };
        public final String Yo;
        public final String Yp;
        public final int end;
        public final int start;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int b(b bVar, b bVar2) {
            int compare = Integer.compare(bVar2.end, bVar.end);
            if (compare != 0) {
                return compare;
            }
            int compareTo = bVar.Yo.compareTo(bVar2.Yo);
            return compareTo != 0 ? compareTo : bVar.Yp.compareTo(bVar2.Yp);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int a(b bVar, b bVar2) {
            int compare = Integer.compare(bVar2.start, bVar.start);
            if (compare != 0) {
                return compare;
            }
            int compareTo = bVar2.Yo.compareTo(bVar.Yo);
            return compareTo != 0 ? compareTo : bVar2.Yp.compareTo(bVar.Yp);
        }

        private b(int i2, int i3, String str, String str2) {
            this.start = i2;
            this.end = i3;
            this.Yo = str;
            this.Yp = str2;
        }
    }

    private static final class c {
        private final List<b> Yq = new ArrayList();
        private final List<b> Yr = new ArrayList();
    }
}
