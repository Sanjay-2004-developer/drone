package com.bytedance.sdk.openadsdk.b.a;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.u;
import com.ironsource.environment.n;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: AdLogParamsGenerate.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private long f4633a;

    /* renamed from: b, reason: collision with root package name */
    private int f4634b;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f4636d = b();

    /* renamed from: c, reason: collision with root package name */
    private final Context f4635c = o.a();

    /* renamed from: e, reason: collision with root package name */
    private final String f4637e = d();

    private String a(int i2) {
        return i2 != 120 ? i2 != 160 ? i2 != 240 ? i2 != 320 ? i2 != 480 ? i2 != 640 ? "mdpi" : "xxxhdpi" : "xxhdpi" : "xhdpi" : "hdpi" : "mdpi" : "ldpi";
    }

    public String a(List<com.bytedance.sdk.openadsdk.b.a> list) {
        return ac.e((list.size() <= 0 || list.get(0) == null || list.get(0).c() == null) ? "" : list.get(0).c().optString("app_log_url"));
    }

    private void a(com.bytedance.sdk.openadsdk.b.a aVar, boolean z) {
        String optString;
        if (aVar == null) {
            return;
        }
        try {
            if (z) {
                optString = aVar.c().optJSONObject("params").optString("log_extra", "");
            } else {
                optString = aVar.c().optString("log_extra", "");
            }
            long a2 = q.a(optString);
            int d2 = q.d(optString);
            if (a2 == 0) {
                a2 = this.f4633a;
            }
            this.f4633a = a2;
            if (d2 == 0) {
                d2 = this.f4634b;
            }
            this.f4634b = d2;
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.l.d("AdLogParamsGenerate", "getInfoFromLogExtra exception", e2.getMessage());
        }
    }

    public JSONObject a(List<com.bytedance.sdk.openadsdk.b.a> list, long j2, JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            a(list.get(0), z);
            jSONObject2.put("header", jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.sdk.openadsdk.b.a> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().a(z));
            }
            if (z) {
                jSONObject2.put("event_v3", jSONArray);
                jSONObject2.put("magic_tag", "ss_app_log");
            } else {
                jSONObject2.put(NotificationCompat.CATEGORY_EVENT, jSONArray);
            }
            jSONObject2.put("_gen_time", j2);
            jSONObject2.put("local_time", j2 / 1000);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public List<com.bytedance.sdk.openadsdk.b.a> a(List<com.bytedance.sdk.openadsdk.b.a> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.b.a aVar : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject c2 = aVar.c();
                jSONObject.putOpt(NotificationCompat.CATEGORY_EVENT, c2.optString("label"));
                long optLong = c2.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", Long.valueOf(optLong));
                jSONObject.putOpt("datetime", com.bytedance.sdk.openadsdk.b.f.f4835c.format(new Date(optLong)));
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> keys = c2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!TextUtils.equals(next, "label")) {
                        jSONObject2.putOpt(next, c2.opt(next));
                    }
                }
                if (z) {
                    jSONObject2.putOpt("_ad_staging_flag", 3);
                }
                jSONObject.putOpt("params", jSONObject2);
                arrayList.add(new com.bytedance.sdk.openadsdk.b.f(aVar.f4581a, jSONObject));
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.l.e("AdLogParamsGenerate", e2.getMessage());
            }
        }
        return arrayList;
    }

    public List<com.bytedance.sdk.openadsdk.b.a> b(List<com.bytedance.sdk.openadsdk.b.a> list) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.b.a aVar : list) {
            try {
                JSONObject c2 = aVar.c();
                c2.putOpt("_ad_staging_flag", 1);
                arrayList.add(new com.bytedance.sdk.openadsdk.b.a(aVar.f4581a, c2));
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.l.e("AdLogParamsGenerate", e2.getMessage());
            }
        }
        return arrayList;
    }

    @JProtect
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(com.ironsource.environment.globaldata.a.R, ac.c());
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("app_version", ac.g());
            jSONObject.put("sim_op", a(this.f4635c));
            jSONObject.put(n.y, this.f4636d ? 1 : 0);
            jSONObject.put("timezone", c());
            jSONObject.put("access", com.bytedance.sdk.openadsdk.utils.q.a(this.f4635c));
            jSONObject.put("os", "Android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_type", this.f4637e);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, Locale.getDefault().getLanguage());
            jSONObject.put("resolution", ad.d(this.f4635c) + "x" + ad.c(this.f4635c));
            jSONObject.put("display_density", a(ad.g(this.f4635c)));
            jSONObject.put("density_dpi", ad.g(this.f4635c));
            jSONObject.put("aid", "1371");
            jSONObject.put("device_id", com.bytedance.sdk.openadsdk.core.j.a(this.f4635c));
            jSONObject.put("rom", e());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("ut", this.f4634b);
            jSONObject.put("uid", this.f4633a);
            jSONObject.put("google_aid", com.com.bytedance.overseas.sdk.b.a.a().b());
            jSONObject.put("locale_language", DeviceUtils.c());
            jSONObject.put("screen_bright", Math.ceil(DeviceUtils.d() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", DeviceUtils.a() ? 0 : 1);
            com.bytedance.sdk.openadsdk.core.settings.e d2 = o.d();
            jSONObject.put("force_language", s.a(this.f4635c, "tt_choose_language"));
            if (d2.A("mnc")) {
                jSONObject.put("mnc", u.c());
            }
            if (d2.A("mcc")) {
                jSONObject.put("mcc", u.b());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private String a(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return telephonyManager == null ? "" : telephonyManager.getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    private boolean b() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private int c() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    private String d() {
        return DeviceUtils.b(this.f4635c) ? "tv" : DeviceUtils.a(this.f4635c) ? "android_pad" : DtbConstants.NATIVE_OS_NAME;
    }

    @JProtect
    private String e() {
        StringBuilder sb = new StringBuilder();
        try {
            if (t.e()) {
                sb.append("MIUI-");
            } else if (t.b()) {
                sb.append("FLYME-");
            } else {
                String n2 = t.n();
                if (t.a(n2)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(n2)) {
                    sb.append(n2);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }
}
