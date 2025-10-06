package com.iab.omid.library.mmadbridge.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.mmadbridge.adsession.DeviceCategory;

/* renamed from: com.iab.omid.library.mmadbridge.utils.a */
/* loaded from: classes3.dex */
public final class C6763a {

    /* renamed from: a */
    private static UiModeManager f14365a;

    /* renamed from: a */
    public static DeviceCategory m20159a() {
        int currentModeType = f14365a.getCurrentModeType();
        return currentModeType != 1 ? currentModeType != 4 ? DeviceCategory.OTHER : DeviceCategory.CTV : DeviceCategory.MOBILE;
    }

    /* renamed from: a */
    public static void m20160a(Context context) {
        if (context != null) {
            f14365a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
