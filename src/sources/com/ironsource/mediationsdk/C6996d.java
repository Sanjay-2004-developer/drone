package com.ironsource.mediationsdk;

import android.text.TextUtils;
import com.ironsource.environment.StringUtils;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.AdapterDebugInterface;
import com.ironsource.mediationsdk.adunit.adapter.BaseAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAPSDataInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterConsentInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterMetaDataInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.events.C7034e;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.d */
/* loaded from: classes3.dex */
public class C6996d {

    /* renamed from: j */
    private static final String f15380j = "IronSource";

    /* renamed from: k */
    private static final String f15381k = "com.ironsource.adapters";

    /* renamed from: l */
    private static final String f15382l = "aps";

    /* renamed from: m */
    private static final C6996d f15383m = new C6996d();

    /* renamed from: n */
    private static final Object f15384n = new Object();

    /* renamed from: c */
    private String f15387c;

    /* renamed from: d */
    private String f15388d;

    /* renamed from: e */
    private Boolean f15389e;

    /* renamed from: f */
    private Boolean f15390f;

    /* renamed from: i */
    private final AtomicBoolean f15393i = new AtomicBoolean(false);

    /* renamed from: a */
    private final ConcurrentHashMap<String, AbstractAdapter> f15385a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private final ConcurrentHashMap<String, AdapterBaseWrapper> f15386b = new ConcurrentHashMap<>();

    /* renamed from: g */
    private final ConcurrentHashMap<String, List<String>> f15391g = new ConcurrentHashMap<>();

    /* renamed from: h */
    private final ConcurrentHashMap<IronSource.AD_UNIT, JSONObject> f15392h = new ConcurrentHashMap<>();

