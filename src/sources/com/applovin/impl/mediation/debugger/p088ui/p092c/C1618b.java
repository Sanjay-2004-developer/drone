package com.applovin.impl.mediation.debugger.p088ui.p092c;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import com.applovin.impl.mediation.debugger.p083b.p086c.C1600a;
import com.applovin.impl.mediation.debugger.p083b.p086c.C1601b;
import com.applovin.impl.mediation.debugger.p083b.p086c.C1602c;
import com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1619a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1623e;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.C1798g;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.C1872R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.impl.mediation.debugger.ui.c.b */
/* loaded from: classes.dex */
public class C1618b extends AbstractViewOnClickListenerC1622d {
    private final C1601b arV;
    private List<C1621c> asc;
    private final List<C1621c> asd;
    private final List<C1621c> ase;
    private final List<C1621c> asf;
    private final List<C1621c> asg;
    private SpannedString ash;

    /* renamed from: com.applovin.impl.mediation.debugger.ui.c.b$a */
    public enum a {
        INTEGRATIONS,
        PERMISSIONS,
        CONFIGURATION,
        DEPENDENCIES,
        TEST_ADS,
        COUNT
    }

    public String toString() {
        return "MediatedNetworkListAdapter{}";
    }

    C1618b(C1601b c1601b, Context context) {
        super(context);
        this.arV = c1601b;
        if (c1601b.m7840vl() == C1601b.a.INVALID_INTEGRATION) {
            SpannableString spannableString = new SpannableString("Tap for more information");
            spannableString.setSpan(new AbsoluteSizeSpan(12, true), 0, spannableString.length(), 33);
            this.ash = new SpannedString(spannableString);
        } else {
            this.ash = new SpannedString("");
        }
        this.asc = m7991wJ();
        this.asd = m7997x(c1601b.m7829vB());
        this.ase = m7995wN();
        this.asf = m7998y(c1601b.m7830vC());
        this.asg = m7996wO();
        notifyDataSetChanged();
    }

    /* renamed from: wA */
    public C1601b m8001wA() {
        return this.arV;
    }

    /* renamed from: wI */
    public void m8002wI() {
        this.asc = m7991wJ();
    }

