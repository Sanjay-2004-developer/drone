package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7555q;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.util.List;

/* compiled from: NativeVideoTrackingReport.java */
/* renamed from: com.mbridge.msdk.mbnative.controller.c */
/* loaded from: classes3.dex */
public class C7848c {

    /* renamed from: a */
    private static final String f21825a = "com.mbridge.msdk.mbnative.controller.c";

    /* renamed from: a */
    public static void m26974a(Context context, String str) {
        if (context != null) {
            try {
                C7555q m25390a = C7555q.m25390a(C7546h.m25341a(context));
                if (TextUtils.isEmpty(str) || m25390a == null || m25390a.m25391a() <= 0) {
                    return;
                }
                List<C7601n> m25393a = m25390a.m25393a("2000022");
                List<C7601n> m25393a2 = m25390a.m25393a("2000021");
                List<C7601n> m25393a3 = m25390a.m25393a("2000043");
                String m25585a = C7601n.m25585a(m25393a2);
                String m25587b = C7601n.m25587b(m25393a);
                String m25589c = C7601n.m25589c(m25393a3);
                StringBuilder sb = new StringBuilder();
                if (!TextUtils.isEmpty(m25585a)) {
                    sb.append(m25585a);
                }
                if (!TextUtils.isEmpty(m25587b)) {
                    sb.append(m25587b);
                }
                if (!TextUtils.isEmpty(m25589c)) {
                    sb.append(m25589c);
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    return;
                }
                String sb2 = sb.toString();
                if (context == null || TextUtils.isEmpty(sb2) || TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    new C7687a(context).post(0, C7658d.m25828a().f20754a, C7701q.m26126a(sb2, context, str), new AbstractC7688b() { // from class: com.mbridge.msdk.mbnative.controller.c.1
                        @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                        public final void onSuccess(String str2) {
                            C7712aa.m26198d(C7848c.f21825a, str2);
                        }

                        @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                        public final void onFailed(String str2) {
                            C7712aa.m26198d(C7848c.f21825a, str2);
                        }
                    });
                } catch (Exception e2) {
                    e2.printStackTrace();
                    C7712aa.m26198d(f21825a, e2.getMessage());
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }
}
