package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;

/* compiled from: LanguageUtils.java */
/* renamed from: com.bytedance.sdk.component.utils.i */
/* loaded from: classes2.dex */
public class C2525i {

    /* renamed from: a */
    private static Context f8715a;

    /* renamed from: a */
    public static void m13461a(Context context, String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        try {
            f8715a = context.createConfigurationContext(m13462b(context, str, str2));
        } catch (Throwable th) {
            C2528l.m13485d(th.getMessage());
        }
        C2535s.m13524a(f8715a);
    }

    /* renamed from: b */
    private static Configuration m13462b(Context context, String str, String str2) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(new Locale(str, str2));
        return configuration;
    }
}
