package com.mbridge.msdk.video.module.p415a.p416a;

import com.mbridge.msdk.video.module.p415a.InterfaceC8375a;

/* compiled from: ProxyOnNotifyListener.java */
/* renamed from: com.mbridge.msdk.video.module.a.a.i */
/* loaded from: classes4.dex */
public class C8384i extends C8381f {

    /* renamed from: b */
    protected InterfaceC8375a f23929b;

    public C8384i(InterfaceC8375a interfaceC8375a) {
        this.f23929b = interfaceC8375a;
    }

    @Override // com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
    /* renamed from: a */
    public void mo28042a(int i2, Object obj) {
        super.mo28042a(i2, obj);
        InterfaceC8375a interfaceC8375a = this.f23929b;
        if (interfaceC8375a != null) {
            interfaceC8375a.mo28042a(i2, obj);
        }
    }
}
