package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.amazon.device.ads.DtbConstants;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1734i;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1795d;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.sdk.AppLovinSdkUtils;
import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.applovin.impl.sdk.q */
/* loaded from: classes.dex */
public class C1786q {
    private static final AtomicReference<C1795d.a> aDL = new AtomicReference<>();
    private static final AtomicReference<b> aDM = new AtomicReference<>();
    private static final AtomicReference<Integer> aDN = new AtomicReference<>();

    /* renamed from: E */
    private final Context f5628E;
    private e aDA;
    private e aDB;
    private e aDC;
    private e aDD;
    private e aDE;
    private final int aDF;
    private final int aDG;
    private final int aDH;
    private final int aDI;
    private final int aDJ;
    private final int aDK;
    private boolean aDc;
    private final h aDl;
    private final i aDm;
    private final c aDn;
    private final d aDo;
    private final f aDp;
    private final g aDq;
    private final String aDr;
    private final String aDs;
    private final double aDt;
    private final boolean aDu;
    private String aDv;
    private long aDw;
    private final a aDx;
    private e aDy;
    private e aDz;
    private final C1760n sdk;

    /* renamed from: DX */
    public h m9498DX() {
        return this.aDl;
    }

    /* renamed from: DY */
    public i m9499DY() {
        return this.aDm;
    }

    /* renamed from: DZ */
    public c m9500DZ() {
        return this.aDn;
    }

    /* renamed from: Ea */
    public d m9504Ea() {
        return this.aDo;
    }

    /* renamed from: Eb */
    public f m9505Eb() {
        return this.aDp;
    }

    /* renamed from: Ec */
    public g m9506Ec() {
        return this.aDq;
    }

    /* renamed from: Ed */
    public String m9507Ed() {
        return this.aDr;
    }

    /* renamed from: Ee */
    public String m9508Ee() {
        return this.aDs;
    }

    /* renamed from: Ef */
    public double m9509Ef() {
        return this.aDt;
    }

    /* renamed from: Eg */
    public boolean m9510Eg() {
        return this.aDu;
    }

    /* renamed from: Eh */
    public String m9511Eh() {
        return this.aDv;
    }

    /* renamed from: Ei */
    public long m9512Ei() {
        return this.aDw;
    }

    /* renamed from: Ej */
    public a m9513Ej() {
        return this.aDx;
    }

    /* renamed from: Da */
    public boolean m9501Da() {
        return this.aDc;
    }

