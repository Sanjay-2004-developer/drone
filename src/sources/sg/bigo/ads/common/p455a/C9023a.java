package sg.bigo.ads.common.p455a;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: sg.bigo.ads.common.a.a */
/* loaded from: classes4.dex */
public final class C9023a {

    /* renamed from: a */
    private static String f26099a = "";

    /* renamed from: b */
    private static boolean f26100b = true;

    /* renamed from: a */
    public static String m30244a(Context context) {
        if (!TextUtils.isEmpty(f26099a) || !f26100b) {
            return f26099a;
        }
        try {
            Class<?> cls = Class.forName("com.appsflyer.AppsFlyerLib");
            Object invoke = cls.getMethod("getAppsFlyerUID", Context.class).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), context);
            if (invoke instanceof String) {
                f26099a = (String) invoke;
            }
        } catch (Exception unused) {
            f26100b = false;
        }
        return f26099a;
    }
}
