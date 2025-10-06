package com.adcolony.sdk;

import android.os.Bundle;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import java.util.HashMap;

/* renamed from: com.adcolony.sdk.r0 */
/* loaded from: classes.dex */
class C0695r0 {

    /* renamed from: a */
    private static int f751a;

    /* renamed from: b */
    private static HashMap<String, Integer> f752b = new HashMap<>();

    /* renamed from: c */
    private static HashMap<String, Integer> f753c = new HashMap<>();

    /* renamed from: a */
    static boolean m870a(int i2, Bundle bundle) {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (i2 == 0) {
            if (currentTimeMillis - f751a < 5) {
                return true;
            }
            f751a = currentTimeMillis;
            return false;
        }
        if (i2 != 1 || bundle == null) {
            return false;
        }
        String string = bundle.getString(AdColonyAdapterUtils.KEY_ZONE_ID);
        if (f752b.get(string) == null) {
            f752b.put(string, Integer.valueOf(currentTimeMillis));
        }
        if (f753c.get(string) == null) {
            f753c.put(string, 0);
        }
        if (currentTimeMillis - f752b.get(string).intValue() > 1) {
            f753c.put(string, 1);
            f752b.put(string, Integer.valueOf(currentTimeMillis));
            return false;
        }
        int intValue = f753c.get(string).intValue() + 1;
        f753c.put(string, Integer.valueOf(intValue));
        return intValue > 3;
    }
}
