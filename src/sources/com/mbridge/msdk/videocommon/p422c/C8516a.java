package com.mbridge.msdk.videocommon.p422c;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.p332a.p333a.C7525a;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.AbstractC7662c;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import org.json.JSONObject;

/* compiled from: RewardSettingController.java */
/* renamed from: com.mbridge.msdk.videocommon.c.a */
/* loaded from: classes4.dex */
public class C8516a {

    /* renamed from: a */
    private static final String f24350a = "com.mbridge.msdk.videocommon.c.a";

    /* JADX WARN: Removed duplicated region for block: B:10:0x005a A[Catch: all -> 0x006e, TRY_ENTER, TryCatch #0 {all -> 0x006e, blocks: (B:3:0x0024, B:5:0x002b, B:7:0x004d, B:10:0x005a, B:14:0x005e, B:17:0x006a, B:19:0x0052), top: B:2:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005e A[Catch: all -> 0x006e, TryCatch #0 {all -> 0x006e, blocks: (B:3:0x0024, B:5:0x002b, B:7:0x004d, B:10:0x005a, B:14:0x005e, B:17:0x006a, B:19:0x0052), top: B:2:0x0024 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m28733a(android.content.Context r5, final java.lang.String r6, java.lang.String r7) {
        /*
            r4 = this;
            java.lang.String r0 = "reward_"
            com.mbridge.msdk.foundation.same.net.h.d r1 = new com.mbridge.msdk.foundation.same.net.h.d
            r1.<init>()
            java.lang.String r2 = "app_id"
            r1.m25843a(r2, r6)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r6)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            java.lang.String r7 = com.mbridge.msdk.foundation.tools.SameMD5.getMD5(r7)
            java.lang.String r2 = "sign"
            r1.m25843a(r2, r7)
            com.mbridge.msdk.videocommon.p423d.C8520b.m28756a()     // Catch: java.lang.Throwable -> L6e
            com.mbridge.msdk.videocommon.d.a r7 = com.mbridge.msdk.videocommon.p423d.C8520b.f24370a     // Catch: java.lang.Throwable -> L6e
            if (r7 != 0) goto L52
            com.mbridge.msdk.foundation.a.a.a r7 = com.mbridge.msdk.foundation.p332a.p333a.C7525a.m25066a()     // Catch: java.lang.Throwable -> L6e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6e
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L6e
            com.mbridge.msdk.foundation.controller.b r0 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()     // Catch: java.lang.Throwable -> L6e
            java.lang.String r0 = r0.m25239h()     // Catch: java.lang.Throwable -> L6e
            r2.append(r0)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L6e
            java.lang.String r7 = r7.m25072b(r0)     // Catch: java.lang.Throwable -> L6e
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L6e
            if (r0 != 0) goto L52
            com.mbridge.msdk.videocommon.d.a r7 = com.mbridge.msdk.videocommon.p423d.C8519a.m28735a(r7)     // Catch: java.lang.Throwable -> L6e
            goto L54
        L52:
            com.mbridge.msdk.videocommon.d.a r7 = com.mbridge.msdk.videocommon.p423d.C8520b.f24370a     // Catch: java.lang.Throwable -> L6e
        L54:
            java.lang.String r0 = ""
            java.lang.String r2 = "vtag"
            if (r7 != 0) goto L5e
            r1.m25843a(r2, r0)     // Catch: java.lang.Throwable -> L6e
            goto L78
        L5e:
            java.lang.String r7 = r7.m28736a()     // Catch: java.lang.Throwable -> L6e
            boolean r3 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L6e
            if (r3 == 0) goto L69
            goto L6a
        L69:
            r0 = r7
        L6a:
            r1.m25843a(r2, r0)     // Catch: java.lang.Throwable -> L6e
            goto L78
        L6e:
            r7 = move-exception
            java.lang.String r0 = com.mbridge.msdk.videocommon.p422c.C8516a.f24350a
            java.lang.String r7 = r7.getMessage()
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r0, r7)
        L78:
            com.mbridge.msdk.videocommon.c.a$1 r7 = new com.mbridge.msdk.videocommon.c.a$1
            r7.<init>()
            com.mbridge.msdk.videocommon.c.b r6 = new com.mbridge.msdk.videocommon.c.b
            r6.<init>(r5)
            com.mbridge.msdk.foundation.same.net.g.d r5 = com.mbridge.msdk.foundation.same.net.p351g.C7658d.m25828a()
            java.lang.String r5 = r5.f20785z
            r0 = 1
            r6.get(r0, r5, r1, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.p422c.C8516a.m28733a(android.content.Context, java.lang.String, java.lang.String):void");
    }

    /* renamed from: a */
    public final void m28734a(Context context, final String str, String str2, String str3, final InterfaceC8518c interfaceC8518c) {
        C7663d c7663d = new C7663d();
        c7663d.m25843a("app_id", str);
        c7663d.m25843a("sign", SameMD5.getMD5(str + str2));
        c7663d.m25843a("unit_ids", C7198a.i.f17667d + str3 + C7198a.i.f17669e);
        try {
            C8521c m28772c = C8520b.m28756a().m28772c(str, str3);
            String str4 = "";
            if (m28772c == null) {
                c7663d.m25843a("vtag", "");
            } else {
                String m28808j = m28772c.m28808j();
                if (!TextUtils.isEmpty(m28808j)) {
                    str4 = m28808j;
                }
                c7663d.m25843a("vtag", str4);
            }
        } catch (Throwable th) {
            C7712aa.m26198d(f24350a, th.getMessage());
        }
        AbstractC7662c abstractC7662c = new AbstractC7662c() { // from class: com.mbridge.msdk.videocommon.c.a.2
            @Override // com.mbridge.msdk.foundation.same.net.p352h.AbstractC7662c
            /* renamed from: a */
            public final void mo24417a(final JSONObject jSONObject) {
                try {
                    try {
                        C8520b.m28756a().m28764a(this.unitId);
                    } catch (Exception e2) {
                        C7712aa.m26198d(C8516a.f24350a, e2.getMessage());
                    }
                    if (C7717af.m26265a(jSONObject)) {
                        if (jSONObject.optInt("vtag_status", 0) == 1) {
                            C8520b.m28756a();
                            String m25072b = C7525a.m25066a().m25072b("reward_" + str + "_" + this.unitId);
                            if (!TextUtils.isEmpty(m25072b)) {
                                try {
                                    jSONObject = C7354f.m24384a().m24387a(new JSONObject(m25072b), jSONObject);
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }
                        if (C8520b.m28759c(jSONObject.toString())) {
                            jSONObject.put("current_time", System.currentTimeMillis());
                            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.videocommon.c.a.2.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C8520b.m28756a().m28765a(str, AnonymousClass2.this.unitId, jSONObject.toString());
                                }
                            };
                            C7536c.m25244a();
                            C7630b.m25751a().execute(runnable);
                            InterfaceC8518c interfaceC8518c2 = interfaceC8518c;
                            if (interfaceC8518c2 != null) {
                                interfaceC8518c2.mo27466a("request success");
                            }
                        } else {
                            InterfaceC8518c interfaceC8518c3 = interfaceC8518c;
                            if (interfaceC8518c3 != null) {
                                interfaceC8518c3.mo27467b("data error");
                            }
                        }
                        C8516a.m28732a(C8516a.this, 1, 3, "");
                        return;
                    }
                    C8520b m28756a = C8520b.m28756a();
                    String str5 = str;
                    String str6 = this.unitId;
                    try {
                        String m25072b2 = C7525a.m25066a().m25072b("reward_" + str5 + "_" + str6);
                        if (!TextUtils.isEmpty(m25072b2)) {
                            JSONObject jSONObject2 = new JSONObject(m25072b2);
                            jSONObject2.put("current_time", System.currentTimeMillis());
                            m28756a.m28765a(str5, str6, jSONObject2.toString());
                        }
                    } catch (Throwable th2) {
                        C7712aa.m26198d("RewardSettingManager", th2.getMessage());
                    }
                    C8516a.m28732a(C8516a.this, 1, 3, "");
                    return;
                } catch (Throwable th3) {
                    C7712aa.m26198d(C8516a.f24350a, th3.getMessage());
                }
                C7712aa.m26198d(C8516a.f24350a, th3.getMessage());
            }

            @Override // com.mbridge.msdk.foundation.same.net.p352h.AbstractC7662c
            /* renamed from: a */
            public final void mo24416a(String str5) {
                try {
                    C8520b.m28756a().m28764a(this.unitId);
                } catch (Exception e2) {
                    C7712aa.m26198d(C8516a.f24350a, e2.getMessage());
                }
                if (!TextUtils.isEmpty(str5)) {
                    InterfaceC8518c interfaceC8518c2 = interfaceC8518c;
                    if (interfaceC8518c2 != null) {
                        interfaceC8518c2.mo27467b(str5);
                    }
                } else {
                    InterfaceC8518c interfaceC8518c3 = interfaceC8518c;
                    if (interfaceC8518c3 != null) {
                        interfaceC8518c3.mo27467b("request error");
                    }
                }
                C8516a.m28732a(C8516a.this, 2, 3, str5);
            }
        };
        abstractC7662c.setUnitId(str3);
        new C8517b(context).get(1, C7658d.m25828a().f20785z, c7663d, abstractC7662c);
    }

    /* renamed from: a */
    static /* synthetic */ void m28732a(C8516a c8516a, int i2, int i3, String str) {
        try {
            new C7700p(C7535b.m25216d().m25238g()).m26112a(i2, C7658d.m25828a().f20776q, i3, str, C7658d.m25828a().f20775p ? C7658d.m25828a().f20732E : C7658d.m25828a().f20785z);
        } catch (Throwable th) {
            C7712aa.m26198d(f24350a, th.getMessage());
        }
    }
}
