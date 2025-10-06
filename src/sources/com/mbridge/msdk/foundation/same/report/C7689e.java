package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7356h;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: DefaultDecorate.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.e */
/* loaded from: classes3.dex */
public final class C7689e implements InterfaceC7686d {
    @Override // com.mbridge.msdk.foundation.same.report.InterfaceC7686d
    /* renamed from: a */
    public final C7663d mo26020a(C7679b c7679b) throws Exception {
        if (c7679b == null) {
            return null;
        }
        Context m25238g = c7679b.m25931d() == null ? C7535b.m25216d().m25238g() : c7679b.m25931d();
        String m25934g = c7679b.m25934g();
        String m25932e = c7679b.m25932e();
        String m25933f = c7679b.m25933f();
        try {
            String m26021a = m26021a(m26022a(c7679b, m25238g, m25932e, m25934g));
            c7679b.m25928a(m26021a);
            if (TextUtils.isEmpty(m26021a)) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d("CommonReport", "decorate report data is null");
                }
                return null;
            }
            C7663d m26123a = C7701q.m26123a(m25238g);
            m26123a.m25843a("data", URLEncoder.encode(m26021a, C7199b.f17716L));
            if (TextUtils.isEmpty(m25932e)) {
                m25932e = C7535b.m25216d().m25239h();
            }
            m26123a.m25843a("app_id", m25932e);
            m26123a.m25843a("m_sdk", "msdk");
            m26123a.m25843a("r_stid", m25933f);
            if (!TextUtils.isEmpty(m25934g)) {
                m26123a.m25843a(MBridgeConstans.PROPERTIES_UNIT_ID, m25934g);
            }
            return m26123a;
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("CommonReport", "decorate report data error: " + e2.getMessage());
            }
            return null;
        }
    }

    /* renamed from: a */
    private Map<String, String> m26022a(C7679b c7679b, Context context, String str, String str2) {
        if (c7679b == null) {
            return null;
        }
        Map<String, String> m25940m = c7679b.m25940m();
        if (m25940m == null) {
            m25940m = new HashMap<>();
        }
        if (!TextUtils.isEmpty(c7679b.m25935h())) {
            m25940m.put("adtp", c7679b.m25935h());
        }
        if (!TextUtils.isEmpty(str2)) {
            m25940m.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
            String str3 = C7535b.f20180c.get(str2);
            if (TextUtils.isEmpty(str)) {
                str = C7535b.m25216d().m25239h();
            }
            C7356h m24399e = C7354f.m24384a().m24399e(str, str2);
            if (m24399e != null && !TextUtils.isEmpty(m24399e.m24427b())) {
                m25940m.put("us_rid", m24399e.m24427b());
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = "";
            }
            m25940m.put("u_stid", str3);
        }
        C7353e m24393b = C7354f.m24384a().m24393b(str);
        if (m24393b == null) {
            m24393b = C7354f.m24384a().m24392b();
        }
        if (!TextUtils.isEmpty(m24393b.m24341k())) {
            m25940m.put("as_rid", m24393b.m24341k());
        }
        try {
            String m25936i = c7679b.m25936i();
            String m24343l = m24393b.m24343l();
            JSONArray m24365w = m24393b.m24365w();
            if (m24365w != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= m24365w.length()) {
                        break;
                    }
                    if (m25936i.equals(m24365w.getString(i2))) {
                        m24343l = "1.0";
                        break;
                    }
                    i2++;
                }
            }
            if (!TextUtils.isEmpty(m24343l)) {
                m25940m.put("log_rate", m24343l);
            } else {
                m25940m.put("log_rate", "-1");
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        String m25936i2 = c7679b.m25936i();
        if (!TextUtils.isEmpty(m25936i2)) {
            m25940m.put(C7198a.h.f17580W, m25936i2);
        }
        if (context != null) {
            m25940m.put("network_type", String.valueOf(C7748w.m26456r(context)));
            m25940m.put("network_available", String.valueOf(C7717af.m26286d(context)));
        }
        if (c7679b.m25942o()) {
            m25940m.put(IronSourceConstants.EVENTS_DURATION, String.valueOf(c7679b.m25941n()));
        }
        return m25940m;
    }

    /* renamed from: a */
    private String m26021a(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            if (map.containsKey("unitId") && map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID)) {
                map.remove("unitId");
            }
            StringBuilder sb = new StringBuilder();
            try {
                int i2 = 0;
                for (String str : map.keySet()) {
                    if (!TextUtils.isEmpty(str)) {
                        String str2 = map.get(str);
                        if (i2 == 0) {
                            sb.append(str);
                            sb.append(C7198a.i.f17663b);
                            if (str2 == null) {
                                str2 = "";
                            }
                            sb.append(str2);
                        } else {
                            sb.append(C7198a.i.f17665c);
                            sb.append(str);
                            sb.append(C7198a.i.f17663b);
                            if (str2 == null) {
                                str2 = "";
                            }
                            sb.append(str2);
                        }
                        i2++;
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d("CommonReport", e2.getMessage());
                }
                sb = null;
            }
            if (sb != null && sb.length() > 0) {
                return sb.toString();
            }
        }
        return null;
    }
}
