package com.mbridge.msdk.videocommon.d;

import android.text.TextUtils;
import com.google.ads.mediation.pangle.PangleConstants;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: RewardUnitSetting.java */
/* loaded from: classes4.dex */
public final class c {
    private static h H;

    /* renamed from: a, reason: collision with root package name */
    public static String f16872a;
    private int F;
    private int I;
    private JSONArray W;

    /* renamed from: b, reason: collision with root package name */
    private String f16873b;

    /* renamed from: c, reason: collision with root package name */
    private String f16874c;

    /* renamed from: d, reason: collision with root package name */
    private List<com.mbridge.msdk.videocommon.b.b> f16875d;

    /* renamed from: e, reason: collision with root package name */
    private long f16876e;
    private ArrayList<Integer> u;

    /* renamed from: f, reason: collision with root package name */
    private int f16877f = -1;

    /* renamed from: g, reason: collision with root package name */
    private int f16878g = 0;

    /* renamed from: h, reason: collision with root package name */
    private int f16879h = 0;

    /* renamed from: i, reason: collision with root package name */
    private int f16880i = 1;

    /* renamed from: j, reason: collision with root package name */
    private int f16881j = 1;

    /* renamed from: k, reason: collision with root package name */
    private int f16882k = 1;

    /* renamed from: l, reason: collision with root package name */
    private int f16883l = 1;

    /* renamed from: m, reason: collision with root package name */
    private int f16884m = 5;

    /* renamed from: n, reason: collision with root package name */
    private int f16885n = 1;

    /* renamed from: o, reason: collision with root package name */
    private int f16886o = 3;

    /* renamed from: p, reason: collision with root package name */
    private int f16887p = 80;

    /* renamed from: q, reason: collision with root package name */
    private int f16888q = 100;

    /* renamed from: r, reason: collision with root package name */
    private int f16889r = 0;

    /* renamed from: s, reason: collision with root package name */
    private double f16890s = 1.0d;
    private int t = -1;
    private int v = 3;
    private int w = 1;
    private int x = 10;
    private int y = 60;
    private int z = 0;
    private int A = 70;
    private int B = 0;
    private int C = -1;
    private int D = -1;
    private int E = -1;
    private int G = 20;
    private int J = 0;
    private int K = 1;
    private String L = "";
    private int M = 1;
    private String N = "";
    private int O = 1;
    private String P = "Virtual Item";
    private String Q = "";
    private String R = "";
    private int S = 0;
    private int T = 1;
    private int U = 60;
    private String V = "";

    public final int a() {
        return this.x;
    }

    public final int b() {
        return this.y;
    }

    public final void a(ArrayList<Integer> arrayList) {
        this.u = arrayList;
    }

    public final int c() {
        return this.z;
    }

    public final void a(int i2) {
        this.z = i2;
    }

    public final int d() {
        return this.B;
    }

    public final void b(int i2) {
        this.B = i2;
    }

    public final int e() {
        return this.C;
    }

    public final void c(int i2) {
        this.C = i2;
    }

    public final int f() {
        return this.D;
    }

    public final void d(int i2) {
        this.D = i2;
    }

    public final int g() {
        return this.E;
    }

    public final void e(int i2) {
        this.E = i2;
    }

    public final int h() {
        return this.f16877f;
    }

    public final int i() {
        return this.f16879h;
    }

    public final String j() {
        return this.V;
    }

    public final String k() {
        return this.Q;
    }

    private void d(String str) {
        this.Q = str;
        com.mbridge.msdk.foundation.controller.b.f13362c.put(this.f16873b, str);
    }

    public final String l() {
        return this.R;
    }

    public final int m() {
        return this.M;
    }

    private void y(int i2) {
        if (i2 <= 0) {
            this.M = 1;
        } else {
            this.M = i2;
        }
    }

    public final String n() {
        return this.P;
    }

    private void e(String str) {
        if (TextUtils.isEmpty(str)) {
            this.P = this.L;
        } else {
            this.P = str;
        }
    }

