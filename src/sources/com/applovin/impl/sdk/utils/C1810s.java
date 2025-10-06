package com.applovin.impl.sdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.amazon.aps.ads.util.adview.ApsAdWebViewSupportClient;
import com.applovin.impl.adview.C1496b;
import com.applovin.impl.adview.C1498d;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1787r;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1782h;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.sdk.AppLovinWebViewActivity;
import java.util.HashMap;

/* renamed from: com.applovin.impl.sdk.utils.s */
/* loaded from: classes.dex */
public class C1810s {
    /* renamed from: a */
    public static boolean m9858a(Uri uri, Context context, C1760n c1760n) {
        boolean z = false;
        if (uri == null) {
            return false;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            if (ApsAdWebViewSupportClient.MARKET_SCHEME.equals(intent.getScheme()) || (((Boolean) c1760n.m9165a(C1709b.aQQ)).booleanValue() && "play.google.com".equals(uri.getHost()))) {
                intent.setPackage("com.android.vending");
            }
            c1760n.m9142Ce().pauseForClick();
            context.startActivity(intent);
            z = true;
        } catch (Throwable th) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10032c("UriUtils", "Unable to open \"" + uri + "\".", th);
            }
            c1760n.m9156Cs().m9562d("UriUtils", "openUri:" + uri.getHost(), th);
        }
        if (!z) {
            c1760n.m9142Ce().resumeForClick();
        }
        return z;
    }

    /* renamed from: s */
    public static boolean m9860s(Uri uri) {
        return uri != null && "applovin".equalsIgnoreCase(uri.getScheme()) && "com.applovin.sdk".equalsIgnoreCase(uri.getHost()) && "/adservice/deeplink".equals(uri.getPath());
    }

    /* renamed from: a */
    public static void m9856a(Uri uri, final C1496b c1496b, final C1760n c1760n) {
        C1498d m6981qZ = c1496b.m6981qZ();
        final String queryParameter = uri.getQueryParameter("n");
        if (TextUtils.isEmpty(queryParameter)) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10036i("UriUtils", "Could not find url to load from query in original uri");
                return;
            }
            return;
        }
        String queryParameter2 = uri.getQueryParameter("load_type");
        if ("external".equalsIgnoreCase(queryParameter2)) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10033f("UriUtils", "Loading new page externally: " + queryParameter);
            }
            m9858a(Uri.parse(queryParameter), m6981qZ.getContext(), c1760n);
            C1804m.m9775c(c1496b.m6973qQ(), c1496b.getCurrentAd(), c1496b.m6980qY());
            return;
        }
        if ("internal".equalsIgnoreCase(queryParameter2)) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10033f("UriUtils", "Loading new page in WebView: " + queryParameter);
            }
            m6981qZ.loadUrl(queryParameter);
            String queryParameter3 = uri.getQueryParameter("bg_color");
            if (StringUtils.isValidString(queryParameter3)) {
                m6981qZ.setBackgroundColor(Color.parseColor(queryParameter3));
                return;
            }
            return;
        }
        if ("in_app".equalsIgnoreCase(queryParameter2)) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10033f("UriUtils", "Loading new page in slide-up webview: " + queryParameter);
            }
            c1760n.m9104BM().m8420a(new AbstractC1792a() { // from class: com.applovin.impl.sdk.utils.s.1
                @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    if (activity instanceof AppLovinWebViewActivity) {
                        ((AppLovinWebViewActivity) activity).loadUrl(queryParameter, null);
                        C1804m.m9708a(c1496b.m6973qQ(), c1496b.getCurrentAd(), c1496b.m6980qY());
                    }
                }

                @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    if (activity instanceof AppLovinWebViewActivity) {
                        C1804m.m9753b(c1496b.m6973qQ(), c1496b.getCurrentAd(), c1496b.m6980qY());
                        c1760n.m9104BM().m8421b(this);
                    }
                }
            });
            Intent intent = new Intent(C1760n.getApplicationContext(), (Class<?>) AppLovinWebViewActivity.class);
            intent.putExtra(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, c1760n.getSdkKey());
            intent.setFlags(268435456);
            C1760n.getApplicationContext().startActivity(intent);
            return;
        }
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10036i("UriUtils", "Could not find load type in original uri");
        }
    }

    /* renamed from: a */
    public static void m9857a(Uri uri, AbstractC1694e abstractC1694e, C1760n c1760n) {
        String queryParameter = uri.getQueryParameter("n");
        if (URLUtil.isValidUrl(queryParameter)) {
            c1760n.m9158Cu().m9333a(C1782h.m9338ID().m9375dd(StringUtils.appendQueryParameter(queryParameter, "clcode", abstractC1694e.getClCode())).m9368aV(false).m9371aY(Boolean.parseBoolean(uri.getQueryParameter("fire_from_webview"))).m9367IF());
            return;
        }
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10036i("UriUtils", "Could not find postback url to fire from query in original uri: " + uri);
        }
    }

    /* renamed from: t */
    public static Bundle m9861t(Uri uri) {
        Bundle bundle = new Bundle();
        for (String str : uri.getQueryParameterNames()) {
            bundle.putString(str, uri.getQueryParameter(str));
        }
        return bundle;
    }

    /* renamed from: b */
    public static void m9859b(Uri uri, AbstractC1694e abstractC1694e, C1760n c1760n) {
        String emptyIfNull = StringUtils.emptyIfNull(uri.getQueryParameter("error"));
        String emptyIfNull2 = StringUtils.emptyIfNull(uri.getQueryParameter("exception"));
        String emptyIfNull3 = StringUtils.emptyIfNull(uri.getQueryParameter("details"));
        HashMap hashMap = new HashMap();
        hashMap.put("source", emptyIfNull);
        hashMap.put("top_main_method", emptyIfNull2);
        if (abstractC1694e != null) {
            hashMap.put("details", "size=" + abstractC1694e.getSize() + ",ad_id=" + abstractC1694e.getAdIdNumber() + ",dsp=" + abstractC1694e.getDspName() + ",extra=" + emptyIfNull3);
        } else {
            hashMap.put("details", "extra=" + emptyIfNull3);
        }
        c1760n.m9156Cs().m9559a(C1787r.a.TEMPLATE_ERROR, hashMap);
    }
}
