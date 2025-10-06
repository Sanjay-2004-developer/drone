package com.iab.omid.library.amazon.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.amazon.adsession.DeviceCategory;

/* renamed from: com.iab.omid.library.amazon.utils.a */
/* loaded from: classes3.dex */
public final class C6525a {

    /* renamed from: a */
    private static UiModeManager f13682a;

    /* renamed from: a */
    public static DeviceCategory m19106a() {
        int currentModeType = f13682a.getCurrentModeType();
        return currentModeType != 1 ? currentModeType != 4 ? DeviceCategory.OTHER : DeviceCategory.CTV : DeviceCategory.MOBILE;
    }

    /* renamed from: a */
    public static void m19107a(Context context) {
        if (context != null) {
            f13682a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
