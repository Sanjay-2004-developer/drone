package com.bytedance.sdk.component.adexpress.dynamic.p169b;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DynamicLayoutUnit.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.b.h */
/* loaded from: classes2.dex */
public class C2206h {

    /* renamed from: a */
    private String f7316a;

    /* renamed from: b */
    private float f7317b;

    /* renamed from: c */
    private float f7318c;

    /* renamed from: d */
    private float f7319d;

    /* renamed from: e */
    private float f7320e;

    /* renamed from: f */
    private float f7321f;

    /* renamed from: g */
    private float f7322g;

    /* renamed from: h */
    private float f7323h;

    /* renamed from: i */
    private C2203e f7324i;

    /* renamed from: j */
    private List<C2206h> f7325j;

    /* renamed from: k */
    private C2206h f7326k;

    /* renamed from: l */
    private List<List<C2206h>> f7327l;

    /* renamed from: m */
    private String f7328m;

    /* renamed from: n */
    private Map<Integer, String> f7329n = new HashMap();

    /* renamed from: a */
    public String m11938a() {
        return this.f7328m;
    }

    /* renamed from: a */
    public void m11943a(String str) {
        this.f7328m = str;
    }

    /* renamed from: b */
    public Map<Integer, String> m11946b() {
        return this.f7329n;
    }

    /* renamed from: a */
    public void m11945a(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    this.f7329n.put(Integer.valueOf(optJSONObject.optInt("id")), optJSONObject.optString("value"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c */
    public String m11950c() {
        return this.f7316a;
    }

    /* renamed from: b */
    public void m11948b(String str) {
        this.f7316a = str;
    }

    /* renamed from: d */
    public float m11953d() {
        return this.f7319d;
    }

    /* renamed from: a */
    public void m11940a(float f2) {
        this.f7319d = f2;
    }

    /* renamed from: e */
    public float m11955e() {
        return this.f7320e;
    }

    /* renamed from: b */
    public void m11947b(float f2) {
        this.f7320e = f2;
    }

    /* renamed from: f */
    public float m11957f() {
        return this.f7317b;
    }

    /* renamed from: c */
    public void m11951c(float f2) {
        this.f7317b = f2;
    }

    /* renamed from: g */
    public float m11959g() {
        return this.f7318c;
    }

    /* renamed from: d */
    public void m11954d(float f2) {
        this.f7318c = f2;
    }

    /* renamed from: h */
    public float m11961h() {
        return this.f7321f;
    }

    /* renamed from: e */
    public void m11956e(float f2) {
        this.f7321f = f2;
    }

    /* renamed from: i */
    public float m11962i() {
        return this.f7322g;
    }

    /* renamed from: f */
    public void m11958f(float f2) {
        this.f7322g = f2;
    }

    /* renamed from: g */
    public void m11960g(float f2) {
        this.f7323h = f2;
    }

    /* renamed from: j */
    public C2203e m11963j() {
        return this.f7324i;
    }

    /* renamed from: a */
    public void m11941a(C2203e c2203e) {
        this.f7324i = c2203e;
    }

    /* renamed from: k */
    public List<C2206h> m11964k() {
        return this.f7325j;
    }

    /* renamed from: a */
    public void m11944a(List<C2206h> list) {
        this.f7325j = list;
    }

    /* renamed from: a */
    public void m11942a(C2206h c2206h) {
        this.f7326k = c2206h;
    }

    /* renamed from: l */
    public C2206h m11965l() {
        return this.f7326k;
    }

    /* renamed from: m */
    public int m11966m() {
        C2204f m11700e = this.f7324i.m11700e();
        return m11700e.m11727R() + m11700e.m11728S();
    }

    /* renamed from: n */
    public int m11967n() {
        C2204f m11700e = this.f7324i.m11700e();
        return m11700e.m11725P() + m11700e.m11726Q();
    }

    /* renamed from: o */
    public float m11968o() {
        C2204f m11700e = this.f7324i.m11700e();
        return m11966m() + m11700e.m11845o() + m11700e.m11849p() + (m11700e.m11833l() * 2.0f);
    }

    /* renamed from: p */
    public float m11969p() {
        C2204f m11700e = this.f7324i.m11700e();
        return m11967n() + m11700e.m11852q() + m11700e.m11841n() + (m11700e.m11833l() * 2.0f);
    }

    /* renamed from: b */
    public void m11949b(List<List<C2206h>> list) {
        this.f7327l = list;
    }

    /* renamed from: q */
    public List<List<C2206h>> m11970q() {
        return this.f7327l;
    }

    /* renamed from: r */
    public boolean m11971r() {
        List<C2206h> list = this.f7325j;
        return list == null || list.size() <= 0;
    }

    /* renamed from: s */
    public void m11972s() {
        List<List<C2206h>> list = this.f7327l;
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (List<C2206h> list2 : this.f7327l) {
            if (list2 != null && list2.size() > 0) {
                arrayList.add(list2);
            }
        }
        this.f7327l = arrayList;
    }

    /* renamed from: t */
    public boolean m11973t() {
        return TextUtils.equals(this.f7324i.m11700e().m11705A(), "flex");
    }

    /* renamed from: u */
    public String m11974u() {
        return this.f7324i.m11700e().m11870w();
    }

    /* renamed from: c */
    public void m11952c(String str) {
        this.f7324i.m11700e().m11808f(str);
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.f7316a + "', x=" + this.f7317b + ", y=" + this.f7318c + ", width=" + this.f7321f + ", height=" + this.f7322g + ", remainWidth=" + this.f7323h + ", rootBrick=" + this.f7324i + ", childrenBrickUnits=" + this.f7325j + AbstractJsonLexerKt.END_OBJ;
    }

    /* renamed from: v */
    public boolean m11975v() {
        return this.f7324i.m11700e().m11762al() < 0 || this.f7324i.m11700e().m11763am() < 0 || this.f7324i.m11700e().m11760aj() < 0 || this.f7324i.m11700e().m11761ak() < 0;
    }

    /* renamed from: a */
    public String m11939a(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7324i.m11694b());
        sb.append(":");
        sb.append(this.f7316a);
        if (this.f7324i.m11700e() != null) {
            sb.append(":");
            sb.append(this.f7324i.m11700e().m11773aw());
        }
        sb.append(":");
        sb.append(i2);
        return sb.toString();
    }
}
