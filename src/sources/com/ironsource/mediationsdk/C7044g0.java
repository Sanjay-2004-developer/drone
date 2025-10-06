package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.environment.C6893g;
import com.ironsource.environment.ContextProvider;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.C7095n0;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.adquality.C6945b;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.manager.C6957b;
import com.ironsource.mediationsdk.adunit.manager.C6961f;
import com.ironsource.mediationsdk.adunit.manager.C6963h;
import com.ironsource.mediationsdk.adunit.manager.C6965j;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.demandOnly.C7006f;
import com.ironsource.mediationsdk.demandOnly.C7011k;
import com.ironsource.mediationsdk.demandOnly.C7016p;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7003c;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7008h;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7013m;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7023w;
import com.ironsource.mediationsdk.events.C7034e;
import com.ironsource.mediationsdk.events.C7037h;
import com.ironsource.mediationsdk.events.C7038i;
import com.ironsource.mediationsdk.events.C7039j;
import com.ironsource.mediationsdk.events.ISErrorListener;
import com.ironsource.mediationsdk.globalData.C7046a;
import com.ironsource.mediationsdk.impressionData.C7052a;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.C7062a;
import com.ironsource.mediationsdk.logger.C7064c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.logger.LogListener;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.mediationsdk.metadata.MetaData;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.model.C7074e;
import com.ironsource.mediationsdk.model.C7077h;
import com.ironsource.mediationsdk.model.C7078i;
import com.ironsource.mediationsdk.model.C7079j;
import com.ironsource.mediationsdk.model.C7081l;
import com.ironsource.mediationsdk.model.C7082m;
import com.ironsource.mediationsdk.model.C7083n;
import com.ironsource.mediationsdk.model.C7084o;
import com.ironsource.mediationsdk.model.C7086q;
import com.ironsource.mediationsdk.model.C7091v;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.C7113h;
import com.ironsource.mediationsdk.sdk.InitializationListener;
import com.ironsource.mediationsdk.sdk.InterfaceC7112g;
import com.ironsource.mediationsdk.sdk.InterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.OfferwallListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.server.ServerURL;
import com.ironsource.mediationsdk.testSuite.C7124b;
import com.ironsource.mediationsdk.testSuite.C7126d;
import com.ironsource.mediationsdk.testSuite.events.C7128a;
import com.ironsource.mediationsdk.utils.C7140b;
import com.ironsource.mediationsdk.utils.C7144f;
import com.ironsource.mediationsdk.utils.C7151m;
import com.ironsource.mediationsdk.utils.C7152n;
import com.ironsource.mediationsdk.utils.C7155q;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.InterfaceC7148j;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.RunnableC7145g;
import com.ironsource.services.C7300a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p425d.C8729a;
import p428g.C8733a;
import p436m.C8847a;
import p441p.C8902b;

/* renamed from: com.ironsource.mediationsdk.g0 */
/* loaded from: classes3.dex */
public class C7044g0 implements InterfaceC7112g, InterfaceC7148j, InterfaceC7003c, InterfaceC7003c.b, InterfaceC7003c.c, InterfaceC7003c.a {

    /* renamed from: q0 */
    private static boolean f15853q0 = false;

    /* renamed from: A */
    private final String f15854A;

    /* renamed from: B */
    private int f15855B;

    /* renamed from: C */
    private boolean f15856C;

    /* renamed from: D */
    private boolean f15857D;

    /* renamed from: E */
    private boolean f15858E;

    /* renamed from: F */
    private boolean f15859F;

    /* renamed from: G */
    private boolean f15860G;

    /* renamed from: H */
    private boolean f15861H;

    /* renamed from: I */
    private boolean f15862I;

    /* renamed from: J */
    private Boolean f15863J;

    /* renamed from: K */
    private IronSourceBannerLayout f15864K;

    /* renamed from: L */
    private String f15865L;

    /* renamed from: M */
    private Boolean f15866M;

    /* renamed from: N */
    private InterfaceC6942a0 f15867N;

    /* renamed from: O */
    private C7137u0 f15868O;

    /* renamed from: P */
    private C7103r0 f15869P;

    /* renamed from: Q */
    private C6961f f15870Q;

    /* renamed from: R */
    private C6965j f15871R;

    /* renamed from: S */
    private C6957b f15872S;

    /* renamed from: T */
    private InitializationListener f15873T;

    /* renamed from: U */
    private AtomicBoolean f15874U;

    /* renamed from: V */
    private boolean f15875V;

    /* renamed from: W */
    private boolean f15876W;

    /* renamed from: X */
    private boolean f15877X;

    /* renamed from: Y */
    private boolean f15878Y;

    /* renamed from: Z */
    private boolean f15879Z;

    /* renamed from: a */
    private final String f15880a;

    /* renamed from: a0 */
    private boolean f15881a0;

    /* renamed from: b */
    private final String f15882b;

    /* renamed from: b0 */
    private int f15883b0;

    /* renamed from: c */
    private AbstractAdapter f15884c;

    /* renamed from: c0 */
    private final ConcurrentHashMap<String, InterfaceC7013m.d> f15885c0;

    /* renamed from: d */
    private C7101q0 f15886d;

    /* renamed from: d0 */
    private final ConcurrentHashMap<String, InterfaceC7013m.b> f15887d0;

    /* renamed from: e */
    private IronSourceLoggerManager f15888e;

    /* renamed from: e0 */
    private final ConcurrentHashMap<String, InterfaceC7013m.d> f15889e0;

    /* renamed from: f */
    private C7113h f15890f;

    /* renamed from: f0 */
    private C7011k f15891f0;

    /* renamed from: g */
    private C7064c f15892g;

    /* renamed from: g0 */
    private C7016p f15893g0;

    /* renamed from: h */
    private AtomicBoolean f15894h;

    /* renamed from: h0 */
    private C7006f f15895h0;

    /* renamed from: i */
    private final Object f15896i;

    /* renamed from: i0 */
    private C7052a f15897i0;

    /* renamed from: j */
    private C7152n f15898j;

    /* renamed from: j0 */
    private C7046a f15899j0;

    /* renamed from: k */
    private String f15900k;

    /* renamed from: k0 */
    private C7042f1 f15901k0;

    /* renamed from: l */
    private String f15902l;

    /* renamed from: l0 */
    private boolean f15903l0;

    /* renamed from: m */
    private String f15904m;

    /* renamed from: m0 */
    private AdQualityBridge f15905m0;

    /* renamed from: n */
    private String f15906n;

    /* renamed from: n0 */
    ISErrorListener f15907n0;

    /* renamed from: o */
    private Map<String, String> f15908o;

    /* renamed from: o0 */
    InterfaceC7023w<ISDemandOnlyInterstitialListener> f15909o0;

    /* renamed from: p */
    private String f15910p;

    /* renamed from: p0 */
    InterfaceC7023w<ISDemandOnlyRewardedVideoListener> f15911p0;

    /* renamed from: q */
    private AtomicBoolean f15912q;

    /* renamed from: r */
    private boolean f15913r;

    /* renamed from: s */
    private List<IronSource.AD_UNIT> f15914s;

    /* renamed from: t */
    private String f15915t;

    /* renamed from: u */
    private Context f15916u;

    /* renamed from: v */
    private Boolean f15917v;

    /* renamed from: w */
    private Set<IronSource.AD_UNIT> f15918w;

    /* renamed from: x */
    private Set<IronSource.AD_UNIT> f15919x;

    /* renamed from: y */
    private boolean f15920y;

    /* renamed from: z */
    private IronSourceSegment f15921z;

    /* renamed from: com.ironsource.mediationsdk.g0$a */
    class a implements ISErrorListener {
        a() {
        }

        @Override // com.ironsource.mediationsdk.events.ISErrorListener
        public void onError(Throwable th) {
            IronLog.INTERNAL.error(th.getMessage());
        }
    }

    /* renamed from: com.ironsource.mediationsdk.g0$b */
    static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f15923a;

        /* renamed from: b */
        static final /* synthetic */ int[] f15924b;

        /* renamed from: c */
        static final /* synthetic */ int[] f15925c;

