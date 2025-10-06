package com.iab.omid.library.bytedance2.utils;

import android.os.Build;
import com.amazon.device.ads.DtbDeviceData;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bytedance2.utils.b */
/* loaded from: classes3.dex */
public final class C6672b {
    /* renamed from: a */
    public static String m19691a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* renamed from: b */
    public static String m19692b() {
        return "Android";
    }

    /* renamed from: c */
    public static String m19693c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* renamed from: d */
    public static JSONObject m19694d() {
        JSONObject jSONObject = new JSONObject();
        C6673c.m19703a(jSONObject, "deviceType", m19691a());
        C6673c.m19703a(jSONObject, DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY, m19693c());
        C6673c.m19703a(jSONObject, "os", m19692b());
        return jSONObject;
    }
}
