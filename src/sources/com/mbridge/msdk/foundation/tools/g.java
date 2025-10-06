package com.mbridge.msdk.foundation.tools;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.b;
import org.json.JSONObject;

/* compiled from: DomainSameDiTool.java */
/* loaded from: classes3.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static volatile String f14250a = null;

    /* renamed from: b, reason: collision with root package name */
    private static String f14251b = null;

    /* renamed from: c, reason: collision with root package name */
    private static String f14252c = "";

    /* renamed from: d, reason: collision with root package name */
    private static String f14253d = "";

    /* renamed from: e, reason: collision with root package name */
    private static boolean f14254e = false;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f14255f = false;

    /* renamed from: g, reason: collision with root package name */
    private static int f14256g;

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            Class<?> cls = Class.forName("com.mbridge.msdk.mbsignalcommon.webEnvCheck.WebEnvCheckEntry");
            cls.getMethod("check", Context.class).invoke(cls.newInstance(), context);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static String a() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.g()) {
            return TextUtils.isEmpty(f14250a) ? "" : f14250a;
        }
        if (TextUtils.isEmpty(f14250a)) {
            w.z();
            if (!f14255f) {
                b(com.mbridge.msdk.foundation.controller.b.d().g());
                f14255f = true;
            }
            return TextUtils.isEmpty(f14250a) ? "" : f14250a;
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.h()) {
            return f14250a;
        }
        return f14256g == 0 ? f14250a : "";
    }

    public static int b() {
        return f14256g;
    }

    public static void a(int i2) {
        f14256g = i2;
    }

    public static void a(String str) {
        f14251b = u.a(str);
        f14250a = str;
    }

    public static String c() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.g()) {
            return TextUtils.isEmpty(f14251b) ? "" : f14251b;
        }
        if (TextUtils.isEmpty(f14251b)) {
            if (!f14255f) {
                b(com.mbridge.msdk.foundation.controller.b.d().g());
                f14255f = true;
            }
            return "";
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.h()) {
            return f14251b;
        }
        return f14256g == 0 ? f14251b : "";
    }

    public static void b(final Context context) {
        new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.g.1
            @Override // java.lang.Runnable
            public final void run() {
                if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_DEVICE_ID) && com.mbridge.msdk.foundation.controller.authoritycontroller.a.g()) {
                    int i2 = 1;
                    try {
                        Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient");
                        AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                        g.a(advertisingIdInfo.getId());
                        int unused = g.f14256g = advertisingIdInfo.isLimitAdTrackingEnabled() ? 1 : 0;
                        g.a(context, advertisingIdInfo.getId(), g.f14256g);
                    } catch (Exception e2) {
                        aa.c("DomainSameDiTool", e2.getMessage());
                        try {
                            b.a a2 = new b().a(context);
                            g.a(a2.a());
                            if (!a2.b()) {
                                i2 = 0;
                            }
                            int unused2 = g.f14256g = i2;
                            g.a(context, a2.a(), g.f14256g);
                        } catch (Exception e3) {
                            aa.c("DomainSameDiTool", e3.getMessage());
                        }
                    } catch (Throwable th) {
                        aa.d("DomainSameDiTool", th.getMessage());
                    }
                }
            }
        }).start();
    }

    public static String d() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (f14254e) {
            return f14252c;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                ContentResolver contentResolver = com.mbridge.msdk.foundation.controller.b.d().g().getContentResolver();
                int i2 = Settings.Secure.getInt(contentResolver, "limit_ad_tracking");
                String string = Settings.Secure.getString(contentResolver, "advertising_id");
                jSONObject.put("status", i2);
                jSONObject.put("amazonId", string);
                String jSONObject2 = jSONObject.toString();
                if (!TextUtils.isEmpty(jSONObject2)) {
                    f14253d = jSONObject2;
                    f14252c = u.a(jSONObject2);
                }
            } catch (Settings.SettingNotFoundException e2) {
                aa.d("DomainSameDiTool", e2.getMessage());
            }
        } catch (Throwable th) {
            aa.d("DomainSameDiTool", th.getMessage());
        }
        f14254e = true;
        return f14252c;
    }

    public static String e() {
        if (TextUtils.isEmpty(f14253d) && !f14254e) {
            d();
        }
        return f14253d;
    }

    static /* synthetic */ void a(Context context, String str, int i2) {
        try {
            if (ak.b(str)) {
                ai.a(context, MBridgeConstans.SP_GA_ID, str);
            }
            ai.a(context, MBridgeConstans.SP_GA_ID_LIMIT, Integer.valueOf(i2));
        } catch (Exception e2) {
            aa.d("DomainSameDiTool", e2.getMessage());
        }
    }
}
