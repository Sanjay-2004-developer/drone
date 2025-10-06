package com.iab.omid.library.applovin.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.applovin.adsession.DeviceCategory;

/* renamed from: com.iab.omid.library.applovin.utils.a */
/* loaded from: classes3.dex */
public final class C6571a {

    /* renamed from: a */
    private static UiModeManager f13810a;

    /* renamed from: a */
    public static DeviceCategory m19340a() {
        UiModeManager uiModeManager = f13810a;
        if (uiModeManager == null) {
            return DeviceCategory.OTHER;
        }
        int currentModeType = uiModeManager.getCurrentModeType();
        return currentModeType != 1 ? currentModeType != 4 ? DeviceCategory.OTHER : DeviceCategory.CTV : DeviceCategory.MOBILE;
    }

    /* renamed from: a */
    public static void m19341a(Context context) {
        if (context != null) {
            f13810a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
