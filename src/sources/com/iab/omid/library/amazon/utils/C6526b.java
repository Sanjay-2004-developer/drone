package com.iab.omid.library.amazon.utils;

import android.os.Build;
import com.amazon.device.ads.DtbDeviceData;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.amazon.utils.b */
/* loaded from: classes3.dex */
public final class C6526b {
    /* renamed from: a */
    public static String m19108a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* renamed from: b */
    public static String m19109b() {
        return "Android";
    }

    /* renamed from: c */
    public static String m19110c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* renamed from: d */
    public static JSONObject m19111d() {
        JSONObject jSONObject = new JSONObject();
        C6527c.m19120a(jSONObject, "deviceType", m19108a());
        C6527c.m19120a(jSONObject, DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY, m19110c());
        C6527c.m19120a(jSONObject, "os", m19109b());
        return jSONObject;
    }
}