    /* renamed from: com.ironsource.mediationsdk.d$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f15394a;

        static {
            int[] iArr = new int[IronSource.AD_UNIT.values().length];
            f15394a = iArr;
            try {
                iArr[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15394a[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15394a[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15394a[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    C6996d() {
    }

    /* renamed from: a */
    private AbstractAdapter m21209a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("com.ironsource.adapters." + StringUtils.toLowerCase(str2) + "." + str2 + "Adapter");
            return (AbstractAdapter) cls.getMethod(IronSourceConstants.START_ADAPTER, String.class).invoke(cls, str);
        } catch (Exception e2) {
            String str3 = "Error while loading adapter - exception = " + e2.getLocalizedMessage();
            m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str3);
            m21217a(str3);
            return null;
        }
    }

    /* renamed from: a */
    private AdapterBaseInterface m21210a(String str, String str2, NetworkSettings networkSettings) {
        if (networkSettings.isCustomNetwork() && TextUtils.isEmpty(networkSettings.getCustomNetworkPackage())) {
            IronLog.INTERNAL.error("missing package definition for " + str);
            return null;
        }
        String str3 = (networkSettings.isCustomNetwork() ? networkSettings.getCustomNetworkPackage() : f15381k) + "." + str2;
        try {
            BaseAdapter baseAdapter = (BaseAdapter) Class.forName(str3).newInstance();
            IronLog.INTERNAL.info(str3 + " was allocated (adapter version: " + baseAdapter.getAdapterVersion() + ", sdk version: " + baseAdapter.getNetworkSDKVersion() + ")");
            m21216a(baseAdapter);
            this.f15386b.put(str, new AdapterBaseWrapper(baseAdapter, networkSettings));
            return baseAdapter;
        } catch (Exception unused) {
            if (networkSettings.isCustomNetwork()) {
                String str4 = "failed to load " + str3;
                IronLog.INTERNAL.error(str4);
                m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str4);
            }
            return null;
        }
    }

    /* renamed from: a */
    private BaseAdAdapter<?, ?> m21211a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit) {
        if (networkSettings.isCustomNetwork() && TextUtils.isEmpty(networkSettings.getCustomNetworkPackage())) {
            IronLog.INTERNAL.error("missing package definition for " + networkSettings.getProviderTypeForReflection());
            return null;
        }
        String str = (networkSettings.isCustomNetwork() ? networkSettings.getCustomNetworkPackage() : f15381k) + "." + (networkSettings.isCustomNetwork() ? networkSettings.getCustomNetworkAdapterName(ad_unit) : networkSettings.getProviderTypeForReflection());
        try {
            return (BaseAdAdapter) Class.forName(str).getConstructor(NetworkSettings.class).newInstance(networkSettings);
        } catch (Exception unused) {
            if (networkSettings.isCustomNetwork()) {
                String str2 = "failed to load " + str;
                IronLog.INTERNAL.error(str2);
                m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str2);
            }
            return null;
        }
    }

    /* renamed from: a */
    private String m21212a(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == null || TextUtils.isEmpty(ad_unit.toString())) {
            return "";
        }
        return ad_unit.toString().substring(0, 1).toUpperCase() + ad_unit.toString().substring(1);
    }

    /* renamed from: a */
    private void m21213a(int i2, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("reason", str);
            }
            C7034e.m21481i().mo20696a(new C6924b(i2, jSONObject));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m21214a(AbstractAdapter abstractAdapter) {
        if (!StringUtils.toLowerCase(abstractAdapter.getProviderName()).equals("aps") || this.f15392h.size() == 0) {
            return;
        }
        for (IronSource.AD_UNIT ad_unit : this.f15392h.keySet()) {
            try {
                JSONObject jSONObject = this.f15392h.get(ad_unit);
                if (jSONObject != null && jSONObject.length() > 0 && (abstractAdapter instanceof SetAPSInterface)) {
                    ((SetAPSInterface) abstractAdapter).setAPSData(ad_unit, jSONObject);
                }
            } catch (Exception e2) {
                String str = "error while setting aps data: " + e2.getLocalizedMessage();
                m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_APS_INTERNAL_ERROR, str);
                m21223b(str);
                e2.printStackTrace();
            }
        }
        this.f15392h.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m21215a(IronSource.AD_UNIT ad_unit, JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_APS_INTERNAL_ERROR, "APSData is empty");
            m21217a("APSData is empty");
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
            if (!this.f15385a.isEmpty()) {
                for (AbstractAdapter abstractAdapter : this.f15385a.values()) {
                    if (StringUtils.toLowerCase(abstractAdapter.getProviderName()).equals("aps") && (abstractAdapter instanceof SetAPSInterface)) {
                        ((SetAPSInterface) abstractAdapter).setAPSData(ad_unit, jSONObject2);
                        return;
                    }
                }
            }
            for (AdapterBaseWrapper adapterBaseWrapper : this.f15386b.values()) {
                if (StringUtils.toLowerCase(adapterBaseWrapper.getSettings().getProviderTypeForReflection()).equals("aps")) {
                    AdapterBaseInterface adapterBaseInterface = adapterBaseWrapper.getAdapterBaseInterface();
                    if (adapterBaseInterface != null) {
                        ((AdapterAPSDataInterface) adapterBaseInterface).setAPSData(ad_unit, jSONObject2);
                        return;
                    }
                    return;
                }
            }
            synchronized (f15384n) {
                this.f15392h.put(ad_unit, jSONObject2);
            }
        } catch (Exception e2) {
            String str = "error while setting APSData: " + e2.getLocalizedMessage();
            m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_APS_INTERNAL_ERROR, str);
            m21217a(str);
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m21216a(AdapterBaseInterface adapterBaseInterface) {
        Boolean bool = this.f15390f;
        if (bool == null || !(adapterBaseInterface instanceof AdapterDebugInterface)) {
            return;
        }
        try {
            ((AdapterDebugInterface) adapterBaseInterface).setAdapterDebug(bool.booleanValue());
        } catch (Exception e2) {
            String str = "error while setting adapterDebug of " + adapterBaseInterface.getClass().getSimpleName() + ": " + e2.getLocalizedMessage();
            m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str);
            m21223b(str);
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m21217a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "AdapterRepository: " + str, 3);
    }

    /* renamed from: a */
    private void m21218a(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONObject optJSONObject = jSONObject.optJSONObject(next);
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
            if (!next.equalsIgnoreCase(ad_unit.toString())) {
                ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
                if (!next.equalsIgnoreCase(ad_unit.toString())) {
                    ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
                    if (next.equalsIgnoreCase(ad_unit.toString())) {
                    }
                }
            }
            m21215a(ad_unit, optJSONObject);
        }
    }

    /* renamed from: a */
    private void m21219a(JSONObject jSONObject, AbstractAdapter abstractAdapter, String str) {
        if ((str.equalsIgnoreCase(IronSourceConstants.SUPERSONIC_CONFIG_NAME) || str.equalsIgnoreCase("IronSource")) && this.f15393i.compareAndSet(false, true)) {
            m21223b("SDK5 earlyInit  <" + str + ">");
            try {
                abstractAdapter.earlyInit(this.f15387c, this.f15388d, jSONObject);
            } catch (Exception e2) {
                String str2 = "error while calling early init for " + abstractAdapter.getProviderName() + ": " + e2.getLocalizedMessage();
                m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str2);
                IronLog.INTERNAL.error(str2);
            }
        }
    }

    /* renamed from: b */
    public static C6996d m21220b() {
        return f15383m;
    }

    /* renamed from: b */
    private String m21221b(NetworkSettings networkSettings) {
        return networkSettings.isMultipleInstances() ? networkSettings.getProviderDefaultInstance() : networkSettings.getProviderName();
    }

    /* renamed from: b */
    private void m21222b(AbstractAdapter abstractAdapter) {
        Boolean bool = this.f15390f;
        if (bool != null) {
            try {
                abstractAdapter.setAdapterDebug(bool);
            } catch (Throwable th) {
                String str = "error while setting adapterDebug of " + abstractAdapter.getProviderName() + ": " + th.getLocalizedMessage();
                m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str);
                m21223b(str);
                th.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    private void m21223b(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "AdapterRepository: " + str, 0);
    }

    /* renamed from: c */
    private String m21224c(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        return ((uuid == null || ad_unit != IronSource.AD_UNIT.NATIVE_AD) ? "" : uuid.toString()) + "-" + ad_unit.toString() + "-" + networkSettings.getProviderName();
    }

    /* renamed from: c */
    private void m21225c(AbstractAdapter abstractAdapter) {
        try {
            Boolean bool = this.f15389e;
            if (bool != null) {
                abstractAdapter.setConsent(bool.booleanValue());
            }
        } catch (Throwable th) {
            String str = "error while setting consent of " + abstractAdapter.getProviderName() + ": " + th.getLocalizedMessage();
            m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str);
            m21223b(str);
            th.printStackTrace();
        }
    }

    /* renamed from: d */
    private void m21226d(AbstractAdapter abstractAdapter) {
        for (String str : this.f15391g.keySet()) {
            try {
                List<String> list = this.f15391g.get(str);
                IronSourceUtils.sendAutomationLog(abstractAdapter.getProviderName() + "Adapter setMetaData key = " + str + ", values = " + list);
                if (list != null) {
                    abstractAdapter.setMetaData(str, list);
                }
            } catch (Throwable th) {
                String str2 = "error while setting metadata of " + abstractAdapter.getProviderName() + ": " + th.getLocalizedMessage();
                m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str2);
                m21223b(str2);
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public AbstractAdapter m21227a(NetworkSettings networkSettings) {
        String m21221b = m21221b(networkSettings);
        return networkSettings.getProviderTypeForReflection().equalsIgnoreCase(IronSourceConstants.SUPERSONIC_CONFIG_NAME) ? this.f15385a.get(m21221b) : m21209a(m21221b, networkSettings.getProviderTypeForReflection());
    }

    /* renamed from: a */
    public AbstractAdapter m21228a(NetworkSettings networkSettings, JSONObject jSONObject, boolean z) {
        String str;
        String m21221b = m21221b(networkSettings);
        String providerTypeForReflection = z ? "IronSource" : networkSettings.getProviderTypeForReflection();
        synchronized (f15384n) {
            if (this.f15385a.containsKey(m21221b)) {
                return this.f15385a.get(m21221b);
            }
            AbstractAdapter m21209a = m21209a(m21221b, providerTypeForReflection);
            if (m21209a == null) {
                m21217a(m21221b + " adapter was not loaded");
                return null;
            }
            try {
                str = m21209a.getCoreSDKVersion();
            } catch (Throwable th) {
                String str2 = "error while retrieving coreSDKVersion " + m21209a.getProviderName() + ": " + th.getLocalizedMessage();
                m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str2);
                IronLog.INTERNAL.error(str2);
                str = "Unknown";
            }
            m21223b(m21221b + " was allocated (adapter version: " + m21209a.getVersion() + ", sdk version: " + str + ")");
            m21226d(m21209a);
            m21214a(m21209a);
            m21225c(m21209a);
            m21222b(m21209a);
            m21219a(jSONObject, m21209a, providerTypeForReflection);
            this.f15385a.put(m21221b, m21209a);
            return m21209a;
        }
    }

    /* renamed from: a */
    public BaseAdAdapter<?, ?> m21229a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        BaseAdAdapter<?, ?> m21211a = m21211a(networkSettings, ad_unit);
        if (m21211a != null || networkSettings.isCustomNetwork()) {
            return m21211a;
        }
        AbstractAdapter m21227a = m21227a(networkSettings);
        if (m21227a != null) {
            return AbstractC6941a.m20772a(m21227a, networkSettings, ad_unit, uuid);
        }
        String str = "error creating ad adapter " + networkSettings.getProviderName();
        m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str);
        IronLog.INTERNAL.error(str);
        return null;
    }

    /* renamed from: a */
    ConcurrentHashMap<String, AbstractAdapter> m21230a() {
        return this.f15385a;
    }

    /* renamed from: a */
    public void m21231a(String str, List<String> list) {
        synchronized (f15384n) {
            this.f15391g.put(str, list);
            if (!this.f15385a.isEmpty()) {
                IronSourceUtils.sendAutomationLog("setMetaData key = " + str + ", values = " + list);
                for (AbstractAdapter abstractAdapter : this.f15385a.values()) {
                    try {
                        abstractAdapter.setMetaData(str, list);
                    } catch (Throwable th) {
                        String str2 = "error while setting metadata of " + abstractAdapter.getProviderName() + ": " + th.getLocalizedMessage();
                        m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str2);
                        m21223b(str2);
                        th.printStackTrace();
                    }
                }
            }
            for (AdapterBaseWrapper adapterBaseWrapper : this.f15386b.values()) {
                AdapterBaseInterface adapterBaseInterface = adapterBaseWrapper.getAdapterBaseInterface();
                if (!adapterBaseWrapper.getSettings().isCustomNetwork() && (adapterBaseInterface instanceof AdapterMetaDataInterface)) {
                    try {
                        ((AdapterMetaDataInterface) adapterBaseInterface).setMetaData(str, list);
                    } catch (Exception e2) {
                        String str3 = "error while setting metadata of " + adapterBaseInterface.getClass().getSimpleName() + ": " + e2.getLocalizedMessage();
                        m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str3);
                        m21223b(str3);
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m21232a(String str, JSONObject jSONObject) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "Calling setNetworkData on an empty network";
        } else {
            if (jSONObject != null && jSONObject.length() != 0) {
                if (StringUtils.toLowerCase(str).equals("aps")) {
                    m21218a(jSONObject);
                    return;
                }
                String str3 = "Calling setNetworkData on an unsupported network: " + str;
                m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_APS_INTERNAL_ERROR, str3);
                m21217a(str3);
                return;
            }
            str2 = "Calling setNetworkData with empty networkData";
        }
        m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_APS_INTERNAL_ERROR, str2);
        m21217a(str2);
    }

    /* renamed from: a */
    public void m21233a(boolean z) {
        synchronized (f15384n) {
            this.f15390f = Boolean.valueOf(z);
            Iterator<AbstractAdapter> it = this.f15385a.values().iterator();
            while (it.hasNext()) {
                m21222b(it.next());
            }
        }
    }

    /* renamed from: b */
    public AdapterBaseInterface m21234b(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        ConcurrentHashMap<String, AdapterBaseWrapper> concurrentHashMap;
        AdapterBaseWrapper adapterBaseWrapper;
        String m21221b = networkSettings.isCustomNetwork() ? m21221b(networkSettings) : m21224c(networkSettings, ad_unit, uuid);
        if (this.f15386b.containsKey(m21221b)) {
            return this.f15386b.get(m21221b).getAdapterBaseInterface();
        }
        AdapterBaseInterface m21210a = m21210a(m21221b, networkSettings.isCustomNetwork() ? networkSettings.getCustomNetworkAdapterName(null) : networkSettings.getProviderTypeForReflection(), networkSettings);
        if (m21210a != null || networkSettings.isCustomNetwork()) {
            concurrentHashMap = this.f15386b;
            adapterBaseWrapper = new AdapterBaseWrapper(m21210a, networkSettings);
        } else {
            int i2 = a.f15394a[ad_unit.ordinal()];
            AbstractAdapter m21228a = m21228a(networkSettings, i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? null : networkSettings.getNativeAdSettings() : networkSettings.getBannerSettings() : networkSettings.getInterstitialSettings() : networkSettings.getRewardedVideoSettings(), false);
            if (m21228a == null) {
                String str = "error creating network adapter " + networkSettings.getProviderName();
                m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str);
                IronLog.INTERNAL.error(str);
                return null;
            }
            m21210a = new C7099p0(m21228a);
            concurrentHashMap = this.f15386b;
            adapterBaseWrapper = new AdapterBaseWrapper(m21210a, networkSettings);
        }
        concurrentHashMap.put(m21221b, adapterBaseWrapper);
        return m21210a;
    }

    /* renamed from: b */
    public void m21235b(String str, String str2) {
        this.f15387c = str;
        this.f15388d = str2;
    }

    /* renamed from: b */
    public void m21236b(boolean z) {
        synchronized (f15384n) {
            this.f15389e = Boolean.valueOf(z);
            Iterator<AbstractAdapter> it = this.f15385a.values().iterator();
            while (it.hasNext()) {
                m21225c(it.next());
            }
            for (AdapterBaseWrapper adapterBaseWrapper : this.f15386b.values()) {
                AdapterBaseInterface adapterBaseInterface = adapterBaseWrapper.getAdapterBaseInterface();
                if (!adapterBaseWrapper.getSettings().isCustomNetwork() && (adapterBaseInterface instanceof AdapterConsentInterface)) {
                    try {
                        ((AdapterConsentInterface) adapterBaseInterface).setConsent(z);
                    } catch (Exception e2) {
                        String str = "error while setting consent of " + adapterBaseInterface.getClass().getSimpleName() + ": " + e2.getLocalizedMessage();
                        m21213a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str);
                        m21223b(str);
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public ConcurrentHashMap<String, List<String>> m21237c() {
        return this.f15391g;
    }

    /* renamed from: d */
    public ConcurrentHashMap<String, AdapterBaseWrapper> m21238d() {
        return this.f15386b;
    }

    /* renamed from: e */
    public void m21239e() {
        this.f15385a.clear();
        this.f15386b.clear();
    }
}
