package com.unad.sdk;

import android.content.Context;
import com.mbridge.msdk.out.MBridgeSDKFactory;

/* compiled from: MintergralManagerHolder.java */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f17365a = false;

    protected static synchronized boolean a(Context context) {
        synchronized (f.class) {
            if (f17365a) {
                return true;
            }
            if (context == null) {
                return false;
            }
            try {
                AdInfo adInfo = a.f17343b;
                if (adInfo != null && adInfo.getMintegral() != null && a.f17343b.getMintegral().length() > 0 && a.f17343b.getMintegral().contains("#")) {
                    String str = a.f17343b.getMintegral().split("#")[0];
                    String str2 = a.f17343b.getMintegral().split("#")[1];
                    com.mbridge.msdk.system.a mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
                    mBridgeSDK.init(mBridgeSDK.getMBConfigurationMap(str, str2), context);
                    f17365a = true;
                }
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
    }
}
