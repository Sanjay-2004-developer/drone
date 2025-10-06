package com.ironsource.sdk.service;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.ironsource.environment.C6889c;
import com.ironsource.environment.C6903l;
import com.ironsource.environment.C6905n;
import com.ironsource.network.C7167b;
import com.ironsource.network.C7168c;
import com.ironsource.sdk.utils.C7291a;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.services.C7300a;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.service.b */
/* loaded from: classes3.dex */
public class C7286b {

    /* renamed from: a */
    private static final String f18558a = "b";

    /* renamed from: a */
    public static JSONObject m23753a(Context context) {
        SDKUtils.loadGoogleAdvertiserInfo(context);
        String advertiserId = SDKUtils.getAdvertiserId();
        String limitAdTracking = SDKUtils.getLimitAdTracking();
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(advertiserId)) {
                Logger.m23808i(f18558a, "add AID");
                jSONObject.put(C6905n.f14852n0, SDKUtils.encodeString(advertiserId));
            }
            if (!TextUtils.isEmpty(limitAdTracking)) {
                Logger.m23808i(f18558a, "add LAT");
                jSONObject.put("isLimitAdTrackingEnabled", Boolean.parseBoolean(limitAdTracking));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: a */
    private static void m23754a(Context context, JSONObject jSONObject) {
        try {
            if (m23757a("airplaneMode")) {
                jSONObject.put(SDKUtils.encodeString("airplaneMode"), C7300a.m23882F(context));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private static void m23755a(JSONObject jSONObject) {
        try {
            m23756a(jSONObject, "displaySizeWidth", String.valueOf(C7300a.m23934q()));
            m23756a(jSONObject, "displaySizeHeight", String.valueOf(C7300a.m23932p()));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private static void m23756a(JSONObject jSONObject, String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            jSONObject.put(str, SDKUtils.encodeString(str2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private static boolean m23757a(String str) {
        return SDKUtils.getControllerConfigAsJSONObject().optBoolean(str);
    }

    /* renamed from: b */
    public static JSONObject m23758b(Context context) {
        JSONObject jSONObject = new JSONObject();
        m23755a(jSONObject);
        m23764d(context, jSONObject);
        m23763c(jSONObject);
        m23759b(context, jSONObject);
        m23767g(context, jSONObject);
        m23765e(context, jSONObject);
        m23760b(jSONObject);
        m23766f(context, jSONObject);
        m23762c(context, jSONObject);
        m23754a(context, jSONObject);
        m23768h(context, jSONObject);
        return jSONObject;
    }

    /* renamed from: b */
    private static void m23759b(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString("batteryLevel"), C7300a.m23917h(context));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    private static void m23760b(JSONObject jSONObject) {
        try {
            if (m23757a("sdCardAvailable")) {
                jSONObject.put(SDKUtils.encodeString("sdCardAvailable"), C7300a.m23937r());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: c */
    public static JSONObject m23761c(Context context) {
        C7291a m23815b = C7291a.m23815b(context);
        JSONObject jSONObject = new JSONObject();
        try {
            String m23821d = m23815b.m23821d();
            if (m23821d != null) {
                jSONObject.put(SDKUtils.encodeString("deviceOEM"), SDKUtils.encodeString(m23821d));
            }
            String m23820c = m23815b.m23820c();
            if (m23820c != null) {
                jSONObject.put(SDKUtils.encodeString("deviceModel"), SDKUtils.encodeString(m23820c));
            }
            String m23822e = m23815b.m23822e();
            if (m23822e != null) {
                jSONObject.put(SDKUtils.encodeString("deviceOs"), SDKUtils.encodeString(m23822e));
            }
            String m23823f = m23815b.m23823f();
            if (m23823f != null) {
                jSONObject.put(SDKUtils.encodeString("deviceOSVersion"), m23823f.replaceAll("[^0-9/.]", ""));
            }
            String m23823f2 = m23815b.m23823f();
            if (m23823f2 != null) {
                jSONObject.put(SDKUtils.encodeString("deviceOSVersionFull"), SDKUtils.encodeString(m23823f2));
            }
            jSONObject.put(SDKUtils.encodeString("deviceApiLevel"), String.valueOf(m23815b.m23818a()));
            jSONObject.put(SDKUtils.encodeString("SDKVersion"), SDKUtils.encodeString(SDKUtils.getSDKVersion()));
            if (m23815b.m23819b() != null && m23815b.m23819b().length() > 0) {
                jSONObject.put(SDKUtils.encodeString("mobileCarrier"), SDKUtils.encodeString(m23815b.m23819b()));
            }
            String language = context.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put(SDKUtils.encodeString("deviceLanguage"), SDKUtils.encodeString(language.toUpperCase()));
            }
            if (m23757a("totalDeviceRAM")) {
                jSONObject.put(SDKUtils.encodeString("totalDeviceRAM"), SDKUtils.encodeString(String.valueOf(C7300a.m23880D(context))));
            }
            String m20540g = C6889c.m20540g(context);
            if (!TextUtils.isEmpty(m20540g)) {
                jSONObject.put(SDKUtils.encodeString("bundleId"), SDKUtils.encodeString(m20540g));
            }
            String valueOf = String.valueOf(C7300a.m23914g());
            if (!TextUtils.isEmpty(valueOf)) {
                jSONObject.put(SDKUtils.encodeString("deviceScreenScale"), SDKUtils.encodeString(valueOf));
            }
            String valueOf2 = String.valueOf(C7300a.m23939s());
            if (!TextUtils.isEmpty(valueOf2)) {
                jSONObject.put(SDKUtils.encodeString("unLocked"), SDKUtils.encodeString(valueOf2));
            }
            jSONObject.put(SDKUtils.encodeString("gpi"), C6903l.m20614d(context));
            jSONObject.put("mcc", C7167b.m22842b(context));
            jSONObject.put("mnc", C7167b.m22843c(context));
            jSONObject.put(SDKUtils.encodeString("phoneType"), C7167b.m22845e(context));
            jSONObject.put(SDKUtils.encodeString("simOperator"), SDKUtils.encodeString(C7167b.m22846f(context)));
            jSONObject.put(SDKUtils.encodeString("lastUpdateTime"), C6889c.m20539f(context));
            jSONObject.put(SDKUtils.encodeString("firstInstallTime"), C6889c.m20536d(context));
            jSONObject.put(SDKUtils.encodeString("appVersion"), SDKUtils.encodeString(C6889c.m20532b(context)));
            jSONObject.put(SDKUtils.encodeString("stid"), C6903l.m20613c(context));
            String m20538e = C6889c.m20538e(context);
            if (!TextUtils.isEmpty(m20538e)) {
                jSONObject.put(SDKUtils.encodeString("installerPackageName"), SDKUtils.encodeString(m20538e));
            }
            jSONObject.put("localTime", SDKUtils.encodeString(String.valueOf(C7300a.m23918i())));
            jSONObject.put("timezoneOffset", SDKUtils.encodeString(String.valueOf(C7300a.m23928n())));
            String m23945y = C7300a.m23945y(context);
            if (!TextUtils.isEmpty(m23945y)) {
                jSONObject.put("icc", m23945y);
            }
            String m23927m = C7300a.m23927m();
            if (!TextUtils.isEmpty(m23927m)) {
                jSONObject.put("tz", SDKUtils.encodeString(m23927m));
            }
            jSONObject.put("uxt", IronSourceStorageUtils.isUxt());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: c */
    private static void m23762c(Context context, JSONObject jSONObject) {
        try {
            if (m23757a("chargingType")) {
                jSONObject.put(SDKUtils.encodeString("chargingType"), C7300a.m23893a(context));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: c */
    private static void m23763c(JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString("diskFreeSize"), SDKUtils.encodeString(String.valueOf(C7300a.m23910e())));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    private static void m23764d(Context context, JSONObject jSONObject) {
        try {
            String m22853b = C7168c.m22853b(context);
            if (!TextUtils.isEmpty(m22853b) && !m22853b.equals("none")) {
                jSONObject.put(SDKUtils.encodeString("connectionType"), SDKUtils.encodeString(m22853b));
            }
            if (Build.VERSION.SDK_INT >= 23) {
                jSONObject.put(SDKUtils.encodeString("hasVPN"), C7168c.m22856d(context));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: e */
    private static void m23765e(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString("deviceVolume"), C7291a.m23815b(context).m23817a(context));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: f */
    private static void m23766f(Context context, JSONObject jSONObject) {
        try {
            if (m23757a("isCharging")) {
                jSONObject.put(SDKUtils.encodeString("isCharging"), C7300a.m23883G(context));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: g */
    private static void m23767g(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString("lpm"), C7300a.m23885I(context));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: h */
    private static void m23768h(Context context, JSONObject jSONObject) {
        try {
            if (m23757a("stayOnWhenPluggedIn")) {
                jSONObject.put(SDKUtils.encodeString("stayOnWhenPluggedIn"), C7300a.m23887K(context));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
