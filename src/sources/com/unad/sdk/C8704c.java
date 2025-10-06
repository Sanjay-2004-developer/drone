package com.unad.sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import com.unad.sdk.util.IPSharedPreferencesUtil;
import java.util.UUID;

/* compiled from: AppInfoUtils.java */
/* renamed from: com.unad.sdk.c */
/* loaded from: classes4.dex */
public class C8704c {
    /* renamed from: a */
    protected static String m29212a(Context context) {
        IPSharedPreferencesUtil iPSharedPreferencesUtil = new IPSharedPreferencesUtil(context);
        String m29227b = iPSharedPreferencesUtil.m29227b(IPSharedPreferencesUtil.f25003c, "");
        if (!"".equals(m29227b)) {
            return m29227b;
        }
        String uuid = UUID.randomUUID().toString();
        iPSharedPreferencesUtil.m29226a(IPSharedPreferencesUtil.f25003c, uuid);
        return uuid;
    }

    /* renamed from: b */
    protected static String m29213b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return "";
        }
    }
}
