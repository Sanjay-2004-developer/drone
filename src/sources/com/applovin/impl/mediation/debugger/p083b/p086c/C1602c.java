package com.applovin.impl.mediation.debugger.p083b.p086c;

import android.content.Context;
import com.applovin.impl.sdk.utils.C1799h;

/* renamed from: com.applovin.impl.mediation.debugger.b.c.c */
/* loaded from: classes.dex */
public class C1602c {
    private final String aoS;
    private final boolean aoT;
    private final String name;

    C1602c(String str, String str2, Context context) {
        this.name = str.replace("android.permission.", "");
        this.aoS = str2;
        this.aoT = C1799h.m9665d(str, context);
    }

    public String getName() {
        return this.name;
    }

    /* renamed from: vj */
    public String m7860vj() {
        return this.aoS;
    }

    /* renamed from: vk */
    public boolean m7861vk() {
        return this.aoT;
    }
}
