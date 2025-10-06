package com.applovin.impl.mediation.debugger.p083b.p085b;

/* renamed from: com.applovin.impl.mediation.debugger.b.b.b */
/* loaded from: classes.dex */
public class C1599b {
    private final String aoL;
    private final String aoM;
    private final String aoN;
    private final String aoO;
    private final String aoP;
    private final int aoQ;
    private final boolean aoR;

    protected boolean canEqual(Object obj) {
        return obj instanceof C1599b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1599b)) {
            return false;
        }
        C1599b c1599b = (C1599b) obj;
        if (!c1599b.canEqual(this)) {
            return false;
        }
        String m7812vd = m7812vd();
        String m7812vd2 = c1599b.m7812vd();
        if (m7812vd != null ? !m7812vd.equals(m7812vd2) : m7812vd2 != null) {
            return false;
        }
        String publisherId = getPublisherId();
        String publisherId2 = c1599b.getPublisherId();
        if (publisherId != null ? !publisherId.equals(publisherId2) : publisherId2 != null) {
            return false;
        }
        String m7813ve = m7813ve();
        String m7813ve2 = c1599b.m7813ve();
        if (m7813ve != null ? !m7813ve.equals(m7813ve2) : m7813ve2 != null) {
            return false;
        }
        String m7814vf = m7814vf();
        String m7814vf2 = c1599b.m7814vf();
        return m7814vf != null ? m7814vf.equals(m7814vf2) : m7814vf2 == null;
    }

    public int hashCode() {
        String m7812vd = m7812vd();
        int hashCode = m7812vd == null ? 43 : m7812vd.hashCode();
        String publisherId = getPublisherId();
        int hashCode2 = ((hashCode + 59) * 59) + (publisherId == null ? 43 : publisherId.hashCode());
        String m7813ve = m7813ve();
        int hashCode3 = (hashCode2 * 59) + (m7813ve == null ? 43 : m7813ve.hashCode());
        String m7814vf = m7814vf();
        return (hashCode3 * 59) + (m7814vf != null ? m7814vf.hashCode() : 43);
    }

    public String toString() {
        return "AppAdsTxtEntry(domainName=" + m7812vd() + ", publisherId=" + getPublisherId() + ", relationship=" + m7813ve() + ", certificateAuthorityId=" + m7814vf() + ", rawValue=" + m7815vg() + ", rowNumber=" + m7816vh() + ", valid=" + m7817vi() + ")";
    }

    /* renamed from: vd */
    public String m7812vd() {
        return this.aoL;
    }

    public String getPublisherId() {
        return this.aoM;
    }

    /* renamed from: ve */
    public String m7813ve() {
        return this.aoN;
    }

    /* renamed from: vf */
    public String m7814vf() {
        return this.aoO;
    }

    /* renamed from: vg */
    public String m7815vg() {
        return this.aoP;
    }

    /* renamed from: vh */
    public int m7816vh() {
        return this.aoQ;
    }

    /* renamed from: vi */
    public boolean m7817vi() {
        return this.aoR;
    }

    public C1599b(String str, int i2) {
        this.aoP = str;
        this.aoQ = i2;
        String[] split = str.split(",");
        boolean z = split.length == 3 || split.length == 4;
        this.aoR = z;
        if (z) {
            this.aoL = m7810bI(split[0]);
            this.aoM = m7810bI(split[1]);
            this.aoN = m7810bI(split[2]);
            this.aoO = split.length == 4 ? m7810bI(split[3]) : "";
            return;
        }
        this.aoL = "";
        this.aoM = "";
        this.aoN = "";
        this.aoO = "";
    }

    public C1599b(String str) {
        this(str, -1);
    }

    /* renamed from: vc */
    public boolean m7811vc() {
        return this.aoL.equals("applovin.com");
    }

    /* renamed from: bI */
    private String m7810bI(String str) {
        return str.replace((char) 173, ' ').trim();
    }
}
