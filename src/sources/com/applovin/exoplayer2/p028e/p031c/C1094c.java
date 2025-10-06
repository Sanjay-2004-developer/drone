package com.applovin.exoplayer2.p028e.p031c;

import com.applovin.exoplayer2.p028e.C1118g;
import com.applovin.exoplayer2.p063l.C1417y;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.e.c.c */
/* loaded from: classes.dex */
final class C1094c extends AbstractC1095d {

    /* renamed from: fH */
    private long f2824fH;

    /* renamed from: wj */
    private long[] f2825wj;

    /* renamed from: wk */
    private long[] f2826wk;

    @Override // com.applovin.exoplayer2.p028e.p031c.AbstractC1095d
    /* renamed from: e */
    protected boolean mo3889e(C1417y c1417y) {
        return true;
    }

    public C1094c() {
        super(new C1118g());
        this.f2824fH = C7963C.TIME_UNSET;
        this.f2825wj = new long[0];
        this.f2826wk = new long[0];
    }

    /* renamed from: dd */
    public long m3907dd() {
        return this.f2824fH;
    }

    /* renamed from: is */
    public long[] m3908is() {
        return this.f2825wj;
    }

    /* renamed from: it */
    public long[] m3909it() {
        return this.f2826wk;
    }

    @Override // com.applovin.exoplayer2.p028e.p031c.AbstractC1095d
    /* renamed from: a */
    protected boolean mo3888a(C1417y c1417y, long j2) {
        if (m3899f(c1417y) != 2 || !"onMetaData".equals(m3902i(c1417y)) || m3899f(c1417y) != 8) {
            return false;
        }
        HashMap<String, Object> m3905l = m3905l(c1417y);
        Object obj = m3905l.get(IronSourceConstants.EVENTS_DURATION);
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (doubleValue > 0.0d) {
                this.f2824fH = (long) (doubleValue * 1000000.0d);
            }
        }
        Object obj2 = m3905l.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f2825wj = new long[size];
                this.f2826wk = new long[size];
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj5 = list.get(i2);
                    Object obj6 = list2.get(i2);
                    if ((obj6 instanceof Double) && (obj5 instanceof Double)) {
                        this.f2825wj[i2] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                        this.f2826wk[i2] = ((Double) obj5).longValue();
                    } else {
                        this.f2825wj = new long[0];
                        this.f2826wk = new long[0];
                        break;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    private static int m3899f(C1417y c1417y) {
        return c1417y.m6098po();
    }

    /* renamed from: g */
    private static Boolean m3900g(C1417y c1417y) {
        return Boolean.valueOf(c1417y.m6098po() == 1);
    }

    /* renamed from: h */
    private static Double m3901h(C1417y c1417y) {
        return Double.valueOf(Double.longBitsToDouble(c1417y.m6109pz()));
    }

    /* renamed from: i */
    private static String m3902i(C1417y c1417y) {
        int m6099pp = c1417y.m6099pp();
        int m6080il = c1417y.m6080il();
        c1417y.m6078fz(m6099pp);
        return new String(c1417y.m6079hO(), m6080il, m6099pp);
    }

    /* renamed from: j */
    private static ArrayList<Object> m3903j(C1417y c1417y) {
        int m6085pD = c1417y.m6085pD();
        ArrayList<Object> arrayList = new ArrayList<>(m6085pD);
        for (int i2 = 0; i2 < m6085pD; i2++) {
            Object m3898e = m3898e(c1417y, m3899f(c1417y));
            if (m3898e != null) {
                arrayList.add(m3898e);
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    private static HashMap<String, Object> m3904k(C1417y c1417y) {
        HashMap<String, Object> hashMap = new HashMap<>();
        while (true) {
            String m3902i = m3902i(c1417y);
            int m3899f = m3899f(c1417y);
            if (m3899f == 9) {
                return hashMap;
            }
            Object m3898e = m3898e(c1417y, m3899f);
            if (m3898e != null) {
                hashMap.put(m3902i, m3898e);
            }
        }
    }

    /* renamed from: l */
    private static HashMap<String, Object> m3905l(C1417y c1417y) {
        int m6085pD = c1417y.m6085pD();
        HashMap<String, Object> hashMap = new HashMap<>(m6085pD);
        for (int i2 = 0; i2 < m6085pD; i2++) {
            String m3902i = m3902i(c1417y);
            Object m3898e = m3898e(c1417y, m3899f(c1417y));
            if (m3898e != null) {
                hashMap.put(m3902i, m3898e);
            }
        }
        return hashMap;
    }

    /* renamed from: m */
    private static Date m3906m(C1417y c1417y) {
        Date date = new Date((long) m3901h(c1417y).doubleValue());
        c1417y.m6078fz(2);
        return date;
    }

    /* renamed from: e */
    private static Object m3898e(C1417y c1417y, int i2) {
        if (i2 == 0) {
            return m3901h(c1417y);
        }
        if (i2 == 1) {
            return m3900g(c1417y);
        }
        if (i2 == 2) {
            return m3902i(c1417y);
        }
        if (i2 == 3) {
            return m3904k(c1417y);
        }
        if (i2 == 8) {
            return m3905l(c1417y);
        }
        if (i2 == 10) {
            return m3903j(c1417y);
        }
        if (i2 != 11) {
            return null;
        }
        return m3906m(c1417y);
    }
}
