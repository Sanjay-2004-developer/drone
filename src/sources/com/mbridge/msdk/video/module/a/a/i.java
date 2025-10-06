package com.mbridge.msdk.video.module.a.a;

/* compiled from: ProxyOnNotifyListener.java */
/* loaded from: classes4.dex */
public class i extends f {

    /* renamed from: b, reason: collision with root package name */
    protected com.mbridge.msdk.video.module.a.a f16433b;

    public i(com.mbridge.msdk.video.module.a.a aVar) {
        this.f16433b = aVar;
    }

    @Override // com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
    public void a(int i2, Object obj) {
        super.a(i2, obj);
        com.mbridge.msdk.video.module.a.a aVar = this.f16433b;
        if (aVar != null) {
            aVar.a(i2, obj);
        }
    }
}
