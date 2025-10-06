package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.res.Resources;
import com.mbridge.msdk.foundation.controller.C7535b;

/* compiled from: ResourceUtil.java */
/* renamed from: com.mbridge.msdk.foundation.tools.t */
/* loaded from: classes3.dex */
public final class C7745t {
    /* renamed from: a */
    public static Resources m26413a(Context context) {
        if (context != null) {
            try {
                return context.getResources();
            } catch (Exception e2) {
                C7712aa.m26198d("ResourceUtil", "Resource error:" + e2.getMessage());
            }
        }
        return null;
    }

    /* renamed from: a */
    public static int m26412a(Context context, String str, String str2) {
        String str3 = "";
        try {
            try {
                str3 = C7535b.m25216d().m25227b();
            } catch (Exception unused) {
                C7712aa.m26198d("ResourceUtil", "MBSDKContext.getInstance() is null resName:" + str);
            }
            if (C7722ak.m26317a(str3) && context != null) {
                str3 = context.getPackageName();
            }
            if (C7722ak.m26317a(str3) || context == null) {
                return -1;
            }
            return context.getResources().getIdentifier(str, str2, str3);
        } catch (Exception unused2) {
            C7712aa.m26198d("ResourceUtil", "Resource not found resName:" + str);
            return -1;
        }
    }
}
