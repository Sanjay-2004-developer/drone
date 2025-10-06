package com.applovin.impl.sdk.p103c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import java.util.Objects;
import java.util.Set;

/* renamed from: com.applovin.impl.sdk.c.e */
/* loaded from: classes.dex */
public final class C1712e {
    private static C1760n aRU;
    private static SharedPreferences aRV;
    private final SharedPreferences ayw;

    public C1712e(C1760n c1760n) {
        this.ayw = C1760n.getApplicationContext().getSharedPreferences("com.applovin.sdk.preferences." + c1760n.getSdkKey(), 0);
        if (c1760n.m9120Bq()) {
            return;
        }
        aRU = c1760n;
    }

    /* renamed from: a */
    public <T> void m8729a(C1711d<T> c1711d, T t) {
        m8730a((C1711d<C1711d<T>>) c1711d, (C1711d<T>) t, this.ayw);
    }

    /* renamed from: a */
    public <T> void m8731a(String str, T t, SharedPreferences.Editor editor) {
        m8726a(str, t, (SharedPreferences) null, editor);
    }

    /* renamed from: a */
    public <T> void m8730a(C1711d<T> c1711d, T t, SharedPreferences sharedPreferences) {
        m8732a(c1711d.getName(), (String) t, sharedPreferences);
    }

    /* renamed from: a */
    public <T> void m8732a(String str, T t, SharedPreferences sharedPreferences) {
        m8726a(str, t, sharedPreferences, (SharedPreferences.Editor) null);
    }

