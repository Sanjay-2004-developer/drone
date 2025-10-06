package com.applovin.impl.mediation.p096e;

import android.content.Context;
import android.text.TextUtils;
import com.adcolony.sdk.AdColonyAppOptions;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.vungle.ads.BuildConfig;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.e.c */
/* loaded from: classes.dex */
public class C1637c {
    private static final TreeMap<String, String> axi;
    private static final List<String> axj;
    private static JSONArray axk;
    private static final Object axl = new Object();
    private static final Map<Integer, AppLovinSdkUtils.Size> axm = Collections.synchronizedMap(new HashMap(1));

    static {
        TreeMap<String, String> treeMap = new TreeMap<>();
        axi = treeMap;
        treeMap.put("com.applovin.mediation.adapters.AdColonyMediationAdapter", "AdColony");
        treeMap.put("com.applovin.mediation.adapters.AmazonMediationAdapter", "Amazon");
        treeMap.put("com.applovin.mediation.adapters.AmazonPublisherServicesMediationAdapter", "Amazon Publisher Services");
        treeMap.put("com.applovin.mediation.adapters.AmazonAdMarketplaceMediationAdapter", "Amazon Publisher Services");
        treeMap.put("com.applovin.mediation.adapters.AppLovinMediationAdapter", "AppLovin");
        treeMap.put("com.applovin.mediation.adapters.BidMachineMediationAdapter", "BidMachine");
        treeMap.put("com.applovin.mediation.adapters.ByteDanceMediationAdapter", "Pangle");
        treeMap.put("com.applovin.mediation.adapters.ChartboostMediationAdapter", "Chartboost");
        treeMap.put("com.applovin.mediation.adapters.CriteoMediationAdapter", "Criteo");
        treeMap.put("com.applovin.mediation.adapters.CSJMediationAdapter", "CSJ");
        treeMap.put("com.applovin.mediation.adapters.DataseatMediationAdapter", "Dataseat");
        treeMap.put("com.applovin.mediation.adapters.FacebookMediationAdapter", "Facebook");
        treeMap.put("com.applovin.mediation.adapters.GoogleMediationAdapter", AdColonyAppOptions.ADMOB);
        treeMap.put("com.applovin.mediation.adapters.GoogleAdManagerMediationAdapter", "Google Ad Manager");
        treeMap.put("com.applovin.mediation.adapters.HyprMXMediationAdapter", "HyprMX");
        treeMap.put("com.applovin.mediation.adapters.InMobiMediationAdapter", "InMobi");
        treeMap.put("com.applovin.mediation.adapters.InneractiveMediationAdapter", AdColonyAppOptions.FYBER);
        treeMap.put("com.applovin.mediation.adapters.IronSourceMediationAdapter", AdColonyAppOptions.IRONSOURCE);
        treeMap.put("com.applovin.mediation.adapters.LineMediationAdapter", "LINE");
        treeMap.put("com.applovin.mediation.adapters.MaioMediationAdapter", "Maio");
        treeMap.put("com.applovin.mediation.adapters.MintegralMediationAdapter", "Mintegral");
        treeMap.put("com.applovin.mediation.adapters.MobileFuseMediationAdapter", "MobileFuse");
        treeMap.put("com.applovin.mediation.adapters.MyTargetMediationAdapter", "myTarget");
        treeMap.put("com.applovin.mediation.adapters.NendMediationAdapter", "Nend");
        treeMap.put("com.applovin.mediation.adapters.NimbusMediationAdapter", "Nimbus");
        treeMap.put("com.applovin.mediation.adapters.OguryMediationAdapter", "Ogury");
        treeMap.put("com.applovin.mediation.adapters.OguryPresageMediationAdapter", "Ogury Presage");
        treeMap.put("com.applovin.mediation.adapters.PangleMediationAdapter", "Pangle");
        treeMap.put("com.applovin.mediation.adapters.SayGamesMediationAdapter", "SayGames");
        treeMap.put("com.applovin.mediation.adapters.SmaatoMediationAdapter", "Smaato");
        treeMap.put("com.applovin.mediation.adapters.SnapMediationAdapter", "Snap");
        treeMap.put("com.applovin.mediation.adapters.TencentMediationAdapter", "Tencent");
        treeMap.put("com.applovin.mediation.adapters.TaboolaMediationAdapter", "Taboola");
        treeMap.put("com.applovin.mediation.adapters.UnityAdsMediationAdapter", "Unity Ads");
        treeMap.put("com.applovin.mediation.adapters.VerizonAdsMediationAdapter", "Verizon");
        treeMap.put("com.applovin.mediation.adapters.VerveMediationAdapter", "Verve");
        treeMap.put("com.applovin.mediation.adapters.VungleMediationAdapter", BuildConfig.OMSDK_PARTNER_NAME);
        treeMap.put("com.applovin.mediation.adapters.YahooMediationAdapter", "Yahoo");
        treeMap.put("com.applovin.mediation.adapters.YandexMediationAdapter", "Yandex");
        axj = new ArrayList(treeMap.keySet());
    }

