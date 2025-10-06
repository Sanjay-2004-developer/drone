package com.ironsource.eventsmodule;

import android.util.Pair;
import com.ironsource.network.C7169d;
import com.ironsource.network.C7170e;
import java.util.ArrayList;

/* renamed from: com.ironsource.eventsmodule.c */
/* loaded from: classes3.dex */
public class RunnableC6925c implements Runnable {

    /* renamed from: e */
    private static final String f14955e = "Content-Type";

    /* renamed from: f */
    private static final String f14956f = "application/json";

    /* renamed from: a */
    private InterfaceC6928f f14957a;

    /* renamed from: b */
    String f14958b;

    /* renamed from: c */
    String f14959c;

    /* renamed from: d */
    ArrayList<C6924b> f14960d;

    public RunnableC6925c(InterfaceC6928f interfaceC6928f, String str, String str2, ArrayList<C6924b> arrayList) {
        this.f14957a = interfaceC6928f;
        this.f14958b = str;
        this.f14959c = str2;
        this.f14960d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z = false;
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair("Content-Type", "application/json"));
            C7170e m22864b = C7169d.m22864b(this.f14959c, this.f14958b, arrayList);
            if (m22864b != null) {
                int i2 = m22864b.f17154a;
                if (i2 == 200 || i2 == 204) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        InterfaceC6928f interfaceC6928f = this.f14957a;
        if (interfaceC6928f != null) {
            interfaceC6928f.mo20708a(this.f14960d, z);
        }
    }
}
