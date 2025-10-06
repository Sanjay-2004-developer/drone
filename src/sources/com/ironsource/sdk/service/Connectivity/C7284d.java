package com.ironsource.sdk.service.Connectivity;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.util.Log;
import com.ironsource.network.C7168c;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.service.Connectivity.d */
/* loaded from: classes3.dex */
public class C7284d implements InterfaceC7282b {

    /* renamed from: a */
    private String f18550a = "d";

    /* renamed from: b */
    private int f18551b = 23;

    /* renamed from: c */
    private final InterfaceC7283c f18552c;

    /* renamed from: d */
    private ConnectivityManager.NetworkCallback f18553d;

    /* renamed from: com.ironsource.sdk.service.Connectivity.d$a */
    class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a */
        final /* synthetic */ Context f18554a;

        a(Context context) {
            this.f18554a = context;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            if (network != null) {
                C7284d.this.f18552c.mo23296a(C7168c.m22851a(network, this.f18554a), C7168c.m22852a(this.f18554a, network));
                return;
            }
            InterfaceC7283c interfaceC7283c = C7284d.this.f18552c;
            String m22853b = C7168c.m22853b(this.f18554a);
            Context context = this.f18554a;
            interfaceC7283c.mo23296a(m22853b, C7168c.m22852a(context, C7168c.m22850a(context)));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            if (network != null) {
                C7284d.this.f18552c.mo23297b(C7168c.m22851a(network, this.f18554a), C7168c.m22852a(this.f18554a, network));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            if (network != null) {
                C7284d.this.f18552c.mo23297b(C7168c.m22851a(network, this.f18554a), C7168c.m22852a(this.f18554a, network));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            if (C7168c.m22853b(this.f18554a).equals("none")) {
                C7284d.this.f18552c.mo23295a();
            }
        }
    }

    public C7284d(InterfaceC7283c interfaceC7283c) {
        this.f18552c = interfaceC7283c;
    }

    @Override // com.ironsource.sdk.service.Connectivity.InterfaceC7282b
    /* renamed from: a */
    public void mo23738a() {
        this.f18553d = null;
    }

    @Override // com.ironsource.sdk.service.Connectivity.InterfaceC7282b
    /* renamed from: a */
    public void mo23739a(Context context) {
        ConnectivityManager connectivityManager;
        if (Build.VERSION.SDK_INT < this.f18551b || this.f18553d == null || context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return;
        }
        try {
            connectivityManager.unregisterNetworkCallback(this.f18553d);
        } catch (Exception unused) {
            Log.e(this.f18550a, "NetworkCallback for was not registered or already unregistered");
        }
    }

    @Override // com.ironsource.sdk.service.Connectivity.InterfaceC7282b
    /* renamed from: b */
    public void mo23740b(Context context) {
        if (Build.VERSION.SDK_INT >= this.f18551b) {
            mo23739a(context);
            if (C7168c.m22853b(context).equals("none")) {
                this.f18552c.mo23295a();
            }
            if (this.f18553d == null) {
                this.f18553d = new a(context);
            }
            NetworkRequest build = new NetworkRequest.Builder().addCapability(12).build();
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    connectivityManager.registerNetworkCallback(build, this.f18553d);
                }
            } catch (Exception unused) {
                Log.e(this.f18550a, "NetworkCallback was not able to register");
            }
        }
    }

    @Override // com.ironsource.sdk.service.Connectivity.InterfaceC7282b
    /* renamed from: c */
    public JSONObject mo23741c(Context context) {
        return C7168c.m22852a(context, C7168c.m22850a(context));
    }
}
