package com.applovin.impl.sdk.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.applovin.impl.sdk.C1820x;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.sdk.utils.d */
/* loaded from: classes.dex */
public class C1795d {
    private static boolean aVj = true;
    private static final Object aVk = new Object();
    private static final Collection<CountDownLatch> aVl = new HashSet();
    private static boolean aVm = false;
    private static a aVn = null;

    /* renamed from: U */
    public static a m9629U(Context context) {
        return m9630V(context);
    }

    /* renamed from: V */
    private static a m9630V(Context context) {
        a aVar;
        HashSet hashSet;
        AbstractC1812u.m9878LE();
        Object obj = aVk;
        synchronized (obj) {
            if (aVm) {
                return aVn;
            }
            Collection<CountDownLatch> collection = aVl;
            boolean isEmpty = collection.isEmpty();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            collection.add(countDownLatch);
            if (isEmpty) {
                a m9631W = m9631W(context);
                synchronized (obj) {
                    aVm = true;
                    aVn = m9631W;
                    hashSet = new HashSet(collection);
                    collection.clear();
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((CountDownLatch) it.next()).countDown();
                }
            }
            try {
                if (!countDownLatch.await(60L, TimeUnit.SECONDS)) {
                    C1820x.m10024H("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }: collection timeout");
                }
            } catch (InterruptedException e2) {
                C1820x.m10027e("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", e2);
            }
            synchronized (aVk) {
                aVar = aVn;
            }
            return aVar;
        }
    }

    /* renamed from: W */
    private static a m9631W(Context context) {
        a collectGoogleAdvertisingInfo = collectGoogleAdvertisingInfo(context);
        if (collectGoogleAdvertisingInfo == null) {
            collectGoogleAdvertisingInfo = collectFireOSAdvertisingInfo(context);
        }
        return collectGoogleAdvertisingInfo == null ? new a() : collectGoogleAdvertisingInfo;
    }

    private static a collectGoogleAdvertisingInfo(Context context) {
        AbstractC1812u.m9878LE();
        if (m9628KP()) {
            try {
                a aVar = new a();
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                boolean isLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
                aVar.m9636bi(isLimitAdTrackingEnabled);
                aVar.m9635a(isLimitAdTrackingEnabled ? a.EnumC9425a.ON : a.EnumC9425a.OFF);
                aVar.m9637dx(advertisingIdInfo.getId());
                return aVar;
            } catch (Throwable th) {
                if (AppLovinSdkUtils.isFireOS(context)) {
                    return null;
                }
                C1820x.m10027e("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", th);
                return null;
            }
        }
        if (AppLovinSdkUtils.isFireOS(context)) {
            return null;
        }
        C1820x.m10024H("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }");
        return null;
    }

    /* renamed from: KP */
    public static boolean m9628KP() {
        return AbstractC1812u.m9959dE("com.google.android.gms.ads.identifier.AdvertisingIdClient");
    }

    private static a collectFireOSAdvertisingInfo(Context context) {
        if (aVj) {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                a aVar = new a();
                aVar.m9637dx(StringUtils.emptyIfNull(Settings.Secure.getString(contentResolver, "advertising_id")));
                boolean z = Settings.Secure.getInt(contentResolver, "limit_ad_tracking") != 0;
                aVar.m9636bi(z);
                aVar.m9635a(z ? a.EnumC9425a.ON : a.EnumC9425a.OFF);
                return aVar;
            } catch (Settings.SettingNotFoundException e2) {
                C1820x.m10027e("DataCollector", "Unable to determine if Fire OS limited ad tracking is turned on", e2);
            } catch (Throwable th) {
                C1820x.m10027e("DataCollector", "Unable to collect Fire OS IDFA", th);
            }
        }
        aVj = false;
        return null;
    }

    /* renamed from: com.applovin.impl.sdk.utils.d$a */
    public static class a {
        private boolean aVo;
        private String aVp = "";
        private EnumC9425a aVq = EnumC9425a.NOT_SET;

        /* renamed from: a */
        public void m9635a(EnumC9425a enumC9425a) {
            this.aVq = enumC9425a;
        }

        /* renamed from: bi */
        public void m9636bi(boolean z) {
            this.aVo = z;
        }

        protected boolean canEqual(Object obj) {
            return obj instanceof a;
        }

        /* renamed from: dx */
        public void m9637dx(String str) {
            this.aVp = str;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!aVar.canEqual(this) || m9632KQ() != aVar.m9632KQ()) {
                return false;
            }
            String m9633KR = m9633KR();
            String m9633KR2 = aVar.m9633KR();
            if (m9633KR != null ? !m9633KR.equals(m9633KR2) : m9633KR2 != null) {
                return false;
            }
            EnumC9425a m9634KS = m9634KS();
            EnumC9425a m9634KS2 = aVar.m9634KS();
            return m9634KS != null ? m9634KS.equals(m9634KS2) : m9634KS2 == null;
        }

        public int hashCode() {
            int i2 = m9632KQ() ? 79 : 97;
            String m9633KR = m9633KR();
            int hashCode = ((i2 + 59) * 59) + (m9633KR == null ? 43 : m9633KR.hashCode());
            EnumC9425a m9634KS = m9634KS();
            return (hashCode * 59) + (m9634KS != null ? m9634KS.hashCode() : 43);
        }

        public String toString() {
            return "AdvertisingInfoCollector.AdvertisingIdInformation(adTrackingLimited=" + m9632KQ() + ", advertisingId=" + m9633KR() + ", dntCode=" + m9634KS() + ")";
        }

        /* renamed from: com.applovin.impl.sdk.utils.d$a$a, reason: collision with other inner class name */
        public enum EnumC9425a {
            NOT_SET("dnt_not_set"),
            ON("dnt_on"),
            OFF("dnt_off");

            private final String aVu;

            EnumC9425a(String str) {
                this.aVu = str;
            }

            /* renamed from: KT */
            public String m9638KT() {
                return this.aVu;
            }
        }

        /* renamed from: KQ */
        public boolean m9632KQ() {
            return this.aVo;
        }

        /* renamed from: KR */
        public String m9633KR() {
            return this.aVp;
        }

        /* renamed from: KS */
        public EnumC9425a m9634KS() {
            return this.aVq;
        }
    }
}
