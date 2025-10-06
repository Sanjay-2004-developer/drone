package com.bytedance.sdk.component.adexpress.dynamic.b;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DynamicLayoutUnit.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private String f2694a;

    /* renamed from: b, reason: collision with root package name */
    private float f2695b;

    /* renamed from: c, reason: collision with root package name */
    private float f2696c;

    /* renamed from: d, reason: collision with root package name */
    private float f2697d;

    /* renamed from: e, reason: collision with root package name */
    private float f2698e;

    /* renamed from: f, reason: collision with root package name */
    private float f2699f;

    /* renamed from: g, reason: collision with root package name */
    private float f2700g;

    /* renamed from: h, reason: collision with root package name */
    private float f2701h;

    /* renamed from: i, reason: collision with root package name */
    private e f2702i;

    /* renamed from: j, reason: collision with root package name */
    private List<h> f2703j;

    /* renamed from: k, reason: collision with root package name */
    private h f2704k;

    /* renamed from: l, reason: collision with root package name */
    private List<List<h>> f2705l;

    /* renamed from: m, reason: collision with root package name */
    private String f2706m;

    /* renamed from: n, reason: collision with root package name */
    private Map<Integer, String> f2707n = new HashMap();

    public String a() {
        return this.f2706m;
    }

    public void a(String str) {
        this.f2706m = str;
    }

    public Map<Integer, String> b() {
        return this.f2707n;
    }

    public void a(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    this.f2707n.put(Integer.valueOf(optJSONObject.optInt("id")), optJSONObject.optString("value"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public String c() {
        return this.f2694a;
    }

    public void b(String str) {
        this.f2694a = str;
    }

    public float d() {
        return this.f2697d;
    }

    public void a(float f2) {
        this.f2697d = f2;
    }

    public float e() {
        return this.f2698e;
    }

    public void b(float f2) {
        this.f2698e = f2;
    }

    public float f() {
        return this.f2695b;
    }

    public void c(float f2) {
        this.f2695b = f2;
    }

    public float g() {
        return this.f2696c;
    }

    public void d(float f2) {
        this.f2696c = f2;
    }

    public float h() {
        return this.f2699f;
    }

    public void e(float f2) {
        this.f2699f = f2;
    }

    public float i() {
        return this.f2700g;
    }

    public void f(float f2) {
        this.f2700g = f2;
    }

    public void g(float f2) {
        this.f2701h = f2;
    }

    public e j() {
        return this.f2702i;
    }

    public void a(e eVar) {
        this.f2702i = eVar;
    }

    public List<h> k() {
        return this.f2703j;
    }

    public void a(List<h> list) {
        this.f2703j = list;
    }

    public void a(h hVar) {
        this.f2704k = hVar;
    }

    public h l() {
        return this.f2704k;
    }

    public int m() {
        f e2 = this.f2702i.e();
        return e2.R() + e2.S();
    }

    public int n() {
        f e2 = this.f2702i.e();
        return e2.P() + e2.Q();
    }

    public float o() {
        f e2 = this.f2702i.e();
        return m() + e2.o() + e2.p() + (e2.l() * 2.0f);
    }

    public float p() {
        f e2 = this.f2702i.e();
        return n() + e2.q() + e2.n() + (e2.l() * 2.0f);
    }

    public void b(List<List<h>> list) {
        this.f2705l = list;
    }

    public List<List<h>> q() {
        return this.f2705l;
    }

    public boolean r() {
        List<h> list = this.f2703j;
        return list == null || list.size() <= 0;
    }

    public void s() {
        List<List<h>> list = this.f2705l;
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (List<h> list2 : this.f2705l) {
            if (list2 != null && list2.size() > 0) {
                arrayList.add(list2);
            }
        }
        this.f2705l = arrayList;
    }

    public boolean t() {
        return TextUtils.equals(this.f2702i.e().A(), "flex");
    }

    public String u() {
        return this.f2702i.e().w();
    }

    public void c(String str) {
        this.f2702i.e().f(str);
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.f2694a + "', x=" + this.f2695b + ", y=" + this.f2696c + ", width=" + this.f2699f + ", height=" + this.f2700g + ", remainWidth=" + this.f2701h + ", rootBrick=" + this.f2702i + ", childrenBrickUnits=" + this.f2703j + AbstractJsonLexerKt.END_OBJ;
    }

    public boolean v() {
        return this.f2702i.e().al() < 0 || this.f2702i.e().am() < 0 || this.f2702i.e().aj() < 0 || this.f2702i.e().ak() < 0;
    }

    public String a(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2702i.b());
        sb.append(":");
        sb.append(this.f2694a);
        if (this.f2702i.e() != null) {
            sb.append(":");
            sb.append(this.f2702i.e().aw());
        }
        sb.append(":");
        sb.append(i2);
        return sb.toString();
    }
}
