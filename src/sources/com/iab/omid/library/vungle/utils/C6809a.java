package com.iab.omid.library.vungle.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.vungle.adsession.DeviceCategory;

/* renamed from: com.iab.omid.library.vungle.utils.a */
/* loaded from: classes3.dex */
public final class C6809a {

    /* renamed from: a */
    private static UiModeManager f14493a;

    /* renamed from: a */
    public static DeviceCategory m20394a() {
        UiModeManager uiModeManager = f14493a;
        if (uiModeManager == null) {
            return DeviceCategory.OTHER;
        }
        int currentModeType = uiModeManager.getCurrentModeType();
        return currentModeType != 1 ? currentModeType != 4 ? DeviceCategory.OTHER : DeviceCategory.CTV : DeviceCategory.MOBILE;
    }

    /* renamed from: a */
    public static void m20395a(Context context) {
        if (context != null) {
            f14493a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
