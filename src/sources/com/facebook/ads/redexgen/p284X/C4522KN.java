package com.facebook.ads.redexgen.p284X;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.facebook.ads.redexgen.X.KN */
/* loaded from: assets/audience_network.dex */
public final class C4522KN {
    public static byte[] A00;
    public static String[] A01 = {"R2O7PMYP6nkOeNui3I4WlXx4fu7rpRKA", "y", "n9RLgUbY6qPVyxnn4C2MCNq6tOX6tKMu", "KtI8XvYnNiAs4lVQz", "VIjGruAAxxfbDEfj8", "jnPluIPOifq7BY1vqnqKLiUetY3DHsfM", "J5aiTqmsNT2689NKU", "zCaDldCe0EtEl2h3W"};
    public static final Package A02;
    public static final String A03;
    public static final String A04;
    public static final String A05;
    public static final Set<C5371YA> A06;
    public static final AtomicReference<InterfaceC4529KW> A07;
    public static final AtomicReference<InterfaceC4531KY> A08;

    public static String A06(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 18);
        }
        return new String(copyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{-68, -49, -46, -36, -27, -19, -49, -46, -19, -35, -48, -40, -19, -41, -46, -19, -39, -45, -25, 102, 121, 124, -122, -113, -105, -121, -118, -127, Byte.MAX_VALUE, -127, -122, 121, -124, -105, 125, -112, -116, -118, 121, -117, -94, -75, -72, -62, -53, -45, -57, -75, -54, -71, -72, -45, -57, -56, -75, -56, -71, -45, -72, -75, -56, -75, -33, -19, 2, -15, -16, -84, -1, 0, -19, 0, -15, -84, -18, 1, -6, -16, -8, -15, -84, -11, -1, -84, -15, -7, -4, 0, 5, -83, -77, -75, -58, -79, -57, -58, -69, -66, -82, -69, -84, -80, -71, -74, -78, -69, -63, -84, -63, -68, -72, -78, -69};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static boolean A0A(Intent intent, Set<String> set) {
        Uri data = intent.getData();
        if (data == null) {
            return false;
        }
        String uri = data.toString();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (uri.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    static {
        A07();
        Package r4 = C4522KN.class.getPackage();
        A02 = r4;
        A04 = r4 + A06(40, 22, 98);
        A03 = r4 + A06(0, 19, 124);
        A05 = r4 + A06(19, 21, 38);
        A06 = Collections.newSetFromMap(new WeakHashMap());
        A07 = new AtomicReference<>();
        A08 = new AtomicReference<>();
    }

    public static Intent A00(Intent intent) {
        Intent cloneFilter = intent.cloneFilter();
        cloneFilter.setFlags(intent.getFlags());
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(intent.getExtras());
        cloneFilter.putExtra(A05, obtain.marshall());
        obtain.recycle();
        return cloneFilter;
    }

    public static Intent A01(Intent intent, ClassLoader classLoader) {
        Intent cloneFilter = intent.cloneFilter();
        cloneFilter.setFlags(intent.getFlags());
        Bundle audienceNetworkActivityBundle = new Bundle();
        Parcel obtain = Parcel.obtain();
        byte[] byteArrayExtra = intent.getByteArrayExtra(A05);
        if (byteArrayExtra != null) {
            obtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
            obtain.setDataPosition(0);
            audienceNetworkActivityBundle = obtain.readBundle(classLoader);
            obtain.recycle();
        }
        cloneFilter.putExtras(audienceNetworkActivityBundle);
        return cloneFilter;
    }

    public static Bundle A02(Bundle bundle, ClassLoader classLoader) {
        Parcel obtain = Parcel.obtain();
        byte[] byteArray = bundle.getByteArray(A04);
        if (byteArray != null) {
            obtain.unmarshall(byteArray, 0, byteArray.length);
            obtain.setDataPosition(0);
            Bundle readBundle = obtain.readBundle(classLoader);
            obtain.recycle();
            String[] strArr = A01;
            if (strArr[6].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "08vXapB5qdF8q1e2g";
            strArr2[3] = "bPV7EQI3jYdBWJzP2";
            return readBundle;
        }
        throw new IllegalStateException(A06(62, 28, 122));
    }

    public static C5371YA A03(Intent intent) {
        String stringExtra = intent.getStringExtra(A03);
        if (stringExtra != null) {
            for (C5371YA c5371ya : A06) {
                String adId = c5371ya.A0E().getId();
                if (stringExtra.equals(adId)) {
                    return c5371ya;
                }
            }
            return null;
        }
        return null;
    }

    public static AdActivityIntent A04(C5371YA c5371ya) {
        AdActivityIntent adActivityIntent = new AdActivityIntent(c5371ya.getApplicationContext(), A05());
        adActivityIntent.putExtra(A03, c5371ya.A0E().getId());
        A06.add(c5371ya);
        return adActivityIntent;
    }

    public static Class A05() {
        if (A01[1].length() != 1) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[4] = "4NnM5dRGBMW0KGxzs";
        strArr[3] = "N6FCbEqQMIqNBYuck";
        return AudienceNetworkActivity.class;
    }

    public static void A08(Bundle bundle, Bundle bundle2) {
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle2);
        bundle.putByteArray(A04, obtain.marshall());
        obtain.recycle();
    }

    public static void A09(C5371YA c5371ya, AdActivityIntent adActivityIntent) throws C4520KL {
        Context launchContext;
        Context applicationContext = c5371ya.getApplicationContext();
        if (C4403IP.A21(c5371ya) && (launchContext = c5371ya.A0D()) != null) {
            applicationContext = launchContext;
            if ((adActivityIntent.getFlags() & 268435456) == 268435456) {
                adActivityIntent.setFlags(adActivityIntent.getFlags() ^ 268435456);
            }
        }
        try {
            applicationContext.startActivity(A00(adActivityIntent));
        } catch (ActivityNotFoundException e2) {
            throw new C4520KL(e2);
        }
    }

    public static boolean A0B(C5371YA c5371ya, Intent intent) throws C4520KL {
        InterfaceC4529KW externalActivityLauncher = A07.get();
        return A0D(c5371ya, intent, externalActivityLauncher);
    }

    public static boolean A0C(C5371YA c5371ya, Intent intent) throws C4520KL {
        InterfaceC4529KW interfaceC4529KW = A07.get();
        if (interfaceC4529KW == null || c5371ya.A0D() == null) {
            return false;
        }
        String A0B = c5371ya.A0B();
        try {
            Activity A0D = c5371ya.A0D();
            if (A0B == null) {
                A0B = A06(0, 0, 81);
            }
            return interfaceC4529KW.startActivityForResult(intent, 0, A0D, A0B);
        } catch (ActivityNotFoundException e2) {
            throw new C4520KL(e2);
        } catch (Exception e3) {
            c5371ya.A07().A9M(A06(90, 8, 64), C37847x.A07, new C37857y(e3));
            return false;
        }
    }

    public static boolean A0D(C5371YA c5371ya, Intent intent, InterfaceC4529KW interfaceC4529KW) throws C4520KL {
        if (A0A(intent, C4403IP.A0Y(c5371ya))) {
            return false;
        }
        Context context = c5371ya;
        String[] strArr = A01;
        if (strArr[6].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        A01[1] = "W";
        Context startContext = c5371ya.A0D();
        if (startContext != null) {
            context = startContext;
        } else {
            intent.addFlags(268435456);
        }
        if (interfaceC4529KW != null && !A0A(intent, C4403IP.A0a(c5371ya))) {
            String A0B = c5371ya.A0B();
            if (A0B == null) {
                try {
                    A0B = A06(0, 0, 81);
                } catch (ActivityNotFoundException e2) {
                    throw new C4520KL(e2);
                } catch (Exception e3) {
                    c5371ya.A07().A9M(A06(90, 8, 64), C37847x.A08, new C37857y(e3));
                    return false;
                }
            }
            return interfaceC4529KW.startActivity(context, intent, A0B);
        }
        try {
            context.startActivity(intent);
            String[] strArr2 = A01;
            if (strArr2[6].length() != strArr2[7].length()) {
                return true;
            }
            String[] strArr3 = A01;
            strArr3[2] = "WDCv4eIjUMWn9vBjM5X6LVautGW56wKG";
            strArr3[0] = "ucZAZ4xNymzGZ0fLzzKXI63vhQI9uDah";
            return true;
        } catch (ActivityNotFoundException e4) {
            throw new C4520KL(e4);
        }
    }

    public static boolean A0E(C5371YA c5371ya, Uri uri, String str) throws ActivityNotFoundException {
        InterfaceC4531KY onsiteUriHandler = A08.get();
        return A0F(c5371ya, uri, str, onsiteUriHandler);
    }

    public static boolean A0F(C5371YA c5371ya, Uri uri, String str, InterfaceC4531KY interfaceC4531KY) throws ActivityNotFoundException {
        if (interfaceC4531KY == null || c5371ya.A0D() == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString(A06(98, 15, 59), str);
        return interfaceC4531KY.handleUriForResult(c5371ya, uri.toString(), bundle, null, 0, c5371ya.A0D());
    }
}
