package com.apm.insight.p010d;

import com.apm.insight.C0790i;
import com.apm.insight.CrashType;
import com.apm.insight.InterfaceC0780g;
import com.apm.insight.entity.C0772a;
import com.apm.insight.p019k.C0802d;
import com.apm.insight.runtime.C0872p;
import com.apm.insight.runtime.p021a.C0851f;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.apm.insight.d.a */
/* loaded from: classes.dex */
public class C0765a {
    /* renamed from: a */
    public static void m1270a(String str) {
        m1271a(str, null, null, null);
    }

    /* renamed from: a */
    public static void m1271a(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, InterfaceC0780g interfaceC0780g) {
        m1272a(str, map, map2, null, interfaceC0780g);
    }

    /* renamed from: a */
    public static void m1272a(final String str, final Map<? extends String, ? extends String> map, final Map<String, String> map2, final Map<String, String> map3, final InterfaceC0780g interfaceC0780g) {
        final long currentTimeMillis = System.currentTimeMillis();
        try {
            C0872p.m2145b().m2196a(new Runnable() { // from class: com.apm.insight.d.a.1
                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    try {
                        C0772a m2029a = C0851f.m2028a().m2029a(CrashType.DART, C0772a.m1309a(currentTimeMillis, C0790i.m1486g(), str));
                        if (map != null) {
                            JSONObject optJSONObject = m2029a.m1343h().optJSONObject("custom");
                            if (optJSONObject == null) {
                                optJSONObject = new JSONObject();
                            }
                            C0772a.m1313a(optJSONObject, (Map<? extends String, ? extends String>) map);
                            m2029a.m1329a("custom", optJSONObject);
                        }
                        if (map2 != null) {
                            JSONObject optJSONObject2 = m2029a.m1343h().optJSONObject("custom_long");
                            if (optJSONObject2 == null) {
                                optJSONObject2 = new JSONObject();
                            }
                            C0772a.m1313a(optJSONObject2, (Map<? extends String, ? extends String>) map2);
                            m2029a.m1329a("custom_long", optJSONObject2);
                        }
                        if (map3 != null) {
                            JSONObject optJSONObject3 = m2029a.m1343h().optJSONObject("filters");
                            if (optJSONObject3 == null) {
                                optJSONObject3 = new JSONObject();
                                m2029a.m1329a("filters", optJSONObject3);
                            }
                            C0772a.m1313a(optJSONObject3, (Map<? extends String, ? extends String>) map3);
                        }
                        z = C0802d.m1554a().m1557a(currentTimeMillis, m2029a.m1343h());
                    } catch (Throwable unused) {
                        z = false;
                    }
                    InterfaceC0780g interfaceC0780g2 = interfaceC0780g;
                    if (interfaceC0780g2 != null) {
                        try {
                            interfaceC0780g2.m1395a(z);
                        } catch (Throwable unused2) {
                        }
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }
}
