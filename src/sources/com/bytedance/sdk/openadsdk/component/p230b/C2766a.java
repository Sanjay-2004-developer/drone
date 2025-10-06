package com.bytedance.sdk.openadsdk.component.p230b;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.apiImpl.feed.C2677b;
import com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.C2682a;
import com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.C2683b;
import com.bytedance.sdk.openadsdk.common.InterfaceC2754b;
import com.bytedance.sdk.openadsdk.core.C2897g;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.InterfaceC2986p;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.core.model.C2929b;
import com.bytedance.sdk.openadsdk.core.model.C2946s;
import com.bytedance.sdk.openadsdk.core.video.p252a.C3010b;
import com.bytedance.sdk.openadsdk.core.video.p255d.C3018a;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.utils.C3163ab;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: FeedAdManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.b.a */
/* loaded from: classes2.dex */
public class C2766a {

    /* renamed from: a */
    private static volatile C2766a f9925a;

    /* renamed from: b */
    private final InterfaceC2986p f9926b = C2985o.m16726c();

    /* renamed from: a */
    public static C2766a m14579a() {
        if (f9925a == null) {
            synchronized (C2766a.class) {
                if (f9925a == null) {
                    f9925a = new C2766a();
                }
            }
        }
        return f9925a;
    }

    private C2766a() {
    }

    /* renamed from: a */
    public void m14580a(final Context context, final AdSlot adSlot, final InterfaceC2754b interfaceC2754b) {
        final C3163ab m18265a = C3163ab.m18265a();
        this.f9926b.mo16734a(adSlot, new C2946s(), 5, new InterfaceC2986p.a() { // from class: com.bytedance.sdk.openadsdk.component.b.a.1
            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p.a
            /* renamed from: a */
            public void mo14582a(int i2, String str) {
                interfaceC2754b.onError(i2, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p.a
            /* renamed from: a */
            public void mo14583a(C2928a c2928a, C2929b c2929b) {
                if (c2928a.m15986c() != null && !c2928a.m15986c().isEmpty()) {
                    List<AbstractC2944q> m15986c = c2928a.m15986c();
                    ArrayList arrayList = new ArrayList(m15986c.size());
                    Iterator<AbstractC2944q> it = m15986c.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        AbstractC2944q next = it.next();
                        if (AbstractC2944q.m16212c(next) || (next != null && next.mo16313am())) {
                            PAGNativeAd m14581a = m14581a(context, next, adSlot);
                            if (interfaceC2754b instanceof PAGNativeAdLoadListener) {
                                arrayList.add(m14581a);
                            }
                        }
                        if (AbstractC2944q.m16212c(next) && next.mo16236K() != null && next.mo16236K().m10565k() != null) {
                            if (C2985o.m16727d().mo16886e(String.valueOf(next.mo16300aZ())) && C2985o.m16727d().mo16856X()) {
                                if (next.mo16236K() != null) {
                                    next.mo16236K().m10555f(1);
                                }
                                if (next.mo16288aN() != null) {
                                    next.mo16288aN().m10555f(1);
                                }
                                C3010b m16205a = AbstractC2944q.m16205a(CacheDirFactory.getICacheDir(next.mo16285aK()).mo10124c(), next);
                                m16205a.m10582a("material_meta", next);
                                m16205a.m10582a("ad_slot", adSlot);
                                C3018a.m17178a(m16205a, null);
                            }
                        }
                    }
                    if ((interfaceC2754b instanceof PAGNativeAdLoadListener) && !arrayList.isEmpty()) {
                        AdSlot adSlot2 = adSlot;
                        if (adSlot2 != null) {
                            if (!TextUtils.isEmpty(adSlot2.getBidAdm())) {
                                C2703c.m14244c(m15986c.get(0), "embeded_ad", m18265a.m18268c());
                            } else {
                                C2703c.m14238b(m15986c.get(0), C3164ac.m18296c(adSlot.getDurationSlotType()), m18265a);
                            }
                        } else {
                            C2703c.m14238b(m15986c.get(0), C3164ac.m18296c(5), m18265a);
                        }
                        InterfaceC2754b interfaceC2754b2 = interfaceC2754b;
                        if (interfaceC2754b2 instanceof PAGNativeAdLoadListener) {
                            ((PAGNativeAdLoadListener) interfaceC2754b2).onAdLoaded(arrayList.get(0));
                        }
                        if (c2929b.m16011e() == null || c2929b.m16011e().isEmpty()) {
                            return;
                        }
                        C2929b.m16001a(c2929b);
                        return;
                    }
                    interfaceC2754b.onError(-4, C2897g.m15677a(-4));
                    c2929b.m16003a(-4);
                    C2929b.m16001a(c2929b);
                    return;
                }
                interfaceC2754b.onError(-3, C2897g.m15677a(-3));
                c2929b.m16003a(-3);
                C2929b.m16001a(c2929b);
            }

            /* renamed from: a */
            private PAGNativeAd m14581a(Context context2, AbstractC2944q abstractC2944q, AdSlot adSlot2) {
                if (abstractC2944q.mo16416u() == 2) {
                    if (abstractC2944q.mo16236K() != null) {
                        return new C2682a(context2, abstractC2944q, adSlot2);
                    }
                    return new C2683b(context2, abstractC2944q, adSlot2);
                }
                return new C2677b(context2, abstractC2944q, 5, adSlot2);
            }
        });
    }
}
