package com.adcolony.sdk;

import android.os.Bundle;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import java.util.HashMap;

/* loaded from: classes.dex */
class r0 {

    /* renamed from: a, reason: collision with root package name */
    private static int f608a;

    /* renamed from: b, reason: collision with root package name */
    private static HashMap<String, Integer> f609b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private static HashMap<String, Integer> f610c = new HashMap<>();

    static boolean a(int i2, Bundle bundle) {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (i2 == 0) {
            if (currentTimeMillis - f608a < 5) {
                return true;
            }
            f608a = currentTimeMillis;
            return false;
        }
        if (i2 != 1 || bundle == null) {
            return false;
        }
        String string = bundle.getString(AdColonyAdapterUtils.KEY_ZONE_ID);
        if (f609b.get(string) == null) {
            f609b.put(string, Integer.valueOf(currentTimeMillis));
        }
        if (f610c.get(string) == null) {
            f610c.put(string, 0);
        }
        if (currentTimeMillis - f609b.get(string).intValue() > 1) {
            f610c.put(string, 1);
            f609b.put(string, Integer.valueOf(currentTimeMillis));
            return false;
        }
        int intValue = f610c.get(string).intValue() + 1;
        f610c.put(string, Integer.valueOf(intValue));
        return intValue > 3;
    }
}
