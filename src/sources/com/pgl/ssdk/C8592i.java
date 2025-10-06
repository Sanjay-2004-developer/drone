package com.pgl.ssdk;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import com.pgl.ssdk.ces.C8585e;
import java.util.Locale;

/* renamed from: com.pgl.ssdk.i */
/* loaded from: classes4.dex */
public class C8592i extends AbstractC8595l {

    /* renamed from: p */
    private Context f24667p;

    public C8592i(Context context, String str) {
        super(context, null);
        this.f24667p = context;
        this.f24671b = C8593j.m29070a() + m29069b();
    }

    /* renamed from: b */
    public String m29069b() {
        String str = "?os=0&ver=1.0.0.3.overseas-rc.4&mode=1&app_ver=" + String.valueOf(C8577a.m29032a(this.f24667p));
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("&region=");
        sb.append((Build.VERSION.SDK_INT >= 24 ? LocaleList.getDefault().get(0) : Locale.getDefault()).getLanguage());
        return (sb.toString() + "&did=" + C8585e.m29043b()) + "&aid=" + C8585e.m29040a();
    }
}
