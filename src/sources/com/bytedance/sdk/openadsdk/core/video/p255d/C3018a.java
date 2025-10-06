package com.bytedance.sdk.openadsdk.core.video.p255d;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p125e.InterfaceC1931a;
import com.bykv.p106vk.openvk.component.video.p107a.p108a.p110b.C1878a;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p117f.C1905a;
import com.bytedance.sdk.component.p173b.p174a.C2336g;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p221b.p225d.p226a.C2711a;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2712a;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2720i;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2721j;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2722k;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2723l;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import org.json.JSONObject;

/* compiled from: VideoPreloadFactory.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.video.d.a */
/* loaded from: classes2.dex */
public class C3018a {

    /* renamed from: a */
    public static final InterfaceC1931a f12058a = new C1878a();

    /* renamed from: a */
    public static void m17178a(final C1927c c1927c, final InterfaceC1931a.a aVar) {
        AbstractC2944q abstractC2944q;
        AdSlot adSlot;
        if ((c1927c.m10587c() > 0 || c1927c.m10602j()) && c1927c.m10607o() != -2) {
            if (c1927c.m10607o() != 1) {
                c1927c.m10590d(6000);
                c1927c.m10595e(6000);
                c1927c.m10597f(6000);
                boolean z = c1927c.m10594e("material_meta") != null && (c1927c.m10594e("material_meta") instanceof AbstractC2944q);
                boolean z2 = c1927c.m10594e("ad_slot") != null && (c1927c.m10594e("ad_slot") instanceof AdSlot);
                if (z && z2) {
                    abstractC2944q = (AbstractC2944q) c1927c.m10594e("material_meta");
                    AdSlot adSlot2 = (AdSlot) c1927c.m10594e("ad_slot");
                    m17184b(c1927c, abstractC2944q, adSlot2);
                    adSlot = adSlot2;
                } else {
                    abstractC2944q = null;
                    adSlot = null;
                }
                final long elapsedRealtime = SystemClock.elapsedRealtime();
                final AbstractC2944q abstractC2944q2 = abstractC2944q;
                final AdSlot adSlot3 = adSlot;
                InterfaceC1931a.a aVar2 = new InterfaceC1931a.a() { // from class: com.bytedance.sdk.openadsdk.core.video.d.a.1
                    @Override // com.bykv.p106vk.openvk.component.video.api.p125e.InterfaceC1931a.a
                    /* renamed from: a */
                    public void mo10679a(C1927c c1927c2, int i2) {
                        InterfaceC1931a.a aVar3 = InterfaceC1931a.a.this;
                        if (aVar3 != null) {
                            aVar3.mo10679a(c1927c2, i2);
                        }
                        if (abstractC2944q2 == null || adSlot3 == null) {
                            return;
                        }
                        C3018a.m17185b(c1927c, abstractC2944q2, adSlot3, SystemClock.elapsedRealtime() - elapsedRealtime);
                    }

                    @Override // com.bykv.p106vk.openvk.component.video.api.p125e.InterfaceC1931a.a
                    /* renamed from: a */
                    public void mo10680a(C1927c c1927c2, int i2, String str) {
                        InterfaceC1931a.a aVar3 = InterfaceC1931a.a.this;
                        if (aVar3 != null) {
                            aVar3.mo10680a(c1927c2, i2, str);
                        }
                        if (abstractC2944q2 == null || adSlot3 == null) {
                            return;
                        }
                        C3018a.m17186b(c1927c, abstractC2944q2, adSlot3, SystemClock.elapsedRealtime() - elapsedRealtime, i2, str);
                    }

                    @Override // com.bykv.p106vk.openvk.component.video.api.p125e.InterfaceC1931a.a
                    /* renamed from: b */
                    public void mo10681b(C1927c c1927c2, int i2) {
                        AdSlot adSlot4;
                        InterfaceC1931a.a aVar3 = InterfaceC1931a.a.this;
                        if (aVar3 != null) {
                            aVar3.mo10679a(c1927c2, i2);
                        }
                        AbstractC2944q abstractC2944q3 = abstractC2944q2;
                        if (abstractC2944q3 != null && (adSlot4 = adSlot3) != null) {
                            C3018a.m17187c(c1927c, abstractC2944q3, adSlot4);
                        }
                        C2528l.m13479b("VideoPreloadUtils", "cancel: ", c1927c.m10606n());
                    }
                };
                if (!m17183a(c1927c.m10605m())) {
                    if (aVar != null) {
                        aVar.mo10680a(c1927c, TTAdConstant.DEEPLINK_FALLBACK_CODE, "unexpected url: " + c1927c.m10605m());
                    }
                    m17186b(c1927c, abstractC2944q, adSlot, SystemClock.elapsedRealtime() - elapsedRealtime, -1, "video url is invalid");
                    return;
                }
                if (Build.VERSION.SDK_INT >= 23) {
                    try {
                        f12058a.mo10148a(C2985o.m16723a(), c1927c, aVar2);
                        return;
                    } catch (Exception e2) {
                        C2528l.m13486d("VideoPreloadUtils", e2.getMessage());
                        return;
                    }
                }
                C1905a.m10301a().m10303a(c1927c);
                return;
            }
        }
        if (aVar != null) {
            aVar.mo10679a(c1927c, 100);
        }
    }

