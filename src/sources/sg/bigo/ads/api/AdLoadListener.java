package sg.bigo.ads.api;

import sg.bigo.ads.api.InterfaceC8983Ad;

/* loaded from: classes4.dex */
public interface AdLoadListener<T extends InterfaceC8983Ad> {
    void onAdLoaded(T t);

    void onError(AdError adError);
}
