package com.pgl.ssdk;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;

/* loaded from: classes4.dex */
public class i extends l {

    /* renamed from: p, reason: collision with root package name */
    private Context f17097p;

    public i(Context context, String str) {
        super(context, null);
        this.f17097p = context;
        this.f17101b = j.a() + b();
    }

    public String b() {
        String str = "?os=0&ver=1.0.0.3.overseas-rc.4&mode=1&app_ver=" + String.valueOf(C1368a.a(this.f17097p));
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("&region=");
        sb.append((Build.VERSION.SDK_INT >= 24 ? LocaleList.getDefault().get(0) : Locale.getDefault()).getLanguage());
        return (sb.toString() + "&did=" + com.pgl.ssdk.ces.e.b()) + "&aid=" + com.pgl.ssdk.ces.e.a();
    }
}
