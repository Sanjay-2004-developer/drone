package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.interact.p172a.ViewOnTouchListenerC2254a;
import com.bytedance.sdk.component.adexpress.dynamic.interact.p172a.ViewOnTouchListenerC2255b;
import com.bytedance.sdk.component.adexpress.dynamic.interact.p172a.ViewOnTouchListenerC2256c;
import com.bytedance.sdk.component.adexpress.dynamic.interact.p172a.ViewOnTouchListenerC2257d;
import com.bytedance.sdk.component.adexpress.dynamic.interact.p172a.ViewOnTouchListenerC2258e;
import com.bytedance.sdk.component.adexpress.dynamic.interact.p172a.ViewOnTouchListenerC2259f;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.widget.CircleLongPressView;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpShakeView;
import com.bytedance.sdk.component.adexpress.widget.DynamicBrushMaskView;
import com.bytedance.sdk.component.adexpress.widget.RippleView;
import com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView;
import com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView;
import com.bytedance.sdk.component.utils.C2528l;

/* loaded from: classes2.dex */
public class InteractViewContainer extends FrameLayout implements InterfaceC2266h {

    /* renamed from: a */
    private Context f7497a;

    /* renamed from: b */
    private DynamicBaseWidget f7498b;

    /* renamed from: c */
    private C2205g f7499c;

    /* renamed from: d */
    private View f7500d;

    /* renamed from: e */
    private InterfaceC2265g f7501e;

    /* renamed from: f */
    private String f7502f;

    /* renamed from: g */
    private RippleView f7503g;

    /* renamed from: h */
    private View.OnTouchListener f7504h;

    /* renamed from: i */
    private int f7505i;

    /* renamed from: j */
    private int f7506j;

    /* renamed from: k */
    private int f7507k;

    /* renamed from: l */
    private int f7508l;

    /* renamed from: m */
    private int f7509m;

    /* renamed from: n */
    private DynamicBrushMaskView f7510n;

    public InteractViewContainer(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g) {
        super(context);
        this.f7497a = context;
        this.f7498b = dynamicBaseWidget;
        this.f7499c = c2205g;
        m12104f();
    }

    public InteractViewContainer(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g, int i2, int i3, int i4, int i5) {
        super(context);
        this.f7497a = context;
        this.f7498b = dynamicBaseWidget;
        this.f7499c = c2205g;
        this.f7506j = i2;
        this.f7507k = i3;
        this.f7508l = i4;
        this.f7509m = i5;
        m12104f();
    }

