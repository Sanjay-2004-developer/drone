package com.mbridge.msdk.foundation.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C7712aa;

/* compiled from: TCStringManager.java */
/* renamed from: com.mbridge.msdk.foundation.controller.d */
/* loaded from: classes3.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC7537d implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a */
    private String f20227a;

    /* renamed from: e */
    private int f20231e;

    /* renamed from: g */
    private boolean f20233g;

    /* renamed from: h */
    private boolean f20234h;

    /* renamed from: i */
    private boolean f20235i;

    /* renamed from: j */
    private boolean f20236j;

    /* renamed from: k */
    private boolean f20237k;

    /* renamed from: l */
    private a f20238l;

    /* renamed from: m */
    private final SharedPreferences f20239m;

    /* renamed from: b */
    private String f20228b = "";

    /* renamed from: c */
    private String f20229c = "";

    /* renamed from: d */
    private String f20230d = "";

    /* renamed from: f */
    private boolean f20232f = false;

    /* compiled from: TCStringManager.java */
    /* renamed from: com.mbridge.msdk.foundation.controller.d$a */
    public interface a {
        /* renamed from: a */
        void mo25213a();
    }

    public SharedPreferencesOnSharedPreferenceChangeListenerC7537d(Context context) {
        this.f20227a = "";
        this.f20231e = 0;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context.getApplicationContext());
        this.f20239m = defaultSharedPreferences;
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        }
        if (defaultSharedPreferences != null) {
            this.f20227a = defaultSharedPreferences.getString("IABTCF_TCString", "");
            this.f20231e = defaultSharedPreferences.getInt("IABTCF_gdprApplies", 0);
            m25254a(defaultSharedPreferences.getString("IABTCF_PurposeConsents", ""));
            m25256b(defaultSharedPreferences.getString("IABTCF_VendorConsents", ""));
            m25257c(defaultSharedPreferences.getString("IABTCF_AddtlConsent", ""));
        }
    }

    /* renamed from: a */
    public final void m25260a(a aVar) {
        if (aVar != null) {
            this.f20238l = aVar;
        }
    }

    /* renamed from: a */
    public final String m25259a() {
        return this.f20227a;
    }

    /* renamed from: a */
    private void m25254a(String str) {
        this.f20233g = m25255a(str, 1);
        this.f20234h = m25255a(str, 2);
        this.f20228b = str;
    }

    /* renamed from: b */
    private void m25256b(String str) {
        this.f20235i = m25255a(str, 867);
        this.f20229c = str;
    }

    /* renamed from: c */
    private void m25257c(String str) {
        this.f20230d = str;
        if (TextUtils.isEmpty(str)) {
            this.f20236j = true;
            return;
        }
        if (MBridgeConstans.GOOGLE_ATP_ID == -1) {
            this.f20237k = false;
            return;
        }
        this.f20237k = true;
        try {
            String[] split = str.split("~");
            if (split.length > 1) {
                if (TextUtils.isEmpty(split[1])) {
                    this.f20236j = false;
                } else {
                    this.f20236j = str.contains(String.valueOf(MBridgeConstans.GOOGLE_ATP_ID));
                }
            }
        } catch (Throwable th) {
            C7712aa.m26198d("TCStringManager", th.getMessage());
        }
    }

    /* renamed from: b */
    public final boolean m25261b() {
        if (this.f20231e != 0) {
            if (m25258d(this.f20228b) && m25258d(this.f20229c)) {
                if (!MBridgeConstans.VERIFY_ATP_CONSENT) {
                    if (!this.f20235i || !this.f20233g || !this.f20234h) {
                        r1 = false;
                    }
                } else {
                    this.f20232f = (this.f20235i || (this.f20237k && this.f20236j)) && this.f20233g && this.f20234h;
                    return this.f20232f;
                }
            }
            this.f20232f = r1;
            return this.f20232f;
        }
        this.f20232f = true;
        return true;
    }

    /* renamed from: d */
    private boolean m25258d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("[01]+");
    }

    /* renamed from: a */
    private boolean m25255a(String str, int i2) {
        return m25258d(str) && i2 <= str.length() && i2 >= 1 && '1' == str.charAt(i2 - 1);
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
                this.f20227a = sharedPreferences.getString("IABTCF_TCString", "");
            } else if (c2 == 1) {
                this.f20231e = sharedPreferences.getInt("IABTCF_gdprApplies", 0);
            } else if (c2 == 2) {
                m25254a(sharedPreferences.getString("IABTCF_PurposeConsents", ""));
            } else if (c2 == 3) {
                m25256b(sharedPreferences.getString("IABTCF_VendorConsents", ""));
            } else if (c2 == 4) {
                m25257c(sharedPreferences.getString("IABTCF_AddtlConsent", ""));
            }
            a aVar = this.f20238l;
            if (aVar != null) {
                aVar.mo25213a();
            }
        } catch (Throwable th) {
            C7712aa.m26198d("TCStringManager", th.getMessage());
        }
    }
}
