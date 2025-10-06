package com.bytedance.sdk.openadsdk.core.b;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.model.i;
import com.bytedance.sdk.openadsdk.core.model.m;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.z;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ClickListener.java */
/* loaded from: classes2.dex */
public class b extends c {
    private boolean G;

    /* renamed from: a, reason: collision with root package name */
    private String f5837a;

    /* renamed from: b, reason: collision with root package name */
    private WeakReference<Activity> f5838b;

    /* renamed from: c, reason: collision with root package name */
    protected Context f5839c;

    /* renamed from: d, reason: collision with root package name */
    public m f5840d;

    /* renamed from: e, reason: collision with root package name */
    protected final q f5841e;

    /* renamed from: f, reason: collision with root package name */
    protected final String f5842f;

    /* renamed from: g, reason: collision with root package name */
    protected final int f5843g;

    /* renamed from: h, reason: collision with root package name */
    protected WeakReference<View> f5844h;

    /* renamed from: i, reason: collision with root package name */
    protected WeakReference<View> f5845i;

    /* renamed from: j, reason: collision with root package name */
    protected i f5846j;

    /* renamed from: k, reason: collision with root package name */
    protected a f5847k;

    /* renamed from: l, reason: collision with root package name */
    protected PAGNativeAd f5848l;

    /* renamed from: m, reason: collision with root package name */
    protected com.bykv.vk.openvk.component.video.api.d.c f5849m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f5850n;

    /* renamed from: o, reason: collision with root package name */
    protected com.com.bytedance.overseas.sdk.a.c f5851o;

    /* renamed from: p, reason: collision with root package name */
    protected Map<String, Object> f5852p;

    /* renamed from: q, reason: collision with root package name */
    protected PangleAd f5853q;

    /* renamed from: r, reason: collision with root package name */
    protected com.bytedance.sdk.openadsdk.core.nativeexpress.a f5854r;

    /* renamed from: s, reason: collision with root package name */
    protected int f5855s;

    /* compiled from: ClickListener.java */
    public interface a {
        void a(View view, int i2);
    }

    public boolean a(i iVar, Map<String, Object> map) {
        return false;
    }

    public void a(com.com.bytedance.overseas.sdk.a.c cVar) {
        this.f5851o = cVar;
    }

    public void a(com.bytedance.sdk.openadsdk.core.nativeexpress.a aVar) {
        this.f5854r = aVar;
    }

    public void a(PAGNativeAd pAGNativeAd) {
        this.f5848l = pAGNativeAd;
    }

    public void a(PangleAd pangleAd) {
        this.f5853q = pangleAd;
    }

    public void d(boolean z) {
        this.f5850n = z;
    }

    public void a(com.bykv.vk.openvk.component.video.api.d.c cVar) {
        this.f5849m = cVar;
    }

    public b(Context context, q qVar, String str, int i2) {
        this.f5850n = false;
        this.f5855s = 0;
        this.G = false;
        this.f5839c = context;
        this.f5841e = qVar;
        this.f5842f = str;
        this.f5843g = i2;
    }

    public b(Context context, q qVar, String str, int i2, boolean z) {
        this(context, qVar, str, i2);
        this.G = z;
    }

    public void a(a aVar) {
        this.f5847k = aVar;
    }

    public void a(Activity activity) {
        if (activity == null) {
            return;
        }
        this.f5838b = new WeakReference<>(activity);
    }

    public void a(View view) {
        if (view == null) {
            return;
        }
        this.f5844h = new WeakReference<>(view);
    }

    public void b(View view) {
        if (view == null) {
            return;
        }
        this.f5845i = new WeakReference<>(view);
    }

    public View d() {
        WeakReference<Activity> weakReference = this.f5838b;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.f5838b.get().findViewById(R.id.content);
    }

    public View e() {
        WeakReference<Activity> weakReference = this.f5838b;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        View findViewById = this.f5838b.get().findViewById(520093713);
        return findViewById == null ? this.f5838b.get().findViewById(520093713) : findViewById;
    }

    public void a(Map<String, Object> map) {
        Map<String, Object> map2 = this.f5852p;
        if (map2 != null) {
            map2.putAll(map);
            map.putAll(this.f5852p);
        }
        this.f5852p = map;
    }

    public void a(int i2) {
        this.B = i2;
    }

    public void b(int i2) {
        this.A = i2;
    }

    public void c(int i2) {
        this.z = i2;
    }

