package com.applovin.impl.privacy.p099b;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.impl.mediation.debugger.p083b.p086c.C1601b;
import com.applovin.impl.privacy.p099b.C1658c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.p103c.C1712e;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.applovin.impl.privacy.b.b */
/* loaded from: classes.dex */
public class SharedPreferencesOnSharedPreferenceChangeListenerC1657b implements SharedPreferences.OnSharedPreferenceChangeListener {
    private String ayA;
    private String ayB;
    private String ayC;
    private final List<C1658c> ayD;
    private final SharedPreferences ayw;
    private Integer ayx;
    private Integer ayy;
    private Integer ayz;
    private final C1760n sdk;

    /* renamed from: Ap */
    public Integer m8330Ap() {
        return this.ayx;
    }

    /* renamed from: Aq */
    public Integer m8331Aq() {
        return this.ayy;
    }

    /* renamed from: Ar */
    public Integer m8332Ar() {
        return this.ayz;
    }

    /* renamed from: As */
    public String m8333As() {
        return this.ayA;
    }

    /* renamed from: At */
    public String m8334At() {
        return this.ayB;
    }

    /* renamed from: Au */
    public List<C1658c> m8335Au() {
        return this.ayD;
    }

    public SharedPreferencesOnSharedPreferenceChangeListenerC1657b(C1760n c1760n) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(C1760n.getApplicationContext());
        this.ayw = defaultSharedPreferences;
        this.ayD = new ArrayList();
        this.sdk = c1760n;
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        this.ayx = m8325cn(C1711d.aRu.getName());
        this.ayy = m8325cn(C1711d.aRv.getName());
        this.ayz = m8322An();
        this.ayA = (String) C1712e.m8721a((C1711d<Object>) C1711d.aRx, (Object) null, defaultSharedPreferences, false);
        this.ayB = (String) C1712e.m8721a((C1711d<Object>) C1711d.aRy, (Object) null, defaultSharedPreferences, false);
        this.ayC = (String) C1712e.m8721a((C1711d<Object>) C1711d.aRz, (Object) null, defaultSharedPreferences, false);
        m8326co(this.ayB);
    }

    /* renamed from: F */
    public void m8336F(List<C1601b> list) {
        Iterator<C1601b> it = list.iterator();
        while (it.hasNext()) {
            this.ayD.add(it.next().m7836vI());
        }
        m8327cp(this.ayC);
        m8328cq(this.ayB);
    }

    /* renamed from: Am */
    public String m8329Am() {
        return C1656a.m8321l(this.ayx);
    }

    /* renamed from: uI */
    public String m8337uI() {
        return m8324b("CMP Name", m8329Am()) + m8324b("CMP SDK ID", this.ayx) + m8324b("CMP SDK Version", this.ayy) + m8324b(C1711d.aRw.getName(), this.ayz) + m8324b(C1711d.aRx.getName(), this.ayA) + m8324b(C1711d.aRy.getName(), this.ayB);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str == null) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("TcfManager", "SharedPreferences are cleared - setting all stored TC data to null");
            }
            m8323Ao();
            return;
        }
        if (str.equals(C1711d.aRu.getName())) {
            this.ayx = m8325cn(str);
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.ayx);
            }
            this.sdk.m9124Bu();
            return;
        }
        if (str.equals(C1711d.aRv.getName())) {
            this.ayy = m8325cn(str);
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.ayy);
                return;
            }
            return;
        }
        if (str.equals(C1711d.aRw.getName())) {
            this.ayz = m8322An();
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.ayz);
                return;
            }
            return;
        }
        if (str.equals(C1711d.aRx.getName())) {
            this.ayA = (String) C1712e.m8722a(str, (Object) null, String.class, sharedPreferences);
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("TcfManager", "SharedPreference entry updated - key: " + str + ", value: " + this.ayA);
            }
            this.sdk.m9124Bu();
            return;
        }
        if (str.equals(C1711d.aRy.getName())) {
            this.ayB = (String) C1712e.m8722a(str, (Object) null, String.class, sharedPreferences);
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.ayB);
            }
            m8326co(this.ayB);
            m8328cq(this.ayB);
            return;
        }
        if (str.equals(C1711d.aRz.getName())) {
            this.ayC = (String) C1712e.m8722a(str, (Object) null, String.class, sharedPreferences);
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.ayC);
            }
            m8327cp(this.ayC);
            return;
        }
        if (str.equals(C1711d.aRA.getName())) {
            String str2 = (String) C1712e.m8722a(str, (Object) null, String.class, sharedPreferences);
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str2);
                return;
            }
            return;
        }
        if (str.equals(C1711d.aRB.getName())) {
            String str3 = (String) C1712e.m8722a(str, (Object) null, String.class, sharedPreferences);
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str3);
                return;
            }
            return;
        }
        if (str.equals(C1711d.aRC.getName())) {
            String str4 = (String) C1712e.m8722a(str, (Object) null, String.class, sharedPreferences);
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str4);
                return;
            }
            return;
        }
        if (str.contains("IABTCF_PublisherRestrictions")) {
            String str5 = (String) C1712e.m8722a(str, (Object) null, String.class, sharedPreferences);
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str5);
            }
        }
    }

    /* renamed from: cn */
    private Integer m8325cn(String str) {
        if (this.ayw.contains(str)) {
            Integer num = (Integer) C1712e.m8723a(str, null, Integer.class, this.ayw, false);
            if (num != null) {
                return num;
            }
            Long l2 = (Long) C1712e.m8723a(str, null, Long.class, this.ayw, false);
            if (l2 != null && l2.longValue() >= -2147483648L && l2.longValue() <= 2147483647L) {
                return Integer.valueOf(l2.intValue());
            }
            String str2 = (String) C1712e.m8723a(str, null, String.class, this.ayw, false);
            if (str2 != null) {
                if (StringUtils.isNumeric(str2)) {
                    return Integer.valueOf(Integer.parseInt(str2));
                }
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10036i("TcfManager", "String value (" + str2 + ") for " + str + " is not numeric - storing value as null");
                }
            }
        }
        return null;
    }

    /* renamed from: An */
    private Integer m8322An() {
        String name = C1711d.aRw.getName();
        if (this.ayw.contains(name)) {
            Integer num = (Integer) C1712e.m8723a(name, null, Integer.class, this.ayw, false);
            if (num != null) {
                if (num.intValue() == 1 || num.intValue() == 0) {
                    return num;
                }
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10036i("TcfManager", "Integer value (" + num + ") for " + name + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Long l2 = (Long) C1712e.m8723a(name, null, Long.class, this.ayw, false);
            if (l2 != null) {
                if (l2.longValue() == 1 || l2.longValue() == 0) {
                    return Integer.valueOf(l2.intValue());
                }
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10036i("TcfManager", "Long value (" + l2 + ") for " + name + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Boolean bool = (Boolean) C1712e.m8723a(name, null, Boolean.class, this.ayw, false);
            if (bool != null) {
                return Integer.valueOf(bool.booleanValue() ? 1 : 0);
            }
            String str = (String) C1712e.m8723a(name, null, String.class, this.ayw, false);
            if (str != null) {
                if ("1".equals(str) || C7069a.f16126e.equals(str)) {
                    return 1;
                }
                if ("0".equals(str) || "false".equals(str)) {
                    return 0;
                }
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10036i("TcfManager", "String value (" + str + ") for " + name + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
        }
        return null;
    }

    /* renamed from: co */
    private void m8326co(String str) {
        C1820x.m10019D("TcfManager", "Attempting to update consent from Additional Consent string: " + str);
        Boolean m8350f = C1659d.m8350f(IronSourceConstants.RV_AUCTION_FAILED, str);
        if (m8350f != null) {
            if (m8350f.booleanValue()) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10033f("TcfManager", "Found AppLovin ID in the list of consented ATP IDs - setting user consent to true");
                }
                AppLovinPrivacySettings.setHasUserConsent(true, C1760n.getApplicationContext());
            } else {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10033f("TcfManager", "Could not find AppLovin ID in the list of consented ATP IDs - setting user consent to false");
                }
                AppLovinPrivacySettings.setHasUserConsent(false, C1760n.getApplicationContext());
            }
            this.sdk.m9124Bu();
            return;
        }
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("TcfManager", "AC string is not valid or AppLovin was not listed on the CMP flow - no consent update");
        }
    }

    /* renamed from: cp */
    private void m8327cp(String str) {
        if (str != null) {
            for (C1658c c1658c : this.ayD) {
                if (c1658c.m8338Av() == C1658c.a.TCF_VENDOR && c1658c.m8339Aw() != null) {
                    c1658c.m8342c(Boolean.valueOf(C1659d.m8349e(str, c1658c.m8339Aw().intValue() - 1)));
                }
            }
            return;
        }
        Iterator<C1658c> it = this.ayD.iterator();
        while (it.hasNext()) {
            it.next().m8342c(null);
        }
    }

    /* renamed from: cq */
    private void m8328cq(String str) {
        for (C1658c c1658c : this.ayD) {
            if (c1658c.m8338Av() == C1658c.a.ATP_NETWORK && c1658c.m8339Aw() != null) {
                c1658c.m8342c(C1659d.m8350f(c1658c.m8339Aw().intValue(), str));
            }
        }
    }

    /* renamed from: Ao */
    private void m8323Ao() {
        this.ayx = null;
        this.ayz = null;
        this.ayA = null;
        this.ayB = null;
        this.ayC = null;
        Iterator<C1658c> it = this.ayD.iterator();
        while (it.hasNext()) {
            it.next().m8342c(null);
        }
    }

    /* renamed from: b */
    private String m8324b(String str, Object obj) {
        StringBuilder sb = new StringBuilder("\n");
        sb.append(str);
        sb.append(" - ");
        sb.append(obj != null ? obj.toString() : "No value set");
        return sb.toString();
    }
}
