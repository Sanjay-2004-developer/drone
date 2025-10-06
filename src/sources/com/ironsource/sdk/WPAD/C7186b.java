package com.ironsource.sdk.WPAD;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.ironsource.environment.thread.C6911b;
import com.ironsource.sdk.C7191a;
import com.ironsource.sdk.ISNAdView.C7180a;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.WPAD.b */
/* loaded from: classes3.dex */
public class C7186b extends FrameLayout implements InterfaceC7190f {

    /* renamed from: b */
    private static final String f17243b = "IronSourceAdContainer";

    /* renamed from: a */
    private C7188d f17244a;

    /* renamed from: com.ironsource.sdk.WPAD.b$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f17245a;

        /* renamed from: b */
        final /* synthetic */ String f17246b;

        a(String str, String str2) {
            this.f17245a = str;
            this.f17246b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7186b c7186b = C7186b.this;
            c7186b.removeView(c7186b.f17244a.getPresentingView());
            C7186b.this.f17244a.mo22938a(this.f17245a, this.f17246b);
            C7186b.this.f17244a = null;
        }
    }

    public C7186b(Context context) {
        super(context);
    }

    public C7186b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public C7186b(C7188d c7188d, Context context) {
        super(context);
        setLayoutParams(new FrameLayout.LayoutParams(c7188d.m22960d().m22977c(), c7188d.m22960d().m22975a()));
        this.f17244a = c7188d;
        addView(c7188d.getPresentingView());
    }

    /* renamed from: b */
    private void m22936b() throws Exception {
        JSONObject jSONObject;
        try {
            jSONObject = this.f17244a.m22959c().m22910a().getJSONObject(C7180a.f17208p).getJSONObject(C7180a.f17211s);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("adViewId", this.f17244a.m22957b());
        this.f17244a.m22959c().m22916a(C7198a.g.f17509Y, jSONObject);
    }

    /* renamed from: a */
    public void m22937a() throws Exception {
        C7188d c7188d = this.f17244a;
        if (c7188d == null || c7188d.m22959c() == null) {
            throw new Exception("mAdPresenter or mAdPresenter.getAdViewLogic() are null");
        }
        m22936b();
    }

    @Override // com.ironsource.sdk.WPAD.InterfaceC7190f
    /* renamed from: a */
    public synchronized void mo22938a(String str, String str2) {
        C7188d c7188d = this.f17244a;
        if (c7188d != null && c7188d.m22959c() != null && this.f17244a.getPresentingView() != null) {
            this.f17244a.m22959c().m22922e();
            C6911b.f14902a.m20641c(new a(str, str2));
        }
    }

    @Override // com.ironsource.sdk.WPAD.InterfaceC7190f
    /* renamed from: a */
    public void mo22939a(String str, String str2, String str3) {
        C7188d c7188d = this.f17244a;
        if (c7188d == null) {
            return;
        }
        c7188d.mo22939a(str, str2, str3);
    }

    @Override // com.ironsource.sdk.WPAD.InterfaceC7190f
    /* renamed from: a */
    public void mo22940a(JSONObject jSONObject, String str, String str2) {
        this.f17244a.mo22940a(jSONObject, str, str2);
    }

    @Override // com.ironsource.sdk.WPAD.InterfaceC7190f
    /* renamed from: b */
    public void mo22941b(JSONObject jSONObject, String str, String str2) {
        this.f17244a.mo22941b(jSONObject, str, str2);
    }

    @Override // com.ironsource.sdk.WPAD.InterfaceC7190f
    /* renamed from: c */
    public void mo22942c(JSONObject jSONObject, String str, String str2) throws JSONException {
        this.f17244a.mo22942c(jSONObject, str, str2);
    }

    @Override // com.ironsource.sdk.WPAD.InterfaceC7190f
    public WebView getPresentingView() {
        return this.f17244a.getPresentingView();
    }

    public C7191a getSize() {
        C7188d c7188d = this.f17244a;
        return c7188d != null ? c7188d.m22960d() : new C7191a();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i2) {
        Logger.m23808i(f17243b, "onVisibilityChanged: " + i2);
        C7188d c7188d = this.f17244a;
        if (c7188d == null) {
            return;
        }
        try {
            c7188d.m22959c().m22913a(C7180a.f17203k, i2, isShown());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i2) {
        Logger.m23808i(f17243b, "onWindowVisibilityChanged: " + i2);
        C7188d c7188d = this.f17244a;
        if (c7188d == null) {
            return;
        }
        try {
            c7188d.m22959c().m22913a(C7180a.f17204l, i2, isShown());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