    public final int o() {
        return this.G;
    }

    public final int p() {
        return this.F;
    }

    public final void f(int i2) {
        this.F = i2;
    }

    public final int q() {
        return this.I;
    }

    public final void g(int i2) {
        this.I = i2;
    }

    public final void h(int i2) {
        this.f16886o = i2;
    }

    public final void i(int i2) {
        this.f16887p = i2;
    }

    public final int r() {
        return this.f16888q;
    }

    public final void j(int i2) {
        this.f16888q = i2;
    }

    public final int s() {
        return this.f16889r;
    }

    public final void k(int i2) {
        this.f16889r = i2;
    }

    public final int t() {
        return this.f16881j;
    }

    public final void l(int i2) {
        this.f16881j = i2;
    }

    public final int u() {
        return this.f16882k;
    }

    public final void m(int i2) {
        this.f16882k = i2;
    }

    public final void n(int i2) {
        this.f16883l = i2;
    }

    public final int v() {
        return this.f16884m;
    }

    public final void o(int i2) {
        this.f16884m = i2;
    }

    public final int w() {
        return this.f16885n;
    }

    public final void p(int i2) {
        this.f16885n = i2;
    }

    public final void q(int i2) {
        this.f16880i = i2;
    }

    public final long x() {
        return this.f16876e;
    }

    public final void a(String str) {
        this.f16873b = str;
    }

    public final List<com.mbridge.msdk.videocommon.b.b> y() {
        return this.f16875d;
    }

    public final void a(List<com.mbridge.msdk.videocommon.b.b> list) {
        this.f16875d = list;
    }

    public final int z() {
        return this.w;
    }

    public final void r(int i2) {
        this.w = i2;
    }

    public final boolean s(int i2) {
        ArrayList<Integer> arrayList = this.u;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        return this.u.contains(Integer.valueOf(i2));
    }

    public final String A() {
        return this.f16874c;
    }

    public final void b(String str) {
        this.f16874c = str;
    }

    public final int B() {
        return this.v;
    }

    public final void t(int i2) {
        this.v = i2;
    }

