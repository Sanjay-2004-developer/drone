package com.mbridge.msdk.video.signal.a;

import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.video.module.MBridgeVideoView;

/* compiled from: DefaultJSNotifyProxy.java */
/* loaded from: classes4.dex */
public class e implements com.mbridge.msdk.video.signal.f {
    @Override // com.mbridge.msdk.video.signal.f
    public void a(int i2) {
        aa.a("DefaultJSNotifyProxy", "onVideoStatusNotify:" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void a(int i2, String str) {
        aa.a("DefaultJSNotifyProxy", "onClick:" + i2 + ",pt:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void a(MBridgeVideoView.a aVar) {
        aa.a("DefaultJSNotifyProxy", "onProgressNotify:" + aVar.toString());
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void a(Object obj) {
        aa.a("DefaultJSNotifyProxy", "onWebviewShow:" + obj);
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void a(int i2, int i3, int i4, int i5) {
        aa.a("DefaultJSNotifyProxy", "showDataInfo");
    }
}