        static {
            int[] iArr = new int[C7151m.b.values().length];
            f15925c = iArr;
            try {
                iArr[C7151m.b.CAPPED_PER_DELIVERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15925c[C7151m.b.CAPPED_PER_COUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15925c[C7151m.b.CAPPED_PER_PACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15925c[C7151m.b.NOT_CAPPED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[C7095n0.d.values().length];
            f15924b = iArr2;
            try {
                iArr2[C7095n0.d.INIT_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15924b[C7095n0.d.INIT_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[IronSource.AD_UNIT.values().length];
            f15923a = iArr3;
            try {
                iArr3[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15923a[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15923a[IronSource.AD_UNIT.OFFERWALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15923a[IronSource.AD_UNIT.BANNER.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f15923a[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.g0$c */
    public interface c {
        /* renamed from: a */
        void mo21690a(String str);
    }

    /* renamed from: com.ironsource.mediationsdk.g0$d */
    private static class d {

        /* renamed from: a */
        static volatile C7044g0 f15926a = new C7044g0(null);

        private d() {
        }
    }

    private C7044g0() {
        this.f15880a = getClass().getName();
        this.f15882b = "!SDK-VERSION-STRING!:com.ironsource:mediationsdk:\u200b7.6.0";
        this.f15896i = new Object();
        this.f15898j = null;
        this.f15900k = null;
        this.f15902l = "";
        this.f15904m = null;
        this.f15906n = null;
        this.f15908o = null;
        this.f15910p = null;
        this.f15913r = false;
        this.f15917v = null;
        this.f15920y = true;
        this.f15854A = "sessionDepth";
        this.f15866M = null;
        this.f15903l0 = false;
        m21606v();
        this.f15894h = new AtomicBoolean();
        this.f15918w = new HashSet();
        this.f15919x = new HashSet();
        this.f15857D = false;
        this.f15856C = false;
        this.f15858E = false;
        this.f15912q = new AtomicBoolean(true);
        this.f15874U = new AtomicBoolean(false);
        this.f15855B = 0;
        this.f15859F = false;
        this.f15860G = false;
        this.f15861H = false;
        this.f15862I = false;
        this.f15915t = IronSourceUtils.getSessionId();
        this.f15863J = Boolean.FALSE;
        this.f15879Z = false;
        this.f15865L = null;
        this.f15867N = null;
        this.f15868O = null;
        this.f15873T = null;
        this.f15869P = null;
        this.f15875V = false;
        this.f15885c0 = new ConcurrentHashMap<>();
        this.f15889e0 = new ConcurrentHashMap<>();
        this.f15887d0 = new ConcurrentHashMap<>();
        this.f15891f0 = null;
        this.f15893g0 = null;
        this.f15895h0 = null;
        this.f15883b0 = 1;
        this.f15897i0 = new C7052a();
        this.f15899j0 = new C7046a();
        this.f15901k0 = new C7042f1();
        this.f15907n0 = new a();
        this.f15905m0 = null;
        this.f15909o0 = new InterfaceC7023w.a();
        this.f15911p0 = new InterfaceC7023w.b();
    }

    /* synthetic */ C7044g0(a aVar) {
        this();
    }

    /* renamed from: B */
    private boolean m21535B() {
        C7152n c7152n = this.f15898j;
        return (c7152n == null || c7152n.m22708b() == null || this.f15898j.m22708b().getInterstitialConfigurations() == null) ? false : true;
    }

    /* renamed from: C */
    private boolean m21536C() {
        return m21535B() && m21537E();
    }

    /* renamed from: E */
    private boolean m21537E() {
        C7152n c7152n = this.f15898j;
        return (c7152n == null || c7152n.m22713h() == null || this.f15898j.m22713h().m22071b() == null || this.f15898j.m22713h().m22071b().size() <= 0) ? false : true;
    }

    /* renamed from: F */
    private boolean m21538F() {
        C7152n c7152n = this.f15898j;
        return (c7152n == null || c7152n.m22708b() == null || this.f15898j.m22708b().getNativeAdConfigurations() == null) ? false : true;
    }

    /* renamed from: G */
    private boolean m21539G() {
        return m21538F() && m21540H();
    }

    /* renamed from: H */
    private boolean m21540H() {
        C7152n c7152n = this.f15898j;
        return (c7152n == null || c7152n.m22713h() == null || this.f15898j.m22713h().m22073c() == null || this.f15898j.m22713h().m22073c().isEmpty()) ? false : true;
    }

    /* renamed from: I */
    private boolean m21541I() {
        C7152n c7152n = this.f15898j;
        return (c7152n == null || c7152n.m22708b() == null || this.f15898j.m22708b().getOfferwallConfigurations() == null) ? false : true;
    }

    /* renamed from: K */
    private boolean m21542K() {
        C7152n c7152n = this.f15898j;
        return (c7152n == null || c7152n.m22708b() == null || this.f15898j.m22708b().getRewardedVideoConfigurations() == null) ? false : true;
    }

    /* renamed from: L */
    private boolean m21543L() {
        return m21542K() && m21544M();
    }

    /* renamed from: M */
    private boolean m21544M() {
        C7152n c7152n = this.f15898j;
        return (c7152n == null || c7152n.m22713h() == null || this.f15898j.m22713h().m22075d() == null || this.f15898j.m22713h().m22075d().size() <= 0) ? false : true;
    }

    /* renamed from: R */
    private void m21545R() {
        if (this.f15873T == null || !this.f15874U.compareAndSet(false, true)) {
            return;
        }
        IronLog.CALLBACK.verbose("onInitializationCompleted()");
        C7038i.m21482i().mo20696a(new C6924b(IronSourceConstants.TROUBLESHOOTING_INIT_COMPLETED, IronSourceUtils.getMediationAdditionalData(false)));
        this.f15873T.onInitializationComplete();
    }

    /* renamed from: S */
    private void m21546S() {
        if (f15853q0) {
            return;
        }
        f15853q0 = true;
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
        try {
            mediationAdditionalData.put("status", "false");
            mediationAdditionalData.put(IronSourceConstants.EVENTS_ERROR_CODE, 1);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        C7038i.m21482i().mo20696a(new C6924b(114, mediationAdditionalData));
    }

    /* renamed from: T */
    private void m21547T() {
        ConcurrentHashMap<String, List<String>> m21739c = C7049h0.m21734b().m21739c();
        if (m21739c.containsKey(C7069a.f16124c)) {
            if (TextUtils.isEmpty(m21739c.get(C7069a.f16124c).get(0))) {
                return;
            }
            C6893g.f14594a.m20563b(!MetaDataUtils.getMetaDataBooleanValue(r0));
        }
    }

    /* renamed from: U */
    private boolean m21548U() {
        return this.f15905m0 == null && this.f15898j.m22708b().getAdQualityConfigurations().m20791a() && AdQualityBridge.adQualityAvailable();
    }

    /* renamed from: V */
    private void m21549V() {
        if (this.f15858E) {
            m21551X();
            return;
        }
        boolean m22598h = this.f15898j.m22708b().getBannerConfigurations().m21946d().m22598h();
        this.f15881a0 = m22598h;
        if (m22598h) {
            m21550W();
        } else {
            m21588d0();
        }
    }

    /* renamed from: W */
    private void m21550W() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> m21559a = m21559a(this.f15898j.m22713h().m22069a());
        if (m21559a.size() > 0) {
            this.f15872S = new C6957b(m21559a, this.f15898j.m22708b().getBannerConfigurations(), IronSourceUtils.getUserIdForNetworks(), C7049h0.m21734b(), this.f15921z, this.f15898j.m22715k());
            m21605u();
        } else {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            m21569a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            m21560a(IronSourceConstants.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
            m21562a(IronSource.AD_UNIT.BANNER, false);
        }
    }

    /* renamed from: X */
    private void m21551X() {
        this.f15888e.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.f15898j.m22713h().m22069a().size(); i2++) {
            String str = this.f15898j.m22713h().m22069a().get(i2);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f15898j.m22714i().m22082b(str));
            }
        }
        if (arrayList.isEmpty()) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, false, 1);
            m21569a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            m21560a(IronSourceConstants.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
            m21562a(IronSource.AD_UNIT.BANNER, false);
            return;
        }
        synchronized (this.f15887d0) {
            C7077h bannerConfigurations = this.f15898j.m22708b().getBannerConfigurations();
            InterfaceC7008h.a aVar = new InterfaceC7008h.a("Mediation");
            if (bannerConfigurations.m21953k()) {
                aVar.m21301a("isOneFlow", 1);
            }
            this.f15895h0 = new C7006f(arrayList, bannerConfigurations, m21681p(), m21682q(), new InterfaceC7008h.b(C7034e.m21481i(), aVar));
        }
        for (InterfaceC7013m.b bVar : this.f15887d0.values()) {
            this.f15895h0.mo21278a(bVar.getBanner(), bVar.getInstanceId());
        }
        this.f15887d0.clear();
    }

    /* renamed from: Y */
    private void m21552Y() {
        this.f15888e.log(IronSourceLogger.IronSourceTag.INTERNAL, "Interstitial started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.f15898j.m22713h().m22071b().size(); i2++) {
            String str = this.f15898j.m22713h().m22071b().get(i2);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f15898j.m22714i().m22082b(str));
            }
        }
        if (arrayList.isEmpty()) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, false, 1);
            m21569a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            m21560a(IronSourceConstants.TROUBLESHOOTING_IS_INIT_FAILED, mediationAdditionalData);
            m21562a(IronSource.AD_UNIT.INTERSTITIAL, false);
            return;
        }
        synchronized (this.f15885c0) {
            this.f15891f0 = m21555a((List<NetworkSettings>) arrayList);
        }
        Iterator<InterfaceC7013m.d> it = this.f15885c0.values().iterator();
        while (it.hasNext()) {
            this.f15891f0.mo21303a(it.next());
        }
        this.f15885c0.clear();
    }

    /* renamed from: Z */
    private void m21553Z() {
        this.f15888e.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.f15898j.m22713h().m22075d().size(); i2++) {
            String str = this.f15898j.m22713h().m22075d().get(i2);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f15898j.m22714i().m22082b(str));
            }
        }
        if (arrayList.isEmpty()) {
            m21562a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        synchronized (this.f15889e0) {
            this.f15893g0 = m21576b(arrayList);
        }
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            m21562a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        Iterator<InterfaceC7013m.d> it = this.f15889e0.values().iterator();
        while (it.hasNext()) {
            this.f15893g0.mo21335a(it.next());
        }
        this.f15889e0.clear();
    }

    /* renamed from: a */
    private int m21554a(C7091v c7091v) {
        return !this.f15877X && !this.f15875V && c7091v.m22096k().m22595e() ? 2 : 1;
    }

    /* renamed from: a */
    private C7011k m21555a(List<NetworkSettings> list) {
        C7082m interstitialConfigurations = this.f15898j.m22708b().getInterstitialConfigurations();
        InterfaceC7008h.a aVar = new InterfaceC7008h.a("Mediation");
        if (interstitialConfigurations.m22023k()) {
            aVar.m21301a("isOneFlow", 1);
        }
        return new C7011k(list, interstitialConfigurations, C6996d.m21220b(), this.f15909o0, m21681p(), m21682q(), new InterfaceC7008h.b(C7034e.m21481i(), aVar));
    }

    /* renamed from: a */
    private IronSourceError m21556a(C7095n0.d dVar) {
        if (!this.f15861H) {
            return new IronSourceError(510, "ironSource SDK was not initialized");
        }
        if (!this.f15858E) {
            return new IronSourceError(510, "ironSource SDK was not initialized using Demand Only mode");
        }
        if (dVar == C7095n0.d.INIT_FAILED) {
            return new IronSourceError(510, "ironSource initialization failed");
        }
        if (dVar == C7095n0.d.INIT_IN_PROGRESS && C7095n0.m22139c().m22166d()) {
            return new IronSourceError(510, "ironSource initialization in progress");
        }
        return null;
    }

    /* renamed from: a */
    private C7152n m21557a(Context context, String str) {
        if (IronSourceUtils.isInitResponseCached(context)) {
            String cachedValueByKeyOfCachedInitResponse = IronSourceUtils.getCachedValueByKeyOfCachedInitResponse(context, "appKey");
            String cachedValueByKeyOfCachedInitResponse2 = IronSourceUtils.getCachedValueByKeyOfCachedInitResponse(context, "userId");
            String cachedValueByKeyOfCachedInitResponse3 = IronSourceUtils.getCachedValueByKeyOfCachedInitResponse(context, C7152n.f16851Y1);
            if (cachedValueByKeyOfCachedInitResponse.equals(str)) {
                C7152n c7152n = new C7152n(context, cachedValueByKeyOfCachedInitResponse, cachedValueByKeyOfCachedInitResponse2, cachedValueByKeyOfCachedInitResponse3);
                c7152n.m22707a(C7152n.a.CACHE);
                return c7152n;
            }
        }
        return null;
    }

    /* renamed from: a */
    private C7152n m21558a(Context context, String str, c cVar) {
        C7152n c7152n = null;
        if (!IronSourceUtils.isNetworkConnected(context)) {
            return null;
        }
        try {
            String mo21651b = mo21651b(context);
            if (TextUtils.isEmpty(mo21651b)) {
                mo21651b = C7300a.m23946z(context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 1);
            }
            String str2 = mo21651b;
            IronSourceSegment ironSourceSegment = this.f15921z;
            String stringFromURL = HttpFunctions.getStringFromURL(ServerURL.getCPVProvidersURL(context, m21681p(), str, str2, m21683r(), this.f15875V, ironSourceSegment != null ? ironSourceSegment.getSegmentData() : null, m21613A()), cVar);
            if (stringFromURL == null) {
                IronLog.INTERNAL.warning("serverResponseString is null");
                return null;
            }
            if (IronSourceUtils.isEncryptedResponse()) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("encrypt");
                String optString = new JSONObject(stringFromURL).optString(C7152n.f16851Y1, null);
                if (TextUtils.isEmpty(optString)) {
                    ironLog.warning("encryptedResponse is empty - return null");
                    return null;
                }
                stringFromURL = IronSourceAES.decode(C7144f.m22609b().m22611c(), optString);
                if (TextUtils.isEmpty(stringFromURL)) {
                    ironLog.warning("encoded response invalid - return null");
                    m21546S();
                    return null;
                }
            }
            C7152n c7152n2 = new C7152n(context, m21681p(), str, stringFromURL);
            try {
                c7152n2.m22707a(C7152n.a.SERVER);
                if (c7152n2.m22717m()) {
                    return c7152n2;
                }
                IronLog.INTERNAL.warning("response invalid - return null");
                return null;
            } catch (Exception e2) {
                e = e2;
                c7152n = c7152n2;
                IronLog.INTERNAL.warning("exception = " + e);
                e.printStackTrace();
                return c7152n;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* renamed from: a */
    private List<NetworkSettings> m21559a(ArrayList<String> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            String str = arrayList.get(i2);
            if (!TextUtils.isEmpty(str)) {
                arrayList2.add(this.f15898j.m22714i().m22082b(str));
            }
        }
        return arrayList2;
    }

    /* renamed from: a */
    private void m21560a(int i2, JSONObject jSONObject) {
        C7034e.m21481i().mo20696a(new C6924b(i2, jSONObject));
    }

    /* renamed from: a */
    private void m21561a(IronSource.AD_UNIT ad_unit) {
        String str = ad_unit + " ad unit has already been initialized";
        this.f15888e.log(IronSourceLogger.IronSourceTag.API, str, 3);
        IronSourceUtils.sendAutomationLog(str);
    }

    /* renamed from: a */
    private void m21562a(IronSource.AD_UNIT ad_unit, boolean z) {
        ConcurrentHashMap concurrentHashMap;
        int i2 = b.f15923a[ad_unit.ordinal()];
        if (i2 == 1) {
            if (!this.f15856C) {
                if (this.f15875V) {
                    if (this.f15876W) {
                        this.f15876W = false;
                        C7158w.m22744a().m22749a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                        return;
                    }
                    return;
                }
                if (z || m21542K() || this.f15919x.contains(ad_unit)) {
                    C7163y0.m22792a().m22827a(false, (AdInfo) null);
                    return;
                }
                return;
            }
            Iterator<InterfaceC7013m.d> it = this.f15889e0.values().iterator();
            while (it.hasNext()) {
                String instanceId = it.next().getInstanceId();
                this.f15911p0.mo21382a(instanceId).onRewardedVideoAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            }
            concurrentHashMap = this.f15889e0;
        } else if (i2 != 2) {
            if (i2 == 3) {
                if (z || m21541I() || this.f15919x.contains(ad_unit)) {
                    this.f15890f.onOfferwallAvailable(false);
                    return;
                }
                return;
            }
            if (i2 != 4) {
                return;
            }
            if (!this.f15858E) {
                if (this.f15863J.booleanValue()) {
                    this.f15863J = Boolean.FALSE;
                    C7158w.m22744a().m22749a(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD, "init() had failed"));
                    this.f15864K = null;
                    this.f15865L = null;
                    return;
                }
                return;
            }
            for (InterfaceC7013m.b bVar : this.f15887d0.values()) {
                ISDemandOnlyBannerLayout banner = bVar.getBanner();
                if (banner != null) {
                    banner.getListener().m21256a(bVar.getInstanceId(), ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Banner"));
                }
            }
            concurrentHashMap = this.f15887d0;
        } else {
            if (!this.f15857D) {
                if (this.f15879Z) {
                    this.f15879Z = false;
                    C7158w.m22744a().m22749a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                    return;
                }
                return;
            }
            Iterator<InterfaceC7013m.d> it2 = this.f15885c0.values().iterator();
            while (it2.hasNext()) {
                String instanceId2 = it2.next().getInstanceId();
                this.f15909o0.mo21382a(instanceId2).onInterstitialAdLoadFailed(instanceId2, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Interstitial"));
            }
            concurrentHashMap = this.f15885c0;
        }
        concurrentHashMap.clear();
    }

    /* renamed from: a */
    private synchronized void m21563a(InterfaceC7013m.d dVar, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        String instanceId = dVar.getInstanceId();
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + instanceId);
        try {
        } catch (Throwable th) {
            IronLog.API.error(th.getMessage());
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(instanceId, new IronSourceError(510, th.getMessage()));
        }
        if (!this.f15860G) {
            ironLog.error("initISDemandOnly() must be called before loadISDemandOnlyInterstitial()");
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(instanceId, new IronSourceError(510, "initISDemandOnly() must be called before loadISDemandOnlyInterstitial()"));
            return;
        }
        if (!this.f15857D) {
            ironLog.error("Interstitial was initialized in mediation mode. Use loadInterstitial instead");
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(instanceId, new IronSourceError(510, "Interstitial was initialized in mediation mode. Use loadInterstitial instead"));
            return;
        }
        C7095n0.d m22157a = C7095n0.m22139c().m22157a();
        if (m22157a == C7095n0.d.INIT_FAILED) {
            ironLog.error("init() had failed");
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
            return;
        }
        IronSourceError mo21252c = dVar.mo21252c();
        if (mo21252c != null) {
            if (mo21252c.getErrorCode() == 1060) {
                m21577b(IronSourceConstants.TROUBLESHOOTING_DO_CALLED_IS_LOAD_WITH_NO_ACTIVITY, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String()), 1));
            }
            ironLog.error(mo21252c.toString());
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(instanceId, mo21252c);
            return;
        }
        m21589e(dVar.getActivity());
        if (m22157a == C7095n0.d.INIT_IN_PROGRESS) {
            if (C7095n0.m22139c().m22166d()) {
                ironLog.error("init() had failed");
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
            } else {
                synchronized (this.f15885c0) {
                    this.f15885c0.put(dVar.getInstanceId(), dVar);
                }
                if (!TextUtils.isEmpty(dVar.getInstanceId())) {
                    m21560a(IronSourceConstants.TROUBLESHOOTING_DO_IAB_IS_LOAD_FAILED_INIT_IN_PROGRESS, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String()), 1));
                }
            }
            return;
        }
        if (!m21536C()) {
            ironLog.error("No interstitial configurations found");
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("the server response does not contain interstitial data", "Interstitial"));
            return;
        }
        synchronized (this.f15885c0) {
            C7011k c7011k = this.f15891f0;
            if (c7011k != null) {
                c7011k.mo21303a(dVar);
                return;
            }
            this.f15885c0.put(dVar.getInstanceId(), dVar);
            if (!TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String())) {
                m21560a(IronSourceConstants.TROUBLESHOOTING_DO_IAB_IS_LOAD_FAILED_INIT_IN_PROGRESS, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String()), 1));
            }
        }
    }

    /* renamed from: a */
    private void m21564a(C7074e c7074e, Context context, C7152n c7152n) {
        C7034e.m21481i().mo20697a(c7074e.m21922c(), context);
        C7034e.m21481i().mo20701b(c7074e.m21923d(), context);
        C7034e.m21481i().mo20700b(c7074e.m21925f());
        C7034e.m21481i().mo20695a(c7074e.m21924e());
        C7034e.m21481i().mo20704c(c7074e.m21920a());
        C7034e.m21481i().mo20705c(c7074e.m21928i(), context);
        C7034e.m21481i().mo20699a(c7074e.m21927h(), context);
        C7034e.m21481i().mo20703b(c7074e.m21929j(), context);
        C7034e.m21481i().mo20707d(c7074e.m21926g(), context);
        C7034e.m21481i().m21453a(c7152n.m22708b().getApplicationConfigurations().m21904i());
        C7034e.m21481i().mo20698a(c7074e.m21930k());
        C7034e.m21481i().mo20706d(c7074e.m21921b());
    }

    /* renamed from: a */
    private void m21565a(C7140b c7140b) {
        C6893g c6893g = C6893g.f14594a;
        c6893g.m20565c(c7140b.getShouldUseAppSet());
        c6893g.m20561a(c7140b.getShouldReuseAdvId());
        c6893g.m20560a(c7140b.getUserAgentExpirationThresholdInHours());
    }

    /* renamed from: a */
    private void m21566a(C7152n c7152n) {
        this.f15892g.setDebugLevel(c7152n.m22708b().getApplicationConfigurations().m21902g().m21938b());
        this.f15888e.setLoggerDebugLevel(C7062a.f16102c, c7152n.m22708b().getApplicationConfigurations().m21902g().m21937a());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m21567a(com.ironsource.mediationsdk.utils.C7152n r9, android.content.Context r10) {
        /*
            r8 = this;
            boolean r0 = r8.m21542K()
            r1 = 0
            if (r0 == 0) goto L18
            com.ironsource.mediationsdk.model.j r0 = r9.m22708b()
            com.ironsource.mediationsdk.model.v r0 = r0.getRewardedVideoConfigurations()
            com.ironsource.mediationsdk.model.e r0 = r0.m22099n()
            boolean r0 = r0.m21931l()
            goto L19
        L18:
            r0 = 0
        L19:
            boolean r2 = r8.m21535B()
            if (r2 == 0) goto L30
            com.ironsource.mediationsdk.model.j r2 = r9.m22708b()
            com.ironsource.mediationsdk.model.m r2 = r2.getInterstitialConfigurations()
            com.ironsource.mediationsdk.model.e r2 = r2.m22022j()
            boolean r2 = r2.m21931l()
            goto L31
        L30:
            r2 = 0
        L31:
            boolean r3 = r8.m21610x()
            if (r3 == 0) goto L48
            com.ironsource.mediationsdk.model.j r3 = r9.m22708b()
            com.ironsource.mediationsdk.model.h r3 = r3.getBannerConfigurations()
            com.ironsource.mediationsdk.model.e r3 = r3.m21950h()
            boolean r3 = r3.m21931l()
            goto L49
        L48:
            r3 = 0
        L49:
            boolean r4 = r8.m21538F()
            if (r4 == 0) goto L60
            com.ironsource.mediationsdk.model.j r4 = r9.m22708b()
            com.ironsource.mediationsdk.model.n r4 = r4.getNativeAdConfigurations()
            com.ironsource.mediationsdk.model.e r4 = r4.getEventsConfigurations()
            boolean r4 = r4.m21931l()
            goto L61
        L60:
            r4 = 0
        L61:
            boolean r5 = r8.m21541I()
            if (r5 == 0) goto L78
            com.ironsource.mediationsdk.model.j r5 = r9.m22708b()
            com.ironsource.mediationsdk.model.p r5 = r5.getOfferwallConfigurations()
            com.ironsource.mediationsdk.model.e r5 = r5.m22058c()
            boolean r5 = r5.m21931l()
            goto L79
        L78:
            r5 = 0
        L79:
            com.ironsource.mediationsdk.model.j r6 = r9.m22708b()
            com.ironsource.mediationsdk.model.c r6 = r6.getApplicationConfigurations()
            com.ironsource.mediationsdk.utils.k r6 = r6.m21903h()
            boolean r7 = r6.m22658i()
            if (r0 == 0) goto L9b
            com.ironsource.mediationsdk.model.j r0 = r9.m22708b()
            com.ironsource.mediationsdk.model.v r0 = r0.getRewardedVideoConfigurations()
            com.ironsource.mediationsdk.model.e r0 = r0.m22099n()
        L97:
            r8.m21579b(r0, r10, r9)
            goto Lb1
        L9b:
            if (r5 == 0) goto Laa
            com.ironsource.mediationsdk.model.j r0 = r9.m22708b()
            com.ironsource.mediationsdk.model.p r0 = r0.getOfferwallConfigurations()
            com.ironsource.mediationsdk.model.e r0 = r0.m22058c()
            goto L97
        Laa:
            com.ironsource.mediationsdk.events.i r0 = com.ironsource.mediationsdk.events.C7038i.m21482i()
            r0.mo20702b(r1)
        Lb1:
            if (r2 == 0) goto Lc3
            com.ironsource.mediationsdk.model.j r0 = r9.m22708b()
            com.ironsource.mediationsdk.model.m r0 = r0.getInterstitialConfigurations()
            com.ironsource.mediationsdk.model.e r0 = r0.m22022j()
        Lbf:
            r8.m21564a(r0, r10, r9)
            goto Le8
        Lc3:
            if (r3 == 0) goto Ld2
            com.ironsource.mediationsdk.model.j r0 = r9.m22708b()
            com.ironsource.mediationsdk.model.h r0 = r0.getBannerConfigurations()
            com.ironsource.mediationsdk.model.e r0 = r0.m21950h()
            goto Lbf
        Ld2:
            if (r4 == 0) goto Le1
            com.ironsource.mediationsdk.model.j r0 = r9.m22708b()
            com.ironsource.mediationsdk.model.n r0 = r0.getNativeAdConfigurations()
            com.ironsource.mediationsdk.model.e r0 = r0.getEventsConfigurations()
            goto Lbf
        Le1:
            com.ironsource.mediationsdk.events.e r9 = com.ironsource.mediationsdk.events.C7034e.m21481i()
            r9.mo20702b(r1)
        Le8:
            com.ironsource.mediationsdk.events.h r9 = com.ironsource.mediationsdk.events.C7037h.f15747P
            r9.mo20702b(r7)
            if (r7 == 0) goto L112
            java.lang.String r0 = r6.m22659j()
            r9.mo20701b(r0, r10)
            int[] r0 = r6.m22661l()
            r9.mo20705c(r0, r10)
            int[] r0 = r6.m22660k()
            r9.mo20699a(r0, r10)
            boolean r10 = r6.m22656g()
            r9.mo20698a(r10)
            int r10 = r6.m22657h()
            r9.mo20706d(r10)
        L112:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C7044g0.m21567a(com.ironsource.mediationsdk.utils.n, android.content.Context):void");
    }

    /* renamed from: a */
    private void m21568a(String str, C8847a c8847a) {
        if (m21574a(str, 1, 128)) {
            return;
        }
        c8847a.m29380a(ErrorBuilder.buildInvalidKeyValueError(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, IronSourceConstants.SUPERSONIC_CONFIG_NAME, "dynamicUserId is invalid, should be between 1-128 chars in length."));
    }

    /* renamed from: a */
    private void m21569a(JSONObject jSONObject, Object[][] objArr) {
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    jSONObject.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e2) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "IronSourceObject addToDictionary: " + Log.getStackTraceString(e2), 3);
            }
        }
    }

    /* renamed from: a */
    private void m21570a(boolean z, String str) {
        if (z) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(this.f15856C, true, this.f15883b0);
            if (str != null) {
                m21569a(mediationAdditionalData, new Object[][]{new Object[]{"placement", str}});
            }
            m21577b(IronSourceConstants.RV_API_IS_CAPPED_TRUE, mediationAdditionalData);
        }
    }

    /* renamed from: a */
    private void m21571a(boolean z, boolean z2, int i2, JSONObject jSONObject) {
        StringBuilder sb;
        String str;
        try {
            sb = new StringBuilder();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (!z2) {
            if (!z) {
                sb.append(",");
                str = IronSourceConstants.EVENTS_INIT_CONTEXT_FLOW;
            }
            sb.append(String.format(",cachedUserAgent=%s", Boolean.valueOf(C7300a.f18631x)));
            jSONObject.put(IronSourceConstants.EVENTS_EXT1, sb.toString());
            jSONObject.put("sessionDepth", i2);
            C7038i.m21482i().mo20696a(new C6924b(14, jSONObject));
        }
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(ContextProvider.getInstance().getCurrentActiveActivity() != null);
        str = String.format(",Activity=%s", objArr);
        sb.append(str);
        sb.append(String.format(",cachedUserAgent=%s", Boolean.valueOf(C7300a.f18631x)));
        jSONObject.put(IronSourceConstants.EVENTS_EXT1, sb.toString());
        jSONObject.put("sessionDepth", i2);
        C7038i.m21482i().mo20696a(new C6924b(14, jSONObject));
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x00fc, code lost:
    
        if (r5 != false) goto L70;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized void m21572a(boolean r10, boolean r11, com.ironsource.mediationsdk.IronSource.AD_UNIT... r12) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C7044g0.m21572a(boolean, boolean, com.ironsource.mediationsdk.IronSource$AD_UNIT[]):void");
    }

    /* renamed from: a */
    private boolean m21573a(InterfaceC7013m.b bVar) {
        if (C7095n0.m22139c().m22157a() != C7095n0.d.INIT_IN_PROGRESS) {
            return false;
        }
        synchronized (this.f15887d0) {
            this.f15887d0.put(bVar.getInstanceId(), bVar);
        }
        return true;
    }

    /* renamed from: a */
    private boolean m21574a(String str, int i2, int i3) {
        return str != null && str.length() >= i2 && str.length() <= i3;
    }

    /* renamed from: a0 */
    private void m21575a0() {
        if (this.f15857D) {
            m21552Y();
            return;
        }
        boolean m22598h = this.f15898j.m22708b().getInterstitialConfigurations().m22019g().m22598h();
        this.f15878Y = m22598h;
        if (m22598h) {
            m21584b0();
        } else {
            m21592e0();
        }
    }

    /* renamed from: b */
    private C7016p m21576b(List<NetworkSettings> list) {
        C7091v rewardedVideoConfigurations = this.f15898j.m22708b().getRewardedVideoConfigurations();
        InterfaceC7008h.a aVar = new InterfaceC7008h.a("Mediation");
        if (rewardedVideoConfigurations.m22089d()) {
            aVar.m21301a("isOneFlow", 1);
        }
        return new C7016p(list, rewardedVideoConfigurations, C6996d.m21220b(), this.f15911p0, m21681p(), m21682q(), new InterfaceC7008h.b(C7038i.m21482i(), aVar));
    }

    /* renamed from: b */
    private void m21577b(int i2, JSONObject jSONObject) {
        C7038i.m21482i().mo20696a(new C6924b(i2, jSONObject));
    }

    /* renamed from: b */
    private void m21578b(IronSource.AD_UNIT ad_unit) {
        int i2 = b.f15923a[ad_unit.ordinal()];
        if (i2 == 1) {
            m21594f0();
            return;
        }
        if (i2 == 2) {
            m21575a0();
        } else if (i2 == 3) {
            this.f15886d.mo21643a(m21681p(), m21682q());
        } else {
            if (i2 != 4) {
                return;
            }
            m21549V();
        }
    }

    /* renamed from: b */
    private void m21579b(C7074e c7074e, Context context, C7152n c7152n) {
        C7038i.m21482i().mo20697a(c7074e.m21922c(), context);
        C7038i.m21482i().mo20701b(c7074e.m21923d(), context);
        C7038i.m21482i().mo20700b(c7074e.m21925f());
        C7038i.m21482i().mo20695a(c7074e.m21924e());
        C7038i.m21482i().mo20704c(c7074e.m21920a());
        C7038i.m21482i().mo20705c(c7074e.m21928i(), context);
        C7038i.m21482i().mo20699a(c7074e.m21927h(), context);
        C7038i.m21482i().mo20703b(c7074e.m21929j(), context);
        C7038i.m21482i().mo20707d(c7074e.m21926g(), context);
        C7038i.m21482i().m21453a(c7152n.m22708b().getApplicationConfigurations().m21904i());
        C7038i.m21482i().mo20698a(c7074e.m21930k());
        C7038i.m21482i().mo20706d(c7074e.m21921b());
    }

    /* renamed from: b */
    private void m21580b(C7152n c7152n, Context context) {
        m21566a(c7152n);
        m21567a(c7152n, context);
    }

    /* renamed from: b */
    private void m21581b(String str, C8847a c8847a) {
        if (str != null) {
            try {
                if (str.length() > 64) {
                    c8847a.m29380a(ErrorBuilder.buildInvalidKeyValueError("segment", IronSourceConstants.SUPERSONIC_CONFIG_NAME, "segment value should not exceed 64 characters."));
                }
            } catch (Exception unused) {
                c8847a.m29380a(ErrorBuilder.buildInvalidKeyValueError("segment", IronSourceConstants.SUPERSONIC_CONFIG_NAME, "segment value should not exceed 64 characters."));
            }
        }
    }

    /* renamed from: b */
    private boolean m21582b(InterfaceC7013m.b bVar) {
        synchronized (this.f15887d0) {
            if (this.f15895h0 != null) {
                return false;
            }
            this.f15887d0.put(bVar.getInstanceId(), bVar);
            return true;
        }
    }

    /* renamed from: b */
    private boolean m21583b(C7152n c7152n) {
        return c7152n != null && c7152n.m22716l();
    }

    /* renamed from: b0 */
    private void m21584b0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> m21559a = m21559a(this.f15898j.m22713h().m22071b());
        if (m21559a.size() <= 0) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            m21569a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            m21560a(IronSourceConstants.TROUBLESHOOTING_IS_INIT_FAILED, mediationAdditionalData);
            m21562a(IronSource.AD_UNIT.INTERSTITIAL, false);
            return;
        }
        C6961f c6961f = new C6961f(m21559a, this.f15898j.m22708b().getInterstitialConfigurations(), IronSourceUtils.getUserIdForNetworks(), C7049h0.m21734b(), this.f15921z, this.f15898j.m22715k());
        this.f15870Q = c6961f;
        Boolean bool = this.f15917v;
        if (bool != null) {
            c6961f.m20976a(this.f15916u, bool.booleanValue());
        }
        if (this.f15879Z) {
            this.f15879Z = false;
            this.f15870Q.m21008w();
        }
    }

    /* renamed from: c */
    private C7152n m21585c(Context context) {
        C7152n c7152n = this.f15898j;
        return c7152n != null ? c7152n : C6997d0.m21241b(context);
    }

    /* renamed from: c0 */
    private void m21586c0() {
        this.f15888e.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in programmatic mode", 0);
        List<NetworkSettings> m21559a = m21559a(this.f15898j.m22713h().m22075d());
        if (m21559a.size() <= 0) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, this.f15883b0);
            m21569a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            m21577b(IronSourceConstants.TROUBLESHOOTING_RV_INIT_FAILED, mediationAdditionalData);
            m21562a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        C7051i0 c7051i0 = new C7051i0(m21559a, this.f15898j.m22708b().getRewardedVideoConfigurations(), m21681p(), IronSourceUtils.getUserIdForNetworks(), C7049h0.m21734b().m21735a(), this.f15921z);
        this.f15867N = c7051i0;
        Boolean bool = this.f15917v;
        if (bool != null) {
            c7051i0.mo20783a(this.f15916u, bool.booleanValue());
        }
    }

    /* renamed from: d */
    private void m21587d(Activity activity, String str) {
        try {
            InterstitialPlacement m21601n = m21601n(str);
            if (m21601n == null) {
                m21601n = m21597l();
            }
            if (m21601n == null) {
                this.f15888e.log(IronSourceLogger.IronSourceTag.INTERNAL, "showProgrammaticInterstitial error: empty default placement in response", 3);
                C6986b0.m21137a().m21167a(new IronSourceError(1020, "showProgrammaticInterstitial error: empty default placement in response"), (AdInfo) null);
                return;
            }
            if (activity != null) {
                m21589e(activity);
            } else if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
                this.f15888e.log(IronSourceLogger.IronSourceTag.API, "Activity must be provided in showInterstitial when initializing SDK with context", 3);
                C6986b0.m21137a().m21167a(new IronSourceError(510, "Activity must be provided in showInterstitial when initializing SDK with context"), (AdInfo) null);
                return;
            }
            if (this.f15878Y) {
                this.f15870Q.m20927a(activity, new Placement(m21601n));
            } else {
                this.f15868O.m22561a(activity, m21601n.getPlacementName());
            }
        } catch (Exception e2) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, "showProgrammaticInterstitial()", e2);
        }
    }

    /* renamed from: d0 */
    private void m21588d0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> m21559a = m21559a(this.f15898j.m22713h().m22069a());
        if (m21559a.size() > 0) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in programmatic mode", 0);
            this.f15869P = new C7103r0(m21559a, new C7104s(m21681p(), IronSourceUtils.getUserIdForNetworks(), this.f15898j.m22708b().getBannerConfigurations()), C7049h0.m21734b().m21735a(), this.f15921z);
            m21605u();
        } else {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            m21569a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            m21560a(IronSourceConstants.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
            m21562a(IronSource.AD_UNIT.BANNER, false);
        }
    }

    /* renamed from: e */
    private void m21589e(Activity activity) {
        ContextProvider.getInstance().updateActivity(activity);
        IronLog.INTERNAL.verbose("activity is updated to: " + activity.hashCode());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x003a  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m21590e(android.app.Activity r7, java.lang.String r8) {
        /*
            r6 = this;
            r0 = 3
            r1 = 0
            com.ironsource.mediationsdk.model.Placement r8 = r6.m21604r(r8)     // Catch: java.lang.Exception -> L29
            if (r8 != 0) goto Lf
            com.ironsource.mediationsdk.model.Placement r8 = r6.m21599m()     // Catch: java.lang.Exception -> Ld
            goto Lf
        Ld:
            r2 = move-exception
            goto L2b
        Lf:
            if (r8 != 0) goto L34
            java.lang.String r2 = "showProgrammaticRewardedVideo error: empty default placement in response"
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r6.f15888e     // Catch: java.lang.Exception -> Ld
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r4 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.INTERNAL     // Catch: java.lang.Exception -> Ld
            r3.log(r4, r2, r0)     // Catch: java.lang.Exception -> Ld
            com.ironsource.mediationsdk.logger.IronSourceError r3 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch: java.lang.Exception -> Ld
            r4 = 1021(0x3fd, float:1.431E-42)
            r3.<init>(r4, r2)     // Catch: java.lang.Exception -> Ld
            com.ironsource.mediationsdk.y0 r2 = com.ironsource.mediationsdk.C7163y0.m22792a()     // Catch: java.lang.Exception -> Ld
            r2.m22823a(r3, r1)     // Catch: java.lang.Exception -> Ld
            return
        L29:
            r2 = move-exception
            r8 = r1
        L2b:
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r6.f15888e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r4 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.String r5 = "showProgrammaticRewardedVideo()"
            r3.logException(r4, r5, r2)
        L34:
            if (r7 == 0) goto L3a
            r6.m21589e(r7)
            goto L5b
        L3a:
            com.ironsource.environment.ContextProvider r2 = com.ironsource.environment.ContextProvider.getInstance()
            android.app.Activity r2 = r2.getCurrentActiveActivity()
            if (r2 != 0) goto L5b
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r7 = r6.f15888e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r8 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.String r2 = "Activity must be provided in showRewardedVideo when initializing SDK with context"
            r7.log(r8, r2, r0)
            com.ironsource.mediationsdk.y0 r7 = com.ironsource.mediationsdk.C7163y0.m22792a()
            java.lang.String r8 = "Rewarded Video"
            com.ironsource.mediationsdk.logger.IronSourceError r8 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildInitFailedError(r2, r8)
            r7.m22823a(r8, r1)
            return
        L5b:
            com.ironsource.mediationsdk.adunit.manager.j r2 = r6.f15871R
            if (r2 == 0) goto L6b
            boolean r3 = r6.f15875V
            if (r3 != 0) goto L67
            boolean r3 = r6.f15877X
            if (r3 == 0) goto L6b
        L67:
            r2.m20927a(r7, r8)
            goto L8a
        L6b:
            com.ironsource.mediationsdk.a0 r2 = r6.f15867N
            if (r2 == 0) goto L73
            r2.mo20782a(r7, r8)
            goto L8a
        L73:
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r7 = r6.f15888e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r8 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.String r2 = "showProgrammaticRewardedVideo - show called before init completed, managers not initiated yet"
            r7.log(r8, r2, r0)
            com.ironsource.mediationsdk.logger.IronSourceError r7 = new com.ironsource.mediationsdk.logger.IronSourceError
            r8 = 1023(0x3ff, float:1.434E-42)
            r7.<init>(r8, r2)
            com.ironsource.mediationsdk.y0 r8 = com.ironsource.mediationsdk.C7163y0.m22792a()
            r8.m22823a(r7, r1)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C7044g0.m21590e(android.app.Activity, java.lang.String):void");
    }

    /* renamed from: e */
    private void m21591e(Context context) {
        AtomicBoolean atomicBoolean = this.f15894h;
        if (atomicBoolean == null || !atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        C7039j.m21483a().m21484a(new RunnableC7145g(context));
        C7034e.m21481i().m21449a(context, this.f15921z);
        C7038i.m21482i().m21449a(context, this.f15921z);
        C7037h.f15747P.m21449a(context, this.f15921z);
    }

    /* renamed from: e0 */
    private void m21592e0() {
        this.f15888e.log(IronSourceLogger.IronSourceTag.INTERNAL, "Adunit: Interstitial is now initiated - programmatic mode", 0);
        List<NetworkSettings> m21559a = m21559a(this.f15898j.m22713h().m22071b());
        if (m21559a.size() <= 0) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            m21569a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            m21560a(IronSourceConstants.TROUBLESHOOTING_IS_INIT_FAILED, mediationAdditionalData);
            m21562a(IronSource.AD_UNIT.INTERSTITIAL, false);
            return;
        }
        C7137u0 c7137u0 = new C7137u0(m21559a, this.f15898j.m22708b().getInterstitialConfigurations(), m21681p(), IronSourceUtils.getUserIdForNetworks(), this.f15898j.m22708b().getInterstitialConfigurations().m22014b(), C7049h0.m21734b().m21735a(), this.f15921z);
        this.f15868O = c7137u0;
        Boolean bool = this.f15917v;
        if (bool != null) {
            c7137u0.m22562a(this.f15916u, bool.booleanValue());
        }
        if (this.f15879Z) {
            this.f15879Z = false;
            this.f15868O.m22574i();
        }
    }

    /* renamed from: f */
    private void m21593f(Context context) {
        this.f15899j0.m21694a(context);
        this.f15899j0.m21707e(IronSourceUtils.getSDKVersion());
        this.f15899j0.m21709g(this.f15915t);
        this.f15899j0.m21708f(ConfigFile.getConfigFile().getPluginType());
        this.f15899j0.m21696a(C8733a.m29252a());
        this.f15899j0.m21704b(IronSourceUtils.isGooglePlayInstalled(context));
        this.f15899j0.m21693a(C8729a.m29241a());
    }

    /* renamed from: f0 */
    private void m21594f0() {
        if (this.f15856C) {
            m21553Z();
            return;
        }
        C7091v rewardedVideoConfigurations = this.f15898j.m22708b().getRewardedVideoConfigurations();
        this.f15877X = rewardedVideoConfigurations.m22096k().m22598h();
        this.f15883b0 = m21554a(rewardedVideoConfigurations);
        if (this.f15875V || this.f15877X) {
            m21596g0();
        } else {
            m21586c0();
        }
    }

    /* renamed from: g */
    private void m21595g() {
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        boolean isInitResponseCached = IronSourceUtils.isInitResponseCached(applicationContext);
        long firstSessionTimestamp = IronSourceUtils.getFirstSessionTimestamp(applicationContext);
        if (isInitResponseCached || firstSessionTimestamp != -1) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        IronLog.INTERNAL.verbose("get first session timestamp = " + currentTimeMillis);
        IronSourceUtils.saveFirstSessionTimestamp(applicationContext, currentTimeMillis);
    }

    /* renamed from: g0 */
    private void m21596g0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> m21559a = m21559a(this.f15898j.m22713h().m22075d());
        if (m21559a.size() <= 0) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, this.f15883b0);
            m21569a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            m21577b(IronSourceConstants.TROUBLESHOOTING_RV_INIT_FAILED, mediationAdditionalData);
            m21562a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        C6965j c6965j = new C6965j(m21559a, this.f15898j.m22708b().getRewardedVideoConfigurations(), IronSourceUtils.getUserIdForNetworks(), this.f15875V, C7049h0.m21734b(), this.f15921z, this.f15898j.m22715k());
        this.f15871R = c6965j;
        Boolean bool = this.f15917v;
        if (bool != null) {
            c6965j.m20976a(this.f15916u, bool.booleanValue());
        }
        if (this.f15876W && this.f15875V) {
            this.f15876W = false;
            this.f15871R.m21008w();
        }
    }

    /* renamed from: l */
    private InterstitialPlacement m21597l() {
        C7082m interstitialConfigurations = this.f15898j.m22708b().getInterstitialConfigurations();
        if (interstitialConfigurations != null) {
            return interstitialConfigurations.m22011a();
        }
        return null;
    }

    /* renamed from: l */
    private C7078i m21598l(String str) {
        C7078i m21942a;
        C7077h bannerConfigurations = this.f15898j.m22708b().getBannerConfigurations();
        return bannerConfigurations == null ? new C7081l() : (TextUtils.isEmpty(str) || (m21942a = bannerConfigurations.m21942a(str)) == null) ? bannerConfigurations.m21952j() : m21942a;
    }

    /* renamed from: m */
    private Placement m21599m() {
        C7091v rewardedVideoConfigurations = this.f15898j.m22708b().getRewardedVideoConfigurations();
        if (rewardedVideoConfigurations != null) {
            return rewardedVideoConfigurations.m22084a();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.mediationsdk.utils.C7151m.b m21600m(java.lang.String r5) {
        /*
            r4 = this;
            com.ironsource.mediationsdk.utils.n r0 = r4.f15898j
            if (r0 == 0) goto L47
            com.ironsource.mediationsdk.model.j r0 = r0.m22708b()
            if (r0 == 0) goto L47
            com.ironsource.mediationsdk.utils.n r0 = r4.f15898j
            com.ironsource.mediationsdk.model.j r0 = r0.m22708b()
            com.ironsource.mediationsdk.model.m r0 = r0.getInterstitialConfigurations()
            if (r0 != 0) goto L17
            goto L47
        L17:
            com.ironsource.mediationsdk.model.InterstitialPlacement r5 = r4.m21601n(r5)     // Catch: java.lang.Exception -> L30
            if (r5 != 0) goto L35
            com.ironsource.mediationsdk.model.InterstitialPlacement r5 = r4.m21597l()     // Catch: java.lang.Exception -> L2e
            if (r5 != 0) goto L35
            java.lang.String r0 = "Default placement was not found"
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r1 = r4.f15888e     // Catch: java.lang.Exception -> L2e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r2 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Exception -> L2e
            r3 = 3
            r1.log(r2, r0, r3)     // Catch: java.lang.Exception -> L2e
            goto L35
        L2e:
            r0 = move-exception
            goto L32
        L30:
            r0 = move-exception
            r5 = 0
        L32:
            r0.printStackTrace()
        L35:
            if (r5 != 0) goto L3a
            com.ironsource.mediationsdk.utils.m$b r5 = com.ironsource.mediationsdk.utils.C7151m.b.NOT_CAPPED
            return r5
        L3a:
            com.ironsource.environment.ContextProvider r0 = com.ironsource.environment.ContextProvider.getInstance()
            android.content.Context r0 = r0.getApplicationContext()
            com.ironsource.mediationsdk.utils.m$b r5 = com.ironsource.mediationsdk.utils.C7151m.m22678c(r0, r5)
            return r5
        L47:
            com.ironsource.mediationsdk.utils.m$b r5 = com.ironsource.mediationsdk.utils.C7151m.b.NOT_CAPPED
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C7044g0.m21600m(java.lang.String):com.ironsource.mediationsdk.utils.m$b");
    }

    /* renamed from: n */
    private InterstitialPlacement m21601n(String str) {
        C7082m interstitialConfigurations = this.f15898j.m22708b().getInterstitialConfigurations();
        if (interstitialConfigurations != null) {
            return interstitialConfigurations.m22012a(str);
        }
        return null;
    }

    /* renamed from: o */
    public static C7044g0 m21602o() {
        return d.f15926a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.mediationsdk.utils.C7151m.b m21603q(java.lang.String r5) {
        /*
            r4 = this;
            com.ironsource.mediationsdk.utils.n r0 = r4.f15898j
            if (r0 == 0) goto L47
            com.ironsource.mediationsdk.model.j r0 = r0.m22708b()
            if (r0 == 0) goto L47
            com.ironsource.mediationsdk.utils.n r0 = r4.f15898j
            com.ironsource.mediationsdk.model.j r0 = r0.m22708b()
            com.ironsource.mediationsdk.model.v r0 = r0.getRewardedVideoConfigurations()
            if (r0 != 0) goto L17
            goto L47
        L17:
            com.ironsource.mediationsdk.model.Placement r5 = r4.m21604r(r5)     // Catch: java.lang.Exception -> L30
            if (r5 != 0) goto L35
            com.ironsource.mediationsdk.model.Placement r5 = r4.m21599m()     // Catch: java.lang.Exception -> L2e
            if (r5 != 0) goto L35
            java.lang.String r0 = "Default placement was not found"
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r1 = r4.f15888e     // Catch: java.lang.Exception -> L2e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r2 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Exception -> L2e
            r3 = 3
            r1.log(r2, r0, r3)     // Catch: java.lang.Exception -> L2e
            goto L35
        L2e:
            r0 = move-exception
            goto L32
        L30:
            r0 = move-exception
            r5 = 0
        L32:
            r0.printStackTrace()
        L35:
            if (r5 != 0) goto L3a
            com.ironsource.mediationsdk.utils.m$b r5 = com.ironsource.mediationsdk.utils.C7151m.b.NOT_CAPPED
            return r5
        L3a:
            com.ironsource.environment.ContextProvider r0 = com.ironsource.environment.ContextProvider.getInstance()
            android.content.Context r0 = r0.getApplicationContext()
            com.ironsource.mediationsdk.utils.m$b r5 = com.ironsource.mediationsdk.utils.C7151m.m22679c(r0, r5)
            return r5
        L47:
            com.ironsource.mediationsdk.utils.m$b r5 = com.ironsource.mediationsdk.utils.C7151m.b.NOT_CAPPED
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C7044g0.m21603q(java.lang.String):com.ironsource.mediationsdk.utils.m$b");
    }

    /* renamed from: r */
    private Placement m21604r(String str) {
        C7091v rewardedVideoConfigurations = this.f15898j.m22708b().getRewardedVideoConfigurations();
        if (rewardedVideoConfigurations != null) {
            return rewardedVideoConfigurations.m22085a(str);
        }
        return null;
    }

    /* renamed from: u */
    private void m21605u() {
        if (this.f15863J.booleanValue()) {
            IronLog.INTERNAL.verbose("load banner after init");
            this.f15863J = Boolean.FALSE;
            m21630a(this.f15864K, this.f15865L);
            this.f15864K = null;
            this.f15865L = null;
        }
    }

    /* renamed from: v */
    private void m21606v() {
        this.f15888e = IronSourceLoggerManager.getLogger(0);
        C7064c c7064c = new C7064c(null, 1);
        this.f15892g = c7064c;
        this.f15888e.addLogger(c7064c);
        this.f15890f = new C7113h();
        C7101q0 c7101q0 = new C7101q0();
        this.f15886d = c7101q0;
        c7101q0.setInternalOfferwallListener(this.f15890f);
    }

    /* renamed from: w */
    private boolean m21607w() {
        try {
            Class<?> cls = Class.forName("com.ironsource.adqualitysdk.sdk.IronSourceAdQuality");
            IronLog.INTERNAL.verbose("AdQuality SDK exist: " + cls.getName());
            return true;
        } catch (Throwable unused) {
            IronLog.INTERNAL.verbose("No AdQuality SDK found");
            return false;
        }
    }

    /* renamed from: w */
    private boolean m21608w(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9]*$");
    }

    /* renamed from: x */
    private C8847a m21609x(String str) {
        IronSourceError ironSourceError;
        String str2;
        C8847a c8847a = new C8847a();
        if (str != null) {
            if (m21574a(str, 5, 10)) {
                str2 = m21608w(str) ? "length should be between 5-10 characters" : "should contain only english characters and numbers";
                return c8847a;
            }
            ironSourceError = ErrorBuilder.buildInvalidCredentialsError("appKey", str, str2);
        } else {
            ironSourceError = new IronSourceError(IronSourceError.ERROR_CODE_INVALID_KEY_VALUE, "Init Fail - appKey is missing");
        }
        c8847a.m29380a(ironSourceError);
        return c8847a;
    }

    /* renamed from: x */
    private boolean m21610x() {
        C7152n c7152n = this.f15898j;
        return (c7152n == null || c7152n.m22708b() == null || this.f15898j.m22708b().getBannerConfigurations() == null) ? false : true;
    }

    /* renamed from: y */
    private boolean m21611y() {
        return m21610x() && m21612z();
    }

    /* renamed from: z */
    private boolean m21612z() {
        C7152n c7152n = this.f15898j;
        return (c7152n == null || c7152n.m22713h() == null || this.f15898j.m22713h().m22069a() == null || this.f15898j.m22713h().m22069a().size() <= 0) ? false : true;
    }

    /* renamed from: A */
    boolean m21613A() {
        return this.f15856C || this.f15857D || this.f15858E;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x002a, code lost:
    
        if (r3.m22573h() != false) goto L18;
     */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m21614D() {
        /*
            r9 = this;
            java.lang.String r0 = "isInterstitialReady():"
            r1 = 1
            r2 = 0
            boolean r3 = r9.f15857D     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L13
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r9.f15888e     // Catch: java.lang.Throwable -> L60
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r4 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Throwable -> L60
            java.lang.String r5 = "Interstitial was initialized in demand only mode. Use isISDemandOnlyInterstitialReady instead"
            r6 = 3
            r3.log(r4, r5, r6)     // Catch: java.lang.Throwable -> L60
            return r2
        L13:
            boolean r3 = r9.f15878Y     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L22
            com.ironsource.mediationsdk.adunit.manager.f r3 = r9.f15870Q     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L2e
            boolean r3 = r3.mo20934q()     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L2e
            goto L2c
        L22:
            com.ironsource.mediationsdk.u0 r3 = r9.f15868O     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L2e
            boolean r3 = r3.m22573h()     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L2e
        L2c:
            r3 = 1
            goto L2f
        L2e:
            r3 = 0
        L2f:
            org.json.JSONObject r4 = com.ironsource.mediationsdk.utils.IronSourceUtils.getMediationAdditionalData(r2, r1, r1)     // Catch: java.lang.Throwable -> L5b
            com.ironsource.eventsmodule.b r5 = new com.ironsource.eventsmodule.b     // Catch: java.lang.Throwable -> L5b
            if (r3 == 0) goto L3a
            r6 = 2101(0x835, float:2.944E-42)
            goto L3c
        L3a:
            r6 = 2102(0x836, float:2.946E-42)
        L3c:
            r5.<init>(r6, r4)     // Catch: java.lang.Throwable -> L5b
            com.ironsource.mediationsdk.events.e r4 = com.ironsource.mediationsdk.events.C7034e.m21481i()     // Catch: java.lang.Throwable -> L5b
            r4.mo20696a(r5)     // Catch: java.lang.Throwable -> L5b
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r4 = r9.f15888e     // Catch: java.lang.Throwable -> L5b
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r5 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Throwable -> L5b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5b
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L5b
            r6.append(r3)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5b
            r4.log(r5, r6, r1)     // Catch: java.lang.Throwable -> L5b
            r2 = r3
            goto L7c
        L5b:
            r4 = move-exception
            r8 = r4
            r4 = r3
            r3 = r8
            goto L62
        L60:
            r3 = move-exception
            r4 = 0
        L62:
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r5 = r9.f15888e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r6 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r0)
            r7.append(r4)
            java.lang.String r0 = r7.toString()
            r5.log(r6, r0, r1)
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r0 = r9.f15888e
            java.lang.String r1 = "isInterstitialReady()"
            r0.logException(r6, r1, r3)
        L7c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C7044g0.m21614D():boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x002f, code lost:
    
        if (r3.mo20934q() != false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m21615J() {
        /*
            r9 = this;
            java.lang.String r0 = "isRewardedVideoAvailable():"
            r1 = 1
            r2 = 0
            boolean r3 = r9.f15856C     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L13
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r9.f15888e     // Catch: java.lang.Throwable -> L7b
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r4 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Throwable -> L7b
            java.lang.String r5 = "Rewarded Video was initialized in demand only mode. Use isISDemandOnlyRewardedVideoAvailable instead"
            r6 = 3
            r3.log(r4, r5, r6)     // Catch: java.lang.Throwable -> L7b
            return r2
        L13:
            boolean r3 = r9.f15875V     // Catch: java.lang.Throwable -> L7b
            if (r3 != 0) goto L27
            boolean r3 = r9.f15877X     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L1c
            goto L27
        L1c:
            com.ironsource.mediationsdk.a0 r3 = r9.f15867N     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L33
            boolean r3 = r3.mo20784d()     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L33
            goto L31
        L27:
            com.ironsource.mediationsdk.adunit.manager.j r3 = r9.f15871R     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L33
            boolean r3 = r3.mo20934q()     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L33
        L31:
            r3 = 1
            goto L34
        L33:
            r3 = 0
        L34:
            org.json.JSONObject r4 = com.ironsource.mediationsdk.utils.IronSourceUtils.getMediationAdditionalData(r2)     // Catch: java.lang.Throwable -> L76
            java.lang.Object[][] r5 = new java.lang.Object[r1][]     // Catch: java.lang.Throwable -> L76
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L76
            java.lang.String r7 = "programmatic"
            r6[r2] = r7     // Catch: java.lang.Throwable -> L76
            int r7 = r9.f15883b0     // Catch: java.lang.Throwable -> L76
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L76
            r6[r1] = r7     // Catch: java.lang.Throwable -> L76
            r5[r2] = r6     // Catch: java.lang.Throwable -> L76
            r9.m21569a(r4, r5)     // Catch: java.lang.Throwable -> L76
            com.ironsource.eventsmodule.b r5 = new com.ironsource.eventsmodule.b     // Catch: java.lang.Throwable -> L76
            if (r3 == 0) goto L55
            r6 = 1101(0x44d, float:1.543E-42)
            goto L57
        L55:
            r6 = 1102(0x44e, float:1.544E-42)
        L57:
            r5.<init>(r6, r4)     // Catch: java.lang.Throwable -> L76
            com.ironsource.mediationsdk.events.i r4 = com.ironsource.mediationsdk.events.C7038i.m21482i()     // Catch: java.lang.Throwable -> L76
            r4.mo20696a(r5)     // Catch: java.lang.Throwable -> L76
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r4 = r9.f15888e     // Catch: java.lang.Throwable -> L76
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r5 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Throwable -> L76
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L76
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L76
            r6.append(r3)     // Catch: java.lang.Throwable -> L76
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L76
            r4.log(r5, r6, r1)     // Catch: java.lang.Throwable -> L76
            r2 = r3
            goto L97
        L76:
            r4 = move-exception
            r8 = r4
            r4 = r3
            r3 = r8
            goto L7d
        L7b:
            r3 = move-exception
            r4 = 0
        L7d:
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r5 = r9.f15888e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r6 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r0)
            r7.append(r4)
            java.lang.String r0 = r7.toString()
            r5.log(r6, r0, r1)
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r0 = r9.f15888e
            java.lang.String r1 = "isRewardedVideoAvailable()"
            r0.logException(r6, r1, r3)
        L97:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C7044g0.m21615J():boolean");
    }

    /* renamed from: N */
    public void m21616N() {
        IronSourceLoggerManager ironSourceLoggerManager = this.f15888e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "loadInterstitial()", 1);
        try {
            if (this.f15857D) {
                this.f15888e.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use loadISDemandOnlyInterstitial instead", 3);
                C7158w.m22744a().m22749a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("Interstitial was initialized in demand only mode. Use loadISDemandOnlyInterstitial instead", "Interstitial"));
                return;
            }
            if (!this.f15860G) {
                this.f15888e.log(ironSourceTag, "init() must be called before loadInterstitial()", 3);
                C7158w.m22744a().m22749a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() must be called before loadInterstitial()", "Interstitial"));
                return;
            }
            C7095n0.d m22157a = C7095n0.m22139c().m22157a();
            if (m22157a == C7095n0.d.INIT_FAILED) {
                this.f15888e.log(ironSourceTag, "init() had failed", 3);
                C7158w.m22744a().m22749a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                return;
            }
            if (m22157a == C7095n0.d.INIT_IN_PROGRESS) {
                if (!C7095n0.m22139c().m22166d()) {
                    this.f15879Z = true;
                    return;
                } else {
                    this.f15888e.log(ironSourceTag, "init() had failed", 3);
                    C7158w.m22744a().m22749a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                    return;
                }
            }
            if (!m21536C()) {
                this.f15888e.log(ironSourceTag, "No interstitial configurations found", 3);
                C7158w.m22744a().m22749a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("the server response does not contain interstitial data", "Interstitial"));
                return;
            }
            if (this.f15878Y) {
                C6961f c6961f = this.f15870Q;
                if (c6961f != null) {
                    c6961f.m21008w();
                    return;
                }
            } else {
                C7137u0 c7137u0 = this.f15868O;
                if (c7137u0 != null) {
                    c7137u0.m22574i();
                    return;
                }
            }
            this.f15879Z = true;
        } catch (Throwable th) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, "loadInterstitial()", th);
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.INTERSTITIAL, new IronSourceError(510, th.getMessage()));
        }
    }

    /* renamed from: O */
    public void m21617O() {
        IronSourceLoggerManager ironSourceLoggerManager = this.f15888e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "loadRewardedVideo()", 1);
        try {
            if (this.f15856C) {
                this.f15888e.log(ironSourceTag, "Rewarded Video was initialized in demand only mode. Use loadISDemandOnlyRewardedVideo instead", 3);
                C7158w.m22744a().m22749a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("Rewarded Video was initialized in demand only mode. Use loadISDemandOnlyRewardedVideo instead", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            if (!this.f15875V && !this.f15903l0) {
                this.f15888e.log(ironSourceTag, "Rewarded Video is not initiated with manual load", 3);
                return;
            }
            if (!this.f15859F) {
                this.f15888e.log(ironSourceTag, "init() must be called before loadRewardedVideo()", 3);
                C7158w.m22744a().m22749a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() must be called before loadRewardedVideo()", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            C7095n0.d m22157a = C7095n0.m22139c().m22157a();
            if (m22157a == C7095n0.d.INIT_FAILED) {
                this.f15888e.log(ironSourceTag, "init() had failed", 3);
                C7158w.m22744a().m22749a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            if (m22157a == C7095n0.d.INIT_IN_PROGRESS) {
                if (!C7095n0.m22139c().m22166d()) {
                    this.f15876W = true;
                    return;
                } else {
                    this.f15888e.log(ironSourceTag, "init() had failed", 3);
                    C7158w.m22744a().m22749a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                    return;
                }
            }
            if (!m21543L()) {
                this.f15888e.log(ironSourceTag, "No rewarded video configurations found", 3);
                C7158w.m22744a().m22749a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("the server response does not contain rewarded video data", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            C6965j c6965j = this.f15871R;
            if (c6965j == null) {
                this.f15876W = true;
            } else {
                c6965j.m21008w();
            }
        } catch (Throwable th) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, "loadRewardedVideo()", th);
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.REWARDED_VIDEO, new IronSourceError(510, th.getMessage()));
        }
    }

    /* renamed from: P */
    public void m21618P() {
        C6961f c6961f = this.f15870Q;
        if (c6961f != null) {
            c6961f.m20984a((C7126d) null);
        }
        C6965j c6965j = this.f15871R;
        if (c6965j != null) {
            c6965j.m20984a((C7126d) null);
        }
        C6957b c6957b = this.f15872S;
        if (c6957b != null) {
            c6957b.m20984a((C7126d) null);
        }
        this.f15903l0 = false;
    }

    /* renamed from: Q */
    public void m21619Q() {
        IronLog.API.info("removing all impression data listeners");
        C7049h0.m21734b().m21740d();
        InterfaceC6942a0 interfaceC6942a0 = this.f15867N;
        if (interfaceC6942a0 != null) {
            interfaceC6942a0.m22838c();
        }
        C7137u0 c7137u0 = this.f15868O;
        if (c7137u0 != null) {
            c7137u0.m22516c();
        }
        C7103r0 c7103r0 = this.f15869P;
        if (c7103r0 != null) {
            c7103r0.m22516c();
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c.a
    /* renamed from: a */
    public ISDemandOnlyBannerLayout mo21262a(Activity activity, ISBannerSize iSBannerSize) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f15888e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "createBannerForDemandOnly()", 1);
        if (activity == null) {
            this.f15888e.log(ironSourceTag, "createBannerForDemandOnly() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new ISDemandOnlyBannerLayout(activity, iSBannerSize);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c
    /* renamed from: a */
    public String mo21260a(Context context) {
        String str;
        m21577b(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_CALLED, (JSONObject) null);
        if (context == null) {
            IronLog.API.error("bidding data cannot be retrieved, context required");
            return null;
        }
        C7095n0.d m22157a = C7095n0.m22139c().m22157a();
        C7095n0.d dVar = C7095n0.d.NOT_INIT;
        if (m22157a == dVar) {
            IronLog.API.error("bidding data cannot be retrieved, SDK not initialized");
            m21577b(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_RETURNED_NULL, (JSONObject) null);
            return null;
        }
        if (m22157a == C7095n0.d.INIT_FAILED) {
            IronLog.API.error("bidding data cannot be retrieved, SDK failed to initialize");
            m21577b(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_RETURNED_NULL, (JSONObject) null);
            return null;
        }
        try {
            C7152n m21585c = m21585c(context);
            if (m22157a == dVar) {
                m21593f(context);
            }
            if (m22157a != C7095n0.d.INITIATED) {
                C7095n0.m22139c().m22162a(m21585c);
                if (m21585c != null) {
                    C7095n0.m22139c().m22158a(context, m21585c);
                }
            }
            C7155q m22693b = C7152n.m22693b(m21585c);
            JSONObject m21493a = this.f15901k0.m21493a(context, m22693b);
            C7043g.m21499c().m21514a(m21493a, true);
            str = m22693b.m22730e() ? IronSourceAES.compressAndEncrypt(m21493a.toString()) : IronSourceAES.encrypt(m21493a.toString());
        } catch (Throwable th) {
            m21577b(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_ENRICH_TOKEN_ERROR, (JSONObject) null);
            IronLog.API.error("got error during token creation: " + th.getMessage());
            str = null;
        }
        if (str == null) {
            m21577b(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_RETURNED_NULL, (JSONObject) null);
        }
        return str;
    }

    /* renamed from: a */
    String m21620a(String str, C7151m.b bVar) {
        if (bVar == null) {
            return null;
        }
        int i2 = b.f15925c[bVar.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            return null;
        }
        return "placement " + str + " is capped";
    }

    @Override // com.ironsource.mediationsdk.utils.InterfaceC7148j
    /* renamed from: a */
    public void mo21621a() {
        if (this.f15863J.booleanValue()) {
            this.f15863J = Boolean.FALSE;
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_WHILE_LONG_INITIATION, "init() had failed"));
            this.f15864K = null;
            this.f15865L = null;
        }
        if (this.f15879Z) {
            this.f15879Z = false;
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
        }
        if (this.f15876W) {
            this.f15876W = false;
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
        synchronized (this.f15885c0) {
            Iterator<InterfaceC7013m.d> it = this.f15885c0.values().iterator();
            while (it.hasNext()) {
                String instanceId = it.next().getInstanceId();
                this.f15909o0.mo21382a(instanceId).onInterstitialAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
            }
            this.f15885c0.clear();
        }
        synchronized (this.f15889e0) {
            Iterator<InterfaceC7013m.d> it2 = this.f15889e0.values().iterator();
            while (it2.hasNext()) {
                String instanceId2 = it2.next().getInstanceId();
                this.f15911p0.mo21382a(instanceId2).onRewardedVideoAdLoadFailed(instanceId2, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            }
            this.f15889e0.clear();
        }
        synchronized (this.f15887d0) {
            for (InterfaceC7013m.b bVar : this.f15887d0.values()) {
                ISDemandOnlyBannerLayout banner = bVar.getBanner();
                if (banner != null) {
                    banner.getListener().m21256a(bVar.getInstanceId(), ErrorBuilder.buildInitFailedError("init() had failed", "Banner"));
                }
            }
            this.f15887d0.clear();
        }
    }

    /* renamed from: a */
    public void m21622a(long j2) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(m21613A());
        try {
            mediationAdditionalData.put(IronSourceConstants.EVENTS_DURATION, j2);
            mediationAdditionalData.put("sessionDepth", this.f15855B);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        C7038i.m21482i().mo20696a(new C6924b(IronSourceConstants.INIT_COMPLETE, mediationAdditionalData));
    }

    /* renamed from: a */
    public void m21623a(Activity activity) {
        try {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "onPause()", 1);
            ContextProvider.getInstance().onPause(activity);
        } catch (Throwable th) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, "onPause()", th);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c.a
    /* renamed from: a */
    public synchronized void mo21263a(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str) {
        InterfaceC7013m.b m21326a = new InterfaceC7013m.c().m21333b(str).m21327a(activity).m21330a(iSDemandOnlyBannerLayout).m21329a(IronSource.AD_UNIT.BANNER).m21326a();
        IronSourceError mo21252c = m21326a.mo21252c();
        if (mo21252c != null) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, mo21252c.getErrorMessage(), 3);
            if (iSDemandOnlyBannerLayout != null) {
                iSDemandOnlyBannerLayout.getListener().m21256a(str, mo21252c);
            }
            return;
        }
        IronSourceError m21556a = m21556a(C7095n0.m22139c().m22157a());
        if (m21556a != null) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, m21556a.getErrorMessage(), 3);
            iSDemandOnlyBannerLayout.getListener().m21256a(str, m21556a);
            return;
        }
        ContextProvider.getInstance().updateActivity(activity);
        if (m21573a(m21326a)) {
            return;
        }
        if (!m21611y()) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            iSDemandOnlyBannerLayout.getListener().m21256a(str, ErrorBuilder.buildInitFailedError("the server response does not contain banner data", "Banner"));
        } else {
            if (m21582b(m21326a)) {
                return;
            }
            this.f15895h0.mo21278a(iSDemandOnlyBannerLayout, str);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c.a
    /* renamed from: a */
    public synchronized void mo21264a(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str, String str2) {
        InterfaceC7013m.b m21326a = new InterfaceC7013m.c().m21333b(str).m21327a(activity).m21332a(true).m21331a(str2).m21330a(iSDemandOnlyBannerLayout).m21329a(IronSource.AD_UNIT.BANNER).m21326a();
        IronSourceError mo21252c = m21326a.mo21252c();
        if (mo21252c != null) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, mo21252c.getErrorMessage(), 3);
            if (iSDemandOnlyBannerLayout != null) {
                iSDemandOnlyBannerLayout.getListener().m21256a(str, mo21252c);
            }
            return;
        }
        IronSourceError m21556a = m21556a(C7095n0.m22139c().m22157a());
        if (m21556a != null) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, m21556a.getErrorMessage(), 3);
            iSDemandOnlyBannerLayout.getListener().m21256a(str, m21556a);
            return;
        }
        ContextProvider.getInstance().updateActivity(activity);
        if (m21573a(m21326a)) {
            return;
        }
        if (!m21611y()) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            iSDemandOnlyBannerLayout.getListener().m21256a(str, ErrorBuilder.buildInitFailedError("the server response does not contain banner data", "Banner"));
        } else {
            if (m21582b(m21326a)) {
                return;
            }
            this.f15895h0.mo21279a(iSDemandOnlyBannerLayout, str, str2);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c.b
    /* renamed from: a */
    public synchronized void mo21266a(Activity activity, String str) {
        m21563a(new InterfaceC7013m.c().m21333b(str).m21328a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).m21329a(IronSource.AD_UNIT.INTERSTITIAL).m21334b(), this.f15909o0.mo21382a(str));
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c.c
    /* renamed from: a */
    public synchronized void mo21271a(Activity activity, String str, String str2) {
        m21632a(new InterfaceC7013m.c().m21333b(str).m21331a(str2).m21328a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).m21332a(true).m21329a(IronSource.AD_UNIT.REWARDED_VIDEO).m21334b(), this.f15911p0.mo21382a(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00af A[Catch: all -> 0x01d8, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x000e, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:14:0x0023, B:16:0x0027, B:19:0x0031, B:22:0x0035, B:24:0x0039, B:26:0x004d, B:27:0x004f, B:29:0x0057, B:30:0x0059, B:32:0x0061, B:33:0x0063, B:35:0x006b, B:37:0x006d, B:40:0x008a, B:42:0x00af, B:43:0x00b1, B:45:0x00b9, B:46:0x00c8, B:48:0x0118, B:50:0x0129, B:51:0x0131, B:53:0x013b, B:54:0x0144, B:57:0x0157, B:59:0x017b, B:61:0x0181, B:63:0x0185, B:65:0x0187, B:71:0x0191, B:72:0x019b, B:75:0x0070, B:77:0x0078, B:79:0x0082, B:81:0x01b7, B:84:0x01c8, B:85:0x01cc), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b9 A[Catch: all -> 0x01d8, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x000e, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:14:0x0023, B:16:0x0027, B:19:0x0031, B:22:0x0035, B:24:0x0039, B:26:0x004d, B:27:0x004f, B:29:0x0057, B:30:0x0059, B:32:0x0061, B:33:0x0063, B:35:0x006b, B:37:0x006d, B:40:0x008a, B:42:0x00af, B:43:0x00b1, B:45:0x00b9, B:46:0x00c8, B:48:0x0118, B:50:0x0129, B:51:0x0131, B:53:0x013b, B:54:0x0144, B:57:0x0157, B:59:0x017b, B:61:0x0181, B:63:0x0185, B:65:0x0187, B:71:0x0191, B:72:0x019b, B:75:0x0070, B:77:0x0078, B:79:0x0082, B:81:0x01b7, B:84:0x01c8, B:85:0x01cc), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0118 A[Catch: all -> 0x01d8, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x000e, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:14:0x0023, B:16:0x0027, B:19:0x0031, B:22:0x0035, B:24:0x0039, B:26:0x004d, B:27:0x004f, B:29:0x0057, B:30:0x0059, B:32:0x0061, B:33:0x0063, B:35:0x006b, B:37:0x006d, B:40:0x008a, B:42:0x00af, B:43:0x00b1, B:45:0x00b9, B:46:0x00c8, B:48:0x0118, B:50:0x0129, B:51:0x0131, B:53:0x013b, B:54:0x0144, B:57:0x0157, B:59:0x017b, B:61:0x0181, B:63:0x0185, B:65:0x0187, B:71:0x0191, B:72:0x019b, B:75:0x0070, B:77:0x0078, B:79:0x0082, B:81:0x01b7, B:84:0x01c8, B:85:0x01cc), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0157 A[Catch: all -> 0x01d8, TRY_ENTER, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x000e, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:14:0x0023, B:16:0x0027, B:19:0x0031, B:22:0x0035, B:24:0x0039, B:26:0x004d, B:27:0x004f, B:29:0x0057, B:30:0x0059, B:32:0x0061, B:33:0x0063, B:35:0x006b, B:37:0x006d, B:40:0x008a, B:42:0x00af, B:43:0x00b1, B:45:0x00b9, B:46:0x00c8, B:48:0x0118, B:50:0x0129, B:51:0x0131, B:53:0x013b, B:54:0x0144, B:57:0x0157, B:59:0x017b, B:61:0x0181, B:63:0x0185, B:65:0x0187, B:71:0x0191, B:72:0x019b, B:75:0x0070, B:77:0x0078, B:79:0x0082, B:81:0x01b7, B:84:0x01c8, B:85:0x01cc), top: B:2:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void m21624a(android.content.Context r8, java.lang.String r9, boolean r10, com.ironsource.mediationsdk.sdk.InitializationListener r11, com.ironsource.mediationsdk.IronSource.AD_UNIT... r12) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C7044g0.m21624a(android.content.Context, java.lang.String, boolean, com.ironsource.mediationsdk.sdk.InitializationListener, com.ironsource.mediationsdk.IronSource$AD_UNIT[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf A[Catch: all -> 0x00f1, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x000e, B:10:0x0012, B:12:0x001c, B:14:0x0087, B:15:0x0036, B:17:0x003e, B:19:0x0042, B:20:0x0046, B:22:0x004e, B:23:0x0051, B:25:0x0059, B:27:0x005d, B:28:0x0061, B:30:0x0069, B:31:0x006c, B:33:0x0074, B:35:0x0078, B:37:0x007c, B:39:0x0084, B:45:0x00bf, B:47:0x00c3, B:48:0x00c9, B:49:0x00d4, B:51:0x00da, B:56:0x008a, B:58:0x008e, B:59:0x009b, B:61:0x009f, B:62:0x00ac, B:64:0x00b0, B:65:0x00b6, B:66:0x00a5, B:67:0x0094), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da A[Catch: all -> 0x00f1, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x000e, B:10:0x0012, B:12:0x001c, B:14:0x0087, B:15:0x0036, B:17:0x003e, B:19:0x0042, B:20:0x0046, B:22:0x004e, B:23:0x0051, B:25:0x0059, B:27:0x005d, B:28:0x0061, B:30:0x0069, B:31:0x006c, B:33:0x0074, B:35:0x0078, B:37:0x007c, B:39:0x0084, B:45:0x00bf, B:47:0x00c3, B:48:0x00c9, B:49:0x00d4, B:51:0x00da, B:56:0x008a, B:58:0x008e, B:59:0x009b, B:61:0x009f, B:62:0x00ac, B:64:0x00b0, B:65:0x00b6, B:66:0x00a5, B:67:0x0094), top: B:2:0x0001 }] */
    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void mo21261a(android.content.Context r9, java.lang.String r10, com.ironsource.mediationsdk.IronSource.AD_UNIT... r11) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C7044g0.mo21261a(android.content.Context, java.lang.String, com.ironsource.mediationsdk.IronSource$AD_UNIT[]):void");
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7112g
    /* renamed from: a */
    public void mo21625a(Context context, boolean z) {
        this.f15916u = context;
        this.f15917v = Boolean.valueOf(z);
        if (this.f15878Y) {
            C6961f c6961f = this.f15870Q;
            if (c6961f != null) {
                c6961f.m20976a(context, z);
            }
        } else {
            C7137u0 c7137u0 = this.f15868O;
            if (c7137u0 != null) {
                c7137u0.m22562a(context, z);
            }
        }
        if (this.f15877X) {
            C6965j c6965j = this.f15871R;
            if (c6965j != null) {
                c6965j.m20976a(context, z);
                return;
            }
            return;
        }
        InterfaceC6942a0 interfaceC6942a0 = this.f15867N;
        if (interfaceC6942a0 != null) {
            interfaceC6942a0.mo20783a(context, z);
        }
    }

    /* renamed from: a */
    synchronized void m21626a(AbstractAdapter abstractAdapter) {
        this.f15884c = abstractAdapter;
    }

    /* renamed from: a */
    public void m21627a(IronSource.AD_UNIT ad_unit, WaterfallConfiguration waterfallConfiguration) {
        if (ad_unit == null) {
            IronLog.API.error("AdUnit should not be null.");
            return;
        }
        IronLog ironLog = IronLog.API;
        Object[] objArr = new Object[2];
        objArr[0] = ad_unit.name();
        objArr[1] = waterfallConfiguration == null ? "NULL" : waterfallConfiguration.toString();
        ironLog.info(String.format("(%s, %s)", objArr));
        C6924b c6924b = new C6924b(53, IronSourceUtils.getMediationAdditionalData(false));
        c6924b.m20690a(IronSourceConstants.EVENTS_EXT1, waterfallConfiguration == null ? "" : waterfallConfiguration.toJsonString());
        C7038i.m21482i().m21450a(c6924b, ad_unit);
        this.f15899j0.m21695a(ad_unit, waterfallConfiguration);
    }

    /* renamed from: a */
    public void m21628a(IronSource.AD_UNIT ad_unit, C7126d c7126d) {
        C6957b c6957b;
        C6965j c6965j;
        C6961f c6961f;
        if (this.f15903l0) {
            if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL && (c6961f = this.f15870Q) != null) {
                c6961f.m20984a(c7126d);
            }
            if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO && (c6965j = this.f15871R) != null) {
                c6965j.m20984a(c7126d);
            }
            if (ad_unit != IronSource.AD_UNIT.BANNER || (c6957b = this.f15872S) == null) {
                return;
            }
            c6957b.m20984a(c7126d);
        }
    }

    /* renamed from: a */
    public void m21629a(IronSourceBannerLayout ironSourceBannerLayout) {
        C6957b c6957b;
        this.f15888e.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            if (!this.f15881a0 || (c6957b = this.f15872S) == null) {
                C7103r0 c7103r0 = this.f15869P;
                if (c7103r0 != null) {
                    c7103r0.m22320a(ironSourceBannerLayout);
                }
            } else {
                c6957b.m20905a(ironSourceBannerLayout);
            }
        } catch (Throwable th) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, "destroyBanner()", th);
        }
    }

    /* renamed from: a */
    public void m21630a(IronSourceBannerLayout ironSourceBannerLayout, String str) {
        IronLog.INTERNAL.verbose("placementName = " + str);
        if (this.f15858E) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "Banner was initialized in demand only mode. Use loadISDemandOnlyBanner instead", 3);
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildInitFailedError("Banner was initialized in demand only mode. Use loadISDemandOnlyBanner instead", "Banner"));
            return;
        }
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) {
            String concat = "loadBanner can't be called - ".concat(ironSourceBannerLayout == null ? "banner layout is null " : "banner layout is destroyed");
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, concat, 3);
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildLoadFailedError(concat));
            return;
        }
        if (!this.f15861H) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "init() must be called before loadBanner()", 3);
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildLoadFailedError("init() must be called before loadBanner()"));
            return;
        }
        if (ironSourceBannerLayout.getSize().getDescription().equals(C7119t.f16576f) && (ironSourceBannerLayout.getSize().getWidth() <= 0 || ironSourceBannerLayout.getSize().getHeight() <= 0)) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "loadBanner: Unsupported banner size. Height and width must be bigger than 0", 3);
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.BANNER, ErrorBuilder.unsupportedBannerSize(""));
            return;
        }
        C7095n0.d m22157a = C7095n0.m22139c().m22157a();
        if (m22157a == C7095n0.d.INIT_FAILED) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.BANNER, new IronSourceError(600, "Init() had failed"));
            return;
        }
        if (m22157a == C7095n0.d.INIT_IN_PROGRESS) {
            if (C7095n0.m22139c().m22166d()) {
                this.f15888e.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
                C7158w.m22744a().m22749a(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, "Init() had failed"));
                return;
            } else {
                this.f15864K = ironSourceBannerLayout;
                this.f15863J = Boolean.TRUE;
                this.f15865L = str;
                return;
            }
        }
        if (!m21611y()) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_NO_CONFIG, "the server response does not contain banner data"));
            return;
        }
        C7103r0 c7103r0 = this.f15869P;
        if (c7103r0 == null && this.f15872S == null) {
            this.f15864K = ironSourceBannerLayout;
            this.f15863J = Boolean.TRUE;
            this.f15865L = str;
        } else if (this.f15881a0) {
            this.f15872S.m20906a(ironSourceBannerLayout, new Placement(m21598l(str)));
        } else {
            c7103r0.m22321a(ironSourceBannerLayout, m21598l(str));
        }
    }

    /* renamed from: a */
    public void m21631a(IronSourceSegment ironSourceSegment) {
        this.f15921z = ironSourceSegment;
        C6965j c6965j = this.f15871R;
        if (c6965j != null) {
            c6965j.m20977a(ironSourceSegment);
        }
        InterfaceC6942a0 interfaceC6942a0 = this.f15867N;
        if (interfaceC6942a0 != null) {
            interfaceC6942a0.m22835a(ironSourceSegment);
        }
        C6961f c6961f = this.f15870Q;
        if (c6961f != null) {
            c6961f.m20977a(ironSourceSegment);
        }
        C7137u0 c7137u0 = this.f15868O;
        if (c7137u0 != null) {
            c7137u0.m22510a(ironSourceSegment);
        }
        C7103r0 c7103r0 = this.f15869P;
        if (c7103r0 != null) {
            c7103r0.m22510a(ironSourceSegment);
        }
        C6957b c6957b = this.f15872S;
        if (c6957b != null) {
            c6957b.m20977a(ironSourceSegment);
        }
        AdQualityBridge adQualityBridge = this.f15905m0;
        if (adQualityBridge != null) {
            adQualityBridge.setSegment(ironSourceSegment);
        }
        C7034e.m21481i().m21451a(this.f15921z);
        C7038i.m21482i().m21451a(this.f15921z);
        C7037h.f15747P.m21451a(this.f15921z);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c.b
    /* renamed from: a */
    public void mo21267a(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        this.f15909o0.mo21383a((InterfaceC7023w<ISDemandOnlyInterstitialListener>) iSDemandOnlyInterstitialListener);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c.c
    /* renamed from: a */
    public void mo21272a(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        this.f15911p0.mo21383a((InterfaceC7023w<ISDemandOnlyRewardedVideoListener>) iSDemandOnlyRewardedVideoListener);
    }

    /* renamed from: a */
    void m21632a(InterfaceC7013m.d dVar, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        String instanceId = dVar.getInstanceId();
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + instanceId);
        try {
        } catch (Throwable th) {
            IronLog.API.error(th.getMessage());
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, new IronSourceError(510, th.getMessage()));
        }
        if (!this.f15859F) {
            ironLog.error("initISDemandOnly() must be called before loadDemandOnlyRewardedVideo()");
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, new IronSourceError(510, "initISDemandOnly() must be called before loadDemandOnlyRewardedVideo()"));
            return;
        }
        if (!this.f15856C) {
            ironLog.error("Rewarded video was initialized in mediation mode");
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, new IronSourceError(510, "Rewarded video was initialized in mediation mode"));
            return;
        }
        C7095n0.d m22157a = C7095n0.m22139c().m22157a();
        if (m22157a == C7095n0.d.INIT_FAILED) {
            ironLog.error("init() had failed");
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        IronSourceError mo21252c = dVar.mo21252c();
        if (mo21252c != null) {
            if (mo21252c.getErrorCode() == 1060) {
                m21577b(IronSourceConstants.TROUBLESHOOTING_DO_CALLED_RV_LOAD_WITH_NO_ACTIVITY, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String()), 1));
            }
            ironLog.error(mo21252c.toString());
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, mo21252c);
            return;
        }
        m21589e(dVar.getActivity());
        if (m22157a == C7095n0.d.INIT_IN_PROGRESS) {
            if (C7095n0.m22139c().m22166d()) {
                ironLog.error("init() had failed");
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            synchronized (this.f15889e0) {
                this.f15889e0.put(instanceId, dVar);
            }
            if (TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String())) {
                return;
            }
            m21577b(IronSourceConstants.TROUBLESHOOTING_DO_IAB_RV_LOAD_FAILED_INIT_IN_PROGRESS, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String()), 1));
            return;
        }
        if (!m21543L()) {
            ironLog.error("No rewarded video configurations found");
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("the server response does not contain rewarded video data", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        synchronized (this.f15889e0) {
            C7016p c7016p = this.f15893g0;
            if (c7016p != null) {
                c7016p.mo21335a(dVar);
                return;
            }
            this.f15889e0.put(instanceId, dVar);
            if (!TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String())) {
                m21577b(IronSourceConstants.TROUBLESHOOTING_DO_IAB_RV_LOAD_FAILED_INIT_IN_PROGRESS, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String()), 1));
            }
            return;
        }
        IronLog.API.error(th.getMessage());
        iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, new IronSourceError(510, th.getMessage()));
    }

    @Override // com.ironsource.mediationsdk.impressionData.InterfaceC7054c
    /* renamed from: a */
    public void mo21633a(ImpressionDataListener impressionDataListener) {
        if (C8902b.m29408a((Object) impressionDataListener, "removeImpressionDataListener - listener is null")) {
            C7049h0.m21734b().m21738b(impressionDataListener);
            InterfaceC6942a0 interfaceC6942a0 = this.f15867N;
            if (interfaceC6942a0 != null) {
                interfaceC6942a0.m22836a(impressionDataListener);
            }
            C7137u0 c7137u0 = this.f15868O;
            if (c7137u0 != null) {
                c7137u0.m22512a(impressionDataListener);
            }
            C7103r0 c7103r0 = this.f15869P;
            if (c7103r0 != null) {
                c7103r0.m22512a(impressionDataListener);
            }
            IronLog.API.info("remove impression data listener from " + impressionDataListener.getClass().getSimpleName());
        }
    }

    @Override // com.ironsource.mediationsdk.logger.InterfaceC7063b
    /* renamed from: a */
    public void mo21634a(LogListener logListener) {
        if (logListener == null) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "setLogListener(LogListener:null)", 1);
            return;
        }
        this.f15892g.m21871a(logListener);
        this.f15888e.log(IronSourceLogger.IronSourceTag.API, "setLogListener(LogListener:" + logListener.getClass().getSimpleName() + ")", 1);
    }

    /* renamed from: a */
    public void m21635a(InterstitialListener interstitialListener) {
        this.f15888e.log(IronSourceLogger.IronSourceTag.API, interstitialListener == null ? "setInterstitialListener(ISListener:null)" : "setInterstitialListener(ISListener)", 1);
        this.f15890f.m22371a(interstitialListener);
        C6986b0.m21137a().m21168a(interstitialListener);
    }

    /* renamed from: a */
    public void m21636a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        IronLog ironLog = IronLog.API;
        if (levelPlayInterstitialListener == null) {
            ironLog.info("ISListener is null");
        } else {
            ironLog.info();
        }
        C6986b0.m21137a().m21169a(levelPlayInterstitialListener);
    }

    /* renamed from: a */
    public void m21637a(LevelPlayRewardedVideoListener levelPlayRewardedVideoListener) {
        IronLog ironLog = IronLog.API;
        if (levelPlayRewardedVideoListener == null) {
            ironLog.info("RVListener is null");
        } else {
            ironLog.info();
        }
        C7163y0.m22792a().m22825a(levelPlayRewardedVideoListener);
    }

    /* renamed from: a */
    public synchronized void m21638a(LevelPlayRewardedVideoManualListener levelPlayRewardedVideoManualListener) {
        IronLog ironLog;
        String str;
        if (levelPlayRewardedVideoManualListener == null) {
            IronLog.API.info("RVListener is null");
        } else {
            IronLog.API.info();
        }
        if (!this.f15859F) {
            if (levelPlayRewardedVideoManualListener == null) {
                this.f15875V = false;
                ironLog = IronLog.API;
                str = "Disabling rewarded video manual mode";
            } else {
                this.f15875V = true;
                ironLog = IronLog.API;
                str = "Enabling rewarded video manual mode";
            }
            ironLog.info(str);
        }
        C7163y0.m22792a().m22825a(levelPlayRewardedVideoManualListener);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7115j
    /* renamed from: a */
    public void mo21639a(OfferwallListener offerwallListener) {
        this.f15888e.log(IronSourceLogger.IronSourceTag.API, offerwallListener == null ? "setOfferwallListener(OWListener:null)" : "setOfferwallListener(OWListener)", 1);
        this.f15890f.m22372a(offerwallListener);
    }

    /* renamed from: a */
    public void m21640a(RewardedVideoListener rewardedVideoListener) {
        this.f15888e.log(IronSourceLogger.IronSourceTag.API, rewardedVideoListener == null ? "setRewardedVideoListener(RVListener:null)" : "setRewardedVideoListener(RVListener)", 1);
        this.f15890f.m22373a(rewardedVideoListener);
        C7163y0.m22792a().m22826a(rewardedVideoListener);
    }

    /* renamed from: a */
    public synchronized void m21641a(RewardedVideoManualListener rewardedVideoManualListener) {
        IronLog ironLog;
        String str;
        if (rewardedVideoManualListener == null) {
            IronLog.API.info("RVListener is null");
        } else {
            IronLog.API.info();
        }
        if (!this.f15859F) {
            if (rewardedVideoManualListener == null) {
                this.f15875V = false;
                ironLog = IronLog.API;
                str = "Disabling rewarded video manual mode";
            } else {
                this.f15875V = true;
                ironLog = IronLog.API;
                str = "Enabling rewarded video manual mode";
            }
            ironLog.info(str);
        }
        this.f15890f.m22373a((RewardedVideoListener) rewardedVideoManualListener);
        C7163y0.m22792a().m22826a(rewardedVideoManualListener);
    }

    /* renamed from: a */
    void m21642a(SegmentListener segmentListener) {
        C7113h c7113h = this.f15890f;
        if (c7113h != null) {
            c7113h.m22374a(segmentListener);
            C7095n0.m22139c().m22160a(this.f15890f);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c.c
    /* renamed from: a */
    public synchronized void mo21273a(String str) {
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + str);
        ISDemandOnlyRewardedVideoListener mo21382a = this.f15911p0.mo21382a(str);
        try {
        } catch (Exception e2) {
            IronLog.API.error(e2.getMessage());
            if (mo21382a != null) {
                mo21382a.onRewardedVideoAdShowFailed(str, new IronSourceError(510, e2.getMessage()));
            }
        }
        if (!this.f15856C) {
            ironLog.error("Rewarded video was initialized in mediation mode. Use showRewardedVideo instead");
            mo21382a.onRewardedVideoAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Rewarded video was initialized in mediation mode. Use showRewardedVideo instead"));
            return;
        }
        C7016p c7016p = this.f15893g0;
        if (c7016p != null) {
            c7016p.mo21337b(str);
        } else {
            ironLog.error("Rewarded video was not initiated");
            mo21382a.onRewardedVideoAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Rewarded video was not initiated"));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7115j
    /* renamed from: a */
    public void mo21643a(String str, String str2) {
    }

    /* renamed from: a */
    public void m21644a(String str, List<String> list) {
        IronLog ironLog = IronLog.API;
        ironLog.verbose("key = " + str + ", values = " + list.toString());
        String checkMetaDataKeyValidity = MetaDataUtils.checkMetaDataKeyValidity(str);
        String checkMetaDataValueValidity = MetaDataUtils.checkMetaDataValueValidity(list);
        if (checkMetaDataKeyValidity.length() > 0) {
            ironLog.verbose(checkMetaDataKeyValidity);
            return;
        }
        if (checkMetaDataValueValidity.length() > 0) {
            ironLog.verbose(checkMetaDataValueValidity);
            return;
        }
        MetaData formatMetaData = MetaDataUtils.formatMetaData(str, list);
        String metaDataKey = formatMetaData.getMetaDataKey();
        List<String> metaDataValue = formatMetaData.getMetaDataValue();
        if (!MetaDataUtils.isMediationOnlyKey(metaDataKey)) {
            C6996d.m21220b().m21231a(metaDataKey, metaDataValue);
        } else if (C7095n0.m22139c().m22157a() == C7095n0.d.INITIATED && MetaDataUtils.isMediationKeysBeforeInit(metaDataKey)) {
            ironLog.error("setMetaData with key = " + metaDataKey + " must to be called before init");
        } else {
            C7049h0.m21734b().m21737a(metaDataKey, metaDataValue);
        }
        try {
            ConcurrentHashMap<String, List<String>> m21237c = C6996d.m21220b().m21237c();
            m21237c.putAll(C7049h0.m21734b().m21739c());
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, List<String>> entry : m21237c.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            this.f15899j0.m21699a(jSONObject);
        } catch (JSONException e2) {
            IronLog.INTERNAL.error("got the following error " + e2.getMessage());
            e2.printStackTrace();
        }
        C7038i.m21482i().mo20696a(new C6924b(C7095n0.m22139c().m22157a() == C7095n0.d.INITIATED ? 51 : 50, IronSourceUtils.getJsonForMetaData(str, list, metaDataValue)));
    }

    /* renamed from: a */
    public void m21645a(String str, JSONObject jSONObject) {
        if (C8902b.m29408a((Object) jSONObject, "setAdRevenueData - impressionData is null") && C8902b.m29408a((Object) str, "setAdRevenueData - dataSource is null")) {
            this.f15897i0.m21795a(str, jSONObject);
        }
    }

    @Override // com.ironsource.mediationsdk.utils.InterfaceC7148j
    /* renamed from: a */
    public void mo21646a(List<IronSource.AD_UNIT> list, boolean z, C7079j c7079j) {
        IronLog.INTERNAL.verbose();
        try {
            this.f15892g.m21872a(c7079j.getApplicationConfigurations().m21902g().m21940d());
            this.f15914s = list;
            this.f15913r = true;
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "onInitSuccess()", 1);
            IronSourceUtils.sendAutomationLog("init success");
            if (z) {
                JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
                try {
                    mediationAdditionalData.put("revived", true);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                C7038i.m21482i().mo20696a(new C6924b(114, mediationAdditionalData));
            }
            C7034e.m21481i().m21470h();
            C7038i.m21482i().m21470h();
            C6996d.m21220b().m21235b(m21681p(), m21682q());
            for (IronSource.AD_UNIT ad_unit : IronSource.AD_UNIT.values()) {
                if (this.f15918w.contains(ad_unit)) {
                    if (list.contains(ad_unit)) {
                        m21578b(ad_unit);
                    } else {
                        m21562a(ad_unit, false);
                    }
                }
            }
            if (m21607w() && m21548U()) {
                AdQualityBridge adQualityBridge = new AdQualityBridge(ContextProvider.getInstance().getApplicationContext(), m21681p(), m21682q(), new C6945b(), this.f15898j.m22708b().getApplicationConfigurations().m21902g().m21937a());
                this.f15905m0 = adQualityBridge;
                IronSourceSegment ironSourceSegment = this.f15921z;
                if (ironSourceSegment != null) {
                    adQualityBridge.setSegment(ironSourceSegment);
                }
            }
            m21545R();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7112g
    /* renamed from: a */
    public void mo21647a(Map<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                this.f15888e.log(IronSourceLogger.IronSourceTag.API, this.f15880a + ":setRewardedVideoServerParameters(params:" + map.toString() + ")", 1);
                this.f15908o = new HashMap(map);
            } catch (Exception e2) {
                this.f15888e.logException(IronSourceLogger.IronSourceTag.API, this.f15880a + ":setRewardedVideoServerParameters(params:" + map.toString() + ")", e2);
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7112g
    /* renamed from: a */
    public void mo21648a(boolean z) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "setAdaptersDebug : " + z, 1);
        C6996d.m21220b().m21233a(z);
    }

    /* renamed from: b */
    public IronSourceBannerLayout m21649b(Activity activity, ISBannerSize iSBannerSize) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f15888e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "createBanner()", 1);
        if (activity == null) {
            this.f15888e.log(ironSourceTag, "createBanner() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new IronSourceBannerLayout(activity, iSBannerSize);
    }

    /* renamed from: b */
    C7152n m21650b(Context context, String str, c cVar) {
        synchronized (this.f15896i) {
            C7152n c7152n = this.f15898j;
            if (c7152n != null) {
                return new C7152n(c7152n);
            }
            C7152n m21558a = m21558a(context, str, cVar);
            if (m21558a == null || !m21558a.m22717m()) {
                IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                logger.log(ironSourceTag, "Null or invalid response. Trying to get cached response", 0);
                m21558a = m21557a(context, m21681p());
                if (m21558a != null) {
                    IronSourceError buildUsingCachedConfigurationError = ErrorBuilder.buildUsingCachedConfigurationError(m21681p(), str);
                    this.f15888e.log(ironSourceTag, buildUsingCachedConfigurationError.toString() + ": " + m21558a.toString(), 1);
                    C7038i.m21482i().mo20696a(new C6924b(140, IronSourceUtils.getMediationAdditionalData(false)));
                }
            }
            if (m21558a != null) {
                this.f15898j = m21558a;
                IronSourceUtils.saveLastResponse(context, m21558a.toString());
                m21580b(this.f15898j, context);
                C7034e.m21481i().m21462c(true);
                C7038i.m21482i().m21462c(true);
                C7037h.f15747P.m21462c(true);
            }
            return m21558a;
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7112g
    /* renamed from: b */
    public String mo21651b(Context context) {
        String m23890N = C7300a.m23890N(context);
        return !TextUtils.isEmpty(m23890N) ? m23890N : "";
    }

    /* renamed from: b */
    HashSet<String> m21652b(String str, String str2) {
        C7152n c7152n = this.f15898j;
        return c7152n == null ? new HashSet<>() : c7152n.m22714i().m22078a(str, str2);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7112g
    /* renamed from: b */
    public void mo21653b() {
        this.f15908o = null;
    }

    /* renamed from: b */
    public void m21654b(Activity activity) {
        try {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "onResume()", 1);
            ContextProvider.getInstance().onResume(activity);
        } catch (Throwable th) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, "onResume()", th);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c.c
    /* renamed from: b */
    public synchronized void mo21274b(Activity activity, String str) {
        m21632a(new InterfaceC7013m.c().m21333b(str).m21328a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).m21329a(IronSource.AD_UNIT.REWARDED_VIDEO).m21334b(), this.f15911p0.mo21382a(str));
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c.b
    /* renamed from: b */
    public synchronized void mo21268b(Activity activity, String str, String str2) {
        m21563a(new InterfaceC7013m.c().m21333b(str).m21328a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).m21329a(IronSource.AD_UNIT.INTERSTITIAL).m21332a(true).m21331a(str2).m21334b(), this.f15909o0.mo21382a(str));
    }

    /* renamed from: b */
    public void m21655b(IronSourceBannerLayout ironSourceBannerLayout) {
        m21630a(ironSourceBannerLayout, "");
    }

    @Override // com.ironsource.mediationsdk.impressionData.InterfaceC7054c
    /* renamed from: b */
    public void mo21656b(ImpressionDataListener impressionDataListener) {
        if (C8902b.m29408a((Object) impressionDataListener, "addImpressionDataListener - listener is null")) {
            C7049h0.m21734b().m21736a(impressionDataListener);
            InterfaceC6942a0 interfaceC6942a0 = this.f15867N;
            if (interfaceC6942a0 != null) {
                interfaceC6942a0.m22837b(impressionDataListener);
            }
            C7137u0 c7137u0 = this.f15868O;
            if (c7137u0 != null) {
                c7137u0.m22515b(impressionDataListener);
            }
            C7103r0 c7103r0 = this.f15869P;
            if (c7103r0 != null) {
                c7103r0.m22515b(impressionDataListener);
            }
            IronLog.API.info("add impression data listener to " + impressionDataListener.getClass().getSimpleName());
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c.b
    /* renamed from: b */
    public void mo21269b(String str) {
        this.f15888e.log(IronSourceLogger.IronSourceTag.API, "showDemandOnlyInterstitial() instanceId=" + str, 1);
        ISDemandOnlyInterstitialListener mo21382a = this.f15909o0.mo21382a(str);
        try {
            if (!this.f15857D) {
                IronLog.API.error("Interstitial was initialized in mediation mode. Use showInterstitial instead");
                mo21382a.onInterstitialAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Interstitial was initialized in mediation mode. Use showInterstitial instead"));
                return;
            }
            C7011k c7011k = this.f15891f0;
            if (c7011k != null) {
                c7011k.mo21304a(str);
            } else {
                IronLog.API.error("Interstitial was not initiated");
                mo21382a.onInterstitialAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Interstitial was not initiated"));
            }
        } catch (Exception e2) {
            IronLog.API.error(e2.getMessage());
            if (mo21382a != null) {
                mo21382a.onInterstitialAdShowFailed(str, ErrorBuilder.buildInitFailedError("showISDemandOnlyInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"));
            }
        }
    }

    /* renamed from: b */
    public void m21657b(String str, JSONObject jSONObject) {
        String str2 = "networkKey = " + str;
        if (jSONObject != null) {
            str2 = str2 + " networkData = " + jSONObject;
        }
        IronLog.API.verbose(str2);
        C6996d.m21220b().m21232a(str, jSONObject);
    }

    /* renamed from: b */
    public void m21658b(boolean z) {
        this.f15866M = Boolean.valueOf(z);
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "setConsent : " + z, 1);
        C6996d.m21220b().m21236b(z);
        if (this.f15884c != null) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.ADAPTER_API, "Offerwall | setConsent(consent:" + z + ")", 1);
            this.f15884c.setConsent(z);
        }
        int i2 = !z ? 41 : 40;
        this.f15899j0.m21700a(z);
        C7038i.m21482i().mo20696a(new C6924b(i2, IronSourceUtils.getMediationAdditionalData(false)));
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7115j
    /* renamed from: c */
    public void mo21659c() {
        try {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "showOfferwall()", 1);
            if (!m21541I()) {
                this.f15890f.onOfferwallShowFailed(ErrorBuilder.buildInitFailedError("showOfferwall can't be called before the Offerwall ad unit initialization completed successfully", IronSourceConstants.OFFERWALL_AD_UNIT));
                return;
            }
            C7086q m22053a = this.f15898j.m22708b().getOfferwallConfigurations().m22053a();
            if (m22053a != null) {
                mo21676j(m22053a.getPlacementName());
            }
        } catch (Exception e2) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, "showOfferwall()", e2);
            this.f15890f.onOfferwallShowFailed(ErrorBuilder.buildInitFailedError("showOfferwall can't be called before the Offerwall ad unit initialization completed successfully", IronSourceConstants.OFFERWALL_AD_UNIT));
        }
    }

    /* renamed from: c */
    public void m21660c(Activity activity) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f15888e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "showInterstitial()", 1);
        try {
            if (this.f15857D) {
                this.f15888e.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead", 3);
                C6986b0.m21137a().m21167a(new IronSourceError(510, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead"), (AdInfo) null);
            } else {
                if (!m21535B()) {
                    C6986b0.m21137a().m21167a(ErrorBuilder.buildInitFailedError("showInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"), (AdInfo) null);
                    return;
                }
                InterstitialPlacement m21597l = m21597l();
                if (m21597l != null) {
                    m21661c(activity, m21597l.getPlacementName());
                } else {
                    C6986b0.m21137a().m21167a(new IronSourceError(1020, "showInterstitial error: empty default placement in response"), (AdInfo) null);
                }
            }
        } catch (Exception e2) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, "showInterstitial()", e2);
            C6986b0.m21137a().m21167a(new IronSourceError(510, e2.getMessage()), (AdInfo) null);
        }
    }

    /* renamed from: c */
    public void m21661c(Activity activity, String str) {
        String str2 = "showInterstitial(" + str + ")";
        IronSourceLoggerManager ironSourceLoggerManager = this.f15888e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, str2, 1);
        try {
            if (this.f15857D) {
                this.f15888e.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead", 3);
                C6986b0.m21137a().m21167a(new IronSourceError(510, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead"), (AdInfo) null);
            } else if (m21535B()) {
                m21587d(activity, str);
            } else {
                C6986b0.m21137a().m21167a(ErrorBuilder.buildInitFailedError("showInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"), (AdInfo) null);
            }
        } catch (Exception e2) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, str2, e2);
            C6986b0.m21137a().m21167a(new IronSourceError(510, e2.getMessage()), (AdInfo) null);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c.a
    /* renamed from: c */
    public void mo21265c(String str) {
        this.f15888e.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            C7006f c7006f = this.f15895h0;
            if (c7006f != null) {
                c7006f.mo21280a(str);
            }
        } catch (Throwable th) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, "destroyISDemandOnlyBanner()", th);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7112g
    /* renamed from: d */
    public void mo21662d() {
        this.f15888e.log(IronSourceLogger.IronSourceTag.API, "removeRewardedVideoListener()", 1);
        this.f15890f.m22373a((RewardedVideoListener) null);
        C7163y0.m22792a().m22826a((RewardedVideoListener) null);
        C7163y0.m22792a().m22825a((LevelPlayRewardedVideoBaseListener) null);
    }

    /* renamed from: d */
    public void m21663d(Activity activity) {
        if (!m21542K()) {
            C7163y0.m22792a().m22823a(ErrorBuilder.buildInitFailedError("showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            this.f15888e.log(IronSourceLogger.IronSourceTag.INTERNAL, "showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", 3);
            return;
        }
        Placement m21599m = m21599m();
        if (m21599m != null) {
            m21669f(activity, m21599m.getPlacementName());
            return;
        }
        this.f15888e.log(IronSourceLogger.IronSourceTag.INTERNAL, "showRewardedVideo error: empty default placement in response", 3);
        C7163y0.m22792a().m22823a(new IronSourceError(1021, "showRewardedVideo error: empty default placement in response"), (AdInfo) null);
    }

    /* renamed from: d */
    public void m21664d(Context context) {
        C7128a c7128a = C7128a.f16656a;
        c7128a.m22478b();
        if (!this.f15913r) {
            c7128a.m22476a(IronSourceConstants.errorCode_TEST_SUITE_SDK_NOT_INITIALIZED);
            IronLog.API.error("TestSuite cannot be launched, SDK not initialized");
            return;
        }
        if (!m21583b(this.f15898j)) {
            c7128a.m22476a(IronSourceConstants.errorCode_TEST_SUITE_DISABLED);
            IronLog.API.error("TestSuite cannot be launched, Please contact your account manager to enable it");
            return;
        }
        if (!IronSourceUtils.isNetworkConnected(context)) {
            c7128a.m22476a(IronSourceConstants.errorCode_TEST_SUITE_NO_NETWORK_CONNECTIVITY);
            IronLog.API.error("TestSuite cannot be launched, No network connectivity");
            return;
        }
        C6961f c6961f = this.f15870Q;
        if (c6961f != null) {
            c6961f.m20971F();
        }
        C6965j c6965j = this.f15871R;
        if (c6965j != null) {
            c6965j.m20971F();
        }
        C6957b c6957b = this.f15872S;
        if (c6957b != null) {
            c6957b.m20971F();
            this.f15872S.m20899K();
        }
        new C7124b().m22440a(context, m21681p(), this.f15898j.m22712g(), IronSourceUtils.getSDKVersion(), this.f15898j.m22708b().getTestSuiteSettings().m22109b(), m21675j(), this.f15875V);
        this.f15903l0 = true;
        c7128a.m22479c();
    }

    @Override // com.ironsource.mediationsdk.utils.InterfaceC7148j
    /* renamed from: d */
    public void mo21665d(String str) {
        try {
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "onInitFailed(reason:" + str + ")", 1);
            IronSourceUtils.sendAutomationLog("Mediation init failed");
            if (this.f15890f != null) {
                Iterator<IronSource.AD_UNIT> it = this.f15918w.iterator();
                while (it.hasNext()) {
                    m21562a(it.next(), true);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7112g
    /* renamed from: e */
    public void mo21666e() {
        this.f15888e.log(IronSourceLogger.IronSourceTag.API, "removeOfferwallListener()", 1);
        this.f15890f.m22372a((OfferwallListener) null);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7112g
    /* renamed from: e */
    public boolean mo21667e(String str) {
        try {
            String str2 = this.f15880a + ":setDynamicUserId(dynamicUserId:" + str + ")";
            IronSourceLoggerManager ironSourceLoggerManager = this.f15888e;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
            ironSourceLoggerManager.log(ironSourceTag, str2, 1);
            C8847a c8847a = new C8847a();
            m21568a(str, c8847a);
            if (!c8847a.m29381b()) {
                IronSourceLoggerManager.getLogger().log(ironSourceTag, c8847a.m29379a().toString(), 2);
                return false;
            }
            this.f15906n = str;
            C7038i.m21482i().mo20696a(new C6924b(52, IronSourceUtils.getJsonForUserId(true)));
            return true;
        } catch (Exception e2) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, this.f15880a + ":setDynamicUserId(dynamicUserId:" + str + ")", e2);
            return false;
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7112g
    /* renamed from: f */
    public void mo21668f() {
        this.f15888e.log(IronSourceLogger.IronSourceTag.API, "removeInterstitialListener()", 1);
        this.f15890f.m22371a((InterstitialListener) null);
        C6986b0.m21137a().m21168a((InterstitialListener) null);
        C6986b0.m21137a().m21169a((LevelPlayInterstitialListener) null);
    }

    /* renamed from: f */
    public void m21669f(Activity activity, String str) {
        String str2 = "showRewardedVideo(" + str + ")";
        IronSourceLoggerManager ironSourceLoggerManager = this.f15888e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, str2, 1);
        try {
            if (this.f15856C) {
                this.f15888e.log(ironSourceTag, "Rewarded Video was initialized in demand only mode. Use showISDemandOnlyRewardedVideo instead", 3);
                C7163y0.m22792a().m22823a(ErrorBuilder.buildInitFailedError("Rewarded Video was initialized in demand only mode. Use showISDemandOnlyRewardedVideo instead", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            } else if (m21542K()) {
                m21590e(activity, str);
            } else {
                C7163y0.m22792a().m22823a(ErrorBuilder.buildInitFailedError("showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            }
        } catch (Exception e2) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, str2, e2);
            C7163y0.m22792a().m22823a(new IronSourceError(510, e2.getMessage()), (AdInfo) null);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c.b
    /* renamed from: f */
    public synchronized boolean mo21270f(String str) {
        boolean z;
        C7011k c7011k = this.f15891f0;
        if (c7011k != null) {
            z = c7011k.mo21305b(str);
        }
        return z;
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7112g
    /* renamed from: g */
    public InterstitialPlacement mo21670g(String str) {
        try {
            InterstitialPlacement m21601n = m21601n(str);
            if (m21601n == null) {
                try {
                    this.f15888e.log(IronSourceLogger.IronSourceTag.API, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 2);
                    m21601n = m21597l();
                } catch (Exception unused) {
                    return m21601n;
                }
            }
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "getPlacementInfo(placement: " + str + "):" + m21601n, 1);
            return m21601n;
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7115j
    public void getOfferwallCredits() {
        this.f15888e.log(IronSourceLogger.IronSourceTag.API, "getOfferwallCredits()", 1);
        try {
            this.f15886d.getOfferwallCredits();
        } catch (Throwable th) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, "getOfferwallCredits()", th);
        }
    }

    /* renamed from: h */
    public String m21671h() {
        String str;
        if (this.f15862I) {
            C7095n0 m22139c = C7095n0.m22139c();
            int i2 = b.f15924b[m22139c.m22157a().ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    str = "";
                } else if (!m22139c.m22166d()) {
                    str = "init() not finished yet";
                }
            }
            str = "init() had failed";
        } else {
            str = "init() must be called first";
        }
        return (m21539G() || !str.isEmpty()) ? str : "No Native Ad configurations found";
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7112g
    /* renamed from: h */
    public void mo21672h(String str) {
        try {
            String str2 = this.f15880a + ":setMediationType(mediationType:" + str + ")";
            IronSourceLoggerManager ironSourceLoggerManager = this.f15888e;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            ironSourceLoggerManager.log(ironSourceTag, str2, 1);
            if (m21574a(str, 1, 64) && m21608w(str)) {
                this.f15910p = str;
                this.f15899j0.m21706d(str);
            } else {
                this.f15888e.log(ironSourceTag, " mediationType value is invalid - should be alphanumeric and 1-64 chars in length", 1);
            }
        } catch (Exception e2) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, this.f15880a + ":setMediationType(mediationType:" + str + ")", e2);
        }
    }

    /* renamed from: i */
    public C6963h m21673i() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> m21559a = m21559a(this.f15898j.m22713h().m22073c());
        if (m21559a.size() > 0) {
            return new C6963h(m21559a, this.f15898j.m22708b().getNativeAdConfigurations(), IronSourceUtils.getUserIdForNetworks(), C7049h0.m21734b(), this.f15921z, this.f15898j.m22715k());
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        m21569a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
        m21560a(IronSourceConstants.TROUBLESHOOTING_NT_INIT_FAILED, mediationAdditionalData);
        return null;
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7112g
    /* renamed from: i */
    public Placement mo21674i(String str) {
        try {
            Placement m21604r = m21604r(str);
            if (m21604r == null) {
                try {
                    this.f15888e.log(IronSourceLogger.IronSourceTag.API, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 2);
                    m21604r = m21599m();
                } catch (Exception unused) {
                    return m21604r;
                }
            }
            this.f15888e.log(IronSourceLogger.IronSourceTag.API, "getPlacementInfo(placement: " + str + "):" + m21604r, 1);
            return m21604r;
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7115j
    public boolean isOfferwallAvailable() {
        try {
            C7101q0 c7101q0 = this.f15886d;
            if (c7101q0 != null) {
                return c7101q0.isOfferwallAvailable();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: j */
    Boolean m21675j() {
        return this.f15866M;
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7115j
    /* renamed from: j */
    public void mo21676j(String str) {
        String str2 = "showOfferwall(" + str + ")";
        IronSourceLoggerManager ironSourceLoggerManager = this.f15888e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, str2, 1);
        try {
            if (!m21541I()) {
                this.f15890f.onOfferwallShowFailed(ErrorBuilder.buildInitFailedError("showOfferwall can't be called before the Offerwall ad unit initialization completed successfully", IronSourceConstants.OFFERWALL_AD_UNIT));
                return;
            }
            C7086q m22054a = this.f15898j.m22708b().getOfferwallConfigurations().m22054a(str);
            if (m22054a == null) {
                this.f15888e.log(ironSourceTag, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 3);
                m22054a = this.f15898j.m22708b().getOfferwallConfigurations().m22053a();
                if (m22054a == null) {
                    this.f15888e.log(ironSourceTag, "Default placement was not found, please make sure you are using the right placements.", 3);
                    return;
                }
            }
            this.f15886d.mo21676j(m22054a.getPlacementName());
        } catch (Exception e2) {
            this.f15888e.logException(IronSourceLogger.IronSourceTag.API, str2, e2);
            this.f15890f.onOfferwallShowFailed(ErrorBuilder.buildInitFailedError("showOfferwall can't be called before the Offerwall ad unit initialization completed successfully", IronSourceConstants.OFFERWALL_AD_UNIT));
        }
    }

    /* renamed from: k */
    public C7152n m21677k() {
        return this.f15898j;
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7003c.c
    /* renamed from: k */
    public synchronized boolean mo21275k(String str) {
        boolean z;
        C7016p c7016p = this.f15893g0;
        if (c7016p != null) {
            z = c7016p.mo21336a(str);
        }
        return z;
    }

    /* renamed from: n */
    public String m21678n() {
        return this.f15906n;
    }

    /* renamed from: o */
    public C7084o m21679o(String str) {
        C7084o m22028a;
        C7083n nativeAdConfigurations = this.f15898j.m22708b().getNativeAdConfigurations();
        if (nativeAdConfigurations == null) {
            return null;
        }
        return (TextUtils.isEmpty(str) || (m22028a = nativeAdConfigurations.m22028a(str)) == null) ? nativeAdConfigurations.m22044e() : m22028a;
    }

    /* renamed from: p */
    synchronized AbstractAdapter m21680p(String str) {
        try {
            AbstractAdapter abstractAdapter = this.f15884c;
            if (abstractAdapter != null && abstractAdapter.getProviderName().equals(str)) {
                return this.f15884c;
            }
        } catch (Exception e2) {
            this.f15888e.log(IronSourceLogger.IronSourceTag.INTERNAL, "getOfferwallAdapter exception: " + e2, 1);
        }
        return null;
    }

    /* renamed from: p */
    public String m21681p() {
        return this.f15900k;
    }

    /* renamed from: q */
    public String m21682q() {
        return this.f15902l;
    }

    /* renamed from: r */
    public String m21683r() {
        return this.f15910p;
    }

    /* renamed from: s */
    public Map<String, String> m21684s() {
        return this.f15908o;
    }

    /* renamed from: s */
    boolean m21685s(String str) {
        if (!m21610x()) {
            return false;
        }
        C7078i c7078i = null;
        try {
            c7078i = this.f15898j.m22708b().getBannerConfigurations().m21942a(str);
            if (c7078i == null && (c7078i = this.f15898j.m22708b().getBannerConfigurations().m21952j()) == null) {
                this.f15888e.log(IronSourceLogger.IronSourceTag.API, "Banner default placement was not found", 3);
                return false;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (c7078i == null) {
            return false;
        }
        return C7151m.m22681d(ContextProvider.getInstance().getApplicationContext(), c7078i.getPlacementName());
    }

    /* renamed from: t */
    public String m21686t() {
        return this.f15915t;
    }

    /* renamed from: t */
    boolean m21687t(String str) {
        if (this.f15857D) {
            return false;
        }
        boolean z = m21600m(str) != C7151m.b.NOT_CAPPED;
        if (z) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(this.f15857D, true, 1);
            try {
                mediationAdditionalData.put("placement", str);
                mediationAdditionalData.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
            } catch (Exception unused) {
            }
            C7034e.m21481i().mo20696a(new C6924b(IronSourceConstants.IS_CHECK_CAPPED_TRUE, mediationAdditionalData));
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        if (r0 != 3) goto L10;
     */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean m21688u(java.lang.String r4) {
        /*
            r3 = this;
            com.ironsource.mediationsdk.utils.m$b r0 = r3.m21603q(r4)
            if (r0 == 0) goto L17
            int[] r1 = com.ironsource.mediationsdk.C7044g0.b.f15925c
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L18
            r2 = 2
            if (r0 == r2) goto L18
            r2 = 3
            if (r0 == r2) goto L18
        L17:
            r1 = 0
        L18:
            r3.m21570a(r1, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C7044g0.m21688u(java.lang.String):boolean");
    }

    /* renamed from: v */
    void m21689v(String str) {
        IronLog.API.verbose("userId = " + str);
        this.f15902l = str;
        C7038i.m21482i().mo20696a(new C6924b(52, IronSourceUtils.getJsonForUserId(false)));
        AdQualityBridge adQualityBridge = this.f15905m0;
        if (adQualityBridge != null) {
            adQualityBridge.changeUserId(str);
        }
    }
}
