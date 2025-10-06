package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.C2216h;
import com.bytedance.sdk.component.adexpress.p160a.p161a.C2135a;
import com.bytedance.sdk.component.adexpress.p164b.C2161m;
import com.bytedance.sdk.component.adexpress.p165c.C2166a;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.p179d.InterfaceC2401h;
import com.bytedance.sdk.component.p179d.InterfaceC2403j;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.utils.C2537u;
import java.util.ArrayList;
import org.json.JSONArray;

/* loaded from: classes2.dex */
public class DynamicBaseWidgetImp extends DynamicBaseWidget {

    /* renamed from: b */
    private static String f7414b = "";

    /* renamed from: a */
    private Runnable f7415a;

    /* renamed from: s */
    protected InteractViewContainer f7416s;

    public DynamicBaseWidgetImp(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        setTag(Integer.valueOf(getClickArea()));
        String m11694b = c2206h.m11963j().m11694b();
        if ("logo-union".equals(m11694b)) {
            dynamicRootView.setLogoUnionHeight(this.f7401h - ((int) C2170e.m11558a(context, this.f7405l.m11913b() + this.f7405l.m11909a())));
        } else if ("scoreCountWithIcon".equals(m11694b)) {
            dynamicRootView.setScoreCountWithIcon(this.f7401h - ((int) C2170e.m11558a(context, this.f7405l.m11913b() + this.f7405l.m11909a())));
        }
    }

    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.f7400g, this.f7401h);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        Drawable backgroundDrawable;
        final View view = this.f7408o == null ? this : this.f7408o;
        setContentDescription(this.f7406m.m11939a(this.f7405l.m11935x()));
        String m11932u = this.f7405l.m11932u();
        if (this.f7405l.m11931t()) {
            final int m11930s = this.f7405l.m11930s();
            C2135a.m11206a().m11214e().mo12590a(this.f7405l.f7312b).mo12675a(EnumC2414u.BITMAP).mo12673a(new InterfaceC2401h() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.2
                @Override // com.bytedance.sdk.component.p179d.InterfaceC2401h
                /* renamed from: a */
                public Bitmap mo12077a(Bitmap bitmap) {
                    return C2166a.m11553a(DynamicBaseWidgetImp.this.f7404k, bitmap, m11930s);
                }
            }).mo12668a(new InterfaceC2408o<Bitmap>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.1
                @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                /* renamed from: a */
                public void mo12075a(int i2, String str, Throwable th) {
                }

                @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                /* renamed from: a */
                public void mo12076a(InterfaceC2404k<Bitmap> interfaceC2404k) {
                    Bitmap mo12690b = interfaceC2404k.mo12690b();
                    if (mo12690b == null || interfaceC2404k.mo12691c() == null) {
                        return;
                    }
                    view.setBackground(DynamicBaseWidgetImp.this.mo12060a(mo12690b));
                }
            });
        } else if (!TextUtils.isEmpty(m11932u)) {
            if (!m11932u.startsWith("http:")) {
                m11932u = C2216h.m12033b(m11932u);
            }
            InterfaceC2403j mo12675a = C2135a.m11206a().m11214e().mo12590a(m11932u).mo12675a(EnumC2414u.BITMAP);
            m12072a(mo12675a);
            mo12675a.mo12668a(new InterfaceC2408o<Bitmap>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.3
                @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                /* renamed from: a */
                public void mo12075a(int i2, String str, Throwable th) {
                }

                @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                /* renamed from: a */
                public void mo12076a(InterfaceC2404k<Bitmap> interfaceC2404k) {
                    view.setBackground(new BitmapDrawable(interfaceC2404k.mo12690b()));
                    if (DynamicBaseWidgetImp.this.f7406m == null || DynamicBaseWidgetImp.this.f7406m.m11963j() == null || 6 != DynamicBaseWidgetImp.this.f7406m.m11963j().m11691a() || view.getBackground() == null) {
                        return;
                    }
                    view.getBackground().setAutoMirrored(true);
                }
            });
        }
        if (getBackground() == null && (backgroundDrawable = getBackgroundDrawable()) != null) {
            view.setBackground(backgroundDrawable);
        }
        if (this.f7405l.m11937z() > 0.0d) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (DynamicBaseWidgetImp.this.f7405l.m11887E() > 0) {
                            DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                            Drawable m12073b = dynamicBaseWidgetImp.m12073b(dynamicBaseWidgetImp.f7407n.getBgMaterialCenterCalcColor().get(Integer.valueOf(DynamicBaseWidgetImp.this.f7405l.m11887E())));
                            if (m12073b == null) {
                                DynamicBaseWidgetImp dynamicBaseWidgetImp2 = DynamicBaseWidgetImp.this;
                                m12073b = dynamicBaseWidgetImp2.m12057a(true, dynamicBaseWidgetImp2.f7407n.getBgMaterialCenterCalcColor().get(Integer.valueOf(DynamicBaseWidgetImp.this.f7405l.m11887E())));
                            }
                            if (m12073b != null) {
                                view.setBackground(m12073b);
                                return;
                            }
                            View view2 = view;
                            DynamicBaseWidgetImp dynamicBaseWidgetImp3 = DynamicBaseWidgetImp.this;
                            view2.setBackground(dynamicBaseWidgetImp3.m12057a(true, dynamicBaseWidgetImp3.f7407n.getBgColor()));
                        }
                    } catch (Exception unused) {
                    }
                }
            }, (long) (this.f7405l.m11937z() * 1000.0d));
        }
        if (this.f7408o != null) {
            this.f7408o.setPadding((int) C2170e.m11558a(this.f7404k, this.f7405l.m11914c()), (int) C2170e.m11558a(this.f7404k, this.f7405l.m11913b()), (int) C2170e.m11558a(this.f7404k, this.f7405l.m11915d()), (int) C2170e.m11558a(this.f7404k, this.f7405l.m11909a()));
        }
        if (this.f7409p || this.f7405l.m11925n() > 0.0d) {
            setShouldInvisible(true);
            view.setVisibility(4);
            setVisibility(4);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Drawable m12073b(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            String str2 = "";
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                if (jSONArray.getString(i2).startsWith("#")) {
                    arrayList.add(jSONArray.getString(i2));
                } else if (jSONArray.getString(i2).endsWith("deg")) {
                    str2 = jSONArray.getString(i2);
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            int[] iArr = new int[arrayList.size()];
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                iArr[i3] = C2205g.m11879a(((String) arrayList.get(i3)).substring(0, 7));
            }
            GradientDrawable a2 = mo12059a(m12058a(str2), iArr);
            a2.setShape(0);
            a2.setCornerRadius(C2170e.m11558a(this.f7404k, this.f7405l.m11926o()));
            return a2;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static void m12072a(InterfaceC2403j interfaceC2403j) {
        if ("SMARTISAN".equals(Build.BRAND) && "SM901".equals(getBuildModel())) {
            interfaceC2403j.mo12671a(Bitmap.Config.ARGB_8888);
        }
    }

    private static String getBuildModel() {
        try {
            f7414b = C2537u.m13545a();
        } catch (Throwable unused) {
            f7414b = Build.MODEL;
        }
        if (TextUtils.isEmpty(f7414b)) {
            f7414b = Build.MODEL;
        }
        return f7414b;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        final View view = this.f7408o == null ? this : this.f7408o;
        double m11861t = this.f7406m.m11963j().m11700e().m11861t();
        if (m11861t < 90.0d && m11861t > 0.0d) {
            C2524h.m13460b().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.5
                @Override // java.lang.Runnable
                public void run() {
                    DynamicBaseWidgetImp.this.setVisibility(8);
                }
            }, (long) (m11861t * 1000.0d));
        }
        double m11858s = this.f7406m.m11963j().m11700e().m11858s();
        if (m11858s > 0.0d) {
            C2524h.m13460b().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.6
                @Override // java.lang.Runnable
                public void run() {
                    if (DynamicBaseWidgetImp.this.f7406m.m11963j().m11700e().m11771au() != null) {
                        return;
                    }
                    view.setVisibility(0);
                    DynamicBaseWidgetImp.this.setVisibility(0);
                }
            }, (long) (m11858s * 1000.0d));
        }
        if (!TextUtils.isEmpty(this.f7405l.m11893K())) {
            m12071a();
        }
        super.onAttachedToWindow();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f7415a);
    }

    /* renamed from: a */
    private void m12071a() {
        int m11897O = this.f7405l.m11897O();
        int m11898P = this.f7405l.m11898P();
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.7
            @Override // java.lang.Runnable
            public void run() {
                if (DynamicBaseWidgetImp.this.f7407n != null && DynamicBaseWidgetImp.this.f7407n.getRenderRequest() != null) {
                    C2161m renderRequest = DynamicBaseWidgetImp.this.f7407n.getRenderRequest();
                    int m11467o = renderRequest.m11467o();
                    int m11468p = renderRequest.m11468p();
                    int m11469q = renderRequest.m11469q();
                    int m11470r = renderRequest.m11470r();
                    DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                    Context context = DynamicBaseWidgetImp.this.f7404k;
                    DynamicBaseWidgetImp dynamicBaseWidgetImp2 = DynamicBaseWidgetImp.this;
                    dynamicBaseWidgetImp.f7416s = new InteractViewContainer(context, dynamicBaseWidgetImp2, dynamicBaseWidgetImp2.f7405l, m11467o, m11468p, m11469q, m11470r);
                } else {
                    DynamicBaseWidgetImp dynamicBaseWidgetImp3 = DynamicBaseWidgetImp.this;
                    Context context2 = DynamicBaseWidgetImp.this.f7404k;
                    DynamicBaseWidgetImp dynamicBaseWidgetImp4 = DynamicBaseWidgetImp.this;
                    dynamicBaseWidgetImp3.f7416s = new InteractViewContainer(context2, dynamicBaseWidgetImp4, dynamicBaseWidgetImp4.f7405l);
                }
                DynamicBaseWidgetImp dynamicBaseWidgetImp5 = DynamicBaseWidgetImp.this;
                dynamicBaseWidgetImp5.m12063b(dynamicBaseWidgetImp5.f7416s);
                if (DynamicBaseWidgetImp.this.getParent() instanceof ViewGroup) {
                    ((ViewGroup) DynamicBaseWidgetImp.this.getParent()).setClipChildren(false);
                }
                DynamicBaseWidgetImp.this.setClipChildren(false);
                DynamicBaseWidgetImp.this.f7416s.setTag(2);
                DynamicBaseWidgetImp dynamicBaseWidgetImp6 = DynamicBaseWidgetImp.this;
                dynamicBaseWidgetImp6.addView(dynamicBaseWidgetImp6.f7416s, new FrameLayout.LayoutParams(-1, -1));
                DynamicBaseWidgetImp.this.f7416s.m12108b();
            }
        };
        this.f7415a = runnable;
        postDelayed(runnable, m11897O * 1000);
        if (this.f7405l.m11899Q() || m11898P >= Integer.MAX_VALUE || m11897O >= m11898P) {
            return;
        }
        postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.8
            @Override // java.lang.Runnable
            public void run() {
                if (DynamicBaseWidgetImp.this.f7416s != null) {
                    DynamicBaseWidgetImp.this.f7416s.m12109c();
                    DynamicBaseWidgetImp.this.f7416s.setVisibility(4);
                    DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                    dynamicBaseWidgetImp.removeView(dynamicBaseWidgetImp.f7416s);
                }
            }
        }, m11898P * 1000);
    }
}
