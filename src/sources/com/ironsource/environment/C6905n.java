package com.ironsource.environment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: com.ironsource.environment.n */
/* loaded from: classes3.dex */
public class C6905n {

    /* renamed from: A0 */
    public static final String f14761A0 = "diskFreeSize";

    /* renamed from: B0 */
    public static final String f14763B0 = "appOrientation";

    /* renamed from: C0 */
    public static final String f14765C0 = "asid";

    /* renamed from: D0 */
    public static final String f14767D0 = "deviceWidth";

    /* renamed from: E0 */
    public static final String f14769E0 = "deviceHeight";

    /* renamed from: F */
    public static final String f14770F = "auid";

    /* renamed from: F0 */
    public static final String f14771F0 = "displaySizeWidth";

    /* renamed from: G0 */
    public static final String f14773G0 = "displaySizeHeight";

    /* renamed from: H */
    public static final String f14774H = "omidV";

    /* renamed from: H0 */
    public static final String f14775H0 = "deviceScreenScale";

    /* renamed from: I */
    public static final String f14776I = "omidPV";

    /* renamed from: I0 */
    public static final String f14777I0 = "AID";

    /* renamed from: J */
    public static final String f14778J = "imm";

    /* renamed from: J0 */
    public static final String f14779J0 = "isLimitAdTrackingEnabled";

    /* renamed from: K */
    public static final String f14780K = "appOr";

    /* renamed from: K0 */
    public static final String f14781K0 = "unLocked";

    /* renamed from: L */
    public static final String f14782L = "sdkV";

    /* renamed from: L0 */
    public static final String f14783L0 = "deviceVolume";

    /* renamed from: M0 */
    public static final String f14785M0 = "immersiveMode";

    /* renamed from: N */
    public static final String f14786N = "pType";

    /* renamed from: N0 */
    public static final String f14787N0 = "simOperator";

    /* renamed from: O */
    public static final String f14788O = "simOp";

    /* renamed from: O0 */
    public static final String f14789O0 = "phoneType";

    /* renamed from: P */
    public static final String f14790P = "lUpdateT";

    /* renamed from: P0 */
    public static final String f14791P0 = "mcc";

    /* renamed from: Q */
    public static final String f14792Q = "fInstallT";

    /* renamed from: Q0 */
    public static final String f14793Q0 = "mnc";

    /* renamed from: R */
    public static final String f14794R = "dSizeW";

    /* renamed from: R0 */
    public static final String f14795R0 = "lastUpdateTime";

    /* renamed from: S */
    public static final String f14796S = "dSizeH";

    /* renamed from: S0 */
    public static final String f14797S0 = "appVersion";

    /* renamed from: T */
    public static final String f14798T = "cellNetT";

    /* renamed from: T0 */
    public static final String f14799T0 = "firstInstallTime";

    /* renamed from: U */
    public static final String f14800U = "vpn";

    /* renamed from: U0 */
    public static final String f14801U0 = "batteryLevel";

    /* renamed from: V0 */
    public static final String f14803V0 = "consent";

    /* renamed from: W */
    public static final String f14804W = "sdCrdAvail";

    /* renamed from: W0 */
    public static final String f14805W0 = "installerPackageName";

    /* renamed from: X */
    public static final String f14806X = "isCharge";

    /* renamed from: X0 */
    public static final String f14807X0 = "localTime";

    /* renamed from: Y */
    public static final String f14808Y = "chargeT";

    /* renamed from: Y0 */
    public static final String f14809Y0 = "clientTimestamp";

    /* renamed from: Z */
    public static final String f14810Z = "airM";

    /* renamed from: Z0 */
    public static final String f14811Z0 = "timezoneOffset";

    /* renamed from: a0 */
    public static final String f14813a0 = "onWhnPlugIn";

    /* renamed from: a1 */
    public static final String f14814a1 = "sdCardAvailable";

    /* renamed from: b0 */
    public static final String f14816b0 = "dRAM";

    /* renamed from: b1 */
    public static final String f14817b1 = "totalDeviceRAM";

    /* renamed from: c */
    public static final String f14818c = "appKey";

    /* renamed from: c0 */
    public static final String f14819c0 = "iPckgN";

    /* renamed from: c1 */
    public static final String f14820c1 = "isCharging";

    /* renamed from: d0 */
    public static final String f14822d0 = "tzOff";

    /* renamed from: d1 */
    public static final String f14823d1 = "chargingType";

    /* renamed from: e0 */
    public static final String f14825e0 = "cnaCDN";

    /* renamed from: e1 */
    public static final String f14826e1 = "airplaneMode";

    /* renamed from: f0 */
    public static final String f14828f0 = "applicationUserId";

    /* renamed from: f1 */
    public static final String f14829f1 = "stayOnWhenPluggedIn";

