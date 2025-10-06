package com.iab.omid.library.bytedance2.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.bytedance2.adsession.DeviceCategory;

/* renamed from: com.iab.omid.library.bytedance2.utils.a */
/* loaded from: classes3.dex */
public final class C6671a {

    /* renamed from: a */
    private static UiModeManager f14115a;

    /* renamed from: a */
    public static DeviceCategory m19689a() {
        int currentModeType = f14115a.getCurrentModeType();
        return currentModeType != 1 ? currentModeType != 4 ? DeviceCategory.OTHER : DeviceCategory.CTV : DeviceCategory.MOBILE;
    }

    /* renamed from: a */
    public static void m19690a(Context context) {
        if (context != null) {
            f14115a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
