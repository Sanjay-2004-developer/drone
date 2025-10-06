package com.unad.sdk.util;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes4.dex */
public class IPSharedPreferencesUtil {

    /* renamed from: b */
    public static String f25002b = "service_id";

    /* renamed from: c */
    public static String f25003c = "appuuid";

    /* renamed from: d */
    public static String f25004d = "splasherrorlogs";

    /* renamed from: a */
    public String f25005a = "parmIP";
    private SharedPreferences.Editor editor;

    /* renamed from: sp */
    private SharedPreferences f25006sp;

    public IPSharedPreferencesUtil(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("parmIP", 4);
        this.f25006sp = sharedPreferences;
        this.editor = sharedPreferences.edit();
    }

    /* renamed from: a */
    public void m29226a(String str, String str2) {
        try {
            this.editor.putString(str, str2);
            this.editor.commit();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public String m29227b(String str, String str2) {
        try {
            return this.f25006sp.getString(str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }
}
