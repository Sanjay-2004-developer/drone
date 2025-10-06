package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.QW */
/* loaded from: assets/audience_network.dex */
public interface InterfaceC4901QW {
    void A8G();

    boolean A8R();

    boolean A8S();

    boolean A8z();

    void ADk(boolean z, int i2);

    void AFc(int i2);

    void AFh(EnumC4852Pj enumC4852Pj, int i2);

    void AFo(int i2);

    void destroy();

    int getCurrentPosition();

    int getDuration();

    long getInitialBufferTime();

    EnumC4852Pj getStartReason();

    EnumC4903QY getState();

    int getVideoHeight();

    int getVideoWidth();

    View getView();

    float getVolume();

    void seekTo(int i2);

    void setBackgroundPlaybackEnabled(boolean z);

    void setControlsAnchorView(View view);

    void setFullScreen(boolean z);

    void setRequestedVolume(float f2);

    void setVideoMPD(String str);

    void setVideoStateChangeListener(InterfaceC4904QZ interfaceC4904QZ);

    void setup(Uri uri);
}
