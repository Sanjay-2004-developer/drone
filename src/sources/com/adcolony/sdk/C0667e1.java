package com.adcolony.sdk;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.adcolony.sdk.e1 */
/* loaded from: classes.dex */
class C0667e1 {

    /* renamed from: a */
    private final JSONArray f468a;

    C0667e1() {
        this(new JSONArray());
    }

    /* renamed from: a */
    Object m430a(int i2) throws JSONException {
        return this.f468a.get(i2);
    }

    /* renamed from: b */
    int m434b(int i2) throws JSONException {
        return this.f468a.getInt(i2);
    }

    /* renamed from: c */
    C0670f1 m436c(int i2) {
        C0670f1 c0670f1;
        synchronized (this.f468a) {
            JSONObject optJSONObject = this.f468a.optJSONObject(i2);
            c0670f1 = optJSONObject != null ? new C0670f1(optJSONObject) : new C0670f1();
        }
        return c0670f1;
    }

    /* renamed from: d */
    String m438d(int i2) {
        String optString;
        synchronized (this.f468a) {
            optString = this.f468a.optString(i2);
        }
        return optString;
    }

    /* renamed from: e */
    String m440e(int i2) {
        synchronized (this.f468a) {
            if (!this.f468a.isNull(i2)) {
                Object opt = this.f468a.opt(i2);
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

    /* renamed from: f */
    C0667e1 m441f(int i2) {
        synchronized (this.f468a) {
            this.f468a.put(i2);
        }
        return this;
    }

    public String toString() {
        String jSONArray;
        synchronized (this.f468a) {
            jSONArray = this.f468a.toString();
        }
        return jSONArray;
    }

    C0667e1(String str) throws JSONException {
        this(new JSONArray(str));
    }

    /* renamed from: a */
    C0667e1 m429a(C0670f1 c0670f1) {
        synchronized (this.f468a) {
            this.f468a.put(c0670f1.m464a());
        }
        return this;
    }

    /* renamed from: b */
    C0667e1 m435b(String str) {
        synchronized (this.f468a) {
            this.f468a.put(str);
        }
        return this;
    }

    C0667e1(JSONArray jSONArray) throws NullPointerException {
        jSONArray.getClass();
        this.f468a = jSONArray;
    }

    /* renamed from: d */
    String[] m439d() {
        String[] strArr;
        synchronized (this.f468a) {
            strArr = new String[this.f468a.length()];
            for (int i2 = 0; i2 < this.f468a.length(); i2++) {
                strArr[i2] = m438d(i2);
            }
        }
        return strArr;
    }

    /* renamed from: a */
    boolean m432a(String str) {
        boolean z;
        synchronized (this.f468a) {
            z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= this.f468a.length()) {
                    break;
                }
                if (m438d(i2).equals(str)) {
                    z = true;
                    break;
                }
                i2++;
            }
        }
        return z;
    }

    /* renamed from: b */
    int m433b() {
        return this.f468a.length();
    }

    /* renamed from: c */
    C0670f1[] m437c() {
        C0670f1[] c0670f1Arr;
        synchronized (this.f468a) {
            c0670f1Arr = new C0670f1[this.f468a.length()];
            for (int i2 = 0; i2 < this.f468a.length(); i2++) {
                c0670f1Arr[i2] = m436c(i2);
            }
        }
        return c0670f1Arr;
    }

    /* renamed from: a */
    JSONArray m431a() {
        return this.f468a;
    }
}
