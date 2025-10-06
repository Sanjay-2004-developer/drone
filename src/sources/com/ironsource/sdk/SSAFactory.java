package com.ironsource.sdk;

import android.app.Activity;
import android.content.Context;
import com.ironsource.sdk.agent.C7193b;

@Deprecated
/* loaded from: classes3.dex */
public class SSAFactory {
    public static InterfaceC7259g getPublisherInstance(Activity activity) throws Exception {
        return C7193b.m22987b((Context) activity);
    }

    public static InterfaceC7259g getPublisherTestInstance(Activity activity, int i2) throws Exception {
        return C7193b.m22980a(activity, i2);
    }
}
