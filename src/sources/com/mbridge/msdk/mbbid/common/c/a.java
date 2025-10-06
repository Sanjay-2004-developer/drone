package com.mbridge.msdk.mbbid.common.c;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.d.b;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.w;
import java.util.HashMap;

/* compiled from: BidReport.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14679a = "com.mbridge.msdk.mbbid.common.c.a";

    public static void a(Context context, String str, String str2, String str3, String str4) {
        String str5;
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (ac.a().a("r_l_b_m_t_b_l", true)) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("result", "1");
                hashMap.put("network_type", w.r(context) + "");
                hashMap.put("bidid", str2);
                hashMap.put("bid_tk", str4);
                str5 = "key=2000064&result=1&network_type=";
                try {
                    m.a().a("2000064", str3, "bid", str, "", hashMap);
                    return;
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
        }
        str5 = "key=2000064&result=1&network_type=";
        try {
            StringBuilder sb = new StringBuilder(str5);
            sb.append(w.r(context));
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
            if (k.a().c()) {
                k.a().a(sb.toString());
                return;
            }
            new com.mbridge.msdk.foundation.same.report.d.a(context).post(0, d.a().f13865a, q.a(sb.toString(), context, str), new b() { // from class: com.mbridge.msdk.mbbid.common.c.a.1
                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onSuccess(String str6) {
                    aa.d(a.f14679a, str6);
                }

                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onFailed(String str6) {
                    aa.d(a.f14679a, str6);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            aa.d(f14679a, e2.getMessage());
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (ac.a().a("r_l_b_m_t_b_l", true)) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("result", "2");
                hashMap.put("network_type", w.r(context) + "");
                hashMap.put("reason", str2);
                m.a().a("2000064", str3, "bid", str, "", hashMap);
                return;
            } catch (Exception unused) {
            }
        }
        try {
            new com.mbridge.msdk.foundation.same.report.d.a(context).post(0, d.a().f13865a, q.a("key=2000064&result=2&network_type=" + w.r(context) + "&reason=" + str2 + "&ts=" + System.currentTimeMillis() + "&lrid=" + str3 + "&unit_id=" + str, context, str), new b() { // from class: com.mbridge.msdk.mbbid.common.c.a.2
                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onSuccess(String str4) {
                    aa.d(a.f14679a, str4);
                }

                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onFailed(String str4) {
                    aa.d(a.f14679a, str4);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            aa.d(f14679a, e2.getMessage());
        }
    }
}
