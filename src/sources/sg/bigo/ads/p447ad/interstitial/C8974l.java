package sg.bigo.ads.p447ad.interstitial;

import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.p447ad.p448a.AbstractC8938e;

/* renamed from: sg.bigo.ads.ad.interstitial.l */
/* loaded from: classes4.dex */
public final class C8974l {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static int m29886a(NativeAd nativeAd, int i2) {
        Integer m29536z;
        int m30791b = C9132q.m30791b("#009DFF", -16776961);
        return (nativeAd == 0 || i2 == 1) ? m30791b : i2 == 2 ? C9132q.m30791b("#1B8863", -16711936) : (i2 == 3 && (nativeAd instanceof AbstractC8938e) && (m29536z = ((AbstractC8938e) nativeAd).m29536z()) != null) ? m29536z.intValue() : m30791b;
    }
}
