package com.mbridge.msdk.video.signal.p419a;

import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.InterfaceC8504f;

/* compiled from: DefaultJSNotifyProxy.java */
/* renamed from: com.mbridge.msdk.video.signal.a.e */
/* loaded from: classes4.dex */
public class C8399e implements InterfaceC8504f {
    @Override // com.mbridge.msdk.video.signal.InterfaceC8504f
    /* renamed from: a */
    public void mo28536a(int i2) {
        C7712aa.m26192a("DefaultJSNotifyProxy", "onVideoStatusNotify:" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8504f
    /* renamed from: a */
    public void mo28538a(int i2, String str) {
        C7712aa.m26192a("DefaultJSNotifyProxy", "onClick:" + i2 + ",pt:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8504f
    /* renamed from: a */
    public void mo28539a(MBridgeVideoView.C8373a c8373a) {
        C7712aa.m26192a("DefaultJSNotifyProxy", "onProgressNotify:" + c8373a.toString());
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8504f
    /* renamed from: a */
    public void mo28540a(Object obj) {
        C7712aa.m26192a("DefaultJSNotifyProxy", "onWebviewShow:" + obj);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8504f
    /* renamed from: a */
    public void mo28537a(int i2, int i3, int i4, int i5) {
        C7712aa.m26192a("DefaultJSNotifyProxy", "showDataInfo");
    }
}
