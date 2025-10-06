package com.ironsource.sdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.eventsTracker.C6918a;
import com.ironsource.sdk.Events.C7177f;
import com.ironsource.sdk.Events.C7178g;
import com.ironsource.sdk.agent.C7193b;
import com.ironsource.sdk.controller.C7226k;
import com.ironsource.sdk.service.C7289e;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONObject;
import p442q.InterfaceC8908d;
import p442q.InterfaceC8909e;

/* loaded from: classes3.dex */
public class IronSourceNetwork {

    /* renamed from: a */
    static final String f17239a = "IronSourceNetwork";

    /* renamed from: b */
    private static InterfaceC7242d f17240b;

    /* renamed from: c */
    private static InterfaceC8908d f17241c;

    /* renamed from: d */
    private static JSONObject f17242d;

    /* renamed from: a */
    private static synchronized void m22931a() throws Exception {
        synchronized (IronSourceNetwork.class) {
            if (f17240b == null) {
                throw new NullPointerException("Call initSDK first");
            }
        }
    }

    /* renamed from: a */
    private static void m22932a(Context context, JSONObject jSONObject, String str, String str2, Map<String, String> map) throws Exception {
        if (jSONObject != null) {
            C6918a m22892a = C7178g.m22892a(jSONObject);
            if (m22892a.m20654a()) {
                C7177f.m22889a(m22892a, C7178g.m22893a(context, str, str2, map));
            }
        }
    }

    public static synchronized void applyConsentInfo(JSONObject jSONObject) {
        synchronized (IronSourceNetwork.class) {
            InterfaceC7242d interfaceC7242d = f17240b;
            if (interfaceC7242d == null) {
                return;
            }
            if (jSONObject == null) {
                return;
            }
            interfaceC7242d.mo23019a(jSONObject);
        }
    }

    public static synchronized void destroyAd(C7196b c7196b) throws Exception {
        synchronized (IronSourceNetwork.class) {
            m22931a();
            f17240b.mo23004a(c7196b);
        }
    }

    public static synchronized C7226k getControllerManager() {
        C7226k mo22999a;
        synchronized (IronSourceNetwork.class) {
            mo22999a = f17240b.mo22999a();
        }
        return mo22999a;
    }

    public static InterfaceC8908d getInitListener() {
        return f17241c;
    }

    public static synchronized void getOfferWallCredits(InterfaceC8909e interfaceC8909e) throws Exception {
        synchronized (IronSourceNetwork.class) {
            m22931a();
            f17240b.mo23020a(interfaceC8909e);
        }
    }

    public static synchronized JSONObject getRawToken(Context context) {
        JSONObject m23793c;
        synchronized (IronSourceNetwork.class) {
            m23793c = C7289e.m23780d().m23793c(context);
        }
        return m23793c;
    }

    public static synchronized String getToken(Context context) {
        String m23796d;
        synchronized (IronSourceNetwork.class) {
            m23796d = C7289e.m23780d().m23796d(context);
        }
        return m23796d;
    }

    public static String getVersion() {
        return SDKUtils.getSDKVersion();
    }

    public static synchronized void initOfferWall(Map<String, String> map, InterfaceC8909e interfaceC8909e) throws Exception {
        synchronized (IronSourceNetwork.class) {
            m22931a();
            f17240b.mo23018a(map, interfaceC8909e);
        }
    }

    public static synchronized void initSDK(Context context, String str, String str2, Map<String, String> map) {
        synchronized (IronSourceNetwork.class) {
            if (TextUtils.isEmpty(str)) {
                Logger.m23806e(f17239a, "applicationKey is NULL");
                return;
            }
            if (f17240b == null) {
                SDKUtils.setInitSDKParams(map);
                try {
                    m22932a(context, SDKUtils.getNetworkConfiguration().optJSONObject("events"), str2, str, map);
                } catch (Exception e2) {
                    Logger.m23806e(f17239a, "Failed to init event tracker: " + e2.getMessage());
                }
                f17240b = C7193b.m22982a(context, str, str2);
                applyConsentInfo(f17242d);
            }
        }
    }

    public static synchronized boolean isAdAvailableForInstance(C7196b c7196b) {
        synchronized (IronSourceNetwork.class) {
            InterfaceC7242d interfaceC7242d = f17240b;
            if (interfaceC7242d == null) {
                return false;
            }
            return interfaceC7242d.mo23028b(c7196b);
        }
    }

    public static synchronized void loadAd(C7196b c7196b, Map<String, String> map) throws Exception {
        synchronized (IronSourceNetwork.class) {
            m22931a();
            f17240b.mo23005a(c7196b, map);
        }
    }

    public static synchronized void loadAdView(Activity activity, C7196b c7196b, Map<String, String> map) throws Exception {
        synchronized (IronSourceNetwork.class) {
            m22931a();
            f17240b.mo23023b(activity, c7196b, map);
        }
    }

    public static void onPause(Activity activity) {
        InterfaceC7242d interfaceC7242d = f17240b;
        if (interfaceC7242d == null) {
            return;
        }
        interfaceC7242d.onPause(activity);
    }

    public static void onResume(Activity activity) {
        InterfaceC7242d interfaceC7242d = f17240b;
        if (interfaceC7242d == null) {
            return;
        }
        interfaceC7242d.onResume(activity);
    }

    public static synchronized void release(Activity activity) {
        synchronized (IronSourceNetwork.class) {
            InterfaceC7242d interfaceC7242d = f17240b;
            if (interfaceC7242d == null) {
                return;
            }
            interfaceC7242d.mo23000a(activity);
        }
    }

    public static synchronized void setInitListener(InterfaceC8908d interfaceC8908d) {
        synchronized (IronSourceNetwork.class) {
            f17241c = interfaceC8908d;
        }
    }

    public static synchronized void showAd(Activity activity, C7196b c7196b, Map<String, String> map) throws Exception {
        synchronized (IronSourceNetwork.class) {
            m22931a();
            f17240b.mo23001a(activity, c7196b, map);
        }
    }

    public static synchronized void showOfferWall(Activity activity, Map<String, String> map) throws Exception {
        synchronized (IronSourceNetwork.class) {
            m22931a();
            f17240b.mo23002a(activity, map);
        }
    }

    public static synchronized void updateConsentInfo(JSONObject jSONObject) {
        synchronized (IronSourceNetwork.class) {
            f17242d = jSONObject;
            applyConsentInfo(jSONObject);
        }
    }

    public static synchronized void updateMetadata(JSONObject jSONObject) {
        synchronized (IronSourceNetwork.class) {
            C7289e.m23780d().m23792b(jSONObject);
        }
    }
}
