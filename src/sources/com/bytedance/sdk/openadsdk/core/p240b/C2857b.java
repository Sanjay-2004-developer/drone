package com.bytedance.sdk.openadsdk.core.p240b;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C3048z;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2936i;
import com.bytedance.sdk.openadsdk.core.model.C2940m;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2967a;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.p221b.C2699b;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.com.bytedance.overseas.sdk.p280a.C3195d;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ClickListener.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.b.b */
/* loaded from: classes2.dex */
public class C2857b extends AbstractViewOnClickListenerC2858c {

    /* renamed from: G */
    private boolean f10776G;

    /* renamed from: a */
    private String f10777a;

    /* renamed from: b */
    private WeakReference<Activity> f10778b;

    /* renamed from: c */
    protected Context f10779c;

    /* renamed from: d */
    public C2940m f10780d;

    /* renamed from: e */
    protected final AbstractC2944q f10781e;

    /* renamed from: f */
    protected final String f10782f;

    /* renamed from: g */
    protected final int f10783g;

    /* renamed from: h */
    protected WeakReference<View> f10784h;

    /* renamed from: i */
    protected WeakReference<View> f10785i;

    /* renamed from: j */
    protected C2936i f10786j;

    /* renamed from: k */
    protected a f10787k;

    /* renamed from: l */
    protected PAGNativeAd f10788l;

    /* renamed from: m */
    protected InterfaceC1930c f10789m;

    /* renamed from: n */
    protected boolean f10790n;

    /* renamed from: o */
    protected InterfaceC3194c f10791o;

    /* renamed from: p */
    protected Map<String, Object> f10792p;

    /* renamed from: q */
    protected PangleAd f10793q;

    /* renamed from: r */
    protected InterfaceC2967a f10794r;

    /* renamed from: s */
    protected int f10795s;

    /* compiled from: ClickListener.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.b.b$a */
    public interface a {
        /* renamed from: a */
        void mo14578a(View view, int i2);
    }

    /* renamed from: a */
    public boolean mo15490a(C2936i c2936i, Map<String, Object> map) {
        return false;
    }

    /* renamed from: a */
    public void m15485a(InterfaceC3194c interfaceC3194c) {
        this.f10791o = interfaceC3194c;
    }

    /* renamed from: a */
    public void m15484a(InterfaceC2967a interfaceC2967a) {
        this.f10794r = interfaceC2967a;
    }

    /* renamed from: a */
    public void m15482a(PAGNativeAd pAGNativeAd) {
        this.f10788l = pAGNativeAd;
    }

    /* renamed from: a */
    public void m15481a(PangleAd pangleAd) {
        this.f10793q = pangleAd;
    }

    /* renamed from: d */
    public void m15496d(boolean z) {
        this.f10790n = z;
    }

    /* renamed from: a */
    public void m15480a(InterfaceC1930c interfaceC1930c) {
        this.f10789m = interfaceC1930c;
    }

    public C2857b(Context context, AbstractC2944q abstractC2944q, String str, int i2) {
        this.f10790n = false;
        this.f10795s = 0;
        this.f10776G = false;
        this.f10779c = context;
        this.f10781e = abstractC2944q;
        this.f10782f = str;
        this.f10783g = i2;
    }

    public C2857b(Context context, AbstractC2944q abstractC2944q, String str, int i2, boolean z) {
        this(context, abstractC2944q, str, i2);
        this.f10776G = z;
    }

    /* renamed from: a */
    public void m15483a(a aVar) {
        this.f10787k = aVar;
    }

    /* renamed from: a */
    public void m15478a(Activity activity) {
        if (activity == null) {
            return;
        }
        this.f10778b = new WeakReference<>(activity);
    }

    /* renamed from: a */
    public void m15479a(View view) {
        if (view == null) {
            return;
        }
        this.f10784h = new WeakReference<>(view);
    }

    /* renamed from: b */
    public void m15492b(View view) {
        if (view == null) {
            return;
        }
        this.f10785i = new WeakReference<>(view);
    }

    /* renamed from: d */
    public View m15494d() {
        WeakReference<Activity> weakReference = this.f10778b;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.f10778b.get().findViewById(R.id.content);
    }

    /* renamed from: e */
    public View m15497e() {
        WeakReference<Activity> weakReference = this.f10778b;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        View findViewById = this.f10778b.get().findViewById(520093713);
        return findViewById == null ? this.f10778b.get().findViewById(520093713) : findViewById;
    }

    /* renamed from: a */
    public void m15487a(Map<String, Object> map) {
        Map<String, Object> map2 = this.f10792p;
        if (map2 != null) {
            map2.putAll(map);
            map.putAll(this.f10792p);
        }
        this.f10792p = map;
    }

    /* renamed from: a */
    public void m15477a(int i2) {
        this.f10803B = i2;
    }

    /* renamed from: b */
    public void m15491b(int i2) {
        this.f10802A = i2;
    }

    /* renamed from: c */
    public void m15493c(int i2) {
        this.f10815z = i2;
    }

