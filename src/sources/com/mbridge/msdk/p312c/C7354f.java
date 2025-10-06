package com.mbridge.msdk.p312c;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.p332a.p333a.C7525a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7720ai;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.p312c.p313a.C7346b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SettingManager.java */
/* renamed from: com.mbridge.msdk.c.f */
/* loaded from: classes3.dex */
public class C7354f {

    /* renamed from: a */
    public static final String f19060a = "f";

    /* renamed from: b */
    private static C7354f f19061b;

    /* renamed from: c */
    private static HashMap<String, C7356h> f19062c = new HashMap<>();

    /* renamed from: d */
    private static volatile C7353e f19063d = null;

    private C7354f() {
    }

    /* renamed from: a */
    public static synchronized C7354f m24384a() {
        C7354f c7354f;
        synchronized (C7354f.class) {
            if (f19061b == null) {
                f19061b = new C7354f();
            }
            c7354f = f19061b;
        }
        return c7354f;
    }

    /* renamed from: a */
    public final boolean m24389a(String str) {
        C7353e m24393b = m24393b(str);
        if (m24393b != null) {
            return m24393b.m24266Z() + (m24393b.m24265Y() * 1000) <= System.currentTimeMillis();
        }
        return true;
    }

    /* renamed from: a */
    public final boolean m24390a(String str, int i2, String str2) {
        try {
            Context m25238g = C7535b.m25216d().m25238g();
            String str3 = str + "_" + i2 + "_" + str2;
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = 0;
            long longValue = ((Long) C7720ai.m26316b(m25238g, str3, 0L)).longValue();
            C7353e m24393b = m24393b(str);
            if (m24393b == null) {
                m24393b = m24384a().m24392b();
            } else {
                j2 = longValue;
            }
            if (j2 + (m24393b.m24259S() * 1000) > currentTimeMillis) {
                return false;
            }
            C7720ai.m26315a(m25238g, str3, Long.valueOf(currentTimeMillis));
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m24391a(String str, String str2) {
        C7353e m24393b = m24393b(str2);
        if (m24389a(str2) && m24390a(str2, 1, str)) {
            new C7355g().m24414a(C7535b.m25216d().m25238g(), str2, C7535b.m25216d().m25241j());
        }
        C7356h m24399e = m24399e(str2, str);
        if (m24393b != null && m24399e != null) {
            long m24261U = m24393b.m24261U() * 1000;
            if (m24399e.m24448u() + m24261U > System.currentTimeMillis()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public final void m24394b(String str, String str2) {
        C7525a.m25066a().m25070a(str, str2);
        f19063d = C7353e.m24239c(str2);
        if (f19063d != null) {
            f19063d.m24293ai();
        }
    }

    /* renamed from: a */
    public final JSONObject m24387a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return jSONObject2;
        }
        if (jSONObject2 != null && jSONObject2.length() != 0) {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    if ("unitSetting".equals(next) && jSONObject.has("unitSetting")) {
                        JSONArray jSONArray = jSONObject.getJSONArray("unitSetting");
                        jSONArray.put(0, m24387a((JSONObject) jSONArray.get(0), (JSONObject) jSONObject2.getJSONArray("unitSetting").get(0)));
                        jSONObject.put(next, jSONArray);
                    } else {
                        jSONObject.put(next, jSONObject2.opt(next));
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: b */
    public final C7353e m24393b(String str) {
        if (f19063d == null) {
            try {
                String m25072b = C7525a.m25066a().m25072b(str);
                if (!TextUtils.isEmpty(m25072b)) {
                    JSONObject jSONObject = new JSONObject(m25072b);
                    if (jSONObject.has("b")) {
                        jSONObject.remove("b");
                    }
                    if (jSONObject.has(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM)) {
                        jSONObject.remove(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM);
                    }
                    f19063d = C7353e.m24239c(jSONObject.toString());
                    if (f19063d != null) {
                        f19063d.m24293ai();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return f19063d;
    }

    /* renamed from: c */
    public final String m24396c(String str) {
        if (str == null) {
            return "";
        }
        try {
            String m25072b = C7525a.m25066a().m25072b(str);
            return m25072b == null ? "" : m25072b;
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            return "";
        }
    }

    /* renamed from: a */
    public static void m24385a(Context context, String str) {
        FastKV fastKV;
        C7536c.m25244a();
        Map<String, Object> map = null;
        try {
            fastKV = new FastKV.Builder(C7614e.m25687b(EnumC7612c.MBRIDGE_700_CONFIG), "mbridge").build();
        } catch (Exception unused) {
            fastKV = null;
        }
        if (fastKV != null) {
            try {
                map = fastKV.getAll();
            } catch (Exception unused2) {
            }
            if (map != null) {
                try {
                    for (String str2 : map.keySet()) {
                        if (str2.startsWith(str + "_")) {
                            f19062c.put(str2, C7356h.m24418b((String) map.get(str2)));
                        }
                    }
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            return;
        }
        try {
            Map<String, ?> all = context.getSharedPreferences("mbridge", 0).getAll();
            for (String str3 : all.keySet()) {
                if (str3.startsWith(str + "_")) {
                    f19062c.put(str3, C7356h.m24418b((String) all.get(str3)));
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* renamed from: c */
    public final C7356h m24395c(String str, String str2) {
        C7356h m24399e = m24399e(str, str2);
        return m24399e == null ? C7356h.m24423l() : m24399e;
    }

    /* renamed from: e */
    public final C7356h m24399e(String str, String str2) {
        C7356h m24386h = m24386h(str, str2);
        if (m24386h != null && m24386h.m24438j() == 0) {
            m24386h.m24430c(1);
        }
        return m24386h;
    }

    /* renamed from: h */
    private C7356h m24386h(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = C7535b.m25216d().m25239h();
        }
        String str3 = str + "_" + str2;
        if (f19062c.containsKey(str3)) {
            return f19062c.get(str3);
        }
        C7356h c7356h = null;
        try {
            c7356h = C7356h.m24418b(C7525a.m25066a().m25072b(str3));
            f19062c.put(str3, c7356h);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return c7356h;
    }

    /* renamed from: f */
    public final C7356h m24401f(String str, String str2) {
        return m24386h(str, str2);
    }

    /* renamed from: a */
    public final void m24388a(String str, String str2, String str3) {
        String str4 = str + "_" + str2;
        C7525a.m25066a().m25070a(str4, str3);
        f19062c.put(str4, C7356h.m24418b(str3));
    }

    /* renamed from: d */
    public final String m24398d(String str) {
        return C7525a.m25066a().m25072b("ivreward_" + str);
    }

    /* renamed from: e */
    public final void m24400e(String str) {
        C7525a.m25066a().m25073c("ivreward_" + str);
    }

    /* renamed from: f */
    public final void m24402f(String str) {
        try {
            String m24396c = m24396c(str);
            if (TextUtils.isEmpty(m24396c)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(m24396c);
            jSONObject.put("current_time", System.currentTimeMillis());
            m24394b(str, jSONObject.toString());
        } catch (Throwable th) {
            C7712aa.m26198d(f19060a, th.getMessage());
        }
    }

    /* renamed from: g */
    public final void m24404g(String str, String str2) {
        try {
            String m25072b = C7525a.m25066a().m25072b(str + "_" + str2);
            if (TextUtils.isEmpty(m25072b)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(m25072b);
            jSONObject.put("current_time", System.currentTimeMillis());
            m24388a(str, str2, jSONObject.toString());
        } catch (Throwable th) {
            C7712aa.m26198d(f19060a, th.getMessage());
        }
    }

    /* renamed from: b */
    public final C7353e m24392b() {
        C7353e c7353e = new C7353e();
        c7353e.m24356r(1);
        c7353e.m24329e(true);
        c7353e.m24318c(3600L);
        c7353e.m24322d(0L);
        c7353e.m24324d(false);
        c7353e.m24319c(false);
        c7353e.m24269a(7200L);
        c7353e.m24314b("<mvpackage>mbridge</mvpackage>");
        c7353e.m24351p(1);
        c7353e.m24313b(1800L);
        c7353e.m24354q(259200);
        c7353e.m24327e(10L);
        c7353e.m24342k(1);
        c7353e.m24340j(1);
        c7353e.m24344l(1);
        c7353e.m24346m(0);
        c7353e.m24348n(1);
        c7353e.m24350o(-1);
        c7353e.m24317c(0);
        c7353e.m24328e(C7346b.f18913a);
        c7353e.m24323d(C7346b.f18914b);
        c7353e.m24312b(120);
        c7353e.m24331f(false);
        c7353e.m24360t(0);
        c7353e.m24362u(120);
        c7353e.m24364v(1);
        c7353e.m24334g(C7604a.f20500x);
        c7353e.m24330f(C7604a.f20472A);
        c7353e.m24326e(C7604a.f20502z);
        c7353e.m24268a(10);
        c7353e.m24336h(C7604a.f20473B);
        c7353e.m24321d(10);
        c7353e.m24368x(0);
        c7353e.m24366w(0);
        c7353e.m24270a("");
        c7353e.m24370y(1);
        c7353e.m24315b(false);
        c7353e.m24358s(1);
        c7353e.m24271a(true);
        return c7353e;
    }

    /* renamed from: g */
    public final C7353e m24403g(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return m24392b();
            }
            C7353e m24393b = m24393b(str);
            return m24393b == null ? m24392b() : m24393b;
        } catch (Exception unused) {
            return m24392b();
        }
    }

    /* renamed from: d */
    public final C7356h m24397d(String str, String str2) {
        C7356h m24386h = m24386h(str, str2);
        return m24386h == null ? C7356h.m24423l() : m24386h;
    }
}
