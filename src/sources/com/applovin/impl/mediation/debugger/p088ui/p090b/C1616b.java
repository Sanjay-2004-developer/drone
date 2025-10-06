package com.applovin.impl.mediation.debugger.p088ui.p090b;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.mediation.debugger.C1588a;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1592a;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1593b;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1594c;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1596e;
import com.applovin.impl.mediation.debugger.p083b.p085b.C1598a;
import com.applovin.impl.mediation.debugger.p083b.p085b.C1599b;
import com.applovin.impl.mediation.debugger.p083b.p086c.C1601b;
import com.applovin.impl.mediation.debugger.p088ui.p090b.p091a.C1614a;
import com.applovin.impl.mediation.debugger.p088ui.p090b.p091a.C1615b;
import com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1623e;
import com.applovin.impl.privacy.C1645a;
import com.applovin.impl.privacy.p098a.C1649d;
import com.applovin.impl.privacy.p099b.C1658c;
import com.applovin.impl.sdk.C1752f;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1798g;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C1872R;
import com.ironsource.sdk.constants.C7199b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* renamed from: com.applovin.impl.mediation.debugger.ui.b.b */
/* loaded from: classes.dex */
public class C1616b extends AbstractViewOnClickListenerC1622d implements AppLovinCommunicatorSubscriber, C1588a.a {
    private final AtomicBoolean akD;
    private String apL;
    private List<C1592a> aqQ;
    private List<C1592a> aqR;
    private List<C1599b> aqS;
    private String aqT;
    private String aqU;
    private Boolean aqV;
    private boolean aqW;
    private final StringBuilder aqX;
    private boolean aqY;
    private List<C1601b> aqZ;
    private List<C1601b> ara;
    private List<C1601b> arb;
    private List<C1594c> arc;
    private List<C1594c> ard;
    private List<C1601b> are;
    private List<C1621c> arf;
    private List<C1621c> arg;
    private List<C1621c> arh;
    private List<C1621c> ari;
    private List<C1621c> arj;
    private List<C1621c> ark;
    private List<C1621c> arl;
    private C1760n sdk;

    /* renamed from: com.applovin.impl.mediation.debugger.ui.b.b$a */
    public enum a {
        AD_UNITS,
        SELECT_LIVE_NETWORKS,
        SELECT_TEST_MODE_NETWORKS,
        INITIALIZATION_AD_UNITS,
        COUNT
    }

    /* renamed from: com.applovin.impl.mediation.debugger.ui.b.b$b */
    private enum b {
        SUCCESS,
        WARNING,
        ERROR
    }

    /* renamed from: com.applovin.impl.mediation.debugger.ui.b.b$c */
    public enum c {
        SDK_VERSION,
        PLUGIN_VERSION,
        AD_REVIEW_VERSION,
        CONSENT_FLOW_TYPE,
        GOOGLE_UMP_SDK,
        PRIVACY_POLICY_URL,
        TERMS_OF_SERVICE_URL,
        APP_ADS_TXT
    }

    /* renamed from: com.applovin.impl.mediation.debugger.ui.b.b$d */
    public enum d {
        CMP,
        NETWORK_CONSENT_STATUSES,
        IS_AGE_RESTRICTED_USER,
        DO_NOT_SELL,
        COUNT
    }

    /* renamed from: com.applovin.impl.mediation.debugger.ui.b.b$e */
    public enum e {
        APP_INFO,
        MAX,
        PRIVACY,
        ADS,
        INCOMPLETE_NETWORKS,
        COMPLETED_NETWORKS,
        MISSING_NETWORKS,
        COUNT
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "MediationDebuggerListAdapter";
    }

    public C1616b(Context context) {
        super(context);
        this.aqX = new StringBuilder("");
        this.akD = new AtomicBoolean();
        this.aqY = false;
        this.aqZ = new ArrayList();
        this.ara = new ArrayList();
        this.arb = new ArrayList();
        this.arc = new ArrayList();
        this.ard = new ArrayList();
        this.are = new ArrayList();
        this.arf = new ArrayList();
        this.arg = new ArrayList();
        this.arh = new ArrayList();
        this.ari = new ArrayList();
        this.arj = new ArrayList();
        this.ark = new ArrayList();
        this.arl = new ArrayList();
    }

    public boolean isInitialized() {
        return this.akD.get();
    }

    /* renamed from: wh */
    public boolean m7974wh() {
        return this.aqY;
    }

