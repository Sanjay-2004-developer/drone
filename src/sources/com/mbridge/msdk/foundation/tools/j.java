package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.res.Resources;
import com.amazon.device.ads.DtbConstants;

/* compiled from: DomainSameTool.java */
/* loaded from: classes3.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private static String f14259a = "DomainSameTool";

    public static boolean a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            Resources resources = context.getResources();
            return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", DtbConstants.NATIVE_OS_NAME)) > 0;
        } catch (Throwable th) {
            aa.b(f14259a, th.getMessage(), th);
            return false;
        }
    }
}
