package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2951n;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.bannerexpress.C2880a;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p278n.p279a.C3151e;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3183r;
import com.bytedance.sdk.openadsdk.utils.C3188w;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: TTNativeAdImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.apiImpl.feed.h */
/* loaded from: classes2.dex */
public class C2685h extends PAGNativeAd {

    /* renamed from: a */
    protected C2951n f9388a;

    /* renamed from: b */
    protected final AbstractC2944q f9389b;

    /* renamed from: c */
    protected final Context f9390c;

    /* renamed from: d */
    protected C2676a f9391d;

    /* renamed from: e */
    protected int f9392e;

    /* renamed from: f */
    protected int f9393f;

    /* renamed from: g */
    protected String f9394g;

    /* renamed from: h */
    private boolean f9395h;

    /* renamed from: i */
    private boolean f9396i;

    /* renamed from: a */
    private String m14106a(int i2) {
        return i2 != 1 ? i2 != 2 ? "embeded_ad" : "interaction" : "banner_ad";
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
    }

    public C2685h(Context context, AbstractC2944q abstractC2944q, int i2, boolean z) {
        if (abstractC2944q == null) {
            C2528l.m13485d("materialMeta can't been null");
        }
        this.f9389b = abstractC2944q;
        this.f9390c = context;
        this.f9392e = i2;
        this.f9393f = abstractC2944q.mo16300aZ();
        String m18296c = C3164ac.m18296c(i2);
        this.f9394g = m18296c;
        if (z) {
            this.f9391d = new C2676a(context, abstractC2944q, m18296c);
            this.f9388a = new C2951n(context, this, abstractC2944q, m14106a(i2), this.f9391d);
        }
    }

    /* renamed from: a */
    private List<View> m14107a(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                linkedList.add(list.get(i2));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                linkedList.add(list2.get(i3));
            }
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        AbstractC2944q abstractC2944q = this.f9389b;
        if (abstractC2944q != null) {
            return abstractC2944q.mo16309ai();
        }
        return null;
    }

    /* renamed from: h */
    protected boolean m14109h() {
        AbstractC2944q abstractC2944q = this.f9389b;
        return (abstractC2944q == null || abstractC2944q.mo16238M() == 5 || C2985o.m16727d().mo16879c(this.f9393f) != 1) ? false : true;
    }

    /* renamed from: a */
    protected void mo14075a(String str) {
        this.f9394g = str;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d2) {
        if (this.f9395h) {
            return;
        }
        C3188w.m18489a(this.f9389b, d2);
        this.f9395h = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d2, String str, String str2) {
        if (this.f9396i) {
            return;
        }
        C3188w.m18490a(this.f9389b, d2, str, str2);
        this.f9396i = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        if (viewGroup == null) {
            C2528l.m13485d("container can't been null");
            return;
        }
        if (list == null) {
            C2528l.m13485d("clickView can't been null");
        } else if (list.size() <= 0) {
            C2528l.m13485d("clickViews size must been more than 1");
        } else {
            m14108a(viewGroup, null, list, list2, view, new C2684g(pAGNativeAdInteractionListener));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        registerViewForInteraction(viewGroup, list, list2, view, (PAGNativeAdInteractionListener) pAGNativeAdInteractionCallback);
    }

    /* renamed from: a */
    public void m14108a(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, final InterfaceC2681f interfaceC2681f) {
        if (viewGroup == null) {
            C2528l.m13485d("container can't been null");
            return;
        }
        if (list2 == null) {
            C2528l.m13485d("clickView can't been null");
            return;
        }
        if (list2.size() <= 0) {
            C2528l.m13485d("clickViews size must been more than 1");
            return;
        }
        if (m14109h()) {
            list3 = m14107a(list2, list3);
        }
        List<View> list4 = list3;
        if (view != null && interfaceC2681f != null && interfaceC2681f.mo14086b()) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.h.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    final String m18451a = C3183r.m18451a();
                    TTDelegateActivity.m13776a(C2685h.this.f9389b, m18451a, new C2880a.a() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.h.1.1
                        @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.C2880a.a
                        /* renamed from: a */
                        public void mo14111a() {
                            interfaceC2681f.mo14082a();
                            C2922h.m15900b().m15925d(m18451a);
                            PAGMediaView m14043a = C2685h.this.m14110i().m14043a();
                            if (m14043a != null) {
                                m14043a.close();
                            }
                        }
                    });
                }
            });
        }
        this.f9388a.m16536a(viewGroup, list, list2, list4, view, interfaceC2681f);
        C3151e.m18173a(viewGroup, this.f9389b, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public PAGNativeAdData getNativeAdData() {
        return new C2679d(m14110i());
    }

    /* renamed from: i */
    public C2676a m14110i() {
        return this.f9391d;
    }
}
