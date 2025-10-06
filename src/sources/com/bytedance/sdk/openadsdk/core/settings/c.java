package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.w;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

/* compiled from: AppSetIdAndScope.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static volatile String f6752a = "";

    /* renamed from: b, reason: collision with root package name */
    private static volatile String f6753b = "";

    /* renamed from: c, reason: collision with root package name */
    private static String f6754c;

    /* renamed from: d, reason: collision with root package name */
    private static int f6755d;

    public static void a() {
        if (w.a("androidx.appcompat.app.AppCompatActivity") != null) {
            try {
                Context a2 = com.bytedance.sdk.openadsdk.core.o.a();
                Class.forName("com.google.android.gms.appset.AppSet");
                AppSet.getClient(a2).getAppSetIdInfo().addOnSuccessListener(new OnSuccessListener<AppSetIdInfo>() { // from class: com.bytedance.sdk.openadsdk.core.settings.AppSetIdAndScope$1
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public void onSuccess(AppSetIdInfo appSetIdInfo) {
                        String unused = c.f6752a = Integer.toString(appSetIdInfo.getScope());
                        String unused2 = c.f6753b = appSetIdInfo.getId();
                        int unused3 = c.f6755d = 1;
                    }
                });
                return;
            } catch (Throwable unused) {
                com.bytedance.sdk.component.utils.l.b("AppSetIdAndScope", "if you want to use appSetId, you must add 'com.google.android.gms:play-services-appset:x.x.x' into your build.gradle ");
                f6755d = 2;
                return;
            }
        }
        f6755d = 2;
    }

    public static String b() {
        if (f6755d != 0) {
            return f6752a;
        }
        a();
        return f6752a;
    }

    public static String c() {
        if (f6755d != 0) {
            return f6753b;
        }
        a();
        return f6753b;
    }

    public static String d() {
        if (TextUtils.isEmpty(f6754c)) {
            f6754c = com.bytedance.sdk.openadsdk.core.o.a().getPackageManager().getInstallerPackageName(ac.e());
        }
        if (f6754c == null) {
            f6754c = "";
        }
        return f6754c;
    }
}
