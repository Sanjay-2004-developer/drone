package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.bannerexpress.a;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.w;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: TTNativeAdImpl.java */
/* loaded from: classes2.dex */
public class h extends PAGNativeAd {

    /* renamed from: a, reason: collision with root package name */
    protected n f4567a;

    /* renamed from: b, reason: collision with root package name */
    protected final q f4568b;

    /* renamed from: c, reason: collision with root package name */
    protected final Context f4569c;

    /* renamed from: d, reason: collision with root package name */
    protected a f4570d;

    /* renamed from: e, reason: collision with root package name */
    protected int f4571e;

    /* renamed from: f, reason: collision with root package name */
    protected int f4572f;

    /* renamed from: g, reason: collision with root package name */
    protected String f4573g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f4574h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f4575i;

    private String a(int i2) {
        return i2 != 1 ? i2 != 2 ? "embeded_ad" : "interaction" : "banner_ad";
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
    }

    public h(Context context, q qVar, int i2, boolean z) {
        if (qVar == null) {
            l.d("materialMeta can't been null");
        }
        this.f4568b = qVar;
        this.f4569c = context;
        this.f4571e = i2;
        this.f4572f = qVar.aZ();
        String c2 = ac.c(i2);
        this.f4573g = c2;
        if (z) {
            this.f4570d = new a(context, qVar, c2);
            this.f4567a = new n(context, this, qVar, a(i2), this.f4570d);
        }
    }

    private List<View> a(List<View> list, List<View> list2) {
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
        q qVar = this.f4568b;
        if (qVar != null) {
            return qVar.ai();
        }
        return null;
    }

    protected boolean h() {
        q qVar = this.f4568b;
        return (qVar == null || qVar.M() == 5 || o.d().c(this.f4572f) != 1) ? false : true;
    }

    protected void a(String str) {
        this.f4573g = str;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d2) {
        if (this.f4574h) {
            return;
        }
        w.a(this.f4568b, d2);
        this.f4574h = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d2, String str, String str2) {
        if (this.f4575i) {
            return;
        }
        w.a(this.f4568b, d2, str, str2);
        this.f4575i = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        if (viewGroup == null) {
            l.d("container can't been null");
            return;
        }
        if (list == null) {
            l.d("clickView can't been null");
        } else if (list.size() <= 0) {
            l.d("clickViews size must been more than 1");
        } else {
            a(viewGroup, null, list, list2, view, new g(pAGNativeAdInteractionListener));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        registerViewForInteraction(viewGroup, list, list2, view, (PAGNativeAdInteractionListener) pAGNativeAdInteractionCallback);
    }

    public void a(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, final f fVar) {
        if (viewGroup == null) {
            l.d("container can't been null");
            return;
        }
        if (list2 == null) {
            l.d("clickView can't been null");
            return;
        }
        if (list2.size() <= 0) {
            l.d("clickViews size must been more than 1");
            return;
        }
        if (h()) {
            list3 = a(list2, list3);
        }
        List<View> list4 = list3;
        if (view != null && fVar != null && fVar.b()) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.h.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    final String a2 = r.a();
                    TTDelegateActivity.a(h.this.f4568b, a2, new a.InterfaceC0138a() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.h.1.1
                        @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.a.InterfaceC0138a
                        public void a() {
                            fVar.a();
                            com.bytedance.sdk.openadsdk.core.h.b().d(a2);
                            PAGMediaView a3 = h.this.i().a();
                            if (a3 != null) {
                                a3.close();
                            }
                        }
                    });
                }
            });
        }
        this.f4567a.a(viewGroup, list, list2, list4, view, fVar);
        com.bytedance.sdk.openadsdk.n.a.e.a(viewGroup, this.f4568b, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public PAGNativeAdData getNativeAdData() {
        return new d(i());
    }

    public a i() {
        return this.f4570d;
    }
}
