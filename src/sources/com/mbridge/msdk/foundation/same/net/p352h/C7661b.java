package com.mbridge.msdk.foundation.same.net.p352h;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.p337db.p338a.C7539a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.C7631Aa;
import com.mbridge.msdk.foundation.same.net.C7632a;
import com.mbridge.msdk.foundation.same.net.C7636b;
import com.mbridge.msdk.foundation.same.net.C7672o;
import com.mbridge.msdk.foundation.same.net.InterfaceC7643e;
import com.mbridge.msdk.foundation.same.net.InterfaceC7670m;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.out.CustomInfoManager;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7356h;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.io.File;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: CommonAsyncHttpRequest.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.h.b */
/* loaded from: classes3.dex */
public class C7661b {
    private static final String TAG = "b";
    protected Context mContext;

    public C7661b(Context context) {
        if (context == null) {
            this.mContext = C7535b.m25216d().m25238g();
        } else {
            this.mContext = context.getApplicationContext();
        }
    }

    public void addExtraParams(String str, C7663d c7663d) {
        if (c7663d != null) {
            c7663d.m25843a(MRAIDPresenter.OPEN, C7604a.f20498v);
            String m25759a = C7631Aa.m25759a();
            if (m25759a == null) {
                m25759a = "";
            }
            c7663d.m25843a("channel", m25759a);
            c7663d.m25843a("band_width", C7632a.m25764a().m25768e() + "");
            String str2 = c7663d.m25845c().get(MBridgeConstans.PROPERTIES_UNIT_ID);
            if (str2 != null) {
                String customInfoByUnitId = CustomInfoManager.getInstance().getCustomInfoByUnitId(str2, str);
                if (!TextUtils.isEmpty(customInfoByUnitId)) {
                    c7663d.m25843a("ch_info", customInfoByUnitId);
                }
                C7356h m24399e = C7354f.m24384a().m24399e(C7535b.m25216d().m25239h(), str2);
                if (m24399e != null && !TextUtils.isEmpty(m24399e.m24424a())) {
                    c7663d.m25843a("u_stid", m24399e.m24424a());
                }
            }
            if (!C7534a.m25199g()) {
                c7663d.m25843a("dev_source", "2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                c7663d.m25843a("re_domain", "1");
            }
        }
    }

    public void get(int i2, String str, C7663d c7663d, InterfaceC7643e interfaceC7643e) {
        get(i2, str, c7663d, new C7636b(), interfaceC7643e, false, false);
    }

    public void getLoadOrSetting(int i2, String str, C7663d c7663d, InterfaceC7643e interfaceC7643e) {
        getLoadOrSetting(i2, str, c7663d, new C7636b(), interfaceC7643e, true);
    }

    public void getLoadOrSetting(int i2, String str, C7663d c7663d, InterfaceC7670m interfaceC7670m, InterfaceC7643e interfaceC7643e, boolean z) {
        get(i2, str, c7663d, interfaceC7670m, interfaceC7643e, z, false);
    }

    public void getCampaign(int i2, String str, C7663d c7663d, InterfaceC7670m interfaceC7670m, InterfaceC7643e interfaceC7643e) {
        int m24280aI;
        C7663d c7663d2;
        try {
            C7353e m24403g = C7354f.m24384a().m24403g(C7535b.m25216d().m25239h());
            if (TextUtils.isEmpty(str)) {
                m24280aI = m24403g.m24281aJ();
            } else {
                m24280aI = m24403g.m24280aI();
            }
            String m25831a = C7658d.m25828a().m25831a(str, m24280aI);
            if (interfaceC7670m == null) {
                interfaceC7670m = new C7636b();
            }
            if (m24280aI < 2) {
                postV5(i2, m25831a, c7663d, interfaceC7643e, interfaceC7670m, true);
                return;
            }
            if (m24280aI % 2 == 0) {
                if (c7663d == null) {
                    c7663d = new C7663d();
                }
                c7663d2 = c7663d;
                JSONArray m25267b = C7539a.m25262a().m25267b();
                if (m25267b != null) {
                    String jSONArray = m25267b.toString();
                    int m25834b = C7658d.m25828a().m25834b();
                    if (m25834b > 0 && jSONArray.length() > m25834b) {
                        post(i2, m25831a, c7663d2, interfaceC7670m, interfaceC7643e, true, false);
                        return;
                    }
                    c7663d2.m25843a(C7663d.f20792e, jSONArray);
                }
            } else {
                c7663d2 = c7663d;
            }
            get(i2, m25831a, c7663d2, interfaceC7670m, interfaceC7643e, true, true);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d(TAG, e2.getMessage());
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
    public void get(int r14, java.lang.String r15, com.mbridge.msdk.foundation.same.net.p352h.C7663d r16, com.mbridge.msdk.foundation.same.net.InterfaceC7670m r17, com.mbridge.msdk.foundation.same.net.InterfaceC7643e r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.p352h.C7661b.get(int, java.lang.String, com.mbridge.msdk.foundation.same.net.h.d, com.mbridge.msdk.foundation.same.net.m, com.mbridge.msdk.foundation.same.net.e, boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void get(int r3, java.lang.String r4, java.util.Map<java.lang.String, java.lang.String> r5, com.mbridge.msdk.foundation.same.net.InterfaceC7670m r6, com.mbridge.msdk.foundation.same.net.InterfaceC7643e r7) {
        /*
            r2 = this;
            if (r5 != 0) goto L7
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
        L7:
            com.mbridge.msdk.foundation.controller.b r0 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            java.lang.String r0 = r0.m25239h()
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
            com.mbridge.msdk.foundation.tools.C7712aa.m26192a(r0, r5)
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
            r0.m25863a(r6)     // Catch: java.lang.Exception -> L85
            int r3 = r0.mo25799h()     // Catch: java.lang.Exception -> L85
            r0.m25871b(r3)     // Catch: java.lang.Exception -> L85
            com.mbridge.msdk.foundation.same.net.C7672o.m25905b(r0)     // Catch: java.lang.Exception -> L85
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.p352h.C7661b.get(int, java.lang.String, java.util.Map, com.mbridge.msdk.foundation.same.net.m, com.mbridge.msdk.foundation.same.net.e):void");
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
                        sb.append(C7198a.i.f17665c);
                        sb.append(str);
                        sb.append(C7198a.i.f17663b);
                        sb.append(str2);
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d(TAG, e2.getMessage());
                }
                sb = null;
            }
            if (sb != null && sb.length() > 0) {
                return sb.toString();
            }
        }
        return null;
    }

    public static void downloadFile(File file, String str, InterfaceC7643e interfaceC7643e) {
        C7672o.m25901a().m25803a(file, str, interfaceC7643e);
    }

    public void choiceV3OrV5BySetting(int i2, C7663d c7663d, InterfaceC7643e interfaceC7643e, String str) {
        choiceV3OrV5BySetting(i2, c7663d, interfaceC7643e, str, new C7636b());
    }

    public void choiceV3OrV5BySetting(int i2, C7663d c7663d, InterfaceC7643e interfaceC7643e, String str, InterfaceC7670m interfaceC7670m) {
        int m24280aI;
        C7353e m24403g = C7354f.m24384a().m24403g(C7535b.m25216d().m25239h());
        if (TextUtils.isEmpty(str)) {
            m24280aI = m24403g.m24281aJ();
        } else {
            m24280aI = m24403g.m24280aI();
        }
        String m25831a = C7658d.m25828a().m25831a(str, m24280aI);
        if (m24280aI < 2) {
            if (interfaceC7670m == null) {
                postV5(i2, m25831a, c7663d, interfaceC7643e);
                return;
            } else {
                postV5(i2, m25831a, c7663d, interfaceC7643e, interfaceC7670m, false);
                return;
            }
        }
        if (m24280aI % 2 == 0) {
            if (c7663d == null) {
                c7663d = new C7663d();
            }
            JSONArray m25267b = C7539a.m25262a().m25267b();
            if (m25267b != null) {
                String jSONArray = m25267b.toString();
                int m25834b = C7658d.m25828a().m25834b();
                if (m25834b > 0 && jSONArray.length() > m25834b) {
                    post(i2, m25831a, c7663d, interfaceC7643e);
                    return;
                }
                c7663d.m25843a(C7663d.f20792e, jSONArray);
            }
        }
        C7663d c7663d2 = c7663d;
        if (interfaceC7670m == null) {
            getLoadOrSetting(i2, m25831a, c7663d2, interfaceC7643e);
        } else {
            getLoadOrSetting(i2, m25831a, c7663d2, interfaceC7670m, interfaceC7643e, true);
        }
    }

    public void postV5(int i2, String str, C7663d c7663d, InterfaceC7643e interfaceC7643e) {
        String str2 = c7663d.m25845c().get("sign");
        if (str2 == null) {
            str2 = "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        c7663d.m25843a("ts", currentTimeMillis + "");
        c7663d.m25843a(ApsMetricsDataMap.APSMETRICS_FIELD_STARTTIME, SameMD5.getMD5(currentTimeMillis + str2));
        post(i2, str, c7663d, new C7636b(), interfaceC7643e, false, false);
    }

    public void postV5(int i2, String str, C7663d c7663d, InterfaceC7643e interfaceC7643e, InterfaceC7670m interfaceC7670m, boolean z) {
        String str2 = c7663d.m25845c().get("sign");
        if (str2 == null) {
            str2 = "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        c7663d.m25843a("ts", currentTimeMillis + "");
        c7663d.m25843a(ApsMetricsDataMap.APSMETRICS_FIELD_STARTTIME, SameMD5.getMD5(currentTimeMillis + str2));
        if (interfaceC7670m != null) {
            post(i2, str, c7663d, interfaceC7670m, interfaceC7643e, z, false);
        } else {
            post(i2, str, c7663d, new C7636b(), interfaceC7643e, z, false);
        }
    }

    public void post(int i2, String str, C7663d c7663d, InterfaceC7643e interfaceC7643e) {
        post(i2, str, c7663d, new C7636b(), interfaceC7643e, false, false);
    }

    public void postFocusReport(int i2, String str, C7663d c7663d, InterfaceC7643e interfaceC7643e) {
        post(i2, str, c7663d, new C7636b(), interfaceC7643e, false, true);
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
    private void post(int r15, java.lang.String r16, com.mbridge.msdk.foundation.same.net.p352h.C7663d r17, com.mbridge.msdk.foundation.same.net.InterfaceC7670m r18, com.mbridge.msdk.foundation.same.net.InterfaceC7643e r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.p352h.C7661b.post(int, java.lang.String, com.mbridge.msdk.foundation.same.net.h.d, com.mbridge.msdk.foundation.same.net.m, com.mbridge.msdk.foundation.same.net.e, boolean, boolean):void");
    }
}
