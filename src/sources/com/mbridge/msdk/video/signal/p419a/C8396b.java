package com.mbridge.msdk.video.signal.p419a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.video.signal.InterfaceC8409b;

/* compiled from: DefaultJSBTModule.java */
/* renamed from: com.mbridge.msdk.video.signal.a.b */
/* loaded from: classes4.dex */
public class C8396b implements InterfaceC8409b {

    /* renamed from: a */
    private static final String f23975a = "b";

    @Override // com.mbridge.msdk.video.signal.InterfaceC8502d
    public void click(int i2, String str) {
        C7712aa.m26192a(f23975a, CampaignEx.JSON_NATIVE_VIDEO_CLICK);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8502d
    public void handlerH5Exception(int i2, String str) {
        C7712aa.m26192a(f23975a, "handlerH5Exception");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8409b
    public void reactDeveloper(Object obj, String str) {
        C7712aa.m26192a(f23975a, "reactDeveloper");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8409b
    public void reportUrls(Object obj, String str) {
        C7712aa.m26192a(f23975a, "reportUrls");
    }
}
