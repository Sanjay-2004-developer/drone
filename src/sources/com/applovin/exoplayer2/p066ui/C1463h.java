package com.applovin.exoplayer2.p066ui;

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
import com.applovin.exoplayer2.common.p025a.AbstractC0994u;
import com.applovin.exoplayer2.p051i.p055d.C1302a;
import com.applovin.exoplayer2.p051i.p055d.C1304c;
import com.applovin.exoplayer2.p051i.p055d.C1306e;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p066ui.C1463h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: com.applovin.exoplayer2.ui.h */
/* loaded from: classes.dex */
final class C1463h {

    /* renamed from: Yj */
    private static final Pattern f5454Yj = Pattern.compile("(&#13;)?&#10;");

    /* renamed from: fb */
    private static String m6615fb(int i2) {
        return i2 != 2 ? "over right" : "under left";
    }

    /* renamed from: a */
    public static a m6612a(CharSequence charSequence, float f2) {
        if (charSequence == null) {
            return new a("", AbstractC0994u.m3537gi());
        }
        if (!(charSequence instanceof Spanned)) {
            return new a(m6616o(charSequence), AbstractC0994u.m3537gi());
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
            hashMap.put(C1460e.m6512aJ("bg_" + intValue), C1392ai.m5859a("background-color:%s;", C1460e.m6513eX(intValue)));
        }
        SparseArray<c> m6611a = m6611a(spanned, f2);
        StringBuilder sb = new StringBuilder(spanned.length());
        int i3 = 0;
        while (i2 < m6611a.size()) {
            int keyAt = m6611a.keyAt(i2);
            sb.append(m6616o(spanned.subSequence(i3, keyAt)));
            c cVar = m6611a.get(keyAt);
            Collections.sort(cVar.f5462Yr, b.f5458Yn);
            Iterator it2 = cVar.f5462Yr.iterator();
            while (it2.hasNext()) {
                sb.append(((b) it2.next()).f5460Yp);
            }
            Collections.sort(cVar.f5461Yq, b.f5457Ym);
            Iterator it3 = cVar.f5461Yq.iterator();
            while (it3.hasNext()) {
                sb.append(((b) it3.next()).f5459Yo);
            }
            i2++;
            i3 = keyAt;
        }
        sb.append(m6616o(spanned.subSequence(i3, spanned.length())));
        return new a(sb.toString(), hashMap);
    }

    /* renamed from: a */
    private static SparseArray<c> m6611a(Spanned spanned, float f2) {
        SparseArray<c> sparseArray = new SparseArray<>();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String m6613a = m6613a(obj, f2);
            String m6610K = m6610K(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (m6613a != null) {
                C1383a.checkNotNull(m6610K);
                b bVar = new b(spanStart, spanEnd, m6613a, m6610K);
                m6614b(sparseArray, spanStart).f5461Yq.add(bVar);
                m6614b(sparseArray, spanEnd).f5462Yr.add(bVar);
            }
        }
        return sparseArray;
    }

    /* renamed from: a */
    private static String m6613a(Object obj, float f2) {
        float size;
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return C1392ai.m5859a("<span style='color:%s;'>", C1460e.m6513eX(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return C1392ai.m5859a("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof C1302a) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            if (absoluteSizeSpan.getDip()) {
                size = absoluteSizeSpan.getSize();
            } else {
                size = absoluteSizeSpan.getSize() / f2;
            }
            return C1392ai.m5859a("<span style='font-size:%.2fpx;'>", Float.valueOf(size));
        }
        if (obj instanceof RelativeSizeSpan) {
            return C1392ai.m5859a("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return C1392ai.m5859a("<span style='font-family:\"%s\";'>", family);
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
        if (obj instanceof C1304c) {
            int i2 = ((C1304c) obj).f4561oX;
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
        if (!(obj instanceof C1306e)) {
            return null;
        }
        C1306e c1306e = (C1306e) obj;
        return C1392ai.m5859a("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", m6609I(c1306e.f4562Rq, c1306e.f4563Rr), m6615fb(c1306e.f4564oX));
    }

    /* renamed from: K */
    private static String m6610K(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof C1302a) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof C1306e)) {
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
            if (obj instanceof C1304c) {
                return "<rt>" + m6616o(((C1304c) obj).f4560Rp) + "</rt></ruby>";
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    /* renamed from: I */
    private static String m6609I(int i2, int i3) {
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

    /* renamed from: b */
    private static c m6614b(SparseArray<c> sparseArray, int i2) {
        c cVar = sparseArray.get(i2);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        sparseArray.put(i2, cVar2);
        return cVar2;
    }

    /* renamed from: o */
    private static String m6616o(CharSequence charSequence) {
        return f5454Yj.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    /* renamed from: com.applovin.exoplayer2.ui.h$a */
    public static class a {

        /* renamed from: Yk */
        public final String f5455Yk;

        /* renamed from: Yl */
        public final Map<String, String> f5456Yl;

        private a(String str, Map<String, String> map) {
            this.f5455Yk = str;
            this.f5456Yl = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.exoplayer2.ui.h$b */
    static final class b {

        /* renamed from: Ym */
        private static final Comparator<b> f5457Ym = new Comparator() { // from class: com.applovin.exoplayer2.ui.h$b$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int m6618b;
                m6618b = C1463h.b.m6618b((C1463h.b) obj, (C1463h.b) obj2);
                return m6618b;
            }
        };

        /* renamed from: Yn */
        private static final Comparator<b> f5458Yn = new Comparator() { // from class: com.applovin.exoplayer2.ui.h$b$$ExternalSyntheticLambda1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int m6617a;
                m6617a = C1463h.b.m6617a((C1463h.b) obj, (C1463h.b) obj2);
                return m6617a;
            }
        };

        /* renamed from: Yo */
        public final String f5459Yo;

        /* renamed from: Yp */
        public final String f5460Yp;
        public final int end;
        public final int start;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static /* synthetic */ int m6618b(b bVar, b bVar2) {
            int compare = Integer.compare(bVar2.end, bVar.end);
            if (compare != 0) {
                return compare;
            }
            int compareTo = bVar.f5459Yo.compareTo(bVar2.f5459Yo);
            return compareTo != 0 ? compareTo : bVar.f5460Yp.compareTo(bVar2.f5460Yp);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ int m6617a(b bVar, b bVar2) {
            int compare = Integer.compare(bVar2.start, bVar.start);
            if (compare != 0) {
                return compare;
            }
            int compareTo = bVar2.f5459Yo.compareTo(bVar.f5459Yo);
            return compareTo != 0 ? compareTo : bVar2.f5460Yp.compareTo(bVar.f5460Yp);
        }

        private b(int i2, int i3, String str, String str2) {
            this.start = i2;
            this.end = i3;
            this.f5459Yo = str;
            this.f5460Yp = str2;
        }
    }

    /* renamed from: com.applovin.exoplayer2.ui.h$c */
    private static final class c {

        /* renamed from: Yq */
        private final List<b> f5461Yq = new ArrayList();

        /* renamed from: Yr */
        private final List<b> f5462Yr = new ArrayList();
    }
}