    public void d(int i2) {
        this.f5855s = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.b.c
    public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean z) {
        JSONObject jSONObject;
        int i2;
        q qVar;
        if (this.f5839c == null) {
            this.f5839c = o.a();
        }
        if ((this.G || !a(view, 1, f2, f3, f4, f5, sparseArray, z)) && this.f5839c != null) {
            m mVar = this.f5840d;
            if (mVar != null) {
                i2 = mVar.f6347l;
                jSONObject = this.f5840d.f6348m;
            } else {
                jSONObject = null;
                i2 = -1;
            }
            long j2 = this.x;
            long j3 = this.y;
            WeakReference<View> weakReference = this.f5844h;
            View view2 = weakReference == null ? null : weakReference.get();
            WeakReference<View> weakReference2 = this.f5845i;
            i a2 = a(f2, f3, f4, f5, sparseArray, j2, j3, view2, weakReference2 == null ? null : weakReference2.get(), f(), ad.e(this.f5839c), ad.g(this.f5839c), ad.f(this.f5839c), i2, jSONObject);
            this.f5846j = a2;
            if (a(a2, this.f5852p)) {
                return;
            }
            if (this.f5849m != null) {
                if (this.f5852p == null) {
                    this.f5852p = new HashMap();
                }
                this.f5852p.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.f5849m.e()));
            }
            if (this.G) {
                com.bytedance.sdk.openadsdk.b.c.a(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.f5841e, this.f5846j, this.f5842f, true, this.f5852p, z ? 1 : 2);
                return;
            }
            a aVar = this.f5847k;
            if (aVar != null) {
                aVar.a(view, -1);
            }
            if (a(view, z)) {
                boolean b2 = t.b(this.f5841e);
                String a3 = b2 ? this.f5842f : ac.a(this.f5843g);
                if (view != null) {
                    try {
                        Boolean bool = (Boolean) view.getTag(520093762);
                        Boolean bool2 = bool;
                        if (bool.booleanValue()) {
                            z.a(true);
                        }
                    } catch (Exception unused) {
                    }
                }
                boolean a4 = z.a(this.f5839c, this.f5841e, this.f5843g, this.f5848l, this.f5853q, a3, this.f5851o, b2, 0);
                z.a(false);
                if (a4 || (qVar = this.f5841e) == null || qVar.ab() == null || this.f5841e.ab().c() != 2) {
                    q qVar2 = this.f5841e;
                    if (qVar2 != null && !a4 && TextUtils.isEmpty(qVar2.P()) && com.bytedance.sdk.openadsdk.b.b.a(this.f5842f)) {
                        com.com.bytedance.overseas.sdk.a.d.a(this.f5839c, this.f5841e, this.f5842f).d();
                    }
                    com.bytedance.sdk.openadsdk.b.c.a(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.f5841e, this.f5846j, this.f5842f, a4, this.f5852p, z ? 1 : 2);
                }
            }
        }
    }

    public boolean a(View view, boolean z) {
        return a(view, this.f5841e, z);
    }

    public static boolean a(View view, q qVar, boolean z) {
        if (view == null || qVar == null) {
            return true;
        }
        try {
            String valueOf = String.valueOf(view.getTag(com.bytedance.sdk.component.adexpress.dynamic.a.t));
            if (view.getTag(com.bytedance.sdk.component.adexpress.dynamic.a.t) != null && !TextUtils.isEmpty(valueOf)) {
                if (CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(valueOf)) {
                    return z;
                }
                return true;
            }
        } catch (Exception unused) {
        }
        return c(view) ? qVar.r() != 1 || z : qVar.q() != 1 || z;
    }

    protected i a(float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, long j2, long j3, View view, View view2, String str, float f6, int i2, float f7, int i3, JSONObject jSONObject) {
        return new i.a().f(f2).e(f3).d(f4).c(f5).b(j2).a(j3).b(ad.a(view)).a(ad.a(view2)).c(ad.c(view)).d(ad.c(view2)).d(this.z).e(this.A).f(this.B).a(sparseArray).b(h.b().a() ? 1 : 2).a(str).a(f6).c(i2).b(f7).a(i3).a(jSONObject).a();
    }

    protected boolean a(View view, int i2, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean z) {
        if (this.f5854r == null) {
            return false;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        WeakReference<View> weakReference = this.f5845i;
        if (weakReference != null) {
            iArr = ad.a(weakReference.get());
            iArr2 = ad.c(this.f5845i.get());
        }
        this.f5854r.a(view, i2, new m.a().d(f2).c(f3).b(f4).a(f5).b(this.x).a(this.y).c(iArr[0]).d(iArr[1]).e(iArr2[0]).f(iArr2[1]).a(sparseArray).a(z).a());
        return true;
    }

    public static boolean c(View view) {
        return 520093705 == view.getId() || 520093707 == view.getId() || 520093703 == view.getId() || s.e(view.getContext(), "btn_native_creative") == view.getId() || com.bytedance.sdk.openadsdk.utils.i.at == view.getId() || com.bytedance.sdk.openadsdk.utils.i.bf == view.getId();
    }

    public String f() {
        return this.f5837a;
    }

    public void a(String str) {
        this.f5837a = str;
    }
}
