package com.applovin.impl.sdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.preference.PreferenceManager;
import com.amazon.device.ads.DTBMetricsConfiguration;
import com.applovin.impl.sdk.network.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class i {
    private static final int[] aVH = {7, 4, 2, 1, 11};
    private static final int[] aVI = {5, 6, 12, 10, 3, 9, 8, 14};
    private static final int[] aVJ = {15, 13};
    private static final int[] aVK = {20};

    public static String c(String str, com.applovin.impl.sdk.n nVar) {
        return a((String) nVar.a(com.applovin.impl.sdk.c.b.aLw), str, nVar);
    }

    public static String d(String str, com.applovin.impl.sdk.n nVar) {
        return a((String) nVar.a(com.applovin.impl.sdk.c.b.aLx), str, nVar);
    }

    public static Map<String, String> F(com.applovin.impl.sdk.n nVar) {
        HashMap hashMap = new HashMap();
        String str = (String) nVar.a(com.applovin.impl.sdk.c.b.aKo);
        if (StringUtils.isValidString(str)) {
            hashMap.put("device_token", str);
        } else if (!((Boolean) nVar.a(com.applovin.impl.sdk.c.b.aPL)).booleanValue()) {
            hashMap.put("api_key", nVar.getSdkKey());
        }
        if (nVar.BV() != null) {
            hashMap.putAll(u.s(nVar.BV().De()));
        } else {
            hashMap.putAll(u.s(nVar.BS().De()));
        }
        return hashMap;
    }

    public static void a(JSONObject jSONObject, boolean z, com.applovin.impl.sdk.n nVar) {
        nVar.Ch().a(jSONObject, z);
    }

    public static void b(int i2, com.applovin.impl.sdk.n nVar) {
        if (i2 == 401) {
            com.applovin.impl.sdk.x.H("AppLovinSdk", "SDK key \"" + nVar.getSdkKey() + "\" is rejected by AppLovin. Please make sure the SDK key is correct.");
            return;
        }
        if (i2 == 418) {
            nVar.BP().a((com.applovin.impl.sdk.c.b<?>) com.applovin.impl.sdk.c.b.aKk, (Object) true);
            nVar.BP().JF();
        } else if (i2 >= 400 && i2 < 500) {
            if (((Boolean) nVar.a(com.applovin.impl.sdk.c.b.aKm)).booleanValue()) {
                nVar.Bx();
            }
        } else if (i2 == -1 && ((Boolean) nVar.a(com.applovin.impl.sdk.c.b.aKm)).booleanValue()) {
            nVar.Bx();
        }
    }

    public static String a(String str, String str2, com.applovin.impl.sdk.n nVar) {
        if (str == null || str.length() < 4) {
            throw new IllegalArgumentException("Invalid domain specified");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("No endpoint specified");
        }
        if (nVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        return str + str2;
    }

    public static void i(JSONObject jSONObject, com.applovin.impl.sdk.n nVar) {
        String string = JsonUtils.getString(jSONObject, "persisted_data", null);
        if (StringUtils.isValidString(string)) {
            nVar.a((com.applovin.impl.sdk.c.d<com.applovin.impl.sdk.c.d<String>>) com.applovin.impl.sdk.c.d.aRM, (com.applovin.impl.sdk.c.d<String>) string);
            nVar.BN();
            if (com.applovin.impl.sdk.x.Fn()) {
                nVar.BN().g("ConnectionUtils", "Updated persisted data");
            }
        }
    }

    public static void j(JSONObject jSONObject, com.applovin.impl.sdk.n nVar) {
        if (jSONObject == null) {
            throw new IllegalArgumentException("No response specified");
        }
        if (nVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        try {
            if (jSONObject.has(com.ironsource.mediationsdk.g.f9773f)) {
                com.applovin.impl.sdk.c.c BP = nVar.BP();
                if (jSONObject.isNull(com.ironsource.mediationsdk.g.f9773f)) {
                    return;
                }
                BP.M(jSONObject.getJSONObject(com.ironsource.mediationsdk.g.f9773f));
                BP.JF();
            }
        } catch (JSONException e2) {
            nVar.BN();
            if (com.applovin.impl.sdk.x.Fn()) {
                nVar.BN().c("ConnectionUtils", "Unable to parse settings out of API response", e2);
            }
        }
    }

    public static void k(JSONObject jSONObject, com.applovin.impl.sdk.n nVar) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "filesystem_values", (JSONObject) null);
        if (jSONObject2 != null) {
            SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(com.applovin.impl.sdk.n.getApplicationContext()).edit();
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object object = JsonUtils.getObject(jSONObject2, next, null);
                if (object != null) {
                    com.applovin.impl.sdk.c.e.a(next, object, (SharedPreferences) null, edit);
                }
            }
            edit.apply();
        }
    }

    public static byte[] a(InputStream inputStream, com.applovin.impl.sdk.n nVar) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[((Integer) nVar.a(com.applovin.impl.sdk.c.b.aNT)).intValue()];
        while (true) {
            int read = inputStream.read(bArr);
            if (read > 0) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public static String G(com.applovin.impl.sdk.n nVar) {
        NetworkInfo ab = ab(com.applovin.impl.sdk.n.getApplicationContext());
        if (ab == null) {
            return "unknown";
        }
        int type = ab.getType();
        int subtype = ab.getSubtype();
        return type == 1 ? com.ironsource.network.b.f10810b : type == 0 ? a(subtype, aVH) ? "2g" : a(subtype, aVI) ? com.ironsource.network.b.f10809a : a(subtype, aVJ) ? "4g" : a(subtype, aVK) ? "5g" : DTBMetricsConfiguration.APSMETRICS_LEVEL2_KEY : "unknown";
    }

    public static int H(com.applovin.impl.sdk.n nVar) {
        NetworkInfo ab = ab(com.applovin.impl.sdk.n.getApplicationContext());
        if (ab != null) {
            int type = ab.getType();
            int subtype = ab.getSubtype();
            if (type == 1) {
                return 2;
            }
            if (type == 0) {
                if (a(subtype, aVH)) {
                    return 4;
                }
                if (a(subtype, aVI)) {
                    return 5;
                }
                if (a(subtype, aVJ)) {
                    return 6;
                }
                return a(subtype, aVK) ? 7 : 3;
            }
        }
        return 0;
    }

    public static boolean aa(Context context) {
        if (context.getSystemService("connectivity") == null) {
            return true;
        }
        NetworkInfo ab = ab(context);
        if (ab != null) {
            return ab.isConnected();
        }
        return false;
    }

    private static NetworkInfo ab(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            return connectivityManager.getActiveNetworkInfo();
        }
        return null;
    }

    private static boolean a(int i2, int[] iArr) {
        for (int i3 : iArr) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }

    public static String b(com.applovin.impl.sdk.n nVar) {
        return a((String) nVar.a(com.applovin.impl.sdk.c.b.aLu), ((Boolean) nVar.a(com.applovin.impl.sdk.c.b.aOa)).booleanValue() ? "5.0/ad" : "4.0/ad", nVar);
    }

    public static String c(com.applovin.impl.sdk.n nVar) {
        return a((String) nVar.a(com.applovin.impl.sdk.c.b.aLv), ((Boolean) nVar.a(com.applovin.impl.sdk.c.b.aOa)).booleanValue() ? "5.0/ad" : "4.0/ad", nVar);
    }

    public static String I(com.applovin.impl.sdk.n nVar) {
        return a((String) nVar.a(com.applovin.impl.sdk.c.b.aLu), "4.0/ad", nVar);
    }

    public static String J(com.applovin.impl.sdk.n nVar) {
        return a((String) nVar.a(com.applovin.impl.sdk.c.b.aLv), "4.0/ad", nVar);
    }

    public static Long K(com.applovin.impl.sdk.n nVar) {
        b.c HK = nVar.BQ().HK();
        if (HK == null) {
            return null;
        }
        double cb = u.cb(HK.HO());
        double bY = u.bY(HK.HP());
        if (bY == 0.0d) {
            return null;
        }
        return Long.valueOf((long) (cb / bY));
    }
}