    /* renamed from: f */
    private void m12104f() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.f7502f = this.f7499c.m11893K();
        this.f7505i = this.f7499c.m11895M();
        InterfaceC2265g m12125a = C2267i.m12125a(this.f7497a, this.f7498b, this.f7499c, this.f7506j, this.f7507k, this.f7508l, this.f7509m);
        this.f7501e = m12125a;
        if (m12125a != null) {
            this.f7500d = m12125a.mo12114c();
            if (TextUtils.equals(this.f7502f, "6")) {
                if (this.f7499c.m11904V() && !TextUtils.isEmpty(this.f7499c.m11905W())) {
                    this.f7503g = new RippleView(this.f7497a, C2205g.m11879a(this.f7499c.m11905W()));
                } else {
                    this.f7503g = new RippleView(this.f7497a, Color.parseColor("#99000000"));
                }
                FrameLayout frameLayout = new FrameLayout(this.f7497a);
                frameLayout.addView(this.f7503g, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setClipChildren(true);
                addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer.1
                    @Override // java.lang.Runnable
                    public void run() {
                        InteractViewContainer.this.f7503g.m12242b();
                    }
                });
            }
            if (TextUtils.equals(this.f7502f, "20")) {
                this.f7510n = (DynamicBrushMaskView) this.f7501e.mo12114c();
            }
            if (TextUtils.equals(this.f7502f, "24") && C2172d.m11569b()) {
                int parseColor = Color.parseColor("#99000000");
                if (this.f7499c.m11904V() && !TextUtils.isEmpty(this.f7499c.m11905W())) {
                    try {
                        parseColor = C2205g.m11879a(this.f7499c.m11905W());
                    } catch (Exception unused) {
                    }
                }
                View view = new View(this.f7497a);
                view.setBackgroundColor(parseColor);
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            addView(this.f7501e.mo12114c());
            m12102a(this.f7501e.mo12114c());
            setVisibility(0);
        }
    }

    /* renamed from: a */
    private void m12102a(ViewGroup viewGroup) {
        if (this.f7500d == null) {
            return;
        }
        String str = this.f7502f;
        str.hashCode();
        switch (str) {
            case "0":
                this.f7504h = new ViewOnTouchListenerC2257d(this, this.f7505i);
                setBackgroundColor(Color.parseColor("#80000000"));
                break;
            case "2":
            case "7":
                setBackgroundColor(Color.parseColor("#80000000"));
                this.f7504h = new ViewOnTouchListenerC2255b(this, this);
                break;
            case "5":
                if (this.f7499c.m11904V() && !TextUtils.isEmpty(this.f7499c.m11905W())) {
                    setBackgroundColor(C2205g.m11879a(this.f7499c.m11905W()));
                } else {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.f7504h = new ViewOnTouchListenerC2256c(this);
                break;
            case "6":
                if (!this.f7499c.m11904V() || TextUtils.isEmpty(this.f7499c.m11905W())) {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.f7504h = new ViewOnTouchListenerC2258e(this);
                break;
            case "8":
            case "11":
                this.f7498b.setClipChildren(false);
                this.f7498b.setClipChildren(false);
                ViewGroup viewGroup2 = (ViewGroup) this.f7498b.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                this.f7504h = new ViewOnTouchListenerC2258e(this);
                break;
            case "9":
            case "17":
                this.f7500d.setTag(2);
                break;
            case "10":
            case "13":
            case "24":
                if (this.f7502f.equals("24") && C2172d.m11569b()) {
                    this.f7498b.setClipChildren(false);
                    this.f7504h = new ViewOnTouchListenerC2258e(this);
                    break;
                } else {
                    this.f7504h = new ViewOnTouchListenerC2257d(this, this.f7505i);
                    break;
                }
            case "12":
                this.f7504h = new ViewOnTouchListenerC2256c(this);
                break;
            case "14":
                this.f7504h = new ViewOnTouchListenerC2255b(this, this);
                break;
            case "16":
                View view = this.f7500d;
                if (view != null && (view instanceof ShakeAnimationView) && ((ShakeAnimationView) view).getShakeLayout() != null) {
                    ((ShakeAnimationView) this.f7500d).getShakeLayout().setTag(2);
                }
                this.f7500d.setTag(2);
                break;
            case "18":
                View view2 = this.f7500d;
                if (view2 != null && (view2 instanceof WriggleGuideAnimationView) && ((WriggleGuideAnimationView) view2).getWriggleLayout() != null) {
                    ((WriggleGuideAnimationView) this.f7500d).getWriggleLayout().setTag(2);
                }
                this.f7500d.setTag(2);
                break;
            case "20":
                this.f7504h = new ViewOnTouchListenerC2254a(this, this.f7505i, viewGroup);
                break;
            case "22":
                if (C2172d.m11569b()) {
                    this.f7504h = new ViewOnTouchListenerC2257d(this, this.f7505i);
                    break;
                } else {
                    this.f7504h = new ViewOnTouchListenerC2259f(this, this.f7505i, viewGroup);
                    break;
                }
            case "29":
                View view3 = this.f7500d;
                if (view3 != null && (view3 instanceof ClickSlideUpShakeView) && ((ClickSlideUpShakeView) view3).getShakeView() != null) {
                    ((ClickSlideUpShakeView) this.f7500d).getShakeView().setTag(2);
                }
                this.f7504h = new ViewOnTouchListenerC2257d(this, this.f7505i);
                break;
        }
        View.OnTouchListener onTouchListener = this.f7504h;
        if (onTouchListener != null) {
            setOnTouchListener(onTouchListener);
        }
        if (m12105g()) {
            setOnClickListener((View.OnClickListener) this.f7498b.getDynamicClickListener());
        }
    }

    /* renamed from: g */
    private boolean m12105g() {
        return (this.f7499c.m11903U() || TextUtils.equals("9", this.f7502f) || TextUtils.equals("16", this.f7502f) || TextUtils.equals("17", this.f7502f) || TextUtils.equals("18", this.f7502f) || TextUtils.equals("20", this.f7502f) || TextUtils.equals("29", this.f7502f) || TextUtils.equals("10", this.f7502f)) ? false : true;
    }

    /* renamed from: b */
    public void m12108b() {
        InterfaceC2265g interfaceC2265g = this.f7501e;
        if (interfaceC2265g != null) {
            interfaceC2265g.mo12112a();
        }
    }

    /* renamed from: c */
    public void m12109c() {
        InterfaceC2265g interfaceC2265g = this.f7501e;
        if (interfaceC2265g != null) {
            interfaceC2265g.mo12113b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            InterfaceC2265g interfaceC2265g = this.f7501e;
            if (interfaceC2265g != null) {
                interfaceC2265g.mo12113b();
            }
        } catch (Exception e2) {
            C2528l.m13485d(e2.getMessage());
        }
    }

    /* renamed from: d */
    public void m12110d() {
        if (this.f7500d != null && TextUtils.equals(this.f7502f, "2")) {
            View view = this.f7500d;
            if (view instanceof CircleLongPressView) {
                ((CircleLongPressView) view).m12175c();
            }
        }
    }

    /* renamed from: e */
    public void m12111e() {
        if (this.f7500d != null && TextUtils.equals(this.f7502f, "2")) {
            View view = this.f7500d;
            if (view instanceof CircleLongPressView) {
                ((CircleLongPressView) view).m12176d();
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2266h
    /* renamed from: a */
    public void mo12107a() {
        if (TextUtils.equals(this.f7502f, "6")) {
            RippleView rippleView = this.f7503g;
            if (rippleView != null) {
                rippleView.m12243c();
                postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer.2
                    @Override // java.lang.Runnable
                    public void run() {
                        InteractViewContainer.this.m12106h();
                    }
                }, 300L);
                return;
            }
            return;
        }
        if (TextUtils.equals(this.f7502f, "20")) {
            DynamicBrushMaskView dynamicBrushMaskView = this.f7510n;
            if (dynamicBrushMaskView != null) {
                dynamicBrushMaskView.m12198b();
                postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer.3
                    @Override // java.lang.Runnable
                    public void run() {
                        InteractViewContainer.this.m12106h();
                    }
                }, 400L);
                return;
            }
            return;
        }
        m12106h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m12106h() {
        if (this.f7504h != null) {
            setOnClickListener((View.OnClickListener) this.f7498b.getDynamicClickListener());
            performClick();
            setVisibility(8);
        }
    }
}
