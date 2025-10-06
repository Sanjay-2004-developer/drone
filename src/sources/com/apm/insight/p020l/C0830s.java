package com.apm.insight.p020l;

import android.text.TextUtils;
import com.apm.insight.C0790i;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C0772a;
import com.apm.insight.entity.Header;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.apm.insight.l.s */
/* loaded from: classes.dex */
public final class C0830s {
    /* renamed from: a */
    public static void m1786a(C0772a c0772a, Header header, CrashType crashType) {
        if (c0772a != null) {
            m1787a(c0772a.m1343h(), header, crashType);
        }
    }

    /* renamed from: a */
    public static void m1787a(JSONObject jSONObject, Header header, CrashType crashType) {
        if (jSONObject == null || crashType == null) {
            return;
        }
        long optLong = jSONObject.optLong("crash_time");
        String m2185a = C0790i.m1479c().m2185a();
        if (optLong <= 0 || TextUtils.isEmpty(crashType.getName())) {
            return;
        }
        try {
            String str = "android__" + m2185a + "_" + optLong + "_" + crashType;
            if (header == null || (jSONObject = header.m1308f()) != null) {
                jSONObject.put("unique_key", str);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}
