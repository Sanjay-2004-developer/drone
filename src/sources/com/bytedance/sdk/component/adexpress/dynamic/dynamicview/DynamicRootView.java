package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2198b;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2219d;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2249e;
import com.bytedance.sdk.component.adexpress.dynamic.p167a.C2180b;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2203e;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2204f;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.dynamic.p171d.InterfaceC2220a;
import com.bytedance.sdk.component.adexpress.p164b.C2161m;
import com.bytedance.sdk.component.adexpress.p164b.C2162n;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2159k;
import com.bytedance.sdk.component.adexpress.theme.InterfaceC2278a;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class DynamicRootView extends FrameLayout implements InterfaceC2219d, InterfaceC2278a {

    /* renamed from: a */
    protected final C2162n f7438a;

    /* renamed from: b */
    boolean f7439b;

    /* renamed from: c */
    public View f7440c;

    /* renamed from: d */
    private InterfaceC2159k f7441d;

    /* renamed from: e */
    private DynamicBaseWidget f7442e;

    /* renamed from: f */
    private InterfaceC2220a f7443f;

    /* renamed from: g */
    private ThemeStatusBroadcastReceiver f7444g;

    /* renamed from: h */
    private InterfaceC2198b f7445h;

    /* renamed from: i */
    private ViewGroup f7446i;

    /* renamed from: j */
    private int f7447j;

    /* renamed from: k */
    private List<InterfaceC2208c> f7448k;

    /* renamed from: l */
    private InterfaceC2249e f7449l;

    /* renamed from: m */
    private int f7450m;

    /* renamed from: n */
    private int f7451n;

    /* renamed from: o */
    private C2161m f7452o;

    /* renamed from: p */
    private Context f7453p;

    /* renamed from: q */
    private String f7454q;

    /* renamed from: r */
    private Map<Integer, String> f7455r;

    public DynamicRootView(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, C2161m c2161m, InterfaceC2220a interfaceC2220a) {
        super(context);
        this.f7446i = null;
        this.f7447j = 0;
        this.f7448k = new ArrayList();
        this.f7450m = 0;
        this.f7451n = 0;
        this.f7453p = context;
        C2162n c2162n = new C2162n();
        this.f7438a = c2162n;
        c2162n.m11518a(2);
        this.f7443f = interfaceC2220a;
        interfaceC2220a.mo12048a(this);
        this.f7444g = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.m12147a(this);
        this.f7439b = z;
        this.f7452o = c2161m;
    }

    public String getBgColor() {
        return this.f7454q;
    }

    public void setBgColor(String str) {
        this.f7454q = str;
    }

    public void setRenderListener(InterfaceC2159k interfaceC2159k) {
        this.f7441d = interfaceC2159k;
        this.f7443f.mo12049a(interfaceC2159k);
    }

    /* renamed from: a */
    public void m12085a(C2206h c2206h, int i2) {
        this.f7442e = m12082a(c2206h, this, i2);
        this.f7438a.m11521a(true);
        this.f7438a.m11516a(this.f7442e.f7398e);
        this.f7438a.m11523b(this.f7442e.f7399f);
        this.f7438a.m11519a(this.f7440c);
        this.f7441d.mo11452a(this.f7438a);
    }

    /* renamed from: a */
    public DynamicBaseWidget m12082a(C2206h c2206h, ViewGroup viewGroup, int i2) {
        if (c2206h == null) {
            return null;
        }
        List<C2206h> m11964k = c2206h.m11964k();
        DynamicBaseWidget m11632a = C2180b.m11632a(this.f7453p, this, c2206h);
        if (m11632a instanceof DynamicUnKnowView) {
            m12084a(i2 == 3 ? 128 : 118);
            return null;
        }
        m12081a(c2206h);
        m11632a.m12064c();
        if (viewGroup != null) {
            viewGroup.addView(m11632a);
            m12080a(viewGroup, c2206h);
        }
        if (m11964k == null || m11964k.size() <= 0) {
            return null;
        }
        Iterator<C2206h> it = m11964k.iterator();
        while (it.hasNext()) {
            m12082a(it.next(), m11632a, i2);
        }
        return m11632a;
    }

    /* renamed from: a */
    private void m12081a(C2206h c2206h) {
        C2204f m11700e;
        C2203e m11963j = c2206h.m11963j();
        if (m11963j == null || (m11700e = m11963j.m11700e()) == null) {
            return;
        }
        this.f7438a.m11526b(m11700e.m11748aF());
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.f7455r;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> map) {
        this.f7455r = map;
    }

    /* renamed from: a */
    private void m12080a(ViewGroup viewGroup, C2206h c2206h) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = (ViewGroup) viewGroup.getParent()) == null || !c2206h.m11975v()) {
            return;
        }
        viewGroup2.setClipChildren(false);
        viewGroup2.setClipToPadding(false);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
        if (viewGroup3 != null) {
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    /* renamed from: a */
    public void m12083a(double d2, double d3, double d4, double d5, float f2) {
        this.f7438a.m11527c(d2);
        this.f7438a.m11531d(d3);
        this.f7438a.m11534e(d4);
        this.f7438a.m11536f(d5);
        this.f7438a.m11517a(f2);
        this.f7438a.m11524b(f2);
        this.f7438a.m11528c(f2);
        this.f7438a.m11532d(f2);
    }

    /* renamed from: a */
    public void m12084a(int i2) {
        this.f7438a.m11521a(false);
        this.f7438a.m11525b(i2);
        this.f7441d.mo11452a(this.f7438a);
    }

    public void setMuteListener(InterfaceC2198b interfaceC2198b) {
        this.f7445h = interfaceC2198b;
    }

    public void setDislikeView(View view) {
        this.f7443f.mo12050b(view);
    }

    public InterfaceC2159k getRenderListener() {
        return this.f7441d;
    }

    public InterfaceC2220a getDynamicClickListener() {
        return this.f7443f;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.InterfaceC2278a
    /* renamed from: b */
    public void mo12086b(int i2) {
        DynamicBaseWidget dynamicBaseWidget = this.f7442e;
        if (dynamicBaseWidget == null) {
            return;
        }
        dynamicBaseWidget.m12061a(i2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2219d
    /* renamed from: a */
    public void mo12046a(CharSequence charSequence, int i2, int i3, boolean z) {
        for (int i4 = 0; i4 < this.f7448k.size(); i4++) {
            if (this.f7448k.get(i4) != null) {
                this.f7448k.get(i4).mo11976a(charSequence, i2 == 1, i3, z);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2219d
    public void setSoundMute(boolean z) {
        InterfaceC2198b interfaceC2198b = this.f7445h;
        if (interfaceC2198b != null) {
            interfaceC2198b.setSoundMute(z);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2219d
    public void setTimeUpdate(int i2) {
        this.f7449l.setTimeUpdate(i2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2219d
    /* renamed from: f */
    public void mo12047f() {
        try {
            this.f7449l.mo12098a();
        } catch (Exception unused) {
        }
    }

    public ViewGroup getTimeOut() {
        return this.f7446i;
    }

    public void setTimeOut(ViewGroup viewGroup) {
        this.f7446i = viewGroup;
    }

    public int getTimedown() {
        return this.f7447j;
    }

    public void setTimedown(int i2) {
        this.f7447j = i2;
    }

    public List<InterfaceC2208c> getTimeOutListener() {
        return this.f7448k;
    }

    public void setTimeOutListener(InterfaceC2208c interfaceC2208c) {
        this.f7448k.add(interfaceC2208c);
    }

    public void setVideoListener(InterfaceC2249e interfaceC2249e) {
        this.f7449l = interfaceC2249e;
    }

    public int getScoreCountWithIcon() {
        return this.f7451n;
    }

    public void setScoreCountWithIcon(int i2) {
        this.f7451n = i2;
    }

    public int getLogoUnionHeight() {
        return this.f7450m;
    }

    public void setLogoUnionHeight(int i2) {
        this.f7450m = i2;
    }

    public C2161m getRenderRequest() {
        return this.f7452o;
    }
}
