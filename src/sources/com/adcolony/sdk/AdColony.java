package com.adcolony.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Base64;
import com.adcolony.adcolonysdk.BuildConfig;
import com.adcolony.sdk.C0666e0;
import com.adcolony.sdk.C0688o;
import com.adcolony.sdk.C0711z0;
import com.amazon.device.ads.DtbConstants;
import com.amazon.device.ads.DtbDeviceData;
import com.applovin.sdk.AppLovinEventParameters;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import com.ironsource.environment.C6905n;
import com.ironsource.environment.globaldata.C6894a;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;

/* loaded from: classes.dex */
public class AdColony {

    /* renamed from: a */
    private static ExecutorService f78a = C0711z0.m1088h();

    /* renamed from: com.adcolony.sdk.AdColony$a */
    class RunnableC0632a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C0680k f79a;

        /* renamed from: b */
        final /* synthetic */ C0699t0 f80b;

        /* renamed from: c */
        final /* synthetic */ AdColonySignalsListener f81c;

        /* renamed from: com.adcolony.sdk.AdColony$a$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f82a;

            a(String str) {
                this.f82a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f82a.isEmpty()) {
                    RunnableC0632a.this.f81c.onFailure();
                } else {
                    RunnableC0632a.this.f81c.onSuccess(this.f82a);
                }
            }
        }

        RunnableC0632a(C0680k c0680k, C0699t0 c0699t0, AdColonySignalsListener adColonySignalsListener) {
            this.f79a = c0680k;
            this.f80b = c0699t0;
            this.f81c = adColonySignalsListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0680k c0680k = this.f79a;
            C0711z0.m1071b(new a(AdColony.m62b(c0680k, this.f80b, c0680k.m674y())));
        }
    }

    /* renamed from: com.adcolony.sdk.AdColony$b */
    class RunnableC0633b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdColonyAdViewListener f84a;

        /* renamed from: b */
        final /* synthetic */ String f85b;

