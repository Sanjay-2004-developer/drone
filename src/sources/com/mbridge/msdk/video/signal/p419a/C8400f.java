package com.mbridge.msdk.video.signal.p419a;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.video.signal.InterfaceC8508h;

/* compiled from: DefaultJSRewardVideoV1.java */
/* renamed from: com.mbridge.msdk.video.signal.a.f */
/* loaded from: classes4.dex */
public class C8400f implements InterfaceC8508h {
    @Override // com.mbridge.msdk.video.signal.InterfaceC8508h
    /* renamed from: a */
    public String mo28541a() {
        C7712aa.m26192a("js", "getEndScreenInfo");
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8507g
    public void notifyCloseBtn(int i2) {
        C7712aa.m26192a("js", "notifyCloseBtn,state=" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8507g
    public void toggleCloseBtn(int i2) {
        C7712aa.m26192a("js", "toggleCloseBtn,state=" + i2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8508h
    /* renamed from: a */
    public void mo28542a(String str) {
        C7712aa.m26192a("js", "triggerCloseBtn,state=" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8508h
    /* renamed from: b */
    public void mo28543b(String str) {
        C7712aa.m26192a("js", "setOrientation,landscape=" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8508h
    /* renamed from: c */
    public void mo28544c(String str) {
        C7712aa.m26192a("js", "handlerPlayableException，msg=" + str);
    }
}
