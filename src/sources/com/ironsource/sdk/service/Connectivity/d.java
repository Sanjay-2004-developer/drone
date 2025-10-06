package com.ironsource.sdk.service.Connectivity;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.util.Log;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class d implements b {

    /* renamed from: a, reason: collision with root package name */
    private String f11937a = "d";

    /* renamed from: b, reason: collision with root package name */
    private int f11938b = 23;

    /* renamed from: c, reason: collision with root package name */
    private final c f11939c;

    /* renamed from: d, reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f11940d;

    class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f11941a;

        a(Context context) {
            this.f11941a = context;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            if (network != null) {
                d.this.f11939c.a(com.ironsource.network.c.a(network, this.f11941a), com.ironsource.network.c.a(this.f11941a, network));
                return;
            }
            c cVar = d.this.f11939c;
            String b2 = com.ironsource.network.c.b(this.f11941a);
            Context context = this.f11941a;
            cVar.a(b2, com.ironsource.network.c.a(context, com.ironsource.network.c.a(context)));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            if (network != null) {
                d.this.f11939c.b(com.ironsource.network.c.a(network, this.f11941a), com.ironsource.network.c.a(this.f11941a, network));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            if (network != null) {
                d.this.f11939c.b(com.ironsource.network.c.a(network, this.f11941a), com.ironsource.network.c.a(this.f11941a, network));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            if (com.ironsource.network.c.b(this.f11941a).equals("none")) {
                d.this.f11939c.a();
            }
        }
    }

    public d(c cVar) {
        this.f11939c = cVar;
    }

    @Override // com.ironsource.sdk.service.Connectivity.b
    public void a() {
        this.f11940d = null;
    }

    @Override // com.ironsource.sdk.service.Connectivity.b
    public void a(Context context) {
        ConnectivityManager connectivityManager;
        if (Build.VERSION.SDK_INT < this.f11938b || this.f11940d == null || context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return;
        }
        try {
            connectivityManager.unregisterNetworkCallback(this.f11940d);
        } catch (Exception unused) {
            Log.e(this.f11937a, "NetworkCallback for was not registered or already unregistered");
        }
    }

    @Override // com.ironsource.sdk.service.Connectivity.b
    public void b(Context context) {
        if (Build.VERSION.SDK_INT >= this.f11938b) {
            a(context);
            if (com.ironsource.network.c.b(context).equals("none")) {
                this.f11939c.a();
            }
            if (this.f11940d == null) {
                this.f11940d = new a(context);
            }
            NetworkRequest build = new NetworkRequest.Builder().addCapability(12).build();
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    connectivityManager.registerNetworkCallback(build, this.f11940d);
                }
            } catch (Exception unused) {
                Log.e(this.f11937a, "NetworkCallback was not able to register");
            }
        }
    }

    @Override // com.ironsource.sdk.service.Connectivity.b
    public JSONObject c(Context context) {
        return com.ironsource.network.c.a(context, com.ironsource.network.c.a(context));
    }
}
