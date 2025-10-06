package sg.bigo.ads.ad.interstitial;

import sg.bigo.ads.api.NativeAd;

/* loaded from: classes4.dex */
public final class l {
    /* JADX WARN: Multi-variable type inference failed */
    public static int a(NativeAd nativeAd, int i2) {
        Integer z;
        int b2 = sg.bigo.ads.common.utils.q.b("#009DFF", -16776961);
        return (nativeAd == 0 || i2 == 1) ? b2 : i2 == 2 ? sg.bigo.ads.common.utils.q.b("#1B8863", -16711936) : (i2 == 3 && (nativeAd instanceof sg.bigo.ads.ad.a.e) && (z = ((sg.bigo.ads.ad.a.e) nativeAd).z()) != null) ? z.intValue() : b2;
    }
}
