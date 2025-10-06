package com.mbridge.msdk.c;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ai;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SettingManager.java */
/* loaded from: classes3.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public static final String f12324a = "f";

    /* renamed from: b, reason: collision with root package name */
    private static f f12325b;

    /* renamed from: c, reason: collision with root package name */
    private static HashMap<String, h> f12326c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private static volatile e f12327d = null;

    private f() {
    }

    public static synchronized f a() {
        f fVar;
        synchronized (f.class) {
            if (f12325b == null) {
                f12325b = new f();
            }
            fVar = f12325b;
        }
        return fVar;
    }

    public final boolean a(String str) {
        e b2 = b(str);
        if (b2 != null) {
            return b2.Z() + (b2.Y() * 1000) <= System.currentTimeMillis();
        }
        return true;
    }

    public final boolean a(String str, int i2, String str2) {
        try {
            Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
            String str3 = str + "_" + i2 + "_" + str2;
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = 0;
            long longValue = ((Long) ai.b(g2, str3, 0L)).longValue();
            e b2 = b(str);
            if (b2 == null) {
                b2 = a().b();
            } else {
                j2 = longValue;
            }
            if (j2 + (b2.S() * 1000) > currentTimeMillis) {
                return false;
            }
            ai.a(g2, str3, Long.valueOf(currentTimeMillis));
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public final boolean a(String str, String str2) {
        e b2 = b(str2);
        if (a(str2) && a(str2, 1, str)) {
            new g().a(com.mbridge.msdk.foundation.controller.b.d().g(), str2, com.mbridge.msdk.foundation.controller.b.d().j());
        }
        h e2 = e(str2, str);
        if (b2 != null && e2 != null) {
            long U = b2.U() * 1000;
            if (e2.u() + U > System.currentTimeMillis()) {
                return false;
            }
        }
        return true;
    }

    public final void b(String str, String str2) {
        com.mbridge.msdk.foundation.a.a.a.a().a(str, str2);
        f12327d = e.c(str2);
        if (f12327d != null) {
            f12327d.ai();
        }
    }

    public final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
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
                        jSONArray.put(0, a((JSONObject) jSONArray.get(0), (JSONObject) jSONObject2.getJSONArray("unitSetting").get(0)));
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

    public final e b(String str) {
        if (f12327d == null) {
            try {
                String b2 = com.mbridge.msdk.foundation.a.a.a.a().b(str);
                if (!TextUtils.isEmpty(b2)) {
                    JSONObject jSONObject = new JSONObject(b2);
                    if (jSONObject.has("b")) {
                        jSONObject.remove("b");
                    }
                    if (jSONObject.has(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM)) {
                        jSONObject.remove(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM);
                    }
                    f12327d = e.c(jSONObject.toString());
                    if (f12327d != null) {
                        f12327d.ai();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return f12327d;
    }

    public final String c(String str) {
        if (str == null) {
            return "";
        }
        try {
            String b2 = com.mbridge.msdk.foundation.a.a.a.a().b(str);
            return b2 == null ? "" : b2;
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            return "";
        }
    }

    public static void a(Context context, String str) {
        FastKV fastKV;
        com.mbridge.msdk.foundation.controller.c.a();
        Map<String, Object> map = null;
        try {
            fastKV = new FastKV.Builder(com.mbridge.msdk.foundation.same.b.e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_CONFIG), "mbridge").build();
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
                            f12326c.put(str2, h.b((String) map.get(str2)));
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
                    f12326c.put(str3, h.b((String) all.get(str3)));
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public final h c(String str, String str2) {
        h e2 = e(str, str2);
        return e2 == null ? h.l() : e2;
    }

    public final h e(String str, String str2) {
        h h2 = h(str, str2);
        if (h2 != null && h2.j() == 0) {
            h2.c(1);
        }
        return h2;
    }

    private h h(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = com.mbridge.msdk.foundation.controller.b.d().h();
        }
        String str3 = str + "_" + str2;
        if (f12326c.containsKey(str3)) {
            return f12326c.get(str3);
        }
        h hVar = null;
        try {
            hVar = h.b(com.mbridge.msdk.foundation.a.a.a.a().b(str3));
            f12326c.put(str3, hVar);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return hVar;
    }

    public final h f(String str, String str2) {
        return h(str, str2);
    }

    public final void a(String str, String str2, String str3) {
        String str4 = str + "_" + str2;
        com.mbridge.msdk.foundation.a.a.a.a().a(str4, str3);
        f12326c.put(str4, h.b(str3));
    }

    public final String d(String str) {
        return com.mbridge.msdk.foundation.a.a.a.a().b("ivreward_" + str);
    }

    public final void e(String str) {
        com.mbridge.msdk.foundation.a.a.a.a().c("ivreward_" + str);
    }

    public final void f(String str) {
        try {
            String c2 = c(str);
            if (TextUtils.isEmpty(c2)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(c2);
            jSONObject.put("current_time", System.currentTimeMillis());
            b(str, jSONObject.toString());
        } catch (Throwable th) {
            aa.d(f12324a, th.getMessage());
        }
    }

    public final void g(String str, String str2) {
        try {
            String b2 = com.mbridge.msdk.foundation.a.a.a.a().b(str + "_" + str2);
            if (TextUtils.isEmpty(b2)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(b2);
            jSONObject.put("current_time", System.currentTimeMillis());
            a(str, str2, jSONObject.toString());
        } catch (Throwable th) {
            aa.d(f12324a, th.getMessage());
        }
    }

    public final e b() {
        e eVar = new e();
        eVar.r(1);
        eVar.e(true);
        eVar.c(3600L);
        eVar.d(0L);
        eVar.d(false);
        eVar.c(false);
        eVar.a(7200L);
        eVar.b("<mvpackage>mbridge</mvpackage>");
        eVar.p(1);
        eVar.b(1800L);
        eVar.q(259200);
        eVar.e(10L);
        eVar.k(1);
        eVar.j(1);
        eVar.l(1);
        eVar.m(0);
        eVar.n(1);
        eVar.o(-1);
        eVar.c(0);
        eVar.e(com.mbridge.msdk.c.a.b.f12262a);
        eVar.d(com.mbridge.msdk.c.a.b.f12263b);
        eVar.b(120);
        eVar.f(false);
        eVar.t(0);
        eVar.u(120);
        eVar.v(1);
        eVar.g(com.mbridge.msdk.foundation.same.a.x);
        eVar.f(com.mbridge.msdk.foundation.same.a.A);
        eVar.e(com.mbridge.msdk.foundation.same.a.z);
        eVar.a(10);
        eVar.h(com.mbridge.msdk.foundation.same.a.B);
        eVar.d(10);
        eVar.x(0);
        eVar.w(0);
        eVar.a("");
        eVar.y(1);
        eVar.b(false);
        eVar.s(1);
        eVar.a(true);
        return eVar;
    }

    public final e g(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return b();
            }
            e b2 = b(str);
            return b2 == null ? b() : b2;
        } catch (Exception unused) {
            return b();
        }
    }

    public final h d(String str, String str2) {
        h h2 = h(str, str2);
        return h2 == null ? h.l() : h2;
    }
}
