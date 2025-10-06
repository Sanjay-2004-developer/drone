package com.apm.insight.l;

import com.ironsource.sdk.constants.a;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    final Writer f1171a;

    /* renamed from: b, reason: collision with root package name */
    private final List<a> f1172b = new ArrayList();

    enum a {
        EMPTY_ARRAY,
        NONEMPTY_ARRAY,
        EMPTY_OBJECT,
        DANGLING_KEY,
        NONEMPTY_OBJECT,
        NULL
    }

    public m(Writer writer) {
        this.f1171a = writer;
    }

    private void a(a aVar) {
        this.f1172b.set(r0.size() - 1, aVar);
    }

    private void a(JSONArray jSONArray) {
        a();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            a(jSONArray.get(i2));
        }
        b();
    }

    public static void a(JSONArray jSONArray, Writer writer) {
        new m(writer).a(jSONArray);
        writer.flush();
    }

    private void a(JSONObject jSONObject) {
        c();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            a(next).a(jSONObject.get(next));
        }
        d();
    }

    public static void a(JSONObject jSONObject, Writer writer) {
        new m(writer).a(jSONObject);
        writer.flush();
    }

    private void b(String str) {
        Writer writer;
        String str2;
        this.f1171a.write("\"");
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '\f') {
                writer = this.f1171a;
                str2 = "\\f";
            } else if (charAt != '\r') {
                if (charAt == '\"' || charAt == '/' || charAt == '\\') {
                    this.f1171a.write(92);
                } else {
                    switch (charAt) {
                        case '\b':
                            writer = this.f1171a;
                            str2 = "\\b";
                            break;
                        case '\t':
                            writer = this.f1171a;
                            str2 = "\\t";
                            break;
                        case '\n':
                            writer = this.f1171a;
                            str2 = "\\n";
                            break;
                        default:
                            if (charAt <= 31) {
                                this.f1171a.write(String.format("\\u%04x", Integer.valueOf(charAt)));
                                break;
                            }
                            break;
                    }
                }
                this.f1171a.write(charAt);
            } else {
                writer = this.f1171a;
                str2 = "\\r";
            }
            writer.write(str2);
        }
        this.f1171a.write("\"");
    }

    private a e() {
        return this.f1172b.get(r0.size() - 1);
    }

    private void f() {
        a e2 = e();
        if (e2 == a.NONEMPTY_OBJECT) {
            this.f1171a.write(44);
        } else if (e2 != a.EMPTY_OBJECT) {
            throw new JSONException("Nesting problem");
        }
        a(a.DANGLING_KEY);
    }

    private void g() {
        a aVar;
        if (this.f1172b.isEmpty()) {
            return;
        }
        a e2 = e();
        if (e2 == a.EMPTY_ARRAY) {
            aVar = a.NONEMPTY_ARRAY;
        } else if (e2 == a.NONEMPTY_ARRAY) {
            this.f1171a.write(44);
            return;
        } else if (e2 != a.DANGLING_KEY) {
            if (e2 != a.NULL) {
                throw new JSONException("Nesting problem");
            }
            return;
        } else {
            this.f1171a.write(":");
            aVar = a.NONEMPTY_OBJECT;
        }
        a(aVar);
    }

    public m a() {
        return a(a.EMPTY_ARRAY, a.i.f11175d);
    }

    m a(a aVar, a aVar2, String str) {
        e();
        this.f1172b.remove(r1.size() - 1);
        this.f1171a.write(str);
        return this;
    }

    m a(a aVar, String str) {
        g();
        this.f1172b.add(aVar);
        this.f1171a.write(str);
        return this;
    }

    public m a(Object obj) {
        Writer writer;
        String numberToString;
        if (obj instanceof JSONArray) {
            a((JSONArray) obj);
            return this;
        }
        if (obj instanceof JSONObject) {
            a((JSONObject) obj);
            return this;
        }
        g();
        if (obj == null || obj == JSONObject.NULL) {
            this.f1171a.write("null");
        } else {
            if (obj instanceof Boolean) {
                writer = this.f1171a;
                numberToString = String.valueOf(obj);
            } else if (obj instanceof Number) {
                writer = this.f1171a;
                numberToString = JSONObject.numberToString((Number) obj);
            } else {
                b(obj.toString());
            }
            writer.write(numberToString);
        }
        return this;
    }

    public m a(String str) {
        f();
        b(str);
        return this;
    }

    public m b() {
        return a(a.EMPTY_ARRAY, a.NONEMPTY_ARRAY, a.i.f11176e);
    }

    public m c() {
        return a(a.EMPTY_OBJECT, "{");
    }

    public m d() {
        return a(a.EMPTY_OBJECT, a.NONEMPTY_OBJECT, "}");
    }

    public String toString() {
        return "";
    }
}