    /* renamed from: d */
    public void m15495d(int i2) {
        this.f10795s = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
    /* renamed from: a */
    public void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
        JSONObject jSONObject;
        int i2;
        AbstractC2944q abstractC2944q;
        if (this.f10779c == null) {
            this.f10779c = C2985o.m16723a();
        }
        if ((this.f10776G || !m15488a(view, 1, f2, f3, f4, f5, sparseArray, z)) && this.f10779c != null) {
            C2940m c2940m = this.f10780d;
            if (c2940m != null) {
                i2 = c2940m.f11308l;
                jSONObject = this.f10780d.f11309m;
            } else {
                jSONObject = null;
                i2 = -1;
            }
            long j2 = this.f10813x;
            long j3 = this.f10814y;
            WeakReference<View> weakReference = this.f10784h;
            View view2 = weakReference == null ? null : weakReference.get();
            WeakReference<View> weakReference2 = this.f10785i;
            C2936i mo15476a = mo15476a(f2, f3, f4, f5, sparseArray, j2, j3, view2, weakReference2 == null ? null : weakReference2.get(), m15498f(), C3165ad.m18390e(this.f10779c), C3165ad.m18394g(this.f10779c), C3165ad.m18392f(this.f10779c), i2, jSONObject);
            this.f10786j = mo15476a;
            if (mo15490a(mo15476a, this.f10792p)) {
                return;
            }
            if (this.f10789m != null) {
                if (this.f10792p == null) {
                    this.f10792p = new HashMap();
                }
                this.f10792p.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.f10789m.mo10653e()));
            }
            if (this.f10776G) {
                C2703c.m14230a(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.f10781e, this.f10786j, this.f10782f, true, this.f10792p, z ? 1 : 2);
                return;
            }
            a aVar = this.f10787k;
            if (aVar != null) {
                aVar.mo14578a(view, -1);
            }
            if (m15489a(view, z)) {
                boolean m16460b = C2947t.m16460b(this.f10781e);
                String m18274a = m16460b ? this.f10782f : C3164ac.m18274a(this.f10783g);
                if (view != null) {
                    try {
                        Boolean bool = (Boolean) view.getTag(520093762);
                        Boolean bool2 = bool;
                        if (bool.booleanValue()) {
                            C3048z.m17620a(true);
                        }
                    } catch (Exception unused) {
                    }
                }
                boolean m17621a = C3048z.m17621a(this.f10779c, this.f10781e, this.f10783g, this.f10788l, this.f10793q, m18274a, this.f10791o, m16460b, 0);
                C3048z.m17620a(false);
                if (m17621a || (abstractC2944q = this.f10781e) == null || abstractC2944q.mo16302ab() == null || this.f10781e.mo16302ab().m16091c() != 2) {
                    AbstractC2944q abstractC2944q2 = this.f10781e;
                    if (abstractC2944q2 != null && !m17621a && TextUtils.isEmpty(abstractC2944q2.mo16241P()) && C2699b.m14197a(this.f10782f)) {
                        C3195d.m18516a(this.f10779c, this.f10781e, this.f10782f).mo18514d();
                    }
                    C2703c.m14230a(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.f10781e, this.f10786j, this.f10782f, m17621a, this.f10792p, z ? 1 : 2);
                }
            }
        }
    }

    /* renamed from: a */
    public boolean m15489a(View view, boolean z) {
        return m15474a(view, this.f10781e, z);
    }

    /* renamed from: a */
    public static boolean m15474a(View view, AbstractC2944q abstractC2944q, boolean z) {
        if (view == null || abstractC2944q == null) {
            return true;
        }
        try {
            String valueOf = String.valueOf(view.getTag(C2178a.f7120t));
            if (view.getTag(C2178a.f7120t) != null && !TextUtils.isEmpty(valueOf)) {
                if (CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(valueOf)) {
                    return z;
                }
                return true;
            }
        } catch (Exception unused) {
        }
        return m15475c(view) ? abstractC2944q.mo16407r() != 1 || z : abstractC2944q.mo16404q() != 1 || z;
    }

    /* renamed from: a */
    protected C2936i mo15476a(float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, long j2, long j3, View view, View view2, String str, float f6, int i2, float f7, int i3, JSONObject jSONObject) {
        return new C2936i.a().m16084f(f2).m16082e(f3).m16079d(f4).m16076c(f5).m16074b(j2).m16066a(j3).m16075b(C3165ad.m18371a(view)).m16070a(C3165ad.m18371a(view2)).m16078c(C3165ad.m18386c(view)).m16081d(C3165ad.m18386c(view2)).m16080d(this.f10815z).m16083e(this.f10802A).m16085f(this.f10803B).m16067a(sparseArray).m16073b(C2922h.m15900b().m15915a() ? 1 : 2).m16068a(str).m16064a(f6).m16077c(i2).m16072b(f7).m16065a(i3).m16069a(jSONObject).m16071a();
    }

    /* renamed from: a */
    protected boolean m15488a(View view, int i2, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
        if (this.f10794r == null) {
            return false;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        WeakReference<View> weakReference = this.f10785i;
        if (weakReference != null) {
            iArr = C3165ad.m18371a(weakReference.get());
            iArr2 = C3165ad.m18386c(this.f10785i.get());
        }
        this.f10794r.mo16541a(view, i2, new C2940m.a().m16129d(f2).m16127c(f3).m16124b(f4).m16116a(f5).m16126b(this.f10813x).m16118a(this.f10814y).m16128c(iArr[0]).m16130d(iArr[1]).m16131e(iArr2[0]).m16132f(iArr2[1]).m16119a(sparseArray).m16122a(z).m16123a());
        return true;
    }

    /* renamed from: c */
    public static boolean m15475c(View view) {
        return 520093705 == view.getId() || 520093707 == view.getId() || 520093703 == view.getId() || C2535s.m13530e(view.getContext(), "btn_native_creative") == view.getId() || C3174i.f13157at == view.getId() || C3174i.f13170bf == view.getId();
    }

    /* renamed from: f */
    public String m15498f() {
        return this.f10777a;
    }

    /* renamed from: a */
    public void m15486a(String str) {
        this.f10777a = str;
    }
}
