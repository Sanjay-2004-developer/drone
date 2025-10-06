package com.mbridge.msdk.video.signal.a;

import android.app.Activity;
import com.mbridge.msdk.video.bt.module.MBridgeBTContainer;

/* compiled from: JSBTModule.java */
/* loaded from: classes4.dex */
public final class i extends b {

    /* renamed from: a, reason: collision with root package name */
    private Activity f16496a;

    /* renamed from: b, reason: collision with root package name */
    private MBridgeBTContainer f16497b;

    public i(Activity activity, MBridgeBTContainer mBridgeBTContainer) {
        this.f16496a = activity;
        this.f16497b = mBridgeBTContainer;
    }

    @Override // com.mbridge.msdk.video.signal.a.b, com.mbridge.msdk.video.signal.b
    public final void reactDeveloper(Object obj, String str) {
        super.reactDeveloper(obj, str);
        MBridgeBTContainer mBridgeBTContainer = this.f16497b;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.reactDeveloper(obj, str);
        }
    }

    @Override // com.mbridge.msdk.video.signal.a.b, com.mbridge.msdk.video.signal.d
    public final void handlerH5Exception(int i2, String str) {
        super.handlerH5Exception(i2, str);
        MBridgeBTContainer mBridgeBTContainer = this.f16497b;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.handlerH5Exception(i2, str);
        }
    }

    @Override // com.mbridge.msdk.video.signal.a.b, com.mbridge.msdk.video.signal.d
    public final void click(int i2, String str) {
        super.click(i2, str);
        MBridgeBTContainer mBridgeBTContainer = this.f16497b;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.click(i2, str);
        }
    }

    @Override // com.mbridge.msdk.video.signal.a.b, com.mbridge.msdk.video.signal.b
    public final void reportUrls(Object obj, String str) {
        super.reportUrls(obj, str);
        MBridgeBTContainer mBridgeBTContainer = this.f16497b;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.reportUrls(obj, str);
        } else {
            com.mbridge.msdk.video.bt.a.c.a().b(obj, str);
        }
    }
}
