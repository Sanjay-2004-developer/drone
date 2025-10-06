package com.mbridge.msdk.mbbid.common;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.foundation.tools.v;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.out.MBConfiguration;

/* compiled from: AreaBidCommon.java */
/* loaded from: classes3.dex */
public class a {
    public static String a(Context context, String str, String str2) {
        long j2;
        StringBuffer stringBuffer = new StringBuffer();
        if (context != null) {
            try {
                if (com.mbridge.msdk.foundation.controller.b.d().g() == null) {
                    com.mbridge.msdk.foundation.controller.b.d().b(context);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        e b2 = f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (b2 == null) {
            b2 = f.a().b();
        }
        stringBuffer.append(w.a()).append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append(w.k()).append("|");
        stringBuffer.append(w.j()).append("|");
        stringBuffer.append(w.r(context)).append("|");
        stringBuffer.append(MBConfiguration.SDK_VERSION).append("|");
        stringBuffer.append(w.l(context)).append("x").append(w.m(context)).append("|");
        stringBuffer.append(w.l()).append("|");
        stringBuffer.append("|");
        stringBuffer.append(af.a(20)).append("|");
        stringBuffer.append(System.currentTimeMillis()).append("|");
        stringBuffer.append(com.mbridge.msdk.foundation.same.a.f13621a).append("|");
        stringBuffer.append(w.v()).append("|");
        stringBuffer.append(w.t()).append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append(ad.b()).append("|");
        stringBuffer.append(ad.a()).append("|");
        try {
            j2 = v.a();
        } catch (Exception unused) {
            j2 = 0;
        }
        if (j2 > 0) {
            stringBuffer.append(j2).append("|");
        } else {
            stringBuffer.append("").append("|");
        }
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append(com.mbridge.msdk.foundation.a.a.a.a().b("b")).append("|");
        stringBuffer.append(com.mbridge.msdk.foundation.a.a.a.a().b(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM));
        stringBuffer.append("|").append(w.u());
        stringBuffer.append("|").append(b2 != null ? b2.c() : "");
        stringBuffer.append("|");
        stringBuffer.append(af.f());
        stringBuffer.append("|");
        String g2 = af.g();
        if (TextUtils.isEmpty(g2)) {
            g2 = "";
        }
        stringBuffer.append(g2);
        stringBuffer.append("|");
        stringBuffer.append(af.m(str));
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append(w.g());
        stringBuffer.append("|");
        stringBuffer.append(w.f(context));
        stringBuffer.append("|");
        stringBuffer.append(w.h() + "");
        stringBuffer.append("|");
        stringBuffer.append(w.c(com.mbridge.msdk.foundation.controller.b.d().i()) + "");
        stringBuffer.append("|");
        stringBuffer.append(w.x());
        stringBuffer.append("|");
        stringBuffer.append(com.mbridge.msdk.foundation.controller.authoritycontroller.a.g() ? "1" : "2");
        stringBuffer.append("|");
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            stringBuffer.append("");
        }
        stringBuffer.append("|").append("");
        stringBuffer.append("|").append("");
        stringBuffer.append("|").append("");
        stringBuffer.append("|").append("1");
        stringBuffer.append("|").append(com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().e());
        stringBuffer.append("|");
        if (w.y() != 0) {
            stringBuffer.append(w.y() + "");
        }
        if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
            stringBuffer.append("|").append(1);
        } else {
            stringBuffer.append("|").append("");
        }
        stringBuffer.append("|").append("");
        stringBuffer.append("|").append(str2);
        stringBuffer.append("|").append(w.e(context));
        stringBuffer.append("|").append(w.d(context));
        stringBuffer.append("|").append(w.e());
        stringBuffer.append("|").append(w.b());
        stringBuffer.append("|").append(com.mbridge.msdk.f.b.f13274a);
        stringBuffer.append("|").append("");
        return u.a(stringBuffer.toString());
    }
}
