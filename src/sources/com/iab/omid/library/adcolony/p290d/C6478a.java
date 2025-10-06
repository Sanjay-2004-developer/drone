package com.iab.omid.library.adcolony.p290d;

import android.os.Build;
import com.amazon.device.ads.DtbDeviceData;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.adcolony.d.a */
/* loaded from: classes3.dex */
public final class C6478a {
    /* renamed from: a */
    public static String m18855a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* renamed from: b */
    public static String m18856b() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* renamed from: c */
    public static String m18857c() {
        return "Android";
    }

    /* renamed from: d */
    public static JSONObject m18858d() {
        JSONObject jSONObject = new JSONObject();
        C6479b.m18866a(jSONObject, "deviceType", m18855a());
        C6479b.m18866a(jSONObject, DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY, m18856b());
        C6479b.m18866a(jSONObject, "os", m18857c());
        return jSONObject;
    }
}