    public final Queue<Integer> C() {
        LinkedList linkedList;
        Exception e2;
        List<com.mbridge.msdk.videocommon.b.b> list;
        try {
            list = this.f16875d;
        } catch (Exception e3) {
            linkedList = null;
            e2 = e3;
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        linkedList = new LinkedList();
        for (int i2 = 0; i2 < this.f16875d.size(); i2++) {
            try {
                linkedList.add(Integer.valueOf(this.f16875d.get(i2).b()));
            } catch (Exception e4) {
                e2 = e4;
                e2.printStackTrace();
                return linkedList;
            }
        }
        return linkedList;
    }

    public final void u(int i2) {
        this.S = i2;
    }

    public final int D() {
        return this.T;
    }

    public final void v(int i2) {
        this.T = i2;
    }

    public final int E() {
        return this.U;
    }

    public final void w(int i2) {
        this.U = i2;
    }

    public static c c(String str) {
        JSONObject optJSONObject;
        if (H == null) {
            H = h.a(com.mbridge.msdk.foundation.controller.b.d().g());
        }
        c cVar = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String optString = jSONObject.optString("vtag", "");
                String optString2 = jSONObject.optString("rid", "");
                JSONArray optJSONArray = jSONObject.optJSONArray("unitSetting");
                if (optJSONArray == null || (optJSONObject = optJSONArray.optJSONObject(0)) == null) {
                    return null;
                }
                String optString3 = optJSONObject.optString("unitId");
                if (TextUtils.isEmpty(optString3)) {
                    return null;
                }
                c cVar2 = new c();
                try {
                    cVar2.V = optString;
                    cVar2.R = optString2;
                    List<com.mbridge.msdk.videocommon.b.b> a2 = com.mbridge.msdk.videocommon.b.b.a(optJSONObject.optJSONArray("adSourceList"));
                    cVar2.f16873b = optString3;
                    cVar2.f16875d = a2;
                    cVar2.f16880i = optJSONObject.optInt("callbackType");
                    int optInt = optJSONObject.optInt("aqn", 1);
                    if (optInt <= 0) {
                        optInt = 1;
                    }
                    cVar2.f16881j = optInt;
                    int optInt2 = optJSONObject.optInt("acn", 1);
                    if (optInt2 < 0) {
                        optInt2 = 1;
                    }
                    cVar2.f16882k = optInt2;
                    cVar2.f16883l = optJSONObject.optInt("vcn", 5);
                    cVar2.f16884m = optJSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, 5);
                    cVar2.f16885n = optJSONObject.optInt("dlnet", 1);
                    cVar2.I = optJSONObject.optInt("endscreen_type", 2);
                    cVar2.f16886o = optJSONObject.optInt("tv_start", 3);
                    cVar2.f16887p = optJSONObject.optInt("tv_end", 80);
                    cVar2.f16888q = optJSONObject.optInt(CampaignEx.JSON_KEY_READY_RATE, 100);
                    cVar2.f16889r = optJSONObject.optInt("cd_rate", 0);
                    cVar2.f16876e = jSONObject.optLong("current_time");
                    cVar2.z = optJSONObject.optInt("orientation", 0);
                    cVar2.B = optJSONObject.optInt("daily_play_cap", 0);
                    cVar2.C = optJSONObject.optInt("video_skip_time", -1);
                    cVar2.D = optJSONObject.optInt("video_skip_result", 2);
                    cVar2.E = optJSONObject.optInt("video_interactive_type", -1);
                    cVar2.F = optJSONObject.optInt("close_button_delay", 1);
                    cVar2.f16877f = optJSONObject.optInt("playclosebtn_tm", -1);
                    cVar2.f16878g = optJSONObject.optInt("play_ctdown", 0);
                    cVar2.f16879h = optJSONObject.optInt("close_alert", 0);
                    cVar2.G = optJSONObject.optInt("rdrct", 20);
                    cVar2.A = optJSONObject.optInt("load_global_timeout", 70);
                    cVar2.t = optJSONObject.optInt("rfpv", -1);
                    cVar2.f16890s = optJSONObject.optDouble("vdcmp", 1.0d);
                    f16872a = optJSONObject.optString("atzu");
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("atl_type");
                    ArrayList<Integer> arrayList = new ArrayList<>();
                    try {
                        if (optJSONArray2 != null) {
                            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                                arrayList.add(Integer.valueOf(optJSONArray2.getInt(i2)));
                            }
                        } else {
                            arrayList.add(4);
                            arrayList.add(6);
                        }
                        cVar2.u = arrayList;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    int optInt3 = optJSONObject.optInt("atl_dyt", 0);
                    cVar2.v = optInt3 > 0 ? optInt3 : 3;
                    int optInt4 = optJSONObject.optInt("tmorl", 1);
                    if (optInt4 > 2 || optInt4 <= 0) {
                        optInt4 = 1;
                    }
                    cVar2.w = optInt4;
                    cVar2.f16874c = optJSONObject.optString(PangleConstants.PLACEMENT_ID);
                    cVar2.x = optJSONObject.optInt("ltafemty", 10);
                    cVar2.y = optJSONObject.optInt("ltorwc", 60);
                    cVar2.d(optJSONObject.optString("ab_id"));
                    cVar2.J = optJSONObject.optInt(RewardPlus.AMOUNT_MAX, 0);
                    cVar2.K = optJSONObject.optInt(RewardPlus.CALLBACK_RULE, 1);
                    cVar2.L = optJSONObject.optString(RewardPlus.VIRTUAL_CURRENCY, "");
                    cVar2.y(optJSONObject.optInt("amount", 1));
                    cVar2.N = optJSONObject.optString("icon", "");
                    cVar2.O = optJSONObject.optInt(RewardPlus.CURRENCY_ID, 1);
                    cVar2.e(optJSONObject.optString("name", "Virtual Item"));
                    cVar2.T = optJSONObject.optInt("video_error_rule", 1);
                    cVar2.U = optJSONObject.optInt("loadtmo", 60);
                    cVar2.W = optJSONObject.optJSONArray("local_cache_info");
                    return cVar2;
                } catch (Exception e3) {
                    e = e3;
                    cVar = cVar2;
                    e.printStackTrace();
                    return cVar;
                }
            } catch (Exception e4) {
                e = e4;
            }
        }
        return cVar;
    }

    public final JSONObject F() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unitId", this.f16873b);
            jSONObject.put("callbackType", this.f16880i);
            List<com.mbridge.msdk.videocommon.b.b> list = this.f16875d;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.mbridge.msdk.videocommon.b.b bVar : this.f16875d) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", bVar.a());
                    jSONObject2.put("timeout", bVar.b());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            jSONObject.put("aqn", this.f16881j);
            jSONObject.put("acn", this.f16882k);
            jSONObject.put("vcn", this.f16883l);
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.f16884m);
            jSONObject.put("dlnet", this.f16885n);
            jSONObject.put("tv_start", this.f16886o);
            jSONObject.put("tv_end", this.f16887p);
            jSONObject.put(CampaignEx.JSON_KEY_READY_RATE, this.f16888q);
            jSONObject.put("endscreen_type", this.I);
            jSONObject.put("daily_play_cap", this.B);
            jSONObject.put("video_skip_time", this.C);
            jSONObject.put("video_skip_result", this.D);
            jSONObject.put("video_interactive_type", this.E);
            jSONObject.put("orientation", this.z);
            jSONObject.put("close_button_delay", this.F);
            jSONObject.put("playclosebtn_tm", this.f16877f);
            jSONObject.put("play_ctdown", this.f16878g);
            jSONObject.put("close_alert", this.f16879h);
            jSONObject.put("rfpv", this.t);
            jSONObject.put("vdcmp", this.f16890s);
            JSONArray jSONArray2 = new JSONArray();
            ArrayList<Integer> arrayList = this.u;
            if (arrayList != null) {
                if (arrayList.size() > 0) {
                    Iterator<Integer> it = this.u.iterator();
                    while (it.hasNext()) {
                        jSONArray2.put(it.next());
                    }
                }
                jSONObject.put("atl_type", jSONArray2);
            }
            jSONObject.put("atl_dyt", this.v);
            jSONObject.put("tmorl", this.w);
            jSONObject.put(PangleConstants.PLACEMENT_ID, this.f16874c);
            jSONObject.put("ltafemty", this.x);
            jSONObject.put("ltorwc", this.y);
            jSONObject.put(RewardPlus.AMOUNT_MAX, this.J);
            jSONObject.put(RewardPlus.CALLBACK_RULE, this.K);
            jSONObject.put(RewardPlus.VIRTUAL_CURRENCY, this.L);
            jSONObject.put("amount", this.M);
            jSONObject.put("icon", this.N);
            jSONObject.put(RewardPlus.CURRENCY_ID, this.O);
            jSONObject.put("name", this.P);
            jSONObject.put("isDefault", this.S);
            jSONObject.put("video_error_rule", this.T);
            jSONObject.put("loadtmo", this.U);
            jSONObject.put("vtag", this.V);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public static c a(JSONObject jSONObject) {
        c cVar;
        c cVar2 = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            cVar = new c();
        } catch (Exception e2) {
            e = e2;
        }
        try {
            cVar.f16875d = com.mbridge.msdk.videocommon.b.b.a(jSONObject.optJSONArray("adSourceList"));
            cVar.f16880i = jSONObject.optInt("callbackType");
            int optInt = jSONObject.optInt("aqn", 1);
            if (optInt <= 0) {
                optInt = 1;
            }
            cVar.f16881j = optInt;
            int optInt2 = jSONObject.optInt("acn", 1);
            if (optInt2 < 0) {
                optInt2 = 1;
            }
            cVar.f16882k = optInt2;
            cVar.f16883l = jSONObject.optInt("vcn", 5);
            cVar.f16884m = jSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, 5);
            cVar.f16885n = jSONObject.optInt("dlnet", 1);
            cVar.I = jSONObject.optInt("endscreen_type", 2);
            cVar.f16886o = jSONObject.optInt("tv_start", 3);
            cVar.f16887p = jSONObject.optInt("tv_end", 80);
            cVar.f16888q = jSONObject.optInt(CampaignEx.JSON_KEY_READY_RATE, 100);
            cVar.f16876e = jSONObject.optLong("current_time");
            cVar.z = jSONObject.optInt("orientation", 0);
            cVar.B = jSONObject.optInt("daily_play_cap", 0);
            cVar.C = jSONObject.optInt("video_skip_time", -1);
            cVar.D = jSONObject.optInt("video_skip_result", 2);
            cVar.E = jSONObject.optInt("video_interactive_type", -1);
            cVar.F = jSONObject.optInt("close_button_delay", 1);
            cVar.f16877f = jSONObject.optInt("playclosebtn_tm", -1);
            cVar.f16878g = jSONObject.optInt("play_ctdown", 0);
            cVar.f16879h = jSONObject.optInt("close_alert", 0);
            cVar.G = jSONObject.optInt("rdrct", 20);
            cVar.t = jSONObject.optInt("rfpv", -1);
            cVar.f16890s = jSONObject.optDouble("vdcmp", 1.0d);
            cVar.A = jSONObject.optInt("load_global_timeout", 70);
            JSONArray optJSONArray = jSONObject.optJSONArray("atl_type");
            ArrayList<Integer> arrayList = new ArrayList<>();
            try {
                if (optJSONArray != null) {
                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                        arrayList.add(Integer.valueOf(optJSONArray.getInt(i2)));
                    }
                } else {
                    arrayList.add(4);
                    arrayList.add(6);
                }
                cVar.u = arrayList;
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            cVar.v = jSONObject.optInt("atl_dyt", 3);
            int optInt3 = jSONObject.optInt("tmorl", 1);
            if (optInt3 > 2 || optInt3 <= 0) {
                optInt3 = 1;
            }
            cVar.w = optInt3;
            cVar.f16874c = jSONObject.optString(PangleConstants.PLACEMENT_ID);
            cVar.x = jSONObject.optInt("ltafemty", 10);
            cVar.y = jSONObject.optInt("ltorwc", 60);
            cVar.d(jSONObject.optString("ab_id"));
            cVar.J = jSONObject.optInt(RewardPlus.AMOUNT_MAX, 0);
            cVar.K = jSONObject.optInt(RewardPlus.CALLBACK_RULE, 1);
            cVar.L = jSONObject.optString(RewardPlus.VIRTUAL_CURRENCY, "");
            cVar.y(jSONObject.optInt("amount", 1));
            cVar.N = jSONObject.optString("icon", "");
            cVar.O = jSONObject.optInt(RewardPlus.CURRENCY_ID, 1);
            cVar.e(jSONObject.optString("name", "Virtual Item"));
            cVar.T = jSONObject.optInt("video_error_rule", 1);
            cVar.U = jSONObject.optInt("loadtmo", 60);
            cVar.V = jSONObject.optString("vtag", "");
            cVar.R = jSONObject.optString("rid", "");
            cVar.W = jSONObject.optJSONArray("local_cache_info");
            return cVar;
        } catch (Exception e4) {
            e = e4;
            cVar2 = cVar;
            e.printStackTrace();
            return cVar2;
        }
    }

    public final int G() {
        return this.A;
    }

    public final void x(int i2) {
        this.A = i2;
    }

    public final JSONArray H() {
        return this.W;
    }
}
