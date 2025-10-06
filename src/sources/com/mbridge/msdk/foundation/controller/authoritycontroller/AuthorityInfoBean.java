package com.mbridge.msdk.foundation.controller.authoritycontroller;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.p332a.p333a.C7525a;

/* loaded from: classes3.dex */
public class AuthorityInfoBean {
    public int getAuthGenDataStatus() {
        if (C7525a.m25066a().m25072b(MBridgeConstans.AUTHORITY_GENERAL_DATA).equals("")) {
            return 1;
        }
        return Integer.parseInt(C7525a.m25066a().m25072b(MBridgeConstans.AUTHORITY_GENERAL_DATA));
    }

    public int getAuthDeviceIdStatus() {
        if (C7525a.m25066a().m25072b(MBridgeConstans.AUTHORITY_DEVICE_ID).equals("")) {
            return 1;
        }
        return Integer.parseInt(C7525a.m25066a().m25072b(MBridgeConstans.AUTHORITY_DEVICE_ID));
    }

    public int getAuthSerialIdStatus() {
        if (C7525a.m25066a().m25072b(MBridgeConstans.AUTHORITY_SERIAL_ID).equals("")) {
            return 1;
        }
        return Integer.parseInt(C7525a.m25066a().m25072b(MBridgeConstans.AUTHORITY_SERIAL_ID));
    }

    /* renamed from: a */
    protected final AuthorityInfoBean m25184a(int i2) {
        C7525a.m25066a().m25070a(MBridgeConstans.AUTHORITY_GENERAL_DATA, String.valueOf(i2));
        C7525a.m25066a().m25070a(MBridgeConstans.AUTHORITY_DEVICE_ID, String.valueOf(i2));
        C7525a.m25066a().m25070a(MBridgeConstans.AUTHORITY_SERIAL_ID, String.valueOf(i2));
        return this;
    }

    /* renamed from: b */
    protected final AuthorityInfoBean m25185b(int i2) {
        C7525a.m25066a().m25070a(MBridgeConstans.AUTHORITY_GENERAL_DATA, String.valueOf(i2));
        return this;
    }

    /* renamed from: c */
    protected final AuthorityInfoBean m25186c(int i2) {
        C7525a.m25066a().m25070a(MBridgeConstans.AUTHORITY_DEVICE_ID, String.valueOf(i2));
        return this;
    }

    /* renamed from: d */
    protected final AuthorityInfoBean m25187d(int i2) {
        C7525a.m25066a().m25070a(MBridgeConstans.AUTHORITY_SERIAL_ID, String.valueOf(i2));
        return this;
    }

    /* renamed from: e */
    protected final AuthorityInfoBean m25188e(int i2) {
        C7525a.m25066a().m25070a(MBridgeConstans.AUTHORITY_OTHER, String.valueOf(i2));
        return this;
    }
}
