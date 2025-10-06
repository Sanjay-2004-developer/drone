package com.applovin.impl.sdk.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.applovin.impl.sdk.utils.y */
/* loaded from: classes.dex */
public class C1816y {
    public static final C1816y aWz = new C1816y();

    /* renamed from: JN */
    protected String f5637JN;

    /* renamed from: SG */
    protected final List<C1816y> f5638SG;
    private final C1816y aWA;
    private final String aWB;
    private final Map<String, String> aWC;

    public C1816y(String str, Map<String, String> map, C1816y c1816y) {
        this.aWA = c1816y;
        this.aWB = str;
        this.aWC = Collections.unmodifiableMap(map);
        this.f5638SG = new ArrayList();
    }

    private C1816y() {
        this.aWA = null;
        this.aWB = "";
        this.aWC = Collections.emptyMap();
        this.f5637JN = "";
        this.f5638SG = Collections.emptyList();
    }

    /* renamed from: LI */
    public String m9989LI() {
        return this.aWB;
    }

    /* renamed from: LJ */
    public Map<String, String> m9990LJ() {
        return this.aWC;
    }

    /* renamed from: LK */
    public String m9991LK() {
        return this.f5637JN;
    }

    /* renamed from: LL */
    public List<C1816y> m9992LL() {
        return Collections.unmodifiableList(this.f5638SG);
    }

    /* renamed from: dJ */
    public List<C1816y> m9993dJ(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        ArrayList arrayList = new ArrayList(this.f5638SG.size());
        for (C1816y c1816y : this.f5638SG) {
            if (str.equalsIgnoreCase(c1816y.m9989LI())) {
                arrayList.add(c1816y);
            }
        }
        return arrayList;
    }

    /* renamed from: dK */
    public C1816y m9994dK(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        for (C1816y c1816y : this.f5638SG) {
            if (str.equalsIgnoreCase(c1816y.m9989LI())) {
                return c1816y;
            }
        }
        return null;
    }

    /* renamed from: dL */
    public C1816y m9995dL(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        if (this.f5638SG.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        while (!arrayList.isEmpty()) {
            C1816y c1816y = (C1816y) arrayList.get(0);
            arrayList.remove(0);
            if (str.equalsIgnoreCase(c1816y.m9989LI())) {
                return c1816y;
            }
            arrayList.addAll(c1816y.m9992LL());
        }
        return null;
    }

    public String toString() {
        return "XmlNode{elementName='" + this.aWB + "', text='" + this.f5637JN + "', attributes=" + this.aWC + AbstractJsonLexerKt.END_OBJ;
    }
}
