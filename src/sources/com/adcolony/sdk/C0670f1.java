package com.adcolony.sdk;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.adcolony.sdk.f1 */
/* loaded from: classes.dex */
class C0670f1 {

    /* renamed from: a */
    private final JSONObject f476a;

    C0670f1() {
        this(new JSONObject());
    }

    /* renamed from: a */
    void m466a(C0670f1 c0670f1) {
        if (c0670f1 != null) {
            synchronized (this.f476a) {
                synchronized (c0670f1.f476a) {
                    Iterator<String> m457c = c0670f1.m457c();
                    while (m457c.hasNext()) {
                        String next = m457c.next();
                        try {
                            this.f476a.put(next, c0670f1.f476a.get(next));
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    int m470b(String str) throws JSONException {
        int i2;
        synchronized (this.f476a) {
            i2 = this.f476a.getInt(str);
        }
        return i2;
    }

    /* renamed from: c */
    C0667e1 m476c(String str) throws JSONException {
        C0667e1 c0667e1;
        synchronized (this.f476a) {
            c0667e1 = new C0667e1(this.f476a.getJSONArray(str));
        }
        return c0667e1;
    }

    /* renamed from: d */
    long m479d(String str) throws JSONException {
        long j2;
        synchronized (this.f476a) {
            j2 = this.f476a.getLong(str);
        }
        return j2;
    }

    /* renamed from: e */
    String m480e(String str) throws JSONException {
        String string;
        synchronized (this.f476a) {
            string = this.f476a.getString(str);
        }
        return string;
    }

    /* renamed from: f */
    boolean m483f(String str) {
        boolean optBoolean;
        synchronized (this.f476a) {
            optBoolean = this.f476a.optBoolean(str);
        }
        return optBoolean;
    }

    /* renamed from: g */
    Boolean m484g(String str) {
        Boolean valueOf;
        try {
            synchronized (this.f476a) {
                valueOf = Boolean.valueOf(this.f476a.getBoolean(str));
            }
            return valueOf;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: h */
    double m485h(String str) {
        double optDouble;
        synchronized (this.f476a) {
            optDouble = this.f476a.optDouble(str);
        }
        return optDouble;
    }

    /* renamed from: i */
    Integer m486i(String str) {
        Integer valueOf;
        try {
            synchronized (this.f476a) {
                valueOf = Integer.valueOf(this.f476a.getInt(str));
            }
            return valueOf;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: j */
    int m487j(String str) {
        int optInt;
        synchronized (this.f476a) {
            optInt = this.f476a.optInt(str);
        }
        return optInt;
    }

    /* renamed from: k */
    C0667e1 m488k(String str) {
        C0667e1 c0667e1;
        synchronized (this.f476a) {
            JSONArray optJSONArray = this.f476a.optJSONArray(str);
            c0667e1 = optJSONArray != null ? new C0667e1(optJSONArray) : new C0667e1();
        }
        return c0667e1;
    }

    /* renamed from: l */
    C0667e1 m489l(String str) {
        C0667e1 c0667e1;
        synchronized (this.f476a) {
            JSONArray optJSONArray = this.f476a.optJSONArray(str);
            c0667e1 = optJSONArray != null ? new C0667e1(optJSONArray) : null;
        }
        return c0667e1;
    }

    /* renamed from: m */
    C0670f1 m490m(String str) {
        C0670f1 c0670f1;
        synchronized (this.f476a) {
            JSONObject optJSONObject = this.f476a.optJSONObject(str);
            c0670f1 = optJSONObject != null ? new C0670f1(optJSONObject) : new C0670f1();
        }
        return c0670f1;
    }

    /* renamed from: n */
    C0670f1 m491n(String str) {
        C0670f1 c0670f1;
        synchronized (this.f476a) {
            JSONObject optJSONObject = this.f476a.optJSONObject(str);
            c0670f1 = optJSONObject != null ? new C0670f1(optJSONObject) : null;
        }
        return c0670f1;
    }

    /* renamed from: o */
    Object m492o(String str) {
        Object opt;
        synchronized (this.f476a) {
            opt = this.f476a.isNull(str) ? null : this.f476a.opt(str);
        }
        return opt;
    }

    /* renamed from: p */
    String m493p(String str) {
        String optString;
        synchronized (this.f476a) {
            optString = this.f476a.optString(str);
        }
        return optString;
    }

    /* renamed from: q */
    String m494q(String str) {
        synchronized (this.f476a) {
            if (!this.f476a.isNull(str)) {
                Object opt = this.f476a.opt(str);
                if (opt instanceof String) {
                    return (String) opt;
                }
                if (opt != null) {
                    return String.valueOf(opt);
                }
            }
            return null;
        }
    }

    /* renamed from: r */
    void m495r(String str) {
        synchronized (this.f476a) {
            this.f476a.remove(str);
        }
    }

    public String toString() {
        String jSONObject;
        synchronized (this.f476a) {
            jSONObject = this.f476a.toString();
        }
        return jSONObject;
    }

    C0670f1(String str) throws JSONException {
        this(new JSONObject(str));
    }

    C0670f1(Map<?, ?> map) {
        this(new JSONObject(map));
    }

    C0670f1(JSONObject jSONObject) throws NullPointerException {
        jSONObject.getClass();
        this.f476a = jSONObject;
    }

    /* renamed from: b */
    C0670f1 m474b(String str, boolean z) throws JSONException {
        synchronized (this.f476a) {
            this.f476a.put(str, z);
        }
        return this;
    }

    /* renamed from: c */
    boolean m477c(String str, int i2) throws JSONException {
        synchronized (this.f476a) {
            if (this.f476a.has(str)) {
                return false;
            }
            this.f476a.put(str, i2);
            return true;
        }
    }

    /* renamed from: d */
    int m478d() {
        return this.f476a.length();
    }

    /* renamed from: e */
    void m481e() {
        synchronized (this.f476a) {
            Iterator<String> m457c = m457c();
            while (m457c.hasNext()) {
                Object m492o = m492o(m457c.next());
                if (m492o == null || (((m492o instanceof JSONArray) && ((JSONArray) m492o).length() == 0) || (((m492o instanceof JSONObject) && ((JSONObject) m492o).length() == 0) || m492o.equals("")))) {
                    m457c.remove();
                }
            }
        }
    }

    /* renamed from: f */
    Map<String, String> m482f() {
        HashMap hashMap = new HashMap();
        synchronized (this.f476a) {
            Iterator<String> m457c = m457c();
            while (m457c.hasNext()) {
                String next = m457c.next();
                hashMap.put(next, m493p(next));
            }
        }
        return hashMap;
    }

    /* renamed from: b */
    C0670f1 m472b(String str, int i2) throws JSONException {
        synchronized (this.f476a) {
            this.f476a.put(str, i2);
        }
        return this;
    }

    /* renamed from: c */
    private Iterator<String> m457c() {
        return this.f476a.keys();
    }

    /* renamed from: b */
    C0670f1 m473b(String str, long j2) throws JSONException {
        synchronized (this.f476a) {
            this.f476a.put(str, j2);
        }
        return this;
    }

    /* renamed from: b */
    C0670f1 m471b(String str, double d2) throws JSONException {
        synchronized (this.f476a) {
            this.f476a.put(str, d2);
        }
        return this;
    }

    /* renamed from: a */
    boolean m468a(String str) {
        boolean z;
        synchronized (this.f476a) {
            Iterator<String> m457c = m457c();
            while (true) {
                if (!m457c.hasNext()) {
                    z = false;
                    break;
                }
                if (str.equals(m457c.next())) {
                    z = true;
                    break;
                }
            }
        }
        return z;
    }

    /* renamed from: b */
    boolean m475b() {
        return m478d() == 0;
    }

    /* renamed from: a */
    boolean m469a(String str, boolean z) {
        boolean optBoolean;
        synchronized (this.f476a) {
            optBoolean = this.f476a.optBoolean(str, z);
        }
        return optBoolean;
    }

    /* renamed from: a */
    int m459a(String str, int i2) {
        int optInt;
        synchronized (this.f476a) {
            optInt = this.f476a.optInt(str, i2);
        }
        return optInt;
    }

    /* renamed from: a */
    long m460a(String str, long j2) {
        long optLong;
        synchronized (this.f476a) {
            optLong = this.f476a.optLong(str, j2);
        }
        return optLong;
    }

    /* renamed from: a */
    double m458a(String str, double d2) {
        double optDouble;
        synchronized (this.f476a) {
            optDouble = this.f476a.optDouble(str, d2);
        }
        return optDouble;
    }

    /* renamed from: a */
    C0670f1 m463a(String str, String str2) throws JSONException {
        synchronized (this.f476a) {
            this.f476a.put(str, str2);
        }
        return this;
    }

    /* renamed from: a */
    C0670f1 m462a(String str, C0670f1 c0670f1) throws JSONException {
        synchronized (this.f476a) {
            this.f476a.put(str, c0670f1.m464a());
        }
        return this;
    }

    /* renamed from: a */
    C0670f1 m461a(String str, C0667e1 c0667e1) throws JSONException {
        synchronized (this.f476a) {
            this.f476a.put(str, c0667e1.m431a());
        }
        return this;
    }

    /* renamed from: a */
    void m467a(String[] strArr) {
        synchronized (this.f476a) {
            for (String str : strArr) {
                this.f476a.remove(str);
            }
        }
    }

    /* renamed from: a */
    void m465a(C0667e1 c0667e1) {
        synchronized (this.f476a) {
            Iterator<String> m457c = m457c();
            while (m457c.hasNext()) {
                if (!c0667e1.m432a(m457c.next())) {
                    m457c.remove();
                }
            }
        }
    }

    /* renamed from: a */
    JSONObject m464a() {
        return this.f476a;
    }
}
