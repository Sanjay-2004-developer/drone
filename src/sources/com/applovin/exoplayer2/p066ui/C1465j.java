package com.applovin.exoplayer2.p066ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import com.applovin.exoplayer2.common.base.Predicate;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.p055d.InterfaceC1303b;
import com.applovin.exoplayer2.p063l.C1383a;

/* renamed from: com.applovin.exoplayer2.ui.j */
/* loaded from: classes.dex */
final class C1465j {
    /* renamed from: a */
    public static float m6632a(int i2, float f2, int i3, int i4) {
        float f3;
        if (f2 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i2 == 0) {
            f3 = i4;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    return -3.4028235E38f;
                }
                return f2;
            }
            f3 = i3;
        }
        return f2 * f3;
    }

    /* renamed from: a */
    public static void m6634a(C1289a.a aVar) {
        aVar.m5203lT();
        if (aVar.m5200lQ() instanceof Spanned) {
            if (!(aVar.m5200lQ() instanceof Spannable)) {
                aVar.m5205m(SpannableString.valueOf(aVar.m5200lQ()));
            }
            m6633a((Spannable) C1383a.checkNotNull(aVar.m5200lQ()), new Predicate() { // from class: com.applovin.exoplayer2.ui.j$$ExternalSyntheticLambda0
                @Override // com.applovin.exoplayer2.common.base.Predicate
                public final boolean apply(Object obj) {
                    boolean m6631M;
                    m6631M = C1465j.m6631M(obj);
                    return m6631M;
                }
            });
        }
        m6635b(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public static /* synthetic */ boolean m6631M(Object obj) {
        return !(obj instanceof InterfaceC1303b);
    }

    /* renamed from: b */
    public static void m6635b(C1289a.a aVar) {
        aVar.m5195c(-3.4028235E38f, Integer.MIN_VALUE);
        if (aVar.m5200lQ() instanceof Spanned) {
            if (!(aVar.m5200lQ() instanceof Spannable)) {
                aVar.m5205m(SpannableString.valueOf(aVar.m5200lQ()));
            }
            m6633a((Spannable) C1383a.checkNotNull(aVar.m5200lQ()), new Predicate() { // from class: com.applovin.exoplayer2.ui.j$$ExternalSyntheticLambda1
                @Override // com.applovin.exoplayer2.common.base.Predicate
                public final boolean apply(Object obj) {
                    boolean m6630L;
                    m6630L = C1465j.m6630L(obj);
                    return m6630L;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public static /* synthetic */ boolean m6630L(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    /* renamed from: a */
    private static void m6633a(Spannable spannable, Predicate<Object> predicate) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (predicate.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }
}
