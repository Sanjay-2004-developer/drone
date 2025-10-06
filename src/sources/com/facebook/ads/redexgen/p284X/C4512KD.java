package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.KD */
/* loaded from: assets/audience_network.dex */
public final class C4512KD {
    public static String[] A01 = {"vWOWhJ9TqiA1ty478f", "MWb8A3Nd6tPLcAimCp0hVAmYX6QHiaZm", "Xd3YBUkiMhOleC4V056rVyOXhinwtSii", "tT8mJINbcEXXPPmKiWyTepfA0JHaFg93", "WoudJsrKOqRuVhNYSdRTZjqc00A0B3WY", "YTheXaZSxrm1KPF5Yd", "huHeChgRkwF7QVPgKoMeW6tLhEc13T9K", "ASVM8zHOtJrSOKsDwpZwweqDqvgS8KFW"};
    public static final ThreadLocal<C4512KD> A02 = new ThreadLocal<>();
    public final C4495Jw A00 = new C4495Jw();

    public static C4495Jw A00() {
        return A02().A00;
    }

    public static C4495Jw A01(C4511KC c4511kc) {
        C4495Jw currentStackTraces = new C4495Jw(A00());
        currentStackTraces.add(c4511kc);
        return currentStackTraces;
    }

    public static C4512KD A02() {
        ThreadLocal<C4512KD> threadLocal = A02;
        C4512KD c4512kd = threadLocal.get();
        String[] strArr = A01;
        if (strArr[6].charAt(1) == strArr[2].charAt(1)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[7] = "JnfSkSuIf6osqUQGv4Nkh0Vi2QZsQFPV";
        strArr2[4] = "e9u3CRl6fKpCeCDR9nRPR0cml03xK1Bs";
        if (c4512kd == null) {
            C4512KD c4512kd2 = new C4512KD();
            threadLocal.set(c4512kd2);
            return c4512kd2;
        }
        return c4512kd;
    }

    public static void A03(AbstractRunnableC4507K8 abstractRunnableC4507K8) {
        C4495Jw A05 = abstractRunnableC4507K8.A05();
        if (A05 != null) {
            C4495Jw createRunnableAsyncStackTrace = A02().A00;
            createRunnableAsyncStackTrace.addAll(A05);
        }
    }

    public static void A04(AbstractRunnableC4507K8 abstractRunnableC4507K8) {
        C4495Jw A05 = abstractRunnableC4507K8.A05();
        if (A05 != null) {
            C4495Jw createRunnableAsyncStackTrace = A02().A00;
            createRunnableAsyncStackTrace.removeAll(A05);
        }
    }
}
