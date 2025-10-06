package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.sdk.component.adexpress.InterfaceC2165c;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.adexpress.p164b.C2161m;
import com.bytedance.sdk.component.adexpress.p164b.C2162n;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.component.p234f.InterfaceC2776a;
import com.bytedance.sdk.openadsdk.component.p235g.C2779a;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class PAGAppOpenAdExpressView extends NativeExpressView {

    /* renamed from: a */
    boolean f10705a;

    /* renamed from: b */
    private FrameLayout f10706b;

    /* renamed from: c */
    private InterfaceC2776a f10707c;

    /* renamed from: d */
    private InterfaceC1930c.a f10708d;

    public PAGAppOpenAdExpressView(Context context, AbstractC2944q abstractC2944q, AdSlot adSlot, String str) {
        super(context, abstractC2944q, adSlot, str, true);
        this.f10705a = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    /* renamed from: g */
    protected void mo15298g() {
        this.f11661m = true;
        FrameLayout frameLayout = new FrameLayout(this.f11655g);
        this.f10706b = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        super.mo15298g();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    public int getDynamicShowType() {
        if (this.f11670w == null) {
            return 1;
        }
        return super.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.p164b.InterfaceC2163o
    /* renamed from: a */
    public void mo11545a(InterfaceC2152d<? extends View> interfaceC2152d, C2162n c2162n) {
        if (c2162n != null && c2162n.m11529c()) {
            m15402b(c2162n);
        }
        super.mo11545a(interfaceC2152d, c2162n);
    }

    /* renamed from: b */
    public void m15402b(final C2162n c2162n) {
        if (c2162n == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.view.PAGAppOpenAdExpressView.1
            @Override // java.lang.Runnable
            public void run() {
                PAGAppOpenAdExpressView.this.m15399c(c2162n);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m15399c(C2162n c2162n) {
        if (c2162n == null) {
            return;
        }
        if (c2162n.m11515a() != null) {
            if (this.f10705a) {
                c2162n.m11515a().setTag(C2178a.f7106f, 1);
                ((FrameLayout) c2162n.m11515a()).removeAllViews();
                FrameLayout frameLayout = (FrameLayout) c2162n.m11515a();
                this.f10706b = frameLayout;
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).gravity = 17;
                this.f10705a = false;
                return;
            }
            return;
        }
        double m11535f = c2162n.m11535f();
        double m11537g = c2162n.m11537g();
        double m11538h = c2162n.m11538h();
        double m11539i = c2162n.m11539i();
        int m18372b = C3165ad.m18372b(this.f11655g, (float) m11535f);
        int m18372b2 = C3165ad.m18372b(this.f11655g, (float) m11537g);
        int m18372b3 = C3165ad.m18372b(this.f11655g, (float) m11538h);
        int m18372b4 = C3165ad.m18372b(this.f11655g, (float) m11539i);
        C2528l.m13477b("ExpressView", "vW x vH =" + m11538h + "x" + m11539i);
        if (m11539i == 0.0d || m11538h == 0.0d) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f10706b.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(m18372b3, m18372b4);
        }
        layoutParams.width = m18372b3;
        layoutParams.height = m18372b4;
        layoutParams.topMargin = m18372b2;
        layoutParams.leftMargin = m18372b;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        this.f10706b.setLayoutParams(layoutParams);
    }

    public void setExpressVideoListenerProxy(InterfaceC1930c.a aVar) {
        this.f10708d = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: a */
    public void mo14749a() {
        InterfaceC2776a interfaceC2776a = this.f10707c;
        if (interfaceC2776a != null) {
            interfaceC2776a.mo13734a(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: b */
    public void mo14752b() {
        super.mo14752b();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: a */
    public void mo14750a(int i2) {
        super.mo14750a(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: e */
    public void mo14756e() {
        InterfaceC2776a interfaceC2776a = this.f10707c;
        if (interfaceC2776a != null) {
            interfaceC2776a.mo13736b(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.p164b.InterfaceC2156h
    /* renamed from: a */
    public void mo11426a(View view, int i2, InterfaceC2165c interfaceC2165c) {
        if (i2 != -1 && interfaceC2165c != null && i2 == 3) {
            mo14756e();
        } else {
            super.mo11426a(view, i2, interfaceC2165c);
        }
    }

    public void setTopListener(InterfaceC2776a interfaceC2776a) {
        this.f10707c = interfaceC2776a;
    }

    public FrameLayout getVideoFrameLayout() {
        return this.f10706b;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected int getRenderTimeout() {
        return C2779a.m14687a(this.f11658j, C2985o.m16727d().mo16889g(String.valueOf(this.f11658j.mo16300aZ())));
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    /* renamed from: a */
    protected void mo15400a(C2161m.a aVar) {
        aVar.m11514e(C2779a.m14695b());
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    /* renamed from: a */
    protected void mo15401a(JSONObject jSONObject) {
        C2779a.m14693a(jSONObject, this.f11658j == null ? 0 : this.f11658j.mo16300aZ());
    }
}
