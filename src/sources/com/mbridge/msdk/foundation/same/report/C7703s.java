package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* compiled from: SameCommonReporter.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.s */
/* loaded from: classes3.dex */
public final class C7703s {

    /* renamed from: a */
    private final String f21049a;

    /* renamed from: b */
    private final Map<String, String> f21050b;

    private C7703s(a aVar) {
        this.f21049a = aVar.f21051a;
        this.f21050b = aVar.f21052b;
    }

    /* renamed from: a */
    public final void m26173a(String str) {
        String str2;
        if (TextUtils.isEmpty(this.f21049a)) {
            return;
        }
        StringBuilder sb = new StringBuilder("key=");
        sb.append(this.f21049a);
        C7663d c7663d = null;
        try {
            str2 = m26172a(this.f21050b);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("SameCommonReporter", e2.getMessage());
            }
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(str2);
        }
        if (C7695k.m26035a().m26047c()) {
            C7695k.m26035a().m26045a(sb.toString());
            return;
        }
        try {
            c7663d = C7701q.m26126a(sb.toString(), C7535b.m25216d().m25238g(), str);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("SameCommonReporter", e3.getMessage());
            }
        }
        if (c7663d == null || c7663d == null) {
            return;
        }
        try {
            new C7687a(C7535b.m25216d().m25238g()).post(0, C7658d.m25828a().f20754a, c7663d, new b());
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("SameCommonReporter", e4.getMessage());
            }
        }
    }

    /* renamed from: a */
    private String m26172a(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            StringBuilder sb = new StringBuilder();
            try {
                for (String str : map.keySet()) {
                    if (!TextUtils.isEmpty(str)) {
                        String str2 = map.get(str);
                        if (!TextUtils.isEmpty(str2)) {
                            try {
                                str2 = URLEncoder.encode(str2, C7199b.f17716L);
                            } catch (Exception e2) {
                                if (MBridgeConstans.DEBUG) {
                                    C7712aa.m26198d("SameCommonReporter", e2.getMessage());
                                }
                            }
                            sb.append(C7198a.i.f17665c);
                            sb.append(str);
                            sb.append(C7198a.i.f17663b);
                            sb.append(str2);
                        }
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d("SameCommonReporter", e3.getMessage());
                }
                sb = null;
            }
            if (sb != null && sb.length() > 0) {
                return sb.toString();
            }
        }
        return null;
    }

    /* compiled from: SameCommonReporter.java */
    /* renamed from: com.mbridge.msdk.foundation.same.report.s$a */
    public static class a {

        /* renamed from: a */
        private final String f21051a;

        /* renamed from: b */
        private final Map<String, String> f21052b = new HashMap();

        public a(String str) {
            this.f21051a = str;
        }

        /* renamed from: a */
        public final a m26176a(String str, String str2) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.f21052b.put(str, str2);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        C7712aa.m26198d("SameCommonReporter", e2.getMessage());
                    }
                }
            }
            return this;
        }

        /* renamed from: a */
        public final C7703s m26177a() {
            return new C7703s(this);
        }
    }

    /* compiled from: SameCommonReporter.java */
    /* renamed from: com.mbridge.msdk.foundation.same.report.s$b */
    private static final class b extends AbstractC7688b {
        @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
        public final void onSuccess(String str) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a("SameCommonReporter", "report success for： " + str);
            }
        }

        @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
        public final void onFailed(String str) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a("SameCommonReporter", "report failed for： " + str);
            }
        }
    }
}
