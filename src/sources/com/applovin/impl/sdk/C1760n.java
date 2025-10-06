package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.impl.mediation.C1579d;
import com.applovin.impl.mediation.C1634e;
import com.applovin.impl.mediation.C1638f;
import com.applovin.impl.mediation.C1640h;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.debugger.C1591b;
import com.applovin.impl.mediation.debugger.p088ui.testmode.C1633c;
import com.applovin.impl.mediation.p076a.C1546d;
import com.applovin.impl.mediation.p077b.C1566f;
import com.applovin.impl.mediation.p096e.C1636b;
import com.applovin.impl.p067a.p068a.C1473a;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.privacy.p098a.C1646a;
import com.applovin.impl.privacy.p098a.C1648c;
import com.applovin.impl.privacy.p098a.C1649d;
import com.applovin.impl.privacy.p099b.SharedPreferencesOnSharedPreferenceChangeListenerC1657b;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService;
import com.applovin.impl.sdk.network.C1776b;
import com.applovin.impl.sdk.network.C1778d;
import com.applovin.impl.sdk.network.C1780f;
import com.applovin.impl.sdk.network.PostbackServiceImpl;
import com.applovin.impl.sdk.p100a.C1684f;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p103c.C1710c;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.p103c.C1712e;
import com.applovin.impl.sdk.p104d.C1716c;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.p104d.C1720g;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1737l;
import com.applovin.impl.sdk.p105e.C1741p;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.C1808q;
import com.applovin.impl.sdk.utils.C1811t;
import com.applovin.impl.sdk.utils.C1814w;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinTargetingData;
import com.applovin.sdk.AppLovinUserSegment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.n */
/* loaded from: classes.dex */
public class C1760n {
    public static C1760n aAC;
    public static C1760n aAD;
    private static final boolean aAF;
    private static volatile C1678a aAG;

    /* renamed from: hr */
    protected static Context f5623hr;
    private String aAI;
    private WeakReference<Activity> aAJ;
    private long aAK;
    private boolean aAL;
    private long aAM;
    private boolean aAO;
    private AppLovinSdkSettings aAP;
    private AppLovinUserSegment aAQ;
    private AppLovinTargetingData aAR;
    private String aAS;
    private volatile AppLovinNativeAdService aAU;
    private volatile EventServiceImpl aAW;
    private volatile UserServiceImpl aAY;
    private volatile C1713d aBB;
    private volatile C1703b aBD;
    private volatile C1789t aBF;
    private volatile C1716c aBH;
    private volatile SessionTracker aBJ;
    private volatile C1790u aBL;
    private volatile C1699ae aBN;
    private volatile C1778d aBP;
    private volatile C1757k aBR;
    private volatile C1808q aBT;
    private volatile C1755i aBV;
    private volatile C1648c aBX;
    private volatile SharedPreferencesOnSharedPreferenceChangeListenerC1657b aBZ;
    private volatile CmpServiceImpl aBa;
    private volatile AppLovinSdk aBc;
    private volatile C1742q aBe;
    private volatile C1710c aBg;
    private volatile C1776b aBi;
    private volatile C1720g aBk;
    private volatile C1786q aBm;
    private volatile C1784o aBo;
    private volatile C1785p aBq;
    private volatile Boolean aBs;
    private volatile C1686aa aBt;
    private volatile C1712e aBv;
    private volatile C1759m aBx;
    private volatile C1811t aBz;
    private volatile C1591b aCB;
    private volatile C1821y aCD;
    private volatile C1579d aCF;
    private volatile C1633c aCH;
    private List<MaxAdFormat> aCJ;
    private String aCT;
    private AppLovinSdk.SdkInitializationListener aCU;
    private AppLovinSdk.SdkInitializationListener aCV;
    private AppLovinSdkConfiguration aCW;
    private volatile C1473a aCb;
    private volatile C1684f aCd;
    private volatile C1819w aCf;
    private volatile ArrayService aCh;
    private volatile C1787r aCj;
    private volatile PostbackServiceImpl aCl;
    private volatile C1780f aCn;
    private volatile C1752f aCp;
    private volatile C1638f aCr;
    private volatile C1634e aCt;
    private volatile MediationServiceImpl aCv;
    private volatile C1546d aCx;
    private volatile C1640h aCz;
    private volatile AppLovinAdServiceImpl age;
    private volatile C1820x logger;
    private static final Object aAH = new Object();
    private static final long aAE = System.currentTimeMillis();
    private final AtomicBoolean aAN = new AtomicBoolean();
    private final Object aAT = new Object();
    private final Object aAV = new Object();
    private final Object aAX = new Object();
    private final Object aAZ = new Object();
    private final Object aBb = new Object();
    private final Object aBd = new Object();
    private final Object aBf = new Object();
    private final Object aBh = new Object();
    private final Object aBj = new Object();
    private final Object aBl = new Object();
    private final Object aBn = new Object();
    private final Object aBp = new Object();
    private final Object aBr = new Object();
    private final Object aBu = new Object();
    private final Object aBw = new Object();
    private final Object aBy = new Object();
    private final Object aBA = new Object();
    private final Object aBC = new Object();
    private final Object aBE = new Object();
    private final Object aBG = new Object();
    private final Object aBI = new Object();
    private final Object aBK = new Object();
    private final Object aBM = new Object();
    private final Object aBO = new Object();
    private final Object aBQ = new Object();
    private final Object aBS = new Object();
    private final Object aBU = new Object();
    private final Object aBW = new Object();
    private final Object aBY = new Object();
    private final Object aCa = new Object();
    private final Object aCc = new Object();
    private final Object aCe = new Object();
    private final Object aCg = new Object();
    private final Object aCi = new Object();
    private final Object aCk = new Object();
    private final Object aCm = new Object();
    private final Object aCo = new Object();
    private final Object aCq = new Object();
    private final Object aCs = new Object();
    private final Object aCu = new Object();
    private final Object aCw = new Object();
    private final Object aCy = new Object();
    private final Object aCA = new Object();
    private final Object aCC = new Object();
    private final Object aCE = new Object();
    private final Object aCG = new Object();
    private final Object aCI = new Object();
    private final Object aCK = new Object();
    private final AtomicBoolean aCL = new AtomicBoolean(true);
    private final AtomicBoolean aCM = new AtomicBoolean();
    private boolean aCN = false;

    /* renamed from: iV */
    private boolean f5624iV = false;
    private boolean aCO = false;
    private boolean aCP = false;
    private boolean aCQ = false;
    private boolean aCR = false;
    private int aCS = 0;

    public static Context getApplicationContext() {
        return f5623hr;
    }

    /* renamed from: CH */
    public static long m9060CH() {
        return aAE;
    }

