package com.unad.sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import com.unad.sdk.util.IPSharedPreferencesUtil;
import java.util.UUID;

/* compiled from: AppInfoUtils.java */
/* loaded from: classes4.dex */
public class c {
    protected static String a(Context context) {
        IPSharedPreferencesUtil iPSharedPreferencesUtil = new IPSharedPreferencesUtil(context);
        String b2 = iPSharedPreferencesUtil.b(IPSharedPreferencesUtil.f17378c, "");
        if (!"".equals(b2)) {
            return b2;
        }
        String uuid = UUID.randomUUID().toString();
        iPSharedPreferencesUtil.a(IPSharedPreferencesUtil.f17378c, uuid);
        return uuid;
    }

    protected static String b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return "";
        }
    }
}
