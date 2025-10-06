package com.bytedance.sdk.openadsdk.multipro.p277d;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.C2312b;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2922h;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: SPMultiHelperImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.d.b */
/* loaded from: classes2.dex */
class C3142b {

    /* renamed from: a */
    private static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> f12973a;

    /* renamed from: a */
    public static SharedPreferences m18116a(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(m18119a(str), 0);
        } catch (Throwable th) {
            C2528l.m13487d("SPMultiHelperImpl", "getSharedPreferences error ", th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static String m18119a(String str) {
        return TextUtils.isEmpty(str) ? "sphelper_ttopenadsdk" : str;
    }

    /* renamed from: a */
    private static Object m18117a(String str, String str2) {
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap;
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = f12973a;
        if (softReference == null || (concurrentHashMap = softReference.get()) == null || (map = concurrentHashMap.get(m18119a(str))) == null) {
            return null;
        }
        return map.get(str2);
    }

    /* renamed from: a */
    private static void m18123a(String str, String str2, Object obj) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = f12973a;
        if (softReference == null || softReference.get() == null) {
            f12973a = new SoftReference<>(new ConcurrentHashMap());
        }
        String m18119a = m18119a(str);
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = f12973a.get();
        if (concurrentHashMap.get(m18119a) == null) {
            concurrentHashMap.put(m18119a, new HashMap());
        }
        concurrentHashMap.get(m18119a).put(str2, obj);
    }

    /* renamed from: b */
    private static void m18128b(String str) {
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = f12973a;
        if (softReference == null || softReference.get() == null || (map = f12973a.get().get(m18119a(str))) == null) {
            return;
        }
        map.clear();
    }

    /* renamed from: a */
    static synchronized <T> void m18120a(Context context, String str, String str2, T t) {
        synchronized (C3142b.class) {
            String m18100a = C3141a.m18100a(str, str2);
            if (C2922h.m15905e(m18100a)) {
                C2312b m12275a = C2312b.m12275a(context, m18100a);
                if (t.equals(m18117a(m18100a, str2))) {
                    return;
                }
                C2312b.c m12301b = m12275a.m12301b();
                m18122a(m12301b, str2, (Object) t);
                m12301b.apply();
                return;
            }
            SharedPreferences m18116a = m18116a(context, m18100a);
            if (m18116a == null) {
                return;
            }
            if (t.equals(m18117a(m18100a, str2))) {
                return;
            }
            SharedPreferences.Editor edit = m18116a.edit();
            m18121a(edit, str2, t);
            edit.apply();
            m18123a(m18100a, str2, t);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    protected static <T> void m18121a(SharedPreferences.Editor editor, String str, T t) {
        if (t instanceof Integer) {
            editor.putInt(str, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            editor.putLong(str, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            editor.putFloat(str, ((Float) t).floatValue());
        }
        if (t instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            editor.putString(str, (String) t);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    protected static <T> void m18122a(C2312b.c cVar, String str, T t) {
        if (t instanceof Integer) {
            cVar.putInt(str, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            cVar.putLong(str, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            cVar.putFloat(str, ((Float) t).floatValue());
        }
        if (t instanceof Boolean) {
            cVar.putBoolean(str, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            cVar.putString(str, (String) t);
        }
    }

    /* renamed from: a */
    static String m18118a(Context context, String str, String str2, String str3) {
        Object m18117a = m18117a(str, str2);
        if (m18117a != null) {
            return String.valueOf(m18117a);
        }
        Object m18125b = m18125b(context, str, str2, str3);
        m18123a(str, str2, m18125b);
        return String.valueOf(m18125b);
    }

    /* renamed from: b */
    private static Object m18125b(Context context, String str, String str2, String str3) {
        String m18119a = m18119a(str);
        if (!m18124a(context, m18119a, str2)) {
            return null;
        }
        if (str3.equalsIgnoreCase("string")) {
            return C3141a.m18099a(context, m18119a, str2, (String) null);
        }
        if (str3.equalsIgnoreCase("boolean")) {
            return Boolean.valueOf(C3141a.m18108a(context, m18119a, str2, false));
        }
        if (str3.equalsIgnoreCase("int")) {
            return Integer.valueOf(C3141a.m18095a(context, m18119a, str2, 0));
        }
        if (str3.equalsIgnoreCase("long")) {
            return Long.valueOf(C3141a.m18097a(context, m18119a, str2, 0L));
        }
        if (str3.equalsIgnoreCase("float")) {
            return Float.valueOf(C3141a.m18094a(context, m18119a, str2, 0.0f));
        }
        if (str3.equalsIgnoreCase("string_set")) {
            return C3141a.m18099a(context, m18119a, str2, (String) null);
        }
        return null;
    }

    /* renamed from: a */
    static boolean m18124a(Context context, String str, String str2) {
        String m18100a = C3141a.m18100a(str, str2);
        if (C2922h.m15905e(m18100a)) {
            return C2312b.m12275a(context, m18100a).m12299a(str2);
        }
        SharedPreferences m18116a = m18116a(context, m18100a);
        return m18116a != null && m18116a.contains(str2);
    }

    /* renamed from: b */
    public static void m18127b(Context context, String str, String str2) {
        try {
            String m18100a = C3141a.m18100a(str, str2);
            if (C2922h.m15905e(m18100a)) {
                C2312b.m12275a(context, m18100a).m12301b().remove(str2).apply();
                return;
            }
            SharedPreferences m18116a = m18116a(context, m18100a);
            if (m18116a == null) {
                return;
            }
            SharedPreferences.Editor edit = m18116a.edit();
            edit.remove(str2);
            edit.apply();
            SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = f12973a;
            if (softReference == null || softReference.get() == null) {
                return;
            }
            Map<String, Object> map = f12973a.get().get(m18119a(m18100a));
            if (map != null && map.size() != 0) {
                map.remove(str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    static void m18126b(Context context, String str) {
        if (C2922h.m15905e(str)) {
            C2312b.m12275a(context, str).m12301b().clear().apply();
            m18128b(str);
            return;
        }
        SharedPreferences m18116a = m18116a(context, str);
        if (m18116a == null) {
            return;
        }
        SharedPreferences.Editor edit = m18116a.edit();
        edit.clear();
        edit.apply();
        m18128b(str);
    }

    /* renamed from: c */
    static Map<String, ?> m18129c(Context context, String str) {
        SharedPreferences m18116a = m18116a(context, str);
        if (m18116a == null) {
            return null;
        }
        return m18116a.getAll();
    }
}
