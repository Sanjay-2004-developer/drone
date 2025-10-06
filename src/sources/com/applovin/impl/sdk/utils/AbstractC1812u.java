package com.applovin.impl.sdk.utils;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.icu.util.VersionInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.Toast;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.applovin.exoplayer2.C0893ak;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.mediation.p096e.C1637c;
import com.applovin.impl.p075b.C1521a;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C1687ab;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p101ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p101ad.C1693d;
import com.applovin.impl.sdk.p101ad.C1695f;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1714a;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import com.ironsource.sdk.constants.C7198a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.NetworkInterface;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.utils.u */
/* loaded from: classes.dex */
public abstract class AbstractC1812u {
    private static final String[] aWn = {" second ago", " minute ago", " hour ago", " day ago", " week ago", " month ago"};
    private static final String[] aWo = {" seconds ago", " minutes ago", " hours ago", " days ago", " weeks ago", " months ago"};
    private static final String[] aWp = {ApsMetricsDataMap.APSMETRICS_FIELD_SDK, ApsMetricsDataMap.APSMETRICS_FIELD_METRICS, ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "d", "w", "mth"};
    private static final int[] aWq = {60, 60, 24, 7, 4, 12};
    private static final DecimalFormat aWr = new DecimalFormat();
    private static Boolean aWs;
    private static Boolean aWt;

    /* renamed from: com.applovin.impl.sdk.utils.u$a */
    public interface a {
        void onCachedResourcesChecked(boolean z);
    }

    /* renamed from: A */
    public static float m9869A(float f2) {
        return f2 * 1000.0f;
    }

    /* renamed from: E */
    public static boolean m9873E(long j2, long j3) {
        return (j2 & j3) != 0;
    }

    /* renamed from: LC */
    public static int m9876LC() {
        return 2015001;
    }

    /* renamed from: LE */
    public static void m9878LE() {
    }

    /* renamed from: LF */
    public static void m9879LF() {
    }

    /* renamed from: bY */
    public static double m9947bY(long j2) {
        return j2 / 1000.0d;
    }

    /* renamed from: bZ */
    public static long m9948bZ(long j2) {
        return j2 * 8;
    }

    /* renamed from: ca */
    public static double m9954ca(long j2) {
        return j2 / 1024.0d;
    }

    /* renamed from: gX */
    public static int m9965gX(int i2) {
        return i2 * 1024;
    }

    /* renamed from: Lw */
    public static boolean m9881Lw() {
        Context applicationContext = C1760n.getApplicationContext();
        if (applicationContext != null) {
            return C1796e.m9639X(applicationContext).m9641dy("applovin.sdk.verbose_logging");
        }
        return false;
    }

    /* renamed from: ae */
    public static boolean m9929ae(Context context) {
        if (context == null) {
            context = C1760n.getApplicationContext();
        }
        if (context != null) {
            return C1796e.m9639X(context).m9642e("applovin.sdk.verbose_logging", false);
        }
        return false;
    }

    /* renamed from: dD */
    public static String m9958dD(String str) {
        return (str == null || str.length() <= 4) ? "NOKEY" : str.substring(str.length() - 4);
    }

