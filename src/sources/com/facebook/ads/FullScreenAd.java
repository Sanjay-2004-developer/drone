package com.facebook.ads;

import com.facebook.ads.InterfaceC3292Ad;

/* loaded from: classes2.dex */
public interface FullScreenAd extends InterfaceC3292Ad {

    public interface ShowAdConfig {
    }

    public interface ShowConfigBuilder {
        ShowAdConfig build();
    }

    InterfaceC3292Ad.LoadConfigBuilder buildLoadAdConfig();

    ShowConfigBuilder buildShowAdConfig();

    boolean show();
}