    /* renamed from: a */
    public static <T> void m8725a(C1711d<T> c1711d, T t, Context context) {
        m8726a(c1711d.getName(), t, m8720S(context), (SharedPreferences.Editor) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T> void m8726a(String str, T t, SharedPreferences sharedPreferences, SharedPreferences.Editor editor) {
        boolean z = true;
        boolean z2 = editor != null;
        if (!z2) {
            editor = sharedPreferences.edit();
        }
        if (t != 0) {
            if (t instanceof Boolean) {
                editor.putBoolean(str, ((Boolean) t).booleanValue());
            } else if (t instanceof Float) {
                editor.putFloat(str, ((Float) t).floatValue());
            } else if (t instanceof Integer) {
                editor.putInt(str, ((Integer) t).intValue());
            } else if (t instanceof Long) {
                editor.putLong(str, ((Long) t).longValue());
            } else if (t instanceof Double) {
                editor.putLong(str, Double.doubleToRawLongBits(((Double) t).doubleValue()));
            } else if (t instanceof String) {
                editor.putString(str, (String) t);
            } else if (t instanceof Set) {
                editor.putStringSet(str, (Set) t);
            } else {
                C1820x.m10024H("SharedPreferencesManager", "Unable to put default value of invalid type: " + t);
                z = false;
            }
        } else {
            editor.remove(str);
        }
        if (!z || z2) {
            return;
        }
        m8724a(editor);
    }

    /* renamed from: b */
    public <T> T m8733b(C1711d<T> c1711d, T t) {
        return (T) m8734b((C1711d<C1711d<T>>) c1711d, (C1711d<T>) t, this.ayw);
    }

    /* renamed from: b */
    public <T> T m8734b(C1711d<T> c1711d, T t, SharedPreferences sharedPreferences) {
        return (T) m8722a(c1711d.getName(), t, c1711d.m8719JJ(), sharedPreferences);
    }

    /* renamed from: b */
    public static <T> T m8727b(C1711d<T> c1711d, T t, Context context) {
        return (T) m8722a(c1711d.getName(), t, c1711d.m8719JJ(), m8720S(context));
    }

    /* renamed from: a */
    public static <T> T m8721a(C1711d<T> c1711d, T t, SharedPreferences sharedPreferences, boolean z) {
        return (T) m8723a(c1711d.getName(), t, c1711d.m8719JJ(), sharedPreferences, z);
    }

    /* renamed from: a */
    public static <T> T m8722a(String str, T t, Class cls, SharedPreferences sharedPreferences) {
        return (T) m8723a(str, t, cls, sharedPreferences, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T> T m8723a(String str, T t, Class cls, SharedPreferences sharedPreferences, boolean z) {
        Object stringSet;
        long longValue;
        int intValue;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            if (!sharedPreferences.contains(str)) {
                return t;
            }
            if (Boolean.class.equals(cls)) {
                if (t != 0) {
                    stringSet = Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) t).booleanValue()));
                } else {
                    stringSet = Boolean.valueOf(sharedPreferences.getBoolean(str, false));
                }
            } else if (Float.class.equals(cls)) {
                if (t != 0) {
                    stringSet = Float.valueOf(sharedPreferences.getFloat(str, ((Float) t).floatValue()));
                } else {
                    stringSet = Float.valueOf(sharedPreferences.getFloat(str, 0.0f));
                }
            } else if (Integer.class.equals(cls)) {
                if (t != 0) {
                    if (t.getClass().equals(Long.class)) {
                        intValue = ((Long) t).intValue();
                    } else {
                        intValue = ((Integer) t).intValue();
                    }
                    stringSet = Integer.valueOf(sharedPreferences.getInt(str, intValue));
                } else {
                    stringSet = Integer.valueOf(sharedPreferences.getInt(str, 0));
                }
            } else if (Long.class.equals(cls)) {
                if (t != 0) {
                    if (t.getClass().equals(Integer.class)) {
                        longValue = ((Integer) t).longValue();
                    } else {
                        longValue = ((Long) t).longValue();
                    }
                    stringSet = Long.valueOf(sharedPreferences.getLong(str, longValue));
                } else {
                    stringSet = Long.valueOf(sharedPreferences.getLong(str, 0L));
                }
            } else if (Double.class.equals(cls)) {
                if (t != 0) {
                    stringSet = Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong(str, Double.doubleToRawLongBits(((Double) t).doubleValue()))));
                } else {
                    stringSet = Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong(str, 0L)));
                }
            } else if (String.class.equals(cls)) {
                stringSet = sharedPreferences.getString(str, (String) t);
            } else {
                stringSet = Set.class.isAssignableFrom(cls) ? sharedPreferences.getStringSet(str, (Set) t) : t;
            }
            return stringSet != null ? (T) cls.cast(stringSet) : t;
        } catch (Throwable th) {
            if (z) {
                try {
                    C1820x.m10027e("SharedPreferencesManager", "Error getting value for key: " + str, th);
                } finally {
                    StrictMode.setThreadPolicy(allowThreadDiskReads);
                }
            }
            return t;
        }
    }

    /* renamed from: b */
    public <T> void m8735b(C1711d<T> c1711d) {
        m8724a(this.ayw.edit().remove(c1711d.getName()));
    }

    /* renamed from: a */
    public void m8728a(SharedPreferences sharedPreferences) {
        m8724a(sharedPreferences.edit().clear());
    }

    /* renamed from: a */
    private static void m8724a(final SharedPreferences.Editor editor) {
        try {
            if (AbstractC1812u.m9882Lx()) {
                C1760n c1760n = aRU;
                if (c1760n != null && c1760n.m9106BO() != null) {
                    C1742q m9106BO = aRU.m9106BO();
                    C1760n c1760n2 = aRU;
                    Objects.requireNonNull(editor);
                    m9106BO.m8929a(new C1724ab(c1760n2, "commitSharedPreferencesChanges", new Runnable() { // from class: com.applovin.impl.sdk.c.e$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            editor.commit();
                        }
                    }), C1742q.b.BACKGROUND);
                } else {
                    editor.apply();
                }
            } else {
                editor.commit();
            }
        } catch (Throwable th) {
            C1820x.m10027e("SharedPreferencesManager", "Unable to apply changes", th);
        }
    }

    /* renamed from: S */
    private static SharedPreferences m8720S(Context context) {
        if (aRV == null) {
            aRV = context.getSharedPreferences("com.applovin.sdk.shared", 0);
        }
        return aRV;
    }
}