        RunnableC0633b(AdColonyAdViewListener adColonyAdViewListener, String str) {
            this.f84a = adColonyAdViewListener;
            this.f85b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f84a.onRequestNotFilled(AdColony.m50a(this.f85b));
        }
    }

    /* renamed from: com.adcolony.sdk.AdColony$c */
    class CallableC0634c implements Callable<C0670f1> {

        /* renamed from: a */
        final /* synthetic */ long f86a;

        CallableC0634c(long j2) {
            this.f86a = j2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0670f1 call() {
            return AdColony.m61b(this.f86a);
        }
    }

    /* renamed from: com.adcolony.sdk.AdColony$d */
    class RunnableC0635d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ double f87a;

        /* renamed from: b */
        final /* synthetic */ String f88b;

        /* renamed from: c */
        final /* synthetic */ String f89c;

        /* renamed from: d */
        final /* synthetic */ String f90d;

        RunnableC0635d(double d2, String str, String str2, String str3) {
            this.f87a = d2;
            this.f88b = str;
            this.f89c = str2;
            this.f90d = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColony.m63b();
            C0670f1 m323b = C0660c0.m323b();
            double d2 = this.f87a;
            if (d2 >= 0.0d) {
                C0660c0.m317a(m323b, "price", d2);
            }
            String str = this.f88b;
            if (str != null && str.length() <= 3) {
                C0660c0.m320a(m323b, "currency_code", this.f88b);
            }
            C0660c0.m320a(m323b, "product_id", this.f89c);
            C0660c0.m320a(m323b, AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, this.f90d);
            new C0675h0("AdColony.on_iap_report", 1, m323b).m541c();
        }
    }

    /* renamed from: com.adcolony.sdk.AdColony$e */
    class C0636e implements C0711z0.b {

        /* renamed from: a */
        private boolean f91a;

        /* renamed from: b */
        final /* synthetic */ AdColonyAdViewListener f92b;

        /* renamed from: c */
        final /* synthetic */ String f93c;

        /* renamed from: d */
        final /* synthetic */ C0711z0.c f94d;

        C0636e(AdColonyAdViewListener adColonyAdViewListener, String str, C0711z0.c cVar) {
            this.f92b = adColonyAdViewListener;
            this.f93c = str;
            this.f94d = cVar;
        }

        @Override // com.adcolony.sdk.C0711z0.b
        /* renamed from: a */
        public boolean mo70a() {
            return this.f91a;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                if (this.f91a) {
                    return;
                }
                this.f91a = true;
                AdColony.m57a(this.f92b, this.f93c);
                if (this.f94d.m1090a()) {
                    new C0666e0.a().m427a("RequestNotFilled called due to a native timeout. ").m427a("Timeout set to: " + this.f94d.m1091b() + " ms. ").m427a("Execution took: " + (System.currentTimeMillis() - this.f94d.m1092c()) + " ms. ").m427a("AdView request not yet started.").m428a(C0666e0.f464i);
                }
            }
        }
    }

    /* renamed from: com.adcolony.sdk.AdColony$f */
    class RunnableC0637f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C0711z0.b f95a;

        /* renamed from: b */
        final /* synthetic */ String f96b;

        /* renamed from: c */
        final /* synthetic */ AdColonyAdViewListener f97c;

        /* renamed from: d */
        final /* synthetic */ AdColonyAdSize f98d;

        /* renamed from: e */
        final /* synthetic */ AdColonyAdOptions f99e;

        /* renamed from: f */
        final /* synthetic */ C0711z0.c f100f;

        RunnableC0637f(C0711z0.b bVar, String str, AdColonyAdViewListener adColonyAdViewListener, AdColonyAdSize adColonyAdSize, AdColonyAdOptions adColonyAdOptions, C0711z0.c cVar) {
            this.f95a = bVar;
            this.f96b = str;
            this.f97c = adColonyAdViewListener;
            this.f98d = adColonyAdSize;
            this.f99e = adColonyAdOptions;
            this.f100f = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0680k m159b = C0653a.m159b();
            if (m159b.m625E() || m159b.m626F()) {
                AdColony.m67f();
                C0711z0.m1054a(this.f95a);
            } else {
                if (!AdColony.m63b() && C0653a.m161c()) {
                    C0711z0.m1054a(this.f95a);
                    return;
                }
                C0711z0.m1075c(this.f95a);
                if (this.f95a.mo70a()) {
                    return;
                }
                m159b.m647c().m401a(this.f96b, this.f97c, this.f98d, this.f99e, this.f100f.m1093d());
            }
        }
    }

    /* renamed from: com.adcolony.sdk.AdColony$g */
    class RunnableC0638g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdColonyAppOptions f101a;

        RunnableC0638g(AdColonyAppOptions adColonyAppOptions) {
            this.f101a = adColonyAppOptions;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColony.m63b();
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m319a(m323b, "options", this.f101a.m91b());
            new C0675h0("Options.set_options", 1, m323b).m541c();
        }
    }

    /* renamed from: com.adcolony.sdk.AdColony$h */
    class C0639h implements C0711z0.b {

        /* renamed from: a */
        private boolean f102a;

        /* renamed from: b */
        final /* synthetic */ AdColonyInterstitialListener f103b;

        /* renamed from: c */
        final /* synthetic */ String f104c;

        /* renamed from: d */
        final /* synthetic */ C0711z0.c f105d;

        C0639h(AdColonyInterstitialListener adColonyInterstitialListener, String str, C0711z0.c cVar) {
            this.f103b = adColonyInterstitialListener;
            this.f104c = str;
            this.f105d = cVar;
        }

        @Override // com.adcolony.sdk.C0711z0.b
        /* renamed from: a */
        public boolean mo70a() {
            return this.f102a;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                if (this.f102a) {
                    return;
                }
                this.f102a = true;
                AdColony.m58a(this.f103b, this.f104c);
                if (this.f105d.m1090a()) {
                    new C0666e0.a().m427a("RequestNotFilled called due to a native timeout. ").m427a("Timeout set to: " + this.f105d.m1091b() + " ms. ").m427a("Execution took: " + (System.currentTimeMillis() - this.f105d.m1092c()) + " ms. ").m427a("Interstitial request not yet started.").m428a(C0666e0.f464i);
                }
            }
        }
    }

    /* renamed from: com.adcolony.sdk.AdColony$i */
    class RunnableC0640i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C0711z0.b f106a;

        /* renamed from: b */
        final /* synthetic */ String f107b;

        /* renamed from: c */
        final /* synthetic */ AdColonyInterstitialListener f108c;

        /* renamed from: d */
        final /* synthetic */ AdColonyAdOptions f109d;

        /* renamed from: e */
        final /* synthetic */ C0711z0.c f110e;

        RunnableC0640i(C0711z0.b bVar, String str, AdColonyInterstitialListener adColonyInterstitialListener, AdColonyAdOptions adColonyAdOptions, C0711z0.c cVar) {
            this.f106a = bVar;
            this.f107b = str;
            this.f108c = adColonyInterstitialListener;
            this.f109d = adColonyAdOptions;
            this.f110e = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0680k m159b = C0653a.m159b();
            if (m159b.m625E() || m159b.m626F()) {
                AdColony.m67f();
                C0711z0.m1054a(this.f106a);
                return;
            }
            if (!AdColony.m63b() && C0653a.m161c()) {
                C0711z0.m1054a(this.f106a);
                return;
            }
            AdColonyZone adColonyZone = m159b.m623C().get(this.f107b);
            if (adColonyZone == null) {
                adColonyZone = new AdColonyZone(this.f107b);
            }
            if (adColonyZone.getZoneType() == 2 || adColonyZone.getZoneType() == 1) {
                C0711z0.m1054a(this.f106a);
                return;
            }
            C0711z0.m1075c(this.f106a);
            if (this.f106a.mo70a()) {
                return;
            }
            m159b.m647c().m402a(this.f107b, this.f108c, this.f109d, this.f110e.m1093d());
        }
    }

    /* renamed from: com.adcolony.sdk.AdColony$j */
    class RunnableC0641j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdColonyInterstitialListener f111a;

        /* renamed from: b */
        final /* synthetic */ String f112b;

        RunnableC0641j(AdColonyInterstitialListener adColonyInterstitialListener, String str) {
            this.f111a = adColonyInterstitialListener;
            this.f112b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f111a.onRequestNotFilled(AdColony.m50a(this.f112b));
        }
    }

    public static boolean addCustomMessageListener(AdColonyCustomMessageListener adColonyCustomMessageListener, String str) {
        if (!C0653a.m163e()) {
            new C0666e0.a().m427a("Ignoring call to AdColony.addCustomMessageListener as AdColony ").m427a("has not yet been configured.").m428a(C0666e0.f461f);
            return false;
        }
        if (C0711z0.m1082e(str)) {
            C0653a.m159b().m662m().put(str, adColonyCustomMessageListener);
            return true;
        }
        new C0666e0.a().m427a("Ignoring call to AdColony.addCustomMessageListener.").m428a(C0666e0.f461f);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m62b(C0680k c0680k, C0699t0 c0699t0, long j2) {
        C0692q m663n = c0680k.m663n();
        ArrayList arrayList = new ArrayList(Arrays.asList(C0711z0.m1073c(c0680k.m670u().m91b()), C0711z0.m1046a(m663n.m831d())));
        if (j2 > 0) {
            C0693q0 c0693q0 = new C0693q0();
            if (m663n.m811N()) {
                arrayList.add(m663n.m821b());
            } else {
                c0693q0.m858a(m663n.m815a(j2));
            }
            if (m663n.m812O()) {
                arrayList.add(m663n.m827c());
            } else {
                c0693q0.m858a(m663n.m822b(j2));
            }
            if (c0680k.m627G()) {
                c0693q0.m858a(new CallableC0634c(j2));
            } else {
                arrayList.add(m65d());
            }
            if (!c0693q0.m859b()) {
                arrayList.addAll(c0693q0.m856a());
            }
        } else {
            arrayList.add(m663n.m821b());
            arrayList.add(m663n.m827c());
            arrayList.add(m65d());
        }
        arrayList.add(c0680k.m652e());
        C0670f1 m314a = C0660c0.m314a((C0670f1[]) arrayList.toArray(new C0670f1[0]));
        c0699t0.m906c();
        C0660c0.m327b(m314a, "signals_count", c0699t0.m904b());
        C0660c0.m329b(m314a, "device_audio", m66e());
        m314a.m481e();
        byte[] bytes = m314a.toString().getBytes(C0674h.f508a);
        return c0680k.m628H() ? m54a(bytes) : Base64.encodeToString(bytes, 0);
    }

    /* renamed from: c */
    static void m64c() {
        if (f78a.isShutdown()) {
            f78a = Executors.newSingleThreadExecutor();
        }
    }

    public static boolean clearCustomMessageListeners() {
        if (C0653a.m163e()) {
            C0653a.m159b().m662m().clear();
            return true;
        }
        new C0666e0.a().m427a("Ignoring call to AdColony.clearCustomMessageListeners as AdColony").m427a(" has not yet been configured.").m428a(C0666e0.f461f);
        return false;
    }

    public static void collectSignals(AdColonySignalsListener adColonySignalsListener) {
        if (!C0653a.m163e()) {
            new C0666e0.a().m427a("Ignoring call to AdColony.collectSignals() as AdColony has not yet been configured.").m428a(C0666e0.f461f);
            adColonySignalsListener.onFailure();
        } else {
            C0680k m159b = C0653a.m159b();
            if (m60a(new RunnableC0632a(m159b, m159b.m673x(), adColonySignalsListener))) {
                return;
            }
            adColonySignalsListener.onFailure();
        }
    }

    @Deprecated
    public static boolean configure(Activity activity, String str, String... strArr) {
        return m59a(activity, (AdColonyAppOptions) null, str);
    }

    /* renamed from: d */
    private static C0670f1 m65d() {
        return m61b(-1L);
    }

    public static boolean disable() {
        if (!C0653a.m163e()) {
            return false;
        }
        Context m152a = C0653a.m152a();
        if (m152a != null && (m152a instanceof ActivityC0656b)) {
            ((Activity) m152a).finish();
        }
        C0680k m159b = C0653a.m159b();
        m159b.m647c().m405b();
        m159b.m633R();
        m159b.m634T();
        m159b.m646b(true);
        return true;
    }

    /* renamed from: e */
    private static boolean m66e() {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return false;
        }
        return C0711z0.m1070b(C0711z0.m1044a(m152a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static void m67f() {
        new C0666e0.a().m427a("The AdColony API is not available while AdColony is disabled.").m428a(C0666e0.f463h);
    }

    /* renamed from: g */
    static void m68g() {
        f78a.shutdown();
    }

    public static AdColonyAppOptions getAppOptions() {
        if (C0653a.m163e()) {
            return C0653a.m159b().m670u();
        }
        return null;
    }

    public static AdColonyCustomMessageListener getCustomMessageListener(String str) {
        if (C0653a.m163e()) {
            return C0653a.m159b().m662m().get(str);
        }
        return null;
    }

    public static AdColonyRewardListener getRewardListener() {
        if (C0653a.m163e()) {
            return C0653a.m159b().m672w();
        }
        return null;
    }

    public static String getSDKVersion() {
        return !C0653a.m163e() ? "" : C0653a.m159b().m663n().m806I();
    }

    public static AdColonyZone getZone(String str) {
        if (!C0653a.m163e()) {
            new C0666e0.a().m427a("Ignoring call to AdColony.getZone() as AdColony has not yet been ").m427a("configured.").m428a(C0666e0.f461f);
            return null;
        }
        HashMap<String, AdColonyZone> m623C = C0653a.m159b().m623C();
        if (m623C.containsKey(str)) {
            return m623C.get(str);
        }
        AdColonyZone adColonyZone = new AdColonyZone(str);
        C0653a.m159b().m623C().put(str, adColonyZone);
        return adColonyZone;
    }

    public static boolean notifyIAPComplete(String str, String str2) {
        return notifyIAPComplete(str, str2, null, 0.0d);
    }

    public static boolean removeCustomMessageListener(String str) {
        if (C0653a.m163e()) {
            C0653a.m159b().m662m().remove(str);
            return true;
        }
        new C0666e0.a().m427a("Ignoring call to AdColony.removeCustomMessageListener as AdColony").m427a(" has not yet been configured.").m428a(C0666e0.f461f);
        return false;
    }

    public static boolean removeRewardListener() {
        if (C0653a.m163e()) {
            C0653a.m159b().m641a((AdColonyRewardListener) null);
            return true;
        }
        new C0666e0.a().m427a("Ignoring call to AdColony.removeRewardListener() as AdColony has ").m427a("not yet been configured.").m428a(C0666e0.f461f);
        return false;
    }

    public static boolean requestAdView(String str, AdColonyAdViewListener adColonyAdViewListener, AdColonyAdSize adColonyAdSize) {
        return requestAdView(str, adColonyAdViewListener, adColonyAdSize, null);
    }

    public static boolean requestInterstitial(String str, AdColonyInterstitialListener adColonyInterstitialListener) {
        return requestInterstitial(str, adColonyInterstitialListener, null);
    }

    public static boolean setAppOptions(AdColonyAppOptions adColonyAppOptions) {
        if (!C0653a.m163e()) {
            new C0666e0.a().m427a("Ignoring call to AdColony.setAppOptions() as AdColony has not yet").m427a(" been configured.").m428a(C0666e0.f461f);
            return false;
        }
        if (adColonyAppOptions == null) {
            adColonyAppOptions = new AdColonyAppOptions();
        }
        C0653a.m156a(adColonyAppOptions);
        if (C0653a.m162d()) {
            C0680k m159b = C0653a.m159b();
            if (m159b.m624D()) {
                adColonyAppOptions.m89a(m159b.m670u().m90a());
            }
        }
        C0653a.m159b().m645b(adColonyAppOptions);
        Context m152a = C0653a.m152a();
        if (m152a != null) {
            adColonyAppOptions.m92b(m152a);
        }
        return m60a(new RunnableC0638g(adColonyAppOptions));
    }

    public static boolean setRewardListener(AdColonyRewardListener adColonyRewardListener) {
        if (C0653a.m163e()) {
            C0653a.m159b().m641a(adColonyRewardListener);
            return true;
        }
        new C0666e0.a().m427a("Ignoring call to AdColony.setRewardListener() as AdColony has not").m427a(" yet been configured.").m428a(C0666e0.f461f);
        return false;
    }

    @Deprecated
    public static boolean configure(Activity activity, AdColonyAppOptions adColonyAppOptions, String str, String... strArr) {
        return m59a(activity, adColonyAppOptions, str);
    }

    public static boolean notifyIAPComplete(String str, String str2, String str3, double d2) {
        if (!C0653a.m163e()) {
            new C0666e0.a().m427a("Ignoring call to notifyIAPComplete as AdColony has not yet been ").m427a("configured.").m428a(C0666e0.f461f);
            return false;
        }
        if (!C0711z0.m1082e(str) || !C0711z0.m1082e(str2)) {
            new C0666e0.a().m427a("Ignoring call to notifyIAPComplete as one of the passed Strings ").m427a("is greater than ").m425a(128).m427a(" characters.").m428a(C0666e0.f461f);
            return false;
        }
        if (str3 != null && str3.length() > 3) {
            new C0666e0.a().m427a("You are trying to report an IAP event with a currency String ").m427a("containing more than 3 characters.").m428a(C0666e0.f461f);
        }
        if (m60a(new RunnableC0635d(d2, str3, str, str2))) {
            return true;
        }
        new C0666e0.a().m427a("Executing AdColony.notifyIAPComplete failed").m428a(C0666e0.f464i);
        return false;
    }

    public static boolean requestAdView(String str, AdColonyAdViewListener adColonyAdViewListener, AdColonyAdSize adColonyAdSize, AdColonyAdOptions adColonyAdOptions) {
        if (adColonyAdViewListener == null) {
            new C0666e0.a().m427a("AdColonyAdViewListener is set to null. ").m427a("It is required to be non null.").m428a(C0666e0.f461f);
        }
        if (!C0653a.m163e()) {
            new C0666e0.a().m427a("Ignoring call to requestAdView as AdColony has not yet been").m427a(" configured.").m428a(C0666e0.f461f);
            m57a(adColonyAdViewListener, str);
            return false;
        }
        if (adColonyAdSize.getHeight() <= 0 || adColonyAdSize.getWidth() <= 0) {
            new C0666e0.a().m427a("Ignoring call to requestAdView as you've provided an AdColonyAdSize").m427a(" object with an invalid width or height.").m428a(C0666e0.f461f);
            m57a(adColonyAdViewListener, str);
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString(AdColonyAdapterUtils.KEY_ZONE_ID, str);
        if (C0695r0.m870a(1, bundle)) {
            m57a(adColonyAdViewListener, str);
            return false;
        }
        C0711z0.c cVar = new C0711z0.c(C0653a.m159b().m649d());
        C0636e c0636e = new C0636e(adColonyAdViewListener, str, cVar);
        C0711z0.m1056a(c0636e, cVar.m1093d());
        if (m60a(new RunnableC0637f(c0636e, str, adColonyAdViewListener, adColonyAdSize, adColonyAdOptions, cVar))) {
            return true;
        }
        C0711z0.m1054a((C0711z0.b) c0636e);
        return false;
    }

    public static boolean requestInterstitial(String str, AdColonyInterstitialListener adColonyInterstitialListener, AdColonyAdOptions adColonyAdOptions) {
        if (adColonyInterstitialListener == null) {
            new C0666e0.a().m427a("AdColonyInterstitialListener is set to null. ").m427a("It is required to be non null.").m428a(C0666e0.f461f);
        }
        if (!C0653a.m163e()) {
            new C0666e0.a().m427a("Ignoring call to AdColony.requestInterstitial as AdColony has not").m427a(" yet been configured.").m428a(C0666e0.f461f);
            m58a(adColonyInterstitialListener, str);
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString(AdColonyAdapterUtils.KEY_ZONE_ID, str);
        if (C0695r0.m870a(1, bundle)) {
            m58a(adColonyInterstitialListener, str);
            return false;
        }
        C0711z0.c cVar = new C0711z0.c(C0653a.m159b().m649d());
        C0639h c0639h = new C0639h(adColonyInterstitialListener, str, cVar);
        C0711z0.m1056a(c0639h, cVar.m1093d());
        if (m60a(new RunnableC0640i(c0639h, str, adColonyInterstitialListener, adColonyAdOptions, cVar))) {
            return true;
        }
        C0711z0.m1054a((C0711z0.b) c0639h);
        return false;
    }

    @Deprecated
    public static boolean configure(Application application, String str, String... strArr) {
        return configure(application, (AdColonyAppOptions) null, str);
    }

    /* renamed from: a */
    static boolean m60a(Runnable runnable) {
        return C0711z0.m1059a(f78a, runnable);
    }

    @Deprecated
    public static boolean configure(Application application, AdColonyAppOptions adColonyAppOptions, String str, String... strArr) {
        return m59a(application, adColonyAppOptions, str);
    }

    /* renamed from: a */
    private static String m52a(C0680k c0680k, C0699t0 c0699t0) {
        return m62b(c0680k, c0699t0, -1L);
    }

    public static boolean configure(Activity activity, String str) {
        return m59a(activity, (AdColonyAppOptions) null, str);
    }

    /* renamed from: a */
    static String m54a(byte[] bArr) {
        C0671g c0671g = new C0671g(BuildConfig.COLLECT_SIGNALS_DICT_ID, "", BuildConfig.COLLECT_SIGNALS_DICT, "");
        try {
            byte[] m502a = c0671g.m502a(bArr);
            C0670f1 m323b = C0660c0.m323b();
            m323b.m463a("a", c0671g.m503b());
            m323b.m463a("b", Base64.encodeToString(m502a, 0));
            return m323b.toString();
        } catch (UnsupportedEncodingException | JSONException unused) {
            return Base64.encodeToString(bArr, 0);
        }
    }

    public static boolean configure(Activity activity, AdColonyAppOptions adColonyAppOptions, String str) {
        return m59a(activity, adColonyAppOptions, str);
    }

    public static boolean configure(Application application, String str) {
        return configure(application, (AdColonyAppOptions) null, str);
    }

    public static boolean configure(Application application, AdColonyAppOptions adColonyAppOptions, String str) {
        return m59a(application, adColonyAppOptions, str);
    }

    /* renamed from: a */
    private static boolean m59a(Context context, AdColonyAppOptions adColonyAppOptions, String str) {
        if (C0695r0.m870a(0, null)) {
            new C0666e0.a().m427a("Cannot configure AdColony; configuration mechanism requires 5 ").m427a("seconds between attempts.").m428a(C0666e0.f461f);
            return false;
        }
        if (context == null) {
            context = C0653a.m152a();
        }
        if (context == null) {
            new C0666e0.a().m427a("Ignoring call to AdColony.configure() as the provided Activity or ").m427a("Application context is null and we do not currently hold a ").m427a("reference to either for our use.").m428a(C0666e0.f461f);
            return false;
        }
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        if (adColonyAppOptions == null) {
            adColonyAppOptions = new AdColonyAppOptions();
        }
        if (C0653a.m162d() && !C0660c0.m326b(C0653a.m159b().m670u().m91b(), "reconfigurable") && !C0653a.m159b().m670u().m90a().equals(str)) {
            new C0666e0.a().m427a("Ignoring call to AdColony.configure() as the app id does not ").m427a("match what was used during the initial configuration.").m428a(C0666e0.f461f);
            return false;
        }
        if (str.equals("")) {
            new C0666e0.a().m427a("AdColony.configure() called with an empty app id String.").m428a(C0666e0.f463h);
            return false;
        }
        C0653a.f208c = true;
        adColonyAppOptions.m89a(str);
        C0653a.m155a(context, adColonyAppOptions, false);
        String str2 = C0653a.m159b().m675z().m962f() + "/adc3/AppInfo";
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "appId", str);
        C0660c0.m339j(m323b, str2);
        return true;
    }

    @Deprecated
    public static String collectSignals() {
        if (!C0653a.m163e()) {
            new C0666e0.a().m427a("Ignoring call to AdColony.collectSignals() as AdColony has not yet been configured.").m428a(C0666e0.f461f);
            return "";
        }
        C0680k m159b = C0653a.m159b();
        return m52a(m159b, m159b.m673x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static C0670f1 m61b(long j2) {
        C0688o.b m775b;
        C0670f1 m323b = C0660c0.m323b();
        if (j2 > 0) {
            m775b = C0689o0.m767c().m768a(j2);
        } else {
            m775b = C0689o0.m767c().m775b();
        }
        if (m775b != null) {
            C0660c0.m319a(m323b, "odt_payload", m775b.m746b());
        }
        return m323b;
    }

    /* renamed from: b */
    static boolean m63b() {
        C0680k m159b = C0653a.m159b();
        m159b.m636a(MBInterstitialActivity.WEB_LOAD_TIME);
        return m159b.m629I();
    }

    /* renamed from: a */
    static AdColonyZone m50a(String str) {
        AdColonyZone adColonyZone;
        if (C0653a.m161c()) {
            adColonyZone = C0653a.m159b().m623C().get(str);
        } else {
            adColonyZone = C0653a.m162d() ? C0653a.m159b().m623C().get(str) : null;
        }
        if (adColonyZone != null) {
            return adColonyZone;
        }
        AdColonyZone adColonyZone2 = new AdColonyZone(str);
        adColonyZone2.m151c(6);
        return adColonyZone2;
    }

    /* renamed from: a */
    static void m58a(AdColonyInterstitialListener adColonyInterstitialListener, String str) {
        if (adColonyInterstitialListener != null) {
            C0711z0.m1071b(new RunnableC0641j(adColonyInterstitialListener, str));
        }
    }

    /* renamed from: a */
    static void m57a(AdColonyAdViewListener adColonyAdViewListener, String str) {
        if (adColonyAdViewListener != null) {
            C0711z0.m1071b(new RunnableC0633b(adColonyAdViewListener, str));
        }
    }

    /* renamed from: a */
    static void m56a(Context context, AdColonyAppOptions adColonyAppOptions) {
        C0680k m159b = C0653a.m159b();
        C0692q m663n = m159b.m663n();
        if (adColonyAppOptions == null || context == null) {
            return;
        }
        String m1079d = C0711z0.m1079d(context);
        String m1074c = C0711z0.m1074c();
        int m1077d = C0711z0.m1077d();
        String m840m = m663n.m840m();
        String m697e = m159b.m668s().m697e();
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(C6905n.f14840j0, "unknown");
        hashMap.put("countryLocale", Locale.getDefault().getDisplayLanguage() + " (" + Locale.getDefault().getDisplayCountry() + ")");
        hashMap.put("countryLocaleShort", C0653a.m159b().m663n().m843p());
        hashMap.put("manufacturer", C0653a.m159b().m663n().m800C());
        hashMap.put("model", C0653a.m159b().m663n().m803F());
        hashMap.put(DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY, C0653a.m159b().m663n().m805H());
        hashMap.put("carrierName", m840m);
        hashMap.put("networkType", m697e);
        hashMap.put("platform", DtbConstants.NATIVE_OS_NAME);
        hashMap.put("appName", m1079d);
        hashMap.put("appVersion", m1074c);
        hashMap.put("appBuildNumber", Integer.valueOf(m1077d));
        hashMap.put("appId", "" + adColonyAppOptions.m90a());
        hashMap.put("apiLevel", Integer.valueOf(Build.VERSION.SDK_INT));
        hashMap.put("sdkVersion", C0653a.m159b().m663n().m806I());
        hashMap.put("controllerVersion", "unknown");
        C0670f1 c0670f1 = new C0670f1(adColonyAppOptions.getMediationInfo());
        C0670f1 c0670f12 = new C0670f1(adColonyAppOptions.getPluginInfo());
        if (!C0660c0.m337h(c0670f1, "mediation_network").equals("")) {
            hashMap.put("mediationNetwork", C0660c0.m337h(c0670f1, "mediation_network"));
            hashMap.put("mediationNetworkVersion", C0660c0.m337h(c0670f1, "mediation_network_version"));
        }
        if (!C0660c0.m337h(c0670f12, C6894a.f14601B).equals("")) {
            hashMap.put(C6894a.f14601B, C0660c0.m337h(c0670f12, C6894a.f14601B));
            hashMap.put("pluginVersion", C0660c0.m337h(c0670f12, "plugin_version"));
        }
        m159b.m666q().m517a(hashMap);
    }
}