    /* renamed from: g0 */
    public static final String f14831g0 = "applicationKey";

    /* renamed from: g1 */
    public static final String f14832g1 = "SDKPluginType";

    /* renamed from: h0 */
    public static final String f14834h0 = "sessionDepthRV";

    /* renamed from: h1 */
    public static final String f14835h1 = "advertisingId";

    /* renamed from: i0 */
    public static final String f14837i0 = "sessionDepthIS";

    /* renamed from: i1 */
    public static final String f14838i1 = "advIdType";

    /* renamed from: j0 */
    public static final String f14840j0 = "sessionId";

    /* renamed from: j1 */
    public static final String f14841j1 = "applicationUserGender";

    /* renamed from: k0 */
    public static final String f14843k0 = "deviceOEM";

    /* renamed from: k1 */
    public static final String f14844k1 = "applicationUserAge";

    /* renamed from: l0 */
    public static final String f14846l0 = "deviceModel";

    /* renamed from: l1 */
    public static final String f14847l1 = "metadata";

    /* renamed from: m0 */
    public static final String f14849m0 = "deviceMake";

    /* renamed from: m1 */
    public static final String f14850m1 = "bundleId";

    /* renamed from: n0 */
    public static final String f14852n0 = "deviceIds[AID]";

    /* renamed from: n1 */
    public static final String f14853n1 = "omidVersion";

    /* renamed from: o0 */
    public static final String f14855o0 = "deviceOs";

    /* renamed from: o1 */
    public static final String f14856o1 = "omidPartnerVersion";

    /* renamed from: p0 */
    public static final String f14858p0 = "deviceOS";

    /* renamed from: p1 */
    public static final String f14859p1 = "chinaCDN";

    /* renamed from: q0 */
    public static final String f14861q0 = "deviceOSVersion";

    /* renamed from: r0 */
    public static final String f14864r0 = "deviceOSVersionFull";

    /* renamed from: r1 */
    public static final String f14865r1 = "metadata_";

    /* renamed from: s0 */
    public static final String f14867s0 = "deviceApiLevel";

    /* renamed from: s1 */
    private static final String f14868s1 = "Gpi";

    /* renamed from: t0 */
    public static final String f14870t0 = "SDKVersion";

    /* renamed from: t1 */
    private static final String f14871t1 = "blacklistedCampaigns";

    /* renamed from: u0 */
    public static final String f14873u0 = "MedSDKVersion";

    /* renamed from: u1 */
    private static final String f14874u1 = "biddingRVImpressions";

    /* renamed from: v0 */
    public static final String f14876v0 = "mobileCarrier";

    /* renamed from: v1 */
    private static final String f14877v1 = "biddingISImpressions";

    /* renamed from: w */
    public static final String f14878w = "bat";

    /* renamed from: w0 */
    public static final String f14879w0 = "connectionType";

    /* renamed from: w1 */
    private static final String f14880w1 = "totalRVSessionImpressions";

    /* renamed from: x */
    public static final String f14881x = "lpm";

    /* renamed from: x0 */
    public static final String f14882x0 = "cellularNetworkType";

    /* renamed from: x1 */
    private static final String f14883x1 = "totalISSessionImpressions";

    /* renamed from: y0 */
    public static final String f14885y0 = "hasVPN";

    /* renamed from: z0 */
    public static final String f14888z0 = "deviceLanguage";

    /* renamed from: q1 */
    public static final String f14862q1 = "applicationUserAgeGroup";

    /* renamed from: a */
    public static final String f14812a = "uAge";

    /* renamed from: b */
    public static final String f14815b = "advId";

    /* renamed from: d */
    public static final String f14821d = "mCar";

    /* renamed from: e */
    public static final String f14824e = "medV";

    /* renamed from: f */
    public static final String f14827f = "connT";

    /* renamed from: g */
    public static final String f14830g = "dWidth";

    /* renamed from: h */
    public static final String f14833h = "dHeight";

    /* renamed from: i */
    public static final String f14836i = "dModel";

    /* renamed from: j */
    public static final String f14839j = "cTime";

    /* renamed from: k */
    public static final String f14842k = "sDepRV";

    /* renamed from: l */
    public static final String f14845l = "sDepIS";

    /* renamed from: m */
    public static final String f14848m = "sId";

    /* renamed from: n */
    public static final String f14851n = "plType";

    /* renamed from: o */
    public static final String f14854o = "dOSV";

    /* renamed from: p */
    public static final String f14857p = "dOSVF";

    /* renamed from: q */
    public static final String f14860q = "dOS";

    /* renamed from: r */
    public static final String f14863r = "dMake";

    /* renamed from: s */
    public static final String f14866s = "dAPI";

    /* renamed from: t */
    public static final String f14869t = "bId";

    /* renamed from: u */
    public static final String f14872u = "appV";

