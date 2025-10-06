package com.mbridge.msdk.video.bt.module.b;

import com.mbridge.msdk.video.bt.module.MBTempContainer;

/* compiled from: ReportBTContainerErrorListener.java */
/* loaded from: classes4.dex */
public final class e extends MBTempContainer.a.C0297a {

    /* renamed from: a, reason: collision with root package name */
    private h f16027a;

    public e(h hVar) {
        this.f16027a = hVar;
    }

    @Override // com.mbridge.msdk.video.bt.module.MBTempContainer.a.C0297a, com.mbridge.msdk.video.bt.module.MBTempContainer.a
    public final void a(String str) {
        super.a(str);
        h hVar = this.f16027a;
        if (hVar != null) {
            hVar.a(str);
        }
    }
}
