package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.SharedPreferences;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.tools.FastKV;

/* compiled from: SharedPreferencesUtils.java */
/* renamed from: com.mbridge.msdk.foundation.tools.ai */
/* loaded from: classes3.dex */
public final class C7720ai {

    /* renamed from: a */
    static FastKV f21115a;

    /* renamed from: a */
    public static void m26315a(Context context, String str, Object obj) {
        String simpleName = obj.getClass().getSimpleName();
        if (context == null) {
            return;
        }
        C7536c.m25244a();
        if (f21115a == null) {
            try {
                f21115a = new FastKV.Builder(C7614e.m25687b(EnumC7612c.MBRIDGE_700_CONFIG), "share_date").build();
            } catch (Exception unused) {
                f21115a = null;
            }
        }
        if (f21115a != null) {
            try {
                if ("String".equals(simpleName)) {
                    f21115a.putString(str, (String) obj);
                } else if ("Integer".equals(simpleName)) {
                    f21115a.putInt(str, ((Integer) obj).intValue());
                } else if ("Boolean".equals(simpleName)) {
                    f21115a.putBoolean(str, ((Boolean) obj).booleanValue());
                } else if ("Float".equals(simpleName)) {
                    f21115a.putFloat(str, ((Float) obj).floatValue());
                } else if ("Long".equals(simpleName)) {
                    f21115a.putLong(str, ((Long) obj).longValue());
                }
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences("share_date", 0).edit();
        if ("String".equals(simpleName)) {
            edit.putString(str, (String) obj);
        } else if ("Integer".equals(simpleName)) {
            edit.putInt(str, ((Integer) obj).intValue());
        } else if ("Boolean".equals(simpleName)) {
            edit.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if ("Float".equals(simpleName)) {
            edit.putFloat(str, ((Float) obj).floatValue());
        } else if ("Long".equals(simpleName)) {
            edit.putLong(str, ((Long) obj).longValue());
        }
        edit.apply();
    }

    /* renamed from: b */
    public static Object m26316b(Context context, String str, Object obj) {
        if (context == null) {
            return obj;
        }
        String simpleName = obj != null ? obj.getClass().getSimpleName() : "";
        C7536c.m25244a();
        if (f21115a == null) {
            try {
                f21115a = new FastKV.Builder(C7614e.m25687b(EnumC7612c.MBRIDGE_700_CONFIG), "share_date").build();
            } catch (Exception unused) {
                f21115a = null;
            }
        }
        if (f21115a != null) {
            try {
                if ("String".equals(simpleName)) {
                    return f21115a.getString(str, (String) obj);
                }
                if ("Integer".equals(simpleName)) {
                    return Integer.valueOf(f21115a.getInt(str, ((Integer) obj).intValue()));
                }
                if ("Boolean".equals(simpleName)) {
                    return Boolean.valueOf(f21115a.getBoolean(str, ((Boolean) obj).booleanValue()));
                }
                if ("Float".equals(simpleName)) {
                    return Float.valueOf(f21115a.getFloat(str, ((Float) obj).floatValue()));
                }
                if ("Long".equals(simpleName)) {
                    return Long.valueOf(f21115a.getLong(str, ((Long) obj).longValue()));
                }
            } catch (Exception unused2) {
                return obj;
            }
        } else {
            SharedPreferences sharedPreferences = context.getSharedPreferences("share_date", 0);
            if ("String".equals(simpleName)) {
                return sharedPreferences.getString(str, (String) obj);
            }
            if ("Integer".equals(simpleName)) {
                return Integer.valueOf(sharedPreferences.getInt(str, ((Integer) obj).intValue()));
            }
            if ("Boolean".equals(simpleName)) {
                return Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) obj).booleanValue()));
            }
            if ("Float".equals(simpleName)) {
                return Float.valueOf(sharedPreferences.getFloat(str, ((Float) obj).floatValue()));
            }
            if ("Long".equals(simpleName)) {
                return Long.valueOf(sharedPreferences.getLong(str, ((Long) obj).longValue()));
            }
        }
        return obj;
    }
}
