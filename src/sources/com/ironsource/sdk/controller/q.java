package com.ironsource.sdk.controller;

import com.ironsource.sdk.controller.f0;
import com.ironsource.sdk.fileSystem.a;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class q {

    /* renamed from: a, reason: collision with root package name */
    private final String f11617a;

    /* renamed from: b, reason: collision with root package name */
    private final com.ironsource.sdk.fileSystem.c f11618b;

    class a implements com.ironsource.sdk.precache.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ t f11619a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ s f11620b;

        a(t tVar, s sVar) {
            this.f11619a = tVar;
            this.f11620b = sVar;
        }

        @Override // com.ironsource.sdk.precache.g
        public void a(com.ironsource.sdk.fileSystem.d dVar) {
            try {
                t tVar = this.f11619a;
                s sVar = this.f11620b;
                tVar.b(sVar, q.this.a(sVar, dVar.a()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.ironsource.sdk.precache.g
        public void a(com.ironsource.sdk.fileSystem.d dVar, com.ironsource.sdk.data.e eVar) {
            try {
                t tVar = this.f11619a;
                s sVar = this.f11620b;
                tVar.a(sVar, q.this.a(sVar, eVar.b()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    q(String str, com.ironsource.sdk.fileSystem.c cVar) {
        this.f11617a = str;
        this.f11618b = cVar;
    }

    private com.ironsource.sdk.fileSystem.d a(JSONObject jSONObject, String str) throws Exception {
        if (jSONObject.has(a.c.f11800d)) {
            return new com.ironsource.sdk.fileSystem.d(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, jSONObject.getString(a.c.f11800d)));
        }
        throw new Exception(a.C0245a.f11784b);
    }

    private com.ironsource.sdk.precache.g a(s sVar, t tVar) {
        return new a(tVar, sVar);
    }

    private JSONObject a(s sVar, long j2) {
        try {
            return sVar.e().put("result", j2);
        } catch (Exception e2) {
            e2.printStackTrace();
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(s sVar, String str) {
        try {
            return sVar.e().put("errMsg", str);
        } catch (Exception e2) {
            e2.printStackTrace();
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(s sVar, JSONObject jSONObject) {
        try {
            return sVar.e().put("result", jSONObject);
        } catch (Exception e2) {
            e2.printStackTrace();
            return new JSONObject();
        }
    }

    private com.ironsource.sdk.fileSystem.d b(JSONObject jSONObject, String str) throws Exception {
        if (!jSONObject.has(a.c.f11799c) || !jSONObject.has(a.c.f11798b)) {
            throw new Exception(a.C0245a.f11783a);
        }
        String string = jSONObject.getString(a.c.f11799c);
        return new com.ironsource.sdk.fileSystem.d(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, string), jSONObject.getString(a.c.f11798b));
    }

    void a(JSONObject jSONObject, f0.v.e0 e0Var) {
        char c2;
        JSONObject a2;
        JSONObject jSONObject2;
        s sVar = new s(jSONObject);
        t tVar = new t(e0Var);
        try {
            String b2 = sVar.b();
            JSONObject c3 = sVar.c();
            com.ironsource.sdk.fileSystem.d b3 = b(c3, this.f11617a);
            IronSourceStorageUtils.ensurePathSafety(b3, this.f11617a);
            switch (b2.hashCode()) {
                case -2073025383:
                    if (b2.equals(a.b.f11791a)) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1137024519:
                    if (b2.equals(a.b.f11793c)) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -318115535:
                    if (b2.equals(a.b.f11795e)) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 537556755:
                    if (b2.equals(a.b.f11796f)) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1764172231:
                    if (b2.equals(a.b.f11792b)) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1953259713:
                    if (b2.equals(a.b.f11794d)) {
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
                this.f11618b.a(b3, c3.optString(a.c.f11797a), c3.optInt("connectionTimeout"), c3.optInt("readTimeout"), a(sVar, tVar));
                return;
            }
            if (c2 == 1) {
                this.f11618b.a(b3);
                a2 = b3.a();
            } else if (c2 == 2) {
                this.f11618b.b(b3);
                a2 = b3.a();
            } else if (c2 == 3) {
                a2 = this.f11618b.c(b3);
            } else if (c2 == 4) {
                jSONObject2 = a(sVar, this.f11618b.d(b3));
                tVar.b(sVar, jSONObject2);
            } else {
                if (c2 != 5) {
                    return;
                }
                this.f11618b.a(b3, c3.optJSONObject(a.c.f11803g));
                a2 = b3.a();
            }
            jSONObject2 = a(sVar, a2);
            tVar.b(sVar, jSONObject2);
        } catch (Exception e2) {
            tVar.a(sVar, a(sVar, e2.getMessage()));
        }
    }
}
