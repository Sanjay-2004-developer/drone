package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.aa;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* compiled from: SameCommonReporter.java */
/* loaded from: classes3.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    private final String f14140a;

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, String> f14141b;

    private s(a aVar) {
        this.f14140a = aVar.f14142a;
        this.f14141b = aVar.f14143b;
    }

    public final void a(String str) {
        String str2;
        if (TextUtils.isEmpty(this.f14140a)) {
            return;
        }
        StringBuilder sb = new StringBuilder("key=");
        sb.append(this.f14140a);
        com.mbridge.msdk.foundation.same.net.h.d dVar = null;
        try {
            str2 = a(this.f14141b);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                aa.d("SameCommonReporter", e2.getMessage());
            }
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(str2);
        }
        if (k.a().c()) {
            k.a().a(sb.toString());
            return;
        }
        try {
            dVar = q.a(sb.toString(), com.mbridge.msdk.foundation.controller.b.d().g(), str);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                aa.d("SameCommonReporter", e3.getMessage());
            }
        }
        if (dVar == null || dVar == null) {
            return;
        }
        try {
            new com.mbridge.msdk.foundation.same.report.d.a(com.mbridge.msdk.foundation.controller.b.d().g()).post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, dVar, new b());
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                aa.d("SameCommonReporter", e4.getMessage());
            }
        }
    }

    private String a(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            StringBuilder sb = new StringBuilder();
            try {
                for (String str : map.keySet()) {
                    if (!TextUtils.isEmpty(str)) {
                        String str2 = map.get(str);
                        if (!TextUtils.isEmpty(str2)) {
                            try {
                                str2 = URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L);
                            } catch (Exception e2) {
                                if (MBridgeConstans.DEBUG) {
                                    aa.d("SameCommonReporter", e2.getMessage());
                                }
                            }
                            sb.append(a.i.f11174c);
                            sb.append(str);
                            sb.append(a.i.f11173b);
                            sb.append(str2);
                        }
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    aa.d("SameCommonReporter", e3.getMessage());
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
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f14142a;

        /* renamed from: b, reason: collision with root package name */
        private final Map<String, String> f14143b = new HashMap();

        public a(String str) {
            this.f14142a = str;
        }

        public final a a(String str, String str2) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.f14143b.put(str, str2);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        aa.d("SameCommonReporter", e2.getMessage());
                    }
                }
            }
            return this;
        }

        public final s a() {
            return new s(this);
        }
    }

    /* compiled from: SameCommonReporter.java */
    private static final class b extends com.mbridge.msdk.foundation.same.report.d.b {
        @Override // com.mbridge.msdk.foundation.same.report.d.b
        public final void onSuccess(String str) {
            if (MBridgeConstans.DEBUG) {
                aa.a("SameCommonReporter", "report success for： " + str);
            }
        }

        @Override // com.mbridge.msdk.foundation.same.report.d.b
        public final void onFailed(String str) {
            if (MBridgeConstans.DEBUG) {
                aa.a("SameCommonReporter", "report failed for： " + str);
            }
        }
    }
}
