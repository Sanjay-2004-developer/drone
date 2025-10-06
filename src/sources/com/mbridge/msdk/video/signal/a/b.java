package com.mbridge.msdk.video.signal.a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;

/* compiled from: DefaultJSBTModule.java */
/* loaded from: classes4.dex */
public class b implements com.mbridge.msdk.video.signal.b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f16478a = "b";

    @Override // com.mbridge.msdk.video.signal.d
    public void click(int i2, String str) {
        aa.a(f16478a, CampaignEx.JSON_NATIVE_VIDEO_CLICK);
    }

    @Override // com.mbridge.msdk.video.signal.d
    public void handlerH5Exception(int i2, String str) {
        aa.a(f16478a, "handlerH5Exception");
    }

    @Override // com.mbridge.msdk.video.signal.b
    public void reactDeveloper(Object obj, String str) {
        aa.a(f16478a, "reactDeveloper");
    }

    @Override // com.mbridge.msdk.video.signal.b
    public void reportUrls(Object obj, String str) {
        aa.a(f16478a, "reportUrls");
    }
}
