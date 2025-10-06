package com.apm.insight.p020l;

import com.ironsource.sdk.constants.C7198a;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.apm.insight.l.m */
/* loaded from: classes.dex */
public class C0824m {

    /* renamed from: a */
    final Writer f1334a;

    /* renamed from: b */
    private final List<a> f1335b = new ArrayList();

    /* renamed from: com.apm.insight.l.m$a */
    enum a {
        EMPTY_ARRAY,
        NONEMPTY_ARRAY,
        EMPTY_OBJECT,
        DANGLING_KEY,
        NONEMPTY_OBJECT,
        NULL
    }

    public C0824m(Writer writer) {
        this.f1334a = writer;
    }

    /* renamed from: a */
    private void m1712a(a aVar) {
        this.f1335b.set(r0.size() - 1, aVar);
    }

    /* renamed from: a */
    private void m1713a(JSONArray jSONArray) {
        m1721a();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            m1724a(jSONArray.get(i2));
        }
        m1726b();
    }

    /* renamed from: a */
    public static void m1714a(JSONArray jSONArray, Writer writer) {
        new C0824m(writer).m1713a(jSONArray);
        writer.flush();
    }

    /* renamed from: a */
    private void m1715a(JSONObject jSONObject) {
        m1727c();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            m1725a(next).m1724a(jSONObject.get(next));
        }
        m1728d();
    }

    /* renamed from: a */
    public static void m1716a(JSONObject jSONObject, Writer writer) {
        new C0824m(writer).m1715a(jSONObject);
        writer.flush();
    }

    /* renamed from: b */
    private void m1717b(String str) {
        Writer writer;
        String str2;
        this.f1334a.write("\"");
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '\f') {
                writer = this.f1334a;
                str2 = "\\f";
            } else if (charAt != '\r') {
                if (charAt == '\"' || charAt == '/' || charAt == '\\') {
                    this.f1334a.write(92);
                } else {
                    switch (charAt) {
                        case '\b':
                            writer = this.f1334a;
                            str2 = "\\b";
                            break;
                        case '\t':
                            writer = this.f1334a;
                            str2 = "\\t";
                            break;
                        case '\n':
                            writer = this.f1334a;
                            str2 = "\\n";
                            break;
                        default:
                            if (charAt <= 31) {
                                this.f1334a.write(String.format("\\u%04x", Integer.valueOf(charAt)));
                                break;
                            }
                            break;
                    }
                }
                this.f1334a.write(charAt);
            } else {
                writer = this.f1334a;
                str2 = "\\r";
            }
            writer.write(str2);
        }
        this.f1334a.write("\"");
    }

    /* renamed from: e */
    private a m1718e() {
        return this.f1335b.get(r0.size() - 1);
    }

    /* renamed from: f */
    private void m1719f() {
        a m1718e = m1718e();
        if (m1718e == a.NONEMPTY_OBJECT) {
            this.f1334a.write(44);
        } else if (m1718e != a.EMPTY_OBJECT) {
            throw new JSONException("Nesting problem");
        }
        m1712a(a.DANGLING_KEY);
    }

    /* renamed from: g */
    private void m1720g() {
        a aVar;
        if (this.f1335b.isEmpty()) {
            return;
        }
        a m1718e = m1718e();
        if (m1718e == a.EMPTY_ARRAY) {
            aVar = a.NONEMPTY_ARRAY;
        } else if (m1718e == a.NONEMPTY_ARRAY) {
            this.f1334a.write(44);
            return;
        } else if (m1718e != a.DANGLING_KEY) {
            if (m1718e != a.NULL) {
                throw new JSONException("Nesting problem");
            }
            return;
        } else {
            this.f1334a.write(":");
            aVar = a.NONEMPTY_OBJECT;
        }
        m1712a(aVar);
    }

    /* renamed from: a */
    public C0824m m1721a() {
        return m1723a(a.EMPTY_ARRAY, C7198a.i.f17667d);
    }

    /* renamed from: a */
    C0824m m1722a(a aVar, a aVar2, String str) {
        m1718e();
        this.f1335b.remove(r1.size() - 1);
        this.f1334a.write(str);
        return this;
    }

    /* renamed from: a */
    C0824m m1723a(a aVar, String str) {
        m1720g();
        this.f1335b.add(aVar);
        this.f1334a.write(str);
        return this;
    }

    /* renamed from: a */
    public C0824m m1724a(Object obj) {
        Writer writer;
        String numberToString;
        if (obj instanceof JSONArray) {
            m1713a((JSONArray) obj);
            return this;
        }
        if (obj instanceof JSONObject) {
            m1715a((JSONObject) obj);
            return this;
        }
        m1720g();
        if (obj == null || obj == JSONObject.NULL) {
            this.f1334a.write("null");
        } else {
            if (obj instanceof Boolean) {
                writer = this.f1334a;
                numberToString = String.valueOf(obj);
            } else if (obj instanceof Number) {
                writer = this.f1334a;
                numberToString = JSONObject.numberToString((Number) obj);
            } else {
                m1717b(obj.toString());
            }
            writer.write(numberToString);
        }
        return this;
    }

    /* renamed from: a */
    public C0824m m1725a(String str) {
        m1719f();
        m1717b(str);
        return this;
    }

    /* renamed from: b */
    public C0824m m1726b() {
        return m1722a(a.EMPTY_ARRAY, a.NONEMPTY_ARRAY, C7198a.i.f17669e);
    }

    /* renamed from: c */
    public C0824m m1727c() {
        return m1723a(a.EMPTY_OBJECT, "{");
    }

    /* renamed from: d */
    public C0824m m1728d() {
        return m1722a(a.EMPTY_OBJECT, a.NONEMPTY_OBJECT, "}");
    }

    public String toString() {
        return "";
    }
}
