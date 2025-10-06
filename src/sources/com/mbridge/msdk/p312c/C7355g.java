package com.mbridge.msdk.p312c;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.p332a.p333a.C7525a;
import com.mbridge.msdk.foundation.same.net.p347c.AbstractC7639a;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.AbstractC7662c;
import com.mbridge.msdk.foundation.same.net.p352h.C7661b;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p304a.C7312b;
import com.mbridge.msdk.p312c.p313a.C7347c;
import com.mbridge.msdk.p312c.p314b.C7349a;
import com.mbridge.msdk.p312c.p314b.C7350b;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SettingRequestController.java */
/* renamed from: com.mbridge.msdk.c.g */
/* loaded from: classes3.dex */
public class C7355g {

    /* renamed from: a */
    private static final String f19064a = "g";

    /* renamed from: a */
    public final void m24414a(final Context context, final String str, final String str2) {
        if (context == null) {
            return;
        }
        C7663d c7663d = new C7663d();
        c7663d.m25843a("app_id", str);
        c7663d.m25843a("sign", SameMD5.getMD5(str + str2));
        try {
            String m24283aL = C7354f.m24384a().m24403g(str).m24283aL();
            if (TextUtils.isEmpty(m24283aL)) {
                m24283aL = "";
            }
            c7663d.m25843a("vtag", m24283aL);
        } catch (Throwable th) {
            C7712aa.m26198d(f19064a, th.getMessage());
        }
        if (C7658d.m25828a().f20740M) {
            c7663d.m25843a("st_net", C7658d.m25828a().f20776q + "");
        }
        AbstractC7662c abstractC7662c = new AbstractC7662c() { // from class: com.mbridge.msdk.c.g.1
            @Override // com.mbridge.msdk.foundation.same.net.p352h.AbstractC7662c
            /* renamed from: a */
            public final void mo24417a(JSONObject jSONObject) {
                try {
                    String m24411b = C7355g.this.m24411b();
                    int i2 = C7658d.m25828a().f20776q;
                    if (C7717af.m26265a(jSONObject)) {
                        if (jSONObject.optInt("vtag_status", 0) == 1) {
                            String m24396c = C7354f.m24384a().m24396c(str);
                            if (!TextUtils.isEmpty(m24396c)) {
                                try {
                                    jSONObject = C7354f.m24384a().m24387a(new JSONObject(m24396c), jSONObject);
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                        }
                        jSONObject.put("current_time", System.currentTimeMillis());
                        if (C7658d.m25828a().f20775p) {
                            if (TextUtils.isEmpty(jSONObject.optString("hst_st_t"))) {
                                jSONObject.put("hst_st_t", C7658d.m25828a().f20765f);
                            }
                        } else if (TextUtils.isEmpty(jSONObject.optString("hst_st"))) {
                            jSONObject.put("hst_st", C7658d.m25828a().f20764e);
                        }
                        C7354f.m24384a().m24394b(str, jSONObject.toString());
                        C7658d.m25828a().m25835c();
                        if (!TextUtils.isEmpty(jSONObject.optString("mraid_js"))) {
                            C7349a.m24210a().m24214a(context, jSONObject.optString("mraid_js"));
                        }
                        if (!TextUtils.isEmpty(jSONObject.optString("web_env_url"))) {
                            C7350b.m24216a().m24222a(context, jSONObject.optString("web_env_url"));
                        }
                        C7355g.m24409a(C7355g.this, context, str);
                    } else {
                        C7354f.m24384a().m24402f(str);
                    }
                    C7355g.m24407a(C7355g.this, 1, i2, "", m24411b);
                    C7355g.m24413b(C7355g.this);
                } catch (Exception e3) {
                    C7712aa.m26198d(C7355g.f19064a, e3.getMessage());
                }
            }

            @Override // com.mbridge.msdk.foundation.same.net.p352h.AbstractC7662c
            /* renamed from: a */
            public final void mo24416a(String str3) {
                C7355g.m24407a(C7355g.this, 2, C7658d.m25828a().f20776q, str3, C7355g.this.m24411b());
                if (!C7658d.m25828a().f20775p) {
                    C7658d.m25828a().f20738K++;
                } else {
                    C7658d.m25828a().f20739L++;
                }
                C7355g.this.m24412b(context, str, str2);
                C7355g.m24413b(C7355g.this);
                C7712aa.m26198d(C7355g.f19064a, "get app setting error" + str3);
            }
        };
        C7347c c7347c = new C7347c(context);
        String str3 = C7658d.m25828a().f20783x;
        try {
            if (C7658d.m25828a().f20775p && C7658d.m25828a().f20740M && C7658d.m25828a().f20739L < C7658d.m25828a().f20742O.size()) {
                String str4 = C7658d.m25828a().f20742O.get(C7658d.m25828a().f20739L);
                if (!TextUtils.isEmpty(str4) && (str4.startsWith("http") || str4.startsWith("https"))) {
                    str3 = str4 + "/setting";
                }
            }
        } catch (Throwable th2) {
            C7712aa.m26198d(f19064a, th2.getMessage());
        }
        c7347c.get(1, str3, c7663d, abstractC7662c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m24412b(final Context context, final String str, final String str2) {
        if (!(!C7658d.m25828a().m25836d())) {
            m24414a(context, str, str2);
            return;
        }
        try {
            if (C7658d.m25828a().f20740M) {
                return;
            }
            C7658d.m25828a().f20740M = true;
            if (System.currentTimeMillis() >= C7525a.m25066a().m25067a("mkey_spare_host_ts").longValue() + 86400000) {
                String m25072b = C7525a.m25066a().m25072b("mkey_spare_host");
                if (!TextUtils.isEmpty(m25072b)) {
                    for (String str3 : m25072b.split("\n")) {
                        if (!TextUtils.isEmpty(str3.trim()) && !C7658d.m25828a().f20741N.contains(str3.trim())) {
                            C7658d.m25828a().f20741N.add(str3.trim());
                            C7658d.m25828a().f20742O.add(str3.trim());
                        }
                    }
                    m24412b(context, str, str2);
                    return;
                }
            }
            new C7661b(context.getApplicationContext()).get(0, C7658d.m25828a().f20737J, new C7663d(), new AbstractC7639a() { // from class: com.mbridge.msdk.c.g.2
                @Override // com.mbridge.msdk.foundation.same.net.p347c.AbstractC7639a
                /* renamed from: a */
                public final void mo23972a(String str4) {
                    C7712aa.m26192a(C7355g.f19064a, "fetch CNDSettingHost success, content = " + str4);
                    if (TextUtils.isEmpty(str4)) {
                        return;
                    }
                    C7525a.m25066a().m25069a("mkey_spare_host_ts", System.currentTimeMillis());
                    C7525a.m25066a().m25070a("mkey_spare_host", str4);
                    for (String str5 : str4.split("\n")) {
                        if (!TextUtils.isEmpty(str5.trim()) && !C7658d.m25828a().f20741N.contains(str5.trim())) {
                            C7658d.m25828a().f20741N.add(str5.trim());
                            C7658d.m25828a().f20742O.add(str5.trim());
                        }
                    }
                    C7355g.this.m24412b(context, str, str2);
                }

                @Override // com.mbridge.msdk.foundation.same.net.p347c.AbstractC7639a
                /* renamed from: b */
                public final void mo23973b(String str4) {
                    C7658d.m25828a().f20740M = false;
                    C7712aa.m26192a(C7355g.f19064a, "fetch CNDSettingHost failed, errorCode = " + str4);
                }
            });
        } catch (Throwable th) {
            C7658d.m25828a().f20740M = false;
            C7712aa.m26198d(f19064a, th.getMessage());
        }
    }

    /* renamed from: a */
    public final void m24415a(Context context, final String str, String str2, final String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            str = C7535b.m25216d().m25239h();
            str2 = C7535b.m25216d().m25241j();
        }
        if (C7354f.m24384a().m24391a(str3, str) && C7354f.m24384a().m24390a(str, 2, str3)) {
            C7663d c7663d = new C7663d();
            String str4 = C7198a.i.f17667d + str3 + C7198a.i.f17669e;
            c7663d.m25843a("unit_ids", str4);
            c7663d.m25843a("app_id", str);
            c7663d.m25843a("sign", SameMD5.getMD5(str + str2));
            try {
                String m24452y = C7354f.m24384a().m24395c(str, str4).m24452y();
                if (TextUtils.isEmpty(m24452y)) {
                    m24452y = "";
                }
                c7663d.m25843a("vtag", m24452y);
            } catch (Throwable th) {
                C7712aa.m26198d(f19064a, th.getMessage());
            }
            new C7347c(context).get(1, C7658d.m25828a().f20783x, c7663d, new AbstractC7662c() { // from class: com.mbridge.msdk.c.g.3
                @Override // com.mbridge.msdk.foundation.same.net.p352h.AbstractC7662c
                /* renamed from: a */
                public final void mo24417a(JSONObject jSONObject) {
                    try {
                        if (C7717af.m26265a(jSONObject)) {
                            String optString = jSONObject.optString("vtag", "");
                            String optString2 = jSONObject.optString("rid", "");
                            JSONArray optJSONArray = jSONObject.optJSONArray("unitSetting");
                            if (optJSONArray != null && optJSONArray.length() > 0) {
                                JSONObject optJSONObject = optJSONArray.optJSONObject(0);
                                if (jSONObject.optInt("vtag_status", 0) == 1) {
                                    C7354f.m24384a();
                                    String m25072b = C7525a.m25066a().m25072b(str + "_" + str3);
                                    if (!TextUtils.isEmpty(m25072b)) {
                                        try {
                                            optJSONObject = C7354f.m24384a().m24387a(new JSONObject(m25072b), optJSONObject);
                                        } catch (Exception e2) {
                                            e2.printStackTrace();
                                        }
                                    }
                                }
                                optJSONObject.put("current_time", System.currentTimeMillis());
                                optJSONObject.put("vtag", optString);
                                optJSONObject.put("rid", optString2);
                                C7354f.m24384a().m24388a(str, str3, optJSONObject.toString());
                            }
                        } else {
                            C7354f.m24384a().m24404g(str, str3);
                        }
                        C7355g.m24408a(C7355g.this, 1, "");
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }

                @Override // com.mbridge.msdk.foundation.same.net.p352h.AbstractC7662c
                /* renamed from: a */
                public final void mo24416a(String str5) {
                    C7355g.m24408a(C7355g.this, 2, str5);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public String m24411b() {
        String str = C7658d.m25828a().f20775p ? C7658d.m25828a().f20730C : C7658d.m25828a().f20783x;
        try {
            if (!C7658d.m25828a().f20775p || !C7658d.m25828a().f20740M || C7658d.m25828a().f20739L >= C7658d.m25828a().f20742O.size()) {
                return str;
            }
            String str2 = C7658d.m25828a().f20742O.get(C7658d.m25828a().f20739L);
            if (TextUtils.isEmpty(str2)) {
                return str;
            }
            if (!str2.startsWith("http") && !str2.startsWith("https")) {
                return str;
            }
            return str2 + "/setting";
        } catch (Throwable th) {
            C7712aa.m26198d(f19064a, th.getMessage());
            return str;
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m24409a(C7355g c7355g, Context context, String str) {
        C7353e m24393b;
        C7354f m24384a = C7354f.m24384a();
        if (m24384a != null && (m24393b = m24384a.m24393b(str)) != null) {
            MBridgeConstans.OMID_JS_SERVICE_URL = m24393b.m24308ax();
            MBridgeConstans.OMID_JS_H5_URL = m24393b.m24307aw();
        }
        C7312b.m23965a(context);
        C7312b.m23968b(context);
    }

    /* renamed from: a */
    static /* synthetic */ void m24407a(C7355g c7355g, int i2, int i3, String str, String str2) {
        try {
            new C7700p(C7535b.m25216d().m25238g()).m26112a(i2, i3, 0, str, str2);
        } catch (Throwable th) {
            C7712aa.m26198d(f19064a, th.getMessage());
        }
    }

    /* renamed from: b */
    static /* synthetic */ void m24413b(C7355g c7355g) {
        try {
            new C7700p(C7535b.m25216d().m25238g()).m26111a();
        } catch (Throwable th) {
            C7712aa.m26198d(f19064a, th.getMessage());
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m24408a(C7355g c7355g, int i2, String str) {
        try {
            new C7700p(C7535b.m25216d().m25238g()).m26112a(i2, C7658d.m25828a().f20776q, 1, str, C7658d.m25828a().f20775p ? C7658d.m25828a().f20730C : C7658d.m25828a().f20783x);
        } catch (Throwable th) {
            C7712aa.m26198d(f19064a, th.getMessage());
        }
    }
}
