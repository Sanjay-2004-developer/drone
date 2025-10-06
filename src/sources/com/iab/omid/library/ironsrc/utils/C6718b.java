package com.iab.omid.library.ironsrc.utils;

import android.os.Build;
import com.amazon.device.ads.DtbDeviceData;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.ironsrc.utils.b */
/* loaded from: classes3.dex */
public final class C6718b {
    /* renamed from: a */
    public static String m19926a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* renamed from: b */
    public static String m19927b() {
        return "Android";
    }

    /* renamed from: c */
    public static String m19928c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* renamed from: d */
    public static JSONObject m19929d() {
        JSONObject jSONObject = new JSONObject();
        C6719c.m19938a(jSONObject, "deviceType", m19926a());
        C6719c.m19938a(jSONObject, DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY, m19928c());
        C6719c.m19938a(jSONObject, "os", m19927b());
        return jSONObject;
    }
}