    /* renamed from: v */
    public static final String f14875v = "usId";

    /* renamed from: y */
    public static final String f14884y = "root";

    /* renamed from: z */
    public static final String f14887z = "diskFS";

    /* renamed from: A */
    public static final String f14760A = "dLang";

    /* renamed from: B */
    public static final String f14762B = "MD";

    /* renamed from: C */
    public static final String f14764C = "uGen";

    /* renamed from: D */
    public static final String f14766D = "advType";

    /* renamed from: E */
    public static final String f14768E = "isLAT";

    /* renamed from: V */
    public static final String f14802V = "dVol";

    /* renamed from: M */
    public static final String f14784M = "dScrenScle";

    /* renamed from: G */
    public static final String f14772G = "UA";

    /* renamed from: y1 */
    public static final ArrayList<String> f14886y1 = new ArrayList<>(Arrays.asList(f14862q1, f14812a, f14815b, "appKey", f14821d, f14824e, f14827f, f14830g, f14833h, f14836i, f14839j, f14842k, f14845l, f14848m, f14851n, f14854o, f14857p, f14860q, f14863r, f14866s, f14869t, f14872u, f14875v, "bat", f14884y, f14887z, f14760A, f14762B, f14764C, f14766D, f14768E, f14802V, "consent", f14833h, f14830g, f14784M, "auid", f14772G, "asid"));

    /* renamed from: z1 */
    public static final HashMap<String, String> f14889z1 = new a();

    /* renamed from: com.ironsource.environment.n$a */
    class a extends HashMap<String, String> {
        a() {
            put("omidVersion", C6905n.f14774H);
            put("omidPartnerVersion", C6905n.f14776I);
            put("immersiveMode", "imm");
            put("appOrientation", C6905n.f14780K);
            put("SDKVersion", C6905n.f14782L);
            put("deviceScreenScale", C6905n.f14784M);
            put("phoneType", C6905n.f14786N);
            put("simOperator", C6905n.f14788O);
            put("lastUpdateTime", C6905n.f14790P);
            put("firstInstallTime", C6905n.f14792Q);
            put("displaySizeWidth", C6905n.f14830g);
            put("displaySizeHeight", C6905n.f14833h);
            put(C6905n.f14882x0, C6905n.f14798T);
            put("hasVPN", "vpn");
            put("deviceVolume", C6905n.f14802V);
            put("sdCardAvailable", C6905n.f14804W);
            put("isCharging", C6905n.f14806X);
            put("chargingType", C6905n.f14808Y);
            put("airplaneMode", C6905n.f14810Z);
            put("stayOnWhenPluggedIn", C6905n.f14813a0);
            put("totalDeviceRAM", C6905n.f14816b0);
            put("installerPackageName", C6905n.f14819c0);
            put("timezoneOffset", C6905n.f14822d0);
            put("chinaCDN", C6905n.f14825e0);
            put("deviceOs", C6905n.f14860q);
            put("localTime", C6905n.f14839j);
            put(C6905n.f14852n0, C6905n.f14815b);
            put(C6905n.f14844k1, C6905n.f14812a);
            put(C6905n.f14835h1, C6905n.f14815b);
            put(C6905n.f14838i1, C6905n.f14766D);
            put(C6905n.f14767D0, C6905n.f14830g);
            put(C6905n.f14769E0, C6905n.f14833h);
            put(C6905n.f14858p0, C6905n.f14860q);
            put(C6905n.f14809Y0, C6905n.f14839j);
            put(C6905n.f14834h0, C6905n.f14842k);
            put(C6905n.f14837i0, C6905n.f14845l);
            put(C6905n.f14840j0, C6905n.f14848m);
            put(C6905n.f14873u0, C6905n.f14824e);
            put(C6905n.f14849m0, C6905n.f14863r);
            put(C6905n.f14841j1, C6905n.f14764C);
            put("batteryLevel", "bat");
            put("unLocked", C6905n.f14884y);
            put("deviceOSVersion", C6905n.f14854o);
            put("bundleId", C6905n.f14869t);
            put("mobileCarrier", C6905n.f14821d);
            put("connectionType", C6905n.f14827f);
            put("appVersion", C6905n.f14872u);
            put("applicationKey", "appKey");
            put("applicationUserId", C6905n.f14875v);
            put("isLimitAdTrackingEnabled", C6905n.f14768E);
            put("metadata", C6905n.f14762B);
            put("deviceModel", C6905n.f14836i);
            put(C6905n.f14832g1, C6905n.f14851n);
            put("deviceApiLevel", C6905n.f14866s);
            put("diskFreeSize", C6905n.f14887z);
            put("deviceLanguage", C6905n.f14760A);
            put("deviceOEM", C6905n.f14863r);
            put("deviceOSVersionFull", C6905n.f14857p);
        }
    }
}
