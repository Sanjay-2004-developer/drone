package com.mbridge.msdk.foundation.tools;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.tools.C7727b;
import org.json.JSONObject;

/* compiled from: DomainSameDiTool.java */
/* renamed from: com.mbridge.msdk.foundation.tools.g */
/* loaded from: classes3.dex */
public class C7732g {

    /* renamed from: a */
    private static volatile String f21164a = null;

    /* renamed from: b */
    private static String f21165b = null;

    /* renamed from: c */
    private static String f21166c = "";

    /* renamed from: d */
    private static String f21167d = "";

    /* renamed from: e */
    private static boolean f21168e = false;

    /* renamed from: f */
    private static boolean f21169f = false;

    /* renamed from: g */
    private static int f21170g;

    /* renamed from: a */
    public static void m26350a(Context context) {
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

    /* renamed from: a */
    public static String m26348a() {
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (!C7534a.m25199g()) {
            return TextUtils.isEmpty(f21164a) ? "" : f21164a;
        }
        if (TextUtils.isEmpty(f21164a)) {
            C7748w.m26472z();
            if (!f21169f) {
                m26355b(C7535b.m25216d().m25238g());
                f21169f = true;
            }
            return TextUtils.isEmpty(f21164a) ? "" : f21164a;
        }
        if (C7534a.m25200h()) {
            return f21164a;
        }
        return f21170g == 0 ? f21164a : "";
    }

    /* renamed from: b */
    public static int m26353b() {
        return f21170g;
    }

    /* renamed from: a */
    public static void m26349a(int i2) {
        f21170g = i2;
    }

    /* renamed from: a */
    public static void m26352a(String str) {
        f21165b = C7746u.m26414a(str);
        f21164a = str;
    }

    /* renamed from: c */
    public static String m26356c() {
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (!C7534a.m25199g()) {
            return TextUtils.isEmpty(f21165b) ? "" : f21165b;
        }
        if (TextUtils.isEmpty(f21165b)) {
            if (!f21169f) {
                m26355b(C7535b.m25216d().m25238g());
                f21169f = true;
            }
            return "";
        }
        if (C7534a.m25200h()) {
            return f21165b;
        }
        return f21170g == 0 ? f21165b : "";
    }

    /* renamed from: b */
    public static void m26355b(final Context context) {
        new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.g.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_DEVICE_ID) && C7534a.m25199g()) {
                    int i2 = 1;
                    try {
                        Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient");
                        AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                        C7732g.m26352a(advertisingIdInfo.getId());
                        int unused = C7732g.f21170g = advertisingIdInfo.isLimitAdTrackingEnabled() ? 1 : 0;
                        C7732g.m26351a(context, advertisingIdInfo.getId(), C7732g.f21170g);
                    } catch (Exception e2) {
                        C7712aa.m26197c("DomainSameDiTool", e2.getMessage());
                        try {
                            C7727b.a m26338a = new C7727b().m26338a(context);
                            C7732g.m26352a(m26338a.m26339a());
                            if (!m26338a.m26340b()) {
                                i2 = 0;
                            }
                            int unused2 = C7732g.f21170g = i2;
                            C7732g.m26351a(context, m26338a.m26339a(), C7732g.f21170g);
                        } catch (Exception e3) {
                            C7712aa.m26197c("DomainSameDiTool", e3.getMessage());
                        }
                    } catch (Throwable th) {
                        C7712aa.m26198d("DomainSameDiTool", th.getMessage());
                    }
                }
            }
        }).start();
    }

    /* renamed from: d */
    public static String m26357d() {
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (f21168e) {
            return f21166c;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                ContentResolver contentResolver = C7535b.m25216d().m25238g().getContentResolver();
                int i2 = Settings.Secure.getInt(contentResolver, "limit_ad_tracking");
                String string = Settings.Secure.getString(contentResolver, "advertising_id");
                jSONObject.put("status", i2);
                jSONObject.put("amazonId", string);
                String jSONObject2 = jSONObject.toString();
                if (!TextUtils.isEmpty(jSONObject2)) {
                    f21167d = jSONObject2;
                    f21166c = C7746u.m26414a(jSONObject2);
                }
            } catch (Settings.SettingNotFoundException e2) {
                C7712aa.m26198d("DomainSameDiTool", e2.getMessage());
            }
        } catch (Throwable th) {
            C7712aa.m26198d("DomainSameDiTool", th.getMessage());
        }
        f21168e = true;
        return f21166c;
    }

    /* renamed from: e */
    public static String m26358e() {
        if (TextUtils.isEmpty(f21167d) && !f21168e) {
            m26357d();
        }
        return f21167d;
    }

    /* renamed from: a */
    static /* synthetic */ void m26351a(Context context, String str, int i2) {
        try {
            if (C7722ak.m26318b(str)) {
                C7720ai.m26315a(context, MBridgeConstans.SP_GA_ID, str);
            }
            C7720ai.m26315a(context, MBridgeConstans.SP_GA_ID_LIMIT, Integer.valueOf(i2));
        } catch (Exception e2) {
            C7712aa.m26198d("DomainSameDiTool", e2.getMessage());
        }
    }
}
