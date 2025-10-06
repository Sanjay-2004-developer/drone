package com.mbridge.msdk.videocommon.c;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.same.net.h.d;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import org.json.JSONObject;

/* compiled from: RewardSettingController.java */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f16844a = "com.mbridge.msdk.videocommon.c.a";

    /* JADX WARN: Removed duplicated region for block: B:10:0x005a A[Catch: all -> 0x006e, TRY_ENTER, TryCatch #0 {all -> 0x006e, blocks: (B:3:0x0024, B:5:0x002b, B:7:0x004d, B:10:0x005a, B:14:0x005e, B:17:0x006a, B:19:0x0052), top: B:2:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005e A[Catch: all -> 0x006e, TryCatch #0 {all -> 0x006e, blocks: (B:3:0x0024, B:5:0x002b, B:7:0x004d, B:10:0x005a, B:14:0x005e, B:17:0x006a, B:19:0x0052), top: B:2:0x0024 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.content.Context r5, final java.lang.String r6, java.lang.String r7) {
        /*
            r4 = this;
            java.lang.String r0 = "reward_"
            com.mbridge.msdk.foundation.same.net.h.d r1 = new com.mbridge.msdk.foundation.same.net.h.d
            r1.<init>()
            java.lang.String r2 = "app_id"
            r1.a(r2, r6)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r6)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            java.lang.String r7 = com.mbridge.msdk.foundation.tools.SameMD5.getMD5(r7)
            java.lang.String r2 = "sign"
            r1.a(r2, r7)
            com.mbridge.msdk.videocommon.d.b.a()     // Catch: java.lang.Throwable -> L6e
            com.mbridge.msdk.videocommon.d.a r7 = com.mbridge.msdk.videocommon.d.b.f16864a     // Catch: java.lang.Throwable -> L6e
            if (r7 != 0) goto L52
            com.mbridge.msdk.foundation.a.a.a r7 = com.mbridge.msdk.foundation.a.a.a.a()     // Catch: java.lang.Throwable -> L6e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6e
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L6e
            com.mbridge.msdk.foundation.controller.b r0 = com.mbridge.msdk.foundation.controller.b.d()     // Catch: java.lang.Throwable -> L6e
            java.lang.String r0 = r0.h()     // Catch: java.lang.Throwable -> L6e
            r2.append(r0)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L6e
            java.lang.String r7 = r7.b(r0)     // Catch: java.lang.Throwable -> L6e
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L6e
            if (r0 != 0) goto L52
            com.mbridge.msdk.videocommon.d.a r7 = com.mbridge.msdk.videocommon.d.a.a(r7)     // Catch: java.lang.Throwable -> L6e
            goto L54
        L52:
            com.mbridge.msdk.videocommon.d.a r7 = com.mbridge.msdk.videocommon.d.b.f16864a     // Catch: java.lang.Throwable -> L6e
        L54:
            java.lang.String r0 = ""
            java.lang.String r2 = "vtag"
            if (r7 != 0) goto L5e
            r1.a(r2, r0)     // Catch: java.lang.Throwable -> L6e
            goto L78
        L5e:
            java.lang.String r7 = r7.a()     // Catch: java.lang.Throwable -> L6e
            boolean r3 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L6e
            if (r3 == 0) goto L69
            goto L6a
        L69:
            r0 = r7
        L6a:
            r1.a(r2, r0)     // Catch: java.lang.Throwable -> L6e
            goto L78
        L6e:
            r7 = move-exception
            java.lang.String r0 = com.mbridge.msdk.videocommon.c.a.f16844a
            java.lang.String r7 = r7.getMessage()
            com.mbridge.msdk.foundation.tools.aa.d(r0, r7)
        L78:
            com.mbridge.msdk.videocommon.c.a$1 r7 = new com.mbridge.msdk.videocommon.c.a$1
            r7.<init>()
            com.mbridge.msdk.videocommon.c.b r6 = new com.mbridge.msdk.videocommon.c.b
            r6.<init>(r5)
            com.mbridge.msdk.foundation.same.net.g.d r5 = com.mbridge.msdk.foundation.same.net.g.d.a()
            java.lang.String r5 = r5.z
            r0 = 1
            r6.get(r0, r5, r1, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.c.a.a(android.content.Context, java.lang.String, java.lang.String):void");
    }

    public final void a(Context context, final String str, String str2, String str3, final c cVar) {
        d dVar = new d();
        dVar.a("app_id", str);
        dVar.a("sign", SameMD5.getMD5(str + str2));
        dVar.a("unit_ids", a.i.f11175d + str3 + a.i.f11176e);
        try {
            com.mbridge.msdk.videocommon.d.c c2 = com.mbridge.msdk.videocommon.d.b.a().c(str, str3);
            String str4 = "";
            if (c2 == null) {
                dVar.a("vtag", "");
            } else {
                String j2 = c2.j();
                if (!TextUtils.isEmpty(j2)) {
                    str4 = j2;
                }
                dVar.a("vtag", str4);
            }
        } catch (Throwable th) {
            aa.d(f16844a, th.getMessage());
        }
        com.mbridge.msdk.foundation.same.net.h.c cVar2 = new com.mbridge.msdk.foundation.same.net.h.c() { // from class: com.mbridge.msdk.videocommon.c.a.2
            @Override // com.mbridge.msdk.foundation.same.net.h.c
            public final void a(final JSONObject jSONObject) {
                try {
                    try {
                        com.mbridge.msdk.videocommon.d.b.a().a(this.unitId);
                    } catch (Exception e2) {
                        aa.d(a.f16844a, e2.getMessage());
                    }
                    if (af.a(jSONObject)) {
                        if (jSONObject.optInt("vtag_status", 0) == 1) {
                            com.mbridge.msdk.videocommon.d.b.a();
                            String b2 = com.mbridge.msdk.foundation.a.a.a.a().b("reward_" + str + "_" + this.unitId);
                            if (!TextUtils.isEmpty(b2)) {
                                try {
                                    jSONObject = f.a().a(new JSONObject(b2), jSONObject);
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }
                        if (com.mbridge.msdk.videocommon.d.b.c(jSONObject.toString())) {
                            jSONObject.put("current_time", System.currentTimeMillis());
                            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.videocommon.c.a.2.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.mbridge.msdk.videocommon.d.b.a().a(str, AnonymousClass2.this.unitId, jSONObject.toString());
                                }
                            };
                            com.mbridge.msdk.foundation.controller.c.a();
                            com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
                            c cVar3 = cVar;
                            if (cVar3 != null) {
                                cVar3.a("request success");
                            }
                        } else {
                            c cVar4 = cVar;
                            if (cVar4 != null) {
                                cVar4.b("data error");
                            }
                        }
                        a.a(a.this, 1, 3, "");
                        return;
                    }
                    com.mbridge.msdk.videocommon.d.b a2 = com.mbridge.msdk.videocommon.d.b.a();
                    String str5 = str;
                    String str6 = this.unitId;
                    try {
                        String b3 = com.mbridge.msdk.foundation.a.a.a.a().b("reward_" + str5 + "_" + str6);
                        if (!TextUtils.isEmpty(b3)) {
                            JSONObject jSONObject2 = new JSONObject(b3);
                            jSONObject2.put("current_time", System.currentTimeMillis());
                            a2.a(str5, str6, jSONObject2.toString());
                        }
                    } catch (Throwable th2) {
                        aa.d("RewardSettingManager", th2.getMessage());
                    }
                    a.a(a.this, 1, 3, "");
                    return;
                } catch (Throwable th3) {
                    aa.d(a.f16844a, th3.getMessage());
                }
                aa.d(a.f16844a, th3.getMessage());
            }

            @Override // com.mbridge.msdk.foundation.same.net.h.c
            public final void a(String str5) {
                try {
                    com.mbridge.msdk.videocommon.d.b.a().a(this.unitId);
                } catch (Exception e2) {
                    aa.d(a.f16844a, e2.getMessage());
                }
                if (!TextUtils.isEmpty(str5)) {
                    c cVar3 = cVar;
                    if (cVar3 != null) {
                        cVar3.b(str5);
                    }
                } else {
                    c cVar4 = cVar;
                    if (cVar4 != null) {
                        cVar4.b("request error");
                    }
                }
                a.a(a.this, 2, 3, str5);
            }
        };
        cVar2.setUnitId(str3);
        new b(context).get(1, com.mbridge.msdk.foundation.same.net.g.d.a().z, dVar, cVar2);
    }

    static /* synthetic */ void a(a aVar, int i2, int i3, String str) {
        try {
            new p(com.mbridge.msdk.foundation.controller.b.d().g()).a(i2, com.mbridge.msdk.foundation.same.net.g.d.a().f13881q, i3, str, com.mbridge.msdk.foundation.same.net.g.d.a().f13880p ? com.mbridge.msdk.foundation.same.net.g.d.a().E : com.mbridge.msdk.foundation.same.net.g.d.a().z);
        } catch (Throwable th) {
            aa.d(f16844a, th.getMessage());
        }
    }
}
