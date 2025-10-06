package com.ironsource.sdk.controller;

import com.ironsource.sdk.controller.C7219f0;
import com.ironsource.sdk.data.C7247e;
import com.ironsource.sdk.fileSystem.C7252a;
import com.ironsource.sdk.fileSystem.C7254c;
import com.ironsource.sdk.fileSystem.C7255d;
import com.ironsource.sdk.precache.InterfaceC7277g;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.q */
/* loaded from: classes3.dex */
class C7232q {

    /* renamed from: a */
    private final String f18193a;

    /* renamed from: b */
    private final C7254c f18194b;

    /* renamed from: com.ironsource.sdk.controller.q$a */
    class a implements InterfaceC7277g {

        /* renamed from: a */
        final /* synthetic */ C7235t f18195a;

        /* renamed from: b */
        final /* synthetic */ C7234s f18196b;

        a(C7235t c7235t, C7234s c7234s) {
            this.f18195a = c7235t;
            this.f18196b = c7234s;
        }

        @Override // com.ironsource.sdk.precache.InterfaceC7277g
        /* renamed from: a */
        public void mo23250a(C7255d c7255d) {
            try {
                C7235t c7235t = this.f18195a;
                C7234s c7234s = this.f18196b;
                c7235t.m23441b(c7234s, C7232q.this.m23432a(c7234s, c7255d.m23563a()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.ironsource.sdk.precache.InterfaceC7277g
        /* renamed from: a */
        public void mo23251a(C7255d c7255d, C7247e c7247e) {
            try {
                C7235t c7235t = this.f18195a;
                C7234s c7234s = this.f18196b;
                c7235t.m23440a(c7234s, C7232q.this.m23431a(c7234s, c7247e.m23525b()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    C7232q(String str, C7254c c7254c) {
        this.f18193a = str;
        this.f18194b = c7254c;
    }

    /* renamed from: a */
    private C7255d m23426a(JSONObject jSONObject, String str) throws Exception {
        if (jSONObject.has(C7252a.c.f18376d)) {
            return new C7255d(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, jSONObject.getString(C7252a.c.f18376d)));
        }
        throw new Exception(C7252a.a.f18360b);
    }

    /* renamed from: a */
    private InterfaceC7277g m23427a(C7234s c7234s, C7235t c7235t) {
        return new a(c7235t, c7234s);
    }

    /* renamed from: a */
    private JSONObject m23430a(C7234s c7234s, long j2) {
        try {
            return c7234s.m23439e().put("result", j2);
        } catch (Exception e2) {
            e2.printStackTrace();
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public JSONObject m23431a(C7234s c7234s, String str) {
        try {
            return c7234s.m23439e().put("errMsg", str);
        } catch (Exception e2) {
            e2.printStackTrace();
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public JSONObject m23432a(C7234s c7234s, JSONObject jSONObject) {
        try {
            return c7234s.m23439e().put("result", jSONObject);
        } catch (Exception e2) {
            e2.printStackTrace();
            return new JSONObject();
        }
    }

    /* renamed from: b */
    private C7255d m23433b(JSONObject jSONObject, String str) throws Exception {
        if (!jSONObject.has(C7252a.c.f18375c) || !jSONObject.has(C7252a.c.f18374b)) {
            throw new Exception(C7252a.a.f18359a);
        }
        String string = jSONObject.getString(C7252a.c.f18375c);
        return new C7255d(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, string), jSONObject.getString(C7252a.c.f18374b));
    }

    /* renamed from: a */
    void m23434a(JSONObject jSONObject, C7219f0.v.e0 e0Var) {
        char c2;
        JSONObject m23563a;
        JSONObject jSONObject2;
        C7234s c7234s = new C7234s(jSONObject);
        C7235t c7235t = new C7235t(e0Var);
        try {
            String m23436b = c7234s.m23436b();
            JSONObject m23437c = c7234s.m23437c();
            C7255d m23433b = m23433b(m23437c, this.f18193a);
            IronSourceStorageUtils.ensurePathSafety(m23433b, this.f18193a);
            switch (m23436b.hashCode()) {
                case -2073025383:
                    if (m23436b.equals(C7252a.b.f18367a)) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1137024519:
                    if (m23436b.equals(C7252a.b.f18369c)) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -318115535:
                    if (m23436b.equals(C7252a.b.f18371e)) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 537556755:
                    if (m23436b.equals(C7252a.b.f18372f)) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1764172231:
                    if (m23436b.equals(C7252a.b.f18368b)) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1953259713:
                    if (m23436b.equals(C7252a.b.f18370d)) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            if (c2 == 0) {
                this.f18194b.m23558a(m23433b, m23437c.optString(C7252a.c.f18373a), m23437c.optInt("connectionTimeout"), m23437c.optInt("readTimeout"), m23427a(c7234s, c7235t));
                return;
            }
            if (c2 == 1) {
                this.f18194b.m23557a(m23433b);
                m23563a = m23433b.m23563a();
            } else if (c2 == 2) {
                this.f18194b.m23560b(m23433b);
                m23563a = m23433b.m23563a();
            } else if (c2 == 3) {
                m23563a = this.f18194b.m23561c(m23433b);
            } else if (c2 == 4) {
                jSONObject2 = m23430a(c7234s, this.f18194b.m23562d(m23433b));
                c7235t.m23441b(c7234s, jSONObject2);
            } else {
                if (c2 != 5) {
                    return;
                }
                this.f18194b.m23559a(m23433b, m23437c.optJSONObject(C7252a.c.f18379g));
                m23563a = m23433b.m23563a();
            }
            jSONObject2 = m23432a(c7234s, m23563a);
            c7235t.m23441b(c7234s, jSONObject2);
        } catch (Exception e2) {
            c7235t.m23440a(c7234s, m23431a(c7234s, e2.getMessage()));
        }
    }
}
