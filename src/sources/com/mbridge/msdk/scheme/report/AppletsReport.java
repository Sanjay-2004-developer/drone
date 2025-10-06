package com.mbridge.msdk.scheme.report;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7748w;

/* loaded from: classes3.dex */
public class AppletsReport {
    public static final String APPLETS_API_VALUE = "2000118";
    private static final String TAG = "com.mbridge.msdk.scheme.report.AppletsReport";

    public static void reportAppletsLoadState(Context context, String str, String str2, String str3) {
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                StringBuffer stringBuffer = new StringBuffer("key=2000118&");
                stringBuffer.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
                stringBuffer.append("unit_id=" + str2 + C7198a.i.f17665c);
                if (!TextUtils.isEmpty(C7604a.f20488l)) {
                    stringBuffer.append("b=" + C7604a.f20488l + C7198a.i.f17665c);
                }
                if (!TextUtils.isEmpty(C7604a.f20489m)) {
                    stringBuffer.append("c=" + C7604a.f20489m + C7198a.i.f17665c);
                }
                stringBuffer.append("hb=0&");
                if (!TextUtils.isEmpty(str3)) {
                    stringBuffer.append("rid_n=").append(str3).append(C7198a.i.f17665c);
                }
                stringBuffer.append("reason=" + str);
                if (C7695k.m26035a().m26047c()) {
                    C7695k.m26035a().m26045a(stringBuffer.toString());
                } else {
                    reportLoadData(context, stringBuffer.toString());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private static void reportLoadData(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            new C7687a(context).post(0, C7658d.m25828a().f20754a, C7701q.m26125a(str, context), new AbstractC7688b() { // from class: com.mbridge.msdk.scheme.report.AppletsReport.1
                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onSuccess(String str2) {
                    C7712aa.m26198d(AppletsReport.TAG, str2);
                }

                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onFailed(String str2) {
                    C7712aa.m26198d(AppletsReport.TAG, str2);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }
}
