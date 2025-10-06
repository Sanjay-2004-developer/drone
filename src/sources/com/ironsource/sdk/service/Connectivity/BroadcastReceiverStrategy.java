package com.ironsource.sdk.service.Connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.ironsource.network.C7168c;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BroadcastReceiverStrategy implements InterfaceC7282b {

    /* renamed from: a */
    private final InterfaceC7283c f18546a;

    /* renamed from: b */
    private BroadcastReceiver f18547b = new BroadcastReceiver() { // from class: com.ironsource.sdk.service.Connectivity.BroadcastReceiverStrategy.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String m22853b = C7168c.m22853b(context);
            if (m22853b.equals("none")) {
                BroadcastReceiverStrategy.this.f18546a.mo23295a();
            } else {
                BroadcastReceiverStrategy.this.f18546a.mo23296a(m22853b, new JSONObject());
            }
        }
    };

    public BroadcastReceiverStrategy(InterfaceC7283c interfaceC7283c) {
        this.f18546a = interfaceC7283c;
    }

    @Override // com.ironsource.sdk.service.Connectivity.InterfaceC7282b
    /* renamed from: a */
    public void mo23738a() {
        this.f18547b = null;
    }

    @Override // com.ironsource.sdk.service.Connectivity.InterfaceC7282b
    /* renamed from: a */
    public void mo23739a(Context context) {
        try {
            context.unregisterReceiver(this.f18547b);
        } catch (IllegalArgumentException unused) {
        } catch (Exception e2) {
            Log.e("ContentValues", "unregisterConnectionReceiver - " + e2);
        }
    }

    @Override // com.ironsource.sdk.service.Connectivity.InterfaceC7282b
    /* renamed from: b */
    public void mo23740b(Context context) {
        try {
            context.registerReceiver(this.f18547b, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ironsource.sdk.service.Connectivity.InterfaceC7282b
    /* renamed from: c */
    public JSONObject mo23741c(Context context) {
        return new JSONObject();
    }
}
