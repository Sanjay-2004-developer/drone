package com.applovin.exoplayer2.p051i.p055d;

import android.text.Spannable;

/* renamed from: com.applovin.exoplayer2.i.d.d */
/* loaded from: classes.dex */
public final class C1305d {
    /* renamed from: a */
    public static void m5309a(Spannable spannable, Object obj, int i2, int i3, int i4) {
        for (Object obj2 : spannable.getSpans(i2, i3, obj.getClass())) {
            if (spannable.getSpanStart(obj2) == i2 && spannable.getSpanEnd(obj2) == i3 && spannable.getSpanFlags(obj2) == i4) {
                spannable.removeSpan(obj2);
            }
        }
        spannable.setSpan(obj, i2, i3, i4);
    }
}
