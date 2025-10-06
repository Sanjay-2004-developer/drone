package com.bytedance.sdk.openadsdk.core.p246g;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VastAdConfig.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.a */
/* loaded from: classes2.dex */
public class C2898a {

    /* renamed from: b */
    C2906b f10981b;

    /* renamed from: c */
    C2910c f10982c;

    /* renamed from: d */
    private String f10983d;

    /* renamed from: e */
    private String f10984e;

    /* renamed from: f */
    private String f10985f;

    /* renamed from: g */
    private String f10986g;

    /* renamed from: h */
    private double f10987h;

    /* renamed from: i */
    private int f10988i;

    /* renamed from: j */
    private int f10989j;

    /* renamed from: k */
    private String f10990k;

    /* renamed from: o */
    private String f10994o;

    /* renamed from: a */
    C2915d f10980a = new C2915d(this);

    /* renamed from: l */
    private final Set<C2921j> f10991l = new HashSet();

    /* renamed from: m */
    private String f10992m = "VAST_ACTION_BUTTON";

    /* renamed from: n */
    private boolean f10993n = false;

    /* renamed from: a */
    public C2915d m15680a() {
        return this.f10980a;
    }

    /* renamed from: b */
    public C2906b m15688b() {
        return this.f10981b;
    }

    /* renamed from: c */
    public C2910c m15691c() {
        return this.f10982c;
    }

    /* renamed from: d */
    public String m15693d() {
        return this.f10983d;
    }

    /* renamed from: e */
    public String m15695e() {
        return this.f10984e;
    }

    /* renamed from: f */
    public String m15697f() {
        return this.f10985f;
    }

    /* renamed from: g */
    public String m15699g() {
        return this.f10986g;
    }

    /* renamed from: a */
    public void m15683a(C2906b c2906b) {
        if (c2906b != null) {
            c2906b.m15776a(this.f10986g);
        }
        this.f10981b = c2906b;
    }

    /* renamed from: a */
    public void m15684a(C2910c c2910c) {
        if (c2910c != null) {
            c2910c.m15776a(this.f10986g);
        }
        this.f10982c = c2910c;
    }

    /* renamed from: a */
    public void m15686a(String str) {
        this.f10983d = str;
    }

    /* renamed from: b */
    public void m15690b(String str) {
        this.f10984e = str;
    }

    /* renamed from: c */
    public void m15692c(String str) {
        this.f10985f = str;
    }

    /* renamed from: d */
    public void m15694d(String str) {
        this.f10986g = str;
    }

    /* renamed from: h */
    public double m15701h() {
        return this.f10987h;
    }

    /* renamed from: a */
    public void m15681a(double d2) {
        this.f10987h = d2;
    }

    /* renamed from: i */
    public String m15702i() {
        C2910c c2910c;
        String str = this.f10985f;
        if (!TextUtils.isEmpty(this.f10994o)) {
            String str2 = this.f10994o;
            this.f10994o = null;
            return str2;
        }
        String str3 = this.f10992m;
        str3.hashCode();
        if (str3.equals("VAST_ICON")) {
            C2906b c2906b = this.f10981b;
            if (c2906b != null && !TextUtils.isEmpty(c2906b.f11064h)) {
                str = this.f10981b.f11064h;
            }
        } else if (str3.equals("VAST_END_CARD") && (c2910c = this.f10982c) != null && !TextUtils.isEmpty(c2910c.f11064h)) {
            str = this.f10982c.f11064h;
        }
        this.f10992m = "VAST_ACTION_BUTTON";
        return str;
    }

    /* renamed from: e */
    public void m15696e(String str) {
        this.f10992m = str;
    }

    /* renamed from: j */
    public JSONObject m15703j() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("videoTrackers", this.f10980a.m15801a());
        C2906b c2906b = this.f10981b;
        if (c2906b != null) {
            jSONObject.put("vastIcon", c2906b.mo15740a());
        }
        C2910c c2910c = this.f10982c;
        if (c2910c != null) {
            jSONObject.put("endCard", c2910c.mo15740a());
        }
        jSONObject.put("title", this.f10983d);
        jSONObject.put("description", this.f10984e);
        jSONObject.put("clickThroughUrl", this.f10985f);
        jSONObject.put("videoUrl", this.f10986g);
        jSONObject.put("videDuration", this.f10987h);
        jSONObject.put("tag", this.f10990k);
        jSONObject.put("videoWidth", this.f10988i);
        jSONObject.put("videoHeight", this.f10989j);
        jSONObject.put("viewabilityVendor", m15679p());
        return jSONObject;
    }

    /* renamed from: p */
    private JSONArray m15679p() {
        JSONArray jSONArray = new JSONArray();
        for (C2921j c2921j : this.f10991l) {
            if (c2921j != null) {
                jSONArray.put(c2921j.m15893d());
            }
        }
        return jSONArray;
    }

    /* renamed from: a */
    public static C2898a m15678a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C2898a c2898a = new C2898a();
        c2898a.f10980a.m15811a(jSONObject.optJSONObject("videoTrackers"));
        c2898a.f10981b = C2906b.m15739a(jSONObject.optJSONObject("vastIcon"));
        c2898a.f10982c = C2910c.m15773b(jSONObject.optJSONObject("endCard"));
        c2898a.f10983d = jSONObject.optString("title");
        c2898a.f10984e = jSONObject.optString("description");
        c2898a.f10985f = jSONObject.optString("clickThroughUrl");
        c2898a.f10986g = jSONObject.optString("videoUrl");
        c2898a.f10987h = jSONObject.optDouble("videDuration");
        c2898a.f10990k = jSONObject.optString("tag");
        c2898a.f10988i = jSONObject.optInt("videoWidth");
        c2898a.f10988i = jSONObject.optInt("videoHeight");
        c2898a.f10991l.addAll(C2921j.m15888a(jSONObject.optJSONArray("viewabilityVendor")));
        return c2898a;
    }

    /* renamed from: a */
    public void m15685a(AbstractC2944q abstractC2944q) {
        this.f10980a.m15806a(abstractC2944q);
        C2906b c2906b = this.f10981b;
        if (c2906b != null) {
            c2906b.m15775a(abstractC2944q);
        }
        C2910c c2910c = this.f10982c;
        if (c2910c != null) {
            c2910c.m15775a(abstractC2944q);
        }
    }

    /* renamed from: k */
    public String m15704k() {
        return this.f10990k;
    }

    /* renamed from: f */
    public void m15698f(String str) {
        this.f10990k = str;
        this.f10980a.m15807a(str);
    }

    /* renamed from: a */
    public void m15682a(int i2) {
        this.f10988i = i2;
    }

    /* renamed from: b */
    public void m15689b(int i2) {
        this.f10989j = i2;
    }

    /* renamed from: l */
    public int m15705l() {
        return this.f10988i;
    }

    /* renamed from: m */
    public int m15706m() {
        return this.f10989j;
    }

    /* renamed from: a */
    public void m15687a(Set<C2921j> set) {
        if (set == null || set.size() <= 0) {
            return;
        }
        this.f10991l.addAll(set);
    }

    /* renamed from: n */
    public Set<C2921j> m15707n() {
        return this.f10991l;
    }

    /* renamed from: g */
    public void m15700g(String str) {
        this.f10994o = str;
    }

    /* renamed from: o */
    public void m15708o() {
        this.f10993n = true;
    }
}
