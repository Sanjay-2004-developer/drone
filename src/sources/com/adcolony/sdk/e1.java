package com.adcolony.sdk;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class e1 {

    /* renamed from: a, reason: collision with root package name */
    private final JSONArray f370a;

    e1() {
        this(new JSONArray());
    }

    Object a(int i2) throws JSONException {
        return this.f370a.get(i2);
    }

    int b(int i2) throws JSONException {
        return this.f370a.getInt(i2);
    }

    f1 c(int i2) {
        f1 f1Var;
        synchronized (this.f370a) {
            JSONObject optJSONObject = this.f370a.optJSONObject(i2);
            f1Var = optJSONObject != null ? new f1(optJSONObject) : new f1();
        }
        return f1Var;
    }

    String d(int i2) {
        String optString;
        synchronized (this.f370a) {
            optString = this.f370a.optString(i2);
        }
        return optString;
    }

    String e(int i2) {
        synchronized (this.f370a) {
            if (!this.f370a.isNull(i2)) {
                Object opt = this.f370a.opt(i2);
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

    e1 f(int i2) {
        synchronized (this.f370a) {
            this.f370a.put(i2);
        }
        return this;
    }

    public String toString() {
        String jSONArray;
        synchronized (this.f370a) {
            jSONArray = this.f370a.toString();
        }
        return jSONArray;
    }

    e1(String str) throws JSONException {
        this(new JSONArray(str));
    }

    e1 a(f1 f1Var) {
        synchronized (this.f370a) {
            this.f370a.put(f1Var.a());
        }
        return this;
    }

    e1 b(String str) {
        synchronized (this.f370a) {
            this.f370a.put(str);
        }
        return this;
    }

    e1(JSONArray jSONArray) throws NullPointerException {
        jSONArray.getClass();
        this.f370a = jSONArray;
    }

    String[] d() {
        String[] strArr;
        synchronized (this.f370a) {
            strArr = new String[this.f370a.length()];
            for (int i2 = 0; i2 < this.f370a.length(); i2++) {
                strArr[i2] = d(i2);
            }
        }
        return strArr;
    }

    boolean a(String str) {
        boolean z;
        synchronized (this.f370a) {
            z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= this.f370a.length()) {
                    break;
                }
                if (d(i2).equals(str)) {
                    z = true;
                    break;
                }
                i2++;
            }
        }
        return z;
    }

    int b() {
        return this.f370a.length();
    }

    f1[] c() {
        f1[] f1VarArr;
        synchronized (this.f370a) {
            f1VarArr = new f1[this.f370a.length()];
            for (int i2 = 0; i2 < this.f370a.length(); i2++) {
                f1VarArr[i2] = c(i2);
            }
        }
        return f1VarArr;
    }

    JSONArray a() {
        return this.f370a;
    }
}
