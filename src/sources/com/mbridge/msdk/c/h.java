package com.mbridge.msdk.c;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.ads.mediation.pangle.PangleConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: UnitSetting.java */
/* loaded from: classes3.dex */
public final class h {
    private int A;
    private int B;
    private int C;
    private int M;
    private int N;

    /* renamed from: a, reason: collision with root package name */
    private int f12340a;

    /* renamed from: b, reason: collision with root package name */
    private int f12341b;

    /* renamed from: c, reason: collision with root package name */
    private int f12342c;

    /* renamed from: e, reason: collision with root package name */
    private String f12344e;

    /* renamed from: f, reason: collision with root package name */
    private String f12345f;

    /* renamed from: g, reason: collision with root package name */
    private List<Integer> f12346g;

    /* renamed from: h, reason: collision with root package name */
    private long f12347h;

    /* renamed from: j, reason: collision with root package name */
    private List<Integer> f12349j;

    /* renamed from: k, reason: collision with root package name */
    private int f12350k;

    /* renamed from: l, reason: collision with root package name */
    private int f12351l;

    /* renamed from: m, reason: collision with root package name */
    private int f12352m;

    /* renamed from: n, reason: collision with root package name */
    private int f12353n;

    /* renamed from: o, reason: collision with root package name */
    private String f12354o;

    /* renamed from: p, reason: collision with root package name */
    private int f12355p;

    /* renamed from: s, reason: collision with root package name */
    private int f12358s;
    private int t;
    private long u;
    private String v;
    private int w;
    private long x;
    private long y;

    /* renamed from: d, reason: collision with root package name */
    private int f12343d = 30;

    /* renamed from: i, reason: collision with root package name */
    private int f12348i = 1;

    /* renamed from: q, reason: collision with root package name */
    private int f12356q = 1;

    /* renamed from: r, reason: collision with root package name */
    private int f12357r = 5000;
    private int z = 60;
    private String D = "";
    private int E = 10;
    private int F = 60;
    private String G = "";
    private String H = "";
    private String I = "";
    private int J = 1;
    private int K = 100;
    private int L = 0;

    public final String a() {
        return this.G;
    }

    public final String b() {
        return this.I;
    }

    public final void a(int i2) {
        this.B = i2;
    }

    public final void b(int i2) {
        this.C = i2;
    }

    public final int c() {
        return this.z;
    }

    public final int d() {
        return this.A;
    }

    public final int e() {
        return this.N;
    }

    public final int f() {
        return this.K;
    }

    public final int g() {
        return this.L;
    }

    public final int h() {
        return this.M;
    }

    public final long i() {
        return this.u;
    }

    public final int j() {
        return this.f12358s;
    }

    public final void c(int i2) {
        this.f12358s = i2;
    }

    public final int k() {
        return this.t;
    }

    public static h l() {
        return new h();
    }

    public final int m() {
        return this.f12353n;
    }

    public final int n() {
        return this.f12356q;
    }

    public final int o() {
        return this.f12357r;
    }

    public final int p() {
        return this.f12351l;
    }

    public final int q() {
        return this.f12352m;
    }

    public final String toString() {
        List<Integer> list = this.f12346g;
        String str = "";
        if (list != null && list.size() > 0) {
            Iterator<Integer> it = this.f12346g.iterator();
            while (it.hasNext()) {
                str = str + it.next() + ",";
            }
        }
        return "offset = " + this.f12348i + " unitId = " + this.f12344e + " fbPlacementId = " + this.f12345f + str;
    }

    public final void a(String str) {
        this.f12344e = str;
    }

    public final List<Integer> r() {
        return this.f12346g;
    }

    public final List<Integer> s() {
        return this.f12349j;
    }

