package com.applovin.impl.p075b;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1816y;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.applovin.impl.b.n */
/* loaded from: classes.dex */
public class C1534n {
    private List<C1535o> aXY;
    private List<String> aXZ;
    private Uri aXg;
    private final Set<C1531k> aXi;
    private final Map<String, Set<C1531k>> aXj;
    private int aYa;
    private C1527g aYb;

    /* renamed from: com.applovin.impl.b.n$a */
    public enum a {
        UNSPECIFIED,
        LOW,
        MEDIUM,
        HIGH,
        DYNAMIC
    }

    private C1534n() {
        this.aXY = Collections.emptyList();
        this.aXZ = Collections.emptyList();
        this.aXi = new HashSet();
        this.aXj = new HashMap();
    }

    private C1534n(C1525e c1525e) {
        this.aXY = Collections.emptyList();
        this.aXZ = Collections.emptyList();
        this.aXi = new HashSet();
        this.aXj = new HashMap();
        this.aXZ = c1525e.m7191Mu();
    }

    /* renamed from: a */
    public static C1534n m7233a(C1816y c1816y, C1534n c1534n, C1525e c1525e, C1760n c1760n) {
        C1816y m9994dK;
        C1527g m7192a;
        List<C1816y> m9993dJ;
        C1816y m9994dK2;
        List<C1535o> m7234c;
        C1816y m9994dK3;
        int m7235f;
        if (c1816y == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c1525e == null) {
            throw new IllegalArgumentException("No context specified.");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (c1534n == null) {
            try {
                c1534n = new C1534n(c1525e);
            } catch (Throwable th) {
                c1760n.m9105BN();
                if (C1820x.m10022Fn()) {
                    c1760n.m9105BN().m10032c("VastVideoCreative", "Error occurred while initializing", th);
                }
                c1760n.m9156Cs().m9563g("VastVideoCreative", th);
                return null;
            }
        }
        if (c1534n.aYa == 0 && (m9994dK3 = c1816y.m9994dK("Duration")) != null && (m7235f = m7235f(m9994dK3.m9991LK(), c1760n)) > 0) {
            c1534n.aYa = m7235f;
        }
        C1816y m9994dK4 = c1816y.m9994dK("MediaFiles");
        if (m9994dK4 != null && (m7234c = m7234c(m9994dK4, c1760n)) != null && m7234c.size() > 0) {
            List<C1535o> list = c1534n.aXY;
            if (list != null) {
                m7234c.addAll(list);
            }
            c1534n.aXY = m7234c;
        }
        C1816y m9994dK5 = c1816y.m9994dK("VideoClicks");
        if (m9994dK5 != null) {
            if (c1534n.aXg == null && (m9994dK2 = m9994dK5.m9994dK("ClickThrough")) != null) {
                String m9991LK = m9994dK2.m9991LK();
                if (StringUtils.isValidString(m9991LK)) {
                    c1534n.aXg = Uri.parse(m9991LK);
                }
            }
            C1533m.m7224a(m9994dK5.m9993dJ("ClickTracking"), c1534n.aXi, c1525e, c1760n);
        }
        C1816y m9994dK6 = c1816y.m9994dK("Icons");
        if (m9994dK6 != null && (m7192a = C1527g.m7192a((m9994dK = m9994dK6.m9994dK("Icon")), c1760n)) != null) {
            C1816y m9994dK7 = m9994dK.m9994dK("IconClicks");
            if (m9994dK7 != null && (m9993dJ = m9994dK7.m9993dJ("IconClickTracking")) != null) {
                C1533m.m7224a(m9993dJ, m7192a.aXi, c1525e, c1760n);
            }
            List<C1816y> m9993dJ2 = m9994dK.m9993dJ("IconViewTracking");
            if (m9993dJ2 != null) {
                C1533m.m7224a(m9993dJ2, m7192a.aXE, c1525e, c1760n);
            }
            c1534n.aYb = m7192a;
        }
        C1533m.m7223a(c1816y, c1534n.aXj, c1525e, c1760n);
        return c1534n;
    }

    /* renamed from: f */
    private static int m7235f(String str, C1760n c1760n) {
        try {
            if (CollectionUtils.explode(str, ":").size() == 3) {
                return (int) (TimeUnit.HOURS.toSeconds(StringUtils.parseInt(r1.get(0))) + TimeUnit.MINUTES.toSeconds(StringUtils.parseInt(r1.get(1))) + StringUtils.parseInt(r1.get(2)));
            }
        } catch (Throwable unused) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10036i("VastVideoCreative", "Unable to parse duration from \"" + str + "\"");
            }
        }
        return 0;
    }

    /* renamed from: c */
    private static List<C1535o> m7234c(C1816y c1816y, C1760n c1760n) {
        List<C1816y> m9993dJ = c1816y.m9993dJ("MediaFile");
        ArrayList arrayList = new ArrayList(m9993dJ.size());
        List<String> explode = CollectionUtils.explode((String) c1760n.m9165a(C1709b.aPu));
        List<String> explode2 = CollectionUtils.explode((String) c1760n.m9165a(C1709b.aPt));
        Iterator<C1816y> it = m9993dJ.iterator();
        while (it.hasNext()) {
            C1535o m7244d = C1535o.m7244d(it.next(), c1760n);
            if (m7244d != null) {
                try {
                    String m7249MJ = m7244d.m7249MJ();
                    if (StringUtils.isValidString(m7249MJ) && !explode.contains(m7249MJ)) {
                        arrayList.add(m7244d);
                    } else {
                        if (((Boolean) c1760n.m9165a(C1709b.aPv)).booleanValue()) {
                            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(m7244d.m7247FI().toString());
                            if (StringUtils.isValidString(fileExtensionFromUrl) && !explode2.contains(fileExtensionFromUrl)) {
                                arrayList.add(m7244d);
                            }
                        }
                        c1760n.m9105BN();
                        if (C1820x.m10022Fn()) {
                            c1760n.m9105BN().m10035h("VastVideoCreative", "Video file not supported: " + m7244d);
                        }
                    }
                } catch (Throwable th) {
                    c1760n.m9105BN();
                    if (C1820x.m10022Fn()) {
                        c1760n.m9105BN().m10032c("VastVideoCreative", "Failed to validate video file: " + m7244d, th);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public C1535o m7242a(a aVar, long j2) {
        List<C1535o> list = this.aXY;
        C1535o c1535o = null;
        if (list == null || list.size() == 0) {
            return null;
        }
        List<C1535o> arrayList = new ArrayList(3);
        for (String str : this.aXZ) {
            for (C1535o c1535o2 : this.aXY) {
                String m7249MJ = c1535o2.m7249MJ();
                if (StringUtils.isValidString(m7249MJ) && str.equalsIgnoreCase(m7249MJ)) {
                    arrayList.add(c1535o2);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = this.aXY;
        }
        Collections.sort(arrayList, new Comparator<C1535o>() { // from class: com.applovin.impl.b.n.1
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(C1535o c1535o3, C1535o c1535o4) {
                return Long.compare(c1535o3.m7250MK(), c1535o4.m7250MK());
            }
        });
        if (aVar == a.DYNAMIC) {
            for (C1535o c1535o3 : arrayList) {
                if (c1535o3.m7250MK() > j2) {
                    break;
                }
                c1535o = c1535o3;
            }
            return c1535o != null ? c1535o : (C1535o) arrayList.get(0);
        }
        if (aVar == a.LOW) {
            return (C1535o) arrayList.get(0);
        }
        if (aVar == a.MEDIUM) {
            return (C1535o) arrayList.get(arrayList.size() / 2);
        }
        return (C1535o) arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: MG */
    public List<C1535o> m7237MG() {
        return this.aXY;
    }

    /* renamed from: MH */
    public int m7238MH() {
        return this.aYa;
    }

    /* renamed from: Mn */
    public Uri m7239Mn() {
        return this.aXg;
    }

    /* renamed from: Mp */
    public Set<C1531k> m7240Mp() {
        return this.aXi;
    }

    /* renamed from: Mq */
    public Map<String, Set<C1531k>> m7241Mq() {
        return this.aXj;
    }

    /* renamed from: LY */
    public C1527g m7236LY() {
        return this.aYb;
    }

    public String toString() {
        return "VastVideoCreative{videoFiles=" + this.aXY + ", durationSeconds=" + this.aYa + ", destinationUri=" + this.aXg + ", clickTrackers=" + this.aXi + ", eventTrackers=" + this.aXj + ", industryIcon=" + this.aYb + AbstractJsonLexerKt.END_OBJ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1534n)) {
            return false;
        }
        C1534n c1534n = (C1534n) obj;
        if (this.aYa != c1534n.aYa) {
            return false;
        }
        List<C1535o> list = this.aXY;
        if (list == null ? c1534n.aXY != null : !list.equals(c1534n.aXY)) {
            return false;
        }
        Uri uri = this.aXg;
        if (uri == null ? c1534n.aXg != null : !uri.equals(c1534n.aXg)) {
            return false;
        }
        Set<C1531k> set = this.aXi;
        if (set == null ? c1534n.aXi != null : !set.equals(c1534n.aXi)) {
            return false;
        }
        Map<String, Set<C1531k>> map = this.aXj;
        Map<String, Set<C1531k>> map2 = c1534n.aXj;
        return map != null ? map.equals(map2) : map2 == null;
    }

    public int hashCode() {
        List<C1535o> list = this.aXY;
        int hashCode = (((list != null ? list.hashCode() : 0) * 31) + this.aYa) * 31;
        Uri uri = this.aXg;
        int hashCode2 = (hashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        Set<C1531k> set = this.aXi;
        int hashCode3 = (hashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        Map<String, Set<C1531k>> map = this.aXj;
        return hashCode3 + (map != null ? map.hashCode() : 0);
    }
}