    /* renamed from: CI */
    public static boolean m9061CI() {
        return aAF;
    }

    static {
        boolean z;
        try {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.n$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC1812u.m9880LG();
                }
            });
            z = true;
        } finally {
            z = false;
            try {
            } finally {
            }
        }
    }

    public String getSdkKey() {
        return this.aAI;
    }

    /* renamed from: CJ */
    public long m9135CJ() {
        return this.aAK;
    }

    public AppLovinSdkSettings getSettings() {
        return this.aAP;
    }

    public AppLovinUserSegment getUserSegment() {
        return this.aAQ;
    }

    public AppLovinSdk getWrappingSdk() {
        return this.aBc;
    }

    /* renamed from: a */
    public void m9171a(AppLovinSdk appLovinSdk) {
        this.aBc = appLovinSdk;
    }

    /* renamed from: CK */
    public boolean m9136CK() {
        return this.aCO;
    }

    /* renamed from: CL */
    public String m9137CL() {
        return this.aCT;
    }

    public AppLovinSdkConfiguration getConfiguration() {
        return this.aCW;
    }

    public void initializeSdk(final AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        if (!isEnabled()) {
            this.aCU = sdkInitializationListener;
        } else if (sdkInitializationListener != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.n$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    C1760n.this.m9079b(sdkInitializationListener);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m9079b(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        sdkInitializationListener.onSdkInitialized(this.aCW);
    }

    /* renamed from: a */
    public void m9172a(String str, AppLovinSdkSettings appLovinSdkSettings, Context context) {
        this.aAI = str;
        this.aAK = System.currentTimeMillis();
        this.aCN = true;
        this.aAP = appLovinSdkSettings;
        this.aAQ = new C1754h();
        this.aAR = new AppLovinTargetingDataImpl();
        this.aCW = new SdkConfigurationImpl(null, this);
        f5623hr = context.getApplicationContext();
        if (!m9061CI()) {
            throw new RuntimeException("As of version 12.0.0, the AppLovin MAX SDK requires Java 8. For more information visit our docs: https://dash.applovin.com/documentation/mediation/android/getting-started/integration");
        }
        if (context instanceof Activity) {
            this.aAJ = new WeakReference<>((Activity) context);
        }
        if ("HSrCHRtOan6wp2kwOIGJC1RDtuSrF2mWVbio2aBcMHX9KF3iTJ1lLSzCKP1ZSo5yNolPNw1kCTtWpxELFF4ah1".equalsIgnoreCase(str)) {
            this.aAL = true;
            aAD = this;
        } else if (aAC == null) {
            aAC = this;
        } else {
            C1820x.m10024H("AppLovinSdk", "Multiple SDK instances detected");
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        boolean z = context.getSharedPreferences("com.applovin.sdk.1", 0).getBoolean("com.applovin.sdk." + AbstractC1812u.m9958dD(str) + ".lisvib", false);
        this.aAO = z;
        if (!z) {
            m9054Bj();
            m9055Bk();
        } else {
            AbstractC1812u.m9968k(new Runnable() { // from class: com.applovin.impl.sdk.n$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    C1760n.this.m9055Bk();
                }
            });
        }
        StrictMode.setThreadPolicy(allowThreadDiskReads);
    }

    /* renamed from: Bj */
    private void m9054Bj() {
        this.aBv = new C1712e(this);
        this.aBg = new C1710c(this);
        this.logger = new C1820x(this);
        this.aBF = new C1789t(this);
        this.aBB = new C1713d(this);
        this.aBD = new C1703b(this);
        this.aAW = new EventServiceImpl(this);
        this.aAY = new UserServiceImpl(this);
        this.aBH = new C1716c(this);
        this.aBe = new C1742q(this);
        this.aBi = new C1776b(this);
        this.aBk = new C1720g(this);
        this.aCd = new C1684f(this);
        this.aBT = new C1808q(this);
        if (((Boolean) m9165a(C1709b.aOo)).booleanValue()) {
            this.aBm = new C1786q(this);
            this.aBq = new C1785p(this);
        } else {
            this.aBo = new C1784o(this);
        }
        m9059CG();
        this.age = new AppLovinAdServiceImpl(this);
        this.aAU = new AppLovinNativeAdService(this);
        this.aBJ = new SessionTracker(this);
        this.aBL = new C1790u(this);
        this.aBN = new C1699ae(this);
        this.aCl = new PostbackServiceImpl(this);
        this.aCp = new C1752f(this);
        this.aCr = new C1638f(this);
        this.aCt = new C1634e(this);
        this.aCv = new MediationServiceImpl(this);
        this.aCx = new C1546d(this);
        this.aCD = new C1821y(this);
        this.aCB = new C1591b(this);
        this.aCz = new C1640h();
        this.aCF = new C1579d(this);
        this.aBx = new C1759m(this);
        this.aBV = new C1755i(this);
        this.aCH = new C1633c(this);
        this.aBX = new C1648c(this);
        this.aBZ = new SharedPreferencesOnSharedPreferenceChangeListenerC1657b(this);
        this.aCb = new C1473a(this);
        this.aCf = new C1819w(this);
        this.aCh = new ArrayService(this);
        this.aCj = new C1787r(this);
        this.aCn = new C1780f(this);
        this.aBR = new C1757k(this);
        this.aBz = new C1811t(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Bk */
    public void m9055Bk() {
        Context context = f5623hr;
        final C1820x m9105BN = m9105BN();
        C1712e m9114BX = m9114BX();
        C1742q m9106BO = m9106BO();
        final C1648c m9149Cl = m9149Cl();
        m9067E(context);
        m9142Ce();
        m9159Cv();
        m9155Cr();
        m9161Cx().m8098a(MaxAdapter.InitializationStatus.INITIALIZING);
        if (this.aAP.isExceptionHandlerEnabled() && ((Boolean) m9165a(C1709b.aKA)).booleanValue()) {
            AppLovinExceptionHandler.shared().addSdk(this);
            AppLovinExceptionHandler.shared().enable();
        }
        if (((Boolean) m9165a(C1709b.aNW)).booleanValue()) {
            this.aBP = new C1778d(context);
        }
        if (TextUtils.isEmpty(this.aAI)) {
            C1820x.m10024H("AppLovinSdk", "Unable to find AppLovin SDK key. Please add  meta-data android:name=\"applovin.sdk.key\" android:value=\"YOUR_SDK_KEY_HERE\" into AndroidManifest.xml.");
            C1820x.m10024H("AppLovinSdk", "Called with an invalid SDK key from: " + Log.getStackTraceString(new Throwable("")));
        }
        if (this.aAI.length() != 86 && AbstractC1812u.m9946b(context, this)) {
            C1820x.m10024H("AppLovinSdk", "Please double-check that you entered your SDK key correctly (" + this.aAI + ") : " + Log.getStackTraceString(new Throwable("")));
        }
        if (AbstractC1812u.m9877LD()) {
            C1820x.m10024H("AppLovinSdk", "Failed to find class for name: com.applovin.sdk.AppLovinSdk. Please ensure proguard rules have not been omitted from the build.");
        }
        if (!AbstractC1812u.m9890O(this)) {
            C1820x.m10024H("AppLovinSdk", "Detected non-Android core JSON library. Please double-check that none of your third party libraries include custom implementation of org.json.JSONObject.");
        }
        if (AbstractC1812u.m9929ae(context)) {
            this.aAP.setVerboseLogging(true);
        }
        m9107BP().m8716a(C1709b.aKq, Boolean.valueOf(this.aAP.isVerboseLoggingEnabled()));
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        if (TextUtils.isEmpty((String) m9114BX.m8734b((C1711d<C1711d<String>>) C1711d.aRh, (C1711d<String>) null, defaultSharedPreferences))) {
            this.aCO = true;
            m9114BX.m8730a((C1711d<C1711d<String>>) C1711d.aRh, (C1711d<String>) Boolean.toString(true), defaultSharedPreferences);
        } else {
            m9114BX.m8730a((C1711d<C1711d<String>>) C1711d.aRh, (C1711d<String>) Boolean.toString(false), defaultSharedPreferences);
        }
        if (((Boolean) m9114BX.m8733b(C1711d.aRi, false)).booleanValue()) {
            if (C1820x.m10022Fn()) {
                m9105BN.m10033f("AppLovinSdk", "Initializing SDK for non-maiden launch");
            }
            this.aCP = true;
        } else {
            if (C1820x.m10022Fn()) {
                m9105BN.m10033f("AppLovinSdk", "Initializing SDK for maiden launch");
            }
            m9114BX.m8729a(C1711d.aRi, true);
            m9114BX.m8729a(C1711d.aRt, Boolean.valueOf(m9149Cl.isEnabled()));
        }
        String str = (String) m9114BX.m8733b(C1711d.aRj, null);
        if (StringUtils.isValidString(str)) {
            if (AppLovinSdk.VERSION_CODE > AbstractC1812u.m9961dG(str)) {
                m9114BX.m8729a(C1711d.aRj, AppLovinSdk.VERSION);
            }
        } else {
            m9114BX.m8729a(C1711d.aRj, AppLovinSdk.VERSION);
        }
        final boolean m9685aa = C1800i.m9685aa(getApplicationContext());
        long parseInt = StringUtils.parseInt(this.aAP.getExtraParameters().get(AppLovinSdkExtraParameterKey.INITIALIZATION_DELAY_MILLIS), ((Integer) m9165a(C1709b.aOZ)).intValue());
        m9106BO.m8930a(new C1724ab(this, true, "scheduleAdLoadIntegrationError", new Runnable() { // from class: com.applovin.impl.sdk.n$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                C1760n.this.m9065CP();
            }
        }), C1742q.b.MAIN, parseInt);
        m9106BO.m8930a(new C1724ab(this, true, "sdkInit", new Runnable() { // from class: com.applovin.impl.sdk.n$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                C1760n.this.m9076a(m9685aa, m9105BN, m9149Cl);
            }
        }), C1742q.b.MAIN, parseInt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CP */
    public /* synthetic */ void m9065CP() {
        if (!m9121Br() || m9120Bq()) {
            return;
        }
        C1818v.m10010w(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m9076a(boolean z, C1820x c1820x, C1648c c1648c) {
        synchronized (this.aCK) {
            if (!((Boolean) m9165a(C1709b.aNX)).booleanValue() || z) {
                m9118Bm();
            }
            if (((Boolean) m9165a(C1709b.aNW)).booleanValue() && !z) {
                if (C1820x.m10022Fn()) {
                    c1820x.m10034g("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
                }
                m9058Bw();
            }
            if (c1648c.m8275zX() == C1649d.a.TERMS) {
                if (m9121Br()) {
                    if (C1820x.m10022Fn()) {
                        c1820x.m10033f("AppLovinSdk", "MAX mediation detected... Generating consent flow...");
                    }
                    c1648c.m8270Aa();
                    c1648c.m8272a(m9134CF(), new C1648c.a() { // from class: com.applovin.impl.sdk.n.1
                        @Override // com.applovin.impl.privacy.p098a.C1648c.a
                        public void onFlowCompleted(C1646a c1646a) {
                        }
                    });
                } else if (C1820x.m10022Fn()) {
                    c1820x.m10033f("AppLovinSdk", "non-MAX mediation detected, mediation provider is: " + this.aAS);
                }
            }
        }
    }

    /* renamed from: aK */
    public void m9175aK(boolean z) {
        synchronized (this.aCK) {
            this.aCN = false;
            this.f5624iV = z;
        }
        if (z) {
            List<String> m9178b = m9178b(C1708a.aJe);
            if (m9178b.isEmpty()) {
                m9106BO().m8927KM();
                m9125Bv();
                return;
            }
            Long l2 = (Long) m9165a(C1708a.aJf);
            C1724ab c1724ab = new C1724ab(this, true, "timeoutInitAdapters", new Runnable() { // from class: com.applovin.impl.sdk.n$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    C1760n.this.m9064CO();
                }
            });
            m9105BN();
            if (C1820x.m10022Fn()) {
                m9105BN().m10033f("AppLovinSdk", "Waiting for required adapters to init: " + m9178b + " - timing out in " + l2 + "ms...");
            }
            m9106BO().m8931a(c1724ab, C1742q.b.MEDIATION_TIMEOUT, l2.longValue(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CO */
    public /* synthetic */ void m9064CO() {
        if (m9106BO().isInitialized()) {
            return;
        }
        m9105BN();
        if (C1820x.m10022Fn()) {
            m9105BN().m10033f("AppLovinSdk", "Timing out adapters init...");
        }
        m9106BO().m8927KM();
        m9125Bv();
    }

    /* renamed from: e */
    public void m9183e(C1566f c1566f) {
        if (m9106BO().isInitialized()) {
            return;
        }
        List<String> m9178b = m9178b(C1708a.aJe);
        if (m9178b.size() <= 0 || !m9161Cx().m8101tV().keySet().containsAll(m9178b)) {
            return;
        }
        m9105BN();
        if (C1820x.m10022Fn()) {
            m9105BN().m10033f("AppLovinSdk", "All required adapters initialized");
        }
        m9106BO().m8927KM();
        m9125Bv();
    }

    /* renamed from: Bl */
    public void m9117Bl() {
        synchronized (this.aCK) {
            if (!this.aCN && !this.f5624iV) {
                m9118Bm();
            }
        }
    }

    /* renamed from: Bm */
    public void m9118Bm() {
        synchronized (this.aCK) {
            this.aCN = true;
            m9106BO().m8926KL();
            m9056Bn();
        }
    }

    /* renamed from: Bn */
    private void m9056Bn() {
        C1742q m9106BO = m9106BO();
        int i2 = this.aCS + 1;
        this.aCS = i2;
        m9106BO.m8929a(new C1737l(i2, this, new C1737l.a() { // from class: com.applovin.impl.sdk.n.2
            @Override // com.applovin.impl.sdk.p105e.C1737l.a
            /* renamed from: G */
            public void mo8911G(JSONObject jSONObject) {
                boolean z = jSONObject != null && jSONObject.length() > 0;
                C1760n.this.m9066D(jSONObject);
                C1753g.m8987o(C1760n.this);
                C1800i.m9682a(jSONObject, z, C1760n.this);
                C1760n.this.m9130CB().m7778h(JsonUtils.getBoolean(jSONObject, "smd", false).booleanValue(), JsonUtils.getInt(jSONObject, "smd_delay_sec", 2));
                C1760n c1760n = C1760n.this;
                c1760n.aCJ = c1760n.m9069F(jSONObject);
                if (z) {
                    List<String> explode = CollectionUtils.explode(JsonUtils.getString(jSONObject, "eaaui", ""));
                    C1760n c1760n2 = C1760n.this;
                    c1760n2.aCW = new SdkConfigurationImpl(explode, c1760n2);
                }
                C1760n.this.m9133CE().m8090f(jSONObject);
                C1760n.this.m9068E(jSONObject);
                C1804m.m9772bj(((Boolean) C1760n.this.m9165a(C1709b.aQN)).booleanValue());
                C1804m.m9773bk(((Boolean) C1760n.this.m9165a(C1709b.aQO)).booleanValue());
                if (C1760n.this.m9120Bq() || !C1760n.this.m9121Br()) {
                    C1760n.this.m9085cz("Initializing SDK in non-MAX environment...");
                } else if (C1760n.this.m9149Cl().m8275zX() != C1649d.a.UNIFIED) {
                    C1760n.this.m9085cz("Initializing SDK in MAX environment...");
                } else {
                    Activity m9134CF = C1760n.this.m9134CF();
                    if (!C1760n.this.aCM.compareAndSet(false, true)) {
                        C1760n.this.m9085cz("Initializing SDK in MAX environment...");
                    } else {
                        C1760n.this.m9149Cl().m8270Aa();
                        C1760n.this.m9149Cl().m8272a(m9134CF, new C1648c.a() { // from class: com.applovin.impl.sdk.n.2.1
                            @Override // com.applovin.impl.privacy.p098a.C1648c.a
                            public void onFlowCompleted(C1646a c1646a) {
                                C1760n.this.m9085cz("Initializing SDK in MAX environment...");
                            }
                        });
                    }
                }
                if (!((Boolean) C1760n.this.m9165a(C1709b.aNW)).booleanValue() || z || !C1800i.m9685aa(C1760n.getApplicationContext())) {
                    C1760n.this.m9057Bo();
                    return;
                }
                C1760n.this.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1760n.this.m9105BN().m10034g("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
                }
                C1760n.this.m9058Bw();
            }
        }), C1742q.b.MAIN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Bo */
    public void m9057Bo() {
        Long l2 = (Long) m9165a(C1709b.aOf);
        if (l2.longValue() >= 0 && this.aAN.compareAndSet(false, true)) {
            C1814w.m9984a(l2.longValue(), false, this, new Runnable() { // from class: com.applovin.impl.sdk.n$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    C1760n.this.m9063CN();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CN */
    public /* synthetic */ void m9063CN() {
        C1742q m9106BO = m9106BO();
        int i2 = this.aCS + 1;
        this.aCS = i2;
        m9106BO.m8929a(new C1737l(i2, this, new C1737l.a() { // from class: com.applovin.impl.sdk.n.3
            @Override // com.applovin.impl.sdk.p105e.C1737l.a
            /* renamed from: G */
            public void mo8911G(JSONObject jSONObject) {
                if (jSONObject != null && jSONObject.length() > 0) {
                    C1760n.this.m9066D(jSONObject);
                }
                C1760n.this.aAN.set(false);
                C1760n.this.m9057Bo();
            }
        }), C1742q.b.MAIN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public void m9066D(JSONObject jSONObject) {
        this.aAM = System.currentTimeMillis();
        C1800i.m9693j(jSONObject, this);
        C1800i.m9692i(jSONObject, this);
        C1800i.m9694k(jSONObject, this);
        C1636b.m8106d(jSONObject, this);
        C1636b.m8108e(jSONObject, this);
        C1636b.m8109f(jSONObject, this);
        C1636b.m8110z(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cz */
    public void m9085cz(String str) {
        m9105BN();
        if (C1820x.m10022Fn()) {
            m9105BN().m10033f("AppLovinSdk", str);
        }
        m9106BO().m8932b(new C1741p(this));
    }

    /* renamed from: Bp */
    public boolean m9119Bp() {
        boolean z;
        synchronized (this.aCK) {
            z = this.aCN;
        }
        return z;
    }

    public boolean isEnabled() {
        boolean z;
        synchronized (this.aCK) {
            z = this.f5624iV;
        }
        return z;
    }

    /* renamed from: Bq */
    public boolean m9120Bq() {
        return this.aAL;
    }

    /* renamed from: Br */
    public boolean m9121Br() {
        return StringUtils.containsIgnoreCase(getMediationProvider(), AppLovinMediationProvider.MAX);
    }

    /* renamed from: Bs */
    public boolean m9122Bs() {
        return AbstractC1812u.m9959dE("com.unity3d.player.UnityPlayerActivity");
    }

    /* renamed from: Bt */
    public void m9123Bt() {
        String str = (String) m9114BX().m8733b(C1711d.aRj, null);
        if (StringUtils.isValidString(str)) {
            if (AppLovinSdk.VERSION_CODE < AbstractC1812u.m9961dG(str)) {
                C1820x.m10024H("AppLovinSdk", "Current version (" + AppLovinSdk.VERSION + ") is older than earlier installed version (" + str + "), which may cause compatibility issues.");
            }
        }
    }

    /* renamed from: Bu */
    public void m9124Bu() {
        m9145Ch().m9018Bd();
    }

    /* renamed from: Bv */
    public void m9125Bv() {
        final AppLovinSdk.SdkInitializationListener sdkInitializationListener;
        if ((m9149Cl().m8276zY() && m9149Cl().m8275zX() == C1649d.a.UNIFIED) || (sdkInitializationListener = this.aCU) == null) {
            return;
        }
        if (isEnabled()) {
            this.aCU = null;
            this.aCV = null;
            m9161Cx().m8098a(MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS);
        } else {
            if (this.aCV == sdkInitializationListener) {
                return;
            }
            m9161Cx().m8098a(MaxAdapter.InitializationStatus.INITIALIZED_FAILURE);
            if (((Boolean) m9165a(C1709b.aKw)).booleanValue()) {
                this.aCU = null;
            } else {
                this.aCV = sdkInitializationListener;
            }
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.n$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1760n.this.m9075a(sdkInitializationListener);
            }
        }, Math.max(0L, ((Long) m9165a(C1709b.aKx)).longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m9075a(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        m9105BN();
        if (C1820x.m10022Fn()) {
            m9105BN().m10033f("AppLovinSdk", "Calling back publisher's initialization completion handler...");
        }
        sdkInitializationListener.onSdkInitialized(this.aCW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Bw */
    public void m9058Bw() {
        final C1778d m9164G = m9164G(f5623hr);
        m9164G.m9268a(new C1778d.a() { // from class: com.applovin.impl.sdk.n.4
            @Override // com.applovin.impl.sdk.network.C1778d.a
            /* renamed from: CR */
            public void mo9186CR() {
            }

            @Override // com.applovin.impl.sdk.network.C1778d.a
            /* renamed from: CQ */
            public void mo9185CQ() {
                C1760n.this.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1760n.this.m9105BN().m10034g("AppLovinSdk", "Connected to internet - re-initializing SDK");
                }
                synchronized (C1760n.this.aCK) {
                    if (!C1760n.this.aCN) {
                        C1760n.this.m9118Bm();
                    }
                }
                m9164G.m9269b(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public void m9068E(JSONObject jSONObject) {
        Iterator it = JsonUtils.getList(jSONObject, "error_messages", Collections.emptyList()).iterator();
        while (it.hasNext()) {
            C1820x.m10024H("AppLovinSdk", (String) it.next());
        }
    }

    /* renamed from: Bx */
    public void m9126Bx() {
        C1820x.m10024H("AppLovinSdk", "Resetting SDK state...");
        long m8785b = m9109BR().m8785b(C1719f.aTa);
        m9107BP().m8712JH();
        m9107BP().m8710JF();
        m9109BR().m8779JW();
        m9109BR().m8786b(C1719f.aTa, m8785b + 1);
        if (this.aCL.compareAndSet(true, false)) {
            m9118Bm();
        } else {
            this.aCL.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public List<MaxAdFormat> m9069F(JSONObject jSONObject) {
        List asList = Arrays.asList(JsonUtils.getString(jSONObject, "eaf", "").split(","));
        ArrayList arrayList = new ArrayList(asList.size());
        Iterator it = asList.iterator();
        while (it.hasNext()) {
            MaxAdFormat formatFromString = MaxAdFormat.formatFromString((String) it.next());
            if (formatFromString != null) {
                arrayList.add(formatFromString);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public <T> T m9165a(C1709b<T> c1709b) {
        return (T) m9107BP().m8715a(c1709b);
    }

    /* renamed from: b */
    public List<String> m9178b(C1709b<String> c1709b) {
        return m9107BP().m8717b(c1709b);
    }

    /* renamed from: c */
    public List<MaxAdFormat> m9181c(C1709b<String> c1709b) {
        return m9107BP().m8718c(c1709b);
    }

    /* renamed from: a */
    public boolean m9174a(C1709b<String> c1709b, MaxAdFormat maxAdFormat) {
        return m9181c(c1709b).contains(maxAdFormat);
    }

    /* renamed from: a */
    public <T> void m9169a(C1711d<T> c1711d, T t) {
        m9114BX().m8729a(c1711d, t);
    }

    /* renamed from: a */
    public <T> void m9170a(C1711d<T> c1711d, T t, SharedPreferences sharedPreferences) {
        m9114BX().m8730a((C1711d<C1711d<T>>) c1711d, (C1711d<T>) t, sharedPreferences);
    }

    /* renamed from: a */
    public <T> void m9173a(String str, T t, SharedPreferences.Editor editor) {
        m9114BX().m8731a(str, (String) t, editor);
    }

    /* renamed from: a */
    public <T> T m9166a(C1711d<T> c1711d) {
        return (T) m9176b((C1711d<C1711d<T>>) c1711d, (C1711d<T>) null);
    }

    /* renamed from: b */
    public <T> T m9176b(C1711d<T> c1711d, T t) {
        return (T) m9114BX().m8733b(c1711d, t);
    }

    /* renamed from: b */
    public <T> T m9177b(C1711d<T> c1711d, T t, SharedPreferences sharedPreferences) {
        return (T) m9114BX().m8734b((C1711d<C1711d<T>>) c1711d, (C1711d<T>) t, sharedPreferences);
    }

    /* renamed from: a */
    public <T> T m9167a(String str, T t, Class<?> cls, SharedPreferences sharedPreferences) {
        return (T) C1712e.m8722a(str, t, cls, sharedPreferences);
    }

    /* renamed from: b */
    public <T> void m9179b(C1711d<T> c1711d) {
        m9114BX().m8735b(c1711d);
    }

    /* renamed from: a */
    public void m9168a(SharedPreferences sharedPreferences) {
        m9114BX().m8728a(sharedPreferences);
    }

    /* renamed from: cl */
    public static String m9084cl(String str) {
        return m9077b(str, (List<String>) null);
    }

    /* renamed from: gA */
    public static String m9086gA(int i2) {
        return m9080c(i2, (List<String>) null);
    }

    /* renamed from: b */
    public static String m9077b(String str, List<String> list) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Context applicationContext = getApplicationContext();
        return m9080c(applicationContext.getResources().getIdentifier(str, "string", applicationContext.getPackageName()), list);
    }

    /* renamed from: c */
    public static String m9080c(int i2, List<String> list) {
        String string = getApplicationContext().getResources().getString(i2);
        return list != null ? String.format(string, list.toArray()) : string;
    }

    /* renamed from: g */
    public boolean m9184g(MaxAdFormat maxAdFormat) {
        List<MaxAdFormat> list = this.aCJ;
        return (list == null || list.size() <= 0 || this.aCJ.contains(maxAdFormat)) ? false : true;
    }

    public void showMediationDebugger() {
        showMediationDebugger(null);
    }

    public void showMediationDebugger(Map<String, List<?>> map) {
        m9130CB().showMediationDebugger(map);
    }

    public void showCreativeDebugger() {
        m9152Co().showCreativeDebugger();
    }

    /* renamed from: bN */
    public void m9180bN(long j2) {
        m9115BY().m9051bL(j2);
    }

    /* renamed from: By */
    public long m9127By() {
        if (this.aAM == 0) {
            return -1L;
        }
        return System.currentTimeMillis() - this.aAM;
    }

    public void setPluginVersion(final String str) {
        C1820x.m10019D("AppLovinSdk", "Setting plugin version: " + str);
        if (AbstractC1812u.m9882Lx() && this.aAO) {
            AbstractC1812u.m9968k(new Runnable() { // from class: com.applovin.impl.sdk.n$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    C1760n.this.m9083cC(str);
                }
            });
        } else {
            m9107BP().m8716a(C1709b.aOD, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cC */
    public /* synthetic */ void m9083cC(String str) {
        m9107BP().m8716a(C1709b.aOD, str);
    }

    /* renamed from: cA */
    public void m9182cA(final String str) {
        m9105BN();
        if (C1820x.m10022Fn()) {
            m9105BN().m10033f("AppLovinSdk", "Setting user id: " + str);
        }
        if (StringUtils.isValidString(str) && str.length() > AbstractC1812u.m9965gX(8)) {
            C1820x.m10024H("AppLovinSdk", "Provided user id longer than supported (" + str.length() + " bytes, " + AbstractC1812u.m9965gX(8) + " maximum)");
        }
        if (AbstractC1812u.m9882Lx() && this.aAO) {
            AbstractC1812u.m9968k(new Runnable() { // from class: com.applovin.impl.sdk.n$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    C1760n.this.m9082cB(str);
                }
            });
        } else {
            m9116BZ().m9868cA(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cB */
    public /* synthetic */ void m9082cB(String str) {
        m9116BZ().m9868cA(str);
    }

    /* renamed from: Bz */
    public String m9128Bz() {
        return m9116BZ().m9866Bz();
    }

    /* renamed from: BA */
    public String m9093BA() {
        return m9116BZ().m9865BA();
    }

    /* renamed from: BB */
    public String m9094BB() {
        return m9116BZ().m9867Lv();
    }

    /* renamed from: BC */
    public AppLovinTargetingDataImpl m9095BC() {
        return (AppLovinTargetingDataImpl) this.aAR;
    }

    public void setMediationProvider(String str) {
        m9105BN();
        if (C1820x.m10022Fn()) {
            m9105BN().m10033f("AppLovinSdk", "setMediationProvider(mediationProvider=" + str + ")");
        }
        if (str != null && (str.isEmpty() || str.length() > 64 || !StringUtils.isAlphaNumeric(str))) {
            C1820x.m10024H("AppLovinSdk", "Mediation provider set to invalid value: " + str + ". Please use a valid mediation provider (e.g., AppLovinMediationProvider.MAX)");
            return;
        }
        this.aAS = str;
        if (AbstractC1812u.m9882Lx() && this.aAO) {
            AbstractC1812u.m9968k(new Runnable() { // from class: com.applovin.impl.sdk.n$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    C1760n.this.m9062CM();
                }
            });
        } else {
            m9179b(C1711d.aRN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CM */
    public /* synthetic */ void m9062CM() {
        m9179b(C1711d.aRN);
    }

    public String getMediationProvider() {
        String str = (String) m9166a(C1711d.aRN);
        return StringUtils.isValidString(str) ? str : this.aAS;
    }

    /* renamed from: E */
    public static C1678a m9067E(Context context) {
        if (aAG == null) {
            synchronized (aAH) {
                if (aAG == null) {
                    aAG = new C1678a(context);
                }
            }
        }
        return aAG;
    }

    /* renamed from: F */
    public static void m9070F(Context context) {
        if (context == null) {
            return;
        }
        f5623hr = context.getApplicationContext();
    }

    /* renamed from: BD */
    public AppLovinAdServiceImpl m9096BD() {
        if (this.age == null) {
            synchronized (this.aAT) {
                if (this.age == null) {
                    this.age = new AppLovinAdServiceImpl(this);
                }
            }
        }
        return this.age;
    }

    /* renamed from: BE */
    public AppLovinNativeAdService m9097BE() {
        if (this.aAU == null) {
            synchronized (this.aAV) {
                if (this.aAU == null) {
                    this.aAU = new AppLovinNativeAdService(this);
                }
            }
        }
        return this.aAU;
    }

    /* renamed from: BF */
    public EventServiceImpl m9098BF() {
        if (this.aAW == null) {
            synchronized (this.aAX) {
                if (this.aAW == null) {
                    this.aAW = new EventServiceImpl(this);
                }
            }
        }
        return this.aAW;
    }

    /* renamed from: BG */
    public UserServiceImpl m9099BG() {
        if (this.aAY == null) {
            synchronized (this.aAZ) {
                if (this.aAY == null) {
                    this.aAY = new UserServiceImpl(this);
                }
            }
        }
        return this.aAY;
    }

    /* renamed from: BH */
    public void m9100BH() {
        if (StringUtils.isValidString(this.aCT)) {
            return;
        }
        this.aCT = AppLovinMediationProvider.MAX;
        m9105BN();
        if (C1820x.m10022Fn()) {
            m9105BN().m10033f("AppLovinSdk", "Detected mediation provider: MAX");
        }
    }

    /* renamed from: BI */
    public String m9101BI() {
        boolean z;
        if (StringUtils.isValidString(this.aCT)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Map<String, String> m9052BJ = m9052BJ();
        List<String> m9178b = m9178b(C1709b.aPc);
        Boolean bool = (Boolean) m9165a(C1709b.aPd);
        if (m9052BJ.isEmpty() && !bool.booleanValue()) {
            return null;
        }
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            Integer num = (Integer) m9165a(C1709b.aPb);
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (num.intValue() <= 0) {
                    break;
                }
                String className = stackTraceElement.getClassName();
                Iterator<String> it = m9178b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (className.startsWith(it.next())) {
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    for (Map.Entry<String, String> entry : m9052BJ.entrySet()) {
                        if (className.startsWith(entry.getKey())) {
                            this.aCT = entry.getValue();
                            m9105BN();
                            if (C1820x.m10022Fn()) {
                                m9105BN().m10033f("AppLovinSdk", "Detected mediation provider: " + this.aCT);
                            }
                            return null;
                        }
                    }
                    if (bool.booleanValue()) {
                        arrayList.add(className);
                    }
                    num = Integer.valueOf(num.intValue() - 1);
                }
            }
        } catch (Throwable th) {
            m9156Cs().m9562d("AppLovinSdk", "detectMediationProvider", th);
        }
        this.aCT = "unknown";
        m9105BN();
        if (C1820x.m10022Fn()) {
            m9105BN().m10035h("AppLovinSdk", "Unable to detect mediation provider");
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return StringUtils.join(",", arrayList);
    }

    /* renamed from: BJ */
    private Map<String, String> m9052BJ() {
        try {
            return JsonUtils.toStringMap(new JSONObject((String) m9165a(C1709b.aPa)));
        } catch (JSONException unused) {
            return Collections.emptyMap();
        }
    }

    /* renamed from: BK */
    public Activity m9102BK() {
        WeakReference<Activity> weakReference = this.aAJ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: BL */
    public boolean m9103BL() {
        return this.aCP;
    }

    /* renamed from: BM */
    public C1678a m9104BM() {
        return m9067E(f5623hr);
    }

    /* renamed from: BN */
    public C1820x m9105BN() {
        if (this.logger == null) {
            synchronized (this.aBd) {
                if (this.logger == null) {
                    this.logger = new C1820x(this);
                }
            }
        }
        return this.logger;
    }

    /* renamed from: BO */
    public C1742q m9106BO() {
        if (this.aBe == null) {
            synchronized (this.aBf) {
                if (this.aBe == null) {
                    this.aBe = new C1742q(this);
                }
            }
        }
        return this.aBe;
    }

    /* renamed from: BP */
    public C1710c m9107BP() {
        if (this.aBg == null) {
            synchronized (this.aBh) {
                if (this.aBg == null) {
                    this.aBg = new C1710c(this);
                }
            }
        }
        return this.aBg;
    }

    /* renamed from: BQ */
    public C1776b m9108BQ() {
        if (this.aBi == null) {
            synchronized (this.aBj) {
                if (this.aBi == null) {
                    this.aBi = new C1776b(this);
                }
            }
        }
        return this.aBi;
    }

    /* renamed from: BR */
    public C1720g m9109BR() {
        if (this.aBk == null) {
            synchronized (this.aBl) {
                if (this.aBk == null) {
                    this.aBk = new C1720g(this);
                }
            }
        }
        return this.aBk;
    }

    /* renamed from: BS */
    public C1784o m9110BS() {
        if (this.aBo == null) {
            synchronized (this.aBp) {
                if (this.aBo == null) {
                    this.aBo = new C1784o(this);
                }
            }
        }
        return this.aBo;
    }

    /* renamed from: BT */
    private boolean m9053BT() {
        if (this.aBs == null) {
            this.aBs = (Boolean) m9165a(C1709b.aOo);
        }
        return Boolean.TRUE.equals(this.aBs);
    }

    /* renamed from: BU */
    public C1786q m9111BU() {
        if (m9053BT() && this.aBm == null) {
            synchronized (this.aBn) {
                if (this.aBm == null) {
                    this.aBm = new C1786q(this);
                }
            }
        }
        return this.aBm;
    }

    /* renamed from: BV */
    public C1785p m9112BV() {
        if (m9053BT() && this.aBq == null) {
            synchronized (this.aBr) {
                if (this.aBq == null) {
                    this.aBq = new C1785p(this);
                }
            }
        }
        return this.aBq;
    }

    /* renamed from: BW */
    public C1686aa m9113BW() {
        if (this.aBt == null) {
            synchronized (this.aBu) {
                if (this.aBt == null) {
                    m9059CG();
                }
            }
        }
        return this.aBt;
    }

    /* renamed from: BX */
    public C1712e m9114BX() {
        if (this.aBv == null) {
            synchronized (this.aBw) {
                if (this.aBv == null) {
                    this.aBv = new C1712e(this);
                }
            }
        }
        return this.aBv;
    }

    /* renamed from: BY */
    public C1759m m9115BY() {
        if (this.aBx == null) {
            synchronized (this.aBy) {
                if (this.aBx == null) {
                    this.aBx = new C1759m(this);
                }
            }
        }
        return this.aBx;
    }

    /* renamed from: BZ */
    public C1811t m9116BZ() {
        if (this.aBz == null) {
            synchronized (this.aBA) {
                if (this.aBz == null) {
                    this.aBz = new C1811t(this);
                }
            }
        }
        return this.aBz;
    }

    /* renamed from: Ca */
    public C1713d m9138Ca() {
        if (this.aBB == null) {
            synchronized (this.aBC) {
                if (this.aBB == null) {
                    this.aBB = new C1713d(this);
                }
            }
        }
        return this.aBB;
    }

    /* renamed from: Cb */
    public C1703b m9139Cb() {
        if (this.aBD == null) {
            synchronized (this.aBE) {
                if (this.aBD == null) {
                    this.aBD = new C1703b(this);
                }
            }
        }
        return this.aBD;
    }

    /* renamed from: Cc */
    public C1789t m9140Cc() {
        if (this.aBF == null) {
            synchronized (this.aBG) {
                if (this.aBF == null) {
                    this.aBF = new C1789t(this);
                }
            }
        }
        return this.aBF;
    }

    /* renamed from: Cd */
    public C1716c m9141Cd() {
        if (this.aBH == null) {
            synchronized (this.aBI) {
                if (this.aBH == null) {
                    this.aBH = new C1716c(this);
                }
            }
        }
        return this.aBH;
    }

    /* renamed from: Ce */
    public SessionTracker m9142Ce() {
        if (this.aBJ == null) {
            synchronized (this.aBK) {
                if (this.aBJ == null) {
                    this.aBJ = new SessionTracker(this);
                }
            }
        }
        return this.aBJ;
    }

    /* renamed from: Cf */
    public C1790u m9143Cf() {
        if (this.aBL == null) {
            synchronized (this.aBM) {
                if (this.aBL == null) {
                    this.aBL = new C1790u(this);
                }
            }
        }
        return this.aBL;
    }

    /* renamed from: Cg */
    public C1699ae m9144Cg() {
        if (this.aBN == null) {
            synchronized (this.aBO) {
                if (this.aBN == null) {
                    this.aBN = new C1699ae(this);
                }
            }
        }
        return this.aBN;
    }

    /* renamed from: G */
    public C1778d m9164G(Context context) {
        if (this.aBP == null) {
            synchronized (this.aBQ) {
                if (this.aBP == null) {
                    this.aBP = new C1778d(context);
                }
            }
        }
        return this.aBP;
    }

    /* renamed from: Ch */
    public C1757k m9145Ch() {
        if (this.aBR == null) {
            synchronized (this.aBS) {
                if (this.aBR == null) {
                    this.aBR = new C1757k(this);
                }
            }
        }
        return this.aBR;
    }

    /* renamed from: Ci */
    public C1808q m9146Ci() {
        if (this.aBT == null) {
            synchronized (this.aBU) {
                if (this.aBT == null) {
                    this.aBT = new C1808q(this);
                }
            }
        }
        return this.aBT;
    }

    /* renamed from: Cj */
    public C1755i m9147Cj() {
        if (this.aBV == null) {
            synchronized (this.aBW) {
                if (this.aBV == null) {
                    this.aBV = new C1755i(this);
                }
            }
        }
        return this.aBV;
    }

    /* renamed from: Ck */
    public AppLovinSdkSettings.TermsAndPrivacyPolicyFlowSettings m9148Ck() {
        return getSettings().getBackingConsentFlowSettings();
    }

    /* renamed from: Cl */
    public C1648c m9149Cl() {
        if (this.aBX == null) {
            synchronized (this.aBY) {
                if (this.aBX == null) {
                    this.aBX = new C1648c(this);
                }
            }
        }
        return this.aBX;
    }

    /* renamed from: Cm */
    public SharedPreferencesOnSharedPreferenceChangeListenerC1657b m9150Cm() {
        if (this.aBZ == null) {
            synchronized (this.aCa) {
                if (this.aBZ == null) {
                    this.aBZ = new SharedPreferencesOnSharedPreferenceChangeListenerC1657b(this);
                }
            }
        }
        return this.aBZ;
    }

    /* renamed from: Cn */
    public CmpServiceImpl m9151Cn() {
        if (this.aBa == null) {
            synchronized (this.aBb) {
                if (this.aBa == null) {
                    this.aBa = new CmpServiceImpl(this);
                }
            }
        }
        return this.aBa;
    }

    /* renamed from: Co */
    public C1473a m9152Co() {
        if (this.aCb == null) {
            synchronized (this.aCc) {
                if (this.aCb == null) {
                    this.aCb = new C1473a(this);
                }
            }
        }
        return this.aCb;
    }

    /* renamed from: Cp */
    public C1684f m9153Cp() {
        if (this.aCd == null) {
            synchronized (this.aCe) {
                if (this.aCd == null) {
                    this.aCd = new C1684f(this);
                }
            }
        }
        return this.aCd;
    }

    /* renamed from: Cq */
    public C1819w m9154Cq() {
        if (this.aCf == null) {
            synchronized (this.aCg) {
                if (this.aCf == null) {
                    this.aCf = new C1819w(this);
                }
            }
        }
        return this.aCf;
    }

    /* renamed from: Cr */
    public ArrayService m9155Cr() {
        if (this.aCh == null) {
            synchronized (this.aCi) {
                if (this.aCh == null) {
                    this.aCh = new ArrayService(this);
                }
            }
        }
        return this.aCh;
    }

    /* renamed from: Cs */
    public C1787r m9156Cs() {
        if (this.aCj == null) {
            synchronized (this.aCk) {
                if (this.aCj == null) {
                    this.aCj = new C1787r(this);
                }
            }
        }
        return this.aCj;
    }

    /* renamed from: Ct */
    public PostbackServiceImpl m9157Ct() {
        if (this.aCl == null) {
            synchronized (this.aCm) {
                if (this.aCl == null) {
                    this.aCl = new PostbackServiceImpl(this);
                }
            }
        }
        return this.aCl;
    }

    /* renamed from: Cu */
    public C1780f m9158Cu() {
        if (this.aCn == null) {
            synchronized (this.aCo) {
                if (this.aCn == null) {
                    this.aCn = new C1780f(this);
                }
            }
        }
        return this.aCn;
    }

    /* renamed from: Cv */
    public C1752f m9159Cv() {
        if (this.aCp == null) {
            synchronized (this.aCq) {
                if (this.aCp == null) {
                    this.aCp = new C1752f(this);
                }
            }
        }
        return this.aCp;
    }

    /* renamed from: Cw */
    public C1638f m9160Cw() {
        if (this.aCr == null) {
            synchronized (this.aCs) {
                if (this.aCr == null) {
                    this.aCr = new C1638f(this);
                }
            }
        }
        return this.aCr;
    }

    /* renamed from: Cx */
    public C1634e m9161Cx() {
        if (this.aCt == null) {
            synchronized (this.aCu) {
                if (this.aCt == null) {
                    this.aCt = new C1634e(this);
                }
            }
        }
        return this.aCt;
    }

    /* renamed from: Cy */
    public MediationServiceImpl m9162Cy() {
        if (this.aCv == null) {
            synchronized (this.aCw) {
                if (this.aCv == null) {
                    this.aCv = new MediationServiceImpl(this);
                }
            }
        }
        return this.aCv;
    }

    /* renamed from: Cz */
    public C1546d m9163Cz() {
        if (this.aCx == null) {
            synchronized (this.aCy) {
                if (this.aCx == null) {
                    this.aCx = new C1546d(this);
                }
            }
        }
        return this.aCx;
    }

    /* renamed from: CA */
    public C1640h m9129CA() {
        if (this.aCz == null) {
            synchronized (this.aCA) {
                if (this.aCz == null) {
                    this.aCz = new C1640h();
                }
            }
        }
        return this.aCz;
    }

    /* renamed from: CB */
    public C1591b m9130CB() {
        if (this.aCB == null) {
            synchronized (this.aCC) {
                if (this.aCB == null) {
                    this.aCB = new C1591b(this);
                }
            }
        }
        return this.aCB;
    }

    /* renamed from: CC */
    public C1821y m9131CC() {
        if (this.aCD == null) {
            synchronized (this.aCE) {
                if (this.aCD == null) {
                    this.aCD = new C1821y(this);
                }
            }
        }
        return this.aCD;
    }

    /* renamed from: CD */
    public C1579d m9132CD() {
        if (this.aCF == null) {
            synchronized (this.aCG) {
                if (this.aCF == null) {
                    this.aCF = new C1579d(this);
                }
            }
        }
        return this.aCF;
    }

    /* renamed from: CE */
    public C1633c m9133CE() {
        if (this.aCH == null) {
            synchronized (this.aCI) {
                if (this.aCH == null) {
                    this.aCH = new C1633c(this);
                }
            }
        }
        return this.aCH;
    }

    /* renamed from: CF */
    public Activity m9134CF() {
        Activity m8419Az = m9067E(getApplicationContext()).m8419Az();
        return m8419Az != null ? m8419Az : m9102BK();
    }

    /* renamed from: CG */
    private void m9059CG() {
        if (!C1686aa.m8476N(f5623hr) || this.aCR) {
            return;
        }
        try {
            this.aBt = new C1686aa(this);
        } catch (Throwable th) {
            C1820x.m10028f("AppLovinSdk", "Failed to initialize Privacy Sandbox Service", th);
            this.aCR = true;
        }
    }

    public String toString() {
        return "CoreSdk{sdkKey='" + this.aAI + "', enabled=" + this.f5624iV + ", isFirstSession=" + this.aCO + AbstractJsonLexerKt.END_OBJ;
    }
}
