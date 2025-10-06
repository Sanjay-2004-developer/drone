package sg.bigo.ads.common.p477o;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Set;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9110c;

/* renamed from: sg.bigo.ads.common.o.b */
/* loaded from: classes4.dex */
public final class C9109b {

    /* renamed from: a */
    public static Context f26473a;

    /* renamed from: a */
    public static SharedPreferences.Editor m30656a(String str) {
        try {
            return m30660b(str).edit();
        } catch (Exception e2) {
            C9080a.m30532a(0, "SharedPreferenceManager", Log.getStackTraceString(e2));
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static <T> void m30657a(SharedPreferences.Editor editor, String str, T t, int i2) {
        if (editor != null) {
            if (i2 == 0) {
                if (!(t instanceof Number)) {
                    throw new NumberFormatException();
                }
                editor.putInt(str, ((Number) t).intValue());
                return;
            }
            if (i2 == 1) {
                if (!(t instanceof Number)) {
                    throw new NumberFormatException();
                }
                editor.putLong(str, ((Number) t).longValue());
                return;
            }
            if (i2 == 2) {
                if (!(t instanceof Number)) {
                    throw new NumberFormatException();
                }
                editor.putFloat(str, ((Number) t).floatValue());
                return;
            }
            if (i2 == 3) {
                if (t != 0 && !(t instanceof String)) {
                    throw new ClassCastException();
                }
                editor.putString(str, (String) t);
                return;
            }
            if (i2 == 4) {
                if (!(t instanceof Boolean)) {
                    throw new ClassCastException();
                }
                editor.putBoolean(str, ((Boolean) t).booleanValue());
            } else {
                if (i2 != 5) {
                    return;
                }
                if (t != 0 && !(t instanceof Set)) {
                    throw new ClassCastException();
                }
                editor.putStringSet(str, (Set) t);
            }
        }
    }

    /* renamed from: a */
    public static <T> void m30658a(String str, T t, int i2) {
        m30659a("sp_ads", str, t, i2);
    }

    /* renamed from: a */
    static <T> void m30659a(String str, String str2, T t, int i2) {
        try {
            SharedPreferences.Editor m30656a = m30656a(str);
            m30657a(m30656a, str2, t, i2);
            C9110c.a.m30663a();
            C9110c.a.C9488a.m30664a(m30656a);
        } catch (Exception e2) {
            C9080a.m30532a(0, "SharedPreferenceManager", Log.getStackTraceString(e2));
        }
    }

    /* renamed from: b */
    private static SharedPreferences m30660b(String str) {
        Context context = f26473a;
        if (context != null) {
            return context.getSharedPreferences(str, 0);
        }
        C9080a.m30532a(0, "SharedPreferenceManager", "sContext is null");
        return null;
    }

    /* renamed from: b */
    public static <T> Object m30661b(String str, T t, int i2) {
        return m30662b("sp_ads", str, t, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    static <T> Object m30662b(String str, String str2, T t, int i2) {
        SharedPreferences m30660b = m30660b(str);
        if (m30660b == null) {
            return null;
        }
        if (i2 == 0) {
            if (t instanceof Number) {
                return Integer.valueOf(m30660b.getInt(str2, ((Number) t).intValue()));
            }
            throw new NumberFormatException();
        }
        if (i2 == 1) {
            if (t instanceof Number) {
                return Long.valueOf(m30660b.getLong(str2, ((Number) t).longValue()));
            }
            throw new NumberFormatException();
        }
        if (i2 == 2) {
            if (t instanceof Number) {
                return Float.valueOf(m30660b.getFloat(str2, ((Number) t).floatValue()));
            }
            throw new NumberFormatException();
        }
        if (i2 == 3) {
            if (t == 0 || (t instanceof String)) {
                return m30660b.getString(str2, (String) t);
            }
            throw new ClassCastException();
        }
        if (i2 == 4) {
            if (t instanceof Boolean) {
                return Boolean.valueOf(m30660b.getBoolean(str2, ((Boolean) t).booleanValue()));
            }
            throw new ClassCastException();
        }
        if (i2 != 5) {
            return null;
        }
        if (t == 0 || (t instanceof Set)) {
            return m30660b.getStringSet(str2, (Set) t);
        }
        throw new ClassCastException();
    }
}
