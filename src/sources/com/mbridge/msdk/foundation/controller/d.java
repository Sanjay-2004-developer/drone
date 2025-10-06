package com.mbridge.msdk.foundation.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.aa;

/* compiled from: TCStringManager.java */
/* loaded from: classes3.dex */
public final class d implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a, reason: collision with root package name */
    private String f13407a;

    /* renamed from: e, reason: collision with root package name */
    private int f13411e;

    /* renamed from: g, reason: collision with root package name */
    private boolean f13413g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f13414h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f13415i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f13416j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f13417k;

    /* renamed from: l, reason: collision with root package name */
    private a f13418l;

    /* renamed from: m, reason: collision with root package name */
    private final SharedPreferences f13419m;

    /* renamed from: b, reason: collision with root package name */
    private String f13408b = "";

    /* renamed from: c, reason: collision with root package name */
    private String f13409c = "";

    /* renamed from: d, reason: collision with root package name */
    private String f13410d = "";

    /* renamed from: f, reason: collision with root package name */
    private boolean f13412f = false;

    /* compiled from: TCStringManager.java */
    public interface a {
        void a();
    }

    public d(Context context) {
        this.f13407a = "";
        this.f13411e = 0;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context.getApplicationContext());
        this.f13419m = defaultSharedPreferences;
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        }
        if (defaultSharedPreferences != null) {
            this.f13407a = defaultSharedPreferences.getString("IABTCF_TCString", "");
            this.f13411e = defaultSharedPreferences.getInt("IABTCF_gdprApplies", 0);
            a(defaultSharedPreferences.getString("IABTCF_PurposeConsents", ""));
            b(defaultSharedPreferences.getString("IABTCF_VendorConsents", ""));
            c(defaultSharedPreferences.getString("IABTCF_AddtlConsent", ""));
        }
    }

    public final void a(a aVar) {
        if (aVar != null) {
            this.f13418l = aVar;
        }
    }

    public final String a() {
        return this.f13407a;
    }

    private void a(String str) {
        this.f13413g = a(str, 1);
        this.f13414h = a(str, 2);
        this.f13408b = str;
    }

    private void b(String str) {
        this.f13415i = a(str, 867);
        this.f13409c = str;
    }

    private void c(String str) {
        this.f13410d = str;
        if (TextUtils.isEmpty(str)) {
            this.f13416j = true;
            return;
        }
        if (MBridgeConstans.GOOGLE_ATP_ID == -1) {
            this.f13417k = false;
            return;
        }
        this.f13417k = true;
        try {
            String[] split = str.split("~");
            if (split.length > 1) {
                if (TextUtils.isEmpty(split[1])) {
                    this.f13416j = false;
                } else {
                    this.f13416j = str.contains(String.valueOf(MBridgeConstans.GOOGLE_ATP_ID));
                }
            }
        } catch (Throwable th) {
            aa.d("TCStringManager", th.getMessage());
        }
    }

    public final boolean b() {
        if (this.f13411e != 0) {
            if (d(this.f13408b) && d(this.f13409c)) {
                if (!MBridgeConstans.VERIFY_ATP_CONSENT) {
                    if (!this.f13415i || !this.f13413g || !this.f13414h) {
                        r1 = false;
                    }
                } else {
                    this.f13412f = (this.f13415i || (this.f13417k && this.f13416j)) && this.f13413g && this.f13414h;
                    return this.f13412f;
                }
            }
            this.f13412f = r1;
            return this.f13412f;
        }
        this.f13412f = true;
        return true;
    }

    private boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("[01]+");
    }

    private boolean a(String str, int i2) {
        return d(str) && i2 <= str.length() && i2 >= 1 && '1' == str.charAt(i2 - 1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        char c2;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            switch (str.hashCode()) {
                case -2004976699:
                    if (str.equals("IABTCF_PurposeConsents")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 83641339:
                    if (str.equals("IABTCF_gdprApplies")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1218895378:
                    if (str.equals("IABTCF_TCString")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1342914771:
                    if (str.equals("IABTCF_AddtlConsent")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1450203731:
                    if (str.equals("IABTCF_VendorConsents")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            if (c2 == 0) {
                this.f13407a = sharedPreferences.getString("IABTCF_TCString", "");
            } else if (c2 == 1) {
                this.f13411e = sharedPreferences.getInt("IABTCF_gdprApplies", 0);
            } else if (c2 == 2) {
                a(sharedPreferences.getString("IABTCF_PurposeConsents", ""));
            } else if (c2 == 3) {
                b(sharedPreferences.getString("IABTCF_VendorConsents", ""));
            } else if (c2 == 4) {
                c(sharedPreferences.getString("IABTCF_AddtlConsent", ""));
            }
            a aVar = this.f13418l;
            if (aVar != null) {
                aVar.a();
            }
        } catch (Throwable th) {
            aa.d("TCStringManager", th.getMessage());
        }
    }
}
