package com.bytedance.sdk.openadsdk.p221b.p222a;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C2924j;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e;
import com.bytedance.sdk.openadsdk.p221b.C2686a;
import com.bytedance.sdk.openadsdk.p221b.C2728f;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3182q;
import com.bytedance.sdk.openadsdk.utils.C3185t;
import com.bytedance.sdk.openadsdk.utils.C3186u;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.com.bytedance.overseas.sdk.p281b.C3196a;
import com.ironsource.environment.C6905n;
import com.ironsource.environment.globaldata.C6894a;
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
/* renamed from: com.bytedance.sdk.openadsdk.b.a.c */
/* loaded from: classes2.dex */
public class C2689c {

    /* renamed from: a */
    private long f9458a;

    /* renamed from: b */
    private int f9459b;

    /* renamed from: d */
    private final boolean f9461d = m14158b();

    /* renamed from: c */
    private final Context f9460c = C2985o.m16723a();

    /* renamed from: e */
    private final String f9462e = m14160d();

    /* renamed from: a */
    private String m14155a(int i2) {
        return i2 != 120 ? i2 != 160 ? i2 != 240 ? i2 != 320 ? i2 != 480 ? i2 != 640 ? "mdpi" : "xxxhdpi" : "xxhdpi" : "xhdpi" : "hdpi" : "mdpi" : "ldpi";
    }

    /* renamed from: a */
    public String m14162a(List<C2686a> list) {
        return C3164ac.m18305e((list.size() <= 0 || list.get(0) == null || list.get(0).mo14118c() == null) ? "" : list.get(0).mo14118c().optString("app_log_url"));
    }

    /* renamed from: a */
    private void m14157a(C2686a c2686a, boolean z) {
        String optString;
        if (c2686a == null) {
            return;
        }
        try {
            if (z) {
                optString = c2686a.mo14118c().optJSONObject("params").optString("log_extra", "");
            } else {
                optString = c2686a.mo14118c().optString("log_extra", "");
            }
            long m16204a = AbstractC2944q.m16204a(optString);
            int m16213d = AbstractC2944q.m16213d(optString);
            if (m16204a == 0) {
                m16204a = this.f9458a;
            }
            this.f9458a = m16204a;
            if (m16213d == 0) {
                m16213d = this.f9459b;
            }
            this.f9459b = m16213d;
        } catch (Exception e2) {
            C2528l.m13487d("AdLogParamsGenerate", "getInfoFromLogExtra exception", e2.getMessage());
        }
    }

    /* renamed from: a */
    public JSONObject m14165a(List<C2686a> list, long j2, JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            m14157a(list.get(0), z);
            jSONObject2.put("header", jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator<C2686a> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m14117a(z));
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

    /* renamed from: a */
    public List<C2686a> m14163a(List<C2686a> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (C2686a c2686a : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject mo14118c = c2686a.mo14118c();
                jSONObject.putOpt(NotificationCompat.CATEGORY_EVENT, mo14118c.optString("label"));
                long optLong = mo14118c.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", Long.valueOf(optLong));
                jSONObject.putOpt("datetime", C2728f.f9660c.format(new Date(optLong)));
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> keys = mo14118c.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!TextUtils.equals(next, "label")) {
                        jSONObject2.putOpt(next, mo14118c.opt(next));
                    }
                }
                if (z) {
                    jSONObject2.putOpt("_ad_staging_flag", 3);
                }
                jSONObject.putOpt("params", jSONObject2);
                arrayList.add(new C2728f(c2686a.f9402a, jSONObject));
            } catch (Exception e2) {
                C2528l.m13490e("AdLogParamsGenerate", e2.getMessage());
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public List<C2686a> m14166b(List<C2686a> list) {
        ArrayList arrayList = new ArrayList();
        for (C2686a c2686a : list) {
            try {
                JSONObject mo14118c = c2686a.mo14118c();
                mo14118c.putOpt("_ad_staging_flag", 1);
                arrayList.add(new C2686a(c2686a.f9402a, mo14118c));
            } catch (Exception e2) {
                C2528l.m13490e("AdLogParamsGenerate", e2.getMessage());
            }
        }
        return arrayList;
    }

    @JProtect
    /* renamed from: a */
    public JSONObject m14164a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C6894a.f14633R, C3164ac.m18295c());
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("app_version", C3164ac.m18312g());
            jSONObject.put("sim_op", m14156a(this.f9460c));
            jSONObject.put(C6905n.f14884y, this.f9461d ? 1 : 0);
            jSONObject.put("timezone", m14159c());
            jSONObject.put("access", C3182q.m18450a(this.f9460c));
            jSONObject.put("os", "Android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_type", this.f9462e);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, Locale.getDefault().getLanguage());
            jSONObject.put("resolution", C3165ad.m18387d(this.f9460c) + "x" + C3165ad.m18382c(this.f9460c));
            jSONObject.put("display_density", m14155a(C3165ad.m18394g(this.f9460c)));
            jSONObject.put("density_dpi", C3165ad.m18394g(this.f9460c));
            jSONObject.put("aid", "1371");
            jSONObject.put("device_id", C2924j.m15949a(this.f9460c));
            jSONObject.put("rom", m14161e());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("ut", this.f9459b);
            jSONObject.put("uid", this.f9458a);
            jSONObject.put("google_aid", C3196a.m18517a().m18519b());
            jSONObject.put("locale_language", DeviceUtils.m18205c());
            jSONObject.put("screen_bright", Math.ceil(DeviceUtils.m18206d() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", DeviceUtils.m18196a() ? 0 : 1);
            InterfaceC2994e m16727d = C2985o.m16727d();
            jSONObject.put("force_language", C2535s.m13523a(this.f9460c, "tt_choose_language"));
            if (m16727d.mo16833A("mnc")) {
                jSONObject.put("mnc", C3186u.m18484c());
            }
            if (m16727d.mo16833A("mcc")) {
                jSONObject.put("mcc", C3186u.m18483b());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    private String m14156a(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return telephonyManager == null ? "" : telephonyManager.getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    private boolean m14158b() {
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

    /* renamed from: c */
    private int m14159c() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    /* renamed from: d */
    private String m14160d() {
        return DeviceUtils.m18202b(this.f9460c) ? "tv" : DeviceUtils.m18197a(this.f9460c) ? "android_pad" : DtbConstants.NATIVE_OS_NAME;
    }

    @JProtect
    /* renamed from: e */
    private String m14161e() {
        StringBuilder sb = new StringBuilder();
        try {
            if (C3185t.m18462e()) {
                sb.append("MIUI-");
            } else if (C3185t.m18457b()) {
                sb.append("FLYME-");
            } else {
                String m18471n = C3185t.m18471n();
                if (C3185t.m18455a(m18471n)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(m18471n)) {
                    sb.append(m18471n);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }
}
