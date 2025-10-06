package com.applovin.impl.sdk;

import android.location.Location;
import android.location.LocationManager;
import android.provider.Settings;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1799h;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.sdk.w */
/* loaded from: classes.dex */
public class C1819w {
    private final LocationManager aFi = (LocationManager) C1760n.getApplicationContext().getSystemService("location");
    private double aFj;
    private double aFk;
    private long aFl;
    private final C1760n sdk;

    /* renamed from: Fl */
    public double m10017Fl() {
        return this.aFj;
    }

    /* renamed from: Fm */
    public double m10018Fm() {
        return this.aFk;
    }

    C1819w(C1760n c1760n) {
        this.sdk = c1760n;
    }

    /* renamed from: Fh */
    public boolean m10014Fh() {
        return C1799h.m9665d("android.permission.ACCESS_COARSE_LOCATION", C1760n.getApplicationContext());
    }

    /* renamed from: Fi */
    public boolean m10015Fi() {
        if (C1799h.m9655Lb()) {
            return this.aFi.isLocationEnabled();
        }
        return (C1799h.m9650KW() && Settings.Secure.getInt(C1760n.getApplicationContext().getContentResolver(), "location_mode", 0) == 0) ? false : true;
    }

    /* renamed from: Fj */
    public boolean m10016Fj() {
        if (this.sdk.getSettings().isLocationCollectionEnabled() && ((Boolean) this.sdk.m9165a(C1709b.aPk)).booleanValue() && m10014Fh()) {
            return m10013Fk() || this.aFl != 0;
        }
        return false;
    }

    /* renamed from: Fk */
    private boolean m10013Fk() {
        long millis = TimeUnit.MINUTES.toMillis(((Long) this.sdk.m9165a(C1709b.aPl)).longValue());
        if (this.aFl != 0 && System.currentTimeMillis() - this.aFl < millis) {
            return false;
        }
        Location m10012B = m10012B("gps", "android.permission.ACCESS_FINE_LOCATION");
        if (m10012B == null) {
            m10012B = m10012B("network", "android.permission.ACCESS_COARSE_LOCATION");
        }
        if (m10012B == null) {
            return false;
        }
        this.aFj = m10012B.getLatitude();
        this.aFk = m10012B.getLongitude();
        this.aFl = System.currentTimeMillis();
        return true;
    }

    /* renamed from: B */
    private Location m10012B(String str, String str2) {
        if (!C1799h.m9665d(str2, C1760n.getApplicationContext())) {
            return null;
        }
        try {
            return this.aFi.getLastKnownLocation(str);
        } catch (IllegalArgumentException e2) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("LocationManager", "Failed to retrieve location from " + str + ": device does not support this location provider.", e2);
            }
            return null;
        } catch (NullPointerException e3) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("LocationManager", "Failed to retrieve location from " + str + ": location provider is not available.", e3);
            }
            return null;
        } catch (SecurityException e4) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("LocationManager", "Failed to retrieve location from " + str + ": access denied.", e4);
            }
            return null;
        } catch (Throwable th) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("LocationManager", "Failed to retrieve location from " + str + ".", th);
            }
            return null;
        }
    }
}
