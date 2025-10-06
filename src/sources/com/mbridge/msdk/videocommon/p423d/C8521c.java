package com.mbridge.msdk.videocommon.p423d;

import android.text.TextUtils;
import com.google.ads.mediation.pangle.PangleConstants;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.videocommon.p421b.C8514b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: RewardUnitSetting.java */
/* renamed from: com.mbridge.msdk.videocommon.d.c */
/* loaded from: classes4.dex */
public final class C8521c {

    /* renamed from: H */
    private static C7546h f24378H;

    /* renamed from: a */
    public static String f24379a;

    /* renamed from: F */
    private int f24385F;

    /* renamed from: I */
    private int f24387I;

    /* renamed from: W */
    private JSONArray f24401W;

    /* renamed from: b */
    private String f24402b;

    /* renamed from: c */
    private String f24403c;

    /* renamed from: d */
    private List<C8514b> f24404d;

    /* renamed from: e */
    private long f24405e;

    /* renamed from: u */
    private ArrayList<Integer> f24421u;

    /* renamed from: f */
    private int f24406f = -1;

    /* renamed from: g */
    private int f24407g = 0;

    /* renamed from: h */
    private int f24408h = 0;

    /* renamed from: i */
    private int f24409i = 1;

    /* renamed from: j */
    private int f24410j = 1;

    /* renamed from: k */
    private int f24411k = 1;

    /* renamed from: l */
    private int f24412l = 1;

    /* renamed from: m */
    private int f24413m = 5;

    /* renamed from: n */
    private int f24414n = 1;

    /* renamed from: o */
    private int f24415o = 3;

    /* renamed from: p */
    private int f24416p = 80;

    /* renamed from: q */
    private int f24417q = 100;

    /* renamed from: r */
    private int f24418r = 0;

    /* renamed from: s */
    private double f24419s = 1.0d;

    /* renamed from: t */
    private int f24420t = -1;

    /* renamed from: v */
    private int f24422v = 3;

    /* renamed from: w */
    private int f24423w = 1;

    /* renamed from: x */
    private int f24424x = 10;

    /* renamed from: y */
    private int f24425y = 60;

    /* renamed from: z */
    private int f24426z = 0;

    /* renamed from: A */
    private int f24380A = 70;

    /* renamed from: B */
    private int f24381B = 0;

    /* renamed from: C */
    private int f24382C = -1;

    /* renamed from: D */
    private int f24383D = -1;

    /* renamed from: E */
    private int f24384E = -1;

    /* renamed from: G */
    private int f24386G = 20;

    /* renamed from: J */
    private int f24388J = 0;

    /* renamed from: K */
    private int f24389K = 1;

    /* renamed from: L */
    private String f24390L = "";

    /* renamed from: M */
    private int f24391M = 1;

    /* renamed from: N */
    private String f24392N = "";

    /* renamed from: O */
    private int f24393O = 1;

    /* renamed from: P */
    private String f24394P = "Virtual Item";

    /* renamed from: Q */
    private String f24395Q = "";

    /* renamed from: R */
    private String f24396R = "";

    /* renamed from: S */
    private int f24397S = 0;

    /* renamed from: T */
    private int f24398T = 1;

    /* renamed from: U */
    private int f24399U = 60;

    /* renamed from: V */
    private String f24400V = "";

    /* renamed from: a */
    public final int m28786a() {
        return this.f24424x;
    }

    /* renamed from: b */
    public final int m28791b() {
        return this.f24425y;
    }

    /* renamed from: a */
    public final void m28789a(ArrayList<Integer> arrayList) {
        this.f24421u = arrayList;
    }

    /* renamed from: c */
    public final int m28794c() {
        return this.f24426z;
    }

    /* renamed from: a */
    public final void m28787a(int i2) {
        this.f24426z = i2;
    }

    /* renamed from: d */
    public final int m28796d() {
        return this.f24381B;
    }

    /* renamed from: b */
    public final void m28792b(int i2) {
        this.f24381B = i2;
    }

    /* renamed from: e */
    public final int m28798e() {
        return this.f24382C;
    }

    /* renamed from: c */
    public final void m28795c(int i2) {
        this.f24382C = i2;
    }

    /* renamed from: f */
    public final int m28800f() {
        return this.f24383D;
    }

    /* renamed from: d */
    public final void m28797d(int i2) {
        this.f24383D = i2;
    }

    /* renamed from: g */
    public final int m28802g() {
        return this.f24384E;
    }