    /* renamed from: a */
    public boolean m8000a(C1619a c1619a) {
        return c1619a.m8003wP() == a.TEST_ADS.ordinal() && c1619a.m8004wQ() == this.asg.size() - 1;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: tM */
    protected int mo6758tM() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: gg */
    protected int mo6752gg(int i2) {
        if (i2 == a.INTEGRATIONS.ordinal()) {
            return this.asc.size();
        }
        if (i2 == a.PERMISSIONS.ordinal()) {
            return this.asd.size();
        }
        if (i2 == a.CONFIGURATION.ordinal()) {
            return this.ase.size();
        }
        if (i2 == a.DEPENDENCIES.ordinal()) {
            return this.asf.size();
        }
        return this.asg.size();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: gh */
    protected C1621c mo6753gh(int i2) {
        if (i2 == a.INTEGRATIONS.ordinal()) {
            return new C1623e("INTEGRATIONS");
        }
        if (i2 == a.PERMISSIONS.ordinal()) {
            return new C1623e("PERMISSIONS");
        }
        if (i2 == a.CONFIGURATION.ordinal()) {
            return new C1623e("CONFIGURATION");
        }
        if (i2 == a.DEPENDENCIES.ordinal()) {
            return new C1623e("DEPENDENCIES");
        }
        return new C1623e("TEST ADS");
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: gi */
    protected List<C1621c> mo6754gi(int i2) {
        if (i2 == a.INTEGRATIONS.ordinal()) {
            return this.asc;
        }
        if (i2 == a.PERMISSIONS.ordinal()) {
            return this.asd;
        }
        if (i2 == a.CONFIGURATION.ordinal()) {
            return this.ase;
        }
        if (i2 == a.DEPENDENCIES.ordinal()) {
            return this.asf;
        }
        return this.asg;
    }

    /* renamed from: wJ */
    private List<C1621c> m7991wJ() {
        ArrayList arrayList = new ArrayList(3);
        CollectionUtils.addObjectIfExists(m7992wK(), arrayList);
        CollectionUtils.addObjectIfExists(m7993wL(), arrayList);
        CollectionUtils.addObjectIfExists(m7994wM(), arrayList);
        return arrayList;
    }

    /* renamed from: wK */
    private C1621c m7992wK() {
        C1621c.a m8022bP = C1621c.m8010wW().m8021bO("SDK").m8022bP(this.arV.getSdkVersion());
        if (TextUtils.isEmpty(this.arV.getSdkVersion())) {
            m8022bP.m8025gk(m7986aB(this.arV.m7843vo())).m8028gn(m7988aD(this.arV.m7843vo()));
        }
        return m8022bP.m8029wX();
    }

    /* renamed from: wL */
    private C1621c m7993wL() {
        C1621c.a m8022bP = C1621c.m8010wW().m8021bO("Adapter").m8022bP(this.arV.getAdapterVersion());
        if (TextUtils.isEmpty(this.arV.getAdapterVersion())) {
            m8022bP.m8025gk(m7986aB(this.arV.m7844vp())).m8028gn(m7988aD(this.arV.m7844vp()));
        }
        return m8022bP.m8029wX();
    }

    /* renamed from: wM */
    private C1621c m7994wM() {
        if (this.arV.m7832vE()) {
            return null;
        }
        return C1621c.m8010wW().m8021bO("Initialization Status").m8022bP(m7990gj(this.arV.m7841vm())).m8018aF(false).m8029wX();
    }

    /* renamed from: x */
    private List<C1621c> m7997x(List<C1602c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            for (C1602c c1602c : list) {
                arrayList.add(m7985a(c1602c.getName(), c1602c.m7860vj(), c1602c.m7861vk(), true));
            }
        }
        return arrayList;
    }

    /* renamed from: wN */
    private List<C1621c> m7995wN() {
        ArrayList arrayList = new ArrayList(1);
        if (this.arV.m7831vD()) {
            arrayList.add(m7985a("Java 8", "For optimal performance, please enable Java 8 support. See: https://dash.applovin.com/documentation/mediation/android/getting-started/integration", C1760n.m9061CI(), true));
        }
        return arrayList;
    }

    /* renamed from: y */
    private List<C1621c> m7998y(List<C1600a> list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            for (C1600a c1600a : list) {
                arrayList.add(m7985a(c1600a.getName(), c1600a.m7819vj(), c1600a.m7820vk(), true));
            }
        }
        return arrayList;
    }

    /* renamed from: wO */
    private List<C1621c> m7996wO() {
        ArrayList arrayList = new ArrayList(3);
        if (StringUtils.isValidString(this.arV.m7834vG())) {
            arrayList.add(C1621c.m8009a(C1621c.b.DETAIL).m8021bO(this.arV.m7834vG()).m8029wX());
        }
        if (this.arV.m7842vn() == C1601b.b.NOT_SUPPORTED) {
            return arrayList;
        }
        if (this.arV.m7851vw() != null) {
            arrayList.add(m7999z(this.arV.m7851vw()));
        }
        if (this.arV.m7835vH()) {
            arrayList.add(m7985a("Not an Age Restricted User", "Test mode requires Age Restricted User (COPPA) to be set to false.", !AppLovinPrivacySettings.isAgeRestrictedUser(this.f5604E) && AppLovinPrivacySettings.isAgeRestrictedUserSet(this.f5604E), false));
        }
        arrayList.add(m7984a(this.arV.m7842vn()));
        return arrayList;
    }

    /* renamed from: z */
    private C1621c m7999z(List<String> list) {
        return C1621c.m8010wW().m8021bO("Region/VPN Required").m8022bP(CollectionUtils.implode(list, ", ", list.size())).m8029wX();
    }

    /* renamed from: a */
    private C1621c m7984a(C1601b.b bVar) {
        C1621c.a m8010wW = C1621c.m8010wW();
        if (bVar == C1601b.b.READY) {
            m8010wW.m8030y(this.f5604E);
        }
        return m8010wW.m8021bO("Test Mode").m8022bP(bVar.m7857vO()).m8027gm(bVar.m7858vP()).m8023bQ("Restart Required").m8024bR(bVar.m7859vQ()).m8018aF(true).m8029wX();
    }

    /* renamed from: a */
    private C1621c m7985a(String str, String str2, boolean z, boolean z2) {
        return C1621c.m8009a(z ? C1621c.b.RIGHT_DETAIL : C1621c.b.DETAIL).m8021bO(str).m8020b(z ? null : this.ash).m8023bQ("Instructions").m8024bR(str2).m8025gk(z ? C1872R.drawable.applovin_ic_check_mark_bordered : m7987aC(z2)).m8028gn(z ? C1798g.m9647a(C1872R.color.applovin_sdk_checkmarkColor, this.f5604E) : m7989aE(z2)).m8018aF(!z).m8029wX();
    }

    /* renamed from: aB */
    private int m7986aB(boolean z) {
        return z ? C1872R.drawable.applovin_ic_check_mark_bordered : C1872R.drawable.applovin_ic_x_mark;
    }

    /* renamed from: aC */
    private int m7987aC(boolean z) {
        return z ? C1872R.drawable.applovin_ic_x_mark : C1872R.drawable.applovin_ic_warning;
    }

    /* renamed from: aD */
    private int m7988aD(boolean z) {
        return C1798g.m9647a(z ? C1872R.color.applovin_sdk_checkmarkColor : C1872R.color.applovin_sdk_xmarkColor, this.f5604E);
    }

    /* renamed from: aE */
    private int m7989aE(boolean z) {
        return C1798g.m9647a(z ? C1872R.color.applovin_sdk_xmarkColor : C1872R.color.applovin_sdk_warningColor, this.f5604E);
    }

    /* renamed from: gj */
    private String m7990gj(int i2) {
        return (MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS.getCode() == i2 || MaxAdapter.InitializationStatus.INITIALIZED_UNKNOWN.getCode() == i2 || MaxAdapter.InitializationStatus.DOES_NOT_APPLY.getCode() == i2) ? "Initialized" : MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() == i2 ? "Failure" : MaxAdapter.InitializationStatus.INITIALIZING.getCode() == i2 ? "Initializing..." : "Not Initialized";
    }
}
