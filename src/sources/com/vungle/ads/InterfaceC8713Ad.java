package com.vungle.ads;

import com.ironsource.mediationsdk.C7098p;
import kotlin.Metadata;

/* compiled from: BaseAd.kt */
@Metadata(m29323d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, m29324d2 = {"Lcom/vungle/ads/Ad;", "", "canPlayAd", "", "()Ljava/lang/Boolean;", "load", "", C7098p.f16384n, "", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
/* renamed from: com.vungle.ads.Ad */
/* loaded from: classes4.dex */
public interface InterfaceC8713Ad {
    Boolean canPlayAd();

    void load(String adMarkup);

    /* compiled from: BaseAd.kt */
    @Metadata(m29325k = 3, m29326mv = {1, 7, 1}, m29328xi = 48)
    /* renamed from: com.vungle.ads.Ad$DefaultImpls */
    public static final class DefaultImpls {
        public static /* synthetic */ void load$default(InterfaceC8713Ad interfaceC8713Ad, String str, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
            }
            if ((i2 & 1) != 0) {
                str = null;
            }
            interfaceC8713Ad.load(str);
        }
    }
}
