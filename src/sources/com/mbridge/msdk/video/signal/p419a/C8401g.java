package com.mbridge.msdk.video.signal.p419a;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.video.signal.InterfaceC8509i;

/* compiled from: DefaultJSVideoModule.java */
/* renamed from: com.mbridge.msdk.video.signal.a.g */
/* loaded from: classes4.dex */
public class C8401g implements InterfaceC8509i {
    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public int getBorderViewHeight() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public int getBorderViewLeft() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public int getBorderViewRadius() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public int getBorderViewTop() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public int getBorderViewWidth() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public boolean isH5Canvas() {
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void showVideoLocation(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        C7712aa.m26192a("js", "showVideoLocation:marginTop=" + i2 + ",marginLeft=" + i3 + ",width=" + i4 + ",height=" + i5 + ",radius=" + i6 + ",borderTop=" + i7 + ",borderTop=" + i7 + ",borderLeft=" + i8 + ",borderWidth=" + i9 + ",borderHeight=" + i10);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void soundOperate(int i2, int i3) {
        C7712aa.m26192a("js", "soundOperate:mute=" + i2 + ",soundViewVisible=" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void soundOperate(int i2, int i3, String str) {
        C7712aa.m26192a("js", "soundOperate:mute=" + i2 + ",soundViewVisible=" + i3 + ",pt=" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void videoOperate(int i2) {
        C7712aa.m26192a("js", "videoOperate:" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void closeVideoOperate(int i2, int i3) {
        C7712aa.m26192a("js", "closeOperte:close=" + i2 + "closeViewVisible=" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void progressOperate(int i2, int i3) {
        C7712aa.m26192a("js", "progressOperate:progress=" + i2 + "progressViewVisible=" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void progressBarOperate(int i2) {
        C7712aa.m26192a("js", "progressBarOperate:progressViewVisible=" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public String getCurrentProgress() {
        C7712aa.m26192a("js", "getCurrentProgress");
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void setScaleFitXY(int i2) {
        C7712aa.m26192a("js", "setScaleFitXY:" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void setVisible(int i2) {
        C7712aa.m26192a("js", "setVisible:" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void setCover(boolean z) {
        C7712aa.m26192a("js", "setCover:" + z);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void notifyCloseBtn(int i2) {
        C7712aa.m26192a("js", "notifyCloseBtn:" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void showIVRewardAlertView(String str) {
        C7712aa.m26192a("js", "showAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void showAlertView() {
        C7712aa.m26192a("js", "showAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void hideAlertView(int i2) {
        C7712aa.m26192a("js", "hideAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void alertWebViewShowed() {
        C7712aa.m26192a("js", "alertWebViewShowed:");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void dismissAllAlert() {
        C7712aa.m26192a("js", "dismissAllAlert");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8509i
    public void setMiniEndCardState(boolean z) {
        C7712aa.m26192a("js", "setMiniEndCardState" + z);
    }
}
