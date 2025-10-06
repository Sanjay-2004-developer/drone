package com.unad.sdk;

import android.content.Context;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.system.C8164a;

/* compiled from: MintergralManagerHolder.java */
/* renamed from: com.unad.sdk.f */
/* loaded from: classes4.dex */
public class C8707f {

    /* renamed from: a */
    private static boolean f24990a = false;

    /* renamed from: a */
    protected static synchronized boolean m29216a(Context context) {
        synchronized (C8707f.class) {
            if (f24990a) {
                return true;
            }
            if (context == null) {
                return false;
            }
            try {
                AdInfo adInfo = C8701a.f24967b;
                if (adInfo != null && adInfo.getMintegral() != null && C8701a.f24967b.getMintegral().length() > 0 && C8701a.f24967b.getMintegral().contains("#")) {
                    String str = C8701a.f24967b.getMintegral().split("#")[0];
                    String str2 = C8701a.f24967b.getMintegral().split("#")[1];
                    C8164a mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
                    mBridgeSDK.init(mBridgeSDK.getMBConfigurationMap(str, str2), context);
                    f24990a = true;
                }
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
    }
}
