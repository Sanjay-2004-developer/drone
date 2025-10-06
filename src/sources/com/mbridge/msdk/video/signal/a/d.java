package com.mbridge.msdk.video.signal.a;

import com.mbridge.msdk.foundation.tools.aa;

/* compiled from: DefaultJSContainerModule.java */
/* loaded from: classes4.dex */
public class d implements com.mbridge.msdk.video.signal.e, com.mbridge.msdk.video.signal.g {
    @Override // com.mbridge.msdk.video.signal.e
    public void configurationChanged(int i2, int i3, int i4) {
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void showVideoClickView(int i2) {
        aa.a("js", "showVideoClickView:" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void showEndcard(int i2) {
        aa.a("js", "showEndcard,type=" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void showVideoEndCover() {
        aa.a("js", "showVideoEndCover");
    }

    @Override // com.mbridge.msdk.video.signal.e
    public boolean endCardShowing() {
        aa.a("js", "endCardShowing");
        return true;
    }

    @Override // com.mbridge.msdk.video.signal.e
    public boolean miniCardShowing() {
        aa.a("js", "miniCardShowing");
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.g
    public void notifyCloseBtn(int i2) {
        aa.a("js", "notifyCloseBtn:state = " + i2);
    }

    @Override // com.mbridge.msdk.video.signal.g
    public void toggleCloseBtn(int i2) {
        aa.a("js", "toggleCloseBtn:state=" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void readyStatus(int i2) {
        aa.a("js", "readyStatus:isReady=" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void showMiniCard(int i2, int i3, int i4, int i5, int i6) {
        aa.a("js", "showMiniCard top = " + i2 + " left = " + i3 + " width = " + i4 + " height = " + i5 + " radius = " + i6);
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void resizeMiniCard(int i2, int i3, int i4) {
        aa.a("js", "showMiniCard width = " + i2 + " height = " + i3 + " radius = " + i4);
    }

    @Override // com.mbridge.msdk.video.signal.e
    public boolean showAlertWebView() {
        aa.a("js", "showAlertWebView ,msg=");
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void hideAlertWebview() {
        aa.a("js", "hideAlertWebview ,msg=");
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void ivRewardAdsWithoutVideo(String str) {
        aa.a("js", "ivRewardAdsWithoutVideo,params=");
    }
}
