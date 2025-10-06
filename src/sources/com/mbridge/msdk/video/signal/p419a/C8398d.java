package com.mbridge.msdk.video.signal.p419a;

import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.video.signal.InterfaceC8503e;
import com.mbridge.msdk.video.signal.InterfaceC8507g;

/* compiled from: DefaultJSContainerModule.java */
/* renamed from: com.mbridge.msdk.video.signal.a.d */
/* loaded from: classes4.dex */
public class C8398d implements InterfaceC8503e, InterfaceC8507g {
    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void configurationChanged(int i2, int i3, int i4) {
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void showVideoClickView(int i2) {
        C7712aa.m26192a("js", "showVideoClickView:" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void showEndcard(int i2) {
        C7712aa.m26192a("js", "showEndcard,type=" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void showVideoEndCover() {
        C7712aa.m26192a("js", "showVideoEndCover");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public boolean endCardShowing() {
        C7712aa.m26192a("js", "endCardShowing");
        return true;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public boolean miniCardShowing() {
        C7712aa.m26192a("js", "miniCardShowing");
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8507g
    public void notifyCloseBtn(int i2) {
        C7712aa.m26192a("js", "notifyCloseBtn:state = " + i2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8507g
    public void toggleCloseBtn(int i2) {
        C7712aa.m26192a("js", "toggleCloseBtn:state=" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void readyStatus(int i2) {
        C7712aa.m26192a("js", "readyStatus:isReady=" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void showMiniCard(int i2, int i3, int i4, int i5, int i6) {
        C7712aa.m26192a("js", "showMiniCard top = " + i2 + " left = " + i3 + " width = " + i4 + " height = " + i5 + " radius = " + i6);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void resizeMiniCard(int i2, int i3, int i4) {
        C7712aa.m26192a("js", "showMiniCard width = " + i2 + " height = " + i3 + " radius = " + i4);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public boolean showAlertWebView() {
        C7712aa.m26192a("js", "showAlertWebView ,msg=");
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void hideAlertWebview() {
        C7712aa.m26192a("js", "hideAlertWebview ,msg=");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void ivRewardAdsWithoutVideo(String str) {
        C7712aa.m26192a("js", "ivRewardAdsWithoutVideo,params=");
    }
}
