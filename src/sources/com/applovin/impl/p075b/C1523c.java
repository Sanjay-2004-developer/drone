package com.applovin.impl.p075b;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.C1816y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.applovin.impl.b.c */
/* loaded from: classes.dex */
public class C1523c {
    private final List<C1522b> aXf;

    private C1523c(List<C1522b> list) {
        this.aXf = list;
    }

    /* renamed from: a */
    public static C1523c m7179a(C1816y c1816y, C1523c c1523c, C1525e c1525e, C1760n c1760n) {
        try {
            List<C1522b> m7180Mm = c1523c != null ? c1523c.m7180Mm() : new ArrayList<>();
            Iterator<C1816y> it = c1816y.m9993dJ("Verification").iterator();
            while (it.hasNext()) {
                C1522b m7175a = C1522b.m7175a(it.next(), c1525e, c1760n);
                if (m7175a != null) {
                    m7180Mm.add(m7175a);
                }
            }
            return new C1523c(m7180Mm);
        } catch (Throwable th) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10032c("VastAdVerifications", "Error occurred while initializing", th);
            }
            c1760n.m9156Cs().m9563g("VastAdVerifications", th);
            return null;
        }
    }

    /* renamed from: Mm */
    public List<C1522b> m7180Mm() {
        return this.aXf;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1523c) {
            return this.aXf.equals(((C1523c) obj).aXf);
        }
        return false;
    }

    public int hashCode() {
        return this.aXf.hashCode();
    }

    public String toString() {
        return "VastAdVerification{verifications='" + this.aXf + "'}";
    }
}
