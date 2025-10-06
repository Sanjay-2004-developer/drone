package com.applovin.impl.mediation.debugger.p083b.p085b;

import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.impl.mediation.debugger.b.b.a */
/* loaded from: classes.dex */
public class C1598a {
    private final Map<String, List<C1599b>> aoJ;
    private final List<C1599b> aoK;

    public C1598a(Map<String, List<C1599b>> map, List<C1599b> list) {
        this.aoJ = map;
        this.aoK = list;
    }

    protected boolean canEqual(Object obj) {
        return obj instanceof C1598a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1598a)) {
            return false;
        }
        C1598a c1598a = (C1598a) obj;
        if (!c1598a.canEqual(this)) {
            return false;
        }
        Map<String, List<C1599b>> m7808va = m7808va();
        Map<String, List<C1599b>> m7808va2 = c1598a.m7808va();
        if (m7808va != null ? !m7808va.equals(m7808va2) : m7808va2 != null) {
            return false;
        }
        List<C1599b> m7809vb = m7809vb();
        List<C1599b> m7809vb2 = c1598a.m7809vb();
        return m7809vb != null ? m7809vb.equals(m7809vb2) : m7809vb2 == null;
    }

    public int hashCode() {
        Map<String, List<C1599b>> m7808va = m7808va();
        int hashCode = m7808va == null ? 43 : m7808va.hashCode();
        List<C1599b> m7809vb = m7809vb();
        return ((hashCode + 59) * 59) + (m7809vb != null ? m7809vb.hashCode() : 43);
    }

    public String toString() {
        return "AppAdsTxt(domainEntries=" + m7808va() + ", invalidEntries=" + m7809vb() + ")";
    }

    /* renamed from: va */
    public Map<String, List<C1599b>> m7808va() {
        return this.aoJ;
    }

    /* renamed from: vb */
    public List<C1599b> m7809vb() {
        return this.aoK;
    }
}
