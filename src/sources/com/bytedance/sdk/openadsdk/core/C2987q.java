package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.WindowManager;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1934b;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2139a;
import com.bytedance.sdk.component.adexpress.p160a.p163c.C2145a;
import com.bytedance.sdk.component.adexpress.p160a.p163c.C2146b;
import com.bytedance.sdk.component.embedapplog.PangleEncryptUtils;
import com.bytedance.sdk.component.p179d.EnumC2413t;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.component.p206f.C2483b;
import com.bytedance.sdk.component.p206f.p207a.AbstractC2482a;
import com.bytedance.sdk.component.p206f.p208b.AbstractC2486c;
import com.bytedance.sdk.component.p206f.p208b.C2485b;
import com.bytedance.sdk.component.p206f.p208b.C2487d;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2517a;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.C2753a;
import com.bytedance.sdk.openadsdk.core.InterfaceC2986p;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.core.model.C2929b;
import com.bytedance.sdk.openadsdk.core.model.C2934g;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.core.model.C2946s;
import com.bytedance.sdk.openadsdk.core.model.C2950w;
import com.bytedance.sdk.openadsdk.core.p239a.C2853a;
import com.bytedance.sdk.openadsdk.core.p243d.C2889b;
import com.bytedance.sdk.openadsdk.core.p244e.C2894c;
import com.bytedance.sdk.openadsdk.core.settings.C3000k;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3144d;
import com.bytedance.sdk.openadsdk.p221b.C2686a;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2727e;
import com.bytedance.sdk.openadsdk.p221b.p222a.C2687a;
import com.bytedance.sdk.openadsdk.p221b.p222a.C2692f;
import com.bytedance.sdk.openadsdk.p257d.C3050b;
import com.bytedance.sdk.openadsdk.p258e.C3063d;
import com.bytedance.sdk.openadsdk.p259f.C3065b;
import com.bytedance.sdk.openadsdk.p259f.C3067d;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3094c;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3163ab;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.google.common.net.HttpHeaders;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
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
/* renamed from: com.bytedance.sdk.openadsdk.core.q */
/* loaded from: classes2.dex */
public class C2987q implements InterfaceC2986p<C2686a> {

    /* renamed from: a */
    private final Context f11782a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16744a(long j2, String str, int i2, a aVar, int i3, String str2) {
    }

    C2987q(Context context) {
        this.f11782a = context;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:0|1|2|3|(11:8|9|(1:(1:14))(2:34|(1:(1:39))(2:40|(1:45)))|15|16|(1:19)|(1:24)|25|(1:28)|29|30)|46|9|(0)(0)|15|16|(1:19)|(2:22|24)|25|(1:28)|29|30|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0033  */
    @com.bytedance.JProtect
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONObject m16743a(com.bytedance.sdk.openadsdk.AdSlot r11, com.bytedance.sdk.openadsdk.core.model.C2946s r12, int r13) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.C2987q.m16743a(com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.s, int):org.json.JSONObject");
    }

