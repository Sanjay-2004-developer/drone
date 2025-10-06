package com.mbridge.msdk.p312c;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.ads.mediation.pangle.PangleConstants;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: UnitSetting.java */
/* renamed from: com.mbridge.msdk.c.h */
/* loaded from: classes3.dex */
public final class C7356h {

    /* renamed from: A */
    private int f19076A;

    /* renamed from: B */
    private int f19077B;

    /* renamed from: C */
    private int f19078C;

    /* renamed from: M */
    private int f19088M;

    /* renamed from: N */
    private int f19089N;

    /* renamed from: a */
    private int f19090a;

    /* renamed from: b */
    private int f19091b;

    /* renamed from: c */
    private int f19092c;

    /* renamed from: e */
    private String f19094e;

    /* renamed from: f */
    private String f19095f;

    /* renamed from: g */
    private List<Integer> f19096g;

    /* renamed from: h */
    private long f19097h;

    /* renamed from: j */
    private List<Integer> f19099j;

    /* renamed from: k */
    private int f19100k;

    /* renamed from: l */
    private int f19101l;

    /* renamed from: m */
    private int f19102m;

    /* renamed from: n */
    private int f19103n;

    /* renamed from: o */
    private String f19104o;

    /* renamed from: p */
    private int f19105p;

    /* renamed from: s */
    private int f19108s;

    /* renamed from: t */
    private int f19109t;

    /* renamed from: u */
    private long f19110u;

    /* renamed from: v */
    private String f19111v;

    /* renamed from: w */
    private int f19112w;

    /* renamed from: x */
    private long f19113x;

    /* renamed from: y */
    private long f19114y;

    /* renamed from: d */
    private int f19093d = 30;

    /* renamed from: i */
    private int f19098i = 1;

    /* renamed from: q */
    private int f19106q = 1;

    /* renamed from: r */
    private int f19107r = 5000;

    /* renamed from: z */
    private int f19115z = 60;

    /* renamed from: D */
    private String f19079D = "";

    /* renamed from: E */
    private int f19080E = 10;

    /* renamed from: F */
    private int f19081F = 60;

    /* renamed from: G */
    private String f19082G = "";

    /* renamed from: H */
    private String f19083H = "";

    /* renamed from: I */
    private String f19084I = "";

    /* renamed from: J */
    private int f19085J = 1;

    /* renamed from: K */
    private int f19086K = 100;

    /* renamed from: L */
    private int f19087L = 0;

    /* renamed from: a */
    public final String m24424a() {
        return this.f19082G;
    }

    /* renamed from: b */
    public final String m24427b() {
        return this.f19084I;
    }

    /* renamed from: a */
    public final void m24425a(int i2) {
        this.f19077B = i2;
    }

    /* renamed from: b */
    public final void m24428b(int i2) {
        this.f19078C = i2;
    }

    /* renamed from: c */
    public final int m24429c() {
        return this.f19115z;
    }

    /* renamed from: d */
    public final int m24431d() {
        return this.f19076A;
    }

    /* renamed from: e */
    public final int m24432e() {
        return this.f19089N;
    }

    /* renamed from: f */
    public final int m24433f() {
        return this.f19086K;
    }

    /* renamed from: g */
    public final int m24434g() {
        return this.f19087L;
    }

    /* renamed from: h */
    public final int m24436h() {
        return this.f19088M;
    }

    /* renamed from: i */
    public final long m24437i() {
        return this.f19110u;
    }

    /* renamed from: j */
    public final int m24438j() {
        return this.f19108s;
    }

    /* renamed from: c */
    public final void m24430c(int i2) {
        this.f19108s = i2;
    }

    /* renamed from: k */
    public final int m24439k() {
        return this.f19109t;
    }

    /* renamed from: l */
    public static C7356h m24423l() {
        return new C7356h();
    }

    /* renamed from: m */
    public final int m24440m() {
        return this.f19103n;
    }

    /* renamed from: n */
    public final int m24441n() {
        return this.f19106q;
    }

    /* renamed from: o */
    public final int m24442o() {
        return this.f19107r;
    }

    /* renamed from: p */
    public final int m24443p() {
        return this.f19101l;
    }

    /* renamed from: q */
    public final int m24444q() {
        return this.f19102m;
    }

    public final String toString() {
        List<Integer> list = this.f19096g;
        String str = "";
        if (list != null && list.size() > 0) {
            Iterator<Integer> it = this.f19096g.iterator();
            while (it.hasNext()) {
                str = str + it.next() + ",";
            }
        }
        return "offset = " + this.f19098i + " unitId = " + this.f19094e + " fbPlacementId = " + this.f19095f + str;
    }

