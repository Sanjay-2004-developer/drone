package com.applovin.impl.sdk.p103c;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.c.c */
/* loaded from: classes.dex */
public class C1710c {

    /* renamed from: E */
    protected final Context f5614E;
    private final Map<String, Object> aRf = new HashMap();
    private final Object aRg = new Object();
    protected final SharedPreferences ayw;
    protected final C1760n sdk;

    public C1710c(C1760n c1760n) {
        this.sdk = c1760n;
        Context applicationContext = C1760n.getApplicationContext();
        this.f5614E = applicationContext;
        this.ayw = applicationContext.getSharedPreferences("com.applovin.sdk.1", 0);
        try {
            Class.forName(C1709b.class.getName());
            Class.forName(C1708a.class.getName());
        } catch (Throwable unused) {
        }
        m8711JG();
    }

    /* renamed from: a */
    public <T> T m8715a(C1709b<T> c1709b) {
        if (c1709b == null) {
            throw new IllegalArgumentException("No setting type specified");
        }
        synchronized (this.aRg) {
            Object obj = this.aRf.get(c1709b.getName());
            if (obj == null) {
                return c1709b.m8706JD();
            }
            return c1709b.m8707af(obj);
        }
    }

    /* renamed from: b */
    public List<String> m8717b(C1709b<String> c1709b) {
        return CollectionUtils.explode((String) m8715a(c1709b));
    }

    /* renamed from: c */
    public List<MaxAdFormat> m8718c(C1709b<String> c1709b) {
        ArrayList arrayList = new ArrayList(6);
        Iterator<String> it = m8717b(c1709b).iterator();
        while (it.hasNext()) {
            arrayList.add(MaxAdFormat.formatFromString(it.next()));
        }
        return arrayList;
    }

    /* renamed from: a */
    public <T> void m8716a(C1709b<?> c1709b, Object obj) {
        if (c1709b == null) {
            throw new IllegalArgumentException("No setting type specified");
        }
        if (obj == null) {
            throw new IllegalArgumentException("No new value specified");
        }
        synchronized (this.aRg) {
            this.aRf.put(c1709b.getName(), obj);
        }
    }

    /* renamed from: JF */
    public void m8710JF() {
        String m8708JI = m8708JI();
        synchronized (this.aRg) {
            SharedPreferences.Editor edit = this.ayw.edit();
            for (C1709b<?> c1709b : C1709b.m8704JE()) {
                Object obj = this.aRf.get(c1709b.getName());
                if (obj != null) {
                    this.sdk.m9173a(m8708JI + c1709b.getName(), (String) obj, edit);
                }
            }
            edit.apply();
        }
    }

    /* renamed from: JG */
    public void m8711JG() {
        String m8708JI = m8708JI();
        synchronized (this.aRg) {
            for (C1709b<?> c1709b : C1709b.m8704JE()) {
                try {
                    Object m9167a = this.sdk.m9167a(m8708JI + c1709b.getName(), null, c1709b.m8706JD().getClass(), this.ayw);
                    if (m9167a != null) {
                        this.aRf.put(c1709b.getName(), m9167a);
                    }
                } catch (Throwable th) {
                    C1820x.m10027e("SettingsManager", "Unable to load \"" + c1709b.getName() + "\"", th);
                    this.sdk.m9156Cs().m9562d("SettingsManager", "initSettings", th);
                }
            }
        }
    }

    /* renamed from: M */
    public void m8713M(JSONObject jSONObject) {
        synchronized (this.aRg) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (next != null && next.length() > 0) {
                    try {
                        C1709b<Long> m8714a = m8714a(next, (C1709b) null);
                        if (m8714a != null) {
                            this.aRf.put(m8714a.getName(), m8709a(next, jSONObject, m8714a.m8706JD()));
                            if (m8714a == C1709b.aQg) {
                                this.aRf.put(C1709b.aQh.getName(), Long.valueOf(System.currentTimeMillis()));
                            }
                        }
                    } catch (JSONException e2) {
                        C1820x.m10027e("SettingsManager", "Unable to parse JSON settingsValues array", e2);
                        this.sdk.m9156Cs().m9562d("SettingsManager", "loadSettings", e2);
                    } catch (Throwable th) {
                        C1820x.m10027e("SettingsManager", "Unable to convert setting object ", th);
                        this.sdk.m9156Cs().m9562d("SettingsManager", "loadSettings", th);
                    }
                }
            }
        }
    }

    /* renamed from: JH */
    public void m8712JH() {
        synchronized (this.aRg) {
            this.aRf.clear();
        }
        this.sdk.m9168a(this.ayw);
    }

    /* renamed from: JI */
    private String m8708JI() {
        return "com.applovin.sdk." + AbstractC1812u.m9958dD(this.sdk.getSdkKey()) + ".";
    }

    /* renamed from: a */
    private static Object m8709a(String str, JSONObject jSONObject, Object obj) throws JSONException {
        if (obj instanceof Boolean) {
            return Boolean.valueOf(jSONObject.getBoolean(str));
        }
        if (obj instanceof Float) {
            return Float.valueOf((float) jSONObject.getDouble(str));
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(jSONObject.getInt(str));
        }
        if (obj instanceof Long) {
            return Long.valueOf(jSONObject.getLong(str));
        }
        if (obj instanceof String) {
            return jSONObject.getString(str);
        }
        throw new RuntimeException("SDK Error: unknown value type: " + obj.getClass());
    }

    /* renamed from: a */
    public <T> C1709b<T> m8714a(String str, C1709b<T> c1709b) {
        synchronized (this.aRg) {
            Iterator<C1709b<?>> it = C1709b.m8704JE().iterator();
            while (it.hasNext()) {
                C1709b<T> c1709b2 = (C1709b) it.next();
                if (c1709b2.getName().equals(str)) {
                    return c1709b2;
                }
            }
            return c1709b;
        }
    }

    public boolean isVerboseLoggingEnabled() {
        return this.sdk.getSettings().isVerboseLoggingEnabled() || ((Boolean) m8715a(C1709b.aKq)).booleanValue();
    }
}
