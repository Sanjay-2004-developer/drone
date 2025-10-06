package com.iab.omid.library.mmadbridge.utils;

import android.os.Build;
import com.amazon.device.ads.DtbDeviceData;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.mmadbridge.utils.b */
/* loaded from: classes3.dex */
public final class C6764b {
    /* renamed from: a */
    public static String m20161a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* renamed from: b */
    public static String m20162b() {
        return "Android";
    }

    /* renamed from: c */
    public static String m20163c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* renamed from: d */
    public static JSONObject m20164d() {
        JSONObject jSONObject = new JSONObject();
        C6765c.m20173a(jSONObject, "deviceType", m20161a());
        C6765c.m20173a(jSONObject, DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY, m20163c());
        C6765c.m20173a(jSONObject, "os", m20162b());
        return jSONObject;
    }
}
