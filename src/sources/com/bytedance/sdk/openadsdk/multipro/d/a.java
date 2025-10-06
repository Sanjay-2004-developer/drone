package com.bytedance.sdk.openadsdk.multipro.d;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.g;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.o;
import java.util.HashSet;

/* compiled from: SPMultiHelper.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static HashSet<String> f7604a = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.multipro.d.a.1
        {
            add("did");
            add("app_id");
            add("global_coppa");
            add("tt_gdpr");
            add("global_ccpa");
            add("keywords");
            add("extra_data");
            add(com.ironsource.environment.globaldata.a.v0);
            add("sdk_app_sha1");
            add("uuid");
            add("android_system_ua");
            add("sdk_local_web_ua");
            add("sdk_local_rom_info");
        }
    };

    public static boolean a() {
        if (o.a() != null) {
            return true;
        }
        l.d("The context of SPHelper is null, please initialize sdk in main process");
        return false;
    }

    private static g b() {
        try {
            if (a()) {
                return com.bytedance.sdk.openadsdk.multipro.a.a.a(o.a());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Context c() {
        return o.a();
    }

    private static String d() {
        return com.bytedance.sdk.openadsdk.multipro.d.f7603b + "/t_sp/";
    }

    private static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return "?sp_file_name=" + str;
    }

    public static synchronized void a(String str, String str2, Boolean bool) {
        synchronized (a.class) {
            if (a()) {
                if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
                    b.a(c(), str, str2, bool);
                    return;
                }
                g b2 = b();
                if (b2 != null) {
                    Uri parse = Uri.parse(d() + "boolean/" + str2 + b(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", bool);
                    b2.a(parse, contentValues, null, null);
                }
            }
        }
    }

    public static synchronized void a(String str, String str2, String str3) {
        synchronized (a.class) {
            if (a()) {
                if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
                    b.a(c(), str, str2, str3);
                    return;
                }
                g b2 = b();
                if (b2 != null) {
                    Uri parse = Uri.parse(d() + "string/" + str2 + b(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", str3);
                    b2.a(parse, contentValues, null, null);
                }
            }
        }
    }

    public static synchronized void a(String str, String str2, Integer num) {
        synchronized (a.class) {
            if (a()) {
                if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
                    b.a(c(), str, str2, num);
                    return;
                }
                g b2 = b();
                if (b2 != null) {
                    Uri parse = Uri.parse(d() + "int/" + str2 + b(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", num);
                    b2.a(parse, contentValues, null, null);
                }
            }
        }
    }

    public static synchronized void a(String str, String str2, Long l2) {
        synchronized (a.class) {
            if (a()) {
                if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
                    b.a(c(), str, str2, l2);
                    return;
                }
                g b2 = b();
                if (b2 != null) {
                    Uri parse = Uri.parse(d() + "long/" + str2 + b(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", l2);
                    b2.a(parse, contentValues, null, null);
                }
            }
        }
    }

    public static synchronized void a(String str, String str2, Float f2) {
        synchronized (a.class) {
            if (a()) {
                if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
                    b.a(c(), str, str2, f2);
                    return;
                }
                g b2 = b();
                if (b2 != null) {
                    Uri parse = Uri.parse(d() + "float/" + str2 + b(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", f2);
                    b2.a(parse, contentValues, null, null);
                }
            }
        }
    }

    public static String b(String str, String str2, String str3) {
        if (!a()) {
            return str3;
        }
        if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return a(c(), str, str2, str3);
        }
        g b2 = b();
        if (b2 != null) {
            String a2 = b2.a(Uri.parse(d() + "string/" + str2 + b(str)));
            if (a2 != null && !a2.equals("null")) {
                return a2;
            }
        }
        return str3;
    }

    protected static String a(Context context, String str, String str2, String str3) {
        String a2 = a(str, str2);
        if (h.e(a2)) {
            return com.bytedance.sdk.component.b.a(context, a2).a(str2, str3);
        }
        SharedPreferences a3 = b.a(context, a2);
        return a3 == null ? str3 : a3.getString(str2, str3);
    }

    public static String a(String str, String str2) {
        return f7604a.contains(str2) ? "pag_sp_bad_par" : str;
    }

    public static int a(String str, String str2, int i2) {
        if (!a()) {
            return i2;
        }
        if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return a(c(), str, str2, i2);
        }
        g b2 = b();
        if (b2 != null) {
            String a2 = b2.a(Uri.parse(d() + "int/" + str2 + b(str)));
            if (a2 != null && !a2.equals("null")) {
                return Integer.parseInt(a2);
            }
        }
        return i2;
    }

    protected static int a(Context context, String str, String str2, int i2) {
        String a2 = a(str, str2);
        if (h.e(a2)) {
            return com.bytedance.sdk.component.b.a(context, a2).a(str2, i2);
        }
        SharedPreferences a3 = b.a(context, a2);
        return a3 == null ? i2 : a3.getInt(str2, i2);
    }

    protected static float a(Context context, String str, String str2, float f2) {
        String a2 = a(str, str2);
        if (h.e(a2)) {
            return com.bytedance.sdk.component.b.a(context, a2).a(str2, f2);
        }
        SharedPreferences a3 = b.a(context, a2);
        return a3 == null ? f2 : a3.getFloat(str2, f2);
    }

    public static boolean a(String str, String str2, boolean z) {
        if (!a()) {
            return z;
        }
        if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return a(c(), str, str2, z);
        }
        g b2 = b();
        if (b2 != null) {
            String a2 = b2.a(Uri.parse(d() + "boolean/" + str2 + b(str)));
            if (a2 != null && !a2.equals("null")) {
                return Boolean.parseBoolean(a2);
            }
        }
        return z;
    }

    protected static boolean a(Context context, String str, String str2, boolean z) {
        String a2 = a(str, str2);
        if (h.e(a2)) {
            return com.bytedance.sdk.component.b.a(context, a2).a(str2, z);
        }
        SharedPreferences a3 = b.a(context, a2);
        return a3 == null ? z : a3.getBoolean(str2, z);
    }

    public static long a(String str, String str2, long j2) {
        if (!a()) {
            return j2;
        }
        if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return a(c(), str, str2, j2);
        }
        g b2 = b();
        if (b2 != null) {
            String a2 = b2.a(Uri.parse(d() + "long/" + str2 + b(str)));
            if (a2 != null && !a2.equals("null")) {
                return Long.parseLong(a2);
            }
        }
        return j2;
    }

    protected static long a(Context context, String str, String str2, long j2) {
        String a2 = a(str, str2);
        if (h.e(a2)) {
            return com.bytedance.sdk.component.b.a(context, a2).a(str2, j2);
        }
        SharedPreferences a3 = b.a(context, a2);
        return a3 == null ? j2 : a3.getLong(str2, j2);
    }

    public static void b(String str, String str2) {
        if (a()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
                    b.b(c(), str, str2);
                    return;
                }
                g b2 = b();
                if (b2 != null) {
                    b2.a(Uri.parse(d() + "long/" + str2 + b(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(String str) {
        if (a()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
                    b.b(c(), str);
                    return;
                }
                g b2 = b();
                if (b2 != null) {
                    b2.a(Uri.parse(d() + "clean" + b(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
