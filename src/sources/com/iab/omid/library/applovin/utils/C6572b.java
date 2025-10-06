package com.iab.omid.library.applovin.utils;

import android.os.Build;
import com.amazon.device.ads.DtbDeviceData;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.utils.b */
/* loaded from: classes3.dex */
public final class C6572b {
    /* renamed from: a */
    public static String m19342a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* renamed from: b */
    public static String m19343b() {
        return "Android";
    }

    /* renamed from: c */
    public static String m19344c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* renamed from: d */
    public static JSONObject m19345d() {
        JSONObject jSONObject = new JSONObject();
        C6573c.m19354a(jSONObject, "deviceType", m19342a());
        C6573c.m19354a(jSONObject, DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY, m19344c());
        C6573c.m19354a(jSONObject, "os", m19343b());
        return jSONObject;
    }
}