    /* renamed from: f */
    public static JSONArray m8117f(C1760n c1760n) {
        if (axk != null) {
            m8118g(c1760n);
            return axk;
        }
        axk = new JSONArray();
        for (String str : axj) {
            MaxAdapter m8115b = m8115b(str, c1760n);
            if (m8115b != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("name", axi.get(str));
                    jSONObject.put("class", str);
                    jSONObject.put("sdk_version", m8115b.getSdkVersion());
                    jSONObject.put("version", m8115b.getAdapterVersion());
                } catch (Throwable unused) {
                }
                synchronized (axl) {
                    axk.put(jSONObject);
                }
            }
        }
        return axk;
    }

    /* renamed from: a */
    public static JSONObject m8113a(String str, C1760n c1760n) {
        JSONArray m8117f = m8117f(c1760n);
        for (int i2 = 0; i2 < m8117f.length(); i2++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(m8117f, i2, (JSONObject) null);
            if (jSONObject != null && str.equals(JsonUtils.getString(jSONObject, "class", null))) {
                return jSONObject;
            }
        }
        return null;
    }

    /* renamed from: g */
    private static void m8118g(C1760n c1760n) {
        MaxAdapter m8115b;
        for (int i2 = 0; i2 < axk.length(); i2++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(axk, i2, (JSONObject) null);
            String string = JsonUtils.getString(jSONObject, "class", "");
            if (!StringUtils.isValidString(JsonUtils.getString(jSONObject, "sdk_version", "")) && (m8115b = m8115b(string, c1760n)) != null) {
                String sdkVersion = m8115b.getSdkVersion();
                if (StringUtils.isValidString(sdkVersion)) {
                    synchronized (axl) {
                        JsonUtils.putString(jSONObject, "sdk_version", sdkVersion);
                    }
                } else {
                    continue;
                }
            }
        }
    }

    /* renamed from: f */
    public static C1742q.b m8116f(MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.INTERSTITIAL) {
            return C1742q.b.MEDIATION_INTERSTITIAL;
        }
        if (maxAdFormat == MaxAdFormat.APP_OPEN) {
            return C1742q.b.MEDIATION_APP_OPEN;
        }
        if (maxAdFormat == MaxAdFormat.REWARDED) {
            return C1742q.b.MEDIATION_INCENTIVIZED;
        }
        if (maxAdFormat == MaxAdFormat.REWARDED_INTERSTITIAL) {
            return C1742q.b.MEDIATION_REWARDED_INTERSTITIAL;
        }
        return C1742q.b.MEDIATION_BANNER;
    }

    /* renamed from: b */
    public static MaxAdapter m8115b(String str, C1760n c1760n) {
        Class<?> cls;
        if (TextUtils.isEmpty(str)) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10036i("AppLovinSdk", "Failed to create adapter instance. No class name provided");
            }
            return null;
        }
        try {
            cls = Class.forName(str);
        } catch (ClassNotFoundException unused) {
        } catch (Throwable th) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10032c("AppLovinSdk", "Failed to load: " + str, th);
            }
        }
        if (MaxAdapter.class.isAssignableFrom(cls)) {
            return (MaxAdapter) cls.getConstructor(AppLovinSdk.class).newInstance(c1760n.getWrappingSdk());
        }
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10036i("AppLovinSdk", str + " error: not an instance of '" + MaxAdapter.class.getName() + "'.");
        }
        return null;
    }

    /* renamed from: Z */
    public static boolean m8111Z(Object obj) {
        return (obj instanceof AbstractC1694e) && StringUtils.isValidString(((AbstractC1694e) obj).m8548GB());
    }

    /* renamed from: aa */
    public static boolean m8114aa(Object obj) {
        return (obj instanceof AbstractC1561a) && "APPLOVIN".equals(((AbstractC1561a) obj).m7485yB());
    }

    /* renamed from: a */
    public static AppLovinSdkUtils.Size m8112a(int i2, MaxAdFormat maxAdFormat, Context context) {
        if (i2 < 0) {
            try {
                i2 = AppLovinSdkUtils.pxToDp(context, C1799h.m9662Z(context).x);
            } catch (Throwable unused) {
                return maxAdFormat.getSize();
            }
        }
        Map<Integer, AppLovinSdkUtils.Size> map = axm;
        AppLovinSdkUtils.Size size = map.get(Integer.valueOf(i2));
        if (size != null) {
            return size;
        }
        Class<?> cls = Class.forName("com.google.android.gms.ads.AdSize");
        Method method = cls.getMethod("getCurrentOrientationAnchoredAdaptiveBannerAdSize", Context.class, Integer.TYPE);
        Method method2 = cls.getMethod("getWidth", new Class[0]);
        Method method3 = cls.getMethod("getHeight", new Class[0]);
        Object invoke = method.invoke(null, context, Integer.valueOf(i2));
        AppLovinSdkUtils.Size size2 = new AppLovinSdkUtils.Size(((Integer) method2.invoke(invoke, new Object[0])).intValue(), ((Integer) method3.invoke(invoke, new Object[0])).intValue());
        map.put(Integer.valueOf(i2), size2);
        return size2;
    }
}