    /* renamed from: az */
    public void m7972az(boolean z) {
        this.aqY = z;
    }

    public C1760n getSdk() {
        return this.sdk;
    }

    /* renamed from: wi */
    public List<C1592a> m7975wi() {
        return this.aqQ;
    }

    /* renamed from: wj */
    public List<C1592a> m7976wj() {
        return this.aqR;
    }

    /* renamed from: wk */
    public String m7977wk() {
        return this.aqT;
    }

    /* renamed from: vQ */
    public String m7973vQ() {
        return this.apL;
    }

    /* renamed from: wl */
    public List<C1594c> m7978wl() {
        return this.arc;
    }

    /* renamed from: wm */
    public List<C1594c> m7979wm() {
        return this.ard;
    }

    /* renamed from: wn */
    public List<C1601b> m7980wn() {
        return this.are;
    }

    /* renamed from: wo */
    public String m7981wo() {
        return this.aqX.toString();
    }

    /* renamed from: a */
    public void m7971a(List<C1601b> list, List<C1592a> list2, List<C1592a> list3, List<C1599b> list4, String str, String str2, String str3, Boolean bool, boolean z, C1760n c1760n) {
        this.sdk = c1760n;
        this.aqQ = list2;
        this.aqR = list3;
        this.aqS = list4;
        this.aqT = str;
        this.apL = str2;
        this.aqU = str3;
        this.aqV = bool;
        this.aqW = z;
        if (list != null && this.akD.compareAndSet(false, true)) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10033f("MediationDebuggerListAdapter", "Populating networks...");
            }
            c1760n.m9150Cm().m8336F(list);
            m7954t(list);
            m7955u(list2);
            m7957v(this.ara);
            this.arf.addAll(m7961wq());
            this.arg.addAll(m7962wr());
            this.arh.addAll(m7963ws());
            this.ari.addAll(m7964wt());
            this.arj = m7959w(this.aqZ);
            this.ark = m7959w(this.ara);
            this.arl = m7959w(this.arb);
            ArrayList arrayList = new ArrayList(3);
            arrayList.add("privacy_setting_updated");
            arrayList.add("network_sdk_version_updated");
            arrayList.add("live_networks_updated");
            arrayList.add("test_mode_networks_updated");
            AppLovinCommunicator.getInstance(this.f5604E).subscribe(this, arrayList);
            m7960wp();
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mediation.debugger.ui.b.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1616b.this.notifyDataSetChanged();
            }
        });
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: tM */
    protected int mo6758tM() {
        return e.COUNT.ordinal();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: gg */
    protected int mo6752gg(int i2) {
        if (i2 == e.APP_INFO.ordinal()) {
            return this.arf.size();
        }
        if (i2 == e.MAX.ordinal()) {
            return this.arg.size();
        }
        if (i2 == e.PRIVACY.ordinal()) {
            return this.arh.size();
        }
        if (i2 == e.ADS.ordinal()) {
            return this.ari.size();
        }
        if (i2 == e.INCOMPLETE_NETWORKS.ordinal()) {
            return this.arj.size();
        }
        if (i2 == e.COMPLETED_NETWORKS.ordinal()) {
            return this.ark.size();
        }
        return this.arl.size();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: gh */
    protected C1621c mo6753gh(int i2) {
        if (i2 == e.APP_INFO.ordinal()) {
            return new C1623e("APP INFO");
        }
        if (i2 == e.MAX.ordinal()) {
            return new C1623e("MAX");
        }
        if (i2 == e.PRIVACY.ordinal()) {
            return new C1623e("PRIVACY");
        }
        if (i2 == e.ADS.ordinal()) {
            return new C1623e("ADS");
        }
        if (i2 == e.INCOMPLETE_NETWORKS.ordinal()) {
            return new C1623e("INCOMPLETE SDK INTEGRATIONS");
        }
        if (i2 == e.COMPLETED_NETWORKS.ordinal()) {
            return new C1623e("COMPLETED SDK INTEGRATIONS");
        }
        return new C1623e("MISSING SDK INTEGRATIONS");
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: gi */
    protected List<C1621c> mo6754gi(int i2) {
        if (i2 == e.APP_INFO.ordinal()) {
            return this.arf;
        }
        if (i2 == e.MAX.ordinal()) {
            return this.arg;
        }
        if (i2 == e.PRIVACY.ordinal()) {
            return this.arh;
        }
        if (i2 == e.ADS.ordinal()) {
            return this.ari;
        }
        if (i2 == e.INCOMPLETE_NETWORKS.ordinal()) {
            return this.arj;
        }
        if (i2 == e.COMPLETED_NETWORKS.ordinal()) {
            return this.ark;
        }
        return this.arl;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("privacy_setting_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.arh = m7963ws();
            m8037wZ();
            return;
        }
        if ("network_sdk_version_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.arj = m7959w(this.aqZ);
            this.ark = m7959w(this.ara);
            m8037wZ();
        } else if ("live_networks_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.ari = m7956v(m7951b((List<String>) appLovinCommunicatorMessage.getMessageData().getStringArrayList("live_networks"), true), null);
            m8037wZ();
        } else if ("test_mode_networks_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.ari = m7956v(null, m7951b((List<String>) appLovinCommunicatorMessage.getMessageData().getStringArrayList("test_mode_networks"), false));
            m8037wZ();
        }
    }

    @Override // com.applovin.impl.mediation.debugger.C1588a.a
    /* renamed from: a */
    public void mo7755a(C1598a c1598a, String str) {
        C1599b c1599b;
        String m7946a;
        b m7950b;
        ArrayList arrayList = new ArrayList();
        for (C1599b c1599b2 : this.aqS) {
            List<C1599b> list = c1598a.m7808va().get(c1599b2.m7812vd());
            if (list == null || !list.contains(c1599b2)) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10036i("MediationDebuggerListAdapter", str + " is missing a required entry: " + c1599b2.m7815vg());
                }
                arrayList.add(c1599b2);
            }
        }
        if (arrayList.isEmpty()) {
            m7946a = "All required entries found at " + str + ".";
            m7950b = b.SUCCESS;
        } else {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    c1599b = (C1599b) it.next();
                    if (c1599b.m7811vc()) {
                        break;
                    }
                } else {
                    c1599b = null;
                    break;
                }
            }
            if (c1599b != null) {
                m7946a = m7946a(C1588a.b.MISSING_APPLOVIN_ENTRIES, str, c1599b.m7815vg());
                m7950b = m7950b(C1588a.b.MISSING_APPLOVIN_ENTRIES);
            } else {
                m7946a = m7946a(C1588a.b.MISSING_NON_APPLOVIN_ENTRIES, str, null);
                m7950b = m7950b(C1588a.b.MISSING_NON_APPLOVIN_ENTRIES);
            }
        }
        this.arg.add(m7945a(m7946a, m7950b));
        m8037wZ();
    }

    @Override // com.applovin.impl.mediation.debugger.C1588a.a
    /* renamed from: b */
    public void mo7756b(C1588a.b bVar, String str) {
        if (bVar == C1588a.b.DEVELOPER_URI_NOT_FOUND) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("MediationDebuggerListAdapter", "Developer URI was not found; app-ads.txt row will not show on the mediation debugger");
                return;
            }
            return;
        }
        this.arg.add(m7945a(m7946a(bVar, str, null), m7950b(bVar)));
        m8037wZ();
    }

    /* renamed from: wp */
    private void m7960wp() {
        Map<String, String> m9912a;
        StringBuilder sb = new StringBuilder("\n========== MEDIATION DEBUGGER ==========");
        sb.append("\n========== APP INFO ==========");
        sb.append("\nDev Build - " + AbstractC1812u.m9946b(this.f5604E, this.sdk));
        sb.append("\nTest Mode - ".concat(this.sdk.m9133CE().isEnabled() ? C7199b.f17741r : "disabled"));
        if (this.sdk.m9112BV() != null) {
            sb.append("\nTarget SDK - " + this.sdk.m9111BU().m9513Ej().m9520Es());
        } else {
            sb.append("\nTarget SDK - " + this.sdk.m9110BS().m9443Db().get("target_sdk"));
        }
        sb.append("\n========== MAX ==========");
        String str = AppLovinSdk.VERSION;
        String str2 = (String) this.sdk.m9165a(C1709b.aOD);
        String version = C1752f.getVersion();
        sb.append("\nSDK Version - " + str);
        StringBuilder sb2 = new StringBuilder("\nPlugin Version - ");
        if (!StringUtils.isValidString(str2)) {
            str2 = "None";
        }
        sb2.append(str2);
        sb.append(sb2.toString());
        StringBuilder sb3 = new StringBuilder("\nAd Review Version - ");
        if (!StringUtils.isValidString(version)) {
            version = "Disabled";
        }
        sb3.append(version);
        sb.append(sb3.toString());
        if (this.sdk.m9122Bs() && (m9912a = AbstractC1812u.m9912a(this.sdk.getSettings())) != null) {
            String str3 = m9912a.get("UnityVersion");
            StringBuilder sb4 = new StringBuilder("\nUnity Version - ");
            sb4.append(StringUtils.isValidString(str3) ? str3 : "None");
            sb.append(sb4.toString());
        }
        sb.append("\n========== PRIVACY ==========");
        sb.append(C1645a.m8242A(this.f5604E));
        sb.append(this.sdk.m9149Cl().m8273uI());
        sb.append("\n========== CMP (CONSENT MANAGEMENT PLATFORM) ==========");
        sb.append(this.sdk.m9150Cm().m8337uI());
        sb.append("\n========== NETWORK CONSENT STATUSES ==========");
        Iterator<C1658c> it = this.sdk.m9150Cm().m8335Au().iterator();
        while (it.hasNext()) {
            sb.append(it.next().m8343uI());
        }
        sb.append("\n========== NETWORKS ==========");
        Iterator<C1601b> it2 = this.ara.iterator();
        while (it2.hasNext()) {
            m7948a(sb, it2.next().m7837vJ());
        }
        Iterator<C1601b> it3 = this.aqZ.iterator();
        while (it3.hasNext()) {
            m7948a(sb, it3.next().m7837vJ());
        }
        sb.append("\n========== AD UNITS ==========");
        Iterator<C1592a> it4 = this.aqQ.iterator();
        while (it4.hasNext()) {
            m7948a(sb, it4.next().m7786uI());
        }
        sb.append("\n========== END ==========");
        C1820x.m10019D("MediationDebuggerListAdapter", sb.toString());
        this.aqX.append(sb.toString());
    }

    /* renamed from: a */
    private void m7948a(StringBuilder sb, String str) {
        String sb2 = sb.toString();
        if (sb2.length() + str.length() >= ((Integer) this.sdk.m9165a(C1709b.aKy)).intValue()) {
            C1820x.m10019D("MediationDebuggerListAdapter", sb2);
            this.aqX.append(sb2);
            sb.setLength(1);
        }
        sb.append(str);
    }

    /* renamed from: t */
    private void m7954t(List<C1601b> list) {
        for (C1601b c1601b : list) {
            if (!c1601b.m7846vr()) {
                if (c1601b.m7840vl() == C1601b.a.INCOMPLETE_INTEGRATION || c1601b.m7840vl() == C1601b.a.INVALID_INTEGRATION) {
                    this.aqZ.add(c1601b);
                } else if (c1601b.m7840vl() == C1601b.a.COMPLETE) {
                    this.ara.add(c1601b);
                } else if (c1601b.m7840vl() == C1601b.a.MISSING) {
                    this.arb.add(c1601b);
                }
            }
        }
    }

    /* renamed from: u */
    private void m7955u(List<C1592a> list) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator<C1592a> it = list.iterator();
        while (it.hasNext()) {
            C1593b m7784uG = it.next().m7784uG();
            Iterator<C1596e> it2 = m7784uG.m7791uL().iterator();
            while (it2.hasNext()) {
                hashSet.add(it2.next().m7799uR());
            }
            Iterator<C1596e> it3 = m7784uG.m7792uM().iterator();
            while (it3.hasNext()) {
                hashSet2.add(it3.next().m7799uR());
            }
        }
        this.arc = new ArrayList(hashSet);
        this.ard = new ArrayList(hashSet2);
        Collections.sort(this.arc);
        Collections.sort(this.ard);
    }

    /* renamed from: v */
    private void m7957v(List<C1601b> list) {
        for (C1601b c1601b : list) {
            if (c1601b.m7842vn() == C1601b.b.READY) {
                this.are.add(c1601b);
            }
        }
    }

    /* renamed from: wq */
    private List<C1621c> m7961wq() {
        String str;
        ArrayList arrayList = new ArrayList(7);
        try {
            str = this.f5604E.getPackageManager().getPackageInfo(this.f5604E.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            str = null;
        }
        arrayList.add(C1621c.m8010wW().m8021bO("Package Name").m8022bP(this.f5604E.getPackageName()).m8029wX());
        C1621c.a m8021bO = C1621c.m8010wW().m8021bO("App Version");
        if (!StringUtils.isValidString(str)) {
            str = "None";
        }
        arrayList.add(m8021bO.m8022bP(str).m8029wX());
        arrayList.add(C1621c.m8010wW().m8021bO("OS").m8022bP(AbstractC1812u.m9875LB()).m8029wX());
        arrayList.add(C1621c.m8010wW().m8021bO("Account").m8022bP(StringUtils.isValidString(this.aqU) ? this.aqU : "None").m8029wX());
        arrayList.add(C1621c.m8010wW().m8021bO("Mediation Provider").m8022bP(StringUtils.isValidString(this.sdk.getMediationProvider()) ? this.sdk.getMediationProvider() : "None").m8029wX());
        arrayList.add(C1621c.m8010wW().m8021bO("OM SDK Version").m8022bP(this.sdk.m9153Cp().getSdkVersion()).m8029wX());
        arrayList.add(m7949aA(C1760n.m9061CI()));
        if (this.aqV != null) {
            arrayList.add(C1621c.m8010wW().m8021bO("Google Families Policy").m8022bP(String.valueOf(this.aqV)).m8029wX());
        }
        return arrayList;
    }

    /* renamed from: wr */
    private List<C1621c> m7962wr() {
        Map<String, String> m9912a;
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(C1621c.m8010wW().m8021bO("SDK Version").m8022bP(AppLovinSdk.VERSION).m8029wX());
        String str = (String) this.sdk.m9165a(C1709b.aOD);
        C1621c.a m8021bO = C1621c.m8010wW().m8021bO("Plugin Version");
        if (!StringUtils.isValidString(str)) {
            str = "None";
        }
        arrayList.add(m8021bO.m8022bP(str).m8029wX());
        C1621c.a m8021bO2 = C1621c.m8010wW().m8021bO("Ad Review Version");
        String version = C1752f.getVersion();
        if (StringUtils.isValidString(version)) {
            String sdkKey = C1752f.getSdkKey();
            if (StringUtils.isValidString(sdkKey)) {
                if (sdkKey.equals(this.sdk.getSdkKey())) {
                    m8021bO2.m8022bP(version);
                } else {
                    StringBuilder sb = new StringBuilder("MAX Ad Review integrated with wrong SDK key. Please check that your ");
                    sb.append(this.sdk.m9122Bs() ? "SDK key is downloaded" : "Gradle plugin snippet is integrated");
                    sb.append(" from the correct account.");
                    m7947a(m8021bO2, sb.toString());
                }
            } else {
                m8021bO2.m8022bP(version);
            }
        } else {
            m7947a(m8021bO2, "Integrating MAX Ad review is OPTIONAL. This feature gives developers unprecedented transparency into the creatives the users see in their apps.");
        }
        arrayList.add(m8021bO2.m8029wX());
        if (this.sdk.m9122Bs() && (m9912a = AbstractC1812u.m9912a(this.sdk.getSettings())) != null) {
            String str2 = m9912a.get("UnityVersion");
            arrayList.add(m7958w("Unity Version", StringUtils.isValidString(str2) ? str2 : "None"));
        }
        if (this.sdk.m9149Cl().isEnabled()) {
            arrayList.add(m7965wu());
            if (this.sdk.m9149Cl().m8275zX() == C1649d.a.UNIFIED) {
                arrayList.add(m7966wv());
            }
            arrayList.add(m7967ww());
            arrayList.add(m7968wx());
        }
        return arrayList;
    }

    /* renamed from: ws */
    private List<C1621c> m7963ws() {
        ArrayList arrayList = new ArrayList(d.COUNT.ordinal());
        arrayList.add(m7969wy());
        if (StringUtils.isValidString(this.sdk.m9150Cm().m8333As())) {
            arrayList.add(m7970wz());
        } else {
            arrayList.add(new C1615b(C1645a.m8249zP(), false, this.f5604E));
        }
        arrayList.add(new C1615b(C1645a.m8248zO(), true, this.f5604E));
        arrayList.add(new C1615b(C1645a.m8250zQ(), true, this.f5604E));
        return arrayList;
    }

    /* renamed from: wt */
    private List<C1621c> m7964wt() {
        boolean isEnabled = this.sdk.m9133CE().isEnabled();
        List<String> m8092xk = this.sdk.m9133CE().m8092xk();
        if (isEnabled) {
            return m7956v(null, m7951b(m8092xk, false));
        }
        return m7956v(m7951b(m8092xk, true), null);
    }

    /* renamed from: v */
    private List<C1621c> m7956v(String str, String str2) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(C1621c.m8010wW().m8021bO("View Ad Units (" + this.aqQ.size() + ")").m8030y(this.f5604E).m8018aF(true).m8029wX());
        arrayList.add(m7952bM(str));
        arrayList.add(m7953bN(str2));
        if (!this.aqR.isEmpty()) {
            arrayList.add(C1621c.m8010wW().m8021bO("Selective Init Ad Units (" + this.aqR.size() + ")").m8030y(this.f5604E).m8018aF(true).m8029wX());
        }
        return arrayList;
    }

    /* renamed from: w */
    private List<C1621c> m7959w(List<C1601b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<C1601b> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C1614a(it.next(), this.f5604E));
        }
        return arrayList;
    }

    /* renamed from: w */
    private C1621c m7958w(String str, String str2) {
        C1621c.a m8021bO = C1621c.m8010wW().m8021bO(str);
        if (StringUtils.isValidString(str2)) {
            m8021bO.m8022bP(str2);
        } else {
            m8021bO.m8025gk(C1872R.drawable.applovin_ic_x_mark);
            m8021bO.m8028gn(C1798g.m9647a(C1872R.color.applovin_sdk_xmarkColor, this.f5604E));
        }
        return m8021bO.m8029wX();
    }

    /* renamed from: a */
    private void m7947a(C1621c.a aVar, String str) {
        aVar.m8023bQ("MAX Ad Review").m8024bR(str).m8025gk(C1872R.drawable.applovin_ic_x_mark).m8028gn(C1798g.m9647a(C1872R.color.applovin_sdk_xmarkColor, this.f5604E)).m8018aF(true);
    }

    /* renamed from: bM */
    private C1621c m7952bM(String str) {
        C1621c.a m8010wW = C1621c.m8010wW();
        if (!this.sdk.m9133CE().isEnabled()) {
            m8010wW.m8030y(this.f5604E);
        }
        C1621c.a m8021bO = m8010wW.m8021bO((StringUtils.isValidString(str) ? "" : "Select ").concat("Live Network"));
        if (this.sdk.m9133CE().isEnabled()) {
            str = "Enable";
        }
        return m8021bO.m8022bP(str).m8027gm(-16776961).m8024bR("Ad loads are not supported while Test Mode is enabled. Please restart the app and make sure your GAID has not been enabled for test mode and that you are not on an emulator.").m8018aF(true).m8029wX();
    }

    /* renamed from: bN */
    private C1621c m7953bN(String str) {
        C1621c.a m8010wW = C1621c.m8010wW();
        if (this.sdk.m9133CE().isEnabled()) {
            m8010wW.m8030y(this.f5604E);
        }
        C1621c.a m8021bO = m8010wW.m8021bO((StringUtils.isValidString(str) ? "" : "Select ").concat("Test Mode Network"));
        if (!this.sdk.m9133CE().isEnabled()) {
            str = "Enable";
        }
        return m8021bO.m8022bP(str).m8027gm(-16776961).m8024bR("Please re-launch the app to enable test mode. This will allow the selection of test mode networks.").m8018aF(true).m8029wX();
    }

    /* renamed from: aA */
    private C1621c m7949aA(boolean z) {
        return C1621c.m8010wW().m8021bO("Java 8").m8025gk(z ? C1872R.drawable.applovin_ic_check_mark_bordered : C1872R.drawable.applovin_ic_x_mark).m8028gn(C1798g.m9647a(z ? C1872R.color.applovin_sdk_checkmarkColor : C1872R.color.applovin_sdk_xmarkColor, this.f5604E)).m8023bQ("Upgrade to Java 8").m8024bR("For optimal performance, please enable Java 8 support. This will be required in a future SDK release. See: https://dash.applovin.com/documentation/mediation/android/getting-started/integration").m8018aF(!z).m8029wX();
    }

    /* renamed from: wu */
    private C1621c m7965wu() {
        boolean z = this.sdk.m9149Cl().m8275zX() == C1649d.a.TERMS;
        return C1621c.m8009a(C1621c.b.DETAIL).m8021bO("Flow Type").m8022bP(z ? "MAX Terms Flow" : "MAX Terms and Privacy Policy Flow").m8025gk(z ? C1872R.drawable.applovin_ic_x_mark : C1872R.drawable.applovin_ic_check_mark_bordered).m8028gn(C1798g.m9647a(z ? C1872R.color.applovin_sdk_xmarkColor : C1872R.color.applovin_sdk_checkmarkColor, this.f5604E)).m8023bQ("MAX Terms Flow").m8024bR("MAX Terms Flow is deprecated and will be removed in a future SDK version. For more details, see:\nhttps://dash.applovin.com/documentation/mediation/android/getting-started/terms-and-privacy-policy-flow").m8018aF(z).m8029wX();
    }

    /* renamed from: wv */
    private C1621c m7966wv() {
        boolean hasSupportedCmp = this.sdk.m9151Cn().hasSupportedCmp();
        return C1621c.m8010wW().m8021bO("Google UMP SDK").m8025gk(hasSupportedCmp ? C1872R.drawable.applovin_ic_check_mark_bordered : C1872R.drawable.applovin_ic_x_mark).m8028gn(C1798g.m9647a(hasSupportedCmp ? C1872R.color.applovin_sdk_checkmarkColor : C1872R.color.applovin_sdk_xmarkColor, this.f5604E)).m8023bQ("Google UMP SDK").m8024bR("In order to use MAX Terms and Privacy Policy Flow, you must add the Google User Messaging Platform SDK as a dependency. For more details, see:\nhttps://dash.applovin.com/documentation/mediation/android/getting-started/terms-and-privacy-policy-flow\"").m8018aF(!hasSupportedCmp).m8029wX();
    }

    /* renamed from: ww */
    private C1621c m7967ww() {
        boolean z = this.sdk.m9149Cl().getPrivacyPolicyUri() != null;
        return C1621c.m8010wW().m8021bO("Privacy Policy URL").m8025gk(z ? C1872R.drawable.applovin_ic_check_mark_bordered : C1872R.drawable.applovin_ic_x_mark).m8028gn(C1798g.m9647a(z ? C1872R.color.applovin_sdk_checkmarkColor : C1872R.color.applovin_sdk_xmarkColor, this.f5604E)).m8018aF(true).m8029wX();
    }

    /* renamed from: wx */
    private C1621c m7968wx() {
        C1621c.a m8021bO = C1621c.m8010wW().m8021bO("Terms of Service URL");
        if (this.sdk.m9149Cl().getTermsOfServiceUri() != null) {
            m8021bO.m8025gk(C1872R.drawable.applovin_ic_check_mark_bordered);
            m8021bO.m8028gn(C1798g.m9647a(C1872R.color.applovin_sdk_checkmarkColor, this.f5604E));
            m8021bO.m8018aF(true);
        } else {
            m8021bO.m8022bP("None");
            m8021bO.m8018aF(false);
        }
        return m8021bO.m8029wX();
    }

    /* renamed from: a */
    private C1621c m7945a(String str, b bVar) {
        int i2;
        int m9647a;
        if (bVar == b.SUCCESS) {
            i2 = C1872R.drawable.applovin_ic_check_mark_bordered;
            m9647a = C1798g.m9647a(C1872R.color.applovin_sdk_checkmarkColor, this.f5604E);
        } else if (bVar == b.WARNING) {
            i2 = C1872R.drawable.applovin_ic_warning;
            m9647a = C1798g.m9647a(C1872R.color.applovin_sdk_warningColor, this.f5604E);
        } else {
            i2 = C1872R.drawable.applovin_ic_x_mark;
            m9647a = C1798g.m9647a(C1872R.color.applovin_sdk_xmarkColor, this.f5604E);
        }
        return C1621c.m8010wW().m8021bO("app-ads.txt").m8025gk(i2).m8028gn(m9647a).m8023bQ("app-ads.txt").m8024bR(str).m8018aF(true).m8029wX();
    }

    /* renamed from: wy */
    private C1621c m7969wy() {
        String m8329Am = this.sdk.m9150Cm().m8329Am();
        boolean isValidString = StringUtils.isValidString(m8329Am);
        C1621c.a m8009a = C1621c.m8009a(C1621c.b.DETAIL);
        m8009a.m8021bO("CMP (Consent Management Platform)");
        if (!isValidString) {
            m8329Am = "None";
        }
        m8009a.m8022bP(m8329Am);
        if (this.aqW) {
            m8009a.m8018aF(true);
            if (isValidString) {
                m8009a.m8030y(this.f5604E);
            } else {
                Integer m8330Ap = this.sdk.m9150Cm().m8330Ap();
                String str = "SharedPreferences value for key IABTCF_CmpSdkID is " + m8330Ap + ".";
                if (m8330Ap == null || m8330Ap.intValue() == 0) {
                    m8009a.m8024bR("No CMP found. " + str + "\n\nBy January 16, 2024, if you use Google AdMob or Google Ad Manager, you must also use a Google-certified CMP. Test your app in EEA and UK regions to ensure that this warning doesn't appear in those regions.\n\nFor more details, see:\nhttps://support.google.com/admob/answer/13554116");
                    boolean z = this.sdk.getConfiguration().getConsentFlowUserGeography() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
                    m8009a.m8025gk(z ? C1872R.drawable.applovin_ic_x_mark : C1872R.drawable.applovin_ic_warning);
                    m8009a.m8028gn(C1798g.m9647a(z ? C1872R.color.applovin_sdk_xmarkColor : C1872R.color.applovin_sdk_warningColor, this.f5604E));
                } else {
                    m8009a.m8024bR("Your integrated CMP might not be Google-certified. " + str + "\n\nBy January 16, 2024, if you use Google AdMob or Google Ad Manager, you must also use a Google-certified CMP. Test your app in EEA and UK regions to ensure that this warning doesn't appear in those regions.\n\nFor more details, see:\nhttps://support.google.com/admob/answer/13554116");
                    m8009a.m8025gk(C1872R.drawable.applovin_ic_warning);
                    m8009a.m8028gn(C1798g.m9647a(C1872R.color.applovin_sdk_warningColor, this.f5604E));
                }
            }
        }
        return m8009a.m8029wX();
    }

    /* renamed from: wz */
    private C1621c m7970wz() {
        return C1621c.m8010wW().m8021bO("Network Consent Statuses").m8030y(this.f5604E).m8018aF(true).m8029wX();
    }

    /* renamed from: a */
    private String m7946a(C1588a.b bVar, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "app-ads.txt URL";
        }
        int i2 = AnonymousClass1.arm[bVar.ordinal()];
        if (i2 == 1) {
            return "Could not retrieve developer website from the Play Store for this package name. Check back once this app has been published on the Play Store.";
        }
        if (i2 == 2) {
            return "Unable to find app-ads.txt file or parse entries of the file at " + str + ".\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt";
        }
        if (i2 != 3) {
            if (i2 != 4) {
                return "";
            }
            return "Text file at " + str + " is missing some of the suggested lines.\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt";
        }
        return "Text file at " + str + " is missing the required AppLovin line:\n\n" + str2 + "\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt";
    }

    /* renamed from: com.applovin.impl.mediation.debugger.ui.b.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] arm;

        static {
            int[] iArr = new int[C1588a.b.values().length];
            arm = iArr;
            try {
                iArr[C1588a.b.DEVELOPER_URI_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                arm[C1588a.b.APPADSTXT_NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                arm[C1588a.b.MISSING_APPLOVIN_ENTRIES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                arm[C1588a.b.MISSING_NON_APPLOVIN_ENTRIES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: b */
    private b m7950b(C1588a.b bVar) {
        int i2 = AnonymousClass1.arm[bVar.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            return b.ERROR;
        }
        if (i2 == 4) {
            return b.WARNING;
        }
        return b.ERROR;
    }

    /* renamed from: b */
    private String m7951b(List<String> list, boolean z) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (z) {
            for (C1594c c1594c : this.arc) {
                if (list.equals(c1594c.m7795uO())) {
                    return c1594c.getDisplayName();
                }
            }
            for (C1594c c1594c2 : this.ard) {
                if (list.equals(c1594c2.m7795uO())) {
                    return c1594c2.getDisplayName();
                }
            }
        } else {
            for (C1601b c1601b : this.are) {
                if (list.equals(Collections.singletonList(c1601b.getName()))) {
                    return c1601b.getDisplayName();
                }
            }
        }
        return UByte$$ExternalSyntheticBackport0.m29342m(",", list);
    }

    public String toString() {
        return "MediationDebuggerListAdapter{isInitialized=" + this.akD.get() + "}";
    }
}