    /* renamed from: a */
    private void m16759a(JSONObject jSONObject, C2946s c2946s) {
        if (c2946s == null || c2946s.f11416e == null) {
            return;
        }
        try {
            jSONObject.put("source_temai_product_ids", c2946s.f11416e);
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    private boolean m16770c(String str) {
        if (C2889b.m15623a()) {
            return true;
        }
        if (!C2889b.m15624a(str)) {
            return false;
        }
        String m15625b = C2889b.m15625b();
        if (!TextUtils.isEmpty(m15625b)) {
            C2703c.m14229a(m15625b, System.currentTimeMillis());
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p
    /* renamed from: a */
    public void mo16734a(final AdSlot adSlot, final C2946s c2946s, final int i2, InterfaceC2986p.a aVar) {
        final C2853a c2853a = new C2853a(aVar);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            C2926l.m15960b().post(new AbstractRunnableC2513h("getAd") { // from class: com.bytedance.sdk.openadsdk.core.q.1
                @Override // java.lang.Runnable
                public void run() {
                    C2987q.this.m16768b(adSlot, c2946s, i2, c2853a);
                }
            });
        } else {
            m16768b(adSlot, c2946s, i2, c2853a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JProtect
    /* renamed from: b */
    public void m16768b(final AdSlot adSlot, final C2946s c2946s, final int i2, final InterfaceC2986p.a aVar) {
        C2926l.m15964f();
        final C2929b c2929b = new C2929b();
        c2929b.m16004a(adSlot);
        if (!C3000k.m16932a()) {
            if (aVar != null) {
                aVar.mo14582a(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
                c2929b.m16003a(1000);
                C2929b.m16001a(c2929b);
                return;
            }
            return;
        }
        if (!C2985o.m16727d().mo16848P()) {
            if (aVar != null) {
                aVar.mo14582a(-16, C2897g.m15677a(-16));
                c2929b.m16003a(1001);
                C2929b.m16001a(c2929b);
                return;
            }
            return;
        }
        if (aVar == null) {
            return;
        }
        if (m16770c(adSlot.getCodeId())) {
            aVar.mo14582a(-8, C2897g.m15677a(-8));
            return;
        }
        if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
            c2929b.m16008b(2);
            c2929b.m16005a(adSlot.getBidAdm());
            if (C2528l.m13488d()) {
                C2528l.m13477b("bidding", "getAd bidAdm is valid，it will directly parse the returned advertisement: BidAdm->MD5->" + C1934b.m10683a(adSlot.getBidAdm()));
            }
            if (C2985o.m16727d().mo16853U() && C3008v.m17001a().mo17000g() == 1) {
                C3164ac.m18282a("Pangle_Debug_Mode", adSlot.getBidAdm(), this.f11782a);
            }
            try {
                JSONObject m16776b = m16776b(new JSONObject(adSlot.getBidAdm()));
                if (m16776b == null) {
                    m16749a(aVar, c2929b);
                    return;
                }
                a m16778a = a.m16778a(m16776b, adSlot, c2946s, c2929b);
                c2929b.m16006a(m16778a.f11823j);
                C2924j.m15950a(this.f11782a, m16778a.f11822i);
                if (m16778a.f11817d != 20000) {
                    aVar.mo14582a(m16778a.f11817d, m16778a.f11818e);
                    c2929b.m16003a(m16778a.f11817d);
                    C2929b.m16001a(c2929b);
                    return;
                } else {
                    if (m16778a.f11821h == null) {
                        m16749a(aVar, c2929b);
                        return;
                    }
                    if (m16778a.f11821h.m15986c() != null && m16778a.f11821h.m15986c().size() > 0) {
                        C2703c.m14243c(m16778a.f11821h.m15986c().get(0), C3164ac.m18296c(i2));
                    }
                    m16778a.f11821h.m15987c(m16776b.toString());
                    aVar.mo14583a(m16778a.f11821h, c2929b);
                    Map<String, AbstractC2944q> m15972a = C2928a.m15972a(m16778a.f11821h);
                    if (m15972a != null) {
                        C3050b.m17628a().m17636a(m15972a);
                    }
                    m16746a(m16778a.f11821h);
                    return;
                }
            } catch (Throwable th) {
                C2528l.m13483c("NetApiImpl", "get ad error: ", th);
                m16749a(aVar, c2929b);
                return;
            }
        }
        JSONObject m16743a = m16743a(adSlot, c2946s, i2);
        if (m16743a == null) {
            aVar.mo14582a(-9, C2897g.m15677a(-9));
            c2929b.m16003a(-9);
            C2929b.m16001a(c2929b);
            return;
        }
        if (C2985o.m16727d().mo16853U() && C3008v.m17001a().mo17000g() == 1) {
            C3164ac.m18282a("Pangle_Debug_Mode", m16743a.toString(), this.f11782a);
        }
        String m18277a = C3164ac.m18277a(adSlot.getBiddingTokens() != null ? "/api/ad/union/mediation/get_ads/" : "/api/ad/union/sdk/get_ads/", true);
        C2487d m13206b = C3105c.m17819a().m17824b().m13206b();
        final C3094c c3094c = new C3094c();
        try {
            String m17700a = C3063d.m17700a(m13206b, m18277a);
            m13206b.m13248a(m17700a);
            c3094c.m17778a(m17700a);
        } catch (Exception unused) {
        }
        m13206b.m13262a(m16743a.toString(), C2985o.m16727d().mo16910q());
        c3094c.m17777a(m13206b.m13265c()).m17780a();
        Map<String, String> m15649a = C2894c.m15649a(m18277a, m16743a.toString());
        if (m15649a != null && m15649a.size() > 0) {
            for (String str : m15649a.keySet()) {
                try {
                    m13206b.m13251b(str, m15649a.get(str));
                } catch (Exception e2) {
                    C2528l.m13490e("NetApiImpl", e2.getMessage());
                }
            }
        }
        try {
            m13206b.m13251b("User-Agent", C3164ac.m18295c());
        } catch (Exception unused2) {
        }
        final C3163ab m18265a = C3163ab.m18265a();
        final Map<String, Object> requestExtraMap = adSlot.getRequestExtraMap();
        boolean z = C2922h.m15900b().m15941q() && requestExtraMap != null;
        if (z) {
            requestExtraMap.put("pgad_start", m18265a);
        }
        if (adSlot.getBiddingTokens() != null) {
            m16745a(adSlot, c2946s, m13206b, requestExtraMap, z, m18265a, aVar);
        } else {
            final boolean z2 = z;
            m13206b.m13261a(new AbstractC2482a() { // from class: com.bytedance.sdk.openadsdk.core.q.2
                @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
                /* renamed from: a */
                public void mo13211a(AbstractC2486c abstractC2486c, C2483b c2483b) {
                    System.currentTimeMillis();
                    c3094c.m17782b();
                    if (z2) {
                        requestExtraMap.put("pgad_end", m18265a);
                    }
                    if (c2483b != null) {
                        if (c2483b.m13229f()) {
                            C2692f.f9468b.incrementAndGet();
                            C2692f.f9467a.incrementAndGet();
                            try {
                                C3163ab m18265a2 = C3163ab.m18265a();
                                String m13227d = c2483b.m13227d();
                                JSONObject jSONObject = new JSONObject(m13227d);
                                if (C2985o.m16727d().mo16853U() && C3008v.m17001a().mo17000g() == 1) {
                                    C3164ac.m18282a("Pangle_Debug_Mode", jSONObject.toString(), C2987q.this.f11782a);
                                }
                                c2929b.m16005a(m13227d);
                                JSONObject m16776b2 = C2987q.this.m16776b(jSONObject);
                                if (m16776b2 == null) {
                                    C2987q.this.m16749a(aVar, c2929b);
                                    C2987q.this.m16744a(c2483b.m13230g(), adSlot.getCodeId(), i2, null, -1, "mate parse_fail");
                                    C2692f.f9472f.incrementAndGet();
                                    C2692f.m14184c();
                                    c3094c.m17779a(true).m17776a(c2483b.m13221a()).m17783c(m13227d).m17784c();
                                    return;
                                }
                                a m16778a2 = a.m16778a(m16776b2, adSlot, c2946s, c2929b);
                                c2929b.m16006a(m16778a2.f11823j);
                                C2924j.m15950a(C2987q.this.f11782a, m16778a2.f11822i);
                                if (m16778a2.f11817d != 20000) {
                                    c2929b.m16003a(m16778a2.f11817d);
                                    if (!C2985o.m16727d().mo16838F() && m16778a2.f11817d == 40029) {
                                        aVar.mo14582a(-100, C2897g.m15677a(-100));
                                    } else {
                                        aVar.mo14582a(m16778a2.f11817d, m16778a2.f11818e);
                                    }
                                    C2929b.m16001a(c2929b);
                                    C2987q.this.m16744a(c2483b.m13230g(), adSlot.getCodeId(), i2, m16778a2, m16778a2.f11817d, String.valueOf(m16778a2.f11819f));
                                    C2692f.f9472f.incrementAndGet();
                                    C2692f.m14184c();
                                    c3094c.m17779a(true).m17776a(c2483b.m13221a()).m17783c(m13227d).m17784c();
                                    return;
                                }
                                if (m16778a2.f11821h == null) {
                                    C2987q.this.m16749a(aVar, c2929b);
                                    C2987q.this.m16744a(c2483b.m13230g(), adSlot.getCodeId(), i2, m16778a2, -1, "parse_fail");
                                    C2692f.f9471e.incrementAndGet();
                                    C2692f.m14184c();
                                    c3094c.m17779a(true).m17776a(c2483b.m13221a()).m17783c(m13227d).m17784c();
                                    return;
                                }
                                m16778a2.f11821h.m15987c(m16776b2.toString());
                                C3163ab m18265a3 = C3163ab.m18265a();
                                C2946s c2946s2 = c2946s;
                                if (c2946s2 != null && c2946s2.f11419h != null) {
                                    c2946s.f11419h.m16492a(m18265a, m18265a2, m16778a2.f11814a, m18265a3);
                                }
                                aVar.mo14583a(m16778a2.f11821h, c2929b);
                                C2987q.this.m16746a(m16778a2.f11821h);
                                Map<String, AbstractC2944q> m15972a2 = C2928a.m15972a(m16778a2.f11821h);
                                if (m15972a2 != null) {
                                    C3050b.m17628a().m17636a(m15972a2);
                                }
                                if (m16778a2.f11821h.m15986c() != null && !m16778a2.f11821h.m15986c().isEmpty()) {
                                    C2987q.this.m16748a(c2946s, m18265a, m18265a2, m16778a2.f11814a, m18265a3, m16778a2.f11821h.m15986c().get(0), C3164ac.m18296c(i2), m16778a2.f11821h.m15991g());
                                    C2692f.f9470d.incrementAndGet();
                                }
                                C2692f.m14184c();
                                c3094c.m17779a(true).m17776a(c2483b.m13221a()).m17783c(m13227d).m17784c();
                                return;
                            } catch (Throwable th2) {
                                C2528l.m13483c("NetApiImpl", "get ad error: ", th2);
                                C2987q.this.m16749a(aVar, c2929b);
                                C2987q.this.m16744a(c2483b.m13230g(), adSlot.getCodeId(), i2, null, -1, "parse_fail");
                                C2692f.f9471e.incrementAndGet();
                                C2692f.m14184c();
                                c3094c.m17779a(c2483b.m13229f()).m17776a(c2483b.m13221a()).m17783c(c2483b.m13227d()).m17785d(th2.getMessage()).m17784c();
                                return;
                            }
                        }
                        int m13221a = c2483b.m13221a();
                        String m13225b = c2483b.m13225b();
                        aVar.mo14582a(m13221a, m13225b);
                        c2929b.m16003a(m13221a);
                        C2929b.m16001a(c2929b);
                        C2987q.this.m16744a(c2483b.m13230g(), adSlot.getCodeId(), i2, null, m13221a, m13225b);
                        C2692f.f9474h.incrementAndGet();
                        C2692f.f9469c.incrementAndGet();
                        C2692f.f9467a.incrementAndGet();
                        C2692f.m14182a(m13221a, m13225b);
                        C2692f.m14184c();
                        c3094c.m17779a(false).m17776a(m13221a).m17785d(m13225b).m17783c(c2483b.m13227d()).m17784c();
                    }
                }

                @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
                /* renamed from: a */
                public void mo13212a(AbstractC2486c abstractC2486c, IOException iOException) {
                    c3094c.m17782b();
                    String message = iOException != null ? iOException.getMessage() : "";
                    C3163ab m18265a2 = C3163ab.m18265a();
                    if (z2) {
                        requestExtraMap.put("pgad_end", Long.valueOf(m18265a2.f13032a));
                    }
                    if (C2985o.m16727d().mo16853U() && C3008v.m17001a().mo17000g() == 1) {
                        C3164ac.m18282a("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, C2987q.this.f11782a);
                    }
                    int i3 = (iOException == null || !(iOException instanceof SocketTimeoutException)) ? IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION : IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD;
                    InterfaceC2986p.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo14582a(i3, message);
                    }
                    C2528l.m13479b("NetApiImpl", "onFailure: ", Integer.valueOf(i3));
                    c2929b.m16003a(i3);
                    C2929b.m16001a(c2929b);
                    C2987q.this.m16744a(m18265a2.m18267a(m18265a), adSlot.getCodeId(), i2, null, i3, message);
                    C2692f.f9469c.incrementAndGet();
                    C2692f.f9467a.incrementAndGet();
                    C2692f.f9473g.incrementAndGet();
                    C2692f.m14182a(i3, message);
                    C2692f.m14184c();
                    c3094c.m17785d(message).m17779a(false).m17784c();
                }
            });
        }
    }

    /* renamed from: a */
    private void m16745a(final AdSlot adSlot, final C2946s c2946s, C2487d c2487d, final Map<String, Object> map, final boolean z, final C3163ab c3163ab, final InterfaceC2986p.a aVar) {
        c2487d.m13261a(new AbstractC2482a() { // from class: com.bytedance.sdk.openadsdk.core.q.3
            @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
            /* renamed from: a */
            public void mo13211a(AbstractC2486c abstractC2486c, C2483b c2483b) {
                if (z) {
                    map.put("pgad_end", c3163ab);
                }
                if (c2483b == null || !c2483b.m13229f()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(c2483b.m13227d());
                    if (C2985o.m16727d().mo16853U() && C3008v.m17001a().mo17000g() == 1) {
                        C3164ac.m18282a("Pangle_Debug_Mode", jSONObject.toString(), C2987q.this.f11782a);
                    }
                    JSONObject m16776b = C2987q.this.m16776b(jSONObject);
                    if (m16776b == null) {
                        aVar.mo14582a(-1, C2897g.m15677a(-1));
                        return;
                    }
                    a m16777a = a.m16777a(m16776b, adSlot, c2946s);
                    if (m16777a.f11817d != 20000) {
                        if (!C2985o.m16727d().mo16838F() && m16777a.f11817d == 40029) {
                            aVar.mo14582a(-100, C2897g.m15677a(-100));
                            return;
                        } else {
                            aVar.mo14582a(m16777a.f11817d, m16777a.f11818e);
                            return;
                        }
                    }
                    if (m16777a.f11821h == null) {
                        aVar.mo14582a(-1, C2897g.m15677a(-1));
                        return;
                    }
                    m16777a.f11821h.m15987c(m16776b.toString());
                    aVar.mo14583a(m16777a.f11821h, new C2929b());
                    C2987q.this.m16746a(m16777a.f11821h);
                } catch (Throwable th) {
                    C2528l.m13483c("NetApiImpl", "get ad error: ", th);
                    aVar.mo14582a(-1, C2897g.m15677a(-1));
                }
            }

            @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
            /* renamed from: a */
            public void mo13212a(AbstractC2486c abstractC2486c, IOException iOException) {
                C3163ab m18265a = C3163ab.m18265a();
                if (z) {
                    map.put("pgad_end", Long.valueOf(m18265a.f13032a));
                }
                if (C2985o.m16727d().mo16853U() && C3008v.m17001a().mo17000g() == 1) {
                    C3164ac.m18282a("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, C2987q.this.f11782a);
                }
                aVar.mo14582a(IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, iOException != null ? iOException.getMessage() : "");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16746a(C2928a c2928a) {
        List<AbstractC2944q> m15986c = c2928a.m15986c();
        if (m15986c == null || m15986c.size() == 0) {
            return;
        }
        for (int i2 = 0; i2 < m15986c.size(); i2++) {
            AbstractC2944q abstractC2944q = m15986c.get(i2);
            if (abstractC2944q != null && abstractC2944q.mo16383j() == null) {
                m16757a("", 0, 0, abstractC2944q.mo16239N(), abstractC2944q);
                m16757a("", 0, 0, abstractC2944q.mo16240O(), abstractC2944q);
                List<C2941n> mo16242Q = abstractC2944q.mo16242Q();
                if (mo16242Q != null && mo16242Q.size() > 0) {
                    for (int i3 = 0; i3 < mo16242Q.size(); i3++) {
                        m16747a(abstractC2944q, mo16242Q.get(i3));
                    }
                }
                if (abstractC2944q.mo16236K() != null) {
                    m16757a(abstractC2944q.mo16236K().m10563j(), abstractC2944q.mo16236K().m10545c(), abstractC2944q.mo16236K().m10542b(), (C2941n) null, abstractC2944q);
                }
            }
        }
    }

    /* renamed from: a */
    private void m16757a(String str, int i2, int i3, C2941n c2941n, AbstractC2944q abstractC2944q) {
        if (!TextUtils.isEmpty(str)) {
            C3067d.m17704a(str).mo12670a(i2).mo12678b(i3).mo12682d(C3165ad.m18387d(C2985o.m16723a())).mo12680c(C3165ad.m18382c(C2985o.m16723a())).mo12675a(EnumC2414u.BITMAP).mo12669a(new C3065b(abstractC2944q, str, null), EnumC2413t.IO);
        } else {
            if (c2941n == null) {
                return;
            }
            C3067d.m17703a(c2941n).mo12675a(EnumC2414u.BITMAP).mo12669a(new C3065b(abstractC2944q, c2941n.m16133a(), null), EnumC2413t.IO);
        }
    }

    /* renamed from: a */
    private void m16747a(AbstractC2944q abstractC2944q, C2941n c2941n) {
        C2528l.m13482c("imgCache", "loadImgAndReport: ");
        if (c2941n == null) {
            return;
        }
        C3067d.m17703a(c2941n).mo12675a(EnumC2414u.BITMAP).mo12669a(new C3065b(abstractC2944q, c2941n.m16133a(), new InterfaceC2408o() { // from class: com.bytedance.sdk.openadsdk.core.q.4
            @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
            /* renamed from: a */
            public void mo12076a(InterfaceC2404k interfaceC2404k) {
                C2528l.m13482c("imgCache", "loadImgAndReport: success");
            }

            @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
            /* renamed from: a */
            public void mo12075a(int i2, String str, Throwable th) {
                C2528l.m13482c("imgCache", "loadImgAndReport: fail");
            }
        }), EnumC2413t.IO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16748a(C2946s c2946s, C3163ab c3163ab, C3163ab c3163ab2, int i2, C3163ab c3163ab3, AbstractC2944q abstractC2944q, String str, boolean z) {
        if (C2985o.m16727d().mo16855W()) {
            JSONObject jSONObject = new JSONObject();
            long j2 = 0;
            if (c2946s != null) {
                try {
                    if (c2946s.f11418g.f13032a > 0) {
                        jSONObject.put("client_start_time", c3163ab.m18267a(c2946s.f11418g));
                        j2 = c3163ab3.m18267a(c2946s.f11418g);
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            jSONObject.put("network_time", c3163ab2.m18267a(c3163ab));
            jSONObject.put("sever_time", i2);
            jSONObject.put("client_end_time", c3163ab3.m18267a(c3163ab2));
            int i3 = 1;
            if (z) {
                jSONObject.put("is_choose_ad", true);
            }
            if (str.equals("open_ad")) {
                if (!abstractC2944q.mo16351br()) {
                    i3 = 0;
                }
                jSONObject.put("is_icon_only", i3);
            }
            C2703c.m14221a(abstractC2944q, str, "load_ad_time", j2, jSONObject);
        }
    }

    /* renamed from: c */
    private boolean m16771c(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p
    @JProtect
    /* renamed from: a */
    public C2727e mo16733a(JSONObject jSONObject, String str, boolean z) {
        boolean z2;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            String str2 = null;
            if (!C3000k.m16932a()) {
                return null;
            }
            C2487d m13206b = C3105c.m17819a().m17824b().m13206b();
            m13206b.m13248a(str);
            if (z) {
                byte[] m16773d = m16773d(jSONObject.toString());
                byte[] encrypt = PangleEncryptUtils.encrypt(m16773d, m16773d.length);
                if (encrypt == null) {
                    C2528l.m13490e("NetApiImpl", "V3 encrypt failed");
                    JSONObject m13426a = C2517a.m13426a(jSONObject);
                    if (!m16771c(m13426a)) {
                        m13426a = jSONObject;
                    }
                    m16758a(m16772d(m13426a), m13206b);
                    m13206b.m13262a(m13426a.toString(), C2985o.m16727d().mo16910q());
                } else {
                    m16758a(m16765b(), m13206b);
                    m13206b.m13263a("application/octet-stream;tt-data=a", encrypt);
                }
            } else {
                JSONObject m13426a2 = C2517a.m13426a(jSONObject);
                if (!m16771c(m13426a2)) {
                    m13426a2 = jSONObject;
                }
                m16758a(m16772d(m13426a2), m13206b);
                m13206b.m13262a(m13426a2.toString(), C2985o.m16727d().mo16910q());
            }
            C3094c c3094c = new C3094c();
            c3094c.m17778a(str).m17777a(m13206b.m13265c()).m17780a();
            C2483b m13260a = m13206b.m13260a();
            boolean m16774e = (m13260a == null || !m13260a.m13229f() || TextUtils.isEmpty(m13260a.m13227d())) ? false : m16774e(new JSONObject(m13260a.m13227d()));
            String str3 = "error unknown";
            int m13221a = m13260a != null ? m13260a.m13221a() : 0;
            boolean z3 = true;
            if (m16774e || m13221a != 200) {
                if (m13260a != null && m13260a.m13225b() != null) {
                    str3 = m13260a.m13225b();
                }
                z2 = false;
            } else {
                str3 = "server say not success";
                z2 = true;
            }
            boolean z4 = m13260a == null;
            if (z4 || !m13260a.m13229f()) {
                z3 = false;
            }
            C3094c m17776a = c3094c.m17779a(z3).m17783c(z4 ? null : m13260a.m13227d()).m17776a(z4 ? C3094c.f12596b : m13221a);
            if (!z4) {
                str2 = m13260a.m13225b();
            }
            m17776a.m17785d(str2).m17784c();
            m16763a(jSONObject, z);
            C2687a.m14124a(C2687a.f9424a, m16774e, m13221a, System.currentTimeMillis() - currentTimeMillis);
            return new C2727e(m16774e, m13221a, str3, z2);
        } catch (Throwable th) {
            C2528l.m13483c("NetApiImpl", "uploadEvent error", th);
            return new C2727e(false, IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "service_busy", false);
        }
    }

    /* renamed from: a */
    private void m16758a(Map<String, String> map, C2487d c2487d) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    c2487d.m13251b(entry.getKey(), entry.getValue());
                } catch (Exception e2) {
                    C2528l.m13487d("NetApiImpl", "ADD header exceptopn", e2.getMessage());
                }
            }
        }
        try {
            c2487d.m13251b("User-Agent", C3164ac.m18295c());
        } catch (Exception e3) {
            C2528l.m13487d("NetApiImpl", "ADD header exceptopn", e3.getMessage());
        }
    }

    @JProtect
    /* renamed from: a */
    private void m16763a(JSONObject jSONObject, boolean z) {
        if (C2922h.m15900b().m15941q()) {
            try {
                jSONObject.getJSONObject("header").put("aid", "4562");
            } catch (Exception e2) {
                C2528l.m13487d("NetApiImpl", "reportETEvent error", e2.getMessage());
            }
            C2487d m13206b = C3105c.m17819a().m17824b().m13206b();
            m13206b.m13248a(C3164ac.m18331m());
            if (z) {
                byte[] m16773d = m16773d(jSONObject.toString());
                byte[] encrypt = PangleEncryptUtils.encrypt(m16773d, m16773d.length);
                if (encrypt == null) {
                    C2528l.m13490e("NetApiImpl", "V3 encrypt failed");
                    JSONObject m13426a = C2517a.m13426a(jSONObject);
                    if (m16771c(m13426a)) {
                        jSONObject = m13426a;
                    }
                    m16758a(m16772d(jSONObject), m13206b);
                    m13206b.m13262a(jSONObject.toString(), C2985o.m16727d().mo16910q());
                } else {
                    m16758a(m16765b(), m13206b);
                    m13206b.m13263a("application/octet-stream;tt-data=a", encrypt);
                }
            } else {
                JSONObject m13426a2 = C2517a.m13426a(jSONObject);
                if (m16771c(m13426a2)) {
                    jSONObject = m13426a2;
                }
                m16758a(m16772d(jSONObject), m13206b);
                m13206b.m13262a(jSONObject.toString(), C2985o.m16727d().mo16910q());
            }
            m13206b.m13261a(new AbstractC2482a() { // from class: com.bytedance.sdk.openadsdk.core.q.5
                @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
                /* renamed from: a */
                public void mo13211a(AbstractC2486c abstractC2486c, C2483b c2483b) {
                    if (c2483b == null || !c2483b.m13229f()) {
                        C2528l.m13482c("NetApiImpl", "onResponse: NetResponse is null");
                    } else {
                        C2528l.m13479b("NetApiImpl", "onResponse: ", c2483b.m13227d());
                    }
                }

                @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
                /* renamed from: a */
                public void mo13212a(AbstractC2486c abstractC2486c, IOException iOException) {
                    C2528l.m13479b("NetApiImpl", "onFailure: ", iOException.getMessage());
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p
    /* renamed from: a */
    public void mo16736a(String str, List<FilterWord> list, String str2, String str3) {
        JSONObject m16767b;
        if (C3000k.m16932a() && (m16767b = m16767b(str, list, str2, str3)) != null) {
            C2487d m13206b = C3105c.m17819a().m17824b().m13206b();
            String m18301d = C3164ac.m18301d("/api/ad/union/dislike_event/");
            String jSONObject = C2517a.m13426a(m16767b).toString();
            m13206b.m13248a(m18301d);
            m13206b.m13266c(jSONObject);
            final C3094c c3094c = new C3094c();
            c3094c.m17778a(m18301d).m17781b(jSONObject).m17780a();
            m13206b.m13261a(new AbstractC2482a() { // from class: com.bytedance.sdk.openadsdk.core.q.6
                @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
                /* renamed from: a */
                public void mo13211a(AbstractC2486c abstractC2486c, C2483b c2483b) {
                    if (c2483b != null) {
                        c3094c.m17779a(c2483b.m13229f()).m17776a(c2483b.m13221a()).m17785d(c2483b.m13225b()).m17783c(c2483b.m13227d()).m17784c();
                    } else {
                        c3094c.m17779a(false).m17776a(C3094c.f12596b).m17784c();
                    }
                }

                @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
                /* renamed from: a */
                public void mo13212a(AbstractC2486c abstractC2486c, IOException iOException) {
                    c3094c.m17779a(false).m17785d(iOException != null ? iOException.getMessage() : null).m17784c();
                }
            });
        }
    }

    @JProtect
    /* renamed from: b */
    private JSONObject m16767b(String str, List<FilterWord> list, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C7198a.h.f17597h, "dislike");
            jSONObject2.put("timestamp", System.currentTimeMillis());
            jSONObject2.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject2.put("extra", str);
            jSONObject2.put("filter_words", m16740a(list));
            if (C3004o.m16961aj().mo16852T() && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                jSONObject2.put("creative_info", C2517a.m13426a(new JSONObject(str2)).toString());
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

    /* renamed from: a */
    private JSONArray m16740a(List<FilterWord> list) {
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

    /* renamed from: d */
    private Map<String, String> m16772d(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/json; charset=utf-8");
        if (m16771c(jSONObject)) {
            hashMap.put(HttpHeaders.CONTENT_ENCODING, "union_sdk_encode");
        }
        return hashMap;
    }

    /* renamed from: b */
    private Map<String, String> m16765b() {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/octet-stream;tt-data=a");
        return hashMap;
    }

    /* renamed from: e */
    private boolean m16774e(JSONObject jSONObject) {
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
    /* renamed from: a */
    public void m16749a(InterfaceC2986p.a aVar, C2929b c2929b) {
        aVar.mo14582a(-1, C2897g.m15677a(-1));
        c2929b.m16003a(-1);
        C2929b.m16001a(c2929b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16750a(InterfaceC2986p.b bVar) {
        bVar.mo13902a(-1, C2897g.m15677a(-1));
    }

    @JProtect
    /* renamed from: c */
    private JSONObject m16769c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", C2922h.m15900b().m15923d());
            jSONObject.put("name", C2922h.m15900b().m15927e());
            m16775f(jSONObject);
            Context m16723a = C2985o.m16723a();
            String str = "";
            if (m16723a != null) {
                try {
                    str = m16723a.getPackageResourcePath();
                } catch (Throwable th) {
                    C2528l.m13490e("NetApiImpl", "failed to get the application installation package path. error: " + th.getMessage());
                }
            }
            jSONObject.put("package_install_path", str);
            jSONObject.put("is_paid_app", C2922h.m15900b().m15934j());
            jSONObject.put("apk_sign", C2753a.m14506g());
            jSONObject.put("app_running_time", (System.currentTimeMillis() - C2926l.m15957a()) / 1000);
            jSONObject.put("fmwname", DeviceUtils.m18216h(this.f11782a));
            int i2 = 0;
            jSONObject.put("is_init", C2926l.m15963e() ? 1 : 0);
            if (m16723a != null) {
                int rotation = ((WindowManager) m16723a.getSystemService("window")).getDefaultDisplay().getRotation();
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

    /* renamed from: a */
    public static JSONObject m16741a(AdSlot adSlot) {
        C2988r c2988r;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("personalized_ad", C2985o.m16727d().mo16849Q());
            jSONObject.put("lmt", DeviceUtils.m18199b());
            jSONObject.put("coppa", C2922h.m15900b().m15933i());
            jSONObject.put("gdpr", C2922h.m15900b().m15932h());
            jSONObject.put("is_gdpr_user", C2985o.m16727d().mo16846N());
            jSONObject.put("ccpa", C2922h.m15900b().m15944t());
            if (adSlot != null && C2988r.f11827a.containsKey(Integer.valueOf(adSlot.getCodeId())) && (c2988r = C2988r.f11827a.get(Integer.valueOf(adSlot.getCodeId()))) != null) {
                jSONObject.put("lastadomain", c2988r.m16787b());
                jSONObject.put("lastbundle", c2988r.m16789c());
                jSONObject.put("lastclick", c2988r.m16790d());
                jSONObject.put("lastskip", c2988r.m16791e());
            }
            m16762a(jSONObject, "keywords", C2922h.m15900b().m15935k());
            m16762a(jSONObject, "data", m16764b(adSlot));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: b */
    private static String m16764b(AdSlot adSlot) {
        String m15936l = C2922h.m15900b().m15936l();
        if (adSlot == null) {
            return TextUtils.isEmpty(m15936l) ? "" : m15936l;
        }
        String userData = adSlot.getUserData();
        if (TextUtils.isEmpty(m15936l)) {
            return userData;
        }
        if (TextUtils.isEmpty(userData)) {
            return m15936l;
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
                JSONArray jSONArray2 = new JSONArray(m15936l);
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
            return m15936l;
        }
    }

    /* renamed from: a */
    private static void m16762a(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    @JProtect
    /* renamed from: f */
    private void m16775f(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", C3164ac.m18304e());
            jSONObject.put("version_code", C3164ac.m18308f());
            jSONObject.put("version", C3164ac.m18312g());
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private JSONObject m16742a(AdSlot adSlot, int i2, C2946s c2946s) {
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
            if (c2946s != null) {
                jSONObject.put("render_method", c2946s.f11417f);
                if (c2946s.f11417f == 1) {
                    m16761a(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                } else if (c2946s.f11417f == 2) {
                    m16760a(jSONObject, "accepted_size", adSlot.getExpressViewAcceptedWidth(), adSlot.getExpressViewAcceptedHeight());
                }
            } else {
                jSONObject.put("render_method", 1);
                m16761a(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
            }
            jSONObject.put("ptpl_ids", m16766b(adSlot.getCodeId()));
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
            if (c2946s != null && c2946s.f11416e != null) {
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

    /* renamed from: a */
    private void m16761a(JSONObject jSONObject, String str, int i2, int i3) {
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

    /* renamed from: a */
    private void m16760a(JSONObject jSONObject, String str, float f2, float f3) {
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
    /* renamed from: com.bytedance.sdk.openadsdk.core.q$a */
    public static class a {

        /* renamed from: a */
        final int f11814a;

        /* renamed from: b */
        final long f11815b;

        /* renamed from: c */
        final long f11816c;

        /* renamed from: d */
        final int f11817d;

        /* renamed from: e */
        final String f11818e;

        /* renamed from: f */
        final int f11819f;

        /* renamed from: g */
        final String f11820g;

        /* renamed from: h */
        public final C2928a f11821h;

        /* renamed from: i */
        final String f11822i;

        /* renamed from: j */
        final ArrayList<Integer> f11823j;

        private a(String str, int i2, int i3, String str2, int i4, String str3, C2928a c2928a, long j2, long j3, ArrayList<Integer> arrayList) {
            this.f11814a = i2;
            this.f11817d = i3;
            this.f11818e = str2;
            this.f11820g = str3;
            this.f11821h = c2928a;
            this.f11822i = str;
            this.f11819f = i4;
            this.f11815b = j2;
            this.f11816c = j3;
            this.f11823j = arrayList;
        }

        /* renamed from: a */
        public static a m16778a(JSONObject jSONObject, AdSlot adSlot, C2946s c2946s, C2929b c2929b) {
            String optString = jSONObject.optString("did");
            int optInt = jSONObject.optInt("processing_time_ms");
            long optLong = jSONObject.optLong("s_receive_ts");
            long optLong2 = jSONObject.optLong("s_send_ts");
            int optInt2 = jSONObject.optInt("status_code");
            String optString2 = jSONObject.optString(CampaignEx.JSON_KEY_DESC);
            String optString3 = jSONObject.optString("request_id");
            int optInt3 = jSONObject.optInt("reason");
            Pair<C2928a, ArrayList<Integer>> m15445a = C2855b.m15445a(jSONObject, adSlot, c2946s, c2929b);
            if (m15445a != null && m15445a.first != null) {
                ((C2928a) m15445a.first).m15976a(jSONObject.optLong("request_after"));
            }
            if (m15445a == null) {
                return new a(optString, optInt, optInt2, optString2, optInt3, optString3, null, optLong, optLong2, null);
            }
            return new a(optString, optInt, optInt2, optString2, optInt3, optString3, (C2928a) m15445a.first, optLong, optLong2, (ArrayList) m15445a.second);
        }

        /* renamed from: a */
        public static a m16777a(JSONObject jSONObject, AdSlot adSlot, C2946s c2946s) {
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
                C2928a c2928a = new C2928a();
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
                            C2934g c2934g = new C2934g();
                            c2934g.m16035a(optString4);
                            c2934g.m16037b(optString5);
                            c2934g.m16039c(optString6);
                            c2934g.m16041d(optString7);
                            c2934g.m16042e(optString8);
                            c2934g.m16043f(optString9);
                            if (optJSONArray4 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (int i4 = 0; i4 < optJSONArray4.length(); i4++) {
                                    arrayList.add(optJSONArray4.optString(i4));
                                }
                                c2934g.m16040c(arrayList);
                            }
                            if (optJSONArray2 != null) {
                                ArrayList arrayList2 = new ArrayList();
                                for (int i5 = 0; i5 < optJSONArray2.length(); i5++) {
                                    arrayList2.add(optJSONArray2.optString(i5));
                                }
                                c2934g.m16036a(arrayList2);
                            }
                            if (optJSONArray3 != null) {
                                ArrayList arrayList3 = new ArrayList();
                                for (int i6 = 0; i6 < optJSONArray3.length(); i6++) {
                                    arrayList3.add(optJSONArray3.optString(i6));
                                }
                                c2934g.m16038b(arrayList3);
                            }
                            c2928a.m15978a(c2934g);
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
                return new a(optString, optInt, optInt2, optString2, optInt3, optString3, c2928a, optLong, optLong2, null);
            }
            return new a(optString, optInt, optInt2, optString2, optInt3, optString3, null, optLong, optLong2, null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p
    /* renamed from: a */
    public void mo16737a(JSONObject jSONObject, final InterfaceC2986p.b bVar) {
        if (!C3000k.m16932a()) {
            if (bVar != null) {
                bVar.mo13902a(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
            }
        } else {
            if (jSONObject == null || bVar == null) {
                return;
            }
            JSONObject m13426a = C2517a.m13426a(jSONObject);
            final C3094c c3094c = new C3094c();
            C2487d m13206b = C3105c.m17819a().m17824b().m13206b();
            try {
                String m17700a = C3063d.m17700a(m13206b, C3164ac.m18301d("/api/ad/union/sdk/reward_video/reward/"));
                m13206b.m13248a(m17700a);
                c3094c.m17778a(m17700a);
            } catch (Exception e2) {
                C2528l.m13490e("NetApiImpl", e2.getMessage());
            }
            m13206b.m13266c(m13426a.toString());
            c3094c.m17777a(m13206b.m13265c()).m17780a();
            m13206b.m13261a(new AbstractC2482a() { // from class: com.bytedance.sdk.openadsdk.core.q.7
                @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
                /* renamed from: a */
                public void mo13211a(AbstractC2486c abstractC2486c, C2483b c2483b) {
                    if (c2483b != null) {
                        if (c2483b.m13229f() && !TextUtils.isEmpty(c2483b.m13227d())) {
                            c3094c.m17779a(true).m17776a(c2483b.m13221a()).m17783c(c2483b.m13227d()).m17784c();
                            try {
                                JSONObject jSONObject2 = new JSONObject(c2483b.m13227d());
                                String m13429c = jSONObject2.optInt("cypher", -1) == 3 ? C2517a.m13429c(jSONObject2.optString("message")) : null;
                                if (!TextUtils.isEmpty(m13429c)) {
                                    try {
                                        jSONObject2 = new JSONObject(m13429c);
                                    } catch (Throwable unused) {
                                    }
                                }
                                b m16779a = b.m16779a(jSONObject2);
                                if (m16779a.f11824a != 20000) {
                                    bVar.mo13902a(m16779a.f11824a, C2897g.m15677a(m16779a.f11824a));
                                    return;
                                } else if (m16779a.f11826c == null) {
                                    C2987q.this.m16750a(bVar);
                                    return;
                                } else {
                                    bVar.mo13903a(m16779a);
                                    return;
                                }
                            } catch (JSONException e3) {
                                C2528l.m13490e("NetApiImpl", e3.getMessage());
                                C2987q.this.m16750a(bVar);
                                return;
                            }
                        }
                        c3094c.m17779a(c2483b.m13229f()).m17783c(c2483b.m13227d()).m17776a(c2483b.m13221a()).m17785d(c2483b.m13225b()).m17784c();
                        String m15677a = C2897g.m15677a(-2);
                        int m13221a = c2483b.m13221a();
                        if (!c2483b.m13229f() && !TextUtils.isEmpty(c2483b.m13225b())) {
                            m15677a = c2483b.m13225b();
                        }
                        bVar.mo13902a(m13221a, m15677a);
                        return;
                    }
                    c3094c.m17779a(false).m17776a(C3094c.f12596b).m17784c();
                    C2987q.this.m16750a(bVar);
                }

                @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
                /* renamed from: a */
                public void mo13212a(AbstractC2486c abstractC2486c, IOException iOException) {
                    String message = iOException != null ? iOException.getMessage() : "";
                    c3094c.m17779a(false).m17785d(message).m17784c();
                    bVar.mo13902a(-2, message);
                }
            });
        }
    }

    /* compiled from: NetApiImpl.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.q$b */
    public static class b {

        /* renamed from: a */
        public final int f11824a;

        /* renamed from: b */
        public final boolean f11825b;

        /* renamed from: c */
        public final C2950w f11826c;

        private b(int i2, boolean z, C2950w c2950w) {
            this.f11824a = i2;
            this.f11825b = z;
            this.f11826c = c2950w;
        }

        /* renamed from: a */
        public static b m16779a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int optInt = jSONObject.optInt("code");
            boolean optBoolean = jSONObject.optBoolean("verify");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            C2950w c2950w = new C2950w();
            if (optJSONObject != null) {
                try {
                    c2950w.m16502a(optJSONObject.optInt("reason"));
                    c2950w.m16505b(optJSONObject.optInt("corp_type"));
                    c2950w.m16506c(optJSONObject.optInt(CampaignEx.JSON_KEY_REWARD_AMOUNT));
                    c2950w.m16503a(optJSONObject.optString(CampaignEx.JSON_KEY_REWARD_NAME));
                } catch (Throwable th) {
                    C2528l.m13490e("NetApiImpl", th.getMessage());
                }
            }
            return new b(optInt, optBoolean, c2950w);
        }
    }

    /* renamed from: b */
    public JSONObject m16776b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            int optInt = jSONObject.optInt("cypher", -1);
            String optString = jSONObject.optString("message");
            String optString2 = jSONObject.optString("auction_price", "");
            if (optInt == 3) {
                optString = C2517a.m13429c(optString);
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
    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.openadsdk.p221b.C2727e mo16732a(org.json.JSONObject r10) {
        /*
            r9 = this;
            java.lang.String r0 = "error unknown"
            long r1 = java.lang.System.currentTimeMillis()
            boolean r3 = com.bytedance.sdk.openadsdk.core.settings.C3000k.m16932a()
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            if (r10 == 0) goto Lc7
            int r3 = r10.length()
            if (r3 > 0) goto L18
            goto Lc7
        L18:
            org.json.JSONObject r10 = com.bytedance.sdk.component.utils.C2517a.m13426a(r10)
            com.bytedance.sdk.openadsdk.k.c r3 = com.bytedance.sdk.openadsdk.p268k.C3105c.m17819a()
            com.bytedance.sdk.component.f.a r3 = r3.m17824b()
            com.bytedance.sdk.component.f.b.d r3 = r3.m13206b()
            r4 = 0
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> Lb7
            com.bytedance.sdk.openadsdk.core.settings.e r5 = com.bytedance.sdk.openadsdk.core.C2985o.m16727d()     // Catch: java.lang.Throwable -> Lb7
            boolean r5 = r5.mo16910q()     // Catch: java.lang.Throwable -> Lb7
            r3.m13262a(r10, r5)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r10 = "/api/ad/union/sdk/stats/batch/"
            java.lang.String r10 = com.bytedance.sdk.openadsdk.utils.C3164ac.m18301d(r10)     // Catch: java.lang.Throwable -> Lb7
            r3.m13248a(r10)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r10 = "User-Agent"
            java.lang.String r5 = com.bytedance.sdk.openadsdk.utils.C3164ac.m18295c()     // Catch: java.lang.Throwable -> Lb7
            r3.m13251b(r10, r5)     // Catch: java.lang.Throwable -> Lb7
            com.bytedance.sdk.component.f.b r10 = r3.m13260a()
            if (r10 != 0) goto L56
            com.bytedance.sdk.openadsdk.b.e r10 = new com.bytedance.sdk.openadsdk.b.e     // Catch: java.lang.Throwable -> La3
            r10.<init>(r4, r4, r0, r4)     // Catch: java.lang.Throwable -> La3
            return r10
        L56:
            boolean r3 = r10.m13229f()     // Catch: java.lang.Throwable -> La3
            if (r3 == 0) goto L8c
            java.lang.String r3 = r10.m13227d()     // Catch: java.lang.Throwable -> La3
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> La3
            if (r3 != 0) goto L8c
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> La3
            java.lang.String r5 = r10.m13227d()     // Catch: java.lang.Throwable -> La3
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
            int r4 = r10.m13221a()     // Catch: java.lang.Throwable -> La0
            boolean r5 = r10.m13229f()     // Catch: java.lang.Throwable -> L9d
            if (r5 != 0) goto La7
            java.lang.String r0 = r10.m13225b()     // Catch: java.lang.Throwable -> L9d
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
            com.bytedance.sdk.openadsdk.b.a.b r10 = com.bytedance.sdk.openadsdk.p221b.p222a.C2687a.f9425b
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 - r1
            com.bytedance.sdk.openadsdk.p221b.p222a.C2687a.m14124a(r10, r3, r4, r7)
            com.bytedance.sdk.openadsdk.b.e r10 = new com.bytedance.sdk.openadsdk.b.e
            r10.<init>(r3, r4, r0, r6)
            return r10
        Lb7:
            com.bytedance.sdk.openadsdk.b.a.b r10 = com.bytedance.sdk.openadsdk.p221b.p222a.C2687a.f9425b
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r1
            com.bytedance.sdk.openadsdk.p221b.p222a.C2687a.m14124a(r10, r4, r4, r5)
            com.bytedance.sdk.openadsdk.b.e r10 = new com.bytedance.sdk.openadsdk.b.e
            r10.<init>(r4, r4, r0, r4)
            return r10
        Lc7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.C2987q.mo16732a(org.json.JSONObject):com.bytedance.sdk.openadsdk.b.e");
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p
    /* renamed from: a */
    public C2145a mo16731a() {
        C2145a c2145a = null;
        if (!C3000k.m16932a()) {
            return null;
        }
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - C3144d.m18132a("tpl_fetch_model", "date", 0L);
        if (currentTimeMillis <= C2985o.m16727d().mo16835C() && currentTimeMillis >= 0) {
            String m18143b = C3144d.m18143b("tpl_fetch_model", "model", "");
            try {
                if (!TextUtils.isEmpty(m18143b)) {
                    return C2145a.m11300d(m18143b);
                }
            } catch (Exception unused) {
            }
        }
        C2485b m13207c = C3105c.m17819a().m17824b().m13207c();
        try {
            m13207c.m13248a(C3063d.m17700a(m13207c, C2985o.m16727d().mo16844L()));
        } catch (Exception e2) {
            C2528l.m13490e("NetApiImpl", e2.getMessage());
        }
        C2483b m13243a = m13207c.m13243a();
        if (m13243a == null) {
            return null;
        }
        try {
            if (!m13243a.m13229f()) {
                return null;
            }
            String m13227d = m13243a.m13227d();
            c2145a = C2145a.m11300d(m13227d);
            C3144d.m18137a("tpl_fetch_model", "date", Long.valueOf(System.currentTimeMillis() / 1000));
            C3144d.m18139a("tpl_fetch_model", "model", m13227d);
            return c2145a;
        } catch (Exception unused2) {
            return c2145a;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p
    /* renamed from: a */
    public void mo16735a(String str) {
        C2485b m13207c = C3105c.m17819a().m17824b().m13207c();
        m13207c.m13248a(str);
        m13207c.m13244a(new AbstractC2482a() { // from class: com.bytedance.sdk.openadsdk.core.q.8
            @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
            /* renamed from: a */
            public void mo13211a(AbstractC2486c abstractC2486c, C2483b c2483b) {
                C2528l.m13477b("client bidding success", c2483b.m13227d());
            }

            @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
            /* renamed from: a */
            public void mo13212a(AbstractC2486c abstractC2486c, IOException iOException) {
                C2528l.m13477b("client bidding fail", iOException.toString());
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p
    /* renamed from: a */
    public void mo16738a(JSONObject jSONObject, String str) {
        C2487d m13206b = C3105c.m17819a().m17824b().m13206b();
        m13206b.m13248a(str);
        m13206b.m13264a(jSONObject);
        m13206b.m13261a(new AbstractC2482a() { // from class: com.bytedance.sdk.openadsdk.core.q.9
            @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
            /* renamed from: a */
            public void mo13211a(AbstractC2486c abstractC2486c, C2483b c2483b) {
                C2528l.m13477b("execPVToApm success", c2483b.m13227d());
            }

            @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
            /* renamed from: a */
            public void mo13212a(AbstractC2486c abstractC2486c, IOException iOException) {
                C2528l.m13477b("execPVToApm fail", iOException.toString());
            }
        });
    }

    /* renamed from: b */
    public static JSONArray m16766b(String str) {
        try {
            Set<String> m11238b = C2139a.m11238b(str);
            if (m11238b != null && m11238b.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = m11238b.iterator();
                while (it.hasNext()) {
                    C2146b m11233a = C2139a.m11233a(it.next());
                    if (m11233a != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", m11233a.m11330b());
                        jSONObject.put("md5", m11233a.m11332c());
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

    /* renamed from: d */
    private byte[] m16773d(String str) {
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
                C2528l.m13490e("NetApiImpl", e3.toString());
            }
            try {
                gZIPOutputStream.write(str.getBytes(C7199b.f17716L));
                try {
                    gZIPOutputStream.close();
                } catch (IOException e4) {
                    C2528l.m13490e("NetApiImpl", e4.toString());
                }
                bArr = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (IOException e5) {
                e = e5;
                gZIPOutputStream2 = gZIPOutputStream;
                C2528l.m13490e("NetApiImpl", e.toString());
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException e6) {
                        C2528l.m13490e("NetApiImpl", e6.toString());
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
                        C2528l.m13490e("NetApiImpl", e7.toString());
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException e8) {
                        C2528l.m13490e("NetApiImpl", e8.toString());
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
