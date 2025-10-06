package com.mbridge.msdk.out;

import com.mbridge.msdk.system.C8164a;

/* loaded from: classes3.dex */
public class MBridgeSDKFactory {
    private static volatile C8164a instance;

    private MBridgeSDKFactory() {
    }

    public static C8164a getMBridgeSDK() {
        if (instance == null) {
            synchronized (MBridgeSDKFactory.class) {
                if (instance == null) {
                    instance = new C8164a();
                }
            }
        }
        return instance;
    }
}
