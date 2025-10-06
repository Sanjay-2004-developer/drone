package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.WindowManager;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.embedapplog.PangleEncryptUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.google.common.net.HttpHeaders;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NetApiImpl.java */
/* loaded from: classes2.dex */
public class q implements p<com.bytedance.sdk.openadsdk.b.a> {

    /* renamed from: a, reason: collision with root package name */
    private final Context f6675a;

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j2, String str, int i2, a aVar, int i3, String str2) {
    }

    q(Context context) {
        this.f6675a = context;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:0|1|2|3|(11:8|9|(1:(1:14))(2:34|(1:(1:39))(2:40|(1:45)))|15|16|(1:19)|(1:24)|25|(1:28)|29|30)|46|9|(0)(0)|15|16|(1:19)|(2:22|24)|25|(1:28)|29|30|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0033  */
    @com.bytedance.JProtect
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONObject a(com.bytedance.sdk.openadsdk.AdSlot r11, com.bytedance.sdk.openadsdk.core.model.s r12, int r13) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.q.a(com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.s, int):org.json.JSONObject");
    }

    private void a(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.s sVar) {
        if (sVar == null || sVar.f6430e == null) {
            return;
        }
        try {
            jSONObject.put("source_temai_product_ids", sVar.f6430e);
        } catch (Exception unused) {
        }
    }

    private boolean c(String str) {
        if (com.bytedance.sdk.openadsdk.core.d.b.a()) {
            return true;
        }
        if (!com.bytedance.sdk.openadsdk.core.d.b.a(str)) {
            return false;
        }
        String b2 = com.bytedance.sdk.openadsdk.core.d.b.b();
        if (!TextUtils.isEmpty(b2)) {
            com.bytedance.sdk.openadsdk.b.c.a(b2, System.currentTimeMillis());
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p
    public void a(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.s sVar, final int i2, p.a aVar) {
        final com.bytedance.sdk.openadsdk.core.a.a aVar2 = new com.bytedance.sdk.openadsdk.core.a.a(aVar);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            l.b().post(new com.bytedance.sdk.component.g.h("getAd") { // from class: com.bytedance.sdk.openadsdk.core.q.1
                @Override // java.lang.Runnable
                public void run() {
                    q.this.b(adSlot, sVar, i2, aVar2);
                }
            });
        } else {
            b(adSlot, sVar, i2, aVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JProtect
    public void b(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.s sVar, final int i2, final p.a aVar) {
        l.f();
        final com.bytedance.sdk.openadsdk.core.model.b bVar = new com.bytedance.sdk.openadsdk.core.model.b();
        bVar.a(adSlot);
        if (!com.bytedance.sdk.openadsdk.core.settings.k.a()) {
            if (aVar != null) {
                aVar.a(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
                bVar.a(1000);
                com.bytedance.sdk.openadsdk.core.model.b.a(bVar);
                return;
            }
            return;
        }
        if (!o.d().P()) {
            if (aVar != null) {
                aVar.a(-16, g.a(-16));
                bVar.a(1001);
                com.bytedance.sdk.openadsdk.core.model.b.a(bVar);
                return;
            }
            return;
        }
        if (aVar == null) {
            return;
        }
        if (c(adSlot.getCodeId())) {
            aVar.a(-8, g.a(-8));
            return;
        }
        if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
            bVar.b(2);
            bVar.a(adSlot.getBidAdm());
            if (com.bytedance.sdk.component.utils.l.d()) {
                com.bytedance.sdk.component.utils.l.b("bidding", "getAd bidAdm is valid，it will directly parse the returned advertisement: BidAdm->MD5->" + com.bykv.vk.openvk.component.video.api.f.b.a(adSlot.getBidAdm()));
            }
            if (o.d().U() && v.a().g() == 1) {
                ac.a("Pangle_Debug_Mode", adSlot.getBidAdm(), this.f6675a);
            }
            try {
                JSONObject b2 = b(new JSONObject(adSlot.getBidAdm()));
                if (b2 == null) {
                    a(aVar, bVar);
                    return;
                }
                a a2 = a.a(b2, adSlot, sVar, bVar);
                bVar.a(a2.f6716j);
                j.a(this.f6675a, a2.f6715i);
                if (a2.f6710d != 20000) {
                    aVar.a(a2.f6710d, a2.f6711e);
                    bVar.a(a2.f6710d);
                    com.bytedance.sdk.openadsdk.core.model.b.a(bVar);
                    return;
                } else {
                    if (a2.f6714h == null) {
                        a(aVar, bVar);
                        return;
                    }
                    if (a2.f6714h.c() != null && a2.f6714h.c().size() > 0) {
                        com.bytedance.sdk.openadsdk.b.c.c(a2.f6714h.c().get(0), ac.c(i2));
                    }
                    a2.f6714h.c(b2.toString());
                    aVar.a(a2.f6714h, bVar);
                    Map<String, com.bytedance.sdk.openadsdk.core.model.q> a3 = com.bytedance.sdk.openadsdk.core.model.a.a(a2.f6714h);
                    if (a3 != null) {
                        com.bytedance.sdk.openadsdk.d.b.a().a(a3);
                    }
                    a(a2.f6714h);
                    return;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.l.c("NetApiImpl", "get ad error: ", th);
                a(aVar, bVar);
                return;
            }
        }
        JSONObject a4 = a(adSlot, sVar, i2);
        if (a4 == null) {
            aVar.a(-9, g.a(-9));
            bVar.a(-9);
            com.bytedance.sdk.openadsdk.core.model.b.a(bVar);
            return;
        }
        if (o.d().U() && v.a().g() == 1) {
            ac.a("Pangle_Debug_Mode", a4.toString(), this.f6675a);
        }
        String a5 = ac.a(adSlot.getBiddingTokens() != null ? "/api/ad/union/mediation/get_ads/" : "/api/ad/union/sdk/get_ads/", true);
        com.bytedance.sdk.component.f.b.d b3 = com.bytedance.sdk.openadsdk.k.c.a().b().b();
        final com.bytedance.sdk.openadsdk.j.a.c cVar = new com.bytedance.sdk.openadsdk.j.a.c();
        try {
            String a6 = com.bytedance.sdk.openadsdk.e.d.a(b3, a5);
            b3.a(a6);
            cVar.a(a6);
        } catch (Exception unused) {
        }
        b3.a(a4.toString(), o.d().q());
        cVar.a(b3.c()).a();
        Map<String, String> a7 = com.bytedance.sdk.openadsdk.core.e.c.a(a5, a4.toString());
        if (a7 != null && a7.size() > 0) {
            for (String str : a7.keySet()) {
                try {
                    b3.b(str, a7.get(str));
                } catch (Exception e2) {
                    com.bytedance.sdk.component.utils.l.e("NetApiImpl", e2.getMessage());
                }
            }
        }
        try {
            b3.b("User-Agent", ac.c());
        } catch (Exception unused2) {
        }
        final ab a8 = ab.a();
        final Map<String, Object> requestExtraMap = adSlot.getRequestExtraMap();
        boolean z = h.b().q() && requestExtraMap != null;
        if (z) {
            requestExtraMap.put("pgad_start", a8);
        }
        if (adSlot.getBiddingTokens() != null) {
            a(adSlot, sVar, b3, requestExtraMap, z, a8, aVar);
        } else {
            final boolean z2 = z;
            b3.a(new com.bytedance.sdk.component.f.a.a() { // from class: com.bytedance.sdk.openadsdk.core.q.2
                @Override // com.bytedance.sdk.component.f.a.a
                public void a(com.bytedance.sdk.component.f.b.c cVar2, com.bytedance.sdk.component.f.b bVar2) {
                    System.currentTimeMillis();
                    cVar.b();
                    if (z2) {
                        requestExtraMap.put("pgad_end", a8);
                    }
                    if (bVar2 != null) {
                        if (bVar2.f()) {
                            com.bytedance.sdk.openadsdk.b.a.f.f4643b.incrementAndGet();
                            com.bytedance.sdk.openadsdk.b.a.f.f4642a.incrementAndGet();
                            try {
                                ab a9 = ab.a();
                                String d2 = bVar2.d();
                                JSONObject jSONObject = new JSONObject(d2);
                                if (o.d().U() && v.a().g() == 1) {
                                    ac.a("Pangle_Debug_Mode", jSONObject.toString(), q.this.f6675a);
                                }
                                bVar.a(d2);
                                JSONObject b4 = q.this.b(jSONObject);
                                if (b4 == null) {
                                    q.this.a(aVar, bVar);
                                    q.this.a(bVar2.g(), adSlot.getCodeId(), i2, null, -1, "mate parse_fail");
                                    com.bytedance.sdk.openadsdk.b.a.f.f4647f.incrementAndGet();
                                    com.bytedance.sdk.openadsdk.b.a.f.c();
                                    cVar.a(true).a(bVar2.a()).c(d2).c();
                                    return;
                                }
                                a a10 = a.a(b4, adSlot, sVar, bVar);
                                bVar.a(a10.f6716j);
                                j.a(q.this.f6675a, a10.f6715i);
                                if (a10.f6710d != 20000) {
                                    bVar.a(a10.f6710d);
                                    if (!o.d().F() && a10.f6710d == 40029) {
                                        aVar.a(-100, g.a(-100));
                                    } else {
                                        aVar.a(a10.f6710d, a10.f6711e);
                                    }
                                    com.bytedance.sdk.openadsdk.core.model.b.a(bVar);
                                    q.this.a(bVar2.g(), adSlot.getCodeId(), i2, a10, a10.f6710d, String.valueOf(a10.f6712f));
                                    com.bytedance.sdk.openadsdk.b.a.f.f4647f.incrementAndGet();
                                    com.bytedance.sdk.openadsdk.b.a.f.c();
                                    cVar.a(true).a(bVar2.a()).c(d2).c();
                                    return;
                                }
                                if (a10.f6714h == null) {
                                    q.this.a(aVar, bVar);
                                    q.this.a(bVar2.g(), adSlot.getCodeId(), i2, a10, -1, "parse_fail");
                                    com.bytedance.sdk.openadsdk.b.a.f.f4646e.incrementAndGet();
                                    com.bytedance.sdk.openadsdk.b.a.f.c();
                                    cVar.a(true).a(bVar2.a()).c(d2).c();
                                    return;
                                }
                                a10.f6714h.c(b4.toString());
                                ab a11 = ab.a();
                                com.bytedance.sdk.openadsdk.core.model.s sVar2 = sVar;
                                if (sVar2 != null && sVar2.f6433h != null) {
                                    sVar.f6433h.a(a8, a9, a10.f6707a, a11);
                                }
                                aVar.a(a10.f6714h, bVar);
                                q.this.a(a10.f6714h);
                                Map<String, com.bytedance.sdk.openadsdk.core.model.q> a12 = com.bytedance.sdk.openadsdk.core.model.a.a(a10.f6714h);
                                if (a12 != null) {
                                    com.bytedance.sdk.openadsdk.d.b.a().a(a12);
                                }
                                if (a10.f6714h.c() != null && !a10.f6714h.c().isEmpty()) {
                                    q.this.a(sVar, a8, a9, a10.f6707a, a11, a10.f6714h.c().get(0), ac.c(i2), a10.f6714h.g());
                                    com.bytedance.sdk.openadsdk.b.a.f.f4645d.incrementAndGet();
                                }
                                com.bytedance.sdk.openadsdk.b.a.f.c();
                                cVar.a(true).a(bVar2.a()).c(d2).c();
                                return;
                            } catch (Throwable th2) {
                                com.bytedance.sdk.component.utils.l.c("NetApiImpl", "get ad error: ", th2);
                                q.this.a(aVar, bVar);
                                q.this.a(bVar2.g(), adSlot.getCodeId(), i2, null, -1, "parse_fail");
                                com.bytedance.sdk.openadsdk.b.a.f.f4646e.incrementAndGet();
                                com.bytedance.sdk.openadsdk.b.a.f.c();
                                cVar.a(bVar2.f()).a(bVar2.a()).c(bVar2.d()).d(th2.getMessage()).c();
                                return;
                            }
                        }
                        int a13 = bVar2.a();
                        String b5 = bVar2.b();
                        aVar.a(a13, b5);
                        bVar.a(a13);
                        com.bytedance.sdk.openadsdk.core.model.b.a(bVar);
                        q.this.a(bVar2.g(), adSlot.getCodeId(), i2, null, a13, b5);
                        com.bytedance.sdk.openadsdk.b.a.f.f4649h.incrementAndGet();
                        com.bytedance.sdk.openadsdk.b.a.f.f4644c.incrementAndGet();
                        com.bytedance.sdk.openadsdk.b.a.f.f4642a.incrementAndGet();
                        com.bytedance.sdk.openadsdk.b.a.f.a(a13, b5);
                        com.bytedance.sdk.openadsdk.b.a.f.c();
                        cVar.a(false).a(a13).d(b5).c(bVar2.d()).c();
                    }
                }

                @Override // com.bytedance.sdk.component.f.a.a
                public void a(com.bytedance.sdk.component.f.b.c cVar2, IOException iOException) {
                    cVar.b();
                    String message = iOException != null ? iOException.getMessage() : "";
                    ab a9 = ab.a();
                    if (z2) {
                        requestExtraMap.put("pgad_end", Long.valueOf(a9.f7664a));
                    }
                    if (o.d().U() && v.a().g() == 1) {
                        ac.a("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, q.this.f6675a);
                    }
                    int i3 = (iOException == null || !(iOException instanceof SocketTimeoutException)) ? IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION : IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD;
                    p.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.a(i3, message);
                    }
                    com.bytedance.sdk.component.utils.l.b("NetApiImpl", "onFailure: ", Integer.valueOf(i3));
                    bVar.a(i3);
                    com.bytedance.sdk.openadsdk.core.model.b.a(bVar);
                    q.this.a(a9.a(a8), adSlot.getCodeId(), i2, null, i3, message);
                    com.bytedance.sdk.openadsdk.b.a.f.f4644c.incrementAndGet();
                    com.bytedance.sdk.openadsdk.b.a.f.f4642a.incrementAndGet();
                    com.bytedance.sdk.openadsdk.b.a.f.f4648g.incrementAndGet();
                    com.bytedance.sdk.openadsdk.b.a.f.a(i3, message);
                    com.bytedance.sdk.openadsdk.b.a.f.c();
                    cVar.d(message).a(false).c();
                }
            });
        }
    }

    private void a(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.s sVar, com.bytedance.sdk.component.f.b.d dVar, final Map<String, Object> map, final boolean z, final ab abVar, final p.a aVar) {
        dVar.a(new com.bytedance.sdk.component.f.a.a() { // from class: com.bytedance.sdk.openadsdk.core.q.3
            @Override // com.bytedance.sdk.component.f.a.a
            public void a(com.bytedance.sdk.component.f.b.c cVar, com.bytedance.sdk.component.f.b bVar) {
                if (z) {
                    map.put("pgad_end", abVar);
                }
                if (bVar == null || !bVar.f()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(bVar.d());
                    if (o.d().U() && v.a().g() == 1) {
                        ac.a("Pangle_Debug_Mode", jSONObject.toString(), q.this.f6675a);
                    }
                    JSONObject b2 = q.this.b(jSONObject);
                    if (b2 == null) {
                        aVar.a(-1, g.a(-1));
                        return;
                    }
                    a a2 = a.a(b2, adSlot, sVar);
                    if (a2.f6710d != 20000) {
                        if (!o.d().F() && a2.f6710d == 40029) {
                            aVar.a(-100, g.a(-100));
                            return;
                        } else {
                            aVar.a(a2.f6710d, a2.f6711e);
                            return;
                        }
                    }
                    if (a2.f6714h == null) {
                        aVar.a(-1, g.a(-1));
                        return;
                    }
                    a2.f6714h.c(b2.toString());
                    aVar.a(a2.f6714h, new com.bytedance.sdk.openadsdk.core.model.b());
                    q.this.a(a2.f6714h);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.l.c("NetApiImpl", "get ad error: ", th);
                    aVar.a(-1, g.a(-1));
                }
            }

            @Override // com.bytedance.sdk.component.f.a.a
            public void a(com.bytedance.sdk.component.f.b.c cVar, IOException iOException) {
                ab a2 = ab.a();
                if (z) {
                    map.put("pgad_end", Long.valueOf(a2.f7664a));
                }
                if (o.d().U() && v.a().g() == 1) {
                    ac.a("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, q.this.f6675a);
                }
                aVar.a(IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, iOException != null ? iOException.getMessage() : "");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.sdk.openadsdk.core.model.a aVar) {
        List<com.bytedance.sdk.openadsdk.core.model.q> c2 = aVar.c();
        if (c2 == null || c2.size() == 0) {
            return;
        }
        for (int i2 = 0; i2 < c2.size(); i2++) {
            com.bytedance.sdk.openadsdk.core.model.q qVar = c2.get(i2);
            if (qVar != null && qVar.j() == null) {
                a("", 0, 0, qVar.N(), qVar);
                a("", 0, 0, qVar.O(), qVar);
                List<com.bytedance.sdk.openadsdk.core.model.n> Q = qVar.Q();
                if (Q != null && Q.size() > 0) {
                    for (int i3 = 0; i3 < Q.size(); i3++) {
                        a(qVar, Q.get(i3));
                    }
                }
                if (qVar.K() != null) {
                    a(qVar.K().j(), qVar.K().c(), qVar.K().b(), (com.bytedance.sdk.openadsdk.core.model.n) null, qVar);
                }
            }
        }
    }

    private void a(String str, int i2, int i3, com.bytedance.sdk.openadsdk.core.model.n nVar, com.bytedance.sdk.openadsdk.core.model.q qVar) {
        if (!TextUtils.isEmpty(str)) {
            com.bytedance.sdk.openadsdk.f.d.a(str).a(i2).b(i3).d(ad.d(o.a())).c(ad.c(o.a())).a(com.bytedance.sdk.component.d.u.BITMAP).a(new com.bytedance.sdk.openadsdk.f.b(qVar, str, null), com.bytedance.sdk.component.d.t.IO);
        } else {
            if (nVar == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.f.d.a(nVar).a(com.bytedance.sdk.component.d.u.BITMAP).a(new com.bytedance.sdk.openadsdk.f.b(qVar, nVar.a(), null), com.bytedance.sdk.component.d.t.IO);
        }
    }

    private void a(com.bytedance.sdk.openadsdk.core.model.q qVar, com.bytedance.sdk.openadsdk.core.model.n nVar) {
        com.bytedance.sdk.component.utils.l.c("imgCache", "loadImgAndReport: ");
        if (nVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.f.d.a(nVar).a(com.bytedance.sdk.component.d.u.BITMAP).a(new com.bytedance.sdk.openadsdk.f.b(qVar, nVar.a(), new com.bytedance.sdk.component.d.o() { // from class: com.bytedance.sdk.openadsdk.core.q.4
            @Override // com.bytedance.sdk.component.d.o
            public void a(com.bytedance.sdk.component.d.k kVar) {
                com.bytedance.sdk.component.utils.l.c("imgCache", "loadImgAndReport: success");
            }

            @Override // com.bytedance.sdk.component.d.o
            public void a(int i2, String str, Throwable th) {
                com.bytedance.sdk.component.utils.l.c("imgCache", "loadImgAndReport: fail");
            }
        }), com.bytedance.sdk.component.d.t.IO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.sdk.openadsdk.core.model.s sVar, ab abVar, ab abVar2, int i2, ab abVar3, com.bytedance.sdk.openadsdk.core.model.q qVar, String str, boolean z) {
        if (o.d().W()) {
            JSONObject jSONObject = new JSONObject();
            long j2 = 0;
            if (sVar != null) {
                try {
                    if (sVar.f6432g.f7664a > 0) {
                        jSONObject.put("client_start_time", abVar.a(sVar.f6432g));
                        j2 = abVar3.a(sVar.f6432g);
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            jSONObject.put("network_time", abVar2.a(abVar));
            jSONObject.put("sever_time", i2);
            jSONObject.put("client_end_time", abVar3.a(abVar2));
            int i3 = 1;
            if (z) {
                jSONObject.put("is_choose_ad", true);
            }
            if (str.equals("open_ad")) {
                if (!qVar.br()) {
                    i3 = 0;
                }
                jSONObject.put("is_icon_only", i3);
            }
            com.bytedance.sdk.openadsdk.b.c.a(qVar, str, "load_ad_time", j2, jSONObject);
        }
    }

    private boolean c(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p
    @JProtect
    public com.bytedance.sdk.openadsdk.b.e a(JSONObject jSONObject, String str, boolean z) {
        boolean z2;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            String str2 = null;
            if (!com.bytedance.sdk.openadsdk.core.settings.k.a()) {
                return null;
            }
            com.bytedance.sdk.component.f.b.d b2 = com.bytedance.sdk.openadsdk.k.c.a().b().b();
            b2.a(str);
            if (z) {
                byte[] d2 = d(jSONObject.toString());
                byte[] encrypt = PangleEncryptUtils.encrypt(d2, d2.length);
                if (encrypt == null) {
                    com.bytedance.sdk.component.utils.l.e("NetApiImpl", "V3 encrypt failed");
                    JSONObject a2 = com.bytedance.sdk.component.utils.a.a(jSONObject);
                    if (!c(a2)) {
                        a2 = jSONObject;
                    }
                    a(d(a2), b2);
                    b2.a(a2.toString(), o.d().q());
                } else {
                    a(b(), b2);
                    b2.a("application/octet-stream;tt-data=a", encrypt);
                }
            } else {
                JSONObject a3 = com.bytedance.sdk.component.utils.a.a(jSONObject);
                if (!c(a3)) {
                    a3 = jSONObject;
                }
                a(d(a3), b2);
                b2.a(a3.toString(), o.d().q());
            }
            com.bytedance.sdk.openadsdk.j.a.c cVar = new com.bytedance.sdk.openadsdk.j.a.c();
            cVar.a(str).a(b2.c()).a();
            com.bytedance.sdk.component.f.b a4 = b2.a();
            boolean e2 = (a4 == null || !a4.f() || TextUtils.isEmpty(a4.d())) ? false : e(new JSONObject(a4.d()));
            String str3 = "error unknown";
            int a5 = a4 != null ? a4.a() : 0;
            boolean z3 = true;
            if (e2 || a5 != 200) {
                if (a4 != null && a4.b() != null) {
                    str3 = a4.b();
                }
                z2 = false;
            } else {
                str3 = "server say not success";
                z2 = true;
            }
            boolean z4 = a4 == null;
            if (z4 || !a4.f()) {
                z3 = false;
            }
            com.bytedance.sdk.openadsdk.j.a.c a6 = cVar.a(z3).c(z4 ? null : a4.d()).a(z4 ? com.bytedance.sdk.openadsdk.j.a.c.f7317b : a5);
            if (!z4) {
                str2 = a4.b();
            }
            a6.d(str2).c();
            a(jSONObject, z);
            com.bytedance.sdk.openadsdk.b.a.a.a(com.bytedance.sdk.openadsdk.b.a.a.f4599a, e2, a5, System.currentTimeMillis() - currentTimeMillis);
            return new com.bytedance.sdk.openadsdk.b.e(e2, a5, str3, z2);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.c("NetApiImpl", "uploadEvent error", th);
            return new com.bytedance.sdk.openadsdk.b.e(false, IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "service_busy", false);
        }
    }

    private void a(Map<String, String> map, com.bytedance.sdk.component.f.b.d dVar) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    dVar.b(entry.getKey(), entry.getValue());
                } catch (Exception e2) {
                    com.bytedance.sdk.component.utils.l.d("NetApiImpl", "ADD header exceptopn", e2.getMessage());
                }
            }
        }
        try {
            dVar.b("User-Agent", ac.c());
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.l.d("NetApiImpl", "ADD header exceptopn", e3.getMessage());
        }
    }

    @JProtect
    private void a(JSONObject jSONObject, boolean z) {
        if (h.b().q()) {
            try {
                jSONObject.getJSONObject("header").put("aid", "4562");
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.l.d("NetApiImpl", "reportETEvent error", e2.getMessage());
            }
            com.bytedance.sdk.component.f.b.d b2 = com.bytedance.sdk.openadsdk.k.c.a().b().b();
            b2.a(ac.m());
            if (z) {
                byte[] d2 = d(jSONObject.toString());
                byte[] encrypt = PangleEncryptUtils.encrypt(d2, d2.length);
                if (encrypt == null) {
                    com.bytedance.sdk.component.utils.l.e("NetApiImpl", "V3 encrypt failed");
                    JSONObject a2 = com.bytedance.sdk.component.utils.a.a(jSONObject);
                    if (c(a2)) {
                        jSONObject = a2;
                    }
                    a(d(jSONObject), b2);
                    b2.a(jSONObject.toString(), o.d().q());
                } else {
                    a(b(), b2);
                    b2.a("application/octet-stream;tt-data=a", encrypt);
                }
            } else {
                JSONObject a3 = com.bytedance.sdk.component.utils.a.a(jSONObject);
                if (c(a3)) {
                    jSONObject = a3;
                }
                a(d(jSONObject), b2);
                b2.a(jSONObject.toString(), o.d().q());
            }
            b2.a(new com.bytedance.sdk.component.f.a.a() { // from class: com.bytedance.sdk.openadsdk.core.q.5
                @Override // com.bytedance.sdk.component.f.a.a
                public void a(com.bytedance.sdk.component.f.b.c cVar, com.bytedance.sdk.component.f.b bVar) {
                    if (bVar == null || !bVar.f()) {
                        com.bytedance.sdk.component.utils.l.c("NetApiImpl", "onResponse: NetResponse is null");
                    } else {
                        com.bytedance.sdk.component.utils.l.b("NetApiImpl", "onResponse: ", bVar.d());
                    }
                }

                @Override // com.bytedance.sdk.component.f.a.a
                public void a(com.bytedance.sdk.component.f.b.c cVar, IOException iOException) {
                    com.bytedance.sdk.component.utils.l.b("NetApiImpl", "onFailure: ", iOException.getMessage());
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p
    public void a(String str, List<FilterWord> list, String str2, String str3) {
        JSONObject b2;
        if (com.bytedance.sdk.openadsdk.core.settings.k.a() && (b2 = b(str, list, str2, str3)) != null) {
            com.bytedance.sdk.component.f.b.d b3 = com.bytedance.sdk.openadsdk.k.c.a().b().b();
            String d2 = ac.d("/api/ad/union/dislike_event/");
            String jSONObject = com.bytedance.sdk.component.utils.a.a(b2).toString();
            b3.a(d2);
            b3.c(jSONObject);
            final com.bytedance.sdk.openadsdk.j.a.c cVar = new com.bytedance.sdk.openadsdk.j.a.c();
            cVar.a(d2).b(jSONObject).a();
            b3.a(new com.bytedance.sdk.component.f.a.a() { // from class: com.bytedance.sdk.openadsdk.core.q.6
                @Override // com.bytedance.sdk.component.f.a.a
                public void a(com.bytedance.sdk.component.f.b.c cVar2, com.bytedance.sdk.component.f.b bVar) {
                    if (bVar != null) {
                        cVar.a(bVar.f()).a(bVar.a()).d(bVar.b()).c(bVar.d()).c();
                    } else {
                        cVar.a(false).a(com.bytedance.sdk.openadsdk.j.a.c.f7317b).c();
                    }
                }

                @Override // com.bytedance.sdk.component.f.a.a
                public void a(com.bytedance.sdk.component.f.b.c cVar2, IOException iOException) {
                    cVar.a(false).d(iOException != null ? iOException.getMessage() : null).c();
                }
            });
        }
    }

    @JProtect
    private JSONObject b(String str, List<FilterWord> list, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(a.h.f11160h, "dislike");
            jSONObject2.put("timestamp", System.currentTimeMillis());
            jSONObject2.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject2.put("extra", str);
            jSONObject2.put("filter_words", a(list));
            if (com.bytedance.sdk.openadsdk.core.settings.o.aj().T() && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                jSONObject2.put("creative_info", com.bytedance.sdk.component.utils.a.a(new JSONObject(str2)).toString());
                jSONObject2.put("feedback_type", 1);
                jSONObject2.put("user_description", str3);
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put("actions", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONArray a(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getId());
        }
        return jSONArray;
    }

    private Map<String, String> d(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/json; charset=utf-8");
        if (c(jSONObject)) {
            hashMap.put(HttpHeaders.CONTENT_ENCODING, "union_sdk_encode");
        }
        return hashMap;
    }

    private Map<String, String> b() {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/octet-stream;tt-data=a");
        return hashMap;
    }

    private boolean e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString("message").equalsIgnoreCase("success");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(p.a aVar, com.bytedance.sdk.openadsdk.core.model.b bVar) {
        aVar.a(-1, g.a(-1));
        bVar.a(-1);
        com.bytedance.sdk.openadsdk.core.model.b.a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(p.b bVar) {
        bVar.a(-1, g.a(-1));
    }

    @JProtect
    private JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", h.b().d());
            jSONObject.put("name", h.b().e());
            f(jSONObject);
            Context a2 = o.a();
            String str = "";
            if (a2 != null) {
                try {
                    str = a2.getPackageResourcePath();
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.l.e("NetApiImpl", "failed to get the application installation package path. error: " + th.getMessage());
                }
            }
            jSONObject.put("package_install_path", str);
            jSONObject.put("is_paid_app", h.b().j());
            jSONObject.put("apk_sign", com.bytedance.sdk.openadsdk.common.a.g());
            jSONObject.put("app_running_time", (System.currentTimeMillis() - l.a()) / 1000);
            jSONObject.put("fmwname", DeviceUtils.h(this.f6675a));
            int i2 = 0;
            jSONObject.put("is_init", l.e() ? 1 : 0);
            if (a2 != null) {
                int rotation = ((WindowManager) a2.getSystemService("window")).getDefaultDisplay().getRotation();
                if (rotation == 0) {
                    i2 = 1;
                } else if (rotation == 1) {
                    i2 = 3;
                } else if (rotation == 2) {
                    i2 = 2;
                } else if (rotation == 3) {
                    i2 = 4;
                }
                jSONObject.put("orientation_support", new JSONArray().put(i2));
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static JSONObject a(AdSlot adSlot) {
        r rVar;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("personalized_ad", o.d().Q());
            jSONObject.put("lmt", DeviceUtils.b());
            jSONObject.put("coppa", h.b().i());
            jSONObject.put("gdpr", h.b().h());
            jSONObject.put("is_gdpr_user", o.d().N());
            jSONObject.put("ccpa", h.b().t());
            if (adSlot != null && r.f6720a.containsKey(Integer.valueOf(adSlot.getCodeId())) && (rVar = r.f6720a.get(Integer.valueOf(adSlot.getCodeId()))) != null) {
                jSONObject.put("lastadomain", rVar.b());
                jSONObject.put("lastbundle", rVar.c());
                jSONObject.put("lastclick", rVar.d());
                jSONObject.put("lastskip", rVar.e());
            }
            a(jSONObject, "keywords", h.b().k());
            a(jSONObject, "data", b(adSlot));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static String b(AdSlot adSlot) {
        String l2 = h.b().l();
        if (adSlot == null) {
            return TextUtils.isEmpty(l2) ? "" : l2;
        }
        String userData = adSlot.getUserData();
        if (TextUtils.isEmpty(l2)) {
            return userData;
        }
        if (TextUtils.isEmpty(userData)) {
            return l2;
        }
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = new JSONArray(userData);
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                if (jSONObject != null) {
                    hashSet.add(jSONObject.optString("name", null));
                }
            }
            try {
                JSONArray jSONArray2 = new JSONArray(l2);
                int length2 = jSONArray2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
                    if (jSONObject2 != null && !hashSet.contains(jSONObject2.optString("name", null))) {
                        jSONArray.put(jSONObject2);
                    }
                }
                return jSONArray.toString();
            } catch (Throwable unused) {
                return userData;
            }
        } catch (Throwable unused2) {
            return l2;
        }
    }

    private static void a(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    @JProtect
    private void f(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", ac.e());
            jSONObject.put("version_code", ac.f());
            jSONObject.put("version", ac.g());
        } catch (Exception unused) {
        }
    }

    private JSONObject a(AdSlot adSlot, int i2, com.bytedance.sdk.openadsdk.core.model.s sVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", adSlot.getCodeId());
            jSONObject.put("adtype", i2);
            if (!TextUtils.isEmpty(adSlot.getAdId()) || !TextUtils.isEmpty(adSlot.getCreativeId()) || !TextUtils.isEmpty(adSlot.getExt())) {
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(adSlot.getAdId())) {
                    jSONObject2.put("ad_id", adSlot.getAdId());
                }
                if (!TextUtils.isEmpty(adSlot.getCreativeId())) {
                    jSONObject2.put(CampaignEx.JSON_KEY_CREATIVE_ID, adSlot.getCreativeId());
                }
                if (adSlot.getExt() != null) {
                    jSONObject2.put(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, adSlot.getExt());
                }
                jSONObject.put("preview_ads", jSONObject2);
            }
            if (sVar != null) {
                jSONObject.put("render_method", sVar.f6431f);
                if (sVar.f6431f == 1) {
                    a(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                } else if (sVar.f6431f == 2) {
                    a(jSONObject, "accepted_size", adSlot.getExpressViewAcceptedWidth(), adSlot.getExpressViewAcceptedHeight());
                }
            } else {
                jSONObject.put("render_method", 1);
                a(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
            }
            jSONObject.put("ptpl_ids", b(adSlot.getCodeId()));
            jSONObject.put("pos", AdSlot.getPosition(i2));
            jSONObject.put("is_support_dpl", adSlot.isSupportDeepLink());
            if (adSlot.getNativeAdType() > 0 || i2 == 5) {
                jSONObject.put("is_origin_ad", true);
            }
            int adCount = adSlot.getAdCount();
            if (adCount < 1) {
                adCount = 1;
            }
            if (adCount > 3) {
                adCount = 3;
            }
            if (i2 == 7 || i2 == 8) {
                adCount = 1;
            }
            if (sVar != null && sVar.f6430e != null) {
                adCount = adSlot.getAdCount();
            }
            jSONObject.put("ad_count", adCount);
            if (i2 == 1) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("is_rotate_banner", adSlot.getIsRotateBanner());
                jSONObject3.put("rotate_time", adSlot.getRotateTime());
                jSONObject3.put("rotate_order", adSlot.getRotateOrder());
                jSONObject.put("banner", jSONObject3);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void a(JSONObject jSONObject, String str, int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", i2);
            jSONObject2.put("height", i3);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    private void a(JSONObject jSONObject, String str, float f2, float f3) {
        if (f2 < 0.0f || f3 < 0.0f) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", (int) f2);
            jSONObject2.put("height", (int) f3);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    /* compiled from: NetApiImpl.java */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final int f6707a;

        /* renamed from: b, reason: collision with root package name */
        final long f6708b;

        /* renamed from: c, reason: collision with root package name */
        final long f6709c;

        /* renamed from: d, reason: collision with root package name */
        final int f6710d;

        /* renamed from: e, reason: collision with root package name */
        final String f6711e;

        /* renamed from: f, reason: collision with root package name */
        final int f6712f;

        /* renamed from: g, reason: collision with root package name */
        final String f6713g;

        /* renamed from: h, reason: collision with root package name */
        public final com.bytedance.sdk.openadsdk.core.model.a f6714h;

        /* renamed from: i, reason: collision with root package name */
        final String f6715i;

        /* renamed from: j, reason: collision with root package name */
        final ArrayList<Integer> f6716j;

        private a(String str, int i2, int i3, String str2, int i4, String str3, com.bytedance.sdk.openadsdk.core.model.a aVar, long j2, long j3, ArrayList<Integer> arrayList) {
            this.f6707a = i2;
            this.f6710d = i3;
            this.f6711e = str2;
            this.f6713g = str3;
            this.f6714h = aVar;
            this.f6715i = str;
            this.f6712f = i4;
            this.f6708b = j2;
            this.f6709c = j3;
            this.f6716j = arrayList;
        }

        public static a a(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.s sVar, com.bytedance.sdk.openadsdk.core.model.b bVar) {
            String optString = jSONObject.optString("did");
            int optInt = jSONObject.optInt("processing_time_ms");
            long optLong = jSONObject.optLong("s_receive_ts");
            long optLong2 = jSONObject.optLong("s_send_ts");
            int optInt2 = jSONObject.optInt("status_code");
            String optString2 = jSONObject.optString(CampaignEx.JSON_KEY_DESC);
            String optString3 = jSONObject.optString("request_id");
            int optInt3 = jSONObject.optInt("reason");
            Pair<com.bytedance.sdk.openadsdk.core.model.a, ArrayList<Integer>> a2 = com.bytedance.sdk.openadsdk.core.b.a(jSONObject, adSlot, sVar, bVar);
            if (a2 != null && a2.first != null) {
                ((com.bytedance.sdk.openadsdk.core.model.a) a2.first).a(jSONObject.optLong("request_after"));
            }
            if (a2 == null) {
                return new a(optString, optInt, optInt2, optString2, optInt3, optString3, null, optLong, optLong2, null);
            }
            return new a(optString, optInt, optInt2, optString2, optInt3, optString3, (com.bytedance.sdk.openadsdk.core.model.a) a2.first, optLong, optLong2, (ArrayList) a2.second);
        }

        public static a a(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.s sVar) {
            JSONArray jSONArray;
            int i2;
            String str;
            long j2;
            long j3;
            String optString = jSONObject.optString("did");
            int optInt = jSONObject.optInt("processing_time_ms");
            long optLong = jSONObject.optLong("s_receive_ts");
            long optLong2 = jSONObject.optLong("s_send_ts");
            int optInt2 = jSONObject.optInt("status_code");
            String optString2 = jSONObject.optString(CampaignEx.JSON_KEY_DESC);
            String optString3 = jSONObject.optString("request_id");
            int optInt3 = jSONObject.optInt("reason");
            if (adSlot != null && adSlot.getBiddingTokens() != null) {
                JSONArray optJSONArray = jSONObject.optJSONArray("adn_bid_result");
                com.bytedance.sdk.openadsdk.core.model.a aVar = new com.bytedance.sdk.openadsdk.core.model.a();
                if (optJSONArray != null) {
                    int i3 = 0;
                    while (i3 < optJSONArray.length()) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i3);
                        if (optJSONObject != null) {
                            String optString4 = optJSONObject.optString("name");
                            String optString5 = optJSONObject.optString("render_data");
                            jSONArray = optJSONArray;
                            String optString6 = optJSONObject.optString("price");
                            j3 = optLong2;
                            JSONArray optJSONArray2 = optJSONObject.optJSONArray("win_notice");
                            JSONArray optJSONArray3 = optJSONObject.optJSONArray("loss_notice");
                            j2 = optLong;
                            String optString7 = optJSONObject.optString(BidResponsedEx.KEY_CID);
                            String optString8 = optJSONObject.optString("crid");
                            str = optString3;
                            JSONArray optJSONArray4 = optJSONObject.optJSONArray("adomain");
                            i2 = optInt3;
                            String optString9 = optJSONObject.optString("adn_response_id");
                            com.bytedance.sdk.openadsdk.core.model.g gVar = new com.bytedance.sdk.openadsdk.core.model.g();
                            gVar.a(optString4);
                            gVar.b(optString5);
                            gVar.c(optString6);
                            gVar.d(optString7);
                            gVar.e(optString8);
                            gVar.f(optString9);
                            if (optJSONArray4 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (int i4 = 0; i4 < optJSONArray4.length(); i4++) {
                                    arrayList.add(optJSONArray4.optString(i4));
                                }
                                gVar.c(arrayList);
                            }
                            if (optJSONArray2 != null) {
                                ArrayList arrayList2 = new ArrayList();
                                for (int i5 = 0; i5 < optJSONArray2.length(); i5++) {
                                    arrayList2.add(optJSONArray2.optString(i5));
                                }
                                gVar.a(arrayList2);
                            }
                            if (optJSONArray3 != null) {
                                ArrayList arrayList3 = new ArrayList();
                                for (int i6 = 0; i6 < optJSONArray3.length(); i6++) {
                                    arrayList3.add(optJSONArray3.optString(i6));
                                }
                                gVar.b(arrayList3);
                            }
                            aVar.a(gVar);
                        } else {
                            jSONArray = optJSONArray;
                            i2 = optInt3;
                            str = optString3;
                            j2 = optLong;
                            j3 = optLong2;
                        }
                        i3++;
                        optJSONArray = jSONArray;
                        optString3 = str;
                        optLong2 = j3;
                        optLong = j2;
                        optInt3 = i2;
                    }
                }
                return new a(optString, optInt, optInt2, optString2, optInt3, optString3, aVar, optLong, optLong2, null);
            }
            return new a(optString, optInt, optInt2, optString2, optInt3, optString3, null, optLong, optLong2, null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p
    public void a(JSONObject jSONObject, final p.b bVar) {
        if (!com.bytedance.sdk.openadsdk.core.settings.k.a()) {
            if (bVar != null) {
                bVar.a(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
            }
        } else {
            if (jSONObject == null || bVar == null) {
                return;
            }
            JSONObject a2 = com.bytedance.sdk.component.utils.a.a(jSONObject);
            final com.bytedance.sdk.openadsdk.j.a.c cVar = new com.bytedance.sdk.openadsdk.j.a.c();
            com.bytedance.sdk.component.f.b.d b2 = com.bytedance.sdk.openadsdk.k.c.a().b().b();
            try {
                String a3 = com.bytedance.sdk.openadsdk.e.d.a(b2, ac.d("/api/ad/union/sdk/reward_video/reward/"));
                b2.a(a3);
                cVar.a(a3);
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.l.e("NetApiImpl", e2.getMessage());
            }
            b2.c(a2.toString());
            cVar.a(b2.c()).a();
            b2.a(new com.bytedance.sdk.component.f.a.a() { // from class: com.bytedance.sdk.openadsdk.core.q.7
                @Override // com.bytedance.sdk.component.f.a.a
                public void a(com.bytedance.sdk.component.f.b.c cVar2, com.bytedance.sdk.component.f.b bVar2) {
                    if (bVar2 != null) {
                        if (bVar2.f() && !TextUtils.isEmpty(bVar2.d())) {
                            cVar.a(true).a(bVar2.a()).c(bVar2.d()).c();
                            try {
                                JSONObject jSONObject2 = new JSONObject(bVar2.d());
                                String c2 = jSONObject2.optInt("cypher", -1) == 3 ? com.bytedance.sdk.component.utils.a.c(jSONObject2.optString("message")) : null;
                                if (!TextUtils.isEmpty(c2)) {
                                    try {
                                        jSONObject2 = new JSONObject(c2);
                                    } catch (Throwable unused) {
                                    }
                                }
                                b a4 = b.a(jSONObject2);
                                if (a4.f6717a != 20000) {
                                    bVar.a(a4.f6717a, g.a(a4.f6717a));
                                    return;
                                } else if (a4.f6719c == null) {
                                    q.this.a(bVar);
                                    return;
                                } else {
                                    bVar.a(a4);
                                    return;
                                }
                            } catch (JSONException e3) {
                                com.bytedance.sdk.component.utils.l.e("NetApiImpl", e3.getMessage());
                                q.this.a(bVar);
                                return;
                            }
                        }
                        cVar.a(bVar2.f()).c(bVar2.d()).a(bVar2.a()).d(bVar2.b()).c();
                        String a5 = g.a(-2);
                        int a6 = bVar2.a();
                        if (!bVar2.f() && !TextUtils.isEmpty(bVar2.b())) {
                            a5 = bVar2.b();
                        }
                        bVar.a(a6, a5);
                        return;
                    }
                    cVar.a(false).a(com.bytedance.sdk.openadsdk.j.a.c.f7317b).c();
                    q.this.a(bVar);
                }

                @Override // com.bytedance.sdk.component.f.a.a
                public void a(com.bytedance.sdk.component.f.b.c cVar2, IOException iOException) {
                    String message = iOException != null ? iOException.getMessage() : "";
                    cVar.a(false).d(message).c();
                    bVar.a(-2, message);
                }
            });
        }
    }

    /* compiled from: NetApiImpl.java */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f6717a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f6718b;

        /* renamed from: c, reason: collision with root package name */
        public final com.bytedance.sdk.openadsdk.core.model.w f6719c;

        private b(int i2, boolean z, com.bytedance.sdk.openadsdk.core.model.w wVar) {
            this.f6717a = i2;
            this.f6718b = z;
            this.f6719c = wVar;
        }

        public static b a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int optInt = jSONObject.optInt("code");
            boolean optBoolean = jSONObject.optBoolean("verify");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            com.bytedance.sdk.openadsdk.core.model.w wVar = new com.bytedance.sdk.openadsdk.core.model.w();
            if (optJSONObject != null) {
                try {
                    wVar.a(optJSONObject.optInt("reason"));
                    wVar.b(optJSONObject.optInt("corp_type"));
                    wVar.c(optJSONObject.optInt(CampaignEx.JSON_KEY_REWARD_AMOUNT));
                    wVar.a(optJSONObject.optString(CampaignEx.JSON_KEY_REWARD_NAME));
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.l.e("NetApiImpl", th.getMessage());
                }
            }
            return new b(optInt, optBoolean, wVar);
        }
    }

    public JSONObject b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            int optInt = jSONObject.optInt("cypher", -1);
            String optString = jSONObject.optString("message");
            String optString2 = jSONObject.optString("auction_price", "");
            if (optInt == 3) {
                optString = com.bytedance.sdk.component.utils.a.c(optString);
            }
            if (TextUtils.isEmpty(optString)) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(optString);
            try {
                jSONObject2.put("auction_price", optString2);
            } catch (Throwable unused) {
            }
            return jSONObject2;
        } catch (Throwable unused2) {
            return jSONObject;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0089, code lost:
    
        if (r5 == 60005) goto L43;
     */
    @Override // com.bytedance.sdk.openadsdk.core.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.openadsdk.b.e a(org.json.JSONObject r10) {
        /*
            r9 = this;
            java.lang.String r0 = "error unknown"
            long r1 = java.lang.System.currentTimeMillis()
            boolean r3 = com.bytedance.sdk.openadsdk.core.settings.k.a()
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            if (r10 == 0) goto Lc7
            int r3 = r10.length()
            if (r3 > 0) goto L18
            goto Lc7
        L18:
            org.json.JSONObject r10 = com.bytedance.sdk.component.utils.a.a(r10)
            com.bytedance.sdk.openadsdk.k.c r3 = com.bytedance.sdk.openadsdk.k.c.a()
            com.bytedance.sdk.component.f.a r3 = r3.b()
            com.bytedance.sdk.component.f.b.d r3 = r3.b()
            r4 = 0
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> Lb7
            com.bytedance.sdk.openadsdk.core.settings.e r5 = com.bytedance.sdk.openadsdk.core.o.d()     // Catch: java.lang.Throwable -> Lb7
            boolean r5 = r5.q()     // Catch: java.lang.Throwable -> Lb7
            r3.a(r10, r5)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r10 = "/api/ad/union/sdk/stats/batch/"
            java.lang.String r10 = com.bytedance.sdk.openadsdk.utils.ac.d(r10)     // Catch: java.lang.Throwable -> Lb7
            r3.a(r10)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r10 = "User-Agent"
            java.lang.String r5 = com.bytedance.sdk.openadsdk.utils.ac.c()     // Catch: java.lang.Throwable -> Lb7
            r3.b(r10, r5)     // Catch: java.lang.Throwable -> Lb7
            com.bytedance.sdk.component.f.b r10 = r3.a()
            if (r10 != 0) goto L56
            com.bytedance.sdk.openadsdk.b.e r10 = new com.bytedance.sdk.openadsdk.b.e     // Catch: java.lang.Throwable -> La3
            r10.<init>(r4, r4, r0, r4)     // Catch: java.lang.Throwable -> La3
            return r10
        L56:
            boolean r3 = r10.f()     // Catch: java.lang.Throwable -> La3
            if (r3 == 0) goto L8c
            java.lang.String r3 = r10.d()     // Catch: java.lang.Throwable -> La3
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> La3
            if (r3 != 0) goto L8c
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> La3
            java.lang.String r5 = r10.d()     // Catch: java.lang.Throwable -> La3
            r3.<init>(r5)     // Catch: java.lang.Throwable -> La3
            java.lang.String r5 = "code"
            r6 = -1
            int r5 = r3.optInt(r5, r6)     // Catch: java.lang.Throwable -> La3
            java.lang.String r6 = "data"
            java.lang.String r7 = ""
            java.lang.String r0 = r3.optString(r6, r7)     // Catch: java.lang.Throwable -> La3
            r3 = 20000(0x4e20, float:2.8026E-41)
            r6 = 1
            if (r5 != r3) goto L85
            r3 = 1
            goto L86
        L85:
            r3 = 0
        L86:
            r7 = 60005(0xea65, float:8.4085E-41)
            if (r5 != r7) goto L8d
            goto L8e
        L8c:
            r3 = 0
        L8d:
            r6 = 0
        L8e:
            int r4 = r10.a()     // Catch: java.lang.Throwable -> La0
            boolean r5 = r10.f()     // Catch: java.lang.Throwable -> L9d
            if (r5 != 0) goto La7
            java.lang.String r0 = r10.b()     // Catch: java.lang.Throwable -> L9d
            goto La7
        L9d:
            r10 = r4
            r4 = r3
            goto La5
        La0:
            r4 = r3
            r10 = 0
            goto La5
        La3:
            r10 = 0
            r6 = 0
        La5:
            r3 = r4
            r4 = r10
        La7:
            com.bytedance.sdk.openadsdk.b.a.b r10 = com.bytedance.sdk.openadsdk.b.a.a.f4600b
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 - r1
            com.bytedance.sdk.openadsdk.b.a.a.a(r10, r3, r4, r7)
            com.bytedance.sdk.openadsdk.b.e r10 = new com.bytedance.sdk.openadsdk.b.e
            r10.<init>(r3, r4, r0, r6)
            return r10
        Lb7:
            com.bytedance.sdk.openadsdk.b.a.b r10 = com.bytedance.sdk.openadsdk.b.a.a.f4600b
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r1
            com.bytedance.sdk.openadsdk.b.a.a.a(r10, r4, r4, r5)
            com.bytedance.sdk.openadsdk.b.e r10 = new com.bytedance.sdk.openadsdk.b.e
            r10.<init>(r4, r4, r0, r4)
            return r10
        Lc7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.q.a(org.json.JSONObject):com.bytedance.sdk.openadsdk.b.e");
    }

    @Override // com.bytedance.sdk.openadsdk.core.p
    public com.bytedance.sdk.component.adexpress.a.c.a a() {
        com.bytedance.sdk.component.adexpress.a.c.a aVar = null;
        if (!com.bytedance.sdk.openadsdk.core.settings.k.a()) {
            return null;
        }
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - com.bytedance.sdk.openadsdk.multipro.d.d.a("tpl_fetch_model", "date", 0L);
        if (currentTimeMillis <= o.d().C() && currentTimeMillis >= 0) {
            String b2 = com.bytedance.sdk.openadsdk.multipro.d.d.b("tpl_fetch_model", "model", "");
            try {
                if (!TextUtils.isEmpty(b2)) {
                    return com.bytedance.sdk.component.adexpress.a.c.a.d(b2);
                }
            } catch (Exception unused) {
            }
        }
        com.bytedance.sdk.component.f.b.b c2 = com.bytedance.sdk.openadsdk.k.c.a().b().c();
        try {
            c2.a(com.bytedance.sdk.openadsdk.e.d.a(c2, o.d().L()));
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.l.e("NetApiImpl", e2.getMessage());
        }
        com.bytedance.sdk.component.f.b a2 = c2.a();
        if (a2 == null) {
            return null;
        }
        try {
            if (!a2.f()) {
                return null;
            }
            String d2 = a2.d();
            aVar = com.bytedance.sdk.component.adexpress.a.c.a.d(d2);
            com.bytedance.sdk.openadsdk.multipro.d.d.a("tpl_fetch_model", "date", Long.valueOf(System.currentTimeMillis() / 1000));
            com.bytedance.sdk.openadsdk.multipro.d.d.a("tpl_fetch_model", "model", d2);
            return aVar;
        } catch (Exception unused2) {
            return aVar;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p
    public void a(String str) {
        com.bytedance.sdk.component.f.b.b c2 = com.bytedance.sdk.openadsdk.k.c.a().b().c();
        c2.a(str);
        c2.a(new com.bytedance.sdk.component.f.a.a() { // from class: com.bytedance.sdk.openadsdk.core.q.8
            @Override // com.bytedance.sdk.component.f.a.a
            public void a(com.bytedance.sdk.component.f.b.c cVar, com.bytedance.sdk.component.f.b bVar) {
                com.bytedance.sdk.component.utils.l.b("client bidding success", bVar.d());
            }

            @Override // com.bytedance.sdk.component.f.a.a
            public void a(com.bytedance.sdk.component.f.b.c cVar, IOException iOException) {
                com.bytedance.sdk.component.utils.l.b("client bidding fail", iOException.toString());
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.p
    public void a(JSONObject jSONObject, String str) {
        com.bytedance.sdk.component.f.b.d b2 = com.bytedance.sdk.openadsdk.k.c.a().b().b();
        b2.a(str);
        b2.a(jSONObject);
        b2.a(new com.bytedance.sdk.component.f.a.a() { // from class: com.bytedance.sdk.openadsdk.core.q.9
            @Override // com.bytedance.sdk.component.f.a.a
            public void a(com.bytedance.sdk.component.f.b.c cVar, com.bytedance.sdk.component.f.b bVar) {
                com.bytedance.sdk.component.utils.l.b("execPVToApm success", bVar.d());
            }

            @Override // com.bytedance.sdk.component.f.a.a
            public void a(com.bytedance.sdk.component.f.b.c cVar, IOException iOException) {
                com.bytedance.sdk.component.utils.l.b("execPVToApm fail", iOException.toString());
            }
        });
    }

    public static JSONArray b(String str) {
        try {
            Set<String> b2 = com.bytedance.sdk.component.adexpress.a.b.a.b(str);
            if (b2 != null && b2.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = b2.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.adexpress.a.c.b a2 = com.bytedance.sdk.component.adexpress.a.b.a.a(it.next());
                    if (a2 != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", a2.b());
                        jSONObject.put("md5", a2.c());
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e2) {
            Log.e("NetApiImpl", "getParentTplIds: ", e2);
            return null;
        }
    }

    private byte[] d(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] bArr = new byte[0];
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    } catch (IOException e2) {
                        e = e2;
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e3) {
                com.bytedance.sdk.component.utils.l.e("NetApiImpl", e3.toString());
            }
            try {
                gZIPOutputStream.write(str.getBytes(com.ironsource.sdk.constants.b.L));
                try {
                    gZIPOutputStream.close();
                } catch (IOException e4) {
                    com.bytedance.sdk.component.utils.l.e("NetApiImpl", e4.toString());
                }
                bArr = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (IOException e5) {
                e = e5;
                gZIPOutputStream2 = gZIPOutputStream;
                com.bytedance.sdk.component.utils.l.e("NetApiImpl", e.toString());
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException e6) {
                        com.bytedance.sdk.component.utils.l.e("NetApiImpl", e6.toString());
                    }
                }
                if (byteArrayOutputStream != null) {
                    bArr = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                }
                return bArr;
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream2 = gZIPOutputStream;
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException e7) {
                        com.bytedance.sdk.component.utils.l.e("NetApiImpl", e7.toString());
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException e8) {
                        com.bytedance.sdk.component.utils.l.e("NetApiImpl", e8.toString());
                        throw th;
                    }
                }
                throw th;
            }
        } catch (IOException e9) {
            e = e9;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        return bArr;
    }
}
