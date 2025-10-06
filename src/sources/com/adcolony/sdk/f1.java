package com.adcolony.sdk;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class f1 {

    /* renamed from: a, reason: collision with root package name */
    private final JSONObject f378a;

    f1() {
        this(new JSONObject());
    }

    void a(f1 f1Var) {
        if (f1Var != null) {
            synchronized (this.f378a) {
                synchronized (f1Var.f378a) {
                    Iterator<String> c2 = f1Var.c();
                    while (c2.hasNext()) {
                        String next = c2.next();
                        try {
                            this.f378a.put(next, f1Var.f378a.get(next));
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
        }
    }

    int b(String str) throws JSONException {
        int i2;
        synchronized (this.f378a) {
            i2 = this.f378a.getInt(str);
        }
        return i2;
    }

    e1 c(String str) throws JSONException {
        e1 e1Var;
        synchronized (this.f378a) {
            e1Var = new e1(this.f378a.getJSONArray(str));
        }
        return e1Var;
    }

    long d(String str) throws JSONException {
        long j2;
        synchronized (this.f378a) {
            j2 = this.f378a.getLong(str);
        }
        return j2;
    }

    String e(String str) throws JSONException {
        String string;
        synchronized (this.f378a) {
            string = this.f378a.getString(str);
        }
        return string;
    }

    boolean f(String str) {
        boolean optBoolean;
        synchronized (this.f378a) {
            optBoolean = this.f378a.optBoolean(str);
        }
        return optBoolean;
    }

    Boolean g(String str) {
        Boolean valueOf;
        try {
            synchronized (this.f378a) {
                valueOf = Boolean.valueOf(this.f378a.getBoolean(str));
            }
            return valueOf;
        } catch (JSONException unused) {
            return null;
        }
    }

    double h(String str) {
        double optDouble;
        synchronized (this.f378a) {
            optDouble = this.f378a.optDouble(str);
        }
        return optDouble;
    }

    Integer i(String str) {
        Integer valueOf;
        try {
            synchronized (this.f378a) {
                valueOf = Integer.valueOf(this.f378a.getInt(str));
            }
            return valueOf;
        } catch (JSONException unused) {
            return null;
        }
    }

    int j(String str) {
        int optInt;
        synchronized (this.f378a) {
            optInt = this.f378a.optInt(str);
        }
        return optInt;
    }

    e1 k(String str) {
        e1 e1Var;
        synchronized (this.f378a) {
            JSONArray optJSONArray = this.f378a.optJSONArray(str);
            e1Var = optJSONArray != null ? new e1(optJSONArray) : new e1();
        }
        return e1Var;
    }

    e1 l(String str) {
        e1 e1Var;
        synchronized (this.f378a) {
            JSONArray optJSONArray = this.f378a.optJSONArray(str);
            e1Var = optJSONArray != null ? new e1(optJSONArray) : null;
        }
        return e1Var;
    }

    f1 m(String str) {
        f1 f1Var;
        synchronized (this.f378a) {
            JSONObject optJSONObject = this.f378a.optJSONObject(str);
            f1Var = optJSONObject != null ? new f1(optJSONObject) : new f1();
        }
        return f1Var;
    }

    f1 n(String str) {
        f1 f1Var;
        synchronized (this.f378a) {
            JSONObject optJSONObject = this.f378a.optJSONObject(str);
            f1Var = optJSONObject != null ? new f1(optJSONObject) : null;
        }
        return f1Var;
    }

    Object o(String str) {
        Object opt;
        synchronized (this.f378a) {
            opt = this.f378a.isNull(str) ? null : this.f378a.opt(str);
        }
        return opt;
    }

    String p(String str) {
        String optString;
        synchronized (this.f378a) {
            optString = this.f378a.optString(str);
        }
        return optString;
    }

    String q(String str) {
        synchronized (this.f378a) {
            if (!this.f378a.isNull(str)) {
                Object opt = this.f378a.opt(str);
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

    void r(String str) {
        synchronized (this.f378a) {
            this.f378a.remove(str);
        }
    }

    public String toString() {
        String jSONObject;
        synchronized (this.f378a) {
            jSONObject = this.f378a.toString();
        }
        return jSONObject;
    }

    f1(String str) throws JSONException {
        this(new JSONObject(str));
    }

    f1(Map<?, ?> map) {
        this(new JSONObject(map));
    }

    f1(JSONObject jSONObject) throws NullPointerException {
        jSONObject.getClass();
        this.f378a = jSONObject;
    }

    f1 b(String str, boolean z) throws JSONException {
        synchronized (this.f378a) {
            this.f378a.put(str, z);
        }
        return this;
    }

    boolean c(String str, int i2) throws JSONException {
        synchronized (this.f378a) {
            if (this.f378a.has(str)) {
                return false;
            }
            this.f378a.put(str, i2);
            return true;
        }
    }

    int d() {
        return this.f378a.length();
    }

    void e() {
        synchronized (this.f378a) {
            Iterator<String> c2 = c();
            while (c2.hasNext()) {
                Object o2 = o(c2.next());
                if (o2 == null || (((o2 instanceof JSONArray) && ((JSONArray) o2).length() == 0) || (((o2 instanceof JSONObject) && ((JSONObject) o2).length() == 0) || o2.equals("")))) {
                    c2.remove();
                }
            }
        }
    }

    Map<String, String> f() {
        HashMap hashMap = new HashMap();
        synchronized (this.f378a) {
            Iterator<String> c2 = c();
            while (c2.hasNext()) {
                String next = c2.next();
                hashMap.put(next, p(next));
            }
        }
        return hashMap;
    }

    f1 b(String str, int i2) throws JSONException {
        synchronized (this.f378a) {
            this.f378a.put(str, i2);
        }
        return this;
    }

    private Iterator<String> c() {
        return this.f378a.keys();
    }

    f1 b(String str, long j2) throws JSONException {
        synchronized (this.f378a) {
            this.f378a.put(str, j2);
        }
        return this;
    }

    f1 b(String str, double d2) throws JSONException {
        synchronized (this.f378a) {
            this.f378a.put(str, d2);
        }
        return this;
    }

    boolean a(String str) {
        boolean z;
        synchronized (this.f378a) {
            Iterator<String> c2 = c();
            while (true) {
                if (!c2.hasNext()) {
                    z = false;
                    break;
                }
                if (str.equals(c2.next())) {
                    z = true;
                    break;
                }
            }
        }
        return z;
    }

    boolean b() {
        return d() == 0;
    }

    boolean a(String str, boolean z) {
        boolean optBoolean;
        synchronized (this.f378a) {
            optBoolean = this.f378a.optBoolean(str, z);
        }
        return optBoolean;
    }

    int a(String str, int i2) {
        int optInt;
        synchronized (this.f378a) {
            optInt = this.f378a.optInt(str, i2);
        }
        return optInt;
    }

    long a(String str, long j2) {
        long optLong;
        synchronized (this.f378a) {
            optLong = this.f378a.optLong(str, j2);
        }
        return optLong;
    }

    double a(String str, double d2) {
        double optDouble;
        synchronized (this.f378a) {
            optDouble = this.f378a.optDouble(str, d2);
        }
        return optDouble;
    }

    f1 a(String str, String str2) throws JSONException {
        synchronized (this.f378a) {
            this.f378a.put(str, str2);
        }
        return this;
    }

    f1 a(String str, f1 f1Var) throws JSONException {
        synchronized (this.f378a) {
            this.f378a.put(str, f1Var.a());
        }
        return this;
    }

    f1 a(String str, e1 e1Var) throws JSONException {
        synchronized (this.f378a) {
            this.f378a.put(str, e1Var.a());
        }
        return this;
    }

    void a(String[] strArr) {
        synchronized (this.f378a) {
            for (String str : strArr) {
                this.f378a.remove(str);
            }
        }
    }

    void a(e1 e1Var) {
        synchronized (this.f378a) {
            Iterator<String> c2 = c();
            while (c2.hasNext()) {
                if (!e1Var.a(c2.next())) {
                    c2.remove();
                }
            }
        }
    }

    JSONObject a() {
        return this.f378a;
    }
}
