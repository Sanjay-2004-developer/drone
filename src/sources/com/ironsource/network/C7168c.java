package com.ironsource.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: com.ironsource.network.c */
/* loaded from: classes3.dex */
public class C7168c {
    /* renamed from: a */
    public static Network m22850a(Context context) {
        if (context == null) {
            return null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (Build.VERSION.SDK_INT >= 23 && connectivityManager != null) {
            try {
                return connectivityManager.getActiveNetwork();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m22851a(Network network, Context context) {
        if (context == null) {
            return "none";
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (network == null || connectivityManager == null) {
            return "none";
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities == null) {
                return m22855c(context);
            }
            return networkCapabilities.hasTransport(1) ? C7167b.f17126b : networkCapabilities.hasTransport(0) ? C7167b.f17125a : m22855c(context);
        } catch (Exception e2) {
            e2.printStackTrace();
            return "none";
        }
    }

    /* renamed from: a */
    public static JSONObject m22852a(Context context, Network network) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        if (Build.VERSION.SDK_INT >= 23 && network != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) != null) {
                    jSONObject.put("networkCapabilities", networkCapabilities.toString());
                    jSONObject.put("downloadSpeed", networkCapabilities.getLinkDownstreamBandwidthKbps());
                    jSONObject.put("uploadSpeed", networkCapabilities.getLinkUpstreamBandwidthKbps());
                    jSONObject.put("hasVPN", m22856d(context));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return jSONObject;
    }

    /* renamed from: b */
    public static String m22853b(Context context) {
        return Build.VERSION.SDK_INT >= 23 ? m22851a(m22850a(context), context) : m22855c(context);
    }

    /* renamed from: b */
    private static String m22854b(Context context, Network network) {
        NetworkCapabilities networkCapabilities;
        if (Build.VERSION.SDK_INT >= 23 && network != null && context != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) == null) {
                    return "";
                }
                if (networkCapabilities.hasTransport(1)) {
                    return C7167b.f17126b;
                }
                if (networkCapabilities.hasTransport(0)) {
                    return C7167b.f17131g;
                }
                if (networkCapabilities.hasTransport(4)) {
                    return "vpn";
                }
                if (networkCapabilities.hasTransport(3)) {
                    return C7167b.f17129e;
                }
                if (networkCapabilities.hasTransport(5)) {
                    return C7167b.f17132h;
                }
                if (networkCapabilities.hasTransport(6)) {
                    return C7167b.f17133i;
                }
                if (networkCapabilities.hasTransport(2)) {
                    return C7167b.f17128d;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return "";
    }

    /* renamed from: c */
    private static String m22855c(Context context) {
        String m22841a = C7167b.m22841a(context);
        return TextUtils.isEmpty(m22841a) ? "none" : m22841a;
    }

    /* renamed from: d */
    public static boolean m22856d(Context context) {
        return m22854b(context, m22850a(context)).equals("vpn");
    }
}
