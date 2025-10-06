package com.apm.insight.p017i;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.apm.insight.runtime.C0875s;
import java.util.UUID;

/* renamed from: com.apm.insight.i.a */
/* loaded from: classes.dex */
public class C0791a {

    /* renamed from: a */
    private static volatile UUID f1212a = null;

    /* renamed from: b */
    private static String f1213b = "";

    private C0791a(Context context) {
        if (f1212a == null) {
            synchronized (C0791a.class) {
                if (f1212a == null) {
                    String str = null;
                    String m2166a = C0875s.m2157a().m2166a((String) null);
                    if (m2166a != null) {
                        f1212a = UUID.fromString(m2166a);
                    } else {
                        try {
                            str = Settings.Secure.getString(context.getContentResolver(), "android_id");
                        } catch (Throwable unused) {
                        }
                        try {
                            f1212a = str != null ? UUID.nameUUIDFromBytes(str.getBytes("utf8")) : UUID.randomUUID();
                        } catch (Throwable unused2) {
                        }
                        try {
                            C0875s.m2157a().m2172c(f1212a.toString());
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static synchronized String m1501a(Context context) {
        String str;
        UUID m1502a;
        synchronized (C0791a.class) {
            if (TextUtils.isEmpty(f1213b) && (m1502a = new C0791a(context).m1502a()) != null) {
                f1213b = m1502a.toString();
            }
            str = f1213b;
        }
        return str;
    }

    /* renamed from: a */
    public UUID m1502a() {
        return f1212a;
    }
}
