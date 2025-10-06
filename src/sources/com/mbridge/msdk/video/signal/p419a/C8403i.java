package com.mbridge.msdk.video.signal.p419a;

import android.app.Activity;
import com.mbridge.msdk.video.p396bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.p396bt.p397a.C8221c;

/* compiled from: JSBTModule.java */
/* renamed from: com.mbridge.msdk.video.signal.a.i */
/* loaded from: classes4.dex */
public final class C8403i extends C8396b {

    /* renamed from: a */
    private Activity f23993a;

    /* renamed from: b */
    private MBridgeBTContainer f23994b;

    public C8403i(Activity activity, MBridgeBTContainer mBridgeBTContainer) {
        this.f23993a = activity;
        this.f23994b = mBridgeBTContainer;
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8396b, com.mbridge.msdk.video.signal.InterfaceC8409b
    public final void reactDeveloper(Object obj, String str) {
        super.reactDeveloper(obj, str);
        MBridgeBTContainer mBridgeBTContainer = this.f23994b;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.reactDeveloper(obj, str);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8396b, com.mbridge.msdk.video.signal.InterfaceC8502d
    public final void handlerH5Exception(int i2, String str) {
        super.handlerH5Exception(i2, str);
        MBridgeBTContainer mBridgeBTContainer = this.f23994b;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.handlerH5Exception(i2, str);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8396b, com.mbridge.msdk.video.signal.InterfaceC8502d
    public final void click(int i2, String str) {
        super.click(i2, str);
        MBridgeBTContainer mBridgeBTContainer = this.f23994b;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.click(i2, str);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8396b, com.mbridge.msdk.video.signal.InterfaceC8409b
    public final void reportUrls(Object obj, String str) {
        super.reportUrls(obj, str);
        MBridgeBTContainer mBridgeBTContainer = this.f23994b;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.reportUrls(obj, str);
        } else {
            C8221c.m27912a().m27946b(obj, str);
        }
    }
}