    public static h b(String str) {
        h hVar = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            h hVar2 = new h();
            try {
                JSONObject jSONObject = new JSONObject(str);
                hVar2.f12344e = jSONObject.optString("unitId");
                String optString = jSONObject.optString("ab_id");
                hVar2.G = optString;
                com.mbridge.msdk.foundation.controller.b.f13362c.put(hVar2.f12344e, optString);
                hVar2.I = jSONObject.optString("rid");
                JSONArray optJSONArray = jSONObject.optJSONArray("adSourceList");
                if (optJSONArray != null && optJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                        arrayList.add(Integer.valueOf(optJSONArray.optInt(i2)));
                    }
                    hVar2.f12346g = arrayList;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("ad_source_timeout");
                if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                        arrayList2.add(Integer.valueOf(optJSONArray2.optInt(i3)));
                    }
                    hVar2.f12349j = arrayList2;
                }
                hVar2.f12350k = jSONObject.optInt("tpqn");
                hVar2.f12351l = jSONObject.optInt("aqn");
                hVar2.f12352m = jSONObject.optInt("acn");
                hVar2.f12353n = jSONObject.optInt("wt");
                int i4 = 1;
                hVar2.f12356q = jSONObject.optInt("iscasf", 1);
                hVar2.f12357r = jSONObject.optInt("spmxrt", 5000);
                hVar2.f12347h = jSONObject.optLong("current_time");
                hVar2.f12348i = jSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET);
                hVar2.u = jSONObject.optLong("dlct", 3600L);
                hVar2.f12358s = jSONObject.optInt("autoplay", 0);
                hVar2.t = jSONObject.optInt("dlnet", 2);
                hVar2.v = jSONObject.optString("no_offer");
                hVar2.w = jSONObject.optInt("cb_type");
                hVar2.x = jSONObject.optLong("clct", 86400L);
                hVar2.y = jSONObject.optLong("clcq", 300L);
                hVar2.K = jSONObject.optInt(CampaignEx.JSON_KEY_READY_RATE, 100);
                hVar2.L = jSONObject.optInt("cd_rate", 0);
                hVar2.M = jSONObject.optInt(AppLovinEventTypes.USER_VIEWED_CONTENT, 1);
                hVar2.N = jSONObject.optInt("impt", 0);
                hVar2.f12355p = jSONObject.optInt("icon_type", 1);
                hVar2.f12354o = jSONObject.optString("no_ads_url", "");
                hVar2.f12340a = jSONObject.optInt("playclosebtn_tm", -1);
                hVar2.f12341b = jSONObject.optInt("play_ctdown", 0);
                hVar2.f12342c = jSONObject.optInt("close_alert", 0);
                hVar2.f12343d = jSONObject.optInt("intershowlimit", 30);
                hVar2.z = jSONObject.optInt("refreshFq", 60);
                hVar2.A = jSONObject.optInt("closeBtn", 0);
                int optInt = jSONObject.optInt("tmorl", 1);
                if (optInt <= 2 && optInt > 0) {
                    i4 = optInt;
                }
                hVar2.J = i4;
                hVar2.D = jSONObject.optString(PangleConstants.PLACEMENT_ID, "");
                hVar2.E = jSONObject.optInt("ltafemty", 10);
                hVar2.F = jSONObject.optInt("ltorwc", 60);
                hVar2.H = jSONObject.optString("vtag", "");
                return hVar2;
            } catch (Exception e2) {
                e = e2;
                hVar = hVar2;
                e.printStackTrace();
                return hVar;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public final JSONObject t() {
        JSONObject jSONObject = new JSONObject();
        try {
            List<Integer> list = this.f12346g;
            if (list != null && list.size() > 0) {
                int size = this.f12346g.size();
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < size; i2++) {
                    jSONArray.put(this.f12346g.get(i2));
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            List<Integer> list2 = this.f12349j;
            if (list2 != null && list2.size() > 0) {
                int size2 = this.f12349j.size();
                JSONArray jSONArray2 = new JSONArray();
                for (int i3 = 0; i3 < size2; i3++) {
                    jSONArray2.put(this.f12349j.get(i3));
                }
                jSONObject.put("ad_source_timeout", jSONArray2);
            }
            jSONObject.put("tpqn", this.f12350k);
            jSONObject.put("aqn", this.f12351l);
            jSONObject.put("acn", this.f12352m);
            jSONObject.put("wt", this.f12353n);
            jSONObject.put("current_time", this.f12347h);
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.f12348i);
            jSONObject.put("dlct", this.u);
            jSONObject.put("autoplay", this.f12358s);
            jSONObject.put("dlnet", this.t);
            jSONObject.put("no_offer", this.v);
            jSONObject.put("cb_type", this.w);
            jSONObject.put("clct", this.x);
            jSONObject.put("clcq", this.y);
            jSONObject.put(CampaignEx.JSON_KEY_READY_RATE, this.K);
            jSONObject.put(AppLovinEventTypes.USER_VIEWED_CONTENT, this.M);
            jSONObject.put("impt", this.N);
            jSONObject.put("icon_type", this.f12355p);
            jSONObject.put("no_ads_url", this.f12354o);
            jSONObject.put("playclosebtn_tm", this.f12340a);
            jSONObject.put("play_ctdown", this.f12341b);
            jSONObject.put("close_alert", this.f12342c);
            jSONObject.put("closeBtn", this.A);
            jSONObject.put("refreshFq", this.z);
            jSONObject.put("countdown", this.C);
            jSONObject.put("allowSkip", this.B);
            jSONObject.put("tmorl", this.J);
            jSONObject.put("unitId", this.f12344e);
            jSONObject.put(PangleConstants.PLACEMENT_ID, this.D);
            jSONObject.put("ltafemty", this.E);
            jSONObject.put("ltorwc", this.F);
            jSONObject.put("vtag", this.H);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public final long u() {
        return this.f12347h;
    }

    public final int v() {
        return this.f12348i;
    }

    public static h c(String str) {
        h l2 = l();
        l2.f12358s = 0;
        return l2;
    }

    public static h d(String str) {
        h hVar = new h();
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        arrayList2.add(8);
        hVar.f12348i = 1;
        hVar.f12344e = str;
        hVar.f12346g = arrayList;
        hVar.f12349j = arrayList2;
        hVar.f12350k = 1;
        hVar.f12352m = -2;
        hVar.f12351l = -2;
        hVar.f12353n = 5;
        hVar.u = 3600L;
        hVar.t = 2;
        hVar.f12358s = 1;
        hVar.K = 100;
        hVar.L = 0;
        hVar.M = 1;
        hVar.N = 0;
        hVar.z = 60;
        hVar.E = 10;
        hVar.F = 60;
        return hVar;
    }

    public static h e(String str) {
        h hVar = new h();
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(1);
            hVar.f12346g = arrayList;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(30);
            hVar.f12349j = arrayList2;
            hVar.f12344e = str;
            hVar.f12348i = 1;
            hVar.f12350k = 1;
            hVar.f12352m = -2;
            hVar.f12351l = -2;
            hVar.f12353n = 5;
            hVar.u = 3600L;
            hVar.t = 2;
            hVar.f12358s = 3;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return hVar;
    }

    public static h f(String str) {
        h hVar = new h();
        try {
            hVar.f12344e = str;
            hVar.f12348i = 1;
            hVar.f12350k = 1;
            hVar.f12353n = 5;
            hVar.f12352m = 1;
            hVar.f12351l = 1;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return hVar;
    }

    public final void g(String str) {
        this.D = str;
    }

    public final int w() {
        return this.E;
    }

    public final int x() {
        return this.F;
    }

    public final String y() {
        return this.H;
    }
}
