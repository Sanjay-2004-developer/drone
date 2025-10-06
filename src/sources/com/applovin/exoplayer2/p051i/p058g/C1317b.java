package com.applovin.exoplayer2.p051i.p058g;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.common.p025a.AbstractC0996w;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.regex.Pattern;
import kotlinx.coroutines.DebugKt;

/* renamed from: com.applovin.exoplayer2.i.g.b */
/* loaded from: classes.dex */
final class C1317b {

    /* renamed from: Sd */
    private static final Pattern f4607Sd = Pattern.compile("\\s+");

    /* renamed from: Se */
    private static final AbstractC0996w<String> f4608Se = AbstractC0996w.m3565m(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "none");

    /* renamed from: Sf */
    private static final AbstractC0996w<String> f4609Sf = AbstractC0996w.m3560a("dot", "sesame", "circle");

    /* renamed from: Sg */
    private static final AbstractC0996w<String> f4610Sg = AbstractC0996w.m3565m("filled", MRAIDPresenter.OPEN);

    /* renamed from: Sh */
    private static final AbstractC0996w<String> f4611Sh = AbstractC0996w.m3560a("after", "before", "outside");

    /* renamed from: Rq */
    public final int f4612Rq;

    /* renamed from: Rr */
    public final int f4613Rr;

    /* renamed from: oX */
    public final int f4614oX;

    private C1317b(int i2, int i3, int i4) {
        this.f4612Rq = i2;
        this.f4613Rr = i3;
        this.f4614oX = i4;
    }

    /* renamed from: an */
    public static C1317b m5340an(String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = Ascii.toLowerCase(str.trim());
        if (lowerCase.isEmpty()) {
            return null;
        }
        return m5339a(AbstractC0996w.m3563e(TextUtils.split(lowerCase, f4607Sd)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
    
        if (r9.equals(kotlinx.coroutines.DebugKt.DEBUG_PROPERTY_VALUE_AUTO) != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fe, code lost:
    
        if (r9.equals("dot") == false) goto L80;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.applovin.exoplayer2.p051i.p058g.C1317b m5339a(com.applovin.exoplayer2.common.p025a.AbstractC0996w<java.lang.String> r9) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p051i.p058g.C1317b.m5339a(com.applovin.exoplayer2.common.a.w):com.applovin.exoplayer2.i.g.b");
    }
}