    protected C1786q(C1760n c1760n) {
        this.sdk = c1760n;
        Context applicationContext = C1760n.getApplicationContext();
        this.f5628E = applicationContext;
        this.aDF = ((Integer) c1760n.m9165a(C1709b.aPe)).intValue();
        this.aDG = ((Integer) c1760n.m9165a(C1709b.aPf)).intValue();
        this.aDH = ((Integer) c1760n.m9165a(C1709b.aPg)).intValue();
        this.aDI = ((Integer) c1760n.m9165a(C1709b.aPh)).intValue();
        this.aDJ = ((Integer) c1760n.m9165a(C1709b.aPi)).intValue();
        this.aDK = ((Integer) c1760n.m9165a(C1709b.aPj)).intValue();
        this.aDl = new h();
        this.aDm = new i();
        this.aDn = new c();
        this.aDo = new d();
        this.aDp = new f();
        this.aDq = new g();
        this.aDr = AppLovinSdkUtils.isFireOS(applicationContext) ? "fireos" : DtbConstants.NATIVE_OS_NAME;
        int orientation = AppLovinSdkUtils.getOrientation(applicationContext);
        if (orientation == 1) {
            this.aDs = "portrait";
        } else if (orientation == 2) {
            this.aDs = "landscape";
        } else {
            this.aDs = "none";
        }
        this.aDt = Math.round((TimeZone.getDefault().getOffset(new Date().getTime()) * 10.0d) / 3600000.0d) / 10.0d;
        SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
        this.aDu = (sensorManager == null || sensorManager.getDefaultSensor(4) == null) ? false : true;
        if (C1799h.m9653KZ()) {
            LocaleList locales = applicationContext.getResources().getConfiguration().getLocales();
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < locales.size(); i2++) {
                sb.append(locales.get(i2));
                sb.append(",");
            }
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
                sb.deleteCharAt(sb.length() - 1);
            }
            this.aDv = sb.toString();
        }
        try {
            this.aDw = Environment.getDataDirectory().getTotalSpace();
        } catch (Throwable th) {
            c1760n.m9105BN();
            if (C1820x.m10022Fn()) {
                c1760n.m9105BN().m10032c("DataProvider", "Unable to collect total disk space.", th);
            }
        }
        this.aDx = new a();
    }

    /* renamed from: DJ */
    public b m9484DJ() {
        return aDM.get();
    }

    /* renamed from: a */
    public static void m9471a(b bVar) {
        aDM.set(bVar);
    }

    /* renamed from: DK */
    protected C1795d.a m9485DK() {
        return aDL.get();
    }

    /* renamed from: DL */
    protected Integer m9486DL() {
        return aDN.get();
    }

    /* renamed from: DM */
    public C1795d.a m9487DM() {
        C1795d.a m9629U = C1795d.m9629U(this.f5628E);
        if (m9629U == null) {
            return new C1795d.a();
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOr)).booleanValue()) {
            if (m9629U.m9632KQ() && !((Boolean) this.sdk.m9165a(C1709b.aOq)).booleanValue()) {
                m9629U.m9637dx("");
            }
            aDL.set(m9629U);
        } else {
            m9629U = new C1795d.a();
        }
        boolean z = false;
        if (StringUtils.isValidString(m9629U.m9633KR())) {
            List<String> testDeviceAdvertisingIds = this.sdk.getSettings().getTestDeviceAdvertisingIds();
            if (testDeviceAdvertisingIds != null && testDeviceAdvertisingIds.contains(m9629U.m9633KR())) {
                z = true;
            }
            this.aDc = z;
        } else {
            this.aDc = false;
        }
        return m9629U;
    }

    /* renamed from: a */
    public static void m9472a(C1795d.a aVar) {
        aDL.set(aVar);
    }

    /* renamed from: DN */
    protected void m9488DN() {
        this.sdk.m9106BO().m8929a(new C1734i(this.sdk, new C1734i.a() { // from class: com.applovin.impl.sdk.q.1
            @Override // com.applovin.impl.sdk.p105e.C1734i.a
            /* renamed from: b */
            public void mo8887b(C1795d.a aVar) {
                C1786q.aDL.set(aVar);
            }
        }), C1742q.b.ADVERTISING_INFO_COLLECTION);
        this.sdk.m9106BO().m8929a(new C1724ab(this.sdk, true, "setDeviceVolume", new Runnable() { // from class: com.applovin.impl.sdk.q$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1786q.this.m9467Ek();
            }
        }), C1742q.b.CACHING_OTHER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ek */
    public /* synthetic */ void m9467Ek() {
        aDN.set(this.aDn.m9524Ev());
    }

    /* renamed from: DO */
    protected String m9489DO() {
        e eVar = this.aDD;
        if (eVar == null || eVar.isExpired()) {
            e eVar2 = new e(C1800i.m9676G(this.sdk), this.aDK);
            this.aDD = eVar2;
            return (String) eVar2.aEf;
        }
        return (String) this.aDD.aEf;
    }

    /* renamed from: DP */
    protected Long m9490DP() {
        e eVar = this.aDz;
        if (eVar == null || eVar.isExpired()) {
            try {
                e eVar2 = new e(Long.valueOf(Environment.getDataDirectory().getFreeSpace()), this.aDI);
                this.aDz = eVar2;
                return Long.valueOf(((Long) eVar2.aEf).longValue());
            } catch (Throwable th) {
                this.sdk.m9105BN();
                if (!C1820x.m10022Fn()) {
                    return null;
                }
                this.sdk.m9105BN().m10032c("DataProvider", "Unable to collect free space.", th);
                return null;
            }
        }
        return Long.valueOf(((Long) this.aDz.aEf).longValue());
    }

    /* renamed from: DQ */
    protected Float m9491DQ() {
        e eVar = this.aDB;
        if (eVar == null || eVar.isExpired()) {
            if (this.sdk.m9146Ci() == null) {
                return null;
            }
            e eVar2 = new e(Float.valueOf(this.sdk.m9146Ci().m9847Ls()), this.aDF);
            this.aDB = eVar2;
            return Float.valueOf(((Float) eVar2.aEf).floatValue());
        }
        return Float.valueOf(((Float) this.aDB.aEf).floatValue());
    }

    /* renamed from: DR */
    protected Float m9492DR() {
        e eVar = this.aDC;
        if (eVar == null || eVar.isExpired()) {
            if (this.sdk.m9146Ci() == null) {
                return null;
            }
            e eVar2 = new e(Float.valueOf(this.sdk.m9146Ci().m9846Lr()), this.aDF);
            this.aDC = eVar2;
            return Float.valueOf(((Float) eVar2.aEf).floatValue());
        }
        return Float.valueOf(((Float) this.aDC.aEf).floatValue());
    }

    /* renamed from: DS */
    protected Integer m9493DS() {
        e eVar = this.aDE;
        if (eVar == null || eVar.isExpired()) {
            try {
                e eVar2 = new e(Integer.valueOf((int) ((Settings.System.getInt(this.f5628E.getContentResolver(), "screen_brightness") / 255.0f) * 100.0f)), this.aDG);
                this.aDE = eVar2;
                return Integer.valueOf(((Integer) eVar2.aEf).intValue());
            } catch (Settings.SettingNotFoundException e2) {
                this.sdk.m9105BN();
                if (!C1820x.m10022Fn()) {
                    return null;
                }
                this.sdk.m9105BN().m10032c("DataProvider", "Unable to collect screen brightness", e2);
                return null;
            }
        }
        return Integer.valueOf(((Integer) this.aDE.aEf).intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01aa  */
    /* renamed from: DT */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected long m9494DT() {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.C1786q.m9494DT():long");
    }

    /* renamed from: DU */
    protected float m9495DU() {
        try {
            return Settings.System.getFloat(this.f5628E.getContentResolver(), "font_scale");
        } catch (Settings.SettingNotFoundException e2) {
            this.sdk.m9105BN();
            if (!C1820x.m10022Fn()) {
                return -1.0f;
            }
            this.sdk.m9105BN().m10032c("DataProvider", "Error collecting font scale", e2);
            return -1.0f;
        }
    }

    /* renamed from: DV */
    protected boolean m9496DV() {
        e eVar = this.aDA;
        if (eVar == null || eVar.isExpired()) {
            e eVar2 = new e(Boolean.valueOf(AbstractC1812u.m9884Lz()), this.aDI);
            this.aDA = eVar2;
            return ((Boolean) eVar2.aEf).booleanValue();
        }
        return ((Boolean) this.aDA.aEf).booleanValue();
    }

    /* renamed from: Dh */
    protected boolean m9502Dh() {
        ConnectivityManager connectivityManager;
        if (!C1799h.m9653KZ() || (connectivityManager = (ConnectivityManager) this.f5628E.getSystemService("connectivity")) == null) {
            return false;
        }
        try {
            return connectivityManager.getRestrictBackgroundStatus() == 3;
        } catch (Throwable th) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("DataProvider", "Unable to collect constrained network info.", th);
            }
            return false;
        }
    }

    /* renamed from: Dy */
    protected boolean m9503Dy() {
        try {
            if (!m9465DB()) {
                if (!m9466DC()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: DW */
    protected boolean m9497DW() {
        return (this.f5628E.getResources().getConfiguration().keyboard == 2) && (this.f5628E.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE") || this.f5628E.getPackageManager().hasSystemFeature("android.hardware.type.pc"));
    }

    /* renamed from: DA */
    protected String[] m9483DA() {
        if (C1799h.m9651KX()) {
            return Build.SUPPORTED_ABIS;
        }
        return null;
    }

    /* renamed from: DB */
    private boolean m9465DB() {
        String str = Build.TAGS;
        return str != null && str.contains(m9477cF("lz}$blpz"));
    }

    /* renamed from: DC */
    private boolean m9466DC() {
        String[] strArr = {"&zpz}ld&hyy&Z|yl{|zl{'hyb", "&zk`g&z|", "&zpz}ld&k`g&z|", "&zpz}ld&qk`g&z|", "&mh}h&efjhe&qk`g&z|", "&mh}h&efjhe&k`g&z|", "&zpz}ld&zm&qk`g&z|", "&zpz}ld&k`g&oh`ezhol&z|", "&mh}h&efjhe&z|"};
        for (int i2 = 0; i2 < 9; i2++) {
            if (new File(m9477cF(strArr[i2])).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: cF */
    private String m9477cF(String str) {
        int length = str.length();
        int[] iArr = {11, 12, 10, 3, 2, 1, 15, 10, 15, 14};
        char[] cArr = new char[length];
        for (int i2 = 0; i2 < length; i2++) {
            cArr[i2] = str.charAt(i2);
            for (int i3 = 9; i3 >= 0; i3--) {
                cArr[i2] = (char) (cArr[i2] ^ iArr[i3]);
            }
        }
        return new String(cArr);
    }

    /* renamed from: cD */
    private boolean m9475cD(String str) {
        return m9476cE(str) == 1;
    }

    /* renamed from: cE */
    private int m9476cE(String str) {
        try {
            return Settings.Secure.getInt(this.f5628E.getContentResolver(), str);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: com.applovin.impl.sdk.q$b */
    public static class b {
        private final int aDh;

        /* renamed from: do */
        private final String f5629do;

        public b(String str, int i2) {
            this.f5629do = str;
            this.aDh = i2;
        }

        /* renamed from: mQ */
        public String m9522mQ() {
            return this.f5629do;
        }

        /* renamed from: Et */
        public int m9521Et() {
            return this.aDh;
        }
    }

    /* renamed from: com.applovin.impl.sdk.q$h */
    protected class h {

        /* renamed from: iT */
        private final PowerManager f5632iT;

        private h() {
            this.f5632iT = (PowerManager) C1786q.this.f5628E.getSystemService("power");
        }

        /* renamed from: EP */
        protected Integer m9546EP() {
            if (C1786q.this.aDy == null || C1786q.this.aDy.isExpired()) {
                if (this.f5632iT == null || !C1799h.m9651KX()) {
                    return null;
                }
                C1786q c1786q = C1786q.this;
                c1786q.aDy = new e(Integer.valueOf(this.f5632iT.isPowerSaveMode() ? 1 : 0), C1786q.this.aDH);
                return Integer.valueOf(((Integer) C1786q.this.aDy.aEf).intValue());
            }
            return Integer.valueOf(((Integer) C1786q.this.aDy.aEf).intValue());
        }
    }

    /* renamed from: com.applovin.impl.sdk.q$i */
    protected class i {
        private final TelephonyManager aEt;
        private String aEu;
        private String aEv;
        private String aEw;
        private String aEx;
        private String aEy;
        private e aEz;

        public String getCountryCode() {
            return this.aEv;
        }

        /* renamed from: ER */
        public String m9548ER() {
            return this.aEw;
        }

        /* renamed from: ES */
        public String m9549ES() {
            return this.aEx;
        }

        /* renamed from: ET */
        public String m9550ET() {
            return this.aEy;
        }

        private i() {
            TelephonyManager telephonyManager = (TelephonyManager) C1786q.this.f5628E.getSystemService("phone");
            this.aEt = telephonyManager;
            if (telephonyManager == null) {
                return;
            }
            this.aEv = telephonyManager.getSimCountryIso().toUpperCase(Locale.ENGLISH);
            try {
                this.aEw = telephonyManager.getNetworkOperatorName();
            } catch (Throwable th) {
                C1786q.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1786q.this.sdk.m9105BN().m10032c("DataProvider", "Unable to collect carrier", th);
                }
            }
            try {
                this.aEu = this.aEt.getNetworkOperator();
            } catch (Throwable th2) {
                C1786q.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1786q.this.sdk.m9105BN().m10032c("DataProvider", "Unable to collect get network operator", th2);
                }
            }
            String str = this.aEu;
            if (str == null) {
                return;
            }
            int min = Math.min(3, str.length());
            this.aEx = this.aEu.substring(0, min);
            this.aEy = this.aEu.substring(min);
        }

        /* renamed from: EQ */
        protected Integer m9547EQ() {
            e eVar = this.aEz;
            if (eVar == null || eVar.isExpired()) {
                if (!C1799h.m9665d("android.permission.READ_PHONE_STATE", C1786q.this.f5628E) || this.aEt == null || !C1799h.m9653KZ()) {
                    return null;
                }
                e eVar2 = new e(Integer.valueOf(this.aEt.getDataNetworkType()), C1786q.this.aDK);
                this.aEz = eVar2;
                return Integer.valueOf(((Integer) eVar2.aEf).intValue());
            }
            return Integer.valueOf(((Integer) this.aEz.aEf).intValue());
        }
    }

    /* renamed from: com.applovin.impl.sdk.q$d */
    protected class d {
        private e aEa;
        private e aEb;
        private e aEc;
        private final Intent aEd;
        private BatteryManager aEe;

        private d() {
            this.aEd = C1786q.this.f5628E.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (C1799h.m9651KX()) {
                this.aEe = (BatteryManager) C1786q.this.f5628E.getSystemService("batterymanager");
            }
        }

        /* renamed from: Ez */
        protected Integer m9530Ez() {
            int i2;
            BatteryManager batteryManager;
            e eVar = this.aEa;
            if (eVar == null || eVar.isExpired()) {
                if (C1799h.m9651KX() && (batteryManager = this.aEe) != null) {
                    i2 = batteryManager.getIntProperty(4);
                } else {
                    Intent intent = this.aEd;
                    if (intent == null) {
                        return null;
                    }
                    int intExtra = intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
                    int intExtra2 = this.aEd.getIntExtra("scale", -1);
                    if (intExtra < 0 || intExtra2 < 0) {
                        return null;
                    }
                    i2 = (int) ((intExtra / intExtra2) * 100.0f);
                }
                e eVar2 = new e(Integer.valueOf(i2), C1786q.this.aDH);
                this.aEa = eVar2;
                return Integer.valueOf(((Integer) eVar2.aEf).intValue());
            }
            return Integer.valueOf(((Integer) this.aEa.aEf).intValue());
        }

        /* renamed from: EA */
        protected Integer m9528EA() {
            int intExtra;
            BatteryManager batteryManager;
            e eVar = this.aEb;
            if (eVar == null || eVar.isExpired()) {
                if (C1799h.m9654La() && (batteryManager = this.aEe) != null) {
                    intExtra = batteryManager.getIntProperty(6);
                } else {
                    Intent intent = this.aEd;
                    if (intent == null || (intExtra = intent.getIntExtra("status", -1)) < 0) {
                        return null;
                    }
                }
                e eVar2 = new e(Integer.valueOf(intExtra), C1786q.this.aDH);
                this.aEb = eVar2;
                return Integer.valueOf(((Integer) eVar2.aEf).intValue());
            }
            return Integer.valueOf(((Integer) this.aEb.aEf).intValue());
        }

        /* renamed from: EB */
        protected Boolean m9529EB() {
            e eVar = this.aEc;
            if (eVar == null || eVar.isExpired()) {
                if (C1799h.m9649KV()) {
                    this.aEc = new e(Boolean.valueOf(Settings.Global.getInt(C1786q.this.f5628E.getContentResolver(), "stay_on_while_plugged_in", -1) > 0), C1786q.this.aDH);
                } else {
                    Intent intent = this.aEd;
                    if (intent == null) {
                        return null;
                    }
                    this.aEc = new e(Boolean.valueOf(((((intent.getIntExtra("plugged", -1) & 1) | 2) | 4) | 8) > 0), C1786q.this.aDH);
                }
                return Boolean.valueOf(((Boolean) this.aEc.aEf).booleanValue());
            }
            return Boolean.valueOf(((Boolean) this.aEc.aEf).booleanValue());
        }
    }

    /* renamed from: com.applovin.impl.sdk.q$c */
    protected class c {

        /* renamed from: K */
        private final AudioManager f5630K;
        private e aDV;
        private e aDW;
        private e aDX;
        private e aDY;
        private e aDZ;

        private c() {
            this.f5630K = (AudioManager) C1786q.this.f5628E.getSystemService("audio");
        }

        /* renamed from: Eu */
        protected int m9523Eu() {
            e eVar = this.aDX;
            if (eVar == null || eVar.isExpired()) {
                C1786q c1786q = C1786q.this;
                e eVar2 = new e(Integer.valueOf(c1786q.sdk.m9147Cj().m8993AV()), C1786q.this.aDH);
                this.aDX = eVar2;
                return ((Integer) eVar2.aEf).intValue();
            }
            return ((Integer) this.aDX.aEf).intValue();
        }

        /* renamed from: Ev */
        protected Integer m9524Ev() {
            e eVar = this.aDV;
            if (eVar == null || eVar.isExpired()) {
                if (this.f5630K == null) {
                    return null;
                }
                try {
                    e eVar2 = new e(Integer.valueOf((int) (this.f5630K.getStreamVolume(3) * ((Float) C1786q.this.sdk.m9165a(C1709b.aOQ)).floatValue())), C1786q.this.aDG);
                    this.aDV = eVar2;
                    return Integer.valueOf(((Integer) eVar2.aEf).intValue());
                } catch (Throwable th) {
                    C1786q.this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        C1786q.this.sdk.m9105BN().m10032c("DataProvider", "Unable to collect device volume", th);
                    }
                    return null;
                }
            }
            return Integer.valueOf(((Integer) this.aDV.aEf).intValue());
        }

        /* renamed from: Ew */
        protected String m9525Ew() {
            e eVar = this.aDW;
            if (eVar == null || eVar.isExpired()) {
                if (this.f5630K == null) {
                    return null;
                }
                StringBuilder sb = new StringBuilder();
                if (C1799h.m9652KY()) {
                    for (AudioDeviceInfo audioDeviceInfo : this.f5630K.getDevices(2)) {
                        sb.append(audioDeviceInfo.getType());
                        sb.append(",");
                    }
                } else {
                    if (this.f5630K.isWiredHeadsetOn()) {
                        sb.append("3,");
                    }
                    if (this.f5630K.isBluetoothScoOn()) {
                        sb.append("7,");
                    }
                    if (this.f5630K.isBluetoothA2dpOn()) {
                        sb.append(8);
                    }
                }
                if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
                    sb.deleteCharAt(sb.length() - 1);
                }
                String sb2 = sb.toString();
                if (TextUtils.isEmpty(sb2)) {
                    C1786q.this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        C1786q.this.sdk.m9105BN().m10033f("DataProvider", "No sound outputs detected");
                    }
                }
                e eVar2 = new e(sb2, r3.aDI);
                this.aDW = eVar2;
                return (String) eVar2.aEf;
            }
            return (String) this.aDW.aEf;
        }

        /* renamed from: Ex */
        protected Boolean m9526Ex() {
            e eVar = this.aDY;
            if (eVar == null || eVar.isExpired()) {
                AudioManager audioManager = this.f5630K;
                if (audioManager == null) {
                    return null;
                }
                e eVar2 = new e(Boolean.valueOf(audioManager.isMusicActive()), C1786q.this.aDI);
                this.aDY = eVar2;
                return Boolean.valueOf(((Boolean) eVar2.aEf).booleanValue());
            }
            return Boolean.valueOf(((Boolean) this.aDY.aEf).booleanValue());
        }

        /* renamed from: Ey */
        protected Boolean m9527Ey() {
            e eVar = this.aDZ;
            if (eVar == null || eVar.isExpired()) {
                AudioManager audioManager = this.f5630K;
                if (audioManager == null) {
                    return null;
                }
                e eVar2 = new e(Boolean.valueOf(audioManager.isSpeakerphoneOn()), C1786q.this.aDI);
                this.aDZ = eVar2;
                return Boolean.valueOf(((Boolean) eVar2.aEf).booleanValue());
            }
            return Boolean.valueOf(((Boolean) this.aDZ.aEf).booleanValue());
        }
    }

    /* renamed from: com.applovin.impl.sdk.q$f */
    protected class f {

        /* renamed from: Wy */
        private float f5631Wy;
        private int aEh;
        private int aEi;
        private int aEj;
        private float aEk;
        private float aEl;
        private double aEm;
        private final Boolean aEn;

        /* renamed from: ED */
        public int m9534ED() {
            return this.aEh;
        }

        /* renamed from: EE */
        public int m9535EE() {
            return this.aEi;
        }

        /* renamed from: EF */
        public int m9536EF() {
            return this.aEj;
        }

        /* renamed from: EG */
        public float m9537EG() {
            return this.aEk;
        }

        /* renamed from: EH */
        public float m9538EH() {
            return this.aEl;
        }

        /* renamed from: EI */
        public float m9539EI() {
            return this.f5631Wy;
        }

        /* renamed from: EJ */
        public double m9540EJ() {
            return this.aEm;
        }

        /* renamed from: EK */
        public Boolean m9541EK() {
            return this.aEn;
        }

        private f() {
            this.aEn = C1799h.m9654La() ? Boolean.valueOf(C1786q.this.f5628E.getResources().getConfiguration().isScreenHdr()) : null;
            DisplayMetrics displayMetrics = C1786q.this.f5628E.getResources().getDisplayMetrics();
            if (displayMetrics == null) {
                return;
            }
            this.f5631Wy = displayMetrics.density;
            this.aEk = displayMetrics.xdpi;
            this.aEl = displayMetrics.ydpi;
            this.aEj = displayMetrics.densityDpi;
            Point m9661Y = C1799h.m9661Y(C1786q.this.f5628E);
            this.aEh = m9661Y.x;
            this.aEi = m9661Y.y;
            this.aEm = Math.sqrt(Math.pow(this.aEh, 2.0d) + Math.pow(this.aEi, 2.0d)) / this.aEk;
        }
    }

    /* renamed from: com.applovin.impl.sdk.q$g */
    protected class g {
        private long aEo;
        private e aEp;
        private e aEq;
        private e aEr;
        private final ActivityManager aEs;

        /* renamed from: EO */
        public long m9545EO() {
            return this.aEo;
        }

        private g() {
            ActivityManager activityManager = (ActivityManager) C1786q.this.f5628E.getSystemService("activity");
            this.aEs = activityManager;
            if (activityManager == null) {
                return;
            }
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            try {
                activityManager.getMemoryInfo(memoryInfo);
                this.aEo = memoryInfo.totalMem;
            } catch (Throwable th) {
                C1786q.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1786q.this.sdk.m9105BN().m10032c("DataProvider", "Unable to collect memory info.", th);
                }
            }
        }

        /* renamed from: EL */
        protected Long m9542EL() {
            e eVar = this.aEp;
            if (eVar == null || eVar.isExpired()) {
                if (this.aEs == null) {
                    return null;
                }
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                try {
                    this.aEs.getMemoryInfo(memoryInfo);
                    e eVar2 = new e(Long.valueOf(memoryInfo.availMem), C1786q.this.aDF);
                    this.aEp = eVar2;
                    return Long.valueOf(((Long) eVar2.aEf).longValue());
                } catch (Throwable th) {
                    C1786q.this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        C1786q.this.sdk.m9105BN().m10032c("DataProvider", "Unable to collect available memory.", th);
                    }
                    return null;
                }
            }
            return Long.valueOf(((Long) this.aEp.aEf).longValue());
        }

        /* renamed from: EM */
        protected Long m9543EM() {
            e eVar = this.aEq;
            if (eVar == null || eVar.isExpired()) {
                if (this.aEs == null) {
                    return null;
                }
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                try {
                    this.aEs.getMemoryInfo(memoryInfo);
                    e eVar2 = new e(Long.valueOf(memoryInfo.threshold), C1786q.this.aDF);
                    this.aEq = eVar2;
                    return Long.valueOf(((Long) eVar2.aEf).longValue());
                } catch (Throwable th) {
                    C1786q.this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        C1786q.this.sdk.m9105BN().m10032c("DataProvider", "Unable to collect low memory threshold.", th);
                    }
                    return null;
                }
            }
            return Long.valueOf(((Long) this.aEq.aEf).longValue());
        }

        /* renamed from: EN */
        protected Boolean m9544EN() {
            e eVar = this.aEr;
            if (eVar == null || eVar.isExpired()) {
                if (this.aEs == null) {
                    return null;
                }
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                try {
                    this.aEs.getMemoryInfo(memoryInfo);
                    e eVar2 = new e(Boolean.valueOf(memoryInfo.lowMemory), C1786q.this.aDF);
                    this.aEr = eVar2;
                    return Boolean.valueOf(((Boolean) eVar2.aEf).booleanValue());
                } catch (Throwable th) {
                    C1786q.this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        C1786q.this.sdk.m9105BN().m10032c("DataProvider", "Unable to collect has low memory.", th);
                    }
                    return null;
                }
            }
            return Boolean.valueOf(((Boolean) this.aEr.aEf).booleanValue());
        }
    }

    /* renamed from: com.applovin.impl.sdk.q$a */
    public class a {
        private final String aDP;
        private final String aDQ;
        private final Long aDR;
        private final long aDS;
        private final int aDT;
        private final int aDU;
        private final String abm;
        private final String name;
        private final String version;

        public String getName() {
            return this.name;
        }

        public String getVersion() {
            return this.version;
        }

        /* renamed from: En */
        public String m9515En() {
            return this.abm;
        }

        /* renamed from: Eo */
        public String m9516Eo() {
            return this.aDP;
        }

        /* renamed from: Ep */
        public String m9517Ep() {
            return this.aDQ;
        }

        /* renamed from: Eq */
        public Long m9518Eq() {
            return this.aDR;
        }

        /* renamed from: Er */
        public long m9519Er() {
            return this.aDS;
        }

        public int getVersionCode() {
            return this.aDT;
        }

        /* renamed from: Es */
        public int m9520Es() {
            return this.aDU;
        }

        private a() {
            PackageManager packageManager = C1786q.this.f5628E.getPackageManager();
            ApplicationInfo applicationInfo = C1786q.this.f5628E.getApplicationInfo();
            File file = new File(applicationInfo.sourceDir);
            PackageInfo packageInfo = packageManager.getPackageInfo(C1786q.this.f5628E.getPackageName(), 0);
            this.name = packageManager.getApplicationLabel(applicationInfo).toString();
            this.version = packageInfo.versionName;
            this.aDT = packageInfo.versionCode;
            String str = applicationInfo.packageName;
            this.abm = str;
            this.aDP = StringUtils.toShortSHA1Hash(str);
            this.aDS = file.lastModified();
            this.aDR = Long.valueOf(packageInfo.firstInstallTime);
            this.aDU = applicationInfo.targetSdkVersion;
            this.aDQ = packageManager.getInstallerPackageName(str);
        }

        /* renamed from: Em */
        protected Long m9514Em() {
            Long l2 = (Long) C1786q.this.sdk.m9166a(C1711d.aRk);
            if (l2 != null) {
                return l2;
            }
            C1786q.this.sdk.m9169a((C1711d<C1711d<Long>>) C1711d.aRk, (C1711d<Long>) Long.valueOf(this.aDS));
            return null;
        }
    }

    /* renamed from: com.applovin.impl.sdk.q$e */
    private class e {
        private final Object aEf;
        private final long aEg;

        private e(Object obj, long j2) {
            this.aEf = obj;
            this.aEg = m9531EC() + j2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isExpired() {
            return !((Boolean) C1786q.this.sdk.m9165a(C1709b.aOp)).booleanValue() || this.aEg - m9531EC() <= 0;
        }

        /* renamed from: EC */
        private long m9531EC() {
            return System.currentTimeMillis() / 1000;
        }
    }
}
