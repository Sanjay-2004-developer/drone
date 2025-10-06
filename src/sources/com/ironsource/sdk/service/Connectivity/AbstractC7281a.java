package com.ironsource.sdk.service.Connectivity;

import android.content.Context;
import android.os.Build;
import com.ironsource.environment.C6889c;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.service.Connectivity.a */
/* loaded from: classes3.dex */
public abstract class AbstractC7281a implements InterfaceC7283c {

    /* renamed from: a */
    private InterfaceC7282b f18549a;

    protected AbstractC7281a(JSONObject jSONObject, Context context) {
        this.f18549a = m23742a(jSONObject, context);
        Logger.m23808i("a", "created ConnectivityAdapter with strategy " + this.f18549a.getClass().getSimpleName());
    }

    /* renamed from: a */
    private InterfaceC7282b m23742a(JSONObject jSONObject, Context context) {
        if (jSONObject.optInt(C7198a.i.f17672f0) == 1) {
            return new BroadcastReceiverStrategy(this);
        }
        return (Build.VERSION.SDK_INT < 23 || !C6889c.m20535c(context, "android.permission.ACCESS_NETWORK_STATE")) ? new BroadcastReceiverStrategy(this) : new C7284d(this);
    }

    /* renamed from: a */
    public JSONObject m23743a(Context context) {
        return this.f18549a.mo23741c(context);
    }

    @Override // com.ironsource.sdk.service.Connectivity.InterfaceC7283c
    /* renamed from: a */
    public void mo23295a() {
    }

    @Override // com.ironsource.sdk.service.Connectivity.InterfaceC7283c
    /* renamed from: a */
    public void mo23296a(String str, JSONObject jSONObject) {
    }

    /* renamed from: b */
    public void m23744b() {
        this.f18549a.mo23738a();
    }

    /* renamed from: b */
    public void m23745b(Context context) {
        this.f18549a.mo23740b(context);
    }

    @Override // com.ironsource.sdk.service.Connectivity.InterfaceC7283c
    /* renamed from: b */
    public void mo23297b(String str, JSONObject jSONObject) {
    }

    /* renamed from: c */
    public void m23746c(Context context) {
        this.f18549a.mo23739a(context);
    }
}
