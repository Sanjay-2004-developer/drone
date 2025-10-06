package com.applovin.impl.sdk;

import com.applovin.impl.mediation.p077b.AbstractC1561a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.impl.sdk.y */
/* loaded from: classes.dex */
public class C1821y {
    private final Map<String, a> aFn = new HashMap(4);
    private final Object aFo = new Object();
    private final C1820x logger;

    /* renamed from: com.applovin.impl.sdk.y$a */
    public static class a {
        private final String aFp;
        private final String aFq;
        private final String aFr;
        private String aFs;
        private String aFt;

        protected boolean canEqual(Object obj) {
            return obj instanceof a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!aVar.canEqual(this)) {
                return false;
            }
            String m10045xs = m10045xs();
            String m10045xs2 = aVar.m10045xs();
            if (m10045xs != null ? !m10045xs.equals(m10045xs2) : m10045xs2 != null) {
                return false;
            }
            String m10046yA = m10046yA();
            String m10046yA2 = aVar.m10046yA();
            if (m10046yA != null ? !m10046yA.equals(m10046yA2) : m10046yA2 != null) {
                return false;
            }
            String networkName = getNetworkName();
            String networkName2 = aVar.getNetworkName();
            if (networkName != null ? !networkName.equals(networkName2) : networkName2 != null) {
                return false;
            }
            String m10043Fo = m10043Fo();
            String m10043Fo2 = aVar.m10043Fo();
            if (m10043Fo != null ? !m10043Fo.equals(m10043Fo2) : m10043Fo2 != null) {
                return false;
            }
            String m10044Fp = m10044Fp();
            String m10044Fp2 = aVar.m10044Fp();
            return m10044Fp != null ? m10044Fp.equals(m10044Fp2) : m10044Fp2 == null;
        }

        public int hashCode() {
            String m10045xs = m10045xs();
            int hashCode = m10045xs == null ? 43 : m10045xs.hashCode();
            String m10046yA = m10046yA();
            int hashCode2 = ((hashCode + 59) * 59) + (m10046yA == null ? 43 : m10046yA.hashCode());
            String networkName = getNetworkName();
            int hashCode3 = (hashCode2 * 59) + (networkName == null ? 43 : networkName.hashCode());
            String m10043Fo = m10043Fo();
            int hashCode4 = (hashCode3 * 59) + (m10043Fo == null ? 43 : m10043Fo.hashCode());
            String m10044Fp = m10044Fp();
            return (hashCode4 * 59) + (m10044Fp != null ? m10044Fp.hashCode() : 43);
        }

        public String toString() {
            return "MediationWaterfallWinnerTracker.WinningAd(bCode=" + m10045xs() + ", adapterName=" + m10046yA() + ", networkName=" + getNetworkName() + ", secondWinnerAdapterName=" + m10043Fo() + ", secondWinnerNetworkName=" + m10044Fp() + ")";
        }

        public a(String str, String str2, String str3) {
            this.aFp = str;
            this.aFq = str2;
            this.aFr = str3;
        }

        /* renamed from: xs */
        public String m10045xs() {
            return this.aFp;
        }

        /* renamed from: yA */
        public String m10046yA() {
            return this.aFq;
        }

        public String getNetworkName() {
            return this.aFr;
        }

        /* renamed from: Fo */
        public String m10043Fo() {
            return this.aFs;
        }

        /* renamed from: Fp */
        public String m10044Fp() {
            return this.aFt;
        }
    }

    C1821y(C1760n c1760n) {
        this.logger = c1760n.m9105BN();
    }

    /* renamed from: l */
    public void m10039l(AbstractC1561a abstractC1561a) {
        m10037b(abstractC1561a, null);
    }

    /* renamed from: b */
    public void m10037b(AbstractC1561a abstractC1561a, AbstractC1561a abstractC1561a2) {
        synchronized (this.aFo) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("MediationWaterfallWinnerTracker", "Tracking winning ad: " + abstractC1561a);
            }
            a aVar = new a(abstractC1561a.m7422xs(), abstractC1561a.m7484yA(), abstractC1561a.getNetworkName());
            if (abstractC1561a2 != null) {
                aVar.aFs = abstractC1561a2.m7484yA();
                aVar.aFt = abstractC1561a2.getNetworkName();
            }
            this.aFn.put(abstractC1561a.getAdUnitId(), aVar);
        }
    }

    /* renamed from: cK */
    public a m10038cK(String str) {
        a aVar;
        synchronized (this.aFo) {
            aVar = this.aFn.get(str);
        }
        return aVar;
    }

    /* renamed from: m */
    public void m10040m(AbstractC1561a abstractC1561a) {
        synchronized (this.aFo) {
            String adUnitId = abstractC1561a.getAdUnitId();
            a aVar = this.aFn.get(adUnitId);
            if (aVar == null) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("MediationWaterfallWinnerTracker", "No previous winner to clear.");
                }
                return;
            }
            if (abstractC1561a.m7422xs().equals(aVar.m10045xs())) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("MediationWaterfallWinnerTracker", "Clearing previous winning ad: " + aVar);
                }
                this.aFn.remove(adUnitId);
            } else if (C1820x.m10022Fn()) {
                this.logger.m10033f("MediationWaterfallWinnerTracker", "Previous winner not cleared for ad: " + abstractC1561a + " , since it could have already been updated with a new ad: " + aVar);
            }
        }
    }
}
