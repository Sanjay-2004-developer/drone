package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.res.Resources;
import com.amazon.device.ads.DtbConstants;

/* compiled from: DomainSameTool.java */
/* renamed from: com.mbridge.msdk.foundation.tools.j */
/* loaded from: classes3.dex */
public class C7735j {

    /* renamed from: a */
    private static String f21173a = "DomainSameTool";

    /* renamed from: a */
    public static boolean m26360a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            Resources resources = context.getResources();
            return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", DtbConstants.NATIVE_OS_NAME)) > 0;
        } catch (Throwable th) {
            C7712aa.m26196b(f21173a, th.getMessage(), th);
            return false;
        }
    }
}
