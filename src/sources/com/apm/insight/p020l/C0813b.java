package com.apm.insight.p020l;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: com.apm.insight.l.b */
/* loaded from: classes.dex */
public class C0813b {

    /* renamed from: a */
    private static DateFormat f1324a;

    /* renamed from: a */
    public static DateFormat m1637a() {
        if (f1324a == null) {
            f1324a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        }
        return f1324a;
    }
}
