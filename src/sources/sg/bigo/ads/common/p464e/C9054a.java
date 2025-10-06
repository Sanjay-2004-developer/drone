package sg.bigo.ads.common.p464e;

import android.content.Context;
import sg.bigo.ads.common.C9022a;

/* renamed from: sg.bigo.ads.common.e.a */
/* loaded from: classes4.dex */
final class C9054a {
    /* renamed from: a */
    public static C9022a m30431a(Context context) {
        try {
            Object invoke = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient").getMethod("getAdvertisingIdInfo", Context.class).invoke(null, context);
            Boolean bool = (Boolean) invoke.getClass().getMethod("isLimitAdTrackingEnabled", new Class[0]).invoke(invoke, new Object[0]);
            String str = (String) invoke.getClass().getMethod("getId", new Class[0]).invoke(invoke, new Object[0]);
            if (str != null && bool != null) {
                return new C9022a(str, bool.booleanValue());
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
