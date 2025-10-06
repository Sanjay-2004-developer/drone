package com.bytedance.sdk.openadsdk.api.factory;

import android.util.Log;

/* loaded from: classes2.dex */
public class SDKTypeConfig {

    /* renamed from: a */
    private static ISDKTypeFactory f9243a;

    public static ISDKTypeFactory getSdkTypeFactory() {
        Log.i("SDKTypeConfig", "getSdkTypeFactory: ");
        return f9243a;
    }

    public static void setSdkTypeFactory(ISDKTypeFactory iSDKTypeFactory) {
        Log.i("SDKTypeConfig", "setSdkTypeFactory: ");
        f9243a = iSDKTypeFactory;
    }
}
