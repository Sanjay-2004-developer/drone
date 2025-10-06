package com.iab.omid.library.bigosg.p298e;

import android.os.Build;
import com.amazon.device.ads.DtbDeviceData;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bigosg.e.a */
/* loaded from: classes3.dex */
public final class C6627a {
    /* renamed from: a */
    public static JSONObject m19507a() {
        JSONObject jSONObject = new JSONObject();
        C6628b.m19513a(jSONObject, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        C6628b.m19513a(jSONObject, DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY, Integer.toString(Build.VERSION.SDK_INT));
        C6628b.m19513a(jSONObject, "os", "Android");
        return jSONObject;
    }
}
