package com.applovin.impl.sdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.preference.PreferenceManager;
import com.amazon.device.ads.DTBMetricsConfiguration;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1776b;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p103c.C1710c;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.p103c.C1712e;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.network.C7167b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.utils.i */
/* loaded from: classes.dex */
public class C1800i {
    private static final int[] aVH = {7, 4, 2, 1, 11};
    private static final int[] aVI = {5, 6, 12, 10, 3, 9, 8, 14};
    private static final int[] aVJ = {15, 13};
    private static final int[] aVK = {20};

    /* renamed from: c */
    public static String m9690c(String str, C1760n c1760n) {
        return m9681a((String) c1760n.m9165a(C1709b.aLw), str, c1760n);
    }

    /* renamed from: d */
    public static String m9691d(String str, C1760n c1760n) {
        return m9681a((String) c1760n.m9165a(C1709b.aLx), str, c1760n);
    }

    /* renamed from: F */
    public static Map<String, String> m9675F(C1760n c1760n) {
        HashMap hashMap = new HashMap();
        String str = (String) c1760n.m9165a(C1709b.aKo);
        if (StringUtils.isValidString(str)) {
            hashMap.put("device_token", str);
        } else if (!((Boolean) c1760n.m9165a(C1709b.aPL)).booleanValue()) {
            hashMap.put("api_key", c1760n.getSdkKey());
        }
        if (c1760n.m9112BV() != null) {
            hashMap.putAll(AbstractC1812u.m9971s(c1760n.m9112BV().m9461De()));
        } else {
            hashMap.putAll(AbstractC1812u.m9971s(c1760n.m9110BS().m9444De()));
        }
        return hashMap;
    }

    /* renamed from: a */
    public static void m9682a(JSONObject jSONObject, boolean z, C1760n c1760n) {
        c1760n.m9145Ch().m9023a(jSONObject, z);
    }

    /* renamed from: b */
    public static void m9688b(int i2, C1760n c1760n) {
        if (i2 == 401) {
            C1820x.m10024H("AppLovinSdk", "SDK key \"" + c1760n.getSdkKey() + "\" is rejected by AppLovin. Please make sure the SDK key is correct.");
            return;
        }
        if (i2 == 418) {
            c1760n.m9107BP().m8716a((C1709b<?>) C1709b.aKk, (Object) true);
            c1760n.m9107BP().m8710JF();
        } else if (i2 >= 400 && i2 < 500) {
            if (((Boolean) c1760n.m9165a(C1709b.aKm)).booleanValue()) {
                c1760n.m9126Bx();
            }
        } else if (i2 == -1 && ((Boolean) c1760n.m9165a(C1709b.aKm)).booleanValue()) {
            c1760n.m9126Bx();
        }
    }

    /* renamed from: a */
    public static String m9681a(String str, String str2, C1760n c1760n) {
        if (str == null || str.length() < 4) {
            throw new IllegalArgumentException("Invalid domain specified");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("No endpoint specified");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        return str + str2;
    }

    /* renamed from: i */
    public static void m9692i(JSONObject jSONObject, C1760n c1760n) {
        String string = JsonUtils.getString(jSONObject, "persisted_data", null);
        if (StringUtils.isValidString(string)) {
            c1760n.m9169a((C1711d<C1711d<String>>) C1711d.aRM, (C1711d<String>) string);
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10034g("ConnectionUtils", "Updated persisted data");
            }
        }
    }

