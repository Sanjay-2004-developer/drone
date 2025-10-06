package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.res.Resources;

/* compiled from: ResourceUtil.java */
/* loaded from: classes3.dex */
public final class t {
    public static Resources a(Context context) {
        if (context != null) {
            try {
                return context.getResources();
            } catch (Exception e2) {
                aa.d("ResourceUtil", "Resource error:" + e2.getMessage());
            }
        }
        return null;
    }

    public static int a(Context context, String str, String str2) {
        String str3 = "";
        try {
            try {
                str3 = com.mbridge.msdk.foundation.controller.b.d().b();
            } catch (Exception unused) {
                aa.d("ResourceUtil", "MBSDKContext.getInstance() is null resName:" + str);
            }
            if (ak.a(str3) && context != null) {
                str3 = context.getPackageName();
            }
            if (ak.a(str3) || context == null) {
                return -1;
            }
            return context.getResources().getIdentifier(str, str2, str3);
        } catch (Exception unused2) {
            aa.d("ResourceUtil", "Resource not found resName:" + str);
            return -1;
        }
    }
}