    /* renamed from: a */
    private static boolean m17182a(C1927c c1927c) {
        return Build.VERSION.SDK_INT >= 23 || c1927c.m10607o() != 0;
    }

    /* renamed from: b */
    private static void m17184b(C1927c c1927c, AbstractC2944q abstractC2944q, AdSlot adSlot) {
        if (m17182a(c1927c)) {
            C2711a.m14287a((C2712a<C2722k>) new C2712a(abstractC2944q, C3164ac.m18296c(adSlot.getDurationSlotType()), C2711a.m14283a(abstractC2944q, (String) null, -1, c1927c), new C2722k(c1927c.m10605m(), c1927c.m10602j() ? c1927c.m10601i() : c1927c.m10587c())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m17186b(C1927c c1927c, AbstractC2944q abstractC2944q, AdSlot adSlot, long j2, int i2, String str) {
        if (m17182a(c1927c)) {
            String m18296c = C3164ac.m18296c(adSlot.getDurationSlotType());
            JSONObject m14283a = C2711a.m14283a(abstractC2944q, (String) null, -1, c1927c);
            C2721j c2721j = new C2721j();
            c2721j.m14332a(c1927c.m10605m());
            c2721j.m14331a(c1927c.m10587c());
            c2721j.m14333b(j2);
            c2721j.m14330a(i2);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            c2721j.m14334b(str);
            c2721j.m14335c("");
            C2711a.m14300c((C2712a<C2721j>) new C2712a(abstractC2944q, m18296c, m14283a, c2721j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m17185b(C1927c c1927c, AbstractC2944q abstractC2944q, AdSlot adSlot, long j2) {
        if (m17182a(c1927c)) {
            String m18296c = C3164ac.m18296c(adSlot.getDurationSlotType());
            JSONObject m14283a = C2711a.m14283a(abstractC2944q, (String) null, -1, c1927c);
            C2723l c2723l = new C2723l();
            c2723l.m14337a(c1927c.m10605m());
            c2723l.m14336a(c1927c.m10587c());
            c2723l.m14338b(j2);
            if (c1927c.m10611s() == 1) {
                c2723l.m14339c(1L);
            } else {
                c2723l.m14339c(0L);
            }
            C2711a.m14297b((C2712a<C2723l>) new C2712a(abstractC2944q, m18296c, m14283a, c2723l));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m17187c(C1927c c1927c, AbstractC2944q abstractC2944q, AdSlot adSlot) {
        if (m17182a(c1927c)) {
            C2711a.m14303d((C2712a<C2720i>) new C2712a(abstractC2944q, C3164ac.m18296c(adSlot.getDurationSlotType()), C2711a.m14283a(abstractC2944q, (String) null, -1, c1927c), new C2720i(c1927c.m10605m(), c1927c.m10587c())));
        }
    }

    /* renamed from: a */
    public static boolean m17183a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            str = "http:" + str.substring(3);
        } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
            str = "https:" + str.substring(4);
        }
        return C2336g.m12404c(str) != null;
    }
}
