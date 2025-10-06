package com.ironsource.eventsmodule;

import android.util.Pair;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class c implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    private static final String f9062e = "Content-Type";

    /* renamed from: f, reason: collision with root package name */
    private static final String f9063f = "application/json";

    /* renamed from: a, reason: collision with root package name */
    private f f9064a;

    /* renamed from: b, reason: collision with root package name */
    String f9065b;

    /* renamed from: c, reason: collision with root package name */
    String f9066c;

    /* renamed from: d, reason: collision with root package name */
    ArrayList<b> f9067d;

    public c(f fVar, String str, String str2, ArrayList<b> arrayList) {
        this.f9064a = fVar;
        this.f9065b = str;
        this.f9066c = str2;
        this.f9067d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z = false;
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair("Content-Type", "application/json"));
            com.ironsource.network.e b2 = com.ironsource.network.d.b(this.f9066c, this.f9065b, arrayList);
            if (b2 != null) {
                int i2 = b2.f10838a;
                if (i2 == 200 || i2 == 204) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        f fVar = this.f9064a;
        if (fVar != null) {
            fVar.a(this.f9067d, z);
        }
    }
}