    /* renamed from: a */
    public final void m24426a(String str) {
        this.f19094e = str;
    }

    /* renamed from: r */
    public final List<Integer> m24445r() {
        return this.f19096g;
    }

    /* renamed from: s */
    public final List<Integer> m24446s() {
        return this.f19099j;
    }

    /* renamed from: b */
    public static C7356h m24418b(String str) {
        C7356h c7356h = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            C7356h c7356h2 = new C7356h();
            try {
                JSONObject jSONObject = new JSONObject(str);
                c7356h2.f19094e = jSONObject.optString("unitId");
                String optString = jSONObject.optString("ab_id");
                c7356h2.f19082G = optString;
                C7535b.f20180c.put(c7356h2.f19094e, optString);
                c7356h2.f19084I = jSONObject.optString("rid");
                JSONArray optJSONArray = jSONObject.optJSONArray("adSourceList");
                if (optJSONArray != null && optJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                        arrayList.add(Integer.valueOf(optJSONArray.optInt(i2)));
                    }
                    c7356h2.f19096g = arrayList;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("ad_source_timeout");
                if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                        arrayList2.add(Integer.valueOf(optJSONArray2.optInt(i3)));
                    }
                    c7356h2.f19099j = arrayList2;
                }
                c7356h2.f19100k = jSONObject.optInt("tpqn");
                c7356h2.f19101l = jSONObject.optInt("aqn");
                c7356h2.f19102m = jSONObject.optInt("acn");
                c7356h2.f19103n = jSONObject.optInt("wt");
                int i4 = 1;
                c7356h2.f19106q = jSONObject.optInt("iscasf", 1);
                c7356h2.f19107r = jSONObject.optInt("spmxrt", 5000);
                c7356h2.f19097h = jSONObject.optLong("current_time");
                c7356h2.f19098i = jSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET);
                c7356h2.f19110u = jSONObject.optLong("dlct", 3600L);
                c7356h2.f19108s = jSONObject.optInt("autoplay", 0);
                c7356h2.f19109t = jSONObject.optInt("dlnet", 2);
                c7356h2.f19111v = jSONObject.optString("no_offer");
                c7356h2.f19112w = jSONObject.optInt("cb_type");
                c7356h2.f19113x = jSONObject.optLong("clct", 86400L);
                c7356h2.f19114y = jSONObject.optLong("clcq", 300L);
                c7356h2.f19086K = jSONObject.optInt(CampaignEx.JSON_KEY_READY_RATE, 100);
                c7356h2.f19087L = jSONObject.optInt("cd_rate", 0);
                c7356h2.f19088M = jSONObject.optInt(AppLovinEventTypes.USER_VIEWED_CONTENT, 1);
                c7356h2.f19089N = jSONObject.optInt("impt", 0);
                c7356h2.f19105p = jSONObject.optInt("icon_type", 1);
                c7356h2.f19104o = jSONObject.optString("no_ads_url", "");
                c7356h2.f19090a = jSONObject.optInt("playclosebtn_tm", -1);
                c7356h2.f19091b = jSONObject.optInt("play_ctdown", 0);
                c7356h2.f19092c = jSONObject.optInt("close_alert", 0);
                c7356h2.f19093d = jSONObject.optInt("intershowlimit", 30);
                c7356h2.f19115z = jSONObject.optInt("refreshFq", 60);
                c7356h2.f19076A = jSONObject.optInt("closeBtn", 0);
                int optInt = jSONObject.optInt("tmorl", 1);
                if (optInt <= 2 && optInt > 0) {
                    i4 = optInt;
                }
                c7356h2.f19085J = i4;
                c7356h2.f19079D = jSONObject.optString(PangleConstants.PLACEMENT_ID, "");
                c7356h2.f19080E = jSONObject.optInt("ltafemty", 10);
                c7356h2.f19081F = jSONObject.optInt("ltorwc", 60);
                c7356h2.f19083H = jSONObject.optString("vtag", "");
                return c7356h2;
            } catch (Exception e2) {
                e = e2;
                c7356h = c7356h2;
                e.printStackTrace();
                return c7356h;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* renamed from: t */
    public final JSONObject m24447t() {
        JSONObject jSONObject = new JSONObject();
        try {
            List<Integer> list = this.f19096g;
            if (list != null && list.size() > 0) {
                int size = this.f19096g.size();
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < size; i2++) {
                    jSONArray.put(this.f19096g.get(i2));
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            List<Integer> list2 = this.f19099j;
            if (list2 != null && list2.size() > 0) {
                int size2 = this.f19099j.size();
                JSONArray jSONArray2 = new JSONArray();
                for (int i3 = 0; i3 < size2; i3++) {
                    jSONArray2.put(this.f19099j.get(i3));
                }
                jSONObject.put("ad_source_timeout", jSONArray2);
            }
            jSONObject.put("tpqn", this.f19100k);
            jSONObject.put("aqn", this.f19101l);
            jSONObject.put("acn", this.f19102m);
            jSONObject.put("wt", this.f19103n);
            jSONObject.put("current_time", this.f19097h);
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.f19098i);
            jSONObject.put("dlct", this.f19110u);
            jSONObject.put("autoplay", this.f19108s);
            jSONObject.put("dlnet", this.f19109t);
            jSONObject.put("no_offer", this.f19111v);
            jSONObject.put("cb_type", this.f19112w);
            jSONObject.put("clct", this.f19113x);
            jSONObject.put("clcq", this.f19114y);
            jSONObject.put(CampaignEx.JSON_KEY_READY_RATE, this.f19086K);
            jSONObject.put(AppLovinEventTypes.USER_VIEWED_CONTENT, this.f19088M);
            jSONObject.put("impt", this.f19089N);
            jSONObject.put("icon_type", this.f19105p);
            jSONObject.put("no_ads_url", this.f19104o);
            jSONObject.put("playclosebtn_tm", this.f19090a);
            jSONObject.put("play_ctdown", this.f19091b);
            jSONObject.put("close_alert", this.f19092c);
            jSONObject.put("closeBtn", this.f19076A);
            jSONObject.put("refreshFq", this.f19115z);
            jSONObject.put("countdown", this.f19078C);
            jSONObject.put("allowSkip", this.f19077B);
            jSONObject.put("tmorl", this.f19085J);
            jSONObject.put("unitId", this.f19094e);
            jSONObject.put(PangleConstants.PLACEMENT_ID, this.f19079D);
            jSONObject.put("ltafemty", this.f19080E);
            jSONObject.put("ltorwc", this.f19081F);
            jSONObject.put("vtag", this.f19083H);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: u */
    public final long m24448u() {
        return this.f19097h;
    }

    /* renamed from: v */
    public final int m24449v() {
        return this.f19098i;
    }

    /* renamed from: c */
    public static C7356h m24419c(String str) {
        C7356h m24423l = m24423l();
        m24423l.f19108s = 0;
        return m24423l;
    }

    /* renamed from: d */
    public static C7356h m24420d(String str) {
        C7356h c7356h = new C7356h();
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        arrayList2.add(8);
        c7356h.f19098i = 1;
        c7356h.f19094e = str;
        c7356h.f19096g = arrayList;
        c7356h.f19099j = arrayList2;
        c7356h.f19100k = 1;
        c7356h.f19102m = -2;
        c7356h.f19101l = -2;
        c7356h.f19103n = 5;
        c7356h.f19110u = 3600L;
        c7356h.f19109t = 2;
        c7356h.f19108s = 1;
        c7356h.f19086K = 100;
        c7356h.f19087L = 0;
        c7356h.f19088M = 1;
        c7356h.f19089N = 0;
        c7356h.f19115z = 60;
        c7356h.f19080E = 10;
        c7356h.f19081F = 60;
        return c7356h;
    }

    /* renamed from: e */
    public static C7356h m24421e(String str) {
        C7356h c7356h = new C7356h();
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(1);
            c7356h.f19096g = arrayList;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(30);
            c7356h.f19099j = arrayList2;
            c7356h.f19094e = str;
            c7356h.f19098i = 1;
            c7356h.f19100k = 1;
            c7356h.f19102m = -2;
            c7356h.f19101l = -2;
            c7356h.f19103n = 5;
            c7356h.f19110u = 3600L;
            c7356h.f19109t = 2;
            c7356h.f19108s = 3;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return c7356h;
    }

    /* renamed from: f */
    public static C7356h m24422f(String str) {
        C7356h c7356h = new C7356h();
        try {
            c7356h.f19094e = str;
            c7356h.f19098i = 1;
            c7356h.f19100k = 1;
            c7356h.f19103n = 5;
            c7356h.f19102m = 1;
            c7356h.f19101l = 1;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return c7356h;
    }

    /* renamed from: g */
    public final void m24435g(String str) {
        this.f19079D = str;
    }

    /* renamed from: w */
    public final int m24450w() {
        return this.f19080E;
    }

    /* renamed from: x */
    public final int m24451x() {
        return this.f19081F;
    }

    /* renamed from: y */
    public final String m24452y() {
        return this.f19083H;
    }
}
