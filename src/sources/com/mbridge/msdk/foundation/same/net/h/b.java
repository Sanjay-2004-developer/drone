package com.mbridge.msdk.foundation.same.net.h;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.foundation.same.net.m;
import com.mbridge.msdk.foundation.same.net.o;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.out.CustomInfoManager;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.io.File;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: CommonAsyncHttpRequest.java */
/* loaded from: classes3.dex */
public class b {
    private static final String TAG = "b";
    protected Context mContext;

    public b(Context context) {
        if (context == null) {
            this.mContext = com.mbridge.msdk.foundation.controller.b.d().g();
        } else {
            this.mContext = context.getApplicationContext();
        }
    }

    public void addExtraParams(String str, d dVar) {
        if (dVar != null) {
            dVar.a(MRAIDPresenter.OPEN, com.mbridge.msdk.foundation.same.a.v);
            String a2 = Aa.a();
            if (a2 == null) {
                a2 = "";
            }
            dVar.a("channel", a2);
            dVar.a("band_width", com.mbridge.msdk.foundation.same.net.a.a().e() + "");
            String str2 = dVar.c().get(MBridgeConstans.PROPERTIES_UNIT_ID);
            if (str2 != null) {
                String customInfoByUnitId = CustomInfoManager.getInstance().getCustomInfoByUnitId(str2, str);
                if (!TextUtils.isEmpty(customInfoByUnitId)) {
                    dVar.a("ch_info", customInfoByUnitId);
                }
                h e2 = com.mbridge.msdk.c.f.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), str2);
                if (e2 != null && !TextUtils.isEmpty(e2.a())) {
                    dVar.a("u_stid", e2.a());
                }
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.g()) {
                dVar.a("dev_source", "2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                dVar.a("re_domain", "1");
            }
        }
    }

    public void get(int i2, String str, d dVar, com.mbridge.msdk.foundation.same.net.e eVar) {
        get(i2, str, dVar, new com.mbridge.msdk.foundation.same.net.b(), eVar, false, false);
    }

    public void getLoadOrSetting(int i2, String str, d dVar, com.mbridge.msdk.foundation.same.net.e eVar) {
        getLoadOrSetting(i2, str, dVar, new com.mbridge.msdk.foundation.same.net.b(), eVar, true);
    }

    public void getLoadOrSetting(int i2, String str, d dVar, m mVar, com.mbridge.msdk.foundation.same.net.e eVar, boolean z) {
        get(i2, str, dVar, mVar, eVar, z, false);
    }

    public void getCampaign(int i2, String str, d dVar, m mVar, com.mbridge.msdk.foundation.same.net.e eVar) {
        int aI;
        d dVar2;
        try {
            com.mbridge.msdk.c.e g2 = com.mbridge.msdk.c.f.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
            if (TextUtils.isEmpty(str)) {
                aI = g2.aJ();
            } else {
                aI = g2.aI();
            }
            String a2 = com.mbridge.msdk.foundation.same.net.g.d.a().a(str, aI);
            if (mVar == null) {
                mVar = new com.mbridge.msdk.foundation.same.net.b();
            }
            if (aI < 2) {
                postV5(i2, a2, dVar, eVar, mVar, true);
                return;
            }
            if (aI % 2 == 0) {
                if (dVar == null) {
                    dVar = new d();
                }
                dVar2 = dVar;
                JSONArray b2 = com.mbridge.msdk.foundation.db.a.a.a().b();
                if (b2 != null) {
                    String jSONArray = b2.toString();
                    int b3 = com.mbridge.msdk.foundation.same.net.g.d.a().b();
                    if (b3 > 0 && jSONArray.length() > b3) {
                        post(i2, a2, dVar2, mVar, eVar, true, false);
                        return;
                    }
                    dVar2.a(d.f13890e, jSONArray);
                }
            } else {
                dVar2 = dVar;
            }
            get(i2, a2, dVar2, mVar, eVar, true, true);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                aa.d(TAG, e2.getMessage());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0143 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void get(int r14, java.lang.String r15, com.mbridge.msdk.foundation.same.net.h.d r16, com.mbridge.msdk.foundation.same.net.m r17, com.mbridge.msdk.foundation.same.net.e r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.h.b.get(int, java.lang.String, com.mbridge.msdk.foundation.same.net.h.d, com.mbridge.msdk.foundation.same.net.m, com.mbridge.msdk.foundation.same.net.e, boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void get(int r3, java.lang.String r4, java.util.Map<java.lang.String, java.lang.String> r5, com.mbridge.msdk.foundation.same.net.m r6, com.mbridge.msdk.foundation.same.net.e r7) {
        /*
            r2 = this;
            if (r5 != 0) goto L7
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
        L7:
            com.mbridge.msdk.foundation.controller.b r0 = com.mbridge.msdk.foundation.controller.b.d()
            java.lang.String r0 = r0.h()
            java.lang.String r1 = "app_id"
            r5.put(r1, r0)
            java.lang.String r0 = "sdk_version"
            java.lang.String r1 = "MAL_16.5.81"
            r5.put(r0, r1)
            java.lang.String r0 = "platform"
            java.lang.String r1 = "1"
            r5.put(r0, r1)
            java.lang.String r5 = r2.asUrlParams(r5)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L40
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            java.lang.String r4 = "?"
            r0.append(r4)
            r0.append(r5)
            java.lang.String r4 = r0.toString()
        L40:
            boolean r5 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r5 == 0) goto L57
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "get wx scheme url = "
            r5.<init>(r0)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            java.lang.String r0 = "AppletsModel"
            com.mbridge.msdk.foundation.tools.aa.a(r0, r5)
        L57:
            r5 = 0
            r0 = 0
            if (r3 == 0) goto L70
            r1 = 1
            if (r3 == r1) goto L6a
            r1 = 2
            if (r3 == r1) goto L62
            goto L76
        L62:
            com.mbridge.msdk.foundation.same.net.e.c r3 = new com.mbridge.msdk.foundation.same.net.e.c     // Catch: java.lang.Exception -> L68
            r3.<init>(r5, r4, r0, r7)     // Catch: java.lang.Exception -> L68
            goto L75
        L68:
            goto L76
        L6a:
            com.mbridge.msdk.foundation.same.net.e.d r3 = new com.mbridge.msdk.foundation.same.net.e.d     // Catch: java.lang.Exception -> L68
            r3.<init>(r5, r4, r0, r7)     // Catch: java.lang.Exception -> L68
            goto L75
        L70:
            com.mbridge.msdk.foundation.same.net.e.f r3 = new com.mbridge.msdk.foundation.same.net.e.f     // Catch: java.lang.Exception -> L68
            r3.<init>(r5, r4, r0, r7)     // Catch: java.lang.Exception -> L68
        L75:
            r0 = r3
        L76:
            if (r0 == 0) goto L85
            r0.a(r6)     // Catch: java.lang.Exception -> L85
            int r3 = r0.h()     // Catch: java.lang.Exception -> L85
            r0.b(r3)     // Catch: java.lang.Exception -> L85
            com.mbridge.msdk.foundation.same.net.o.b(r0)     // Catch: java.lang.Exception -> L85
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.h.b.get(int, java.lang.String, java.util.Map, com.mbridge.msdk.foundation.same.net.m, com.mbridge.msdk.foundation.same.net.e):void");
    }

    private String asUrlParams(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            StringBuilder sb = new StringBuilder();
            try {
                for (String str : map.keySet()) {
                    if (!TextUtils.isEmpty(str)) {
                        String str2 = map.get(str);
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "";
                        }
                        sb.append(a.i.f11174c);
                        sb.append(str);
                        sb.append(a.i.f11173b);
                        sb.append(str2);
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.d(TAG, e2.getMessage());
                }
                sb = null;
            }
            if (sb != null && sb.length() > 0) {
                return sb.toString();
            }
        }
        return null;
    }

    public static void downloadFile(File file, String str, com.mbridge.msdk.foundation.same.net.e eVar) {
        o.a().a(file, str, eVar);
    }

    public void choiceV3OrV5BySetting(int i2, d dVar, com.mbridge.msdk.foundation.same.net.e eVar, String str) {
        choiceV3OrV5BySetting(i2, dVar, eVar, str, new com.mbridge.msdk.foundation.same.net.b());
    }

    public void choiceV3OrV5BySetting(int i2, d dVar, com.mbridge.msdk.foundation.same.net.e eVar, String str, m mVar) {
        int aI;
        com.mbridge.msdk.c.e g2 = com.mbridge.msdk.c.f.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
        if (TextUtils.isEmpty(str)) {
            aI = g2.aJ();
        } else {
            aI = g2.aI();
        }
        String a2 = com.mbridge.msdk.foundation.same.net.g.d.a().a(str, aI);
        if (aI < 2) {
            if (mVar == null) {
                postV5(i2, a2, dVar, eVar);
                return;
            } else {
                postV5(i2, a2, dVar, eVar, mVar, false);
                return;
            }
        }
        if (aI % 2 == 0) {
            if (dVar == null) {
                dVar = new d();
            }
            JSONArray b2 = com.mbridge.msdk.foundation.db.a.a.a().b();
            if (b2 != null) {
                String jSONArray = b2.toString();
                int b3 = com.mbridge.msdk.foundation.same.net.g.d.a().b();
                if (b3 > 0 && jSONArray.length() > b3) {
                    post(i2, a2, dVar, eVar);
                    return;
                }
                dVar.a(d.f13890e, jSONArray);
            }
        }
        d dVar2 = dVar;
        if (mVar == null) {
            getLoadOrSetting(i2, a2, dVar2, eVar);
        } else {
            getLoadOrSetting(i2, a2, dVar2, mVar, eVar, true);
        }
    }

    public void postV5(int i2, String str, d dVar, com.mbridge.msdk.foundation.same.net.e eVar) {
        String str2 = dVar.c().get("sign");
        if (str2 == null) {
            str2 = "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        dVar.a("ts", currentTimeMillis + "");
        dVar.a(ApsMetricsDataMap.APSMETRICS_FIELD_STARTTIME, SameMD5.getMD5(currentTimeMillis + str2));
        post(i2, str, dVar, new com.mbridge.msdk.foundation.same.net.b(), eVar, false, false);
    }

    public void postV5(int i2, String str, d dVar, com.mbridge.msdk.foundation.same.net.e eVar, m mVar, boolean z) {
        String str2 = dVar.c().get("sign");
        if (str2 == null) {
            str2 = "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        dVar.a("ts", currentTimeMillis + "");
        dVar.a(ApsMetricsDataMap.APSMETRICS_FIELD_STARTTIME, SameMD5.getMD5(currentTimeMillis + str2));
        if (mVar != null) {
            post(i2, str, dVar, mVar, eVar, z, false);
        } else {
            post(i2, str, dVar, new com.mbridge.msdk.foundation.same.net.b(), eVar, z, false);
        }
    }

    public void post(int i2, String str, d dVar, com.mbridge.msdk.foundation.same.net.e eVar) {
        post(i2, str, dVar, new com.mbridge.msdk.foundation.same.net.b(), eVar, false, false);
    }

    public void postFocusReport(int i2, String str, d dVar, com.mbridge.msdk.foundation.same.net.e eVar) {
        post(i2, str, dVar, new com.mbridge.msdk.foundation.same.net.b(), eVar, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009a A[Catch: Exception -> 0x00e9, TRY_ENTER, TryCatch #3 {Exception -> 0x00e9, blocks: (B:25:0x009a, B:27:0x00a0, B:52:0x00ab, B:59:0x00ce, B:63:0x00ed), top: B:23:0x0098 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void post(int r15, java.lang.String r16, com.mbridge.msdk.foundation.same.net.h.d r17, com.mbridge.msdk.foundation.same.net.m r18, com.mbridge.msdk.foundation.same.net.e r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.h.b.post(int, java.lang.String, com.mbridge.msdk.foundation.same.net.h.d, com.mbridge.msdk.foundation.same.net.m, com.mbridge.msdk.foundation.same.net.e, boolean, boolean):void");
    }
}
