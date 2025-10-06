package com.mbridge.msdk.mbbid.common.p371c;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.foundation.tools.C7748w;
import java.util.HashMap;

/* compiled from: BidReport.java */
/* renamed from: com.mbridge.msdk.mbbid.common.c.a */
/* loaded from: classes3.dex */
public class C7820a {

    /* renamed from: a */
    private static final String f21621a = "com.mbridge.msdk.mbbid.common.c.a";

    /* renamed from: a */
    public static void m26827a(Context context, String str, String str2, String str3, String str4) {
        String str5;
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (C7714ac.m26204a().m26215a("r_l_b_m_t_b_l", true)) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("result", "1");
                hashMap.put("network_type", C7748w.m26456r(context) + "");
                hashMap.put("bidid", str2);
                hashMap.put("bid_tk", str4);
                str5 = "key=2000064&result=1&network_type=";
                try {
                    C7697m.m26065a().m26087a("2000064", str3, "bid", str, "", hashMap);
                    return;
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
        }
        str5 = "key=2000064&result=1&network_type=";
        try {
            StringBuilder sb = new StringBuilder(str5);
            sb.append(C7748w.m26456r(context));
            sb.append("&bidid=");
            sb.append(str2);
            sb.append("&ts=");
            sb.append(System.currentTimeMillis());
            sb.append("&lrid=");
            sb.append(str3);
            sb.append("&bid_tk=");
            sb.append(str4);
            sb.append("&unit_id=");
            sb.append(str);
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(sb.toString());
                return;
            }
            new C7687a(context).post(0, C7658d.m25828a().f20754a, C7701q.m26126a(sb.toString(), context, str), new AbstractC7688b() { // from class: com.mbridge.msdk.mbbid.common.c.a.1
                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onSuccess(String str6) {
                    C7712aa.m26198d(C7820a.f21621a, str6);
                }

                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onFailed(String str6) {
                    C7712aa.m26198d(C7820a.f21621a, str6);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            C7712aa.m26198d(f21621a, e2.getMessage());
        }
    }

    /* renamed from: a */
    public static void m26826a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (C7714ac.m26204a().m26215a("r_l_b_m_t_b_l", true)) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("result", "2");
                hashMap.put("network_type", C7748w.m26456r(context) + "");
                hashMap.put("reason", str2);
                C7697m.m26065a().m26087a("2000064", str3, "bid", str, "", hashMap);
                return;
            } catch (Exception unused) {
            }
        }
        try {
            new C7687a(context).post(0, C7658d.m25828a().f20754a, C7701q.m26126a("key=2000064&result=2&network_type=" + C7748w.m26456r(context) + "&reason=" + str2 + "&ts=" + System.currentTimeMillis() + "&lrid=" + str3 + "&unit_id=" + str, context, str), new AbstractC7688b() { // from class: com.mbridge.msdk.mbbid.common.c.a.2
                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onSuccess(String str4) {
                    C7712aa.m26198d(C7820a.f21621a, str4);
                }

                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onFailed(String str4) {
                    C7712aa.m26198d(C7820a.f21621a, str4);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            C7712aa.m26198d(f21621a, e2.getMessage());
        }
    }
}