    /* renamed from: b */
    public static String m9941b(Map<String, String> map, boolean z) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            TreeMap treeMap = new TreeMap(new Comparator<String>() { // from class: com.applovin.impl.sdk.utils.u.1
                @Override // java.util.Comparator
                /* renamed from: M, reason: merged with bridge method [inline-methods] */
                public int compare(String str, String str2) {
                    return str.compareToIgnoreCase(str2);
                }
            });
            treeMap.putAll(map);
            map = treeMap;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append(C7198a.i.f17665c);
            }
            String value = entry.getValue();
            if (value instanceof String) {
                String str = value;
                if (str.contains(C7198a.i.f17665c)) {
                    value = str.replace(C7198a.i.f17665c, "%26");
                }
            }
            sb.append((Object) entry.getKey());
            sb.append('=');
            sb.append((Object) value);
        }
        return sb.toString();
    }

    /* renamed from: s */
    public static Map<String, String> m9971s(Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                hashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return hashMap;
    }

    /* renamed from: d */
    public static boolean m9957d(String str, List<String> list) {
        return StringUtils.startsWithAtLeastOnePrefix(str, list);
    }

    /* renamed from: U */
    public static int m9897U(JSONObject jSONObject) {
        int i2 = JsonUtils.getInt(jSONObject, "video_completion_percent", -1);
        if (i2 < 0 || i2 > 100) {
            return 95;
        }
        return i2;
    }

    /* renamed from: N */
    public static long m9887N(C1760n c1760n) {
        long longValue = ((Long) c1760n.m9165a(C1709b.aQg)).longValue();
        long longValue2 = ((Long) c1760n.m9165a(C1709b.aQh)).longValue();
        long currentTimeMillis = System.currentTimeMillis();
        return (longValue <= 0 || longValue2 <= 0) ? currentTimeMillis : currentTimeMillis + (longValue - longValue2);
    }

    /* renamed from: a */
    public static void m9921a(String str, String str2, Map<String, Object> map) {
        if (map.containsKey(str)) {
            map.put(str2, map.get(str));
            map.remove(str);
        }
    }

    /* renamed from: B */
    private static long m9871B(float f2) {
        return Math.round(f2);
    }

    /* renamed from: C */
    public static long m9872C(float f2) {
        return m9871B(m9869A(f2));
    }

    /* renamed from: i */
    public static String m9967i(long j2, boolean z) {
        String[] strArr = z ? aWn : aWp;
        String[] strArr2 = z ? aWo : aWp;
        long currentTimeMillis = (System.currentTimeMillis() - j2) / 1000;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            int i3 = aWq[i2];
            if (currentTimeMillis < i3) {
                if (currentTimeMillis <= 0) {
                    return z ? "just now" : "now";
                }
                Object[] objArr = new Object[2];
                if (currentTimeMillis == 1) {
                    objArr[0] = Long.valueOf(currentTimeMillis);
                    objArr[1] = strArr[i2];
                    return String.format("%d%s", objArr);
                }
                objArr[0] = Long.valueOf(currentTimeMillis);
                objArr[1] = strArr2[i2];
                return String.format("%d%s", objArr);
            }
            currentTimeMillis /= i3;
        }
        return z ? "just now" : "now";
    }

    /* renamed from: a */
    public static double m9898a(String str, double d2) {
        try {
            return Double.parseDouble(str);
        } catch (Throwable th) {
            C1820x.m10027e("Utils", "Failed to parse double from String: " + str, th);
            return d2;
        }
    }

    /* renamed from: a */
    public static String m9905a(Uri uri, String str, C1760n c1760n) {
        if (((Boolean) c1760n.m9165a(C1709b.aLX)).booleanValue()) {
            List<String> m9178b = c1760n.m9178b(C1709b.aLO);
            String lastPathSegment = uri.getLastPathSegment();
            if (m9178b.contains(lastPathSegment)) {
                return lastPathSegment;
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = uri.getQueryParameterNames().iterator();
        while (it.hasNext()) {
            String queryParameter = uri.getQueryParameter(it.next());
            if (StringUtils.isValidString(queryParameter)) {
                arrayList.add(queryParameter);
            }
        }
        arrayList.addAll(uri.getPathSegments());
        String encodeUriString = StringUtils.encodeUriString(TextUtils.join("_", arrayList));
        Integer num = (Integer) c1760n.m9165a(C1709b.aLP);
        int length = StringUtils.emptyIfNull(encodeUriString).length() + StringUtils.emptyIfNull(str).length();
        if (length > num.intValue() && StringUtils.isValidString(encodeUriString)) {
            encodeUriString = encodeUriString.substring(length - num.intValue());
        }
        if (!StringUtils.isValidString(encodeUriString) || !StringUtils.isValidString(str)) {
            return encodeUriString;
        }
        return str + encodeUriString;
    }

    /* renamed from: N */
    public static void m9888N(String str, String str2) {
        if (str == null || str.length() <= m9965gX(8)) {
            return;
        }
        C1820x.m10021F(str2, "Provided custom data parameter longer than supported (" + str.length() + " bytes, " + m9965gX(8) + " maximum)");
    }

    /* renamed from: cb */
    public static double m9955cb(long j2) {
        return m9954ca(m9948bZ(j2));
    }

    /* renamed from: a */
    public static Activity m9899a(View view, C1760n c1760n) {
        if (view == null) {
            return null;
        }
        int i2 = 0;
        while (i2 < 1000) {
            i2++;
            try {
                Context context = view.getContext();
                if (context instanceof Activity) {
                    return (Activity) context;
                }
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } catch (Throwable th) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10032c("Utils", "Encountered error while retrieving activity from view", th);
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m9919a(String str, MaxAdFormat maxAdFormat, JSONObject jSONObject, C1760n c1760n) {
        if (jSONObject.has("no_fill_reason")) {
            Object object = JsonUtils.getObject(jSONObject, "no_fill_reason", new Object());
            StringBuilder sb = new StringBuilder("\n**************************************************\nNO FILL received:\n..ID: \"");
            sb.append(str);
            sb.append("\"\n..FORMAT: \"");
            sb.append(maxAdFormat != null ? maxAdFormat.getLabel() : "None");
            sb.append("\"\n..SDK KEY: \"");
            sb.append(c1760n.getSdkKey());
            sb.append("\"\n..PACKAGE NAME: \"");
            sb.append(C1760n.getApplicationContext().getPackageName());
            sb.append("\"\n..Reason: ");
            sb.append(object);
            sb.append("\n**************************************************\n");
            String sb2 = sb.toString();
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10036i("AppLovinSdk", sb2);
            }
        }
    }

    /* renamed from: a */
    public static AppLovinAd m9901a(AppLovinAd appLovinAd, C1760n c1760n) {
        if (!(appLovinAd instanceof C1695f)) {
            return appLovinAd;
        }
        C1695f c1695f = (C1695f) appLovinAd;
        AppLovinAd dequeueAd = c1760n.m9096BD().dequeueAd(c1695f.getAdZone());
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10033f("Utils", "Dequeued ad for dummy ad: " + dequeueAd);
        }
        if (dequeueAd != null) {
            c1695f.m8639e(dequeueAd);
            ((AppLovinAdImpl) dequeueAd).setDummyAd(c1695f);
            return dequeueAd;
        }
        return c1695f.m8637HB();
    }

    /* renamed from: l */
    public static C1693d m9969l(JSONObject jSONObject, C1760n c1760n) {
        return C1693d.m8535a(AppLovinAdSize.fromString(JsonUtils.getString(jSONObject, "ad_size", null)), AppLovinAdType.fromString(JsonUtils.getString(jSONObject, "ad_type", null)), JsonUtils.getString(jSONObject, AdColonyAdapterUtils.KEY_ZONE_ID, null), true, JsonUtils.getBoolean(jSONObject, "is_direct_sold", false).booleanValue());
    }

    /* renamed from: b */
    public static Field m9942b(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Class superclass = cls.getSuperclass();
            if (superclass == null) {
                return null;
            }
            return m9942b(superclass, str);
        }
    }

    /* renamed from: c */
    public static String m9949c(Class cls, String str) {
        try {
            Field m9942b = m9942b(cls, str);
            m9942b.setAccessible(true);
            return (String) m9942b.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static List<C1714a> m9907a(String str, JSONObject jSONObject, String str2, String str3, C1760n c1760n) {
        return m9908a(str, jSONObject, str2, null, str3, c1760n);
    }

    /* renamed from: a */
    public static List<C1714a> m9908a(String str, JSONObject jSONObject, String str2, Map<String, String> map, String str3, C1760n c1760n) {
        return m9909a(str, jSONObject, str2, map, str3, null, false, c1760n);
    }

    /* renamed from: a */
    public static List<C1714a> m9909a(String str, JSONObject jSONObject, String str2, Map<String, String> map, String str3, Map<String, String> map2, boolean z, C1760n c1760n) {
        if (map == null) {
            map = new HashMap<>(1);
        }
        Map<String, String> map3 = map;
        map3.put("{CLCODE}", str2);
        return m9910a(str, jSONObject, map3, str3, map2, z, c1760n);
    }

    /* renamed from: a */
    public static List<C1714a> m9910a(String str, JSONObject jSONObject, Map<String, String> map, String str2, Map<String, String> map2, boolean z, C1760n c1760n) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, str, new JSONObject());
        ArrayList arrayList = new ArrayList(jSONObject2.length() + 1);
        if (StringUtils.isValidString(str2)) {
            arrayList.add(new C1714a(str2, null, map2, z));
        }
        if (jSONObject2.length() > 0) {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                try {
                    String next = keys.next();
                    if (!TextUtils.isEmpty(next)) {
                        String optString = jSONObject2.optString(next);
                        String replace = StringUtils.replace(next, map);
                        if (!TextUtils.isEmpty(optString)) {
                            optString = StringUtils.replace(optString, map);
                        }
                        arrayList.add(new C1714a(replace, optString, map2, z));
                    }
                } catch (Throwable th) {
                    c1760n.m9105BN();
                    if (C1820x.m10022Fn()) {
                        c1760n.m9105BN().m10032c("Utils", "Failed to create and add postback url.", th);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static boolean m9925a(View view, Activity activity) {
        if (activity != null && view != null) {
            Window window = activity.getWindow();
            if (window != null) {
                return m9952c(view, window.getDecorView());
            }
            View findViewById = activity.findViewById(R.id.content);
            if (findViewById != null) {
                return m9952c(view, findViewById.getRootView());
            }
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m9952c(View view, View view2) {
        if (view == view2) {
            return true;
        }
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                if (m9952c(view, viewGroup.getChildAt(i2))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: A */
    public static View m9870A(View view) {
        View rootView;
        if (view == null || (rootView = view.getRootView()) == null) {
            return null;
        }
        View findViewById = rootView.findViewById(R.id.content);
        return findViewById != null ? findViewById : rootView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static void m9945b(AppLovinAd appLovinAd, C1760n c1760n) {
        if (appLovinAd instanceof AppLovinAdBase) {
            String sdkKey = c1760n.getSdkKey();
            String sdkKey2 = ((AppLovinAdBase) appLovinAd).getSdk().getSdkKey();
            if (sdkKey.equals(sdkKey2)) {
                return;
            }
            C1820x.m10024H("AppLovinAd", "Ad was loaded from sdk with key: " + sdkKey2 + ", but is being rendered from sdk with key: " + sdkKey);
            c1760n.m9109BR().m8783a(C1719f.aTf);
        }
    }

    /* renamed from: a */
    public static Map<String, String> m9913a(Map<String, String> map, C1760n c1760n) {
        Map<String, String> map2 = CollectionUtils.map(map);
        for (String str : map2.keySet()) {
            String str2 = map2.get(str);
            if (str2 != null) {
                map2.put(str, StringUtils.encodeUriString(str2));
            }
        }
        return map2;
    }

    /* renamed from: a */
    public static boolean m9928a(Object obj, List<String> list, C1760n c1760n) {
        if (list == null) {
            return false;
        }
        Iterator<Class> it = m9943b(list, c1760n).iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(obj)) {
                if (obj instanceof Map) {
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        if (!(entry.getKey() instanceof String)) {
                            c1760n.m9105BN();
                            if (C1820x.m10022Fn()) {
                                c1760n.m9105BN().m10033f("Utils", "Invalid key type used. Map keys should be of type String.");
                            }
                            return false;
                        }
                        if (!m9928a(entry.getValue(), list, c1760n)) {
                            return false;
                        }
                    }
                    return true;
                }
                if (!(obj instanceof List)) {
                    return true;
                }
                Iterator it2 = ((List) obj).iterator();
                while (it2.hasNext()) {
                    if (!m9928a(it2.next(), list, c1760n)) {
                        return false;
                    }
                }
                return true;
            }
        }
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10033f("Utils", "Object '" + obj + "' does not match any of the required types '" + list + "'.");
        }
        return false;
    }

    /* renamed from: b */
    private static List<Class> m9943b(List<String> list, C1760n c1760n) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            try {
                arrayList.add(Class.forName(str));
            } catch (ClassNotFoundException unused) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10036i("Utils", "Failed to create class for name: " + str);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static Object m9902a(Object obj, C1760n c1760n) {
        int intValue;
        String valueOf;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            HashMap hashMap = new HashMap(map.size());
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                if (key instanceof String) {
                    valueOf = (String) key;
                } else {
                    valueOf = String.valueOf(key);
                }
                hashMap.put(valueOf, m9902a(entry.getValue(), c1760n));
            }
            return hashMap;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m9902a(it.next(), c1760n));
            }
            return arrayList;
        }
        if (obj instanceof Date) {
            return String.valueOf(((Date) obj).getTime());
        }
        String valueOf2 = String.valueOf(obj);
        if (!(obj instanceof String)) {
            return (!(obj instanceof Uri) || (intValue = ((Integer) c1760n.m9165a(C1709b.aLG)).intValue()) <= 0 || valueOf2.length() <= intValue) ? valueOf2 : valueOf2.substring(0, intValue);
        }
        int intValue2 = ((Integer) c1760n.m9165a(C1709b.aLF)).intValue();
        return (intValue2 <= 0 || valueOf2.length() <= intValue2) ? valueOf2 : valueOf2.substring(0, intValue2);
    }

    /* renamed from: af */
    public static String m9930af(Context context) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (queryIntentActivities.isEmpty()) {
            return null;
        }
        return queryIntentActivities.get(0).activityInfo.name;
    }

    /* renamed from: ag */
    public static int m9931ag(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return 0;
        }
        return windowManager.getDefaultDisplay().getRotation();
    }

    /* renamed from: dE */
    public static boolean m9959dE(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: M */
    public static boolean m9886M(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (m9959dE(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Lx */
    public static boolean m9882Lx() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: a */
    public static boolean m9926a(C1709b<Boolean> c1709b, C1760n c1760n) {
        String str = c1760n.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.ENABLE_BLACK_SCREEN_FIXES);
        if (StringUtils.isValidString(str)) {
            return Boolean.parseBoolean(str);
        }
        return ((Boolean) c1760n.m9165a(c1709b)).booleanValue();
    }

    /* renamed from: k */
    public static void m9968k(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setPriority(1);
        thread.start();
    }

    /* renamed from: dF */
    public static long m9960dF(String str) {
        if (!StringUtils.isValidString(str)) {
            return Long.MAX_VALUE;
        }
        try {
            return Color.parseColor(str);
        } catch (Throwable unused) {
            return Long.MAX_VALUE;
        }
    }

    /* renamed from: a */
    public static void m9917a(Closeable closeable, C1760n c1760n) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th) {
            if (c1760n != null) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10032c("Utils", "Unable to close stream: " + closeable, th);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m9923a(HttpURLConnection httpURLConnection, C1760n c1760n) {
        if (httpURLConnection == null) {
            return;
        }
        try {
            httpURLConnection.disconnect();
        } catch (Throwable th) {
            if (c1760n != null) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10032c("Utils", "Unable to disconnect connection: " + httpURLConnection, th);
                }
            }
        }
    }

    /* renamed from: Ly */
    public static boolean m9883Ly() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        try {
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
        } catch (Throwable th) {
            C1820x.m10027e("Utils", "Exception thrown while getting memory state.", th);
        }
        return runningAppProcessInfo.importance == 100 || runningAppProcessInfo.importance == 200;
    }

    /* renamed from: dG */
    public static int m9961dG(String str) {
        int i2 = 0;
        for (String str2 : str.replaceAll("-beta", ".").split("\\.")) {
            if (str2.length() > 2) {
                C1820x.m10024H("Utils", "Version number components cannot be longer than two digits -> " + str);
                return i2;
            }
            i2 = (i2 * 100) + Integer.parseInt(str2);
        }
        return !str.contains("-beta") ? (i2 * 100) + 99 : i2;
    }

    /* renamed from: Lz */
    public static boolean m9884Lz() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                String displayName = networkInterfaces.nextElement().getDisplayName();
                if (displayName.contains("tun") || displayName.contains("ppp") || displayName.contains("ipsec")) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            C1820x.m10027e("Utils", "Unable to check Network Interfaces", th);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m9946b(Context context, C1760n c1760n) {
        String str = c1760n.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.RUN_IN_RELEASE_MODE);
        return ((StringUtils.isValidString(str) && Boolean.parseBoolean(str)) || (context.getApplicationInfo().flags & 2) == 0) ? false : true;
    }

    /* renamed from: e */
    public static void m9964e(final String str, final Context context) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.u$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1812u.m9950c(context, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ void m9950c(Context context, String str) {
        Toast makeText = Toast.makeText(context, str, 0);
        makeText.setMargin(0.0f, 0.1f);
        makeText.show();
    }

    /* renamed from: a */
    public static void m9918a(String str, MaxAd maxAd, Context context) {
        Toast.makeText(context, maxAd.getFormat().getLabel() + ": " + str, 1).show();
    }

    /* renamed from: c */
    public static boolean m9953c(AppLovinAdSize appLovinAdSize) {
        return appLovinAdSize == AppLovinAdSize.BANNER || appLovinAdSize == AppLovinAdSize.MREC || appLovinAdSize == AppLovinAdSize.LEADER || appLovinAdSize == AppLovinAdSize.CROSS_PROMO;
    }

    /* renamed from: LA */
    public static String m9874LA() {
        try {
            for (Field field : Build.VERSION_CODES.class.getFields()) {
                if (field.getInt(null) == Build.VERSION.SDK_INT) {
                    return field.getName();
                }
            }
            return "";
        } catch (Throwable th) {
            C1820x.m10027e("Utils", "Unable to get Android SDK codename", th);
            return "";
        }
    }

    /* renamed from: LB */
    public static String m9875LB() {
        try {
            return Build.VERSION.RELEASE + " (" + m9874LA() + " - API " + Build.VERSION.SDK_INT + ")";
        } catch (Throwable th) {
            C1820x.m10027e("Utils", "Unable to get Android OS info", th);
            return "";
        }
    }

    /* renamed from: ah */
    public static String m9932ah(Object obj) {
        if (obj instanceof AbstractC1561a) {
            return ((AbstractC1561a) obj).m7406xA();
        }
        if (C1637c.m8111Z(obj)) {
            return ((AbstractC1694e) obj).m8548GB();
        }
        return null;
    }

    /* renamed from: a */
    public static List<Uri> m9911a(boolean z, AbstractC1694e abstractC1694e, C1760n c1760n, Context context) {
        if (abstractC1694e instanceof C1521a) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Uri uri : new ArrayList(abstractC1694e.m8584Gn())) {
            if (!c1760n.m9140Cc().m9597c(uri.getLastPathSegment(), context)) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10036i("Utils", "Cached HTML asset missing: " + uri);
                }
                arrayList.add(uri);
            }
        }
        if (z) {
            Uri mo7122FI = abstractC1694e.mo7122FI();
            if (!c1760n.m9140Cc().m9597c(mo7122FI.getLastPathSegment(), context)) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10036i("Utils", "Cached video missing: " + mo7122FI);
                }
                arrayList.add(mo7122FI);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m9924a(final boolean z, final AbstractC1694e abstractC1694e, final C1760n c1760n, final Context context, a aVar) {
        final WeakReference weakReference = new WeakReference(aVar);
        c1760n.m9106BO().m8932b(new C1724ab(c1760n, "checkIfAdContainsUnavailableCachedResources", new Runnable() { // from class: com.applovin.impl.sdk.utils.u$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1812u.m9922a(weakReference, abstractC1694e, c1760n, context, z);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9922a(WeakReference weakReference, AbstractC1694e abstractC1694e, C1760n c1760n, Context context, boolean z) {
        final a aVar = (a) weakReference.get();
        if (aVar == null) {
            return;
        }
        if (abstractC1694e instanceof C1521a) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.u$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC1812u.a.this.onCachedResourcesChecked(true);
                }
            });
            return;
        }
        for (Uri uri : new ArrayList(abstractC1694e.m8584Gn())) {
            if (!c1760n.m9140Cc().m9595b(uri.getLastPathSegment(), context)) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10036i("Utils", "Cached HTML asset unavailable: " + uri);
                }
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.u$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1812u.a.this.onCachedResourcesChecked(false);
                    }
                });
                return;
            }
        }
        if (z) {
            Uri mo7122FI = abstractC1694e.mo7122FI();
            if (!c1760n.m9140Cc().m9595b(mo7122FI.getLastPathSegment(), context)) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10036i("Utils", "Cached video unavailable: " + mo7122FI);
                }
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.u$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1812u.a.this.onCachedResourcesChecked(false);
                    }
                });
                return;
            }
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.u$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1812u.a.this.onCachedResourcesChecked(true);
            }
        });
    }

    /* renamed from: a */
    public static void m9916a(MaxError maxError, String str, Context context) {
        StringBuilder sb = new StringBuilder();
        if (maxError.getCode() == -5001) {
            for (MaxNetworkResponseInfo maxNetworkResponseInfo : maxError.getWaterfall().getNetworkResponses()) {
                MaxError error = maxNetworkResponseInfo.getError();
                String name = maxNetworkResponseInfo.getMediatedNetwork().getName();
                sb.append("\nFailed to load " + str + " from " + name + ":\n");
                sb.append("\nMAX Error " + error.getCode() + ": " + error.getMessage() + "\n");
                sb.append("\n" + name + " Error " + error.getMediatedNetworkErrorCode() + ": " + error.getMediatedNetworkErrorMessage() + "\n\n");
            }
        } else {
            sb.append("Failed to load " + str + " with error " + maxError.getCode() + ": " + maxError.getMessage());
        }
        m9920a("", sb.toString(), context);
    }

    /* renamed from: a */
    public static void m9920a(String str, String str2, Context context) {
        new AlertDialog.Builder(context).setTitle(str).setMessage(str2).setNegativeButton(R.string.ok, (DialogInterface.OnClickListener) null).create().show();
    }

    /* renamed from: gY */
    public static boolean m9966gY(int i2) {
        return i2 > 0 && i2 <= 100 && ((int) (Math.random() * 100.0d)) + 1 <= i2;
    }

    /* renamed from: ah */
    public static boolean m9933ah(Context context) {
        return C1796e.m9639X(context).m9641dy("applovin.sdk.is_test_environment");
    }

    /* renamed from: a */
    public static Map<String, String> m9912a(AppLovinSdkSettings appLovinSdkSettings) {
        try {
            Field m9942b = m9942b(appLovinSdkSettings.getClass(), "metaData");
            if (m9942b != null) {
                m9942b.setAccessible(true);
            }
            return (Map) m9942b.get(appLovinSdkSettings);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: LD */
    public static boolean m9877LD() {
        try {
            Class.forName("com.applovin.sdk.AppLovinSdk");
            return false;
        } catch (ClassNotFoundException unused) {
            return true;
        }
    }

    /* renamed from: Q */
    public static boolean m9893Q(byte[] bArr) {
        return bArr.length >= 2 && bArr[0] == 31 && bArr[1] == -117;
    }

    /* renamed from: R */
    public static byte[] m9894R(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(bArr);
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: S */
    public static byte[] m9895S(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0 || !m9893Q(bArr)) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        byte[] bArr2 = new byte[1024];
        while (true) {
            int read = gZIPInputStream.read(bArr2);
            if (read > 0) {
                byteArrayOutputStream.write(bArr2, 0, read);
            } else {
                gZIPInputStream.close();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* renamed from: T */
    public static long m9896T(byte[] bArr) {
        return m9970n(bArr, 0);
    }

    /* renamed from: n */
    public static long m9970n(byte[] bArr, int i2) {
        int i3 = i2 + 8;
        if (bArr.length < i3) {
            throw new IllegalArgumentException("byte array must be at least 8 bytes long");
        }
        long j2 = 0;
        while (i2 < i3) {
            j2 |= (bArr[i2] & 255) << (i2 * 8);
            i2++;
        }
        return j2;
    }

    /* renamed from: ai */
    public static int m9934ai(Context context) {
        C1799h.m9649KV();
        return Settings.System.getInt(context.getContentResolver(), "always_finish_activities", 0);
    }

    /* renamed from: O */
    public static boolean m9890O(C1760n c1760n) {
        if (!C1799h.m9650KW()) {
            return true;
        }
        try {
            JSONObject.wrap(JSONObject.NULL);
            return true;
        } catch (Throwable th) {
            c1760n.m9105BN();
            if (!C1820x.m10022Fn()) {
                return false;
            }
            c1760n.m9105BN().m10031b("Utils", "Failed to wrap JSONObject with exception", th);
            return false;
        }
    }

    /* renamed from: aj */
    public static boolean m9935aj(Context context) {
        String packageName = context.getPackageName();
        return "com.revolverolver.fliptrickster".equals(packageName) || "com.mindstormstudios.idlemakeover".equals(packageName);
    }

    /* renamed from: ak */
    public static boolean m9936ak(Context context) {
        if (aWs == null) {
            aWs = Boolean.valueOf("com.applovin.apps.dspdemo".equals(context.getPackageName()));
        }
        return aWs.booleanValue();
    }

    /* renamed from: al */
    public static boolean m9937al(Context context) {
        if (aWt == null) {
            aWt = Boolean.valueOf("com.applovin.apps.playables".equals(context.getPackageName()));
        }
        return aWt.booleanValue();
    }

    /* renamed from: dH */
    public static String m9962dH(String str) {
        return str.replace("ALPlayableAnalytics.trackEvent = ", "ALPlayableAnalytics.trackEvent = function (eventName) {const SDK_URL = 'applovin://com.applovin.sdk/playable_event';if (!Object.values(ALPlayableEvent).includes(eventName)) {var aTag = document.createElement('a');aTag.setAttribute('href', SDK_URL + '?success=0&type=' + encodeURIComponent(eventName));aTag.innerHTML = 'empty';aTag.click();return;}var aTag = document.createElement('a');aTag.setAttribute('href', SDK_URL + '?success=1&type=' + encodeURIComponent(eventName));aTag.innerHTML = 'empty';aTag.click();}; ALPlayableAnalytics.trackEvent_ignore = ");
    }

    /* renamed from: N */
    public static boolean m9889N(List<String> list) {
        Context applicationContext = C1760n.getApplicationContext();
        if (applicationContext == null) {
            C1820x.m10024H("Utils", "Failed to check whether or not app is member of package names");
            return false;
        }
        return list.contains(applicationContext.getPackageName());
    }

    /* renamed from: a */
    public static String m9903a(double d2, int i2) {
        DecimalFormat decimalFormat = aWr;
        decimalFormat.setMaximumFractionDigits(i2);
        return decimalFormat.format(d2);
    }

    /* renamed from: P */
    public static boolean m9891P(C1760n c1760n) {
        if (((Boolean) c1760n.m9165a(C1709b.aNi)).booleanValue()) {
            return c1760n.getSettings().isMuted();
        }
        return ((Boolean) c1760n.m9165a(C1709b.aNg)).booleanValue();
    }

    /* renamed from: M */
    public static int m9885M(String str, String str2) {
        String digitsOnlyVersionString = StringUtils.toDigitsOnlyVersionString(str);
        String digitsOnlyVersionString2 = StringUtils.toDigitsOnlyVersionString(str2);
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                int compareTo = VersionInfo.getInstance(digitsOnlyVersionString).compareTo(VersionInfo.getInstance(digitsOnlyVersionString2));
                return compareTo == 0 ? compareTo : compareTo > 0 ? 1 : -1;
            }
            String[] split = digitsOnlyVersionString.split("\\.");
            String[] split2 = digitsOnlyVersionString2.split("\\.");
            int max = Math.max(split.length, split2.length);
            int i2 = 0;
            while (i2 < max) {
                String str3 = StringUtils.isValidString(split[i2]) ? split[i2] : "0";
                String str4 = StringUtils.isValidString(split2[i2]) ? split2[i2] : "0";
                int parseInt = i2 < split.length ? Integer.parseInt(str3) : 0;
                int parseInt2 = i2 < split2.length ? Integer.parseInt(str4) : 0;
                if (parseInt < parseInt2) {
                    return -1;
                }
                if (parseInt > parseInt2) {
                    return 1;
                }
                i2++;
            }
            return 0;
        } catch (Throwable th) {
            C1820x.m10027e("Utils", "Failed to process version string.", th);
            return 0;
        }
    }

    /* renamed from: b */
    public static WebView m9940b(Context context, String str) {
        return m9900a(context, str, false);
    }

    /* renamed from: a */
    public static WebView m9900a(Context context, String str, boolean z) {
        try {
            WebView webView = new WebView(context);
            if (z) {
                webView.setWebViewClient(new C1687ab());
            }
            return webView;
        } catch (Throwable th) {
            C1820x.m10027e("Utils", "Failed to initialize WebView for " + str + ".", th);
            return null;
        }
    }

    /* renamed from: Q */
    public static boolean m9892Q(C1760n c1760n) {
        String str = c1760n.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.USER_AGENT_COLLECTION_ENABLED);
        if (StringUtils.isValidString(str)) {
            return Boolean.parseBoolean(str);
        }
        return true;
    }

    /* renamed from: a */
    public static void m9914a(Uri uri, Activity activity, C1760n c1760n) {
        if (activity == null) {
            activity = c1760n.m9134CF();
        }
        Intent intent = new Intent(activity, (Class<?>) AppLovinWebViewActivity.class);
        intent.putExtra(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, c1760n.getSdkKey());
        intent.putExtra(AppLovinWebViewActivity.INTENT_EXTRA_KEY_LOAD_URL, uri.toString());
        activity.startActivity(intent);
    }

    /* renamed from: a */
    public static String m9904a(int i2, Context context, C1760n c1760n) {
        if (i2 == 0) {
            return "";
        }
        try {
            InputStream openRawResource = context.getResources().openRawResource(i2);
            try {
                byte[] bArr = new byte[openRawResource.available()];
                openRawResource.read(bArr);
                return new String(bArr);
            } catch (IOException e2) {
                if (c1760n != null) {
                    c1760n.m9105BN();
                    if (C1820x.m10022Fn()) {
                        c1760n.m9105BN().m10032c("Utils", "Opening raw resource file threw exception", e2);
                    }
                }
                return "";
            } finally {
                m9917a((Closeable) openRawResource, c1760n);
            }
        } catch (Throwable th) {
            if (c1760n != null) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10032c("Utils", "Failed to retrieve resource " + i2, th);
                }
            }
            return "";
        }
    }

    /* renamed from: LG */
    public static void m9880LG() {
        C1820x.m10019D("AppLovinSdk", "Java version 8 supported.");
    }

    /* renamed from: a */
    public static String m9906a(C0893ak c0893ak, C1760n c1760n) {
        if (c0893ak == null) {
            return "Unknown error";
        }
        if (((Boolean) c1760n.m9165a(C1709b.aQP)).booleanValue()) {
            Throwable cause = c0893ak.getCause();
            String message = cause != null ? cause.getMessage() : "Unknown";
            return "Code: " + c0893ak.errorCode + ", Name: " + c0893ak.m2654cA() + ", Message: " + c0893ak.getMessage() + ", Cause Class: " + (cause != null ? cause.getClass().getName() : "") + ", Cause Message: " + message;
        }
        return c0893ak.toString();
    }

    /* renamed from: a */
    public static boolean m9927a(MaxAdFormat maxAdFormat, MaxAdFormat maxAdFormat2) {
        return (maxAdFormat == null || maxAdFormat2 == null || (maxAdFormat != maxAdFormat2 && (!maxAdFormat.isBannerOrLeaderAd() || !maxAdFormat2.isBannerOrLeaderAd()))) ? false : true;
    }

    /* renamed from: am */
    public static boolean m9938am(Context context) {
        if (context == null) {
            return false;
        }
        try {
            context.getResources();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: an */
    public static Context m9939an(Context context) {
        return m9938am(context) ? context : C1760n.getApplicationContext();
    }

    /* renamed from: dI */
    public static boolean m9963dI(String str) {
        return str != null && (str.contains("applovin.com") || str.contains("applvn.com"));
    }
}
