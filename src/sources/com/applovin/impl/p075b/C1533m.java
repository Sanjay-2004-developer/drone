package com.applovin.impl.p075b;

import android.net.Uri;
import android.webkit.URLUtil;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1782h;
import com.applovin.impl.sdk.utils.C1816y;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.b.m */
/* loaded from: classes.dex */
public class C1533m {
    private static final DateFormat aXW = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
    private static final Random aXX = new Random(System.currentTimeMillis());

    /* renamed from: a */
    public static void m7222a(C1525e c1525e, AppLovinAdLoadListener appLovinAdLoadListener, EnumC1526f enumC1526f, int i2, C1760n c1760n) {
        if (c1760n == null) {
            throw new IllegalArgumentException("Unable to handle failure. No sdk specified.");
        }
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.failedToReceiveAd(i2);
        }
        m7226a(m7220a(c1525e, c1760n), enumC1526f, c1760n);
    }

    /* renamed from: a */
    public static EnumC1526f m7217a(C1521a c1521a) {
        if (m7228b(c1521a) || m7229c(c1521a)) {
            return null;
        }
        return EnumC1526f.GENERAL_WRAPPER_ERROR;
    }

    /* renamed from: b */
    public static boolean m7228b(C1521a c1521a) {
        C1534n m7134LU;
        List<C1535o> m7237MG;
        return (c1521a == null || (m7134LU = c1521a.m7134LU()) == null || (m7237MG = m7134LU.m7237MG()) == null || m7237MG.isEmpty()) ? false : true;
    }

    /* renamed from: c */
    public static boolean m7229c(C1521a c1521a) {
        C1524d m7136LX;
        C1529i m7183Mo;
        if (c1521a == null || (m7136LX = c1521a.m7136LX()) == null || (m7183Mo = m7136LX.m7183Mo()) == null) {
            return false;
        }
        return m7183Mo.m7204MB() != null || StringUtils.isValidString(m7183Mo.m7205MC());
    }

    /* renamed from: a */
    public static Uri m7216a(String str, long j2, Uri uri, EnumC1526f enumC1526f, C1760n c1760n) {
        if (URLUtil.isValidUrl(str)) {
            try {
                String num = Integer.toString(enumC1526f.getErrorCode());
                String replace = str.replace("[ERRORCODE]", num).replace("[REASON]", num);
                if (j2 >= 0) {
                    replace = replace.replace("[CONTENTPLAYHEAD]", m7230cd(j2));
                }
                if (uri != null) {
                    replace = replace.replace("[ASSETURI]", uri.toString());
                }
                return Uri.parse(replace.replace("[CACHEBUSTING]", m7214ME()).replace("[TIMESTAMP]", m7215MF()));
            } catch (Throwable th) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10032c("VastUtils", "Unable to replace macros in URL string " + str, th);
                }
                c1760n.m9156Cs().m9563g("VastUtils", th);
                return null;
            }
        }
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10036i("VastUtils", "Unable to replace macros in invalid URL string.");
        }
        return null;
    }

    /* renamed from: cd */
    private static String m7230cd(long j2) {
        if (j2 <= 0) {
            return "00:00:00.000";
        }
        return String.format(Locale.US, "%02d:%02d:%02d.000", Long.valueOf(TimeUnit.SECONDS.toHours(j2)), Long.valueOf(TimeUnit.SECONDS.toMinutes(j2) % TimeUnit.MINUTES.toSeconds(1L)), Long.valueOf(j2 % TimeUnit.MINUTES.toSeconds(1L)));
    }

    /* renamed from: ME */
    private static String m7214ME() {
        return Integer.toString(aXX.nextInt(89999999) + 10000000);
    }

    /* renamed from: MF */
    private static String m7215MF() {
        DateFormat dateFormat = aXW;
        dateFormat.setTimeZone(TimeZone.getDefault());
        return dateFormat.format(new Date());
    }

    /* renamed from: a */
    public static void m7227a(Set<C1531k> set, C1760n c1760n) {
        m7225a(set, -1L, (Uri) null, EnumC1526f.UNSPECIFIED, c1760n);
    }

    /* renamed from: a */
    public static void m7226a(Set<C1531k> set, EnumC1526f enumC1526f, C1760n c1760n) {
        m7225a(set, -1L, (Uri) null, enumC1526f, c1760n);
    }

    /* renamed from: a */
    public static void m7225a(Set<C1531k> set, long j2, Uri uri, EnumC1526f enumC1526f, C1760n c1760n) {
        if (c1760n == null) {
            throw new IllegalArgumentException("Unable to fire trackers. No sdk specified.");
        }
        if (set == null || set.isEmpty()) {
            return;
        }
        Iterator<C1531k> it = set.iterator();
        while (it.hasNext()) {
            Uri m7216a = m7216a(it.next().m7212MD(), j2, uri, enumC1526f, c1760n);
            if (m7216a != null) {
                c1760n.m9158Cu().m9334a(C1782h.m9338ID().m9375dd(m7216a.toString()).m9368aV(false).m9367IF(), false);
            }
        }
    }

    /* renamed from: a */
    public static void m7223a(C1816y c1816y, Map<String, Set<C1531k>> map, C1525e c1525e, C1760n c1760n) {
        List<C1816y> m9993dJ;
        if (c1760n == null) {
            throw new IllegalArgumentException("Unable to render event trackers. No sdk specified.");
        }
        if (c1816y == null) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10036i("VastUtils", "Unable to render event trackers; null node provided");
                return;
            }
            return;
        }
        if (map == null) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10036i("VastUtils", "Unable to render event trackers; null event trackers provided");
                return;
            }
            return;
        }
        C1816y m9994dK = c1816y.m9994dK("TrackingEvents");
        if (m9994dK == null || (m9993dJ = m9994dK.m9993dJ("Tracking")) == null) {
            return;
        }
        for (C1816y c1816y2 : m9993dJ) {
            String str = c1816y2.m9990LJ().get(NotificationCompat.CATEGORY_EVENT);
            if (StringUtils.isValidString(str)) {
                C1531k m7210b = C1531k.m7210b(c1816y2, c1525e, c1760n);
                if (m7210b != null) {
                    Set<C1531k> set = map.get(str);
                    if (set != null) {
                        set.add(m7210b);
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.add(m7210b);
                        map.put(str, hashSet);
                    }
                }
            } else {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10036i("VastUtils", "Could not find event for tracking node = " + c1816y2);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m7224a(List<C1816y> list, Set<C1531k> set, C1525e c1525e, C1760n c1760n) {
        if (c1760n == null) {
            throw new IllegalArgumentException("Unable to render trackers. No sdk specified.");
        }
        if (list == null) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10036i("VastUtils", "Unable to render trackers; null nodes provided");
                return;
            }
            return;
        }
        if (set == null) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10036i("VastUtils", "Unable to render trackers; null trackers provided");
                return;
            }
            return;
        }
        Iterator<C1816y> it = list.iterator();
        while (it.hasNext()) {
            C1531k m7210b = C1531k.m7210b(it.next(), c1525e, c1760n);
            if (m7210b != null) {
                set.add(m7210b);
            }
        }
    }

    /* renamed from: d */
    public static boolean m7231d(C1816y c1816y) {
        if (c1816y != null) {
            return c1816y.m9995dL("Wrapper") != null;
        }
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains a wrapper response");
    }

    /* renamed from: e */
    public static boolean m7232e(C1816y c1816y) {
        if (c1816y != null) {
            return c1816y.m9995dL("InLine") != null;
        }
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains an inline response");
    }

    /* renamed from: a */
    public static String m7218a(C1525e c1525e) {
        C1816y m9995dL;
        if (c1525e == null) {
            throw new IllegalArgumentException("Unable to get resolution uri string for fetching the next wrapper or inline response in the chain");
        }
        List<C1816y> m7189Ms = c1525e.m7189Ms();
        int size = c1525e.m7189Ms().size();
        if (size <= 0 || (m9995dL = m7189Ms.get(size - 1).m9995dL("VASTAdTagURI")) == null) {
            return null;
        }
        return m9995dL.m9991LK();
    }

    /* renamed from: a */
    public static String m7219a(C1816y c1816y, String str, String str2) {
        C1816y m9994dK = c1816y.m9994dK(str);
        if (m9994dK != null) {
            String m9991LK = m9994dK.m9991LK();
            if (StringUtils.isValidString(m9991LK)) {
                return m9991LK;
            }
        }
        return str2;
    }

    /* renamed from: a */
    private static Set<C1531k> m7220a(C1525e c1525e, C1760n c1760n) {
        if (c1525e == null) {
            return null;
        }
        List<C1816y> m7189Ms = c1525e.m7189Ms();
        Set<C1531k> hashSet = new HashSet<>(m7189Ms.size());
        for (C1816y c1816y : m7189Ms) {
            C1816y m9995dL = c1816y.m9995dL("Wrapper");
            if (m9995dL == null) {
                m9995dL = c1816y.m9995dL("InLine");
            }
            if (m9995dL != null) {
                hashSet = m7221a(hashSet, m9995dL.m9993dJ("Error"), c1525e, c1760n);
            } else {
                hashSet = m7221a(hashSet, c1816y.m9993dJ("Error"), c1525e, c1760n);
            }
        }
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10033f("VastUtils", "Retrieved " + hashSet.size() + " top level error trackers: " + hashSet);
        }
        return hashSet;
    }

    /* renamed from: a */
    private static Set<C1531k> m7221a(Set<C1531k> set, List<C1816y> list, C1525e c1525e, C1760n c1760n) {
        if (list != null) {
            Iterator<C1816y> it = list.iterator();
            while (it.hasNext()) {
                C1531k m7210b = C1531k.m7210b(it.next(), c1525e, c1760n);
                if (m7210b != null) {
                    set.add(m7210b);
                }
            }
        }
        return set;
    }
}
