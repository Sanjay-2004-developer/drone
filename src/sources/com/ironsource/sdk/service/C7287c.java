package com.ironsource.sdk.service;

import android.util.Base64;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.ironsource.sdk.service.c */
/* loaded from: classes3.dex */
public class C7287c {
    /* renamed from: a */
    public static String m23769a(String str) {
        try {
            return new String(Base64.decode(str, 0), C7963C.UTF8_NAME);
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    static String m23770b(String str) {
        return Base64.encodeToString(str.getBytes(), 10);
    }
}
