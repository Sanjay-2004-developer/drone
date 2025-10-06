package com.iab.omid.library.ironsrc.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.ironsrc.adsession.DeviceCategory;

/* renamed from: com.iab.omid.library.ironsrc.utils.a */
/* loaded from: classes3.dex */
public final class C6717a {

    /* renamed from: a */
    private static UiModeManager f14240a;

    /* renamed from: a */
    public static DeviceCategory m19924a() {
        int currentModeType = f14240a.getCurrentModeType();
        return currentModeType != 1 ? currentModeType != 4 ? DeviceCategory.OTHER : DeviceCategory.CTV : DeviceCategory.MOBILE;
    }

    /* renamed from: a */
    public static void m19925a(Context context) {
        if (context != null) {
            f14240a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
