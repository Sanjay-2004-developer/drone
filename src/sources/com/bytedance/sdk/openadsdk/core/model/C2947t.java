package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1926b;
import com.bytedance.sdk.component.utils.C2528l;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PlayableModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.model.t */
/* loaded from: classes2.dex */
public class C2947t {

    /* renamed from: a */
    private int f11420a;

    /* renamed from: b */
    private int f11421b;

    /* renamed from: c */
    private boolean f11422c;

    /* renamed from: d */
    private int f11423d;

    /* renamed from: e */
    private String f11424e;

    /* renamed from: f */
    private String f11425f;

    /* renamed from: g */
    private int f11426g;

    /* renamed from: g */
    public static boolean m16465g(AbstractC2944q abstractC2944q) {
        return false;
    }

    public C2947t(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("playable");
        if (optJSONObject != null) {
            this.f11425f = optJSONObject.optString("playable_url", "");
            this.f11426g = optJSONObject.optInt("playable_orientation", 0);
            this.f11421b = optJSONObject.optInt("new_style", 0);
            this.f11420a = optJSONObject.optInt("close_2_app", 0);
        }
        this.f11422c = jSONObject.optBoolean("is_playable");
        this.f11423d = jSONObject.optInt("playable_type", 0);
        this.f11424e = jSONObject.optString("playable_style");
    }

    /* renamed from: a */
    public static int m16459a(AbstractC2944q abstractC2944q) {
        int i2;
        C2947t mo16395n = abstractC2944q.mo16395n();
        if (mo16395n != null && (i2 = mo16395n.f11420a) >= 0 && i2 <= 100) {
            return i2;
        }
        return 0;
    }

    /* renamed from: a */
    public void m16473a(JSONObject jSONObject) {
        try {
            jSONObject.put("is_playable", this.f11422c);
        } catch (JSONException e2) {
            C2528l.m13490e("PlayableModel", e2.getMessage());
        }
        if (!TextUtils.isEmpty(this.f11425f)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("playable_url", this.f11425f);
                jSONObject2.put("playable_orientation", this.f11426g);
                jSONObject2.put("new_style", this.f11421b);
                jSONObject2.put("close_2_app", this.f11420a);
                jSONObject.put("playable", jSONObject2);
            } catch (Exception e3) {
                C2528l.m13490e("PlayableModel", e3.getMessage());
            }
        }
        try {
            jSONObject.put("playable_type", this.f11423d);
        } catch (JSONException e4) {
            C2528l.m13490e("PlayableModel", e4.getMessage());
        }
        try {
            jSONObject.put("playable_style", this.f11424e);
        } catch (JSONException e5) {
            C2528l.m13490e("PlayableModel", e5.getMessage());
        }
    }

    /* renamed from: m */
    private static C2947t m16471m(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null) {
            return null;
        }
        return abstractC2944q.mo16395n();
    }

    /* renamed from: b */
    public static boolean m16460b(AbstractC2944q abstractC2944q) {
        C2947t m16471m = m16471m(abstractC2944q);
        return (m16471m == null || !m16471m.f11422c || TextUtils.isEmpty(m16464f(abstractC2944q))) ? false : true;
    }

    /* renamed from: c */
    public static boolean m16461c(AbstractC2944q abstractC2944q) {
        C2947t mo16395n = abstractC2944q.mo16395n();
        return mo16395n != null && mo16395n.f11422c && mo16395n.f11421b == 1;
    }

    /* renamed from: n */
    private static int m16472n(AbstractC2944q abstractC2944q) {
        C2947t m16471m = m16471m(abstractC2944q);
        if (m16471m == null) {
            return 0;
        }
        return m16471m.f11423d;
    }

    /* renamed from: d */
    public static String m16462d(AbstractC2944q abstractC2944q) {
        C2947t m16471m = m16471m(abstractC2944q);
        if (m16471m == null) {
            return null;
        }
        return m16471m.f11424e;
    }

    /* renamed from: e */
    public static String m16463e(AbstractC2944q abstractC2944q) {
        C2947t m16471m = m16471m(abstractC2944q);
        if (m16471m == null) {
            return null;
        }
        return m16471m.f11425f;
    }

    /* renamed from: f */
    public static String m16464f(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null) {
            return null;
        }
        C2947t mo16395n = abstractC2944q.mo16395n();
        if (mo16395n != null && mo16395n.f11422c) {
            String str = mo16395n.f11425f;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        if (abstractC2944q.mo16398o() == 20) {
            return abstractC2944q.mo16241P();
        }
        if (abstractC2944q.mo16236K() != null) {
            return abstractC2944q.mo16236K().m10566l();
        }
        return null;
    }

    /* renamed from: h */
    public static boolean m16466h(AbstractC2944q abstractC2944q) {
        return ((abstractC2944q == null || abstractC2944q.mo16236K() == null) ? 0 : abstractC2944q.mo16236K().m10574t()) != 1;
    }

    /* renamed from: i */
    public static boolean m16467i(AbstractC2944q abstractC2944q) {
        C1926b mo16236K = abstractC2944q.mo16236K();
        return mo16236K != null && mo16236K.m10574t() == 1;
    }

    /* renamed from: j */
    public static int m16468j(AbstractC2944q abstractC2944q) {
        C2947t m16471m = m16471m(abstractC2944q);
        if (m16471m == null) {
            return 0;
        }
        return m16471m.f11426g;
    }

    /* renamed from: k */
    public static boolean m16469k(AbstractC2944q abstractC2944q) {
        return m16460b(abstractC2944q) && m16472n(abstractC2944q) == 1;
    }

    /* renamed from: l */
    public static boolean m16470l(AbstractC2944q abstractC2944q) {
        return m16460b(abstractC2944q) && m16472n(abstractC2944q) == 0;
    }
}