    /* renamed from: e */
    public final void m28799e(int i2) {
        this.f24384E = i2;
    }

    /* renamed from: h */
    public final int m28804h() {
        return this.f24406f;
    }

    /* renamed from: i */
    public final int m28806i() {
        return this.f24408h;
    }

    /* renamed from: j */
    public final String m28808j() {
        return this.f24400V;
    }

    /* renamed from: k */
    public final String m28810k() {
        return this.f24395Q;
    }

    /* renamed from: d */
    private void m28775d(String str) {
        this.f24395Q = str;
        C7535b.f20180c.put(this.f24402b, str);
    }

    /* renamed from: l */
    public final String m28812l() {
        return this.f24396R;
    }

    /* renamed from: m */
    public final int m28814m() {
        return this.f24391M;
    }

    /* renamed from: y */
    private void m28777y(int i2) {
        if (i2 <= 0) {
            this.f24391M = 1;
        } else {
            this.f24391M = i2;
        }
    }

    /* renamed from: n */
    public final String m28816n() {
        return this.f24394P;
    }

    /* renamed from: e */
    private void m28776e(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f24394P = this.f24390L;
        } else {
            this.f24394P = str;
        }
    }

    /* renamed from: o */
    public final int m28818o() {
        return this.f24386G;
    }

    /* renamed from: p */
    public final int m28820p() {
        return this.f24385F;
    }

    /* renamed from: f */
    public final void m28801f(int i2) {
        this.f24385F = i2;
    }

    /* renamed from: q */
    public final int m28822q() {
        return this.f24387I;
    }

    /* renamed from: g */
    public final void m28803g(int i2) {
        this.f24387I = i2;
    }

    /* renamed from: h */
    public final void m28805h(int i2) {
        this.f24415o = i2;
    }

    /* renamed from: i */
    public final void m28807i(int i2) {
        this.f24416p = i2;
    }

    /* renamed from: r */
    public final int m28824r() {
        return this.f24417q;
    }

    /* renamed from: j */
    public final void m28809j(int i2) {
        this.f24417q = i2;
    }

    /* renamed from: s */
    public final int m28826s() {
        return this.f24418r;
    }

    /* renamed from: k */
    public final void m28811k(int i2) {
        this.f24418r = i2;
    }

    /* renamed from: t */
    public final int m28828t() {
        return this.f24410j;
    }

    /* renamed from: l */
    public final void m28813l(int i2) {
        this.f24410j = i2;
    }

    /* renamed from: u */
    public final int m28830u() {
        return this.f24411k;
    }

    /* renamed from: m */
    public final void m28815m(int i2) {
        this.f24411k = i2;
    }

    /* renamed from: n */
    public final void m28817n(int i2) {
        this.f24412l = i2;
    }

    /* renamed from: v */
    public final int m28832v() {
        return this.f24413m;
    }

    /* renamed from: o */
    public final void m28819o(int i2) {
        this.f24413m = i2;
    }

    /* renamed from: w */
    public final int m28834w() {
        return this.f24414n;
    }

    /* renamed from: p */
    public final void m28821p(int i2) {
        this.f24414n = i2;
    }

    /* renamed from: q */
    public final void m28823q(int i2) {
        this.f24409i = i2;
    }

    /* renamed from: x */
    public final long m28836x() {
        return this.f24405e;
    }

    /* renamed from: a */
    public final void m28788a(String str) {
        this.f24402b = str;
    }

    /* renamed from: y */
    public final List<C8514b> m28838y() {
        return this.f24404d;
    }

    /* renamed from: a */
    public final void m28790a(List<C8514b> list) {
        this.f24404d = list;
    }

    /* renamed from: z */
    public final int m28839z() {
        return this.f24423w;
    }

    /* renamed from: r */
    public final void m28825r(int i2) {
        this.f24423w = i2;
    }

    /* renamed from: s */
    public final boolean m28827s(int i2) {
        ArrayList<Integer> arrayList = this.f24421u;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        return this.f24421u.contains(Integer.valueOf(i2));
    }

    /* renamed from: A */
    public final String m28778A() {
        return this.f24403c;
    }

    /* renamed from: b */
    public final void m28793b(String str) {
        this.f24403c = str;
    }

    /* renamed from: B */
    public final int m28779B() {
        return this.f24422v;
    }

    /* renamed from: t */
    public final void m28829t(int i2) {
        this.f24422v = i2;
    }

    /* renamed from: C */
    public final Queue<Integer> m28780C() {
        LinkedList linkedList;
        Exception e2;
        List<C8514b> list;
        try {
            list = this.f24404d;
        } catch (Exception e3) {
            linkedList = null;
            e2 = e3;
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        linkedList = new LinkedList();
        for (int i2 = 0; i2 < this.f24404d.size(); i2++) {
            try {
                linkedList.add(Integer.valueOf(this.f24404d.get(i2).m28722b()));
            } catch (Exception e4) {
                e2 = e4;
                e2.printStackTrace();
                return linkedList;
            }
        }
        return linkedList;
    }

    /* renamed from: u */
    public final void m28831u(int i2) {
        this.f24397S = i2;
    }

    /* renamed from: D */
    public final int m28781D() {
        return this.f24398T;
    }

    /* renamed from: v */
    public final void m28833v(int i2) {
        this.f24398T = i2;
    }

    /* renamed from: E */
    public final int m28782E() {
        return this.f24399U;
    }

    /* renamed from: w */
    public final void m28835w(int i2) {
        this.f24399U = i2;
    }

    /* renamed from: c */
    public static C8521c m28774c(String str) {
        JSONObject optJSONObject;
        if (f24378H == null) {
            f24378H = C7546h.m25341a(C7535b.m25216d().m25238g());
        }
        C8521c c8521c = null;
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
                C8521c c8521c2 = new C8521c();
                try {
                    c8521c2.f24400V = optString;
                    c8521c2.f24396R = optString2;
                    List<C8514b> m28720a = C8514b.m28720a(optJSONObject.optJSONArray("adSourceList"));
                    c8521c2.f24402b = optString3;
                    c8521c2.f24404d = m28720a;
                    c8521c2.f24409i = optJSONObject.optInt("callbackType");
                    int optInt = optJSONObject.optInt("aqn", 1);
                    if (optInt <= 0) {
                        optInt = 1;
                    }
                    c8521c2.f24410j = optInt;
                    int optInt2 = optJSONObject.optInt("acn", 1);
                    if (optInt2 < 0) {
                        optInt2 = 1;
                    }
                    c8521c2.f24411k = optInt2;
                    c8521c2.f24412l = optJSONObject.optInt("vcn", 5);
                    c8521c2.f24413m = optJSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, 5);
                    c8521c2.f24414n = optJSONObject.optInt("dlnet", 1);
                    c8521c2.f24387I = optJSONObject.optInt("endscreen_type", 2);
                    c8521c2.f24415o = optJSONObject.optInt("tv_start", 3);
                    c8521c2.f24416p = optJSONObject.optInt("tv_end", 80);
                    c8521c2.f24417q = optJSONObject.optInt(CampaignEx.JSON_KEY_READY_RATE, 100);
                    c8521c2.f24418r = optJSONObject.optInt("cd_rate", 0);
                    c8521c2.f24405e = jSONObject.optLong("current_time");
                    c8521c2.f24426z = optJSONObject.optInt("orientation", 0);
                    c8521c2.f24381B = optJSONObject.optInt("daily_play_cap", 0);
                    c8521c2.f24382C = optJSONObject.optInt("video_skip_time", -1);
                    c8521c2.f24383D = optJSONObject.optInt("video_skip_result", 2);
                    c8521c2.f24384E = optJSONObject.optInt("video_interactive_type", -1);
                    c8521c2.f24385F = optJSONObject.optInt("close_button_delay", 1);
                    c8521c2.f24406f = optJSONObject.optInt("playclosebtn_tm", -1);
                    c8521c2.f24407g = optJSONObject.optInt("play_ctdown", 0);
                    c8521c2.f24408h = optJSONObject.optInt("close_alert", 0);
                    c8521c2.f24386G = optJSONObject.optInt("rdrct", 20);
                    c8521c2.f24380A = optJSONObject.optInt("load_global_timeout", 70);
                    c8521c2.f24420t = optJSONObject.optInt("rfpv", -1);
                    c8521c2.f24419s = optJSONObject.optDouble("vdcmp", 1.0d);
                    f24379a = optJSONObject.optString("atzu");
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
                        c8521c2.f24421u = arrayList;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    int optInt3 = optJSONObject.optInt("atl_dyt", 0);
                    c8521c2.f24422v = optInt3 > 0 ? optInt3 : 3;
                    int optInt4 = optJSONObject.optInt("tmorl", 1);
                    if (optInt4 > 2 || optInt4 <= 0) {
                        optInt4 = 1;
                    }
                    c8521c2.f24423w = optInt4;
                    c8521c2.f24403c = optJSONObject.optString(PangleConstants.PLACEMENT_ID);
                    c8521c2.f24424x = optJSONObject.optInt("ltafemty", 10);
                    c8521c2.f24425y = optJSONObject.optInt("ltorwc", 60);
                    c8521c2.m28775d(optJSONObject.optString("ab_id"));
                    c8521c2.f24388J = optJSONObject.optInt(RewardPlus.AMOUNT_MAX, 0);
                    c8521c2.f24389K = optJSONObject.optInt(RewardPlus.CALLBACK_RULE, 1);
                    c8521c2.f24390L = optJSONObject.optString(RewardPlus.VIRTUAL_CURRENCY, "");
                    c8521c2.m28777y(optJSONObject.optInt("amount", 1));
                    c8521c2.f24392N = optJSONObject.optString("icon", "");
                    c8521c2.f24393O = optJSONObject.optInt(RewardPlus.CURRENCY_ID, 1);
                    c8521c2.m28776e(optJSONObject.optString("name", "Virtual Item"));
                    c8521c2.f24398T = optJSONObject.optInt("video_error_rule", 1);
                    c8521c2.f24399U = optJSONObject.optInt("loadtmo", 60);
                    c8521c2.f24401W = optJSONObject.optJSONArray("local_cache_info");
                    return c8521c2;
                } catch (Exception e3) {
                    e = e3;
                    c8521c = c8521c2;
                    e.printStackTrace();
                    return c8521c;
                }
            } catch (Exception e4) {
                e = e4;
            }
        }
        return c8521c;
    }

    /* renamed from: F */
    public final JSONObject m28783F() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unitId", this.f24402b);
            jSONObject.put("callbackType", this.f24409i);
            List<C8514b> list = this.f24404d;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (C8514b c8514b : this.f24404d) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", c8514b.m28721a());
                    jSONObject2.put("timeout", c8514b.m28722b());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            jSONObject.put("aqn", this.f24410j);
            jSONObject.put("acn", this.f24411k);
            jSONObject.put("vcn", this.f24412l);
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.f24413m);
            jSONObject.put("dlnet", this.f24414n);
            jSONObject.put("tv_start", this.f24415o);
            jSONObject.put("tv_end", this.f24416p);
            jSONObject.put(CampaignEx.JSON_KEY_READY_RATE, this.f24417q);
            jSONObject.put("endscreen_type", this.f24387I);
            jSONObject.put("daily_play_cap", this.f24381B);
            jSONObject.put("video_skip_time", this.f24382C);
            jSONObject.put("video_skip_result", this.f24383D);
            jSONObject.put("video_interactive_type", this.f24384E);
            jSONObject.put("orientation", this.f24426z);
            jSONObject.put("close_button_delay", this.f24385F);
            jSONObject.put("playclosebtn_tm", this.f24406f);
            jSONObject.put("play_ctdown", this.f24407g);
            jSONObject.put("close_alert", this.f24408h);
            jSONObject.put("rfpv", this.f24420t);
            jSONObject.put("vdcmp", this.f24419s);
            JSONArray jSONArray2 = new JSONArray();
            ArrayList<Integer> arrayList = this.f24421u;
            if (arrayList != null) {
                if (arrayList.size() > 0) {
                    Iterator<Integer> it = this.f24421u.iterator();
                    while (it.hasNext()) {
                        jSONArray2.put(it.next());
                    }
                }
                jSONObject.put("atl_type", jSONArray2);
            }
            jSONObject.put("atl_dyt", this.f24422v);
            jSONObject.put("tmorl", this.f24423w);
            jSONObject.put(PangleConstants.PLACEMENT_ID, this.f24403c);
            jSONObject.put("ltafemty", this.f24424x);
            jSONObject.put("ltorwc", this.f24425y);
            jSONObject.put(RewardPlus.AMOUNT_MAX, this.f24388J);
            jSONObject.put(RewardPlus.CALLBACK_RULE, this.f24389K);
            jSONObject.put(RewardPlus.VIRTUAL_CURRENCY, this.f24390L);
            jSONObject.put("amount", this.f24391M);
            jSONObject.put("icon", this.f24392N);
            jSONObject.put(RewardPlus.CURRENCY_ID, this.f24393O);
            jSONObject.put("name", this.f24394P);
            jSONObject.put("isDefault", this.f24397S);
            jSONObject.put("video_error_rule", this.f24398T);
            jSONObject.put("loadtmo", this.f24399U);
            jSONObject.put("vtag", this.f24400V);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static C8521c m28773a(JSONObject jSONObject) {
        C8521c c8521c;
        C8521c c8521c2 = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            c8521c = new C8521c();
        } catch (Exception e2) {
            e = e2;
        }
        try {
            c8521c.f24404d = C8514b.m28720a(jSONObject.optJSONArray("adSourceList"));
            c8521c.f24409i = jSONObject.optInt("callbackType");
            int optInt = jSONObject.optInt("aqn", 1);
            if (optInt <= 0) {
                optInt = 1;
            }
            c8521c.f24410j = optInt;
            int optInt2 = jSONObject.optInt("acn", 1);
            if (optInt2 < 0) {
                optInt2 = 1;
            }
            c8521c.f24411k = optInt2;
            c8521c.f24412l = jSONObject.optInt("vcn", 5);
            c8521c.f24413m = jSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, 5);
            c8521c.f24414n = jSONObject.optInt("dlnet", 1);
            c8521c.f24387I = jSONObject.optInt("endscreen_type", 2);
            c8521c.f24415o = jSONObject.optInt("tv_start", 3);
            c8521c.f24416p = jSONObject.optInt("tv_end", 80);
            c8521c.f24417q = jSONObject.optInt(CampaignEx.JSON_KEY_READY_RATE, 100);
            c8521c.f24405e = jSONObject.optLong("current_time");
            c8521c.f24426z = jSONObject.optInt("orientation", 0);
            c8521c.f24381B = jSONObject.optInt("daily_play_cap", 0);
            c8521c.f24382C = jSONObject.optInt("video_skip_time", -1);
            c8521c.f24383D = jSONObject.optInt("video_skip_result", 2);
            c8521c.f24384E = jSONObject.optInt("video_interactive_type", -1);
            c8521c.f24385F = jSONObject.optInt("close_button_delay", 1);
            c8521c.f24406f = jSONObject.optInt("playclosebtn_tm", -1);
            c8521c.f24407g = jSONObject.optInt("play_ctdown", 0);
            c8521c.f24408h = jSONObject.optInt("close_alert", 0);
            c8521c.f24386G = jSONObject.optInt("rdrct", 20);
            c8521c.f24420t = jSONObject.optInt("rfpv", -1);
            c8521c.f24419s = jSONObject.optDouble("vdcmp", 1.0d);
            c8521c.f24380A = jSONObject.optInt("load_global_timeout", 70);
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
                c8521c.f24421u = arrayList;
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            c8521c.f24422v = jSONObject.optInt("atl_dyt", 3);
            int optInt3 = jSONObject.optInt("tmorl", 1);
            if (optInt3 > 2 || optInt3 <= 0) {
                optInt3 = 1;
            }
            c8521c.f24423w = optInt3;
            c8521c.f24403c = jSONObject.optString(PangleConstants.PLACEMENT_ID);
            c8521c.f24424x = jSONObject.optInt("ltafemty", 10);
            c8521c.f24425y = jSONObject.optInt("ltorwc", 60);
            c8521c.m28775d(jSONObject.optString("ab_id"));
            c8521c.f24388J = jSONObject.optInt(RewardPlus.AMOUNT_MAX, 0);
            c8521c.f24389K = jSONObject.optInt(RewardPlus.CALLBACK_RULE, 1);
            c8521c.f24390L = jSONObject.optString(RewardPlus.VIRTUAL_CURRENCY, "");
            c8521c.m28777y(jSONObject.optInt("amount", 1));
            c8521c.f24392N = jSONObject.optString("icon", "");
            c8521c.f24393O = jSONObject.optInt(RewardPlus.CURRENCY_ID, 1);
            c8521c.m28776e(jSONObject.optString("name", "Virtual Item"));
            c8521c.f24398T = jSONObject.optInt("video_error_rule", 1);
            c8521c.f24399U = jSONObject.optInt("loadtmo", 60);
            c8521c.f24400V = jSONObject.optString("vtag", "");
            c8521c.f24396R = jSONObject.optString("rid", "");
            c8521c.f24401W = jSONObject.optJSONArray("local_cache_info");
            return c8521c;
        } catch (Exception e4) {
            e = e4;
            c8521c2 = c8521c;
            e.printStackTrace();
            return c8521c2;
        }
    }

    /* renamed from: G */
    public final int m28784G() {
        return this.f24380A;
    }

    /* renamed from: x */
    public final void m28837x(int i2) {
        this.f24380A = i2;
    }

    /* renamed from: H */
    public final JSONArray m28785H() {
        return this.f24401W;
    }
}
