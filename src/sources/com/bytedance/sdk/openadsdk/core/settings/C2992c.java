package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2539w;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

/* compiled from: AppSetIdAndScope.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.settings.c */
/* loaded from: classes2.dex */
public class C2992c {

    /* renamed from: a */
    private static volatile String f11882a = "";

    /* renamed from: b */
    private static volatile String f11883b = "";

    /* renamed from: c */
    private static String f11884c;

    /* renamed from: d */
    private static int f11885d;

    /* renamed from: a */
    public static void m16816a() {
        if (C2539w.m13561a("androidx.appcompat.app.AppCompatActivity") != null) {
            try {
                Context m16723a = C2985o.m16723a();
                Class.forName("com.google.android.gms.appset.AppSet");
                AppSet.getClient(m16723a).getAppSetIdInfo().addOnSuccessListener(new OnSuccessListener<AppSetIdInfo>() { // from class: com.bytedance.sdk.openadsdk.core.settings.AppSetIdAndScope$1
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public void onSuccess(AppSetIdInfo appSetIdInfo) {
                        String unused = C2992c.f11882a = Integer.toString(appSetIdInfo.getScope());
                        String unused2 = C2992c.f11883b = appSetIdInfo.getId();
                        int unused3 = C2992c.f11885d = 1;
                    }
                });
                return;
            } catch (Throwable unused) {
                C2528l.m13477b("AppSetIdAndScope", "if you want to use appSetId, you must add 'com.google.android.gms:play-services-appset:x.x.x' into your build.gradle ");
                f11885d = 2;
                return;
            }
        }
        f11885d = 2;
    }

    /* renamed from: b */
    public static String m16817b() {
        if (f11885d != 0) {
            return f11882a;
        }
        m16816a();
        return f11882a;
    }

    /* renamed from: c */
    public static String m16819c() {
        if (f11885d != 0) {
            return f11883b;
        }
        m16816a();
        return f11883b;
    }

    /* renamed from: d */
    public static String m16820d() {
        if (TextUtils.isEmpty(f11884c)) {
            f11884c = C2985o.m16723a().getPackageManager().getInstallerPackageName(C3164ac.m18304e());
        }
        if (f11884c == null) {
            f11884c = "";
        }
        return f11884c;
    }
}
