package com.ironsource.sdk.WPAD;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.ironsource.sdk.constants.a;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b extends FrameLayout implements f {

    /* renamed from: b, reason: collision with root package name */
    private static final String f10914b = "IronSourceAdContainer";

    /* renamed from: a, reason: collision with root package name */
    private d f10915a;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10916a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10917b;

        a(String str, String str2) {
            this.f10916a = str;
            this.f10917b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = b.this;
            bVar.removeView(bVar.f10915a.getPresentingView());
            b.this.f10915a.a(this.f10916a, this.f10917b);
            b.this.f10915a = null;
        }
    }

    public b(Context context) {
        super(context);
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public b(d dVar, Context context) {
        super(context);
        setLayoutParams(new FrameLayout.LayoutParams(dVar.d().c(), dVar.d().a()));
        this.f10915a = dVar;
        addView(dVar.getPresentingView());
    }

    private void b() throws Exception {
        JSONObject jSONObject;
        try {
            jSONObject = this.f10915a.c().a().getJSONObject(com.ironsource.sdk.ISNAdView.a.f10885p).getJSONObject(com.ironsource.sdk.ISNAdView.a.f10888s);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("adViewId", this.f10915a.b());
        this.f10915a.c().a(a.g.Y, jSONObject);
    }

    public void a() throws Exception {
        d dVar = this.f10915a;
        if (dVar == null || dVar.c() == null) {
            throw new Exception("mAdPresenter or mAdPresenter.getAdViewLogic() are null");
        }
        b();
    }

    @Override // com.ironsource.sdk.WPAD.f
    public synchronized void a(String str, String str2) {
        d dVar = this.f10915a;
        if (dVar != null && dVar.c() != null && this.f10915a.getPresentingView() != null) {
            this.f10915a.c().e();
            com.ironsource.environment.thread.b.f9009a.c(new a(str, str2));
        }
    }

    @Override // com.ironsource.sdk.WPAD.f
    public void a(String str, String str2, String str3) {
        d dVar = this.f10915a;
        if (dVar == null) {
            return;
        }
        dVar.a(str, str2, str3);
    }

    @Override // com.ironsource.sdk.WPAD.f
    public void a(JSONObject jSONObject, String str, String str2) {
        this.f10915a.a(jSONObject, str, str2);
    }

    @Override // com.ironsource.sdk.WPAD.f
    public void b(JSONObject jSONObject, String str, String str2) {
        this.f10915a.b(jSONObject, str, str2);
    }

    @Override // com.ironsource.sdk.WPAD.f
    public void c(JSONObject jSONObject, String str, String str2) throws JSONException {
        this.f10915a.c(jSONObject, str, str2);
    }

    @Override // com.ironsource.sdk.WPAD.f
    public WebView getPresentingView() {
        return this.f10915a.getPresentingView();
    }

    public com.ironsource.sdk.a getSize() {
        d dVar = this.f10915a;
        return dVar != null ? dVar.d() : new com.ironsource.sdk.a();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i2) {
        Logger.i(f10914b, "onVisibilityChanged: " + i2);
        d dVar = this.f10915a;
        if (dVar == null) {
            return;
        }
        try {
            dVar.c().a(com.ironsource.sdk.ISNAdView.a.f10880k, i2, isShown());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i2) {
        Logger.i(f10914b, "onWindowVisibilityChanged: " + i2);
        d dVar = this.f10915a;
        if (dVar == null) {
            return;
        }
        try {
            dVar.c().a(com.ironsource.sdk.ISNAdView.a.f10881l, i2, isShown());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
