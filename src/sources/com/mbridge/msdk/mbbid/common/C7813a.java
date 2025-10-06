package com.mbridge.msdk.mbbid.common;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.p332a.p333a.C7525a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.tools.C7715ad;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7746u;
import com.mbridge.msdk.foundation.tools.C7747v;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p330f.C7524b;

/* compiled from: AreaBidCommon.java */
/* renamed from: com.mbridge.msdk.mbbid.common.a */
/* loaded from: classes3.dex */
public class C7813a {
    /* renamed from: a */
    public static String m26802a(Context context, String str, String str2) {
        long j2;
        StringBuffer stringBuffer = new StringBuffer();
        if (context != null) {
            try {
                if (C7535b.m25216d().m25238g() == null) {
                    C7535b.m25216d().m25229b(context);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b == null) {
            m24393b = C7354f.m24384a().m24392b();
        }
        stringBuffer.append(C7748w.m26348a()).append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append(C7748w.m26443k()).append("|");
        stringBuffer.append(C7748w.m26440j()).append("|");
        stringBuffer.append(C7748w.m26456r(context)).append("|");
        stringBuffer.append(MBConfiguration.SDK_VERSION).append("|");
        stringBuffer.append(C7748w.m26444l(context)).append("x").append(C7748w.m26446m(context)).append("|");
        stringBuffer.append(C7748w.m26445l()).append("|");
        stringBuffer.append("|");
        stringBuffer.append(C7717af.m26248a(20)).append("|");
        stringBuffer.append(System.currentTimeMillis()).append("|");
        stringBuffer.append(C7604a.f20477a).append("|");
        stringBuffer.append(C7748w.m26464v()).append("|");
        stringBuffer.append(C7748w.m26460t()).append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append(C7715ad.m26220b()).append("|");
        stringBuffer.append(C7715ad.m26217a()).append("|");
        try {
            j2 = C7747v.m26416a();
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
        stringBuffer.append(C7525a.m25066a().m25072b("b")).append("|");
        stringBuffer.append(C7525a.m25066a().m25072b(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM));
        stringBuffer.append("|").append(C7748w.m26462u());
        stringBuffer.append("|").append(m24393b != null ? m24393b.m24316c() : "");
        stringBuffer.append("|");
        stringBuffer.append(C7717af.m26290f());
        stringBuffer.append("|");
        String m26294g = C7717af.m26294g();
        if (TextUtils.isEmpty(m26294g)) {
            m26294g = "";
        }
        stringBuffer.append(m26294g);
        stringBuffer.append("|");
        stringBuffer.append(C7717af.m26309m(str));
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append(C7748w.m26434g());
        stringBuffer.append("|");
        stringBuffer.append(C7748w.m26433f(context));
        stringBuffer.append("|");
        stringBuffer.append(C7748w.m26436h() + "");
        stringBuffer.append("|");
        stringBuffer.append(C7748w.m26425c(C7535b.m25216d().m25240i()) + "");
        stringBuffer.append("|");
        stringBuffer.append(C7748w.m26468x());
        stringBuffer.append("|");
        stringBuffer.append(C7534a.m25199g() ? "1" : "2");
        stringBuffer.append("|");
        if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            stringBuffer.append("");
        }
        stringBuffer.append("|").append("");
        stringBuffer.append("|").append("");
        stringBuffer.append("|").append("");
        stringBuffer.append("|").append("1");
        stringBuffer.append("|").append(C7534a.m25189a().m25210e());
        stringBuffer.append("|");
        if (C7748w.m26470y() != 0) {
            stringBuffer.append(C7748w.m26470y() + "");
        }
        if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
            stringBuffer.append("|").append(1);
        } else {
            stringBuffer.append("|").append("");
        }
        stringBuffer.append("|").append("");
        stringBuffer.append("|").append(str2);
        stringBuffer.append("|").append(C7748w.m26431e(context));
        stringBuffer.append("|").append(C7748w.m26427d(context));
        stringBuffer.append("|").append(C7748w.m26358e());
        stringBuffer.append("|").append(C7748w.m26353b());
        stringBuffer.append("|").append(C7524b.f20083a);
        stringBuffer.append("|").append("");
        return C7746u.m26414a(stringBuffer.toString());
    }
}
