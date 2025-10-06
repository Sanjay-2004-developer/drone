package com.facebook.ads.redexgen.p284X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.facebook.ads.internal.context.Repairable;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.facebook.ads.redexgen.X.YA */
/* loaded from: assets/audience_network.dex */
public class C5371YA extends C37537S {
    public static String[] A03 = {"X2XwTp9cKPrsKt8nnsNrr4kzY8H6fo9U", "SYDx4pa2oLtOnCxt4l9slcAsJVX17", "Ktbncp6BUHUyG8VpVa87zDZ4pVgXb", "697llskWaiD0", "zjkPaZGeICZRQbBHOdPJm8zqRs5ofq42", "OjtN7hHvLZrci2lMJuqCcc7IsxYWRGMj", "Pfr7ktMWLkOUKtldLLax33ooDo", "AIe8uS1x9EYXvM4HhYe86uhhSayJeZWe"};
    public WeakHashMap<Repairable, Boolean> A00;
    public final WeakReference<Activity> A01;
    public final AtomicReference<InterfaceC33370S> A02;

    public C5371YA(Activity activity, InterfaceC37557U interfaceC37557U, InterfaceC33370S interfaceC33370S) {
        super(activity.getApplicationContext(), interfaceC37557U);
        this.A00 = new WeakHashMap<>();
        AtomicReference<InterfaceC33370S> atomicReference = new AtomicReference<>();
        this.A02 = atomicReference;
        atomicReference.set(interfaceC33370S);
        this.A01 = new WeakReference<>(activity);
    }

    public C5371YA(Context context, InterfaceC37557U interfaceC37557U, InterfaceC33370S interfaceC33370S) {
        super(context.getApplicationContext(), interfaceC37557U);
        this.A00 = new WeakHashMap<>();
        AtomicReference<InterfaceC33370S> atomicReference = new AtomicReference<>();
        this.A02 = atomicReference;
        atomicReference.set(interfaceC33370S);
        Activity A00 = A00(context);
        if (A00 != null) {
            this.A01 = new WeakReference<>(A00);
        } else {
            this.A01 = new WeakReference<>(null);
        }
    }

    public static Activity A00(Context context) {
        while (true) {
            boolean z = context instanceof ContextWrapper;
            if (A03[3].length() != 12) {
                throw new RuntimeException();
            }
            A03[6] = "yJQbBA22nGzLcakEAa6nG1va8g";
            if (z) {
                if (context instanceof Activity) {
                    return (Activity) context;
                }
                if ((context instanceof C5371YA) && ((C5371YA) context).A0D() != null) {
                    return ((C5371YA) context).A0D();
                }
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                return null;
            }
        }
    }

    public final Activity A0D() {
        return this.A01.get();
    }

    public InterfaceC33370S A0E() {
        InterfaceC33370S funnel = this.A02.get();
        if (funnel == null) {
            return new C5542ay();
        }
        return funnel;
    }

    public final void A0F(InterfaceC33370S interfaceC33370S) {
        this.A02.set(interfaceC33370S);
    }

    public final void A0G(C5371YA c5371ya) {
        c5371ya.A00.putAll(this.A00);
        this.A00 = c5371ya.A00;
    }

    public final void A0H(Repairable repairable) {
        this.A00.put(repairable, true);
    }

    public final void A0I(Throwable th) {
        for (Map.Entry<Repairable, Boolean> entry : this.A00.entrySet()) {
            if (A03[3].length() != 12) {
                throw new RuntimeException();
            }
            A03[7] = "uNK1zxgBt2FFcnYPdsvApaChXeSIkfOy";
            entry.getKey().repair(th);
        }
    }
}
