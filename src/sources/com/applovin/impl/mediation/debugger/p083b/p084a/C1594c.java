package com.applovin.impl.mediation.debugger.p083b.p084a;

import com.applovin.impl.mediation.debugger.p083b.p086c.C1601b;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.impl.mediation.debugger.b.a.c */
/* loaded from: classes.dex */
public class C1594c implements Comparable<C1594c> {
    private final String aow;
    private final boolean aox;
    private final C1601b aoy;
    private final String name;

    C1594c(String str, String str2, boolean z, C1601b c1601b) {
        this.name = str;
        this.aow = str2;
        this.aox = z;
        this.aoy = c1601b;
    }

    public String getName() {
        return this.name;
    }

    public String getDisplayName() {
        return this.aow;
    }

    /* renamed from: uO */
    public List<String> m7795uO() {
        List<String> m7850vv = this.aoy.m7850vv();
        return (m7850vv == null || m7850vv.isEmpty()) ? Collections.singletonList(this.name) : m7850vv;
    }

    /* renamed from: uP */
    public C1601b m7796uP() {
        return this.aoy;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C1594c c1594c) {
        return this.aow.compareToIgnoreCase(c1594c.aow);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1594c c1594c = (C1594c) obj;
        String str = this.name;
        if (str == null ? c1594c.name != null : !str.equals(c1594c.name)) {
            return false;
        }
        String str2 = this.aow;
        if (str2 == null ? c1594c.aow == null : str2.equals(c1594c.aow)) {
            return this.aox == c1594c.aox;
        }
        return false;
    }

    public int hashCode() {
        String str = this.name;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.aow;
        return ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.aox ? 1 : 0);
    }
}
