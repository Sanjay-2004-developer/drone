package com.bytedance.sdk.openadsdk.multipro.p277d;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.C2312b;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2477g;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.C3140d;
import com.bytedance.sdk.openadsdk.multipro.p272a.C3118a;
import com.ironsource.environment.globaldata.C6894a;
import java.util.HashSet;

/* compiled from: SPMultiHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.d.a */
/* loaded from: classes2.dex */
public class C3141a {

    /* renamed from: a */
    public static HashSet<String> f12972a = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.multipro.d.a.1
        {
            add("did");
            add("app_id");
            add("global_coppa");
            add("tt_gdpr");
            add("global_ccpa");
            add("keywords");
            add("extra_data");
            add(C6894a.f14692v0);
            add("sdk_app_sha1");
            add("uuid");
            add("android_system_ua");
            add("sdk_local_web_ua");
            add("sdk_local_rom_info");
        }
    };

    /* renamed from: a */
    public static boolean m18107a() {
        if (C2985o.m16723a() != null) {
            return true;
        }
        C2528l.m13485d("The context of SPHelper is null, please initialize sdk in main process");
        return false;
    }

    /* renamed from: b */
    private static InterfaceC2477g m18110b() {
        try {
            if (m18107a()) {
                return C3118a.m18029a(C2985o.m16723a());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static Context m18114c() {
        return C2985o.m16723a();
    }

    /* renamed from: d */
    private static String m18115d() {
        return C3140d.f12971b + "/t_sp/";
    }

    /* renamed from: b */
    private static String m18111b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return "?sp_file_name=" + str;
    }

    /* renamed from: a */
    public static synchronized void m18102a(String str, String str2, Boolean bool) {
        synchronized (C3141a.class) {
            if (m18107a()) {
                if (!C3136b.m18071c()) {
                    C3142b.m18120a(m18114c(), str, str2, bool);
                    return;
                }
                InterfaceC2477g m18110b = m18110b();
                if (m18110b != null) {
                    Uri parse = Uri.parse(m18115d() + "boolean/" + str2 + m18111b(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", bool);
                    m18110b.mo13159a(parse, contentValues, null, null);
                }
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m18106a(String str, String str2, String str3) {
        synchronized (C3141a.class) {
            if (m18107a()) {
                if (!C3136b.m18071c()) {
                    C3142b.m18120a(m18114c(), str, str2, str3);
                    return;
                }
                InterfaceC2477g m18110b = m18110b();
                if (m18110b != null) {
                    Uri parse = Uri.parse(m18115d() + "string/" + str2 + m18111b(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", str3);
                    m18110b.mo13159a(parse, contentValues, null, null);
                }
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m18104a(String str, String str2, Integer num) {
        synchronized (C3141a.class) {
            if (m18107a()) {
                if (!C3136b.m18071c()) {
                    C3142b.m18120a(m18114c(), str, str2, num);
                    return;
                }
                InterfaceC2477g m18110b = m18110b();
                if (m18110b != null) {
                    Uri parse = Uri.parse(m18115d() + "int/" + str2 + m18111b(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", num);
                    m18110b.mo13159a(parse, contentValues, null, null);
                }
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m18105a(String str, String str2, Long l2) {
        synchronized (C3141a.class) {
            if (m18107a()) {
                if (!C3136b.m18071c()) {
                    C3142b.m18120a(m18114c(), str, str2, l2);
                    return;
                }
                InterfaceC2477g m18110b = m18110b();
                if (m18110b != null) {
                    Uri parse = Uri.parse(m18115d() + "long/" + str2 + m18111b(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", l2);
                    m18110b.mo13159a(parse, contentValues, null, null);
                }
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m18103a(String str, String str2, Float f2) {
        synchronized (C3141a.class) {
            if (m18107a()) {
                if (!C3136b.m18071c()) {
                    C3142b.m18120a(m18114c(), str, str2, f2);
                    return;
                }
                InterfaceC2477g m18110b = m18110b();
                if (m18110b != null) {
                    Uri parse = Uri.parse(m18115d() + "float/" + str2 + m18111b(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", f2);
                    m18110b.mo13159a(parse, contentValues, null, null);
                }
            }
        }
    }

    /* renamed from: b */
    public static String m18112b(String str, String str2, String str3) {
        if (!m18107a()) {
            return str3;
        }
        if (!C3136b.m18071c()) {
            return m18099a(m18114c(), str, str2, str3);
        }
        InterfaceC2477g m18110b = m18110b();
        if (m18110b != null) {
            String mo13161a = m18110b.mo13161a(Uri.parse(m18115d() + "string/" + str2 + m18111b(str)));
            if (mo13161a != null && !mo13161a.equals("null")) {
                return mo13161a;
            }
        }
        return str3;
    }

    /* renamed from: a */
    protected static String m18099a(Context context, String str, String str2, String str3) {
        String m18100a = m18100a(str, str2);
        if (C2922h.m15905e(m18100a)) {
            return C2312b.m12275a(context, m18100a).m12297a(str2, str3);
        }
        SharedPreferences m18116a = C3142b.m18116a(context, m18100a);
        return m18116a == null ? str3 : m18116a.getString(str2, str3);
    }

    /* renamed from: a */
    public static String m18100a(String str, String str2) {
        return f12972a.contains(str2) ? "pag_sp_bad_par" : str;
    }

    /* renamed from: a */
    public static int m18096a(String str, String str2, int i2) {
        if (!m18107a()) {
            return i2;
        }
        if (!C3136b.m18071c()) {
            return m18095a(m18114c(), str, str2, i2);
        }
        InterfaceC2477g m18110b = m18110b();
        if (m18110b != null) {
            String mo13161a = m18110b.mo13161a(Uri.parse(m18115d() + "int/" + str2 + m18111b(str)));
            if (mo13161a != null && !mo13161a.equals("null")) {
                return Integer.parseInt(mo13161a);
            }
        }
        return i2;
    }

    /* renamed from: a */
    protected static int m18095a(Context context, String str, String str2, int i2) {
        String m18100a = m18100a(str, str2);
        if (C2922h.m15905e(m18100a)) {
            return C2312b.m12275a(context, m18100a).m12295a(str2, i2);
        }
        SharedPreferences m18116a = C3142b.m18116a(context, m18100a);
        return m18116a == null ? i2 : m18116a.getInt(str2, i2);
    }

    /* renamed from: a */
    protected static float m18094a(Context context, String str, String str2, float f2) {
        String m18100a = m18100a(str, str2);
        if (C2922h.m15905e(m18100a)) {
            return C2312b.m12275a(context, m18100a).m12294a(str2, f2);
        }
        SharedPreferences m18116a = C3142b.m18116a(context, m18100a);
        return m18116a == null ? f2 : m18116a.getFloat(str2, f2);
    }

    /* renamed from: a */
    public static boolean m18109a(String str, String str2, boolean z) {
        if (!m18107a()) {
            return z;
        }
        if (!C3136b.m18071c()) {
            return m18108a(m18114c(), str, str2, z);
        }
        InterfaceC2477g m18110b = m18110b();
        if (m18110b != null) {
            String mo13161a = m18110b.mo13161a(Uri.parse(m18115d() + "boolean/" + str2 + m18111b(str)));
            if (mo13161a != null && !mo13161a.equals("null")) {
                return Boolean.parseBoolean(mo13161a);
            }
        }
        return z;
    }

    /* renamed from: a */
    protected static boolean m18108a(Context context, String str, String str2, boolean z) {
        String m18100a = m18100a(str, str2);
        if (C2922h.m15905e(m18100a)) {
            return C2312b.m12275a(context, m18100a).m12300a(str2, z);
        }
        SharedPreferences m18116a = C3142b.m18116a(context, m18100a);
        return m18116a == null ? z : m18116a.getBoolean(str2, z);
    }

    /* renamed from: a */
    public static long m18098a(String str, String str2, long j2) {
        if (!m18107a()) {
            return j2;
        }
        if (!C3136b.m18071c()) {
            return m18097a(m18114c(), str, str2, j2);
        }
        InterfaceC2477g m18110b = m18110b();
        if (m18110b != null) {
            String mo13161a = m18110b.mo13161a(Uri.parse(m18115d() + "long/" + str2 + m18111b(str)));
            if (mo13161a != null && !mo13161a.equals("null")) {
                return Long.parseLong(mo13161a);
            }
        }
        return j2;
    }

    /* renamed from: a */
    protected static long m18097a(Context context, String str, String str2, long j2) {
        String m18100a = m18100a(str, str2);
        if (C2922h.m15905e(m18100a)) {
            return C2312b.m12275a(context, m18100a).m12296a(str2, j2);
        }
        SharedPreferences m18116a = C3142b.m18116a(context, m18100a);
        return m18116a == null ? j2 : m18116a.getLong(str2, j2);
    }

    /* renamed from: b */
    public static void m18113b(String str, String str2) {
        if (m18107a()) {
            try {
                if (!C3136b.m18071c()) {
                    C3142b.m18127b(m18114c(), str, str2);
                    return;
                }
                InterfaceC2477g m18110b = m18110b();
                if (m18110b != null) {
                    m18110b.mo13160a(Uri.parse(m18115d() + "long/" + str2 + m18111b(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m18101a(String str) {
        if (m18107a()) {
            try {
                if (!C3136b.m18071c()) {
                    C3142b.m18126b(m18114c(), str);
                    return;
                }
                InterfaceC2477g m18110b = m18110b();
                if (m18110b != null) {
                    m18110b.mo13160a(Uri.parse(m18115d() + "clean" + m18111b(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
