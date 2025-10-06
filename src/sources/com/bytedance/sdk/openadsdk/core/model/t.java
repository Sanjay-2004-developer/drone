package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PlayableModel.java */
/* loaded from: classes2.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    private int f6434a;

    /* renamed from: b, reason: collision with root package name */
    private int f6435b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6436c;

    /* renamed from: d, reason: collision with root package name */
    private int f6437d;

    /* renamed from: e, reason: collision with root package name */
    private String f6438e;

    /* renamed from: f, reason: collision with root package name */
    private String f6439f;

    /* renamed from: g, reason: collision with root package name */
    private int f6440g;

    public static boolean g(q qVar) {
        return false;
    }

    public t(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("playable");
        if (optJSONObject != null) {
            this.f6439f = optJSONObject.optString("playable_url", "");
            this.f6440g = optJSONObject.optInt("playable_orientation", 0);
            this.f6435b = optJSONObject.optInt("new_style", 0);
            this.f6434a = optJSONObject.optInt("close_2_app", 0);
        }
        this.f6436c = jSONObject.optBoolean("is_playable");
        this.f6437d = jSONObject.optInt("playable_type", 0);
        this.f6438e = jSONObject.optString("playable_style");
    }

    public static int a(q qVar) {
        int i2;
        t n2 = qVar.n();
        if (n2 != null && (i2 = n2.f6434a) >= 0 && i2 <= 100) {
            return i2;
        }
        return 0;
    }

    public void a(JSONObject jSONObject) {
        try {
            jSONObject.put("is_playable", this.f6436c);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.l.e("PlayableModel", e2.getMessage());
        }
        if (!TextUtils.isEmpty(this.f6439f)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("playable_url", this.f6439f);
                jSONObject2.put("playable_orientation", this.f6440g);
                jSONObject2.put("new_style", this.f6435b);
                jSONObject2.put("close_2_app", this.f6434a);
                jSONObject.put("playable", jSONObject2);
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.l.e("PlayableModel", e3.getMessage());
            }
        }
        try {
            jSONObject.put("playable_type", this.f6437d);
        } catch (JSONException e4) {
            com.bytedance.sdk.component.utils.l.e("PlayableModel", e4.getMessage());
        }
        try {
            jSONObject.put("playable_style", this.f6438e);
        } catch (JSONException e5) {
            com.bytedance.sdk.component.utils.l.e("PlayableModel", e5.getMessage());
        }
    }

    private static t m(q qVar) {
        if (qVar == null) {
            return null;
        }
        return qVar.n();
    }

    public static boolean b(q qVar) {
        t m2 = m(qVar);
        return (m2 == null || !m2.f6436c || TextUtils.isEmpty(f(qVar))) ? false : true;
    }

    public static boolean c(q qVar) {
        t n2 = qVar.n();
        return n2 != null && n2.f6436c && n2.f6435b == 1;
    }

    private static int n(q qVar) {
        t m2 = m(qVar);
        if (m2 == null) {
            return 0;
        }
        return m2.f6437d;
    }

    public static String d(q qVar) {
        t m2 = m(qVar);
        if (m2 == null) {
            return null;
        }
        return m2.f6438e;
    }

    public static String e(q qVar) {
        t m2 = m(qVar);
        if (m2 == null) {
            return null;
        }
        return m2.f6439f;
    }

    public static String f(q qVar) {
        if (qVar == null) {
            return null;
        }
        t n2 = qVar.n();
        if (n2 != null && n2.f6436c) {
            String str = n2.f6439f;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        if (qVar.o() == 20) {
            return qVar.P();
        }
        if (qVar.K() != null) {
            return qVar.K().l();
        }
        return null;
    }

    public static boolean h(q qVar) {
        return ((qVar == null || qVar.K() == null) ? 0 : qVar.K().t()) != 1;
    }

    public static boolean i(q qVar) {
        com.bykv.vk.openvk.component.video.api.c.b K = qVar.K();
        return K != null && K.t() == 1;
    }

    public static int j(q qVar) {
        t m2 = m(qVar);
        if (m2 == null) {
            return 0;
        }
        return m2.f6440g;
    }

    public static boolean k(q qVar) {
        return b(qVar) && n(qVar) == 1;
    }

    public static boolean l(q qVar) {
        return b(qVar) && n(qVar) == 0;
    }
}
