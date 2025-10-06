package sg.bigo.ads.common.p469j;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.common.j.a */
/* loaded from: classes4.dex */
public final class C9078a {
    /* renamed from: a */
    public static C9079b m30523a(Context context) {
        Context applicationContext = context.getApplicationContext();
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            Criteria criteria = new Criteria();
            criteria.setAccuracy(2);
            criteria.setAltitudeRequired(false);
            criteria.setBearingRequired(false);
            criteria.setCostAllowed(true);
            criteria.setPowerRequirement(1);
            String bestProvider = locationManager.getBestProvider(criteria, true);
            if (TextUtils.isEmpty(bestProvider)) {
                C9080a.m30532a(0, HttpHeaders.LOCATION, "provider 获取失败");
                return new C9079b(applicationContext, System.currentTimeMillis());
            }
            Location lastKnownLocation = locationManager.getLastKnownLocation(bestProvider);
            if (lastKnownLocation != null) {
                return new C9079b(applicationContext, lastKnownLocation);
            }
            C9079b c9079b = new C9079b(applicationContext, System.currentTimeMillis());
            C9080a.m30532a(0, HttpHeaders.LOCATION, "定位失败");
            return c9079b;
        } catch (Exception e2) {
            C9079b c9079b2 = new C9079b(applicationContext, System.currentTimeMillis());
            if (!(e2 instanceof SecurityException)) {
                return c9079b2;
            }
            c9079b2.f26351b = true;
            return c9079b2;
        }
    }
}
