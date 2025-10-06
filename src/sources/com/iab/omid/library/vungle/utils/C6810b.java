package com.iab.omid.library.vungle.utils;

import android.os.Build;
import com.amazon.device.ads.DtbDeviceData;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.utils.b */
/* loaded from: classes3.dex */
public final class C6810b {
    /* renamed from: a */
    public static String m20396a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* renamed from: b */
    public static String m20397b() {
        return "Android";
    }

    /* renamed from: c */
    public static String m20398c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* renamed from: d */
    public static JSONObject m20399d() {
        JSONObject jSONObject = new JSONObject();
        C6811c.m20408a(jSONObject, "deviceType", m20396a());
        C6811c.m20408a(jSONObject, DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY, m20398c());
        C6811c.m20408a(jSONObject, "os", m20397b());
        return jSONObject;
    }
}
