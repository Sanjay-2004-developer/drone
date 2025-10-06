package com.applovin.impl.mediation.nativeAds.p097a;

import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.C1806o;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

/* renamed from: com.applovin.impl.mediation.nativeAds.a.a */
/* loaded from: classes.dex */
public class C1642a {
    private final C1806o<Integer> auL = new C1806o<>();
    private final TreeSet<Integer> auM = new TreeSet<>();
    private final Map<Integer, MaxAd> auN = new HashMap();
    private int auO;
    private int auP;

    public C1642a(MaxAdPlacerSettings maxAdPlacerSettings) {
        m8223a(maxAdPlacerSettings);
    }

    /* renamed from: a */
    private void m8223a(MaxAdPlacerSettings maxAdPlacerSettings) {
        if (!maxAdPlacerSettings.hasValidPositioning()) {
            C1820x.m10024H("MaxAdPlacerData", "No positioning info was provided with ad placer settings. You must set at least (1) one or more fixed positions or (2) a repeating interval greater than or equal to 2 for the ad placer to determine where to position ads.");
            return;
        }
        this.auL.addAll(maxAdPlacerSettings.getFixedPositions());
        if (!maxAdPlacerSettings.isRepeatingEnabled()) {
            return;
        }
        int repeatingInterval = maxAdPlacerSettings.getRepeatingInterval();
        if (this.auL.isEmpty()) {
            this.auL.add(Integer.valueOf(repeatingInterval - 1));
        }
        int intValue = this.auL.m9818Lp().intValue();
        while (true) {
            intValue += repeatingInterval;
            if (this.auL.size() >= maxAdPlacerSettings.getMaxAdCount()) {
                return;
            } else {
                this.auL.add(Integer.valueOf(intValue));
            }
        }
    }

    public boolean isAdPosition(int i2) {
        return this.auL.contains(Integer.valueOf(i2));
    }

    public boolean isFilledPosition(int i2) {
        return this.auM.contains(Integer.valueOf(i2));
    }

    /* renamed from: gq */
    public MaxAd m8228gq(int i2) {
        return this.auN.get(Integer.valueOf(i2));
    }

    /* renamed from: yM */
    public int m8230yM() {
        int i2 = this.auO;
        if (i2 != -1 && this.auP != -1) {
            while (i2 <= this.auP) {
                if (isAdPosition(i2) && !isFilledPosition(i2)) {
                    return i2;
                }
                i2++;
            }
        }
        return -1;
    }

    /* renamed from: yN */
    public Collection<Integer> m8231yN() {
        return new TreeSet((SortedSet) this.auM);
    }

    /* renamed from: gr */
    public Collection<Integer> m8229gr(int i2) {
        return new TreeSet((SortedSet) this.auM.tailSet(Integer.valueOf(i2), false));
    }

    /* renamed from: Q */
    public void m8225Q(int i2, int i3) {
        this.auO = i2;
        this.auP = i3;
    }

    /* renamed from: a */
    public void m8226a(MaxAd maxAd, int i2) {
        this.auN.put(Integer.valueOf(i2), maxAd);
        this.auM.add(Integer.valueOf(i2));
    }

    public void clearAds() {
        this.auN.clear();
        this.auM.clear();
    }

    /* renamed from: g */
    public void m8227g(Collection<Integer> collection) {
        for (Integer num : collection) {
            this.auN.remove(num);
            this.auM.remove(num);
        }
    }

    public int getAdjustedCount(int i2) {
        if (i2 == 0) {
            return 0;
        }
        return i2 + m8224q(i2 - 1, false);
    }

    public int getAdjustedPosition(int i2) {
        return i2 + m8224q(i2, false);
    }

    public int getOriginalPosition(int i2) {
        if (isAdPosition(i2)) {
            return -1;
        }
        return i2 - m8224q(i2, true);
    }

    public void insertItem(int i2) {
        int m9822c = this.auL.m9822c(Integer.valueOf(i2));
        for (int size = this.auL.size() - 1; size >= m9822c; size--) {
            Integer m9824gU = this.auL.m9824gU(size);
            int intValue = m9824gU.intValue() + 1;
            m8222R(m9824gU.intValue(), intValue);
            this.auL.m9819a(size, Integer.valueOf(intValue));
        }
    }

    public void removeItem(int i2) {
        int m9822c = this.auL.m9822c(Integer.valueOf(i2));
        if (isAdPosition(i2)) {
            this.auN.remove(Integer.valueOf(i2));
            this.auM.remove(Integer.valueOf(i2));
            this.auL.m9825gV(m9822c);
        }
        while (m9822c < this.auL.size()) {
            Integer m9824gU = this.auL.m9824gU(m9822c);
            int intValue = m9824gU.intValue() - 1;
            m8222R(m9824gU.intValue(), intValue);
            this.auL.m9819a(m9822c, Integer.valueOf(intValue));
            m9822c++;
        }
    }

    public void moveItem(int i2, int i3) {
        removeItem(i2);
        insertItem(i3);
    }

    /* renamed from: R */
    private void m8222R(int i2, int i3) {
        if (this.auN.containsKey(Integer.valueOf(i2))) {
            this.auN.put(Integer.valueOf(i3), this.auN.get(Integer.valueOf(i2)));
            this.auM.add(Integer.valueOf(i3));
            this.auN.remove(Integer.valueOf(i2));
            this.auM.remove(Integer.valueOf(i2));
        }
    }

    /* renamed from: q */
    private int m8224q(int i2, boolean z) {
        int m9823d = this.auL.m9823d(Integer.valueOf(i2));
        if (!z) {
            int i3 = i2 + m9823d;
            while (m9823d < this.auL.size() && i3 >= this.auL.m9824gU(m9823d).intValue()) {
                i3++;
                m9823d++;
            }
        }
        return m9823d;
    }
}
