package sg.bigo.ads.common.a;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static String f18327a = "";

    /* renamed from: b, reason: collision with root package name */
    private static boolean f18328b = true;

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f18327a) || !f18328b) {
            return f18327a;
        }
        try {
            Class<?> cls = Class.forName("com.appsflyer.AppsFlyerLib");
            Object invoke = cls.getMethod("getAppsFlyerUID", Context.class).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), context);
            if (invoke instanceof String) {
                f18327a = (String) invoke;
            }
        } catch (Exception unused) {
            f18328b = false;
        }
        return f18327a;
    }
}
