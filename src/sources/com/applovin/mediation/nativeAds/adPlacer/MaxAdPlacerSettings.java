package com.applovin.mediation.nativeAds.adPlacer;

import com.applovin.impl.sdk.C1820x;
import java.util.Set;
import java.util.TreeSet;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes.dex */
public class MaxAdPlacerSettings {
    public static final int MIN_REPEATING_INTERVAL = 2;
    private final Set<Integer> aYY = new TreeSet();
    private int aYZ = 0;
    private int aZa = 256;
    private int aZb = 4;
    private final String adUnitId;
    private String amN;

    public MaxAdPlacerSettings(String str) {
        this.adUnitId = str;
    }

    public String getAdUnitId() {
        return this.adUnitId;
    }

    public String getPlacement() {
        return this.amN;
    }

    public void setPlacement(String str) {
        this.amN = str;
    }

    public Set<Integer> getFixedPositions() {
        return this.aYY;
    }

    public int getRepeatingInterval() {
        return this.aYZ;
    }

    public int getMaxAdCount() {
        return this.aZa;
    }

    public void setMaxAdCount(int i2) {
        this.aZa = i2;
    }

    public int getMaxPreloadedAdCount() {
        return this.aZb;
    }

    public void setMaxPreloadedAdCount(int i2) {
        this.aZb = i2;
    }

    public void addFixedPosition(int i2) {
        this.aYY.add(Integer.valueOf(i2));
    }

    public void resetFixedPositions() {
        this.aYY.clear();
    }

    public void setRepeatingInterval(int i2) {
        if (i2 >= 2) {
            this.aYZ = i2;
            C1820x.m10019D("MaxAdPlacerSettings", "Repeating interval set to " + i2);
            return;
        }
        this.aYZ = 0;
        C1820x.m10021F("MaxAdPlacerSettings", "Repeating interval has been disabled, since it has been set to " + i2 + ", which is less than minimum value of 2");
    }

    public boolean isRepeatingEnabled() {
        return this.aYZ >= 2;
    }

    public boolean hasValidPositioning() {
        return !this.aYY.isEmpty() || isRepeatingEnabled();
    }

    public String toString() {
        return "MaxAdPlacerSettings{adUnitId='" + this.adUnitId + "', fixedPositions=" + this.aYY + ", repeatingInterval=" + this.aYZ + ", maxAdCount=" + this.aZa + ", maxPreloadedAdCount=" + this.aZb + AbstractJsonLexerKt.END_OBJ;
    }
}