    /* renamed from: j */
    public static void m9693j(JSONObject jSONObject, C1760n c1760n) {
        if (jSONObject == null) {
            throw new IllegalArgumentException("No response specified");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        try {
            if (jSONObject.has(C7043g.f15803f)) {
                C1710c m9107BP = c1760n.m9107BP();
                if (jSONObject.isNull(C7043g.f15803f)) {
                    return;
                }
                m9107BP.m8713M(jSONObject.getJSONObject(C7043g.f15803f));
                m9107BP.m8710JF();
            }
        } catch (JSONException e2) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10032c("ConnectionUtils", "Unable to parse settings out of API response", e2);
            }
        }
    }

    /* renamed from: k */
    public static void m9694k(JSONObject jSONObject, C1760n c1760n) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "filesystem_values", (JSONObject) null);
        if (jSONObject2 != null) {
            SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(C1760n.getApplicationContext()).edit();
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object object = JsonUtils.getObject(jSONObject2, next, null);
                if (object != null) {
                    C1712e.m8726a(next, object, (SharedPreferences) null, edit);
                }
            }
            edit.apply();
        }
    }

    /* renamed from: a */
    public static byte[] m9684a(InputStream inputStream, C1760n c1760n) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[((Integer) c1760n.m9165a(C1709b.aNT)).intValue()];
        while (true) {
            int read = inputStream.read(bArr);
            if (read > 0) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* renamed from: G */
    public static String m9676G(C1760n c1760n) {
        NetworkInfo m9686ab = m9686ab(C1760n.getApplicationContext());
        if (m9686ab == null) {
            return "unknown";
        }
        int type = m9686ab.getType();
        int subtype = m9686ab.getSubtype();
        return type == 1 ? C7167b.f17126b : type == 0 ? m9683a(subtype, aVH) ? "2g" : m9683a(subtype, aVI) ? C7167b.f17125a : m9683a(subtype, aVJ) ? "4g" : m9683a(subtype, aVK) ? "5g" : DTBMetricsConfiguration.APSMETRICS_LEVEL2_KEY : "unknown";
    }

    /* renamed from: H */
    public static int m9677H(C1760n c1760n) {
        NetworkInfo m9686ab = m9686ab(C1760n.getApplicationContext());
        if (m9686ab != null) {
            int type = m9686ab.getType();
            int subtype = m9686ab.getSubtype();
            if (type == 1) {
                return 2;
            }
            if (type == 0) {
                if (m9683a(subtype, aVH)) {
                    return 4;
                }
                if (m9683a(subtype, aVI)) {
                    return 5;
                }
                if (m9683a(subtype, aVJ)) {
                    return 6;
                }
                return m9683a(subtype, aVK) ? 7 : 3;
            }
        }
        return 0;
    }

    /* renamed from: aa */
    public static boolean m9685aa(Context context) {
        if (context.getSystemService("connectivity") == null) {
            return true;
        }
        NetworkInfo m9686ab = m9686ab(context);
        if (m9686ab != null) {
            return m9686ab.isConnected();
        }
        return false;
    }

    /* renamed from: ab */
    private static NetworkInfo m9686ab(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            return connectivityManager.getActiveNetworkInfo();
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m9683a(int i2, int[] iArr) {
        for (int i3 : iArr) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static String m9687b(C1760n c1760n) {
        return m9681a((String) c1760n.m9165a(C1709b.aLu), ((Boolean) c1760n.m9165a(C1709b.aOa)).booleanValue() ? "5.0/ad" : "4.0/ad", c1760n);
    }

    /* renamed from: c */
    public static String m9689c(C1760n c1760n) {
        return m9681a((String) c1760n.m9165a(C1709b.aLv), ((Boolean) c1760n.m9165a(C1709b.aOa)).booleanValue() ? "5.0/ad" : "4.0/ad", c1760n);
    }

    /* renamed from: I */
    public static String m9678I(C1760n c1760n) {
        return m9681a((String) c1760n.m9165a(C1709b.aLu), "4.0/ad", c1760n);
    }

    /* renamed from: J */
    public static String m9679J(C1760n c1760n) {
        return m9681a((String) c1760n.m9165a(C1709b.aLv), "4.0/ad", c1760n);
    }

    /* renamed from: K */
    public static Long m9680K(C1760n c1760n) {
        C1776b.c m9215HK = c1760n.m9108BQ().m9215HK();
        if (m9215HK == null) {
            return null;
        }
        double m9955cb = AbstractC1812u.m9955cb(m9215HK.m9225HO());
        double m9947bY = AbstractC1812u.m9947bY(m9215HK.m9226HP());
        if (m9947bY == 0.0d) {
            return null;
        }
        return Long.valueOf((long) (m9955cb / m9947bY));
    }
}
