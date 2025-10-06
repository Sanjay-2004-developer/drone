package com.vungle.ads;

import kotlin.Metadata;

/* compiled from: InitializationListener.kt */
@Metadata(m29323d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, m29324d2 = {"Lcom/vungle/ads/InitializationListener;", "", "onError", "", "vungleError", "Lcom/vungle/ads/VungleError;", "onSuccess", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
/* loaded from: classes4.dex */
public interface InitializationListener {
    void onError(VungleError vungleError);

    void onSuccess();
}
